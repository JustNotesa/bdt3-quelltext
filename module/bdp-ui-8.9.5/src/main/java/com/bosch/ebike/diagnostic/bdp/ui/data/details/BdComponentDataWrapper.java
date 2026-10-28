package com.bosch.ebike.diagnostic.bdp.ui.data.details;

import com.bosch.ebike.bes3.messagebus.ComponentLockConfiguration;
import com.bosch.ebike.bes3.messagebus.OemSpeedSourceConfiguration;
import com.bosch.ebike.bes3.messagebus.TransportationModeConfiguration;
import com.bosch.ebike.bes3.messagebus.MultiPurposePortConfigurationEnumType.MultiPurposePortConfigurationEnum;
import com.bosch.ebike.bes3.messagebus.SpeedSourceConfigurationEnumType.SpeedSourceConfigurationEnum;
import com.bosch.ebike.bes3.messagebus.TestResultEnumType.TestResultEnum;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Component;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.AntiLockBrakeSystem;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.Battery;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.ConnectModule;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.HeadUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ble.BleDevice;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ble.BoschBleDevice;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.MaximumMotorTorque;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.connectmodule.AlarmFeatureSettings;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.connectmodule.InternalBatteryStatus;
import com.bosch.ebike.diagnostic.base.domain.framework.util.ProductCodeUtils;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.details.BdDetail;
import com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BdDetailInfo;
import com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BdDetailManager;
import com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BooleanText;
import com.bosch.ebike.diagnostic.bdp.ui.data.details.provider.BdDetailInfoList;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.data.RoleType;
import com.google.inject.Inject;
import com.google.inject.Provider;
import com.vdurmont.semver4j.Semver;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

public class BdComponentDataWrapper {
   @Inject
   private Provider<BdDetailManager> detailManagerProvider;
   @Inject
   private BdDetailInfoList detailInfoList;
   @Inject
   private Bus bus;

   public Map<String, String> fillBasInformationMap(boolean dealerReport, RoleType roleType, Map<String, String> componentsMap) {
      AntiLockBrakeSystem c = AntiLockBrakeSystem.INSTANCE;
      BdDetailManager detailManager = this.detailManagerProvider.get();
      boolean isOemOrSp = Objects.nonNull(roleType) && (roleType.isOem() || roleType.isSp());
      BdDetailInfo<Integer, Integer> absBrakeDiscSizeFront = this.detailInfoList.getFrontBrakeDiscSize();
      BdDetailInfo<String, String> absCalibrationType = this.detailInfoList.getAbsCalibrationType();
      BdDetailInfo<TestResultEnum, String> absFrontWheelSpeedSensorTest = this.detailInfoList.getFrontWheelSpeedSensorAssemblyTest();
      BdDetailInfo<TestResultEnum, String> absRearWheelSpeedSensorTest = this.detailInfoList.getRearWheelSpeedSensorAssemblyTest();
      BdDetailInfo<String, String> absBrakeFoundationFront = this.detailInfoList.getFrontBrakeFoundation();
      BdDetailInfo<Integer, Integer> brakeHoseLengthFromCaliper = this.detailInfoList.getBrakeHoseLengthFromFrontAntiLockBrakeSystemToWheelCaliper();
      BdDetailInfo<Integer, Integer> brakeHoseLengthFromMasterCylinder = this.detailInfoList.getBrakeHoseLengthFromMasterCylinderToFrontAntiLockBrakeSystem();
      BdDetailInfo<String, String> absMode = this.detailInfoList.getAbsMode();
      BdDetailInfo<Boolean, BooleanText> absReleasedAfterAssembly = this.detailInfoList.getAbsReleasedAfterAssembly();
      if (dealerReport) {
         this.addFullManufacturerInformation(detailManager, c, isOemOrSp);
         detailManager.addDataPointWithValue(absBrakeDiscSizeFront, this.bus.read(absBrakeDiscSizeFront.getDataPoint()));
         detailManager.addDataPointWithValue(absBrakeFoundationFront, this.bus.read(absBrakeFoundationFront.getDataPoint()));
         detailManager.addDataPointWithValue(absCalibrationType, this.bus.read(absCalibrationType.getDataPoint()));
         detailManager.addDataPointWithValue(brakeHoseLengthFromCaliper, this.bus.read(brakeHoseLengthFromCaliper.getDataPoint()));
         detailManager.addDataPointWithValue(brakeHoseLengthFromMasterCylinder, this.bus.read(brakeHoseLengthFromMasterCylinder.getDataPoint()));
         detailManager.addDataPointWithValue(absMode, this.bus.read(absMode.getDataPoint()));
         detailManager.addDataPointWithValue(absReleasedAfterAssembly, this.bus.read(absReleasedAfterAssembly.getDataPoint()));
         detailManager.addDataPointWithValue(absFrontWheelSpeedSensorTest, this.bus.read(absFrontWheelSpeedSensorTest.getDataPoint()));
         detailManager.addDataPointWithValue(absRearWheelSpeedSensorTest, this.bus.read(absRearWheelSpeedSensorTest.getDataPoint()));
      } else {
         this.addPartialManufacturerInformation(detailManager, c);
         detailManager.addDataPointWithValue(absMode, this.bus.read(absMode.getDataPoint()));
      }

      detailManager.getDetails().stream().filter(BdDetail::getVisible).forEach(d -> componentsMap.put(d.getKey(), d.getDisplayValue()));
      return componentsMap;
   }

