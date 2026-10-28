package com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.als;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "ActuatorTableAls")
public interface ActuatorTableAlsTexts extends TextProperties {
   StringBinding sensorIlluminate();

   StringBinding sensorDarken();

   StringBinding resultError();

   StringBinding stateError();

   StringBinding stateInitial();

   StringBinding stateOk();

   StringBinding titleColumnOne();

   StringBinding titleColumnThree();

   StringBinding titleColumnTwo();

   StringBinding tooltipSensorIlluminate();

   StringBinding tooltipSensorDarken();
}
