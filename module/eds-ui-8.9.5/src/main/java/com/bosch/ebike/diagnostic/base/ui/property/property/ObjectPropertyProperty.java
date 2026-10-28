package com.bosch.ebike.diagnostic.base.ui.property.property;

import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;

public class ObjectPropertyProperty<T> extends PropertyPropertyBase<T, ObjectProperty<T>> {
   public ObjectPropertyProperty() {
      super(SimpleObjectProperty::new);
   }
}