   public Map<String, String> fillBhuInformationMap(boolean dealerReport, RoleType roleType, Map<String, String> componentsMap) {
      HeadUnit c = HeadUnit.INSTANCE;
      BdDetailManager detailManager = this.detailManagerProvider.get();
      boolean isOemOrSp = Objects.nonNull(roleType) && (roleType.isOem() || roleType.isSp());
      if (dealerReport) {
         this.addFullManufacturerInformation(detailManager, c, isOemOrSp);
      } else {
         this.addPartialManufacturerInformation(detailManager, c);
      }

      detailManager.getDetails().stream().filter(BdDetail::getVisible).forEach(d -> componentsMap.put(d.getKey(), d.getDisplayValue()));
      return componentsMap;
   }

   public Map<String, String> fillBbpInformationMap(Battery battery, boolean dealerReport, RoleType roleType, Map<String, String> componentsMap) {
      BdDetailManager detailManager = this.detailManagerProvider.get();
      boolean isOemOrSp = Objects.nonNull(roleType) && (roleType.isOem() || roleType.isSp());
      BdDetailInfo<Short, Short> stateOfCharge = this.detailInfoList.getStateOfChargeBbp(battery);
      BdDetailInfo<Double, Double> presentCellVoltage = this.detailInfoList.getPresentCellVoltage(battery);
      BdDetailInfo<Double, Double> maximumPackTemperature = this.detailInfoList.getMaximumPackTemperature(battery);
      BdDetailInfo<Double, Double> minimumPackTemperature = this.detailInfoList.getMinimumPackTemperature(battery);
      BdDetailInfo<Long, Long> durationInThermalProtection = this.detailInfoList.getDurationInThermalProtection(battery);
      BdDetailInfo<Long, Double> deliveredWhOverLifetime = this.detailInfoList.getDeliveredWhOverLifetime(battery);
      BdDetailInfo<Double, Double> currentPackTemperature = this.detailInfoList.getPresentCellTemperature(battery);
      BdDetailInfo<Double, Integer> numberOfChargeCycles = this.detailInfoList.getNumberOfChargeCycles(battery);
      BdDetailInfo<Double, Double> maximumChargingCurrent = this.detailInfoList.getMaximumChargingCurrent(battery);
      if (dealerReport) {
         this.addFullManufacturerInformation(detailManager, battery, isOemOrSp);
         detailManager.addDataPointWithValue(presentCellVoltage, this.bus.read(presentCellVoltage.getDataPoint()));
         detailManager.addDataPointWithValue(deliveredWhOverLifetime, this.bus.read(deliveredWhOverLifetime.getDataPoint()));
         detailManager.addDataPointWithValue(durationInThermalProtection, this.bus.read(durationInThermalProtection.getDataPoint()));
         detailManager.addDataPointWithValue(maximumChargingCurrent, this.bus.read(maximumChargingCurrent.getDataPoint()));
      } else {
         this.addPartialManufacturerInformation(detailManager, battery);
         detailManager.addDataPointWithValue(presentCellVoltage, this.bus.read(presentCellVoltage.getDataPoint()));
         detailManager.addDataPointWithValue(deliveredWhOverLifetime, this.bus.read(deliveredWhOverLifetime.getDataPoint()));
      }

      detailManager.addDataPointWithValue(currentPackTemperature, this.bus.read(currentPackTemperature.getDataPoint()));
      detailManager.addDataPointWithValue(maximumPackTemperature, this.bus.read(maximumPackTemperature.getDataPoint()));
      detailManager.addDataPointWithValue(minimumPackTemperature, this.bus.read(minimumPackTemperature.getDataPoint()));
      detailManager.addDataPointWithValue(numberOfChargeCycles, this.bus.read(numberOfChargeCycles.getDataPoint()));
      detailManager.addDataPointWithValue(stateOfCharge, this.bus.read(stateOfCharge.getDataPoint()));
      detailManager.getDetails().stream().filter(BdDetail::getVisible).forEach(d -> componentsMap.put(d.getKey(), d.getDisplayValue()));
      return componentsMap;
   }

