package com.bosch.ebike.diagnostic.base.ui.property.property;

import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;

public class BooleanPropertyProperty extends PropertyPropertyBase<Boolean, BooleanProperty> {
   public BooleanPropertyProperty() {
      super(SimpleBooleanProperty::new);
   }
}
