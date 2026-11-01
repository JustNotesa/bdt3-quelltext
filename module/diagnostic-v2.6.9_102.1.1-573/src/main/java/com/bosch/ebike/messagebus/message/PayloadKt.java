package com.bosch.ebike.messagebus.message;

import com.bosch.ebike.bes3.messagebus.AlarmFeatureEnabledConfiguration;
import com.bosch.ebike.bes3.messagebus.AntiLockBrakeSystemFeaturePropertiesRelease3;
import com.bosch.ebike.bes3.messagebus.ApplicationIdentifier;
import com.bosch.ebike.bes3.messagebus.ArrayOf4ActiveAssistModeIdentifier;
import com.bosch.ebike.bes3.messagebus.ArrayOf5Uint32;
import com.bosch.ebike.bes3.messagebus.ArrayOf8AssistModeIdentifier;
import com.bosch.ebike.bes3.messagebus.ArrayOf8Uint32;
import com.bosch.ebike.bes3.messagebus.AssistModeInformationNullable;
import com.bosch.ebike.bes3.messagebus.AssistModeLongNames;
import com.bosch.ebike.bes3.messagebus.AssistModeShortNames;
import com.bosch.ebike.bes3.messagebus.AssistModeStatisticsNullable;
import com.bosch.ebike.bes3.messagebus.BatteryFeaturePropertiesRelease1;
import com.bosch.ebike.bes3.messagebus.BatteryStatusEnumMessage;
import com.bosch.ebike.bes3.messagebus.BcmAlarmFeatureSettings;
import com.bosch.ebike.bes3.messagebus.BikeCategoryConfiguration;
import com.bosch.ebike.bes3.messagebus.BikeCategoryEnumMessage;
import com.bosch.ebike.bes3.messagebus.BikeLightConfigurationEnumMessage;
import com.bosch.ebike.bes3.messagebus.BikeLightConfigurationOem;
import com.bosch.ebike.bes3.messagebus.BleBatteryServiceNullable;
import com.bosch.ebike.bes3.messagebus.BleBoschDeviceInformationServiceNullable;
import com.bosch.ebike.bes3.messagebus.BleCentralBookmarkParameter;
import com.bosch.ebike.bes3.messagebus.BleCentralDatabase;
import com.bosch.ebike.bes3.messagebus.BleCentralPeripheralBatteryServiceChanged;
import com.bosch.ebike.bes3.messagebus.BleCentralPeripheralConfigurationDataChanged;
import com.bosch.ebike.bes3.messagebus.BleCentralPeripheralConfigurationDataNullable;
import com.bosch.ebike.bes3.messagebus.BleCentralPeripheralConnectionDataChanged;
import com.bosch.ebike.bes3.messagebus.BleCentralPeripheralConnectionDataNullable;
import com.bosch.ebike.bes3.messagebus.BleCentralPeripheralIdentifier;
import com.bosch.ebike.bes3.messagebus.BleCentralPeripheralIdentifierNullable;
import com.bosch.ebike.bes3.messagebus.BleCentralPeripheralInitializationStateChanged;
import com.bosch.ebike.bes3.messagebus.BleCentralPeripheralInitializationStateEnumMessageNullable;
import com.bosch.ebike.bes3.messagebus.BleCentralPeripheralRssiChanged;
import com.bosch.ebike.bes3.messagebus.BleCentralScanFilters;
import com.bosch.ebike.bes3.messagebus.BleCentralScanResult;
import com.bosch.ebike.bes3.messagebus.BleDeviceInformationServiceNullable;
import com.bosch.ebike.bes3.messagebus.BlePeripheralDatabaseEntryNullable;
import com.bosch.ebike.bes3.messagebus.BooleanMessage;
import com.bosch.ebike.bes3.messagebus.BootloaderErrorStates;
import com.bosch.ebike.bes3.messagebus.BrightnessConfiguration;
import com.bosch.ebike.bes3.messagebus.ButtonDeviceEnumMessage;
import com.bosch.ebike.bes3.messagebus.ButtonEvent;
import com.bosch.ebike.bes3.messagebus.CertificateNullable;
import com.bosch.ebike.bes3.messagebus.ComponentLockConfiguration;
import com.bosch.ebike.bes3.messagebus.ConfigId;
import com.bosch.ebike.bes3.messagebus.ConfigurationBackupRecordNullable;
import com.bosch.ebike.bes3.messagebus.DateDDMMYYYY;
import com.bosch.ebike.bes3.messagebus.DeviceInformationNullable;
import com.bosch.ebike.bes3.messagebus.DownloadRequestReturnEnumMessage;
import com.bosch.ebike.bes3.messagebus.DownloadStatusEnumMessage;
import com.bosch.ebike.bes3.messagebus.DriveUnitFeaturePropertiesRelease1;
import com.bosch.ebike.bes3.messagebus.DriveUnitFeaturePropertiesRelease2;
import com.bosch.ebike.bes3.messagebus.DriveUnitFeaturePropertiesRelease3;
import com.bosch.ebike.bes3.messagebus.EShiftAvailable;
import com.bosch.ebike.bes3.messagebus.EShiftAvailableAtSomePoint;
import com.bosch.ebike.bes3.messagebus.ExecuteInformationManagerCommandParameters;
import com.bosch.ebike.bes3.messagebus.ExecuteInformationManagerCommandReturn;
import com.bosch.ebike.bes3.messagebus.ExtendedBikeSpeed;
import com.bosch.ebike.bes3.messagebus.GearOrRatio;
import com.bosch.ebike.bes3.messagebus.GearPropertiesNullable;
import com.bosch.ebike.bes3.messagebus.HeadUnitFeaturePropertiesRelease1;
import com.bosch.ebike.bes3.messagebus.HeadUnitFeaturePropertiesRelease2;
import com.bosch.ebike.bes3.messagebus.HeadUnitFeaturePropertiesRelease3;
import com.bosch.ebike.bes3.messagebus.IdentifierAvailableApplication;
import com.bosch.ebike.bes3.messagebus.InstallConfigurationContainersReturnEnumMessage;
import com.bosch.ebike.bes3.messagebus.InstallSoftwareUpdateParameters;
import com.bosch.ebike.bes3.messagebus.InstallSoftwareUpdateReturnEnumMessage;
import com.bosch.ebike.bes3.messagebus.Int16Message;
import com.bosch.ebike.bes3.messagebus.Int16NormFactor10Message;
import com.bosch.ebike.bes3.messagebus.Int32Message;
import com.bosch.ebike.bes3.messagebus.Int8Message;
import com.bosch.ebike.bes3.messagebus.Language;
import com.bosch.ebike.bes3.messagebus.LcdTestModeEnumMessage;
import com.bosch.ebike.bes3.messagebus.ListOfButtons;
import com.bosch.ebike.bes3.messagebus.MacAddress;
import com.bosch.ebike.bes3.messagebus.MaximumAvailableMotorPower;
import com.bosch.ebike.bes3.messagebus.MaximumAvailableMotorTorque;
import com.bosch.ebike.bes3.messagebus.ModemFirmwareVersionNullable;
import com.bosch.ebike.bes3.messagebus.MotorPowerConfiguration;
import com.bosch.ebike.bes3.messagebus.MultiPurposePortConfigurationEnumMessage;
import com.bosch.ebike.bes3.messagebus.OemMultiPurposePortConfiguration;
import com.bosch.ebike.bes3.messagebus.OemPortConfiguration;
import com.bosch.ebike.bes3.messagebus.OemSpeedSourceConfiguration;
import com.bosch.ebike.bes3.messagebus.OverwriteSoftwareUpdateFinalizeBehaviourParameters;
import com.bosch.ebike.bes3.messagebus.PartNumber;
import com.bosch.ebike.bes3.messagebus.ProductCode;
import com.bosch.ebike.bes3.messagebus.ProductName;
import com.bosch.ebike.bes3.messagebus.ProductionLine;
import com.bosch.ebike.bes3.messagebus.ProductionPlantCode;
import com.bosch.ebike.bes3.messagebus.RearWheelCircumferenceUserLimits;
import com.bosch.ebike.bes3.messagebus.RefreshSoftwareInstallationComponentInformationStatusEnumMessage;
import com.bosch.ebike.bes3.messagebus.RemoteControlFeaturePropertiesRelease1;
import com.bosch.ebike.bes3.messagebus.RemoteControlFeaturePropertiesRelease2;
import com.bosch.ebike.bes3.messagebus.RemoteControlFeaturePropertiesRelease3;
import com.bosch.ebike.bes3.messagebus.RemoteControlFeaturePropertiesRelease4;
import com.bosch.ebike.bes3.messagebus.RemoteControlStaticFeatureProperties;
import com.bosch.ebike.bes3.messagebus.RideStatistics;
import com.bosch.ebike.bes3.messagebus.SafeShortString;
import com.bosch.ebike.bes3.messagebus.SafeUint16;
import com.bosch.ebike.bes3.messagebus.SafeUint16NormFactor10;
import com.bosch.ebike.bes3.messagebus.SerialNumber;
import com.bosch.ebike.bes3.messagebus.ServiceChargeStateEnumMessage;
import com.bosch.ebike.bes3.messagebus.ServiceDue;
import com.bosch.ebike.bes3.messagebus.SetUdamValuesParameters;
import com.bosch.ebike.bes3.messagebus.ShortVersion;
import com.bosch.ebike.bes3.messagebus.SignalLampControl;
import com.bosch.ebike.bes3.messagebus.SignalLampHashWithAliveCounter;
import com.bosch.ebike.bes3.messagebus.SoftwareUpdateAvailableForInstallationEnumMessage;
import com.bosch.ebike.bes3.messagebus.SoftwareUpdateStatus;
import com.bosch.ebike.bes3.messagebus.SoftwareVersion;
import com.bosch.ebike.bes3.messagebus.SpeedManipulationStatus;
import com.bosch.ebike.bes3.messagebus.SpeedSourceConfigurationEnumMessage;
import com.bosch.ebike.bes3.messagebus.StartAssistModeConfigurationOem;
import com.bosch.ebike.bes3.messagebus.StartAssistModePositionEnumMessage;
import com.bosch.ebike.bes3.messagebus.StoreConfigurationBackupRecordParameters;
import com.bosch.ebike.bes3.messagebus.String15Message;
import com.bosch.ebike.bes3.messagebus.String200Message;
import com.bosch.ebike.bes3.messagebus.String30Message;
import com.bosch.ebike.bes3.messagebus.String35Message;
import com.bosch.ebike.bes3.messagebus.String35NullableMessage;
import com.bosch.ebike.bes3.messagebus.String36Message;
import com.bosch.ebike.bes3.messagebus.String40Message;
import com.bosch.ebike.bes3.messagebus.String50Message;
import com.bosch.ebike.bes3.messagebus.TestResultEnumMessage;
import com.bosch.ebike.bes3.messagebus.TimeFormatEnumMessage;
import com.bosch.ebike.bes3.messagebus.TimeZone;
import com.bosch.ebike.bes3.messagebus.Timestamp;
import com.bosch.ebike.bes3.messagebus.TimestampNullable;
import com.bosch.ebike.bes3.messagebus.TransportationModeConfiguration;
import com.bosch.ebike.bes3.messagebus.TuningDetectionInformation;
import com.bosch.ebike.bes3.messagebus.UdamLimits;
import com.bosch.ebike.bes3.messagebus.UdamParams;
import com.bosch.ebike.bes3.messagebus.UdsIdentificationData;
import com.bosch.ebike.bes3.messagebus.Uint16Message;
import com.bosch.ebike.bes3.messagebus.Uint16NormFactor1000Message;
import com.bosch.ebike.bes3.messagebus.Uint16NormFactor100Message;
import com.bosch.ebike.bes3.messagebus.Uint16NormFactor10Message;
import com.bosch.ebike.bes3.messagebus.Uint32Message;
import com.bosch.ebike.bes3.messagebus.Uint32NormFactor1000Message;
import com.bosch.ebike.bes3.messagebus.Uint8Message;
import com.bosch.ebike.bes3.messagebus.Uint8NormFactor10Message;
import com.bosch.ebike.bes3.messagebus.UnitEnumMessage;
import com.bosch.ebike.bes3.messagebus.UuidNullable;
import com.bosch.ebike.bes3.messagebus.VectorOf5StringsWithLength15;
import com.bosch.ebike.bes3.messagebus.WalkAssistConfiguration;
import com.bosch.ebike.bes3.messagebus.WalkAssistConfigurationOem;
import com.bosch.ebike.messagebus.constants.AntiLockBrakeSystemAddresses;
import com.bosch.ebike.messagebus.constants.Battery2Addresses;
import com.bosch.ebike.messagebus.constants.BatteryAddresses;
import com.bosch.ebike.messagebus.constants.BoschDiagnoseAppAddresses;
import com.bosch.ebike.messagebus.constants.ConnectModuleAddresses;
import com.bosch.ebike.messagebus.constants.DriveUnitAddresses;
import com.bosch.ebike.messagebus.constants.HeadUnitAddresses;
import com.bosch.ebike.messagebus.constants.RemoteControlAddresses;
import com.bosch.ebike.messagebus.internal.Address;
import com.google.protobuf.Empty;
import com.google.protobuf.GeneratedMessageV3;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.MessageLite;
import com.google.protobuf.util.JsonFormat;
import com.google.protobuf.util.JsonFormat.Parser;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 2,
   xi = 48,
   d1 = "\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0000\u001a\u001e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007\u001a\u001e\u0010\b\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\t\u00a8\u0006\n",
   d2 = {
         "decodeJsonPayload",
         "Lcom/google/protobuf/MessageLite;",
         "address",
         "Lcom/bosch/ebike/messagebus/internal/Address;",
         "isResponse",
         "",
         "payload",
         "",
         "decodePayload",
         "",
         "MessageBus"
   }
)
public final class PayloadKt {
   // Kotlin: geprüfte Ausnahme unverändert weiterwerfen (wie im Bytecode);
   // der Original-Bytecode hat kein Exceptions-Attribut, die Signatur bleibt deshalb unverändert.
   @SuppressWarnings("unchecked")
   private static <E extends Throwable> E sneakyThrow(Throwable e) throws E {
      throw (E)e;
   }

