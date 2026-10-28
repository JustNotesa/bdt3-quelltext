package com.bosch.ebike.diagnostic.base.ui.property.property;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;

public class IntegerPropertyProperty extends PropertyPropertyBase<Number, IntegerProperty> {
   public IntegerPropertyProperty() {
      super(() -> new SimpleIntegerProperty());
   }
}
