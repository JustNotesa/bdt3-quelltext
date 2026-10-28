package com.bosch.ebike.diagnostic.bdp.ui.view.settings.basesettings;

import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.bdswitch.BdSwitch;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import com.bosch.ebike.diagnostic.base.ui.control.dropdown.BdDropDown;
import com.bosch.ebike.diagnostic.base.ui.control.labeltext.BdLabelText;
import com.bosch.ebike.diagnostic.base.ui.control.radiobutton.BdRadioButton;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextPropertyResolver;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.details.BdDetailsView;
import com.bosch.ebike.diagnostic.common.common.language.BdLanguage;
import com.bosch.ebike.diagnostic.common.common.settings.data.TemperatureUnit;
import com.bosch.ebike.diagnostic.common.common.settings.data.UnitSystem;
import com.google.inject.Inject;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Separator;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class BaseSettingsView extends BdView<BaseSettingsViewModel> {
   public static final String TXT_BASIC_SETTINGS = "txtBasicSettings";
   public static final String TXT_GENERAL = "txtGeneral";
   public static final String TXT_INTERNET_CONNECTION = "txtInternetConnection";
   public static final String BTN_CONNECTION_TEST = "btnConnectionTest";
   public static final String TXT_LAST_TEST = "txtLastTest";
   public static final String TXT_DATETIME = "txtDateTime";
   public static final String TXT_SUCCESSFUL_TEST = "txtSuccessfulTest";
   public static final String TXT_NOT_SUCCESSFUL_TEST = "txtNotSuccessfulTest";
   public static final String TXT_UPDATE_VERSION = "txtUpdateVersion";
   public static final String TXT_BOSCH_DIAGNOSTIC_TOOL = "txtBoschDiagnosticTool";
   public static final String TXT_ISSUE_FILE = "txtIssueFile";
   public static final String TXT_UPDATE_MANAGER = "txtUpdateManager";
   public static final String BOX_UPDATE_BDP = "updateBdpBox";
   public static final String SEPARATOR = "sepCertificateVersion";
   public static final String TXT_VERSION = "txtVersion";
   public static final String TXT_VERSION_NAME_LABEL = "txtVersionNameLabel";
   public static final String TXT_ISSUE_FILE_VERSION = "txtIssueFileVersion";
   public static final String TXT_DONGLE_ID_LBL = "HSMSerialNumber";
   public static final String TXT_DONGLE_ID_VAL = "HSMSerialNumberValue";
   public static final String TXT_DONGLE_VALID_LBL = "HSMExpirationDate";
   public static final String TXT_DONGLE_VALID_VAL = "HSMExpirationDateValue";
   public static final String BOX_CERTIFICATE = "certificateBox";
   public static final String BOX_CERTIFICATE_WARNING = "certificateWarningBox";
   public static final String TXT_CERTIFICATE_WARNING = "txtCertificateWarning";
   public static final String BTN_RENEW_CERT = "btnRenewCert";
   public static final String DRP_UNIT_OF_MEASURE = "drpUnitOfMeasure";
   public static final String DRP_TEMPERATURE = "drpTemperature";
   public static final String DRP_LANGUAGE = "drpLanguage";
   public static final String PAN_RECOMMEND_TOOL_RESTART = "panRecommendToolRestart";
   public static final String TXT_RECOMMEND_TOOL_RESTART = "txtRecommendToolRestart";
   public static final String SW_AUTOMATIC_OPTION = "swAutomaticOption";
   public static final String RBTN_NO_PROXY = "rbtnNoProxy";
   public static final String RBTN_SYSTEM_PROXY = "rbtnSystemProxy";
   public static final String RBTN_MANUEL_PROXY = "rbtnManuelProxy";
   public static final String TXT_ADDRESS = "txtAddress";
   public static final String TXT_PORT = "txtPort";
   public static final String TXT_USER = "txtUser";
   public static final String TXT_PASSWORD = "txtPassword";
   @FXML
   protected Node baseSettingsViewRoot;
   @FXML
   private BdText txtBasicSettings;
   @FXML
   private BdLabel txtGeneral;
   @FXML
   private BdText txtInternetConnection;
   @FXML
   private BdButton btnConnectionTest;
   @FXML
   private BdText txtLastTest;
   @FXML
   private BdText txtDateTime;
   @FXML
   private BdText txtPendingTest;
   @FXML
   private BdText txtSuccessfulTest;
   @FXML
   private BdText txtNotSuccessfulTest;
   @FXML
   private BdText txtUpdateVersion;
   @FXML
   private BdText txtVersion;
   @FXML
   private BdText txtBoschDiagnosticTool;
   @FXML
   private BdText txtIssueFile;
   @FXML
   private BdButton txtUpdateManager;
   @FXML
   private HBox updateBdpBox;
   @FXML
   private Separator sepCertificateVersion;
   @FXML
   private BdText txtVersionNameLabel;
   @FXML
   private BdText txtIssueFileVersion;
   @FXML
   private BdDetailsView securityModuleDetailsView;
   @FXML
   private VBox certificateBox;
   @FXML
   private HBox certificateWarningBox;
   @FXML
   private BdText txtCertificateWarning;
   @FXML
   private BdButton btnRenewCert;
   @FXML
   private BdDropDown<UnitSystem> drpUnitOfMeasure;
   @FXML
   private BdDropDown<TemperatureUnit> drpTemperature;
   @FXML
   private BdDropDown<BdLanguage> drpLanguage;
   @FXML
   private HBox panRecommendToolRestart;
   @FXML
   private BdLabel txtRecommendToolRestart;
   @FXML
   private BdSwitch swAutomaticOption;
   @FXML
   private BdRadioButton rbtnNoProxy;
   @FXML
   private BdRadioButton rbtnSystemProxy;
   @FXML
   private BdRadioButton rbtnManuelProxy;
   @FXML
   private VBox labelTextVBox;
   @FXML
   private BdLabelText txtAddress;
   @FXML
   private BdLabelText txtPort;
   @FXML
   private BdLabelText txtUser;
   @FXML
   private BdLabelText txtPassword;
   @Inject
   private BdPropertiesFactory propertiesFactory;

   @Override
   public void doInitialize() {
      BaseSettingsText textProperties = this.propertiesFactory.createTextProperties(BaseSettingsText.class);
      BaseSettingsText futureTextProperties = this.propertiesFactory
         .create(BaseSettingsText.class, new TextPropertyResolver(() -> this.viewModel.getLanguageProperty().valueProperty()));
      this.baseSettingsViewRoot.visibleProperty().bind(this.viewModel.visibleProperty());
      this.baseSettingsViewRoot.managedProperty().bind(this.viewModel.visibleProperty());
      this.txtBasicSettings.textProperty().bind(textProperties.basicSettings());
      this.initializeVersionAndCertificateSubPanel();
      this.initializeGeneralSettingsSubPanel(textProperties, futureTextProperties);
      this.initializeInternetConnectionSubPanel(textProperties);
      this.initializeVersionAndUpdatesSubPanel(textProperties);
      this.initializeProxyConfiguration();
   }

   private void initializeProxyConfiguration() {
      this.viewModel.getNoProxyRadioButtonProperty().assign(this.rbtnNoProxy);
      this.viewModel.getSystemProxyRadioButtonProperty().assign(this.rbtnSystemProxy);
      this.viewModel.getManuelProxyRadioButtonProperty().assign(this.rbtnManuelProxy);
   }

   protected void initializeVersionAndCertificateSubPanel() {
      this.bindCertificateVisibility();
      this.txtCertificateWarning.textProperty().bind(this.viewModel.remainingCertificateMessageProperty());
      this.certificateWarningBox.visibleProperty().bind(this.txtCertificateWarning.textProperty().isNotEmpty());
      this.certificateWarningBox.managedProperty().bind(this.certificateWarningBox.visibleProperty());
   }

   private void bindCertificateVisibility() {
      this.certificateBox.visibleProperty().bind(this.viewModel.getMayRenewCertificateProperty());
      this.certificateBox.managedProperty().bind(this.certificateBox.visibleProperty());
      this.sepCertificateVersion.visibleProperty().bind(this.certificateBox.visibleProperty());
      this.sepCertificateVersion.managedProperty().bind(this.certificateBox.visibleProperty());
   }

   private void initializeGeneralSettingsSubPanel(BaseSettingsText textProperties, BaseSettingsText futureTextProperties) {
      this.txtGeneral.textProperty().bind(textProperties.general());
      this.txtRecommendToolRestart.textProperty().bind(futureTextProperties.recommendToolRestart());
      this.viewModel.getUnitOfMeasureProperty().assign(this.drpUnitOfMeasure);
      this.viewModel.getTemperatureProperty().assign(this.drpTemperature);
      this.viewModel.getLanguageProperty().assign(this.drpLanguage);
      this.viewModel.getAutomaticOptionSwitchProperty().assign(this.swAutomaticOption);
      this.swAutomaticOption.visibleProperty().bind(this.viewModel.getIsIbdProperty());
      this.swAutomaticOption.managedProperty().bind(this.viewModel.getIsIbdProperty());
      this.panRecommendToolRestart.visibleProperty().bind(this.viewModel.recommendToolRestartPanelVisibleProperty());
      this.panRecommendToolRestart.managedProperty().bind(this.viewModel.recommendToolRestartPanelVisibleProperty());
   }

   private void initializeInternetConnectionSubPanel(BaseSettingsText textProperties) {
      this.txtInternetConnection.textProperty().bind(textProperties.internet());
      this.btnConnectionTest.labelTextProperty().bind(textProperties.connectionTest());
      this.txtLastTest.textProperty().bind(textProperties.lastTest());
      this.txtSuccessfulTest.textProperty().bind(this.viewModel.getConnectionTextProperty());
      this.txtSuccessfulTest.visibleProperty().bind(this.getViewModel().getTestResultProperty().isEqualTo(BaseSettingsViewModel.ConnectionTestResult.SUCCESS));
      this.txtSuccessfulTest.managedProperty().bind(this.txtSuccessfulTest.visibleProperty());
      this.txtPendingTest.textProperty().bind(this.viewModel.getConnectionTextProperty());
      this.txtPendingTest
         .visibleProperty()
         .bind(this.getViewModel().getTestResultProperty().isEqualTo(BaseSettingsViewModel.ConnectionTestResult.TEST_IN_PROGRESS));
      this.txtPendingTest.managedProperty().bind(this.txtPendingTest.visibleProperty());
      this.txtNotSuccessfulTest.textProperty().bind(this.viewModel.getConnectionTextProperty());
      this.txtNotSuccessfulTest.visibleProperty().bind(this.txtSuccessfulTest.visibleProperty().not().and(this.txtPendingTest.visibleProperty().not()));
      this.txtNotSuccessfulTest.managedProperty().bind(this.txtNotSuccessfulTest.visibleProperty());
      this.txtDateTime.textProperty().bind(this.viewModel.getDateTimeProperty());
      this.labelTextVBox.disableProperty().bind(this.viewModel.getManuelProxyRadioButtonProperty().selectedProperty().not());
      this.viewModel.getProxyAddressNameProperty().assign(this.txtAddress);
      this.viewModel.getProxyPortNameProperty().assign(this.txtPort);
      this.viewModel.getProxyUserNameProperty().assign(this.txtUser);
      this.viewModel.getProxyPasswordProperty().assign(this.txtPassword);
      this.btnConnectionTest.setOnAction(e -> this.viewModel.performConnectionTest());
   }

   private void initializeVersionAndUpdatesSubPanel(BaseSettingsText textProperties) {
      this.securityModuleDetailsView.detailBundlesProperty().bind(this.viewModel.securityModuleDetailBundlesProperty());
      this.viewModel.getRenewCertificateButtonProperty().assign(this.btnRenewCert);
      this.txtVersion.textProperty().bind(textProperties.version());
      this.txtBoschDiagnosticTool.textProperty().bind(textProperties.boschDiagnose());
      this.txtIssueFile.textProperty().bind(textProperties.issueTexts());
      this.txtVersionNameLabel.textProperty().bind(this.viewModel.getVersionNameProperty());
      this.txtIssueFileVersion.textProperty().bind(this.viewModel.getIssueFileVersionNameProperty());
      this.txtUpdateVersion.textProperty().bind(this.viewModel.versionAndUpdateProperty());
      this.viewModel.getUpdateToolButtonProperty().assign(this.txtUpdateManager);
   }
}
