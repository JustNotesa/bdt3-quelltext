package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.ibd.component;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "ComponentTileView")
public interface ComponentTileViewTexts extends TextProperties {
   StringBinding heading();

   StringBinding brightnessHeadUnitSliderText();

   StringBinding brightnessControlUnitSliderText();

   StringBinding brightnessHeadUnitAutomaticText();

   StringBinding brightnessControlUnitAutomaticText();
}
