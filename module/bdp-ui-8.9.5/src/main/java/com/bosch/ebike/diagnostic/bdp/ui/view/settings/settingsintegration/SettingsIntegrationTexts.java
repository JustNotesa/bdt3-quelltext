package com.bosch.ebike.diagnostic.bdp.ui.view.settings.settingsintegration;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "SettingsIntegration")
public interface SettingsIntegrationTexts extends TextProperties {
   StringBinding settings();

   StringBinding save();

   StringBinding cancel();
}
