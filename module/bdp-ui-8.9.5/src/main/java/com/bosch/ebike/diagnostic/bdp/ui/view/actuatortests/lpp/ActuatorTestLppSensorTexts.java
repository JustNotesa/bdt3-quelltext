package com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.lpp;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.ActuatorTestAbstractDriveUnitSensorTexts;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "ActuatorTestLppSensor")
public interface ActuatorTestLppSensorTexts extends ActuatorTestAbstractDriveUnitSensorTexts {
   StringBinding switchActivated();

   StringBinding switchDeactivated();

   StringBinding tooltipSwitchDeactivatedByOem();

   StringBinding tooltipSwitchDeactivatedByConfiguration();
}
