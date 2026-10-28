package com.bosch.ebike.diagnostic.bdp.ui.view.proxysettings;

import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIconView;
import com.bosch.ebike.diagnostic.base.ui.control.labeltext.BdLabelText;
import com.bosch.ebike.diagnostic.base.ui.control.radiobutton.BdRadioButton;
import javafx.fxml.FXML;

public class ProxySettingsView extends BdView<ProxySettingsViewModel> {
   public static final String PROXY_SETTINGS_POPUP_VIEW = "proxySettingsPopupView";
   public static final String TXT_LABEL_ADDRESS = "txtLabelAddress";
   public static final String TXT_LABEL_PORT = "txtLabelPort";
   public static final String TXT_LABEL_USER = "txtLabelUser";
   public static final String TXT_LABEL_PASSWORD = "txtLabelPassword";
   public static final String RBTN_MANUAL_PROXY = "rbtnManualProxy";
   public static final String RBTN_NOPROXY = "rbtnNoProxy";
   public static final String RBTN_SYSTEM_PROXY = "rbtnSystemProxy";
   public static final String BTN_ACCEPT = "btnAccept";
   public static final String BTN_CANCEL = "btnCancel";
   public static final String ICO_CLOSE = "icoClose";
   public static final String LABEL_VALIDATION_ADDRESS_REGEX = ".+";
   public static final String LABEL_VALIDATION_PORT_REGEX = "^([0-9]+)$";
   private final BdText tooltipValidationPort = new BdText();
   private final BdText tooltipValidationAddress = new BdText();
   @FXML
   private BdIconView icoClose;
   @FXML
   private BdRadioButton rbtnNoProxy;
   @FXML
   private BdRadioButton rbtnManualProxy;
   @FXML
   private BdRadioButton rbtnSystemProxy;
   @FXML
   private BdButton btnCancel;
   @FXML
   private BdButton btnAccept;
   @FXML
   private BdLabel txtHeaderTitle;
   @FXML
   private BdText txtHeaderDescription;
   @FXML
   private BdLabelText txtLabelAddress;
   @FXML
   private BdLabelText txtLabelPort;
   @FXML
   private BdLabelText txtLabelUser;
   @FXML
   private BdLabelText txtLabelPassword;

   @Override
   protected void doInitialize() {
      this.initTexts();
      this.initProxyConfigurationPanel();
      this.initButtons();
      this.bindTooltips();
   }

   private void bindTooltips() {
      this.tooltipValidationPort.textProperty().bind(this.viewModel.getTextProperty().validationErrorPort());
      this.tooltipValidationAddress.textProperty().bind(this.viewModel.getTextProperty().validationErrorAddress());
   }

   private void initButtons() {
      this.btnAccept.setOnMouseClicked(event -> this.viewModel.onSaveClicked());
      this.btnCancel.setOnMouseClicked(event -> this.viewModel.onCancel());
      this.icoClose.setOnMouseClicked(event -> this.viewModel.onCancel());
   }

   private void initTexts() {
      this.txtHeaderTitle.textProperty().bind(this.viewModel.getTextProperty().popupHeader());
      this.txtHeaderDescription.textProperty().bind(this.viewModel.getTextProperty().popupDescription());
      this.initializeAndBindAddress();
      this.initializeAndBindPort();
      this.initializeAndBindUser();
      this.initializeAndBindPassword();
      this.btnAccept.labelTextProperty().bind(this.viewModel.getTextProperty().buttonAccept());
      this.btnCancel.labelTextProperty().bind(this.viewModel.getTextProperty().buttonCancel());
   }

   private void initProxySettings() {
      this.viewModel.readProxySettingsAndSetProperties();
   }

   private void initializeAndBindPassword() {
      this.txtLabelPassword.labelTextProperty().bind(this.viewModel.getTextProperty().labelPassword());
   }

   private void initializeAndBindUser() {
      this.txtLabelUser.labelTextProperty().bind(this.viewModel.getTextProperty().labelUser());
   }

   private void initializeAndBindPort() {
      this.txtLabelPort.labelTextProperty().bind(this.viewModel.getTextProperty().labelPort());
      this.txtLabelPort.textProperty().addListener((observable, oldValue, newValue) -> {
         this.txtLabelPort.errorContentProperty().set(null);
         if ((newValue == null || !this.txtLabelPort.textProperty().get().matches("^([0-9]+)$")) && !this.rbtnSystemProxy.isSelected()) {
            this.txtLabelPort.errorContentProperty().set(this.tooltipValidationPort);
         }
      });
   }

   private void initializeAndBindAddress() {
      this.txtLabelAddress.labelTextProperty().bind(this.viewModel.getTextProperty().labelAddress());
      this.txtLabelAddress.textProperty().addListener((observable, oldValue, newValue) -> {
         this.txtLabelAddress.errorContentProperty().set(null);
         if ((newValue == null || !this.txtLabelAddress.textProperty().get().matches(".+")) && !this.rbtnSystemProxy.isSelected()) {
            this.txtLabelAddress.errorContentProperty().set(this.tooltipValidationAddress);
         }
      });
   }

   private void initProxyConfigurationPanel() {
      this.viewModel.getManuelProxyRadioButtonProperty().assign(this.rbtnManualProxy);
      this.viewModel.getNoProxyRadioButtonProperty().assign(this.rbtnNoProxy);
      this.viewModel.getSystemProxyRadioButtonProperty().assign(this.rbtnSystemProxy);
      this.viewModel.getTextLabelAddressProperty().assign(this.txtLabelAddress);
      this.viewModel.getTextLabelPortProperty().assign(this.txtLabelPort);
      this.viewModel.getTextLabelUserProperty().assign(this.txtLabelUser);
      this.viewModel.getTextLabelPasswordProperty().assign(this.txtLabelPassword);
      this.initProxySettings();
   }
}
