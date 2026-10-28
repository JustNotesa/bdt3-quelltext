package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.browser;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "ContainerConflict")
public interface ContainerConflictTexts extends TextProperties {
   StringBinding header();

   StringBinding description();

   StringBinding normalMode();

   StringBinding limitedMode();
}
