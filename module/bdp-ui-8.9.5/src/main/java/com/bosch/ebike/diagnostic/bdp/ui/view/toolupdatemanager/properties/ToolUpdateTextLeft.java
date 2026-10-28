package com.bosch.ebike.diagnostic.bdp.ui.view.toolupdatemanager.properties;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "ToolUpdateManager")
public interface ToolUpdateTextLeft extends TextProperties {
   StringBinding checkingForSoftwareUpdatesHeader();

   StringBinding checkingForSoftwareUpdatesDescription();

   StringBinding softwareUpdateUpToDateHeader();

   StringBinding softwareUpdateUpToDateDescription();

   StringBinding softwareUpdateErrorSearchingForUpdatesHeader();

   StringBinding softwareUpdateErrorSearchingForUpdatesDescription();

   StringBinding softwareUpdateAvailableHeader();

   StringBinding softwareUpdateAvailableDescription();

   StringBinding softwareUpdateReadyHeader();

   StringBinding softwareUpdateReadyDescription();

   StringBinding softwareUpdateInstallationFailedHeader();

   StringBinding softwareUpdateInstallationFailedDescription();

   StringBinding downloadingUpdate();

   StringBinding downloadCancelled();

   StringBinding downloadFailed();

   StringBinding softwareUpdateRecommended();

   StringBinding downloadComplete();

   StringBinding startDownload();

   StringBinding cancelDownload();

   StringBinding retryDownload();

   StringBinding continueAfterDownload();

   StringBinding startInstallation();

   StringBinding hidePopup();
}
