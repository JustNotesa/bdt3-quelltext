package com.bosch.ebike.diagnostic.bdp.ui.view.bikeconfiguration;

import de.saxsys.mvvmfx.ViewModel;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class CustomerTileViewModel implements ViewModel {
   private final StringProperty lblCustomer = new SimpleStringProperty("Kunde");
   private final StringProperty txtCustomer = new SimpleStringProperty("Karl Dall");

   public StringProperty getLblCustomer() {
      return this.lblCustomer;
   }

   public StringProperty getTxtCustomer() {
      return this.txtCustomer;
   }
}
