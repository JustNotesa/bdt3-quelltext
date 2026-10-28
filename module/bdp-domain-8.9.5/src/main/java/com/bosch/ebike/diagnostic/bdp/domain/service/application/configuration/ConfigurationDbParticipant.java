package com.bosch.ebike.diagnostic.bdp.domain.service.application.configuration;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ProductionContainer.Methods.GetProductionContainerData;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ProductionContainer.Methods.LoadProductionContainer;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.Brand;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.BrandKt;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.Configuration;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationDb;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationFolderKt;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationKt;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationSetKt;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationDb.DataPoints.IsCacheInitialized;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationDb.Errors.AlreadyUpdating;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationDb.Events.BrandAdded;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationDb.Events.BrandRemoved;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationDb.Methods.AddBrand;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationDb.Methods.AddFromProductionContainer;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationDb.Methods.GetAllBrands;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationDb.Methods.GetConfigurationsByItemNumber;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationDb.Methods.RemoveBrand;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationDb.Methods.UpdateConfigWithMove;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationDb.Methods.UpdateFromDb;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationDb.Methods.Internal.MoveParticipant;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.ChildMethods;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.ChildObject;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Database;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.DatabaseObject;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.DbChildClientAddressBook;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.DbClientAddressBook;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.DbClientParticipant;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.DeletionTracked;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.DeletionTracker;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.FieldAndValue;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Database.Errors.DeletedBySomeoneElse;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Database.Errors.UpdatedBySomeoneElse;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Database.Methods.DeleteById;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Database.Methods.GetAll;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Database.Methods.GetDeleted;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Database.Methods.GetModified;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Database.Methods.GetNew;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Database.Methods.GetWhereEquals;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Database.Methods.GetWithCustomQuery;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Database.Methods.Put;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Database.Methods.Update;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.BrandData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ConfigurationData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ConfigurationFolderData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ConfigurationSetData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ItemNumber;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.ProductionContainerData;
import com.bosch.ebike.diagnostic.common.bus.AbstractParticipant;
import com.bosch.ebike.diagnostic.common.bus.Constraint;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.Composed;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ErrorMessage;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.Forbidden;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.InvalidArgument;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.google.inject.Singleton;
import jakarta.persistence.criteria.Root;
import java.sql.Timestamp;
import java.time.Instant;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.LongFunction;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import kotlin.Pair;
import kotlin.Unit;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
public class ConfigurationDbParticipant extends AbstractParticipant {
   private static final Logger LOGGER = LoggerFactory.getLogger(ConfigurationDbParticipant.class);
   protected final Map<Long, BrandParticipant> brandParticipants = new HashMap<>();
   protected Instant lastDbUpdate = Instant.now();
   private volatile boolean updatingFromDbInProgress = false;

   public ConfigurationDbParticipant() {
      super(ConfigurationDb.INSTANCE, List.of());
   }

   @Override
   protected void doInit() {
      this.registerMethod(AddBrand.INSTANCE, this::addBrand);
      this.registerMethodWrapped(RemoveBrand.INSTANCE, this::removeBrand);
      this.registerMethodWrapped(GetAllBrands.INSTANCE, unit -> {
         synchronized (this) {
            return this.brandParticipants.keySet().stream().map(BrandKt::GetBrand);
         }
      });
      this.registerMethod(GetConfigurationsByItemNumber.INSTANCE, this::getConfigurationsByItemNumber);
      this.registerMethod(UpdateConfigWithMove.INSTANCE, this::updateConfigWithMove);
      this.registerMethod(MoveParticipant.INSTANCE, this::moveConfigurationParticipant);
      this.registerMethod(AddFromProductionContainer.INSTANCE, this::addFromProductionContainer);
      this.registerMethod(UpdateFromDb.INSTANCE, this::updateFromDb);
      this.afterInitialization(Database.INSTANCE, () -> {
         LOGGER.info("Starting to load configs...");
         this.bus.rpcSync(new GetAll<>(BrandData.class)).handle(EitherUtils.log(LOGGER), brands -> brands.forEach(this::loadBrand));
         this.lastDbUpdate = Instant.now();
         this.update(IsCacheInitialized.INSTANCE, true);
         LOGGER.info("Finished loading configs.");
      });
   }

