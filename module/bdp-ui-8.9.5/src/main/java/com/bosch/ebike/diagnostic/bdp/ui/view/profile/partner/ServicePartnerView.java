package com.bosch.ebike.diagnostic.bdp.ui.view.profile.partner;

import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import javafx.fxml.FXML;

public class ServicePartnerView extends BdView<ServicePartnerViewModel> {
   public static final String SERVICE_PARTNER_VIEW = "servicePartnerView";
   public static final String TXT_TITLE = "txtTitle";
   public static final String TXT_VALUE = "txtValue";
   @FXML
   private BdText txtTitle;
   @FXML
   private BdText txtValue;

   @Override
   protected void doInitialize() {
      this.txtTitle.textProperty().bind(this.viewModel.textProperties().servicePartner());
      this.txtValue.textProperty().bind(this.viewModel.servicePartnerValueProperty());
   }
}
