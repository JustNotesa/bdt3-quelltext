package com.bosch.ebike.diagnostic.bdp.ui.view.toolupdatemanager.properties;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "ToolUpdateManager")
public interface ToolUpdateManagerText extends TextProperties {
   StringBinding popupHeader();

   StringBinding iconTextNoUpdates();

   StringBinding btnOk();

   StringBinding iconTextSearchForUpdates();

   StringBinding iconTextUpdateAvailable();

   StringBinding formattedVersionUpdate();

   StringBinding versionUpdateInfo();

   StringBinding btnDownload();

   StringBinding formattedDownloadingProgress();

   StringBinding iconTextUpdateDownloading();

   StringBinding iconTextDownloadFinish();

   StringBinding btnCancelDownload();

   StringBinding iconTextInstallationReady();

   StringBinding iconTextToolShutdownForInstallation();

   StringBinding formattedInstallationDuration();

   StringBinding btnStartInstallation();

   StringBinding btnRetry();

   StringBinding iconTextUpdateError();

   StringBinding detailsInstalledTitle();

   StringBinding formattedDetailsInstalledUpdatedOn();

   StringBinding detailsUpdateTitle();

   StringBinding formattedDetailsUpdateTitle();

   StringBinding detailsUpdateCaptionComponents();

   StringBinding alertCaptionCancelDownload();

   StringBinding formattedAlertContentCancelDownload();

   StringBinding btnContinueDownload();

   StringBinding nextInfoLink();
}
