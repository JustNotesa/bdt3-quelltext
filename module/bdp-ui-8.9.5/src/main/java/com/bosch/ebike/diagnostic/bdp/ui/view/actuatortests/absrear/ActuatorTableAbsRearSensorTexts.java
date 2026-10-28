package com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.absrear;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "ActuatorTableAbsSensor")
public interface ActuatorTableAbsRearSensorTexts extends TextProperties {
   StringBinding resultError();

   StringBinding stateError();

   StringBinding stateInitial();

   StringBinding stateOk();

   StringBinding titleColumnOne();

   StringBinding titleColumnTwo();

   StringBinding tooltipSensorRotation();
}
