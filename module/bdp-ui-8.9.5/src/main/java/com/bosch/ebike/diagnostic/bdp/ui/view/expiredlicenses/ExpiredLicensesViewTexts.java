package com.bosch.ebike.diagnostic.bdp.ui.view.expiredlicenses;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "ExpiredLicenses")
public interface ExpiredLicensesViewTexts extends TextProperties {
   StringBinding titleExpiredLicense();

   StringBinding informationExpiredLicense();

   StringBinding licenseNotFound();

   StringBinding licenseExpired();

   StringBinding licenseCouldNotBeLoaded();

   StringBinding login();

   StringBinding informationCheckInternetConnection();
}