   private Either<ErrorResult, ConfigurationSetData> addFromProductionContainer(ProductionContainerData data) {
      return this.bus
         .rpcSync(new GetWhereEquals<>(BrandData.class), new FieldAndValue<>(BrandData._brandId, data.getContainerBrandId()))
         .andThen(brands -> this.getOrCreateBrand(data, brands))
         .andThen(brandId -> this.getOrCreateConfigurationSet(data, brandId));
   }

   private Either<ErrorResult, ConfigurationSetData> getOrCreateConfigurationSet(ProductionContainerData data, Long brandId) {
      Either<ErrorResult, List<ConfigurationSetData>> configurationSetDataForReleaseSet = this.bus
         .rpcSync(
            new GetWithCustomQuery<>(ConfigurationSetData.class),
            (criteriaBuilder, q, em) -> {
               Root<ConfigurationSetData> root = q.from(ConfigurationSetData.class);
               return q.where(
                  criteriaBuilder.and(
                     criteriaBuilder.equal(root.get(ConfigurationSetData._parentId.getName()), brandId),
                     criteriaBuilder.equal(root.get(ConfigurationSetData._releaseSetId.getName()), data.getReleaseSetId())
                  )
               );
            }
         );
      Either<ErrorResult, Optional<ConfigurationSetData>> isConfigurationSetDataUnique = configurationSetDataForReleaseSet.andThen(
         ConfigurationDbParticipant::getIfUnique
      );
      return isConfigurationSetDataUnique.isLeft()
         ? Either.left(isConfigurationSetDataUnique.getLeft())
         : isConfigurationSetDataUnique.<ConfigurationSetData>andThen(
               optionalConfigurationSet -> Either.fromOptional(optionalConfigurationSet, ErrorResult::new)
            )
            .orElseTry(() -> {
               ConfigurationSetData newConfigurationSet = new ConfigurationSetData();
               newConfigurationSet.setProductionContainer(data.getDbId());
               newConfigurationSet.setName(data.getReleaseSetName());
               newConfigurationSet.setReleaseSetId(data.getReleaseSetId());
               return this.bus.rpcSync(BrandKt.GetBrand(brandId).getMethods().getConfigurationSets().getAdd(), newConfigurationSet);
            });
   }

   protected Either<ErrorResult, Long> getOrCreateBrand(ProductionContainerData data, List<BrandData> brands) {
      return getIfUnique(brands)
         .andThen(
            optionalBrand -> optionalBrand.map(DatabaseObject::getDbId).<Either<ErrorResult, Long>>map(Either::right).orElseGet(() -> this.createBrandForProductionContainer(data))
         );
   }

   private Either<ErrorResult, Long> createBrandForProductionContainer(ProductionContainerData data) {
      Constraint<String> c = this.bus.getConstraints(DriveUnit.INSTANCE.getDataPoints().getOemBrandIdentifier());
      String brandId = data.getContainerBrandId();
      if (!c.validate(brandId)) {
         return Either.left(new Forbidden(c.getMessage(brandId)));
      }

      BrandData newBrand = new BrandData();
      newBrand.setBrandId(brandId);
      newBrand.setName(data.getContainerBrandName());
      return this.addBrand(newBrand);
   }

   private static <T> Either<ErrorResult, Optional<T>> getIfUnique(List<T> items) {
      return items.size() > 1 ? Either.left(InvalidArgument.INSTANCE) : Either.right(items.stream().findAny());
   }

   protected Either<ErrorResult, Long> addBrand(BrandData b) {
      return this.bus.rpcSync(Put.INSTANCE, b).mapRight(id -> {
         b.setDbId(id);
         this.loadBrand(b);
         return id;
      });
   }

   protected void loadBrand(BrandData b) {
      Long id = b.getDbId();
      Brand brand = BrandKt.GetBrand(id);
      BrandParticipant participant = new BrandParticipant(brand);
      participant.bus = this.bus;
      participant.init();
      participant.call(brand.getMethods().getSetBeanWithoutDbUpdate(), b).handleLeft(EitherUtils.log(LOGGER, "Error loading brand!"));
      synchronized (this) {
         this.brandParticipants.put(id, participant);
         this.bus.publish(BrandAdded.INSTANCE, brand);
      }
   }

