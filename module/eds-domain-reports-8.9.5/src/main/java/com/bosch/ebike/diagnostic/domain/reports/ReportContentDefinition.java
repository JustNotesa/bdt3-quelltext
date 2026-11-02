package com.bosch.ebike.diagnostic.domain.reports;

import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE;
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
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.AbsMode;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.AbsReleasedAfterAssembly;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.ApplicationGearshiftId;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.ApplicationGearshiftName;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.ApplicationProductId;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.ApplicationProductName;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.ApplicationRegioSpeedId;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.ApplicationRegioSpeedName;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BackendSoftwareVersion;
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
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.Bes3BikeCategory;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.Bes3BikeLightConfiguration;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BikeLightAvailable;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BikeLightConfigurableIbd;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BikeLightPower;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BleBatteryCharge;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BleComponentId;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BleMacAddress;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BleVendorId;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BrcBatterySoc;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BrcSystemId;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.ComponentType;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.ConnectModuleReady;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.DeliveredWhOverLifetime;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.DurationInThermalProtection;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.FrontWheelCircumference;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.FrontWheelSpeedSensorAssemblyTest;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.FrontendSoftwareVersion;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.HardwareVersionStr;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.HighPowerPortActive;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.HighPowerPortConfigurableByIbd;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.Language;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.LowPowerPortActive;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.LowPowerPortConfigurableByIbd;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.ManufacturerName;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.ManufacturingDateUnformatted;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.MapSoftwareVersion;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.MaximumChargingCurrent;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.MaximumGearRatio;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.MaximumPackTemperature;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.MinimumPackTemperature;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.ModemFirmwareVersion;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.MultiPurposePortConfigurableByIbd;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.MultiPurposePowerPort;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.NumberOfChargeCycles;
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
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.RearWheelCircumferenceOem;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.RearWheelCircumferenceUser;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.RearWheelSpeedSensorAssemblyTest;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.SecondarySpeedSource;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.SoftwareVersionStr;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.StartupAssistModeConfiguration;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.StateOfChargeBbp;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.SystemId;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.SystemLockFeatureEnabled;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.SystemLocked;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.Time;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.TimeFormat;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.TimeZone;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.TuningFlag;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.Units;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.WalkAssistConfigurableIbd;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.WalkAssistEnabledIbd;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.WalkAssistanceMaxSpeed;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.WrappedHardwareDetailId;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u001f2\u00020\u0001:\u0004\u001f !\"B\u0089\u0002\b\u0004\u0012\u0010\u0010\u0002\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003\u0012\u0010\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003\u0012\u0010\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003\u0012\u0010\u0010\u0007\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003\u0012\u0010\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003\u0012\u0010\u0010\t\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003\u0012\u0010\u0010\n\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003\u0012\u0010\u0010\u000b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003\u0012\u0010\u0010\f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003\u0012\u0010\u0010\r\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003\u0012\u0010\u0010\u000e\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003\u0012\u0010\u0010\u000f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003\u0012\u0010\u0010\u0010\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0014\u001a\u00020\u0012\u00a2\u0006\u0002\u0010\u0015J\u0018\u0010\u001c\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u00032\u0006\u0010\u001d\u001a\u00020\u001eR\u0018\u0010\t\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0018\u0010\u0007\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0018\u0010\n\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0018\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0018\u0010\u0010\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0018\u0010\u000f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0018\u0010\r\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0018\u0010\u000e\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0018\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0018\u0010\u000b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0018\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0018\u0010\f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0014\u001a\u00020\u0012\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0011\u001a\u00020\u0012\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\u0013\u001a\u00020\u0012\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u001b\u0010\u0002\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b\u0082\u0001\u0003#$%\u00a8\u0006&",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/domain/reports/ReportContentDefinition;",
         "",
         "systemContentIds",
         "",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
         "bduContentList",
         "bhuContentList",
         "bbpContentList",
         "brcContentList",
         "basContentList",
         "bcmContentList",
         "bleContentList",
         "eShiftContentList",
         "bes2DisplayContentList",
         "bes2MotorContentList",
         "bes2BatteryContentList",
         "bes2AntilockContentList",
         "hasGeneralStatistics",
         "",
         "hasRideStatistics",
         "hasAssistModeConfiguration",
         "(Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;ZZZ)V",
         "getHasAssistModeConfiguration",
         "()Z",
         "getHasGeneralStatistics",
         "getHasRideStatistics",
         "getSystemContentIds",
         "()Ljava/util/Set;",
         "getComponentContentIds",
         "type",
         "Lcom/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE;",
         "Companion",
         "CustomerReportDefinition",
         "DealerReportDefinition",
         "ManufacturerReportDefinition",
         "Lcom/bosch/ebike/diagnostic/domain/reports/ReportContentDefinition$CustomerReportDefinition;",
         "Lcom/bosch/ebike/diagnostic/domain/reports/ReportContentDefinition$DealerReportDefinition;",
         "Lcom/bosch/ebike/diagnostic/domain/reports/ReportContentDefinition$ManufacturerReportDefinition;",
         "eds-domain-reports"
   }
)
public abstract sealed class ReportContentDefinition
   permits ReportContentDefinition.CustomerReportDefinition,
   ReportContentDefinition.DealerReportDefinition,
   ReportContentDefinition.ManufacturerReportDefinition {
   @NotNull
   public static final ReportContentDefinition.Companion Companion = new ReportContentDefinition.Companion(null);
   @NotNull
   private final Set<DiagnosticDetailId<?>> systemContentIds;
   @NotNull
   private final Set<DiagnosticDetailId<?>> bduContentList;
   @NotNull
   private final Set<DiagnosticDetailId<?>> bhuContentList;
   @NotNull
   private final Set<DiagnosticDetailId<?>> bbpContentList;
   @NotNull
   private final Set<DiagnosticDetailId<?>> brcContentList;
   @NotNull
   private final Set<DiagnosticDetailId<?>> basContentList;
   @NotNull
   private final Set<DiagnosticDetailId<?>> bcmContentList;
   @NotNull
   private final Set<DiagnosticDetailId<?>> bleContentList;
   @NotNull
   private final Set<DiagnosticDetailId<?>> eShiftContentList;
   @NotNull
   private final Set<DiagnosticDetailId<?>> bes2DisplayContentList;
   @NotNull
   private final Set<DiagnosticDetailId<?>> bes2MotorContentList;
   @NotNull
   private final Set<DiagnosticDetailId<?>> bes2BatteryContentList;
   @NotNull
   private final Set<DiagnosticDetailId<?>> bes2AntilockContentList;
   private final boolean hasGeneralStatistics;
   private final boolean hasRideStatistics;
   private final boolean hasAssistModeConfiguration;

   private ReportContentDefinition(
      Set<? extends DiagnosticDetailId<?>> systemContentIds,
      Set<? extends DiagnosticDetailId<?>> bduContentList,
      Set<? extends DiagnosticDetailId<?>> bhuContentList,
      Set<? extends DiagnosticDetailId<?>> bbpContentList,
      Set<? extends DiagnosticDetailId<?>> brcContentList,
      Set<? extends DiagnosticDetailId<?>> basContentList,
      Set<? extends DiagnosticDetailId<?>> bcmContentList,
      Set<? extends DiagnosticDetailId<?>> bleContentList,
      Set<? extends DiagnosticDetailId<?>> eShiftContentList,
      Set<? extends DiagnosticDetailId<?>> bes2DisplayContentList,
      Set<? extends DiagnosticDetailId<?>> bes2MotorContentList,
      Set<? extends DiagnosticDetailId<?>> bes2BatteryContentList,
      Set<? extends DiagnosticDetailId<?>> bes2AntilockContentList,
      boolean hasGeneralStatistics,
      boolean hasRideStatistics,
      boolean hasAssistModeConfiguration
   ) {
      this.systemContentIds = (Set)systemContentIds;
      this.bduContentList = (Set)bduContentList;
      this.bhuContentList = (Set)bhuContentList;
      this.bbpContentList = (Set)bbpContentList;
      this.brcContentList = (Set)brcContentList;
      this.basContentList = (Set)basContentList;
      this.bcmContentList = (Set)bcmContentList;
      this.bleContentList = (Set)bleContentList;
      this.eShiftContentList = (Set)eShiftContentList;
      this.bes2DisplayContentList = (Set)bes2DisplayContentList;
      this.bes2MotorContentList = (Set)bes2MotorContentList;
      this.bes2BatteryContentList = (Set)bes2BatteryContentList;
      this.bes2AntilockContentList = (Set)bes2AntilockContentList;
      this.hasGeneralStatistics = hasGeneralStatistics;
      this.hasRideStatistics = hasRideStatistics;
      this.hasAssistModeConfiguration = hasAssistModeConfiguration;
   }

   @NotNull
   public final Set<DiagnosticDetailId<?>> getSystemContentIds() {
      return this.systemContentIds;
   }

   public final boolean getHasGeneralStatistics() {
      return this.hasGeneralStatistics;
   }

   public final boolean getHasRideStatistics() {
      return this.hasRideStatistics;
   }

   public final boolean getHasAssistModeConfiguration() {
      return this.hasAssistModeConfiguration;
   }

   @NotNull
   public final Set<DiagnosticDetailId<?>> getComponentContentIds(@NotNull TYPE type) {
      Intrinsics.checkNotNullParameter(type, "type");

      return switch (ReportContentDefinition.WhenMappings.$EnumSwitchMapping$0[type.ordinal()]) {
         case 1 -> this.bduContentList;
         case 2 -> this.bhuContentList;
         case 3 -> this.bbpContentList;
         case 4 -> this.brcContentList;
         case 5 -> this.basContentList;
         case 6 -> this.bcmContentList;
         case 7 -> this.bleContentList;
         case 8 -> this.bes2DisplayContentList;
         case 9 -> this.bes2MotorContentList;
         case 10 -> this.bes2BatteryContentList;
         case 11 -> this.bes2AntilockContentList;
         case 12 -> this.eShiftContentList;
         default -> SetsKt.emptySet();
      };
   }

   public ReportContentDefinition(
      Set systemContentIds,
      Set bduContentList,
      Set bhuContentList,
      Set bbpContentList,
      Set brcContentList,
      Set basContentList,
      Set bcmContentList,
      Set bleContentList,
      Set eShiftContentList,
      Set bes2DisplayContentList,
      Set bes2MotorContentList,
      Set bes2BatteryContentList,
      Set bes2AntilockContentList,
      boolean hasGeneralStatistics,
      boolean hasRideStatistics,
      boolean hasAssistModeConfiguration,
      DefaultConstructorMarker $constructor_marker
   ) {
      this(
         systemContentIds,
         bduContentList,
         bhuContentList,
         bbpContentList,
         brcContentList,
         basContentList,
         bcmContentList,
         bleContentList,
         eShiftContentList,
         bes2DisplayContentList,
         bes2MotorContentList,
         bes2BatteryContentList,
         bes2AntilockContentList,
         hasGeneralStatistics,
         hasRideStatistics,
         hasAssistModeConfiguration
      );
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004J\u0010\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004J \u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\t0\b\"\u0004\b\u0000\u0010\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\t0\u000b\u00a8\u0006\f",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/domain/reports/ReportContentDefinition$Companion;",
            "",
            "()V",
            "getBasicHardwareIds",
            "",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "getExtendedHardwareIds",
            "hwId",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId$WrappedHardwareDetailId;",
            "T",
            "hardwareId",
            "Lcom/bosch/ebike/diagnostic/feature/common/detail/HardwareDetailId;",
            "eds-domain-reports"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final <T> WrappedHardwareDetailId<T> hwId(@NotNull HardwareDetailId<T> hardwareId) {
         Intrinsics.checkNotNullParameter(hardwareId, "hardwareId");
         return new WrappedHardwareDetailId<>(hardwareId);
      }

      @NotNull
      public final Set<DiagnosticDetailId<?>> getBasicHardwareIds() {
         WrappedHardwareDetailId[] basicHardwareIds = new WrappedHardwareDetailId[]{
            this.hwId(PartNumber.INSTANCE), this.hwId(SerialNumber.INSTANCE), this.hwId(SoftwareVersion.INSTANCE)
         };
         return SetsKt.setOf(basicHardwareIds);
      }

      @NotNull
      public final Set<DiagnosticDetailId<?>> getExtendedHardwareIds() {
         Set basicHardwareIds = this.getBasicHardwareIds();
         WrappedHardwareDetailId[] extendedHardwareIds = new WrappedHardwareDetailId[]{
            this.hwId(ProductCode.INSTANCE),
            this.hwId(HardwareVersion.INSTANCE),
            this.hwId(HardwareSoftwareVersion.INSTANCE),
            this.hwId(BootloaderSoftwareVersion.INSTANCE)
         };
         return SetsKt.plus(basicHardwareIds, SetsKt.setOf(extendedHardwareIds));
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/domain/reports/ReportContentDefinition$CustomerReportDefinition;",
            "Lcom/bosch/ebike/diagnostic/domain/reports/ReportContentDefinition;",
            "()V",
            "eds-domain-reports"
      }
   )
   public static final class CustomerReportDefinition extends ReportContentDefinition {
      @NotNull
      public static final ReportContentDefinition.CustomerReportDefinition INSTANCE = new ReportContentDefinition.CustomerReportDefinition();

      private CustomerReportDefinition() {
         this(CustomerReportDefinition.init$args());
      }

      private CustomerReportDefinition(Set[] args) {
         super(
            args[0],
            args[1],
            args[2],
            args[3],
            args[4],
            args[5],
            args[6],
            args[7],
            args[8],
            args[9],
            args[10],
            args[11],
            args[12],
            true,
            true,
            false,
            null
         );
      }

      // Anweisungen vor super(...) aus dem Konstruktor ausgelagert (Java erlaubt sie dort nicht);
      // liefert die 13 Set-Argumente in der Original-Auswertungsreihenfolge
      private static Set[] init$args() {
         DiagnosticDetailId[] detailIds = new DiagnosticDetailId[]{
            OemBikeId.INSTANCE,
            OemBikeModelId.INSTANCE,
            OemBrandName.INSTANCE,
            SystemId.INSTANCE,
            BatteryKeyLockNumber.INSTANCE,
            FrontWheelCircumference.INSTANCE,
            RearWheelCircumferenceOem.INSTANCE,
            RearWheelCircumferenceUser.INSTANCE,
            ApplicationGearshiftName.INSTANCE,
            WalkAssistanceMaxSpeed.INSTANCE,
            WalkAssistEnabledIbd.INSTANCE,
            ApplicationProductName.INSTANCE,
            ApplicationRegioSpeedName.INSTANCE,
            Language.INSTANCE,
            Units.INSTANCE,
            BikeLightAvailable.INSTANCE,
            Bes3BikeLightConfiguration.INSTANCE,
            BikeLightPower.INSTANCE,
            ConnectModuleReady.INSTANCE,
            RangeExtenderReady.INSTANCE,
            SystemLockFeatureEnabled.INSTANCE,
            SystemLocked.INSTANCE
         };
         Set systemContentIds = SetsKt.setOf(detailIds);
         Set bduContentList = ReportContentDefinition.Companion.getBasicHardwareIds();
         detailIds = new DiagnosticDetailId[]{
            BduLockFeatureEnabled.INSTANCE, BduLocked.INSTANCE, StartupAssistModeConfiguration.INSTANCE, BduMaximumMotorTorque.INSTANCE
         };
         bduContentList = SetsKt.plus(bduContentList, SetsKt.setOf(detailIds));
         Set bhuContentList = ReportContentDefinition.Companion.getBasicHardwareIds();
         Set bbpContentList = ReportContentDefinition.Companion.getBasicHardwareIds();
         detailIds = new DiagnosticDetailId[]{
            PresentCellVoltage.INSTANCE,
            DeliveredWhOverLifetime.INSTANCE,
            PresentCellTemperature.INSTANCE,
            MaximumPackTemperature.INSTANCE,
            MinimumPackTemperature.INSTANCE,
            NumberOfChargeCycles.INSTANCE,
            StateOfChargeBbp.INSTANCE
         };
         bbpContentList = SetsKt.plus(bbpContentList, SetsKt.setOf(detailIds));
         Set brcContentList = ReportContentDefinition.Companion.getBasicHardwareIds();
         Set basContentList = SetsKt.plus(ReportContentDefinition.Companion.getBasicHardwareIds(), AbsMode.INSTANCE);
         Set bcmContentList = ReportContentDefinition.Companion.getBasicHardwareIds();
         detailIds = new DiagnosticDetailId[]{
            ModemFirmwareVersion.INSTANCE,
            BcmShippingMode.INSTANCE,
            BcmTransportationModeConfiguration.INSTANCE,
            BcmAlarmFeatureEnabledConfiguration.INSTANCE,
            BcmAlarmFeatureSettingsMotionAlarm.INSTANCE,
            BcmAlarmFeatureSettingsSignificantMotionAlarm.INSTANCE
         };
         bcmContentList = SetsKt.plus(bcmContentList, SetsKt.setOf(detailIds));
         detailIds = new DiagnosticDetailId[]{
            ReportContentDefinition.Companion.hwId(PartNumber.INSTANCE),
            ReportContentDefinition.Companion.hwId(SerialNumber.INSTANCE),
            BleVendorId.INSTANCE,
            BleComponentId.INSTANCE,
            SoftwareVersionStr.INSTANCE,
            BleMacAddress.INSTANCE,
            BleBatteryCharge.INSTANCE
         };
         return new Set[]{
            systemContentIds,
            bduContentList,
            bhuContentList,
            bbpContentList,
            brcContentList,
            basContentList,
            bcmContentList,
            SetsKt.setOf(detailIds),
            SetsKt.plus(ReportContentDefinition.Companion.getBasicHardwareIds(), ManufacturerName.INSTANCE),
            ReportContentDefinition.Companion.getBasicHardwareIds(),
            SetsKt.emptySet(),
            SetsKt.emptySet(),
            SetsKt.emptySet()
         };
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/domain/reports/ReportContentDefinition$DealerReportDefinition;",
            "Lcom/bosch/ebike/diagnostic/domain/reports/ReportContentDefinition;",
            "()V",
            "eds-domain-reports"
      }
   )
   public static final class DealerReportDefinition extends ReportContentDefinition {
      @NotNull
      public static final ReportContentDefinition.DealerReportDefinition INSTANCE = new ReportContentDefinition.DealerReportDefinition();

      private DealerReportDefinition() {
         this(DealerReportDefinition.init$args());
      }

      private DealerReportDefinition(Set[] args) {
         super(
            args[0],
            args[1],
            args[2],
            args[3],
            args[4],
            args[5],
            args[6],
            args[7],
            args[8],
            args[9],
            args[10],
            args[11],
            args[12],
            true,
            true,
            true,
            null
         );
      }

      // Anweisungen vor super(...) aus dem Konstruktor ausgelagert (Java erlaubt sie dort nicht);
      // liefert die 13 Set-Argumente in der Original-Auswertungsreihenfolge
      private static Set[] init$args() {
         DiagnosticDetailId[] detailIds = new DiagnosticDetailId[]{
            OemBikeId.INSTANCE,
            OemBikeModelId.INSTANCE,
            OemBrandName.INSTANCE,
            SystemId.INSTANCE,
            OemManufacturingDate.INSTANCE,
            OemManufacturingLocation.INSTANCE,
            OemManufacturingLine.INSTANCE,
            BatteryKeyLockNumber.INSTANCE,
            TuningFlag.INSTANCE,
            FrontWheelCircumference.INSTANCE,
            RearWheelCircumferenceOem.INSTANCE,
            RearWheelCircumferenceUser.INSTANCE,
            MaximumGearRatio.INSTANCE,
            ApplicationGearshiftName.INSTANCE,
            ApplicationGearshiftId.INSTANCE,
            WalkAssistConfigurableIbd.INSTANCE,
            WalkAssistanceMaxSpeed.INSTANCE,
            WalkAssistEnabledIbd.INSTANCE,
            ApplicationProductName.INSTANCE,
            ApplicationProductId.INSTANCE,
            Bes3BikeCategory.INSTANCE,
            ApplicationRegioSpeedName.INSTANCE,
            ApplicationRegioSpeedId.INSTANCE,
            Language.INSTANCE,
            Time.INSTANCE,
            TimeZone.INSTANCE,
            TimeFormat.INSTANCE,
            Units.INSTANCE,
            HighPowerPortConfigurableByIbd.INSTANCE,
            LowPowerPortConfigurableByIbd.INSTANCE,
            MultiPurposePortConfigurableByIbd.INSTANCE,
            BikeLightAvailable.INSTANCE,
            Bes3BikeLightConfiguration.INSTANCE,
            BikeLightPower.INSTANCE,
            BikeLightConfigurableIbd.INSTANCE,
            ConnectModuleReady.INSTANCE,
            RangeExtenderReady.INSTANCE,
            SystemLockFeatureEnabled.INSTANCE,
            SystemLocked.INSTANCE
         };
         Set systemContentIds = SetsKt.setOf(detailIds);
         Set bduContentList = ReportContentDefinition.Companion.getExtendedHardwareIds();
         detailIds = new DiagnosticDetailId[]{
            HighPowerPortActive.INSTANCE,
            LowPowerPortActive.INSTANCE,
            MultiPurposePowerPort.INSTANCE,
            PrimarySpeedSource.INSTANCE,
            SecondarySpeedSource.INSTANCE,
            BduLockFeatureEnabled.INSTANCE,
            BduLocked.INSTANCE,
            BduSystemId.INSTANCE,
            BduMaximumMotorTorque.INSTANCE
         };
         bduContentList = SetsKt.plus(bduContentList, SetsKt.setOf(detailIds));
         Set bhuContentList = ReportContentDefinition.Companion.getExtendedHardwareIds();
         Set bbpContentList = ReportContentDefinition.Companion.getExtendedHardwareIds();
         detailIds = new DiagnosticDetailId[]{
            PresentCellVoltage.INSTANCE,
            DeliveredWhOverLifetime.INSTANCE,
            DurationInThermalProtection.INSTANCE,
            MaximumChargingCurrent.INSTANCE,
            PresentCellTemperature.INSTANCE,
            MaximumPackTemperature.INSTANCE,
            MinimumPackTemperature.INSTANCE,
            NumberOfChargeCycles.INSTANCE,
            StateOfChargeBbp.INSTANCE
         };
         bbpContentList = SetsKt.plus(bbpContentList, SetsKt.setOf(detailIds));
         Set brcContentList = ReportContentDefinition.Companion.getExtendedHardwareIds();
         detailIds = new DiagnosticDetailId[]{BrcSystemId.INSTANCE, BrcBatterySoc.INSTANCE};
         brcContentList = SetsKt.plus(brcContentList, SetsKt.setOf(detailIds));
         Set basContentList = ReportContentDefinition.Companion.getExtendedHardwareIds();
         detailIds = new DiagnosticDetailId[]{
            FrontWheelCircumference.INSTANCE,
            AbsBrakeDiskSizeFront.INSTANCE,
            AbsBrakeFoundationFront.INSTANCE,
            AbsCalibrationType.INSTANCE,
            AbsBrakeHoseLengthFromCaliper.INSTANCE,
            AbsBrakeHoseLengthFromMasterCylinder.INSTANCE,
            AbsMode.INSTANCE,
            AbsReleasedAfterAssembly.INSTANCE,
            FrontWheelSpeedSensorAssemblyTest.INSTANCE,
            RearWheelSpeedSensorAssemblyTest.INSTANCE
         };
         basContentList = SetsKt.plus(basContentList, SetsKt.setOf(detailIds));
         Set bcmContentList = ReportContentDefinition.Companion.getExtendedHardwareIds();
         detailIds = new DiagnosticDetailId[]{
            ModemFirmwareVersion.INSTANCE,
            BcmShippingMode.INSTANCE,
            BcmTransportationModeConfiguration.INSTANCE,
            BcmBatteryStatus.INSTANCE,
            BcmBatteryVoltage.INSTANCE,
            BcmLatestGnssTimestamp.INSTANCE,
            BcmAlarmFeatureEnabledConfiguration.INSTANCE,
            BcmAlarmFeatureSettingsMotionAlarm.INSTANCE,
            BcmAlarmFeatureSettingsSignificantMotionAlarm.INSTANCE
         };
         bcmContentList = SetsKt.plus(bcmContentList, SetsKt.setOf(detailIds));
         detailIds = new DiagnosticDetailId[]{
            ReportContentDefinition.Companion.hwId(PartNumber.INSTANCE),
            ReportContentDefinition.Companion.hwId(ProductCode.INSTANCE),
            ReportContentDefinition.Companion.hwId(SerialNumber.INSTANCE),
            BleVendorId.INSTANCE,
            BleComponentId.INSTANCE,
            HardwareVersionStr.INSTANCE,
            SoftwareVersionStr.INSTANCE,
            ReportContentDefinition.Companion.hwId(BootloaderSoftwareVersion.INSTANCE),
            BleMacAddress.INSTANCE,
            BleBatteryCharge.INSTANCE
         };
         Set bleContentList = SetsKt.setOf(detailIds);
         Set eShiftContentList = ReportContentDefinition.Companion.getBasicHardwareIds();
         detailIds = new DiagnosticDetailId[]{ReportContentDefinition.Companion.hwId(HardwareVersion.INSTANCE), ManufacturerName.INSTANCE};
         eShiftContentList = SetsKt.plus(eShiftContentList, SetsKt.setOf(detailIds));
         Set bes2DisplayContentList = ReportContentDefinition.Companion.getExtendedHardwareIds();
         detailIds = new DiagnosticDetailId[]{
            FrontendSoftwareVersion.INSTANCE,
            BackendSoftwareVersion.INSTANCE,
            MapSoftwareVersion.INSTANCE,
            PurionBatteryChargeState.INSTANCE,
            NyonBatteryChargeValue.INSTANCE
         };
         return new Set[]{
            systemContentIds,
            bduContentList,
            bhuContentList,
            bbpContentList,
            brcContentList,
            basContentList,
            bcmContentList,
            bleContentList,
            eShiftContentList,
            SetsKt.plus(bes2DisplayContentList, SetsKt.setOf(detailIds)),
            SetsKt.emptySet(),
            SetsKt.emptySet(),
            SetsKt.emptySet()
         };
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/domain/reports/ReportContentDefinition$ManufacturerReportDefinition;",
            "Lcom/bosch/ebike/diagnostic/domain/reports/ReportContentDefinition;",
            "()V",
            "eds-domain-reports"
      }
   )
   public static final class ManufacturerReportDefinition extends ReportContentDefinition {
      @NotNull
      public static final ReportContentDefinition.ManufacturerReportDefinition INSTANCE = new ReportContentDefinition.ManufacturerReportDefinition();

      private ManufacturerReportDefinition() {
         this(ManufacturerReportDefinition.init$args());
      }

      private ManufacturerReportDefinition(Set[] args) {
         super(
            args[0],
            args[1],
            args[2],
            args[3],
            args[4],
            args[5],
            args[6],
            args[7],
            args[8],
            args[9],
            args[10],
            args[11],
            args[12],
            true,
            true,
            true,
            null
         );
      }

      // Anweisungen vor super(...) aus dem Konstruktor ausgelagert (Java erlaubt sie dort nicht);
      // liefert die 13 Set-Argumente in der Original-Auswertungsreihenfolge
      private static Set[] init$args() {
         DiagnosticDetailId[] detailIds = new DiagnosticDetailId[]{
            OemBikeId.INSTANCE,
            OemBikeModelId.INSTANCE,
            OemBrandName.INSTANCE,
            SystemId.INSTANCE,
            OemManufacturingDate.INSTANCE,
            OemManufacturingLocation.INSTANCE,
            OemManufacturingLine.INSTANCE,
            BatteryKeyLockNumber.INSTANCE,
            TuningFlag.INSTANCE,
            FrontWheelCircumference.INSTANCE,
            RearWheelCircumferenceOem.INSTANCE,
            RearWheelCircumferenceUser.INSTANCE,
            MaximumGearRatio.INSTANCE,
            ApplicationGearshiftName.INSTANCE,
            ApplicationGearshiftId.INSTANCE,
            WalkAssistConfigurableIbd.INSTANCE,
            WalkAssistanceMaxSpeed.INSTANCE,
            WalkAssistEnabledIbd.INSTANCE,
            OemFreeTextField.INSTANCE,
            ApplicationProductName.INSTANCE,
            ApplicationProductId.INSTANCE,
            Bes3BikeCategory.INSTANCE,
            ApplicationRegioSpeedName.INSTANCE,
            ApplicationRegioSpeedId.INSTANCE,
            Language.INSTANCE,
            Time.INSTANCE,
            TimeZone.INSTANCE,
            TimeFormat.INSTANCE,
            Units.INSTANCE,
            HighPowerPortConfigurableByIbd.INSTANCE,
            LowPowerPortConfigurableByIbd.INSTANCE,
            MultiPurposePortConfigurableByIbd.INSTANCE,
            BikeLightAvailable.INSTANCE,
            Bes3BikeLightConfiguration.INSTANCE,
            BikeLightPower.INSTANCE,
            BikeLightConfigurableIbd.INSTANCE,
            ConnectModuleReady.INSTANCE,
            RangeExtenderReady.INSTANCE,
            SystemLockFeatureEnabled.INSTANCE,
            SystemLocked.INSTANCE
         };
         Set systemContentIds = SetsKt.setOf(detailIds);
         Set bduContentList = ReportContentDefinition.Companion.getExtendedHardwareIds();
         detailIds = new DiagnosticDetailId[]{
            ReportContentDefinition.Companion.hwId(ManufacturingDate.INSTANCE),
            HighPowerPortActive.INSTANCE,
            LowPowerPortActive.INSTANCE,
            MultiPurposePowerPort.INSTANCE,
            PrimarySpeedSource.INSTANCE,
            SecondarySpeedSource.INSTANCE,
            BduLockFeatureEnabled.INSTANCE,
            BduLocked.INSTANCE,
            BduSystemId.INSTANCE,
            BduComponentLockNonce.INSTANCE,
            BduMaximumMotorTorque.INSTANCE
         };
         bduContentList = SetsKt.plus(bduContentList, SetsKt.setOf(detailIds));
         Set bhuContentList = SetsKt.plus(
            ReportContentDefinition.Companion.getExtendedHardwareIds(), ReportContentDefinition.Companion.hwId(ManufacturingDate.INSTANCE)
         );
         Set bbpContentList = ReportContentDefinition.Companion.getExtendedHardwareIds();
         detailIds = new DiagnosticDetailId[]{
            ReportContentDefinition.Companion.hwId(ManufacturingDate.INSTANCE),
            PresentCellVoltage.INSTANCE,
            DeliveredWhOverLifetime.INSTANCE,
            DurationInThermalProtection.INSTANCE,
            MaximumChargingCurrent.INSTANCE,
            PresentCellTemperature.INSTANCE,
            MaximumPackTemperature.INSTANCE,
            MinimumPackTemperature.INSTANCE,
            NumberOfChargeCycles.INSTANCE,
            StateOfChargeBbp.INSTANCE
         };
         bbpContentList = SetsKt.plus(bbpContentList, SetsKt.setOf(detailIds));
         Set brcContentList = ReportContentDefinition.Companion.getExtendedHardwareIds();
         detailIds = new DiagnosticDetailId[]{
            ReportContentDefinition.Companion.hwId(ManufacturingDate.INSTANCE), BrcSystemId.INSTANCE, BrcSystemId.INSTANCE, BrcBatterySoc.INSTANCE
         };
         brcContentList = SetsKt.plus(brcContentList, SetsKt.setOf(detailIds));
         Set basContentList = ReportContentDefinition.Companion.getExtendedHardwareIds();
         detailIds = new DiagnosticDetailId[]{
            ReportContentDefinition.Companion.hwId(ManufacturingDate.INSTANCE),
            FrontWheelCircumference.INSTANCE,
            AbsBrakeDiskSizeFront.INSTANCE,
            AbsBrakeFoundationFront.INSTANCE,
            AbsCalibrationType.INSTANCE,
            AbsBrakeHoseLengthFromCaliper.INSTANCE,
            AbsBrakeHoseLengthFromMasterCylinder.INSTANCE,
            AbsMode.INSTANCE,
            AbsReleasedAfterAssembly.INSTANCE,
            FrontWheelSpeedSensorAssemblyTest.INSTANCE,
            RearWheelSpeedSensorAssemblyTest.INSTANCE
         };
         basContentList = SetsKt.plus(basContentList, SetsKt.setOf(detailIds));
         Set bcmContentList = ReportContentDefinition.Companion.getExtendedHardwareIds();
         detailIds = new DiagnosticDetailId[]{
            ReportContentDefinition.Companion.hwId(ManufacturingDate.INSTANCE),
            ModemFirmwareVersion.INSTANCE,
            BcmShippingMode.INSTANCE,
            BcmTransportationModeConfiguration.INSTANCE,
            BcmBatteryStatus.INSTANCE,
            BcmBatteryVoltage.INSTANCE,
            BcmLatestGnssTimestamp.INSTANCE,
            BcmAlarmFeatureEnabledConfiguration.INSTANCE,
            BcmAlarmFeatureSettingsMotionAlarm.INSTANCE,
            BcmAlarmFeatureSettingsSignificantMotionAlarm.INSTANCE
         };
         bcmContentList = SetsKt.plus(bcmContentList, SetsKt.setOf(detailIds));
         detailIds = new DiagnosticDetailId[]{
            ReportContentDefinition.Companion.hwId(PartNumber.INSTANCE),
            ReportContentDefinition.Companion.hwId(ProductCode.INSTANCE),
            ReportContentDefinition.Companion.hwId(SerialNumber.INSTANCE),
            BleVendorId.INSTANCE,
            BleComponentId.INSTANCE,
            ReportContentDefinition.Companion.hwId(ManufacturingDate.INSTANCE),
            HardwareVersionStr.INSTANCE,
            SoftwareVersionStr.INSTANCE,
            ReportContentDefinition.Companion.hwId(BootloaderSoftwareVersion.INSTANCE),
            BleMacAddress.INSTANCE,
            BleBatteryCharge.INSTANCE
         };
         Set bleContentList = SetsKt.setOf(detailIds);
         Set eShiftContentList = ReportContentDefinition.Companion.getBasicHardwareIds();
         detailIds = new DiagnosticDetailId[]{ReportContentDefinition.Companion.hwId(HardwareVersion.INSTANCE), ManufacturerName.INSTANCE};
         eShiftContentList = SetsKt.plus(eShiftContentList, SetsKt.setOf(detailIds));
         Set bes2DisplayContentList = ReportContentDefinition.Companion.getExtendedHardwareIds();
         detailIds = new DiagnosticDetailId[]{
            FrontendSoftwareVersion.INSTANCE,
            BackendSoftwareVersion.INSTANCE,
            MapSoftwareVersion.INSTANCE,
            PurionBatteryChargeState.INSTANCE,
            NyonBatteryChargeValue.INSTANCE,
            ManufacturingDateUnformatted.INSTANCE,
            ComponentType.INSTANCE
         };
         return new Set[]{
            systemContentIds,
            bduContentList,
            bhuContentList,
            bbpContentList,
            brcContentList,
            basContentList,
            bcmContentList,
            bleContentList,
            eShiftContentList,
            SetsKt.plus(bes2DisplayContentList, SetsKt.setOf(detailIds)),
            SetsKt.emptySet(),
            SetsKt.emptySet(),
            SetsKt.emptySet()
         };
      }
   }

   // $FF: synthetic class
   // REKONSTRUIERT aus Bytecode: Kotlin-WhenMappings
   public static final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] enumSwitchMapping = new int[com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE.values().length];
         enumSwitchMapping[com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE.DRIVE_UNIT.ordinal()] = 1;
         enumSwitchMapping[com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE.DISPLAY.ordinal()] = 2;
         enumSwitchMapping[com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE.BATTERY.ordinal()] = 3;
         enumSwitchMapping[com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE.REMOTE_CONTROL.ordinal()] = 4;
         enumSwitchMapping[com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE.ANTI_LOCK_BRAKE_SYSTEM.ordinal()] = 5;
         enumSwitchMapping[com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE.CONNECT_MODULE.ordinal()] = 6;
         enumSwitchMapping[com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE.BOSCH_BLE_DEVICE.ordinal()] = 7;
         enumSwitchMapping[com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE.BES2_DISPLAY.ordinal()] = 8;
         enumSwitchMapping[com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE.BES2_MOTOR.ordinal()] = 9;
         enumSwitchMapping[com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE.BES2_BATTERY.ordinal()] = 10;
         enumSwitchMapping[com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE.BES2_ANTI_LOCK_BRAKE_SYSTEM.ordinal()] = 11;
         enumSwitchMapping[com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE.THIRD_PARTY_DEVICE.ordinal()] = 12;
         $EnumSwitchMapping$0 = enumSwitchMapping;
      }
   }
}
