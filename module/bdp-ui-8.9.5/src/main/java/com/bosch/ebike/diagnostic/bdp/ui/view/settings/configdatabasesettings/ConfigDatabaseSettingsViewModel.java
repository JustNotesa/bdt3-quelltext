package com.bosch.ebike.diagnostic.bdp.ui.view.settings.configdatabasesettings;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Filesystem.Methods.Database;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Filesystem.Methods.Documents;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.DbConf;
import com.bosch.ebike.diagnostic.base.ui.control.dropdown.BdDropDownProperty;
import com.bosch.ebike.diagnostic.base.ui.control.labeltext.BdLabelPasswordTextProperty;
import com.bosch.ebike.diagnostic.base.ui.control.labeltext.BdLabelTextProperty;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.EnumProperties;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.listener.ReadableChangeListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.property.BdLabelProperty;
import com.bosch.ebike.diagnostic.base.ui.property.BdSwitchProperty;
import com.bosch.ebike.diagnostic.base.ui.style.BdBackgroundType;
import com.bosch.ebike.diagnostic.base.ui.style.LanguageWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.spinner.BdSpinnerProperty;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.spinner.BdSpinnerValueFactory.IntegerSpinnerValueFactory;
import com.bosch.ebike.diagnostic.bdp.ui.view.settings.SubSettingsViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.settings.basesettings.BaseSettingsText;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.datamodel.db.DatabaseDialect;
import com.bosch.ebike.diagnostic.common.common.datamodel.db.DatabaseFlavour;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.domain.credentialmanager.CredentialManager;
import com.bosch.ebike.diagnostic.domain.credentialmanager.Credentials;
import com.bosch.ebike.diagnostic.domain.persistence.database.DatabaseParticipant;
import com.google.common.base.Strings;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import javafx.beans.InvalidationListener;
import javafx.beans.binding.BooleanBinding;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.FXCollections;
import javax.inject.Inject;
import kotlin.Pair;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ConfigDatabaseSettingsViewModel extends SubSettingsViewModel {
   @Inject
   private CredentialManager credentialManager;
   @Inject
   private Settings settings;
   @Inject
   private Bus bus;
   @Inject
   private LanguageWrapper language;
   private static final Logger LOGGER = LoggerFactory.getLogger(ConfigDatabaseSettingsViewModel.class);
   private final BdPropertiesFactory propertiesFactory;
   private ConfigDatabaseSettingsTexts configDatabaseSettingsTexts;
   private BaseSettingsText baseSettingsText;
   private BooleanProperty databaseServerTileVisibility;
   private final BdDropDownProperty<DatabaseFlavour> databaseFlavourDropDownProperty = new BdDropDownProperty<>();
   private final BdDropDownProperty<DatabaseDialect> databaseDialectDropDownProperty = new BdDropDownProperty<>();
   private final BdLabelTextProperty lblTxtConnectionDataProperty = new BdLabelTextProperty();
   private final BdLabelTextProperty lblTxtUserProperty = new BdLabelTextProperty();
   private final BdLabelPasswordTextProperty lblTxtPasswordProperty = new BdLabelPasswordTextProperty();
   private final StringProperty dateTimeProperty = new SimpleStringProperty();
   private final BooleanProperty testResultProperty = new SimpleBooleanProperty(false);
   private final BdSwitchProperty switchUseDatabaseServer = new BdSwitchProperty(false);
   private final BdSwitchProperty switchKeepManufacturerLogInDb = new BdSwitchProperty(false);
   private final BdLabelProperty txtSwitchKeepManufacturerLogInDb = new BdLabelProperty();
   private final BooleanProperty isDatabaseServerUsed = new SimpleBooleanProperty(false);
   private final BdLabelTextProperty lblLocalDatabaseLocationProperty = new BdLabelTextProperty();
   private final BdLabelTextProperty lblLocalDatabaseBackupLocationProperty = new BdLabelTextProperty();
   private ConfigDatabaseSettingsViewModel.DatabaseFlavourProperties databaseFlavourProperties;
   private ConfigDatabaseSettingsViewModel.DatabaseDialectProperties databaseDialectProperties;
   private final BdSwitchProperty switchAutomaticallyBackupDb = new BdSwitchProperty();
   private final BdSpinnerProperty<Integer> maxBackupCount = new BdSpinnerProperty<>();
   private final IntegerSpinnerValueFactory spnMaxBackupCountValueFactory;
   private BooleanBinding whenDataBaseServerAndDbDialectIsNull;
   private BooleanBinding whenLocalDataBaseAndFilePathIsEmpty;
   private BooleanBinding maxBackupCountInvalid;

   @Inject
   public ConfigDatabaseSettingsViewModel(BdPropertiesFactory propertiesFactory) {
      this.spnMaxBackupCountValueFactory = new IntegerSpinnerValueFactory(1, 5, 5, 1, this.language);
      this.propertiesFactory = propertiesFactory;
   }

   @Override
   public void init() {
      this.configDatabaseSettingsTexts = this.propertiesFactory.createTextProperties(ConfigDatabaseSettingsTexts.class);
      this.baseSettingsText = this.propertiesFactory.createTextProperties(BaseSettingsText.class);
      this.databaseFlavourProperties = this.propertiesFactory.create(ConfigDatabaseSettingsViewModel.DatabaseFlavourProperties.class);
      this.databaseDialectProperties = this.propertiesFactory.create(ConfigDatabaseSettingsViewModel.DatabaseDialectProperties.class);
      this.initializeLocalDatabaseSettings();
      this.initializeDatabaseServerSettings();
      this.initDropDowns();
      this.whenDataBaseServerAndDbDialectIsNull = this.switchUseDatabaseServer
         .selectedProperty()
         .and(this.databaseDialectDropDownProperty.valueProperty().isNull());
      this.whenLocalDataBaseAndFilePathIsEmpty = this.switchUseDatabaseServer
         .selectedProperty()
         .not()
         .and(this.lblLocalDatabaseLocationProperty.textProperty().isEmpty());
      this.maxBackupCountInvalid = this.switchUseDatabaseServer.selectedProperty().not().and(this.maxBackupCount.validValueProperty().not());
      this.hasInvalidValuesProperty()
         .bind(this.whenDataBaseServerAndDbDialectIsNull.or(this.whenLocalDataBaseAndFilePathIsEmpty).or(this.maxBackupCountInvalid));
      ListenerHandle.createReadableFor(this.whenDataBaseServerAndDbDialectIsNull, this::handleWhenDataBaseServerAndDbDialectIsNullChanged).readAndSubscribe();
      ListenerHandle.createReadableFor(this.whenLocalDataBaseAndFilePathIsEmpty, this::handleWhenLocalDataBaseAndFilePathisEmptyChanged).readAndSubscribe();
      ListenerHandle.createReadableFor(this.maxBackupCountInvalid, this::handleWHenMaxBackupCountInvalidChanged).readAndSubscribe();
      this.loadStoredData();
   }

   private void handleWhenDataBaseServerAndDbDialectIsNullChanged(boolean dialectIsNull) {
      if (dialectIsNull) {
         this.databaseDialectDropDownProperty.errorTextProperty().bind(this.configDatabaseSettingsTexts.txtDialectMustBeSelected());
      } else {
         this.databaseDialectDropDownProperty.errorTextProperty().unbind();
         this.databaseDialectDropDownProperty.errorTextProperty().set(null);
      }
   }

   private void handleWhenLocalDataBaseAndFilePathisEmptyChanged(boolean pathIsEmpty) {
      if (pathIsEmpty) {
         this.lblLocalDatabaseLocationProperty.errorTextProperty().bind(this.configDatabaseSettingsTexts.txtPathMustBeSelected());
      } else {
         this.lblLocalDatabaseLocationProperty.errorTextProperty().unbind();
         this.lblLocalDatabaseLocationProperty.errorTextProperty().set(null);
      }
   }

   private void handleWHenMaxBackupCountInvalidChanged(boolean invalid) {
      if (invalid) {
         this.maxBackupCount.errorTextProperty().bind(this.configDatabaseSettingsTexts.maximumBackupCountError());
      } else {
         this.maxBackupCount.errorTextProperty().unbind();
         this.maxBackupCount.errorTextProperty().set(null);
      }
   }

   private void initializeDatabaseServerSettings() {
      this.lblTxtConnectionDataProperty.labelTextProperty().bind(this.configDatabaseSettingsTexts.txtConnectionData());
      this.lblTxtUserProperty.labelTextProperty().bind(this.configDatabaseSettingsTexts.txtUser());
      this.lblTxtPasswordProperty.labelTextProperty().bind(this.configDatabaseSettingsTexts.txtPassword());
      this.databaseServerTileVisibility = new SimpleBooleanProperty(this.isDbSettingsUIEnabled());
      ReadableChangeListenerHandle<Boolean> bdSwitchChangeListenerHandle = ListenerHandle.createReadableFor(
            this.switchUseDatabaseServer.selectedProperty(), this::databaseServerSelected
         )
         .subscribe();
      ListenerHandle.<Boolean>createReadableFor(this.databaseServerTileVisibility, serverTileVisible -> {
         if (!Boolean.TRUE.equals(serverTileVisible)) {
            this.databaseServerSelected(false);
         } else {
            bdSwitchChangeListenerHandle.read();
         }
      }).readAndSubscribe();
      InvalidationListener dbConnectionStringValidator = observable -> {
         String connectionString = this.getLblTxtConnectionDataProperty().textProperty().get();
         DatabaseDialect dialect = this.getDatabaseDialectDropDownProperty().valueProperty().get();
         if (dialect != null && connectionString != null && !connectionString.startsWith(dialect.getParent().getConnectionStringPrefix())) {
            this.getLblTxtConnectionDataProperty().getValidationImpl().warningTextProperty().bind(this.baseSettingsText.databaseUrlHint());
         } else {
            this.getLblTxtConnectionDataProperty().getValidationImpl().warningTextProperty().unbind();
            this.getLblTxtConnectionDataProperty().getValidationImpl().warningTextProperty().set(null);
         }
      };
      this.getLblTxtConnectionDataProperty().textProperty().addListener(dbConnectionStringValidator);
      this.getDatabaseDialectDropDownProperty().valueProperty().addListener(dbConnectionStringValidator);
      this.initSwitchKeepManufacturerLogInDb();
   }

   private void initSwitchKeepManufacturerLogInDb() {
      this.switchKeepManufacturerLogInDb().disableProperty().bind(this.switchUseDatabaseServerProperty().selectedProperty().not());
      this.getTxtSwitchKeepManufacturerLogInDb().textProperty().bind(this.configDatabaseSettingsTexts.keepManufacturerLogInDb());
      this.switchKeepManufacturerLogInDb().selectedProperty().set(this.settings.get(Setting.ManufactureLogKeepFullyExportedEntriesInDb));
   }

   private void initDropDowns() {
      this.databaseFlavourDropDownProperty.labelTextProperty().bind(this.baseSettingsText.databaseFlavour());
      this.databaseFlavourDropDownProperty.itemsProperty().set(FXCollections.observableArrayList(DatabaseFlavour.values()));
      this.databaseFlavourDropDownProperty.setItemTranslator(this.databaseFlavourProperties::translate);
      this.databaseFlavourDropDownProperty.disableProperty().bind(this.switchUseDatabaseServerProperty().selectedProperty().not());
      this.databaseDialectDropDownProperty.labelTextProperty().bind(this.baseSettingsText.databaseDialect());
      this.databaseDialectDropDownProperty.itemsProperty().set(FXCollections.observableArrayList());
      this.databaseDialectDropDownProperty.setItemTranslator(this.databaseDialectProperties::translate);
      this.databaseDialectDropDownProperty.disableProperty().bind(this.switchUseDatabaseServerProperty().selectedProperty().not());
      this.databaseFlavourDropDownProperty
         .valueProperty()
         .addListener(
            (observable, oldValue, newValue) -> {
               this.databaseDialectDropDownProperty.valueProperty().set(null);
               if (newValue == null) {
                  this.databaseDialectDropDownProperty.itemsProperty().get().clear();
               } else {
                  this.databaseDialectDropDownProperty
                     .itemsProperty()
                     .get()
                     .setAll(Arrays.stream(DatabaseDialect.values()).filter(it -> it.getParent() == newValue).toList());
               }
            }
         );
   }

   protected boolean isDbSettingsUIEnabled() {
      return this.settings.get(Setting.DatabaseSettingsUiEnabled);
   }

   protected void loadStoredData() {
      this.loadUseDatabaseServerState();
      if (!this.unsafeCleartextCredentialsAreUsed()) {
         this.loadDbCredentials();
      }

      this.loadConnectionData();
      this.loadKeepManufactureLogsInDb();
      this.loadBackupSettings();
   }

   private boolean unsafeCleartextCredentialsAreUsed() {
      return !Strings.isNullOrEmpty(this.settings.get(Setting.DatabaseCleartextUsername))
         || !Strings.isNullOrEmpty(this.settings.get(Setting.DatabaseCleartextPassword));
   }

   private void databaseServerSelected(boolean selected) {
      this.lblTxtConnectionDataProperty.disableProperty().set(!selected);
      this.lblTxtUserProperty.disableProperty().set(this.unsafeCleartextCredentialsAreUsed() || !selected);
      this.lblTxtPasswordProperty.disableProperty().set(this.unsafeCleartextCredentialsAreUsed() || !selected);
      this.isDatabaseServerUsed.set(selected);
   }

   private void initializeLocalDatabaseSettings() {
      this.lblLocalDatabaseLocationProperty.backgroundTypeProperty().set(BdBackgroundType.SECONDARY);
      this.lblLocalDatabaseLocationProperty.labelTextProperty().bind(this.configDatabaseSettingsTexts.txtFileLocation());
      this.lblLocalDatabaseLocationProperty.disableProperty().bind(this.isDatabaseServerUsed);
      this.lblLocalDatabaseBackupLocationProperty.backgroundTypeProperty().set(BdBackgroundType.SECONDARY);
      this.lblLocalDatabaseBackupLocationProperty.labelTextProperty().bind(this.configDatabaseSettingsTexts.backupDbPath());
      this.lblLocalDatabaseBackupLocationProperty.disableProperty().bind(this.isDatabaseServerUsed);
      this.switchAutomaticallyBackupDb.labelTextProperty().bind(this.configDatabaseSettingsTexts.automaticallyBackupDb());
      this.switchAutomaticallyBackupDb.disableProperty().bind(this.isDatabaseServerUsed);
      this.maxBackupCount.labelTextProperty().bind(this.configDatabaseSettingsTexts.maximumBackupCount());
      this.maxBackupCount.disableProperty().bind(this.isDatabaseServerUsed);
   }

   public BooleanProperty getTestResultProperty() {
      return this.testResultProperty;
   }

   @Override
   public void onSave() {
      this.saveUseDatabaseServerState();
      this.saveKeepManufactureLogInDb();
      this.saveConnectionData();
      this.saveUserNameAndPassword();
      this.saveBackupSettings();
   }

   protected void saveUseDatabaseServerState() {
      boolean value = this.switchUseDatabaseServerProperty().selectedProperty().get();
      this.settings.put(Setting.DatabaseUseOwnServer, value);
   }

   protected void loadUseDatabaseServerState() {
      Boolean value = this.settings.get(Setting.DatabaseUseOwnServer);
      this.switchUseDatabaseServerProperty().selectedProperty().set(value);
   }

   private void saveKeepManufactureLogInDb() {
      this.settings.put(Setting.ManufactureLogKeepFullyExportedEntriesInDb, this.switchKeepManufacturerLogInDb().selectedProperty().get());
   }

   protected void loadDbCredentials() {
      Credentials creds = null;
      if (this.credentialManager != null) {
         creds = this.credentialManager.getCredentialsByName("22888d7e-1d0c-4a2e-b3b8-995d251b9bd2");
      }

      String username = creds == null ? "" : creds.getUsername();
      String password = creds == null ? "" : new String(creds.getPassword());
      this.getLblTxtUserProperty().textProperty().setValue(username);
      this.getLblTxtPasswordProperty().textProperty().setValue(password);
   }

   protected void saveUserNameAndPassword() {
      if (this.credentialManager == null) {
         LOGGER.error("Could not write DB credentials: credential manager was null");
      } else {
         String user = this.getLblTxtUserProperty().textProperty().getValue();
         LOGGER.debug("Writing credentials for DB: user={}, pw=<not displayed>", user);
         String pw = this.getLblTxtPasswordProperty().textProperty().getValue();
         if (!Strings.isNullOrEmpty(user) && !Strings.isNullOrEmpty(pw)) {
            Credentials credentials = new Credentials();
            credentials.setAddress("22888d7e-1d0c-4a2e-b3b8-995d251b9bd2");
            credentials.setUsername(user);
            credentials.setPassword(pw.toCharArray());
            this.credentialManager.writeCredentials(credentials);
            LOGGER.trace("Writing credentials for DB successful");
         } else {
            this.credentialManager.deleteCredentialsByName("22888d7e-1d0c-4a2e-b3b8-995d251b9bd2");
         }
      }
   }

   protected void loadBackupSettings() {
      this.switchAutomaticallyBackupDb.selectedProperty().set(!this.settings.get(Setting.DatabaseBackupDisable));
      Path path = this.getDbBackupPathFromSettings();
      this.lblLocalDatabaseBackupLocationProperty.textProperty().set(path.toString());
      this.maxBackupCount.valueProperty().set(this.settings.get(Setting.DatabaseBackupMaxcount));
   }

   private Path getDbBackupPathFromSettings() {
      Path customPath = this.settings.get(Setting.DatabaseBackupPath);
      if (customPath != null) {
         return customPath;
      }

      Path basePath = this.settings.get(Setting.DatabasePath);
      return basePath != null ? basePath : this.bus.rpcSync(Database.INSTANCE).observeLeft(EitherUtils.log(LOGGER)).orElse(Path.of(""));
   }

   protected void saveBackupSettings() {
      this.settings.put(Setting.DatabaseBackupDisable, !this.switchAutomaticallyBackupDb.selectedProperty().get());
      String path = Strings.emptyToNull(this.lblLocalDatabaseBackupLocationProperty.textProperty().get());
      if (path == null) {
         this.settings.put(Setting.DatabaseBackupPath, null);
      } else {
         try {
            this.settings.put(Setting.DatabaseBackupPath, Path.of(path));
         } catch (InvalidPathException e) {
            LOGGER.error("Error parsing backup path, skipping!", e);
         }
      }

      this.settings.put(Setting.DatabaseBackupMaxcount, this.maxBackupCount.valueProperty().get());
   }

   protected void performConnectionTest() {
      String connection = this.getLblTxtConnectionDataProperty().textProperty().getValue();
      DatabaseDialect dialect = this.getDatabaseDialectDropDownProperty().valueProperty().get();
      if (!Strings.isNullOrEmpty(connection) && dialect != null) {
         DbConf conf = new DbConf(connection, dialect);
         String user;
         String pw;
         if (this.unsafeCleartextCredentialsAreUsed()) {
            user = this.settings.get(Setting.DatabaseCleartextUsername);
            pw = this.settings.get(Setting.DatabaseCleartextPassword);
         } else {
            user = this.getLblTxtUserProperty().textProperty().getValue();
            pw = this.getLblTxtPasswordProperty().textProperty().getValue();
         }

         Credentials creds;
         if (!Strings.isNullOrEmpty(user) && !Strings.isNullOrEmpty(pw)) {
            creds = new Credentials();
            creds.setUsername(user);
            creds.setPassword(pw.toCharArray());
         } else {
            creds = null;
         }

         Either<ErrorResult, Boolean> result = this.bus.rpcSync(DatabaseParticipant.TestDbConnection, new Pair<>(conf, creds));
         Boolean testWasSuccessful = result.observeLeft(EitherUtils.log(LOGGER)).orElse(false);
         String timestamp = this.getLocalTimeStamp();
         this.getDateTimeProperty().setValue(timestamp);
         this.getTestResultProperty().setValue(testWasSuccessful);
      } else {
         this.getTestResultProperty().setValue(false);
      }
   }

   public String getLocalTimeStamp() {
      return LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyy-MM-dd HH:mm"));
   }

   protected void saveConnectionData() {
      try {
         String pathStr = this.getLblLocalDatabaseLocationProperty().textProperty().get();
         if (Strings.isNullOrEmpty(pathStr)) {
            LOGGER.debug("DB path is empty, removing");
            this.settings.put(Setting.DatabasePath, null);
         } else {
            Path path = Path.of(pathStr);
            this.settings.put(Setting.DatabasePath, path);
         }
      } catch (InvalidPathException e) {
         LOGGER.error("Error setting DB path, leaving setting unchanged", e);
      }

      String url = this.getLblTxtConnectionDataProperty().textProperty().getValue();
      this.settings.put(Setting.DatabaseUrl, url);
      DatabaseDialect dialect = this.getDatabaseDialectDropDownProperty().valueProperty().get();
      this.settings.put(Setting.DatabaseDialect, dialect);
   }

   protected void loadConnectionData() {
      Path path = this.getDbPathFromSettings();
      String url = this.settings.get(Setting.DatabaseUrl);
      DatabaseDialect dialect = this.settings.get(Setting.DatabaseDialect);
      if (dialect != null) {
         this.getDatabaseFlavourDropDownProperty().valueProperty().setValue(dialect.getParent());
      }

      this.getLblLocalDatabaseLocationProperty().textProperty().set(path.toString());
      this.getLblTxtConnectionDataProperty().textProperty().setValue(Strings.nullToEmpty(url));
      this.getDatabaseDialectDropDownProperty().valueProperty().setValue(dialect);
   }

   private Path getDbPathFromSettings() {
      Path customPath = this.settings.get(Setting.DatabasePath);
      return customPath != null ? customPath : this.bus.rpcSync(Database.INSTANCE).observeLeft(EitherUtils.log(LOGGER)).orElse(Path.of(""));
   }

   private void loadKeepManufactureLogsInDb() {
      this.switchKeepManufacturerLogInDb().selectedProperty().set(this.settings.get(Setting.ManufactureLogKeepFullyExportedEntriesInDb));
   }

   @Override
   public void onCancel() {
      this.loadStoredData();
   }

   Path getDocumentsPath() {
      return this.getParticipant().getBus().rpcSync(Documents.INSTANCE).observeLeft(EitherUtils.log(LOGGER)).getRight();
   }

   public StringProperty getDateTimeProperty() {
      return this.dateTimeProperty;
   }

   public ConfigDatabaseSettingsTexts getConfigDatabaseSettingsTexts() {
      return this.configDatabaseSettingsTexts;
   }

   public BdLabelTextProperty getLblTxtConnectionDataProperty() {
      return this.lblTxtConnectionDataProperty;
   }

   public BdLabelTextProperty getLblTxtUserProperty() {
      return this.lblTxtUserProperty;
   }

   public BdLabelPasswordTextProperty getLblTxtPasswordProperty() {
      return this.lblTxtPasswordProperty;
   }

   public BdSwitchProperty switchUseDatabaseServerProperty() {
      return this.switchUseDatabaseServer;
   }

   public BooleanProperty getDatabaseServerTileVisibility() {
      return this.databaseServerTileVisibility;
   }

   public BooleanProperty getIsDatabaseServerUsed() {
      return this.isDatabaseServerUsed;
   }

   public BdLabelTextProperty getLblLocalDatabaseLocationProperty() {
      return this.lblLocalDatabaseLocationProperty;
   }

   public BdLabelTextProperty getLblLocalDatabaseBackupLocationProperty() {
      return this.lblLocalDatabaseBackupLocationProperty;
   }

   public BdSwitchProperty getSwitchAutomaticallyBackupDb() {
      return this.switchAutomaticallyBackupDb;
   }

   public BdSpinnerProperty<Integer> getMaxBackupCount() {
      return this.maxBackupCount;
   }

   public BdDropDownProperty<DatabaseFlavour> getDatabaseFlavourDropDownProperty() {
      return this.databaseFlavourDropDownProperty;
   }

   public BdDropDownProperty<DatabaseDialect> getDatabaseDialectDropDownProperty() {
      return this.databaseDialectDropDownProperty;
   }

   public BdSwitchProperty switchKeepManufacturerLogInDb() {
      return this.switchKeepManufacturerLogInDb;
   }

   public BdLabelProperty getTxtSwitchKeepManufacturerLogInDb() {
      return this.txtSwitchKeepManufacturerLogInDb;
   }

   public IntegerSpinnerValueFactory spnMaxBackupCountValueFactory() {
      return this.spnMaxBackupCountValueFactory;
   }

   @Bundle(tag = "enum", prefix = "BaseSettings")
   public interface DatabaseDialectProperties extends EnumProperties<DatabaseDialect> {
   }

   @Bundle(tag = "enum", prefix = "BaseSettings")
   public interface DatabaseFlavourProperties extends EnumProperties<DatabaseFlavour> {
   }
}
