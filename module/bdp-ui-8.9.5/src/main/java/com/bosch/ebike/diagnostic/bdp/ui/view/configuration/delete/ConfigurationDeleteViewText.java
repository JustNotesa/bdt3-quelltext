package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.delete;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "ConfigurationDeleteView")
public interface ConfigurationDeleteViewText extends TextProperties {
   StringBinding title();

   StringBinding confirmConfiguration();

   StringBinding confirmConfigurations();

   StringBinding delete();

   StringBinding cancel();
}
