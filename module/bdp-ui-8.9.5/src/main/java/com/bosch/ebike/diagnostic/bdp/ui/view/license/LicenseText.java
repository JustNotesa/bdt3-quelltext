package com.bosch.ebike.diagnostic.bdp.ui.view.license;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "LicenseManagement")
public interface LicenseText extends TextProperties {
   StringBinding titleLabel();

   StringBinding licenseAssignedLabel();

   StringBinding licenseNotAssignedLabel();

   StringBinding insertNewItemLbl();

   StringBinding licenseAvailableAfter();

   StringBinding deviceName();

   StringBinding licenseAvailableAfterOption1();

   StringBinding licenseAvailableAfterOption2();

   StringBinding infoTextLabel();

   StringBinding infoTextLabelLink();

   StringBinding buttonCancelText();

   StringBinding buttonLogoutCancelText();

   StringBinding buttonOkText();

   StringBinding logout();

   StringBinding deviceForbidden();

   StringBinding generalError();
}
