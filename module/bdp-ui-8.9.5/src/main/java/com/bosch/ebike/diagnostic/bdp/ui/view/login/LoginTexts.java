package com.bosch.ebike.diagnostic.bdp.ui.view.login;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "Login")
public interface LoginTexts extends TextProperties {
   StringBinding txtTitle();

   StringBinding txtDescription();

   StringBinding txtDescriptionNoValidLicense();

   StringBinding txtDescriptionSP();

   StringBinding chbRemainSignedIn();

   StringBinding btnCancel();

   StringBinding btnSignIn();

   StringBinding btnLoginFailedPopupClose();

   StringBinding txtLoginFailedPopupTitle();

   StringBinding txtLoginFailedPopupDescription();

   StringBinding txtLoginFailedPopupFurtherSteps();

   StringBinding txtLoginFailedPopupFurtherStepConnection();

   StringBinding txtLoginFailedPopupFurtherStepDate();
}
