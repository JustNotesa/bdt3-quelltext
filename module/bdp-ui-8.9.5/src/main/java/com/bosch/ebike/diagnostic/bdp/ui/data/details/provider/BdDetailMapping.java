package com.bosch.ebike.diagnostic.bdp.ui.data.details.provider;

import com.bosch.ebike.diagnostic.bdp.ui.common.control.details.BdDetail;
import com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BdDetailInfo;
import javafx.beans.Observable;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;

class BdDetailMapping<T, S> {
   private final BdDetailInfo<T, S> info;
   private final BdDetail<T> detail;
   private final BooleanProperty dirtyHolder = new SimpleBooleanProperty(true);
   private final BooleanProperty dirtyDisplayHolder = new SimpleBooleanProperty(true);

   BdDetailMapping(BdDetailInfo<T, S> info, BdDetail<T> detail) {
      this.info = info;
      this.detail = detail;
   }

   public BdDetailInfo<T, S> getInfo() {
      return this.info;
   }

   public BdDetail<T> getDetail() {
      return this.detail;
   }

   public void makeDirty() {
      this.dirtyHolder.set(!this.dirtyHolder.get());
      this.dirtyHolder.get();
   }

   public Observable dirtyFlag() {
      return this.dirtyHolder;
   }

   public void makeDisplayDirty() {
      this.dirtyDisplayHolder.set(!this.dirtyDisplayHolder.get());
      this.dirtyDisplayHolder.get();
   }

   public Observable displayDirtyFlag() {
      return this.dirtyDisplayHolder;
   }
}
