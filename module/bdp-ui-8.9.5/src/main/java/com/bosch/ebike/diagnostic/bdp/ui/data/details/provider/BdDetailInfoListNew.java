package com.bosch.ebike.diagnostic.bdp.ui.data.details.provider;

import com.bosch.ebike.bes3.messagebus.ComponentLockConfiguration;
import com.bosch.ebike.bes3.messagebus.OemSpeedSourceConfiguration;
import com.bosch.ebike.bes3.messagebus.Timestamp;
import com.bosch.ebike.bes3.messagebus.TransportationModeConfiguration;
import com.bosch.ebike.bes3.messagebus.TuningDetectionInformation;
import com.bosch.ebike.bes3.messagebus.MultiPurposePortConfigurationEnumType.MultiPurposePortConfigurationEnum;
import com.bosch.ebike.bes3.messagebus.SpeedSourceConfigurationEnumType.SpeedSourceConfigurationEnum;
import com.bosch.ebike.bes3.messagebus.StartAssistModePositionEnumType.StartAssistModePositionEnum;
import com.bosch.ebike.bes3.messagebus.TestResultEnumType.TestResultEnum;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.MultiPurposePortStatus;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.MaximumMotorTorque;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.connectmodule.AlarmFeatureSetting;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.connectmodule.InternalBatteryStatus;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.base.ui.style.BdFormatter;
import com.bosch.ebike.diagnostic.base.ui.style.LanguageWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BdDetailsIdSuffix;
import com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BdDetailsSharedComponentDetailsTexts;
import com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BooleanText;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SystemLanguage;
import com.bosch.ebike.diagnostic.bdp.ui.data.ConfigurationDetailsI18n;
import com.bosch.ebike.diagnostic.common.common.language.BdLanguage;
import com.bosch.ebike.diagnostic.data.AbsWssTestStatus;
import com.bosch.ebike.diagnostic.data.BikeTimeFormat;
import com.bosch.ebike.diagnostic.data.BikeUnits;
import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetailId;
import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetailId.BootloaderSoftwareVersion;
import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetailId.HardwareSoftwareVersion;
import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetailId.HardwareVersion;
import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetailId.ManufacturingDate;
import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetailId.PartNumber;
import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetailId.ProductCode;
import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetailId.SerialNumber;
import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetailId.SoftwareVersion;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.AbsBrakeDiskSizeFront;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.AbsBrakeFoundationFront;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.AbsBrakeHoseLengthFromCaliper;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.AbsBrakeHoseLengthFromMasterCylinder;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.AbsCalibrationType;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.AbsHardwareVersion;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.AbsManufactureDate;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.AbsMode;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.AbsNumberOfSoftwareUpdates;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.AbsPartNumberHydraulicUnit;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.AbsPartNumberKit;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.AbsReleasedAfterAssembly;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.AbsSerialNumber;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.AbsSoftwareVersion;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.AbsSynchronizationStatus;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.AbsVariantChecksum;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.AbsVariantId;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.ApplicationGearshiftId;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.ApplicationGearshiftName;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.ApplicationId;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.ApplicationProductId;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.ApplicationProductName;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.ApplicationRegioSpeedId;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.ApplicationRegioSpeedName;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.AutoDownShift;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.AutoGearEnabled;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BackendSoftwareVersion;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BatteryCode;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BatteryKeyLockNumber;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BcmAlarmFeatureEnabledConfiguration;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BcmAlarmFeatureSettingsMotionAlarm;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BcmAlarmFeatureSettingsSignificantMotionAlarm;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BcmBatteryStatus;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BcmBatteryVoltage;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BcmLatestGnssTimestamp;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BcmShippingMode;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BcmTransportationModeConfiguration;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BduComponentLockNonce;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BduLockFeatureEnabled;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BduLocked;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BduMaximumMotorTorque;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BduSystemId;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.Bes2Language;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BikeLightAvailable;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BikeLightConfigurableIbd;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BikeLightOutput;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BikeLightPower;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BleBatteryCharge;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BleComponentId;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BleMacAddress;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BleVendorId;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BrcBatterySoc;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BrcSystemId;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BrcTime;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.ComponentType;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.ConnectModuleReady;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.DefaultGear;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.DeliveredAhOverLifetime;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.DeliveredWhOverLifetime;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.DriveOffEnabled;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.DurationInThermalProtection;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.EbikeDisablerFunction;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.EbikeRecoveryIdentifier;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.FrontWheelCircumference;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.FrontWheelSpeedSensorAssemblyTest;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.FrontendSoftwareVersion;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.GearboxHwVersion;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.GearboxProductId;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.GearboxSerialNumber;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.GearboxSwVersion;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.GearboxType;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.GearboxVendorId;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.HardwareVersionStr;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.HighPowerPortActive;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.HighPowerPortConfigurableByIbd;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.Language;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.LowPowerPortActive;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.LowPowerPortConfigurableByIbd;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.ManufacturerName;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.ManufacturingDateUnformatted;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.MapSoftwareVersion;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.MaxAssistanceSpeed;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.MaxSpeed;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.MaximumChargingCurrent;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.MaximumGearRatio;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.MaximumPackTemperature;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.MinimumCellVoltage;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.MinimumGearRatio;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.MinimumPackTemperature;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.ModelYear;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.ModemFirmwareVersion;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.MultiPurposePortConfigurableByIbd;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.MultiPurposePowerPort;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.NumberOfChargeCycles;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.NumberOfFrontWheelSlipEvents;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.NumberOfGears;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.NumberOfRearWheelLiftEvents;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.NyonBatteryChargeValue;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.OemBikeId;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.OemBikeModelId;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.OemBrandName;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.OemFreeTextField;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.OemManufacturingDate;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.OemManufacturingLine;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.OemManufacturingLocation;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.PresentCellTemperature;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.PresentCellVoltage;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.PrimarySpeedSource;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.PurionBatteryChargeState;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.RangeExtenderReady;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.RearWheelCircumferenceChecksum;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.RearWheelCircumferenceOem;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.RearWheelCircumferenceUser;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.RearWheelSpeedSensorAssemblyTest;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.SecondarySpeedSource;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.SoftwareVersionStr;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.StartupAssistModeConfiguration;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.StateOfChargeBbp;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.StatusDisablerFunction;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.SystemLockFeatureEnabled;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.SystemLocked;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.Time;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.TimeFormat;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.TimeZone;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.TripDistance;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.TripTime;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.TuningFlag;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.Units;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.WalkAssistConfigurableIbd;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.WalkAssistEnabledIbd;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.WalkAssistanceMaxSpeed;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.WrappedHardwareDetailId;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.WssTestStatusBack;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.WssTestStatusFront;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.Bes3MultiPurposePortConfiguration;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.Bes3OemPortConfiguration;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2AbsSynchronizationStatus;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2BduLightOutput;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2BikeCategory;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2BikeLightConfiguration;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2BuiLanguage;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2BuiPurionBatteryChargeState;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2GearboxType;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2ModelYear;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2VendorId;
import com.bosch.ebike.diagnostic.service.bes3.data.Bes3BikeCategory;
import com.bosch.ebike.diagnostic.service.bes3.data.Bes3BikeLightConfiguration;
import com.bosch.ebike.diagnostic.service.bes3.data.Bes3BikeLightConfigurationEnum;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import com.vdurmont.semver4j.Semver;
import java.nio.ByteBuffer;
import java.time.Instant;
import java.time.LocalDate;
import java.time.format.FormatStyle;
import java.util.Arrays;
import java.util.Locale;
import java.util.UUID;
import javafx.beans.binding.StringBinding;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.UByte;
import kotlin.UShort;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlinbruecke.KotlinBruecke;
import org.apache.commons.codec.binary.Hex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0090\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B/\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ\u001c\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013J\u001c\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u0016J\u001c\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00180\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u0018J\u001c\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013J!\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001b0\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u001b\u00a2\u0006\u0002\u0010\u001cJ!\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001b0\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u001b\u00a2\u0006\u0002\u0010\u001cJ!\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001b0\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u001b\u00a2\u0006\u0002\u0010\u001cJ!\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001b0\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u001b\u00a2\u0006\u0002\u0010\u001cJ\u001c\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013J\u001c\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013J!\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020$0\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010#\u00a2\u0006\u0002\u0010%J\u001c\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013J\u001c\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u0016J'\u0010(\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u00130\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010)\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0002\b*J'\u0010+\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u00130\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010)\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0002\b,J\u001c\u0010-\u001a\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\u00130\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010.J\u001c\u0010/\u001a\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\u00130\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010.J!\u00100\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020$0\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010#\u00a2\u0006\u0002\u0010%J\u001c\u00101\u001a\u000e\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u00020\u00130\u00122\b\u0010\u0014\u001a\u0004\u0018\u000102J\u001c\u00103\u001a\u000e\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u00020\u00130\u00122\b\u0010\u0014\u001a\u0004\u0018\u000102J\u001c\u00104\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013J\u001c\u00105\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013J\u001c\u00106\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013J\u001c\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013J\u001c\u00108\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013J\u001c\u00109\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013J\u001c\u0010:\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013J!\u0010;\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020$0\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010#\u00a2\u0006\u0002\u0010%J!\u0010<\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020$0\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010#\u00a2\u0006\u0002\u0010%J\u001c\u0010=\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u0016J\u001c\u0010>\u001a\u000e\u0012\u0004\u0012\u00020?\u0012\u0004\u0012\u00020\u00130\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010?J\u001c\u0010@\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013J\u001c\u0010A\u001a\u000e\u0012\u0004\u0012\u00020B\u0012\u0004\u0012\u00020\u00130\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010BJ!\u0010C\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020D0\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u001b\u00a2\u0006\u0002\u0010\u001cJ!\u0010E\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020$0\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010#\u00a2\u0006\u0002\u0010%J\u001c\u0010F\u001a\u000e\u0012\u0004\u0012\u00020G\u0012\u0004\u0012\u00020\u00130\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010GJ\u001c\u0010H\u001a\u000e\u0012\u0004\u0012\u00020I\u0012\u0004\u0012\u00020\u00130\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010IJ\u001c\u0010J\u001a\u000e\u0012\u0004\u0012\u00020K\u0012\u0004\u0012\u00020\u00130\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010KJ\u001c\u0010L\u001a\u000e\u0012\u0004\u0012\u00020M\u0012\u0004\u0012\u00020\u00130\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010MJ\u001c\u0010N\u001a\u000e\u0012\u0004\u0012\u00020O\u0012\u0004\u0012\u00020\u00130\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010OJ!\u0010P\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020$0\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010#\u00a2\u0006\u0002\u0010%J!\u0010Q\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020$0\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010#\u00a2\u0006\u0002\u0010%J\u001c\u0010R\u001a\u000e\u0012\u0004\u0012\u00020S\u0012\u0004\u0012\u00020\u00130\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010SJ\u001c\u0010T\u001a\u000e\u0012\u0004\u0012\u00020U\u0012\u0004\u0012\u00020\u001b0\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010UJ!\u0010V\u001a\u000e\u0012\u0004\u0012\u00020D\u0012\u0004\u0012\u00020D0\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010D\u00a2\u0006\u0002\u0010WJ!\u0010X\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001b0\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u001b\u00a2\u0006\u0002\u0010\u001cJ!\u0010Y\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001b0\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u001b\u00a2\u0006\u0002\u0010\u001cJ\u001c\u0010Z\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013J\u001c\u0010[\u001a\u000e\u0012\u0004\u0012\u00020?\u0012\u0004\u0012\u00020\u00130\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010?J\u001c\u0010\\\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013J!\u0010]\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001b0\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u001b\u00a2\u0006\u0002\u0010\u001cJ\u001c\u0010^\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u0016J!\u0010_\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001b0\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u001b\u00a2\u0006\u0002\u0010\u001cJ!\u0010`\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001b0\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u001b\u00a2\u0006\u0002\u0010\u001cJ\u001c\u0010a\u001a\u000e\u0012\u0004\u0012\u00020b\u0012\u0004\u0012\u00020\u00130\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010bJ!\u0010c\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020$0\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010#\u00a2\u0006\u0002\u0010%J\u001c\u0010d\u001a\u000e\u0012\u0004\u0012\u00020e\u0012\u0004\u0012\u00020\u00130\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010eJ!\u0010f\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020$0\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010#\u00a2\u0006\u0002\u0010%J!\u0010g\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001b0\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u001b\u00a2\u0006\u0002\u0010\u001cJ!\u0010h\u001a\u000e\u0012\u0004\u0012\u00020D\u0012\u0004\u0012\u00020D0\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010D\u00a2\u0006\u0002\u0010WJ!\u0010i\u001a\u000e\u0012\u0004\u0012\u00020j\u0012\u0004\u0012\u00020D0\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010j\u00a2\u0006\u0002\u0010kJ!\u0010l\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020$0\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010#\u00a2\u0006\u0002\u0010%J!\u0010m\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020$0\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010#\u00a2\u0006\u0002\u0010%J\u001c\u0010n\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013J!\u0010o\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020$0\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010#\u00a2\u0006\u0002\u0010%J!\u0010p\u001a\u000e\u0012\u0004\u0012\u00020j\u0012\u0004\u0012\u00020j0\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010j\u00a2\u0006\u0002\u0010kJ!\u0010q\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001b0\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u001b\u00a2\u0006\u0002\u0010\u001cJ\u001c\u0010r\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013J!\u0010s\u001a\u000e\u0012\u0004\u0012\u00020D\u0012\u0004\u0012\u00020D0\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010D\u00a2\u0006\u0002\u0010WJ\u001c\u0010t\u001a\u000e\u0012\u0004\u0012\u00020u\u0012\u0004\u0012\u00020\u00130\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010uJ\u001c\u0010v\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u0016J\u001c\u0010w\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u0016J!\u0010x\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001b0\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u001b\u00a2\u0006\u0002\u0010\u001cJ\u001c\u0010y\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013J\u001c\u0010z\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u0016J\u001c\u0010{\u001a\u000e\u0012\u0004\u0012\u00020|\u0012\u0004\u0012\u00020|0\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010|J\u001c\u0010}\u001a\u000e\u0012\u0004\u0012\u00020~\u0012\u0004\u0012\u00020~0\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010~J\u001c\u0010\u007f\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u0016J\u001d\u0010\u0080\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u0016J\"\u0010\u0081\u0001\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020$0\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010#\u00a2\u0006\u0002\u0010%J\u001f\u0010\u0082\u0001\u001a\u000f\u0012\u0005\u0012\u00030\u0083\u0001\u0012\u0004\u0012\u00020$0\u00122\t\u0010\u0014\u001a\u0005\u0018\u00010\u0083\u0001J\"\u0010\u0084\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020D0\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u001b\u00a2\u0006\u0002\u0010\u001cJ\u001d\u0010\u0085\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013J\"\u0010\u0086\u0001\u001a\u000e\u0012\u0004\u0012\u00020j\u0012\u0004\u0012\u00020\u00130\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010j\u00a2\u0006\u0002\u0010kJ\"\u0010\u0087\u0001\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020$0\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010#\u00a2\u0006\u0002\u0010%J\u001f\u0010\u0088\u0001\u001a\u000f\u0012\u0005\u0012\u00030\u0083\u0001\u0012\u0004\u0012\u00020$0\u00122\t\u0010\u0014\u001a\u0005\u0018\u00010\u0083\u0001J\u001d\u0010\u0089\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013J\u001d\u0010\u008a\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013J\u001d\u0010\u008b\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00130\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u0018J\u001d\u0010\u008c\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00130\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u0016J\"\u0010\u008d\u0001\u001a\u000e\u0012\u0004\u0012\u00020D\u0012\u0004\u0012\u00020\u001b0\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010D\u00a2\u0006\u0002\u0010WJ\"\u0010\u008e\u0001\u001a\u000e\u0012\u0004\u0012\u00020D\u0012\u0004\u0012\u00020\u001b0\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010D\u00a2\u0006\u0002\u0010WJ\u001f\u0010\u008f\u0001\u001a\u000f\u0012\u0005\u0012\u00030\u0090\u0001\u0012\u0004\u0012\u00020j0\u00122\t\u0010\u0014\u001a\u0005\u0018\u00010\u0090\u0001J\"\u0010\u0091\u0001\u001a\u000e\u0012\u0004\u0012\u00020D\u0012\u0004\u0012\u00020D0\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010D\u00a2\u0006\u0002\u0010WJ\"\u0010\u0092\u0001\u001a\u000e\u0012\u0004\u0012\u00020D\u0012\u0004\u0012\u00020D0\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010D\u00a2\u0006\u0002\u0010WJ\"\u0010\u0093\u0001\u001a\u000e\u0012\u0004\u0012\u00020D\u0012\u0004\u0012\u00020D0\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010D\u00a2\u0006\u0002\u0010WJ\"\u0010\u0094\u0001\u001a\u000e\u0012\u0004\u0012\u00020D\u0012\u0004\u0012\u00020D0\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010D\u00a2\u0006\u0002\u0010WJ\"\u0010\u0095\u0001\u001a\u000e\u0012\u0004\u0012\u00020D\u0012\u0004\u0012\u00020D0\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010D\u00a2\u0006\u0002\u0010WJ\"\u0010\u0096\u0001\u001a\u000e\u0012\u0004\u0012\u00020D\u0012\u0004\u0012\u00020D0\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010D\u00a2\u0006\u0002\u0010WJ\u001f\u0010\u0097\u0001\u001a\u000f\u0012\u0005\u0012\u00030\u0098\u0001\u0012\u0004\u0012\u00020\u00130\u00122\t\u0010\u0014\u001a\u0005\u0018\u00010\u0098\u0001J\u001d\u0010\u0099\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013J\u001f\u0010\u009a\u0001\u001a\u000f\u0012\u0005\u0012\u00030\u009b\u0001\u0012\u0004\u0012\u00020$0\u00122\t\u0010\u0014\u001a\u0005\u0018\u00010\u009b\u0001J\u001f\u0010\u009c\u0001\u001a\u000f\u0012\u0005\u0012\u00030\u009d\u0001\u0012\u0004\u0012\u00020\u00130\u00122\t\u0010\u0014\u001a\u0005\u0018\u00010\u009d\u0001J\"\u0010\u009e\u0001\u001a\u000e\u0012\u0004\u0012\u00020D\u0012\u0004\u0012\u00020\u001b0\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010D\u00a2\u0006\u0002\u0010WJ\"\u0010\u009f\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001b0\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u001b\u00a2\u0006\u0002\u0010\u001cJ\"\u0010\u00a0\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001b0\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u001b\u00a2\u0006\u0002\u0010\u001cJ\u001d\u0010\u00a1\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013J\u001d\u0010\u00a2\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013J\u001d\u0010\u00a3\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013J\u001d\u0010\u00a4\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013J\u001d\u0010\u00a5\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00130\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u0018J\u001d\u0010\u00a6\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013J\u001d\u0010\u00a7\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013J\u001d\u0010\u00a8\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013J\"\u0010\u00a9\u0001\u001a\u000e\u0012\u0004\u0012\u00020D\u0012\u0004\u0012\u00020D0\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010D\u00a2\u0006\u0002\u0010WJ\"\u0010\u00aa\u0001\u001a\u000e\u0012\u0004\u0012\u00020D\u0012\u0004\u0012\u00020D0\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010D\u00a2\u0006\u0002\u0010WJ\u001f\u0010\u00ab\u0001\u001a\u000f\u0012\u0005\u0012\u00030\u00ac\u0001\u0012\u0004\u0012\u00020\u00130\u00122\t\u0010\u0014\u001a\u0005\u0018\u00010\u00ac\u0001J\u001d\u0010\u00ad\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013J\u001f\u0010\u00ae\u0001\u001a\u000f\u0012\u0005\u0012\u00030\u00af\u0001\u0012\u0004\u0012\u00020$0\u00122\t\u0010\u0014\u001a\u0005\u0018\u00010\u00af\u0001J\"\u0010\u00b0\u0001\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020$0\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010#\u00a2\u0006\u0002\u0010%J+\u0010\u00b1\u0001\u001a\u000f\u0012\u0005\u0012\u00030\u00b2\u0001\u0012\u0004\u0012\u00020\u00130\u00122\t\u0010\u0014\u001a\u0005\u0018\u00010\u00b2\u0001\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0003\b\u00b3\u0001J\"\u0010\u00b4\u0001\u001a\u000e\u0012\u0004\u0012\u00020D\u0012\u0004\u0012\u00020D0\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010D\u00a2\u0006\u0002\u0010WJ\"\u0010\u00b5\u0001\u001a\u000e\u0012\u0004\u0012\u00020D\u0012\u0004\u0012\u00020D0\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010D\u00a2\u0006\u0002\u0010WJ\u001d\u0010\u00b6\u0001\u001a\u000e\u0012\u0004\u0012\u00020u\u0012\u0004\u0012\u00020\u00130\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010uJ\u001f\u0010\u00b7\u0001\u001a\u000f\u0012\u0005\u0012\u00030\u00b8\u0001\u0012\u0004\u0012\u00020\u00130\u00122\t\u0010\u0014\u001a\u0005\u0018\u00010\u00b8\u0001J\u001d\u0010\u00b9\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013J\"\u0010\u00ba\u0001\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020$0\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010#\u00a2\u0006\u0002\u0010%J\u001d\u0010\u00bb\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u0016J\"\u0010\u00bc\u0001\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020$0\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010#\u00a2\u0006\u0002\u0010%J\u001f\u0010\u00bd\u0001\u001a\u000f\u0012\u0005\u0012\u00030\u00be\u0001\u0012\u0004\u0012\u00020\u00130\u00122\t\u0010\u0014\u001a\u0005\u0018\u00010\u00be\u0001J&\u0010\u00bf\u0001\u001a\u0010\u0012\u0005\u0012\u00030\u00c0\u0001\u0012\u0005\u0012\u00030\u00c0\u00010\u00122\t\u0010\u0014\u001a\u0005\u0018\u00010\u00c0\u0001\u00a2\u0006\u0003\u0010\u00c1\u0001J \u0010\u00c2\u0001\u001a\u0010\u0012\u0005\u0012\u00030\u00c3\u0001\u0012\u0005\u0012\u00030\u00c3\u00010\u00122\t\u0010\u0014\u001a\u0005\u0018\u00010\u00c3\u0001J \u0010\u00c4\u0001\u001a\u0010\u0012\u0005\u0012\u00030\u00c3\u0001\u0012\u0005\u0012\u00030\u00c3\u00010\u00122\t\u0010\u0014\u001a\u0005\u0018\u00010\u00c3\u0001J\"\u0010\u00c5\u0001\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020$0\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010#\u00a2\u0006\u0002\u0010%J\"\u0010\u00c6\u0001\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020$0\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010#\u00a2\u0006\u0002\u0010%J\u001f\u0010\u00c7\u0001\u001a\u000f\u0012\u0005\u0012\u00030\u00c8\u0001\u0012\u0004\u0012\u00020\u00130\u00122\t\u0010\u0014\u001a\u0005\u0018\u00010\u00c8\u0001J\u001f\u0010\u00c9\u0001\u001a\u000f\u0012\u0005\u0012\u00030\u00ca\u0001\u0012\u0004\u0012\u00020\u00130\u00122\t\u0010\u0014\u001a\u0005\u0018\u00010\u00ca\u0001J\u001f\u0010\u00cb\u0001\u001a\u000f\u0012\u0005\u0012\u00030\u00cc\u0001\u0012\u0004\u0012\u00020\u00130\u00122\t\u0010\u0014\u001a\u0005\u0018\u00010\u00cc\u0001J\u001d\u0010\u00cd\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013J\u001f\u0010\u00ce\u0001\u001a\u000f\u0012\u0005\u0012\u00030\u00cf\u0001\u0012\u0004\u0012\u00020$0\u00122\t\u0010\u0014\u001a\u0005\u0018\u00010\u00cf\u0001J\"\u0010\u00d0\u0001\u001a\u000e\u0012\u0004\u0012\u00020D\u0012\u0004\u0012\u00020D0\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010D\u00a2\u0006\u0002\u0010WJ+\u0010\u00d1\u0001\u001a\u000f\u0012\u0005\u0012\u00030\u00d2\u0001\u0012\u0004\u0012\u00020\u00130\u00122\t\u0010\u0014\u001a\u0005\u0018\u00010\u00d2\u0001\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0003\b\u00d3\u0001J-\u0010\u00d4\u0001\u001a\u000f\u0012\u0005\u0012\u00030\u00d5\u0001\u0012\u0004\u0012\u00020$0\u00122\f\u0010\u00d6\u0001\u001a\u0007\u0012\u0002\b\u00030\u00d7\u00012\t\u0010\u0014\u001a\u0005\u0018\u00010\u00d5\u0001J\u001f\u0010\u00d8\u0001\u001a\u000f\u0012\u0005\u0012\u00030\u00d9\u0001\u0012\u0004\u0012\u00020\u00130\u00122\t\u0010\u0014\u001a\u0005\u0018\u00010\u00d9\u0001J\"\u0010\u00da\u0001\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020$0\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010#\u00a2\u0006\u0002\u0010%J\"\u0010\u00db\u0001\u001a\u000e\u0012\u0004\u0012\u00020D\u0012\u0004\u0012\u00020D0\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010D\u00a2\u0006\u0002\u0010WJ\"\u0010\u00dc\u0001\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020$0\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010#\u00a2\u0006\u0002\u0010%J)\u0010\u00dd\u0001\u001a\n\u0012\u0005\u0012\u0003H\u00df\u00010\u00de\u0001\"\u0005\b\u0000\u0010\u00df\u00012\u000f\u0010\u00e0\u0001\u001a\n\u0012\u0005\u0012\u0003H\u00df\u00010\u00e1\u0001H\u0002R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b\u00a1\u001e0\u0001\n\u0002\b\u0019\u00a8\u0006\u00e2\u0001",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/BdDetailInfoListNew;",
         "",
         "formatter",
         "Lcom/bosch/ebike/diagnostic/base/ui/style/BdFormatter;",
         "configurationDetailsI18n",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/ConfigurationDetailsI18n;",
         "typeTranslator",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/TypeTranslator;",
         "languageWrapper",
         "Lcom/bosch/ebike/diagnostic/base/ui/style/LanguageWrapper;",
         "propertiesFactory",
         "Lcom/bosch/ebike/diagnostic/base/ui/i18n/BdPropertiesFactory;",
         "(Lcom/bosch/ebike/diagnostic/base/ui/style/BdFormatter;Lcom/bosch/ebike/diagnostic/bdp/ui/data/ConfigurationDetailsI18n;Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/TypeTranslator;Lcom/bosch/ebike/diagnostic/base/ui/style/LanguageWrapper;Lcom/bosch/ebike/diagnostic/base/ui/i18n/BdPropertiesFactory;)V",
         "componentTexts",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/data/details/provider/BdDetailsSharedComponentDetailsTexts;",
         "systemTexts",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/BdDetailsSharedSystemDetailsTexts;",
         "getAbsCalibrationType",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/BdDetailInfoNew;",
         "",
         "detailValue",
         "getAbsHardwareVersion",
         "Lcom/vdurmont/semver4j/Semver;",
         "getAbsManufactureDate",
         "Ljava/time/LocalDate;",
         "getAbsMode",
         "getAbsNumberOfControls",
         "",
         "(Ljava/lang/Integer;)Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/BdDetailInfoNew;",
         "getAbsNumberOfFrontWheelSlipEvents",
         "getAbsNumberOfRearWheelLiftEvents",
         "getAbsNumberOfSoftwareUpdates",
         "getAbsPartNumberHydraulicUnit",
         "getAbsPartNumberKit",
         "getAbsReleasedAfterAssembly",
         "",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/data/details/provider/BooleanText;",
         "(Ljava/lang/Boolean;)Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/BdDetailInfoNew;",
         "getAbsSerialNumber",
         "getAbsSoftwareVersion",
         "getAbsVariantChecksum",
         "Lkotlin/UByte;",
         "getAbsVariantChecksum-3swpYEE",
         "getAbsVariantId",
         "getAbsVariantId-3swpYEE",
         "getAbsWssTestStatusBack",
         "Lcom/bosch/ebike/diagnostic/data/AbsWssTestStatus;",
         "getAbsWssTestStatusFront",
         "getAlarmFeatureEnabledConfiguration",
         "getAlarmFeatureSettingsMotionAlarm",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/data/connectmodule/AlarmFeatureSetting;",
         "getAlarmFeatureSettingsSignificantMotionAlarm",
         "getApplicationGearshiftCurrentId",
         "getApplicationGearshiftCurrentName",
         "getApplicationId",
         "getApplicationProductCurrentId",
         "getApplicationProductCurrentName",
         "getApplicationRegioSpeedCurrentId",
         "getApplicationRegioSpeedCurrentName",
         "getAutoDownShift",
         "getAutoGearEnabled",
         "getBackendSoftwareVersion",
         "getBatteryCode",
         "",
         "getBatteryKeyLockNumber",
         "getBatteryStatusBcm",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/data/connectmodule/InternalBatteryStatus;",
         "getBatteryVoltageBcm",
         "",
         "getBduLockFeatureEnabled",
         "getBes2AbsSynchronizationStatus",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2AbsSynchronizationStatus;",
         "getBes2BikeCategory",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BikeCategory;",
         "getBes2BikeLightConfiguration",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BikeLightConfiguration;",
         "getBes2language",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BuiLanguage;",
         "getBikeCategory",
         "Lcom/bosch/ebike/diagnostic/service/bes3/data/Bes3BikeCategory;",
         "getBikeLightAvailable",
         "getBikeLightConfigurableIbd",
         "getBikeLightConfiguration",
         "Lcom/bosch/ebike/diagnostic/service/bes3/data/Bes3BikeLightConfiguration;",
         "getBikeLightOutput",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BduLightOutput;",
         "getBikeLightPower",
         "(Ljava/lang/Double;)Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/BdDetailInfoNew;",
         "getBleBatteryCharge",
         "getBleComponentId",
         "getBleHwVersion",
         "getBleMacAddress",
         "getBleSwVersion",
         "getBleVendorId",
         "getBootloaderSoftwareVersion",
         "getBrakeHoseLengthFromFrontAntiLockBrakeSystemToWheelCaliper",
         "getBrakeHoseLengthFromMasterCylinderToFrontAntiLockBrakeSystem",
         "getComponentLockNonceBdu",
         "Lcom/bosch/ebike/bes3/messagebus/ComponentLockConfiguration;",
         "getComponentLockedBdu",
         "getComponentType",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2ComponentType;",
         "getConnectModuleReady",
         "getDefaultGear",
         "getDeliveredAhOverLifetime",
         "getDeliveredWhOverLifetime",
         "",
         "(Ljava/lang/Long;)Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/BdDetailInfoNew;",
         "getDisablerFunction",
         "getDisablerFunctionStatus",
         "getDisablerRecoveryIdentifier",
         "getDriveOffEnabled",
         "getDurationInThermalProtection",
         "getFrontBrakeDiscSize",
         "getFrontBrakeFoundation",
         "getFrontWheelCircumference",
         "getFrontWheelSpeedSensorAssemblyTest",
         "Lcom/bosch/ebike/bes3/messagebus/TestResultEnumType$TestResultEnum;",
         "getFrontendSoftwareVersion",
         "getGearboxHwVersion",
         "getGearboxProductId",
         "getGearboxSerialNumber",
         "getGearboxSoftwareVersion",
         "getGearboxType",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2GearboxType;",
         "getGearboxVendorId",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2VendorId;",
         "getHardwareSoftwareVersion",
         "getHardwareVersion",
         "getHighPowerPortActive",
         "getHighPowerPortConfigurableByIbd",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/Bes3OemPortConfiguration;",
         "getInternalBatteryVoltageBrc",
         "getLanguage",
         "getLatestGnssTimestamp",
         "getLowPowerPortActive",
         "getLowPowerPortConfigurableByIbd",
         "getManufacturerName",
         "getManufacturingDate",
         "getManufacturingDateUnformatted",
         "getMapSoftwareVersion",
         "getMaxAssistantSpeed",
         "getMaxSpeed",
         "getMaximumAvailableMotorTorque",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/data/MaximumMotorTorque;",
         "getMaximumChargingCurrent",
         "getMaximumGearRatio",
         "getMaximumPackTemperature",
         "getMinimumCellVoltage",
         "getMinimumGearRatio",
         "getMinimumPackTemperature",
         "getModelYear",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2ModelYear;",
         "getModemFirmwareVersion",
         "getMultiPurposePortConfigurableByIbd",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/Bes3MultiPurposePortConfiguration;",
         "getMultiPurposePowerPort",
         "Lcom/bosch/ebike/bes3/messagebus/MultiPurposePortConfigurationEnumType$MultiPurposePortConfigurationEnum;",
         "getNumberOfChargeCycles",
         "getNumberOfGears",
         "getNyonBatteryChargeValue",
         "getOemBikeId",
         "getOemBikeModelId",
         "getOemBrandName",
         "getOemFreeTextField",
         "getOemManufacturingDate",
         "getOemManufacturingLine",
         "getOemManufacturingLocation",
         "getPartNumber",
         "getPresentCellTemperature",
         "getPresentCellVoltage",
         "getPrimarySpeedSource",
         "Lcom/bosch/ebike/bes3/messagebus/SpeedSourceConfigurationEnumType$SpeedSourceConfigurationEnum;",
         "getProductCode",
         "getPurionBatteryChargeState",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BuiPurionBatteryChargeState;",
         "getRangeExtenderReady",
         "getRearWheelCircumferenceChecksum",
         "Lkotlin/UShort;",
         "getRearWheelCircumferenceChecksum-ffyZV3s",
         "getRearWheelCircumferenceOem",
         "getRearWheelCircumferenceUser",
         "getRearWheelSpeedSensorAssemblyTest",
         "getSecondarySpeedSource",
         "Lcom/bosch/ebike/bes3/messagebus/OemSpeedSourceConfiguration;",
         "getSerialNumber",
         "getShippingMode",
         "getSoftwareVersion",
         "getSpeedManipulation",
         "getStartAssistModeConfiguration",
         "Lcom/bosch/ebike/bes3/messagebus/StartAssistModePositionEnumType$StartAssistModePositionEnum;",
         "getStateOfChargeBbp",
         "",
         "(Ljava/lang/Short;)Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/BdDetailInfoNew;",
         "getSystemIdBdu",
         "Ljava/util/UUID;",
         "getSystemIdBrc",
         "getSystemLockFeatureEnabled",
         "getSystemLocked",
         "getTimeBrc",
         "Ljava/time/Instant;",
         "getTimeBrcOld",
         "Lcom/bosch/ebike/bes3/messagebus/Timestamp;",
         "getTimeFormat",
         "Lcom/bosch/ebike/diagnostic/data/BikeTimeFormat;",
         "getTimeZone",
         "getTransportationModeConfiguration",
         "Lcom/bosch/ebike/bes3/messagebus/TransportationModeConfiguration;",
         "getTripDistance",
         "getTripTime",
         "Lkotlin/time/Duration;",
         "getTripTime-BwNAW2A",
         "getTuningDetection",
         "Lcom/bosch/ebike/bes3/messagebus/TuningDetectionInformation;",
         "detailId",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
         "getUnits",
         "Lcom/bosch/ebike/diagnostic/data/BikeUnits;",
         "getWalkAssistConfigurableIbd",
         "getWalkAssistConfigurationMaximumSpeed",
         "getWalkAssistEnabled",
         "wrap",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$WrappedHardwareDetailId;",
         "T",
         "hardwareId",
         "Lcom/bosch/ebike/diagnostic/feature/common/detail/HardwareDetailId;",
         "bdp-ui"
   }
)
@ExperimentalUnsignedTypes
public final class BdDetailInfoListNew {
   @NotNull
   private final BdFormatter formatter;
   @NotNull
   private final ConfigurationDetailsI18n configurationDetailsI18n;
   @NotNull
   private final TypeTranslator typeTranslator;
   @NotNull
   private final LanguageWrapper languageWrapper;
   @NotNull
   private BdDetailsSharedComponentDetailsTexts componentTexts;
   @NotNull
   private BdDetailsSharedSystemDetailsTexts systemTexts;

