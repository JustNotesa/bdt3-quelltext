package com.bosch.ebike.diagnostic.bdp.ui.view.configurationchange.request;

import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.BdVBox;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCallout;
import com.bosch.ebike.diagnostic.base.ui.control.checkbox.BdCheckbox;
import com.bosch.ebike.diagnostic.base.ui.control.labeltext.BdLabelText;
import com.bosch.ebike.diagnostic.base.ui.control.textarea.BdTextArea;
import javafx.beans.binding.Bindings;
import javafx.fxml.FXML;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ConfigurationChangeRequestView extends BdView<ConfigurationChangeRequestViewModel> {
   private static final Logger LOGGER = LoggerFactory.getLogger(ConfigurationChangeRequestView.class);
   public static final String CONFIGURATION_CHANGE_REQUEST_VIEW = "panConfigurationChangeRequest";
   public static final String TXT_HEADER = "txtHeader";
   public static final String TXT_DESCRIPTION = "txtDescription";
   public static final String CO_ERROR = "coError";
   public static final String REQUEST_DETAILS_TEXT_AREA = "requestDetailsTextArea";
   public static final String TXT_EMAIL_ADDRESS_LABEL = "txtEMailAddressLabel";
   public static final String BTN_ABORT = "btnAbort";
   public static final String BTN_SUBMIT = "btnSubmit";
   public static final String CHB_DISCLAIMER = "chbDisclaimer";
   @FXML
   private BdVBox panConfigurationChangeRequest;
   @FXML
   private BdText txtHeader;
   @FXML
   private BdText txtDescription;
   @FXML
   private BdCallout coError;
   @FXML
   private BdCallout coBikeValidationError;
   @FXML
   private BdCallout coBikeValidationWarning;
   @FXML
   private BdTextArea requestDetailsTextArea;
   @FXML
   private BdLabelText txtInternalReferenceLabel;
   @FXML
   private BdLabelText txtEMailAddressLabel;
   @FXML
   private BdLabelText txtEMailAddressOemLabel;
   @FXML
   private BdButton btnAbort;
   @FXML
   private BdButton btnSubmit;
   @FXML
   private BdCheckbox chbDisclaimer;

   @Override
   protected void doInitialize() {
      this.bindUi();
      this.registerButtonActions();
   }

   private void bindUi() {
      this.txtHeader.textProperty().bind(this.viewModel.getTextProperties().title());
      this.txtDescription.textProperty().bind(this.viewModel.getTextProperties().descriptionText());
      this.viewModel.errorCalloutProperty().assign(this.coError);
      this.viewModel.requestDetailsTextAreaProperty().assign(this.requestDetailsTextArea);
      this.viewModel.internalReferenceLabelTextProperty().assign(this.txtInternalReferenceLabel);
      this.viewModel.eMailAddressLabelTextProperty().assign(this.txtEMailAddressLabel);
      this.viewModel.eMailAddressOemLabelTextProperty().assign(this.txtEMailAddressOemLabel);
      this.viewModel.abortButtonProperty().assign(this.btnAbort);
      this.viewModel.submitButtonProperty().assign(this.btnSubmit);
      this.viewModel.getDisclaimerCheckboxProperty().assign(this.chbDisclaimer);
      this.viewModel.bikeValidationErrorCalloutProperty().assign(this.coBikeValidationError);
      this.viewModel.bikeValidationWarningCalloutProperty().assign(this.coBikeValidationWarning);
      this.panConfigurationChangeRequest.minWidthProperty().bind(Bindings.max(600, this.panConfigurationChangeRequest.computedMinWidthProperty()));
   }

   private void registerButtonActions() {
      this.btnAbort.setOnAction(event -> {
         LOGGER.info("Abort button clicked");
         this.viewModel.onAbortButtonClicked();
      });
      this.btnSubmit.setOnAction(event -> {
         LOGGER.info("Submit button clicked");
         this.viewModel.onSubmitButtonClicked();
      });
   }
}
