package com.bosch.ebike.diagnostic.bdp.ui.view.settings.basesettings;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "BaseSettings")
public interface BaseSettingsText extends TextProperties {
   StringBinding tile();

   StringBinding internet();

   StringBinding connectionTest();

   StringBinding lastTest();

   StringBinding notSuccessfulVisibleProperty();

   StringBinding connectionTestNoInternet();

   StringBinding connectionTestBoschServerNotReachable();

   StringBinding connectionTestInProgress();

   StringBinding successfulVisibleProperty();

   StringBinding versionUpdates();

   StringBinding version();

   StringBinding versionAndUpdatesOem();

   StringBinding boschDiagnose();

   StringBinding issueTexts();

   StringBinding updateManager();

   StringBinding certificateWarning();

   StringBinding certificateExpired();

   StringBinding buttonRenewLbl();

   StringBinding general();

   StringBinding basicSettings();

   StringBinding address();

   StringBinding port();

   StringBinding user();

   StringBinding password();

   StringBinding unitOfMeasure();

   StringBinding temperature();

   StringBinding language();

   StringBinding recommendToolRestart();

   StringBinding databaseFlavour();

   StringBinding databaseDialect();

   StringBinding databaseUrlHint();

   StringBinding proxyPortInvalid();

   StringBinding proxyNameInvalid();

   StringBinding swsmRenewalNotAvailable();

   StringBinding txtNoProxy();

   StringBinding txtSystemProxy();

   StringBinding txtManuelProxy();

   StringBinding autoStartOption();
}
