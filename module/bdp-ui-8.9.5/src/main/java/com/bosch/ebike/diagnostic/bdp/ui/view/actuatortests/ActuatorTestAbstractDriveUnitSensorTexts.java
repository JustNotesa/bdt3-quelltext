package com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests;

import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.tablebasic.ActuatorTestBasicViewModelTexts;
import javafx.beans.binding.StringBinding;

public interface ActuatorTestAbstractDriveUnitSensorTexts extends TextProperties, ActuatorTestBasicViewModelTexts {
   StringBinding descriptionDriveUnit();
}