   protected Unit removeBrand(BrandData b) {
      Long id = b.getDbId();
      return this.removeBrandById(id);
   }

   protected Unit removeBrandById(Long id) {
      BrandParticipant participant = this.brandParticipants.remove(id);
      if (participant != null) {
         Brand brand = BrandKt.GetBrand(id);
         this.bus.removeParticipant(participant);
         participant.removeAllChildren();
         this.bus.rpcSync(new DeleteById<>(BrandData.class), id).handleLeft(EitherUtils.log(LOGGER));
         this.bus.publish(BrandRemoved.INSTANCE, brand);
      }

      return Unit.INSTANCE;
   }

   protected Either<ErrorResult, Stream<Configuration>> getConfigurationsByItemNumber(String item) {
      return this.bus
         .rpcSync(new GetWhereEquals<>(ItemNumber.class), new FieldAndValue<>(ItemNumber._value, item))
         .mapRight(s -> s.stream().map(ItemNumber::getParent));
   }

   protected Either<ErrorResult, Unit> moveConfigurationParticipant(Pair<? extends Long, ? extends ConfigurationData> fromIdAndBean) {
      Long fromId = fromIdAndBean.getFirst();
      ConfigurationData bean = fromIdAndBean.getSecond();
      return this.moveConfigurationParticipant(fromId, bean);
   }

   protected Either<ErrorResult, Unit> moveConfigurationParticipant(long fromSetId, ConfigurationData bean) {
      return this.bus
         .rpcSync(ConfigurationSetKt.GetConfigurationSet(fromSetId).getMethods().getConfigurations().getInternal().getUnmanageParticipant(), bean.getDbId())
         .also(DbClientParticipant::loadFromDb)
         .andThen(
            participant -> this.bus
               .rpcSync(
                  ConfigurationSetKt.GetConfigurationSet(bean.getParentId()).getMethods().getConfigurations().getInternal().getManageParticipant(), participant
               )
         );
   }

   protected Either<ErrorResult, ConfigurationData> updateConfigWithMove(ConfigurationData c) {
      Long fromSetId = this.bus.read(c.getBase().getDataPoints().getParentId());
      return fromSetId == null
         ? Either.left(new ErrorMessage("Trying to update a not-yet existing config!"))
         : this.bus
            .rpcSync(new Update<>(ConfigurationData.class), c)
            .also(bean -> this.moveConfigurationParticipant(fromSetId, bean))
            .observeLeft(
               e -> {
                  EitherUtils.log(LOGGER, e, "Error moving configuration");
                  if (e instanceof UpdatedBySomeoneElse) {
                     this.bus.rpcSync(c.getBase().getMethods().getLoadFromDb()).handleLeft(EitherUtils.log(LOGGER, "Error applying changes from DB"));
                  } else if (e instanceof DeletedBySomeoneElse) {
                     this.bus
                        .rpcSync(c.getParent().getMethods().getConfigurations().getRemoveById(), c.getDbId())
                        .handleLeft(EitherUtils.log(LOGGER, "Error applying deletion from DB"));
                  }
               }
            );
   }