   @NotNull
   public static final MessageLite decodePayload(@NotNull Address address, boolean isResponse, @NotNull byte[] payload) {
      Intrinsics.checkNotNullParameter(address, "address");
      Intrinsics.checkNotNullParameter(payload, "payload");
      // try-Block über den ganzen Decompilat-Körper (Einrückung des maschinellen Decompilats unverändert)
      try {
      Address var3 = address;
      MessageLite var4;
      if (Intrinsics.areEqual(var3, AntiLockBrakeSystemAddresses.ABS_CALIBRATION_TYPE.getAddress())) {
         var4 = SafeShortString.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, AntiLockBrakeSystemAddresses.ABS_MODE.getAddress())) {
         var4 = String15Message.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, AntiLockBrakeSystemAddresses.ABS_RELEASED_AFTER_ASSEMBLY.getAddress())) {
         var4 = BooleanMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, AntiLockBrakeSystemAddresses.ANTI_LOCK_BRAKE_SYSTEM_FEATURE_PROPERTIES_RELEASE3.getAddress())) {
         var4 = AntiLockBrakeSystemFeaturePropertiesRelease3.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, AntiLockBrakeSystemAddresses.AVAILABLE_ABS_MODES.getAddress())) {
         var4 = VectorOf5StringsWithLength15.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, AntiLockBrakeSystemAddresses.BOOTLOADER_SOFTWARE_VERSION.getAddress())) {
         var4 = SoftwareVersion.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, AntiLockBrakeSystemAddresses.BRAKE_HOSE_LENGTH_FROM_FRONT_ANTI_LOCK_BRAKE_SYSTEM_TO_WHEEL_CALIPER.getAddress())) {
         var4 = SafeUint16.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, AntiLockBrakeSystemAddresses.BRAKE_HOSE_LENGTH_FROM_MASTER_CYLINDER_TO_FRONT_ANTI_LOCK_BRAKE_SYSTEM.getAddress())) {
         var4 = SafeUint16.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, AntiLockBrakeSystemAddresses.COMPONENT_LOCKED.getAddress())) {
         var4 = BooleanMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, AntiLockBrakeSystemAddresses.COMPONENT_LOCK_CONFIGURATION.getAddress())) {
         var4 = ComponentLockConfiguration.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, AntiLockBrakeSystemAddresses.EXECUTE_INFORMATION_MANAGER_COMMAND_BOSCH.getAddress())) {
         var4 = isResponse ? ExecuteInformationManagerCommandReturn.parseFrom(payload) : ExecuteInformationManagerCommandParameters.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "if (isResponse) {\n      \u2026.parseFrom(payload)\n    }");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, AntiLockBrakeSystemAddresses.EXECUTE_INFORMATION_MANAGER_COMMAND_IBD.getAddress())) {
         var4 = isResponse ? ExecuteInformationManagerCommandReturn.parseFrom(payload) : ExecuteInformationManagerCommandParameters.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "if (isResponse) {\n      \u2026.parseFrom(payload)\n    }");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, AntiLockBrakeSystemAddresses.EXECUTE_INFORMATION_MANAGER_COMMAND_OEM.getAddress())) {
         var4 = isResponse ? ExecuteInformationManagerCommandReturn.parseFrom(payload) : ExecuteInformationManagerCommandParameters.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "if (isResponse) {\n      \u2026.parseFrom(payload)\n    }");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, AntiLockBrakeSystemAddresses.EXECUTE_INFORMATION_MANAGER_COMMAND_SP.getAddress())) {
         var4 = isResponse ? ExecuteInformationManagerCommandReturn.parseFrom(payload) : ExecuteInformationManagerCommandParameters.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "if (isResponse) {\n      \u2026.parseFrom(payload)\n    }");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, AntiLockBrakeSystemAddresses.FRONT_BRAKE_DISC_SIZE.getAddress())) {
         var4 = SafeUint16.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, AntiLockBrakeSystemAddresses.FRONT_BRAKE_FOUNDATION.getAddress())) {
         var4 = SafeShortString.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, AntiLockBrakeSystemAddresses.FRONT_WHEEL_CIRCUMFERENCE.getAddress())) {
         var4 = SafeUint16NormFactor10.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, AntiLockBrakeSystemAddresses.FRONT_WHEEL_SPEED_SENSOR_ASSEMBLY_TEST_RESULT.getAddress())) {
         var4 = TestResultEnumMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, AntiLockBrakeSystemAddresses.HARDWARE_SOFTWARE_VERSION.getAddress())) {
         var4 = ShortVersion.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, AntiLockBrakeSystemAddresses.HARDWARE_VERSION.getAddress())) {
         var4 = ShortVersion.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, AntiLockBrakeSystemAddresses.IN_SOFTWARE_INSTALLATION_STATE.getAddress())) {
         var4 = BooleanMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, AntiLockBrakeSystemAddresses.IS_SAMPLE_SOFTWARE.getAddress())) {
         var4 = BooleanMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, AntiLockBrakeSystemAddresses.IS_TWO_CHANNEL_SYSTEM.getAddress())) {
         var4 = BooleanMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, AntiLockBrakeSystemAddresses.MANUFACTURING_DATE.getAddress())) {
         var4 = DateDDMMYYYY.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, AntiLockBrakeSystemAddresses.NUMBER_OF_SOFTWARE_UPDATES.getAddress())) {
         var4 = Uint16Message.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, AntiLockBrakeSystemAddresses.PART_NUMBER.getAddress())) {
         var4 = PartNumber.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, AntiLockBrakeSystemAddresses.PRODUCT_CODE.getAddress())) {
         var4 = ProductCode.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, AntiLockBrakeSystemAddresses.PRODUCT_NAME.getAddress())) {
         var4 = ProductName.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, AntiLockBrakeSystemAddresses.REAR_WHEEL_SPEED_SENSOR_ASSEMBLY_TEST_RESULT.getAddress())) {
         var4 = TestResultEnumMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, AntiLockBrakeSystemAddresses.RESET_WHEEL_SPEED_SENSOR_ASSEMBLY_TEST_RESULT.getAddress())) {
         var4 = isResponse ? Empty.newBuilder().build() : Empty.newBuilder().build();
         Intrinsics.checkNotNullExpressionValue(var4, "if (isResponse) {\n      \u2026ewBuilder().build()\n    }");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, AntiLockBrakeSystemAddresses.SERIAL_NUMBER.getAddress())) {
         var4 = SerialNumber.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, AntiLockBrakeSystemAddresses.SIGNAL_LAMP_CONTROL.getAddress())) {
         var4 = SignalLampControl.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, AntiLockBrakeSystemAddresses.SOFTWARE_VERSION.getAddress())) {
         var4 = SoftwareVersion.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, AntiLockBrakeSystemAddresses.TRIGGER_FRONT_WHEEL_SPEED_SENSOR_ASSEMBLY_TEST.getAddress())) {
         var4 = isResponse ? Empty.newBuilder().build() : Empty.newBuilder().build();
         Intrinsics.checkNotNullExpressionValue(var4, "if (isResponse) {\n      \u2026ewBuilder().build()\n    }");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, AntiLockBrakeSystemAddresses.TRIGGER_REAR_WHEEL_SPEED_SENSOR_ASSEMBLY_TEST.getAddress())) {
         var4 = isResponse ? Empty.newBuilder().build() : Empty.newBuilder().build();
         Intrinsics.checkNotNullExpressionValue(var4, "if (isResponse) {\n      \u2026ewBuilder().build()\n    }");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, Battery2Addresses.BOOTLOADER_SOFTWARE_VERSION.getAddress())) {
         var4 = SoftwareVersion.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, Battery2Addresses.BUTTON_PRESSED.getAddress())) {
         var4 = BooleanMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, Battery2Addresses.COMPONENT_LOCKED.getAddress())) {
         var4 = BooleanMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, Battery2Addresses.COMPONENT_LOCK_CONFIGURATION.getAddress())) {
         var4 = ComponentLockConfiguration.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, Battery2Addresses.DEACTIVATE.getAddress())) {
         var4 = BooleanMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, Battery2Addresses.DEACTIVATION_INDICATION.getAddress())) {
         var4 = BooleanMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, Battery2Addresses.DELIVERED_WH_OVER_LIFETIME.getAddress())) {
         var4 = Uint32Message.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, Battery2Addresses.DURATION_IN_THERMAL_PROTECTION.getAddress())) {
         var4 = Uint32Message.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, Battery2Addresses.ENABLE_BUTTON_TEST_MODE.getAddress())) {
         var4 = BooleanMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, Battery2Addresses.ENABLE_LED_TEST_MODE.getAddress())) {
         var4 = BooleanMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, Battery2Addresses.EXECUTE_INFORMATION_MANAGER_COMMAND_BOSCH.getAddress())) {
         var4 = isResponse ? ExecuteInformationManagerCommandReturn.parseFrom(payload) : ExecuteInformationManagerCommandParameters.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "if (isResponse) {\n      \u2026.parseFrom(payload)\n    }");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, Battery2Addresses.EXECUTE_INFORMATION_MANAGER_COMMAND_IBD.getAddress())) {
         var4 = isResponse ? ExecuteInformationManagerCommandReturn.parseFrom(payload) : ExecuteInformationManagerCommandParameters.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "if (isResponse) {\n      \u2026.parseFrom(payload)\n    }");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, Battery2Addresses.EXECUTE_INFORMATION_MANAGER_COMMAND_OEM.getAddress())) {
         var4 = isResponse ? ExecuteInformationManagerCommandReturn.parseFrom(payload) : ExecuteInformationManagerCommandParameters.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "if (isResponse) {\n      \u2026.parseFrom(payload)\n    }");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, Battery2Addresses.EXECUTE_INFORMATION_MANAGER_COMMAND_SP.getAddress())) {
         var4 = isResponse ? ExecuteInformationManagerCommandReturn.parseFrom(payload) : ExecuteInformationManagerCommandParameters.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "if (isResponse) {\n      \u2026.parseFrom(payload)\n    }");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, Battery2Addresses.FEATURE_PROPERTIES_RELEASE1.getAddress())) {
         var4 = BatteryFeaturePropertiesRelease1.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, Battery2Addresses.HARDWARE_SOFTWARE_VERSION.getAddress())) {
         var4 = ShortVersion.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, Battery2Addresses.HARDWARE_VERSION.getAddress())) {
         var4 = ShortVersion.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, Battery2Addresses.IN_SOFTWARE_INSTALLATION_STATE.getAddress())) {
         var4 = BooleanMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, Battery2Addresses.IS_SAMPLE_SOFTWARE.getAddress())) {
         var4 = BooleanMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, Battery2Addresses.LAST_END_OF_CHARGE_VOLTAGE.getAddress())) {
         var4 = Uint16NormFactor10Message.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, Battery2Addresses.LED_TEST_PATTERN_ON.getAddress())) {
         var4 = BooleanMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, Battery2Addresses.MANUFACTURING_DATE.getAddress())) {
         var4 = DateDDMMYYYY.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, Battery2Addresses.MAXIMUM_CHARGING_CURRENT.getAddress())) {
         var4 = Int16NormFactor10Message.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, Battery2Addresses.MAXIMUM_PACK_TEMPERATURE.getAddress())) {
         var4 = Int16NormFactor10Message.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, Battery2Addresses.MINIMUM_PACK_TEMPERATURE.getAddress())) {
         var4 = Int16NormFactor10Message.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, Battery2Addresses.NUMBER_OF_FULL_CHARGE_CYCLES.getAddress())) {
         var4 = Uint16NormFactor10Message.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, Battery2Addresses.PART_NUMBER.getAddress())) {
         var4 = PartNumber.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, Battery2Addresses.PRESENT_CELL_TEMPERATURE.getAddress())) {
         var4 = Int16Message.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, Battery2Addresses.PRESENT_CELL_VOLTAGE.getAddress())) {
         var4 = Uint16Message.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, Battery2Addresses.PRODUCT_CODE.getAddress())) {
         var4 = ProductCode.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, Battery2Addresses.PRODUCT_NAME.getAddress())) {
         var4 = ProductName.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, Battery2Addresses.REMAINING_ENERGY.getAddress())) {
         var4 = Uint16NormFactor10Message.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, Battery2Addresses.SERIAL_NUMBER.getAddress())) {
         var4 = SerialNumber.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, Battery2Addresses.SOFTWARE_VERSION.getAddress())) {
         var4 = SoftwareVersion.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, Battery2Addresses.SO_C_LOWER_LIMIT.getAddress())) {
         var4 = Uint8Message.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, Battery2Addresses.SO_C_UPPER_LIMIT.getAddress())) {
         var4 = Uint8Message.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, Battery2Addresses.STATE_OF_CHARGE.getAddress())) {
         var4 = Uint8Message.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, BatteryAddresses.BOOTLOADER_SOFTWARE_VERSION.getAddress())) {
         var4 = SoftwareVersion.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, BatteryAddresses.BUTTON_PRESSED.getAddress())) {
         var4 = BooleanMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, BatteryAddresses.CHARGER_CONNECTED.getAddress())) {
         var4 = BooleanMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, BatteryAddresses.CHARGING_ACTIVE.getAddress())) {
         var4 = BooleanMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, BatteryAddresses.COMPONENT_LOCKED.getAddress())) {
         var4 = BooleanMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, BatteryAddresses.COMPONENT_LOCK_CONFIGURATION.getAddress())) {
         var4 = ComponentLockConfiguration.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, BatteryAddresses.DEACTIVATE.getAddress())) {
         var4 = BooleanMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, BatteryAddresses.DEACTIVATION_INDICATION.getAddress())) {
         var4 = BooleanMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, BatteryAddresses.DELIVERED_WH_OVER_LIFETIME.getAddress())) {
         var4 = Uint32Message.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, BatteryAddresses.DURATION_IN_THERMAL_PROTECTION.getAddress())) {
         var4 = Uint32Message.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, BatteryAddresses.ENABLE_BUTTON_TEST_MODE.getAddress())) {
         var4 = BooleanMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, BatteryAddresses.ENABLE_LED_TEST_MODE.getAddress())) {
         var4 = BooleanMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, BatteryAddresses.EXECUTE_INFORMATION_MANAGER_COMMAND_BOSCH.getAddress())) {
         var4 = isResponse ? ExecuteInformationManagerCommandReturn.parseFrom(payload) : ExecuteInformationManagerCommandParameters.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "if (isResponse) {\n      \u2026.parseFrom(payload)\n    }");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, BatteryAddresses.EXECUTE_INFORMATION_MANAGER_COMMAND_IBD.getAddress())) {
         var4 = isResponse ? ExecuteInformationManagerCommandReturn.parseFrom(payload) : ExecuteInformationManagerCommandParameters.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "if (isResponse) {\n      \u2026.parseFrom(payload)\n    }");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, BatteryAddresses.EXECUTE_INFORMATION_MANAGER_COMMAND_OEM.getAddress())) {
         var4 = isResponse ? ExecuteInformationManagerCommandReturn.parseFrom(payload) : ExecuteInformationManagerCommandParameters.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "if (isResponse) {\n      \u2026.parseFrom(payload)\n    }");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, BatteryAddresses.EXECUTE_INFORMATION_MANAGER_COMMAND_SP.getAddress())) {
         var4 = isResponse ? ExecuteInformationManagerCommandReturn.parseFrom(payload) : ExecuteInformationManagerCommandParameters.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "if (isResponse) {\n      \u2026.parseFrom(payload)\n    }");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, BatteryAddresses.FEATURE_PROPERTIES_RELEASE1.getAddress())) {
         var4 = BatteryFeaturePropertiesRelease1.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, BatteryAddresses.HARDWARE_SOFTWARE_VERSION.getAddress())) {
         var4 = ShortVersion.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, BatteryAddresses.HARDWARE_VERSION.getAddress())) {
         var4 = ShortVersion.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, BatteryAddresses.IN_SOFTWARE_INSTALLATION_STATE.getAddress())) {
         var4 = BooleanMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, BatteryAddresses.IS_SAMPLE_SOFTWARE.getAddress())) {
         var4 = BooleanMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, BatteryAddresses.LAST_END_OF_CHARGE_VOLTAGE.getAddress())) {
         var4 = Uint16NormFactor10Message.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, BatteryAddresses.LED_TEST_PATTERN_ON.getAddress())) {
         var4 = BooleanMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, BatteryAddresses.MANUFACTURING_DATE.getAddress())) {
         var4 = DateDDMMYYYY.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, BatteryAddresses.MAXIMUM_CHARGING_CURRENT.getAddress())) {
         var4 = Int16NormFactor10Message.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, BatteryAddresses.MAXIMUM_PACK_TEMPERATURE.getAddress())) {
         var4 = Int16NormFactor10Message.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, BatteryAddresses.MINIMUM_PACK_TEMPERATURE.getAddress())) {
         var4 = Int16NormFactor10Message.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, BatteryAddresses.NUMBER_OF_FULL_CHARGE_CYCLES.getAddress())) {
         var4 = Uint16NormFactor10Message.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, BatteryAddresses.PART_NUMBER.getAddress())) {
         var4 = PartNumber.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, BatteryAddresses.PRESENT_CELL_TEMPERATURE.getAddress())) {
         var4 = Int16Message.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, BatteryAddresses.PRESENT_CELL_VOLTAGE.getAddress())) {
         var4 = Uint16Message.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, BatteryAddresses.PRODUCT_CODE.getAddress())) {
         var4 = ProductCode.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, BatteryAddresses.PRODUCT_NAME.getAddress())) {
         var4 = ProductName.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, BatteryAddresses.REMAINING_ENERGY.getAddress())) {
         var4 = Uint16NormFactor10Message.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, BatteryAddresses.REMAINING_ENERGY_FOR_RIDER.getAddress())) {
         var4 = Uint16NormFactor10Message.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, BatteryAddresses.SERIAL_NUMBER.getAddress())) {
         var4 = SerialNumber.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, BatteryAddresses.SERVICE_CHARGE_STATE.getAddress())) {
         var4 = ServiceChargeStateEnumMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, BatteryAddresses.SOFTWARE_VERSION.getAddress())) {
         var4 = SoftwareVersion.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, BatteryAddresses.SO_C_LOWER_LIMIT.getAddress())) {
         var4 = Uint8Message.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, BatteryAddresses.SO_C_UPPER_LIMIT.getAddress())) {
         var4 = Uint8Message.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, BatteryAddresses.STATE_OF_CHARGE.getAddress())) {
         var4 = Uint8Message.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, BoschDiagnoseAppAddresses.DATA_MODEL_VERSION.getAddress())) {
         var4 = SoftwareVersion.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, ConnectModuleAddresses.ALARM_FEATURE_ENABLED_CONFIGURATION.getAddress())) {
         var4 = AlarmFeatureEnabledConfiguration.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, ConnectModuleAddresses.ALARM_FEATURE_SETTINGS.getAddress())) {
         var4 = BcmAlarmFeatureSettings.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, ConnectModuleAddresses.BATTERY_STATUS.getAddress())) {
         var4 = BatteryStatusEnumMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, ConnectModuleAddresses.BATTERY_VOLTAGE.getAddress())) {
         var4 = Uint16Message.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, ConnectModuleAddresses.BOOTLOADER_SOFTWARE_VERSION.getAddress())) {
         var4 = SoftwareVersion.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, ConnectModuleAddresses.COMPONENT_LOCKED.getAddress())) {
         var4 = BooleanMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, ConnectModuleAddresses.COMPONENT_LOCK_CONFIGURATION.getAddress())) {
         var4 = ComponentLockConfiguration.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, ConnectModuleAddresses.EXECUTE_INFORMATION_MANAGER_COMMAND_BOSCH.getAddress())) {
         var4 = isResponse ? ExecuteInformationManagerCommandReturn.parseFrom(payload) : ExecuteInformationManagerCommandParameters.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "if (isResponse) {\n      \u2026.parseFrom(payload)\n    }");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, ConnectModuleAddresses.EXECUTE_INFORMATION_MANAGER_COMMAND_IBD.getAddress())) {
         var4 = isResponse ? ExecuteInformationManagerCommandReturn.parseFrom(payload) : ExecuteInformationManagerCommandParameters.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "if (isResponse) {\n      \u2026.parseFrom(payload)\n    }");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, ConnectModuleAddresses.EXECUTE_INFORMATION_MANAGER_COMMAND_OEM.getAddress())) {
         var4 = isResponse ? ExecuteInformationManagerCommandReturn.parseFrom(payload) : ExecuteInformationManagerCommandParameters.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "if (isResponse) {\n      \u2026.parseFrom(payload)\n    }");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, ConnectModuleAddresses.EXECUTE_INFORMATION_MANAGER_COMMAND_SP.getAddress())) {
         var4 = isResponse ? ExecuteInformationManagerCommandReturn.parseFrom(payload) : ExecuteInformationManagerCommandParameters.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "if (isResponse) {\n      \u2026.parseFrom(payload)\n    }");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, ConnectModuleAddresses.HARDWARE_SOFTWARE_VERSION.getAddress())) {
         var4 = ShortVersion.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, ConnectModuleAddresses.HARDWARE_VERSION.getAddress())) {
         var4 = ShortVersion.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, ConnectModuleAddresses.IN_SOFTWARE_INSTALLATION_STATE.getAddress())) {
         var4 = BooleanMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, ConnectModuleAddresses.IS_SAMPLE_SOFTWARE.getAddress())) {
         var4 = BooleanMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, ConnectModuleAddresses.LATEST_GNSS_TIMESTAMP.getAddress())) {
         var4 = TimestampNullable.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, ConnectModuleAddresses.MANUFACTURING_DATE.getAddress())) {
         var4 = DateDDMMYYYY.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, ConnectModuleAddresses.MODEM_FIRMWARE_VERSION.getAddress())) {
         var4 = ModemFirmwareVersionNullable.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, ConnectModuleAddresses.PART_NUMBER.getAddress())) {
         var4 = PartNumber.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, ConnectModuleAddresses.PRODUCTION_LINE.getAddress())) {
         var4 = ProductionLine.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, ConnectModuleAddresses.PRODUCTION_PLANT_CODE.getAddress())) {
         var4 = ProductionPlantCode.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, ConnectModuleAddresses.PRODUCT_CODE.getAddress())) {
         var4 = ProductCode.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, ConnectModuleAddresses.PRODUCT_NAME.getAddress())) {
         var4 = ProductName.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, ConnectModuleAddresses.SERIAL_NUMBER.getAddress())) {
         var4 = SerialNumber.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, ConnectModuleAddresses.SHIPPING_MODE.getAddress())) {
         var4 = BooleanMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, ConnectModuleAddresses.SOFTWARE_VERSION.getAddress())) {
         var4 = SoftwareVersion.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, ConnectModuleAddresses.TRANSPORTATION_MODE_CONFIGURATION.getAddress())) {
         var4 = TransportationModeConfiguration.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.ACTIVE_ASSIST_MODES.getAddress())) {
         var4 = ArrayOf4ActiveAssistModeIdentifier.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.ADDING_ASSIST_MODES_LOCKED.getAddress())) {
         var4 = BooleanMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.ALWAYS_SHOW_BIKE_SPEED_IN_DISPLAY.getAddress())) {
         var4 = BooleanMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.ASSIST_MODE.getAddress())) {
         var4 = Uint8Message.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.ASSIST_MODE_COLORS.getAddress())) {
         var4 = ArrayOf5Uint32.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.ASSIST_MODE_IS_OEM_ADJUSTABLE.getAddress())) {
         var4 = isResponse ? BooleanMessage.parseFrom(payload) : ConfigId.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "if (isResponse) {\n      \u2026.parseFrom(payload)\n    }");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.ASSIST_MODE_LONG_NAMES.getAddress())) {
         var4 = AssistModeLongNames.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.ASSIST_MODE_SHORT_NAMES.getAddress())) {
         var4 = AssistModeShortNames.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.ASSIST_MODE_STRENGTH.getAddress())) {
         var4 = isResponse ? Uint32Message.parseFrom(payload) : ConfigId.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "if (isResponse) {\n      \u2026.parseFrom(payload)\n    }");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.AVAILABLE_ASSIST_MODES_LOWER.getAddress())) {
         var4 = ArrayOf8AssistModeIdentifier.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.AVAILABLE_ASSIST_MODES_UPPER.getAddress())) {
         var4 = ArrayOf8AssistModeIdentifier.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.AVERAGE_RIDER_CADENCE.getAddress())) {
         var4 = Int16Message.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.BATTERY_KEY_LOCK_NUMBER.getAddress())) {
         var4 = String30Message.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.BIKE_CATEGORY.getAddress())) {
         var4 = BikeCategoryEnumMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.BIKE_CATEGORY_CONFIGURATION.getAddress())) {
         var4 = BikeCategoryConfiguration.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.BIKE_ID.getAddress())) {
         var4 = UuidNullable.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.BIKE_LIGHT.getAddress())) {
         var4 = BooleanMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.BIKE_LIGHT_AVAILABLE.getAddress())) {
         var4 = BooleanMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.BIKE_LIGHT_CONFIGURATION.getAddress())) {
         var4 = BikeLightConfigurationEnumMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.BIKE_LIGHT_CONFIGURATION_OEM.getAddress())) {
         var4 = BikeLightConfigurationOem.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.BIKE_LIGHT_POWER.getAddress())) {
         var4 = Uint8NormFactor10Message.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.BIKE_SPEED.getAddress())) {
         var4 = Uint16NormFactor100Message.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.BOOTLOADER_SOFTWARE_VERSION.getAddress())) {
         var4 = SoftwareVersion.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.COMPONENT_LOCKED.getAddress())) {
         var4 = BooleanMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.COMPONENT_LOCK_CONFIGURATION.getAddress())) {
         var4 = ComponentLockConfiguration.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.CONNECT_MODULE_READY.getAddress())) {
         var4 = BooleanMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.DISPLAYED_BIKE_SPEED.getAddress())) {
         var4 = Uint16NormFactor100Message.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.DISTRACTED_RIDING_ALERT.getAddress())) {
         var4 = BooleanMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.DRIVE_UNIT_FEATURE_PROPERTIES_RELEASE1.getAddress())) {
         var4 = DriveUnitFeaturePropertiesRelease1.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.DRIVE_UNIT_FEATURE_PROPERTIES_RELEASE2.getAddress())) {
         var4 = DriveUnitFeaturePropertiesRelease2.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.DRIVE_UNIT_FEATURE_PROPERTIES_RELEASE3.getAddress())) {
         var4 = DriveUnitFeaturePropertiesRelease3.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.EXECUTE_INFORMATION_MANAGER_COMMAND_BOSCH.getAddress())) {
         var4 = isResponse ? ExecuteInformationManagerCommandReturn.parseFrom(payload) : ExecuteInformationManagerCommandParameters.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "if (isResponse) {\n      \u2026.parseFrom(payload)\n    }");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.EXECUTE_INFORMATION_MANAGER_COMMAND_IBD.getAddress())) {
         var4 = isResponse ? ExecuteInformationManagerCommandReturn.parseFrom(payload) : ExecuteInformationManagerCommandParameters.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "if (isResponse) {\n      \u2026.parseFrom(payload)\n    }");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.EXECUTE_INFORMATION_MANAGER_COMMAND_OEM.getAddress())) {
         var4 = isResponse ? ExecuteInformationManagerCommandReturn.parseFrom(payload) : ExecuteInformationManagerCommandParameters.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "if (isResponse) {\n      \u2026.parseFrom(payload)\n    }");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.EXECUTE_INFORMATION_MANAGER_COMMAND_SP.getAddress())) {
         var4 = isResponse ? ExecuteInformationManagerCommandReturn.parseFrom(payload) : ExecuteInformationManagerCommandParameters.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "if (isResponse) {\n      \u2026.parseFrom(payload)\n    }");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.EXTENDED_BIKE_SPEED.getAddress())) {
         var4 = ExtendedBikeSpeed.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.FRONT_ANTI_LOCK_BRAKE_SYSTEM_ASSEMBLED.getAddress())) {
         var4 = BooleanMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.GEARING_SYSTEM.getAddress())) {
         var4 = String40Message.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.GEARSHIFT_APPLICATION_AVAILABLE.getAddress())) {
         var4 = IdentifierAvailableApplication.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.GEARSHIFT_APPLICATION_REQUIRED.getAddress())) {
         var4 = ApplicationIdentifier.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.GET_ASSIST_MODE_INFORMATION.getAddress())) {
         var4 = isResponse ? AssistModeInformationNullable.parseFrom(payload) : ConfigId.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "if (isResponse) {\n      \u2026.parseFrom(payload)\n    }");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.GET_ASSIST_MODE_STATISTICS.getAddress())) {
         var4 = isResponse ? AssistModeStatisticsNullable.parseFrom(payload) : ConfigId.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "if (isResponse) {\n      \u2026.parseFrom(payload)\n    }");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.HARDWARE_SOFTWARE_VERSION.getAddress())) {
         var4 = ShortVersion.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.HARDWARE_VERSION.getAddress())) {
         var4 = ShortVersion.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.HIGH_POWER_PORT_ACTIVE.getAddress())) {
         var4 = BooleanMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.IN_SOFTWARE_INSTALLATION_STATE.getAddress())) {
         var4 = BooleanMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.IS_SAMPLE_SOFTWARE.getAddress())) {
         var4 = BooleanMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.LOW_POWER_PORT_ACTIVE.getAddress())) {
         var4 = BooleanMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.MANUFACTURING_DATE.getAddress())) {
         var4 = DateDDMMYYYY.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.MAXIMUM_ASSISTANCE_SPEED.getAddress())) {
         var4 = Uint16NormFactor100Message.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.MAXIMUM_ASSISTANCE_SPEED_IBD.getAddress())) {
         var4 = Uint16NormFactor100Message.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.MAXIMUM_AVAILABLE_MOTOR_POWER.getAddress())) {
         var4 = MaximumAvailableMotorPower.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.MAXIMUM_AVAILABLE_MOTOR_TORQUE.getAddress())) {
         var4 = MaximumAvailableMotorTorque.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.MAXIMUM_GEAR_RATIO.getAddress())) {
         var4 = Uint16NormFactor100Message.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.MOTOR_CUT_OFF_DISTANCE.getAddress())) {
         var4 = Uint16Message.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.MOTOR_POWER_CONFIGURATION.getAddress())) {
         var4 = MotorPowerConfiguration.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.MULTI_PURPOSE_PORT_STATUS.getAddress())) {
         var4 = MultiPurposePortConfigurationEnumMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.ODOMETER.getAddress())) {
         var4 = Uint32Message.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.OEM_BIKE_ID.getAddress())) {
         var4 = String30Message.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.OEM_BIKE_MODEL_ID.getAddress())) {
         var4 = String200Message.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.OEM_BRAND_IDENTIFIER.getAddress())) {
         var4 = String30Message.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.OEM_BRAND_NAME.getAddress())) {
         var4 = String30Message.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.OEM_FREE_TEXT_FIELD.getAddress())) {
         var4 = String30Message.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.OEM_MANUFACTURING_DATE.getAddress())) {
         var4 = DateDDMMYYYY.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.OEM_MANUFACTURING_LINE.getAddress())) {
         var4 = String30Message.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.OEM_MANUFACTURING_LOCATION.getAddress())) {
         var4 = String30Message.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.OEM_MULTI_PURPOSE_PORT_CONFIGURATION.getAddress())) {
         var4 = OemMultiPurposePortConfiguration.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.OEM_PORT_CONFIGURATION.getAddress())) {
         var4 = OemPortConfiguration.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.OEM_SPEED_SOURCE_CONFIGURATION.getAddress())) {
         var4 = OemSpeedSourceConfiguration.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.PART_NUMBER.getAddress())) {
         var4 = PartNumber.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.POWER_ON_TIME.getAddress())) {
         var4 = Uint16Message.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.POWER_ON_TIME_WITH_MOTOR_SUPPORT.getAddress())) {
         var4 = Uint16Message.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.PRODUCTION_PLANT_CODE.getAddress())) {
         var4 = ProductionPlantCode.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.PRODUCT_APPLICATION_AVAILABLE.getAddress())) {
         var4 = IdentifierAvailableApplication.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.PRODUCT_APPLICATION_REQUIRED.getAddress())) {
         var4 = ApplicationIdentifier.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.PRODUCT_CODE.getAddress())) {
         var4 = ProductCode.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.PRODUCT_LINE.getAddress())) {
         var4 = String40Message.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.PRODUCT_NAME.getAddress())) {
         var4 = ProductName.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.RANGE_EXTENDER_READY.getAddress())) {
         var4 = BooleanMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.READ_UDAM_DEFAULT_VALUES.getAddress())) {
         var4 = isResponse ? UdamParams.parseFrom(payload) : ConfigId.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "if (isResponse) {\n      \u2026.parseFrom(payload)\n    }");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.READ_UDAM_LIMITS.getAddress())) {
         var4 = isResponse ? UdamLimits.parseFrom(payload) : ConfigId.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "if (isResponse) {\n      \u2026.parseFrom(payload)\n    }");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.READ_UDAM_VALUES.getAddress())) {
         var4 = isResponse ? UdamParams.parseFrom(payload) : ConfigId.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "if (isResponse) {\n      \u2026.parseFrom(payload)\n    }");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.REAR_WHEEL_CIRCUMFERENCE_OEM.getAddress())) {
         var4 = SafeUint16NormFactor10.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.REAR_WHEEL_CIRCUMFERENCE_USER.getAddress())) {
         var4 = Uint16NormFactor10Message.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.REAR_WHEEL_CIRCUMFERENCE_USER_LIMITS.getAddress())) {
         var4 = RearWheelCircumferenceUserLimits.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.REGIO_SPEED_APPLICATION_AVAILABLE.getAddress())) {
         var4 = IdentifierAvailableApplication.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.REGIO_SPEED_APPLICATION_REQUIRED.getAddress())) {
         var4 = ApplicationIdentifier.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.REQUIRED_ASSIST_MODES_LOWER.getAddress())) {
         var4 = ArrayOf8AssistModeIdentifier.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.REQUIRED_ASSIST_MODES_UPPER.getAddress())) {
         var4 = ArrayOf8AssistModeIdentifier.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.RESET_ALL_UDAM_VALUES.getAddress())) {
         var4 = isResponse ? Empty.newBuilder().build() : Empty.newBuilder().build();
         Intrinsics.checkNotNullExpressionValue(var4, "if (isResponse) {\n      \u2026ewBuilder().build()\n    }");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.RESET_RANGE_CALCULATION.getAddress())) {
         var4 = isResponse ? BooleanMessage.parseFrom(payload) : Empty.newBuilder().build();
         Intrinsics.checkNotNullExpressionValue(var4, "if (isResponse) {\n      \u2026ewBuilder().build()\n    }");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.RESET_RIDE_STATISTICS.getAddress())) {
         var4 = isResponse ? BooleanMessage.parseFrom(payload) : Empty.newBuilder().build();
         Intrinsics.checkNotNullExpressionValue(var4, "if (isResponse) {\n      \u2026ewBuilder().build()\n    }");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.RESET_UDAM_VALUES.getAddress())) {
         var4 = isResponse ? BooleanMessage.parseFrom(payload) : ConfigId.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "if (isResponse) {\n      \u2026.parseFrom(payload)\n    }");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.RIDE_STATISTICS.getAddress())) {
         var4 = RideStatistics.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.ROAD_SLOPE.getAddress())) {
         var4 = Int8Message.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.SERIAL_NUMBER.getAddress())) {
         var4 = SerialNumber.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.SET_UDAM_VALUES_PARAMETERS.getAddress())) {
         var4 = isResponse ? BooleanMessage.parseFrom(payload) : SetUdamValuesParameters.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "if (isResponse) {\n      \u2026.parseFrom(payload)\n    }");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.SOFTWARE_VERSION.getAddress())) {
         var4 = SoftwareVersion.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.SPEED_BIKE_SIGNAL_LAMP_REQUIRED.getAddress())) {
         var4 = BooleanMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.SPEED_DISPLAY_TOLERANCE.getAddress())) {
         var4 = Uint8Message.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.SPEED_MANIPULATION_STATUS.getAddress())) {
         var4 = SpeedManipulationStatus.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.SPEED_SOURCE.getAddress())) {
         var4 = SpeedSourceConfigurationEnumMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.START_ASSIST_MODE_CONFIGURATION.getAddress())) {
         var4 = StartAssistModePositionEnumMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.START_ASSIST_MODE_CONFIGURATION_OEM.getAddress())) {
         var4 = StartAssistModeConfigurationOem.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.TUNING_DETECTION.getAddress())) {
         var4 = TuningDetectionInformation.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.UDAM_MODIFICATION_POSSIBLE.getAddress())) {
         var4 = BooleanMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.WALK_ASSIST_CONFIGURATION.getAddress())) {
         var4 = WalkAssistConfiguration.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, DriveUnitAddresses.WALK_ASSIST_CONFIGURATION_OEM.getAddress())) {
         var4 = WalkAssistConfigurationOem.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, HeadUnitAddresses.BOOTLOADER_SOFTWARE_VERSION.getAddress())) {
         var4 = SoftwareVersion.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, HeadUnitAddresses.COMPONENT_LOCKED.getAddress())) {
         var4 = BooleanMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, HeadUnitAddresses.COMPONENT_LOCK_CONFIGURATION.getAddress())) {
         var4 = ComponentLockConfiguration.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, HeadUnitAddresses.DISPLAY_BRIGHTNESS_CONFIGURATION.getAddress())) {
         var4 = BrightnessConfiguration.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, HeadUnitAddresses.EXECUTE_INFORMATION_MANAGER_COMMAND_BOSCH.getAddress())) {
         var4 = isResponse ? ExecuteInformationManagerCommandReturn.parseFrom(payload) : ExecuteInformationManagerCommandParameters.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "if (isResponse) {\n      \u2026.parseFrom(payload)\n    }");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, HeadUnitAddresses.EXECUTE_INFORMATION_MANAGER_COMMAND_IBD.getAddress())) {
         var4 = isResponse ? ExecuteInformationManagerCommandReturn.parseFrom(payload) : ExecuteInformationManagerCommandParameters.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "if (isResponse) {\n      \u2026.parseFrom(payload)\n    }");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, HeadUnitAddresses.EXECUTE_INFORMATION_MANAGER_COMMAND_OEM.getAddress())) {
         var4 = isResponse ? ExecuteInformationManagerCommandReturn.parseFrom(payload) : ExecuteInformationManagerCommandParameters.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "if (isResponse) {\n      \u2026.parseFrom(payload)\n    }");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, HeadUnitAddresses.EXECUTE_INFORMATION_MANAGER_COMMAND_SP.getAddress())) {
         var4 = isResponse ? ExecuteInformationManagerCommandReturn.parseFrom(payload) : ExecuteInformationManagerCommandParameters.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "if (isResponse) {\n      \u2026.parseFrom(payload)\n    }");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, HeadUnitAddresses.HARDWARE_SOFTWARE_VERSION.getAddress())) {
         var4 = ShortVersion.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, HeadUnitAddresses.HARDWARE_VERSION.getAddress())) {
         var4 = ShortVersion.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, HeadUnitAddresses.HEAD_UNIT_FEATURE_PROPERTIES_RELEASE1.getAddress())) {
         var4 = HeadUnitFeaturePropertiesRelease1.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, HeadUnitAddresses.HEAD_UNIT_FEATURE_PROPERTIES_RELEASE2.getAddress())) {
         var4 = HeadUnitFeaturePropertiesRelease2.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, HeadUnitAddresses.HEAD_UNIT_FEATURE_PROPERTIES_RELEASE3.getAddress())) {
         var4 = HeadUnitFeaturePropertiesRelease3.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, HeadUnitAddresses.IN_SOFTWARE_INSTALLATION_STATE.getAddress())) {
         var4 = BooleanMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, HeadUnitAddresses.IS_SAMPLE_SOFTWARE.getAddress())) {
         var4 = BooleanMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, HeadUnitAddresses.MANUFACTURING_DATE.getAddress())) {
         var4 = DateDDMMYYYY.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, HeadUnitAddresses.PART_NUMBER.getAddress())) {
         var4 = PartNumber.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, HeadUnitAddresses.PRODUCT_CODE.getAddress())) {
         var4 = ProductCode.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, HeadUnitAddresses.PRODUCT_NAME.getAddress())) {
         var4 = ProductName.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, HeadUnitAddresses.SERIAL_NUMBER.getAddress())) {
         var4 = SerialNumber.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, HeadUnitAddresses.SIGNAL_LAMP_HASH_WITH_ALIVE_COUNTER.getAddress())) {
         var4 = SignalLampHashWithAliveCounter.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, HeadUnitAddresses.SOFTWARE_VERSION.getAddress())) {
         var4 = SoftwareVersion.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, HeadUnitAddresses.UI_PRIORITY.getAddress())) {
         var4 = Uint8Message.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.AMBIENT_BRIGHTNESS.getAddress())) {
         var4 = Uint32NormFactor1000Message.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.ANTI_LOCK_BRAKE_SYSTEM_AVAILABLE.getAddress())) {
         var4 = BooleanMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.ANTI_LOCK_BRAKE_SYSTEM_IN_BOOTLOADER_AVAILABLE.getAddress())) {
         var4 = BooleanMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.ANTI_LOCK_BRAKE_SYSTEM_UDS_IDENTIFICATION_DATA.getAddress())) {
         var4 = UdsIdentificationData.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.AVAILABLE_CONFIGURATION_BACKUP_SLOTS.getAddress())) {
         var4 = Uint8Message.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.BATTERY1_AVAILABLE.getAddress())) {
         var4 = BooleanMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.BATTERY1_IN_BOOTLOADER_AVAILABLE.getAddress())) {
         var4 = BooleanMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.BATTERY1_UDS_IDENTIFICATION_DATA.getAddress())) {
         var4 = UdsIdentificationData.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.BATTERY2_AVAILABLE.getAddress())) {
         var4 = BooleanMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.BATTERY2_IN_BOOTLOADER_AVAILABLE.getAddress())) {
         var4 = BooleanMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.BATTERY2_UDS_IDENTIFICATION_DATA.getAddress())) {
         var4 = UdsIdentificationData.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.BIKE_ID.getAddress())) {
         var4 = UuidNullable.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.BIKE_NAME.getAddress())) {
         var4 = String50Message.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.BLE_CENTRAL_BATTERY_SERVICE_CHANGED.getAddress())) {
         var4 = BleCentralPeripheralBatteryServiceChanged.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.BLE_CENTRAL_BOOKMARK.getAddress())) {
         var4 = isResponse ? BleCentralPeripheralIdentifierNullable.parseFrom(payload) : BleCentralBookmarkParameter.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "if (isResponse) {\n      \u2026.parseFrom(payload)\n    }");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.BLE_CENTRAL_CLEAR_DATABASE.getAddress())) {
         var4 = isResponse ? Empty.newBuilder().build() : Empty.newBuilder().build();
         Intrinsics.checkNotNullExpressionValue(var4, "if (isResponse) {\n      \u2026ewBuilder().build()\n    }");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.BLE_CENTRAL_CONFIGURATION_DATA_CHANGED.getAddress())) {
         var4 = BleCentralPeripheralConfigurationDataChanged.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.BLE_CENTRAL_CONNECT.getAddress())) {
         var4 = isResponse ? Empty.newBuilder().build() : BleCentralPeripheralIdentifier.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "if (isResponse) {\n      \u2026.parseFrom(payload)\n    }");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.BLE_CENTRAL_CONNECTION_DATA_CHANGED.getAddress())) {
         var4 = BleCentralPeripheralConnectionDataChanged.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.BLE_CENTRAL_DATABASE.getAddress())) {
         var4 = BleCentralDatabase.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.BLE_CENTRAL_DISABLE_AUTO_RECONNECT.getAddress())) {
         var4 = isResponse ? Empty.newBuilder().build() : BleCentralPeripheralIdentifier.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "if (isResponse) {\n      \u2026.parseFrom(payload)\n    }");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.BLE_CENTRAL_DISCONNECT.getAddress())) {
         var4 = isResponse ? Empty.newBuilder().build() : BleCentralPeripheralIdentifier.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "if (isResponse) {\n      \u2026.parseFrom(payload)\n    }");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.BLE_CENTRAL_ENABLE_AUTO_RECONNECT.getAddress())) {
         var4 = isResponse ? Empty.newBuilder().build() : BleCentralPeripheralIdentifier.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "if (isResponse) {\n      \u2026.parseFrom(payload)\n    }");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.BLE_CENTRAL_GET_AVAILABLE_DATABASE_SLOTS.getAddress())) {
         var4 = Uint8Message.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.BLE_CENTRAL_GET_BATTERY_SERVICE.getAddress())) {
         var4 = isResponse ? BleBatteryServiceNullable.parseFrom(payload) : BleCentralPeripheralIdentifier.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "if (isResponse) {\n      \u2026.parseFrom(payload)\n    }");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.BLE_CENTRAL_GET_BOSCH_DEVICE_INFORMATION_SERVICE.getAddress())) {
         var4 = isResponse ? BleBoschDeviceInformationServiceNullable.parseFrom(payload) : BleCentralPeripheralIdentifier.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "if (isResponse) {\n      \u2026.parseFrom(payload)\n    }");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.BLE_CENTRAL_GET_CONFIGURATION_DATA.getAddress())) {
         var4 = isResponse ? BleCentralPeripheralConfigurationDataNullable.parseFrom(payload) : BleCentralPeripheralIdentifier.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "if (isResponse) {\n      \u2026.parseFrom(payload)\n    }");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.BLE_CENTRAL_GET_CONNECTION_DATA.getAddress())) {
         var4 = isResponse ? BleCentralPeripheralConnectionDataNullable.parseFrom(payload) : BleCentralPeripheralIdentifier.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "if (isResponse) {\n      \u2026.parseFrom(payload)\n    }");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.BLE_CENTRAL_GET_DEVICE_INFORMATION_SERVICE.getAddress())) {
         var4 = isResponse ? BleDeviceInformationServiceNullable.parseFrom(payload) : BleCentralPeripheralIdentifier.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "if (isResponse) {\n      \u2026.parseFrom(payload)\n    }");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.BLE_CENTRAL_GET_INITIALIZATION_STATE.getAddress())) {
         var4 = isResponse ? BleCentralPeripheralInitializationStateEnumMessageNullable.parseFrom(payload) : BleCentralPeripheralIdentifier.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "if (isResponse) {\n      \u2026.parseFrom(payload)\n    }");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.BLE_CENTRAL_GET_PERIPHERAL_FOR_BUTTON_DEVICE.getAddress())) {
         var4 = isResponse ? BleCentralPeripheralIdentifierNullable.parseFrom(payload) : ButtonDeviceEnumMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "if (isResponse) {\n      \u2026.parseFrom(payload)\n    }");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.BLE_CENTRAL_INITIALIZATION_STATE_CHANGED.getAddress())) {
         var4 = BleCentralPeripheralInitializationStateChanged.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.BLE_CENTRAL_RSSI_CHANGED.getAddress())) {
         var4 = BleCentralPeripheralRssiChanged.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.BLE_CENTRAL_RSSI_POLLING_ENABLED.getAddress())) {
         var4 = BooleanMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.BLE_CENTRAL_SCANNING_ENABLED.getAddress())) {
         var4 = BooleanMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.BLE_CENTRAL_SCAN_FILTER.getAddress())) {
         var4 = BleCentralScanFilters.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.BLE_CENTRAL_SCAN_RESULTS.getAddress())) {
         var4 = BleCentralScanResult.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.BLE_CENTRAL_UNBOOKMARK.getAddress())) {
         var4 = isResponse ? Empty.newBuilder().build() : BleCentralPeripheralIdentifier.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "if (isResponse) {\n      \u2026.parseFrom(payload)\n    }");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.BLE_DEVICE_ADDRESS.getAddress())) {
         var4 = MacAddress.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.BLE_ENABLED.getAddress())) {
         var4 = BooleanMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.BLE_PERIPHERAL_DATABASE_ENTRY_UPDATED.getAddress())) {
         var4 = Uint8Message.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.BLE_PERIPHERAL_GET_AVAILABLE_DATABASE_SLOTS.getAddress())) {
         var4 = Uint8Message.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.BLE_PERIPHERAL_GET_DATABASE_ENTRY.getAddress())) {
         var4 = isResponse ? BlePeripheralDatabaseEntryNullable.parseFrom(payload) : Uint8Message.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "if (isResponse) {\n      \u2026.parseFrom(payload)\n    }");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.BLE_PERIPHERAL_PAIRING_ENABLED.getAddress())) {
         var4 = BooleanMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.BLE_PERIPHERAL_RSSI_POLLING_ENABLED.getAddress())) {
         var4 = BooleanMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.BOOTLOADER_ERROR_STATES.getAddress())) {
         var4 = BootloaderErrorStates.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.BOOTLOADER_SOFTWARE_VERSION.getAddress())) {
         var4 = SoftwareVersion.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.BUTTON_EVENT.getAddress())) {
         var4 = ButtonEvent.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.BUTTON_EVENTS_ENABLED.getAddress())) {
         var4 = BooleanMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.CANCEL_CONFIGURATION_CONTAINER_DOWNLOADS.getAddress())) {
         var4 = isResponse ? BooleanMessage.parseFrom(payload) : Empty.newBuilder().build();
         Intrinsics.checkNotNullExpressionValue(var4, "if (isResponse) {\n      \u2026ewBuilder().build()\n    }");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.CANCEL_SOFTWARE_UPDATE_DOWNLOADS.getAddress())) {
         var4 = isResponse ? BooleanMessage.parseFrom(payload) : Empty.newBuilder().build();
         Intrinsics.checkNotNullExpressionValue(var4, "if (isResponse) {\n      \u2026ewBuilder().build()\n    }");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.COMPONENT_LOCKED.getAddress())) {
         var4 = BooleanMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.COMPONENT_LOCK_CONFIGURATION.getAddress())) {
         var4 = ComponentLockConfiguration.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.CONFIGURATION_CONTAINER_DOWNLOADS_FINISHED.getAddress())) {
         var4 = DownloadStatusEnumMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.CONNECT_MODULE_AVAILABLE.getAddress())) {
         var4 = BooleanMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.CONNECT_MODULE_AVAILABLE_AT_SOME_POINT.getAddress())) {
         var4 = BooleanMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.CONNECT_MODULE_IN_BOOTLOADER_AVAILABLE.getAddress())) {
         var4 = BooleanMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.CONNECT_MODULE_UDS_IDENTIFICATION_DATA.getAddress())) {
         var4 = UdsIdentificationData.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.CURRENT_GEAR_OR_RATIO.getAddress())) {
         var4 = GearOrRatio.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.CURRENT_MANIFEST.getAddress())) {
         var4 = String35NullableMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.DOWNLOAD_CONFIGURATION_CONTAINER.getAddress())) {
         var4 = isResponse ? DownloadRequestReturnEnumMessage.parseFrom(payload) : String36Message.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "if (isResponse) {\n      \u2026.parseFrom(payload)\n    }");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.DOWNLOAD_SOFTWARE_UPDATE_MANIFEST.getAddress())) {
         var4 = isResponse ? DownloadRequestReturnEnumMessage.parseFrom(payload) : String35Message.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "if (isResponse) {\n      \u2026.parseFrom(payload)\n    }");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.DRIVE_UNIT_AVAILABLE.getAddress())) {
         var4 = BooleanMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.DRIVE_UNIT_IN_BOOTLOADER_AVAILABLE.getAddress())) {
         var4 = BooleanMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.DRIVE_UNIT_UDS_IDENTIFICATION_DATA.getAddress())) {
         var4 = UdsIdentificationData.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.ENTER_BOOTLOADER.getAddress())) {
         var4 = isResponse ? Empty.newBuilder().build() : Empty.newBuilder().build();
         Intrinsics.checkNotNullExpressionValue(var4, "if (isResponse) {\n      \u2026ewBuilder().build()\n    }");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.EXECUTE_INFORMATION_MANAGER_COMMAND_BOSCH.getAddress())) {
         var4 = isResponse ? ExecuteInformationManagerCommandReturn.parseFrom(payload) : ExecuteInformationManagerCommandParameters.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "if (isResponse) {\n      \u2026.parseFrom(payload)\n    }");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.EXECUTE_INFORMATION_MANAGER_COMMAND_IBD.getAddress())) {
         var4 = isResponse ? ExecuteInformationManagerCommandReturn.parseFrom(payload) : ExecuteInformationManagerCommandParameters.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "if (isResponse) {\n      \u2026.parseFrom(payload)\n    }");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.EXECUTE_INFORMATION_MANAGER_COMMAND_OEM.getAddress())) {
         var4 = isResponse ? ExecuteInformationManagerCommandReturn.parseFrom(payload) : ExecuteInformationManagerCommandParameters.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "if (isResponse) {\n      \u2026.parseFrom(payload)\n    }");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.EXECUTE_INFORMATION_MANAGER_COMMAND_SP.getAddress())) {
         var4 = isResponse ? ExecuteInformationManagerCommandReturn.parseFrom(payload) : ExecuteInformationManagerCommandParameters.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "if (isResponse) {\n      \u2026.parseFrom(payload)\n    }");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.E_SHIFT_AVAILABLE.getAddress())) {
         var4 = EShiftAvailable.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.E_SHIFT_AVAILABLE_AT_SOME_POINT.getAddress())) {
         var4 = EShiftAvailableAtSomePoint.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.GEAR_CAN_DEVICE_INFORMATION.getAddress())) {
         var4 = DeviceInformationNullable.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.GEAR_PROPERTIES.getAddress())) {
         var4 = GearPropertiesNullable.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.HARDWARE_SOFTWARE_VERSION.getAddress())) {
         var4 = ShortVersion.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.HARDWARE_VERSION.getAddress())) {
         var4 = ShortVersion.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.HEAD_UNIT_AVAILABLE.getAddress())) {
         var4 = BooleanMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.HEAD_UNIT_AVAILABLE_AT_SOME_POINT.getAddress())) {
         var4 = BooleanMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.HEAD_UNIT_IN_BOOTLOADER_AVAILABLE.getAddress())) {
         var4 = BooleanMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.HEAD_UNIT_UDS_IDENTIFICATION_DATA.getAddress())) {
         var4 = UdsIdentificationData.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.INSTALL_CONFIGURATION_CONTAINERS.getAddress())) {
         var4 = isResponse ? InstallConfigurationContainersReturnEnumMessage.parseFrom(payload) : Empty.newBuilder().build();
         Intrinsics.checkNotNullExpressionValue(var4, "if (isResponse) {\n      \u2026ewBuilder().build()\n    }");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.INSTALL_SOFTWARE_UPDATE.getAddress())) {
         var4 = isResponse ? InstallSoftwareUpdateReturnEnumMessage.parseFrom(payload) : InstallSoftwareUpdateParameters.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "if (isResponse) {\n      \u2026.parseFrom(payload)\n    }");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.INTERNAL_BATTERY_VOLTAGE.getAddress())) {
         var4 = Uint16NormFactor1000Message.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.IS_SAMPLE_SOFTWARE.getAddress())) {
         var4 = BooleanMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.KEY_EXCHANGE_PENDING.getAddress())) {
         var4 = BooleanMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.LANGUAGE.getAddress())) {
         var4 = Language.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.LAST_STORED_TIME_RESET_NONCE.getAddress())) {
         var4 = Uint32Message.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.LCD_TEST_MODE.getAddress())) {
         var4 = LcdTestModeEnumMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.LED_BRIGHTNESS_CONFIGURATION.getAddress())) {
         var4 = BrightnessConfiguration.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.LED_COLORS.getAddress())) {
         var4 = ArrayOf8Uint32.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.LED_TEST_MODE_ENABLED.getAddress())) {
         var4 = BooleanMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.LOAD_CONFIGURATION_BACKUP_RECORD.getAddress())) {
         var4 = isResponse ? ConfigurationBackupRecordNullable.parseFrom(payload) : Uint8Message.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "if (isResponse) {\n      \u2026.parseFrom(payload)\n    }");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.LOCAL_TIME_OFFSET.getAddress())) {
         var4 = Int32Message.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.MANUFACTURING_DATE.getAddress())) {
         var4 = DateDDMMYYYY.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.MAXIMUM_BATTERIES_AVAILABLE_AT_SOME_POINT.getAddress())) {
         var4 = Uint8Message.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.OVERWRITE_SOFTWARE_UPDATE_FINALIZE_BEHAVIOUR.getAddress())) {
         var4 = isResponse ? BooleanMessage.parseFrom(payload) : OverwriteSoftwareUpdateFinalizeBehaviourParameters.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "if (isResponse) {\n      \u2026.parseFrom(payload)\n    }");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.PART_NUMBER.getAddress())) {
         var4 = PartNumber.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.PRESSED_BUTTONS.getAddress())) {
         var4 = ListOfButtons.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.PRODUCTION_LINE.getAddress())) {
         var4 = ProductionLine.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.PRODUCTION_PLANT_CODE.getAddress())) {
         var4 = ProductionPlantCode.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.PRODUCT_CODE.getAddress())) {
         var4 = ProductCode.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.PRODUCT_NAME.getAddress())) {
         var4 = ProductName.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.REFRESH_SOFTWARE_INSTALLATION_COMPONENT_INFORMATION.getAddress())) {
         var4 = isResponse ? BooleanMessage.parseFrom(payload) : Empty.newBuilder().build();
         Intrinsics.checkNotNullExpressionValue(var4, "if (isResponse) {\n      \u2026ewBuilder().build()\n    }");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.REFRESH_SOFTWARE_INSTALLATION_COMPONENT_INFORMATION_STATUS.getAddress())) {
         var4 = RefreshSoftwareInstallationComponentInformationStatusEnumMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.REMOTE_CONTROL_FEATURE_PROPERTIES_RELEASE1.getAddress())) {
         var4 = RemoteControlFeaturePropertiesRelease1.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.REMOTE_CONTROL_FEATURE_PROPERTIES_RELEASE2.getAddress())) {
         var4 = RemoteControlFeaturePropertiesRelease2.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.REMOTE_CONTROL_FEATURE_PROPERTIES_RELEASE3.getAddress())) {
         var4 = RemoteControlFeaturePropertiesRelease3.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.REMOTE_CONTROL_FEATURE_PROPERTIES_RELEASE4.getAddress())) {
         var4 = RemoteControlFeaturePropertiesRelease4.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.REMOTE_CONTROL_STATIC_FEATURE_PROPERTIES.getAddress())) {
         var4 = RemoteControlStaticFeatureProperties.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.ROOT_CERTIFICATE.getAddress())) {
         var4 = CertificateNullable.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.SERIAL_NUMBER.getAddress())) {
         var4 = SerialNumber.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.SERVICE_DUE.getAddress())) {
         var4 = ServiceDue.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.SIMULATE_BUTTON_EVENT.getAddress())) {
         var4 = isResponse ? Empty.newBuilder().build() : ButtonEvent.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "if (isResponse) {\n      \u2026.parseFrom(payload)\n    }");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.SI_LA_LED_ENABLED.getAddress())) {
         var4 = BooleanMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.SOFTWARE_INSTALLATION_STATE_PRECONDITIONS_STATE.getAddress())) {
         var4 = Uint16Message.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.SOFTWARE_INSTALLATION_STATE_REQUESTED.getAddress())) {
         var4 = BooleanMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.SOFTWARE_UPDATE_AVAILABLE_FOR_INSTALLATION.getAddress())) {
         var4 = SoftwareUpdateAvailableForInstallationEnumMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.SOFTWARE_UPDATE_DOWNLOADS_FINISHED.getAddress())) {
         var4 = DownloadStatusEnumMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.SOFTWARE_UPDATE_STATUS.getAddress())) {
         var4 = SoftwareUpdateStatus.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.SOFTWARE_VERSION.getAddress())) {
         var4 = SoftwareVersion.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.STORE_CONFIGURATION_BACKUP_RECORD.getAddress())) {
         var4 = isResponse ? BooleanMessage.parseFrom(payload) : StoreConfigurationBackupRecordParameters.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "if (isResponse) {\n      \u2026.parseFrom(payload)\n    }");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.SYSTEM_LOCKED.getAddress())) {
         var4 = BooleanMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.SYSTEM_LOCK_FEATURE_ENABLED.getAddress())) {
         var4 = BooleanMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.TIME.getAddress())) {
         var4 = Timestamp.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.TIME_FORMAT.getAddress())) {
         var4 = TimeFormatEnumMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else if (Intrinsics.areEqual(var3, RemoteControlAddresses.TIME_ZONE.getAddress())) {
         var4 = TimeZone.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      } else {
         if (!Intrinsics.areEqual(var3, RemoteControlAddresses.UNITS.getAddress())) {
            throw new UnsupportedOperationException("Decoding of datapoint " + address + " is not supported yet.");
         }

         var4 = UnitEnumMessage.parseFrom(payload);
         Intrinsics.checkNotNullExpressionValue(var4, "parseFrom(payload)");
         var4 = var4;
      }

      return var4;
      } catch (InvalidProtocolBufferException $e) {
         throw PayloadKt.<RuntimeException>sneakyThrow($e);
      }
   }

   @NotNull
   public static final MessageLite decodeJsonPayload(@NotNull Address address, boolean isResponse, @NotNull String payload) {
      Intrinsics.checkNotNullParameter(address, "address");
      Intrinsics.checkNotNullParameter(payload, "payload");
      // try-Block über den ganzen Decompilat-Körper (Einrückung des maschinellen Decompilats unverändert)
      try {
      Parser parser = JsonFormat.parser().ignoringUnknownFields();
      Address var4 = address;
      MessageLite var10000;
      if (Intrinsics.areEqual(var4, AntiLockBrakeSystemAddresses.ABS_CALIBRATION_TYPE.getAddress())) {
         SafeShortString.Builder var6 = SafeShortString.newBuilder();
         SafeShortString.Builder $this$decodeJsonPayload_u24lambda_u240 = var6;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u240);
         SafeShortString var5 = $this$decodeJsonPayload_u24lambda_u240.build();
         Intrinsics.checkNotNullExpressionValue(var5, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var5;
      } else if (Intrinsics.areEqual(var4, AntiLockBrakeSystemAddresses.ABS_MODE.getAddress())) {
         String15Message.Builder var407 = String15Message.newBuilder();
         String15Message.Builder $this$decodeJsonPayload_u24lambda_u241 = var407;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u241);
         String15Message var9 = $this$decodeJsonPayload_u24lambda_u241.build();
         Intrinsics.checkNotNullExpressionValue(var9, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var9;
      } else if (Intrinsics.areEqual(var4, AntiLockBrakeSystemAddresses.ABS_RELEASED_AFTER_ASSEMBLY.getAddress())) {
         BooleanMessage.Builder var408 = BooleanMessage.newBuilder();
         BooleanMessage.Builder $this$decodeJsonPayload_u24lambda_u242 = var408;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u242);
         BooleanMessage var10 = $this$decodeJsonPayload_u24lambda_u242.build();
         Intrinsics.checkNotNullExpressionValue(var10, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var10;
      } else if (Intrinsics.areEqual(var4, AntiLockBrakeSystemAddresses.ANTI_LOCK_BRAKE_SYSTEM_FEATURE_PROPERTIES_RELEASE3.getAddress())) {
         AntiLockBrakeSystemFeaturePropertiesRelease3.Builder var409 = AntiLockBrakeSystemFeaturePropertiesRelease3.newBuilder();
         AntiLockBrakeSystemFeaturePropertiesRelease3.Builder $this$decodeJsonPayload_u24lambda_u243 = var409;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u243);
         AntiLockBrakeSystemFeaturePropertiesRelease3 var11 = $this$decodeJsonPayload_u24lambda_u243.build();
         Intrinsics.checkNotNullExpressionValue(var11, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var11;
      } else if (Intrinsics.areEqual(var4, AntiLockBrakeSystemAddresses.AVAILABLE_ABS_MODES.getAddress())) {
         VectorOf5StringsWithLength15.Builder var410 = VectorOf5StringsWithLength15.newBuilder();
         VectorOf5StringsWithLength15.Builder $this$decodeJsonPayload_u24lambda_u244 = var410;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u244);
         VectorOf5StringsWithLength15 var12 = $this$decodeJsonPayload_u24lambda_u244.build();
         Intrinsics.checkNotNullExpressionValue(var12, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var12;
      } else if (Intrinsics.areEqual(var4, AntiLockBrakeSystemAddresses.BOOTLOADER_SOFTWARE_VERSION.getAddress())) {
         SoftwareVersion.Builder var411 = SoftwareVersion.newBuilder();
         SoftwareVersion.Builder $this$decodeJsonPayload_u24lambda_u245 = var411;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u245);
         SoftwareVersion var13 = $this$decodeJsonPayload_u24lambda_u245.build();
         Intrinsics.checkNotNullExpressionValue(var13, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var13;
      } else if (Intrinsics.areEqual(var4, AntiLockBrakeSystemAddresses.BRAKE_HOSE_LENGTH_FROM_FRONT_ANTI_LOCK_BRAKE_SYSTEM_TO_WHEEL_CALIPER.getAddress())) {
         SafeUint16.Builder var412 = SafeUint16.newBuilder();
         SafeUint16.Builder $this$decodeJsonPayload_u24lambda_u246 = var412;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u246);
         SafeUint16 var14 = $this$decodeJsonPayload_u24lambda_u246.build();
         Intrinsics.checkNotNullExpressionValue(var14, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var14;
      } else if (Intrinsics.areEqual(var4, AntiLockBrakeSystemAddresses.BRAKE_HOSE_LENGTH_FROM_MASTER_CYLINDER_TO_FRONT_ANTI_LOCK_BRAKE_SYSTEM.getAddress())) {
         SafeUint16.Builder var413 = SafeUint16.newBuilder();
         SafeUint16.Builder $this$decodeJsonPayload_u24lambda_u247 = var413;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u247);
         SafeUint16 var15 = $this$decodeJsonPayload_u24lambda_u247.build();
         Intrinsics.checkNotNullExpressionValue(var15, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var15;
      } else if (Intrinsics.areEqual(var4, AntiLockBrakeSystemAddresses.COMPONENT_LOCKED.getAddress())) {
         BooleanMessage.Builder var414 = BooleanMessage.newBuilder();
         BooleanMessage.Builder $this$decodeJsonPayload_u24lambda_u248 = var414;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u248);
         BooleanMessage var16 = $this$decodeJsonPayload_u24lambda_u248.build();
         Intrinsics.checkNotNullExpressionValue(var16, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var16;
      } else if (Intrinsics.areEqual(var4, AntiLockBrakeSystemAddresses.COMPONENT_LOCK_CONFIGURATION.getAddress())) {
         ComponentLockConfiguration.Builder var415 = ComponentLockConfiguration.newBuilder();
         ComponentLockConfiguration.Builder $this$decodeJsonPayload_u24lambda_u249 = var415;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u249);
         ComponentLockConfiguration var17 = $this$decodeJsonPayload_u24lambda_u249.build();
         Intrinsics.checkNotNullExpressionValue(var17, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var17;
      } else if (Intrinsics.areEqual(var4, AntiLockBrakeSystemAddresses.EXECUTE_INFORMATION_MANAGER_COMMAND_BOSCH.getAddress())) {
         if (isResponse) {
            ExecuteInformationManagerCommandReturn.Builder var416 = ExecuteInformationManagerCommandReturn.newBuilder();
            ExecuteInformationManagerCommandReturn.Builder $this$decodeJsonPayload_u24lambda_u2410 = var416;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2410);
            var10000 = $this$decodeJsonPayload_u24lambda_u2410.build();
         } else {
            ExecuteInformationManagerCommandParameters.Builder var417 = ExecuteInformationManagerCommandParameters.newBuilder();
            ExecuteInformationManagerCommandParameters.Builder $this$decodeJsonPayload_u24lambda_u2411 = var417;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2411);
            var10000 = $this$decodeJsonPayload_u24lambda_u2411.build();
         }

         GeneratedMessageV3 var18 = (GeneratedMessageV3) var10000;
         Intrinsics.checkNotNullExpressionValue(var18, "if (isResponse) {\n      \u2026his); build() }\n        }");
         var10000 = var18;
      } else if (Intrinsics.areEqual(var4, AntiLockBrakeSystemAddresses.EXECUTE_INFORMATION_MANAGER_COMMAND_IBD.getAddress())) {
         if (isResponse) {
            ExecuteInformationManagerCommandReturn.Builder var418 = ExecuteInformationManagerCommandReturn.newBuilder();
            ExecuteInformationManagerCommandReturn.Builder $this$decodeJsonPayload_u24lambda_u2412 = var418;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2412);
            var10000 = $this$decodeJsonPayload_u24lambda_u2412.build();
         } else {
            ExecuteInformationManagerCommandParameters.Builder var419 = ExecuteInformationManagerCommandParameters.newBuilder();
            ExecuteInformationManagerCommandParameters.Builder $this$decodeJsonPayload_u24lambda_u2413 = var419;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2413);
            var10000 = $this$decodeJsonPayload_u24lambda_u2413.build();
         }

         GeneratedMessageV3 var19 = (GeneratedMessageV3) var10000;
         Intrinsics.checkNotNullExpressionValue(var19, "if (isResponse) {\n      \u2026his); build() }\n        }");
         var10000 = var19;
      } else if (Intrinsics.areEqual(var4, AntiLockBrakeSystemAddresses.EXECUTE_INFORMATION_MANAGER_COMMAND_OEM.getAddress())) {
         if (isResponse) {
            ExecuteInformationManagerCommandReturn.Builder var420 = ExecuteInformationManagerCommandReturn.newBuilder();
            ExecuteInformationManagerCommandReturn.Builder $this$decodeJsonPayload_u24lambda_u2414 = var420;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2414);
            var10000 = $this$decodeJsonPayload_u24lambda_u2414.build();
         } else {
            ExecuteInformationManagerCommandParameters.Builder var421 = ExecuteInformationManagerCommandParameters.newBuilder();
            ExecuteInformationManagerCommandParameters.Builder $this$decodeJsonPayload_u24lambda_u2415 = var421;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2415);
            var10000 = $this$decodeJsonPayload_u24lambda_u2415.build();
         }

         GeneratedMessageV3 var20 = (GeneratedMessageV3) var10000;
         Intrinsics.checkNotNullExpressionValue(var20, "if (isResponse) {\n      \u2026his); build() }\n        }");
         var10000 = var20;
      } else if (Intrinsics.areEqual(var4, AntiLockBrakeSystemAddresses.EXECUTE_INFORMATION_MANAGER_COMMAND_SP.getAddress())) {
         if (isResponse) {
            ExecuteInformationManagerCommandReturn.Builder var422 = ExecuteInformationManagerCommandReturn.newBuilder();
            ExecuteInformationManagerCommandReturn.Builder $this$decodeJsonPayload_u24lambda_u2416 = var422;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2416);
            var10000 = $this$decodeJsonPayload_u24lambda_u2416.build();
         } else {
            ExecuteInformationManagerCommandParameters.Builder var423 = ExecuteInformationManagerCommandParameters.newBuilder();
            ExecuteInformationManagerCommandParameters.Builder $this$decodeJsonPayload_u24lambda_u2417 = var423;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2417);
            var10000 = $this$decodeJsonPayload_u24lambda_u2417.build();
         }

         GeneratedMessageV3 var21 = (GeneratedMessageV3) var10000;
         Intrinsics.checkNotNullExpressionValue(var21, "if (isResponse) {\n      \u2026his); build() }\n        }");
         var10000 = var21;
      } else if (Intrinsics.areEqual(var4, AntiLockBrakeSystemAddresses.FRONT_BRAKE_DISC_SIZE.getAddress())) {
         SafeUint16.Builder var424 = SafeUint16.newBuilder();
         SafeUint16.Builder $this$decodeJsonPayload_u24lambda_u2418 = var424;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2418);
         SafeUint16 var22 = $this$decodeJsonPayload_u24lambda_u2418.build();
         Intrinsics.checkNotNullExpressionValue(var22, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var22;
      } else if (Intrinsics.areEqual(var4, AntiLockBrakeSystemAddresses.FRONT_BRAKE_FOUNDATION.getAddress())) {
         SafeShortString.Builder var425 = SafeShortString.newBuilder();
         SafeShortString.Builder $this$decodeJsonPayload_u24lambda_u2419 = var425;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2419);
         SafeShortString var23 = $this$decodeJsonPayload_u24lambda_u2419.build();
         Intrinsics.checkNotNullExpressionValue(var23, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var23;
      } else if (Intrinsics.areEqual(var4, AntiLockBrakeSystemAddresses.FRONT_WHEEL_CIRCUMFERENCE.getAddress())) {
         SafeUint16NormFactor10.Builder var426 = SafeUint16NormFactor10.newBuilder();
         SafeUint16NormFactor10.Builder $this$decodeJsonPayload_u24lambda_u2420 = var426;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2420);
         SafeUint16NormFactor10 var24 = $this$decodeJsonPayload_u24lambda_u2420.build();
         Intrinsics.checkNotNullExpressionValue(var24, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var24;
      } else if (Intrinsics.areEqual(var4, AntiLockBrakeSystemAddresses.FRONT_WHEEL_SPEED_SENSOR_ASSEMBLY_TEST_RESULT.getAddress())) {
         TestResultEnumMessage.Builder var427 = TestResultEnumMessage.newBuilder();
         TestResultEnumMessage.Builder $this$decodeJsonPayload_u24lambda_u2421 = var427;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2421);
         TestResultEnumMessage var25 = $this$decodeJsonPayload_u24lambda_u2421.build();
         Intrinsics.checkNotNullExpressionValue(var25, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var25;
      } else if (Intrinsics.areEqual(var4, AntiLockBrakeSystemAddresses.HARDWARE_SOFTWARE_VERSION.getAddress())) {
         ShortVersion.Builder var428 = ShortVersion.newBuilder();
         ShortVersion.Builder $this$decodeJsonPayload_u24lambda_u2422 = var428;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2422);
         ShortVersion var26 = $this$decodeJsonPayload_u24lambda_u2422.build();
         Intrinsics.checkNotNullExpressionValue(var26, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var26;
      } else if (Intrinsics.areEqual(var4, AntiLockBrakeSystemAddresses.HARDWARE_VERSION.getAddress())) {
         ShortVersion.Builder var429 = ShortVersion.newBuilder();
         ShortVersion.Builder $this$decodeJsonPayload_u24lambda_u2423 = var429;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2423);
         ShortVersion var27 = $this$decodeJsonPayload_u24lambda_u2423.build();
         Intrinsics.checkNotNullExpressionValue(var27, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var27;
      } else if (Intrinsics.areEqual(var4, AntiLockBrakeSystemAddresses.IN_SOFTWARE_INSTALLATION_STATE.getAddress())) {
         BooleanMessage.Builder var430 = BooleanMessage.newBuilder();
         BooleanMessage.Builder $this$decodeJsonPayload_u24lambda_u2424 = var430;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2424);
         BooleanMessage var28 = $this$decodeJsonPayload_u24lambda_u2424.build();
         Intrinsics.checkNotNullExpressionValue(var28, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var28;
      } else if (Intrinsics.areEqual(var4, AntiLockBrakeSystemAddresses.IS_SAMPLE_SOFTWARE.getAddress())) {
         BooleanMessage.Builder var431 = BooleanMessage.newBuilder();
         BooleanMessage.Builder $this$decodeJsonPayload_u24lambda_u2425 = var431;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2425);
         BooleanMessage var29 = $this$decodeJsonPayload_u24lambda_u2425.build();
         Intrinsics.checkNotNullExpressionValue(var29, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var29;
      } else if (Intrinsics.areEqual(var4, AntiLockBrakeSystemAddresses.IS_TWO_CHANNEL_SYSTEM.getAddress())) {
         BooleanMessage.Builder var432 = BooleanMessage.newBuilder();
         BooleanMessage.Builder $this$decodeJsonPayload_u24lambda_u2426 = var432;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2426);
         BooleanMessage var30 = $this$decodeJsonPayload_u24lambda_u2426.build();
         Intrinsics.checkNotNullExpressionValue(var30, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var30;
      } else if (Intrinsics.areEqual(var4, AntiLockBrakeSystemAddresses.MANUFACTURING_DATE.getAddress())) {
         DateDDMMYYYY.Builder var433 = DateDDMMYYYY.newBuilder();
         DateDDMMYYYY.Builder $this$decodeJsonPayload_u24lambda_u2427 = var433;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2427);
         DateDDMMYYYY var31 = $this$decodeJsonPayload_u24lambda_u2427.build();
         Intrinsics.checkNotNullExpressionValue(var31, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var31;
      } else if (Intrinsics.areEqual(var4, AntiLockBrakeSystemAddresses.NUMBER_OF_SOFTWARE_UPDATES.getAddress())) {
         Uint16Message.Builder var434 = Uint16Message.newBuilder();
         Uint16Message.Builder $this$decodeJsonPayload_u24lambda_u2428 = var434;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2428);
         Uint16Message var32 = $this$decodeJsonPayload_u24lambda_u2428.build();
         Intrinsics.checkNotNullExpressionValue(var32, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var32;
      } else if (Intrinsics.areEqual(var4, AntiLockBrakeSystemAddresses.PART_NUMBER.getAddress())) {
         PartNumber.Builder var435 = PartNumber.newBuilder();
         PartNumber.Builder $this$decodeJsonPayload_u24lambda_u2429 = var435;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2429);
         PartNumber var33 = $this$decodeJsonPayload_u24lambda_u2429.build();
         Intrinsics.checkNotNullExpressionValue(var33, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var33;
      } else if (Intrinsics.areEqual(var4, AntiLockBrakeSystemAddresses.PRODUCT_CODE.getAddress())) {
         ProductCode.Builder var436 = ProductCode.newBuilder();
         ProductCode.Builder $this$decodeJsonPayload_u24lambda_u2430 = var436;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2430);
         ProductCode var34 = $this$decodeJsonPayload_u24lambda_u2430.build();
         Intrinsics.checkNotNullExpressionValue(var34, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var34;
      } else if (Intrinsics.areEqual(var4, AntiLockBrakeSystemAddresses.PRODUCT_NAME.getAddress())) {
         ProductName.Builder var437 = ProductName.newBuilder();
         ProductName.Builder $this$decodeJsonPayload_u24lambda_u2431 = var437;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2431);
         ProductName var35 = $this$decodeJsonPayload_u24lambda_u2431.build();
         Intrinsics.checkNotNullExpressionValue(var35, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var35;
      } else if (Intrinsics.areEqual(var4, AntiLockBrakeSystemAddresses.REAR_WHEEL_SPEED_SENSOR_ASSEMBLY_TEST_RESULT.getAddress())) {
         TestResultEnumMessage.Builder var438 = TestResultEnumMessage.newBuilder();
         TestResultEnumMessage.Builder $this$decodeJsonPayload_u24lambda_u2432 = var438;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2432);
         TestResultEnumMessage var36 = $this$decodeJsonPayload_u24lambda_u2432.build();
         Intrinsics.checkNotNullExpressionValue(var36, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var36;
      } else if (Intrinsics.areEqual(var4, AntiLockBrakeSystemAddresses.RESET_WHEEL_SPEED_SENSOR_ASSEMBLY_TEST_RESULT.getAddress())) {
         Empty var37 = isResponse ? Empty.newBuilder().build() : Empty.newBuilder().build();
         Intrinsics.checkNotNullExpressionValue(var37, "if (isResponse) {\n      \u2026ilder().build()\n        }");
         var10000 = var37;
      } else if (Intrinsics.areEqual(var4, AntiLockBrakeSystemAddresses.SERIAL_NUMBER.getAddress())) {
         SerialNumber.Builder var439 = SerialNumber.newBuilder();
         SerialNumber.Builder $this$decodeJsonPayload_u24lambda_u2433 = var439;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2433);
         SerialNumber var38 = $this$decodeJsonPayload_u24lambda_u2433.build();
         Intrinsics.checkNotNullExpressionValue(var38, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var38;
      } else if (Intrinsics.areEqual(var4, AntiLockBrakeSystemAddresses.SIGNAL_LAMP_CONTROL.getAddress())) {
         SignalLampControl.Builder var440 = SignalLampControl.newBuilder();
         SignalLampControl.Builder $this$decodeJsonPayload_u24lambda_u2434 = var440;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2434);
         SignalLampControl var39 = $this$decodeJsonPayload_u24lambda_u2434.build();
         Intrinsics.checkNotNullExpressionValue(var39, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var39;
      } else if (Intrinsics.areEqual(var4, AntiLockBrakeSystemAddresses.SOFTWARE_VERSION.getAddress())) {
         SoftwareVersion.Builder var441 = SoftwareVersion.newBuilder();
         SoftwareVersion.Builder $this$decodeJsonPayload_u24lambda_u2435 = var441;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2435);
         SoftwareVersion var40 = $this$decodeJsonPayload_u24lambda_u2435.build();
         Intrinsics.checkNotNullExpressionValue(var40, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var40;
      } else if (Intrinsics.areEqual(var4, AntiLockBrakeSystemAddresses.TRIGGER_FRONT_WHEEL_SPEED_SENSOR_ASSEMBLY_TEST.getAddress())) {
         Empty var41 = isResponse ? Empty.newBuilder().build() : Empty.newBuilder().build();
         Intrinsics.checkNotNullExpressionValue(var41, "if (isResponse) {\n      \u2026ilder().build()\n        }");
         var10000 = var41;
      } else if (Intrinsics.areEqual(var4, AntiLockBrakeSystemAddresses.TRIGGER_REAR_WHEEL_SPEED_SENSOR_ASSEMBLY_TEST.getAddress())) {
         Empty var42 = isResponse ? Empty.newBuilder().build() : Empty.newBuilder().build();
         Intrinsics.checkNotNullExpressionValue(var42, "if (isResponse) {\n      \u2026ilder().build()\n        }");
         var10000 = var42;
      } else if (Intrinsics.areEqual(var4, Battery2Addresses.BOOTLOADER_SOFTWARE_VERSION.getAddress())) {
         SoftwareVersion.Builder var442 = SoftwareVersion.newBuilder();
         SoftwareVersion.Builder $this$decodeJsonPayload_u24lambda_u2436 = var442;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2436);
         SoftwareVersion var43 = $this$decodeJsonPayload_u24lambda_u2436.build();
         Intrinsics.checkNotNullExpressionValue(var43, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var43;
      } else if (Intrinsics.areEqual(var4, Battery2Addresses.BUTTON_PRESSED.getAddress())) {
         BooleanMessage.Builder var443 = BooleanMessage.newBuilder();
         BooleanMessage.Builder $this$decodeJsonPayload_u24lambda_u2437 = var443;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2437);
         BooleanMessage var44 = $this$decodeJsonPayload_u24lambda_u2437.build();
         Intrinsics.checkNotNullExpressionValue(var44, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var44;
      } else if (Intrinsics.areEqual(var4, Battery2Addresses.COMPONENT_LOCKED.getAddress())) {
         BooleanMessage.Builder var444 = BooleanMessage.newBuilder();
         BooleanMessage.Builder $this$decodeJsonPayload_u24lambda_u2438 = var444;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2438);
         BooleanMessage var45 = $this$decodeJsonPayload_u24lambda_u2438.build();
         Intrinsics.checkNotNullExpressionValue(var45, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var45;
      } else if (Intrinsics.areEqual(var4, Battery2Addresses.COMPONENT_LOCK_CONFIGURATION.getAddress())) {
         ComponentLockConfiguration.Builder var445 = ComponentLockConfiguration.newBuilder();
         ComponentLockConfiguration.Builder $this$decodeJsonPayload_u24lambda_u2439 = var445;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2439);
         ComponentLockConfiguration var46 = $this$decodeJsonPayload_u24lambda_u2439.build();
         Intrinsics.checkNotNullExpressionValue(var46, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var46;
      } else if (Intrinsics.areEqual(var4, Battery2Addresses.DEACTIVATE.getAddress())) {
         BooleanMessage.Builder var446 = BooleanMessage.newBuilder();
         BooleanMessage.Builder $this$decodeJsonPayload_u24lambda_u2440 = var446;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2440);
         BooleanMessage var47 = $this$decodeJsonPayload_u24lambda_u2440.build();
         Intrinsics.checkNotNullExpressionValue(var47, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var47;
      } else if (Intrinsics.areEqual(var4, Battery2Addresses.DEACTIVATION_INDICATION.getAddress())) {
         BooleanMessage.Builder var447 = BooleanMessage.newBuilder();
         BooleanMessage.Builder $this$decodeJsonPayload_u24lambda_u2441 = var447;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2441);
         BooleanMessage var48 = $this$decodeJsonPayload_u24lambda_u2441.build();
         Intrinsics.checkNotNullExpressionValue(var48, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var48;
      } else if (Intrinsics.areEqual(var4, Battery2Addresses.DELIVERED_WH_OVER_LIFETIME.getAddress())) {
         Uint32Message.Builder var448 = Uint32Message.newBuilder();
         Uint32Message.Builder $this$decodeJsonPayload_u24lambda_u2442 = var448;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2442);
         Uint32Message var49 = $this$decodeJsonPayload_u24lambda_u2442.build();
         Intrinsics.checkNotNullExpressionValue(var49, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var49;
      } else if (Intrinsics.areEqual(var4, Battery2Addresses.DURATION_IN_THERMAL_PROTECTION.getAddress())) {
         Uint32Message.Builder var449 = Uint32Message.newBuilder();
         Uint32Message.Builder $this$decodeJsonPayload_u24lambda_u2443 = var449;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2443);
         Uint32Message var50 = $this$decodeJsonPayload_u24lambda_u2443.build();
         Intrinsics.checkNotNullExpressionValue(var50, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var50;
      } else if (Intrinsics.areEqual(var4, Battery2Addresses.ENABLE_BUTTON_TEST_MODE.getAddress())) {
         BooleanMessage.Builder var450 = BooleanMessage.newBuilder();
         BooleanMessage.Builder $this$decodeJsonPayload_u24lambda_u2444 = var450;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2444);
         BooleanMessage var51 = $this$decodeJsonPayload_u24lambda_u2444.build();
         Intrinsics.checkNotNullExpressionValue(var51, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var51;
      } else if (Intrinsics.areEqual(var4, Battery2Addresses.ENABLE_LED_TEST_MODE.getAddress())) {
         BooleanMessage.Builder var451 = BooleanMessage.newBuilder();
         BooleanMessage.Builder $this$decodeJsonPayload_u24lambda_u2445 = var451;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2445);
         BooleanMessage var52 = $this$decodeJsonPayload_u24lambda_u2445.build();
         Intrinsics.checkNotNullExpressionValue(var52, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var52;
      } else if (Intrinsics.areEqual(var4, Battery2Addresses.EXECUTE_INFORMATION_MANAGER_COMMAND_BOSCH.getAddress())) {
         if (isResponse) {
            ExecuteInformationManagerCommandReturn.Builder var452 = ExecuteInformationManagerCommandReturn.newBuilder();
            ExecuteInformationManagerCommandReturn.Builder $this$decodeJsonPayload_u24lambda_u2446 = var452;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2446);
            var10000 = $this$decodeJsonPayload_u24lambda_u2446.build();
         } else {
            ExecuteInformationManagerCommandParameters.Builder var453 = ExecuteInformationManagerCommandParameters.newBuilder();
            ExecuteInformationManagerCommandParameters.Builder $this$decodeJsonPayload_u24lambda_u2447 = var453;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2447);
            var10000 = $this$decodeJsonPayload_u24lambda_u2447.build();
         }

         GeneratedMessageV3 var53 = (GeneratedMessageV3) var10000;
         Intrinsics.checkNotNullExpressionValue(var53, "if (isResponse) {\n      \u2026his); build() }\n        }");
         var10000 = var53;
      } else if (Intrinsics.areEqual(var4, Battery2Addresses.EXECUTE_INFORMATION_MANAGER_COMMAND_IBD.getAddress())) {
         if (isResponse) {
            ExecuteInformationManagerCommandReturn.Builder var454 = ExecuteInformationManagerCommandReturn.newBuilder();
            ExecuteInformationManagerCommandReturn.Builder $this$decodeJsonPayload_u24lambda_u2448 = var454;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2448);
            var10000 = $this$decodeJsonPayload_u24lambda_u2448.build();
         } else {
            ExecuteInformationManagerCommandParameters.Builder var455 = ExecuteInformationManagerCommandParameters.newBuilder();
            ExecuteInformationManagerCommandParameters.Builder $this$decodeJsonPayload_u24lambda_u2449 = var455;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2449);
            var10000 = $this$decodeJsonPayload_u24lambda_u2449.build();
         }

         GeneratedMessageV3 var54 = (GeneratedMessageV3) var10000;
         Intrinsics.checkNotNullExpressionValue(var54, "if (isResponse) {\n      \u2026his); build() }\n        }");
         var10000 = var54;
      } else if (Intrinsics.areEqual(var4, Battery2Addresses.EXECUTE_INFORMATION_MANAGER_COMMAND_OEM.getAddress())) {
         if (isResponse) {
            ExecuteInformationManagerCommandReturn.Builder var456 = ExecuteInformationManagerCommandReturn.newBuilder();
            ExecuteInformationManagerCommandReturn.Builder $this$decodeJsonPayload_u24lambda_u2450 = var456;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2450);
            var10000 = $this$decodeJsonPayload_u24lambda_u2450.build();
         } else {
            ExecuteInformationManagerCommandParameters.Builder var457 = ExecuteInformationManagerCommandParameters.newBuilder();
            ExecuteInformationManagerCommandParameters.Builder $this$decodeJsonPayload_u24lambda_u2451 = var457;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2451);
            var10000 = $this$decodeJsonPayload_u24lambda_u2451.build();
         }

         GeneratedMessageV3 var55 = (GeneratedMessageV3) var10000;
         Intrinsics.checkNotNullExpressionValue(var55, "if (isResponse) {\n      \u2026his); build() }\n        }");
         var10000 = var55;
      } else if (Intrinsics.areEqual(var4, Battery2Addresses.EXECUTE_INFORMATION_MANAGER_COMMAND_SP.getAddress())) {
         if (isResponse) {
            ExecuteInformationManagerCommandReturn.Builder var458 = ExecuteInformationManagerCommandReturn.newBuilder();
            ExecuteInformationManagerCommandReturn.Builder $this$decodeJsonPayload_u24lambda_u2452 = var458;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2452);
            var10000 = $this$decodeJsonPayload_u24lambda_u2452.build();
         } else {
            ExecuteInformationManagerCommandParameters.Builder var459 = ExecuteInformationManagerCommandParameters.newBuilder();
            ExecuteInformationManagerCommandParameters.Builder $this$decodeJsonPayload_u24lambda_u2453 = var459;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2453);
            var10000 = $this$decodeJsonPayload_u24lambda_u2453.build();
         }

         GeneratedMessageV3 var56 = (GeneratedMessageV3) var10000;
         Intrinsics.checkNotNullExpressionValue(var56, "if (isResponse) {\n      \u2026his); build() }\n        }");
         var10000 = var56;
      } else if (Intrinsics.areEqual(var4, Battery2Addresses.FEATURE_PROPERTIES_RELEASE1.getAddress())) {
         BatteryFeaturePropertiesRelease1.Builder var460 = BatteryFeaturePropertiesRelease1.newBuilder();
         BatteryFeaturePropertiesRelease1.Builder $this$decodeJsonPayload_u24lambda_u2454 = var460;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2454);
         BatteryFeaturePropertiesRelease1 var57 = $this$decodeJsonPayload_u24lambda_u2454.build();
         Intrinsics.checkNotNullExpressionValue(var57, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var57;
      } else if (Intrinsics.areEqual(var4, Battery2Addresses.HARDWARE_SOFTWARE_VERSION.getAddress())) {
         ShortVersion.Builder var461 = ShortVersion.newBuilder();
         ShortVersion.Builder $this$decodeJsonPayload_u24lambda_u2455 = var461;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2455);
         ShortVersion var58 = $this$decodeJsonPayload_u24lambda_u2455.build();
         Intrinsics.checkNotNullExpressionValue(var58, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var58;
      } else if (Intrinsics.areEqual(var4, Battery2Addresses.HARDWARE_VERSION.getAddress())) {
         ShortVersion.Builder var462 = ShortVersion.newBuilder();
         ShortVersion.Builder $this$decodeJsonPayload_u24lambda_u2456 = var462;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2456);
         ShortVersion var59 = $this$decodeJsonPayload_u24lambda_u2456.build();
         Intrinsics.checkNotNullExpressionValue(var59, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var59;
      } else if (Intrinsics.areEqual(var4, Battery2Addresses.IN_SOFTWARE_INSTALLATION_STATE.getAddress())) {
         BooleanMessage.Builder var463 = BooleanMessage.newBuilder();
         BooleanMessage.Builder $this$decodeJsonPayload_u24lambda_u2457 = var463;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2457);
         BooleanMessage var60 = $this$decodeJsonPayload_u24lambda_u2457.build();
         Intrinsics.checkNotNullExpressionValue(var60, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var60;
      } else if (Intrinsics.areEqual(var4, Battery2Addresses.IS_SAMPLE_SOFTWARE.getAddress())) {
         BooleanMessage.Builder var464 = BooleanMessage.newBuilder();
         BooleanMessage.Builder $this$decodeJsonPayload_u24lambda_u2458 = var464;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2458);
         BooleanMessage var61 = $this$decodeJsonPayload_u24lambda_u2458.build();
         Intrinsics.checkNotNullExpressionValue(var61, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var61;
      } else if (Intrinsics.areEqual(var4, Battery2Addresses.LAST_END_OF_CHARGE_VOLTAGE.getAddress())) {
         Uint16NormFactor10Message.Builder var465 = Uint16NormFactor10Message.newBuilder();
         Uint16NormFactor10Message.Builder $this$decodeJsonPayload_u24lambda_u2459 = var465;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2459);
         Uint16NormFactor10Message var62 = $this$decodeJsonPayload_u24lambda_u2459.build();
         Intrinsics.checkNotNullExpressionValue(var62, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var62;
      } else if (Intrinsics.areEqual(var4, Battery2Addresses.LED_TEST_PATTERN_ON.getAddress())) {
         BooleanMessage.Builder var466 = BooleanMessage.newBuilder();
         BooleanMessage.Builder $this$decodeJsonPayload_u24lambda_u2460 = var466;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2460);
         BooleanMessage var63 = $this$decodeJsonPayload_u24lambda_u2460.build();
         Intrinsics.checkNotNullExpressionValue(var63, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var63;
      } else if (Intrinsics.areEqual(var4, Battery2Addresses.MANUFACTURING_DATE.getAddress())) {
         DateDDMMYYYY.Builder var467 = DateDDMMYYYY.newBuilder();
         DateDDMMYYYY.Builder $this$decodeJsonPayload_u24lambda_u2461 = var467;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2461);
         DateDDMMYYYY var64 = $this$decodeJsonPayload_u24lambda_u2461.build();
         Intrinsics.checkNotNullExpressionValue(var64, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var64;
      } else if (Intrinsics.areEqual(var4, Battery2Addresses.MAXIMUM_CHARGING_CURRENT.getAddress())) {
         Int16NormFactor10Message.Builder var468 = Int16NormFactor10Message.newBuilder();
         Int16NormFactor10Message.Builder $this$decodeJsonPayload_u24lambda_u2462 = var468;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2462);
         Int16NormFactor10Message var65 = $this$decodeJsonPayload_u24lambda_u2462.build();
         Intrinsics.checkNotNullExpressionValue(var65, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var65;
      } else if (Intrinsics.areEqual(var4, Battery2Addresses.MAXIMUM_PACK_TEMPERATURE.getAddress())) {
         Int16NormFactor10Message.Builder var469 = Int16NormFactor10Message.newBuilder();
         Int16NormFactor10Message.Builder $this$decodeJsonPayload_u24lambda_u2463 = var469;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2463);
         Int16NormFactor10Message var66 = $this$decodeJsonPayload_u24lambda_u2463.build();
         Intrinsics.checkNotNullExpressionValue(var66, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var66;
      } else if (Intrinsics.areEqual(var4, Battery2Addresses.MINIMUM_PACK_TEMPERATURE.getAddress())) {
         Int16NormFactor10Message.Builder var470 = Int16NormFactor10Message.newBuilder();
         Int16NormFactor10Message.Builder $this$decodeJsonPayload_u24lambda_u2464 = var470;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2464);
         Int16NormFactor10Message var67 = $this$decodeJsonPayload_u24lambda_u2464.build();
         Intrinsics.checkNotNullExpressionValue(var67, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var67;
      } else if (Intrinsics.areEqual(var4, Battery2Addresses.NUMBER_OF_FULL_CHARGE_CYCLES.getAddress())) {
         Uint16NormFactor10Message.Builder var471 = Uint16NormFactor10Message.newBuilder();
         Uint16NormFactor10Message.Builder $this$decodeJsonPayload_u24lambda_u2465 = var471;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2465);
         Uint16NormFactor10Message var68 = $this$decodeJsonPayload_u24lambda_u2465.build();
         Intrinsics.checkNotNullExpressionValue(var68, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var68;
      } else if (Intrinsics.areEqual(var4, Battery2Addresses.PART_NUMBER.getAddress())) {
         PartNumber.Builder var472 = PartNumber.newBuilder();
         PartNumber.Builder $this$decodeJsonPayload_u24lambda_u2466 = var472;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2466);
         PartNumber var69 = $this$decodeJsonPayload_u24lambda_u2466.build();
         Intrinsics.checkNotNullExpressionValue(var69, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var69;
      } else if (Intrinsics.areEqual(var4, Battery2Addresses.PRESENT_CELL_TEMPERATURE.getAddress())) {
         Int16Message.Builder var473 = Int16Message.newBuilder();
         Int16Message.Builder $this$decodeJsonPayload_u24lambda_u2467 = var473;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2467);
         Int16Message var70 = $this$decodeJsonPayload_u24lambda_u2467.build();
         Intrinsics.checkNotNullExpressionValue(var70, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var70;
      } else if (Intrinsics.areEqual(var4, Battery2Addresses.PRESENT_CELL_VOLTAGE.getAddress())) {
         Uint16Message.Builder var474 = Uint16Message.newBuilder();
         Uint16Message.Builder $this$decodeJsonPayload_u24lambda_u2468 = var474;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2468);
         Uint16Message var71 = $this$decodeJsonPayload_u24lambda_u2468.build();
         Intrinsics.checkNotNullExpressionValue(var71, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var71;
      } else if (Intrinsics.areEqual(var4, Battery2Addresses.PRODUCT_CODE.getAddress())) {
         ProductCode.Builder var475 = ProductCode.newBuilder();
         ProductCode.Builder $this$decodeJsonPayload_u24lambda_u2469 = var475;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2469);
         ProductCode var72 = $this$decodeJsonPayload_u24lambda_u2469.build();
         Intrinsics.checkNotNullExpressionValue(var72, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var72;
      } else if (Intrinsics.areEqual(var4, Battery2Addresses.PRODUCT_NAME.getAddress())) {
         ProductName.Builder var476 = ProductName.newBuilder();
         ProductName.Builder $this$decodeJsonPayload_u24lambda_u2470 = var476;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2470);
         ProductName var73 = $this$decodeJsonPayload_u24lambda_u2470.build();
         Intrinsics.checkNotNullExpressionValue(var73, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var73;
      } else if (Intrinsics.areEqual(var4, Battery2Addresses.REMAINING_ENERGY.getAddress())) {
         Uint16NormFactor10Message.Builder var477 = Uint16NormFactor10Message.newBuilder();
         Uint16NormFactor10Message.Builder $this$decodeJsonPayload_u24lambda_u2471 = var477;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2471);
         Uint16NormFactor10Message var74 = $this$decodeJsonPayload_u24lambda_u2471.build();
         Intrinsics.checkNotNullExpressionValue(var74, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var74;
      } else if (Intrinsics.areEqual(var4, Battery2Addresses.SERIAL_NUMBER.getAddress())) {
         SerialNumber.Builder var478 = SerialNumber.newBuilder();
         SerialNumber.Builder $this$decodeJsonPayload_u24lambda_u2472 = var478;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2472);
         SerialNumber var75 = $this$decodeJsonPayload_u24lambda_u2472.build();
         Intrinsics.checkNotNullExpressionValue(var75, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var75;
      } else if (Intrinsics.areEqual(var4, Battery2Addresses.SOFTWARE_VERSION.getAddress())) {
         SoftwareVersion.Builder var479 = SoftwareVersion.newBuilder();
         SoftwareVersion.Builder $this$decodeJsonPayload_u24lambda_u2473 = var479;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2473);
         SoftwareVersion var76 = $this$decodeJsonPayload_u24lambda_u2473.build();
         Intrinsics.checkNotNullExpressionValue(var76, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var76;
      } else if (Intrinsics.areEqual(var4, Battery2Addresses.SO_C_LOWER_LIMIT.getAddress())) {
         Uint8Message.Builder var480 = Uint8Message.newBuilder();
         Uint8Message.Builder $this$decodeJsonPayload_u24lambda_u2474 = var480;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2474);
         Uint8Message var77 = $this$decodeJsonPayload_u24lambda_u2474.build();
         Intrinsics.checkNotNullExpressionValue(var77, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var77;
      } else if (Intrinsics.areEqual(var4, Battery2Addresses.SO_C_UPPER_LIMIT.getAddress())) {
         Uint8Message.Builder var481 = Uint8Message.newBuilder();
         Uint8Message.Builder $this$decodeJsonPayload_u24lambda_u2475 = var481;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2475);
         Uint8Message var78 = $this$decodeJsonPayload_u24lambda_u2475.build();
         Intrinsics.checkNotNullExpressionValue(var78, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var78;
      } else if (Intrinsics.areEqual(var4, Battery2Addresses.STATE_OF_CHARGE.getAddress())) {
         Uint8Message.Builder var482 = Uint8Message.newBuilder();
         Uint8Message.Builder $this$decodeJsonPayload_u24lambda_u2476 = var482;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2476);
         Uint8Message var79 = $this$decodeJsonPayload_u24lambda_u2476.build();
         Intrinsics.checkNotNullExpressionValue(var79, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var79;
      } else if (Intrinsics.areEqual(var4, BatteryAddresses.BOOTLOADER_SOFTWARE_VERSION.getAddress())) {
         SoftwareVersion.Builder var483 = SoftwareVersion.newBuilder();
         SoftwareVersion.Builder $this$decodeJsonPayload_u24lambda_u2477 = var483;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2477);
         SoftwareVersion var80 = $this$decodeJsonPayload_u24lambda_u2477.build();
         Intrinsics.checkNotNullExpressionValue(var80, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var80;
      } else if (Intrinsics.areEqual(var4, BatteryAddresses.BUTTON_PRESSED.getAddress())) {
         BooleanMessage.Builder var484 = BooleanMessage.newBuilder();
         BooleanMessage.Builder $this$decodeJsonPayload_u24lambda_u2478 = var484;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2478);
         BooleanMessage var81 = $this$decodeJsonPayload_u24lambda_u2478.build();
         Intrinsics.checkNotNullExpressionValue(var81, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var81;
      } else if (Intrinsics.areEqual(var4, BatteryAddresses.CHARGER_CONNECTED.getAddress())) {
         BooleanMessage.Builder var485 = BooleanMessage.newBuilder();
         BooleanMessage.Builder $this$decodeJsonPayload_u24lambda_u2479 = var485;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2479);
         BooleanMessage var82 = $this$decodeJsonPayload_u24lambda_u2479.build();
         Intrinsics.checkNotNullExpressionValue(var82, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var82;
      } else if (Intrinsics.areEqual(var4, BatteryAddresses.CHARGING_ACTIVE.getAddress())) {
         BooleanMessage.Builder var486 = BooleanMessage.newBuilder();
         BooleanMessage.Builder $this$decodeJsonPayload_u24lambda_u2480 = var486;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2480);
         BooleanMessage var83 = $this$decodeJsonPayload_u24lambda_u2480.build();
         Intrinsics.checkNotNullExpressionValue(var83, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var83;
      } else if (Intrinsics.areEqual(var4, BatteryAddresses.COMPONENT_LOCKED.getAddress())) {
         BooleanMessage.Builder var487 = BooleanMessage.newBuilder();
         BooleanMessage.Builder $this$decodeJsonPayload_u24lambda_u2481 = var487;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2481);
         BooleanMessage var84 = $this$decodeJsonPayload_u24lambda_u2481.build();
         Intrinsics.checkNotNullExpressionValue(var84, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var84;
      } else if (Intrinsics.areEqual(var4, BatteryAddresses.COMPONENT_LOCK_CONFIGURATION.getAddress())) {
         ComponentLockConfiguration.Builder var488 = ComponentLockConfiguration.newBuilder();
         ComponentLockConfiguration.Builder $this$decodeJsonPayload_u24lambda_u2482 = var488;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2482);
         ComponentLockConfiguration var85 = $this$decodeJsonPayload_u24lambda_u2482.build();
         Intrinsics.checkNotNullExpressionValue(var85, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var85;
      } else if (Intrinsics.areEqual(var4, BatteryAddresses.DEACTIVATE.getAddress())) {
         BooleanMessage.Builder var489 = BooleanMessage.newBuilder();
         BooleanMessage.Builder $this$decodeJsonPayload_u24lambda_u2483 = var489;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2483);
         BooleanMessage var86 = $this$decodeJsonPayload_u24lambda_u2483.build();
         Intrinsics.checkNotNullExpressionValue(var86, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var86;
      } else if (Intrinsics.areEqual(var4, BatteryAddresses.DEACTIVATION_INDICATION.getAddress())) {
         BooleanMessage.Builder var490 = BooleanMessage.newBuilder();
         BooleanMessage.Builder $this$decodeJsonPayload_u24lambda_u2484 = var490;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2484);
         BooleanMessage var87 = $this$decodeJsonPayload_u24lambda_u2484.build();
         Intrinsics.checkNotNullExpressionValue(var87, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var87;
      } else if (Intrinsics.areEqual(var4, BatteryAddresses.DELIVERED_WH_OVER_LIFETIME.getAddress())) {
         Uint32Message.Builder var491 = Uint32Message.newBuilder();
         Uint32Message.Builder $this$decodeJsonPayload_u24lambda_u2485 = var491;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2485);
         Uint32Message var88 = $this$decodeJsonPayload_u24lambda_u2485.build();
         Intrinsics.checkNotNullExpressionValue(var88, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var88;
      } else if (Intrinsics.areEqual(var4, BatteryAddresses.DURATION_IN_THERMAL_PROTECTION.getAddress())) {
         Uint32Message.Builder var492 = Uint32Message.newBuilder();
         Uint32Message.Builder $this$decodeJsonPayload_u24lambda_u2486 = var492;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2486);
         Uint32Message var89 = $this$decodeJsonPayload_u24lambda_u2486.build();
         Intrinsics.checkNotNullExpressionValue(var89, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var89;
      } else if (Intrinsics.areEqual(var4, BatteryAddresses.ENABLE_BUTTON_TEST_MODE.getAddress())) {
         BooleanMessage.Builder var493 = BooleanMessage.newBuilder();
         BooleanMessage.Builder $this$decodeJsonPayload_u24lambda_u2487 = var493;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2487);
         BooleanMessage var90 = $this$decodeJsonPayload_u24lambda_u2487.build();
         Intrinsics.checkNotNullExpressionValue(var90, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var90;
      } else if (Intrinsics.areEqual(var4, BatteryAddresses.ENABLE_LED_TEST_MODE.getAddress())) {
         BooleanMessage.Builder var494 = BooleanMessage.newBuilder();
         BooleanMessage.Builder $this$decodeJsonPayload_u24lambda_u2488 = var494;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2488);
         BooleanMessage var91 = $this$decodeJsonPayload_u24lambda_u2488.build();
         Intrinsics.checkNotNullExpressionValue(var91, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var91;
      } else if (Intrinsics.areEqual(var4, BatteryAddresses.EXECUTE_INFORMATION_MANAGER_COMMAND_BOSCH.getAddress())) {
         if (isResponse) {
            ExecuteInformationManagerCommandReturn.Builder var495 = ExecuteInformationManagerCommandReturn.newBuilder();
            ExecuteInformationManagerCommandReturn.Builder $this$decodeJsonPayload_u24lambda_u2489 = var495;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2489);
            var10000 = $this$decodeJsonPayload_u24lambda_u2489.build();
         } else {
            ExecuteInformationManagerCommandParameters.Builder var496 = ExecuteInformationManagerCommandParameters.newBuilder();
            ExecuteInformationManagerCommandParameters.Builder $this$decodeJsonPayload_u24lambda_u2490 = var496;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2490);
            var10000 = $this$decodeJsonPayload_u24lambda_u2490.build();
         }

         GeneratedMessageV3 var92 = (GeneratedMessageV3) var10000;
         Intrinsics.checkNotNullExpressionValue(var92, "if (isResponse) {\n      \u2026his); build() }\n        }");
         var10000 = var92;
      } else if (Intrinsics.areEqual(var4, BatteryAddresses.EXECUTE_INFORMATION_MANAGER_COMMAND_IBD.getAddress())) {
         if (isResponse) {
            ExecuteInformationManagerCommandReturn.Builder var497 = ExecuteInformationManagerCommandReturn.newBuilder();
            ExecuteInformationManagerCommandReturn.Builder $this$decodeJsonPayload_u24lambda_u2491 = var497;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2491);
            var10000 = $this$decodeJsonPayload_u24lambda_u2491.build();
         } else {
            ExecuteInformationManagerCommandParameters.Builder var498 = ExecuteInformationManagerCommandParameters.newBuilder();
            ExecuteInformationManagerCommandParameters.Builder $this$decodeJsonPayload_u24lambda_u2492 = var498;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2492);
            var10000 = $this$decodeJsonPayload_u24lambda_u2492.build();
         }

         GeneratedMessageV3 var93 = (GeneratedMessageV3) var10000;
         Intrinsics.checkNotNullExpressionValue(var93, "if (isResponse) {\n      \u2026his); build() }\n        }");
         var10000 = var93;
      } else if (Intrinsics.areEqual(var4, BatteryAddresses.EXECUTE_INFORMATION_MANAGER_COMMAND_OEM.getAddress())) {
         if (isResponse) {
            ExecuteInformationManagerCommandReturn.Builder var499 = ExecuteInformationManagerCommandReturn.newBuilder();
            ExecuteInformationManagerCommandReturn.Builder $this$decodeJsonPayload_u24lambda_u2493 = var499;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2493);
            var10000 = $this$decodeJsonPayload_u24lambda_u2493.build();
         } else {
            ExecuteInformationManagerCommandParameters.Builder var500 = ExecuteInformationManagerCommandParameters.newBuilder();
            ExecuteInformationManagerCommandParameters.Builder $this$decodeJsonPayload_u24lambda_u2494 = var500;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2494);
            var10000 = $this$decodeJsonPayload_u24lambda_u2494.build();
         }

         GeneratedMessageV3 var94 = (GeneratedMessageV3) var10000;
         Intrinsics.checkNotNullExpressionValue(var94, "if (isResponse) {\n      \u2026his); build() }\n        }");
         var10000 = var94;
      } else if (Intrinsics.areEqual(var4, BatteryAddresses.EXECUTE_INFORMATION_MANAGER_COMMAND_SP.getAddress())) {
         if (isResponse) {
            ExecuteInformationManagerCommandReturn.Builder var501 = ExecuteInformationManagerCommandReturn.newBuilder();
            ExecuteInformationManagerCommandReturn.Builder $this$decodeJsonPayload_u24lambda_u2495 = var501;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2495);
            var10000 = $this$decodeJsonPayload_u24lambda_u2495.build();
         } else {
            ExecuteInformationManagerCommandParameters.Builder var502 = ExecuteInformationManagerCommandParameters.newBuilder();
            ExecuteInformationManagerCommandParameters.Builder $this$decodeJsonPayload_u24lambda_u2496 = var502;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2496);
            var10000 = $this$decodeJsonPayload_u24lambda_u2496.build();
         }

         GeneratedMessageV3 var95 = (GeneratedMessageV3) var10000;
         Intrinsics.checkNotNullExpressionValue(var95, "if (isResponse) {\n      \u2026his); build() }\n        }");
         var10000 = var95;
      } else if (Intrinsics.areEqual(var4, BatteryAddresses.FEATURE_PROPERTIES_RELEASE1.getAddress())) {
         BatteryFeaturePropertiesRelease1.Builder var503 = BatteryFeaturePropertiesRelease1.newBuilder();
         BatteryFeaturePropertiesRelease1.Builder $this$decodeJsonPayload_u24lambda_u2497 = var503;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2497);
         BatteryFeaturePropertiesRelease1 var96 = $this$decodeJsonPayload_u24lambda_u2497.build();
         Intrinsics.checkNotNullExpressionValue(var96, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var96;
      } else if (Intrinsics.areEqual(var4, BatteryAddresses.HARDWARE_SOFTWARE_VERSION.getAddress())) {
         ShortVersion.Builder var504 = ShortVersion.newBuilder();
         ShortVersion.Builder $this$decodeJsonPayload_u24lambda_u2498 = var504;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2498);
         ShortVersion var97 = $this$decodeJsonPayload_u24lambda_u2498.build();
         Intrinsics.checkNotNullExpressionValue(var97, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var97;
      } else if (Intrinsics.areEqual(var4, BatteryAddresses.HARDWARE_VERSION.getAddress())) {
         ShortVersion.Builder var505 = ShortVersion.newBuilder();
         ShortVersion.Builder $this$decodeJsonPayload_u24lambda_u2499 = var505;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u2499);
         ShortVersion var98 = $this$decodeJsonPayload_u24lambda_u2499.build();
         Intrinsics.checkNotNullExpressionValue(var98, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var98;
      } else if (Intrinsics.areEqual(var4, BatteryAddresses.IN_SOFTWARE_INSTALLATION_STATE.getAddress())) {
         BooleanMessage.Builder var506 = BooleanMessage.newBuilder();
         BooleanMessage.Builder $this$decodeJsonPayload_u24lambda_u24100 = var506;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24100);
         BooleanMessage var99 = $this$decodeJsonPayload_u24lambda_u24100.build();
         Intrinsics.checkNotNullExpressionValue(var99, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var99;
      } else if (Intrinsics.areEqual(var4, BatteryAddresses.IS_SAMPLE_SOFTWARE.getAddress())) {
         BooleanMessage.Builder var507 = BooleanMessage.newBuilder();
         BooleanMessage.Builder $this$decodeJsonPayload_u24lambda_u24101 = var507;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24101);
         BooleanMessage var100 = $this$decodeJsonPayload_u24lambda_u24101.build();
         Intrinsics.checkNotNullExpressionValue(var100, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var100;
      } else if (Intrinsics.areEqual(var4, BatteryAddresses.LAST_END_OF_CHARGE_VOLTAGE.getAddress())) {
         Uint16NormFactor10Message.Builder var508 = Uint16NormFactor10Message.newBuilder();
         Uint16NormFactor10Message.Builder $this$decodeJsonPayload_u24lambda_u24102 = var508;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24102);
         Uint16NormFactor10Message var101 = $this$decodeJsonPayload_u24lambda_u24102.build();
         Intrinsics.checkNotNullExpressionValue(var101, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var101;
      } else if (Intrinsics.areEqual(var4, BatteryAddresses.LED_TEST_PATTERN_ON.getAddress())) {
         BooleanMessage.Builder var509 = BooleanMessage.newBuilder();
         BooleanMessage.Builder $this$decodeJsonPayload_u24lambda_u24103 = var509;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24103);
         BooleanMessage var102 = $this$decodeJsonPayload_u24lambda_u24103.build();
         Intrinsics.checkNotNullExpressionValue(var102, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var102;
      } else if (Intrinsics.areEqual(var4, BatteryAddresses.MANUFACTURING_DATE.getAddress())) {
         DateDDMMYYYY.Builder var510 = DateDDMMYYYY.newBuilder();
         DateDDMMYYYY.Builder $this$decodeJsonPayload_u24lambda_u24104 = var510;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24104);
         DateDDMMYYYY var103 = $this$decodeJsonPayload_u24lambda_u24104.build();
         Intrinsics.checkNotNullExpressionValue(var103, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var103;
      } else if (Intrinsics.areEqual(var4, BatteryAddresses.MAXIMUM_CHARGING_CURRENT.getAddress())) {
         Int16NormFactor10Message.Builder var511 = Int16NormFactor10Message.newBuilder();
         Int16NormFactor10Message.Builder $this$decodeJsonPayload_u24lambda_u24105 = var511;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24105);
         Int16NormFactor10Message var104 = $this$decodeJsonPayload_u24lambda_u24105.build();
         Intrinsics.checkNotNullExpressionValue(var104, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var104;
      } else if (Intrinsics.areEqual(var4, BatteryAddresses.MAXIMUM_PACK_TEMPERATURE.getAddress())) {
         Int16NormFactor10Message.Builder var512 = Int16NormFactor10Message.newBuilder();
         Int16NormFactor10Message.Builder $this$decodeJsonPayload_u24lambda_u24106 = var512;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24106);
         Int16NormFactor10Message var105 = $this$decodeJsonPayload_u24lambda_u24106.build();
         Intrinsics.checkNotNullExpressionValue(var105, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var105;
      } else if (Intrinsics.areEqual(var4, BatteryAddresses.MINIMUM_PACK_TEMPERATURE.getAddress())) {
         Int16NormFactor10Message.Builder var513 = Int16NormFactor10Message.newBuilder();
         Int16NormFactor10Message.Builder $this$decodeJsonPayload_u24lambda_u24107 = var513;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24107);
         Int16NormFactor10Message var106 = $this$decodeJsonPayload_u24lambda_u24107.build();
         Intrinsics.checkNotNullExpressionValue(var106, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var106;
      } else if (Intrinsics.areEqual(var4, BatteryAddresses.NUMBER_OF_FULL_CHARGE_CYCLES.getAddress())) {
         Uint16NormFactor10Message.Builder var514 = Uint16NormFactor10Message.newBuilder();
         Uint16NormFactor10Message.Builder $this$decodeJsonPayload_u24lambda_u24108 = var514;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24108);
         Uint16NormFactor10Message var107 = $this$decodeJsonPayload_u24lambda_u24108.build();
         Intrinsics.checkNotNullExpressionValue(var107, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var107;
      } else if (Intrinsics.areEqual(var4, BatteryAddresses.PART_NUMBER.getAddress())) {
         PartNumber.Builder var515 = PartNumber.newBuilder();
         PartNumber.Builder $this$decodeJsonPayload_u24lambda_u24109 = var515;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24109);
         PartNumber var108 = $this$decodeJsonPayload_u24lambda_u24109.build();
         Intrinsics.checkNotNullExpressionValue(var108, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var108;
      } else if (Intrinsics.areEqual(var4, BatteryAddresses.PRESENT_CELL_TEMPERATURE.getAddress())) {
         Int16Message.Builder var516 = Int16Message.newBuilder();
         Int16Message.Builder $this$decodeJsonPayload_u24lambda_u24110 = var516;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24110);
         Int16Message var109 = $this$decodeJsonPayload_u24lambda_u24110.build();
         Intrinsics.checkNotNullExpressionValue(var109, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var109;
      } else if (Intrinsics.areEqual(var4, BatteryAddresses.PRESENT_CELL_VOLTAGE.getAddress())) {
         Uint16Message.Builder var517 = Uint16Message.newBuilder();
         Uint16Message.Builder $this$decodeJsonPayload_u24lambda_u24111 = var517;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24111);
         Uint16Message var110 = $this$decodeJsonPayload_u24lambda_u24111.build();
         Intrinsics.checkNotNullExpressionValue(var110, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var110;
      } else if (Intrinsics.areEqual(var4, BatteryAddresses.PRODUCT_CODE.getAddress())) {
         ProductCode.Builder var518 = ProductCode.newBuilder();
         ProductCode.Builder $this$decodeJsonPayload_u24lambda_u24112 = var518;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24112);
         ProductCode var111 = $this$decodeJsonPayload_u24lambda_u24112.build();
         Intrinsics.checkNotNullExpressionValue(var111, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var111;
      } else if (Intrinsics.areEqual(var4, BatteryAddresses.PRODUCT_NAME.getAddress())) {
         ProductName.Builder var519 = ProductName.newBuilder();
         ProductName.Builder $this$decodeJsonPayload_u24lambda_u24113 = var519;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24113);
         ProductName var112 = $this$decodeJsonPayload_u24lambda_u24113.build();
         Intrinsics.checkNotNullExpressionValue(var112, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var112;
      } else if (Intrinsics.areEqual(var4, BatteryAddresses.REMAINING_ENERGY.getAddress())) {
         Uint16NormFactor10Message.Builder var520 = Uint16NormFactor10Message.newBuilder();
         Uint16NormFactor10Message.Builder $this$decodeJsonPayload_u24lambda_u24114 = var520;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24114);
         Uint16NormFactor10Message var113 = $this$decodeJsonPayload_u24lambda_u24114.build();
         Intrinsics.checkNotNullExpressionValue(var113, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var113;
      } else if (Intrinsics.areEqual(var4, BatteryAddresses.REMAINING_ENERGY_FOR_RIDER.getAddress())) {
         Uint16NormFactor10Message.Builder var521 = Uint16NormFactor10Message.newBuilder();
         Uint16NormFactor10Message.Builder $this$decodeJsonPayload_u24lambda_u24115 = var521;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24115);
         Uint16NormFactor10Message var114 = $this$decodeJsonPayload_u24lambda_u24115.build();
         Intrinsics.checkNotNullExpressionValue(var114, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var114;
      } else if (Intrinsics.areEqual(var4, BatteryAddresses.SERIAL_NUMBER.getAddress())) {
         SerialNumber.Builder var522 = SerialNumber.newBuilder();
         SerialNumber.Builder $this$decodeJsonPayload_u24lambda_u24116 = var522;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24116);
         SerialNumber var115 = $this$decodeJsonPayload_u24lambda_u24116.build();
         Intrinsics.checkNotNullExpressionValue(var115, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var115;
      } else if (Intrinsics.areEqual(var4, BatteryAddresses.SERVICE_CHARGE_STATE.getAddress())) {
         ServiceChargeStateEnumMessage.Builder var523 = ServiceChargeStateEnumMessage.newBuilder();
         ServiceChargeStateEnumMessage.Builder $this$decodeJsonPayload_u24lambda_u24117 = var523;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24117);
         ServiceChargeStateEnumMessage var116 = $this$decodeJsonPayload_u24lambda_u24117.build();
         Intrinsics.checkNotNullExpressionValue(var116, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var116;
      } else if (Intrinsics.areEqual(var4, BatteryAddresses.SOFTWARE_VERSION.getAddress())) {
         SoftwareVersion.Builder var524 = SoftwareVersion.newBuilder();
         SoftwareVersion.Builder $this$decodeJsonPayload_u24lambda_u24118 = var524;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24118);
         SoftwareVersion var117 = $this$decodeJsonPayload_u24lambda_u24118.build();
         Intrinsics.checkNotNullExpressionValue(var117, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var117;
      } else if (Intrinsics.areEqual(var4, BatteryAddresses.SO_C_LOWER_LIMIT.getAddress())) {
         Uint8Message.Builder var525 = Uint8Message.newBuilder();
         Uint8Message.Builder $this$decodeJsonPayload_u24lambda_u24119 = var525;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24119);
         Uint8Message var118 = $this$decodeJsonPayload_u24lambda_u24119.build();
         Intrinsics.checkNotNullExpressionValue(var118, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var118;
      } else if (Intrinsics.areEqual(var4, BatteryAddresses.SO_C_UPPER_LIMIT.getAddress())) {
         Uint8Message.Builder var526 = Uint8Message.newBuilder();
         Uint8Message.Builder $this$decodeJsonPayload_u24lambda_u24120 = var526;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24120);
         Uint8Message var119 = $this$decodeJsonPayload_u24lambda_u24120.build();
         Intrinsics.checkNotNullExpressionValue(var119, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var119;
      } else if (Intrinsics.areEqual(var4, BatteryAddresses.STATE_OF_CHARGE.getAddress())) {
         Uint8Message.Builder var527 = Uint8Message.newBuilder();
         Uint8Message.Builder $this$decodeJsonPayload_u24lambda_u24121 = var527;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24121);
         Uint8Message var120 = $this$decodeJsonPayload_u24lambda_u24121.build();
         Intrinsics.checkNotNullExpressionValue(var120, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var120;
      } else if (Intrinsics.areEqual(var4, BoschDiagnoseAppAddresses.DATA_MODEL_VERSION.getAddress())) {
         SoftwareVersion.Builder var528 = SoftwareVersion.newBuilder();
         SoftwareVersion.Builder $this$decodeJsonPayload_u24lambda_u24122 = var528;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24122);
         SoftwareVersion var121 = $this$decodeJsonPayload_u24lambda_u24122.build();
         Intrinsics.checkNotNullExpressionValue(var121, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var121;
      } else if (Intrinsics.areEqual(var4, ConnectModuleAddresses.ALARM_FEATURE_ENABLED_CONFIGURATION.getAddress())) {
         AlarmFeatureEnabledConfiguration.Builder var529 = AlarmFeatureEnabledConfiguration.newBuilder();
         AlarmFeatureEnabledConfiguration.Builder $this$decodeJsonPayload_u24lambda_u24123 = var529;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24123);
         AlarmFeatureEnabledConfiguration var122 = $this$decodeJsonPayload_u24lambda_u24123.build();
         Intrinsics.checkNotNullExpressionValue(var122, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var122;
      } else if (Intrinsics.areEqual(var4, ConnectModuleAddresses.ALARM_FEATURE_SETTINGS.getAddress())) {
         BcmAlarmFeatureSettings.Builder var530 = BcmAlarmFeatureSettings.newBuilder();
         BcmAlarmFeatureSettings.Builder $this$decodeJsonPayload_u24lambda_u24124 = var530;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24124);
         BcmAlarmFeatureSettings var123 = $this$decodeJsonPayload_u24lambda_u24124.build();
         Intrinsics.checkNotNullExpressionValue(var123, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var123;
      } else if (Intrinsics.areEqual(var4, ConnectModuleAddresses.BATTERY_STATUS.getAddress())) {
         BatteryStatusEnumMessage.Builder var531 = BatteryStatusEnumMessage.newBuilder();
         BatteryStatusEnumMessage.Builder $this$decodeJsonPayload_u24lambda_u24125 = var531;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24125);
         BatteryStatusEnumMessage var124 = $this$decodeJsonPayload_u24lambda_u24125.build();
         Intrinsics.checkNotNullExpressionValue(var124, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var124;
      } else if (Intrinsics.areEqual(var4, ConnectModuleAddresses.BATTERY_VOLTAGE.getAddress())) {
         Uint16Message.Builder var532 = Uint16Message.newBuilder();
         Uint16Message.Builder $this$decodeJsonPayload_u24lambda_u24126 = var532;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24126);
         Uint16Message var125 = $this$decodeJsonPayload_u24lambda_u24126.build();
         Intrinsics.checkNotNullExpressionValue(var125, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var125;
      } else if (Intrinsics.areEqual(var4, ConnectModuleAddresses.BOOTLOADER_SOFTWARE_VERSION.getAddress())) {
         SoftwareVersion.Builder var533 = SoftwareVersion.newBuilder();
         SoftwareVersion.Builder $this$decodeJsonPayload_u24lambda_u24127 = var533;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24127);
         SoftwareVersion var126 = $this$decodeJsonPayload_u24lambda_u24127.build();
         Intrinsics.checkNotNullExpressionValue(var126, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var126;
      } else if (Intrinsics.areEqual(var4, ConnectModuleAddresses.COMPONENT_LOCKED.getAddress())) {
         BooleanMessage.Builder var534 = BooleanMessage.newBuilder();
         BooleanMessage.Builder $this$decodeJsonPayload_u24lambda_u24128 = var534;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24128);
         BooleanMessage var127 = $this$decodeJsonPayload_u24lambda_u24128.build();
         Intrinsics.checkNotNullExpressionValue(var127, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var127;
      } else if (Intrinsics.areEqual(var4, ConnectModuleAddresses.COMPONENT_LOCK_CONFIGURATION.getAddress())) {
         ComponentLockConfiguration.Builder var535 = ComponentLockConfiguration.newBuilder();
         ComponentLockConfiguration.Builder $this$decodeJsonPayload_u24lambda_u24129 = var535;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24129);
         ComponentLockConfiguration var128 = $this$decodeJsonPayload_u24lambda_u24129.build();
         Intrinsics.checkNotNullExpressionValue(var128, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var128;
      } else if (Intrinsics.areEqual(var4, ConnectModuleAddresses.EXECUTE_INFORMATION_MANAGER_COMMAND_BOSCH.getAddress())) {
         if (isResponse) {
            ExecuteInformationManagerCommandReturn.Builder var536 = ExecuteInformationManagerCommandReturn.newBuilder();
            ExecuteInformationManagerCommandReturn.Builder $this$decodeJsonPayload_u24lambda_u24130 = var536;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24130);
            var10000 = $this$decodeJsonPayload_u24lambda_u24130.build();
         } else {
            ExecuteInformationManagerCommandParameters.Builder var537 = ExecuteInformationManagerCommandParameters.newBuilder();
            ExecuteInformationManagerCommandParameters.Builder $this$decodeJsonPayload_u24lambda_u24131 = var537;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24131);
            var10000 = $this$decodeJsonPayload_u24lambda_u24131.build();
         }

         GeneratedMessageV3 var129 = (GeneratedMessageV3) var10000;
         Intrinsics.checkNotNullExpressionValue(var129, "if (isResponse) {\n      \u2026his); build() }\n        }");
         var10000 = var129;
      } else if (Intrinsics.areEqual(var4, ConnectModuleAddresses.EXECUTE_INFORMATION_MANAGER_COMMAND_IBD.getAddress())) {
         if (isResponse) {
            ExecuteInformationManagerCommandReturn.Builder var538 = ExecuteInformationManagerCommandReturn.newBuilder();
            ExecuteInformationManagerCommandReturn.Builder $this$decodeJsonPayload_u24lambda_u24132 = var538;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24132);
            var10000 = $this$decodeJsonPayload_u24lambda_u24132.build();
         } else {
            ExecuteInformationManagerCommandParameters.Builder var539 = ExecuteInformationManagerCommandParameters.newBuilder();
            ExecuteInformationManagerCommandParameters.Builder $this$decodeJsonPayload_u24lambda_u24133 = var539;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24133);
            var10000 = $this$decodeJsonPayload_u24lambda_u24133.build();
         }

         GeneratedMessageV3 var130 = (GeneratedMessageV3) var10000;
         Intrinsics.checkNotNullExpressionValue(var130, "if (isResponse) {\n      \u2026his); build() }\n        }");
         var10000 = var130;
      } else if (Intrinsics.areEqual(var4, ConnectModuleAddresses.EXECUTE_INFORMATION_MANAGER_COMMAND_OEM.getAddress())) {
         if (isResponse) {
            ExecuteInformationManagerCommandReturn.Builder var540 = ExecuteInformationManagerCommandReturn.newBuilder();
            ExecuteInformationManagerCommandReturn.Builder $this$decodeJsonPayload_u24lambda_u24134 = var540;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24134);
            var10000 = $this$decodeJsonPayload_u24lambda_u24134.build();
         } else {
            ExecuteInformationManagerCommandParameters.Builder var541 = ExecuteInformationManagerCommandParameters.newBuilder();
            ExecuteInformationManagerCommandParameters.Builder $this$decodeJsonPayload_u24lambda_u24135 = var541;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24135);
            var10000 = $this$decodeJsonPayload_u24lambda_u24135.build();
         }

         GeneratedMessageV3 var131 = (GeneratedMessageV3) var10000;
         Intrinsics.checkNotNullExpressionValue(var131, "if (isResponse) {\n      \u2026his); build() }\n        }");
         var10000 = var131;
      } else if (Intrinsics.areEqual(var4, ConnectModuleAddresses.EXECUTE_INFORMATION_MANAGER_COMMAND_SP.getAddress())) {
         if (isResponse) {
            ExecuteInformationManagerCommandReturn.Builder var542 = ExecuteInformationManagerCommandReturn.newBuilder();
            ExecuteInformationManagerCommandReturn.Builder $this$decodeJsonPayload_u24lambda_u24136 = var542;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24136);
            var10000 = $this$decodeJsonPayload_u24lambda_u24136.build();
         } else {
            ExecuteInformationManagerCommandParameters.Builder var543 = ExecuteInformationManagerCommandParameters.newBuilder();
            ExecuteInformationManagerCommandParameters.Builder $this$decodeJsonPayload_u24lambda_u24137 = var543;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24137);
            var10000 = $this$decodeJsonPayload_u24lambda_u24137.build();
         }

         GeneratedMessageV3 var132 = (GeneratedMessageV3) var10000;
         Intrinsics.checkNotNullExpressionValue(var132, "if (isResponse) {\n      \u2026his); build() }\n        }");
         var10000 = var132;
      } else if (Intrinsics.areEqual(var4, ConnectModuleAddresses.HARDWARE_SOFTWARE_VERSION.getAddress())) {
         ShortVersion.Builder var544 = ShortVersion.newBuilder();
         ShortVersion.Builder $this$decodeJsonPayload_u24lambda_u24138 = var544;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24138);
         ShortVersion var133 = $this$decodeJsonPayload_u24lambda_u24138.build();
         Intrinsics.checkNotNullExpressionValue(var133, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var133;
      } else if (Intrinsics.areEqual(var4, ConnectModuleAddresses.HARDWARE_VERSION.getAddress())) {
         ShortVersion.Builder var545 = ShortVersion.newBuilder();
         ShortVersion.Builder $this$decodeJsonPayload_u24lambda_u24139 = var545;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24139);
         ShortVersion var134 = $this$decodeJsonPayload_u24lambda_u24139.build();
         Intrinsics.checkNotNullExpressionValue(var134, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var134;
      } else if (Intrinsics.areEqual(var4, ConnectModuleAddresses.IN_SOFTWARE_INSTALLATION_STATE.getAddress())) {
         BooleanMessage.Builder var546 = BooleanMessage.newBuilder();
         BooleanMessage.Builder $this$decodeJsonPayload_u24lambda_u24140 = var546;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24140);
         BooleanMessage var135 = $this$decodeJsonPayload_u24lambda_u24140.build();
         Intrinsics.checkNotNullExpressionValue(var135, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var135;
      } else if (Intrinsics.areEqual(var4, ConnectModuleAddresses.IS_SAMPLE_SOFTWARE.getAddress())) {
         BooleanMessage.Builder var547 = BooleanMessage.newBuilder();
         BooleanMessage.Builder $this$decodeJsonPayload_u24lambda_u24141 = var547;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24141);
         BooleanMessage var136 = $this$decodeJsonPayload_u24lambda_u24141.build();
         Intrinsics.checkNotNullExpressionValue(var136, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var136;
      } else if (Intrinsics.areEqual(var4, ConnectModuleAddresses.LATEST_GNSS_TIMESTAMP.getAddress())) {
         TimestampNullable.Builder var548 = TimestampNullable.newBuilder();
         TimestampNullable.Builder $this$decodeJsonPayload_u24lambda_u24142 = var548;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24142);
         TimestampNullable var137 = $this$decodeJsonPayload_u24lambda_u24142.build();
         Intrinsics.checkNotNullExpressionValue(var137, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var137;
      } else if (Intrinsics.areEqual(var4, ConnectModuleAddresses.MANUFACTURING_DATE.getAddress())) {
         DateDDMMYYYY.Builder var549 = DateDDMMYYYY.newBuilder();
         DateDDMMYYYY.Builder $this$decodeJsonPayload_u24lambda_u24143 = var549;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24143);
         DateDDMMYYYY var138 = $this$decodeJsonPayload_u24lambda_u24143.build();
         Intrinsics.checkNotNullExpressionValue(var138, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var138;
      } else if (Intrinsics.areEqual(var4, ConnectModuleAddresses.MODEM_FIRMWARE_VERSION.getAddress())) {
         ModemFirmwareVersionNullable.Builder var550 = ModemFirmwareVersionNullable.newBuilder();
         ModemFirmwareVersionNullable.Builder $this$decodeJsonPayload_u24lambda_u24144 = var550;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24144);
         ModemFirmwareVersionNullable var139 = $this$decodeJsonPayload_u24lambda_u24144.build();
         Intrinsics.checkNotNullExpressionValue(var139, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var139;
      } else if (Intrinsics.areEqual(var4, ConnectModuleAddresses.PART_NUMBER.getAddress())) {
         PartNumber.Builder var551 = PartNumber.newBuilder();
         PartNumber.Builder $this$decodeJsonPayload_u24lambda_u24145 = var551;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24145);
         PartNumber var140 = $this$decodeJsonPayload_u24lambda_u24145.build();
         Intrinsics.checkNotNullExpressionValue(var140, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var140;
      } else if (Intrinsics.areEqual(var4, ConnectModuleAddresses.PRODUCTION_LINE.getAddress())) {
         ProductionLine.Builder var552 = ProductionLine.newBuilder();
         ProductionLine.Builder $this$decodeJsonPayload_u24lambda_u24146 = var552;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24146);
         ProductionLine var141 = $this$decodeJsonPayload_u24lambda_u24146.build();
         Intrinsics.checkNotNullExpressionValue(var141, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var141;
      } else if (Intrinsics.areEqual(var4, ConnectModuleAddresses.PRODUCTION_PLANT_CODE.getAddress())) {
         ProductionPlantCode.Builder var553 = ProductionPlantCode.newBuilder();
         ProductionPlantCode.Builder $this$decodeJsonPayload_u24lambda_u24147 = var553;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24147);
         ProductionPlantCode var142 = $this$decodeJsonPayload_u24lambda_u24147.build();
         Intrinsics.checkNotNullExpressionValue(var142, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var142;
      } else if (Intrinsics.areEqual(var4, ConnectModuleAddresses.PRODUCT_CODE.getAddress())) {
         ProductCode.Builder var554 = ProductCode.newBuilder();
         ProductCode.Builder $this$decodeJsonPayload_u24lambda_u24148 = var554;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24148);
         ProductCode var143 = $this$decodeJsonPayload_u24lambda_u24148.build();
         Intrinsics.checkNotNullExpressionValue(var143, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var143;
      } else if (Intrinsics.areEqual(var4, ConnectModuleAddresses.PRODUCT_NAME.getAddress())) {
         ProductName.Builder var555 = ProductName.newBuilder();
         ProductName.Builder $this$decodeJsonPayload_u24lambda_u24149 = var555;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24149);
         ProductName var144 = $this$decodeJsonPayload_u24lambda_u24149.build();
         Intrinsics.checkNotNullExpressionValue(var144, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var144;
      } else if (Intrinsics.areEqual(var4, ConnectModuleAddresses.SERIAL_NUMBER.getAddress())) {
         SerialNumber.Builder var556 = SerialNumber.newBuilder();
         SerialNumber.Builder $this$decodeJsonPayload_u24lambda_u24150 = var556;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24150);
         SerialNumber var145 = $this$decodeJsonPayload_u24lambda_u24150.build();
         Intrinsics.checkNotNullExpressionValue(var145, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var145;
      } else if (Intrinsics.areEqual(var4, ConnectModuleAddresses.SHIPPING_MODE.getAddress())) {
         BooleanMessage.Builder var557 = BooleanMessage.newBuilder();
         BooleanMessage.Builder $this$decodeJsonPayload_u24lambda_u24151 = var557;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24151);
         BooleanMessage var146 = $this$decodeJsonPayload_u24lambda_u24151.build();
         Intrinsics.checkNotNullExpressionValue(var146, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var146;
      } else if (Intrinsics.areEqual(var4, ConnectModuleAddresses.SOFTWARE_VERSION.getAddress())) {
         SoftwareVersion.Builder var558 = SoftwareVersion.newBuilder();
         SoftwareVersion.Builder $this$decodeJsonPayload_u24lambda_u24152 = var558;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24152);
         SoftwareVersion var147 = $this$decodeJsonPayload_u24lambda_u24152.build();
         Intrinsics.checkNotNullExpressionValue(var147, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var147;
      } else if (Intrinsics.areEqual(var4, ConnectModuleAddresses.TRANSPORTATION_MODE_CONFIGURATION.getAddress())) {
         TransportationModeConfiguration.Builder var559 = TransportationModeConfiguration.newBuilder();
         TransportationModeConfiguration.Builder $this$decodeJsonPayload_u24lambda_u24153 = var559;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24153);
         TransportationModeConfiguration var148 = $this$decodeJsonPayload_u24lambda_u24153.build();
         Intrinsics.checkNotNullExpressionValue(var148, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var148;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.ACTIVE_ASSIST_MODES.getAddress())) {
         ArrayOf4ActiveAssistModeIdentifier.Builder var560 = ArrayOf4ActiveAssistModeIdentifier.newBuilder();
         ArrayOf4ActiveAssistModeIdentifier.Builder $this$decodeJsonPayload_u24lambda_u24154 = var560;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24154);
         ArrayOf4ActiveAssistModeIdentifier var149 = $this$decodeJsonPayload_u24lambda_u24154.build();
         Intrinsics.checkNotNullExpressionValue(var149, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var149;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.ADDING_ASSIST_MODES_LOCKED.getAddress())) {
         BooleanMessage.Builder var561 = BooleanMessage.newBuilder();
         BooleanMessage.Builder $this$decodeJsonPayload_u24lambda_u24155 = var561;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24155);
         BooleanMessage var150 = $this$decodeJsonPayload_u24lambda_u24155.build();
         Intrinsics.checkNotNullExpressionValue(var150, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var150;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.ALWAYS_SHOW_BIKE_SPEED_IN_DISPLAY.getAddress())) {
         BooleanMessage.Builder var562 = BooleanMessage.newBuilder();
         BooleanMessage.Builder $this$decodeJsonPayload_u24lambda_u24156 = var562;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24156);
         BooleanMessage var151 = $this$decodeJsonPayload_u24lambda_u24156.build();
         Intrinsics.checkNotNullExpressionValue(var151, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var151;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.ASSIST_MODE.getAddress())) {
         Uint8Message.Builder var563 = Uint8Message.newBuilder();
         Uint8Message.Builder $this$decodeJsonPayload_u24lambda_u24157 = var563;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24157);
         Uint8Message var152 = $this$decodeJsonPayload_u24lambda_u24157.build();
         Intrinsics.checkNotNullExpressionValue(var152, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var152;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.ASSIST_MODE_COLORS.getAddress())) {
         ArrayOf5Uint32.Builder var564 = ArrayOf5Uint32.newBuilder();
         ArrayOf5Uint32.Builder $this$decodeJsonPayload_u24lambda_u24158 = var564;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24158);
         ArrayOf5Uint32 var153 = $this$decodeJsonPayload_u24lambda_u24158.build();
         Intrinsics.checkNotNullExpressionValue(var153, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var153;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.ASSIST_MODE_IS_OEM_ADJUSTABLE.getAddress())) {
         if (isResponse) {
            BooleanMessage.Builder var565 = BooleanMessage.newBuilder();
            BooleanMessage.Builder $this$decodeJsonPayload_u24lambda_u24159 = var565;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24159);
            var10000 = $this$decodeJsonPayload_u24lambda_u24159.build();
         } else {
            ConfigId.Builder var566 = ConfigId.newBuilder();
            ConfigId.Builder $this$decodeJsonPayload_u24lambda_u24160 = var566;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24160);
            var10000 = $this$decodeJsonPayload_u24lambda_u24160.build();
         }

         GeneratedMessageV3 var154 = (GeneratedMessageV3) var10000;
         Intrinsics.checkNotNullExpressionValue(var154, "if (isResponse) {\n      \u2026his); build() }\n        }");
         var10000 = var154;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.ASSIST_MODE_LONG_NAMES.getAddress())) {
         AssistModeLongNames.Builder var567 = AssistModeLongNames.newBuilder();
         AssistModeLongNames.Builder $this$decodeJsonPayload_u24lambda_u24161 = var567;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24161);
         AssistModeLongNames var155 = $this$decodeJsonPayload_u24lambda_u24161.build();
         Intrinsics.checkNotNullExpressionValue(var155, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var155;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.ASSIST_MODE_SHORT_NAMES.getAddress())) {
         AssistModeShortNames.Builder var568 = AssistModeShortNames.newBuilder();
         AssistModeShortNames.Builder $this$decodeJsonPayload_u24lambda_u24162 = var568;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24162);
         AssistModeShortNames var156 = $this$decodeJsonPayload_u24lambda_u24162.build();
         Intrinsics.checkNotNullExpressionValue(var156, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var156;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.ASSIST_MODE_STRENGTH.getAddress())) {
         if (isResponse) {
            Uint32Message.Builder var569 = Uint32Message.newBuilder();
            Uint32Message.Builder $this$decodeJsonPayload_u24lambda_u24163 = var569;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24163);
            var10000 = $this$decodeJsonPayload_u24lambda_u24163.build();
         } else {
            ConfigId.Builder var570 = ConfigId.newBuilder();
            ConfigId.Builder $this$decodeJsonPayload_u24lambda_u24164 = var570;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24164);
            var10000 = $this$decodeJsonPayload_u24lambda_u24164.build();
         }

         GeneratedMessageV3 var157 = (GeneratedMessageV3) var10000;
         Intrinsics.checkNotNullExpressionValue(var157, "if (isResponse) {\n      \u2026his); build() }\n        }");
         var10000 = var157;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.AVAILABLE_ASSIST_MODES_LOWER.getAddress())) {
         ArrayOf8AssistModeIdentifier.Builder var571 = ArrayOf8AssistModeIdentifier.newBuilder();
         ArrayOf8AssistModeIdentifier.Builder $this$decodeJsonPayload_u24lambda_u24165 = var571;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24165);
         ArrayOf8AssistModeIdentifier var158 = $this$decodeJsonPayload_u24lambda_u24165.build();
         Intrinsics.checkNotNullExpressionValue(var158, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var158;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.AVAILABLE_ASSIST_MODES_UPPER.getAddress())) {
         ArrayOf8AssistModeIdentifier.Builder var572 = ArrayOf8AssistModeIdentifier.newBuilder();
         ArrayOf8AssistModeIdentifier.Builder $this$decodeJsonPayload_u24lambda_u24166 = var572;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24166);
         ArrayOf8AssistModeIdentifier var159 = $this$decodeJsonPayload_u24lambda_u24166.build();
         Intrinsics.checkNotNullExpressionValue(var159, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var159;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.AVERAGE_RIDER_CADENCE.getAddress())) {
         Int16Message.Builder var573 = Int16Message.newBuilder();
         Int16Message.Builder $this$decodeJsonPayload_u24lambda_u24167 = var573;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24167);
         Int16Message var160 = $this$decodeJsonPayload_u24lambda_u24167.build();
         Intrinsics.checkNotNullExpressionValue(var160, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var160;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.BATTERY_KEY_LOCK_NUMBER.getAddress())) {
         String30Message.Builder var574 = String30Message.newBuilder();
         String30Message.Builder $this$decodeJsonPayload_u24lambda_u24168 = var574;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24168);
         String30Message var161 = $this$decodeJsonPayload_u24lambda_u24168.build();
         Intrinsics.checkNotNullExpressionValue(var161, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var161;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.BIKE_CATEGORY.getAddress())) {
         BikeCategoryEnumMessage.Builder var575 = BikeCategoryEnumMessage.newBuilder();
         BikeCategoryEnumMessage.Builder $this$decodeJsonPayload_u24lambda_u24169 = var575;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24169);
         BikeCategoryEnumMessage var162 = $this$decodeJsonPayload_u24lambda_u24169.build();
         Intrinsics.checkNotNullExpressionValue(var162, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var162;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.BIKE_CATEGORY_CONFIGURATION.getAddress())) {
         BikeCategoryConfiguration.Builder var576 = BikeCategoryConfiguration.newBuilder();
         BikeCategoryConfiguration.Builder $this$decodeJsonPayload_u24lambda_u24170 = var576;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24170);
         BikeCategoryConfiguration var163 = $this$decodeJsonPayload_u24lambda_u24170.build();
         Intrinsics.checkNotNullExpressionValue(var163, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var163;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.BIKE_ID.getAddress())) {
         UuidNullable.Builder var577 = UuidNullable.newBuilder();
         UuidNullable.Builder $this$decodeJsonPayload_u24lambda_u24171 = var577;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24171);
         UuidNullable var164 = $this$decodeJsonPayload_u24lambda_u24171.build();
         Intrinsics.checkNotNullExpressionValue(var164, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var164;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.BIKE_LIGHT.getAddress())) {
         BooleanMessage.Builder var578 = BooleanMessage.newBuilder();
         BooleanMessage.Builder $this$decodeJsonPayload_u24lambda_u24172 = var578;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24172);
         BooleanMessage var165 = $this$decodeJsonPayload_u24lambda_u24172.build();
         Intrinsics.checkNotNullExpressionValue(var165, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var165;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.BIKE_LIGHT_AVAILABLE.getAddress())) {
         BooleanMessage.Builder var579 = BooleanMessage.newBuilder();
         BooleanMessage.Builder $this$decodeJsonPayload_u24lambda_u24173 = var579;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24173);
         BooleanMessage var166 = $this$decodeJsonPayload_u24lambda_u24173.build();
         Intrinsics.checkNotNullExpressionValue(var166, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var166;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.BIKE_LIGHT_CONFIGURATION.getAddress())) {
         BikeLightConfigurationEnumMessage.Builder var580 = BikeLightConfigurationEnumMessage.newBuilder();
         BikeLightConfigurationEnumMessage.Builder $this$decodeJsonPayload_u24lambda_u24174 = var580;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24174);
         BikeLightConfigurationEnumMessage var167 = $this$decodeJsonPayload_u24lambda_u24174.build();
         Intrinsics.checkNotNullExpressionValue(var167, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var167;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.BIKE_LIGHT_CONFIGURATION_OEM.getAddress())) {
         BikeLightConfigurationOem.Builder var581 = BikeLightConfigurationOem.newBuilder();
         BikeLightConfigurationOem.Builder $this$decodeJsonPayload_u24lambda_u24175 = var581;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24175);
         BikeLightConfigurationOem var168 = $this$decodeJsonPayload_u24lambda_u24175.build();
         Intrinsics.checkNotNullExpressionValue(var168, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var168;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.BIKE_LIGHT_POWER.getAddress())) {
         Uint8NormFactor10Message.Builder var582 = Uint8NormFactor10Message.newBuilder();
         Uint8NormFactor10Message.Builder $this$decodeJsonPayload_u24lambda_u24176 = var582;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24176);
         Uint8NormFactor10Message var169 = $this$decodeJsonPayload_u24lambda_u24176.build();
         Intrinsics.checkNotNullExpressionValue(var169, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var169;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.BIKE_SPEED.getAddress())) {
         Uint16NormFactor100Message.Builder var583 = Uint16NormFactor100Message.newBuilder();
         Uint16NormFactor100Message.Builder $this$decodeJsonPayload_u24lambda_u24177 = var583;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24177);
         Uint16NormFactor100Message var170 = $this$decodeJsonPayload_u24lambda_u24177.build();
         Intrinsics.checkNotNullExpressionValue(var170, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var170;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.BOOTLOADER_SOFTWARE_VERSION.getAddress())) {
         SoftwareVersion.Builder var584 = SoftwareVersion.newBuilder();
         SoftwareVersion.Builder $this$decodeJsonPayload_u24lambda_u24178 = var584;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24178);
         SoftwareVersion var171 = $this$decodeJsonPayload_u24lambda_u24178.build();
         Intrinsics.checkNotNullExpressionValue(var171, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var171;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.COMPONENT_LOCKED.getAddress())) {
         BooleanMessage.Builder var585 = BooleanMessage.newBuilder();
         BooleanMessage.Builder $this$decodeJsonPayload_u24lambda_u24179 = var585;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24179);
         BooleanMessage var172 = $this$decodeJsonPayload_u24lambda_u24179.build();
         Intrinsics.checkNotNullExpressionValue(var172, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var172;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.COMPONENT_LOCK_CONFIGURATION.getAddress())) {
         ComponentLockConfiguration.Builder var586 = ComponentLockConfiguration.newBuilder();
         ComponentLockConfiguration.Builder $this$decodeJsonPayload_u24lambda_u24180 = var586;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24180);
         ComponentLockConfiguration var173 = $this$decodeJsonPayload_u24lambda_u24180.build();
         Intrinsics.checkNotNullExpressionValue(var173, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var173;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.CONNECT_MODULE_READY.getAddress())) {
         BooleanMessage.Builder var587 = BooleanMessage.newBuilder();
         BooleanMessage.Builder $this$decodeJsonPayload_u24lambda_u24181 = var587;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24181);
         BooleanMessage var174 = $this$decodeJsonPayload_u24lambda_u24181.build();
         Intrinsics.checkNotNullExpressionValue(var174, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var174;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.DISPLAYED_BIKE_SPEED.getAddress())) {
         Uint16NormFactor100Message.Builder var588 = Uint16NormFactor100Message.newBuilder();
         Uint16NormFactor100Message.Builder $this$decodeJsonPayload_u24lambda_u24182 = var588;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24182);
         Uint16NormFactor100Message var175 = $this$decodeJsonPayload_u24lambda_u24182.build();
         Intrinsics.checkNotNullExpressionValue(var175, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var175;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.DISTRACTED_RIDING_ALERT.getAddress())) {
         BooleanMessage.Builder var589 = BooleanMessage.newBuilder();
         BooleanMessage.Builder $this$decodeJsonPayload_u24lambda_u24183 = var589;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24183);
         BooleanMessage var176 = $this$decodeJsonPayload_u24lambda_u24183.build();
         Intrinsics.checkNotNullExpressionValue(var176, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var176;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.DRIVE_UNIT_FEATURE_PROPERTIES_RELEASE1.getAddress())) {
         DriveUnitFeaturePropertiesRelease1.Builder var590 = DriveUnitFeaturePropertiesRelease1.newBuilder();
         DriveUnitFeaturePropertiesRelease1.Builder $this$decodeJsonPayload_u24lambda_u24184 = var590;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24184);
         DriveUnitFeaturePropertiesRelease1 var177 = $this$decodeJsonPayload_u24lambda_u24184.build();
         Intrinsics.checkNotNullExpressionValue(var177, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var177;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.DRIVE_UNIT_FEATURE_PROPERTIES_RELEASE2.getAddress())) {
         DriveUnitFeaturePropertiesRelease2.Builder var591 = DriveUnitFeaturePropertiesRelease2.newBuilder();
         DriveUnitFeaturePropertiesRelease2.Builder $this$decodeJsonPayload_u24lambda_u24185 = var591;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24185);
         DriveUnitFeaturePropertiesRelease2 var178 = $this$decodeJsonPayload_u24lambda_u24185.build();
         Intrinsics.checkNotNullExpressionValue(var178, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var178;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.DRIVE_UNIT_FEATURE_PROPERTIES_RELEASE3.getAddress())) {
         DriveUnitFeaturePropertiesRelease3.Builder var592 = DriveUnitFeaturePropertiesRelease3.newBuilder();
         DriveUnitFeaturePropertiesRelease3.Builder $this$decodeJsonPayload_u24lambda_u24186 = var592;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24186);
         DriveUnitFeaturePropertiesRelease3 var179 = $this$decodeJsonPayload_u24lambda_u24186.build();
         Intrinsics.checkNotNullExpressionValue(var179, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var179;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.EXECUTE_INFORMATION_MANAGER_COMMAND_BOSCH.getAddress())) {
         if (isResponse) {
            ExecuteInformationManagerCommandReturn.Builder var593 = ExecuteInformationManagerCommandReturn.newBuilder();
            ExecuteInformationManagerCommandReturn.Builder $this$decodeJsonPayload_u24lambda_u24187 = var593;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24187);
            var10000 = $this$decodeJsonPayload_u24lambda_u24187.build();
         } else {
            ExecuteInformationManagerCommandParameters.Builder var594 = ExecuteInformationManagerCommandParameters.newBuilder();
            ExecuteInformationManagerCommandParameters.Builder $this$decodeJsonPayload_u24lambda_u24188 = var594;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24188);
            var10000 = $this$decodeJsonPayload_u24lambda_u24188.build();
         }

         GeneratedMessageV3 var180 = (GeneratedMessageV3) var10000;
         Intrinsics.checkNotNullExpressionValue(var180, "if (isResponse) {\n      \u2026his); build() }\n        }");
         var10000 = var180;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.EXECUTE_INFORMATION_MANAGER_COMMAND_IBD.getAddress())) {
         if (isResponse) {
            ExecuteInformationManagerCommandReturn.Builder var595 = ExecuteInformationManagerCommandReturn.newBuilder();
            ExecuteInformationManagerCommandReturn.Builder $this$decodeJsonPayload_u24lambda_u24189 = var595;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24189);
            var10000 = $this$decodeJsonPayload_u24lambda_u24189.build();
         } else {
            ExecuteInformationManagerCommandParameters.Builder var596 = ExecuteInformationManagerCommandParameters.newBuilder();
            ExecuteInformationManagerCommandParameters.Builder $this$decodeJsonPayload_u24lambda_u24190 = var596;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24190);
            var10000 = $this$decodeJsonPayload_u24lambda_u24190.build();
         }

         GeneratedMessageV3 var181 = (GeneratedMessageV3) var10000;
         Intrinsics.checkNotNullExpressionValue(var181, "if (isResponse) {\n      \u2026his); build() }\n        }");
         var10000 = var181;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.EXECUTE_INFORMATION_MANAGER_COMMAND_OEM.getAddress())) {
         if (isResponse) {
            ExecuteInformationManagerCommandReturn.Builder var597 = ExecuteInformationManagerCommandReturn.newBuilder();
            ExecuteInformationManagerCommandReturn.Builder $this$decodeJsonPayload_u24lambda_u24191 = var597;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24191);
            var10000 = $this$decodeJsonPayload_u24lambda_u24191.build();
         } else {
            ExecuteInformationManagerCommandParameters.Builder var598 = ExecuteInformationManagerCommandParameters.newBuilder();
            ExecuteInformationManagerCommandParameters.Builder $this$decodeJsonPayload_u24lambda_u24192 = var598;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24192);
            var10000 = $this$decodeJsonPayload_u24lambda_u24192.build();
         }

         GeneratedMessageV3 var182 = (GeneratedMessageV3) var10000;
         Intrinsics.checkNotNullExpressionValue(var182, "if (isResponse) {\n      \u2026his); build() }\n        }");
         var10000 = var182;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.EXECUTE_INFORMATION_MANAGER_COMMAND_SP.getAddress())) {
         if (isResponse) {
            ExecuteInformationManagerCommandReturn.Builder var599 = ExecuteInformationManagerCommandReturn.newBuilder();
            ExecuteInformationManagerCommandReturn.Builder $this$decodeJsonPayload_u24lambda_u24193 = var599;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24193);
            var10000 = $this$decodeJsonPayload_u24lambda_u24193.build();
         } else {
            ExecuteInformationManagerCommandParameters.Builder var600 = ExecuteInformationManagerCommandParameters.newBuilder();
            ExecuteInformationManagerCommandParameters.Builder $this$decodeJsonPayload_u24lambda_u24194 = var600;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24194);
            var10000 = $this$decodeJsonPayload_u24lambda_u24194.build();
         }

         GeneratedMessageV3 var183 = (GeneratedMessageV3) var10000;
         Intrinsics.checkNotNullExpressionValue(var183, "if (isResponse) {\n      \u2026his); build() }\n        }");
         var10000 = var183;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.EXTENDED_BIKE_SPEED.getAddress())) {
         ExtendedBikeSpeed.Builder var601 = ExtendedBikeSpeed.newBuilder();
         ExtendedBikeSpeed.Builder $this$decodeJsonPayload_u24lambda_u24195 = var601;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24195);
         ExtendedBikeSpeed var184 = $this$decodeJsonPayload_u24lambda_u24195.build();
         Intrinsics.checkNotNullExpressionValue(var184, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var184;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.FRONT_ANTI_LOCK_BRAKE_SYSTEM_ASSEMBLED.getAddress())) {
         BooleanMessage.Builder var602 = BooleanMessage.newBuilder();
         BooleanMessage.Builder $this$decodeJsonPayload_u24lambda_u24196 = var602;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24196);
         BooleanMessage var185 = $this$decodeJsonPayload_u24lambda_u24196.build();
         Intrinsics.checkNotNullExpressionValue(var185, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var185;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.GEARING_SYSTEM.getAddress())) {
         String40Message.Builder var603 = String40Message.newBuilder();
         String40Message.Builder $this$decodeJsonPayload_u24lambda_u24197 = var603;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24197);
         String40Message var186 = $this$decodeJsonPayload_u24lambda_u24197.build();
         Intrinsics.checkNotNullExpressionValue(var186, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var186;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.GEARSHIFT_APPLICATION_AVAILABLE.getAddress())) {
         IdentifierAvailableApplication.Builder var604 = IdentifierAvailableApplication.newBuilder();
         IdentifierAvailableApplication.Builder $this$decodeJsonPayload_u24lambda_u24198 = var604;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24198);
         IdentifierAvailableApplication var187 = $this$decodeJsonPayload_u24lambda_u24198.build();
         Intrinsics.checkNotNullExpressionValue(var187, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var187;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.GEARSHIFT_APPLICATION_REQUIRED.getAddress())) {
         ApplicationIdentifier.Builder var605 = ApplicationIdentifier.newBuilder();
         ApplicationIdentifier.Builder $this$decodeJsonPayload_u24lambda_u24199 = var605;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24199);
         ApplicationIdentifier var188 = $this$decodeJsonPayload_u24lambda_u24199.build();
         Intrinsics.checkNotNullExpressionValue(var188, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var188;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.GET_ASSIST_MODE_INFORMATION.getAddress())) {
         if (isResponse) {
            AssistModeInformationNullable.Builder var606 = AssistModeInformationNullable.newBuilder();
            AssistModeInformationNullable.Builder $this$decodeJsonPayload_u24lambda_u24200 = var606;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24200);
            var10000 = $this$decodeJsonPayload_u24lambda_u24200.build();
         } else {
            ConfigId.Builder var607 = ConfigId.newBuilder();
            ConfigId.Builder $this$decodeJsonPayload_u24lambda_u24201 = var607;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24201);
            var10000 = $this$decodeJsonPayload_u24lambda_u24201.build();
         }

         GeneratedMessageV3 var189 = (GeneratedMessageV3) var10000;
         Intrinsics.checkNotNullExpressionValue(var189, "if (isResponse) {\n      \u2026his); build() }\n        }");
         var10000 = var189;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.GET_ASSIST_MODE_STATISTICS.getAddress())) {
         if (isResponse) {
            AssistModeStatisticsNullable.Builder var608 = AssistModeStatisticsNullable.newBuilder();
            AssistModeStatisticsNullable.Builder $this$decodeJsonPayload_u24lambda_u24202 = var608;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24202);
            var10000 = $this$decodeJsonPayload_u24lambda_u24202.build();
         } else {
            ConfigId.Builder var609 = ConfigId.newBuilder();
            ConfigId.Builder $this$decodeJsonPayload_u24lambda_u24203 = var609;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24203);
            var10000 = $this$decodeJsonPayload_u24lambda_u24203.build();
         }

         GeneratedMessageV3 var190 = (GeneratedMessageV3) var10000;
         Intrinsics.checkNotNullExpressionValue(var190, "if (isResponse) {\n      \u2026his); build() }\n        }");
         var10000 = var190;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.HARDWARE_SOFTWARE_VERSION.getAddress())) {
         ShortVersion.Builder var610 = ShortVersion.newBuilder();
         ShortVersion.Builder $this$decodeJsonPayload_u24lambda_u24204 = var610;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24204);
         ShortVersion var191 = $this$decodeJsonPayload_u24lambda_u24204.build();
         Intrinsics.checkNotNullExpressionValue(var191, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var191;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.HARDWARE_VERSION.getAddress())) {
         ShortVersion.Builder var611 = ShortVersion.newBuilder();
         ShortVersion.Builder $this$decodeJsonPayload_u24lambda_u24205 = var611;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24205);
         ShortVersion var192 = $this$decodeJsonPayload_u24lambda_u24205.build();
         Intrinsics.checkNotNullExpressionValue(var192, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var192;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.HIGH_POWER_PORT_ACTIVE.getAddress())) {
         BooleanMessage.Builder var612 = BooleanMessage.newBuilder();
         BooleanMessage.Builder $this$decodeJsonPayload_u24lambda_u24206 = var612;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24206);
         BooleanMessage var193 = $this$decodeJsonPayload_u24lambda_u24206.build();
         Intrinsics.checkNotNullExpressionValue(var193, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var193;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.IN_SOFTWARE_INSTALLATION_STATE.getAddress())) {
         BooleanMessage.Builder var613 = BooleanMessage.newBuilder();
         BooleanMessage.Builder $this$decodeJsonPayload_u24lambda_u24207 = var613;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24207);
         BooleanMessage var194 = $this$decodeJsonPayload_u24lambda_u24207.build();
         Intrinsics.checkNotNullExpressionValue(var194, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var194;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.IS_SAMPLE_SOFTWARE.getAddress())) {
         BooleanMessage.Builder var614 = BooleanMessage.newBuilder();
         BooleanMessage.Builder $this$decodeJsonPayload_u24lambda_u24208 = var614;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24208);
         BooleanMessage var195 = $this$decodeJsonPayload_u24lambda_u24208.build();
         Intrinsics.checkNotNullExpressionValue(var195, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var195;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.LOW_POWER_PORT_ACTIVE.getAddress())) {
         BooleanMessage.Builder var615 = BooleanMessage.newBuilder();
         BooleanMessage.Builder $this$decodeJsonPayload_u24lambda_u24209 = var615;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24209);
         BooleanMessage var196 = $this$decodeJsonPayload_u24lambda_u24209.build();
         Intrinsics.checkNotNullExpressionValue(var196, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var196;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.MANUFACTURING_DATE.getAddress())) {
         DateDDMMYYYY.Builder var616 = DateDDMMYYYY.newBuilder();
         DateDDMMYYYY.Builder $this$decodeJsonPayload_u24lambda_u24210 = var616;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24210);
         DateDDMMYYYY var197 = $this$decodeJsonPayload_u24lambda_u24210.build();
         Intrinsics.checkNotNullExpressionValue(var197, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var197;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.MAXIMUM_ASSISTANCE_SPEED.getAddress())) {
         Uint16NormFactor100Message.Builder var617 = Uint16NormFactor100Message.newBuilder();
         Uint16NormFactor100Message.Builder $this$decodeJsonPayload_u24lambda_u24211 = var617;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24211);
         Uint16NormFactor100Message var198 = $this$decodeJsonPayload_u24lambda_u24211.build();
         Intrinsics.checkNotNullExpressionValue(var198, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var198;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.MAXIMUM_ASSISTANCE_SPEED_IBD.getAddress())) {
         Uint16NormFactor100Message.Builder var618 = Uint16NormFactor100Message.newBuilder();
         Uint16NormFactor100Message.Builder $this$decodeJsonPayload_u24lambda_u24212 = var618;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24212);
         Uint16NormFactor100Message var199 = $this$decodeJsonPayload_u24lambda_u24212.build();
         Intrinsics.checkNotNullExpressionValue(var199, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var199;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.MAXIMUM_AVAILABLE_MOTOR_POWER.getAddress())) {
         MaximumAvailableMotorPower.Builder var619 = MaximumAvailableMotorPower.newBuilder();
         MaximumAvailableMotorPower.Builder $this$decodeJsonPayload_u24lambda_u24213 = var619;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24213);
         MaximumAvailableMotorPower var200 = $this$decodeJsonPayload_u24lambda_u24213.build();
         Intrinsics.checkNotNullExpressionValue(var200, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var200;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.MAXIMUM_AVAILABLE_MOTOR_TORQUE.getAddress())) {
         MaximumAvailableMotorTorque.Builder var620 = MaximumAvailableMotorTorque.newBuilder();
         MaximumAvailableMotorTorque.Builder $this$decodeJsonPayload_u24lambda_u24214 = var620;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24214);
         MaximumAvailableMotorTorque var201 = $this$decodeJsonPayload_u24lambda_u24214.build();
         Intrinsics.checkNotNullExpressionValue(var201, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var201;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.MAXIMUM_GEAR_RATIO.getAddress())) {
         Uint16NormFactor100Message.Builder var621 = Uint16NormFactor100Message.newBuilder();
         Uint16NormFactor100Message.Builder $this$decodeJsonPayload_u24lambda_u24215 = var621;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24215);
         Uint16NormFactor100Message var202 = $this$decodeJsonPayload_u24lambda_u24215.build();
         Intrinsics.checkNotNullExpressionValue(var202, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var202;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.MOTOR_CUT_OFF_DISTANCE.getAddress())) {
         Uint16Message.Builder var622 = Uint16Message.newBuilder();
         Uint16Message.Builder $this$decodeJsonPayload_u24lambda_u24216 = var622;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24216);
         Uint16Message var203 = $this$decodeJsonPayload_u24lambda_u24216.build();
         Intrinsics.checkNotNullExpressionValue(var203, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var203;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.MOTOR_POWER_CONFIGURATION.getAddress())) {
         MotorPowerConfiguration.Builder var623 = MotorPowerConfiguration.newBuilder();
         MotorPowerConfiguration.Builder $this$decodeJsonPayload_u24lambda_u24217 = var623;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24217);
         MotorPowerConfiguration var204 = $this$decodeJsonPayload_u24lambda_u24217.build();
         Intrinsics.checkNotNullExpressionValue(var204, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var204;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.MULTI_PURPOSE_PORT_STATUS.getAddress())) {
         MultiPurposePortConfigurationEnumMessage.Builder var624 = MultiPurposePortConfigurationEnumMessage.newBuilder();
         MultiPurposePortConfigurationEnumMessage.Builder $this$decodeJsonPayload_u24lambda_u24218 = var624;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24218);
         MultiPurposePortConfigurationEnumMessage var205 = $this$decodeJsonPayload_u24lambda_u24218.build();
         Intrinsics.checkNotNullExpressionValue(var205, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var205;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.ODOMETER.getAddress())) {
         Uint32Message.Builder var625 = Uint32Message.newBuilder();
         Uint32Message.Builder $this$decodeJsonPayload_u24lambda_u24219 = var625;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24219);
         Uint32Message var206 = $this$decodeJsonPayload_u24lambda_u24219.build();
         Intrinsics.checkNotNullExpressionValue(var206, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var206;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.OEM_BIKE_ID.getAddress())) {
         String30Message.Builder var626 = String30Message.newBuilder();
         String30Message.Builder $this$decodeJsonPayload_u24lambda_u24220 = var626;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24220);
         String30Message var207 = $this$decodeJsonPayload_u24lambda_u24220.build();
         Intrinsics.checkNotNullExpressionValue(var207, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var207;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.OEM_BIKE_MODEL_ID.getAddress())) {
         String200Message.Builder var627 = String200Message.newBuilder();
         String200Message.Builder $this$decodeJsonPayload_u24lambda_u24221 = var627;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24221);
         String200Message var208 = $this$decodeJsonPayload_u24lambda_u24221.build();
         Intrinsics.checkNotNullExpressionValue(var208, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var208;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.OEM_BRAND_IDENTIFIER.getAddress())) {
         String30Message.Builder var628 = String30Message.newBuilder();
         String30Message.Builder $this$decodeJsonPayload_u24lambda_u24222 = var628;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24222);
         String30Message var209 = $this$decodeJsonPayload_u24lambda_u24222.build();
         Intrinsics.checkNotNullExpressionValue(var209, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var209;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.OEM_BRAND_NAME.getAddress())) {
         String30Message.Builder var629 = String30Message.newBuilder();
         String30Message.Builder $this$decodeJsonPayload_u24lambda_u24223 = var629;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24223);
         String30Message var210 = $this$decodeJsonPayload_u24lambda_u24223.build();
         Intrinsics.checkNotNullExpressionValue(var210, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var210;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.OEM_FREE_TEXT_FIELD.getAddress())) {
         String30Message.Builder var630 = String30Message.newBuilder();
         String30Message.Builder $this$decodeJsonPayload_u24lambda_u24224 = var630;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24224);
         String30Message var211 = $this$decodeJsonPayload_u24lambda_u24224.build();
         Intrinsics.checkNotNullExpressionValue(var211, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var211;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.OEM_MANUFACTURING_DATE.getAddress())) {
         DateDDMMYYYY.Builder var631 = DateDDMMYYYY.newBuilder();
         DateDDMMYYYY.Builder $this$decodeJsonPayload_u24lambda_u24225 = var631;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24225);
         DateDDMMYYYY var212 = $this$decodeJsonPayload_u24lambda_u24225.build();
         Intrinsics.checkNotNullExpressionValue(var212, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var212;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.OEM_MANUFACTURING_LINE.getAddress())) {
         String30Message.Builder var632 = String30Message.newBuilder();
         String30Message.Builder $this$decodeJsonPayload_u24lambda_u24226 = var632;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24226);
         String30Message var213 = $this$decodeJsonPayload_u24lambda_u24226.build();
         Intrinsics.checkNotNullExpressionValue(var213, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var213;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.OEM_MANUFACTURING_LOCATION.getAddress())) {
         String30Message.Builder var633 = String30Message.newBuilder();
         String30Message.Builder $this$decodeJsonPayload_u24lambda_u24227 = var633;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24227);
         String30Message var214 = $this$decodeJsonPayload_u24lambda_u24227.build();
         Intrinsics.checkNotNullExpressionValue(var214, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var214;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.OEM_MULTI_PURPOSE_PORT_CONFIGURATION.getAddress())) {
         OemMultiPurposePortConfiguration.Builder var634 = OemMultiPurposePortConfiguration.newBuilder();
         OemMultiPurposePortConfiguration.Builder $this$decodeJsonPayload_u24lambda_u24228 = var634;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24228);
         OemMultiPurposePortConfiguration var215 = $this$decodeJsonPayload_u24lambda_u24228.build();
         Intrinsics.checkNotNullExpressionValue(var215, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var215;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.OEM_PORT_CONFIGURATION.getAddress())) {
         OemPortConfiguration.Builder var635 = OemPortConfiguration.newBuilder();
         OemPortConfiguration.Builder $this$decodeJsonPayload_u24lambda_u24229 = var635;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24229);
         OemPortConfiguration var216 = $this$decodeJsonPayload_u24lambda_u24229.build();
         Intrinsics.checkNotNullExpressionValue(var216, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var216;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.OEM_SPEED_SOURCE_CONFIGURATION.getAddress())) {
         OemSpeedSourceConfiguration.Builder var636 = OemSpeedSourceConfiguration.newBuilder();
         OemSpeedSourceConfiguration.Builder $this$decodeJsonPayload_u24lambda_u24230 = var636;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24230);
         OemSpeedSourceConfiguration var217 = $this$decodeJsonPayload_u24lambda_u24230.build();
         Intrinsics.checkNotNullExpressionValue(var217, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var217;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.PART_NUMBER.getAddress())) {
         PartNumber.Builder var637 = PartNumber.newBuilder();
         PartNumber.Builder $this$decodeJsonPayload_u24lambda_u24231 = var637;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24231);
         PartNumber var218 = $this$decodeJsonPayload_u24lambda_u24231.build();
         Intrinsics.checkNotNullExpressionValue(var218, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var218;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.POWER_ON_TIME.getAddress())) {
         Uint16Message.Builder var638 = Uint16Message.newBuilder();
         Uint16Message.Builder $this$decodeJsonPayload_u24lambda_u24232 = var638;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24232);
         Uint16Message var219 = $this$decodeJsonPayload_u24lambda_u24232.build();
         Intrinsics.checkNotNullExpressionValue(var219, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var219;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.POWER_ON_TIME_WITH_MOTOR_SUPPORT.getAddress())) {
         Uint16Message.Builder var639 = Uint16Message.newBuilder();
         Uint16Message.Builder $this$decodeJsonPayload_u24lambda_u24233 = var639;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24233);
         Uint16Message var220 = $this$decodeJsonPayload_u24lambda_u24233.build();
         Intrinsics.checkNotNullExpressionValue(var220, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var220;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.PRODUCTION_PLANT_CODE.getAddress())) {
         ProductionPlantCode.Builder var640 = ProductionPlantCode.newBuilder();
         ProductionPlantCode.Builder $this$decodeJsonPayload_u24lambda_u24234 = var640;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24234);
         ProductionPlantCode var221 = $this$decodeJsonPayload_u24lambda_u24234.build();
         Intrinsics.checkNotNullExpressionValue(var221, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var221;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.PRODUCT_APPLICATION_AVAILABLE.getAddress())) {
         IdentifierAvailableApplication.Builder var641 = IdentifierAvailableApplication.newBuilder();
         IdentifierAvailableApplication.Builder $this$decodeJsonPayload_u24lambda_u24235 = var641;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24235);
         IdentifierAvailableApplication var222 = $this$decodeJsonPayload_u24lambda_u24235.build();
         Intrinsics.checkNotNullExpressionValue(var222, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var222;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.PRODUCT_APPLICATION_REQUIRED.getAddress())) {
         ApplicationIdentifier.Builder var642 = ApplicationIdentifier.newBuilder();
         ApplicationIdentifier.Builder $this$decodeJsonPayload_u24lambda_u24236 = var642;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24236);
         ApplicationIdentifier var223 = $this$decodeJsonPayload_u24lambda_u24236.build();
         Intrinsics.checkNotNullExpressionValue(var223, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var223;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.PRODUCT_CODE.getAddress())) {
         ProductCode.Builder var643 = ProductCode.newBuilder();
         ProductCode.Builder $this$decodeJsonPayload_u24lambda_u24237 = var643;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24237);
         ProductCode var224 = $this$decodeJsonPayload_u24lambda_u24237.build();
         Intrinsics.checkNotNullExpressionValue(var224, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var224;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.PRODUCT_LINE.getAddress())) {
         String40Message.Builder var644 = String40Message.newBuilder();
         String40Message.Builder $this$decodeJsonPayload_u24lambda_u24238 = var644;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24238);
         String40Message var225 = $this$decodeJsonPayload_u24lambda_u24238.build();
         Intrinsics.checkNotNullExpressionValue(var225, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var225;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.PRODUCT_NAME.getAddress())) {
         ProductName.Builder var645 = ProductName.newBuilder();
         ProductName.Builder $this$decodeJsonPayload_u24lambda_u24239 = var645;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24239);
         ProductName var226 = $this$decodeJsonPayload_u24lambda_u24239.build();
         Intrinsics.checkNotNullExpressionValue(var226, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var226;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.RANGE_EXTENDER_READY.getAddress())) {
         BooleanMessage.Builder var646 = BooleanMessage.newBuilder();
         BooleanMessage.Builder $this$decodeJsonPayload_u24lambda_u24240 = var646;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24240);
         BooleanMessage var227 = $this$decodeJsonPayload_u24lambda_u24240.build();
         Intrinsics.checkNotNullExpressionValue(var227, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var227;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.READ_UDAM_DEFAULT_VALUES.getAddress())) {
         if (isResponse) {
            UdamParams.Builder var647 = UdamParams.newBuilder();
            UdamParams.Builder $this$decodeJsonPayload_u24lambda_u24241 = var647;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24241);
            var10000 = $this$decodeJsonPayload_u24lambda_u24241.build();
         } else {
            ConfigId.Builder var648 = ConfigId.newBuilder();
            ConfigId.Builder $this$decodeJsonPayload_u24lambda_u24242 = var648;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24242);
            var10000 = $this$decodeJsonPayload_u24lambda_u24242.build();
         }

         GeneratedMessageV3 var228 = (GeneratedMessageV3) var10000;
         Intrinsics.checkNotNullExpressionValue(var228, "if (isResponse) {\n      \u2026his); build() }\n        }");
         var10000 = var228;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.READ_UDAM_LIMITS.getAddress())) {
         if (isResponse) {
            UdamLimits.Builder var649 = UdamLimits.newBuilder();
            UdamLimits.Builder $this$decodeJsonPayload_u24lambda_u24243 = var649;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24243);
            var10000 = $this$decodeJsonPayload_u24lambda_u24243.build();
         } else {
            ConfigId.Builder var650 = ConfigId.newBuilder();
            ConfigId.Builder $this$decodeJsonPayload_u24lambda_u24244 = var650;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24244);
            var10000 = $this$decodeJsonPayload_u24lambda_u24244.build();
         }

         GeneratedMessageV3 var229 = (GeneratedMessageV3) var10000;
         Intrinsics.checkNotNullExpressionValue(var229, "if (isResponse) {\n      \u2026his); build() }\n        }");
         var10000 = var229;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.READ_UDAM_VALUES.getAddress())) {
         if (isResponse) {
            UdamParams.Builder var651 = UdamParams.newBuilder();
            UdamParams.Builder $this$decodeJsonPayload_u24lambda_u24245 = var651;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24245);
            var10000 = $this$decodeJsonPayload_u24lambda_u24245.build();
         } else {
            ConfigId.Builder var652 = ConfigId.newBuilder();
            ConfigId.Builder $this$decodeJsonPayload_u24lambda_u24246 = var652;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24246);
            var10000 = $this$decodeJsonPayload_u24lambda_u24246.build();
         }

         GeneratedMessageV3 var230 = (GeneratedMessageV3) var10000;
         Intrinsics.checkNotNullExpressionValue(var230, "if (isResponse) {\n      \u2026his); build() }\n        }");
         var10000 = var230;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.REAR_WHEEL_CIRCUMFERENCE_OEM.getAddress())) {
         SafeUint16NormFactor10.Builder var653 = SafeUint16NormFactor10.newBuilder();
         SafeUint16NormFactor10.Builder $this$decodeJsonPayload_u24lambda_u24247 = var653;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24247);
         SafeUint16NormFactor10 var231 = $this$decodeJsonPayload_u24lambda_u24247.build();
         Intrinsics.checkNotNullExpressionValue(var231, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var231;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.REAR_WHEEL_CIRCUMFERENCE_USER.getAddress())) {
         Uint16NormFactor10Message.Builder var654 = Uint16NormFactor10Message.newBuilder();
         Uint16NormFactor10Message.Builder $this$decodeJsonPayload_u24lambda_u24248 = var654;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24248);
         Uint16NormFactor10Message var232 = $this$decodeJsonPayload_u24lambda_u24248.build();
         Intrinsics.checkNotNullExpressionValue(var232, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var232;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.REAR_WHEEL_CIRCUMFERENCE_USER_LIMITS.getAddress())) {
         RearWheelCircumferenceUserLimits.Builder var655 = RearWheelCircumferenceUserLimits.newBuilder();
         RearWheelCircumferenceUserLimits.Builder $this$decodeJsonPayload_u24lambda_u24249 = var655;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24249);
         RearWheelCircumferenceUserLimits var233 = $this$decodeJsonPayload_u24lambda_u24249.build();
         Intrinsics.checkNotNullExpressionValue(var233, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var233;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.REGIO_SPEED_APPLICATION_AVAILABLE.getAddress())) {
         IdentifierAvailableApplication.Builder var656 = IdentifierAvailableApplication.newBuilder();
         IdentifierAvailableApplication.Builder $this$decodeJsonPayload_u24lambda_u24250 = var656;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24250);
         IdentifierAvailableApplication var234 = $this$decodeJsonPayload_u24lambda_u24250.build();
         Intrinsics.checkNotNullExpressionValue(var234, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var234;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.REGIO_SPEED_APPLICATION_REQUIRED.getAddress())) {
         ApplicationIdentifier.Builder var657 = ApplicationIdentifier.newBuilder();
         ApplicationIdentifier.Builder $this$decodeJsonPayload_u24lambda_u24251 = var657;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24251);
         ApplicationIdentifier var235 = $this$decodeJsonPayload_u24lambda_u24251.build();
         Intrinsics.checkNotNullExpressionValue(var235, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var235;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.REQUIRED_ASSIST_MODES_LOWER.getAddress())) {
         ArrayOf8AssistModeIdentifier.Builder var658 = ArrayOf8AssistModeIdentifier.newBuilder();
         ArrayOf8AssistModeIdentifier.Builder $this$decodeJsonPayload_u24lambda_u24252 = var658;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24252);
         ArrayOf8AssistModeIdentifier var236 = $this$decodeJsonPayload_u24lambda_u24252.build();
         Intrinsics.checkNotNullExpressionValue(var236, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var236;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.REQUIRED_ASSIST_MODES_UPPER.getAddress())) {
         ArrayOf8AssistModeIdentifier.Builder var659 = ArrayOf8AssistModeIdentifier.newBuilder();
         ArrayOf8AssistModeIdentifier.Builder $this$decodeJsonPayload_u24lambda_u24253 = var659;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24253);
         ArrayOf8AssistModeIdentifier var237 = $this$decodeJsonPayload_u24lambda_u24253.build();
         Intrinsics.checkNotNullExpressionValue(var237, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var237;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.RESET_ALL_UDAM_VALUES.getAddress())) {
         Empty var238 = isResponse ? Empty.newBuilder().build() : Empty.newBuilder().build();
         Intrinsics.checkNotNullExpressionValue(var238, "if (isResponse) {\n      \u2026ilder().build()\n        }");
         var10000 = var238;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.RESET_RANGE_CALCULATION.getAddress())) {
         if (isResponse) {
            BooleanMessage.Builder var660 = BooleanMessage.newBuilder();
            BooleanMessage.Builder $this$decodeJsonPayload_u24lambda_u24254 = var660;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24254);
            var10000 = $this$decodeJsonPayload_u24lambda_u24254.build();
         } else {
            var10000 = Empty.newBuilder().build();
         }

         GeneratedMessageV3 var239 = (GeneratedMessageV3) var10000;
         Intrinsics.checkNotNullExpressionValue(var239, "if (isResponse) {\n      \u2026ilder().build()\n        }");
         var10000 = var239;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.RESET_RIDE_STATISTICS.getAddress())) {
         if (isResponse) {
            BooleanMessage.Builder var661 = BooleanMessage.newBuilder();
            BooleanMessage.Builder $this$decodeJsonPayload_u24lambda_u24255 = var661;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24255);
            var10000 = $this$decodeJsonPayload_u24lambda_u24255.build();
         } else {
            var10000 = Empty.newBuilder().build();
         }

         GeneratedMessageV3 var240 = (GeneratedMessageV3) var10000;
         Intrinsics.checkNotNullExpressionValue(var240, "if (isResponse) {\n      \u2026ilder().build()\n        }");
         var10000 = var240;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.RESET_UDAM_VALUES.getAddress())) {
         if (isResponse) {
            BooleanMessage.Builder var662 = BooleanMessage.newBuilder();
            BooleanMessage.Builder $this$decodeJsonPayload_u24lambda_u24256 = var662;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24256);
            var10000 = $this$decodeJsonPayload_u24lambda_u24256.build();
         } else {
            ConfigId.Builder var663 = ConfigId.newBuilder();
            ConfigId.Builder $this$decodeJsonPayload_u24lambda_u24257 = var663;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24257);
            var10000 = $this$decodeJsonPayload_u24lambda_u24257.build();
         }

         GeneratedMessageV3 var241 = (GeneratedMessageV3) var10000;
         Intrinsics.checkNotNullExpressionValue(var241, "if (isResponse) {\n      \u2026his); build() }\n        }");
         var10000 = var241;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.RIDE_STATISTICS.getAddress())) {
         RideStatistics.Builder var664 = RideStatistics.newBuilder();
         RideStatistics.Builder $this$decodeJsonPayload_u24lambda_u24258 = var664;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24258);
         RideStatistics var242 = $this$decodeJsonPayload_u24lambda_u24258.build();
         Intrinsics.checkNotNullExpressionValue(var242, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var242;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.ROAD_SLOPE.getAddress())) {
         Int8Message.Builder var665 = Int8Message.newBuilder();
         Int8Message.Builder $this$decodeJsonPayload_u24lambda_u24259 = var665;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24259);
         Int8Message var243 = $this$decodeJsonPayload_u24lambda_u24259.build();
         Intrinsics.checkNotNullExpressionValue(var243, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var243;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.SERIAL_NUMBER.getAddress())) {
         SerialNumber.Builder var666 = SerialNumber.newBuilder();
         SerialNumber.Builder $this$decodeJsonPayload_u24lambda_u24260 = var666;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24260);
         SerialNumber var244 = $this$decodeJsonPayload_u24lambda_u24260.build();
         Intrinsics.checkNotNullExpressionValue(var244, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var244;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.SET_UDAM_VALUES_PARAMETERS.getAddress())) {
         if (isResponse) {
            BooleanMessage.Builder var667 = BooleanMessage.newBuilder();
            BooleanMessage.Builder $this$decodeJsonPayload_u24lambda_u24261 = var667;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24261);
            var10000 = $this$decodeJsonPayload_u24lambda_u24261.build();
         } else {
            SetUdamValuesParameters.Builder var668 = SetUdamValuesParameters.newBuilder();
            SetUdamValuesParameters.Builder $this$decodeJsonPayload_u24lambda_u24262 = var668;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24262);
            var10000 = $this$decodeJsonPayload_u24lambda_u24262.build();
         }

         GeneratedMessageV3 var245 = (GeneratedMessageV3) var10000;
         Intrinsics.checkNotNullExpressionValue(var245, "if (isResponse) {\n      \u2026his); build() }\n        }");
         var10000 = var245;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.SOFTWARE_VERSION.getAddress())) {
         SoftwareVersion.Builder var669 = SoftwareVersion.newBuilder();
         SoftwareVersion.Builder $this$decodeJsonPayload_u24lambda_u24263 = var669;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24263);
         SoftwareVersion var246 = $this$decodeJsonPayload_u24lambda_u24263.build();
         Intrinsics.checkNotNullExpressionValue(var246, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var246;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.SPEED_BIKE_SIGNAL_LAMP_REQUIRED.getAddress())) {
         BooleanMessage.Builder var670 = BooleanMessage.newBuilder();
         BooleanMessage.Builder $this$decodeJsonPayload_u24lambda_u24264 = var670;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24264);
         BooleanMessage var247 = $this$decodeJsonPayload_u24lambda_u24264.build();
         Intrinsics.checkNotNullExpressionValue(var247, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var247;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.SPEED_DISPLAY_TOLERANCE.getAddress())) {
         Uint8Message.Builder var671 = Uint8Message.newBuilder();
         Uint8Message.Builder $this$decodeJsonPayload_u24lambda_u24265 = var671;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24265);
         Uint8Message var248 = $this$decodeJsonPayload_u24lambda_u24265.build();
         Intrinsics.checkNotNullExpressionValue(var248, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var248;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.SPEED_MANIPULATION_STATUS.getAddress())) {
         SpeedManipulationStatus.Builder var672 = SpeedManipulationStatus.newBuilder();
         SpeedManipulationStatus.Builder $this$decodeJsonPayload_u24lambda_u24266 = var672;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24266);
         SpeedManipulationStatus var249 = $this$decodeJsonPayload_u24lambda_u24266.build();
         Intrinsics.checkNotNullExpressionValue(var249, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var249;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.SPEED_SOURCE.getAddress())) {
         SpeedSourceConfigurationEnumMessage.Builder var673 = SpeedSourceConfigurationEnumMessage.newBuilder();
         SpeedSourceConfigurationEnumMessage.Builder $this$decodeJsonPayload_u24lambda_u24267 = var673;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24267);
         SpeedSourceConfigurationEnumMessage var250 = $this$decodeJsonPayload_u24lambda_u24267.build();
         Intrinsics.checkNotNullExpressionValue(var250, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var250;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.START_ASSIST_MODE_CONFIGURATION.getAddress())) {
         StartAssistModePositionEnumMessage.Builder var674 = StartAssistModePositionEnumMessage.newBuilder();
         StartAssistModePositionEnumMessage.Builder $this$decodeJsonPayload_u24lambda_u24268 = var674;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24268);
         StartAssistModePositionEnumMessage var251 = $this$decodeJsonPayload_u24lambda_u24268.build();
         Intrinsics.checkNotNullExpressionValue(var251, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var251;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.START_ASSIST_MODE_CONFIGURATION_OEM.getAddress())) {
         StartAssistModeConfigurationOem.Builder var675 = StartAssistModeConfigurationOem.newBuilder();
         StartAssistModeConfigurationOem.Builder $this$decodeJsonPayload_u24lambda_u24269 = var675;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24269);
         StartAssistModeConfigurationOem var252 = $this$decodeJsonPayload_u24lambda_u24269.build();
         Intrinsics.checkNotNullExpressionValue(var252, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var252;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.TUNING_DETECTION.getAddress())) {
         TuningDetectionInformation.Builder var676 = TuningDetectionInformation.newBuilder();
         TuningDetectionInformation.Builder $this$decodeJsonPayload_u24lambda_u24270 = var676;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24270);
         TuningDetectionInformation var253 = $this$decodeJsonPayload_u24lambda_u24270.build();
         Intrinsics.checkNotNullExpressionValue(var253, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var253;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.UDAM_MODIFICATION_POSSIBLE.getAddress())) {
         BooleanMessage.Builder var677 = BooleanMessage.newBuilder();
         BooleanMessage.Builder $this$decodeJsonPayload_u24lambda_u24271 = var677;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24271);
         BooleanMessage var254 = $this$decodeJsonPayload_u24lambda_u24271.build();
         Intrinsics.checkNotNullExpressionValue(var254, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var254;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.WALK_ASSIST_CONFIGURATION.getAddress())) {
         WalkAssistConfiguration.Builder var678 = WalkAssistConfiguration.newBuilder();
         WalkAssistConfiguration.Builder $this$decodeJsonPayload_u24lambda_u24272 = var678;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24272);
         WalkAssistConfiguration var255 = $this$decodeJsonPayload_u24lambda_u24272.build();
         Intrinsics.checkNotNullExpressionValue(var255, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var255;
      } else if (Intrinsics.areEqual(var4, DriveUnitAddresses.WALK_ASSIST_CONFIGURATION_OEM.getAddress())) {
         WalkAssistConfigurationOem.Builder var679 = WalkAssistConfigurationOem.newBuilder();
         WalkAssistConfigurationOem.Builder $this$decodeJsonPayload_u24lambda_u24273 = var679;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24273);
         WalkAssistConfigurationOem var256 = $this$decodeJsonPayload_u24lambda_u24273.build();
         Intrinsics.checkNotNullExpressionValue(var256, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var256;
      } else if (Intrinsics.areEqual(var4, HeadUnitAddresses.BOOTLOADER_SOFTWARE_VERSION.getAddress())) {
         SoftwareVersion.Builder var680 = SoftwareVersion.newBuilder();
         SoftwareVersion.Builder $this$decodeJsonPayload_u24lambda_u24274 = var680;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24274);
         SoftwareVersion var257 = $this$decodeJsonPayload_u24lambda_u24274.build();
         Intrinsics.checkNotNullExpressionValue(var257, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var257;
      } else if (Intrinsics.areEqual(var4, HeadUnitAddresses.COMPONENT_LOCKED.getAddress())) {
         BooleanMessage.Builder var681 = BooleanMessage.newBuilder();
         BooleanMessage.Builder $this$decodeJsonPayload_u24lambda_u24275 = var681;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24275);
         BooleanMessage var258 = $this$decodeJsonPayload_u24lambda_u24275.build();
         Intrinsics.checkNotNullExpressionValue(var258, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var258;
      } else if (Intrinsics.areEqual(var4, HeadUnitAddresses.COMPONENT_LOCK_CONFIGURATION.getAddress())) {
         ComponentLockConfiguration.Builder var682 = ComponentLockConfiguration.newBuilder();
         ComponentLockConfiguration.Builder $this$decodeJsonPayload_u24lambda_u24276 = var682;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24276);
         ComponentLockConfiguration var259 = $this$decodeJsonPayload_u24lambda_u24276.build();
         Intrinsics.checkNotNullExpressionValue(var259, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var259;
      } else if (Intrinsics.areEqual(var4, HeadUnitAddresses.DISPLAY_BRIGHTNESS_CONFIGURATION.getAddress())) {
         BrightnessConfiguration.Builder var683 = BrightnessConfiguration.newBuilder();
         BrightnessConfiguration.Builder $this$decodeJsonPayload_u24lambda_u24277 = var683;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24277);
         BrightnessConfiguration var260 = $this$decodeJsonPayload_u24lambda_u24277.build();
         Intrinsics.checkNotNullExpressionValue(var260, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var260;
      } else if (Intrinsics.areEqual(var4, HeadUnitAddresses.EXECUTE_INFORMATION_MANAGER_COMMAND_BOSCH.getAddress())) {
         if (isResponse) {
            ExecuteInformationManagerCommandReturn.Builder var684 = ExecuteInformationManagerCommandReturn.newBuilder();
            ExecuteInformationManagerCommandReturn.Builder $this$decodeJsonPayload_u24lambda_u24278 = var684;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24278);
            var10000 = $this$decodeJsonPayload_u24lambda_u24278.build();
         } else {
            ExecuteInformationManagerCommandParameters.Builder var685 = ExecuteInformationManagerCommandParameters.newBuilder();
            ExecuteInformationManagerCommandParameters.Builder $this$decodeJsonPayload_u24lambda_u24279 = var685;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24279);
            var10000 = $this$decodeJsonPayload_u24lambda_u24279.build();
         }

         GeneratedMessageV3 var261 = (GeneratedMessageV3) var10000;
         Intrinsics.checkNotNullExpressionValue(var261, "if (isResponse) {\n      \u2026his); build() }\n        }");
         var10000 = var261;
      } else if (Intrinsics.areEqual(var4, HeadUnitAddresses.EXECUTE_INFORMATION_MANAGER_COMMAND_IBD.getAddress())) {
         if (isResponse) {
            ExecuteInformationManagerCommandReturn.Builder var686 = ExecuteInformationManagerCommandReturn.newBuilder();
            ExecuteInformationManagerCommandReturn.Builder $this$decodeJsonPayload_u24lambda_u24280 = var686;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24280);
            var10000 = $this$decodeJsonPayload_u24lambda_u24280.build();
         } else {
            ExecuteInformationManagerCommandParameters.Builder var687 = ExecuteInformationManagerCommandParameters.newBuilder();
            ExecuteInformationManagerCommandParameters.Builder $this$decodeJsonPayload_u24lambda_u24281 = var687;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24281);
            var10000 = $this$decodeJsonPayload_u24lambda_u24281.build();
         }

         GeneratedMessageV3 var262 = (GeneratedMessageV3) var10000;
         Intrinsics.checkNotNullExpressionValue(var262, "if (isResponse) {\n      \u2026his); build() }\n        }");
         var10000 = var262;
      } else if (Intrinsics.areEqual(var4, HeadUnitAddresses.EXECUTE_INFORMATION_MANAGER_COMMAND_OEM.getAddress())) {
         if (isResponse) {
            ExecuteInformationManagerCommandReturn.Builder var688 = ExecuteInformationManagerCommandReturn.newBuilder();
            ExecuteInformationManagerCommandReturn.Builder $this$decodeJsonPayload_u24lambda_u24282 = var688;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24282);
            var10000 = $this$decodeJsonPayload_u24lambda_u24282.build();
         } else {
            ExecuteInformationManagerCommandParameters.Builder var689 = ExecuteInformationManagerCommandParameters.newBuilder();
            ExecuteInformationManagerCommandParameters.Builder $this$decodeJsonPayload_u24lambda_u24283 = var689;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24283);
            var10000 = $this$decodeJsonPayload_u24lambda_u24283.build();
         }

         GeneratedMessageV3 var263 = (GeneratedMessageV3) var10000;
         Intrinsics.checkNotNullExpressionValue(var263, "if (isResponse) {\n      \u2026his); build() }\n        }");
         var10000 = var263;
      } else if (Intrinsics.areEqual(var4, HeadUnitAddresses.EXECUTE_INFORMATION_MANAGER_COMMAND_SP.getAddress())) {
         if (isResponse) {
            ExecuteInformationManagerCommandReturn.Builder var690 = ExecuteInformationManagerCommandReturn.newBuilder();
            ExecuteInformationManagerCommandReturn.Builder $this$decodeJsonPayload_u24lambda_u24284 = var690;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24284);
            var10000 = $this$decodeJsonPayload_u24lambda_u24284.build();
         } else {
            ExecuteInformationManagerCommandParameters.Builder var691 = ExecuteInformationManagerCommandParameters.newBuilder();
            ExecuteInformationManagerCommandParameters.Builder $this$decodeJsonPayload_u24lambda_u24285 = var691;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24285);
            var10000 = $this$decodeJsonPayload_u24lambda_u24285.build();
         }

         GeneratedMessageV3 var264 = (GeneratedMessageV3) var10000;
         Intrinsics.checkNotNullExpressionValue(var264, "if (isResponse) {\n      \u2026his); build() }\n        }");
         var10000 = var264;
      } else if (Intrinsics.areEqual(var4, HeadUnitAddresses.HARDWARE_SOFTWARE_VERSION.getAddress())) {
         ShortVersion.Builder var692 = ShortVersion.newBuilder();
         ShortVersion.Builder $this$decodeJsonPayload_u24lambda_u24286 = var692;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24286);
         ShortVersion var265 = $this$decodeJsonPayload_u24lambda_u24286.build();
         Intrinsics.checkNotNullExpressionValue(var265, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var265;
      } else if (Intrinsics.areEqual(var4, HeadUnitAddresses.HARDWARE_VERSION.getAddress())) {
         ShortVersion.Builder var693 = ShortVersion.newBuilder();
         ShortVersion.Builder $this$decodeJsonPayload_u24lambda_u24287 = var693;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24287);
         ShortVersion var266 = $this$decodeJsonPayload_u24lambda_u24287.build();
         Intrinsics.checkNotNullExpressionValue(var266, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var266;
      } else if (Intrinsics.areEqual(var4, HeadUnitAddresses.HEAD_UNIT_FEATURE_PROPERTIES_RELEASE1.getAddress())) {
         HeadUnitFeaturePropertiesRelease1.Builder var694 = HeadUnitFeaturePropertiesRelease1.newBuilder();
         HeadUnitFeaturePropertiesRelease1.Builder $this$decodeJsonPayload_u24lambda_u24288 = var694;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24288);
         HeadUnitFeaturePropertiesRelease1 var267 = $this$decodeJsonPayload_u24lambda_u24288.build();
         Intrinsics.checkNotNullExpressionValue(var267, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var267;
      } else if (Intrinsics.areEqual(var4, HeadUnitAddresses.HEAD_UNIT_FEATURE_PROPERTIES_RELEASE2.getAddress())) {
         HeadUnitFeaturePropertiesRelease2.Builder var695 = HeadUnitFeaturePropertiesRelease2.newBuilder();
         HeadUnitFeaturePropertiesRelease2.Builder $this$decodeJsonPayload_u24lambda_u24289 = var695;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24289);
         HeadUnitFeaturePropertiesRelease2 var268 = $this$decodeJsonPayload_u24lambda_u24289.build();
         Intrinsics.checkNotNullExpressionValue(var268, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var268;
      } else if (Intrinsics.areEqual(var4, HeadUnitAddresses.HEAD_UNIT_FEATURE_PROPERTIES_RELEASE3.getAddress())) {
         HeadUnitFeaturePropertiesRelease3.Builder var696 = HeadUnitFeaturePropertiesRelease3.newBuilder();
         HeadUnitFeaturePropertiesRelease3.Builder $this$decodeJsonPayload_u24lambda_u24290 = var696;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24290);
         HeadUnitFeaturePropertiesRelease3 var269 = $this$decodeJsonPayload_u24lambda_u24290.build();
         Intrinsics.checkNotNullExpressionValue(var269, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var269;
      } else if (Intrinsics.areEqual(var4, HeadUnitAddresses.IN_SOFTWARE_INSTALLATION_STATE.getAddress())) {
         BooleanMessage.Builder var697 = BooleanMessage.newBuilder();
         BooleanMessage.Builder $this$decodeJsonPayload_u24lambda_u24291 = var697;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24291);
         BooleanMessage var270 = $this$decodeJsonPayload_u24lambda_u24291.build();
         Intrinsics.checkNotNullExpressionValue(var270, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var270;
      } else if (Intrinsics.areEqual(var4, HeadUnitAddresses.IS_SAMPLE_SOFTWARE.getAddress())) {
         BooleanMessage.Builder var698 = BooleanMessage.newBuilder();
         BooleanMessage.Builder $this$decodeJsonPayload_u24lambda_u24292 = var698;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24292);
         BooleanMessage var271 = $this$decodeJsonPayload_u24lambda_u24292.build();
         Intrinsics.checkNotNullExpressionValue(var271, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var271;
      } else if (Intrinsics.areEqual(var4, HeadUnitAddresses.MANUFACTURING_DATE.getAddress())) {
         DateDDMMYYYY.Builder var699 = DateDDMMYYYY.newBuilder();
         DateDDMMYYYY.Builder $this$decodeJsonPayload_u24lambda_u24293 = var699;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24293);
         DateDDMMYYYY var272 = $this$decodeJsonPayload_u24lambda_u24293.build();
         Intrinsics.checkNotNullExpressionValue(var272, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var272;
      } else if (Intrinsics.areEqual(var4, HeadUnitAddresses.PART_NUMBER.getAddress())) {
         PartNumber.Builder var700 = PartNumber.newBuilder();
         PartNumber.Builder $this$decodeJsonPayload_u24lambda_u24294 = var700;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24294);
         PartNumber var273 = $this$decodeJsonPayload_u24lambda_u24294.build();
         Intrinsics.checkNotNullExpressionValue(var273, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var273;
      } else if (Intrinsics.areEqual(var4, HeadUnitAddresses.PRODUCT_CODE.getAddress())) {
         ProductCode.Builder var701 = ProductCode.newBuilder();
         ProductCode.Builder $this$decodeJsonPayload_u24lambda_u24295 = var701;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24295);
         ProductCode var274 = $this$decodeJsonPayload_u24lambda_u24295.build();
         Intrinsics.checkNotNullExpressionValue(var274, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var274;
      } else if (Intrinsics.areEqual(var4, HeadUnitAddresses.PRODUCT_NAME.getAddress())) {
         ProductName.Builder var702 = ProductName.newBuilder();
         ProductName.Builder $this$decodeJsonPayload_u24lambda_u24296 = var702;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24296);
         ProductName var275 = $this$decodeJsonPayload_u24lambda_u24296.build();
         Intrinsics.checkNotNullExpressionValue(var275, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var275;
      } else if (Intrinsics.areEqual(var4, HeadUnitAddresses.SERIAL_NUMBER.getAddress())) {
         SerialNumber.Builder var703 = SerialNumber.newBuilder();
         SerialNumber.Builder $this$decodeJsonPayload_u24lambda_u24297 = var703;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24297);
         SerialNumber var276 = $this$decodeJsonPayload_u24lambda_u24297.build();
         Intrinsics.checkNotNullExpressionValue(var276, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var276;
      } else if (Intrinsics.areEqual(var4, HeadUnitAddresses.SIGNAL_LAMP_HASH_WITH_ALIVE_COUNTER.getAddress())) {
         SignalLampHashWithAliveCounter.Builder var704 = SignalLampHashWithAliveCounter.newBuilder();
         SignalLampHashWithAliveCounter.Builder $this$decodeJsonPayload_u24lambda_u24298 = var704;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24298);
         SignalLampHashWithAliveCounter var277 = $this$decodeJsonPayload_u24lambda_u24298.build();
         Intrinsics.checkNotNullExpressionValue(var277, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var277;
      } else if (Intrinsics.areEqual(var4, HeadUnitAddresses.SOFTWARE_VERSION.getAddress())) {
         SoftwareVersion.Builder var705 = SoftwareVersion.newBuilder();
         SoftwareVersion.Builder $this$decodeJsonPayload_u24lambda_u24299 = var705;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24299);
         SoftwareVersion var278 = $this$decodeJsonPayload_u24lambda_u24299.build();
         Intrinsics.checkNotNullExpressionValue(var278, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var278;
      } else if (Intrinsics.areEqual(var4, HeadUnitAddresses.UI_PRIORITY.getAddress())) {
         Uint8Message.Builder var706 = Uint8Message.newBuilder();
         Uint8Message.Builder $this$decodeJsonPayload_u24lambda_u24300 = var706;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24300);
         Uint8Message var279 = $this$decodeJsonPayload_u24lambda_u24300.build();
         Intrinsics.checkNotNullExpressionValue(var279, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var279;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.AMBIENT_BRIGHTNESS.getAddress())) {
         Uint32NormFactor1000Message.Builder var707 = Uint32NormFactor1000Message.newBuilder();
         Uint32NormFactor1000Message.Builder $this$decodeJsonPayload_u24lambda_u24301 = var707;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24301);
         Uint32NormFactor1000Message var280 = $this$decodeJsonPayload_u24lambda_u24301.build();
         Intrinsics.checkNotNullExpressionValue(var280, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var280;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.ANTI_LOCK_BRAKE_SYSTEM_AVAILABLE.getAddress())) {
         BooleanMessage.Builder var708 = BooleanMessage.newBuilder();
         BooleanMessage.Builder $this$decodeJsonPayload_u24lambda_u24302 = var708;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24302);
         BooleanMessage var281 = $this$decodeJsonPayload_u24lambda_u24302.build();
         Intrinsics.checkNotNullExpressionValue(var281, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var281;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.ANTI_LOCK_BRAKE_SYSTEM_IN_BOOTLOADER_AVAILABLE.getAddress())) {
         BooleanMessage.Builder var709 = BooleanMessage.newBuilder();
         BooleanMessage.Builder $this$decodeJsonPayload_u24lambda_u24303 = var709;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24303);
         BooleanMessage var282 = $this$decodeJsonPayload_u24lambda_u24303.build();
         Intrinsics.checkNotNullExpressionValue(var282, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var282;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.ANTI_LOCK_BRAKE_SYSTEM_UDS_IDENTIFICATION_DATA.getAddress())) {
         UdsIdentificationData.Builder var710 = UdsIdentificationData.newBuilder();
         UdsIdentificationData.Builder $this$decodeJsonPayload_u24lambda_u24304 = var710;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24304);
         UdsIdentificationData var283 = $this$decodeJsonPayload_u24lambda_u24304.build();
         Intrinsics.checkNotNullExpressionValue(var283, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var283;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.AVAILABLE_CONFIGURATION_BACKUP_SLOTS.getAddress())) {
         Uint8Message.Builder var711 = Uint8Message.newBuilder();
         Uint8Message.Builder $this$decodeJsonPayload_u24lambda_u24305 = var711;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24305);
         Uint8Message var284 = $this$decodeJsonPayload_u24lambda_u24305.build();
         Intrinsics.checkNotNullExpressionValue(var284, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var284;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.BATTERY1_AVAILABLE.getAddress())) {
         BooleanMessage.Builder var712 = BooleanMessage.newBuilder();
         BooleanMessage.Builder $this$decodeJsonPayload_u24lambda_u24306 = var712;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24306);
         BooleanMessage var285 = $this$decodeJsonPayload_u24lambda_u24306.build();
         Intrinsics.checkNotNullExpressionValue(var285, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var285;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.BATTERY1_IN_BOOTLOADER_AVAILABLE.getAddress())) {
         BooleanMessage.Builder var713 = BooleanMessage.newBuilder();
         BooleanMessage.Builder $this$decodeJsonPayload_u24lambda_u24307 = var713;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24307);
         BooleanMessage var286 = $this$decodeJsonPayload_u24lambda_u24307.build();
         Intrinsics.checkNotNullExpressionValue(var286, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var286;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.BATTERY1_UDS_IDENTIFICATION_DATA.getAddress())) {
         UdsIdentificationData.Builder var714 = UdsIdentificationData.newBuilder();
         UdsIdentificationData.Builder $this$decodeJsonPayload_u24lambda_u24308 = var714;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24308);
         UdsIdentificationData var287 = $this$decodeJsonPayload_u24lambda_u24308.build();
         Intrinsics.checkNotNullExpressionValue(var287, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var287;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.BATTERY2_AVAILABLE.getAddress())) {
         BooleanMessage.Builder var715 = BooleanMessage.newBuilder();
         BooleanMessage.Builder $this$decodeJsonPayload_u24lambda_u24309 = var715;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24309);
         BooleanMessage var288 = $this$decodeJsonPayload_u24lambda_u24309.build();
         Intrinsics.checkNotNullExpressionValue(var288, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var288;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.BATTERY2_IN_BOOTLOADER_AVAILABLE.getAddress())) {
         BooleanMessage.Builder var716 = BooleanMessage.newBuilder();
         BooleanMessage.Builder $this$decodeJsonPayload_u24lambda_u24310 = var716;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24310);
         BooleanMessage var289 = $this$decodeJsonPayload_u24lambda_u24310.build();
         Intrinsics.checkNotNullExpressionValue(var289, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var289;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.BATTERY2_UDS_IDENTIFICATION_DATA.getAddress())) {
         UdsIdentificationData.Builder var717 = UdsIdentificationData.newBuilder();
         UdsIdentificationData.Builder $this$decodeJsonPayload_u24lambda_u24311 = var717;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24311);
         UdsIdentificationData var290 = $this$decodeJsonPayload_u24lambda_u24311.build();
         Intrinsics.checkNotNullExpressionValue(var290, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var290;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.BIKE_ID.getAddress())) {
         UuidNullable.Builder var718 = UuidNullable.newBuilder();
         UuidNullable.Builder $this$decodeJsonPayload_u24lambda_u24312 = var718;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24312);
         UuidNullable var291 = $this$decodeJsonPayload_u24lambda_u24312.build();
         Intrinsics.checkNotNullExpressionValue(var291, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var291;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.BIKE_NAME.getAddress())) {
         String50Message.Builder var719 = String50Message.newBuilder();
         String50Message.Builder $this$decodeJsonPayload_u24lambda_u24313 = var719;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24313);
         String50Message var292 = $this$decodeJsonPayload_u24lambda_u24313.build();
         Intrinsics.checkNotNullExpressionValue(var292, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var292;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.BLE_CENTRAL_BATTERY_SERVICE_CHANGED.getAddress())) {
         BleCentralPeripheralBatteryServiceChanged.Builder var720 = BleCentralPeripheralBatteryServiceChanged.newBuilder();
         BleCentralPeripheralBatteryServiceChanged.Builder $this$decodeJsonPayload_u24lambda_u24314 = var720;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24314);
         BleCentralPeripheralBatteryServiceChanged var293 = $this$decodeJsonPayload_u24lambda_u24314.build();
         Intrinsics.checkNotNullExpressionValue(var293, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var293;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.BLE_CENTRAL_BOOKMARK.getAddress())) {
         if (isResponse) {
            BleCentralPeripheralIdentifierNullable.Builder var721 = BleCentralPeripheralIdentifierNullable.newBuilder();
            BleCentralPeripheralIdentifierNullable.Builder $this$decodeJsonPayload_u24lambda_u24315 = var721;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24315);
            var10000 = $this$decodeJsonPayload_u24lambda_u24315.build();
         } else {
            BleCentralBookmarkParameter.Builder var722 = BleCentralBookmarkParameter.newBuilder();
            BleCentralBookmarkParameter.Builder $this$decodeJsonPayload_u24lambda_u24316 = var722;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24316);
            var10000 = $this$decodeJsonPayload_u24lambda_u24316.build();
         }

         GeneratedMessageV3 var294 = (GeneratedMessageV3) var10000;
         Intrinsics.checkNotNullExpressionValue(var294, "if (isResponse) {\n      \u2026his); build() }\n        }");
         var10000 = var294;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.BLE_CENTRAL_CLEAR_DATABASE.getAddress())) {
         Empty var295 = isResponse ? Empty.newBuilder().build() : Empty.newBuilder().build();
         Intrinsics.checkNotNullExpressionValue(var295, "if (isResponse) {\n      \u2026ilder().build()\n        }");
         var10000 = var295;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.BLE_CENTRAL_CONFIGURATION_DATA_CHANGED.getAddress())) {
         BleCentralPeripheralConfigurationDataChanged.Builder var723 = BleCentralPeripheralConfigurationDataChanged.newBuilder();
         BleCentralPeripheralConfigurationDataChanged.Builder $this$decodeJsonPayload_u24lambda_u24317 = var723;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24317);
         BleCentralPeripheralConfigurationDataChanged var296 = $this$decodeJsonPayload_u24lambda_u24317.build();
         Intrinsics.checkNotNullExpressionValue(var296, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var296;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.BLE_CENTRAL_CONNECT.getAddress())) {
         if (isResponse) {
            var10000 = Empty.newBuilder().build();
         } else {
            BleCentralPeripheralIdentifier.Builder var724 = BleCentralPeripheralIdentifier.newBuilder();
            BleCentralPeripheralIdentifier.Builder $this$decodeJsonPayload_u24lambda_u24318 = var724;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24318);
            var10000 = $this$decodeJsonPayload_u24lambda_u24318.build();
         }

         GeneratedMessageV3 var297 = (GeneratedMessageV3) var10000;
         Intrinsics.checkNotNullExpressionValue(var297, "if (isResponse) {\n      \u2026his); build() }\n        }");
         var10000 = var297;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.BLE_CENTRAL_CONNECTION_DATA_CHANGED.getAddress())) {
         BleCentralPeripheralConnectionDataChanged.Builder var725 = BleCentralPeripheralConnectionDataChanged.newBuilder();
         BleCentralPeripheralConnectionDataChanged.Builder $this$decodeJsonPayload_u24lambda_u24319 = var725;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24319);
         BleCentralPeripheralConnectionDataChanged var298 = $this$decodeJsonPayload_u24lambda_u24319.build();
         Intrinsics.checkNotNullExpressionValue(var298, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var298;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.BLE_CENTRAL_DATABASE.getAddress())) {
         BleCentralDatabase.Builder var726 = BleCentralDatabase.newBuilder();
         BleCentralDatabase.Builder $this$decodeJsonPayload_u24lambda_u24320 = var726;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24320);
         BleCentralDatabase var299 = $this$decodeJsonPayload_u24lambda_u24320.build();
         Intrinsics.checkNotNullExpressionValue(var299, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var299;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.BLE_CENTRAL_DISABLE_AUTO_RECONNECT.getAddress())) {
         if (isResponse) {
            var10000 = Empty.newBuilder().build();
         } else {
            BleCentralPeripheralIdentifier.Builder var727 = BleCentralPeripheralIdentifier.newBuilder();
            BleCentralPeripheralIdentifier.Builder $this$decodeJsonPayload_u24lambda_u24321 = var727;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24321);
            var10000 = $this$decodeJsonPayload_u24lambda_u24321.build();
         }

         GeneratedMessageV3 var300 = (GeneratedMessageV3) var10000;
         Intrinsics.checkNotNullExpressionValue(var300, "if (isResponse) {\n      \u2026his); build() }\n        }");
         var10000 = var300;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.BLE_CENTRAL_DISCONNECT.getAddress())) {
         if (isResponse) {
            var10000 = Empty.newBuilder().build();
         } else {
            BleCentralPeripheralIdentifier.Builder var728 = BleCentralPeripheralIdentifier.newBuilder();
            BleCentralPeripheralIdentifier.Builder $this$decodeJsonPayload_u24lambda_u24322 = var728;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24322);
            var10000 = $this$decodeJsonPayload_u24lambda_u24322.build();
         }

         GeneratedMessageV3 var301 = (GeneratedMessageV3) var10000;
         Intrinsics.checkNotNullExpressionValue(var301, "if (isResponse) {\n      \u2026his); build() }\n        }");
         var10000 = var301;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.BLE_CENTRAL_ENABLE_AUTO_RECONNECT.getAddress())) {
         if (isResponse) {
            var10000 = Empty.newBuilder().build();
         } else {
            BleCentralPeripheralIdentifier.Builder var729 = BleCentralPeripheralIdentifier.newBuilder();
            BleCentralPeripheralIdentifier.Builder $this$decodeJsonPayload_u24lambda_u24323 = var729;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24323);
            var10000 = $this$decodeJsonPayload_u24lambda_u24323.build();
         }

         GeneratedMessageV3 var302 = (GeneratedMessageV3) var10000;
         Intrinsics.checkNotNullExpressionValue(var302, "if (isResponse) {\n      \u2026his); build() }\n        }");
         var10000 = var302;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.BLE_CENTRAL_GET_AVAILABLE_DATABASE_SLOTS.getAddress())) {
         Uint8Message.Builder var730 = Uint8Message.newBuilder();
         Uint8Message.Builder $this$decodeJsonPayload_u24lambda_u24324 = var730;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24324);
         Uint8Message var303 = $this$decodeJsonPayload_u24lambda_u24324.build();
         Intrinsics.checkNotNullExpressionValue(var303, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var303;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.BLE_CENTRAL_GET_BATTERY_SERVICE.getAddress())) {
         if (isResponse) {
            BleBatteryServiceNullable.Builder var731 = BleBatteryServiceNullable.newBuilder();
            BleBatteryServiceNullable.Builder $this$decodeJsonPayload_u24lambda_u24325 = var731;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24325);
            var10000 = $this$decodeJsonPayload_u24lambda_u24325.build();
         } else {
            BleCentralPeripheralIdentifier.Builder var732 = BleCentralPeripheralIdentifier.newBuilder();
            BleCentralPeripheralIdentifier.Builder $this$decodeJsonPayload_u24lambda_u24326 = var732;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24326);
            var10000 = $this$decodeJsonPayload_u24lambda_u24326.build();
         }

         GeneratedMessageV3 var304 = (GeneratedMessageV3) var10000;
         Intrinsics.checkNotNullExpressionValue(var304, "if (isResponse) {\n      \u2026his); build() }\n        }");
         var10000 = var304;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.BLE_CENTRAL_GET_BOSCH_DEVICE_INFORMATION_SERVICE.getAddress())) {
         if (isResponse) {
            BleBoschDeviceInformationServiceNullable.Builder var733 = BleBoschDeviceInformationServiceNullable.newBuilder();
            BleBoschDeviceInformationServiceNullable.Builder $this$decodeJsonPayload_u24lambda_u24327 = var733;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24327);
            var10000 = $this$decodeJsonPayload_u24lambda_u24327.build();
         } else {
            BleCentralPeripheralIdentifier.Builder var734 = BleCentralPeripheralIdentifier.newBuilder();
            BleCentralPeripheralIdentifier.Builder $this$decodeJsonPayload_u24lambda_u24328 = var734;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24328);
            var10000 = $this$decodeJsonPayload_u24lambda_u24328.build();
         }

         GeneratedMessageV3 var305 = (GeneratedMessageV3) var10000;
         Intrinsics.checkNotNullExpressionValue(var305, "if (isResponse) {\n      \u2026his); build() }\n        }");
         var10000 = var305;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.BLE_CENTRAL_GET_CONFIGURATION_DATA.getAddress())) {
         if (isResponse) {
            BleCentralPeripheralConfigurationDataNullable.Builder var735 = BleCentralPeripheralConfigurationDataNullable.newBuilder();
            BleCentralPeripheralConfigurationDataNullable.Builder $this$decodeJsonPayload_u24lambda_u24329 = var735;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24329);
            var10000 = $this$decodeJsonPayload_u24lambda_u24329.build();
         } else {
            BleCentralPeripheralIdentifier.Builder var736 = BleCentralPeripheralIdentifier.newBuilder();
            BleCentralPeripheralIdentifier.Builder $this$decodeJsonPayload_u24lambda_u24330 = var736;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24330);
            var10000 = $this$decodeJsonPayload_u24lambda_u24330.build();
         }

         GeneratedMessageV3 var306 = (GeneratedMessageV3) var10000;
         Intrinsics.checkNotNullExpressionValue(var306, "if (isResponse) {\n      \u2026his); build() }\n        }");
         var10000 = var306;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.BLE_CENTRAL_GET_CONNECTION_DATA.getAddress())) {
         if (isResponse) {
            BleCentralPeripheralConnectionDataNullable.Builder var737 = BleCentralPeripheralConnectionDataNullable.newBuilder();
            BleCentralPeripheralConnectionDataNullable.Builder $this$decodeJsonPayload_u24lambda_u24331 = var737;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24331);
            var10000 = $this$decodeJsonPayload_u24lambda_u24331.build();
         } else {
            BleCentralPeripheralIdentifier.Builder var738 = BleCentralPeripheralIdentifier.newBuilder();
            BleCentralPeripheralIdentifier.Builder $this$decodeJsonPayload_u24lambda_u24332 = var738;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24332);
            var10000 = $this$decodeJsonPayload_u24lambda_u24332.build();
         }

         GeneratedMessageV3 var307 = (GeneratedMessageV3) var10000;
         Intrinsics.checkNotNullExpressionValue(var307, "if (isResponse) {\n      \u2026his); build() }\n        }");
         var10000 = var307;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.BLE_CENTRAL_GET_DEVICE_INFORMATION_SERVICE.getAddress())) {
         if (isResponse) {
            BleDeviceInformationServiceNullable.Builder var739 = BleDeviceInformationServiceNullable.newBuilder();
            BleDeviceInformationServiceNullable.Builder $this$decodeJsonPayload_u24lambda_u24333 = var739;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24333);
            var10000 = $this$decodeJsonPayload_u24lambda_u24333.build();
         } else {
            BleCentralPeripheralIdentifier.Builder var740 = BleCentralPeripheralIdentifier.newBuilder();
            BleCentralPeripheralIdentifier.Builder $this$decodeJsonPayload_u24lambda_u24334 = var740;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24334);
            var10000 = $this$decodeJsonPayload_u24lambda_u24334.build();
         }

         GeneratedMessageV3 var308 = (GeneratedMessageV3) var10000;
         Intrinsics.checkNotNullExpressionValue(var308, "if (isResponse) {\n      \u2026his); build() }\n        }");
         var10000 = var308;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.BLE_CENTRAL_GET_INITIALIZATION_STATE.getAddress())) {
         if (isResponse) {
            BleCentralPeripheralInitializationStateEnumMessageNullable.Builder var741 = BleCentralPeripheralInitializationStateEnumMessageNullable.newBuilder();
            BleCentralPeripheralInitializationStateEnumMessageNullable.Builder $this$decodeJsonPayload_u24lambda_u24335 = var741;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24335);
            var10000 = $this$decodeJsonPayload_u24lambda_u24335.build();
         } else {
            BleCentralPeripheralIdentifier.Builder var742 = BleCentralPeripheralIdentifier.newBuilder();
            BleCentralPeripheralIdentifier.Builder $this$decodeJsonPayload_u24lambda_u24336 = var742;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24336);
            var10000 = $this$decodeJsonPayload_u24lambda_u24336.build();
         }

         GeneratedMessageV3 var309 = (GeneratedMessageV3) var10000;
         Intrinsics.checkNotNullExpressionValue(var309, "if (isResponse) {\n      \u2026his); build() }\n        }");
         var10000 = var309;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.BLE_CENTRAL_GET_PERIPHERAL_FOR_BUTTON_DEVICE.getAddress())) {
         if (isResponse) {
            BleCentralPeripheralIdentifierNullable.Builder var743 = BleCentralPeripheralIdentifierNullable.newBuilder();
            BleCentralPeripheralIdentifierNullable.Builder $this$decodeJsonPayload_u24lambda_u24337 = var743;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24337);
            var10000 = $this$decodeJsonPayload_u24lambda_u24337.build();
         } else {
            ButtonDeviceEnumMessage.Builder var744 = ButtonDeviceEnumMessage.newBuilder();
            ButtonDeviceEnumMessage.Builder $this$decodeJsonPayload_u24lambda_u24338 = var744;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24338);
            var10000 = $this$decodeJsonPayload_u24lambda_u24338.build();
         }

         GeneratedMessageV3 var310 = (GeneratedMessageV3) var10000;
         Intrinsics.checkNotNullExpressionValue(var310, "if (isResponse) {\n      \u2026his); build() }\n        }");
         var10000 = var310;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.BLE_CENTRAL_INITIALIZATION_STATE_CHANGED.getAddress())) {
         BleCentralPeripheralInitializationStateChanged.Builder var745 = BleCentralPeripheralInitializationStateChanged.newBuilder();
         BleCentralPeripheralInitializationStateChanged.Builder $this$decodeJsonPayload_u24lambda_u24339 = var745;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24339);
         BleCentralPeripheralInitializationStateChanged var311 = $this$decodeJsonPayload_u24lambda_u24339.build();
         Intrinsics.checkNotNullExpressionValue(var311, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var311;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.BLE_CENTRAL_RSSI_CHANGED.getAddress())) {
         BleCentralPeripheralRssiChanged.Builder var746 = BleCentralPeripheralRssiChanged.newBuilder();
         BleCentralPeripheralRssiChanged.Builder $this$decodeJsonPayload_u24lambda_u24340 = var746;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24340);
         BleCentralPeripheralRssiChanged var312 = $this$decodeJsonPayload_u24lambda_u24340.build();
         Intrinsics.checkNotNullExpressionValue(var312, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var312;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.BLE_CENTRAL_RSSI_POLLING_ENABLED.getAddress())) {
         BooleanMessage.Builder var747 = BooleanMessage.newBuilder();
         BooleanMessage.Builder $this$decodeJsonPayload_u24lambda_u24341 = var747;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24341);
         BooleanMessage var313 = $this$decodeJsonPayload_u24lambda_u24341.build();
         Intrinsics.checkNotNullExpressionValue(var313, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var313;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.BLE_CENTRAL_SCANNING_ENABLED.getAddress())) {
         BooleanMessage.Builder var748 = BooleanMessage.newBuilder();
         BooleanMessage.Builder $this$decodeJsonPayload_u24lambda_u24342 = var748;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24342);
         BooleanMessage var314 = $this$decodeJsonPayload_u24lambda_u24342.build();
         Intrinsics.checkNotNullExpressionValue(var314, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var314;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.BLE_CENTRAL_SCAN_FILTER.getAddress())) {
         BleCentralScanFilters.Builder var749 = BleCentralScanFilters.newBuilder();
         BleCentralScanFilters.Builder $this$decodeJsonPayload_u24lambda_u24343 = var749;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24343);
         BleCentralScanFilters var315 = $this$decodeJsonPayload_u24lambda_u24343.build();
         Intrinsics.checkNotNullExpressionValue(var315, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var315;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.BLE_CENTRAL_SCAN_RESULTS.getAddress())) {
         BleCentralScanResult.Builder var750 = BleCentralScanResult.newBuilder();
         BleCentralScanResult.Builder $this$decodeJsonPayload_u24lambda_u24344 = var750;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24344);
         BleCentralScanResult var316 = $this$decodeJsonPayload_u24lambda_u24344.build();
         Intrinsics.checkNotNullExpressionValue(var316, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var316;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.BLE_CENTRAL_UNBOOKMARK.getAddress())) {
         if (isResponse) {
            var10000 = Empty.newBuilder().build();
         } else {
            BleCentralPeripheralIdentifier.Builder var751 = BleCentralPeripheralIdentifier.newBuilder();
            BleCentralPeripheralIdentifier.Builder $this$decodeJsonPayload_u24lambda_u24345 = var751;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24345);
            var10000 = $this$decodeJsonPayload_u24lambda_u24345.build();
         }

         GeneratedMessageV3 var317 = (GeneratedMessageV3) var10000;
         Intrinsics.checkNotNullExpressionValue(var317, "if (isResponse) {\n      \u2026his); build() }\n        }");
         var10000 = var317;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.BLE_DEVICE_ADDRESS.getAddress())) {
         MacAddress.Builder var752 = MacAddress.newBuilder();
         MacAddress.Builder $this$decodeJsonPayload_u24lambda_u24346 = var752;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24346);
         MacAddress var318 = $this$decodeJsonPayload_u24lambda_u24346.build();
         Intrinsics.checkNotNullExpressionValue(var318, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var318;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.BLE_ENABLED.getAddress())) {
         BooleanMessage.Builder var753 = BooleanMessage.newBuilder();
         BooleanMessage.Builder $this$decodeJsonPayload_u24lambda_u24347 = var753;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24347);
         BooleanMessage var319 = $this$decodeJsonPayload_u24lambda_u24347.build();
         Intrinsics.checkNotNullExpressionValue(var319, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var319;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.BLE_PERIPHERAL_DATABASE_ENTRY_UPDATED.getAddress())) {
         Uint8Message.Builder var754 = Uint8Message.newBuilder();
         Uint8Message.Builder $this$decodeJsonPayload_u24lambda_u24348 = var754;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24348);
         Uint8Message var320 = $this$decodeJsonPayload_u24lambda_u24348.build();
         Intrinsics.checkNotNullExpressionValue(var320, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var320;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.BLE_PERIPHERAL_GET_AVAILABLE_DATABASE_SLOTS.getAddress())) {
         Uint8Message.Builder var755 = Uint8Message.newBuilder();
         Uint8Message.Builder $this$decodeJsonPayload_u24lambda_u24349 = var755;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24349);
         Uint8Message var321 = $this$decodeJsonPayload_u24lambda_u24349.build();
         Intrinsics.checkNotNullExpressionValue(var321, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var321;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.BLE_PERIPHERAL_GET_DATABASE_ENTRY.getAddress())) {
         if (isResponse) {
            BlePeripheralDatabaseEntryNullable.Builder var756 = BlePeripheralDatabaseEntryNullable.newBuilder();
            BlePeripheralDatabaseEntryNullable.Builder $this$decodeJsonPayload_u24lambda_u24350 = var756;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24350);
            var10000 = $this$decodeJsonPayload_u24lambda_u24350.build();
         } else {
            Uint8Message.Builder var757 = Uint8Message.newBuilder();
            Uint8Message.Builder $this$decodeJsonPayload_u24lambda_u24351 = var757;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24351);
            var10000 = $this$decodeJsonPayload_u24lambda_u24351.build();
         }

         GeneratedMessageV3 var322 = (GeneratedMessageV3) var10000;
         Intrinsics.checkNotNullExpressionValue(var322, "if (isResponse) {\n      \u2026his); build() }\n        }");
         var10000 = var322;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.BLE_PERIPHERAL_PAIRING_ENABLED.getAddress())) {
         BooleanMessage.Builder var758 = BooleanMessage.newBuilder();
         BooleanMessage.Builder $this$decodeJsonPayload_u24lambda_u24352 = var758;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24352);
         BooleanMessage var323 = $this$decodeJsonPayload_u24lambda_u24352.build();
         Intrinsics.checkNotNullExpressionValue(var323, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var323;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.BLE_PERIPHERAL_RSSI_POLLING_ENABLED.getAddress())) {
         BooleanMessage.Builder var759 = BooleanMessage.newBuilder();
         BooleanMessage.Builder $this$decodeJsonPayload_u24lambda_u24353 = var759;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24353);
         BooleanMessage var324 = $this$decodeJsonPayload_u24lambda_u24353.build();
         Intrinsics.checkNotNullExpressionValue(var324, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var324;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.BOOTLOADER_ERROR_STATES.getAddress())) {
         BootloaderErrorStates.Builder var760 = BootloaderErrorStates.newBuilder();
         BootloaderErrorStates.Builder $this$decodeJsonPayload_u24lambda_u24354 = var760;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24354);
         BootloaderErrorStates var325 = $this$decodeJsonPayload_u24lambda_u24354.build();
         Intrinsics.checkNotNullExpressionValue(var325, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var325;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.BOOTLOADER_SOFTWARE_VERSION.getAddress())) {
         SoftwareVersion.Builder var761 = SoftwareVersion.newBuilder();
         SoftwareVersion.Builder $this$decodeJsonPayload_u24lambda_u24355 = var761;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24355);
         SoftwareVersion var326 = $this$decodeJsonPayload_u24lambda_u24355.build();
         Intrinsics.checkNotNullExpressionValue(var326, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var326;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.BUTTON_EVENT.getAddress())) {
         ButtonEvent.Builder var762 = ButtonEvent.newBuilder();
         ButtonEvent.Builder $this$decodeJsonPayload_u24lambda_u24356 = var762;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24356);
         ButtonEvent var327 = $this$decodeJsonPayload_u24lambda_u24356.build();
         Intrinsics.checkNotNullExpressionValue(var327, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var327;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.BUTTON_EVENTS_ENABLED.getAddress())) {
         BooleanMessage.Builder var763 = BooleanMessage.newBuilder();
         BooleanMessage.Builder $this$decodeJsonPayload_u24lambda_u24357 = var763;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24357);
         BooleanMessage var328 = $this$decodeJsonPayload_u24lambda_u24357.build();
         Intrinsics.checkNotNullExpressionValue(var328, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var328;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.CANCEL_CONFIGURATION_CONTAINER_DOWNLOADS.getAddress())) {
         if (isResponse) {
            BooleanMessage.Builder var764 = BooleanMessage.newBuilder();
            BooleanMessage.Builder $this$decodeJsonPayload_u24lambda_u24358 = var764;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24358);
            var10000 = $this$decodeJsonPayload_u24lambda_u24358.build();
         } else {
            var10000 = Empty.newBuilder().build();
         }

         GeneratedMessageV3 var329 = (GeneratedMessageV3) var10000;
         Intrinsics.checkNotNullExpressionValue(var329, "if (isResponse) {\n      \u2026ilder().build()\n        }");
         var10000 = var329;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.CANCEL_SOFTWARE_UPDATE_DOWNLOADS.getAddress())) {
         if (isResponse) {
            BooleanMessage.Builder var765 = BooleanMessage.newBuilder();
            BooleanMessage.Builder $this$decodeJsonPayload_u24lambda_u24359 = var765;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24359);
            var10000 = $this$decodeJsonPayload_u24lambda_u24359.build();
         } else {
            var10000 = Empty.newBuilder().build();
         }

         GeneratedMessageV3 var330 = (GeneratedMessageV3) var10000;
         Intrinsics.checkNotNullExpressionValue(var330, "if (isResponse) {\n      \u2026ilder().build()\n        }");
         var10000 = var330;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.COMPONENT_LOCKED.getAddress())) {
         BooleanMessage.Builder var766 = BooleanMessage.newBuilder();
         BooleanMessage.Builder $this$decodeJsonPayload_u24lambda_u24360 = var766;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24360);
         BooleanMessage var331 = $this$decodeJsonPayload_u24lambda_u24360.build();
         Intrinsics.checkNotNullExpressionValue(var331, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var331;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.COMPONENT_LOCK_CONFIGURATION.getAddress())) {
         ComponentLockConfiguration.Builder var767 = ComponentLockConfiguration.newBuilder();
         ComponentLockConfiguration.Builder $this$decodeJsonPayload_u24lambda_u24361 = var767;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24361);
         ComponentLockConfiguration var332 = $this$decodeJsonPayload_u24lambda_u24361.build();
         Intrinsics.checkNotNullExpressionValue(var332, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var332;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.CONFIGURATION_CONTAINER_DOWNLOADS_FINISHED.getAddress())) {
         DownloadStatusEnumMessage.Builder var768 = DownloadStatusEnumMessage.newBuilder();
         DownloadStatusEnumMessage.Builder $this$decodeJsonPayload_u24lambda_u24362 = var768;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24362);
         DownloadStatusEnumMessage var333 = $this$decodeJsonPayload_u24lambda_u24362.build();
         Intrinsics.checkNotNullExpressionValue(var333, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var333;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.CONNECT_MODULE_AVAILABLE.getAddress())) {
         BooleanMessage.Builder var769 = BooleanMessage.newBuilder();
         BooleanMessage.Builder $this$decodeJsonPayload_u24lambda_u24363 = var769;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24363);
         BooleanMessage var334 = $this$decodeJsonPayload_u24lambda_u24363.build();
         Intrinsics.checkNotNullExpressionValue(var334, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var334;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.CONNECT_MODULE_AVAILABLE_AT_SOME_POINT.getAddress())) {
         BooleanMessage.Builder var770 = BooleanMessage.newBuilder();
         BooleanMessage.Builder $this$decodeJsonPayload_u24lambda_u24364 = var770;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24364);
         BooleanMessage var335 = $this$decodeJsonPayload_u24lambda_u24364.build();
         Intrinsics.checkNotNullExpressionValue(var335, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var335;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.CONNECT_MODULE_IN_BOOTLOADER_AVAILABLE.getAddress())) {
         BooleanMessage.Builder var771 = BooleanMessage.newBuilder();
         BooleanMessage.Builder $this$decodeJsonPayload_u24lambda_u24365 = var771;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24365);
         BooleanMessage var336 = $this$decodeJsonPayload_u24lambda_u24365.build();
         Intrinsics.checkNotNullExpressionValue(var336, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var336;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.CONNECT_MODULE_UDS_IDENTIFICATION_DATA.getAddress())) {
         UdsIdentificationData.Builder var772 = UdsIdentificationData.newBuilder();
         UdsIdentificationData.Builder $this$decodeJsonPayload_u24lambda_u24366 = var772;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24366);
         UdsIdentificationData var337 = $this$decodeJsonPayload_u24lambda_u24366.build();
         Intrinsics.checkNotNullExpressionValue(var337, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var337;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.CURRENT_GEAR_OR_RATIO.getAddress())) {
         GearOrRatio.Builder var773 = GearOrRatio.newBuilder();
         GearOrRatio.Builder $this$decodeJsonPayload_u24lambda_u24367 = var773;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24367);
         GearOrRatio var338 = $this$decodeJsonPayload_u24lambda_u24367.build();
         Intrinsics.checkNotNullExpressionValue(var338, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var338;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.CURRENT_MANIFEST.getAddress())) {
         String35NullableMessage.Builder var774 = String35NullableMessage.newBuilder();
         String35NullableMessage.Builder $this$decodeJsonPayload_u24lambda_u24368 = var774;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24368);
         String35NullableMessage var339 = $this$decodeJsonPayload_u24lambda_u24368.build();
         Intrinsics.checkNotNullExpressionValue(var339, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var339;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.DOWNLOAD_CONFIGURATION_CONTAINER.getAddress())) {
         if (isResponse) {
            DownloadRequestReturnEnumMessage.Builder var775 = DownloadRequestReturnEnumMessage.newBuilder();
            DownloadRequestReturnEnumMessage.Builder $this$decodeJsonPayload_u24lambda_u24369 = var775;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24369);
            var10000 = $this$decodeJsonPayload_u24lambda_u24369.build();
         } else {
            String36Message.Builder var776 = String36Message.newBuilder();
            String36Message.Builder $this$decodeJsonPayload_u24lambda_u24370 = var776;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24370);
            var10000 = $this$decodeJsonPayload_u24lambda_u24370.build();
         }

         GeneratedMessageV3 var340 = (GeneratedMessageV3) var10000;
         Intrinsics.checkNotNullExpressionValue(var340, "if (isResponse) {\n      \u2026his); build() }\n        }");
         var10000 = var340;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.DOWNLOAD_SOFTWARE_UPDATE_MANIFEST.getAddress())) {
         if (isResponse) {
            DownloadRequestReturnEnumMessage.Builder var777 = DownloadRequestReturnEnumMessage.newBuilder();
            DownloadRequestReturnEnumMessage.Builder $this$decodeJsonPayload_u24lambda_u24371 = var777;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24371);
            var10000 = $this$decodeJsonPayload_u24lambda_u24371.build();
         } else {
            String35Message.Builder var778 = String35Message.newBuilder();
            String35Message.Builder $this$decodeJsonPayload_u24lambda_u24372 = var778;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24372);
            var10000 = $this$decodeJsonPayload_u24lambda_u24372.build();
         }

         GeneratedMessageV3 var341 = (GeneratedMessageV3) var10000;
         Intrinsics.checkNotNullExpressionValue(var341, "if (isResponse) {\n      \u2026his); build() }\n        }");
         var10000 = var341;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.DRIVE_UNIT_AVAILABLE.getAddress())) {
         BooleanMessage.Builder var779 = BooleanMessage.newBuilder();
         BooleanMessage.Builder $this$decodeJsonPayload_u24lambda_u24373 = var779;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24373);
         BooleanMessage var342 = $this$decodeJsonPayload_u24lambda_u24373.build();
         Intrinsics.checkNotNullExpressionValue(var342, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var342;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.DRIVE_UNIT_IN_BOOTLOADER_AVAILABLE.getAddress())) {
         BooleanMessage.Builder var780 = BooleanMessage.newBuilder();
         BooleanMessage.Builder $this$decodeJsonPayload_u24lambda_u24374 = var780;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24374);
         BooleanMessage var343 = $this$decodeJsonPayload_u24lambda_u24374.build();
         Intrinsics.checkNotNullExpressionValue(var343, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var343;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.DRIVE_UNIT_UDS_IDENTIFICATION_DATA.getAddress())) {
         UdsIdentificationData.Builder var781 = UdsIdentificationData.newBuilder();
         UdsIdentificationData.Builder $this$decodeJsonPayload_u24lambda_u24375 = var781;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24375);
         UdsIdentificationData var344 = $this$decodeJsonPayload_u24lambda_u24375.build();
         Intrinsics.checkNotNullExpressionValue(var344, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var344;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.ENTER_BOOTLOADER.getAddress())) {
         Empty var345 = isResponse ? Empty.newBuilder().build() : Empty.newBuilder().build();
         Intrinsics.checkNotNullExpressionValue(var345, "if (isResponse) {\n      \u2026ilder().build()\n        }");
         var10000 = var345;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.EXECUTE_INFORMATION_MANAGER_COMMAND_BOSCH.getAddress())) {
         if (isResponse) {
            ExecuteInformationManagerCommandReturn.Builder var782 = ExecuteInformationManagerCommandReturn.newBuilder();
            ExecuteInformationManagerCommandReturn.Builder $this$decodeJsonPayload_u24lambda_u24376 = var782;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24376);
            var10000 = $this$decodeJsonPayload_u24lambda_u24376.build();
         } else {
            ExecuteInformationManagerCommandParameters.Builder var783 = ExecuteInformationManagerCommandParameters.newBuilder();
            ExecuteInformationManagerCommandParameters.Builder $this$decodeJsonPayload_u24lambda_u24377 = var783;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24377);
            var10000 = $this$decodeJsonPayload_u24lambda_u24377.build();
         }

         GeneratedMessageV3 var346 = (GeneratedMessageV3) var10000;
         Intrinsics.checkNotNullExpressionValue(var346, "if (isResponse) {\n      \u2026his); build() }\n        }");
         var10000 = var346;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.EXECUTE_INFORMATION_MANAGER_COMMAND_IBD.getAddress())) {
         if (isResponse) {
            ExecuteInformationManagerCommandReturn.Builder var784 = ExecuteInformationManagerCommandReturn.newBuilder();
            ExecuteInformationManagerCommandReturn.Builder $this$decodeJsonPayload_u24lambda_u24378 = var784;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24378);
            var10000 = $this$decodeJsonPayload_u24lambda_u24378.build();
         } else {
            ExecuteInformationManagerCommandParameters.Builder var785 = ExecuteInformationManagerCommandParameters.newBuilder();
            ExecuteInformationManagerCommandParameters.Builder $this$decodeJsonPayload_u24lambda_u24379 = var785;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24379);
            var10000 = $this$decodeJsonPayload_u24lambda_u24379.build();
         }

         GeneratedMessageV3 var347 = (GeneratedMessageV3) var10000;
         Intrinsics.checkNotNullExpressionValue(var347, "if (isResponse) {\n      \u2026his); build() }\n        }");
         var10000 = var347;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.EXECUTE_INFORMATION_MANAGER_COMMAND_OEM.getAddress())) {
         if (isResponse) {
            ExecuteInformationManagerCommandReturn.Builder var786 = ExecuteInformationManagerCommandReturn.newBuilder();
            ExecuteInformationManagerCommandReturn.Builder $this$decodeJsonPayload_u24lambda_u24380 = var786;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24380);
            var10000 = $this$decodeJsonPayload_u24lambda_u24380.build();
         } else {
            ExecuteInformationManagerCommandParameters.Builder var787 = ExecuteInformationManagerCommandParameters.newBuilder();
            ExecuteInformationManagerCommandParameters.Builder $this$decodeJsonPayload_u24lambda_u24381 = var787;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24381);
            var10000 = $this$decodeJsonPayload_u24lambda_u24381.build();
         }

         GeneratedMessageV3 var348 = (GeneratedMessageV3) var10000;
         Intrinsics.checkNotNullExpressionValue(var348, "if (isResponse) {\n      \u2026his); build() }\n        }");
         var10000 = var348;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.EXECUTE_INFORMATION_MANAGER_COMMAND_SP.getAddress())) {
         if (isResponse) {
            ExecuteInformationManagerCommandReturn.Builder var788 = ExecuteInformationManagerCommandReturn.newBuilder();
            ExecuteInformationManagerCommandReturn.Builder $this$decodeJsonPayload_u24lambda_u24382 = var788;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24382);
            var10000 = $this$decodeJsonPayload_u24lambda_u24382.build();
         } else {
            ExecuteInformationManagerCommandParameters.Builder var789 = ExecuteInformationManagerCommandParameters.newBuilder();
            ExecuteInformationManagerCommandParameters.Builder $this$decodeJsonPayload_u24lambda_u24383 = var789;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24383);
            var10000 = $this$decodeJsonPayload_u24lambda_u24383.build();
         }

         GeneratedMessageV3 var349 = (GeneratedMessageV3) var10000;
         Intrinsics.checkNotNullExpressionValue(var349, "if (isResponse) {\n      \u2026his); build() }\n        }");
         var10000 = var349;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.E_SHIFT_AVAILABLE.getAddress())) {
         EShiftAvailable.Builder var790 = EShiftAvailable.newBuilder();
         EShiftAvailable.Builder $this$decodeJsonPayload_u24lambda_u24384 = var790;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24384);
         EShiftAvailable var350 = $this$decodeJsonPayload_u24lambda_u24384.build();
         Intrinsics.checkNotNullExpressionValue(var350, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var350;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.E_SHIFT_AVAILABLE_AT_SOME_POINT.getAddress())) {
         EShiftAvailableAtSomePoint.Builder var791 = EShiftAvailableAtSomePoint.newBuilder();
         EShiftAvailableAtSomePoint.Builder $this$decodeJsonPayload_u24lambda_u24385 = var791;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24385);
         EShiftAvailableAtSomePoint var351 = $this$decodeJsonPayload_u24lambda_u24385.build();
         Intrinsics.checkNotNullExpressionValue(var351, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var351;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.GEAR_CAN_DEVICE_INFORMATION.getAddress())) {
         DeviceInformationNullable.Builder var792 = DeviceInformationNullable.newBuilder();
         DeviceInformationNullable.Builder $this$decodeJsonPayload_u24lambda_u24386 = var792;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24386);
         DeviceInformationNullable var352 = $this$decodeJsonPayload_u24lambda_u24386.build();
         Intrinsics.checkNotNullExpressionValue(var352, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var352;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.GEAR_PROPERTIES.getAddress())) {
         GearPropertiesNullable.Builder var793 = GearPropertiesNullable.newBuilder();
         GearPropertiesNullable.Builder $this$decodeJsonPayload_u24lambda_u24387 = var793;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24387);
         GearPropertiesNullable var353 = $this$decodeJsonPayload_u24lambda_u24387.build();
         Intrinsics.checkNotNullExpressionValue(var353, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var353;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.HARDWARE_SOFTWARE_VERSION.getAddress())) {
         ShortVersion.Builder var794 = ShortVersion.newBuilder();
         ShortVersion.Builder $this$decodeJsonPayload_u24lambda_u24388 = var794;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24388);
         ShortVersion var354 = $this$decodeJsonPayload_u24lambda_u24388.build();
         Intrinsics.checkNotNullExpressionValue(var354, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var354;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.HARDWARE_VERSION.getAddress())) {
         ShortVersion.Builder var795 = ShortVersion.newBuilder();
         ShortVersion.Builder $this$decodeJsonPayload_u24lambda_u24389 = var795;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24389);
         ShortVersion var355 = $this$decodeJsonPayload_u24lambda_u24389.build();
         Intrinsics.checkNotNullExpressionValue(var355, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var355;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.HEAD_UNIT_AVAILABLE.getAddress())) {
         BooleanMessage.Builder var796 = BooleanMessage.newBuilder();
         BooleanMessage.Builder $this$decodeJsonPayload_u24lambda_u24390 = var796;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24390);
         BooleanMessage var356 = $this$decodeJsonPayload_u24lambda_u24390.build();
         Intrinsics.checkNotNullExpressionValue(var356, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var356;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.HEAD_UNIT_AVAILABLE_AT_SOME_POINT.getAddress())) {
         BooleanMessage.Builder var797 = BooleanMessage.newBuilder();
         BooleanMessage.Builder $this$decodeJsonPayload_u24lambda_u24391 = var797;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24391);
         BooleanMessage var357 = $this$decodeJsonPayload_u24lambda_u24391.build();
         Intrinsics.checkNotNullExpressionValue(var357, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var357;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.HEAD_UNIT_IN_BOOTLOADER_AVAILABLE.getAddress())) {
         BooleanMessage.Builder var798 = BooleanMessage.newBuilder();
         BooleanMessage.Builder $this$decodeJsonPayload_u24lambda_u24392 = var798;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24392);
         BooleanMessage var358 = $this$decodeJsonPayload_u24lambda_u24392.build();
         Intrinsics.checkNotNullExpressionValue(var358, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var358;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.HEAD_UNIT_UDS_IDENTIFICATION_DATA.getAddress())) {
         UdsIdentificationData.Builder var799 = UdsIdentificationData.newBuilder();
         UdsIdentificationData.Builder $this$decodeJsonPayload_u24lambda_u24393 = var799;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24393);
         UdsIdentificationData var359 = $this$decodeJsonPayload_u24lambda_u24393.build();
         Intrinsics.checkNotNullExpressionValue(var359, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var359;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.INSTALL_CONFIGURATION_CONTAINERS.getAddress())) {
         if (isResponse) {
            InstallConfigurationContainersReturnEnumMessage.Builder var800 = InstallConfigurationContainersReturnEnumMessage.newBuilder();
            InstallConfigurationContainersReturnEnumMessage.Builder $this$decodeJsonPayload_u24lambda_u24394 = var800;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24394);
            var10000 = $this$decodeJsonPayload_u24lambda_u24394.build();
         } else {
            var10000 = Empty.newBuilder().build();
         }

         GeneratedMessageV3 var360 = (GeneratedMessageV3) var10000;
         Intrinsics.checkNotNullExpressionValue(var360, "if (isResponse) {\n      \u2026ilder().build()\n        }");
         var10000 = var360;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.INSTALL_SOFTWARE_UPDATE.getAddress())) {
         if (isResponse) {
            InstallSoftwareUpdateReturnEnumMessage.Builder var801 = InstallSoftwareUpdateReturnEnumMessage.newBuilder();
            InstallSoftwareUpdateReturnEnumMessage.Builder $this$decodeJsonPayload_u24lambda_u24395 = var801;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24395);
            var10000 = $this$decodeJsonPayload_u24lambda_u24395.build();
         } else {
            InstallSoftwareUpdateParameters.Builder var802 = InstallSoftwareUpdateParameters.newBuilder();
            InstallSoftwareUpdateParameters.Builder $this$decodeJsonPayload_u24lambda_u24396 = var802;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24396);
            var10000 = $this$decodeJsonPayload_u24lambda_u24396.build();
         }

         GeneratedMessageV3 var361 = (GeneratedMessageV3) var10000;
         Intrinsics.checkNotNullExpressionValue(var361, "if (isResponse) {\n      \u2026his); build() }\n        }");
         var10000 = var361;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.INTERNAL_BATTERY_VOLTAGE.getAddress())) {
         Uint16NormFactor1000Message.Builder var803 = Uint16NormFactor1000Message.newBuilder();
         Uint16NormFactor1000Message.Builder $this$decodeJsonPayload_u24lambda_u24397 = var803;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24397);
         Uint16NormFactor1000Message var362 = $this$decodeJsonPayload_u24lambda_u24397.build();
         Intrinsics.checkNotNullExpressionValue(var362, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var362;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.IS_SAMPLE_SOFTWARE.getAddress())) {
         BooleanMessage.Builder var804 = BooleanMessage.newBuilder();
         BooleanMessage.Builder $this$decodeJsonPayload_u24lambda_u24398 = var804;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24398);
         BooleanMessage var363 = $this$decodeJsonPayload_u24lambda_u24398.build();
         Intrinsics.checkNotNullExpressionValue(var363, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var363;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.KEY_EXCHANGE_PENDING.getAddress())) {
         BooleanMessage.Builder var805 = BooleanMessage.newBuilder();
         BooleanMessage.Builder $this$decodeJsonPayload_u24lambda_u24399 = var805;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24399);
         BooleanMessage var364 = $this$decodeJsonPayload_u24lambda_u24399.build();
         Intrinsics.checkNotNullExpressionValue(var364, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var364;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.LANGUAGE.getAddress())) {
         Language.Builder var806 = Language.newBuilder();
         Language.Builder $this$decodeJsonPayload_u24lambda_u24400 = var806;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24400);
         Language var365 = $this$decodeJsonPayload_u24lambda_u24400.build();
         Intrinsics.checkNotNullExpressionValue(var365, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var365;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.LAST_STORED_TIME_RESET_NONCE.getAddress())) {
         Uint32Message.Builder var807 = Uint32Message.newBuilder();
         Uint32Message.Builder $this$decodeJsonPayload_u24lambda_u24401 = var807;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24401);
         Uint32Message var366 = $this$decodeJsonPayload_u24lambda_u24401.build();
         Intrinsics.checkNotNullExpressionValue(var366, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var366;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.LCD_TEST_MODE.getAddress())) {
         LcdTestModeEnumMessage.Builder var808 = LcdTestModeEnumMessage.newBuilder();
         LcdTestModeEnumMessage.Builder $this$decodeJsonPayload_u24lambda_u24402 = var808;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24402);
         LcdTestModeEnumMessage var367 = $this$decodeJsonPayload_u24lambda_u24402.build();
         Intrinsics.checkNotNullExpressionValue(var367, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var367;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.LED_BRIGHTNESS_CONFIGURATION.getAddress())) {
         BrightnessConfiguration.Builder var809 = BrightnessConfiguration.newBuilder();
         BrightnessConfiguration.Builder $this$decodeJsonPayload_u24lambda_u24403 = var809;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24403);
         BrightnessConfiguration var368 = $this$decodeJsonPayload_u24lambda_u24403.build();
         Intrinsics.checkNotNullExpressionValue(var368, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var368;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.LED_COLORS.getAddress())) {
         ArrayOf8Uint32.Builder var810 = ArrayOf8Uint32.newBuilder();
         ArrayOf8Uint32.Builder $this$decodeJsonPayload_u24lambda_u24404 = var810;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24404);
         ArrayOf8Uint32 var369 = $this$decodeJsonPayload_u24lambda_u24404.build();
         Intrinsics.checkNotNullExpressionValue(var369, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var369;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.LED_TEST_MODE_ENABLED.getAddress())) {
         BooleanMessage.Builder var811 = BooleanMessage.newBuilder();
         BooleanMessage.Builder $this$decodeJsonPayload_u24lambda_u24405 = var811;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24405);
         BooleanMessage var370 = $this$decodeJsonPayload_u24lambda_u24405.build();
         Intrinsics.checkNotNullExpressionValue(var370, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var370;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.LOAD_CONFIGURATION_BACKUP_RECORD.getAddress())) {
         if (isResponse) {
            ConfigurationBackupRecordNullable.Builder var812 = ConfigurationBackupRecordNullable.newBuilder();
            ConfigurationBackupRecordNullable.Builder $this$decodeJsonPayload_u24lambda_u24406 = var812;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24406);
            var10000 = $this$decodeJsonPayload_u24lambda_u24406.build();
         } else {
            Uint8Message.Builder var813 = Uint8Message.newBuilder();
            Uint8Message.Builder $this$decodeJsonPayload_u24lambda_u24407 = var813;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24407);
            var10000 = $this$decodeJsonPayload_u24lambda_u24407.build();
         }

         GeneratedMessageV3 var371 = (GeneratedMessageV3) var10000;
         Intrinsics.checkNotNullExpressionValue(var371, "if (isResponse) {\n      \u2026his); build() }\n        }");
         var10000 = var371;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.LOCAL_TIME_OFFSET.getAddress())) {
         Int32Message.Builder var814 = Int32Message.newBuilder();
         Int32Message.Builder $this$decodeJsonPayload_u24lambda_u24408 = var814;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24408);
         Int32Message var372 = $this$decodeJsonPayload_u24lambda_u24408.build();
         Intrinsics.checkNotNullExpressionValue(var372, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var372;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.MANUFACTURING_DATE.getAddress())) {
         DateDDMMYYYY.Builder var815 = DateDDMMYYYY.newBuilder();
         DateDDMMYYYY.Builder $this$decodeJsonPayload_u24lambda_u24409 = var815;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24409);
         DateDDMMYYYY var373 = $this$decodeJsonPayload_u24lambda_u24409.build();
         Intrinsics.checkNotNullExpressionValue(var373, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var373;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.MAXIMUM_BATTERIES_AVAILABLE_AT_SOME_POINT.getAddress())) {
         Uint8Message.Builder var816 = Uint8Message.newBuilder();
         Uint8Message.Builder $this$decodeJsonPayload_u24lambda_u24410 = var816;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24410);
         Uint8Message var374 = $this$decodeJsonPayload_u24lambda_u24410.build();
         Intrinsics.checkNotNullExpressionValue(var374, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var374;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.OVERWRITE_SOFTWARE_UPDATE_FINALIZE_BEHAVIOUR.getAddress())) {
         if (isResponse) {
            BooleanMessage.Builder var817 = BooleanMessage.newBuilder();
            BooleanMessage.Builder $this$decodeJsonPayload_u24lambda_u24411 = var817;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24411);
            var10000 = $this$decodeJsonPayload_u24lambda_u24411.build();
         } else {
            OverwriteSoftwareUpdateFinalizeBehaviourParameters.Builder var818 = OverwriteSoftwareUpdateFinalizeBehaviourParameters.newBuilder();
            OverwriteSoftwareUpdateFinalizeBehaviourParameters.Builder $this$decodeJsonPayload_u24lambda_u24412 = var818;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24412);
            var10000 = $this$decodeJsonPayload_u24lambda_u24412.build();
         }

         GeneratedMessageV3 var375 = (GeneratedMessageV3) var10000;
         Intrinsics.checkNotNullExpressionValue(var375, "if (isResponse) {\n      \u2026his); build() }\n        }");
         var10000 = var375;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.PART_NUMBER.getAddress())) {
         PartNumber.Builder var819 = PartNumber.newBuilder();
         PartNumber.Builder $this$decodeJsonPayload_u24lambda_u24413 = var819;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24413);
         PartNumber var376 = $this$decodeJsonPayload_u24lambda_u24413.build();
         Intrinsics.checkNotNullExpressionValue(var376, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var376;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.PRESSED_BUTTONS.getAddress())) {
         ListOfButtons.Builder var820 = ListOfButtons.newBuilder();
         ListOfButtons.Builder $this$decodeJsonPayload_u24lambda_u24414 = var820;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24414);
         ListOfButtons var377 = $this$decodeJsonPayload_u24lambda_u24414.build();
         Intrinsics.checkNotNullExpressionValue(var377, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var377;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.PRODUCTION_LINE.getAddress())) {
         ProductionLine.Builder var821 = ProductionLine.newBuilder();
         ProductionLine.Builder $this$decodeJsonPayload_u24lambda_u24415 = var821;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24415);
         ProductionLine var378 = $this$decodeJsonPayload_u24lambda_u24415.build();
         Intrinsics.checkNotNullExpressionValue(var378, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var378;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.PRODUCTION_PLANT_CODE.getAddress())) {
         ProductionPlantCode.Builder var822 = ProductionPlantCode.newBuilder();
         ProductionPlantCode.Builder $this$decodeJsonPayload_u24lambda_u24416 = var822;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24416);
         ProductionPlantCode var379 = $this$decodeJsonPayload_u24lambda_u24416.build();
         Intrinsics.checkNotNullExpressionValue(var379, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var379;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.PRODUCT_CODE.getAddress())) {
         ProductCode.Builder var823 = ProductCode.newBuilder();
         ProductCode.Builder $this$decodeJsonPayload_u24lambda_u24417 = var823;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24417);
         ProductCode var380 = $this$decodeJsonPayload_u24lambda_u24417.build();
         Intrinsics.checkNotNullExpressionValue(var380, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var380;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.PRODUCT_NAME.getAddress())) {
         ProductName.Builder var824 = ProductName.newBuilder();
         ProductName.Builder $this$decodeJsonPayload_u24lambda_u24418 = var824;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24418);
         ProductName var381 = $this$decodeJsonPayload_u24lambda_u24418.build();
         Intrinsics.checkNotNullExpressionValue(var381, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var381;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.REFRESH_SOFTWARE_INSTALLATION_COMPONENT_INFORMATION.getAddress())) {
         if (isResponse) {
            BooleanMessage.Builder var825 = BooleanMessage.newBuilder();
            BooleanMessage.Builder $this$decodeJsonPayload_u24lambda_u24419 = var825;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24419);
            var10000 = $this$decodeJsonPayload_u24lambda_u24419.build();
         } else {
            var10000 = Empty.newBuilder().build();
         }

         GeneratedMessageV3 var382 = (GeneratedMessageV3) var10000;
         Intrinsics.checkNotNullExpressionValue(var382, "if (isResponse) {\n      \u2026ilder().build()\n        }");
         var10000 = var382;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.REFRESH_SOFTWARE_INSTALLATION_COMPONENT_INFORMATION_STATUS.getAddress())) {
         RefreshSoftwareInstallationComponentInformationStatusEnumMessage.Builder var826 = RefreshSoftwareInstallationComponentInformationStatusEnumMessage.newBuilder();
         RefreshSoftwareInstallationComponentInformationStatusEnumMessage.Builder $this$decodeJsonPayload_u24lambda_u24420 = var826;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24420);
         RefreshSoftwareInstallationComponentInformationStatusEnumMessage var383 = $this$decodeJsonPayload_u24lambda_u24420.build();
         Intrinsics.checkNotNullExpressionValue(var383, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var383;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.REMOTE_CONTROL_FEATURE_PROPERTIES_RELEASE1.getAddress())) {
         RemoteControlFeaturePropertiesRelease1.Builder var827 = RemoteControlFeaturePropertiesRelease1.newBuilder();
         RemoteControlFeaturePropertiesRelease1.Builder $this$decodeJsonPayload_u24lambda_u24421 = var827;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24421);
         RemoteControlFeaturePropertiesRelease1 var384 = $this$decodeJsonPayload_u24lambda_u24421.build();
         Intrinsics.checkNotNullExpressionValue(var384, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var384;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.REMOTE_CONTROL_FEATURE_PROPERTIES_RELEASE2.getAddress())) {
         RemoteControlFeaturePropertiesRelease2.Builder var828 = RemoteControlFeaturePropertiesRelease2.newBuilder();
         RemoteControlFeaturePropertiesRelease2.Builder $this$decodeJsonPayload_u24lambda_u24422 = var828;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24422);
         RemoteControlFeaturePropertiesRelease2 var385 = $this$decodeJsonPayload_u24lambda_u24422.build();
         Intrinsics.checkNotNullExpressionValue(var385, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var385;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.REMOTE_CONTROL_FEATURE_PROPERTIES_RELEASE3.getAddress())) {
         RemoteControlFeaturePropertiesRelease3.Builder var829 = RemoteControlFeaturePropertiesRelease3.newBuilder();
         RemoteControlFeaturePropertiesRelease3.Builder $this$decodeJsonPayload_u24lambda_u24423 = var829;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24423);
         RemoteControlFeaturePropertiesRelease3 var386 = $this$decodeJsonPayload_u24lambda_u24423.build();
         Intrinsics.checkNotNullExpressionValue(var386, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var386;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.REMOTE_CONTROL_FEATURE_PROPERTIES_RELEASE4.getAddress())) {
         RemoteControlFeaturePropertiesRelease4.Builder var830 = RemoteControlFeaturePropertiesRelease4.newBuilder();
         RemoteControlFeaturePropertiesRelease4.Builder $this$decodeJsonPayload_u24lambda_u24424 = var830;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24424);
         RemoteControlFeaturePropertiesRelease4 var387 = $this$decodeJsonPayload_u24lambda_u24424.build();
         Intrinsics.checkNotNullExpressionValue(var387, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var387;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.REMOTE_CONTROL_STATIC_FEATURE_PROPERTIES.getAddress())) {
         RemoteControlStaticFeatureProperties.Builder var831 = RemoteControlStaticFeatureProperties.newBuilder();
         RemoteControlStaticFeatureProperties.Builder $this$decodeJsonPayload_u24lambda_u24425 = var831;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24425);
         RemoteControlStaticFeatureProperties var388 = $this$decodeJsonPayload_u24lambda_u24425.build();
         Intrinsics.checkNotNullExpressionValue(var388, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var388;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.ROOT_CERTIFICATE.getAddress())) {
         CertificateNullable.Builder var832 = CertificateNullable.newBuilder();
         CertificateNullable.Builder $this$decodeJsonPayload_u24lambda_u24426 = var832;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24426);
         CertificateNullable var389 = $this$decodeJsonPayload_u24lambda_u24426.build();
         Intrinsics.checkNotNullExpressionValue(var389, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var389;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.SERIAL_NUMBER.getAddress())) {
         SerialNumber.Builder var833 = SerialNumber.newBuilder();
         SerialNumber.Builder $this$decodeJsonPayload_u24lambda_u24427 = var833;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24427);
         SerialNumber var390 = $this$decodeJsonPayload_u24lambda_u24427.build();
         Intrinsics.checkNotNullExpressionValue(var390, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var390;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.SERVICE_DUE.getAddress())) {
         ServiceDue.Builder var834 = ServiceDue.newBuilder();
         ServiceDue.Builder $this$decodeJsonPayload_u24lambda_u24428 = var834;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24428);
         ServiceDue var391 = $this$decodeJsonPayload_u24lambda_u24428.build();
         Intrinsics.checkNotNullExpressionValue(var391, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var391;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.SIMULATE_BUTTON_EVENT.getAddress())) {
         if (isResponse) {
            var10000 = Empty.newBuilder().build();
         } else {
            ButtonEvent.Builder var835 = ButtonEvent.newBuilder();
            ButtonEvent.Builder $this$decodeJsonPayload_u24lambda_u24429 = var835;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24429);
            var10000 = $this$decodeJsonPayload_u24lambda_u24429.build();
         }

         GeneratedMessageV3 var392 = (GeneratedMessageV3) var10000;
         Intrinsics.checkNotNullExpressionValue(var392, "if (isResponse) {\n      \u2026his); build() }\n        }");
         var10000 = var392;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.SI_LA_LED_ENABLED.getAddress())) {
         BooleanMessage.Builder var836 = BooleanMessage.newBuilder();
         BooleanMessage.Builder $this$decodeJsonPayload_u24lambda_u24430 = var836;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24430);
         BooleanMessage var393 = $this$decodeJsonPayload_u24lambda_u24430.build();
         Intrinsics.checkNotNullExpressionValue(var393, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var393;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.SOFTWARE_INSTALLATION_STATE_PRECONDITIONS_STATE.getAddress())) {
         Uint16Message.Builder var837 = Uint16Message.newBuilder();
         Uint16Message.Builder $this$decodeJsonPayload_u24lambda_u24431 = var837;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24431);
         Uint16Message var394 = $this$decodeJsonPayload_u24lambda_u24431.build();
         Intrinsics.checkNotNullExpressionValue(var394, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var394;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.SOFTWARE_INSTALLATION_STATE_REQUESTED.getAddress())) {
         BooleanMessage.Builder var838 = BooleanMessage.newBuilder();
         BooleanMessage.Builder $this$decodeJsonPayload_u24lambda_u24432 = var838;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24432);
         BooleanMessage var395 = $this$decodeJsonPayload_u24lambda_u24432.build();
         Intrinsics.checkNotNullExpressionValue(var395, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var395;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.SOFTWARE_UPDATE_AVAILABLE_FOR_INSTALLATION.getAddress())) {
         SoftwareUpdateAvailableForInstallationEnumMessage.Builder var839 = SoftwareUpdateAvailableForInstallationEnumMessage.newBuilder();
         SoftwareUpdateAvailableForInstallationEnumMessage.Builder $this$decodeJsonPayload_u24lambda_u24433 = var839;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24433);
         SoftwareUpdateAvailableForInstallationEnumMessage var396 = $this$decodeJsonPayload_u24lambda_u24433.build();
         Intrinsics.checkNotNullExpressionValue(var396, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var396;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.SOFTWARE_UPDATE_DOWNLOADS_FINISHED.getAddress())) {
         DownloadStatusEnumMessage.Builder var840 = DownloadStatusEnumMessage.newBuilder();
         DownloadStatusEnumMessage.Builder $this$decodeJsonPayload_u24lambda_u24434 = var840;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24434);
         DownloadStatusEnumMessage var397 = $this$decodeJsonPayload_u24lambda_u24434.build();
         Intrinsics.checkNotNullExpressionValue(var397, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var397;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.SOFTWARE_UPDATE_STATUS.getAddress())) {
         SoftwareUpdateStatus.Builder var841 = SoftwareUpdateStatus.newBuilder();
         SoftwareUpdateStatus.Builder $this$decodeJsonPayload_u24lambda_u24435 = var841;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24435);
         SoftwareUpdateStatus var398 = $this$decodeJsonPayload_u24lambda_u24435.build();
         Intrinsics.checkNotNullExpressionValue(var398, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var398;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.SOFTWARE_VERSION.getAddress())) {
         SoftwareVersion.Builder var842 = SoftwareVersion.newBuilder();
         SoftwareVersion.Builder $this$decodeJsonPayload_u24lambda_u24436 = var842;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24436);
         SoftwareVersion var399 = $this$decodeJsonPayload_u24lambda_u24436.build();
         Intrinsics.checkNotNullExpressionValue(var399, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var399;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.STORE_CONFIGURATION_BACKUP_RECORD.getAddress())) {
         if (isResponse) {
            BooleanMessage.Builder var843 = BooleanMessage.newBuilder();
            BooleanMessage.Builder $this$decodeJsonPayload_u24lambda_u24437 = var843;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24437);
            var10000 = $this$decodeJsonPayload_u24lambda_u24437.build();
         } else {
            StoreConfigurationBackupRecordParameters.Builder var844 = StoreConfigurationBackupRecordParameters.newBuilder();
            StoreConfigurationBackupRecordParameters.Builder $this$decodeJsonPayload_u24lambda_u24438 = var844;
            parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24438);
            var10000 = $this$decodeJsonPayload_u24lambda_u24438.build();
         }

         GeneratedMessageV3 var400 = (GeneratedMessageV3) var10000;
         Intrinsics.checkNotNullExpressionValue(var400, "if (isResponse) {\n      \u2026his); build() }\n        }");
         var10000 = var400;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.SYSTEM_LOCKED.getAddress())) {
         BooleanMessage.Builder var845 = BooleanMessage.newBuilder();
         BooleanMessage.Builder $this$decodeJsonPayload_u24lambda_u24439 = var845;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24439);
         BooleanMessage var401 = $this$decodeJsonPayload_u24lambda_u24439.build();
         Intrinsics.checkNotNullExpressionValue(var401, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var401;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.SYSTEM_LOCK_FEATURE_ENABLED.getAddress())) {
         BooleanMessage.Builder var846 = BooleanMessage.newBuilder();
         BooleanMessage.Builder $this$decodeJsonPayload_u24lambda_u24440 = var846;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24440);
         BooleanMessage var402 = $this$decodeJsonPayload_u24lambda_u24440.build();
         Intrinsics.checkNotNullExpressionValue(var402, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var402;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.TIME.getAddress())) {
         Timestamp.Builder var847 = Timestamp.newBuilder();
         Timestamp.Builder $this$decodeJsonPayload_u24lambda_u24441 = var847;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24441);
         Timestamp var403 = $this$decodeJsonPayload_u24lambda_u24441.build();
         Intrinsics.checkNotNullExpressionValue(var403, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var403;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.TIME_FORMAT.getAddress())) {
         TimeFormatEnumMessage.Builder var848 = TimeFormatEnumMessage.newBuilder();
         TimeFormatEnumMessage.Builder $this$decodeJsonPayload_u24lambda_u24442 = var848;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24442);
         TimeFormatEnumMessage var404 = $this$decodeJsonPayload_u24lambda_u24442.build();
         Intrinsics.checkNotNullExpressionValue(var404, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var404;
      } else if (Intrinsics.areEqual(var4, RemoteControlAddresses.TIME_ZONE.getAddress())) {
         TimeZone.Builder var849 = TimeZone.newBuilder();
         TimeZone.Builder $this$decodeJsonPayload_u24lambda_u24443 = var849;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24443);
         TimeZone var405 = $this$decodeJsonPayload_u24lambda_u24443.build();
         Intrinsics.checkNotNullExpressionValue(var405, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var405;
      } else {
         if (!Intrinsics.areEqual(var4, RemoteControlAddresses.UNITS.getAddress())) {
            throw new UnsupportedOperationException("Decoding of datapoint " + address + " is not supported yet.");
         }

         UnitEnumMessage.Builder var850 = UnitEnumMessage.newBuilder();
         UnitEnumMessage.Builder $this$decodeJsonPayload_u24lambda_u24444 = var850;
         parser.merge(payload, $this$decodeJsonPayload_u24lambda_u24444);
         UnitEnumMessage var406 = $this$decodeJsonPayload_u24lambda_u24444.build();
         Intrinsics.checkNotNullExpressionValue(var406, "newBuilder().run { parse\u2026payload, this); build() }");
         var10000 = var406;
      }

      return var10000;
      } catch (InvalidProtocolBufferException $e) {
         throw PayloadKt.<RuntimeException>sneakyThrow($e);
      }
   }
}
