package com.bosch.ebike.diagnostic.bdp.ui.view.licenserenew.failed;

import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import com.bosch.ebike.diagnostic.bdp.ui.view.licenserenew.LicenseRenewText;
import javafx.fxml.FXML;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LicenseProcessFailedView extends BdView<LicenseProcessFailedViewModel> {
   private static final Logger LOGGER = LoggerFactory.getLogger(LicenseProcessFailedView.class);
   @FXML
   private BdLabel txtProcessFailedHeader;
   @FXML
   private BdLabel txtProcessFailed;
   @FXML
   private BdLabel txtUSBWarningFailed;
   @FXML
   private BdLabel txtProcessFailedMessage;
   @FXML
   private BdButton btnProcessFailedCancel;
   @FXML
   private BdButton btnProcessFailedTryAgain;

   @Override
   protected void doInitialize() {
      this.initText();
      this.registerButtonActions();
   }

   private void initText() {
      LicenseRenewText properties = this.viewModel.getProperties();
      this.txtProcessFailedHeader.textProperty().bind(properties.processFailedHeaderText());
      this.txtProcessFailed.textProperty().bind(properties.processFailedText());
      this.txtUSBWarningFailed.textProperty().bind(properties.warningDongle());
      this.txtProcessFailedMessage.textProperty().bind(properties.processFailedInformation());
      this.btnProcessFailedCancel.labelTextProperty().bind(properties.buttonCancel());
      this.btnProcessFailedTryAgain.labelTextProperty().bind(properties.buttonTryAgain());
   }

   private void registerButtonActions() {
      this.btnProcessFailedTryAgain.setOnAction(event -> {
         LOGGER.info("TryAgain button clicked");
         this.viewModel.onTryAgainClicked();
      });
      this.btnProcessFailedCancel.setOnAction(event -> {
         LOGGER.info("Cancel button clicked");
         this.viewModel.onCancelButtonClicked();
      });
   }
}
