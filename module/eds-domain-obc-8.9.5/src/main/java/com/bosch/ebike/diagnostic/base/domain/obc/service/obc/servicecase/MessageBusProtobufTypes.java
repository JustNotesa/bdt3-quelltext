package com.bosch.ebike.diagnostic.base.domain.obc.service.obc.servicecase;

import com.bosch.ebike.bes3.messagebus.AlarmFeatureEnabledConfiguration;
import com.bosch.ebike.bes3.messagebus.AntiLockBrakeSystemFeaturePropertiesRelease3;
import com.bosch.ebike.bes3.messagebus.ApplicationIdentifier;
import com.bosch.ebike.bes3.messagebus.ArrayOf4ActiveAssistModeIdentifier;
import com.bosch.ebike.bes3.messagebus.ArrayOf5Uint32;
import com.bosch.ebike.bes3.messagebus.ArrayOf8AssistModeIdentifier;
import com.bosch.ebike.bes3.messagebus.ArrayOf8Uint32;
import com.bosch.ebike.bes3.messagebus.AssistModeLongNames;
import com.bosch.ebike.bes3.messagebus.AssistModeShortNames;
import com.bosch.ebike.bes3.messagebus.AssistModeStatisticsNullable;
import com.bosch.ebike.bes3.messagebus.BatteryFeaturePropertiesRelease1;
import com.bosch.ebike.bes3.messagebus.BatteryStatusEnumMessage;
import com.bosch.ebike.bes3.messagebus.BcmAlarmFeatureSettings;
import com.bosch.ebike.bes3.messagebus.BikeCategoryConfiguration;
import com.bosch.ebike.bes3.messagebus.BikeCategoryEnumMessage;
import com.bosch.ebike.bes3.messagebus.BikeLightConfigurationOem;
import com.bosch.ebike.bes3.messagebus.BleBoschDeviceInformationServiceNullable;
import com.bosch.ebike.bes3.messagebus.BleCentralBookmarkParameter;
import com.bosch.ebike.bes3.messagebus.BleCentralDatabase;
import com.bosch.ebike.bes3.messagebus.BleCentralPeripheralBatteryServiceChanged;
import com.bosch.ebike.bes3.messagebus.BleCentralPeripheralConfigurationData;
import com.bosch.ebike.bes3.messagebus.BleCentralPeripheralConfigurationDataChanged;
import com.bosch.ebike.bes3.messagebus.BleCentralPeripheralConfigurationDataNullable;
import com.bosch.ebike.bes3.messagebus.BleCentralPeripheralConnectionDataChanged;
import com.bosch.ebike.bes3.messagebus.BleCentralPeripheralIdentifier;
import com.bosch.ebike.bes3.messagebus.BleCentralPeripheralRssiChanged;
import com.bosch.ebike.bes3.messagebus.BleDeviceInformationServiceNullable;
import com.bosch.ebike.bes3.messagebus.BootloaderErrorStates;
import com.bosch.ebike.bes3.messagebus.BrightnessConfiguration;
import com.bosch.ebike.bes3.messagebus.Button;
import com.bosch.ebike.bes3.messagebus.ButtonEvent;
import com.bosch.ebike.bes3.messagebus.Certificate;
import com.bosch.ebike.bes3.messagebus.CertificateNullable;
import com.bosch.ebike.bes3.messagebus.ComponentLockConfiguration;
import com.bosch.ebike.bes3.messagebus.ConfigId;
import com.bosch.ebike.bes3.messagebus.DateDDMMYYYY;
import com.bosch.ebike.bes3.messagebus.DeviceInformation;
import com.bosch.ebike.bes3.messagebus.DeviceInformationNullable;
import com.bosch.ebike.bes3.messagebus.DownloadRequestReturnEnumMessage;
import com.bosch.ebike.bes3.messagebus.DownloadStatusEnumMessage;
import com.bosch.ebike.bes3.messagebus.DriveUnitFeaturePropertiesRelease1;
import com.bosch.ebike.bes3.messagebus.DriveUnitFeaturePropertiesRelease2;
import com.bosch.ebike.bes3.messagebus.EShiftAvailable;
import com.bosch.ebike.bes3.messagebus.EShiftAvailableAtSomePoint;
import com.bosch.ebike.bes3.messagebus.ExtendedBikeSpeed;
import com.bosch.ebike.bes3.messagebus.HeadUnitFeaturePropertiesRelease1;
import com.bosch.ebike.bes3.messagebus.HeadUnitFeaturePropertiesRelease2;
import com.bosch.ebike.bes3.messagebus.IdentifierAvailableApplication;
import com.bosch.ebike.bes3.messagebus.MacAddress;
import com.bosch.ebike.bes3.messagebus.MaximumAvailableMotorTorque;
import com.bosch.ebike.bes3.messagebus.ModemFirmwareVersionNullable;
import com.bosch.ebike.bes3.messagebus.OemMultiPurposePortConfiguration;
import com.bosch.ebike.bes3.messagebus.OemPortConfiguration;
import com.bosch.ebike.bes3.messagebus.OemSpeedSourceConfiguration;
import com.bosch.ebike.bes3.messagebus.PartNumber;
import com.bosch.ebike.bes3.messagebus.ProductName;
import com.bosch.ebike.bes3.messagebus.ProductionLine;
import com.bosch.ebike.bes3.messagebus.ProductionPlantCode;
import com.bosch.ebike.bes3.messagebus.RearWheelCircumferenceUserLimits;
import com.bosch.ebike.bes3.messagebus.RemoteControlFeaturePropertiesRelease1;
import com.bosch.ebike.bes3.messagebus.RemoteControlFeaturePropertiesRelease2;
import com.bosch.ebike.bes3.messagebus.RemoteControlFeaturePropertiesRelease4;
import com.bosch.ebike.bes3.messagebus.RemoteControlStaticFeatureProperties;
import com.bosch.ebike.bes3.messagebus.RideStatistics;
import com.bosch.ebike.bes3.messagebus.SafeShortString;
import com.bosch.ebike.bes3.messagebus.SafeUint16;
import com.bosch.ebike.bes3.messagebus.SafeUint16NormFactor10;
import com.bosch.ebike.bes3.messagebus.ServiceChargeStateEnumMessage;
import com.bosch.ebike.bes3.messagebus.ServiceDue;
import com.bosch.ebike.bes3.messagebus.SignalLampControl;
import com.bosch.ebike.bes3.messagebus.SignalLampHashWithAliveCounter;
import com.bosch.ebike.bes3.messagebus.SoftwareUpdateAvailableForInstallationEnumMessage;
import com.bosch.ebike.bes3.messagebus.SoftwareUpdateStatus;
import com.bosch.ebike.bes3.messagebus.SpeedManipulationStatus;
import com.bosch.ebike.bes3.messagebus.SpeedSourceConfigurationEnumMessage;
import com.bosch.ebike.bes3.messagebus.StartAssistModeConfigurationOem;
import com.bosch.ebike.bes3.messagebus.StartAssistModePositionEnumMessage;
import com.bosch.ebike.bes3.messagebus.String15Message;
import com.bosch.ebike.bes3.messagebus.String200Message;
import com.bosch.ebike.bes3.messagebus.String30Message;
import com.bosch.ebike.bes3.messagebus.String35Message;
import com.bosch.ebike.bes3.messagebus.String35NullableMessage;
import com.bosch.ebike.bes3.messagebus.String36Message;
import com.bosch.ebike.bes3.messagebus.String40Message;
import com.bosch.ebike.bes3.messagebus.TestResultEnumMessage;
import com.bosch.ebike.bes3.messagebus.TimeFormatEnumMessage;
import com.bosch.ebike.bes3.messagebus.TimeZone;
import com.bosch.ebike.bes3.messagebus.Timestamp;
import com.bosch.ebike.bes3.messagebus.TimestampNullable;
import com.bosch.ebike.bes3.messagebus.TransportationModeConfiguration;
import com.bosch.ebike.bes3.messagebus.TuningDetectionInformation;
import com.bosch.ebike.bes3.messagebus.UdsIdentificationData;
import com.bosch.ebike.bes3.messagebus.UnitEnumMessage;
import com.bosch.ebike.bes3.messagebus.UuidNullable;
import com.bosch.ebike.bes3.messagebus.VectorOf5StringsWithLength15;
import com.bosch.ebike.bes3.messagebus.WalkAssistConfiguration;
import com.bosch.ebike.bes3.messagebus.WalkAssistConfigurationOem;
import com.google.protobuf.GeneratedMessageV3;
import java.util.Set;

