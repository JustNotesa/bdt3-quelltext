package com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle.Key;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "ComponentDetailsView")
public interface BdDetailsSharedComponentDetailsTexts extends TextProperties {
   @Key(tag = "shared", prefix = "SharedProperties")
   StringBinding partNumber();

   @Key(tag = "shared", prefix = "SharedProperties")
   StringBinding productCode();

   @Key(tag = "shared", prefix = "SharedProperties")
   StringBinding serialNumber();

   @Key(tag = "shared", prefix = "SharedProperties")
   StringBinding dateOfManufacture();

   @Key(tag = "shared", prefix = "SharedProperties")
   StringBinding hwVersion();

   StringBinding hwSwVersion();

   @Key(tag = "shared", prefix = "SharedProperties")
   StringBinding blSwVersion();

   @Key(tag = "shared", prefix = "SharedProperties")
   StringBinding swVersion();

   StringBinding modemFirmwareVersion();

   StringBinding absBrakeDiscSizeFront();

   StringBinding absCalibrationType();

   StringBinding absFrontWheelSpeedSensorTest();

   StringBinding absRearWheelSpeedSensorTest();

   StringBinding absBrakeFoundationFront();

   StringBinding brakeHoseLengthFromFrontAntiLockBrakeSystemToWheelCaliper();

   StringBinding brakeHoseLengthFromFrontAntiLockBrakeSystemToWheelCaliperTooltip();

   StringBinding brakeHoseLengthFromMasterCylinderToFrontAntiLockBrakeSystem();

   StringBinding brakeHoseLengthFromMasterCylinderToFrontAntiLockBrakeSystemTooltip();

   StringBinding absStatusSynchronization();

   StringBinding absMode();

   StringBinding stateOfCharge();

   StringBinding presentCellVoltage();

   StringBinding minimumCellVoltage();

   StringBinding maximumPackTemperature();

   StringBinding minimumPackTemperature();

   StringBinding durationInThermalProtection();

   StringBinding deliveredKWhOverLifetime();

   StringBinding currentPackTemperature();

   @Key(tag = "shared", prefix = "SharedProperties")
   StringBinding numberOfChargeCycles();

   @Key(tag = "shared", prefix = "SharedProperties")
   StringBinding nominalCapacity();

   StringBinding maximumChargingCurrent();

   StringBinding maximumAvailableMotorTorque();

   StringBinding internalBatterySOC();

   StringBinding transportModeActivated();

   StringBinding shippingModeActivated();

   StringBinding alarmActivated();

   StringBinding lastGPSTimestamp();

   StringBinding motionAlarm();

   StringBinding significantMotionAlarm();

   StringBinding primarySpeedSensorIBD();

   StringBinding highPowerPortConfigurationIBD();

   StringBinding lowPowerPortConfigurationIBD();

   StringBinding boschSystemId();

   StringBinding componentLocked();

   StringBinding componentLockFeatureEnabled();

   StringBinding componentNonceValue();

   StringBinding time();

   StringBinding sixtySecondAfterStartAvailableTooltip();

   StringBinding batteryStateOfChargeTooltip();

   StringBinding productName();

   StringBinding macAddress();

   StringBinding bleBatteryStateOfChargeTooltip();

   StringBinding multiPurposePort();

   StringBinding deliveredKAhOverLifetime();

   StringBinding batteryCode();

   StringBinding componentType();

   StringBinding purionBatteryChargeState();

   StringBinding nyonBatteryChargeValue();

   StringBinding autoGearEnabled();

   StringBinding autoDownShift();

   StringBinding defaultGear();

   StringBinding productId();

   StringBinding vendorId();

   StringBinding gearboxType();

   StringBinding numberOfGears();

   StringBinding disablerFunction();

   StringBinding disablerFunctionStatus();

   StringBinding disablerRecoveryIdentifier();

   StringBinding hsmSerial();

   StringBinding hsmValidUntil();

   StringBinding swsmSerial();

   StringBinding swsmValidUntil();

   StringBinding absVariantChecksum();

   StringBinding absVariantId();

   StringBinding applicationId();

   StringBinding bes2BikeCategory();

   StringBinding bikeLightOutput();

   StringBinding driveOffEnabled();

   StringBinding minimumGearRatio();

   StringBinding modelYear();

   StringBinding rearWheelCircumferenceChecksum();

   StringBinding softwareVersionBackend();

   StringBinding mapSoftwareVersion();

   StringBinding absPartNumberKit();

   StringBinding absPartNumberHydraulicUnit();

   StringBinding absSerialNumber();

   StringBinding absSoftwareVersion();

   StringBinding absHardwareVersion();

   StringBinding absManufactureDate();

   StringBinding absNumberOfControls();

   StringBinding absNumberOfFrontWheelSlipEvents();

   StringBinding absNumberOfRearWheelLiftEvents();

   StringBinding absSynchronizationStatus();

   StringBinding absNumberOfSoftwareUpdates();

   StringBinding absWssTestFront();

   StringBinding absWssTestBack();

   StringBinding bleVendorId();

   StringBinding bleComponentId();

   StringBinding manufacturerName();
}