   protected Either<ErrorResult, Unit> updateFromDb(Unit unit) {
      try {
         if (this.updatingFromDbInProgress) {
            return Either.left(AlreadyUpdating.INSTANCE);
         }

         this.updatingFromDbInProgress = true;
         Stream<ErrorResult> e00 = Either.fromEither(
            this.bus
               .rpcSync(new GetNew<>(BrandData.class), this.lastDbUpdate)
               .observeRight(brands -> brands.stream().filter(brand -> !this.brandParticipants.containsKey(brand.getDbId())).forEach(this::loadBrand))
               .mapRight(discard -> Stream.<ErrorResult>empty())
               .mapLeft(Stream::of)
         );
         Stream<ErrorResult> e01 = this.applyModifications(BrandData.class, BrandData::getBase, null);
         Stream<ErrorResult> e02 = Either.fromEither(
            this.bus.rpcSync(new GetDeleted<>(BrandData.class), this.lastDbUpdate).observeRight(trackers -> trackers.stream().filter(tracker -> {
               BrandParticipant brandParticipant = this.brandParticipants.get(tracker.getDeletedId());
               Timestamp brandCreation = brandParticipant.readOwn(brandParticipant.getBase().getDataPoints().getCreated());
               return brandCreation != null && brandCreation.before(tracker.getCreated());
            }).map(DeletionTracker::getDeletedId).forEach(this::removeBrandById)).mapRight(discard -> Stream.<ErrorResult>empty()).mapLeft(Stream::of)
         );
         Stream<ErrorResult> e10 = this.applyInsertions(
            ConfigurationSetData.class,
            c -> c.getParent().getMethods().getConfigurationSets(),
            ConfigurationSetKt::GetConfigurationSet,
            cs -> this.bus
               .rpcSync(GetProductionContainerData.INSTANCE, cs.getProductionContainer())
               .andThen(data -> this.bus.rpcSync(LoadProductionContainer.INSTANCE, data))
               .handleLeft(EitherUtils.log(LOGGER))
         );
         Stream<ErrorResult> e11 = this.applyModifications(ConfigurationSetData.class, ConfigurationSetData::getBase, null);
         Stream<ErrorResult> e12 = this.applyDeletions(ConfigurationSetData.class, c -> {
            Long parentId = this.bus.read(ConfigurationSetKt.GetConfigurationSet(c).getDataPoints().getParentId());
            return parentId == null ? null : BrandKt.GetBrand(parentId).getMethods().getConfigurationSets();
         }, ConfigurationSetKt::GetConfigurationSet);
         Stream<ErrorResult> e20 = this.applyInsertions(
            ConfigurationFolderData.class, c -> c.getParent().getMethods().getFolders(), ConfigurationFolderKt::GetConfigurationFolder, null
         );
         Stream<ErrorResult> e21 = this.applyModifications(ConfigurationFolderData.class, ConfigurationFolderData::getBase, null);
         Stream<ErrorResult> e22 = this.applyDeletions(ConfigurationFolderData.class, c -> {
            Long parentId = this.bus.read(ConfigurationFolderKt.GetConfigurationFolder(c).getDataPoints().getParentId());
            return parentId == null ? null : ConfigurationSetKt.GetConfigurationSet(parentId).getMethods().getFolders();
         }, ConfigurationFolderKt::GetConfigurationFolder);
         Stream<ErrorResult> e30 = this.applyInsertions(
            ConfigurationData.class, c -> c.getParent().getMethods().getConfigurations(), ConfigurationKt::GetConfiguration, null
         );
         Stream<ErrorResult> e31 = this.applyModifications(ConfigurationData.class, ConfigurationData::getBase, this::moveConfigurationParticipant);
         Stream<ErrorResult> e32 = this.applyDeletions(ConfigurationData.class, c -> {
            Long parentId = this.bus.read(ConfigurationKt.GetConfiguration(c).getDataPoints().getParentId());
            return parentId == null ? null : ConfigurationSetKt.GetConfigurationSet(parentId).getMethods().getConfigurations();
         }, ConfigurationKt::GetConfiguration);
         this.lastDbUpdate = Instant.now();
         List<ErrorResult> errors = Stream.of(e00, e01, e02, e10, e11, e12, e20, e21, e22, e30, e31, e32)
            .flatMap(Function.identity())
            .collect(Collectors.toList());
         errors.forEach(EitherUtils.log(LOGGER));
         return errors.isEmpty() ? Either.right(unit) : Either.left(new Composed(errors));
      } finally {
         this.updatingFromDbInProgress = false;
      }
   }

   protected <V extends ChildObject, T extends ChildMethods<B, V>, B extends DbChildClientAddressBook<V>> Stream<ErrorResult> applyInsertions(
      Class<V> clazz, Function<V, T> getParent, LongFunction<B> getBase, @Nullable Consumer<V> forEachNew
   ) {
      return Either.fromEither(this.bus.rpcSync(new GetNew<>(clazz), this.lastDbUpdate).observeRight(created -> {
         if (!created.isEmpty()) {
            LOGGER.info("created DB entries: {} - {}", created.size(), clazz.getSimpleName());
         }

         LOGGER.debug("created DB entries: {}", created);
      }).mapRight(objects -> objects.stream().filter(obj -> this.bus.rpcSync(getBase.apply(obj.getDbId()).getMethods().getGetBean()).isLeft()).map(obj -> {
         Either<Unit, ErrorResult> result = this.bus.rpcSync(getParent.apply((V)obj).getInternal().getLoadFromDb(), (V)obj).swap();
         if (forEachNew != null) {
            forEachNew.accept((V)obj);
         }

         return result;
      }).collect(EitherUtils.streamCollectDirect()).orElse(Stream.empty())).mapLeft(Stream::of));
   }

