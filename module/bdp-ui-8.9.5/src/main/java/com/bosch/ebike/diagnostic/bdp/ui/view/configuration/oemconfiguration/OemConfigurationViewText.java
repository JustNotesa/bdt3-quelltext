package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.oemconfiguration;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "OemConfigurationView")
public interface OemConfigurationViewText extends TextProperties {
   StringBinding title();

   StringBinding btnEdit();

   StringBinding btnRefresh();
}
