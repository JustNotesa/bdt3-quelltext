package com.bosch.ebike.diagnostic.bdp.ui.view.login.boschserverdown;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle.Key;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "BoschServerDown")
public interface BoschServerDownTexts extends TextProperties {
   StringBinding txtBoschServerDownTitle();

   StringBinding txtDescription();

   StringBinding txtResetProxySettingsDescription();

   StringBinding txtResetProxySettingsButton();

   @Key(tag = "shared", prefix = "SharedProperties")
   StringBinding ok();
}
