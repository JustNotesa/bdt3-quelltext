package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.abs;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "AbsTileView")
public interface AbsTileViewTexts extends TextProperties {
   StringBinding absBreakBaseFrontSelectionHeading();

   StringBinding absBreakDiscSizeFrontSelectionHeading();

   StringBinding absBuildInSwitchDescription();

   StringBinding absCalibrationSelectionHeading();

   StringBinding heading();

   StringBinding mustNotBeEmpty();

   StringBinding frontWheelRangeError();

   StringBinding frontWheelRangeError2();

   StringBinding calibrationInvalid();

   StringBinding breakBaseInvalid();

   StringBinding breakDiscSizeInvalid();

   StringBinding wheelSIzeFrontSelectionHeading();

   StringBinding brakeHoseLengthFromCaliperHeading();

   StringBinding brakeHoseLengthFromCaliperTooltip();

   StringBinding brakeHoseLengthFromCaliperRangeError();

   StringBinding brakeHoseLengthFromCaliperRangeError2();

   StringBinding brakeHoseLengthFromMasterCylinderHeading();

   StringBinding brakeHoseLengthFromMasterCylinderTooltip();

   StringBinding brakeHoseLengthFromMasterCylinderRangeError();

   StringBinding brakeHoseLengthFromMasterCylinderRangeError2();

   StringBinding brakeHoseTotalLengthRangeError();

   StringBinding brakeHoseTotalLengthRangeError2();

   StringBinding brakeHoseCalloutText();
}
