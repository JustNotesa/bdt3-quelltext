package com.bosch.ebike.diagnostic.bdp.ui.view.licenserenew;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "LicenseRenew")
public interface LicenseRenewText extends TextProperties {
   StringBinding headerText();

   StringBinding processLicenseSuccessHeaderText();

   StringBinding renewLicenseHeaderText();

   StringBinding renewLicenseText();

   StringBinding processCanceledHeaderText();

   StringBinding processCanceledText();

   StringBinding processCanceledInformationText();

   StringBinding processFailedHeaderText();

   StringBinding processFailedText();

   StringBinding processFailedDongleStolenText();

   StringBinding processFailedInformation();

   StringBinding warningDongle();

   StringBinding informationDetail();

   StringBinding informationDongleId();

   StringBinding informationUser();

   StringBinding buttonCancel();

   StringBinding buttonOk();

   StringBinding buttonTryAgain();
}
