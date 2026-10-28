package com.bosch.ebike.diagnostic.base.ui.property;

import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;

public abstract class BdPropertyBase {
   private BooleanProperty disableProperty = new SimpleBooleanProperty(false);
   private BooleanProperty visibleProperty = new SimpleBooleanProperty(true);
   private BooleanProperty managedProperty = new SimpleBooleanProperty(true);

   public BooleanProperty visibleProperty() {
      return this.visibleProperty;
   }

   public BooleanProperty disableProperty() {
      return this.disableProperty;
   }

   public BooleanProperty managedProperty() {
      return this.managedProperty;
   }

   public void setManagedProperty(BooleanProperty managedProperty) {
      this.managedProperty = managedProperty;
   }
}
