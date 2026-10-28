package com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.details.formatter;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Diagnosable;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.CanEShift;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Component;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ThirdPartyComponent;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.Battery;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.PrimaryBattery;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ble.BleDevice;
import com.bosch.ebike.diagnostic.base.ui.style.BdFormatter;
import com.bosch.ebike.diagnostic.base.ui.style.LanguageWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.common.data.details.formatter.HardwareDetailFormatterList;
import com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BdDetailInfo;
import com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BdDetailInfoBuilder;
import com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BdDetailInfoBuilder.Companion;
import com.bosch.ebike.diagnostic.bdp.ui.data.details.provider.BdDetailInfoList;
import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetail;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetail;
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
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.Bes2BikeCategory;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.Bes2BikeLightConfiguration;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.Bes2Language;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.Bes3BikeCategory;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.Bes3BikeLightConfiguration;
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
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.NumberOfAbsControls;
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
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.SystemId;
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
import com.bosch.ebike.diagnostic.feature.diagnostic.overview.DiagnosticOverviewComponent;
import com.bosch.ebike.diagnostic.feature.diagnostic.overview.DiagnosticOverviewComponentId;
import com.bosch.ebike.diagnostic.feature.diagnostic.overview.DiagnosticOverviewComponentIdBes3;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringBinding;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\u0010\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\u0012\u0010\u001e\u001a\u00020\u001f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0002J,\u0010 \u001a\f\u0012\u0004\u0012\u0002H\"\u0012\u0002\b\u00030!\"\u0004\b\u0000\u0010\"2\u0006\u0010\u001b\u001a\u00020\u001c2\f\u0010#\u001a\b\u0012\u0004\u0012\u0002H\"0$J\u0014\u0010%\u001a\u0006\u0012\u0002\b\u00030&2\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J?\u0010'\u001a\u000e\u0012\u0004\u0012\u0002H\"\u0012\u0004\u0012\u0002H(0!\"\u0004\b\u0000\u0010\"\"\u0004\b\u0001\u0010(*\b\u0012\u0004\u0012\u0002H\"0)2\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u0002H\"\u0012\u0004\u0012\u0002H(0!H\u0082\bJ\u000e\u0010+\u001a\u0004\u0018\u00010,*\u00020-H\u0002R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018\u00a8\u0006.",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/diagnosticoverview/details/formatter/DiagnosticDetailFormatterList;",
         "",
         "list",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/BdDetailInfoList;",
         "hardwareDetailFormatterList",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/data/details/formatter/HardwareDetailFormatterList;",
         "formatter",
         "Lcom/bosch/ebike/diagnostic/base/ui/style/BdFormatter;",
         "language",
         "Lcom/bosch/ebike/diagnostic/base/ui/style/LanguageWrapper;",
         "(Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/BdDetailInfoList;Lcom/bosch/ebike/diagnostic/bdp/ui/common/data/details/formatter/HardwareDetailFormatterList;Lcom/bosch/ebike/diagnostic/base/ui/style/BdFormatter;Lcom/bosch/ebike/diagnostic/base/ui/style/LanguageWrapper;)V",
         "dummyBattery",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$PrimaryBattery;",
         "dummyBleDevice",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ble/BleDevice;",
         "dummyComponent",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl;",
         "dummyThirdPartyDevice",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/CanEShift;",
         "getFormatter",
         "()Lcom/bosch/ebike/diagnostic/base/ui/style/BdFormatter;",
         "getLanguage",
         "()Lcom/bosch/ebike/diagnostic/base/ui/style/LanguageWrapper;",
         "getList",
         "()Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/BdDetailInfoList;",
         "getBattery",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$Battery;",
         "base",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/overview/DiagnosticOverviewComponent;",
         "getBleDevice",
         "getComponent",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Component;",
         "getDetailInfo",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/data/details/provider/BdDetailInfo;",
         "T",
         "detail",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetail;",
         "getThirdPartyDevice",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ThirdPartyComponent;",
         "typeCheck",
         "S",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
         "it",
         "unwrapBes3",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/Diagnosable;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/overview/DiagnosticOverviewComponentId;",
         "bdp-ui"
   }
)
public final class DiagnosticDetailFormatterList {
   @NotNull
   private final BdDetailInfoList list;
   @NotNull
   private final HardwareDetailFormatterList hardwareDetailFormatterList;
   @NotNull
   private final BdFormatter formatter;
   @NotNull
   private final LanguageWrapper language;
   @NotNull
   private final PrimaryBattery dummyBattery;
   @NotNull
   private final RemoteControl dummyComponent;
   @NotNull
   private final BleDevice dummyBleDevice;
   @NotNull
   private final CanEShift dummyThirdPartyDevice;

