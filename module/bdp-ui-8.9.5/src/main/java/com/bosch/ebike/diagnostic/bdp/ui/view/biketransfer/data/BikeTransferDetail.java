package com.bosch.ebike.diagnostic.bdp.ui.view.biketransfer.data;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.beans.value.ObservableValue;

public class BikeTransferDetail {
   private final StringProperty description = new SimpleStringProperty();
   private final StringProperty value = new SimpleStringProperty();

   public StringProperty description() {
      return this.description;
   }

   public StringProperty value() {
      return this.value;
   }

   public BikeTransferDetail(ObservableValue<String> description, String value) {
      this.description.bind(description);
      this.value.set(value);
   }
}
