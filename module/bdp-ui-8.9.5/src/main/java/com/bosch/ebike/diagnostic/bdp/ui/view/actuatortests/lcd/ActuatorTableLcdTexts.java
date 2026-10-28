package com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.lcd;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "ActuatorTableLcd")
public interface ActuatorTableLcdTexts extends TextProperties {
   StringBinding titleColOne();

   StringBinding titleColTwo();

   StringBinding testBlue();

   StringBinding testBlueOptionOne();

   StringBinding testTooltip();

   StringBinding testGreen();

   StringBinding testGreenOptionOne();

   StringBinding testOptionTwo();

   StringBinding testRed();

   StringBinding testRedOptionOne();

   StringBinding testWhite();

   StringBinding testWhiteOptionOne();
}
