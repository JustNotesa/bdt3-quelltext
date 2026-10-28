package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence;

import com.bosch.ebike.diagnostic.common.bus.DataPoint;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.jetbrains.annotations.NotNull;

public abstract class DbChildClientParticipant<Book extends DbChildClientAddressBook<BeanType>, BeanType extends ChildObject>
   extends DbClientParticipant<Book, BeanType> {
   protected final ChildHoldingMixin<Book, BeanType> parent;

   public DbChildClientParticipant(
      @NotNull Book addressBook,
      Class<BeanType> beanTypeClass,
      ChildHoldingMixin<Book, BeanType> parent,
      long parentId,
      @NotNull List<? extends DataPoint<?>> dataPoints
   ) {
      super(addressBook, beanTypeClass, Stream.concat(dataPoints.stream(), Stream.of(addressBook.getDataPoints().getParentId())).collect(Collectors.toList()));
      this.parent = parent;
      this.silentUpdate(addressBook.getDataPoints().getParentId(), parentId);
   }

   protected void validateBeanForSetBean(BeanType bean) {
      super.validateBeanForSetBean(bean);
      if (bean.getParentId() == null) {
         bean.setParentId(this.readOwn(this.base.getDataPoints().getParentId()));
      }
   }

   protected void loadBean(BeanType bean) {
      super.loadBean(bean);
      this.update(this.getBase().getDataPoints().getParentId(), bean.getParentId());
   }

   protected BeanType getBean() {
      BeanType bean = super.getBean();
      bean.setParentId(this.readOwn(this.base.getDataPoints().getParentId()));
      return bean;
   }

   @Override
   protected void handleRejectedWithNewer(ErrorResult errorResult) {
      if (errorResult == Database.Errors.DeletedBySomeoneElse.INSTANCE) {
         this.parent.removeChildById(this.getBase().getId());
      } else {
         super.handleRejectedWithNewer(errorResult);
      }
   }
}
