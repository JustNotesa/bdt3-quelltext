package com.bosch.ebike.diagnostic.bdp.ui.data.details.provider;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "SystemDetailsView")
public interface BdDetailsSharedSystemDetailsTexts extends TextProperties {
   StringBinding frontWheelCircumference();

   StringBinding batteryLockKeyNumber();

   StringBinding oemBikeID();

   StringBinding bikeModelId();

   StringBinding oemBrandIdentifier();

   StringBinding oemManufacturingDate();

   StringBinding oemManufacturingLocation();

   StringBinding oemManufacturingLine();

   StringBinding tuningFlag();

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

   StringBinding highPowerPortConfigurableByIBD();

   StringBinding lowPowerPortConfigurableByIBD();

   StringBinding multiPurposePortConfigurableByIBD();

   StringBinding bikeLightAvailable();

   StringBinding bikeLightConfiguration();

   StringBinding bikeLightPower();

   StringBinding bikeLightConfigurationOEM();

   StringBinding connectModuleReady();

   StringBinding rangeExtenderReady();

   StringBinding language();

   StringBinding timeFormat();

   StringBinding timeZone();

   StringBinding units();

   StringBinding systemLockFeatureEnabled();

   StringBinding systemLocked();

   StringBinding batteryCharge();

   StringBinding signalStrength();

   StringBinding tripTime();

   StringBinding tripDistance();

   StringBinding maxSpeed();

   StringBinding maxAssistSpeed();
}
