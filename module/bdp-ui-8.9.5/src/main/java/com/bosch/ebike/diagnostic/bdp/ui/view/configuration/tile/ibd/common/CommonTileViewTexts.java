package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.ibd.common;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "CommonTileView")
public interface CommonTileViewTexts extends TextProperties {
   StringBinding header();

   StringBinding batteryKeyNumber();

   StringBinding walkAssist();

   StringBinding walkAssistSpeed();

   StringBinding correctedWheelsize();

   StringBinding mustBeShorterThanOrEqual();

   StringBinding walkAssistSmallerAndGreaterThan();

   StringBinding wheelSizeCirSmallerAndGreaterThan();

   StringBinding batteryKeyNumberAllowedChars();
}
