package com.bosch.ebike.diagnostic.bdp.ui.view.settings.configdatabasesettings;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "ConfigDatabaseSettings")
public interface ConfigDatabaseSettingsTexts extends TextProperties {
   StringBinding txtTitleConfigDatabase();

   StringBinding txtDatabaseServer();

   StringBinding txtUseDatabaseServer();

   StringBinding txtConnectionData();

   StringBinding txtUser();

   StringBinding txtPassword();

   StringBinding txtCheckServerConnection();

   StringBinding txtLastResponse();

   StringBinding txtTitleLocalDatabase();

   StringBinding txtRestartRequiredForLocalDatabase();

   StringBinding txtFileLocation();

   StringBinding txtConnectionTestSuccessful();

   StringBinding txtConnectionTestFailed();

   StringBinding txtDialectMustBeSelected();

   StringBinding txtPathMustBeSelected();

   StringBinding keepManufacturerLogInDb();

   StringBinding automaticallyBackupDb();

   StringBinding backupDbPath();

   StringBinding maximumBackupCount();

   StringBinding maximumBackupCountError();
}
