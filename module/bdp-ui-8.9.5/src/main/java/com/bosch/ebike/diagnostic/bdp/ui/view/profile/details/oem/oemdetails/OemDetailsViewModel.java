package com.bosch.ebike.diagnostic.bdp.ui.view.profile.details.oem.oemdetails;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.control.list.BdListProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.FXCollections;

public class OemDetailsViewModel implements BdViewModel {
   private final StringProperty manufacturerDetailsValue = new SimpleStringProperty();
   private final BdListProperty brands = new BdListProperty();

   public OemDetailsViewModel() {
      this.brands.itemsProperty().set(FXCollections.observableArrayList());
   }

   public StringProperty getManufacturerDetailsValueProperty() {
      return this.manufacturerDetailsValue;
   }

   public BdListProperty getBrandsProperty() {
      return this.brands;
   }
}
