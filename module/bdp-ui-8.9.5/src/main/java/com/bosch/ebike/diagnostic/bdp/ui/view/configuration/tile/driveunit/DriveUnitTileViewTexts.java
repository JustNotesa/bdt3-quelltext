package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.driveunit;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "DriveUnitTileView")
public interface DriveUnitTileViewTexts extends TextProperties {
   StringBinding heading();

   StringBinding highPowerPortActiveSwitchDescription();

   StringBinding highPowerPortIbdEnableSwitchDescription();

   StringBinding lowPowerPortActiveSwitchDescription();

   StringBinding lowPowerPortIbdEnableSwitchDescription();

   StringBinding mppSettingDescription();

   StringBinding mppIbdEnable();

   StringBinding maxGearRatioSelectionHeading();

   StringBinding maxGearRatioInvalid();

   StringBinding secondSpeedSensorSelectionHeading();

   StringBinding speedSensorSelectionHeading();

   StringBinding mustNotBeEmpty();

   StringBinding speedSourcesMustBeDifferent();

   StringBinding speedSourceInvalid();
}
