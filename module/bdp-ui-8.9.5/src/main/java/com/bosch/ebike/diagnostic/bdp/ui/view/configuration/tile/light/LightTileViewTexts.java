package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.light;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "LightTileView")
public interface LightTileViewTexts extends TextProperties {
   StringBinding heading();

   StringBinding ibdEnabledSettingSwitchDescription();

   StringBinding lightBuildInSwitchDescription();

   StringBinding lightPowerSelectionHeading();

   StringBinding lightStateSelectionHeading();

   StringBinding lightPowerInvalid();

   StringBinding mustNotBeEmpty();

   StringBinding disabledInfo();
}
