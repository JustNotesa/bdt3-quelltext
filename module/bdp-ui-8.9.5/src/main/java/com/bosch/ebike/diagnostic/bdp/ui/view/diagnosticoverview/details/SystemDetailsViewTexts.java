package com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.details;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "SystemDetailsView")
public interface SystemDetailsViewTexts extends TextProperties {
   StringBinding oemBikeID();

   StringBinding oemBrandIdentifier();

   StringBinding oemManufacturingDate();

   StringBinding oemManufacturingLocation();

   StringBinding systemID();

   StringBinding oemManufacturingLine();

   StringBinding batteryLockKeyNumber();

   StringBinding tuningFlag();

   StringBinding frontWheelCircumference();

   StringBinding rearWheelCircumference();

   StringBinding rearWheelCircumfereenceUser();

   StringBinding maxGearRatio();

   StringBinding applicationGearshiftCurrent();

   StringBinding applicationGearshiftCurrentID();

   StringBinding walkassistEnabledIBD();

   StringBinding walkAssistConfigurableByIBD();

   StringBinding oemFreeTextField();

   StringBinding productLine();

   StringBinding applicationProductCurrent();

   StringBinding bikeCategory();

   StringBinding applicationRegioSpeedCurrent();

   StringBinding applicationRegioSpeedCurrentID();

   StringBinding time();

   StringBinding timeZone();

   StringBinding highPowerPortConfigurableByIBD();

   StringBinding lowPowerPortConfigurableByIBD();

   StringBinding bikeLightAvailable();

   StringBinding bikeLightConfiguration();

   StringBinding bikeLightConfigurationOEM();

   StringBinding systemLocked();

   StringBinding systemLockFeatureEnabled();

   StringBinding connectModuleReady();

   StringBinding rangeExtenderReady();
}