   public Map<String, String> fillBduInformationMap(boolean dealerReport, RoleType roleType, String bduProductCodeStr, Map<String, String> componentsMap) {
      DriveUnit c = DriveUnit.INSTANCE;
      BdDetailManager detailManager = this.detailManagerProvider.get();
      boolean isOemOrSp = Objects.nonNull(roleType) && (roleType.isOem() || roleType.isSp());
      BdDetailInfo<SpeedSourceConfigurationEnum, String> primarySpeedSensorIBD = this.detailInfoList.getPrimarySpeedSource();
      BdDetailInfo<OemSpeedSourceConfiguration, String> secondSpeedSource = this.detailInfoList.getSecondSpeedSource();
      BdDetailInfo<Boolean, BooleanText> highPowerPortConfigurationIBD = this.detailInfoList.getHighPowerPortActive();
      BdDetailInfo<Boolean, BooleanText> lowPowerPortConfigurationIBD = this.detailInfoList.getLowPowerPortActive();
      BdDetailInfo<MultiPurposePortConfigurationEnum, String> multiPurposePort = this.detailInfoList.getMultiPurposePowerPort();
      BdDetailInfo<UUID, UUID> bduSystemId = this.detailInfoList.getBikeIdBdu();
      BdDetailInfo<Boolean, BooleanText> bduLocked = this.detailInfoList.getComponentLockedBdu();
      BdDetailInfo<ComponentLockConfiguration, BooleanText> bduLockFeatureEnabled = this.detailInfoList.componentLockFeatureEnabledBdu();
      BdDetailInfo<ComponentLockConfiguration, String> nonceValue = this.detailInfoList.getComponentLockNonceBdu();
      BdDetailInfo<MaximumMotorTorque, Long> maximumAvailableMotorTorque = this.detailInfoList.getMaximumAvailableMotorTorque();
      if (dealerReport) {
         this.addFullManufacturerInformation(detailManager, c, isOemOrSp);
         detailManager.addDataPointWithValue(highPowerPortConfigurationIBD, this.bus.read(highPowerPortConfigurationIBD.getDataPoint()));
         detailManager.addDataPointWithValue(lowPowerPortConfigurationIBD, this.bus.read(lowPowerPortConfigurationIBD.getDataPoint()));
         detailManager.addDataPointWithValue(multiPurposePort, this.bus.read(multiPurposePort.getDataPoint()));
         detailManager.addDataPointWithValue(primarySpeedSensorIBD, this.bus.read(primarySpeedSensorIBD.getDataPoint()));
         if (ProductCodeUtils.matches("BDU3x8x", bduProductCodeStr)) {
            detailManager.addDataPointWithValue(secondSpeedSource, this.bus.read(secondSpeedSource.getDataPoint()));
         }

         detailManager.addDataPointWithValue(bduLockFeatureEnabled, this.bus.read(bduLockFeatureEnabled.getDataPoint()));
         detailManager.addDataPointWithValue(bduLocked, this.bus.read(bduLocked.getDataPoint()));
         detailManager.addDataPointWithValue(bduSystemId, this.bus.read(bduSystemId.getDataPoint()));
         if (isOemOrSp) {
            detailManager.addDataPointWithValue(nonceValue, this.bus.read(nonceValue.getDataPoint()));
         }
      } else {
         this.addPartialManufacturerInformation(detailManager, c);
         detailManager.addDataPointWithValue(bduLockFeatureEnabled, this.bus.read(bduLockFeatureEnabled.getDataPoint()));
         detailManager.addDataPointWithValue(bduLocked, this.bus.read(bduLocked.getDataPoint()));
      }

      detailManager.addDataPointWithValue(maximumAvailableMotorTorque, this.bus.read(maximumAvailableMotorTorque.getDataPoint()));
      detailManager.getDetails().stream().filter(BdDetail::getVisible).forEach(d -> componentsMap.put(d.getKey(), d.getDisplayValue()));
      return componentsMap;
   }

