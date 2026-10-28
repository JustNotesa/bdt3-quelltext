package com.bosch.ebike.diagnostic.bdp.ui.bct.view.statusarea;

import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModuleModel;
import com.bosch.ebike.diagnostic.domain.bct.api.client.BctAddress.DataPoints.BbpDetails;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class BctStatusAreaModel extends BdModuleModel {
   private final StringProperty bbpProductName = new SimpleStringProperty();

   @Override
   public void startSubscriptions() {
      super.startSubscriptions();
      this.getParticipant().subscribeToDataPointAndRead(BbpDetails.INSTANCE, bbpDetails -> {
         if (bbpDetails != null && bbpDetails.getProductName() != null && !bbpDetails.getProductName().isEmpty()) {
            this.bbpProductName.set(bbpDetails.getProductName());
         } else {
            this.bbpProductName.set("");
         }
      });
   }

   public StringProperty getBbpProductName() {
      return this.bbpProductName;
   }
}
