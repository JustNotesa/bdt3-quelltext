package com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.abswss;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "ActuatorTableWssSensor")
public interface ActuatorTableWssSensorTexts extends TextProperties {
   StringBinding stateError();

   StringBinding stateInitial();

   StringBinding statePending();

   StringBinding stateOk();

   StringBinding titleColumnOne();

   StringBinding titleColumnTwo();

   StringBinding titleColumnThree();

   StringBinding resultError();

   StringBinding frontWheel();

   StringBinding rearWheel();

   StringBinding tooltipFrontWheel();

   StringBinding tooltipRearWheel();

   StringBinding tooltipFrontWheelSignalIncomplete();

   StringBinding tooltipRearWheelSignalIncomplete();

   StringBinding stateIncomplete();

   StringBinding tooltipNoLongerInTestingMode();
}
