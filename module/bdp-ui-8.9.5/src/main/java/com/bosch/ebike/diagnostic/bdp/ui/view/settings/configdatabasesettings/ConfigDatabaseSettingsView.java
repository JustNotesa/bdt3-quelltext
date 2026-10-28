package com.bosch.ebike.diagnostic.bdp.ui.view.settings.configdatabasesettings;

import com.bosch.ebike.diagnostic.base.domain.framework.util.FileTools;
import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.bdswitch.BdSwitch;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import com.bosch.ebike.diagnostic.base.ui.control.dropdown.BdDropDown;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.control.labeltext.BdLabelText;
import com.bosch.ebike.diagnostic.base.ui.control.labeltext.BdLabelTextProperty;
import com.bosch.ebike.diagnostic.base.ui.style.BdBackgroundType;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.spinner.BdSpinner;
import com.bosch.ebike.diagnostic.common.common.datamodel.db.DatabaseDialect;
import com.bosch.ebike.diagnostic.common.common.datamodel.db.DatabaseFlavour;
import com.google.inject.Inject;
import java.io.File;
import javafx.fxml.FXML;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.DirectoryChooser;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ConfigDatabaseSettingsView extends BdView<ConfigDatabaseSettingsViewModel> {
   private static final Logger LOGGER = LoggerFactory.getLogger(ConfigDatabaseSettingsView.class);
   @FXML
   private VBox lstConfigDatabaseSettingsView;
   @FXML
   private BdText txtDatabaseServerTitle;
   @FXML
   private BdText txtPanelTitle;
   @FXML
   private BdSwitch swUseDatabaseServer;
   @FXML
   public BdDropDown<DatabaseFlavour> databaseFlavour;
   @FXML
   public BdDropDown<DatabaseDialect> databaseDialect;
   @FXML
   private BdLabelText lblTxtConnectionData;
   @FXML
   private BdLabelText lblTxtUser;
   @FXML
   private BdLabelText lblTxtPassword;
   @FXML
   private BdButton btnCheckServerConnection;
   @FXML
   private BdText txtLastServerResponse;
   @FXML
   private BdText dateTimeLabel;
   @FXML
   private BdText notSuccessfulTestBdText;
   @FXML
   private BdText successfulTestBdText;
   @FXML
   private VBox databaseServerTile;
   @FXML
   private HBox checkServerConnectionContainer;
   @FXML
   private BdSwitch swKeepManufacturerLogInDb;
   @FXML
   private BdLabel txtSwitchKeepManufacturerLogInDb;
   @Inject
   protected DirectoryChooser directoryChooser;
   @FXML
   private BdLabel txtRestartRequired;
   @FXML
   private BdText txtTitleLocalDatabase;
   @FXML
   private BdLabelText txtFolderPath;
   @FXML
   private BdSwitch swAutomaticallyBackupDb;
   @FXML
   private BdLabelText txtBackupPath;
   @FXML
   private BdSpinner<Integer> spnMaxBackupCount;

   @Override
   public void doInitialize() {
      this.txtPanelTitle.textProperty().bind(this.viewModel.getConfigDatabaseSettingsTexts().txtTitleConfigDatabase());
      this.initializeLocalDatabaseSettings();
      this.initializeDatabaseServerSettings();
      this.lstConfigDatabaseSettingsView.visibleProperty().bind(this.viewModel.visibleProperty());
      this.lstConfigDatabaseSettingsView.managedProperty().bind(this.viewModel.visibleProperty());
   }

   private void initializeLocalDatabaseSettings() {
      this.txtRestartRequired.textProperty().bind(this.viewModel.getConfigDatabaseSettingsTexts().txtRestartRequiredForLocalDatabase());
      this.txtRestartRequired.setPreferNoWordSplit(false);
      this.txtTitleLocalDatabase.textProperty().bind(this.viewModel.getConfigDatabaseSettingsTexts().txtTitleLocalDatabase());
      this.configureFolderTextField(this.txtFolderPath, this.viewModel.getLblLocalDatabaseLocationProperty());
      this.configureFolderTextField(this.txtBackupPath, this.viewModel.getLblLocalDatabaseBackupLocationProperty());
      this.viewModel.getSwitchAutomaticallyBackupDb().assign(this.swAutomaticallyBackupDb);
      this.spnMaxBackupCount.setSpinnerValueFactory(this.viewModel.spnMaxBackupCountValueFactory());
      this.viewModel.getMaxBackupCount().assign(this.spnMaxBackupCount);
   }

   private void configureFolderTextField(BdLabelText textField, BdLabelTextProperty vmProperty) {
      vmProperty.assign(textField);
      textField.getTooltipImpl().getTooltip().textProperty().bind(textField.textProperty());
      textField.setButton(BdIcon.FOLDER_OPEN, () -> {
         this.setInitialDirectoryPath(textField.textProperty().get());
         File databaseFileLocation = this.directoryChooser.showDialog(textField.getScene().getWindow());
         if (databaseFileLocation != null) {
            vmProperty.textProperty().set(databaseFileLocation.getAbsolutePath());
         } else {
            LOGGER.info("Log file directory is null");
         }
      });
      textField.getTextField().disableProperty().set(true);
   }

   private void setInitialDirectoryPath(String path) {
      if (FileTools.validateDirectoryPath(path)) {
         this.directoryChooser.setInitialDirectory(new File(path));
      } else {
         LOGGER.error("Initial log path was not valid, correcting to documents...");
         this.setInitialDirectoryPath(this.viewModel.getDocumentsPath().toAbsolutePath().toString());
      }
   }

   private void initializeDatabaseServerSettings() {
      this.txtDatabaseServerTitle.textProperty().bind(this.viewModel.getConfigDatabaseSettingsTexts().txtDatabaseServer());
      this.viewModel.switchUseDatabaseServerProperty().labelTextProperty().bind(this.viewModel.getConfigDatabaseSettingsTexts().txtUseDatabaseServer());
      this.lblTxtConnectionData.backgroundTypeProperty().set(BdBackgroundType.SECONDARY);
      this.lblTxtUser.backgroundTypeProperty().set(BdBackgroundType.SECONDARY);
      this.lblTxtPassword.backgroundTypeProperty().set(BdBackgroundType.SECONDARY);
      this.viewModel.getLblTxtConnectionDataProperty().assign(this.lblTxtConnectionData);
      this.viewModel.getLblTxtUserProperty().assign(this.lblTxtUser);
      this.viewModel.getLblTxtPasswordProperty().assign(this.lblTxtPassword);
      this.viewModel.getDatabaseFlavourDropDownProperty().assign(this.databaseFlavour);
      this.viewModel.getDatabaseDialectDropDownProperty().assign(this.databaseDialect);
      this.btnCheckServerConnection.labelTextProperty().bind(this.viewModel.getConfigDatabaseSettingsTexts().txtCheckServerConnection());
      this.checkServerConnectionContainer.disableProperty().bind(this.viewModel.switchUseDatabaseServerProperty().selectedProperty().not());
      this.btnCheckServerConnection.setOnMouseClicked(e -> this.viewModel.performConnectionTest());
      this.txtLastServerResponse.textProperty().bind(this.viewModel.getConfigDatabaseSettingsTexts().txtLastResponse());
      this.dateTimeLabel.textProperty().bind(this.viewModel.getDateTimeProperty());
      this.successfulTestBdText.textProperty().bind(this.viewModel.getConfigDatabaseSettingsTexts().txtConnectionTestSuccessful());
      this.successfulTestBdText.visibleProperty().bind(this.viewModel.getTestResultProperty().and(this.viewModel.getDateTimeProperty().isNotEmpty()));
      this.successfulTestBdText.managedProperty().bind(this.viewModel.getTestResultProperty().and(this.viewModel.getDateTimeProperty().isNotEmpty()));
      this.notSuccessfulTestBdText.textProperty().bind(this.viewModel.getConfigDatabaseSettingsTexts().txtConnectionTestFailed());
      this.notSuccessfulTestBdText.visibleProperty().bind(this.viewModel.getTestResultProperty().not().and(this.viewModel.getDateTimeProperty().isNotEmpty()));
      this.notSuccessfulTestBdText.managedProperty().bind(this.viewModel.getTestResultProperty().not().and(this.viewModel.getDateTimeProperty().isNotEmpty()));
      this.viewModel.switchKeepManufacturerLogInDb().assign(this.swKeepManufacturerLogInDb);
      this.databaseServerTile.visibleProperty().bind(this.viewModel.getDatabaseServerTileVisibility());
      this.databaseServerTile.managedProperty().bind(this.viewModel.getDatabaseServerTileVisibility());
      this.viewModel.switchUseDatabaseServerProperty().assign(this.swUseDatabaseServer);
      this.viewModel.getTxtSwitchKeepManufacturerLogInDb().assign(this.txtSwitchKeepManufacturerLogInDb);
   }
}
