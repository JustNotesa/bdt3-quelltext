package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence;

import com.bosch.ebike.diagnostic.common.bus.AbstractParticipant;
import com.bosch.ebike.diagnostic.common.bus.DataPoint;
import com.bosch.ebike.diagnostic.common.bus.WritableDataPoint;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public abstract class DbClientParticipant<Book extends DbClientAddressBook<BeanType>, BeanType extends DatabaseObject> extends AbstractParticipant {
   private static final Logger LOGGER = LoggerFactory.getLogger(DbClientParticipant.class);
   protected final Book base;
   protected final Class<BeanType> beanTypeClass;
   private final AtomicInteger bulkUpdateCounter = new AtomicInteger(0);

   public DbClientParticipant(@NotNull Book addressBook, Class<BeanType> beanTypeClass, @NotNull List<? extends DataPoint<?>> dataPoints) {
      super(addressBook, dataPoints);
      this.registerDataPoint(addressBook.getDataPoints().getDbChecksum());
      this.registerDataPoint(addressBook.getDataPoints().getCreated());
      this.registerDataPoint(addressBook.getDataPoints().getModified());
      this.base = addressBook;
      this.beanTypeClass = beanTypeClass;
   }

   @Override
   protected void doInit() {
      this.registerMethodWrapped(this.base.getMethods().getGetBean(), unit -> this.getBean());
      this.registerMethod(this.base.getMethods().getSetBean(), bean -> this.setBean((BeanType)bean, true));
      this.registerMethod(this.base.getMethods().getSetBeanWithoutDbUpdate(), bean -> this.setBean((BeanType)bean, false).discard());
      this.registerMethod(this.base.getMethods().getLoadFromDb(), u -> this.loadFromDb());
   }

   public Either<ErrorResult, BeanType> loadFromDb() {
      return this.bus
         .rpcSync(new Database.Methods.GetById<>(this.beanTypeClass), this.base.getId())
         .observeLeft(EitherUtils.log(LOGGER, "Couldn't read from DB"))
         .observeRight(bean -> this.setBean(bean, false));
   }

   protected abstract BeanType createEmptyBean();

   protected BeanType getBean() {
      BeanType bean = this.createEmptyBean();
      bean.setDbId(this.base.getId());
      bean.setDbChecksum(this.readOwn(this.base.getDataPoints().getDbChecksum()));
      bean.setCreated(this.readOwn(this.base.getDataPoints().getCreated()));
      bean.setModified(this.readOwn(this.base.getDataPoints().getModified()));
      return bean;
   }

   protected void loadBean(BeanType bean) {
      this.update(this.base.getDataPoints().getDbChecksum(), bean.getDbChecksum());
      this.update(this.base.getDataPoints().getCreated(), bean.getCreated());
      this.update(this.base.getDataPoints().getModified(), bean.getModified());
   }

   public abstract void removeAllChildren();

   protected void validateBeanForSetBean(BeanType bean) {
      if (bean.getDbId() != null && this.base.getId() != bean.getDbId()) {
         throw new IllegalArgumentException("The id of the bean does not match the one of the base object");
      }

      if (bean.getDbId() == null) {
         bean.setDbId(this.base.getId());
      }

      if (bean.getModified() == null) {
         bean.setModified(this.readOwn(this.base.getDataPoints().getModified()));
      }

      if (bean.getCreated() == null) {
         bean.setCreated(this.readOwn(this.base.getDataPoints().getCreated()));
      }
   }

   protected void beginBulkUpdate() {
      this.bulkUpdateCounter.getAndIncrement();
   }

   protected void endBulkUpdate() {
      if (this.bulkUpdateCounter.decrementAndGet() == 0) {
         this.bus.publish(this.base.getEvents().getModified(), this.base.getId());
      }
   }

   protected boolean isInBulkUpdate() {
      return this.bulkUpdateCounter.get() != 0;
   }

   protected Either<ErrorResult, BeanType> setBean(BeanType bean, boolean storeToDatabase) {
      this.validateBeanForSetBean(bean);
      this.beginBulkUpdate();
      Either<ErrorResult, BeanType> result;
      if (storeToDatabase) {
         result = this.bus
            .rpcSync(new Database.Methods.Update<>(this.beanTypeClass), bean)
            .andThen(b -> this.setBean(b, false))
            .observeLeft(this::handleRejectedWithNewer);
      } else {
         this.loadBean(bean);
         result = Either.right(bean);
      }

      this.endBulkUpdate();
      if (result.isLeft()) {
         LOGGER.error("Error in setBean: {}", result.getLeft());
      }

      return result;
   }

   protected void handleRejectedWithNewer(ErrorResult errorResult) {
      if (errorResult instanceof Database.Errors.UpdatedBySomeoneElse) {
         BeanType obj = this.beanTypeClass.cast(((Database.Errors.UpdatedBySomeoneElse)errorResult).getNewValue());
         this.setBean(obj, false);
      }
   }

   protected void pushChangesToDb() {
      this.bus.rpcSync(new Database.Methods.Update<>(this.beanTypeClass), this.getBean()).handle(e -> {
         EitherUtils.log(LOGGER, e);
         this.handleRejectedWithNewer(e);
      }, beanWithIds -> this.setBean(beanWithIds, false));
   }

   @Override
   public <T> void writeOwn(@NotNull WritableDataPoint<T> dp, T value) {
      super.writeOwn(dp, value);
      this.pushChangesToDb();
   }

   public Book getBase() {
      return this.base;
   }

   @Override
   protected <T> void update(@NotNull DataPoint<T> dp, T value) {
      super.update(dp, value);
      if (!this.isInBulkUpdate()) {
         this.bus.publish(this.base.getEvents().getModified(), this.base.getId());
      }
   }
}
