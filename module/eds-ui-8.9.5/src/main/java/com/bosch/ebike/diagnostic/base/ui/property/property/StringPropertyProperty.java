package com.bosch.ebike.diagnostic.base.ui.property.property;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class StringPropertyProperty extends PropertyPropertyBase<String, StringProperty> {
   public StringPropertyProperty() {
      super(SimpleStringProperty::new);
   }
}