   @Inject
   public BdDetailInfoListNew(
      @NotNull BdFormatter formatter,
      @NotNull ConfigurationDetailsI18n configurationDetailsI18n,
      @NotNull TypeTranslator typeTranslator,
      @NotNull LanguageWrapper languageWrapper,
      @NotNull BdPropertiesFactory propertiesFactory
   ) {
      super();
      Intrinsics.checkNotNullParameter(formatter, "formatter");
      Intrinsics.checkNotNullParameter(configurationDetailsI18n, "configurationDetailsI18n");
      Intrinsics.checkNotNullParameter(typeTranslator, "typeTranslator");
      Intrinsics.checkNotNullParameter(languageWrapper, "languageWrapper");
      Intrinsics.checkNotNullParameter(propertiesFactory, "propertiesFactory");
      this.formatter = formatter;
      this.configurationDetailsI18n = configurationDetailsI18n;
      this.typeTranslator = typeTranslator;
      this.languageWrapper = languageWrapper;
      TextProperties var10001 = propertiesFactory.createTextProperties(BdDetailsSharedComponentDetailsTexts.class);
      Intrinsics.checkNotNullExpressionValue(var10001, "propertiesFactory.create\u2026DetailsTexts::class.java)");
      this.componentTexts = (BdDetailsSharedComponentDetailsTexts)var10001;
      var10001 = propertiesFactory.createTextProperties(BdDetailsSharedSystemDetailsTexts.class);
      Intrinsics.checkNotNullExpressionValue(var10001, "propertiesFactory.create\u2026DetailsTexts::class.java)");
      this.systemTexts = (BdDetailsSharedSystemDetailsTexts)var10001;
   }

   private final <T> WrappedHardwareDetailId<T> wrap(HardwareDetailId<T> hardwareId) {
      return new WrappedHardwareDetailId<>(hardwareId);
   }

   @NotNull
   public final BdDetailInfoNew<String, String> getPartNumber(@Nullable String detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = this.wrap(PartNumber.INSTANCE);
      StringBinding var10002 = this.componentTexts.partNumber();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.partNumber()");
      return var10000.create(var10001, var10002, detailValue).setConverter(new BdDetailInfoListNew.getPartNumber$1(this.formatter)).build();
   }

   @NotNull
   public final BdDetailInfoNew<String, String> getProductCode(@Nullable String detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = this.wrap(ProductCode.INSTANCE);
      StringBinding var10002 = this.componentTexts.productCode();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.productCode()");
      return var10000.simple(var10001, var10002, detailValue);
   }

   @NotNull
   public final BdDetailInfoNew<String, String> getSerialNumber(@Nullable String detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = this.wrap(SerialNumber.INSTANCE);
      StringBinding var10002 = this.componentTexts.serialNumber();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.serialNumber()");
      return var10000.simple(var10001, var10002, detailValue);
   }

   @NotNull
   public final BdDetailInfoNew<String, String> getManufacturingDate(@Nullable String detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = this.wrap(ManufacturingDate.INSTANCE);
      StringBinding var10002 = this.componentTexts.dateOfManufacture();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.dateOfManufacture()");
      return var10000.simple(var10001, var10002, detailValue);
   }

   @NotNull
   public final BdDetailInfoNew<Semver, Semver> getHardwareVersion(@Nullable Semver detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = this.wrap(HardwareVersion.INSTANCE);
      StringBinding var10002 = this.componentTexts.hwVersion();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.hwVersion()");
      return var10000.simple(var10001, var10002, detailValue);
   }

   @NotNull
   public final BdDetailInfoNew<Semver, Semver> getHardwareSoftwareVersion(@Nullable Semver detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = this.wrap(HardwareSoftwareVersion.INSTANCE);
      StringBinding var10002 = this.componentTexts.hwSwVersion();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.hwSwVersion()");
      return var10000.simple(var10001, var10002, detailValue);
   }

   @NotNull
   public final BdDetailInfoNew<Semver, Semver> getBootloaderSoftwareVersion(@Nullable Semver detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = this.wrap(BootloaderSoftwareVersion.INSTANCE);
      StringBinding var10002 = this.componentTexts.blSwVersion();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.blSwVersion()");
      return var10000.simple(var10001, var10002, detailValue);
   }

   @NotNull
   public final BdDetailInfoNew<Semver, Semver> getSoftwareVersion(@Nullable Semver detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = this.wrap(SoftwareVersion.INSTANCE);
      StringBinding var10002 = this.componentTexts.swVersion();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.swVersion()");
      return var10000.simple(var10001, var10002, detailValue);
   }

   @NotNull
   public final BdDetailInfoNew<Integer, Integer> getFrontBrakeDiscSize(@Nullable Integer detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = AbsBrakeDiskSizeFront.INSTANCE;
      StringBinding var10002 = this.componentTexts.absBrakeDiscSizeFront();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.absBrakeDiscSizeFront()");
      return var10000.create(var10001, var10002, detailValue).setUnitHint(UnitHint.MM).build();
   }

   @NotNull
   public final BdDetailInfoNew<String, String> getAbsCalibrationType(@Nullable String detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = AbsCalibrationType.INSTANCE;
      StringBinding var10002 = this.componentTexts.absCalibrationType();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.absCalibrationType()");
      return var10000.create(var10001, var10002, detailValue)
         .setConverterBinding(new BdDetailInfoListNew.getAbsCalibrationType$1(this.configurationDetailsI18n))
         .build();
   }

   @NotNull
   public final BdDetailInfoNew<TestResultEnum, String> getFrontWheelSpeedSensorAssemblyTest(@Nullable TestResultEnum detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = FrontWheelSpeedSensorAssemblyTest.INSTANCE;
      StringBinding var10002 = this.componentTexts.absFrontWheelSpeedSensorTest();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.absFrontWheelSpeedSensorTest()");
      return var10000.create(var10001, var10002, detailValue)
         .setConverter(new BdDetailInfoListNew.getFrontWheelSpeedSensorAssemblyTest$1(AbsWssTestStatus.Companion))
         .chainConverterBinding(new BdDetailInfoListNew.getFrontWheelSpeedSensorAssemblyTest$2(this.configurationDetailsI18n))
         .build();
   }

   @NotNull
   public final BdDetailInfoNew<TestResultEnum, String> getRearWheelSpeedSensorAssemblyTest(@Nullable TestResultEnum detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = RearWheelSpeedSensorAssemblyTest.INSTANCE;
      StringBinding var10002 = this.componentTexts.absRearWheelSpeedSensorTest();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.absRearWheelSpeedSensorTest()");
      return var10000.create(var10001, var10002, detailValue)
         .setConverter(new BdDetailInfoListNew.getRearWheelSpeedSensorAssemblyTest$1(AbsWssTestStatus.Companion))
         .chainConverterBinding(new BdDetailInfoListNew.getRearWheelSpeedSensorAssemblyTest$2(this.configurationDetailsI18n))
         .build();
   }

   @NotNull
   public final BdDetailInfoNew<String, String> getFrontBrakeFoundation(@Nullable String detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = AbsBrakeFoundationFront.INSTANCE;
      StringBinding var10002 = this.componentTexts.absBrakeFoundationFront();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.absBrakeFoundationFront()");
      return var10000.create(var10001, var10002, detailValue)
         .setConverterBinding(new BdDetailInfoListNew.getFrontBrakeFoundation$1(this.configurationDetailsI18n))
         .build();
   }

