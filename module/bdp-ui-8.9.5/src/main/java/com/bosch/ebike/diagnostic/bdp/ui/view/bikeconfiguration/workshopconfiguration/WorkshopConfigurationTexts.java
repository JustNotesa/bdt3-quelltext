package com.bosch.ebike.diagnostic.bdp.ui.view.bikeconfiguration.workshopconfiguration;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "WorkshopConfiguration")
public interface WorkshopConfigurationTexts extends TextProperties {
   StringBinding headerText();

   StringBinding unsavedChangesText();
}