public class MessageBusProtobufTypes {
   public static final Set<Class<? extends GeneratedMessageV3>> PROTOBUF_TYPES = Set.of(
      AlarmFeatureEnabledConfiguration.class,
      AntiLockBrakeSystemFeaturePropertiesRelease3.class,
      ApplicationIdentifier.class,
      ArrayOf4ActiveAssistModeIdentifier.class,
      ArrayOf5Uint32.class,
      Certificate.class,
      CertificateNullable.class,
      ArrayOf8AssistModeIdentifier.class,
      ArrayOf8Uint32.class,
      AssistModeLongNames.class,
      AssistModeShortNames.class,
      BatteryFeaturePropertiesRelease1.class,
      BatteryStatusEnumMessage.class,
      BcmAlarmFeatureSettings.class,
      BikeCategoryConfiguration.class,
      BikeCategoryEnumMessage.class,
      BikeLightConfigurationOem.class,
      BleBoschDeviceInformationServiceNullable.class,
      BleCentralBookmarkParameter.class,
      BleCentralDatabase.class,
      BleDeviceInformationServiceNullable.class,
      BleCentralPeripheralBatteryServiceChanged.class,
      BleCentralPeripheralConfigurationDataChanged.class,
      BleCentralPeripheralConfigurationDataNullable.class,
      BleCentralPeripheralConnectionDataChanged.class,
      BleCentralPeripheralConfigurationData.class,
      BleCentralPeripheralIdentifier.class,
      BleCentralPeripheralRssiChanged.class,
      BootloaderErrorStates.class,
      BrightnessConfiguration.class,
      Button.class,
      ButtonEvent.class,
      ComponentLockConfiguration.class,
      ConfigId.class,
      DateDDMMYYYY.class,
      DeviceInformation.class,
      DeviceInformationNullable.class,
      DownloadRequestReturnEnumMessage.class,
      DownloadStatusEnumMessage.class,
      DriveUnitFeaturePropertiesRelease1.class,
      DriveUnitFeaturePropertiesRelease2.class,
      EShiftAvailable.class,
      EShiftAvailableAtSomePoint.class,
      ExtendedBikeSpeed.class,
      HeadUnitFeaturePropertiesRelease1.class,
      HeadUnitFeaturePropertiesRelease2.class,
      IdentifierAvailableApplication.class,
      MacAddress.class,
      MaximumAvailableMotorTorque.class,
      ModemFirmwareVersionNullable.class,
      OemMultiPurposePortConfiguration.class,
      OemPortConfiguration.class,
      OemSpeedSourceConfiguration.class,
      PartNumber.class,
      ProductionLine.class,
      ProductionPlantCode.class,
      ProductName.class,
      RearWheelCircumferenceUserLimits.class,
      RemoteControlFeaturePropertiesRelease1.class,
      RemoteControlFeaturePropertiesRelease2.class,
      RemoteControlFeaturePropertiesRelease4.class,
      RemoteControlStaticFeatureProperties.class,
      RideStatistics.class,
      SafeShortString.class,
      SafeUint16.class,
      SafeUint16NormFactor10.class,
      ServiceChargeStateEnumMessage.class,
      ServiceDue.class,
      SignalLampControl.class,
      SignalLampHashWithAliveCounter.class,
      SoftwareUpdateAvailableForInstallationEnumMessage.class,
      SoftwareUpdateStatus.class,
      SpeedManipulationStatus.class,
      SpeedSourceConfigurationEnumMessage.class,
      StartAssistModeConfigurationOem.class,
      StartAssistModePositionEnumMessage.class,
      String15Message.class,
      String200Message.class,
      String30Message.class,
      String35Message.class,
      String35NullableMessage.class,
      String36Message.class,
      String40Message.class,
      TestResultEnumMessage.class,
      TimeFormatEnumMessage.class,
      Timestamp.class,
      TimestampNullable.class,
      TimeZone.class,
      TransportationModeConfiguration.class,
      TuningDetectionInformation.class,
      UdsIdentificationData.class,
      UnitEnumMessage.class,
      UuidNullable.class,
      VectorOf5StringsWithLength15.class,
      WalkAssistConfiguration.class,
      WalkAssistConfigurationOem.class,
      AssistModeStatisticsNullable.class
   );

   private MessageBusProtobufTypes() {
   }
}
