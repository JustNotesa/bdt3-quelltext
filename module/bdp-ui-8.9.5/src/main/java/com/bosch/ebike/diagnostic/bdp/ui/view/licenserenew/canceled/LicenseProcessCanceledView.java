package com.bosch.ebike.diagnostic.bdp.ui.view.licenserenew.canceled;

import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import com.bosch.ebike.diagnostic.bdp.ui.view.licenserenew.LicenseRenewText;
import javafx.fxml.FXML;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LicenseProcessCanceledView extends BdView<LicenseProcessCanceledViewModel> {
   private static final Logger LOGGER = LoggerFactory.getLogger(LicenseProcessCanceledView.class);
   @FXML
   private BdLabel txtProcessCanceledHeader;
   @FXML
   private BdLabel txtProcessCanceled;
   @FXML
   private BdLabel txtUSBWarningCanceled;
   @FXML
   private BdLabel txtProcessCanceledMessage;
   @FXML
   private BdButton btnProcessCanceledCancel;
   @FXML
   private BdButton btnProcessCanceledTryAgain;

   @Override
   protected void doInitialize() {
      this.initViewElements();
      this.registerButtonActions();
   }

   private void initViewElements() {
      LicenseRenewText properties = this.viewModel.getProperties();
      this.txtProcessCanceledHeader.textProperty().bind(properties.processCanceledHeaderText());
      this.txtProcessCanceled.textProperty().bind(properties.processCanceledText());
      this.txtUSBWarningCanceled.textProperty().bind(properties.warningDongle());
      this.txtProcessCanceledMessage.textProperty().bind(properties.processCanceledInformationText());
      this.btnProcessCanceledCancel.labelTextProperty().bind(properties.buttonCancel());
      this.btnProcessCanceledTryAgain.labelTextProperty().bind(properties.buttonTryAgain());
   }

   private void registerButtonActions() {
      this.btnProcessCanceledTryAgain.setOnAction(event -> {
         LOGGER.info("TryAgain button clicked");
         this.viewModel.onTryAgainClicked();
      });
      this.btnProcessCanceledCancel.setOnAction(event -> {
         LOGGER.info("Cancel button clicked");
         this.viewModel.onCancelButtonClicked();
      });
   }
}
