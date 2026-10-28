package com.bosch.ebike.diagnostic.bdp.ui.view.licenserenew.donglestolen;

import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import com.bosch.ebike.diagnostic.bdp.ui.view.licenserenew.LicenseRenewText;
import javafx.fxml.FXML;

public class DongleStolenView extends BdView<DongleStolenViewModel> {
   @FXML
   private BdLabel txtProcessFailedHeader;
   @FXML
   private BdLabel lblProcessFailedMessage;
   @FXML
   private BdButton btnClose;

   @Override
   protected void doInitialize() {
      this.initText();
      this.btnClose.setOnAction(event -> this.viewModel.onCloseButtonClicked());
   }

   private void initText() {
      LicenseRenewText licenseRenewText = this.viewModel.getLicenseRenewText();
      this.txtProcessFailedHeader.textProperty().bind(licenseRenewText.processFailedHeaderText());
      this.lblProcessFailedMessage.textProperty().bind(licenseRenewText.processFailedDongleStolenText());
      this.btnClose.labelTextProperty().bind(licenseRenewText.buttonOk());
      this.btnClose.visibleProperty().set(true);
      this.btnClose.managedProperty().bind(this.btnClose.visibleProperty());
   }
}