   @NotNull
   public final BdDetailInfoNew<Integer, Integer> getBrakeHoseLengthFromFrontAntiLockBrakeSystemToWheelCaliper(@Nullable Integer detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = AbsBrakeHoseLengthFromCaliper.INSTANCE;
      StringBinding var10002 = this.componentTexts.brakeHoseLengthFromFrontAntiLockBrakeSystemToWheelCaliper();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.brakeHose\u2026akeSystemToWheelCaliper()");
      return var10000.create(var10001, var10002, detailValue).setUnitHint(UnitHint.MM).build();
   }

   @NotNull
   public final BdDetailInfoNew<Integer, Integer> getBrakeHoseLengthFromMasterCylinderToFrontAntiLockBrakeSystem(@Nullable Integer detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = AbsBrakeHoseLengthFromMasterCylinder.INSTANCE;
      StringBinding var10002 = this.componentTexts.brakeHoseLengthFromMasterCylinderToFrontAntiLockBrakeSystem();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.brakeHose\u2026rontAntiLockBrakeSystem()");
      return var10000.create(var10001, var10002, detailValue).setUnitHint(UnitHint.MM).build();
   }

   @NotNull
   public final BdDetailInfoNew<String, String> getAbsMode(@Nullable String detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = AbsMode.INSTANCE;
      StringBinding var10002 = this.componentTexts.absMode();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.absMode()");
      return var10000.create(var10001, var10002, detailValue).build();
   }

   @NotNull
   public final BdDetailInfoNew<Boolean, BooleanText> getAbsReleasedAfterAssembly(@Nullable Boolean detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = AbsReleasedAfterAssembly.INSTANCE;
      StringBinding var10002 = this.componentTexts.absStatusSynchronization();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.absStatusSynchronization()");
      BdDetailInfoBuilderNew var2 = var10000.create(var10001, var10002, detailValue);
      Function1 var3 = BooleanTranslator.booleanToYesNo();
      Intrinsics.checkNotNullExpressionValue(var3, "booleanToYesNo()");
      return var2.setConverter(var3).build();
   }

   @NotNull
   public final BdDetailInfoNew<Double, Double> getFrontWheelCircumference(@Nullable Double detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = FrontWheelCircumference.INSTANCE;
      StringBinding var10002 = this.systemTexts.frontWheelCircumference();
      Intrinsics.checkNotNullExpressionValue(var10002, "systemTexts.frontWheelCircumference()");
      return var10000.create(var10001, var10002, detailValue).setUnitHint(UnitHint.MM).build();
   }

   @NotNull
   public final BdDetailInfoNew<Short, Short> getStateOfChargeBbp(@Nullable Short detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = StateOfChargeBbp.INSTANCE;
      StringBinding var10002 = this.componentTexts.stateOfCharge();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.stateOfCharge()");
      return var10000.create(var10001, var10002, detailValue).setUnitHint(UnitHint.PERCENT).build();
   }

   @NotNull
   public final BdDetailInfoNew<Double, Double> getPresentCellVoltage(@Nullable Double detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = PresentCellVoltage.INSTANCE;
      StringBinding var10002 = this.componentTexts.presentCellVoltage();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.presentCellVoltage()");
      return var10000.create(var10001, var10002, detailValue).setUnitHint(UnitHint.VOLT).setNumberFormat("#0.0").build();
   }

   @NotNull
   public final BdDetailInfoNew<Double, Double> getMaximumPackTemperature(@Nullable Double detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = MaximumPackTemperature.INSTANCE;
      StringBinding var10002 = this.componentTexts.maximumPackTemperature();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.maximumPackTemperature()");
      return var10000.create(var10001, var10002, detailValue).setUnitHint(UnitHint.TEMPERATURE).setNumberFormat("#0.0").build();
   }

   @NotNull
   public final BdDetailInfoNew<Double, Double> getMinimumPackTemperature(@Nullable Double detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = MinimumPackTemperature.INSTANCE;
      StringBinding var10002 = this.componentTexts.minimumPackTemperature();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.minimumPackTemperature()");
      return var10000.create(var10001, var10002, detailValue).setUnitHint(UnitHint.TEMPERATURE).setNumberFormat("#0.0").build();
   }

   @NotNull
   public final BdDetailInfoNew<Long, Long> getDurationInThermalProtection(@Nullable Long detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = DurationInThermalProtection.INSTANCE;
      StringBinding var10002 = this.componentTexts.durationInThermalProtection();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.durationInThermalProtection()");
      return var10000.create(var10001, var10002, detailValue)
         .setConverter(BdDetailInfoListNew.getDurationInThermalProtection$1.INSTANCE)
         .setUnitHint(UnitHint.MINUTES)
         .build();
   }

   @NotNull
   public final BdDetailInfoNew<Long, Double> getDeliveredWhOverLifetime(@Nullable Long detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = DeliveredWhOverLifetime.INSTANCE;
      StringBinding var10002 = this.componentTexts.deliveredKWhOverLifetime();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.deliveredKWhOverLifetime()");
      return var10000.create(var10001, var10002, detailValue)
         .setConverter(BdDetailInfoListNew.getDeliveredWhOverLifetime$1.INSTANCE)
         .setUnitHint(UnitHint.KILO_WATT_HOURS)
         .setNumberFormat("#0.0")
         .build();
   }

   @NotNull
   public final BdDetailInfoNew<Double, Double> getPresentCellTemperature(@Nullable Double detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = PresentCellTemperature.INSTANCE;
      StringBinding var10002 = this.componentTexts.currentPackTemperature();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.currentPackTemperature()");
      return var10000.create(var10001, var10002, detailValue).setUnitHint(UnitHint.TEMPERATURE).setNumberFormat("#0.0").build();
   }

   @NotNull
   public final BdDetailInfoNew<Double, Integer> getNumberOfChargeCycles(@Nullable Double detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = NumberOfChargeCycles.INSTANCE;
      StringBinding var10002 = this.componentTexts.numberOfChargeCycles();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.numberOfChargeCycles()");
      return var10000.create(var10001, var10002, detailValue).setConverter(BdDetailInfoListNew.getNumberOfChargeCycles$1.INSTANCE).build();
   }

   @NotNull
   public final BdDetailInfoNew<Double, Double> getMaximumChargingCurrent(@Nullable Double detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = MaximumChargingCurrent.INSTANCE;
      StringBinding var10002 = this.componentTexts.maximumChargingCurrent();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.maximumChargingCurrent()");
      return var10000.create(var10001, var10002, detailValue).setUnitHint(UnitHint.AMPERE).setNumberFormat("#0.0").build();
   }

   @NotNull
   public final BdDetailInfoNew<String, String> getBatteryKeyLockNumber(@Nullable String detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = BatteryKeyLockNumber.INSTANCE;
      StringBinding var10002 = this.systemTexts.batteryLockKeyNumber();
      Intrinsics.checkNotNullExpressionValue(var10002, "systemTexts.batteryLockKeyNumber()");
      return var10000.simple(var10001, var10002, detailValue);
   }

   @NotNull
   public final BdDetailInfoNew<InternalBatteryStatus, String> getBatteryStatusBcm(@Nullable InternalBatteryStatus detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = BcmBatteryStatus.INSTANCE;
      StringBinding var10002 = this.componentTexts.stateOfCharge();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.stateOfCharge()");
      return var10000.create(var10001, var10002, detailValue)
         .setConverterBinding(new BdDetailInfoListNew.getBatteryStatusBcm$1(this.configurationDetailsI18n))
         .build();
   }

   @NotNull
   public final BdDetailInfoNew<Integer, Double> getBatteryVoltageBcm(@Nullable Integer detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = BcmBatteryVoltage.INSTANCE;
      StringBinding var10002 = this.componentTexts.internalBatterySOC();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.internalBatterySOC()");
      return var10000.create(var10001, var10002, detailValue)
         .setConverter(BdDetailInfoListNew.getBatteryVoltageBcm$1.INSTANCE)
         .setUnitHint(UnitHint.VOLT)
         .setNumberFormat("#0.0")
         .build();
   }

