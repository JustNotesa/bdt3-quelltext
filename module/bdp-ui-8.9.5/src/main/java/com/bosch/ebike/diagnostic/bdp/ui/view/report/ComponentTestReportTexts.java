package com.bosch.ebike.diagnostic.bdp.ui.view.report;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "ComponentTestReport")
public interface ComponentTestReportTexts extends TextProperties {
   StringBinding componentTestTitle();

   StringBinding testExplanationLabel();

   StringBinding noteLabel();

   StringBinding componentTestFileNameTitle();

   StringBinding testTableSecondColumn();

   StringBinding testDescriptionControlUnitKeys();

   StringBinding testDescriptionControlUnitLEDs();

   StringBinding testDescriptionControlUnitLCD();

   StringBinding testDescriptionControlUnitAmbientLightSensor();

   StringBinding testDescriptionDriveUnitReedSensor();

   StringBinding testDescriptionAbsRearSensor();

   StringBinding testDescriptionDriveUnitRimSensor();

   StringBinding testDescriptionDriveUnitLightPowerPort();

   StringBinding testDescriptionAbsWss();

   StringBinding firstColumnControlUnitKeys();

   StringBinding firstColumnControlUnitLEDs();

   StringBinding firstColumnControlUnitLCD();

   StringBinding firstColumnControlUnitAmbientLightSensor();

   StringBinding firstColumnAbsWssSensor();
}