   public Map<String, String> fillBrcInformationMap(boolean dealerReport, RoleType roleType, Map<String, String> componentsMap) {
      RemoteControl c = RemoteControl.INSTANCE;
      BdDetailManager detailManager = this.detailManagerProvider.get();
      boolean isOemOrSp = Objects.nonNull(roleType) && (roleType.isOem() || roleType.isSp());
      BdDetailInfo<Integer, Double> internalBatterySOC = this.detailInfoList.getInternalBatteryVoltageBrc();
      BdDetailInfo<UUID, UUID> brcSystemId = this.detailInfoList.getBikeIdBrc();
      if (dealerReport) {
         this.addFullManufacturerInformation(detailManager, c, isOemOrSp);
         detailManager.addDataPointWithValue(brcSystemId, this.bus.read(brcSystemId.getDataPoint()));
         detailManager.addDataPointWithValue(internalBatterySOC, this.bus.read(internalBatterySOC.getDataPoint()));
      } else {
         this.addPartialManufacturerInformation(detailManager, c);
      }

      detailManager.getDetails().stream().filter(BdDetail::getVisible).forEach(d -> componentsMap.put(d.getKey(), d.getDisplayValue()));
      return componentsMap;
   }

   public Map<String, String> fillBcmInformationMap(boolean dealerReport, RoleType roleType, Map<String, String> componentsMap) {
      ConnectModule c = ConnectModule.INSTANCE;
      BdDetailManager detailManager = this.detailManagerProvider.get();
      boolean isOemOrSp = Objects.nonNull(roleType) && (roleType.isOem() || roleType.isSp());
      BdDetailInfo<String, String> modemFirmwareVersion = this.detailInfoList.getModemFirmwareVersion();
      BdDetailInfo<InternalBatteryStatus, String> batteryState = this.detailInfoList.getBatteryStatusBcm();
      BdDetailInfo<Integer, Double> internalBatterySOC = this.detailInfoList.getBatteryVoltageBcm();
      BdDetailInfo<TransportationModeConfiguration, BooleanText> transportModeActivated = this.detailInfoList.getTransportationModeConfiguration();
      BdDetailInfo<Boolean, BooleanText> shippingMode = this.detailInfoList.getShippingMode();
      BdDetailInfo<Boolean, BooleanText> alarmActivated = this.detailInfoList.getAlarmFeatureEnabledConfiguration();
      BdDetailInfo<Long, String> lastGPSTimestamp = this.detailInfoList.getLatestGnssTimestamp();
      BdDetailInfo<AlarmFeatureSettings, String> motionAlarm = this.detailInfoList.getAlarmFeatureSettingsMotionAlarmOld();
      BdDetailInfo<AlarmFeatureSettings, String> significantMotionAlarm = this.detailInfoList.getAlarmFeatureSettingsSignificantMotionAlarmOld();
      if (dealerReport) {
         this.addFullManufacturerInformation(detailManager, c, isOemOrSp);
         detailManager.addDataPointWithValue(modemFirmwareVersion, this.bus.read(modemFirmwareVersion.getDataPoint()));
         detailManager.addDataPointWithValue(shippingMode, this.bus.read(shippingMode.getDataPoint()));
         detailManager.addDataPointWithValue(transportModeActivated, this.bus.read(transportModeActivated.getDataPoint()));
         detailManager.addDataPointWithValue(batteryState, this.bus.read(batteryState.getDataPoint()));
         detailManager.addDataPointWithValue(internalBatterySOC, this.bus.read(internalBatterySOC.getDataPoint()));
         detailManager.addDataPointWithValue(lastGPSTimestamp, this.bus.read(lastGPSTimestamp.getDataPoint()));
         detailManager.addDataPointWithValue(alarmActivated, this.bus.read(alarmActivated.getDataPoint()));
         detailManager.addDataPointWithValue(motionAlarm, this.bus.read(motionAlarm.getDataPoint()));
         detailManager.addDataPointWithValue(significantMotionAlarm, this.bus.read(significantMotionAlarm.getDataPoint()));
      } else {
         this.addPartialManufacturerInformation(detailManager, c);
         detailManager.addDataPointWithValue(modemFirmwareVersion, this.bus.read(modemFirmwareVersion.getDataPoint()));
         detailManager.addDataPointWithValue(shippingMode, this.bus.read(shippingMode.getDataPoint()));
         detailManager.addDataPointWithValue(transportModeActivated, this.bus.read(transportModeActivated.getDataPoint()));
         detailManager.addDataPointWithValue(alarmActivated, this.bus.read(alarmActivated.getDataPoint()));
         detailManager.addDataPointWithValue(motionAlarm, this.bus.read(motionAlarm.getDataPoint()));
         detailManager.addDataPointWithValue(significantMotionAlarm, this.bus.read(significantMotionAlarm.getDataPoint()));
      }

      detailManager.getDetails().stream().filter(BdDetail::getVisible).forEach(d -> componentsMap.put(d.getKey(), d.getDisplayValue()));
      return componentsMap;
   }

