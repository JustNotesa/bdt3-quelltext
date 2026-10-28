package com.bosch.ebike.diagnostic.bdp.ui.view.biketransfer.data;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class BikeTransferDetails {
   private final StringProperty heading = new SimpleStringProperty();
   private final ObservableList<BikeTransferDetail> details = FXCollections.observableArrayList();

   public StringProperty heading() {
      return this.heading;
   }

   public ObservableList<BikeTransferDetail> details() {
      return this.details;
   }

   public BikeTransferDetails(ObservableValue<String> heading) {
      this.heading.bind(heading);
   }
}