   @Inject
   public DiagnosticDetailFormatterList(
      @NotNull BdDetailInfoList list,
      @NotNull HardwareDetailFormatterList hardwareDetailFormatterList,
      @NotNull BdFormatter formatter,
      @NotNull LanguageWrapper language
   ) {
      super();
      Intrinsics.checkNotNullParameter(list, "list");
      Intrinsics.checkNotNullParameter(hardwareDetailFormatterList, "hardwareDetailFormatterList");
      Intrinsics.checkNotNullParameter(formatter, "formatter");
      Intrinsics.checkNotNullParameter(language, "language");
      this.list = list;
      this.hardwareDetailFormatterList = hardwareDetailFormatterList;
      this.formatter = formatter;
      this.language = language;
      this.dummyBattery = PrimaryBattery.INSTANCE;
      this.dummyComponent = RemoteControl.INSTANCE;
      this.dummyBleDevice = new BleDevice(0);
      this.dummyThirdPartyDevice = CanEShift.INSTANCE;
   }

   @NotNull
   public final BdDetailInfoList getList() {
      return this.list;
   }

   @NotNull
   public final BdFormatter getFormatter() {
      return this.formatter;
   }

   @NotNull
   public final LanguageWrapper getLanguage() {
      return this.language;
   }

   @NotNull
   public final <T> BdDetailInfo<T, ?> getDetailInfo(@NotNull DiagnosticOverviewComponent base, @NotNull DiagnosticDetail<T> detail) {
      Intrinsics.checkNotNullParameter(base, "base");
      Intrinsics.checkNotNullParameter(detail, "detail");
      DiagnosticDetailId d = detail.getDetail();
      BdDetailInfo var10000;
      if (d instanceof WrappedHardwareDetailId) {
         var10000 = this.hardwareDetailFormatterList
            .getDetailInfo(new HardwareDetail<>(((WrappedHardwareDetailId)d).getHardwareDetailId(), detail.getValue()), this.getComponent(base));
      } else if (d instanceof BleMacAddress) {
         BdDetailInfo it$iv = this.list.getBleMacAddress(this.getBleDevice(base));
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof BleVendorId) {
         BdDetailInfo it$iv = this.list.getBleVendorId(this.getBleDevice(base));
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof BleComponentId) {
         BdDetailInfo it$iv = this.list.getBleComponentId(this.getBleDevice(base));
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof HardwareVersionStr) {
         BdDetailInfo it$iv = this.list.getBleHwVersion(this.getBleDevice(base));
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof ModemFirmwareVersion) {
         BdDetailInfo it$iv = this.list.getModemFirmwareVersion();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof SoftwareVersionStr) {
         BdDetailInfo it$iv = this.list.getBleSwVersion(this.getBleDevice(base));
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof HighPowerPortActive) {
         BdDetailInfo it$iv = this.list.getHighPowerPortActive();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof BduLockFeatureEnabled) {
         BdDetailInfo it$iv = this.list.getBduLockFeatureEnabled();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof BduLocked) {
         BdDetailInfo it$iv = this.list.getComponentLockedBdu();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof LowPowerPortActive) {
         BdDetailInfo it$iv = this.list.getLowPowerPortActive();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof MultiPurposePowerPort) {
         BdDetailInfo it$iv = this.list.getMultiPurposePowerPort();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof PrimarySpeedSource) {
         BdDetailInfo it$iv = this.list.getPrimarySpeedSource();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof SecondarySpeedSource) {
         BdDetailInfo it$iv = this.list.getSecondSpeedSource();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof AbsBrakeDiskSizeFront) {
         BdDetailInfo it$iv = this.list.getFrontBrakeDiscSize();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof AbsBrakeFoundationFront) {
         BdDetailInfo it$iv = this.list.getFrontBrakeFoundation();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof AbsBrakeHoseLengthFromCaliper) {
         BdDetailInfo it$iv = this.list.getBrakeHoseLengthFromFrontAntiLockBrakeSystemToWheelCaliper();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof AbsBrakeHoseLengthFromMasterCylinder) {
         BdDetailInfo var24 = this.list.getBrakeHoseLengthFromMasterCylinderToFrontAntiLockBrakeSystem();
         int $i$f$typeCheck = 0;
         var10000 = var24;
      } else if (d instanceof AbsCalibrationType) {
         BdDetailInfo it$iv = this.list.getAbsCalibrationType();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof BduComponentLockNonce) {
         BdDetailInfo it$iv = this.list.getComponentLockNonceBdu();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof BduMaximumMotorTorque) {
         BdDetailInfo it$iv = this.list.getMaximumAvailableMotorTorque();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof BduSystemId) {
         BdDetailInfo it$iv = this.list.getBikeIdBdu();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof BrcBatterySoc) {
         BdDetailInfo it$iv = this.list.getInternalBatteryVoltageBrc();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof BrcSystemId) {
         BdDetailInfo it$iv = this.list.getBikeIdBrc();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof BrcTime) {
         BdDetailInfo it$iv = this.list.getTimeBrcOld();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof BcmShippingMode) {
         BdDetailInfo it$iv = this.list.getShippingMode();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof BcmTransportationModeConfiguration) {
         BdDetailInfo it$iv = this.list.getTransportationModeConfiguration();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof BcmBatteryStatus) {
         BdDetailInfo it$iv = this.list.getBatteryStatusBcm();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof BcmBatteryVoltage) {
         BdDetailInfo it$iv = this.list.getBatteryVoltageBcm();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof BcmLatestGnssTimestamp) {
         BdDetailInfo it$iv = this.list.getLatestGnssTimestamp();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof BcmAlarmFeatureEnabledConfiguration) {
         BdDetailInfo it$iv = this.list.getAlarmFeatureEnabledConfiguration();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof BcmAlarmFeatureSettingsMotionAlarm) {
         BdDetailInfo it$iv = this.list.getAlarmFeatureSettingsMotionAlarm();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof BcmAlarmFeatureSettingsSignificantMotionAlarm) {
         BdDetailInfo it$iv = this.list.getAlarmFeatureSettingsSignificantMotionAlarm();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof AbsMode) {
         BdDetailInfo it$iv = this.list.getAbsMode();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof AbsReleasedAfterAssembly) {
         BdDetailInfo it$iv = this.list.getAbsReleasedAfterAssembly();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof FrontWheelSpeedSensorAssemblyTest) {
         BdDetailInfo it$iv = this.list.getFrontWheelSpeedSensorAssemblyTest();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof RearWheelSpeedSensorAssemblyTest) {
         BdDetailInfo it$iv = this.list.getRearWheelSpeedSensorAssemblyTest();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof PresentCellVoltage) {
         BdDetailInfo it$iv = this.list.getPresentCellVoltage(this.getBattery(base));
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof MinimumCellVoltage) {
         BdDetailInfo it$iv = this.list.getMinimumCellVoltage();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof DeliveredWhOverLifetime) {
         BdDetailInfo it$iv = this.list.getDeliveredWhOverLifetime(this.getBattery(base));
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof DurationInThermalProtection) {
         BdDetailInfo it$iv = this.list.getDurationInThermalProtection(this.getBattery(base));
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof MaximumChargingCurrent) {
         BdDetailInfo it$iv = this.list.getMaximumChargingCurrent(this.getBattery(base));
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof PresentCellTemperature) {
         BdDetailInfo it$iv = this.list.getPresentCellTemperature(this.getBattery(base));
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof MaximumPackTemperature) {
         BdDetailInfo it$iv = this.list.getMaximumPackTemperature(this.getBattery(base));
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof MinimumPackTemperature) {
         BdDetailInfo it$iv = this.list.getMinimumPackTemperature(this.getBattery(base));
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof NumberOfChargeCycles) {
         BdDetailInfo it$iv = this.list.getNumberOfChargeCycles(this.getBattery(base));
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof StateOfChargeBbp) {
         BdDetailInfo it$iv = this.list.getStateOfChargeBbp(this.getBattery(base));
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof BleBatteryCharge) {
         BdDetailInfo it$iv = this.list.getBleBatteryCharge(this.getBleDevice(base));
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof AutoGearEnabled) {
         BdDetailInfo it$iv = this.list.getAutoGearEnabled();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof AutoDownShift) {
         BdDetailInfo it$iv = this.list.getAutoDownShift();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof DefaultGear) {
         BdDetailInfo it$iv = this.list.getDefaultGear();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof GearboxHwVersion) {
         BdDetailInfo it$iv = this.list.getGearboxHwVersion();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof GearboxProductId) {
         BdDetailInfo it$iv = this.list.getGearboxProductId();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof GearboxSerialNumber) {
         BdDetailInfo it$iv = this.list.getGearboxSerialNumber();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof GearboxSwVersion) {
         BdDetailInfo it$iv = this.list.getGearboxSoftwareVersion();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof GearboxVendorId) {
         BdDetailInfo it$iv = this.list.getGearboxVendorId();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof GearboxType) {
         BdDetailInfo it$iv = this.list.getGearboxType();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof NumberOfGears) {
         BdDetailInfo it$iv = this.list.getNumberOfGears();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof EbikeDisablerFunction) {
         BdDetailInfo it$iv = this.list.getDisablerFunction();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof StatusDisablerFunction) {
         BdDetailInfo it$iv = this.list.getDisablerFunctionStatus();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof EbikeRecoveryIdentifier) {
         BdDetailInfo it$iv = this.list.getDisablerRecoveryIdentifier();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof BatteryCode) {
         BdDetailInfo it$iv = this.list.getBatteryCode();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof ComponentType) {
         BdDetailInfo it$iv = this.list.getComponentType();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof ManufacturingDateUnformatted) {
         BdDetailInfo it$iv = this.list.getManufacturingDate();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof DeliveredAhOverLifetime) {
         BdDetailInfo it$iv = this.list.getDeliveredAhOverLifetime();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof ApplicationGearshiftName) {
         BdDetailInfo it$iv = this.list.getApplicationGearshiftCurrentName();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof ApplicationGearshiftId) {
         BdDetailInfo it$iv = this.list.getApplicationGearshiftCurrentId();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof BatteryKeyLockNumber) {
         BdDetailInfo it$iv = this.list.getBatteryKeyLockNumber();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof FrontWheelCircumference) {
         BdDetailInfo it$iv = this.list.getFrontWheelCircumference();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof WalkAssistanceMaxSpeed) {
         BdDetailInfo it$iv = this.list.getWalkAssistConfigurationMaximumSpeed();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof MaxAssistanceSpeed) {
         BdDetailInfo it$iv = this.list.getMaxAssistantSpeed();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof MaximumGearRatio) {
         BdDetailInfo it$iv = this.list.getMaximumGearRatio();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof OemBikeId) {
         BdDetailInfo it$iv = this.list.getOemBikeId();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof OemBikeModelId) {
         BdDetailInfo it$iv = this.list.getOemBikeModelId();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof OemBrandName) {
         BdDetailInfo it$iv = this.list.getOemBrandName();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof OemManufacturingDate) {
         BdDetailInfo it$iv = this.list.getOemManufacturingDate();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof OemManufacturingLine) {
         BdDetailInfo it$iv = this.list.getOemManufacturingLine();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof OemManufacturingLocation) {
         BdDetailInfo it$iv = this.list.getOemManufacturingLocation();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof RearWheelCircumferenceOem) {
         BdDetailInfo it$iv = this.list.getRearWheelCircumferenceOem();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof RearWheelCircumferenceUser) {
         BdDetailInfo it$iv = this.list.getRearWheelCircumferenceUser();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof SystemId) {
         BdDetailInfo it$iv = this.list.getBikeIdBdu();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof TuningFlag) {
         BdDetailInfo it$iv = this.list.getSpeedManipulation();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof WalkAssistConfigurableIbd) {
         BdDetailInfo it$iv = this.list.getWalkAssistConfigurableIbd();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof WalkAssistEnabledIbd) {
         BdDetailInfo it$iv = this.list.getWalkAssistEnabled();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof ApplicationProductId) {
         BdDetailInfo it$iv = this.list.getApplicationProductCurrentId();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof ApplicationProductName) {
         BdDetailInfo it$iv = this.list.getApplicationProductCurrentName();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof ApplicationRegioSpeedId) {
         BdDetailInfo it$iv = this.list.getApplicationRegioSpeedCurrentId();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof ApplicationRegioSpeedName) {
         BdDetailInfo it$iv = this.list.getApplicationRegioSpeedCurrentName();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof Bes3BikeCategory) {
         BdDetailInfo it$iv = this.list.getBikeCategory();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof BikeLightAvailable) {
         BdDetailInfo it$iv = this.list.getBikeLightAvailable();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof BikeLightConfigurableIbd) {
         BdDetailInfo it$iv = this.list.getBikeLightConfigurableIbd();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof Bes3BikeLightConfiguration) {
         BdDetailInfo it$iv = this.list.getBikeLightConfiguration();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof BikeLightPower) {
         BdDetailInfo it$iv = this.list.getBikeLightPower();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof HighPowerPortConfigurableByIbd) {
         BdDetailInfo it$iv = this.list.getHighPowerPortConfigurableByIbd();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof Language) {
         BdDetailInfo it$iv = this.list.getLanguage();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof LowPowerPortConfigurableByIbd) {
         BdDetailInfo it$iv = this.list.getLowPowerPortConfigurableByIbd();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof MultiPurposePortConfigurableByIbd) {
         BdDetailInfo it$iv = this.list.getMultiPurposePortConfigurableByIbd();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof OemFreeTextField) {
         BdDetailInfo it$iv = this.list.getOemFreeTextField();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof Time) {
         BdDetailInfo it$iv = this.list.getTimeBrc();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof TimeFormat) {
         BdDetailInfo it$iv = this.list.getTimeFormat();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof TimeZone) {
         BdDetailInfo it$iv = this.list.getTimeZone();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof Units) {
         BdDetailInfo it$iv = this.list.getUnits();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof ConnectModuleReady) {
         BdDetailInfo var109 = this.list.getConnectModuleReady(false, false);
         int $i$f$typeCheck = 0;
         var10000 = var109;
      } else if (d instanceof SystemLockFeatureEnabled) {
         BdDetailInfo it$iv = this.list.getSystemLockFeatureEnabled();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof SystemLocked) {
         BdDetailInfo it$iv = this.list.getSystemLocked();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof RangeExtenderReady) {
         BdDetailInfo it$iv = this.list.getRangeExtenderReady();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof PurionBatteryChargeState) {
         BdDetailInfo it$iv = this.list.getPurionBatteryChargeState();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof AbsVariantChecksum) {
         BdDetailInfo it$iv = this.list.getAbsVariantChecksum();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof AbsVariantId) {
         BdDetailInfo it$iv = this.list.getAbsVariantId();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof ApplicationId) {
         BdDetailInfo it$iv = this.list.getApplicationId();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof Bes2BikeCategory) {
         BdDetailInfo it$iv = this.list.getBes2BikeCategory();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof BikeLightOutput) {
         BdDetailInfo it$iv = this.list.getBikeLightOutput();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof Bes2BikeLightConfiguration) {
         BdDetailInfo it$iv = this.list.getBes2BikeLightConfiguration();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof DriveOffEnabled) {
         BdDetailInfo it$iv = this.list.getDriveOffEnabled();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof MinimumGearRatio) {
         BdDetailInfo it$iv = this.list.getMinimumGearRatio();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof ModelYear) {
         BdDetailInfo it$iv = this.list.getModelYear();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof RearWheelCircumferenceChecksum) {
         BdDetailInfo it$iv = this.list.getRearWheelCircumferenceChecksum();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof Bes2Language) {
         BdDetailInfo it$iv = this.list.getBes2language();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof NyonBatteryChargeValue) {
         BdDetailInfo it$iv = this.list.getNyonBatteryChargeValue();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof BackendSoftwareVersion) {
         BdDetailInfo it$iv = this.list.getBackendSoftwareVersion();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof FrontendSoftwareVersion) {
         BdDetailInfo it$iv = this.list.getFrontendSoftwareVersion();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof MapSoftwareVersion) {
         BdDetailInfo it$iv = this.list.getMapSoftwareVersion();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof TripTime) {
         BdDetailInfo it$iv = this.list.getTripTime();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof TripDistance) {
         BdDetailInfo it$iv = this.list.getTripDistance();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof MaxSpeed) {
         BdDetailInfo it$iv = this.list.getMaxSpeed();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof AbsPartNumberKit) {
         BdDetailInfo it$iv = this.list.getAbsPartNumberKit();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof AbsPartNumberHydraulicUnit) {
         BdDetailInfo it$iv = this.list.getAbsPartNumberHydraulicUnit();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof AbsManufactureDate) {
         BdDetailInfo it$iv = this.list.getAbsManufactureDate();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof AbsSerialNumber) {
         BdDetailInfo it$iv = this.list.getAbsSerialNumber();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof AbsSoftwareVersion) {
         BdDetailInfo it$iv = this.list.getAbsSoftwareVersion();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof AbsHardwareVersion) {
         BdDetailInfo it$iv = this.list.getAbsHardwareVersion();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof NumberOfAbsControls) {
         BdDetailInfo it$iv = this.list.getAbsNumberOfControls();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof NumberOfFrontWheelSlipEvents) {
         BdDetailInfo it$iv = this.list.getAbsNumberOfFrontWheelSlipEvents();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof NumberOfRearWheelLiftEvents) {
         BdDetailInfo it$iv = this.list.getAbsNumberOfRearWheelLiftEvents();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof AbsSynchronizationStatus) {
         BdDetailInfo it$iv = this.list.getAbsSynchronizationStatus();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof AbsNumberOfSoftwareUpdates) {
         BdDetailInfo it$iv = this.list.getAbsNumberOfSoftwareUpdates();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof WssTestStatusFront) {
         BdDetailInfo it$iv = this.list.getAbsWssTestStatusFront();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof WssTestStatusBack) {
         BdDetailInfo it$iv = this.list.getAbsWssTestStatusBack();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof StartupAssistModeConfiguration) {
         BdDetailInfo it$iv = this.list.getStartAssistModeConfiguration();
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else {
         if (!(d instanceof ManufacturerName)) {
            Companion var285 = BdDetailInfoBuilder.Companion;
            StringBinding var10001 = Bindings.createStringBinding(DiagnosticDetailFormatterList::getDetailInfo$lambda$0);
            Intrinsics.checkNotNullExpressionValue(var10001, "createStringBinding({ \"\" })");
            return var285.<T>create(var10001).build();
         }

         BdDetailInfo it$iv = this.list.getManufacturerName(this.getThirdPartyDevice(base));
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      }

      BdDetailInfo result = var10000;
      Intrinsics.checkNotNull(
         result,
         "null cannot be cast to non-null type com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BdDetailInfo<T of com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.details.formatter.DiagnosticDetailFormatterList.getDetailInfo, *>"
      );
      return result;
   }

   private final Battery getBattery(DiagnosticOverviewComponent base) {
      Diagnosable var2 = this.unwrapBes3(base.getIdObj());
      Battery var10000 = var2 instanceof Battery ? (Battery)var2 : null;
      if ((var2 instanceof Battery ? (Battery)var2 : null) == null) {
         var10000 = this.dummyBattery;
      }

      return var10000;
   }

   private final Component getComponent(DiagnosticOverviewComponent base) {
      Diagnosable var3;
      label21: {
         if (base != null) {
            DiagnosticOverviewComponentId var10000 = base.getIdObj();
            if (var10000 != null) {
               var3 = this.unwrapBes3(var10000);
               break label21;
            }
         }

         var3 = null;
      }

      Diagnosable var2 = var3;
      var3 = var2 instanceof Component ? (Component)var2 : null;
      if ((var2 instanceof Component ? (Component)var2 : null) == null) {
         var3 = this.dummyComponent;
      }

      return var3;
   }

   private final BleDevice getBleDevice(DiagnosticOverviewComponent base) {
      Diagnosable var2 = this.unwrapBes3(base.getIdObj());
      BleDevice var10000 = var2 instanceof BleDevice ? (BleDevice)var2 : null;
      if ((var2 instanceof BleDevice ? (BleDevice)var2 : null) == null) {
         var10000 = this.dummyBleDevice;
      }

      return var10000;
   }

   private final ThirdPartyComponent<?> getThirdPartyDevice(DiagnosticOverviewComponent base) {
      Diagnosable var2 = this.unwrapBes3(base.getIdObj());
      ThirdPartyComponent var10000 = var2 instanceof ThirdPartyComponent ? (ThirdPartyComponent)var2 : null;
      if ((var2 instanceof ThirdPartyComponent ? (ThirdPartyComponent)var2 : null) == null) {
         var10000 = this.dummyThirdPartyDevice;
      }

      return var10000;
   }

   private final Diagnosable unwrapBes3(DiagnosticOverviewComponentId $this$unwrapBes3) {
      return ($this$unwrapBes3 instanceof DiagnosticOverviewComponentIdBes3 ? (DiagnosticOverviewComponentIdBes3)$this$unwrapBes3 : null) != null
         ? ($this$unwrapBes3 instanceof DiagnosticOverviewComponentIdBes3 ? (DiagnosticOverviewComponentIdBes3)$this$unwrapBes3 : null).getBase()
         : null;
   }

   private final <T, S> BdDetailInfo<T, S> typeCheck(DiagnosticDetailId<T> $this$typeCheck, BdDetailInfo<T, S> it) {
      int $i$f$typeCheck = 0;
      return it;
   }

   private static final String getDetailInfo$lambda$0() {
      return "";
   }
}
