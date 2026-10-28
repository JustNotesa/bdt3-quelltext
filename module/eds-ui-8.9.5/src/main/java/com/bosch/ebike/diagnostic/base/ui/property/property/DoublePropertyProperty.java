package com.bosch.ebike.diagnostic.base.ui.property.property;

import javafx.beans.property.DoubleProperty;
import javafx.beans.property.SimpleDoubleProperty;

public class DoublePropertyProperty extends PropertyPropertyBase<Number, DoubleProperty> {
   public DoublePropertyProperty() {
      super(() -> new SimpleDoubleProperty());
   }
}
