package com.bosch.ebike.diagnostic.base.ui.control.base.property;

import com.bosch.ebike.diagnostic.base.ui.control.base.ControlBase;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlProperty;
import com.bosch.ebike.diagnostic.base.ui.property.property.ObjectPropertyProperty;
import com.bosch.ebike.diagnostic.base.ui.style.BdBackgroundType;
import javafx.beans.property.ObjectProperty;

public class ControlBaseProperty implements ControlBase, ControlProperty<ControlBase> {
   ObjectPropertyProperty<BdBackgroundType> lazyBackgroundTypeProperty = new ObjectPropertyProperty<>();

   @Override
   public ObjectProperty<BdBackgroundType> backgroundTypeProperty() {
      return this.lazyBackgroundTypeProperty.property();
   }

   @Override
   public void setBackgroundType(BdBackgroundType backgroundType) {
      this.lazyBackgroundTypeProperty.set(backgroundType);
   }

   @Override
   public BdBackgroundType getBackgroundType() {
      return this.lazyBackgroundTypeProperty.get();
   }

   public void assign(ControlBase control) {
      this.lazyBackgroundTypeProperty.assign(control.backgroundTypeProperty());
   }

   public void unassign(ControlBase boundControl) {
      this.lazyBackgroundTypeProperty.unassign(boundControl.backgroundTypeProperty());
   }
}