   @NotNull
   public final BdDetailInfoNew<TransportationModeConfiguration, BooleanText> getTransportationModeConfiguration(
      @Nullable TransportationModeConfiguration detailValue
   ) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = BcmTransportationModeConfiguration.INSTANCE;
      StringBinding var10002 = this.componentTexts.transportModeActivated();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.transportModeActivated()");
      BdDetailInfoBuilderNew var2 = var10000.create(var10001, var10002, detailValue);
      Function1 var3 = BooleanTranslator.toYesNo(BdDetailInfoListNew.getTransportationModeConfiguration$1.INSTANCE);
      Intrinsics.checkNotNullExpressionValue(var3, "toYesNo { it.transportationMode }");
      return var2.setConverter(var3).build();
   }

   @NotNull
   public final BdDetailInfoNew<Boolean, BooleanText> getShippingMode(@Nullable Boolean detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = BcmShippingMode.INSTANCE;
      StringBinding var10002 = this.componentTexts.shippingModeActivated();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.shippingModeActivated()");
      BdDetailInfoBuilderNew var2 = var10000.create(var10001, var10002, detailValue);
      Function1 var3 = BooleanTranslator.not(BooleanTranslator.booleanToYesNo());
      Intrinsics.checkNotNullExpressionValue(var3, "not(BooleanTranslator.booleanToYesNo())");
      return var2.setConverter(var3).build();
   }

   @NotNull
   public final BdDetailInfoNew<Boolean, BooleanText> getAlarmFeatureEnabledConfiguration(@Nullable Boolean detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = BcmAlarmFeatureEnabledConfiguration.INSTANCE;
      StringBinding var10002 = this.componentTexts.alarmActivated();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.alarmActivated()");
      BdDetailInfoBuilderNew var2 = var10000.create(var10001, var10002, detailValue);
      Function1 var3 = BooleanTranslator.booleanToYesNo();
      Intrinsics.checkNotNullExpressionValue(var3, "booleanToYesNo()");
      return var2.setConverter(var3).build();
   }

   @NotNull
   public final BdDetailInfoNew<Long, String> getLatestGnssTimestamp(@Nullable Long detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = BcmLatestGnssTimestamp.INSTANCE;
      StringBinding var10002 = this.componentTexts.lastGPSTimestamp();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.lastGPSTimestamp()");
      BdDetailInfoBuilderNew var2 = var10000.create(var10001, var10002, detailValue);
      Function1 var3 = this.typeTranslator.getLatestGnssTimestampTranslator();
      Intrinsics.checkNotNullExpressionValue(var3, "typeTranslator.latestGnssTimestampTranslator");
      return var2.setConverter(var3).build();
   }

   @NotNull
   public final BdDetailInfoNew<AlarmFeatureSetting, String> getAlarmFeatureSettingsMotionAlarm(@Nullable AlarmFeatureSetting detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = BcmAlarmFeatureSettingsMotionAlarm.INSTANCE;
      StringBinding var10002 = this.componentTexts.motionAlarm();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.motionAlarm()");
      BdDetailInfoBuilderNew var2 = var10000.create(var10001, var10002, detailValue)
         .setConverterBinding(new BdDetailInfoListNew.getAlarmFeatureSettingsMotionAlarm$1(this.configurationDetailsI18n));
      BdDetailsIdSuffix var3 = BdDetailsIdSuffix.MOTION_ALARM;
      Intrinsics.checkNotNullExpressionValue(BdDetailsIdSuffix.MOTION_ALARM, "MOTION_ALARM");
      return var2.setIdSuffix(var3).build();
   }

   @NotNull
   public final BdDetailInfoNew<AlarmFeatureSetting, String> getAlarmFeatureSettingsSignificantMotionAlarm(@Nullable AlarmFeatureSetting detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = BcmAlarmFeatureSettingsSignificantMotionAlarm.INSTANCE;
      StringBinding var10002 = this.componentTexts.significantMotionAlarm();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.significantMotionAlarm()");
      BdDetailInfoBuilderNew var2 = var10000.create(var10001, var10002, detailValue)
         .setConverterBinding(new BdDetailInfoListNew.getAlarmFeatureSettingsSignificantMotionAlarm$1(this.configurationDetailsI18n));
      BdDetailsIdSuffix var3 = BdDetailsIdSuffix.SIGNIFICANT_MOTION_ALARM;
      Intrinsics.checkNotNullExpressionValue(BdDetailsIdSuffix.SIGNIFICANT_MOTION_ALARM, "SIGNIFICANT_MOTION_ALARM");
      return var2.setIdSuffix(var3).build();
   }

   @NotNull
   public final BdDetailInfoNew<String, String> getModemFirmwareVersion(@Nullable String detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = ModemFirmwareVersion.INSTANCE;
      StringBinding var10002 = this.componentTexts.modemFirmwareVersion();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.modemFirmwareVersion()");
      return var10000.create(var10001, var10002, detailValue).build();
   }

   @NotNull
   public final BdDetailInfoNew<SpeedSourceConfigurationEnum, String> getPrimarySpeedSource(@Nullable SpeedSourceConfigurationEnum detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = PrimarySpeedSource.INSTANCE;
      StringBinding var10002 = this.componentTexts.primarySpeedSensorIBD();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.primarySpeedSensorIBD()");
      return var10000.create(var10001, var10002, detailValue)
         .setConverterBinding(new BdDetailInfoListNew.getPrimarySpeedSource$1(this.configurationDetailsI18n))
         .build();
   }

   @NotNull
   public final BdDetailInfoNew<OemSpeedSourceConfiguration, String> getSecondarySpeedSource(@Nullable OemSpeedSourceConfiguration detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = SecondarySpeedSource.INSTANCE;
      StringBinding var10002 = this.configurationDetailsI18n.getTranslation().secondSpeedSource();
      Intrinsics.checkNotNullExpressionValue(var10002, "configurationDetailsI18n\u2026ation.secondSpeedSource()");
      return var10000.create(var10001, var10002, detailValue)
         .setConverter(BdDetailInfoListNew.getSecondarySpeedSource$1.INSTANCE)
         .chainConverterBinding(new BdDetailInfoListNew.getSecondarySpeedSource$2(this.configurationDetailsI18n))
         .build();
   }

   @NotNull
   public final BdDetailInfoNew<Boolean, BooleanText> getHighPowerPortActive(@Nullable Boolean detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = HighPowerPortActive.INSTANCE;
      StringBinding var10002 = this.componentTexts.highPowerPortConfigurationIBD();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.highPowerPortConfigurationIBD()");
      BdDetailInfoBuilderNew var2 = var10000.create(var10001, var10002, detailValue);
      Function1 var4 = BooleanTranslator.booleanToYesNo();
      Intrinsics.checkNotNullExpressionValue(var4, "booleanToYesNo()");
      BdDetailInfoBuilderNew var3 = var2.setConverter(var4);
      BdDetailsIdSuffix var5 = BdDetailsIdSuffix.HIGH_POWER_PORT_ACTIVE;
      Intrinsics.checkNotNullExpressionValue(BdDetailsIdSuffix.HIGH_POWER_PORT_ACTIVE, "HIGH_POWER_PORT_ACTIVE");
      return var3.setIdSuffix(var5).build();
   }

   @NotNull
   public final BdDetailInfoNew<Boolean, BooleanText> getLowPowerPortActive(@Nullable Boolean detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = LowPowerPortActive.INSTANCE;
      StringBinding var10002 = this.componentTexts.lowPowerPortConfigurationIBD();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.lowPowerPortConfigurationIBD()");
      BdDetailInfoBuilderNew var2 = var10000.create(var10001, var10002, detailValue);
      Function1 var4 = BooleanTranslator.booleanToYesNo();
      Intrinsics.checkNotNullExpressionValue(var4, "booleanToYesNo()");
      BdDetailInfoBuilderNew var3 = var2.setConverter(var4);
      BdDetailsIdSuffix var5 = BdDetailsIdSuffix.LOW_POWER_PORT_ACTIVE;
      Intrinsics.checkNotNullExpressionValue(BdDetailsIdSuffix.LOW_POWER_PORT_ACTIVE, "LOW_POWER_PORT_ACTIVE");
      return var3.setIdSuffix(var5).build();
   }

   @NotNull
   public final BdDetailInfoNew<MultiPurposePortConfigurationEnum, String> getMultiPurposePowerPort(@Nullable MultiPurposePortConfigurationEnum detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = MultiPurposePowerPort.INSTANCE;
      StringBinding var10002 = this.componentTexts.multiPurposePort();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.multiPurposePort()");
      return var10000.create(var10001, var10002, detailValue)
         .setConverter(new BdDetailInfoListNew.getMultiPurposePowerPort$1(MultiPurposePortStatus.Companion))
         .chainConverterBinding(new BdDetailInfoListNew.getMultiPurposePowerPort$2(this.configurationDetailsI18n))
         .build();
   }

   @NotNull
   public final BdDetailInfoNew<UUID, UUID> getSystemIdBdu(@Nullable UUID detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = BduSystemId.INSTANCE;
      StringBinding var10002 = this.componentTexts.boschSystemId();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.boschSystemId()");
      return var10000.simple(var10001, var10002, detailValue);
   }

   @NotNull
   public final BdDetailInfoNew<Boolean, BooleanText> getBduLockFeatureEnabled(@Nullable Boolean detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = BduLockFeatureEnabled.INSTANCE;
      StringBinding var10002 = this.componentTexts.componentLockFeatureEnabled();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.componentLockFeatureEnabled()");
      BdDetailInfoBuilderNew var2 = var10000.create(var10001, var10002, detailValue);
      Function1 var3 = BooleanTranslator.booleanToYesNo();
      Intrinsics.checkNotNullExpressionValue(var3, "booleanToYesNo()");
      return var2.setConverter(var3).build();
   }

   @NotNull
   public final BdDetailInfoNew<Boolean, BooleanText> getComponentLockedBdu(@Nullable Boolean detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = BduLocked.INSTANCE;
      StringBinding var10002 = this.componentTexts.componentLocked();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.componentLocked()");
      BdDetailInfoBuilderNew var2 = var10000.create(var10001, var10002, detailValue);
      Function1 var3 = BooleanTranslator.booleanToYesNo();
      Intrinsics.checkNotNullExpressionValue(var3, "booleanToYesNo()");
      return var2.setConverter(var3).build();
   }

   @NotNull
   public final BdDetailInfoNew<ComponentLockConfiguration, String> getComponentLockNonceBdu(@Nullable ComponentLockConfiguration detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = BduComponentLockNonce.INSTANCE;
      StringBinding var10002 = this.componentTexts.componentNonceValue();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.componentNonceValue()");
      BdDetailInfoBuilderNew var2 = var10000.create(var10001, var10002, detailValue);
      Function1 var4 = this.typeTranslator.getComponentLockConfigurationTranslator();
      Intrinsics.checkNotNullExpressionValue(var4, "typeTranslator.component\u2026ckConfigurationTranslator");
      BdDetailInfoBuilderNew var3 = var2.setConverter(var4);
      BdDetailsIdSuffix var5 = BdDetailsIdSuffix.LOCK_NONCE_VALUE;
      Intrinsics.checkNotNullExpressionValue(BdDetailsIdSuffix.LOCK_NONCE_VALUE, "LOCK_NONCE_VALUE");
      return var3.setIdSuffix(var5).build();
   }

   @NotNull
   public final BdDetailInfoNew<String, String> getOemBikeId(@Nullable String detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = OemBikeId.INSTANCE;
      StringBinding var10002 = this.systemTexts.oemBikeID();
      Intrinsics.checkNotNullExpressionValue(var10002, "systemTexts.oemBikeID()");
      return var10000.simple(var10001, var10002, detailValue);
   }

   @NotNull
   public final BdDetailInfoNew<String, String> getOemBikeModelId(@Nullable String detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = OemBikeModelId.INSTANCE;
      StringBinding var10002 = this.systemTexts.bikeModelId();
      Intrinsics.checkNotNullExpressionValue(var10002, "systemTexts.bikeModelId()");
      return var10000.simple(var10001, var10002, detailValue);
   }

   @NotNull
   public final BdDetailInfoNew<String, String> getOemBrandName(@Nullable String detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = OemBrandName.INSTANCE;
      StringBinding var10002 = this.systemTexts.oemBrandIdentifier();
      Intrinsics.checkNotNullExpressionValue(var10002, "systemTexts.oemBrandIdentifier()");
      return var10000.simple(var10001, var10002, detailValue);
   }

   @NotNull
   public final BdDetailInfoNew<LocalDate, String> getOemManufacturingDate(@Nullable LocalDate detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = OemManufacturingDate.INSTANCE;
      StringBinding var10002 = this.systemTexts.oemManufacturingDate();
      Intrinsics.checkNotNullExpressionValue(var10002, "systemTexts.oemManufacturingDate()");
      BdDetailInfoBuilderNew var2 = var10000.create(var10001, var10002, detailValue);
      Function1 var3 = this.typeTranslator.getBikeDateTranslatorDate();
      Intrinsics.checkNotNullExpressionValue(var3, "typeTranslator.bikeDateTranslatorDate");
      return var2.setConverter(var3).build();
   }

   @NotNull
   public final BdDetailInfoNew<String, String> getOemManufacturingLocation(@Nullable String detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = OemManufacturingLocation.INSTANCE;
      StringBinding var10002 = this.systemTexts.oemManufacturingLocation();
      Intrinsics.checkNotNullExpressionValue(var10002, "systemTexts.oemManufacturingLocation()");
      return var10000.simple(var10001, var10002, detailValue);
   }

   @NotNull
   public final BdDetailInfoNew<String, String> getOemManufacturingLine(@Nullable String detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = OemManufacturingLine.INSTANCE;
      StringBinding var10002 = this.systemTexts.oemManufacturingLine();
      Intrinsics.checkNotNullExpressionValue(var10002, "systemTexts.oemManufacturingLine()");
      return var10000.simple(var10001, var10002, detailValue);
   }

   @NotNull
   public final BdDetailInfoNew<Boolean, BooleanText> getSpeedManipulation(@Nullable Boolean detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = TuningFlag.INSTANCE;
      StringBinding var10002 = this.systemTexts.tuningFlag();
      Intrinsics.checkNotNullExpressionValue(var10002, "systemTexts.tuningFlag()");
      BdDetailInfoBuilderNew var2 = var10000.create(var10001, var10002, detailValue);
      Function1 var3 = BooleanTranslator.booleanToYesNo();
      Intrinsics.checkNotNullExpressionValue(var3, "booleanToYesNo()");
      return var2.setConverter(var3).build();
   }

   @NotNull
   public final BdDetailInfoNew<TuningDetectionInformation, BooleanText> getTuningDetection(
      @NotNull DiagnosticDetailId<?> detailId, @Nullable TuningDetectionInformation detailValue
   ) {
      Intrinsics.checkNotNullParameter(detailId, "detailId");
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      StringBinding var10002 = this.systemTexts.tuningFlag();
      Intrinsics.checkNotNullExpressionValue(var10002, "systemTexts.tuningFlag()");
      BdDetailInfoBuilderNew var3 = var10000.create(detailId, var10002, detailValue);
      Function1 var10001 = BooleanTranslator.toYesNo(BdDetailInfoListNew.getTuningDetection$1.INSTANCE);
      Intrinsics.checkNotNullExpressionValue(var10001, "toYesNo { it.tuningDetectionFlag }");
      return var3.setConverter(var10001).build();
   }

   @NotNull
   public final BdDetailInfoNew<Double, Double> getRearWheelCircumferenceOem(@Nullable Double detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = RearWheelCircumferenceOem.INSTANCE;
      StringBinding var10002 = this.systemTexts.rearWheelCircumference();
      Intrinsics.checkNotNullExpressionValue(var10002, "systemTexts.rearWheelCircumference()");
      return var10000.create(var10001, var10002, detailValue).setUnitHint(UnitHint.MM).build();
   }

   @NotNull
   public final BdDetailInfoNew<Double, Double> getRearWheelCircumferenceUser(@Nullable Double detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = RearWheelCircumferenceUser.INSTANCE;
      StringBinding var10002 = this.systemTexts.rearWheelCircumfereenceUser();
      Intrinsics.checkNotNullExpressionValue(var10002, "systemTexts.rearWheelCircumfereenceUser()");
      return var10000.create(var10001, var10002, detailValue).setUnitHint(UnitHint.MM).build();
   }

   @NotNull
   public final BdDetailInfoNew<Double, Double> getMaximumGearRatio(@Nullable Double detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = MaximumGearRatio.INSTANCE;
      StringBinding var10002 = this.systemTexts.maxGearRatio();
      Intrinsics.checkNotNullExpressionValue(var10002, "systemTexts.maxGearRatio()");
      return var10000.simple(var10001, var10002, detailValue);
   }

   @NotNull
   public final BdDetailInfoNew<MaximumMotorTorque, Long> getMaximumAvailableMotorTorque(@Nullable MaximumMotorTorque detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = BduMaximumMotorTorque.INSTANCE;
      StringBinding var10002 = this.componentTexts.maximumAvailableMotorTorque();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.maximumAvailableMotorTorque()");
      return var10000.create(var10001, var10002, detailValue)
         .setConverter(BdDetailInfoListNew.getMaximumAvailableMotorTorque$1.INSTANCE)
         .chainConverter(BdDetailInfoListNew.getMaximumAvailableMotorTorque$2.INSTANCE)
         .setUnitHint(UnitHint.NEWTON_METRE)
         .build();
   }

   @NotNull
   public final BdDetailInfoNew<String, String> getApplicationGearshiftCurrentName(@Nullable String detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = ApplicationGearshiftName.INSTANCE;
      StringBinding var10002 = this.systemTexts.applicationGearshiftCurrent();
      Intrinsics.checkNotNullExpressionValue(var10002, "systemTexts.applicationGearshiftCurrent()");
      BdDetailInfoBuilderNew var2 = var10000.create(var10001, var10002, detailValue);
      BdDetailsIdSuffix var3 = BdDetailsIdSuffix.CONFIG_NAME;
      Intrinsics.checkNotNullExpressionValue(BdDetailsIdSuffix.CONFIG_NAME, "CONFIG_NAME");
      return var2.setIdSuffix(var3).build();
   }

   @NotNull
   public final BdDetailInfoNew<String, String> getApplicationGearshiftCurrentId(@Nullable String detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = ApplicationGearshiftId.INSTANCE;
      StringBinding var10002 = this.systemTexts.applicationGearshiftCurrentID();
      Intrinsics.checkNotNullExpressionValue(var10002, "systemTexts.applicationGearshiftCurrentID()");
      BdDetailInfoBuilderNew var2 = var10000.create(var10001, var10002, detailValue);
      BdDetailsIdSuffix var3 = BdDetailsIdSuffix.CONFIG_ID;
      Intrinsics.checkNotNullExpressionValue(BdDetailsIdSuffix.CONFIG_ID, "CONFIG_ID");
      return var2.setIdSuffix(var3).build();
   }

   @NotNull
   public final BdDetailInfoNew<Boolean, BooleanText> getWalkAssistConfigurableIbd(@Nullable Boolean detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = WalkAssistConfigurableIbd.INSTANCE;
      StringBinding var10002 = this.systemTexts.walkAssistConfigurableByIBD();
      Intrinsics.checkNotNullExpressionValue(var10002, "systemTexts.walkAssistConfigurableByIBD()");
      BdDetailInfoBuilderNew var2 = var10000.create(var10001, var10002, detailValue);
      Function1 var4 = BooleanTranslator.booleanToYesNo();
      Intrinsics.checkNotNullExpressionValue(var4, "booleanToYesNo()");
      BdDetailInfoBuilderNew var3 = var2.setConverter(var4);
      BdDetailsIdSuffix var5 = BdDetailsIdSuffix.WALK_ASSIST_CONFIGURABLE;
      Intrinsics.checkNotNullExpressionValue(BdDetailsIdSuffix.WALK_ASSIST_CONFIGURABLE, "WALK_ASSIST_CONFIGURABLE");
      return var3.setIdSuffix(var5).build();
   }

   @NotNull
   public final BdDetailInfoNew<Boolean, BooleanText> getWalkAssistEnabled(@Nullable Boolean detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = WalkAssistEnabledIbd.INSTANCE;
      StringBinding var10002 = this.systemTexts.walkassistEnabledIBD();
      Intrinsics.checkNotNullExpressionValue(var10002, "systemTexts.walkassistEnabledIBD()");
      BdDetailInfoBuilderNew var2 = var10000.create(var10001, var10002, detailValue);
      Function1 var4 = BooleanTranslator.booleanToEnabledDisabled();
      Intrinsics.checkNotNullExpressionValue(var4, "booleanToEnabledDisabled()");
      BdDetailInfoBuilderNew var3 = var2.setConverter(var4);
      BdDetailsIdSuffix var5 = BdDetailsIdSuffix.WALK_ASSIST_ENABLED;
      Intrinsics.checkNotNullExpressionValue(BdDetailsIdSuffix.WALK_ASSIST_ENABLED, "WALK_ASSIST_ENABLED");
      return var3.setIdSuffix(var5).build();
   }

   @NotNull
   public final BdDetailInfoNew<Double, Double> getWalkAssistConfigurationMaximumSpeed(@Nullable Double detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = WalkAssistanceMaxSpeed.INSTANCE;
      StringBinding var10002 = this.configurationDetailsI18n.getTranslation().walkAssistSpeed();
      Intrinsics.checkNotNullExpressionValue(var10002, "configurationDetailsI18n\u2026slation.walkAssistSpeed()");
      return var10000.create(var10001, var10002, detailValue).setUnitHint(UnitHint.KMH_MPH).setNumberFormat("#0.0").build();
   }

   @NotNull
   public final BdDetailInfoNew<Double, Integer> getMaxAssistantSpeed(@Nullable Double detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = MaxAssistanceSpeed.INSTANCE;
      StringBinding var10002 = this.systemTexts.maxAssistSpeed();
      Intrinsics.checkNotNullExpressionValue(var10002, "systemTexts.maxAssistSpeed()");
      return var10000.create(var10001, var10002, detailValue)
         .setConverter(BdDetailInfoListNew.getMaxAssistantSpeed$1.INSTANCE)
         .setUnitHint(UnitHint.KMH_MPH)
         .build();
   }

   @NotNull
   public final BdDetailInfoNew<String, String> getOemFreeTextField(@Nullable String detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = OemFreeTextField.INSTANCE;
      StringBinding var10002 = this.systemTexts.oemFreeTextField();
      Intrinsics.checkNotNullExpressionValue(var10002, "systemTexts.oemFreeTextField()");
      return var10000.simple(var10001, var10002, detailValue);
   }

   @NotNull
   public final BdDetailInfoNew<String, String> getApplicationProductCurrentName(@Nullable String detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = ApplicationProductName.INSTANCE;
      StringBinding var10002 = this.systemTexts.productLine();
      Intrinsics.checkNotNullExpressionValue(var10002, "systemTexts.productLine()");
      BdDetailInfoBuilderNew var2 = var10000.create(var10001, var10002, detailValue);
      BdDetailsIdSuffix var3 = BdDetailsIdSuffix.CONFIG_NAME;
      Intrinsics.checkNotNullExpressionValue(BdDetailsIdSuffix.CONFIG_NAME, "CONFIG_NAME");
      return var2.setIdSuffix(var3).build();
   }

   @NotNull
   public final BdDetailInfoNew<String, String> getApplicationProductCurrentId(@Nullable String detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = ApplicationProductId.INSTANCE;
      StringBinding var10002 = this.systemTexts.applicationProductCurrent();
      Intrinsics.checkNotNullExpressionValue(var10002, "systemTexts.applicationProductCurrent()");
      BdDetailInfoBuilderNew var2 = var10000.create(var10001, var10002, detailValue);
      BdDetailsIdSuffix var3 = BdDetailsIdSuffix.CONFIG_ID;
      Intrinsics.checkNotNullExpressionValue(BdDetailsIdSuffix.CONFIG_ID, "CONFIG_ID");
      return var2.setIdSuffix(var3).build();
   }

   @NotNull
   public final BdDetailInfoNew<Bes3BikeCategory, String> getBikeCategory(@Nullable Bes3BikeCategory detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.Bes3BikeCategory.INSTANCE;
      StringBinding var10002 = this.systemTexts.bikeCategory();
      Intrinsics.checkNotNullExpressionValue(var10002, "systemTexts.bikeCategory()");
      return var10000.create(var10001, var10002, detailValue).setConverterBinding(new BdDetailInfoListNew.getBikeCategory$1(this)).build();
   }

   @NotNull
   public final BdDetailInfoNew<String, String> getApplicationRegioSpeedCurrentName(@Nullable String detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = ApplicationRegioSpeedName.INSTANCE;
      StringBinding var10002 = this.systemTexts.applicationRegioSpeedCurrent();
      Intrinsics.checkNotNullExpressionValue(var10002, "systemTexts.applicationRegioSpeedCurrent()");
      BdDetailInfoBuilderNew var2 = var10000.create(var10001, var10002, detailValue);
      BdDetailsIdSuffix var3 = BdDetailsIdSuffix.CONFIG_NAME;
      Intrinsics.checkNotNullExpressionValue(BdDetailsIdSuffix.CONFIG_NAME, "CONFIG_NAME");
      return var2.setIdSuffix(var3).build();
   }

   @NotNull
   public final BdDetailInfoNew<String, String> getApplicationRegioSpeedCurrentId(@Nullable String detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = ApplicationRegioSpeedId.INSTANCE;
      StringBinding var10002 = this.systemTexts.applicationRegioSpeedCurrentID();
      Intrinsics.checkNotNullExpressionValue(var10002, "systemTexts.applicationRegioSpeedCurrentID()");
      BdDetailInfoBuilderNew var2 = var10000.create(var10001, var10002, detailValue);
      BdDetailsIdSuffix var3 = BdDetailsIdSuffix.CONFIG_ID;
      Intrinsics.checkNotNullExpressionValue(BdDetailsIdSuffix.CONFIG_ID, "CONFIG_ID");
      return var2.setIdSuffix(var3).build();
   }

   @NotNull
   public final BdDetailInfoNew<StartAssistModePositionEnum, String> getStartAssistModeConfiguration(@Nullable StartAssistModePositionEnum detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = StartupAssistModeConfiguration.INSTANCE;
      StringBinding var10002 = this.configurationDetailsI18n.getTranslation().startupAssistMode();
      Intrinsics.checkNotNullExpressionValue(var10002, "configurationDetailsI18n\u2026ation.startupAssistMode()");
      return var10000.create(var10001, var10002, detailValue)
         .setConverterBinding(new BdDetailInfoListNew.getStartAssistModeConfiguration$1(this.configurationDetailsI18n))
         .build();
   }

   @NotNull
   public final BdDetailInfoNew<Bes3OemPortConfiguration, BooleanText> getHighPowerPortConfigurableByIbd(@Nullable Bes3OemPortConfiguration detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = HighPowerPortConfigurableByIbd.INSTANCE;
      StringBinding var10002 = this.systemTexts.highPowerPortConfigurableByIBD();
      Intrinsics.checkNotNullExpressionValue(var10002, "systemTexts.highPowerPortConfigurableByIBD()");
      BdDetailInfoBuilderNew var2 = var10000.create(var10001, var10002, detailValue);
      Function1 var4 = BooleanTranslator.toEnabledDisabled(BdDetailInfoListNew.getHighPowerPortConfigurableByIbd$1.INSTANCE);
      Intrinsics.checkNotNullExpressionValue(var4, "toEnabledDisabled(Bes3Oe\u2026werPortConfigurableByIbd)");
      BdDetailInfoBuilderNew var3 = var2.setConverter(var4);
      BdDetailsIdSuffix var5 = BdDetailsIdSuffix.HIGH_POWER_PORT_CONFIGURABLE;
      Intrinsics.checkNotNullExpressionValue(BdDetailsIdSuffix.HIGH_POWER_PORT_CONFIGURABLE, "HIGH_POWER_PORT_CONFIGURABLE");
      return var3.setIdSuffix(var5).build();
   }

   @NotNull
   public final BdDetailInfoNew<Bes3OemPortConfiguration, BooleanText> getLowPowerPortConfigurableByIbd(@Nullable Bes3OemPortConfiguration detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = LowPowerPortConfigurableByIbd.INSTANCE;
      StringBinding var10002 = this.systemTexts.lowPowerPortConfigurableByIBD();
      Intrinsics.checkNotNullExpressionValue(var10002, "systemTexts.lowPowerPortConfigurableByIBD()");
      BdDetailInfoBuilderNew var2 = var10000.create(var10001, var10002, detailValue);
      Function1 var4 = BooleanTranslator.toEnabledDisabled(BdDetailInfoListNew.getLowPowerPortConfigurableByIbd$1.INSTANCE);
      Intrinsics.checkNotNullExpressionValue(var4, "toEnabledDisabled(Bes3Oe\u2026werPortConfigurableByIbd)");
      BdDetailInfoBuilderNew var3 = var2.setConverter(var4);
      BdDetailsIdSuffix var5 = BdDetailsIdSuffix.LOW_POWER_PORT_CONFIGURABLE;
      Intrinsics.checkNotNullExpressionValue(BdDetailsIdSuffix.LOW_POWER_PORT_CONFIGURABLE, "LOW_POWER_PORT_CONFIGURABLE");
      return var3.setIdSuffix(var5).build();
   }

   @NotNull
   public final BdDetailInfoNew<Bes3MultiPurposePortConfiguration, BooleanText> getMultiPurposePortConfigurableByIbd(
      @Nullable Bes3MultiPurposePortConfiguration detailValue
   ) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = MultiPurposePortConfigurableByIbd.INSTANCE;
      StringBinding var10002 = this.systemTexts.multiPurposePortConfigurableByIBD();
      Intrinsics.checkNotNullExpressionValue(var10002, "systemTexts.multiPurposePortConfigurableByIBD()");
      BdDetailInfoBuilderNew var2 = var10000.create(var10001, var10002, detailValue);
      Function1 var4 = BooleanTranslator.toEnabledDisabled(BdDetailInfoListNew.getMultiPurposePortConfigurableByIbd$1.INSTANCE);
      Intrinsics.checkNotNullExpressionValue(var4, "toEnabledDisabled(Bes3Mu\u2026osePortConfigurableByIbd)");
      BdDetailInfoBuilderNew var3 = var2.setConverter(var4);
      BdDetailsIdSuffix var5 = BdDetailsIdSuffix.MULTI_PURPOSE_PORT_CONFIGURABLE;
      Intrinsics.checkNotNullExpressionValue(BdDetailsIdSuffix.MULTI_PURPOSE_PORT_CONFIGURABLE, "MULTI_PURPOSE_PORT_CONFIGURABLE");
      return var3.setIdSuffix(var5).build();
   }

   @NotNull
   public final BdDetailInfoNew<Boolean, BooleanText> getBikeLightAvailable(@Nullable Boolean detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = BikeLightAvailable.INSTANCE;
      StringBinding var10002 = this.systemTexts.bikeLightAvailable();
      Intrinsics.checkNotNullExpressionValue(var10002, "systemTexts.bikeLightAvailable()");
      BdDetailInfoBuilderNew var2 = var10000.create(var10001, var10002, detailValue);
      Function1 var3 = BooleanTranslator.booleanToYesNo();
      Intrinsics.checkNotNullExpressionValue(var3, "booleanToYesNo()");
      return var2.setConverter(var3).build();
   }

   @NotNull
   public final BdDetailInfoNew<Bes3BikeLightConfiguration, String> getBikeLightConfiguration(@Nullable Bes3BikeLightConfiguration detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.Bes3BikeLightConfiguration.INSTANCE;
      StringBinding var10002 = this.systemTexts.bikeLightConfiguration();
      Intrinsics.checkNotNullExpressionValue(var10002, "systemTexts.bikeLightConfiguration()");
      return var10000.create(var10001, var10002, detailValue).setConverterBinding(new BdDetailInfoListNew.getBikeLightConfiguration$1(this)).build();
   }

   @NotNull
   public final BdDetailInfoNew<Double, Double> getBikeLightPower(@Nullable Double detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = BikeLightPower.INSTANCE;
      StringBinding var10002 = this.systemTexts.bikeLightPower();
      Intrinsics.checkNotNullExpressionValue(var10002, "systemTexts.bikeLightPower()");
      return var10000.create(var10001, var10002, detailValue).setUnitHint(UnitHint.WATT).setNumberFormat("#0.0").build();
   }

   @NotNull
   public final BdDetailInfoNew<Boolean, BooleanText> getBikeLightConfigurableIbd(@Nullable Boolean detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = BikeLightConfigurableIbd.INSTANCE;
      StringBinding var10002 = this.systemTexts.bikeLightConfigurationOEM();
      Intrinsics.checkNotNullExpressionValue(var10002, "systemTexts.bikeLightConfigurationOEM()");
      BdDetailInfoBuilderNew var2 = var10000.create(var10001, var10002, detailValue);
      Function1 var3 = BooleanTranslator.booleanToEnabledDisabled();
      Intrinsics.checkNotNullExpressionValue(var3, "booleanToEnabledDisabled()");
      return var2.setConverter(var3).build();
   }

   @NotNull
   public final BdDetailInfoNew<Boolean, BooleanText> getConnectModuleReady(@Nullable Boolean detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = ConnectModuleReady.INSTANCE;
      StringBinding var10002 = this.systemTexts.connectModuleReady();
      Intrinsics.checkNotNullExpressionValue(var10002, "systemTexts.connectModuleReady()");
      BdDetailInfoBuilderNew var2 = var10000.create(var10001, var10002, detailValue);
      Function1 var3 = BooleanTranslator.booleanToYesNo();
      Intrinsics.checkNotNullExpressionValue(var3, "booleanToYesNo()");
      return var2.setConverter(var3).build();
   }

   @NotNull
   public final BdDetailInfoNew<Boolean, BooleanText> getRangeExtenderReady(@Nullable Boolean detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = RangeExtenderReady.INSTANCE;
      StringBinding var10002 = this.systemTexts.rangeExtenderReady();
      Intrinsics.checkNotNullExpressionValue(var10002, "systemTexts.rangeExtenderReady()");
      BdDetailInfoBuilderNew var2 = var10000.create(var10001, var10002, detailValue);
      Function1 var3 = BooleanTranslator.booleanToYesNo();
      Intrinsics.checkNotNullExpressionValue(var3, "booleanToYesNo()");
      return var2.setConverter(var3).build();
   }

   @NotNull
   public final BdDetailInfoNew<Boolean, BooleanText> getAutoGearEnabled(@Nullable Boolean detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = AutoGearEnabled.INSTANCE;
      StringBinding var10002 = this.componentTexts.autoGearEnabled();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.autoGearEnabled()");
      BdDetailInfoBuilderNew var2 = var10000.create(var10001, var10002, detailValue);
      Function1 var3 = BooleanTranslator.booleanToYesNo();
      Intrinsics.checkNotNullExpressionValue(var3, "booleanToYesNo()");
      return var2.setConverter(var3).build();
   }

   @NotNull
   public final BdDetailInfoNew<Boolean, BooleanText> getAutoDownShift(@Nullable Boolean detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = AutoDownShift.INSTANCE;
      StringBinding var10002 = this.componentTexts.autoDownShift();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.autoDownShift()");
      BdDetailInfoBuilderNew var2 = var10000.create(var10001, var10002, detailValue);
      Function1 var3 = BooleanTranslator.booleanToYesNo();
      Intrinsics.checkNotNullExpressionValue(var3, "booleanToYesNo()");
      return var2.setConverter(var3).build();
   }

   @NotNull
   public final BdDetailInfoNew<Integer, Integer> getDefaultGear(@Nullable Integer detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = DefaultGear.INSTANCE;
      StringBinding var10002 = this.componentTexts.defaultGear();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.defaultGear()");
      return var10000.create(var10001, var10002, detailValue).build();
   }

   @NotNull
   public final BdDetailInfoNew<Semver, Semver> getGearboxHwVersion(@Nullable Semver detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = GearboxHwVersion.INSTANCE;
      StringBinding var10002 = this.componentTexts.hwVersion();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.hwVersion()");
      return var10000.create(var10001, var10002, detailValue).build();
   }

   @NotNull
   public final BdDetailInfoNew<Integer, Integer> getGearboxProductId(@Nullable Integer detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = GearboxProductId.INSTANCE;
      StringBinding var10002 = this.componentTexts.productId();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.productId()");
      return var10000.create(var10001, var10002, detailValue).build();
   }

   @NotNull
   public final BdDetailInfoNew<String, String> getGearboxSerialNumber(@Nullable String detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = GearboxSerialNumber.INSTANCE;
      StringBinding var10002 = this.componentTexts.serialNumber();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.serialNumber()");
      return var10000.create(var10001, var10002, detailValue).build();
   }

   @NotNull
   public final BdDetailInfoNew<Semver, Semver> getGearboxSoftwareVersion(@Nullable Semver detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = GearboxSwVersion.INSTANCE;
      StringBinding var10002 = this.componentTexts.swVersion();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.swVersion()");
      return var10000.create(var10001, var10002, detailValue).build();
   }

   @NotNull
   public final BdDetailInfoNew<Bes2VendorId, Bes2VendorId> getGearboxVendorId(@Nullable Bes2VendorId detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = GearboxVendorId.INSTANCE;
      StringBinding var10002 = this.componentTexts.vendorId();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.vendorId()");
      return var10000.create(var10001, var10002, detailValue).build();
   }

   @NotNull
   public final BdDetailInfoNew<Bes2GearboxType, Bes2GearboxType> getGearboxType(@Nullable Bes2GearboxType detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = GearboxType.INSTANCE;
      StringBinding var10002 = this.componentTexts.gearboxType();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.gearboxType()");
      return var10000.create(var10001, var10002, detailValue).build();
   }

   @NotNull
   public final BdDetailInfoNew<Integer, Integer> getNumberOfGears(@Nullable Integer detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = NumberOfGears.INSTANCE;
      StringBinding var10002 = this.componentTexts.numberOfGears();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.numberOfGears()");
      return var10000.create(var10001, var10002, detailValue).build();
   }

   @NotNull
   public final BdDetailInfoNew<Boolean, BooleanText> getDisablerFunction(@Nullable Boolean detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = EbikeDisablerFunction.INSTANCE;
      StringBinding var10002 = this.componentTexts.disablerFunction();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.disablerFunction()");
      BdDetailInfoBuilderNew var2 = var10000.create(var10001, var10002, detailValue);
      Function1 var3 = BooleanTranslator.booleanToYesNo();
      Intrinsics.checkNotNullExpressionValue(var3, "booleanToYesNo()");
      return var2.setConverter(var3).build();
   }

   @NotNull
   public final BdDetailInfoNew<Boolean, BooleanText> getDisablerFunctionStatus(@Nullable Boolean detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = StatusDisablerFunction.INSTANCE;
      StringBinding var10002 = this.componentTexts.disablerFunctionStatus();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.disablerFunctionStatus()");
      BdDetailInfoBuilderNew var2 = var10000.create(var10001, var10002, detailValue);
      Function1 var3 = BooleanTranslator.booleanToYesNo();
      Intrinsics.checkNotNullExpressionValue(var3, "booleanToYesNo()");
      return var2.setConverter(var3).build();
   }

   @NotNull
   public final BdDetailInfoNew<String, String> getDisablerRecoveryIdentifier(@Nullable String detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = EbikeRecoveryIdentifier.INSTANCE;
      StringBinding var10002 = this.componentTexts.disablerRecoveryIdentifier();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.disablerRecoveryIdentifier()");
      return var10000.create(var10001, var10002, detailValue).build();
   }

   @NotNull
   public final BdDetailInfoNew<Bes2ComponentType, String> getComponentType(@Nullable Bes2ComponentType detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = ComponentType.INSTANCE;
      StringBinding var10002 = this.componentTexts.componentType();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.componentType()");
      return var10000.create(var10001, var10002, detailValue).setConverter(BdDetailInfoListNew.getComponentType$1.INSTANCE).build();
   }

   @NotNull
   public final BdDetailInfoNew<LocalDate, String> getManufacturingDateUnformatted(@Nullable LocalDate detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = ManufacturingDateUnformatted.INSTANCE;
      StringBinding var10002 = this.componentTexts.dateOfManufacture();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.dateOfManufacture()");
      return var10000.create(var10001, var10002, detailValue).setConverter(new BdDetailInfoListNew.getManufacturingDateUnformatted$1(this)).build();
   }

   @NotNull
   public final BdDetailInfoNew<UByte, String> getAbsVariantChecksum$3swpYEE(@Nullable UByte detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = AbsVariantChecksum.INSTANCE;
      StringBinding var10002 = this.componentTexts.absVariantChecksum();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.absVariantChecksum()");
      return var10000.create(var10001, var10002, detailValue, BdDetailInfoListNew.getAbsVariantChecksum$1.INSTANCE);
   }

   @NotNull
   public final BdDetailInfoNew<UByte, String> getAbsVariantId$3swpYEE(@Nullable UByte detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = AbsVariantId.INSTANCE;
      StringBinding var10002 = this.componentTexts.absVariantId();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.absVariantId()");
      return var10000.create(var10001, var10002, detailValue, BdDetailInfoListNew.getAbsVariantId$1.INSTANCE);
   }

   @NotNull
   public final BdDetailInfoNew<String, String> getApplicationId(@Nullable String detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = ApplicationId.INSTANCE;
      StringBinding var10002 = this.componentTexts.applicationId();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.applicationId()");
      return var10000.create(var10001, var10002, detailValue).build();
   }

   @NotNull
   public final BdDetailInfoNew<Bes2BikeCategory, String> getBes2BikeCategory(@Nullable Bes2BikeCategory detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.Bes2BikeCategory.INSTANCE;
      StringBinding var10002 = this.componentTexts.bes2BikeCategory();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.bes2BikeCategory()");
      return var10000.create(var10001, var10002, detailValue, new BdDetailInfoListNew.getBes2BikeCategory$1(this));
   }

   @NotNull
   public final BdDetailInfoNew<Bes2BduLightOutput, Integer> getBikeLightOutput(@Nullable Bes2BduLightOutput detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = BikeLightOutput.INSTANCE;
      StringBinding var10002 = this.componentTexts.bikeLightOutput();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.bikeLightOutput()");
      return var10000.create(var10001, var10002, detailValue, BdDetailInfoListNew.getBikeLightOutput$1.INSTANCE);
   }

   @NotNull
   public final BdDetailInfoNew<Bes2BikeLightConfiguration, String> getBes2BikeLightConfiguration(@Nullable Bes2BikeLightConfiguration detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.Bes2BikeLightConfiguration.INSTANCE;
      StringBinding var10002 = this.systemTexts.bikeLightConfiguration();
      Intrinsics.checkNotNullExpressionValue(var10002, "systemTexts.bikeLightConfiguration()");
      return var10000.create(var10001, var10002, detailValue, new BdDetailInfoListNew.getBes2BikeLightConfiguration$1(this));
   }

   @NotNull
   public final BdDetailInfoNew<Boolean, BooleanText> getDriveOffEnabled(@Nullable Boolean detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = DriveOffEnabled.INSTANCE;
      StringBinding var10002 = this.componentTexts.driveOffEnabled();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.driveOffEnabled()");
      return var10000.create(var10001, var10002, detailValue, BdDetailInfoListNew.getDriveOffEnabled$1.INSTANCE);
   }

   @NotNull
   public final BdDetailInfoNew<Double, Double> getMinimumGearRatio(@Nullable Double detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = MinimumGearRatio.INSTANCE;
      StringBinding var10002 = this.componentTexts.minimumGearRatio();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.minimumGearRatio()");
      return var10000.create(var10001, var10002, detailValue, BdDetailInfoListNew.getMinimumGearRatio$1.INSTANCE);
   }

   @NotNull
   public final BdDetailInfoNew<Bes2ModelYear, String> getModelYear(@Nullable Bes2ModelYear detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = ModelYear.INSTANCE;
      StringBinding var10002 = this.componentTexts.modelYear();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.modelYear()");
      return var10000.create(var10001, var10002, detailValue, new BdDetailInfoListNew.getModelYear$1(this));
   }

   @NotNull
   public final BdDetailInfoNew<UShort, String> getRearWheelCircumferenceChecksum$ffyZV3s(@Nullable UShort detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = RearWheelCircumferenceChecksum.INSTANCE;
      StringBinding var10002 = this.componentTexts.rearWheelCircumferenceChecksum();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.rearWheelCircumferenceChecksum()");
      return var10000.create(var10001, var10002, detailValue, BdDetailInfoListNew.getRearWheelCircumferenceChecksum$1.INSTANCE);
   }

   @NotNull
   public final BdDetailInfoNew<Bes2BuiPurionBatteryChargeState, BooleanText> getPurionBatteryChargeState(@Nullable Bes2BuiPurionBatteryChargeState detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = PurionBatteryChargeState.INSTANCE;
      StringBinding var10002 = this.componentTexts.purionBatteryChargeState();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.purionBatteryChargeState()");
      BdDetailInfoBuilderNew var2 = var10000.create(var10001, var10002, detailValue);
      Function1 var3 = BooleanTranslator.toOkNotOk(BdDetailInfoListNew.getPurionBatteryChargeState$1.INSTANCE);
      Intrinsics.checkNotNullExpressionValue(var3, "toOkNotOk { it == Bes2Bu\u2026onBatteryChargeState.OK }");
      return var2.setConverter(var3).build();
   }

   @NotNull
   public final BdDetailInfoNew<Integer, Integer> getNyonBatteryChargeValue(@Nullable Integer detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = NyonBatteryChargeValue.INSTANCE;
      StringBinding var10002 = this.componentTexts.nyonBatteryChargeValue();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.nyonBatteryChargeValue()");
      return var10000.create(var10001, var10002, detailValue).setUnitHint(UnitHint.PERCENT).build();
   }

   @NotNull
   public final BdDetailInfoNew<Semver, Semver> getBackendSoftwareVersion(@Nullable Semver detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = BackendSoftwareVersion.INSTANCE;
      StringBinding var10002 = this.componentTexts.softwareVersionBackend();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.softwareVersionBackend()");
      return var10000.create(var10001, var10002, detailValue).build();
   }

   @NotNull
   public final BdDetailInfoNew<Semver, Semver> getFrontendSoftwareVersion(@Nullable Semver detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = FrontendSoftwareVersion.INSTANCE;
      StringBinding var10002 = this.componentTexts.swVersion();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.swVersion()");
      return var10000.create(var10001, var10002, detailValue).build();
   }

   @NotNull
   public final BdDetailInfoNew<Semver, String> getMapSoftwareVersion(@Nullable Semver detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = MapSoftwareVersion.INSTANCE;
      StringBinding var10002 = this.componentTexts.mapSoftwareVersion();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.mapSoftwareVersion()");
      return var10000.create(var10001, var10002, detailValue, BdDetailInfoListNew.getMapSoftwareVersion$1.INSTANCE);
   }

   @NotNull
   public final BdDetailInfoNew<Duration, String> getTripTime$BwNAW2A(@Nullable Duration detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = TripTime.INSTANCE;
      StringBinding var10002 = this.systemTexts.tripTime();
      Intrinsics.checkNotNullExpressionValue(var10002, "systemTexts.tripTime()");
      return var10000.create(var10001, var10002, detailValue).setConverter(BdDetailInfoListNew.getTripTime$1.INSTANCE).build();
   }

   @NotNull
   public final BdDetailInfoNew<Double, Double> getTripDistance(@Nullable Double detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = TripDistance.INSTANCE;
      StringBinding var10002 = this.systemTexts.tripDistance();
      Intrinsics.checkNotNullExpressionValue(var10002, "systemTexts.tripDistance()");
      return var10000.create(var10001, var10002, detailValue).setNumberFormat("#0.00").setUnitHint(UnitHint.KM_MI).build();
   }

   @NotNull
   public final BdDetailInfoNew<Double, Integer> getMaxSpeed(@Nullable Double detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = MaxSpeed.INSTANCE;
      StringBinding var10002 = this.systemTexts.maxSpeed();
      Intrinsics.checkNotNullExpressionValue(var10002, "systemTexts.maxSpeed()");
      return var10000.create(var10001, var10002, detailValue).setConverter(BdDetailInfoListNew.getMaxSpeed$1.INSTANCE).setUnitHint(UnitHint.KMH_MPH).build();
   }

   @NotNull
   public final BdDetailInfoNew<String, String> getAbsPartNumberKit(@Nullable String detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = AbsPartNumberKit.INSTANCE;
      StringBinding var10002 = this.componentTexts.absPartNumberKit();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.absPartNumberKit()");
      return var10000.create(var10001, var10002, detailValue).build();
   }

   @NotNull
   public final BdDetailInfoNew<String, String> getAbsPartNumberHydraulicUnit(@Nullable String detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = AbsPartNumberHydraulicUnit.INSTANCE;
      StringBinding var10002 = this.componentTexts.absPartNumberHydraulicUnit();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.absPartNumberHydraulicUnit()");
      return var10000.create(var10001, var10002, detailValue).build();
   }

   @NotNull
   public final BdDetailInfoNew<String, String> getAbsSerialNumber(@Nullable String detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = AbsSerialNumber.INSTANCE;
      StringBinding var10002 = this.componentTexts.absSerialNumber();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.absSerialNumber()");
      return var10000.create(var10001, var10002, detailValue).build();
   }

   @NotNull
   public final BdDetailInfoNew<Semver, Semver> getAbsSoftwareVersion(@Nullable Semver detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = AbsSoftwareVersion.INSTANCE;
      StringBinding var10002 = this.componentTexts.absSoftwareVersion();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.absSoftwareVersion()");
      return var10000.create(var10001, var10002, detailValue).build();
   }

   @NotNull
   public final BdDetailInfoNew<Semver, Semver> getAbsHardwareVersion(@Nullable Semver detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = AbsHardwareVersion.INSTANCE;
      StringBinding var10002 = this.componentTexts.absHardwareVersion();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.absHardwareVersion()");
      return var10000.create(var10001, var10002, detailValue).build();
   }

   @NotNull
   public final BdDetailInfoNew<LocalDate, LocalDate> getAbsManufactureDate(@Nullable LocalDate detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = AbsManufactureDate.INSTANCE;
      StringBinding var10002 = this.componentTexts.absManufactureDate();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.absManufactureDate()");
      return var10000.create(var10001, var10002, detailValue).build();
   }

   @NotNull
   public final BdDetailInfoNew<Integer, Integer> getAbsNumberOfControls(@Nullable Integer detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = AbsHardwareVersion.INSTANCE;
      StringBinding var10002 = this.componentTexts.absNumberOfControls();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.absNumberOfControls()");
      return var10000.create(var10001, var10002, detailValue).build();
   }

   @NotNull
   public final BdDetailInfoNew<Integer, Integer> getAbsNumberOfFrontWheelSlipEvents(@Nullable Integer detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = NumberOfFrontWheelSlipEvents.INSTANCE;
      StringBinding var10002 = this.componentTexts.absNumberOfFrontWheelSlipEvents();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.absNumberOfFrontWheelSlipEvents()");
      return var10000.create(var10001, var10002, detailValue).build();
   }

   @NotNull
   public final BdDetailInfoNew<Integer, Integer> getAbsNumberOfRearWheelLiftEvents(@Nullable Integer detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = NumberOfRearWheelLiftEvents.INSTANCE;
      StringBinding var10002 = this.componentTexts.absNumberOfRearWheelLiftEvents();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.absNumberOfRearWheelLiftEvents()");
      return var10000.create(var10001, var10002, detailValue).build();
   }

   @NotNull
   public final BdDetailInfoNew<Bes2AbsSynchronizationStatus, String> getBes2AbsSynchronizationStatus(@Nullable Bes2AbsSynchronizationStatus detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = AbsSynchronizationStatus.INSTANCE;
      StringBinding var10002 = this.componentTexts.absSynchronizationStatus();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.absSynchronizationStatus()");
      return var10000.create(var10001, var10002, detailValue)
         .setConverterBinding(new BdDetailInfoListNew.getBes2AbsSynchronizationStatus$1(this.configurationDetailsI18n))
         .build();
   }

   @NotNull
   public final BdDetailInfoNew<Integer, Integer> getAbsNumberOfSoftwareUpdates(@Nullable Integer detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = AbsNumberOfSoftwareUpdates.INSTANCE;
      StringBinding var10002 = this.componentTexts.absNumberOfSoftwareUpdates();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.absNumberOfSoftwareUpdates()");
      return var10000.create(var10001, var10002, detailValue).build();
   }

   @NotNull
   public final BdDetailInfoNew<AbsWssTestStatus, String> getAbsWssTestStatusFront(@Nullable AbsWssTestStatus detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = WssTestStatusFront.INSTANCE;
      StringBinding var10002 = this.componentTexts.absWssTestFront();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.absWssTestFront()");
      return var10000.create(var10001, var10002, detailValue)
         .setConverterBinding(new BdDetailInfoListNew.getAbsWssTestStatusFront$1(this.configurationDetailsI18n))
         .build();
   }

   @NotNull
   public final BdDetailInfoNew<AbsWssTestStatus, String> getAbsWssTestStatusBack(@Nullable AbsWssTestStatus detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = WssTestStatusBack.INSTANCE;
      StringBinding var10002 = this.componentTexts.absWssTestBack();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.absWssTestBack()");
      return var10000.create(var10001, var10002, detailValue)
         .setConverterBinding(new BdDetailInfoListNew.getAbsWssTestStatusBack$1(this.configurationDetailsI18n))
         .build();
   }

   @NotNull
   public final BdDetailInfoNew<byte[], String> getBatteryCode(@Nullable byte[] detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = BatteryCode.INSTANCE;
      StringBinding var10002 = this.componentTexts.batteryCode();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.batteryCode()");
      return var10000.create(var10001, var10002, detailValue).setConverter(BdDetailInfoListNew.getBatteryCode$1.INSTANCE).build();
   }

   @NotNull
   public final BdDetailInfoNew<Double, Double> getDeliveredAhOverLifetime(@Nullable Double detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = DeliveredAhOverLifetime.INSTANCE;
      StringBinding var10002 = this.componentTexts.deliveredKAhOverLifetime();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.deliveredKAhOverLifetime()");
      return var10000.create(var10001, var10002, detailValue)
         .setConverter(BdDetailInfoListNew.getDeliveredAhOverLifetime$1.INSTANCE)
         .setUnitHint(UnitHint.KILO_AMPERE_HOURS)
         .build();
   }

   @NotNull
   public final BdDetailInfoNew<Double, Double> getMinimumCellVoltage(@Nullable Double detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = MinimumCellVoltage.INSTANCE;
      StringBinding var10002 = this.componentTexts.minimumCellVoltage();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.minimumCellVoltage()");
      return var10000.create(var10001, var10002, detailValue).setUnitHint(UnitHint.VOLT).setNumberFormat("#0.0").build();
   }

   @NotNull
   public final BdDetailInfoNew<UUID, UUID> getSystemIdBrc(@Nullable UUID detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = BrcSystemId.INSTANCE;
      StringBinding var10002 = this.componentTexts.boschSystemId();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.boschSystemId()");
      return var10000.simple(var10001, var10002, detailValue);
   }

   @NotNull
   public final BdDetailInfoNew<Integer, Double> getInternalBatteryVoltageBrc(@Nullable Integer detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = BrcBatterySoc.INSTANCE;
      StringBinding var10002 = this.componentTexts.internalBatterySOC();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.internalBatterySOC()");
      return var10000.create(var10001, var10002, detailValue)
         .setConverter(BdDetailInfoListNew.getInternalBatteryVoltageBrc$1.INSTANCE)
         .setUnitHint(UnitHint.VOLT)
         .setNumberFormat("#0.0")
         .build();
   }

   @NotNull
   public final BdDetailInfoNew<Timestamp, String> getTimeBrcOld(@Nullable Timestamp detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = BrcTime.INSTANCE;
      StringBinding var10002 = this.componentTexts.time();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.time()");
      BdDetailInfoBuilderNew var2 = var10000.create(var10001, var10002, detailValue);
      Function1 var3 = this.typeTranslator.getTimestampTranslatorOld();
      Intrinsics.checkNotNullExpressionValue(var3, "typeTranslator.timestampTranslatorOld");
      return var2.setConverter(var3).build();
   }

   @NotNull
   public final BdDetailInfoNew<Instant, String> getTimeBrc(@Nullable Instant detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = Time.INSTANCE;
      StringBinding var10002 = this.componentTexts.time();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.time()");
      BdDetailInfoBuilderNew var2 = var10000.create(var10001, var10002, detailValue);
      Function1 var3 = this.typeTranslator.getTimestampTranslator();
      Intrinsics.checkNotNullExpressionValue(var3, "typeTranslator.timestampTranslator");
      return var2.setConverter(var3).build();
   }

   @NotNull
   public final BdDetailInfoNew<String, String> getLanguage(@Nullable String detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = Language.INSTANCE;
      StringBinding var10002 = this.systemTexts.language();
      Intrinsics.checkNotNullExpressionValue(var10002, "systemTexts.language()");
      return var10000.create(var10001, var10002, detailValue)
         .setConverter(BdDetailInfoListNew.getLanguage$1.INSTANCE)
         .chainConverterBinding(new BdDetailInfoListNew.getLanguage$2(this.configurationDetailsI18n))
         .build();
   }

   @NotNull
   public final BdDetailInfoNew<Bes2BuiLanguage, String> getBes2language(@Nullable Bes2BuiLanguage detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = Bes2Language.INSTANCE;
      StringBinding var10002 = this.systemTexts.language();
      Intrinsics.checkNotNullExpressionValue(var10002, "systemTexts.language()");
      return var10000.create(var10001, var10002, detailValue, new BdDetailInfoListNew.getBes2language$1(this));
   }

   @NotNull
   public final BdDetailInfoNew<BikeTimeFormat, String> getTimeFormat(@Nullable BikeTimeFormat detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = TimeFormat.INSTANCE;
      StringBinding var10002 = this.systemTexts.timeFormat();
      Intrinsics.checkNotNullExpressionValue(var10002, "systemTexts.timeFormat()");
      return var10000.create(var10001, var10002, detailValue).setConverterBinding(new BdDetailInfoListNew.getTimeFormat$1(this)).build();
   }

   @NotNull
   public final BdDetailInfoNew<String, String> getTimeZone(@Nullable String detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = TimeZone.INSTANCE;
      StringBinding var10002 = this.systemTexts.timeZone();
      Intrinsics.checkNotNullExpressionValue(var10002, "systemTexts.timeZone()");
      return var10000.create(var10001, var10002, detailValue).build();
   }

   @NotNull
   public final BdDetailInfoNew<BikeUnits, String> getUnits(@Nullable BikeUnits detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = Units.INSTANCE;
      StringBinding var10002 = this.systemTexts.units();
      Intrinsics.checkNotNullExpressionValue(var10002, "systemTexts.units()");
      return var10000.create(var10001, var10002, detailValue).setConverterBinding(new BdDetailInfoListNew.getUnits$1(this)).build();
   }

   @NotNull
   public final BdDetailInfoNew<Boolean, BooleanText> getSystemLockFeatureEnabled(@Nullable Boolean detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = SystemLockFeatureEnabled.INSTANCE;
      StringBinding var10002 = this.systemTexts.systemLockFeatureEnabled();
      Intrinsics.checkNotNullExpressionValue(var10002, "systemTexts.systemLockFeatureEnabled()");
      BdDetailInfoBuilderNew var2 = var10000.create(var10001, var10002, detailValue);
      Function1 var3 = BooleanTranslator.booleanToYesNo();
      Intrinsics.checkNotNullExpressionValue(var3, "booleanToYesNo()");
      return var2.setConverter(var3).build();
   }

   @NotNull
   public final BdDetailInfoNew<Boolean, BooleanText> getSystemLocked(@Nullable Boolean detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = SystemLocked.INSTANCE;
      StringBinding var10002 = this.systemTexts.systemLocked();
      Intrinsics.checkNotNullExpressionValue(var10002, "systemTexts.systemLocked()");
      BdDetailInfoBuilderNew var2 = var10000.create(var10001, var10002, detailValue);
      Function1 var3 = BooleanTranslator.booleanToYesNo();
      Intrinsics.checkNotNullExpressionValue(var3, "booleanToYesNo()");
      return var2.setConverter(var3).build();
   }

   @NotNull
   public final BdDetailInfoNew<Integer, Integer> getBleBatteryCharge(@Nullable Integer detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = BleBatteryCharge.INSTANCE;
      StringBinding var10002 = this.systemTexts.batteryCharge();
      Intrinsics.checkNotNullExpressionValue(var10002, "systemTexts.batteryCharge()");
      BdDetailInfoBuilderNew builder = var10000.create(var10001, var10002, detailValue).setUnitHint(UnitHint.PERCENT);
      return builder.build();
   }

   @NotNull
   public final BdDetailInfoNew<String, String> getBleHwVersion(@Nullable String detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = HardwareVersionStr.INSTANCE;
      StringBinding var10002 = this.componentTexts.hwVersion();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.hwVersion()");
      return var10000.simple(var10001, var10002, detailValue);
   }

   @NotNull
   public final BdDetailInfoNew<String, String> getBleSwVersion(@Nullable String detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = SoftwareVersionStr.INSTANCE;
      StringBinding var10002 = this.componentTexts.swVersion();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.swVersion()");
      return var10000.simple(var10001, var10002, detailValue);
   }

   @NotNull
   public final BdDetailInfoNew<byte[], String> getBleMacAddress(@Nullable byte[] detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = BleMacAddress.INSTANCE;
      StringBinding var10002 = this.componentTexts.macAddress();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.macAddress()");
      return var10000.create(var10001, var10002, detailValue).setConverter(new BdDetailInfoListNew.getBleMacAddress$1(this.formatter)).build();
   }

   @NotNull
   public final BdDetailInfoNew<Integer, Integer> getBleVendorId(@Nullable Integer detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = BleVendorId.INSTANCE;
      StringBinding var10002 = this.componentTexts.bleVendorId();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.bleVendorId()");
      return var10000.simple(var10001, var10002, detailValue);
   }

   @NotNull
   public final BdDetailInfoNew<Integer, Integer> getBleComponentId(@Nullable Integer detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = BleComponentId.INSTANCE;
      StringBinding var10002 = this.componentTexts.bleComponentId();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.bleComponentId()");
      return var10000.simple(var10001, var10002, detailValue);
   }

   @NotNull
   public final BdDetailInfoNew<String, String> getManufacturerName(@Nullable String detailValue) {
      BdDetailInfoBuilderNew.Companion var10000 = BdDetailInfoBuilderNew.Companion;
      DiagnosticDetailId var10001 = ManufacturerName.INSTANCE;
      StringBinding var10002 = this.componentTexts.manufacturerName();
      Intrinsics.checkNotNullExpressionValue(var10002, "componentTexts.manufacturerName()");
      return var10000.simple(var10001, var10002, detailValue);
   }

   public static final ConfigurationDetailsI18n access$getConfigurationDetailsI18n$p(BdDetailInfoListNew $this) {
      return $this.configurationDetailsI18n;
   }

   public static final BdFormatter access$getFormatter$p(BdDetailInfoListNew $this) {
      return $this.formatter;
   }

   public static final LanguageWrapper access$getLanguageWrapper$p(BdDetailInfoListNew $this) {
      return $this.languageWrapper;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001H\n\u00a2\u0006\u0002\b\u0004",
      d2 = {"<anonymous>", "Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/BdDetailInfoBuilderNew;", "Lkotlin/UByte;", "", "invoke"}
   )
   static final class getAbsVariantChecksum$1
      extends Lambda<BdDetailInfoBuilderNew<UByte, String>>
      implements Function1<BdDetailInfoBuilderNew<UByte, UByte>, BdDetailInfoBuilderNew<UByte, String>> {
      public static final BdDetailInfoListNew.getAbsVariantChecksum$1 INSTANCE = new BdDetailInfoListNew.getAbsVariantChecksum$1();

      getAbsVariantChecksum$1() {
         super(1);
      }

      @NotNull
      public final BdDetailInfoBuilderNew<UByte, String> invoke(@NotNull BdDetailInfoBuilderNew<UByte, UByte> $this$create) {
         Intrinsics.checkNotNullParameter($this$create, "$this$create");
         return $this$create.setConverter(BdDetailInfoListNew.getAbsVariantChecksum$1.$1.INSTANCE);
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005",
         d2 = {"<anonymous>", "", "it", "Lkotlin/UByte;", "invoke-7apg3OU", "(B)Ljava/lang/String;"}
      )
      static final class $1 extends Lambda<String> implements Function1<UByte, String> {
         public static final BdDetailInfoListNew.getAbsVariantChecksum$1.$1 INSTANCE = new BdDetailInfoListNew.getAbsVariantChecksum$1.$1();

         $1() {
            super(1);
         }

         // REKONSTRUIERT aus Bytecode: Kotlin hat "invoke-7apg3OU(byte)" erzeugt (UByte ist Inline-Klasse);
         // die Brücke invoke(Object) macht im Original checkcast kotlin/UByte + unbox-impl.
         @NotNull
         public final String invoke(@NotNull UByte it) {
            byte[] var2 = new byte[]{KotlinBruecke.UByte_unbox$impl(it)};
            String var10000 = Hex.encodeHexString(var2);
            Intrinsics.checkNotNullExpressionValue(var10000, "encodeHexString(byteArrayOf(it.toByte()))");
            var10000 = var10000.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(var10000, "this as java.lang.String).toUpperCase(Locale.ROOT)");
            return "0x" + var10000;
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001H\n\u00a2\u0006\u0002\b\u0004",
      d2 = {"<anonymous>", "Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/BdDetailInfoBuilderNew;", "Lkotlin/UByte;", "", "invoke"}
   )
   static final class getAbsVariantId$1
      extends Lambda<BdDetailInfoBuilderNew<UByte, String>>
      implements Function1<BdDetailInfoBuilderNew<UByte, UByte>, BdDetailInfoBuilderNew<UByte, String>> {
      public static final BdDetailInfoListNew.getAbsVariantId$1 INSTANCE = new BdDetailInfoListNew.getAbsVariantId$1();

      getAbsVariantId$1() {
         super(1);
      }

      @NotNull
      public final BdDetailInfoBuilderNew<UByte, String> invoke(@NotNull BdDetailInfoBuilderNew<UByte, UByte> $this$create) {
         Intrinsics.checkNotNullParameter($this$create, "$this$create");
         return $this$create.setConverter(BdDetailInfoListNew.getAbsVariantId$1.$1.INSTANCE);
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005",
         d2 = {"<anonymous>", "", "it", "Lkotlin/UByte;", "invoke-7apg3OU", "(B)Ljava/lang/String;"}
      )
      static final class $1 extends Lambda<String> implements Function1<UByte, String> {
         public static final BdDetailInfoListNew.getAbsVariantId$1.$1 INSTANCE = new BdDetailInfoListNew.getAbsVariantId$1.$1();

         $1() {
            super(1);
         }

         // REKONSTRUIERT aus Bytecode: Kotlin hat "invoke-7apg3OU(byte)" erzeugt (UByte ist Inline-Klasse);
         // die Brücke invoke(Object) macht im Original checkcast kotlin/UByte + unbox-impl.
         @NotNull
         public final String invoke(@NotNull UByte it) {
            byte[] var2 = new byte[]{KotlinBruecke.UByte_unbox$impl(it)};
            String var10000 = Hex.encodeHexString(var2);
            Intrinsics.checkNotNullExpressionValue(var10000, "encodeHexString(byteArrayOf(it.toByte()))");
            var10000 = var10000.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(var10000, "this as java.lang.String).toUpperCase(Locale.ROOT)");
            return "0x" + var10000;
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0002\b\u0004",
      d2 = {"<anonymous>", "", "it", "", "invoke"}
   )
   static final class getBatteryCode$1 extends Lambda<String> implements Function1<byte[], String> {
      public static final BdDetailInfoListNew.getBatteryCode$1 INSTANCE = new BdDetailInfoListNew.getBatteryCode$1();

      getBatteryCode$1() {
         super(1);
      }

      @NotNull
      public final String invoke(@NotNull byte[] it) {
         Intrinsics.checkNotNullParameter(it, "it");
         String hexedValue = Hex.encodeHexString(it);
         Intrinsics.checkNotNullExpressionValue(hexedValue, "hexedValue");
         return "0x" + StringsKt.substring(hexedValue, RangesKt.until((int)0, (int)Math.min(10, hexedValue.length()))) + "...";
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005",
      d2 = {"<anonymous>", "", "value", "", "invoke", "(I)Ljava/lang/Double;"}
   )
   static final class getBatteryVoltageBcm$1 extends Lambda implements Function1 {  // Typargumente angepasst (Original generisch)
      public static final BdDetailInfoListNew.getBatteryVoltageBcm$1 INSTANCE = new BdDetailInfoListNew.getBatteryVoltageBcm$1();

      getBatteryVoltageBcm$1() {
         super(1);
      }

      @NotNull
      public final Double invoke(int value) {
         return value / 1000.0;
      }

      // Brücke wie im Original-Bytecode (Kotlin-Lambda mit primitivem Typ)
      @Override
      public Object invoke(Object p0) {
         return this.invoke(((Number)p0).intValue());
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001H\n\u00a2\u0006\u0002\b\u0004",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/BdDetailInfoBuilderNew;",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BikeCategory;",
            "",
            "invoke"
      }
   )
   static final class getBes2BikeCategory$1
      extends Lambda<BdDetailInfoBuilderNew<Bes2BikeCategory, String>>
      implements Function1<BdDetailInfoBuilderNew<Bes2BikeCategory, Bes2BikeCategory>, BdDetailInfoBuilderNew<Bes2BikeCategory, String>> {
      final BdDetailInfoListNew this$0;

      getBes2BikeCategory$1(BdDetailInfoListNew $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final BdDetailInfoBuilderNew<Bes2BikeCategory, String> invoke(@NotNull BdDetailInfoBuilderNew<Bes2BikeCategory, Bes2BikeCategory> $this$create) {
         Intrinsics.checkNotNullParameter($this$create, "$this$create");
         return $this$create.setConverterBinding(
            new BdDetailInfoListNew.getBes2BikeCategory$1.$1(BdDetailInfoListNew.access$getConfigurationDetailsI18n$p(this.this$0))
         );
      }

      // REKONSTRUIERT aus Bytecode: Kotlin-Funktionsreferenz configurationDetailsI18n::translate
      static final class $1 extends FunctionReferenceImpl implements Function1 {
         $1(Object receiver) {
            super(1, receiver, ConfigurationDetailsI18n.class, "translate", "translate(Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BikeCategory;)Ljavafx/beans/binding/StringBinding;", 0);
         }

         @NotNull
         public final StringBinding invoke(@NotNull Bes2BikeCategory p0) {
            return ((ConfigurationDetailsI18n)this.receiver).translate(p0);
         }

         // Brücke wie im Original-Bytecode
         @Override
         public Object invoke(Object p0) {
            return this.invoke((Bes2BikeCategory)p0);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001H\n\u00a2\u0006\u0002\b\u0004",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/BdDetailInfoBuilderNew;",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BikeLightConfiguration;",
            "",
            "invoke"
      }
   )
   static final class getBes2BikeLightConfiguration$1
      extends Lambda<BdDetailInfoBuilderNew<Bes2BikeLightConfiguration, String>>
      implements Function1<BdDetailInfoBuilderNew<Bes2BikeLightConfiguration, Bes2BikeLightConfiguration>, BdDetailInfoBuilderNew<Bes2BikeLightConfiguration, String>> {
      final BdDetailInfoListNew this$0;

      getBes2BikeLightConfiguration$1(BdDetailInfoListNew $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final BdDetailInfoBuilderNew<Bes2BikeLightConfiguration, String> invoke(
         @NotNull BdDetailInfoBuilderNew<Bes2BikeLightConfiguration, Bes2BikeLightConfiguration> $this$create
      ) {
         Intrinsics.checkNotNullParameter($this$create, "$this$create");
         return $this$create.setConverter(BdDetailInfoListNew.getBes2BikeLightConfiguration$1.$1.INSTANCE)
            .chainConverterBinding(new BdDetailInfoListNew.getBes2BikeLightConfiguration$1.$2(this.this$0));
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0002\b\u0004",
         d2 = {
               "<anonymous>",
               "Lcom/bosch/ebike/diagnostic/service/bes3/data/Bes3BikeLightConfigurationEnum;",
               "it",
               "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BikeLightConfiguration;",
               "invoke"
         }
      )
      static final class $1 extends Lambda<Bes3BikeLightConfigurationEnum> implements Function1<Bes2BikeLightConfiguration, Bes3BikeLightConfigurationEnum> {
         public static final BdDetailInfoListNew.getBes2BikeLightConfiguration$1.$1 INSTANCE = new BdDetailInfoListNew.getBes2BikeLightConfiguration$1.$1();

         $1() {
            super(1);
         }

         @NotNull
         public final Bes3BikeLightConfigurationEnum invoke(@NotNull Bes2BikeLightConfiguration it) {
            Intrinsics.checkNotNullParameter(it, "it");

            return switch (BdDetailInfoListNew$getBes2BikeLightConfiguration$1$1$WhenMappings.$EnumSwitchMapping$0[it.ordinal()]) {
               case 1 -> Bes3BikeLightConfigurationEnum.LIGHT_ALWAYS_OFF;
               case 2 -> Bes3BikeLightConfigurationEnum.USE_LIGHT_STATUS_AT_SHUTDOWN;
               case 3 -> Bes3BikeLightConfigurationEnum.LIGHT_ALWAYS_ON;
               default -> throw new NoWhenBranchMatchedException();
            };
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0002\b\u0004",
         d2 = {
               "<anonymous>",
               "Ljavafx/beans/binding/StringBinding;",
               "it",
               "Lcom/bosch/ebike/diagnostic/service/bes3/data/Bes3BikeLightConfigurationEnum;",
               "invoke"
         }
      )
      static final class $2 extends Lambda<StringBinding> implements Function1<Bes3BikeLightConfigurationEnum, StringBinding> {
         final BdDetailInfoListNew this$0;

         $2(BdDetailInfoListNew $receiver) {
            super(1);
            this.this$0 = $receiver;
         }

         @NotNull
         public final StringBinding invoke(@NotNull Bes3BikeLightConfigurationEnum it) {
            Intrinsics.checkNotNullParameter(it, "it");
            StringBinding var10000 = BdDetailInfoListNew.access$getConfigurationDetailsI18n$p(this.this$0).translate(it.toMessageBus());
            Intrinsics.checkNotNullExpressionValue(var10000, "configurationDetailsI18n\u2026nslate(it.toMessageBus())");
            return var10000;
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001H\n\u00a2\u0006\u0002\b\u0004",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/BdDetailInfoBuilderNew;",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BuiLanguage;",
            "",
            "invoke"
      }
   )
   static final class getBes2language$1
      extends Lambda<BdDetailInfoBuilderNew<Bes2BuiLanguage, String>>
      implements Function1<BdDetailInfoBuilderNew<Bes2BuiLanguage, Bes2BuiLanguage>, BdDetailInfoBuilderNew<Bes2BuiLanguage, String>> {
      final BdDetailInfoListNew this$0;

      getBes2language$1(BdDetailInfoListNew $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final BdDetailInfoBuilderNew<Bes2BuiLanguage, String> invoke(@NotNull BdDetailInfoBuilderNew<Bes2BuiLanguage, Bes2BuiLanguage> $this$create) {
         Intrinsics.checkNotNullParameter($this$create, "$this$create");
         return $this$create.setConverter(new BdDetailInfoListNew.getBes2language$1.$1(this.this$0));
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0002\b\u0004",
         d2 = {"<anonymous>", "", "lang", "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BuiLanguage;", "invoke"}
      )
      static final class $1 extends Lambda<String> implements Function1<Bes2BuiLanguage, String> {
         final BdDetailInfoListNew this$0;

         $1(BdDetailInfoListNew $receiver) {
            super(1);
            this.this$0 = $receiver;
         }

         @NotNull
         public final String invoke(@NotNull Bes2BuiLanguage lang) {
            Intrinsics.checkNotNullParameter(lang, "lang");

            String var4;
            label27: {
               BdLanguage bdLanguage = switch (BdDetailInfoListNew$getBes2language$1$1$WhenMappings.$EnumSwitchMapping$0[lang.ordinal()]) {
                  case 1 -> BdLanguage.GERMAN;
                  case 2 -> BdLanguage.ENGLISH;
                  case 3 -> BdLanguage.FRENCH;
                  case 4 -> BdLanguage.ITALIAN;
                  case 5 -> BdLanguage.SPANISH;
                  case 6 -> BdLanguage.JAPANESE;
                  case 7 -> BdLanguage.DUTCH;
                  case 8 -> null;
                  case 9 -> BdLanguage.DANISH;
                  case 10 -> BdLanguage.SWEDISH;
                  case 11 -> BdLanguage.PORTUGUESE;
                  default -> throw new NoWhenBranchMatchedException();
               };
               if (bdLanguage != null) {
                  Locale var3 = bdLanguage.getLocale();
                  if (var3 != null) {
                     var4 = var3.getDisplayLanguage(BdDetailInfoListNew.access$getLanguageWrapper$p(this.this$0).selectedLanguageProperty().get().getLocale());
                     if (var4 != null) {
                        break label27;
                     }
                  }
               }

               var4 = BdDetailInfoListNew.access$getConfigurationDetailsI18n$p(this.this$0).getSharedProperties().unknown().get();
            }

            Intrinsics.checkNotNullExpressionValue(var4, "bdLanguage?.locale?.getD\u2026roperties.unknown().get()");
            return var4;
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0002\b\u0004",
      d2 = {"<anonymous>", "Ljavafx/beans/binding/StringBinding;", "it", "Lcom/bosch/ebike/diagnostic/service/bes3/data/Bes3BikeCategory;", "invoke"}
   )
   static final class getBikeCategory$1 extends Lambda<StringBinding> implements Function1<Bes3BikeCategory, StringBinding> {
      final BdDetailInfoListNew this$0;

      getBikeCategory$1(BdDetailInfoListNew $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final StringBinding invoke(@NotNull Bes3BikeCategory it) {
         Intrinsics.checkNotNullParameter(it, "it");
         StringBinding var10000 = BdDetailInfoListNew.access$getConfigurationDetailsI18n$p(this.this$0).translate(it.toMessageBus());
         Intrinsics.checkNotNullExpressionValue(var10000, "configurationDetailsI18n\u2026nslate(it.toMessageBus())");
         return var10000;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0002\b\u0004",
      d2 = {"<anonymous>", "Ljavafx/beans/binding/StringBinding;", "it", "Lcom/bosch/ebike/diagnostic/service/bes3/data/Bes3BikeLightConfiguration;", "invoke"}
   )
   static final class getBikeLightConfiguration$1 extends Lambda<StringBinding> implements Function1<Bes3BikeLightConfiguration, StringBinding> {
      final BdDetailInfoListNew this$0;

      getBikeLightConfiguration$1(BdDetailInfoListNew $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final StringBinding invoke(@NotNull Bes3BikeLightConfiguration it) {
         Intrinsics.checkNotNullParameter(it, "it");
         StringBinding var10000 = BdDetailInfoListNew.access$getConfigurationDetailsI18n$p(this.this$0).translate(it.getValue().toMessageBus());
         Intrinsics.checkNotNullExpressionValue(var10000, "configurationDetailsI18n\u2026(it.value.toMessageBus())");
         return var10000;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001H\n\u00a2\u0006\u0002\b\u0004",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/BdDetailInfoBuilderNew;",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BduLightOutput;",
            "",
            "invoke"
      }
   )
   static final class getBikeLightOutput$1
      extends Lambda<BdDetailInfoBuilderNew<Bes2BduLightOutput, Integer>>
      implements Function1<BdDetailInfoBuilderNew<Bes2BduLightOutput, Bes2BduLightOutput>, BdDetailInfoBuilderNew<Bes2BduLightOutput, Integer>> {
      public static final BdDetailInfoListNew.getBikeLightOutput$1 INSTANCE = new BdDetailInfoListNew.getBikeLightOutput$1();

      getBikeLightOutput$1() {
         super(1);
      }

      @NotNull
      public final BdDetailInfoBuilderNew<Bes2BduLightOutput, Integer> invoke(
         @NotNull BdDetailInfoBuilderNew<Bes2BduLightOutput, Bes2BduLightOutput> $this$create
      ) {
         Intrinsics.checkNotNullParameter($this$create, "$this$create");
         return $this$create.setConverter(BdDetailInfoListNew.getBikeLightOutput$1.$1.INSTANCE).setUnitHint(UnitHint.VOLT);
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005",
         d2 = {
               "<anonymous>",
               "",
               "it",
               "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BduLightOutput;",
               "invoke",
               "(Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BduLightOutput;)Ljava/lang/Integer;"
         }
      )
      static final class $1 extends Lambda<Integer> implements Function1<Bes2BduLightOutput, Integer> {
         public static final BdDetailInfoListNew.getBikeLightOutput$1.$1 INSTANCE = new BdDetailInfoListNew.getBikeLightOutput$1.$1();

         $1() {
            super(1);
         }

         @NotNull
         public final Integer invoke(@NotNull Bes2BduLightOutput it) {
            Intrinsics.checkNotNullParameter(it, "it");

            return switch (BdDetailInfoListNew$getBikeLightOutput$1$1$WhenMappings.$EnumSwitchMapping$0[it.ordinal()]) {
               case 1, 2 -> 6;
               case 3 -> 12;
               default -> throw new NoWhenBranchMatchedException();
            };
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004",
      d2 = {"<anonymous>", "", "it", "invoke", "(D)Ljava/lang/Double;"}
   )
   static final class getDeliveredAhOverLifetime$1 extends Lambda implements Function1 {  // Typargumente angepasst (Original generisch)
      public static final BdDetailInfoListNew.getDeliveredAhOverLifetime$1 INSTANCE = new BdDetailInfoListNew.getDeliveredAhOverLifetime$1();

      getDeliveredAhOverLifetime$1() {
         super(1);
      }

      @NotNull
      public final Double invoke(double it) {
         return it / 1000.0;
      }

      // Brücke wie im Original-Bytecode (Kotlin-Lambda mit primitivem Typ)
      @Override
      public Object invoke(Object p0) {
         return this.invoke(((Number)p0).doubleValue());
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005",
      d2 = {"<anonymous>", "", "value", "", "invoke", "(J)Ljava/lang/Double;"}
   )
   static final class getDeliveredWhOverLifetime$1 extends Lambda implements Function1 {  // Typargumente angepasst (Original generisch)
      public static final BdDetailInfoListNew.getDeliveredWhOverLifetime$1 INSTANCE = new BdDetailInfoListNew.getDeliveredWhOverLifetime$1();

      getDeliveredWhOverLifetime$1() {
         super(1);
      }

      @NotNull
      public final Double invoke(long value) {
         return value / 1000.0;
      }

      // Brücke wie im Original-Bytecode (Kotlin-Lambda mit primitivem Typ)
      @Override
      public Object invoke(Object p0) {
         return this.invoke(((Number)p0).longValue());
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001H\n\u00a2\u0006\u0002\b\u0004",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/BdDetailInfoBuilderNew;",
            "",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/common/data/details/provider/BooleanText;",
            "invoke"
      }
   )
   static final class getDriveOffEnabled$1
      extends Lambda<BdDetailInfoBuilderNew<Boolean, BooleanText>>
      implements Function1<BdDetailInfoBuilderNew<Boolean, Boolean>, BdDetailInfoBuilderNew<Boolean, BooleanText>> {
      public static final BdDetailInfoListNew.getDriveOffEnabled$1 INSTANCE = new BdDetailInfoListNew.getDriveOffEnabled$1();

      getDriveOffEnabled$1() {
         super(1);
      }

      @NotNull
      public final BdDetailInfoBuilderNew<Boolean, BooleanText> invoke(@NotNull BdDetailInfoBuilderNew<Boolean, Boolean> $this$create) {
         Intrinsics.checkNotNullParameter($this$create, "$this$create");
         Function1 var10001 = BooleanTranslator.booleanToYesNo();
         Intrinsics.checkNotNullExpressionValue(var10001, "booleanToYesNo()");
         return $this$create.setConverter(var10001);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004",
      d2 = {"<anonymous>", "", "value", "invoke", "(J)Ljava/lang/Long;"}
   )
   static final class getDurationInThermalProtection$1 extends Lambda implements Function1 {  // Typargumente angepasst (Original generisch)
      public static final BdDetailInfoListNew.getDurationInThermalProtection$1 INSTANCE = new BdDetailInfoListNew.getDurationInThermalProtection$1();

      getDurationInThermalProtection$1() {
         super(1);
      }

      @NotNull
      public final Long invoke(long value) {
         return value / 60;
      }

      // Brücke wie im Original-Bytecode (Kotlin-Lambda mit primitivem Typ)
      @Override
      public Object invoke(Object p0) {
         return this.invoke(((Number)p0).longValue());
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005",
      d2 = {"<anonymous>", "", "it", "", "invoke", "(I)Ljava/lang/Double;"}
   )
   static final class getInternalBatteryVoltageBrc$1 extends Lambda implements Function1 {  // Typargumente angepasst (Original generisch)
      public static final BdDetailInfoListNew.getInternalBatteryVoltageBrc$1 INSTANCE = new BdDetailInfoListNew.getInternalBatteryVoltageBrc$1();

      getInternalBatteryVoltageBrc$1() {
         super(1);
      }

      @NotNull
      public final Double invoke(int it) {
         return it / 1000.0;
      }

      // Brücke wie im Original-Bytecode (Kotlin-Lambda mit primitivem Typ)
      @Override
      public Object invoke(Object p0) {
         return this.invoke(((Number)p0).intValue());
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n\u00a2\u0006\u0002\b\u0005",
      d2 = {"<anonymous>", "", "kotlin.jvm.PlatformType", "it", "Ljava/time/LocalDate;", "invoke"}
   )
   static final class getManufacturingDateUnformatted$1 extends Lambda<String> implements Function1<LocalDate, String> {
      final BdDetailInfoListNew this$0;

      getManufacturingDateUnformatted$1(BdDetailInfoListNew $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      public final String invoke(@NotNull LocalDate it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return BdDetailInfoListNew.access$getFormatter$p(this.this$0).formatDate(it, FormatStyle.SHORT);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001H\n\u00a2\u0006\u0002\b\u0004",
      d2 = {"<anonymous>", "Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/BdDetailInfoBuilderNew;", "Lcom/vdurmont/semver4j/Semver;", "", "invoke"}
   )
   static final class getMapSoftwareVersion$1
      extends Lambda<BdDetailInfoBuilderNew<Semver, String>>
      implements Function1<BdDetailInfoBuilderNew<Semver, Semver>, BdDetailInfoBuilderNew<Semver, String>> {
      public static final BdDetailInfoListNew.getMapSoftwareVersion$1 INSTANCE = new BdDetailInfoListNew.getMapSoftwareVersion$1();

      getMapSoftwareVersion$1() {
         super(1);
      }

      @NotNull
      public final BdDetailInfoBuilderNew<Semver, String> invoke(@NotNull BdDetailInfoBuilderNew<Semver, Semver> $this$create) {
         Intrinsics.checkNotNullParameter($this$create, "$this$create");
         return $this$create.setConverter(BdDetailInfoListNew.getMapSoftwareVersion$1.$1.INSTANCE);
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0002\b\u0004",
         d2 = {"<anonymous>", "", "semver", "Lcom/vdurmont/semver4j/Semver;", "invoke"}
      )
      static final class $1 extends Lambda<String> implements Function1<Semver, String> {
         public static final BdDetailInfoListNew.getMapSoftwareVersion$1.$1 INSTANCE = new BdDetailInfoListNew.getMapSoftwareVersion$1.$1();

         $1() {
            super(1);
         }

         @NotNull
         public final String invoke(@NotNull Semver semver) {
            Intrinsics.checkNotNullParameter(semver, "semver");
            StringBuilder customMapVersion = new StringBuilder();
            int var10001 = semver.getMajor() * 256;
            Integer var10002 = semver.getMinor();
            Intrinsics.checkNotNullExpressionValue(var10002, "semver.minor");
            customMapVersion.append(var10001 + var10002.intValue());
            Integer var10000 = semver.getPatch();
            Intrinsics.checkNotNullExpressionValue(var10000, "semver.patch");
            if (var10000.intValue() < 10) {
               customMapVersion.append(0);
            }

            Integer var4 = semver.getPatch();
            Intrinsics.checkNotNullExpressionValue(var4, "semver.patch");
            customMapVersion.append(var4.intValue());
            if (semver.getBuild().length() < 2) {
               customMapVersion.append(0);
            }

            customMapVersion.append(semver.getBuild());
            String var3 = customMapVersion.toString();
            Intrinsics.checkNotNullExpressionValue(var3, "customMapVersion.toString()");
            return var3;
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001*\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001H\n\u00a2\u0006\u0002\b\u0003",
      d2 = {"<anonymous>", "Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/BdDetailInfoBuilderNew;", "", "invoke"}
   )
   static final class getMinimumGearRatio$1
      extends Lambda<BdDetailInfoBuilderNew<Double, Double>>
      implements Function1<BdDetailInfoBuilderNew<Double, Double>, BdDetailInfoBuilderNew<Double, Double>> {
      public static final BdDetailInfoListNew.getMinimumGearRatio$1 INSTANCE = new BdDetailInfoListNew.getMinimumGearRatio$1();

      getMinimumGearRatio$1() {
         super(1);
      }

      @NotNull
      public final BdDetailInfoBuilderNew<Double, Double> invoke(@NotNull BdDetailInfoBuilderNew<Double, Double> $this$create) {
         Intrinsics.checkNotNullParameter($this$create, "$this$create");
         return $this$create;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001H\n\u00a2\u0006\u0002\b\u0004",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/BdDetailInfoBuilderNew;",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2ModelYear;",
            "",
            "invoke"
      }
   )
   static final class getModelYear$1
      extends Lambda<BdDetailInfoBuilderNew<Bes2ModelYear, String>>
      implements Function1<BdDetailInfoBuilderNew<Bes2ModelYear, Bes2ModelYear>, BdDetailInfoBuilderNew<Bes2ModelYear, String>> {
      final BdDetailInfoListNew this$0;

      getModelYear$1(BdDetailInfoListNew $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final BdDetailInfoBuilderNew<Bes2ModelYear, String> invoke(@NotNull BdDetailInfoBuilderNew<Bes2ModelYear, Bes2ModelYear> $this$create) {
         Intrinsics.checkNotNullParameter($this$create, "$this$create");
         return $this$create.setConverter(new BdDetailInfoListNew.getModelYear$1.$1(this.this$0));
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0002\b\u0004",
         d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2ModelYear;", "invoke"}
      )
      static final class $1 extends Lambda<String> implements Function1<Bes2ModelYear, String> {
         final BdDetailInfoListNew this$0;

         $1(BdDetailInfoListNew $receiver) {
            super(1);
            this.this$0 = $receiver;
         }

         @NotNull
         public final String invoke(@NotNull Bes2ModelYear it) {
            Intrinsics.checkNotNullParameter(it, "it");

            String var10000 = switch (BdDetailInfoListNew$getModelYear$1$1$WhenMappings.$EnumSwitchMapping$0[it.ordinal()]) {
               case 1 -> "< MY17";
               case 2 -> BdDetailInfoListNew.access$getConfigurationDetailsI18n$p(this.this$0).getSharedProperties().unknown().get();
               default -> it.name();
            };
            Intrinsics.checkNotNullExpressionValue(var10000, "when (it) {\n          Be\u2026else -> it.name\n        }");
            return var10000;
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0012\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u00012\u000e\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00040\u0004H\n\u00a2\u0006\u0004\b\u0005\u0010\u0006",
      d2 = {
            "<anonymous>",
            "",
            "kotlin.jvm.PlatformType",
            "it",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BuiPurionBatteryChargeState;",
            "invoke",
            "(Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BuiPurionBatteryChargeState;)Ljava/lang/Boolean;"
      }
   )
   static final class getPurionBatteryChargeState$1 extends Lambda<Boolean> implements Function1<Bes2BuiPurionBatteryChargeState, Boolean> {
      public static final BdDetailInfoListNew.getPurionBatteryChargeState$1 INSTANCE = new BdDetailInfoListNew.getPurionBatteryChargeState$1();

      getPurionBatteryChargeState$1() {
         super(1);
      }

      public final Boolean invoke(Bes2BuiPurionBatteryChargeState it) {
         return it == Bes2BuiPurionBatteryChargeState.OK;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001H\n\u00a2\u0006\u0002\b\u0004",
      d2 = {"<anonymous>", "Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/BdDetailInfoBuilderNew;", "Lkotlin/UShort;", "", "invoke"}
   )
   static final class getRearWheelCircumferenceChecksum$1
      extends Lambda<BdDetailInfoBuilderNew<UShort, String>>
      implements Function1<BdDetailInfoBuilderNew<UShort, UShort>, BdDetailInfoBuilderNew<UShort, String>> {
      public static final BdDetailInfoListNew.getRearWheelCircumferenceChecksum$1 INSTANCE = new BdDetailInfoListNew.getRearWheelCircumferenceChecksum$1();

      getRearWheelCircumferenceChecksum$1() {
         super(1);
      }

      @NotNull
      public final BdDetailInfoBuilderNew<UShort, String> invoke(@NotNull BdDetailInfoBuilderNew<UShort, UShort> $this$create) {
         Intrinsics.checkNotNullParameter($this$create, "$this$create");
         return $this$create.setConverter(BdDetailInfoListNew.getRearWheelCircumferenceChecksum$1.$1.INSTANCE);
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005",
         d2 = {"<anonymous>", "", "it", "Lkotlin/UShort;", "invoke-xj2QHRw", "(S)Ljava/lang/String;"}
      )
      static final class $1 extends Lambda<String> implements Function1<UShort, String> {
         public static final BdDetailInfoListNew.getRearWheelCircumferenceChecksum$1.$1 INSTANCE = new BdDetailInfoListNew.getRearWheelCircumferenceChecksum$1.$1();

         $1() {
            super(1);
         }

         // REKONSTRUIERT aus Bytecode: Kotlin hat "invoke-xj2QHRw(short)" erzeugt (UShort ist Inline-Klasse);
         // die Brücke invoke(Object) macht im Original checkcast kotlin/UShort + unbox-impl.
         @NotNull
         public final String invoke(@NotNull UShort it) {
            String var10000 = Hex.encodeHexString(ByteBuffer.allocate(2).putShort(KotlinBruecke.UShort_unbox$impl(it)).array());
            Intrinsics.checkNotNullExpressionValue(var10000, "encodeHexString(ByteBuff\u2026rt(it.toShort()).array())");
            var10000 = var10000.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(var10000, "this as java.lang.String).toUpperCase(Locale.ROOT)");
            return "0x" + var10000;
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n\u00a2\u0006\u0002\b\u0005",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/bes3/messagebus/SpeedSourceConfigurationEnumType$SpeedSourceConfigurationEnum;",
            "kotlin.jvm.PlatformType",
            "it",
            "Lcom/bosch/ebike/bes3/messagebus/OemSpeedSourceConfiguration;",
            "invoke"
      }
   )
   static final class getSecondarySpeedSource$1
      extends Lambda<SpeedSourceConfigurationEnum>
      implements Function1<OemSpeedSourceConfiguration, SpeedSourceConfigurationEnum> {
      public static final BdDetailInfoListNew.getSecondarySpeedSource$1 INSTANCE = new BdDetailInfoListNew.getSecondarySpeedSource$1();

      getSecondarySpeedSource$1() {
         super(1);
      }

      public final SpeedSourceConfigurationEnum invoke(@NotNull OemSpeedSourceConfiguration it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return it.getOemSecondSpeedSource();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0002\b\u0004",
      d2 = {"<anonymous>", "Ljavafx/beans/binding/StringBinding;", "it", "Lcom/bosch/ebike/diagnostic/data/BikeTimeFormat;", "invoke"}
   )
   static final class getTimeFormat$1 extends Lambda<StringBinding> implements Function1<BikeTimeFormat, StringBinding> {
      final BdDetailInfoListNew this$0;

      getTimeFormat$1(BdDetailInfoListNew $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final StringBinding invoke(@NotNull BikeTimeFormat it) {
         Intrinsics.checkNotNullParameter(it, "it");
         StringBinding var10000 = BdDetailInfoListNew.access$getConfigurationDetailsI18n$p(this.this$0).translate(it.toMessageBus());
         Intrinsics.checkNotNullExpressionValue(var10000, "configurationDetailsI18n\u2026nslate(it.toMessageBus())");
         return var10000;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0012\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u00012\u000e\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00040\u0004H\n\u00a2\u0006\u0004\b\u0005\u0010\u0006",
      d2 = {
            "<anonymous>",
            "",
            "kotlin.jvm.PlatformType",
            "it",
            "Lcom/bosch/ebike/bes3/messagebus/TransportationModeConfiguration;",
            "invoke",
            "(Lcom/bosch/ebike/bes3/messagebus/TransportationModeConfiguration;)Ljava/lang/Boolean;"
      }
   )
   static final class getTransportationModeConfiguration$1 extends Lambda<Boolean> implements Function1<TransportationModeConfiguration, Boolean> {
      public static final BdDetailInfoListNew.getTransportationModeConfiguration$1 INSTANCE = new BdDetailInfoListNew.getTransportationModeConfiguration$1();

      getTransportationModeConfiguration$1() {
         super(1);
      }

      public final Boolean invoke(TransportationModeConfiguration it) {
         return it.getTransportationMode();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005",
      d2 = {"<anonymous>", "", "it", "Lkotlin/time/Duration;", "invoke-LRDsOJo", "(J)Ljava/lang/String;"}
   )
   static final class getTripTime$1 extends Lambda<String> implements Function1<Duration, String> {
      public static final BdDetailInfoListNew.getTripTime$1 INSTANCE = new BdDetailInfoListNew.getTripTime$1();

      getTripTime$1() {
         super(1);
      }

      // REKONSTRUIERT aus Bytecode: Kotlin hat "invoke-LRDsOJo(long)" erzeugt (Duration ist Inline-Klasse);
      // die Brücke invoke(Object) macht im Original checkcast kotlin/time/Duration + unbox-impl.
      @NotNull
      public final String invoke(@NotNull Duration it) {
         long it$raw = KotlinBruecke.Duration_unbox$impl(it);
         long hour = KotlinBruecke.Duration_getInWholeHours$impl(it$raw);
         long minute = KotlinBruecke.Duration_getInWholeMinutes$impl(it$raw) - KotlinBruecke.Duration_getInWholeHours$impl(it$raw) * 60;
         String var7 = "%02d:%02d";
         Object[] var8 = new Object[]{hour, minute};
         var8 = var8;
         String var10000 = String.format(var7, Arrays.copyOf(var8, var8.length));
         Intrinsics.checkNotNullExpressionValue(var10000, "format(this, *args)");
         return var10000;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0012\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u00012\u000e\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00040\u0004H\n\u00a2\u0006\u0004\b\u0005\u0010\u0006",
      d2 = {
            "<anonymous>",
            "",
            "kotlin.jvm.PlatformType",
            "it",
            "Lcom/bosch/ebike/bes3/messagebus/TuningDetectionInformation;",
            "invoke",
            "(Lcom/bosch/ebike/bes3/messagebus/TuningDetectionInformation;)Ljava/lang/Boolean;"
      }
   )
   static final class getTuningDetection$1 extends Lambda<Boolean> implements Function1<TuningDetectionInformation, Boolean> {
      public static final BdDetailInfoListNew.getTuningDetection$1 INSTANCE = new BdDetailInfoListNew.getTuningDetection$1();

      getTuningDetection$1() {
         super(1);
      }

      public final Boolean invoke(TuningDetectionInformation it) {
         return it.getTuningDetectionFlag();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0002\b\u0004",
      d2 = {"<anonymous>", "Ljavafx/beans/binding/StringBinding;", "it", "Lcom/bosch/ebike/diagnostic/data/BikeUnits;", "invoke"}
   )
   static final class getUnits$1 extends Lambda<StringBinding> implements Function1<BikeUnits, StringBinding> {
      final BdDetailInfoListNew this$0;

      getUnits$1(BdDetailInfoListNew $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final StringBinding invoke(@NotNull BikeUnits it) {
         Intrinsics.checkNotNullParameter(it, "it");
         StringBinding var10000 = BdDetailInfoListNew.access$getConfigurationDetailsI18n$p(this.this$0).translate(it.toMessageBus());
         Intrinsics.checkNotNullExpressionValue(var10000, "configurationDetailsI18n\u2026nslate(it.toMessageBus())");
         return var10000;
      }
   }

   // ------------------------------------------------------------------------------------------
   // REKONSTRUIERT aus Bytecode: Kotlin-Funktionsreferenzen (kotlin.jvm.internal.FunctionReferenceImpl)
   // und Property-Referenzen (kotlin.jvm.internal.PropertyReference1Impl). Diese Klassen hat der
   // Decompiler nicht in diese Datei geschrieben, die Aufrufstellen verweisen aber auf sie.
   // ------------------------------------------------------------------------------------------

   static final class getPartNumber$1 extends FunctionReferenceImpl implements Function1 {
      getPartNumber$1(Object receiver) {
         super(1, receiver, BdFormatter.class, "formatPartNumber", "formatPartNumber(Ljava/lang/String;)Ljava/lang/String;", 0);
      }

      @NotNull
      public final String invoke(@NotNull String p0) {
         return ((BdFormatter)this.receiver).formatPartNumber(p0);
      }

      // Br\u00fccke wie im Original-Bytecode
      @Override
      public Object invoke(Object p0) {
         return this.invoke((String)p0);
      }
   }

   static final class getAbsCalibrationType$1 extends FunctionReferenceImpl implements Function1 {
      getAbsCalibrationType$1(Object receiver) {
         super(1, receiver, ConfigurationDetailsI18n.class, "translateAbsCalibrationType", "translateAbsCalibrationType(Ljava/lang/String;)Ljavafx/beans/binding/StringBinding;", 0);
      }

      @NotNull
      public final StringBinding invoke(@NotNull String p0) {
         return ((ConfigurationDetailsI18n)this.receiver).translateAbsCalibrationType(p0);
      }

      // Br\u00fccke wie im Original-Bytecode
      @Override
      public Object invoke(Object p0) {
         return this.invoke((String)p0);
      }
   }

   static final class getFrontWheelSpeedSensorAssemblyTest$1 extends FunctionReferenceImpl implements Function1 {
      getFrontWheelSpeedSensorAssemblyTest$1(Object receiver) {
         super(1, receiver, AbsWssTestStatus.Companion.class, "fromBes3Repr", "fromBes3Repr(Lcom/bosch/ebike/bes3/messagebus/TestResultEnumType$TestResultEnum;)Lcom/bosch/ebike/diagnostic/data/AbsWssTestStatus;", 0);
      }

      @NotNull
      public final AbsWssTestStatus invoke(@NotNull TestResultEnum p0) {
         Intrinsics.checkNotNullParameter(p0, "p0");
         return ((AbsWssTestStatus.Companion)this.receiver).fromBes3Repr(p0);
      }

      // Br\u00fccke wie im Original-Bytecode
      @Override
      public Object invoke(Object p0) {
         return this.invoke((TestResultEnum)p0);
      }
   }

   static final class getFrontWheelSpeedSensorAssemblyTest$2 extends FunctionReferenceImpl implements Function1 {
      getFrontWheelSpeedSensorAssemblyTest$2(Object receiver) {
         super(1, receiver, ConfigurationDetailsI18n.class, "translate", "translate(Lcom/bosch/ebike/diagnostic/data/AbsWssTestStatus;)Ljavafx/beans/binding/StringBinding;", 0);
      }

      @NotNull
      public final StringBinding invoke(@NotNull AbsWssTestStatus p0) {
         return ((ConfigurationDetailsI18n)this.receiver).translate(p0);
      }

      // Br\u00fccke wie im Original-Bytecode
      @Override
      public Object invoke(Object p0) {
         return this.invoke((AbsWssTestStatus)p0);
      }
   }

   static final class getRearWheelSpeedSensorAssemblyTest$1 extends FunctionReferenceImpl implements Function1 {
      getRearWheelSpeedSensorAssemblyTest$1(Object receiver) {
         super(1, receiver, AbsWssTestStatus.Companion.class, "fromBes3Repr", "fromBes3Repr(Lcom/bosch/ebike/bes3/messagebus/TestResultEnumType$TestResultEnum;)Lcom/bosch/ebike/diagnostic/data/AbsWssTestStatus;", 0);
      }

      @NotNull
      public final AbsWssTestStatus invoke(@NotNull TestResultEnum p0) {
         Intrinsics.checkNotNullParameter(p0, "p0");
         return ((AbsWssTestStatus.Companion)this.receiver).fromBes3Repr(p0);
      }

      // Br\u00fccke wie im Original-Bytecode
      @Override
      public Object invoke(Object p0) {
         return this.invoke((TestResultEnum)p0);
      }
   }

   static final class getRearWheelSpeedSensorAssemblyTest$2 extends FunctionReferenceImpl implements Function1 {
      getRearWheelSpeedSensorAssemblyTest$2(Object receiver) {
         super(1, receiver, ConfigurationDetailsI18n.class, "translate", "translate(Lcom/bosch/ebike/diagnostic/data/AbsWssTestStatus;)Ljavafx/beans/binding/StringBinding;", 0);
      }

      @NotNull
      public final StringBinding invoke(@NotNull AbsWssTestStatus p0) {
         return ((ConfigurationDetailsI18n)this.receiver).translate(p0);
      }

      // Br\u00fccke wie im Original-Bytecode
      @Override
      public Object invoke(Object p0) {
         return this.invoke((AbsWssTestStatus)p0);
      }
   }

   static final class getFrontBrakeFoundation$1 extends FunctionReferenceImpl implements Function1 {
      getFrontBrakeFoundation$1(Object receiver) {
         super(1, receiver, ConfigurationDetailsI18n.class, "translateAbsFrontBrakeDiscCaliper", "translateAbsFrontBrakeDiscCaliper(Ljava/lang/String;)Ljavafx/beans/binding/StringBinding;", 0);
      }

      @NotNull
      public final StringBinding invoke(@NotNull String p0) {
         return ((ConfigurationDetailsI18n)this.receiver).translateAbsFrontBrakeDiscCaliper(p0);
      }

      // Br\u00fccke wie im Original-Bytecode
      @Override
      public Object invoke(Object p0) {
         return this.invoke((String)p0);
      }
   }

   static final class getNumberOfChargeCycles$1 extends FunctionReferenceImpl implements Function1 {
      public static final BdDetailInfoListNew.getNumberOfChargeCycles$1 INSTANCE = new BdDetailInfoListNew.getNumberOfChargeCycles$1();

      getNumberOfChargeCycles$1() {
         super(1, Double.TYPE, "toInt", "intValue()I", 0);
      }

      @NotNull
      public final Integer invoke(double p0) {
         return (int)p0;
      }

      // Br\u00fccke wie im Original-Bytecode (Kotlin-Funktionsreferenz mit primitivem Typ)
      @Override
      public Object invoke(Object p0) {
         return this.invoke(((Number)p0).doubleValue());
      }
   }

   static final class getBatteryStatusBcm$1 extends FunctionReferenceImpl implements Function1 {
      getBatteryStatusBcm$1(Object receiver) {
         super(1, receiver, ConfigurationDetailsI18n.class, "translate", "translate(Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/data/connectmodule/InternalBatteryStatus;)Ljavafx/beans/binding/StringBinding;", 0);
      }

      @NotNull
      public final StringBinding invoke(@NotNull InternalBatteryStatus p0) {
         return ((ConfigurationDetailsI18n)this.receiver).translate(p0);
      }

      // Br\u00fccke wie im Original-Bytecode
      @Override
      public Object invoke(Object p0) {
         return this.invoke((InternalBatteryStatus)p0);
      }
   }

   static final class getAlarmFeatureSettingsMotionAlarm$1 extends FunctionReferenceImpl implements Function1 {
      getAlarmFeatureSettingsMotionAlarm$1(Object receiver) {
         super(1, receiver, ConfigurationDetailsI18n.class, "translate", "translate(Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/data/connectmodule/AlarmFeatureSetting;)Ljavafx/beans/binding/StringBinding;", 0);
      }

      @NotNull
      public final StringBinding invoke(@NotNull AlarmFeatureSetting p0) {
         return ((ConfigurationDetailsI18n)this.receiver).translate(p0);
      }

      // Br\u00fccke wie im Original-Bytecode
      @Override
      public Object invoke(Object p0) {
         return this.invoke((AlarmFeatureSetting)p0);
      }
   }

   static final class getAlarmFeatureSettingsSignificantMotionAlarm$1 extends FunctionReferenceImpl implements Function1 {
      getAlarmFeatureSettingsSignificantMotionAlarm$1(Object receiver) {
         super(1, receiver, ConfigurationDetailsI18n.class, "translate", "translate(Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/data/connectmodule/AlarmFeatureSetting;)Ljavafx/beans/binding/StringBinding;", 0);
      }

      @NotNull
      public final StringBinding invoke(@NotNull AlarmFeatureSetting p0) {
         return ((ConfigurationDetailsI18n)this.receiver).translate(p0);
      }

      // Br\u00fccke wie im Original-Bytecode
      @Override
      public Object invoke(Object p0) {
         return this.invoke((AlarmFeatureSetting)p0);
      }
   }

   static final class getPrimarySpeedSource$1 extends FunctionReferenceImpl implements Function1 {
      getPrimarySpeedSource$1(Object receiver) {
         super(1, receiver, ConfigurationDetailsI18n.class, "translate", "translate(Lcom/bosch/ebike/bes3/messagebus/SpeedSourceConfigurationEnumType$SpeedSourceConfigurationEnum;)Ljavafx/beans/binding/StringBinding;", 0);
      }

      @NotNull
      public final StringBinding invoke(@NotNull SpeedSourceConfigurationEnum p0) {
         return ((ConfigurationDetailsI18n)this.receiver).translate(p0);
      }

      // Br\u00fccke wie im Original-Bytecode
      @Override
      public Object invoke(Object p0) {
         return this.invoke((SpeedSourceConfigurationEnum)p0);
      }
   }

   static final class getSecondarySpeedSource$2 extends FunctionReferenceImpl implements Function1 {
      getSecondarySpeedSource$2(Object receiver) {
         super(1, receiver, ConfigurationDetailsI18n.class, "translate", "translate(Lcom/bosch/ebike/bes3/messagebus/SpeedSourceConfigurationEnumType$SpeedSourceConfigurationEnum;)Ljavafx/beans/binding/StringBinding;", 0);
      }

      @NotNull
      public final StringBinding invoke(@NotNull SpeedSourceConfigurationEnum p0) {
         return ((ConfigurationDetailsI18n)this.receiver).translate(p0);
      }

      // Br\u00fccke wie im Original-Bytecode
      @Override
      public Object invoke(Object p0) {
         return this.invoke((SpeedSourceConfigurationEnum)p0);
      }
   }

   static final class getMultiPurposePowerPort$1 extends FunctionReferenceImpl implements Function1 {
      getMultiPurposePowerPort$1(Object receiver) {
         super(1, receiver, MultiPurposePortStatus.Companion.class, "of", "of(Lcom/bosch/ebike/bes3/messagebus/MultiPurposePortConfigurationEnumType$MultiPurposePortConfigurationEnum;)Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/MultiPurposePortStatus;", 0);
      }

      @NotNull
      public final MultiPurposePortStatus invoke(@NotNull MultiPurposePortConfigurationEnum p0) {
         return ((MultiPurposePortStatus.Companion)this.receiver).of(p0);
      }

      // Br\u00fccke wie im Original-Bytecode
      @Override
      public Object invoke(Object p0) {
         return this.invoke((MultiPurposePortConfigurationEnum)p0);
      }
   }

   static final class getMultiPurposePowerPort$2 extends FunctionReferenceImpl implements Function1 {
      getMultiPurposePowerPort$2(Object receiver) {
         super(1, receiver, ConfigurationDetailsI18n.class, "translate", "translate(Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/MultiPurposePortStatus;)Ljavafx/beans/binding/StringBinding;", 0);
      }

      @NotNull
      public final StringBinding invoke(@NotNull MultiPurposePortStatus p0) {
         return ((ConfigurationDetailsI18n)this.receiver).translate(p0);
      }

      // Br\u00fccke wie im Original-Bytecode
      @Override
      public Object invoke(Object p0) {
         return this.invoke((MultiPurposePortStatus)p0);
      }
   }

   static final class getMaximumAvailableMotorTorque$1 extends FunctionReferenceImpl implements Function1 {
      public static final BdDetailInfoListNew.getMaximumAvailableMotorTorque$1 INSTANCE = new BdDetailInfoListNew.getMaximumAvailableMotorTorque$1();

      getMaximumAvailableMotorTorque$1() {
         super(1, MaximumMotorTorque.class, "value", "value()D", 0);
      }

      @NotNull
      public final Double invoke(@NotNull MaximumMotorTorque p0) {
         Intrinsics.checkNotNullParameter(p0, "p0");
         return p0.value();
      }

      // Br\u00fccke wie im Original-Bytecode
      @Override
      public Object invoke(Object p0) {
         return this.invoke((MaximumMotorTorque)p0);
      }
   }

   static final class getMaximumAvailableMotorTorque$2 extends FunctionReferenceImpl implements Function1 {
      public static final BdDetailInfoListNew.getMaximumAvailableMotorTorque$2 INSTANCE = new BdDetailInfoListNew.getMaximumAvailableMotorTorque$2();

      getMaximumAvailableMotorTorque$2() {
         super(1, MathKt.class, "roundToLong", "roundToLong(D)J", 1);
      }

      @NotNull
      public final Long invoke(double p0) {
         return MathKt.roundToLong(p0);
      }

      // Br\u00fccke wie im Original-Bytecode (Kotlin-Funktionsreferenz mit primitivem Typ)
      @Override
      public Object invoke(Object p0) {
         return this.invoke(((Number)p0).doubleValue());
      }
   }

   static final class getMaxAssistantSpeed$1 extends FunctionReferenceImpl implements Function1 {
      public static final BdDetailInfoListNew.getMaxAssistantSpeed$1 INSTANCE = new BdDetailInfoListNew.getMaxAssistantSpeed$1();

      getMaxAssistantSpeed$1() {
         super(1, Double.TYPE, "toInt", "intValue()I", 0);
      }

      @NotNull
      public final Integer invoke(double p0) {
         return (int)p0;
      }

      // Br\u00fccke wie im Original-Bytecode (Kotlin-Funktionsreferenz mit primitivem Typ)
      @Override
      public Object invoke(Object p0) {
         return this.invoke(((Number)p0).doubleValue());
      }
   }

   static final class getMaxSpeed$1 extends FunctionReferenceImpl implements Function1 {
      public static final BdDetailInfoListNew.getMaxSpeed$1 INSTANCE = new BdDetailInfoListNew.getMaxSpeed$1();

      getMaxSpeed$1() {
         super(1, Double.TYPE, "toInt", "intValue()I", 0);
      }

      @NotNull
      public final Integer invoke(double p0) {
         return (int)p0;
      }

      // Br\u00fccke wie im Original-Bytecode (Kotlin-Funktionsreferenz mit primitivem Typ)
      @Override
      public Object invoke(Object p0) {
         return this.invoke(((Number)p0).doubleValue());
      }
   }

   static final class getStartAssistModeConfiguration$1 extends FunctionReferenceImpl implements Function1 {
      getStartAssistModeConfiguration$1(Object receiver) {
         super(1, receiver, ConfigurationDetailsI18n.class, "translate", "translate(Lcom/bosch/ebike/bes3/messagebus/StartAssistModePositionEnumType$StartAssistModePositionEnum;)Ljavafx/beans/binding/StringBinding;", 0);
      }

      @NotNull
      public final StringBinding invoke(@NotNull StartAssistModePositionEnum p0) {
         return ((ConfigurationDetailsI18n)this.receiver).translate(p0);
      }

      // Br\u00fccke wie im Original-Bytecode
      @Override
      public Object invoke(Object p0) {
         return this.invoke((StartAssistModePositionEnum)p0);
      }
   }

   static final class getHighPowerPortConfigurableByIbd$1 extends PropertyReference1Impl {
      public static final BdDetailInfoListNew.getHighPowerPortConfigurableByIbd$1 INSTANCE = new BdDetailInfoListNew.getHighPowerPortConfigurableByIbd$1();

      getHighPowerPortConfigurableByIbd$1() {
         super(Bes3OemPortConfiguration.class, "highPowerPortConfigurableByIbd", "getHighPowerPortConfigurableByIbd()Z", 0);
      }

      @Override
      public Object get(Object p0) {
         return ((Bes3OemPortConfiguration)p0).getHighPowerPortConfigurableByIbd();
      }
   }

   static final class getLowPowerPortConfigurableByIbd$1 extends PropertyReference1Impl {
      public static final BdDetailInfoListNew.getLowPowerPortConfigurableByIbd$1 INSTANCE = new BdDetailInfoListNew.getLowPowerPortConfigurableByIbd$1();

      getLowPowerPortConfigurableByIbd$1() {
         super(Bes3OemPortConfiguration.class, "lowPowerPortConfigurableByIbd", "getLowPowerPortConfigurableByIbd()Z", 0);
      }

      @Override
      public Object get(Object p0) {
         return ((Bes3OemPortConfiguration)p0).getLowPowerPortConfigurableByIbd();
      }
   }

   static final class getMultiPurposePortConfigurableByIbd$1 extends PropertyReference1Impl {
      public static final BdDetailInfoListNew.getMultiPurposePortConfigurableByIbd$1 INSTANCE = new BdDetailInfoListNew.getMultiPurposePortConfigurableByIbd$1();

      getMultiPurposePortConfigurableByIbd$1() {
         super(Bes3MultiPurposePortConfiguration.class, "multiPurposePortConfigurableByIbd", "getMultiPurposePortConfigurableByIbd()Z", 0);
      }

      @Override
      public Object get(Object p0) {
         return ((Bes3MultiPurposePortConfiguration)p0).getMultiPurposePortConfigurableByIbd();
      }
   }

   static final class getComponentType$1 extends PropertyReference1Impl {
      public static final BdDetailInfoListNew.getComponentType$1 INSTANCE = new BdDetailInfoListNew.getComponentType$1();

      getComponentType$1() {
         super(Bes2ComponentType.class, "name", "name()Ljava/lang/String;", 0);
      }

      @Override
      public Object get(Object p0) {
         return ((Bes2ComponentType)p0).name();
      }
   }

   static final class getBes2AbsSynchronizationStatus$1 extends FunctionReferenceImpl implements Function1 {
      getBes2AbsSynchronizationStatus$1(Object receiver) {
         super(1, receiver, ConfigurationDetailsI18n.class, "translate", "translate(Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2AbsSynchronizationStatus;)Ljavafx/beans/binding/StringBinding;", 0);
      }

      @NotNull
      public final StringBinding invoke(@NotNull Bes2AbsSynchronizationStatus p0) {
         return ((ConfigurationDetailsI18n)this.receiver).translate(p0);
      }

      // Br\u00fccke wie im Original-Bytecode
      @Override
      public Object invoke(Object p0) {
         return this.invoke((Bes2AbsSynchronizationStatus)p0);
      }
   }

   static final class getAbsWssTestStatusFront$1 extends FunctionReferenceImpl implements Function1 {
      getAbsWssTestStatusFront$1(Object receiver) {
         super(1, receiver, ConfigurationDetailsI18n.class, "translate", "translate(Lcom/bosch/ebike/diagnostic/data/AbsWssTestStatus;)Ljavafx/beans/binding/StringBinding;", 0);
      }

      @NotNull
      public final StringBinding invoke(@NotNull AbsWssTestStatus p0) {
         return ((ConfigurationDetailsI18n)this.receiver).translate(p0);
      }

      // Br\u00fccke wie im Original-Bytecode
      @Override
      public Object invoke(Object p0) {
         return this.invoke((AbsWssTestStatus)p0);
      }
   }

   static final class getAbsWssTestStatusBack$1 extends FunctionReferenceImpl implements Function1 {
      getAbsWssTestStatusBack$1(Object receiver) {
         super(1, receiver, ConfigurationDetailsI18n.class, "translate", "translate(Lcom/bosch/ebike/diagnostic/data/AbsWssTestStatus;)Ljavafx/beans/binding/StringBinding;", 0);
      }

      @NotNull
      public final StringBinding invoke(@NotNull AbsWssTestStatus p0) {
         return ((ConfigurationDetailsI18n)this.receiver).translate(p0);
      }

      // Br\u00fccke wie im Original-Bytecode
      @Override
      public Object invoke(Object p0) {
         return this.invoke((AbsWssTestStatus)p0);
      }
   }

   static final class getLanguage$1 extends FunctionReferenceImpl implements Function1 {
      public static final BdDetailInfoListNew.getLanguage$1 INSTANCE = new BdDetailInfoListNew.getLanguage$1();

      getLanguage$1() {
         super(1, SystemLanguage.class, "fromLocaleString", "fromLocaleString(Ljava/lang/String;)Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SystemLanguage;", 0);
      }

      @NotNull
      public final SystemLanguage invoke(@NotNull String p0) {
         return SystemLanguage.fromLocaleString(p0);
      }

      // Br\u00fccke wie im Original-Bytecode
      @Override
      public Object invoke(Object p0) {
         return this.invoke((String)p0);
      }
   }

   static final class getLanguage$2 extends FunctionReferenceImpl implements Function1 {
      getLanguage$2(Object receiver) {
         super(1, receiver, ConfigurationDetailsI18n.class, "translate", "translate(Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SystemLanguage;)Ljavafx/beans/binding/StringBinding;", 0);
      }

      @NotNull
      public final StringBinding invoke(@NotNull SystemLanguage p0) {
         return ((ConfigurationDetailsI18n)this.receiver).translate(p0);
      }

      // Br\u00fccke wie im Original-Bytecode
      @Override
      public Object invoke(Object p0) {
         return this.invoke((SystemLanguage)p0);
      }
   }

   static final class getBleMacAddress$1 extends FunctionReferenceImpl implements Function1 {
      getBleMacAddress$1(Object receiver) {
         super(1, receiver, BdFormatter.class, "macToString", "macToString([B)Ljava/lang/String;", 0);
      }

      @NotNull
      public final String invoke(@NotNull byte[] p0) {
         return ((BdFormatter)this.receiver).macToString(p0);
      }

      // Br\u00fccke wie im Original-Bytecode
      @Override
      public Object invoke(Object p0) {
         return this.invoke((byte[])p0);
      }
   }
}
