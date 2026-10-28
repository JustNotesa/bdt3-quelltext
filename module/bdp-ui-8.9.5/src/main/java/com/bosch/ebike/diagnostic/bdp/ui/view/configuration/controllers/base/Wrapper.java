package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.base;

import de.saxsys.mvvmfx.utils.mapping.ModelWrapper;
import de.saxsys.mvvmfx.utils.mapping.accessorfunctions.IntGetter;
import de.saxsys.mvvmfx.utils.mapping.accessorfunctions.IntSetter;
import javafx.beans.property.IntegerProperty;

public abstract class Wrapper<T> {
   protected ModelWrapper<T> modelWrapper = new ModelWrapper<>();
   private Integer counterForDirtyFlag = 0;
   // Bytecode: ModelWrapper.field(IntGetter, IntSetter, int)
   private final IntegerProperty counterForDirtyFlagProperty = this.modelWrapper
      .field((IntGetter<T>) it -> this.counterForDirtyFlag, (IntSetter<T>) (it, v) -> this.counterForDirtyFlag = v, 0);

   public ModelWrapper<T> getModelWrapper() {
      return this.modelWrapper;
   }

   public void makeDirty() {
      this.counterForDirtyFlagProperty.set(this.counterForDirtyFlag + 1);
   }
}