   public Map<String, String> fillBleInformationMap(BleDevice bleDevice, boolean dealerReport, RoleType roleType, Map<String, String> componentsMap) {
      BdDetailManager detailManager = this.detailManagerProvider.get();
      boolean isOemOrSp = Objects.nonNull(roleType) && (roleType.isOem() || roleType.isSp());
      boolean isBoschBleDevice = bleDevice instanceof BoschBleDevice;
      BdDetailInfo<String, String> partNumber = this.detailInfoList.getBleModelNumber(bleDevice);
      BdDetailInfo<String, String> serialNumber = this.detailInfoList.getBleSerialNumber(bleDevice);
      BdDetailInfo<String, String> hwVersion = this.detailInfoList.getBleHwVersion(bleDevice);
      BdDetailInfo<String, String> swVersion = this.detailInfoList.getBleSwVersion(bleDevice);
      BdDetailInfo<byte[], String> macAddress = this.detailInfoList.getBleMacAddress(bleDevice);
      BdDetailInfo<Integer, Integer> stateOfCharge = this.detailInfoList.getBleBatteryCharge(bleDevice);
      BdDetailInfo<String, String> productCode = isBoschBleDevice ? this.detailInfoList.getBleProductCode((BoschBleDevice)bleDevice) : null;
      BdDetailInfo<String, String> dateOfManufacture = isBoschBleDevice ? this.detailInfoList.getBleManufacturingDate((BoschBleDevice)bleDevice) : null;
      BdDetailInfo<Semver, Semver> blVersion = isBoschBleDevice ? this.detailInfoList.getBleBootloaderVersion((BoschBleDevice)bleDevice) : null;
      if (dealerReport) {
         detailManager.addDataPointWithValue(partNumber, this.bus.read(partNumber.getDataPoint()));
         if (productCode != null) {
            detailManager.addDataPointWithValue(productCode, this.bus.read(productCode.getDataPoint()));
         }

         detailManager.addDataPointWithValue(serialNumber, this.bus.read(serialNumber.getDataPoint()));
         if (isOemOrSp && dateOfManufacture != null) {
            detailManager.addDataPointWithValue(dateOfManufacture, this.bus.read(dateOfManufacture.getDataPoint()));
         }

         detailManager.addDataPointWithValue(hwVersion, this.bus.read(hwVersion.getDataPoint()));
         detailManager.addDataPointWithValue(swVersion, this.bus.read(swVersion.getDataPoint()));
         if (blVersion != null) {
            detailManager.addDataPointWithValue(blVersion, this.bus.read(blVersion.getDataPoint()));
         }

         detailManager.addDataPointWithValue(macAddress, this.bus.read(macAddress.getDataPoint()));
         detailManager.addDataPointWithValue(stateOfCharge, this.bus.read(stateOfCharge.getDataPoint()));
      } else {
         detailManager.addDataPointWithValue(partNumber, this.bus.read(partNumber.getDataPoint()));
         detailManager.addDataPointWithValue(serialNumber, this.bus.read(serialNumber.getDataPoint()));
         detailManager.addDataPointWithValue(swVersion, this.bus.read(swVersion.getDataPoint()));
         detailManager.addDataPointWithValue(macAddress, this.bus.read(macAddress.getDataPoint()));
         detailManager.addDataPointWithValue(stateOfCharge, this.bus.read(stateOfCharge.getDataPoint()));
      }

      detailManager.getDetails().stream().filter(BdDetail::getVisible).forEach(d -> componentsMap.put(d.getKey(), d.getDisplayValue()));
      return componentsMap;
   }

