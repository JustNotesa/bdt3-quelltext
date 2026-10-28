package com.bosch.ebike.diagnostic.bdp.ui.view.configurationchange.success;

import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.BooleanBinding;
import javafx.beans.binding.StringBinding;
import javafx.fxml.FXML;
import javafx.scene.input.Clipboard;
import javafx.scene.input.ClipboardContent;

public class ConfigurationChangeTransmissionSuccessView extends BdView<ConfigurationChangeTransmissionSuccessViewModel> {
   public static final String CONFIGRUATION_CHANGE_TRANSMISSION_SUCCESS_VIEW = "configurationChangeTransmissionSuccessView";
   public static final String TXT_HEADER = "txtHeader";
   public static final String TXT_EMAIL = "txtEmailIsSentTo";
   public static final String TXT_EMAIL_ADDRESS = "txtEmailAddress";
   public static final String TXT_CONTACT_OEM_SERVICE_ID_IS = "txtContactOemServiceIdIs";
   public static final String TXT_SERVICE_ID = "txtServiceId";
   public static final String BTN_CLOSE = "btnClose";
   public static final String BTN_COPY = "btnCopy";
   @FXML
   private BdText txtHeader;
   @FXML
   private BdText txtEmailIsSentTo;
   @FXML
   private BdText txtEmailAddress;
   @FXML
   private BdText txtContactOemServiceIdIs;
   @FXML
   private BdText txtServiceId;
   @FXML
   private BdButton btnClose;
   @FXML
   private BdButton btnCopy;

   @Override
   protected void doInitialize() {
      this.bindTexts();
      this.registerButtonActions();
   }

   private void bindTexts() {
      this.txtHeader.textProperty().bind(this.viewModel.getTextProperties().title());
      BooleanBinding multipleEmails = this.viewModel.emailAddressesProperty().sizeProperty().greaterThan(1);
      StringBinding emailSummaryText = Bindings.when(multipleEmails)
         .then(this.viewModel.getTextProperties().eMailIsSentToMultiple())
         .otherwise(this.viewModel.getTextProperties().eMailIsSentTo());
      this.txtEmailIsSentTo.textProperty().bind(emailSummaryText);
      this.txtEmailAddress.textProperty().bind(this.viewModel.eMailAddressTextProperty());
      this.txtContactOemServiceIdIs.textProperty().bind(this.viewModel.getTextProperties().contactOemServiceIdIs());
      this.txtServiceId.textProperty().bind(this.viewModel.serviceCaseIdTextProperty());
   }

   private void registerButtonActions() {
      this.viewModel.copyButtonProperty().setOnAction(event -> this.copyCaseIdToClipboard());
      this.viewModel.copyButtonProperty().assign(this.btnCopy);
      this.viewModel.closeButtonProperty().assign(this.btnClose);
   }

   private void copyCaseIdToClipboard() {
      Clipboard clipboard = Clipboard.getSystemClipboard();
      ClipboardContent content = new ClipboardContent();
      content.putString(this.viewModel.serviceCaseIdTextProperty().get());
      clipboard.setContent(content);
   }
}
