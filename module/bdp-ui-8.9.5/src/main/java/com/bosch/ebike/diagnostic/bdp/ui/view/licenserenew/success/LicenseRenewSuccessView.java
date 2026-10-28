package com.bosch.ebike.diagnostic.bdp.ui.view.licenserenew.success;

import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import com.bosch.ebike.diagnostic.bdp.ui.view.licenserenew.LicenseRenewText;
import javafx.fxml.FXML;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LicenseRenewSuccessView extends BdView<LicenseRenewSuccessViewModel> {
   private static final Logger LOGGER = LoggerFactory.getLogger(LicenseRenewSuccessView.class);
   @FXML
   private BdLabel txtLicenseSuccessHeader;
   @FXML
   private BdButton btnLicenseSuccessOk;

   @Override
   protected void doInitialize() {
      this.initText();
      this.registerButtonActions();
   }

   private void initText() {
      LicenseRenewText properties = this.viewModel.getProperties();
      this.txtLicenseSuccessHeader.textProperty().bind(properties.processLicenseSuccessHeaderText());
      this.btnLicenseSuccessOk.labelTextProperty().bind(properties.buttonOk());
   }

   private void registerButtonActions() {
      this.btnLicenseSuccessOk.setOnAction(event -> {
         LOGGER.info("Ok button clicked");
         this.viewModel.onOkButtonClicked();
      });
   }
}
