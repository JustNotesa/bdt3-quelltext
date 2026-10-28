package com.bosch.ebike.diagnostic.bdp.ui.view.profile.login;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "LoginStateView")
public interface LoginStateViewTexts extends TextProperties {
   StringBinding youAreNotLoggedIn();

   StringBinding name();

   StringBinding phoneNumber();

   StringBinding eMail();

   StringBinding boschGlobalLogin();

   StringBinding logout();

   StringBinding editProfile();

   StringBinding profileChangesFromWeb();
}
