package com.bosch.ebike.diagnostic.bdp.ui.service.productname;

import com.google.inject.Inject;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.value.ObservableStringValue;
import org.jetbrains.annotations.NotNull;

class NoDiagnosableProductNameService implements ProductNameService {
   final SimpleStringProperty productName = new SimpleStringProperty("");

   @Inject
   private NoDiagnosableProductNameService() {
   }

   @Override
   public void startSubscriptions() {
   }

   @Override
   public void stopSubscriptions() {
   }

   @Override
   public ObservableStringValue productName() {
      return this.productName;
   }

   @NotNull
   @Override
   public String getProductNameForReport() {
      return "";
   }

   interface Provider {
      NoDiagnosableProductNameService get();
   }
}
