package com.bosch.ebike.diagnostic.bdp.ui.service.productname;

import javafx.beans.value.ObservableStringValue;
import org.springframework.lang.NonNull;

public interface ProductNameService {
   void startSubscriptions();

   void stopSubscriptions();

   ObservableStringValue productName();

   @NonNull
   String getProductNameForReport();
}