   private void addFullManufacturerInformation(BdDetailManager detailManager, Component component, boolean isOemOrSp) {
      BdDetailInfo<String, String> partNumber = this.detailInfoList.getPartNumber(component);
      BdDetailInfo<String, String> productCode = this.detailInfoList.getProductCode(component);
      BdDetailInfo<String, String> serialNumber = this.detailInfoList.getSerialNumber(component);
      BdDetailInfo<String, String> dateOfManufacture = this.detailInfoList.getManufacturingDate(component);
      BdDetailInfo<Semver, Semver> hwVersion = this.detailInfoList.getHardwareVersion(component);
      BdDetailInfo<Semver, Semver> hwSwVersion = this.detailInfoList.getHardwareSoftwareVersion(component);
      BdDetailInfo<Semver, Semver> blSwVersion = this.detailInfoList.getBootloaderSoftwareVersion(component);
      BdDetailInfo<Semver, Semver> swVersion = this.detailInfoList.getSoftwareVersion(component);
      detailManager.addDataPointWithValue(partNumber, this.bus.read(partNumber.getDataPoint()));
      detailManager.addDataPointWithValue(productCode, this.bus.read(productCode.getDataPoint()));
      detailManager.addDataPointWithValue(serialNumber, this.bus.read(serialNumber.getDataPoint()));
      if (isOemOrSp) {
         detailManager.addDataPointWithValue(dateOfManufacture, this.bus.read(dateOfManufacture.getDataPoint()));
      }

      detailManager.addDataPointWithValue(hwVersion, this.bus.read(hwVersion.getDataPoint()));
      detailManager.addDataPointWithValue(hwSwVersion, this.bus.read(hwSwVersion.getDataPoint()));
      detailManager.addDataPointWithValue(swVersion, this.bus.read(swVersion.getDataPoint()));
      detailManager.addDataPointWithValue(blSwVersion, this.bus.read(blSwVersion.getDataPoint()));
   }

   private void addPartialManufacturerInformation(BdDetailManager detailManager, Component component) {
      BdDetailInfo<String, String> partNumber = this.detailInfoList.getPartNumber(component);
      BdDetailInfo<String, String> serialNumber = this.detailInfoList.getSerialNumber(component);
      BdDetailInfo<Semver, Semver> swVersion = this.detailInfoList.getSoftwareVersion(component);
      detailManager.addDataPointWithValue(partNumber, this.bus.read(partNumber.getDataPoint()));
      detailManager.addDataPointWithValue(serialNumber, this.bus.read(serialNumber.getDataPoint()));
      detailManager.addDataPointWithValue(swVersion, this.bus.read(swVersion.getDataPoint()));
   }
}