   private <V extends DatabaseObject, T extends DbClientAddressBook<V>> Stream<ErrorResult> applyModifications(
      Class<V> clazz, Function<V, T> getBase, @Nullable BiFunction<Long, V, Either<ErrorResult, Unit>> moveFunction
   ) {
      return Either.fromEither(
         this.bus
            .rpcSync(new GetModified<>(clazz), this.lastDbUpdate)
            .observeRight(modified -> {
               if (!modified.isEmpty()) {
                  LOGGER.info("modified DB entries: {} - {}", modified.size(), clazz.getSimpleName());
               }

               LOGGER.debug("modified DB entries: {}", modified);
            })
            .mapRight(
               objects -> objects.stream()
                  .map(newObj -> this.applyModification(getBase, moveFunction, (V)newObj).swap())
                  .collect(EitherUtils.streamCollectDirect())
                  .orElse(Stream.empty())
            )
            .mapLeft(Stream::of)
      );
   }

   private <V extends DatabaseObject, T extends DbClientAddressBook<V>> Either<ErrorResult, Unit> applyModification(
      Function<V, T> getBase, BiFunction<Long, V, Either<ErrorResult, Unit>> moveFunction, V newObj
   ) {
      Either<ErrorResult, Unit> moveResult;
      if (newObj instanceof ChildObject childObject) {
         DbChildClientAddressBook<?> base = (DbChildClientAddressBook<?>)getBase.apply(newObj);
         Long newParentId = childObject.getParentId();
         Long oldParentId = this.bus.read(base.getDataPoints().getParentId());
         if (!Objects.equals(oldParentId, newParentId)) {
            if (moveFunction == null) {
               LOGGER.error("DB object moved but is not movable: {}", newObj.getClass().getSimpleName());
               return Either.left(new ErrorMessage("DB object moved but is not movable: " + newObj.getClass().getSimpleName()));
            }

            moveResult = moveFunction.apply(oldParentId, newObj);
         } else {
            moveResult = Either.right(Unit.INSTANCE);
         }
      } else {
         moveResult = Either.right(Unit.INSTANCE);
      }

      return moveResult.sequence(() -> this.bus.rpcSync(getBase.apply(newObj).getMethods().getSetBeanWithoutDbUpdate(), newObj));
   }

   private <D extends DeletionTracker, V extends ChildObject & DeletionTracked<D>, T extends ChildMethods<?, V>, B extends DbClientAddressBook<V>> Stream<ErrorResult> applyDeletions(
      Class<V> clazz, LongFunction<T> getParent, LongFunction<B> getBase
   ) {
      return Either.fromEither(this.bus.rpcSync(new GetDeleted<>(clazz), this.lastDbUpdate).observeRight(deleted -> {
         if (!deleted.isEmpty()) {
            LOGGER.info("deleted DB entries: {} - {}", deleted.size(), clazz.getSimpleName());
         }

         LOGGER.debug("deleted DB entries: {}", deleted);
      }).mapRight(trackers -> trackers.stream().map(tracker -> {
         long deletedId = tracker.getDeletedId();
         T parent = getParent.apply(deletedId);
         if (parent == null) {
            LOGGER.debug("removing already removed item. This is probably fine.");
            return Either.<ErrorResult, Unit>right(Unit.INSTANCE);
         } else {
            B base = getBase.apply(deletedId);
            return this.bus.rpcSync(base.getMethods().getGetBean()).andThen(bean -> {
               Timestamp created = bean.getCreated();
               if (created != null && created.before(tracker.getCreated())) {
                  return this.bus.rpcSync(parent.getRemoveById(), deletedId);
               }

               LOGGER.debug("Skipping deletion of an item which was created after the tracked item was deleted");
               return Either.<ErrorResult, Unit>right(Unit.INSTANCE);
            });
         }
      }).collect(EitherUtils.streamCollectDirectAll()).getFirst()).mapLeft(Stream::of));
   }
}
