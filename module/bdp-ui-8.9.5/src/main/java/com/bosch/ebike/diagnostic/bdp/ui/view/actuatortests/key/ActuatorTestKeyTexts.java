package com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.key;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.tablebasic.ActuatorTestBasicViewModelTexts;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "ActuatorTestKey")
public interface ActuatorTestKeyTexts extends TextProperties, ActuatorTestBasicViewModelTexts {
   StringBinding descriptionRemote();

   StringBinding descriptionBleDeviceBRC3300();

   StringBinding descriptionBat();
}
