package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.overview;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "ConfigurationOverviewView")
public interface ConfigurationOverviewViewTexts extends TextProperties {
   StringBinding buttonSave();

   StringBinding buttonLoadFromBike();

   StringBinding buttonSaveToBike();

   StringBinding duplicateConfiguration();

   StringBinding unsavedChanges();
}
