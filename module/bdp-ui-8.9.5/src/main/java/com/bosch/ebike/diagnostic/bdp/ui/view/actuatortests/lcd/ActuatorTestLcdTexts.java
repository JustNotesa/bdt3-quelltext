package com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.lcd;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.tablebasic.ActuatorTestBasicViewModelTexts;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "ActuatorTestLcd")
public interface ActuatorTestLcdTexts extends TextProperties, ActuatorTestBasicViewModelTexts {
   StringBinding descriptionRemote();
}
