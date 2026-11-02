package com.bosch.ebike.diagnostic.feature.diagnostic.detail;

import com.bosch.ebike.bes3.messagebus.ComponentLockConfiguration;
import com.bosch.ebike.bes3.messagebus.DriveUnitFeaturePropertiesRelease1;
import com.bosch.ebike.bes3.messagebus.OemSpeedSourceConfiguration;
import com.bosch.ebike.bes3.messagebus.RemoteControlFeaturePropertiesRelease2;
import com.bosch.ebike.bes3.messagebus.Timestamp;
import com.bosch.ebike.bes3.messagebus.TransportationModeConfiguration;
import com.bosch.ebike.bes3.messagebus.MultiPurposePortConfigurationEnumType.MultiPurposePortConfigurationEnum;
import com.bosch.ebike.bes3.messagebus.SpeedSourceConfigurationEnumType.SpeedSourceConfigurationEnum;
import com.bosch.ebike.bes3.messagebus.StartAssistModePositionEnumType.StartAssistModePositionEnum;
import com.bosch.ebike.bes3.messagebus.TestResultEnumType.TestResultEnum;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.MaximumMotorTorque;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.connectmodule.AlarmFeatureSetting;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.connectmodule.InternalBatteryStatus;
import com.bosch.ebike.diagnostic.data.AbsWssTestStatus;
import com.bosch.ebike.diagnostic.data.BikeTimeFormat;
import com.bosch.ebike.diagnostic.data.BikeUnits;
import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetailId;
import com.bosch.ebike.diagnostic.feature.common.detail.NamedDetailId;
import com.bosch.ebike.diagnostic.feature.common.detail.NamedDetailId.DefaultImpls;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.Bes3MultiPurposePortConfiguration;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.Bes3OemPortConfiguration;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2AbsSynchronizationStatus;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2BduLightOutput;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2BuiLanguage;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2BuiPurionBatteryChargeState;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2GearboxType;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2ModelYear;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2VendorId;
import com.google.common.reflect.TypeToken;
import com.vdurmont.semver4j.Semver;
import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.UByte;
import kotlin.UShort;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u00d5\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0003\b\u0091\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u00a6\u0001\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u007f\u0080\u0001\u0081\u0001\u0082\u0001\u0083\u0001\u0084\u0001\u0085\u0001\u0086\u0001\u0087\u0001\u0088\u0001\u0089\u0001\u008a\u0001\u008b\u0001\u008c\u0001\u008d\u0001\u008e\u0001\u008f\u0001\u0090\u0001\u0091\u0001\u0092\u0001\u0093\u0001\u0094\u0001\u0095\u0001\u0096\u0001B\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u009e\u0002\u0097\u0001\u0098\u0001\u0099\u0001\u009a\u0001\u009b\u0001\u009c\u0001\u009d\u0001\u009e\u0001\u009f\u0001\u00a0\u0001\u00a1\u0001\u00a2\u0001\u00a3\u0001\u00a4\u0001\u00a5\u0001\u00a6\u0001\u00a7\u0001\u00a8\u0001\u00a9\u0001\u00aa\u0001\u00ab\u0001\u00ac\u0001\u00ad\u0001\u00ae\u0001\u00af\u0001\u00b0\u0001\u00b1\u0001\u00b2\u0001\u00b3\u0001\u00b4\u0001\u00b5\u0001\u00b6\u0001\u00b7\u0001\u00b8\u0001\u00b9\u0001\u00ba\u0001\u00bb\u0001\u00bc\u0001\u00bd\u0001\u00be\u0001\u00bf\u0001\u00c0\u0001\u00c1\u0001\u00c2\u0001\u00c3\u0001\u00c4\u0001\u00c5\u0001\u00c6\u0001\u00c7\u0001\u00c8\u0001\u00c9\u0001\u00ca\u0001\u00cb\u0001\u00cc\u0001\u00cd\u0001\u00ce\u0001\u00cf\u0001\u00d0\u0001\u00d1\u0001\u00d2\u0001\u00d3\u0001\u00d4\u0001\u00d5\u0001\u00d6\u0001\u00d7\u0001\u00d8\u0001\u00d9\u0001\u00da\u0001\u00db\u0001\u00dc\u0001\u00dd\u0001\u00de\u0001\u00df\u0001\u00e0\u0001\u00e1\u0001\u00e2\u0001\u00e3\u0001\u00e4\u0001\u00e5\u0001\u00e6\u0001\u00e7\u0001\u00e8\u0001\u00e9\u0001\u00ea\u0001\u00eb\u0001\u00ec\u0001\u00ed\u0001\u00ee\u0001\u00ef\u0001\u00f0\u0001\u00f1\u0001\u00f2\u0001\u00f3\u0001\u00f4\u0001\u00f5\u0001\u00f6\u0001\u00f7\u0001\u00f8\u0001\u00f9\u0001\u00fa\u0001\u00fb\u0001\u00fc\u0001\u00fd\u0001\u00fe\u0001\u00ff\u0001\u0080\u0002\u0081\u0002\u0082\u0002\u0083\u0002\u0084\u0002\u0085\u0002\u0086\u0002\u0087\u0002\u0088\u0002\u0089\u0002\u008a\u0002\u008b\u0002\u008c\u0002\u008d\u0002\u008e\u0002\u008f\u0002\u0090\u0002\u0091\u0002\u0092\u0002\u0093\u0002\u0094\u0002\u0095\u0002\u0096\u0002\u0097\u0002\u0098\u0002\u0099\u0002\u009a\u0002\u009b\u0002\u009c\u0002\u009d\u0002\u009e\u0002\u009f\u0002\u00a0\u0002\u00a1\u0002\u00a2\u0002\u00a3\u0002\u00a4\u0002\u00a5\u0002\u00a8\u0006\u00a6\u0002",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
         "T",
         "Lcom/bosch/ebike/diagnostic/feature/common/detail/NamedDetailId;",
         "()V",
         "type",
         "Lcom/google/common/reflect/TypeToken;",
         "getType",
         "()Lcom/google/common/reflect/TypeToken;",
         "AbsBrakeDiskSizeFront",
         "AbsBrakeFoundationFront",
         "AbsBrakeHoseLengthFromCaliper",
         "AbsBrakeHoseLengthFromMasterCylinder",
         "AbsCalibrationType",
         "AbsHardwareVersion",
         "AbsManufactureDate",
         "AbsMode",
         "AbsNumberOfSoftwareUpdates",
         "AbsPartNumberHydraulicUnit",
         "AbsPartNumberKit",
         "AbsReleasedAfterAssembly",
         "AbsSerialNumber",
         "AbsSoftwareVersion",
         "AbsSynchronizationStatus",
         "AbsVariantChecksum",
         "AbsVariantId",
         "ApplicationGearshiftId",
         "ApplicationGearshiftName",
         "ApplicationId",
         "ApplicationProductId",
         "ApplicationProductName",
         "ApplicationRegioSpeedId",
         "ApplicationRegioSpeedName",
         "AutoDownShift",
         "AutoGearEnabled",
         "BackendSoftwareVersion",
         "BatteryCode",
         "BatteryKeyLockNumber",
         "BcmAlarmFeatureEnabledConfiguration",
         "BcmAlarmFeatureSettingsMotionAlarm",
         "BcmAlarmFeatureSettingsSignificantMotionAlarm",
         "BcmBatteryStatus",
         "BcmBatteryVoltage",
         "BcmLatestGnssTimestamp",
         "BcmShippingMode",
         "BcmTransportationModeConfiguration",
         "BduComponentLockNonce",
         "BduFeaturePropertiesRelease1",
         "BduLockFeatureEnabled",
         "BduLocked",
         "BduMaximumMotorTorque",
         "BduSystemId",
         "Bes2BikeCategory",
         "Bes2BikeLightConfiguration",
         "Bes2Language",
         "Bes3BikeCategory",
         "Bes3BikeLightConfiguration",
         "BikeLightAvailable",
         "BikeLightConfigurableIbd",
         "BikeLightOutput",
         "BikeLightPower",
         "BleBatteryCharge",
         "BleComponentId",
         "BleMacAddress",
         "BleSignalStrength",
         "BleVendorId",
         "BrcBatterySoc",
         "BrcFeaturePropertiesRelease2",
         "BrcSystemId",
         "BrcTime",
         "ComponentType",
         "ConnectModuleReady",
         "DefaultGear",
         "DeliveredAhOverLifetime",
         "DeliveredWhOverLifetime",
         "DriveOffEnabled",
         "DurationInThermalProtection",
         "EbikeDisablerFunction",
         "EbikeRecoveryIdentifier",
         "FrontWheelCircumference",
         "FrontWheelSpeedSensorAssemblyTest",
         "FrontendSoftwareVersion",
         "GearboxHwVersion",
         "GearboxProductId",
         "GearboxSerialNumber",
         "GearboxSwVersion",
         "GearboxType",
         "GearboxVendorId",
         "HardwareVersionStr",
         "HighPowerPortActive",
         "HighPowerPortConfigurableByIbd",
         "Language",
         "LowPowerPortActive",
         "LowPowerPortConfigurableByIbd",
         "ManufacturerName",
         "ManufacturingDateUnformatted",
         "MapSoftwareVersion",
         "MaxAssistanceSpeed",
         "MaxSpeed",
         "MaximumChargingCurrent",
         "MaximumGearRatio",
         "MaximumPackTemperature",
         "MinimumCellVoltage",
         "MinimumGearRatio",
         "MinimumPackTemperature",
         "ModelYear",
         "ModemFirmwareVersion",
         "MultiPurposePortConfigurableByIbd",
         "MultiPurposePowerPort",
         "NumberOfAbsControls",
         "NumberOfChargeCycles",
         "NumberOfFrontWheelSlipEvents",
         "NumberOfGears",
         "NumberOfRearWheelLiftEvents",
         "NyonBatteryChargeValue",
         "OemBikeId",
         "OemBikeModelId",
         "OemBrandName",
         "OemFreeTextField",
         "OemManufacturingDate",
         "OemManufacturingLine",
         "OemManufacturingLocation",
         "PresentCellTemperature",
         "PresentCellVoltage",
         "PrimarySpeedSource",
         "PurionBatteryChargeState",
         "RangeExtenderReady",
         "RearWheelCircumferenceChecksum",
         "RearWheelCircumferenceOem",
         "RearWheelCircumferenceUser",
         "RearWheelSpeedSensorAssemblyTest",
         "SecondarySpeedSource",
         "SoftwareVersionStr",
         "StartupAssistModeConfiguration",
         "StateOfChargeBbp",
         "StatusDisablerFunction",
         "SystemId",
         "SystemLockFeatureEnabled",
         "SystemLocked",
         "Time",
         "TimeFormat",
         "TimeZone",
         "TripDistance",
         "TripTime",
         "TuningFlag",
         "Units",
         "WalkAssistConfigurableIbd",
         "WalkAssistEnabledIbd",
         "WalkAssistanceMaxSpeed",
         "WrappedHardwareDetailId",
         "WssTestStatusBack",
         "WssTestStatusFront",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$AbsBrakeDiskSizeFront;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$AbsBrakeFoundationFront;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$AbsBrakeHoseLengthFromCaliper;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$AbsBrakeHoseLengthFromMasterCylinder;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$AbsCalibrationType;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$AbsHardwareVersion;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$AbsManufactureDate;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$AbsMode;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$AbsNumberOfSoftwareUpdates;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$AbsPartNumberHydraulicUnit;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$AbsPartNumberKit;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$AbsReleasedAfterAssembly;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$AbsSerialNumber;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$AbsSoftwareVersion;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$AbsSynchronizationStatus;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$AbsVariantChecksum;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$AbsVariantId;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$ApplicationGearshiftId;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$ApplicationGearshiftName;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$ApplicationId;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$ApplicationProductId;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$ApplicationProductName;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$ApplicationRegioSpeedId;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$ApplicationRegioSpeedName;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$AutoDownShift;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$AutoGearEnabled;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$BackendSoftwareVersion;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$BatteryCode;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$BatteryKeyLockNumber;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$BcmAlarmFeatureEnabledConfiguration;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$BcmAlarmFeatureSettingsMotionAlarm;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$BcmAlarmFeatureSettingsSignificantMotionAlarm;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$BcmBatteryStatus;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$BcmBatteryVoltage;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$BcmLatestGnssTimestamp;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$BcmShippingMode;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$BcmTransportationModeConfiguration;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$BduComponentLockNonce;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$BduFeaturePropertiesRelease1;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$BduLockFeatureEnabled;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$BduLocked;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$BduMaximumMotorTorque;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$BduSystemId;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$Bes2BikeCategory;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$Bes2BikeLightConfiguration;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$Bes2Language;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$Bes3BikeCategory;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$Bes3BikeLightConfiguration;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$BikeLightAvailable;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$BikeLightConfigurableIbd;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$BikeLightOutput;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$BikeLightPower;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$BleBatteryCharge;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$BleComponentId;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$BleMacAddress;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$BleSignalStrength;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$BleVendorId;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$BrcBatterySoc;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$BrcFeaturePropertiesRelease2;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$BrcSystemId;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$BrcTime;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$ComponentType;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$ConnectModuleReady;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$DefaultGear;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$DeliveredAhOverLifetime;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$DeliveredWhOverLifetime;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$DriveOffEnabled;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$DurationInThermalProtection;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$EbikeDisablerFunction;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$EbikeRecoveryIdentifier;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$FrontWheelCircumference;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$FrontWheelSpeedSensorAssemblyTest;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$FrontendSoftwareVersion;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$GearboxHwVersion;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$GearboxProductId;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$GearboxSerialNumber;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$GearboxSwVersion;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$GearboxType;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$GearboxVendorId;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$HardwareVersionStr;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$HighPowerPortActive;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$HighPowerPortConfigurableByIbd;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$Language;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$LowPowerPortActive;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$LowPowerPortConfigurableByIbd;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$ManufacturerName;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$ManufacturingDateUnformatted;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$MapSoftwareVersion;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$MaxAssistanceSpeed;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$MaxSpeed;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$MaximumChargingCurrent;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$MaximumGearRatio;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$MaximumPackTemperature;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$MinimumCellVoltage;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$MinimumGearRatio;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$MinimumPackTemperature;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$ModelYear;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$ModemFirmwareVersion;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$MultiPurposePortConfigurableByIbd;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$MultiPurposePowerPort;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$NumberOfAbsControls;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$NumberOfChargeCycles;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$NumberOfFrontWheelSlipEvents;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$NumberOfGears;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$NumberOfRearWheelLiftEvents;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$NyonBatteryChargeValue;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$OemBikeId;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$OemBikeModelId;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$OemBrandName;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$OemFreeTextField;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$OemManufacturingDate;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$OemManufacturingLine;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$OemManufacturingLocation;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$PresentCellTemperature;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$PresentCellVoltage;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$PrimarySpeedSource;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$PurionBatteryChargeState;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$RangeExtenderReady;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$RearWheelCircumferenceChecksum;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$RearWheelCircumferenceOem;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$RearWheelCircumferenceUser;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$RearWheelSpeedSensorAssemblyTest;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$SecondarySpeedSource;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$SoftwareVersionStr;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$StartupAssistModeConfiguration;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$StateOfChargeBbp;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$StatusDisablerFunction;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$SystemId;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$SystemLockFeatureEnabled;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$SystemLocked;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$Time;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$TimeFormat;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$TimeZone;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$TripDistance;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$TripTime;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$TuningFlag;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$Units;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$WalkAssistConfigurableIbd;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$WalkAssistEnabledIbd;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$WalkAssistanceMaxSpeed;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$WrappedHardwareDetailId;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$WssTestStatusBack;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$WssTestStatusFront;",
         "bdp-feature"
   }
)
public abstract sealed class DiagnosticDetailId<T>
   implements NamedDetailId
   permits DiagnosticDetailId.AbsBrakeDiskSizeFront,
   DiagnosticDetailId.AbsBrakeFoundationFront,
   DiagnosticDetailId.AbsBrakeHoseLengthFromCaliper,
   DiagnosticDetailId.AbsBrakeHoseLengthFromMasterCylinder,
   DiagnosticDetailId.AbsCalibrationType,
   DiagnosticDetailId.AbsHardwareVersion,
   DiagnosticDetailId.AbsManufactureDate,
   DiagnosticDetailId.AbsMode,
   DiagnosticDetailId.AbsNumberOfSoftwareUpdates,
   DiagnosticDetailId.AbsPartNumberHydraulicUnit,
   DiagnosticDetailId.AbsPartNumberKit,
   DiagnosticDetailId.AbsReleasedAfterAssembly,
   DiagnosticDetailId.AbsSerialNumber,
   DiagnosticDetailId.AbsSoftwareVersion,
   DiagnosticDetailId.AbsSynchronizationStatus,
   DiagnosticDetailId.AbsVariantChecksum,
   DiagnosticDetailId.AbsVariantId,
   DiagnosticDetailId.ApplicationGearshiftId,
   DiagnosticDetailId.ApplicationGearshiftName,
   DiagnosticDetailId.ApplicationId,
   DiagnosticDetailId.ApplicationProductId,
   DiagnosticDetailId.ApplicationProductName,
   DiagnosticDetailId.ApplicationRegioSpeedId,
   DiagnosticDetailId.ApplicationRegioSpeedName,
   DiagnosticDetailId.AutoDownShift,
   DiagnosticDetailId.AutoGearEnabled,
   DiagnosticDetailId.BackendSoftwareVersion,
   DiagnosticDetailId.BatteryCode,
   DiagnosticDetailId.BatteryKeyLockNumber,
   DiagnosticDetailId.BcmAlarmFeatureEnabledConfiguration,
   DiagnosticDetailId.BcmAlarmFeatureSettingsMotionAlarm,
   DiagnosticDetailId.BcmAlarmFeatureSettingsSignificantMotionAlarm,
   DiagnosticDetailId.BcmBatteryStatus,
   DiagnosticDetailId.BcmBatteryVoltage,
   DiagnosticDetailId.BcmLatestGnssTimestamp,
   DiagnosticDetailId.BcmShippingMode,
   DiagnosticDetailId.BcmTransportationModeConfiguration,
   DiagnosticDetailId.BduComponentLockNonce,
   DiagnosticDetailId.BduFeaturePropertiesRelease1,
   DiagnosticDetailId.BduLockFeatureEnabled,
   DiagnosticDetailId.BduLocked,
   DiagnosticDetailId.BduMaximumMotorTorque,
   DiagnosticDetailId.BduSystemId,
   DiagnosticDetailId.Bes2BikeCategory,
   DiagnosticDetailId.Bes2BikeLightConfiguration,
   DiagnosticDetailId.Bes2Language,
   DiagnosticDetailId.Bes3BikeCategory,
   DiagnosticDetailId.Bes3BikeLightConfiguration,
   DiagnosticDetailId.BikeLightAvailable,
   DiagnosticDetailId.BikeLightConfigurableIbd,
   DiagnosticDetailId.BikeLightOutput,
   DiagnosticDetailId.BikeLightPower,
   DiagnosticDetailId.BleBatteryCharge,
   DiagnosticDetailId.BleComponentId,
   DiagnosticDetailId.BleMacAddress,
   DiagnosticDetailId.BleSignalStrength,
   DiagnosticDetailId.BleVendorId,
   DiagnosticDetailId.BrcBatterySoc,
   DiagnosticDetailId.BrcFeaturePropertiesRelease2,
   DiagnosticDetailId.BrcSystemId,
   DiagnosticDetailId.BrcTime,
   DiagnosticDetailId.ComponentType,
   DiagnosticDetailId.ConnectModuleReady,
   DiagnosticDetailId.DefaultGear,
   DiagnosticDetailId.DeliveredAhOverLifetime,
   DiagnosticDetailId.DeliveredWhOverLifetime,
   DiagnosticDetailId.DriveOffEnabled,
   DiagnosticDetailId.DurationInThermalProtection,
   DiagnosticDetailId.EbikeDisablerFunction,
   DiagnosticDetailId.EbikeRecoveryIdentifier,
   DiagnosticDetailId.FrontWheelCircumference,
   DiagnosticDetailId.FrontWheelSpeedSensorAssemblyTest,
   DiagnosticDetailId.FrontendSoftwareVersion,
   DiagnosticDetailId.GearboxHwVersion,
   DiagnosticDetailId.GearboxProductId,
   DiagnosticDetailId.GearboxSerialNumber,
   DiagnosticDetailId.GearboxSwVersion,
   DiagnosticDetailId.GearboxType,
   DiagnosticDetailId.GearboxVendorId,
   DiagnosticDetailId.HardwareVersionStr,
   DiagnosticDetailId.HighPowerPortActive,
   DiagnosticDetailId.HighPowerPortConfigurableByIbd,
   DiagnosticDetailId.Language,
   DiagnosticDetailId.LowPowerPortActive,
   DiagnosticDetailId.LowPowerPortConfigurableByIbd,
   DiagnosticDetailId.ManufacturerName,
   DiagnosticDetailId.ManufacturingDateUnformatted,
   DiagnosticDetailId.MapSoftwareVersion,
   DiagnosticDetailId.MaxAssistanceSpeed,
   DiagnosticDetailId.MaxSpeed,
   DiagnosticDetailId.MaximumChargingCurrent,
   DiagnosticDetailId.MaximumGearRatio,
   DiagnosticDetailId.MaximumPackTemperature,
   DiagnosticDetailId.MinimumCellVoltage,
   DiagnosticDetailId.MinimumGearRatio,
   DiagnosticDetailId.MinimumPackTemperature,
   DiagnosticDetailId.ModelYear,
   DiagnosticDetailId.ModemFirmwareVersion,
   DiagnosticDetailId.MultiPurposePortConfigurableByIbd,
   DiagnosticDetailId.MultiPurposePowerPort,
   DiagnosticDetailId.NumberOfAbsControls,
   DiagnosticDetailId.NumberOfChargeCycles,
   DiagnosticDetailId.NumberOfFrontWheelSlipEvents,
   DiagnosticDetailId.NumberOfGears,
   DiagnosticDetailId.NumberOfRearWheelLiftEvents,
   DiagnosticDetailId.NyonBatteryChargeValue,
   DiagnosticDetailId.OemBikeId,
   DiagnosticDetailId.OemBikeModelId,
   DiagnosticDetailId.OemBrandName,
   DiagnosticDetailId.OemFreeTextField,
   DiagnosticDetailId.OemManufacturingDate,
   DiagnosticDetailId.OemManufacturingLine,
   DiagnosticDetailId.OemManufacturingLocation,
   DiagnosticDetailId.PresentCellTemperature,
   DiagnosticDetailId.PresentCellVoltage,
   DiagnosticDetailId.PrimarySpeedSource,
   DiagnosticDetailId.PurionBatteryChargeState,
   DiagnosticDetailId.RangeExtenderReady,
   DiagnosticDetailId.RearWheelCircumferenceChecksum,
   DiagnosticDetailId.RearWheelCircumferenceOem,
   DiagnosticDetailId.RearWheelCircumferenceUser,
   DiagnosticDetailId.RearWheelSpeedSensorAssemblyTest,
   DiagnosticDetailId.SecondarySpeedSource,
   DiagnosticDetailId.SoftwareVersionStr,
   DiagnosticDetailId.StartupAssistModeConfiguration,
   DiagnosticDetailId.StateOfChargeBbp,
   DiagnosticDetailId.StatusDisablerFunction,
   DiagnosticDetailId.SystemId,
   DiagnosticDetailId.SystemLockFeatureEnabled,
   DiagnosticDetailId.SystemLocked,
   DiagnosticDetailId.Time,
   DiagnosticDetailId.TimeFormat,
   DiagnosticDetailId.TimeZone,
   DiagnosticDetailId.TripDistance,
   DiagnosticDetailId.TripTime,
   DiagnosticDetailId.TuningFlag,
   DiagnosticDetailId.Units,
   DiagnosticDetailId.WalkAssistConfigurableIbd,
   DiagnosticDetailId.WalkAssistEnabledIbd,
   DiagnosticDetailId.WalkAssistanceMaxSpeed,
   DiagnosticDetailId.WrappedHardwareDetailId,
   DiagnosticDetailId.WssTestStatusBack,
   DiagnosticDetailId.WssTestStatusFront {
   @NotNull
   private final TypeToken<T> type;

   private DiagnosticDetailId() {
      Class thisClass = this.getClass();
      this.type = new DiagnosticDetailId.type$1<>(thisClass);
   }

   @NotNull
   public final TypeToken<T> getType() {
      return this.type;
   }

   @NotNull
   @Override
   public String getName() {
      return DefaultImpls.getName(this);
   }

   public DiagnosticDetailId(DefaultConstructorMarker $constructor_marker) {
      this();
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$AbsBrakeDiskSizeFront;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class AbsBrakeDiskSizeFront extends DiagnosticDetailId<Integer> {
      @NotNull
      public static final DiagnosticDetailId.AbsBrakeDiskSizeFront INSTANCE = new DiagnosticDetailId.AbsBrakeDiskSizeFront();

      private AbsBrakeDiskSizeFront() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$AbsBrakeFoundationFront;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class AbsBrakeFoundationFront extends DiagnosticDetailId<String> {
      @NotNull
      public static final DiagnosticDetailId.AbsBrakeFoundationFront INSTANCE = new DiagnosticDetailId.AbsBrakeFoundationFront();

      private AbsBrakeFoundationFront() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$AbsBrakeHoseLengthFromCaliper;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class AbsBrakeHoseLengthFromCaliper extends DiagnosticDetailId<Integer> {
      @NotNull
      public static final DiagnosticDetailId.AbsBrakeHoseLengthFromCaliper INSTANCE = new DiagnosticDetailId.AbsBrakeHoseLengthFromCaliper();

      private AbsBrakeHoseLengthFromCaliper() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$AbsBrakeHoseLengthFromMasterCylinder;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class AbsBrakeHoseLengthFromMasterCylinder extends DiagnosticDetailId<Integer> {
      @NotNull
      public static final DiagnosticDetailId.AbsBrakeHoseLengthFromMasterCylinder INSTANCE = new DiagnosticDetailId.AbsBrakeHoseLengthFromMasterCylinder();

      private AbsBrakeHoseLengthFromMasterCylinder() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$AbsCalibrationType;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class AbsCalibrationType extends DiagnosticDetailId<String> {
      @NotNull
      public static final DiagnosticDetailId.AbsCalibrationType INSTANCE = new DiagnosticDetailId.AbsCalibrationType();

      private AbsCalibrationType() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$AbsHardwareVersion;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "Lcom/vdurmont/semver4j/Semver;",
            "()V",
            "bdp-feature"
      }
   )
   public static final class AbsHardwareVersion extends DiagnosticDetailId<Semver> {
      @NotNull
      public static final DiagnosticDetailId.AbsHardwareVersion INSTANCE = new DiagnosticDetailId.AbsHardwareVersion();

      private AbsHardwareVersion() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$AbsManufactureDate;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "Ljava/time/LocalDate;",
            "()V",
            "bdp-feature"
      }
   )
   public static final class AbsManufactureDate extends DiagnosticDetailId<LocalDate> {
      @NotNull
      public static final DiagnosticDetailId.AbsManufactureDate INSTANCE = new DiagnosticDetailId.AbsManufactureDate();

      private AbsManufactureDate() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$AbsMode;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class AbsMode extends DiagnosticDetailId<String> {
      @NotNull
      public static final DiagnosticDetailId.AbsMode INSTANCE = new DiagnosticDetailId.AbsMode();

      private AbsMode() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$AbsNumberOfSoftwareUpdates;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class AbsNumberOfSoftwareUpdates extends DiagnosticDetailId<Integer> {
      @NotNull
      public static final DiagnosticDetailId.AbsNumberOfSoftwareUpdates INSTANCE = new DiagnosticDetailId.AbsNumberOfSoftwareUpdates();

      private AbsNumberOfSoftwareUpdates() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$AbsPartNumberHydraulicUnit;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class AbsPartNumberHydraulicUnit extends DiagnosticDetailId<String> {
      @NotNull
      public static final DiagnosticDetailId.AbsPartNumberHydraulicUnit INSTANCE = new DiagnosticDetailId.AbsPartNumberHydraulicUnit();

      private AbsPartNumberHydraulicUnit() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$AbsPartNumberKit;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class AbsPartNumberKit extends DiagnosticDetailId<String> {
      @NotNull
      public static final DiagnosticDetailId.AbsPartNumberKit INSTANCE = new DiagnosticDetailId.AbsPartNumberKit();

      private AbsPartNumberKit() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$AbsReleasedAfterAssembly;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class AbsReleasedAfterAssembly extends DiagnosticDetailId<Boolean> {
      @NotNull
      public static final DiagnosticDetailId.AbsReleasedAfterAssembly INSTANCE = new DiagnosticDetailId.AbsReleasedAfterAssembly();

      private AbsReleasedAfterAssembly() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$AbsSerialNumber;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class AbsSerialNumber extends DiagnosticDetailId<String> {
      @NotNull
      public static final DiagnosticDetailId.AbsSerialNumber INSTANCE = new DiagnosticDetailId.AbsSerialNumber();

      private AbsSerialNumber() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$AbsSoftwareVersion;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "Lcom/vdurmont/semver4j/Semver;",
            "()V",
            "bdp-feature"
      }
   )
   public static final class AbsSoftwareVersion extends DiagnosticDetailId<Semver> {
      @NotNull
      public static final DiagnosticDetailId.AbsSoftwareVersion INSTANCE = new DiagnosticDetailId.AbsSoftwareVersion();

      private AbsSoftwareVersion() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$AbsSynchronizationStatus;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2AbsSynchronizationStatus;",
            "()V",
            "bdp-feature"
      }
   )
   public static final class AbsSynchronizationStatus extends DiagnosticDetailId<Bes2AbsSynchronizationStatus> {
      @NotNull
      public static final DiagnosticDetailId.AbsSynchronizationStatus INSTANCE = new DiagnosticDetailId.AbsSynchronizationStatus();

      private AbsSynchronizationStatus() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00f8\u0001\u0000\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$AbsVariantChecksum;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "Lkotlin/UByte;",
            "()V",
            "bdp-feature"
      }
   )
   public static final class AbsVariantChecksum extends DiagnosticDetailId<UByte> {
      @NotNull
      public static final DiagnosticDetailId.AbsVariantChecksum INSTANCE = new DiagnosticDetailId.AbsVariantChecksum();

      private AbsVariantChecksum() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00f8\u0001\u0000\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$AbsVariantId;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "Lkotlin/UByte;",
            "()V",
            "bdp-feature"
      }
   )
   public static final class AbsVariantId extends DiagnosticDetailId<UByte> {
      @NotNull
      public static final DiagnosticDetailId.AbsVariantId INSTANCE = new DiagnosticDetailId.AbsVariantId();

      private AbsVariantId() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$ApplicationGearshiftId;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class ApplicationGearshiftId extends DiagnosticDetailId<String> {
      @NotNull
      public static final DiagnosticDetailId.ApplicationGearshiftId INSTANCE = new DiagnosticDetailId.ApplicationGearshiftId();

      private ApplicationGearshiftId() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$ApplicationGearshiftName;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class ApplicationGearshiftName extends DiagnosticDetailId<String> {
      @NotNull
      public static final DiagnosticDetailId.ApplicationGearshiftName INSTANCE = new DiagnosticDetailId.ApplicationGearshiftName();

      private ApplicationGearshiftName() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$ApplicationId;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class ApplicationId extends DiagnosticDetailId<String> {
      @NotNull
      public static final DiagnosticDetailId.ApplicationId INSTANCE = new DiagnosticDetailId.ApplicationId();

      private ApplicationId() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$ApplicationProductId;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class ApplicationProductId extends DiagnosticDetailId<String> {
      @NotNull
      public static final DiagnosticDetailId.ApplicationProductId INSTANCE = new DiagnosticDetailId.ApplicationProductId();

      private ApplicationProductId() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$ApplicationProductName;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class ApplicationProductName extends DiagnosticDetailId<String> {
      @NotNull
      public static final DiagnosticDetailId.ApplicationProductName INSTANCE = new DiagnosticDetailId.ApplicationProductName();

      private ApplicationProductName() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$ApplicationRegioSpeedId;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class ApplicationRegioSpeedId extends DiagnosticDetailId<String> {
      @NotNull
      public static final DiagnosticDetailId.ApplicationRegioSpeedId INSTANCE = new DiagnosticDetailId.ApplicationRegioSpeedId();

      private ApplicationRegioSpeedId() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$ApplicationRegioSpeedName;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class ApplicationRegioSpeedName extends DiagnosticDetailId<String> {
      @NotNull
      public static final DiagnosticDetailId.ApplicationRegioSpeedName INSTANCE = new DiagnosticDetailId.ApplicationRegioSpeedName();

      private ApplicationRegioSpeedName() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$AutoDownShift;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class AutoDownShift extends DiagnosticDetailId<Boolean> {
      @NotNull
      public static final DiagnosticDetailId.AutoDownShift INSTANCE = new DiagnosticDetailId.AutoDownShift();

      private AutoDownShift() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$AutoGearEnabled;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class AutoGearEnabled extends DiagnosticDetailId<Boolean> {
      @NotNull
      public static final DiagnosticDetailId.AutoGearEnabled INSTANCE = new DiagnosticDetailId.AutoGearEnabled();

      private AutoGearEnabled() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$BackendSoftwareVersion;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "Lcom/vdurmont/semver4j/Semver;",
            "()V",
            "bdp-feature"
      }
   )
   public static final class BackendSoftwareVersion extends DiagnosticDetailId<Semver> {
      @NotNull
      public static final DiagnosticDetailId.BackendSoftwareVersion INSTANCE = new DiagnosticDetailId.BackendSoftwareVersion();

      private BackendSoftwareVersion() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$BatteryCode;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class BatteryCode extends DiagnosticDetailId<byte[]> {
      @NotNull
      public static final DiagnosticDetailId.BatteryCode INSTANCE = new DiagnosticDetailId.BatteryCode();

      private BatteryCode() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$BatteryKeyLockNumber;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class BatteryKeyLockNumber extends DiagnosticDetailId<String> {
      @NotNull
      public static final DiagnosticDetailId.BatteryKeyLockNumber INSTANCE = new DiagnosticDetailId.BatteryKeyLockNumber();

      private BatteryKeyLockNumber() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$BcmAlarmFeatureEnabledConfiguration;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class BcmAlarmFeatureEnabledConfiguration extends DiagnosticDetailId<Boolean> {
      @NotNull
      public static final DiagnosticDetailId.BcmAlarmFeatureEnabledConfiguration INSTANCE = new DiagnosticDetailId.BcmAlarmFeatureEnabledConfiguration();

      private BcmAlarmFeatureEnabledConfiguration() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$BcmAlarmFeatureSettingsMotionAlarm;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/data/connectmodule/AlarmFeatureSetting;",
            "()V",
            "bdp-feature"
      }
   )
   public static final class BcmAlarmFeatureSettingsMotionAlarm extends DiagnosticDetailId<AlarmFeatureSetting> {
      @NotNull
      public static final DiagnosticDetailId.BcmAlarmFeatureSettingsMotionAlarm INSTANCE = new DiagnosticDetailId.BcmAlarmFeatureSettingsMotionAlarm();

      private BcmAlarmFeatureSettingsMotionAlarm() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$BcmAlarmFeatureSettingsSignificantMotionAlarm;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/data/connectmodule/AlarmFeatureSetting;",
            "()V",
            "bdp-feature"
      }
   )
   public static final class BcmAlarmFeatureSettingsSignificantMotionAlarm extends DiagnosticDetailId<AlarmFeatureSetting> {
      @NotNull
      public static final DiagnosticDetailId.BcmAlarmFeatureSettingsSignificantMotionAlarm INSTANCE = new DiagnosticDetailId.BcmAlarmFeatureSettingsSignificantMotionAlarm();

      private BcmAlarmFeatureSettingsSignificantMotionAlarm() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$BcmBatteryStatus;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/data/connectmodule/InternalBatteryStatus;",
            "()V",
            "bdp-feature"
      }
   )
   public static final class BcmBatteryStatus extends DiagnosticDetailId<InternalBatteryStatus> {
      @NotNull
      public static final DiagnosticDetailId.BcmBatteryStatus INSTANCE = new DiagnosticDetailId.BcmBatteryStatus();

      private BcmBatteryStatus() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$BcmBatteryVoltage;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class BcmBatteryVoltage extends DiagnosticDetailId<Integer> {
      @NotNull
      public static final DiagnosticDetailId.BcmBatteryVoltage INSTANCE = new DiagnosticDetailId.BcmBatteryVoltage();

      private BcmBatteryVoltage() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$BcmLatestGnssTimestamp;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class BcmLatestGnssTimestamp extends DiagnosticDetailId<Long> {
      @NotNull
      public static final DiagnosticDetailId.BcmLatestGnssTimestamp INSTANCE = new DiagnosticDetailId.BcmLatestGnssTimestamp();

      private BcmLatestGnssTimestamp() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$BcmShippingMode;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class BcmShippingMode extends DiagnosticDetailId<Boolean> {
      @NotNull
      public static final DiagnosticDetailId.BcmShippingMode INSTANCE = new DiagnosticDetailId.BcmShippingMode();

      private BcmShippingMode() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$BcmTransportationModeConfiguration;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "Lcom/bosch/ebike/bes3/messagebus/TransportationModeConfiguration;",
            "()V",
            "bdp-feature"
      }
   )
   public static final class BcmTransportationModeConfiguration extends DiagnosticDetailId<TransportationModeConfiguration> {
      @NotNull
      public static final DiagnosticDetailId.BcmTransportationModeConfiguration INSTANCE = new DiagnosticDetailId.BcmTransportationModeConfiguration();

      private BcmTransportationModeConfiguration() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$BduComponentLockNonce;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "Lcom/bosch/ebike/bes3/messagebus/ComponentLockConfiguration;",
            "()V",
            "bdp-feature"
      }
   )
   public static final class BduComponentLockNonce extends DiagnosticDetailId<ComponentLockConfiguration> {
      @NotNull
      public static final DiagnosticDetailId.BduComponentLockNonce INSTANCE = new DiagnosticDetailId.BduComponentLockNonce();

      private BduComponentLockNonce() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$BduFeaturePropertiesRelease1;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "Lcom/bosch/ebike/bes3/messagebus/DriveUnitFeaturePropertiesRelease1;",
            "()V",
            "bdp-feature"
      }
   )
   public static final class BduFeaturePropertiesRelease1 extends DiagnosticDetailId<DriveUnitFeaturePropertiesRelease1> {
      @NotNull
      public static final DiagnosticDetailId.BduFeaturePropertiesRelease1 INSTANCE = new DiagnosticDetailId.BduFeaturePropertiesRelease1();

      private BduFeaturePropertiesRelease1() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$BduLockFeatureEnabled;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class BduLockFeatureEnabled extends DiagnosticDetailId<Boolean> {
      @NotNull
      public static final DiagnosticDetailId.BduLockFeatureEnabled INSTANCE = new DiagnosticDetailId.BduLockFeatureEnabled();

      private BduLockFeatureEnabled() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$BduLocked;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class BduLocked extends DiagnosticDetailId<Boolean> {
      @NotNull
      public static final DiagnosticDetailId.BduLocked INSTANCE = new DiagnosticDetailId.BduLocked();

      private BduLocked() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$BduMaximumMotorTorque;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/data/MaximumMotorTorque;",
            "()V",
            "bdp-feature"
      }
   )
   public static final class BduMaximumMotorTorque extends DiagnosticDetailId<MaximumMotorTorque> {
      @NotNull
      public static final DiagnosticDetailId.BduMaximumMotorTorque INSTANCE = new DiagnosticDetailId.BduMaximumMotorTorque();

      private BduMaximumMotorTorque() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$BduSystemId;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "Ljava/util/UUID;",
            "()V",
            "bdp-feature"
      }
   )
   public static final class BduSystemId extends DiagnosticDetailId<UUID> {
      @NotNull
      public static final DiagnosticDetailId.BduSystemId INSTANCE = new DiagnosticDetailId.BduSystemId();

      private BduSystemId() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$Bes2BikeCategory;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BikeCategory;",
            "()V",
            "bdp-feature"
      }
   )
   public static final class Bes2BikeCategory extends DiagnosticDetailId<com.bosch.ebike.diagnostic.service.bes2.data.Bes2BikeCategory> {
      @NotNull
      public static final DiagnosticDetailId.Bes2BikeCategory INSTANCE = new DiagnosticDetailId.Bes2BikeCategory();

      private Bes2BikeCategory() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$Bes2BikeLightConfiguration;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BikeLightConfiguration;",
            "()V",
            "bdp-feature"
      }
   )
   public static final class Bes2BikeLightConfiguration extends DiagnosticDetailId<com.bosch.ebike.diagnostic.service.bes2.data.Bes2BikeLightConfiguration> {
      @NotNull
      public static final DiagnosticDetailId.Bes2BikeLightConfiguration INSTANCE = new DiagnosticDetailId.Bes2BikeLightConfiguration();

      private Bes2BikeLightConfiguration() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$Bes2Language;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BuiLanguage;",
            "()V",
            "bdp-feature"
      }
   )
   public static final class Bes2Language extends DiagnosticDetailId<Bes2BuiLanguage> {
      @NotNull
      public static final DiagnosticDetailId.Bes2Language INSTANCE = new DiagnosticDetailId.Bes2Language();

      private Bes2Language() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$Bes3BikeCategory;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "Lcom/bosch/ebike/diagnostic/service/bes3/data/Bes3BikeCategory;",
            "()V",
            "bdp-feature"
      }
   )
   public static final class Bes3BikeCategory extends DiagnosticDetailId<com.bosch.ebike.diagnostic.service.bes3.data.Bes3BikeCategory> {
      @NotNull
      public static final DiagnosticDetailId.Bes3BikeCategory INSTANCE = new DiagnosticDetailId.Bes3BikeCategory();

      private Bes3BikeCategory() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$Bes3BikeLightConfiguration;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "Lcom/bosch/ebike/diagnostic/service/bes3/data/Bes3BikeLightConfiguration;",
            "()V",
            "bdp-feature"
      }
   )
   public static final class Bes3BikeLightConfiguration extends DiagnosticDetailId<com.bosch.ebike.diagnostic.service.bes3.data.Bes3BikeLightConfiguration> {
      @NotNull
      public static final DiagnosticDetailId.Bes3BikeLightConfiguration INSTANCE = new DiagnosticDetailId.Bes3BikeLightConfiguration();

      private Bes3BikeLightConfiguration() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$BikeLightAvailable;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class BikeLightAvailable extends DiagnosticDetailId<Boolean> {
      @NotNull
      public static final DiagnosticDetailId.BikeLightAvailable INSTANCE = new DiagnosticDetailId.BikeLightAvailable();

      private BikeLightAvailable() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$BikeLightConfigurableIbd;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class BikeLightConfigurableIbd extends DiagnosticDetailId<Boolean> {
      @NotNull
      public static final DiagnosticDetailId.BikeLightConfigurableIbd INSTANCE = new DiagnosticDetailId.BikeLightConfigurableIbd();

      private BikeLightConfigurableIbd() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$BikeLightOutput;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BduLightOutput;",
            "()V",
            "bdp-feature"
      }
   )
   public static final class BikeLightOutput extends DiagnosticDetailId<Bes2BduLightOutput> {
      @NotNull
      public static final DiagnosticDetailId.BikeLightOutput INSTANCE = new DiagnosticDetailId.BikeLightOutput();

      private BikeLightOutput() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$BikeLightPower;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class BikeLightPower extends DiagnosticDetailId<Double> {
      @NotNull
      public static final DiagnosticDetailId.BikeLightPower INSTANCE = new DiagnosticDetailId.BikeLightPower();

      private BikeLightPower() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$BleBatteryCharge;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class BleBatteryCharge extends DiagnosticDetailId<Integer> {
      @NotNull
      public static final DiagnosticDetailId.BleBatteryCharge INSTANCE = new DiagnosticDetailId.BleBatteryCharge();

      private BleBatteryCharge() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$BleComponentId;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class BleComponentId extends DiagnosticDetailId<Integer> {
      @NotNull
      public static final DiagnosticDetailId.BleComponentId INSTANCE = new DiagnosticDetailId.BleComponentId();

      private BleComponentId() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$BleMacAddress;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class BleMacAddress extends DiagnosticDetailId<byte[]> {
      @NotNull
      public static final DiagnosticDetailId.BleMacAddress INSTANCE = new DiagnosticDetailId.BleMacAddress();

      private BleMacAddress() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$BleSignalStrength;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class BleSignalStrength extends DiagnosticDetailId<Integer> {
      @NotNull
      public static final DiagnosticDetailId.BleSignalStrength INSTANCE = new DiagnosticDetailId.BleSignalStrength();

      private BleSignalStrength() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$BleVendorId;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class BleVendorId extends DiagnosticDetailId<Integer> {
      @NotNull
      public static final DiagnosticDetailId.BleVendorId INSTANCE = new DiagnosticDetailId.BleVendorId();

      private BleVendorId() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$BrcBatterySoc;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class BrcBatterySoc extends DiagnosticDetailId<Integer> {
      @NotNull
      public static final DiagnosticDetailId.BrcBatterySoc INSTANCE = new DiagnosticDetailId.BrcBatterySoc();

      private BrcBatterySoc() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$BrcFeaturePropertiesRelease2;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "Lcom/bosch/ebike/bes3/messagebus/RemoteControlFeaturePropertiesRelease2;",
            "()V",
            "bdp-feature"
      }
   )
   public static final class BrcFeaturePropertiesRelease2 extends DiagnosticDetailId<RemoteControlFeaturePropertiesRelease2> {
      @NotNull
      public static final DiagnosticDetailId.BrcFeaturePropertiesRelease2 INSTANCE = new DiagnosticDetailId.BrcFeaturePropertiesRelease2();

      private BrcFeaturePropertiesRelease2() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$BrcSystemId;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "Ljava/util/UUID;",
            "()V",
            "bdp-feature"
      }
   )
   public static final class BrcSystemId extends DiagnosticDetailId<UUID> {
      @NotNull
      public static final DiagnosticDetailId.BrcSystemId INSTANCE = new DiagnosticDetailId.BrcSystemId();

      private BrcSystemId() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$BrcTime;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "Lcom/bosch/ebike/bes3/messagebus/Timestamp;",
            "()V",
            "bdp-feature"
      }
   )
   public static final class BrcTime extends DiagnosticDetailId<Timestamp> {
      @NotNull
      public static final DiagnosticDetailId.BrcTime INSTANCE = new DiagnosticDetailId.BrcTime();

      private BrcTime() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$ComponentType;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2ComponentType;",
            "()V",
            "bdp-feature"
      }
   )
   public static final class ComponentType extends DiagnosticDetailId<Bes2ComponentType> {
      @NotNull
      public static final DiagnosticDetailId.ComponentType INSTANCE = new DiagnosticDetailId.ComponentType();

      private ComponentType() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$ConnectModuleReady;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class ConnectModuleReady extends DiagnosticDetailId<Boolean> {
      @NotNull
      public static final DiagnosticDetailId.ConnectModuleReady INSTANCE = new DiagnosticDetailId.ConnectModuleReady();

      private ConnectModuleReady() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$DefaultGear;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class DefaultGear extends DiagnosticDetailId<Integer> {
      @NotNull
      public static final DiagnosticDetailId.DefaultGear INSTANCE = new DiagnosticDetailId.DefaultGear();

      private DefaultGear() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$DeliveredAhOverLifetime;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class DeliveredAhOverLifetime extends DiagnosticDetailId<Double> {
      @NotNull
      public static final DiagnosticDetailId.DeliveredAhOverLifetime INSTANCE = new DiagnosticDetailId.DeliveredAhOverLifetime();

      private DeliveredAhOverLifetime() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$DeliveredWhOverLifetime;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class DeliveredWhOverLifetime extends DiagnosticDetailId<Long> {
      @NotNull
      public static final DiagnosticDetailId.DeliveredWhOverLifetime INSTANCE = new DiagnosticDetailId.DeliveredWhOverLifetime();

      private DeliveredWhOverLifetime() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$DriveOffEnabled;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class DriveOffEnabled extends DiagnosticDetailId<Boolean> {
      @NotNull
      public static final DiagnosticDetailId.DriveOffEnabled INSTANCE = new DiagnosticDetailId.DriveOffEnabled();

      private DriveOffEnabled() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$DurationInThermalProtection;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class DurationInThermalProtection extends DiagnosticDetailId<Long> {
      @NotNull
      public static final DiagnosticDetailId.DurationInThermalProtection INSTANCE = new DiagnosticDetailId.DurationInThermalProtection();

      private DurationInThermalProtection() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$EbikeDisablerFunction;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class EbikeDisablerFunction extends DiagnosticDetailId<Boolean> {
      @NotNull
      public static final DiagnosticDetailId.EbikeDisablerFunction INSTANCE = new DiagnosticDetailId.EbikeDisablerFunction();

      private EbikeDisablerFunction() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$EbikeRecoveryIdentifier;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class EbikeRecoveryIdentifier extends DiagnosticDetailId<String> {
      @NotNull
      public static final DiagnosticDetailId.EbikeRecoveryIdentifier INSTANCE = new DiagnosticDetailId.EbikeRecoveryIdentifier();

      private EbikeRecoveryIdentifier() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$FrontWheelCircumference;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class FrontWheelCircumference extends DiagnosticDetailId<Double> {
      @NotNull
      public static final DiagnosticDetailId.FrontWheelCircumference INSTANCE = new DiagnosticDetailId.FrontWheelCircumference();

      private FrontWheelCircumference() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$FrontWheelSpeedSensorAssemblyTest;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "Lcom/bosch/ebike/bes3/messagebus/TestResultEnumType$TestResultEnum;",
            "()V",
            "bdp-feature"
      }
   )
   public static final class FrontWheelSpeedSensorAssemblyTest extends DiagnosticDetailId<TestResultEnum> {
      @NotNull
      public static final DiagnosticDetailId.FrontWheelSpeedSensorAssemblyTest INSTANCE = new DiagnosticDetailId.FrontWheelSpeedSensorAssemblyTest();

      private FrontWheelSpeedSensorAssemblyTest() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$FrontendSoftwareVersion;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "Lcom/vdurmont/semver4j/Semver;",
            "()V",
            "bdp-feature"
      }
   )
   public static final class FrontendSoftwareVersion extends DiagnosticDetailId<Semver> {
      @NotNull
      public static final DiagnosticDetailId.FrontendSoftwareVersion INSTANCE = new DiagnosticDetailId.FrontendSoftwareVersion();

      private FrontendSoftwareVersion() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$GearboxHwVersion;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "Lcom/vdurmont/semver4j/Semver;",
            "()V",
            "bdp-feature"
      }
   )
   public static final class GearboxHwVersion extends DiagnosticDetailId<Semver> {
      @NotNull
      public static final DiagnosticDetailId.GearboxHwVersion INSTANCE = new DiagnosticDetailId.GearboxHwVersion();

      private GearboxHwVersion() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$GearboxProductId;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class GearboxProductId extends DiagnosticDetailId<Integer> {
      @NotNull
      public static final DiagnosticDetailId.GearboxProductId INSTANCE = new DiagnosticDetailId.GearboxProductId();

      private GearboxProductId() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$GearboxSerialNumber;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class GearboxSerialNumber extends DiagnosticDetailId<String> {
      @NotNull
      public static final DiagnosticDetailId.GearboxSerialNumber INSTANCE = new DiagnosticDetailId.GearboxSerialNumber();

      private GearboxSerialNumber() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$GearboxSwVersion;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "Lcom/vdurmont/semver4j/Semver;",
            "()V",
            "bdp-feature"
      }
   )
   public static final class GearboxSwVersion extends DiagnosticDetailId<Semver> {
      @NotNull
      public static final DiagnosticDetailId.GearboxSwVersion INSTANCE = new DiagnosticDetailId.GearboxSwVersion();

      private GearboxSwVersion() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$GearboxType;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2GearboxType;",
            "()V",
            "bdp-feature"
      }
   )
   public static final class GearboxType extends DiagnosticDetailId<Bes2GearboxType> {
      @NotNull
      public static final DiagnosticDetailId.GearboxType INSTANCE = new DiagnosticDetailId.GearboxType();

      private GearboxType() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$GearboxVendorId;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2VendorId;",
            "()V",
            "bdp-feature"
      }
   )
   public static final class GearboxVendorId extends DiagnosticDetailId<Bes2VendorId> {
      @NotNull
      public static final DiagnosticDetailId.GearboxVendorId INSTANCE = new DiagnosticDetailId.GearboxVendorId();

      private GearboxVendorId() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$HardwareVersionStr;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class HardwareVersionStr extends DiagnosticDetailId<String> {
      @NotNull
      public static final DiagnosticDetailId.HardwareVersionStr INSTANCE = new DiagnosticDetailId.HardwareVersionStr();

      private HardwareVersionStr() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$HighPowerPortActive;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class HighPowerPortActive extends DiagnosticDetailId<Boolean> {
      @NotNull
      public static final DiagnosticDetailId.HighPowerPortActive INSTANCE = new DiagnosticDetailId.HighPowerPortActive();

      private HighPowerPortActive() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$HighPowerPortConfigurableByIbd;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/Bes3OemPortConfiguration;",
            "()V",
            "bdp-feature"
      }
   )
   public static final class HighPowerPortConfigurableByIbd extends DiagnosticDetailId<Bes3OemPortConfiguration> {
      @NotNull
      public static final DiagnosticDetailId.HighPowerPortConfigurableByIbd INSTANCE = new DiagnosticDetailId.HighPowerPortConfigurableByIbd();

      private HighPowerPortConfigurableByIbd() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$Language;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class Language extends DiagnosticDetailId<String> {
      @NotNull
      public static final DiagnosticDetailId.Language INSTANCE = new DiagnosticDetailId.Language();

      private Language() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$LowPowerPortActive;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class LowPowerPortActive extends DiagnosticDetailId<Boolean> {
      @NotNull
      public static final DiagnosticDetailId.LowPowerPortActive INSTANCE = new DiagnosticDetailId.LowPowerPortActive();

      private LowPowerPortActive() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$LowPowerPortConfigurableByIbd;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/Bes3OemPortConfiguration;",
            "()V",
            "bdp-feature"
      }
   )
   public static final class LowPowerPortConfigurableByIbd extends DiagnosticDetailId<Bes3OemPortConfiguration> {
      @NotNull
      public static final DiagnosticDetailId.LowPowerPortConfigurableByIbd INSTANCE = new DiagnosticDetailId.LowPowerPortConfigurableByIbd();

      private LowPowerPortConfigurableByIbd() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$ManufacturerName;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class ManufacturerName extends DiagnosticDetailId<String> {
      @NotNull
      public static final DiagnosticDetailId.ManufacturerName INSTANCE = new DiagnosticDetailId.ManufacturerName();

      private ManufacturerName() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$ManufacturingDateUnformatted;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "Ljava/time/LocalDate;",
            "()V",
            "bdp-feature"
      }
   )
   public static final class ManufacturingDateUnformatted extends DiagnosticDetailId<LocalDate> {
      @NotNull
      public static final DiagnosticDetailId.ManufacturingDateUnformatted INSTANCE = new DiagnosticDetailId.ManufacturingDateUnformatted();

      private ManufacturingDateUnformatted() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$MapSoftwareVersion;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "Lcom/vdurmont/semver4j/Semver;",
            "()V",
            "bdp-feature"
      }
   )
   public static final class MapSoftwareVersion extends DiagnosticDetailId<Semver> {
      @NotNull
      public static final DiagnosticDetailId.MapSoftwareVersion INSTANCE = new DiagnosticDetailId.MapSoftwareVersion();

      private MapSoftwareVersion() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$MaxAssistanceSpeed;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class MaxAssistanceSpeed extends DiagnosticDetailId<Double> {
      @NotNull
      public static final DiagnosticDetailId.MaxAssistanceSpeed INSTANCE = new DiagnosticDetailId.MaxAssistanceSpeed();

      private MaxAssistanceSpeed() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$MaxSpeed;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class MaxSpeed extends DiagnosticDetailId<Double> {
      @NotNull
      public static final DiagnosticDetailId.MaxSpeed INSTANCE = new DiagnosticDetailId.MaxSpeed();

      private MaxSpeed() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$MaximumChargingCurrent;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class MaximumChargingCurrent extends DiagnosticDetailId<Double> {
      @NotNull
      public static final DiagnosticDetailId.MaximumChargingCurrent INSTANCE = new DiagnosticDetailId.MaximumChargingCurrent();

      private MaximumChargingCurrent() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$MaximumGearRatio;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class MaximumGearRatio extends DiagnosticDetailId<Double> {
      @NotNull
      public static final DiagnosticDetailId.MaximumGearRatio INSTANCE = new DiagnosticDetailId.MaximumGearRatio();

      private MaximumGearRatio() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$MaximumPackTemperature;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class MaximumPackTemperature extends DiagnosticDetailId<Double> {
      @NotNull
      public static final DiagnosticDetailId.MaximumPackTemperature INSTANCE = new DiagnosticDetailId.MaximumPackTemperature();

      private MaximumPackTemperature() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$MinimumCellVoltage;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class MinimumCellVoltage extends DiagnosticDetailId<Double> {
      @NotNull
      public static final DiagnosticDetailId.MinimumCellVoltage INSTANCE = new DiagnosticDetailId.MinimumCellVoltage();

      private MinimumCellVoltage() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$MinimumGearRatio;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class MinimumGearRatio extends DiagnosticDetailId<Double> {
      @NotNull
      public static final DiagnosticDetailId.MinimumGearRatio INSTANCE = new DiagnosticDetailId.MinimumGearRatio();

      private MinimumGearRatio() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$MinimumPackTemperature;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class MinimumPackTemperature extends DiagnosticDetailId<Double> {
      @NotNull
      public static final DiagnosticDetailId.MinimumPackTemperature INSTANCE = new DiagnosticDetailId.MinimumPackTemperature();

      private MinimumPackTemperature() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$ModelYear;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2ModelYear;",
            "()V",
            "bdp-feature"
      }
   )
   public static final class ModelYear extends DiagnosticDetailId<Bes2ModelYear> {
      @NotNull
      public static final DiagnosticDetailId.ModelYear INSTANCE = new DiagnosticDetailId.ModelYear();

      private ModelYear() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$ModemFirmwareVersion;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class ModemFirmwareVersion extends DiagnosticDetailId<String> {
      @NotNull
      public static final DiagnosticDetailId.ModemFirmwareVersion INSTANCE = new DiagnosticDetailId.ModemFirmwareVersion();

      private ModemFirmwareVersion() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$MultiPurposePortConfigurableByIbd;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/Bes3MultiPurposePortConfiguration;",
            "()V",
            "bdp-feature"
      }
   )
   public static final class MultiPurposePortConfigurableByIbd extends DiagnosticDetailId<Bes3MultiPurposePortConfiguration> {
      @NotNull
      public static final DiagnosticDetailId.MultiPurposePortConfigurableByIbd INSTANCE = new DiagnosticDetailId.MultiPurposePortConfigurableByIbd();

      private MultiPurposePortConfigurableByIbd() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$MultiPurposePowerPort;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "Lcom/bosch/ebike/bes3/messagebus/MultiPurposePortConfigurationEnumType$MultiPurposePortConfigurationEnum;",
            "()V",
            "bdp-feature"
      }
   )
   public static final class MultiPurposePowerPort extends DiagnosticDetailId<MultiPurposePortConfigurationEnum> {
      @NotNull
      public static final DiagnosticDetailId.MultiPurposePowerPort INSTANCE = new DiagnosticDetailId.MultiPurposePowerPort();

      private MultiPurposePowerPort() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$NumberOfAbsControls;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class NumberOfAbsControls extends DiagnosticDetailId<Integer> {
      @NotNull
      public static final DiagnosticDetailId.NumberOfAbsControls INSTANCE = new DiagnosticDetailId.NumberOfAbsControls();

      private NumberOfAbsControls() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$NumberOfChargeCycles;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class NumberOfChargeCycles extends DiagnosticDetailId<Double> {
      @NotNull
      public static final DiagnosticDetailId.NumberOfChargeCycles INSTANCE = new DiagnosticDetailId.NumberOfChargeCycles();

      private NumberOfChargeCycles() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$NumberOfFrontWheelSlipEvents;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class NumberOfFrontWheelSlipEvents extends DiagnosticDetailId<Integer> {
      @NotNull
      public static final DiagnosticDetailId.NumberOfFrontWheelSlipEvents INSTANCE = new DiagnosticDetailId.NumberOfFrontWheelSlipEvents();

      private NumberOfFrontWheelSlipEvents() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$NumberOfGears;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class NumberOfGears extends DiagnosticDetailId<Integer> {
      @NotNull
      public static final DiagnosticDetailId.NumberOfGears INSTANCE = new DiagnosticDetailId.NumberOfGears();

      private NumberOfGears() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$NumberOfRearWheelLiftEvents;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class NumberOfRearWheelLiftEvents extends DiagnosticDetailId<Integer> {
      @NotNull
      public static final DiagnosticDetailId.NumberOfRearWheelLiftEvents INSTANCE = new DiagnosticDetailId.NumberOfRearWheelLiftEvents();

      private NumberOfRearWheelLiftEvents() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$NyonBatteryChargeValue;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class NyonBatteryChargeValue extends DiagnosticDetailId<Integer> {
      @NotNull
      public static final DiagnosticDetailId.NyonBatteryChargeValue INSTANCE = new DiagnosticDetailId.NyonBatteryChargeValue();

      private NyonBatteryChargeValue() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$OemBikeId;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class OemBikeId extends DiagnosticDetailId<String> {
      @NotNull
      public static final DiagnosticDetailId.OemBikeId INSTANCE = new DiagnosticDetailId.OemBikeId();

      private OemBikeId() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$OemBikeModelId;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class OemBikeModelId extends DiagnosticDetailId<String> {
      @NotNull
      public static final DiagnosticDetailId.OemBikeModelId INSTANCE = new DiagnosticDetailId.OemBikeModelId();

      private OemBikeModelId() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$OemBrandName;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class OemBrandName extends DiagnosticDetailId<String> {
      @NotNull
      public static final DiagnosticDetailId.OemBrandName INSTANCE = new DiagnosticDetailId.OemBrandName();

      private OemBrandName() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$OemFreeTextField;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class OemFreeTextField extends DiagnosticDetailId<String> {
      @NotNull
      public static final DiagnosticDetailId.OemFreeTextField INSTANCE = new DiagnosticDetailId.OemFreeTextField();

      private OemFreeTextField() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$OemManufacturingDate;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "Ljava/time/LocalDate;",
            "()V",
            "bdp-feature"
      }
   )
   public static final class OemManufacturingDate extends DiagnosticDetailId<LocalDate> {
      @NotNull
      public static final DiagnosticDetailId.OemManufacturingDate INSTANCE = new DiagnosticDetailId.OemManufacturingDate();

      private OemManufacturingDate() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$OemManufacturingLine;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class OemManufacturingLine extends DiagnosticDetailId<String> {
      @NotNull
      public static final DiagnosticDetailId.OemManufacturingLine INSTANCE = new DiagnosticDetailId.OemManufacturingLine();

      private OemManufacturingLine() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$OemManufacturingLocation;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class OemManufacturingLocation extends DiagnosticDetailId<String> {
      @NotNull
      public static final DiagnosticDetailId.OemManufacturingLocation INSTANCE = new DiagnosticDetailId.OemManufacturingLocation();

      private OemManufacturingLocation() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$PresentCellTemperature;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class PresentCellTemperature extends DiagnosticDetailId<Double> {
      @NotNull
      public static final DiagnosticDetailId.PresentCellTemperature INSTANCE = new DiagnosticDetailId.PresentCellTemperature();

      private PresentCellTemperature() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$PresentCellVoltage;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class PresentCellVoltage extends DiagnosticDetailId<Double> {
      @NotNull
      public static final DiagnosticDetailId.PresentCellVoltage INSTANCE = new DiagnosticDetailId.PresentCellVoltage();

      private PresentCellVoltage() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$PrimarySpeedSource;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "Lcom/bosch/ebike/bes3/messagebus/SpeedSourceConfigurationEnumType$SpeedSourceConfigurationEnum;",
            "()V",
            "bdp-feature"
      }
   )
   public static final class PrimarySpeedSource extends DiagnosticDetailId<SpeedSourceConfigurationEnum> {
      @NotNull
      public static final DiagnosticDetailId.PrimarySpeedSource INSTANCE = new DiagnosticDetailId.PrimarySpeedSource();

      private PrimarySpeedSource() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$PurionBatteryChargeState;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BuiPurionBatteryChargeState;",
            "()V",
            "bdp-feature"
      }
   )
   public static final class PurionBatteryChargeState extends DiagnosticDetailId<Bes2BuiPurionBatteryChargeState> {
      @NotNull
      public static final DiagnosticDetailId.PurionBatteryChargeState INSTANCE = new DiagnosticDetailId.PurionBatteryChargeState();

      private PurionBatteryChargeState() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$RangeExtenderReady;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class RangeExtenderReady extends DiagnosticDetailId<Boolean> {
      @NotNull
      public static final DiagnosticDetailId.RangeExtenderReady INSTANCE = new DiagnosticDetailId.RangeExtenderReady();

      private RangeExtenderReady() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00f8\u0001\u0000\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$RearWheelCircumferenceChecksum;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "Lkotlin/UShort;",
            "()V",
            "bdp-feature"
      }
   )
   public static final class RearWheelCircumferenceChecksum extends DiagnosticDetailId<UShort> {
      @NotNull
      public static final DiagnosticDetailId.RearWheelCircumferenceChecksum INSTANCE = new DiagnosticDetailId.RearWheelCircumferenceChecksum();

      private RearWheelCircumferenceChecksum() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$RearWheelCircumferenceOem;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class RearWheelCircumferenceOem extends DiagnosticDetailId<Double> {
      @NotNull
      public static final DiagnosticDetailId.RearWheelCircumferenceOem INSTANCE = new DiagnosticDetailId.RearWheelCircumferenceOem();

      private RearWheelCircumferenceOem() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$RearWheelCircumferenceUser;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class RearWheelCircumferenceUser extends DiagnosticDetailId<Double> {
      @NotNull
      public static final DiagnosticDetailId.RearWheelCircumferenceUser INSTANCE = new DiagnosticDetailId.RearWheelCircumferenceUser();

      private RearWheelCircumferenceUser() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$RearWheelSpeedSensorAssemblyTest;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "Lcom/bosch/ebike/bes3/messagebus/TestResultEnumType$TestResultEnum;",
            "()V",
            "bdp-feature"
      }
   )
   public static final class RearWheelSpeedSensorAssemblyTest extends DiagnosticDetailId<TestResultEnum> {
      @NotNull
      public static final DiagnosticDetailId.RearWheelSpeedSensorAssemblyTest INSTANCE = new DiagnosticDetailId.RearWheelSpeedSensorAssemblyTest();

      private RearWheelSpeedSensorAssemblyTest() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$SecondarySpeedSource;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "Lcom/bosch/ebike/bes3/messagebus/OemSpeedSourceConfiguration;",
            "()V",
            "bdp-feature"
      }
   )
   public static final class SecondarySpeedSource extends DiagnosticDetailId<OemSpeedSourceConfiguration> {
      @NotNull
      public static final DiagnosticDetailId.SecondarySpeedSource INSTANCE = new DiagnosticDetailId.SecondarySpeedSource();

      private SecondarySpeedSource() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$SoftwareVersionStr;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class SoftwareVersionStr extends DiagnosticDetailId<String> {
      @NotNull
      public static final DiagnosticDetailId.SoftwareVersionStr INSTANCE = new DiagnosticDetailId.SoftwareVersionStr();

      private SoftwareVersionStr() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$StartupAssistModeConfiguration;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "Lcom/bosch/ebike/bes3/messagebus/StartAssistModePositionEnumType$StartAssistModePositionEnum;",
            "()V",
            "bdp-feature"
      }
   )
   public static final class StartupAssistModeConfiguration extends DiagnosticDetailId<StartAssistModePositionEnum> {
      @NotNull
      public static final DiagnosticDetailId.StartupAssistModeConfiguration INSTANCE = new DiagnosticDetailId.StartupAssistModeConfiguration();

      private StartupAssistModeConfiguration() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\n\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$StateOfChargeBbp;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class StateOfChargeBbp extends DiagnosticDetailId<Short> {
      @NotNull
      public static final DiagnosticDetailId.StateOfChargeBbp INSTANCE = new DiagnosticDetailId.StateOfChargeBbp();

      private StateOfChargeBbp() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$StatusDisablerFunction;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class StatusDisablerFunction extends DiagnosticDetailId<Boolean> {
      @NotNull
      public static final DiagnosticDetailId.StatusDisablerFunction INSTANCE = new DiagnosticDetailId.StatusDisablerFunction();

      private StatusDisablerFunction() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$SystemId;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "Ljava/util/UUID;",
            "()V",
            "bdp-feature"
      }
   )
   public static final class SystemId extends DiagnosticDetailId<UUID> {
      @NotNull
      public static final DiagnosticDetailId.SystemId INSTANCE = new DiagnosticDetailId.SystemId();

      private SystemId() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$SystemLockFeatureEnabled;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class SystemLockFeatureEnabled extends DiagnosticDetailId<Boolean> {
      @NotNull
      public static final DiagnosticDetailId.SystemLockFeatureEnabled INSTANCE = new DiagnosticDetailId.SystemLockFeatureEnabled();

      private SystemLockFeatureEnabled() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$SystemLocked;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class SystemLocked extends DiagnosticDetailId<Boolean> {
      @NotNull
      public static final DiagnosticDetailId.SystemLocked INSTANCE = new DiagnosticDetailId.SystemLocked();

      private SystemLocked() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$Time;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "Ljava/time/Instant;",
            "()V",
            "bdp-feature"
      }
   )
   public static final class Time extends DiagnosticDetailId<Instant> {
      @NotNull
      public static final DiagnosticDetailId.Time INSTANCE = new DiagnosticDetailId.Time();

      private Time() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$TimeFormat;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "Lcom/bosch/ebike/diagnostic/data/BikeTimeFormat;",
            "()V",
            "bdp-feature"
      }
   )
   public static final class TimeFormat extends DiagnosticDetailId<BikeTimeFormat> {
      @NotNull
      public static final DiagnosticDetailId.TimeFormat INSTANCE = new DiagnosticDetailId.TimeFormat();

      private TimeFormat() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$TimeZone;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class TimeZone extends DiagnosticDetailId<String> {
      @NotNull
      public static final DiagnosticDetailId.TimeZone INSTANCE = new DiagnosticDetailId.TimeZone();

      private TimeZone() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$TripDistance;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class TripDistance extends DiagnosticDetailId<Double> {
      @NotNull
      public static final DiagnosticDetailId.TripDistance INSTANCE = new DiagnosticDetailId.TripDistance();

      private TripDistance() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00f8\u0001\u0000\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$TripTime;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "Lkotlin/time/Duration;",
            "()V",
            "bdp-feature"
      }
   )
   public static final class TripTime extends DiagnosticDetailId<Duration> {
      @NotNull
      public static final DiagnosticDetailId.TripTime INSTANCE = new DiagnosticDetailId.TripTime();

      private TripTime() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$TuningFlag;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class TuningFlag extends DiagnosticDetailId<Boolean> {
      @NotNull
      public static final DiagnosticDetailId.TuningFlag INSTANCE = new DiagnosticDetailId.TuningFlag();

      private TuningFlag() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$Units;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "Lcom/bosch/ebike/diagnostic/data/BikeUnits;",
            "()V",
            "bdp-feature"
      }
   )
   public static final class Units extends DiagnosticDetailId<BikeUnits> {
      @NotNull
      public static final DiagnosticDetailId.Units INSTANCE = new DiagnosticDetailId.Units();

      private Units() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$WalkAssistConfigurableIbd;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class WalkAssistConfigurableIbd extends DiagnosticDetailId<Boolean> {
      @NotNull
      public static final DiagnosticDetailId.WalkAssistConfigurableIbd INSTANCE = new DiagnosticDetailId.WalkAssistConfigurableIbd();

      private WalkAssistConfigurableIbd() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$WalkAssistEnabledIbd;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class WalkAssistEnabledIbd extends DiagnosticDetailId<Boolean> {
      @NotNull
      public static final DiagnosticDetailId.WalkAssistEnabledIbd INSTANCE = new DiagnosticDetailId.WalkAssistEnabledIbd();

      private WalkAssistEnabledIbd() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$WalkAssistanceMaxSpeed;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "()V",
            "bdp-feature"
      }
   )
   public static final class WalkAssistanceMaxSpeed extends DiagnosticDetailId<Double> {
      @NotNull
      public static final DiagnosticDetailId.WalkAssistanceMaxSpeed INSTANCE = new DiagnosticDetailId.WalkAssistanceMaxSpeed();

      private WalkAssistanceMaxSpeed() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0013\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004\u00a2\u0006\u0002\u0010\u0005J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004H\u00c6\u0003J\u001f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004H\u00c6\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u00d6\u0003J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\t\u0010\u0010\u001a\u00020\u0011H\u00d6\u0001J\t\u0010\u0012\u001a\u00020\u000fH\u00d6\u0001R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\u0013",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$WrappedHardwareDetailId;",
            "T",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "hardwareDetailId",
            "Lcom/bosch/ebike/diagnostic/feature/common/detail/HardwareDetailId;",
            "(Lcom/bosch/ebike/diagnostic/feature/common/detail/HardwareDetailId;)V",
            "getHardwareDetailId",
            "()Lcom/bosch/ebike/diagnostic/feature/common/detail/HardwareDetailId;",
            "component1",
            "copy",
            "equals",
            "",
            "other",
            "",
            "getName",
            "",
            "hashCode",
            "",
            "toString",
            "bdp-feature"
      }
   )
   public static final class WrappedHardwareDetailId<T> extends DiagnosticDetailId<T> {
      @NotNull
      private final HardwareDetailId<T> hardwareDetailId;

      public WrappedHardwareDetailId(@NotNull HardwareDetailId<T> hardwareDetailId) {
         super(null);
         Intrinsics.checkNotNullParameter(hardwareDetailId, "hardwareDetailId");
         this.hardwareDetailId = hardwareDetailId;
      }

      @NotNull
      public final HardwareDetailId<T> getHardwareDetailId() {
         return this.hardwareDetailId;
      }

      @NotNull
      @Override
      public String getName() {
         return this.hardwareDetailId.getName();
      }

      @NotNull
      public final HardwareDetailId<T> component1() {
         return this.hardwareDetailId;
      }

      @NotNull
      public final DiagnosticDetailId.WrappedHardwareDetailId<T> copy(@NotNull HardwareDetailId<T> hardwareDetailId) {
         Intrinsics.checkNotNullParameter(hardwareDetailId, "hardwareDetailId");
         return new DiagnosticDetailId.WrappedHardwareDetailId<>(hardwareDetailId);
      }

      public static DiagnosticDetailId.WrappedHardwareDetailId copy$default(
         DiagnosticDetailId.WrappedHardwareDetailId this$0, HardwareDetailId hardwareDetailId, int mask, Object marker
      ) {
         if ((mask & 1) != 0) {
            hardwareDetailId = this$0.hardwareDetailId;
         }

         return this$0.copy(hardwareDetailId);
      }

      @NotNull
      @Override
      public String toString() {
         return "WrappedHardwareDetailId(hardwareDetailId=" + this.hardwareDetailId + ")";
      }

      @Override
      public int hashCode() {
         return this.hardwareDetailId.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else {
            return !(other instanceof DiagnosticDetailId.WrappedHardwareDetailId otherWrappedHardwareDetailId)
               ? false
               : Intrinsics.areEqual(this.hardwareDetailId, otherWrappedHardwareDetailId.hardwareDetailId);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$WssTestStatusBack;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "Lcom/bosch/ebike/diagnostic/data/AbsWssTestStatus;",
            "()V",
            "bdp-feature"
      }
   )
   public static final class WssTestStatusBack extends DiagnosticDetailId<AbsWssTestStatus> {
      @NotNull
      public static final DiagnosticDetailId.WssTestStatusBack INSTANCE = new DiagnosticDetailId.WssTestStatusBack();

      private WssTestStatusBack() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$WssTestStatusFront;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "Lcom/bosch/ebike/diagnostic/data/AbsWssTestStatus;",
            "()V",
            "bdp-feature"
      }
   )
   public static final class WssTestStatusFront extends DiagnosticDetailId<AbsWssTestStatus> {
      @NotNull
      public static final DiagnosticDetailId.WssTestStatusFront INSTANCE = new DiagnosticDetailId.WssTestStatusFront();

      private WssTestStatusFront() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001\u00a8\u0006\u0002",
      d2 = {"com/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$type$1", "Lcom/google/common/reflect/TypeToken;", "bdp-feature"}
   )
   public static final class type$1<T> extends TypeToken<T> {
      type$1(Class $super_call_param$1) {
         super($super_call_param$1);
      }
   }
}
