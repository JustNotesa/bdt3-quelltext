package com.bosch.ebike.diagnostic.base.ui.property;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class BdLabelTextReadOnlyProperty extends BdPropertyBase {
   private StringProperty titleText = new SimpleStringProperty();
   private StringProperty valueText = new SimpleStringProperty();

   public StringProperty titleTextProperty() {
      return this.titleText;
   }

   public StringProperty valueTextProperty() {
      return this.valueText;
   }
}
