package com.bosch.ebike.diagnostic.bdp.ui.common.view.diagnosticoverview.details;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle.Key;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "ComponentDetailsView")
public interface ComponentDetailsViewTexts extends TextProperties {
   @Key(tag = "shared", prefix = "SharedProperties")
   StringBinding manufacturerInformation();

   @Key(tag = "shared", prefix = "SharedProperties")
   StringBinding componentInformation();

   StringBinding componentSettings();

   StringBinding eShiftInformation();

   @Key(tag = "shared", prefix = "SharedProperties")
   StringBinding blSwVersion();

   @Key(tag = "shared", prefix = "SharedProperties")
   StringBinding hwVersion();

   StringBinding hwSwVersion();

   @Key(tag = "shared", prefix = "SharedProperties")
   StringBinding swVersion();

   @Key(tag = "shared", prefix = "SharedProperties")
   StringBinding dateOfManufacture();

   @Key(tag = "shared", prefix = "SharedProperties")
   StringBinding partNumber();

   @Key(tag = "shared", prefix = "SharedProperties")
   StringBinding productCode();

   @Key(tag = "shared", prefix = "SharedProperties")
   StringBinding serialNumber();

   StringBinding time();

   StringBinding internalBatterySOC();

   StringBinding highPowerPortConfigurationIBD();

   StringBinding lowPowerPortConfigurationIBD();

   StringBinding primarySpeedSensorIBD();

   StringBinding componentLockFeatureEnabled();

   StringBinding componentLocked();

   StringBinding componentNonceValue();

   StringBinding presentCellVoltage();

   StringBinding deliveredKWhOverLifetime();

   StringBinding durationInThermalProtection();

   StringBinding currentPackTemperature();

   StringBinding maximumChargingCurrent();

   StringBinding maximumPackTemperature();

   StringBinding minimumPackTemperature();

   @Key(tag = "shared", prefix = "SharedProperties")
   StringBinding numberOfChargeCycles();

   StringBinding stateOfCharge();

   StringBinding absBikeCategory();

   StringBinding absBrakeDiscSizeFront();

   StringBinding absBrakeFoundationFront();

   StringBinding absCalibrationType();

   StringBinding absNumberOfSWUpdates();

   StringBinding absStatusSynchronization();

   StringBinding absFrontWheelSpeedSensorTest();

   StringBinding absRearWheelSpeedSensorTest();

   StringBinding alarmActivated();

   StringBinding transportModeActivated();

   StringBinding lastGPSTimestamp();

   StringBinding motionAlarm();

   StringBinding significantMotionAlarm();

   StringBinding shippingModeActivated();

   StringBinding boschSystemId();

   StringBinding ledBrightnessManual();

   StringBinding ledBrightnessAutomatic();

   StringBinding brakeHoseLengthFromFrontAntiLockBrakeSystemToWheelCaliper();

   StringBinding brakeHoseLengthFromMasterCylinderToFrontAntiLockBrakeSystem();

   StringBinding brakeHoseLengthFromFrontAntiLockBrakeSystemToWheelCaliperTooltip();

   StringBinding brakeHoseLengthFromMasterCylinderToFrontAntiLockBrakeSystemTooltip();
}
