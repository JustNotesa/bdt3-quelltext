package com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.led;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "ActuatorTableLed")
public interface ActuatorTableLedTexts extends TextProperties {
   StringBinding titleColOne();

   StringBinding titleColTwo();

   StringBinding testBlue();

   StringBinding testBlueOptionOne();

   StringBinding testBlueOptionTwo();

   StringBinding testBlueTooltip();

   StringBinding testGreen();

   StringBinding testGreenOptionOne();

   StringBinding testGreenOptionTwo();

   StringBinding testGreenTooltip();

   StringBinding testRed();

   StringBinding testRedOptionOne();

   StringBinding testRedOptionTwo();

   StringBinding testRedTooltip();

   StringBinding testOrange();

   StringBinding testOrangeOptionOne();

   StringBinding testOrangeOptionTwo();

   StringBinding testOrangeTooltip();
}
