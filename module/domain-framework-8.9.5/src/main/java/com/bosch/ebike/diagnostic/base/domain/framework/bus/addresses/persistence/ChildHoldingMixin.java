package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence;

import com.bosch.ebike.diagnostic.common.bus.AbstractParticipant;
import com.bosch.ebike.diagnostic.common.bus.AdHocAddressBook;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.InvalidArgument;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.LongFunction;
import java.util.stream.Collectors;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ChildHoldingMixin<ChildBook extends DbChildClientAddressBook<BeanType>, BeanType extends ChildObject> extends AbstractParticipant {
   private static final Logger LOGGER = LoggerFactory.getLogger(ChildHoldingMixin.class);
   private final Map<Long, DbChildClientParticipant<ChildBook, BeanType>> childParticipants = new HashMap<>();
   private final DbClientParticipant<?, ?> baseParticipant;
   private final LongFunction<DbChildClientParticipant<ChildBook, BeanType>> getParticipant;
   private final Class<BeanType> childClass;
   private final ChildMethods<ChildBook, BeanType> childMethods;
   private final ChildEvents<ChildBook> childEvents;

   public ChildHoldingMixin(
      DbClientParticipant<?, ?> baseParticipant,
      LongFunction<DbChildClientParticipant<ChildBook, BeanType>> getParticipant,
      Class<BeanType> childClass,
      ChildMethods<ChildBook, BeanType> childMethods,
      ChildEvents<ChildBook> childEvents
   ) {
      super(new AdHocAddressBook(childMethods.getMethodBaseAddress().resolve("*")), List.of());
      this.baseParticipant = baseParticipant;
      this.getParticipant = getParticipant;
      this.childClass = childClass;
      this.childMethods = childMethods;
      this.childEvents = childEvents;
   }

   @Override
   protected void doInit() {
      this.registerMethod(this.childMethods.getAdd(), this::addChild);
      this.registerMethod(this.childMethods.getRemove(), this::removeChild);
      this.registerMethod(this.childMethods.getRemoveById(), this::removeChildById);
      this.registerMethodWrapped(this.childMethods.getAll(), unit -> {
         synchronized (this) {
            return this.childParticipants.values().stream().map(DbClientParticipant::getBase);
         }
      });
      this.registerMethod(this.childMethods.getGetById(), this::getById);
      this.registerMethod(this.childMethods.getGetByField(), this::getByField);
      this.registerMethod(this.childMethods.getGetAllByField(), this::getAllByField);
      this.registerMethod(this.childMethods.getInternal().getManageParticipant(), this::addParticipant);
      this.registerMethod(this.childMethods.getInternal().getUnmanageParticipant(), this::removeParticipant);
      this.registerMethodWrapped(this.childMethods.getInternal().getLoadFromDb(), this::loadChild);
      this.getBus()
         .rpcSync(new Database.Methods.GetChildren<>(this.childClass), this.baseParticipant.getBase().getId())
         .handle(EitherUtils.log(LOGGER), children -> children.forEach(this::loadChild));
   }

   public void removeAllChildren() {
      this.childParticipants.values().stream().map(DbChildClientParticipant::getBean).collect(Collectors.toList()).forEach(this::removeChild);
   }

   private Either<ErrorResult, BeanType> addChild(BeanType bean) {
      bean.setParentId(this.baseParticipant.getBase().getId());
      return this.bus.rpcSync(Database.Methods.Put.INSTANCE, bean).mapRight(id -> {
         bean.setDbId(id);
         this.loadChild(bean);
         return bean;
      });
   }

   public Unit loadChild(BeanType beanData) {
      Long id = beanData.getDbId();
      DbChildClientParticipant<ChildBook, BeanType> participant = this.getParticipant.apply(id);
      participant.bus = this.bus;
      participant.init();
      participant.setBean(beanData, false);
      synchronized (this) {
         this.childParticipants.put(id, participant);
         this.bus.publish(this.childEvents.getAdded(), participant.getBase());
      }

      return Unit.INSTANCE;
   }

   private Either<ErrorResult, Unit> removeChild(BeanType childData) {
      return this.bus.rpcSync(Database.Methods.Delete.INSTANCE, childData).observeLeft(e -> {
         EitherUtils.log(LOGGER, e);
         DbChildClientParticipant<ChildBook, BeanType> participant = this.childParticipants.get(childData.getDbId());
         if (participant != null) {
            participant.handleRejectedWithNewer(e);
         }
      }).observeRight(onSuccess -> {
         DbChildClientParticipant<ChildBook, BeanType> participant = this.childParticipants.remove(childData.getDbId());
         if (participant != null) {
            participant.removeAllChildren();
            this.bus.removeParticipant(participant);
            this.bus.publish(this.childEvents.getRemoved(), participant.getBase());
         }
      });
   }

   public Either<ErrorResult, Unit> removeChildById(Long id) {
      return this.bus.rpcSync(new Database.Methods.DeleteById<>(this.childClass), id).observeLeft(EitherUtils.log(LOGGER)).observeRight(onSuccess -> {
         DbChildClientParticipant<ChildBook, BeanType> participant = this.childParticipants.remove(id);
         if (participant != null) {
            participant.removeAllChildren();
            this.bus.removeParticipant(participant);
            this.bus.publish(this.childEvents.getRemoved(), participant.getBase());
         }
      });
   }

   private Either<ErrorResult, BeanType> getById(Long id) {
      return this.bus.rpcSync(new Database.Methods.GetById<>(this.childClass), id);
   }

   private <T> Either<ErrorResult, BeanType> getByField(FieldAndValue<BeanType, T> fieldAndValue) {
      Field<BeanType, T> field = fieldAndValue.getField();
      T value = fieldAndValue.getValue();
      return this.bus
         .rpcSync(new Database.Methods.GetWithCustomQuery<>(this.childClass), this.getFieldFilter(field, value))
         .andThen(xs -> xs.stream().map(Either::<ErrorResult, BeanType>right).findAny().orElseGet(() -> Either.left(InvalidArgument.INSTANCE)));
   }

   @NotNull
   public <T> Function3<CriteriaBuilder, CriteriaQuery<BeanType>, EntityManager, CriteriaQuery<BeanType>> getFieldFilter(Field<BeanType, T> field, T value) {
      return (criteriaBuilder, q, em) -> {
         Root<BeanType> root = q.from(this.childClass);
         return q.where(
            criteriaBuilder.and(
               criteriaBuilder.equal(root.get(ChildObject._parentId.getName()), this.baseParticipant.getBase().getId()),
               criteriaBuilder.equal(root.get(field.getName()), value)
            )
         );
      };
   }

   private <T> Either<ErrorResult, List<BeanType>> getAllByField(FieldAndValue<BeanType, T> fieldAndValue) {
      Field<BeanType, T> field = fieldAndValue.getField();
      T value = fieldAndValue.getValue();
      return this.bus
         .rpcSync(
            new Database.Methods.GetWithCustomQuery<>(this.childClass),
            (criteriaBuilder, q, em) -> {
               Root<BeanType> root = q.from(this.childClass);
               return q.where(
                  criteriaBuilder.and(
                     criteriaBuilder.equal(root.get(ChildObject._parentId.getName()), this.baseParticipant.getBase().getId()),
                     criteriaBuilder.equal(root.get(field.getName()), value)
                  )
               );
            }
         );
   }

   private Either<ErrorResult, Unit> addParticipant(DbChildClientParticipant<ChildBook, BeanType> participant) {
      Long pid = participant.getBean().getDbId();
      if (this.childParticipants.containsKey(pid)) {
         return Either.left(InvalidArgument.INSTANCE);
      }

      this.childParticipants.put(pid, participant);
      this.bus.publish(this.childEvents.getAdded(), participant.base);
      return Either.right(Unit.INSTANCE);
   }

   private Either<ErrorResult, DbChildClientParticipant<ChildBook, BeanType>> removeParticipant(Long id) {
      DbChildClientParticipant<ChildBook, BeanType> participant = this.childParticipants.remove(id);
      if (participant == null) {
         return Either.left(InvalidArgument.INSTANCE);
      }

      this.bus.publish(this.childEvents.getRemoved(), participant.base);
      return Either.right(participant);
   }
}
