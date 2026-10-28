package com.bosch.ebike.diagnostic.base.ui.control.base.impl;

import com.bosch.ebike.diagnostic.base.ui.control.base.ControlBase;
import com.bosch.ebike.diagnostic.base.ui.style.BdBackgroundType;
import javafx.beans.property.ObjectProperty;

public interface ControlBaseImpl extends ControlBase {
   @Override
   default ObjectProperty<BdBackgroundType> backgroundTypeProperty() {
      return this.getBaseImpl().backgroundTypeProperty();
   }

   @Override
   default void setBackgroundType(BdBackgroundType backgroundType) {
      this.getBaseImpl().backgroundTypeProperty().set(backgroundType);
   }

   @Override
   default BdBackgroundType getBackgroundType() {
      return this.getBaseImpl().backgroundTypeProperty().get();
   }

   ControlBase getBaseImpl();
}
