package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.overview.tileoverview;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "TileOverviewView")
public interface TileOverviewViewTexts extends TextProperties {
   StringBinding headerConfigurationEdit();

   StringBinding headerConfigurationNew();

   StringBinding mandatoryFieldsMessage();

   StringBinding changesDetected();

   StringBinding releaseForProduction();

   StringBinding retractFromProduction();
}
