package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.base;

import de.saxsys.mvvmfx.utils.mapping.ModelWrapper;
import javafx.beans.property.IntegerProperty;

public abstract class Wrapper<T> {
   protected ModelWrapper<T> modelWrapper = new ModelWrapper<>();
   private Integer counterForDirtyFlag = 0;
   private final IntegerProperty counterForDirtyFlagProperty = this.modelWrapper
      .field(it -> this.counterForDirtyFlag, (it, v) -> this.counterForDirtyFlag = v, 0);

   public ModelWrapper<T> getModelWrapper() {
      return this.modelWrapper;
   }

   public void makeDirty() {
      this.counterForDirtyFlagProperty.set(this.counterForDirtyFlag + 1);
   }
}
