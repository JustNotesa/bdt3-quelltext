package com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.lpp;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "ActuatorTableLppSensor")
public interface ActuatorTableLppSensorTexts extends TextProperties {
   StringBinding resultError();

   StringBinding resultOk();

   StringBinding titleColumnOne();

   StringBinding titleColumnTwo();

   StringBinding tooltipLight();

   StringBinding lightOn();

   StringBinding lightOff();
}
