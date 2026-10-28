package com.bosch.ebike.diagnostic.bdp.ui.view.firmwareupdate.popup;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle.Key;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "KioxReconnect")
public interface Bui330ReconnectTexts extends TextProperties {
   StringBinding title();

   StringBinding description();

   @Key(tag = "shared", prefix = "SharedProperties")
   StringBinding ok();
}
