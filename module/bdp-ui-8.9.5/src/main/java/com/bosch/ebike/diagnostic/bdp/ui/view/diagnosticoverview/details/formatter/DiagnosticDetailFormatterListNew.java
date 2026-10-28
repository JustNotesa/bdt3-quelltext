package com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.details.formatter;

import com.bosch.ebike.bes3.messagebus.ComponentLockConfiguration;
import com.bosch.ebike.bes3.messagebus.OemSpeedSourceConfiguration;
import com.bosch.ebike.bes3.messagebus.Timestamp;
import com.bosch.ebike.bes3.messagebus.TransportationModeConfiguration;
import com.bosch.ebike.bes3.messagebus.MultiPurposePortConfigurationEnumType.MultiPurposePortConfigurationEnum;
import com.bosch.ebike.bes3.messagebus.SpeedSourceConfigurationEnumType.SpeedSourceConfigurationEnum;
import com.bosch.ebike.bes3.messagebus.StartAssistModePositionEnumType.StartAssistModePositionEnum;
import com.bosch.ebike.bes3.messagebus.TestResultEnumType.TestResultEnum;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.MaximumMotorTorque;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.connectmodule.AlarmFeatureSetting;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.connectmodule.InternalBatteryStatus;
import com.bosch.ebike.diagnostic.bdp.ui.data.details.provider.BdDetailInfoBuilderNew;
import com.bosch.ebike.diagnostic.bdp.ui.data.details.provider.BdDetailInfoListNew;
import com.bosch.ebike.diagnostic.bdp.ui.data.details.provider.BdDetailInfoNew;
import com.bosch.ebike.diagnostic.bdp.ui.view.common.details.formatter.HardwareDetailFormatterListNew;
import com.bosch.ebike.diagnostic.data.AbsWssTestStatus;
import com.bosch.ebike.diagnostic.data.BikeTimeFormat;
import com.bosch.ebike.diagnostic.data.BikeUnits;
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
import com.vdurmont.semver4j.Semver;
import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringBinding;
import javax.inject.Inject;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.UByte;
import kotlin.UShort;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J$\u0010\t\u001a\f\u0012\u0004\u0012\u0002H\u000b\u0012\u0002\b\u00030\n\"\u0004\b\u0000\u0010\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\u000b0\rJ5\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u0002H\u000b\u0012\u0004\u0012\u0002H\u000f0\n\"\u0004\b\u0000\u0010\u000b\"\u0004\b\u0001\u0010\u000f2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u0002H\u000b\u0012\u0004\u0012\u0002H\u000f0\nH\u0082\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\u0011",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/diagnosticoverview/details/formatter/DiagnosticDetailFormatterListNew;",
         "",
         "list",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/BdDetailInfoListNew;",
         "hardwareDetailFormatterList",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/common/details/formatter/HardwareDetailFormatterListNew;",
         "(Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/BdDetailInfoListNew;Lcom/bosch/ebike/diagnostic/bdp/ui/view/common/details/formatter/HardwareDetailFormatterListNew;)V",
         "getList",
         "()Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/BdDetailInfoListNew;",
         "getDetailInfo",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/BdDetailInfoNew;",
         "T",
         "detail",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetail;",
         "typeCheck",
         "S",
         "it",
         "bdp-ui"
   }
)
@ExperimentalUnsignedTypes
public final class DiagnosticDetailFormatterListNew {
   @NotNull
   private final BdDetailInfoListNew list;
   @NotNull
   private final HardwareDetailFormatterListNew hardwareDetailFormatterList;

   @Inject
   public DiagnosticDetailFormatterListNew(@NotNull BdDetailInfoListNew list, @NotNull HardwareDetailFormatterListNew hardwareDetailFormatterList) {
      super();
      Intrinsics.checkNotNullParameter(list, "list");
      Intrinsics.checkNotNullParameter(hardwareDetailFormatterList, "hardwareDetailFormatterList");
      this.list = list;
      this.hardwareDetailFormatterList = hardwareDetailFormatterList;
   }

   @NotNull
   public final BdDetailInfoListNew getList() {
      return this.list;
   }

   @NotNull
   public final <T> BdDetailInfoNew<T, ?> getDetailInfo(@NotNull DiagnosticDetail<T> detail) {
      Intrinsics.checkNotNullParameter(detail, "detail");
      DiagnosticDetailId d = detail.getDetail();
      BdDetailInfoNew var10000;
      if (d instanceof WrappedHardwareDetailId) {
         var10000 = this.hardwareDetailFormatterList.getDetailInfo(new HardwareDetail<>(((WrappedHardwareDetailId)d).getHardwareDetailId(), detail.getValue()));
      } else if (d instanceof BleMacAddress) {
         BdDetailInfoListNew var422 = this.list;
         Object it$iv = detail.getValue();
         BdDetailInfoNew it$ivx = var422.getBleMacAddress(it$iv instanceof byte[] ? (byte[])it$iv : null);
         int $i$f$typeCheck = 0;
         var10000 = it$ivx;
      } else if (d instanceof BleVendorId) {
         BdDetailInfoListNew var423 = this.list;
         Object var8 = detail.getValue();
         BdDetailInfoNew it$iv = var423.getBleVendorId(var8 instanceof Integer ? (Integer)var8 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof BleComponentId) {
         BdDetailInfoListNew var424 = this.list;
         Object var10 = detail.getValue();
         BdDetailInfoNew it$iv = var424.getBleComponentId(var10 instanceof Integer ? (Integer)var10 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof HardwareVersionStr) {
         BdDetailInfoListNew var425 = this.list;
         Object var12 = detail.getValue();
         BdDetailInfoNew it$iv = var425.getBleHwVersion(var12 instanceof String ? (String)var12 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof ModemFirmwareVersion) {
         BdDetailInfoListNew var426 = this.list;
         Object var14 = detail.getValue();
         BdDetailInfoNew it$iv = var426.getModemFirmwareVersion(var14 instanceof String ? (String)var14 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof SoftwareVersionStr) {
         BdDetailInfoListNew var427 = this.list;
         Object var16 = detail.getValue();
         BdDetailInfoNew it$iv = var427.getBleSwVersion(var16 instanceof String ? (String)var16 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof HighPowerPortActive) {
         BdDetailInfoListNew var428 = this.list;
         Object var18 = detail.getValue();
         BdDetailInfoNew it$iv = var428.getHighPowerPortActive(var18 instanceof Boolean ? (Boolean)var18 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof BduLockFeatureEnabled) {
         BdDetailInfoListNew var429 = this.list;
         Object var20 = detail.getValue();
         BdDetailInfoNew it$iv = var429.getBduLockFeatureEnabled(var20 instanceof Boolean ? (Boolean)var20 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof BduLocked) {
         BdDetailInfoListNew var430 = this.list;
         Object var22 = detail.getValue();
         BdDetailInfoNew it$iv = var430.getComponentLockedBdu(var22 instanceof Boolean ? (Boolean)var22 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof LowPowerPortActive) {
         BdDetailInfoListNew var431 = this.list;
         Object var24 = detail.getValue();
         BdDetailInfoNew it$iv = var431.getLowPowerPortActive(var24 instanceof Boolean ? (Boolean)var24 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof MultiPurposePowerPort) {
         BdDetailInfoListNew var432 = this.list;
         Object var26 = detail.getValue();
         BdDetailInfoNew it$iv = var432.getMultiPurposePowerPort(
            var26 instanceof MultiPurposePortConfigurationEnum ? (MultiPurposePortConfigurationEnum)var26 : null
         );
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof PrimarySpeedSource) {
         BdDetailInfoListNew var433 = this.list;
         Object var28 = detail.getValue();
         BdDetailInfoNew var29 = var433.getPrimarySpeedSource(var28 instanceof SpeedSourceConfigurationEnum ? (SpeedSourceConfigurationEnum)var28 : null);
         int $i$f$typeCheck = 0;
         var10000 = var29;
      } else if (d instanceof SecondarySpeedSource) {
         BdDetailInfoListNew var434 = this.list;
         Object var30 = detail.getValue();
         BdDetailInfoNew it$iv = var434.getSecondarySpeedSource(var30 instanceof OemSpeedSourceConfiguration ? (OemSpeedSourceConfiguration)var30 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof AbsBrakeDiskSizeFront) {
         BdDetailInfoListNew var435 = this.list;
         Object var32 = detail.getValue();
         BdDetailInfoNew it$iv = var435.getFrontBrakeDiscSize(var32 instanceof Integer ? (Integer)var32 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof AbsBrakeFoundationFront) {
         BdDetailInfoListNew var436 = this.list;
         Object var34 = detail.getValue();
         BdDetailInfoNew it$iv = var436.getFrontBrakeFoundation(var34 instanceof String ? (String)var34 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof AbsBrakeHoseLengthFromCaliper) {
         BdDetailInfoListNew var437 = this.list;
         Object var36 = detail.getValue();
         BdDetailInfoNew var37 = var437.getBrakeHoseLengthFromFrontAntiLockBrakeSystemToWheelCaliper(var36 instanceof Integer ? (Integer)var36 : null);
         int $i$f$typeCheck = 0;
         var10000 = var37;
      } else if (d instanceof AbsBrakeHoseLengthFromMasterCylinder) {
         BdDetailInfoListNew var438 = this.list;
         Object var38 = detail.getValue();
         BdDetailInfoNew var39 = var438.getBrakeHoseLengthFromMasterCylinderToFrontAntiLockBrakeSystem(var38 instanceof Integer ? (Integer)var38 : null);
         int $i$f$typeCheck = 0;
         var10000 = var39;
      } else if (d instanceof AbsCalibrationType) {
         BdDetailInfoListNew var439 = this.list;
         Object var40 = detail.getValue();
         BdDetailInfoNew it$iv = var439.getAbsCalibrationType(var40 instanceof String ? (String)var40 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof BduComponentLockNonce) {
         BdDetailInfoListNew var440 = this.list;
         Object var42 = detail.getValue();
         BdDetailInfoNew it$iv = var440.getComponentLockNonceBdu(var42 instanceof ComponentLockConfiguration ? (ComponentLockConfiguration)var42 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof BduMaximumMotorTorque) {
         BdDetailInfoListNew var441 = this.list;
         Object var44 = detail.getValue();
         BdDetailInfoNew it$iv = var441.getMaximumAvailableMotorTorque(var44 instanceof MaximumMotorTorque ? (MaximumMotorTorque)var44 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof BduSystemId) {
         BdDetailInfoListNew var442 = this.list;
         Object var46 = detail.getValue();
         BdDetailInfoNew it$iv = var442.getSystemIdBdu(var46 instanceof UUID ? (UUID)var46 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof BrcBatterySoc) {
         BdDetailInfoListNew var443 = this.list;
         Object var48 = detail.getValue();
         BdDetailInfoNew it$iv = var443.getInternalBatteryVoltageBrc(var48 instanceof Integer ? (Integer)var48 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof BrcSystemId) {
         BdDetailInfoListNew var444 = this.list;
         Object var50 = detail.getValue();
         BdDetailInfoNew it$iv = var444.getSystemIdBrc(var50 instanceof UUID ? (UUID)var50 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof BrcTime) {
         BdDetailInfoListNew var445 = this.list;
         Object var52 = detail.getValue();
         BdDetailInfoNew it$iv = var445.getTimeBrcOld(var52 instanceof Timestamp ? (Timestamp)var52 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof BcmShippingMode) {
         BdDetailInfoListNew var446 = this.list;
         Object var54 = detail.getValue();
         BdDetailInfoNew it$iv = var446.getShippingMode(var54 instanceof Boolean ? (Boolean)var54 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof BcmTransportationModeConfiguration) {
         BdDetailInfoListNew var447 = this.list;
         Object var56 = detail.getValue();
         BdDetailInfoNew var57 = var447.getTransportationModeConfiguration(
            var56 instanceof TransportationModeConfiguration ? (TransportationModeConfiguration)var56 : null
         );
         int $i$f$typeCheck = 0;
         var10000 = var57;
      } else if (d instanceof BcmBatteryStatus) {
         BdDetailInfoListNew var448 = this.list;
         Object var58 = detail.getValue();
         BdDetailInfoNew it$iv = var448.getBatteryStatusBcm(var58 instanceof InternalBatteryStatus ? (InternalBatteryStatus)var58 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof BcmBatteryVoltage) {
         BdDetailInfoListNew var449 = this.list;
         Object var60 = detail.getValue();
         BdDetailInfoNew it$iv = var449.getBatteryVoltageBcm(var60 instanceof Integer ? (Integer)var60 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof BcmLatestGnssTimestamp) {
         BdDetailInfoListNew var450 = this.list;
         Object var62 = detail.getValue();
         BdDetailInfoNew it$iv = var450.getLatestGnssTimestamp(var62 instanceof Long ? (Long)var62 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof BcmAlarmFeatureEnabledConfiguration) {
         BdDetailInfoListNew var451 = this.list;
         Object var64 = detail.getValue();
         BdDetailInfoNew var65 = var451.getAlarmFeatureEnabledConfiguration(var64 instanceof Boolean ? (Boolean)var64 : null);
         int $i$f$typeCheck = 0;
         var10000 = var65;
      } else if (d instanceof BcmAlarmFeatureSettingsMotionAlarm) {
         BdDetailInfoListNew var452 = this.list;
         Object var66 = detail.getValue();
         BdDetailInfoNew var67 = var452.getAlarmFeatureSettingsMotionAlarm(var66 instanceof AlarmFeatureSetting ? (AlarmFeatureSetting)var66 : null);
         int $i$f$typeCheck = 0;
         var10000 = var67;
      } else if (d instanceof BcmAlarmFeatureSettingsSignificantMotionAlarm) {
         BdDetailInfoListNew var453 = this.list;
         Object var68 = detail.getValue();
         BdDetailInfoNew var69 = var453.getAlarmFeatureSettingsSignificantMotionAlarm(var68 instanceof AlarmFeatureSetting ? (AlarmFeatureSetting)var68 : null);
         int $i$f$typeCheck = 0;
         var10000 = var69;
      } else if (d instanceof AbsMode) {
         BdDetailInfoListNew var454 = this.list;
         Object var70 = detail.getValue();
         BdDetailInfoNew it$iv = var454.getAbsMode(var70 instanceof String ? (String)var70 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof AbsReleasedAfterAssembly) {
         BdDetailInfoListNew var455 = this.list;
         Object var72 = detail.getValue();
         BdDetailInfoNew it$iv = var455.getAbsReleasedAfterAssembly(var72 instanceof Boolean ? (Boolean)var72 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof FrontWheelSpeedSensorAssemblyTest) {
         BdDetailInfoListNew var456 = this.list;
         Object var74 = detail.getValue();
         BdDetailInfoNew var75 = var456.getFrontWheelSpeedSensorAssemblyTest(var74 instanceof TestResultEnum ? (TestResultEnum)var74 : null);
         int $i$f$typeCheck = 0;
         var10000 = var75;
      } else if (d instanceof RearWheelSpeedSensorAssemblyTest) {
         BdDetailInfoListNew var457 = this.list;
         Object var76 = detail.getValue();
         BdDetailInfoNew var77 = var457.getRearWheelSpeedSensorAssemblyTest(var76 instanceof TestResultEnum ? (TestResultEnum)var76 : null);
         int $i$f$typeCheck = 0;
         var10000 = var77;
      } else if (d instanceof PresentCellVoltage) {
         BdDetailInfoListNew var458 = this.list;
         Object var78 = detail.getValue();
         BdDetailInfoNew it$iv = var458.getPresentCellVoltage(var78 instanceof Double ? (Double)var78 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof MinimumCellVoltage) {
         BdDetailInfoListNew var459 = this.list;
         Object var80 = detail.getValue();
         BdDetailInfoNew it$iv = var459.getMinimumCellVoltage(var80 instanceof Double ? (Double)var80 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof DeliveredWhOverLifetime) {
         BdDetailInfoListNew var460 = this.list;
         Object var82 = detail.getValue();
         BdDetailInfoNew it$iv = var460.getDeliveredWhOverLifetime(var82 instanceof Long ? (Long)var82 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof DurationInThermalProtection) {
         BdDetailInfoListNew var461 = this.list;
         Object var84 = detail.getValue();
         BdDetailInfoNew it$iv = var461.getDurationInThermalProtection(var84 instanceof Long ? (Long)var84 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof MaximumChargingCurrent) {
         BdDetailInfoListNew var462 = this.list;
         Object var86 = detail.getValue();
         BdDetailInfoNew it$iv = var462.getMaximumChargingCurrent(var86 instanceof Double ? (Double)var86 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof PresentCellTemperature) {
         BdDetailInfoListNew var463 = this.list;
         Object var88 = detail.getValue();
         BdDetailInfoNew it$iv = var463.getPresentCellTemperature(var88 instanceof Double ? (Double)var88 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof MaximumPackTemperature) {
         BdDetailInfoListNew var464 = this.list;
         Object var90 = detail.getValue();
         BdDetailInfoNew it$iv = var464.getMaximumPackTemperature(var90 instanceof Double ? (Double)var90 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof MinimumPackTemperature) {
         BdDetailInfoListNew var465 = this.list;
         Object var92 = detail.getValue();
         BdDetailInfoNew it$iv = var465.getMinimumPackTemperature(var92 instanceof Double ? (Double)var92 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof NumberOfChargeCycles) {
         BdDetailInfoListNew var466 = this.list;
         Object var94 = detail.getValue();
         BdDetailInfoNew it$iv = var466.getNumberOfChargeCycles(var94 instanceof Double ? (Double)var94 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof StateOfChargeBbp) {
         BdDetailInfoListNew var467 = this.list;
         Object var96 = detail.getValue();
         BdDetailInfoNew it$iv = var467.getStateOfChargeBbp(var96 instanceof Short ? (Short)var96 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof BleBatteryCharge) {
         BdDetailInfoListNew var468 = this.list;
         Object var98 = detail.getValue();
         BdDetailInfoNew it$iv = var468.getBleBatteryCharge(var98 instanceof Integer ? (Integer)var98 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof AutoGearEnabled) {
         BdDetailInfoListNew var469 = this.list;
         Object var100 = detail.getValue();
         BdDetailInfoNew it$iv = var469.getAutoGearEnabled(var100 instanceof Boolean ? (Boolean)var100 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof AutoDownShift) {
         BdDetailInfoListNew var470 = this.list;
         Object var102 = detail.getValue();
         BdDetailInfoNew it$iv = var470.getAutoDownShift(var102 instanceof Boolean ? (Boolean)var102 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof DefaultGear) {
         BdDetailInfoListNew var471 = this.list;
         Object var104 = detail.getValue();
         BdDetailInfoNew it$iv = var471.getDefaultGear(var104 instanceof Integer ? (Integer)var104 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof GearboxHwVersion) {
         BdDetailInfoListNew var472 = this.list;
         Object var106 = detail.getValue();
         BdDetailInfoNew it$iv = var472.getGearboxHwVersion(var106 instanceof Semver ? (Semver)var106 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof GearboxProductId) {
         BdDetailInfoListNew var473 = this.list;
         Object var108 = detail.getValue();
         BdDetailInfoNew it$iv = var473.getGearboxProductId(var108 instanceof Integer ? (Integer)var108 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof GearboxSerialNumber) {
         BdDetailInfoListNew var474 = this.list;
         Object var110 = detail.getValue();
         BdDetailInfoNew it$iv = var474.getGearboxSerialNumber(var110 instanceof String ? (String)var110 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof GearboxSwVersion) {
         BdDetailInfoListNew var475 = this.list;
         Object var112 = detail.getValue();
         BdDetailInfoNew it$iv = var475.getGearboxSoftwareVersion(var112 instanceof Semver ? (Semver)var112 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof GearboxVendorId) {
         BdDetailInfoListNew var476 = this.list;
         Object var114 = detail.getValue();
         BdDetailInfoNew it$iv = var476.getGearboxVendorId(var114 instanceof Bes2VendorId ? (Bes2VendorId)var114 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof GearboxType) {
         BdDetailInfoListNew var477 = this.list;
         Object var116 = detail.getValue();
         BdDetailInfoNew it$iv = var477.getGearboxType(var116 instanceof Bes2GearboxType ? (Bes2GearboxType)var116 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof NumberOfGears) {
         BdDetailInfoListNew var478 = this.list;
         Object var118 = detail.getValue();
         BdDetailInfoNew it$iv = var478.getNumberOfGears(var118 instanceof Integer ? (Integer)var118 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof EbikeDisablerFunction) {
         BdDetailInfoListNew var479 = this.list;
         Object var120 = detail.getValue();
         BdDetailInfoNew it$iv = var479.getDisablerFunction(var120 instanceof Boolean ? (Boolean)var120 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof StatusDisablerFunction) {
         BdDetailInfoListNew var480 = this.list;
         Object var122 = detail.getValue();
         BdDetailInfoNew it$iv = var480.getDisablerFunctionStatus(var122 instanceof Boolean ? (Boolean)var122 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof EbikeRecoveryIdentifier) {
         BdDetailInfoListNew var481 = this.list;
         Object var124 = detail.getValue();
         BdDetailInfoNew it$iv = var481.getDisablerRecoveryIdentifier(var124 instanceof String ? (String)var124 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof BatteryCode) {
         BdDetailInfoListNew var482 = this.list;
         Object var126 = detail.getValue();
         BdDetailInfoNew it$iv = var482.getBatteryCode(var126 instanceof byte[] ? (byte[])var126 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof ComponentType) {
         BdDetailInfoListNew var483 = this.list;
         Object var128 = detail.getValue();
         BdDetailInfoNew it$iv = var483.getComponentType(var128 instanceof Bes2ComponentType ? (Bes2ComponentType)var128 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof ManufacturingDateUnformatted) {
         BdDetailInfoListNew var484 = this.list;
         Object var130 = detail.getValue();
         BdDetailInfoNew it$iv = var484.getManufacturingDateUnformatted(var130 instanceof LocalDate ? (LocalDate)var130 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof DeliveredAhOverLifetime) {
         BdDetailInfoListNew var485 = this.list;
         Object var132 = detail.getValue();
         BdDetailInfoNew it$iv = var485.getDeliveredAhOverLifetime(var132 instanceof Double ? (Double)var132 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof ApplicationGearshiftName) {
         BdDetailInfoListNew var486 = this.list;
         Object var134 = detail.getValue();
         BdDetailInfoNew it$iv = var486.getApplicationGearshiftCurrentName(var134 instanceof String ? (String)var134 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof ApplicationGearshiftId) {
         BdDetailInfoListNew var487 = this.list;
         Object var136 = detail.getValue();
         BdDetailInfoNew it$iv = var487.getApplicationGearshiftCurrentId(var136 instanceof String ? (String)var136 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof BatteryKeyLockNumber) {
         BdDetailInfoListNew var488 = this.list;
         Object var138 = detail.getValue();
         BdDetailInfoNew it$iv = var488.getBatteryKeyLockNumber(var138 instanceof String ? (String)var138 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof FrontWheelCircumference) {
         BdDetailInfoListNew var489 = this.list;
         Object var140 = detail.getValue();
         BdDetailInfoNew it$iv = var489.getFrontWheelCircumference(var140 instanceof Double ? (Double)var140 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof WalkAssistanceMaxSpeed) {
         BdDetailInfoListNew var490 = this.list;
         Object var142 = detail.getValue();
         BdDetailInfoNew it$iv = var490.getWalkAssistConfigurationMaximumSpeed(var142 instanceof Double ? (Double)var142 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof MaxAssistanceSpeed) {
         BdDetailInfoListNew var491 = this.list;
         Object var144 = detail.getValue();
         BdDetailInfoNew it$iv = var491.getMaxAssistantSpeed(var144 instanceof Double ? (Double)var144 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof MaximumGearRatio) {
         BdDetailInfoListNew var492 = this.list;
         Object var146 = detail.getValue();
         BdDetailInfoNew it$iv = var492.getMaximumGearRatio(var146 instanceof Double ? (Double)var146 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof OemBikeId) {
         BdDetailInfoListNew var493 = this.list;
         Object var148 = detail.getValue();
         BdDetailInfoNew it$iv = var493.getOemBikeId(var148 instanceof String ? (String)var148 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof OemBikeModelId) {
         BdDetailInfoListNew var494 = this.list;
         Object var150 = detail.getValue();
         BdDetailInfoNew it$iv = var494.getOemBikeModelId(var150 instanceof String ? (String)var150 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof OemBrandName) {
         BdDetailInfoListNew var495 = this.list;
         Object var152 = detail.getValue();
         BdDetailInfoNew it$iv = var495.getOemBrandName(var152 instanceof String ? (String)var152 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof OemManufacturingDate) {
         BdDetailInfoListNew var496 = this.list;
         Object var154 = detail.getValue();
         BdDetailInfoNew it$iv = var496.getOemManufacturingDate(var154 instanceof LocalDate ? (LocalDate)var154 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof OemManufacturingLine) {
         BdDetailInfoListNew var497 = this.list;
         Object var156 = detail.getValue();
         BdDetailInfoNew it$iv = var497.getOemManufacturingLine(var156 instanceof String ? (String)var156 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof OemManufacturingLocation) {
         BdDetailInfoListNew var498 = this.list;
         Object var158 = detail.getValue();
         BdDetailInfoNew it$iv = var498.getOemManufacturingLocation(var158 instanceof String ? (String)var158 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof RearWheelCircumferenceOem) {
         BdDetailInfoListNew var499 = this.list;
         Object var160 = detail.getValue();
         BdDetailInfoNew it$iv = var499.getRearWheelCircumferenceOem(var160 instanceof Double ? (Double)var160 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof RearWheelCircumferenceUser) {
         BdDetailInfoListNew var500 = this.list;
         Object var162 = detail.getValue();
         BdDetailInfoNew it$iv = var500.getRearWheelCircumferenceUser(var162 instanceof Double ? (Double)var162 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof SystemId) {
         BdDetailInfoListNew var501 = this.list;
         Object var164 = detail.getValue();
         BdDetailInfoNew it$iv = var501.getSystemIdBdu(var164 instanceof UUID ? (UUID)var164 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof TuningFlag) {
         BdDetailInfoListNew var502 = this.list;
         Object var166 = detail.getValue();
         BdDetailInfoNew it$iv = var502.getSpeedManipulation(var166 instanceof Boolean ? (Boolean)var166 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof WalkAssistConfigurableIbd) {
         BdDetailInfoListNew var503 = this.list;
         Object var168 = detail.getValue();
         BdDetailInfoNew it$iv = var503.getWalkAssistConfigurableIbd(var168 instanceof Boolean ? (Boolean)var168 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof WalkAssistEnabledIbd) {
         BdDetailInfoListNew var504 = this.list;
         Object var170 = detail.getValue();
         BdDetailInfoNew it$iv = var504.getWalkAssistEnabled(var170 instanceof Boolean ? (Boolean)var170 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof ApplicationProductId) {
         BdDetailInfoListNew var505 = this.list;
         Object var172 = detail.getValue();
         BdDetailInfoNew it$iv = var505.getApplicationProductCurrentId(var172 instanceof String ? (String)var172 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof ApplicationProductName) {
         BdDetailInfoListNew var506 = this.list;
         Object var174 = detail.getValue();
         BdDetailInfoNew it$iv = var506.getApplicationProductCurrentName(var174 instanceof String ? (String)var174 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof ApplicationRegioSpeedId) {
         BdDetailInfoListNew var507 = this.list;
         Object var176 = detail.getValue();
         BdDetailInfoNew it$iv = var507.getApplicationRegioSpeedCurrentId(var176 instanceof String ? (String)var176 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof ApplicationRegioSpeedName) {
         BdDetailInfoListNew var508 = this.list;
         Object var178 = detail.getValue();
         BdDetailInfoNew it$iv = var508.getApplicationRegioSpeedCurrentName(var178 instanceof String ? (String)var178 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof Bes3BikeCategory) {
         BdDetailInfoListNew var509 = this.list;
         Object var180 = detail.getValue();
         BdDetailInfoNew var181 = var509.getBikeCategory(
            var180 instanceof com.bosch.ebike.diagnostic.service.bes3.data.Bes3BikeCategory
               ? (com.bosch.ebike.diagnostic.service.bes3.data.Bes3BikeCategory)var180
               : null
         );
         int $i$f$typeCheck = 0;
         var10000 = var181;
      } else if (d instanceof BikeLightAvailable) {
         BdDetailInfoListNew var510 = this.list;
         Object var182 = detail.getValue();
         BdDetailInfoNew it$iv = var510.getBikeLightAvailable(var182 instanceof Boolean ? (Boolean)var182 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof BikeLightConfigurableIbd) {
         BdDetailInfoListNew var511 = this.list;
         Object var184 = detail.getValue();
         BdDetailInfoNew it$iv = var511.getBikeLightConfigurableIbd(var184 instanceof Boolean ? (Boolean)var184 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof Bes3BikeLightConfiguration) {
         BdDetailInfoListNew var512 = this.list;
         Object var186 = detail.getValue();
         BdDetailInfoNew it$iv = var512.getBikeLightConfiguration(
            var186 instanceof com.bosch.ebike.diagnostic.service.bes3.data.Bes3BikeLightConfiguration
               ? (com.bosch.ebike.diagnostic.service.bes3.data.Bes3BikeLightConfiguration)var186
               : null
         );
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof BikeLightPower) {
         BdDetailInfoListNew var513 = this.list;
         Object var188 = detail.getValue();
         BdDetailInfoNew it$iv = var513.getBikeLightPower(var188 instanceof Double ? (Double)var188 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof HighPowerPortConfigurableByIbd) {
         BdDetailInfoListNew var514 = this.list;
         Object var190 = detail.getValue();
         BdDetailInfoNew var191 = var514.getHighPowerPortConfigurableByIbd(var190 instanceof Bes3OemPortConfiguration ? (Bes3OemPortConfiguration)var190 : null);
         int $i$f$typeCheck = 0;
         var10000 = var191;
      } else if (d instanceof Language) {
         BdDetailInfoListNew var515 = this.list;
         Object var192 = detail.getValue();
         BdDetailInfoNew it$iv = var515.getLanguage(var192 instanceof String ? (String)var192 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof LowPowerPortConfigurableByIbd) {
         BdDetailInfoListNew var516 = this.list;
         Object var194 = detail.getValue();
         BdDetailInfoNew var195 = var516.getLowPowerPortConfigurableByIbd(var194 instanceof Bes3OemPortConfiguration ? (Bes3OemPortConfiguration)var194 : null);
         int $i$f$typeCheck = 0;
         var10000 = var195;
      } else if (d instanceof MultiPurposePortConfigurableByIbd) {
         BdDetailInfoListNew var517 = this.list;
         Object var196 = detail.getValue();
         BdDetailInfoNew var197 = var517.getMultiPurposePortConfigurableByIbd(
            var196 instanceof Bes3MultiPurposePortConfiguration ? (Bes3MultiPurposePortConfiguration)var196 : null
         );
         int $i$f$typeCheck = 0;
         var10000 = var197;
      } else if (d instanceof OemFreeTextField) {
         BdDetailInfoListNew var518 = this.list;
         Object var198 = detail.getValue();
         BdDetailInfoNew it$iv = var518.getOemFreeTextField(var198 instanceof String ? (String)var198 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof Time) {
         BdDetailInfoListNew var519 = this.list;
         Object var200 = detail.getValue();
         BdDetailInfoNew it$iv = var519.getTimeBrc(var200 instanceof Instant ? (Instant)var200 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof TimeFormat) {
         BdDetailInfoListNew var520 = this.list;
         Object var202 = detail.getValue();
         BdDetailInfoNew it$iv = var520.getTimeFormat(var202 instanceof BikeTimeFormat ? (BikeTimeFormat)var202 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof TimeZone) {
         BdDetailInfoListNew var521 = this.list;
         Object var204 = detail.getValue();
         BdDetailInfoNew it$iv = var521.getTimeZone(var204 instanceof String ? (String)var204 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof Units) {
         BdDetailInfoListNew var522 = this.list;
         Object var206 = detail.getValue();
         BdDetailInfoNew it$iv = var522.getUnits(var206 instanceof BikeUnits ? (BikeUnits)var206 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof ConnectModuleReady) {
         BdDetailInfoListNew var523 = this.list;
         Object var208 = detail.getValue();
         BdDetailInfoNew it$iv = var523.getConnectModuleReady(var208 instanceof Boolean ? (Boolean)var208 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof SystemLockFeatureEnabled) {
         BdDetailInfoListNew var524 = this.list;
         Object var210 = detail.getValue();
         BdDetailInfoNew it$iv = var524.getSystemLockFeatureEnabled(var210 instanceof Boolean ? (Boolean)var210 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof SystemLocked) {
         BdDetailInfoListNew var525 = this.list;
         Object var212 = detail.getValue();
         BdDetailInfoNew it$iv = var525.getSystemLocked(var212 instanceof Boolean ? (Boolean)var212 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof RangeExtenderReady) {
         BdDetailInfoListNew var526 = this.list;
         Object var214 = detail.getValue();
         BdDetailInfoNew it$iv = var526.getRangeExtenderReady(var214 instanceof Boolean ? (Boolean)var214 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof PurionBatteryChargeState) {
         BdDetailInfoListNew var527 = this.list;
         Object var216 = detail.getValue();
         BdDetailInfoNew var217 = var527.getPurionBatteryChargeState(
            var216 instanceof Bes2BuiPurionBatteryChargeState ? (Bes2BuiPurionBatteryChargeState)var216 : null
         );
         int $i$f$typeCheck = 0;
         var10000 = var217;
      } else if (d instanceof AbsVariantChecksum) {
         BdDetailInfoListNew var528 = this.list;
         Object var218 = detail.getValue();
         BdDetailInfoNew it$iv = var528.getAbsVariantChecksum$3swpYEE(var218 instanceof UByte ? (UByte)var218 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof AbsVariantId) {
         BdDetailInfoListNew var529 = this.list;
         Object var220 = detail.getValue();
         BdDetailInfoNew it$iv = var529.getAbsVariantId$3swpYEE(var220 instanceof UByte ? (UByte)var220 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof ApplicationId) {
         BdDetailInfoListNew var530 = this.list;
         Object var222 = detail.getValue();
         BdDetailInfoNew it$iv = var530.getApplicationId(var222 instanceof String ? (String)var222 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof Bes2BikeCategory) {
         BdDetailInfoListNew var531 = this.list;
         Object var224 = detail.getValue();
         BdDetailInfoNew it$iv = var531.getBes2BikeCategory(
            var224 instanceof com.bosch.ebike.diagnostic.service.bes2.data.Bes2BikeCategory
               ? (com.bosch.ebike.diagnostic.service.bes2.data.Bes2BikeCategory)var224
               : null
         );
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof BikeLightOutput) {
         BdDetailInfoListNew var532 = this.list;
         Object var226 = detail.getValue();
         BdDetailInfoNew it$iv = var532.getBikeLightOutput(var226 instanceof Bes2BduLightOutput ? (Bes2BduLightOutput)var226 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof Bes2BikeLightConfiguration) {
         BdDetailInfoListNew var533 = this.list;
         Object var228 = detail.getValue();
         BdDetailInfoNew var229 = var533.getBes2BikeLightConfiguration(
            var228 instanceof com.bosch.ebike.diagnostic.service.bes2.data.Bes2BikeLightConfiguration
               ? (com.bosch.ebike.diagnostic.service.bes2.data.Bes2BikeLightConfiguration)var228
               : null
         );
         int $i$f$typeCheck = 0;
         var10000 = var229;
      } else if (d instanceof DriveOffEnabled) {
         BdDetailInfoListNew var534 = this.list;
         Object var230 = detail.getValue();
         BdDetailInfoNew it$iv = var534.getDriveOffEnabled(var230 instanceof Boolean ? (Boolean)var230 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof MinimumGearRatio) {
         BdDetailInfoListNew var535 = this.list;
         Object var232 = detail.getValue();
         BdDetailInfoNew it$iv = var535.getMinimumGearRatio(var232 instanceof Double ? (Double)var232 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof ModelYear) {
         BdDetailInfoListNew var536 = this.list;
         Object var234 = detail.getValue();
         BdDetailInfoNew it$iv = var536.getModelYear(var234 instanceof Bes2ModelYear ? (Bes2ModelYear)var234 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof RearWheelCircumferenceChecksum) {
         BdDetailInfoListNew var537 = this.list;
         Object var236 = detail.getValue();
         BdDetailInfoNew it$iv = var537.getRearWheelCircumferenceChecksum$ffyZV3s(var236 instanceof UShort ? (UShort)var236 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof Bes2Language) {
         BdDetailInfoListNew var538 = this.list;
         Object var238 = detail.getValue();
         BdDetailInfoNew it$iv = var538.getBes2language(var238 instanceof Bes2BuiLanguage ? (Bes2BuiLanguage)var238 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof NyonBatteryChargeValue) {
         BdDetailInfoListNew var539 = this.list;
         Object var240 = detail.getValue();
         BdDetailInfoNew it$iv = var539.getNyonBatteryChargeValue(var240 instanceof Integer ? (Integer)var240 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof BackendSoftwareVersion) {
         BdDetailInfoListNew var540 = this.list;
         Object var242 = detail.getValue();
         BdDetailInfoNew it$iv = var540.getBackendSoftwareVersion(var242 instanceof Semver ? (Semver)var242 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof FrontendSoftwareVersion) {
         BdDetailInfoListNew var541 = this.list;
         Object var244 = detail.getValue();
         BdDetailInfoNew it$iv = var541.getFrontendSoftwareVersion(var244 instanceof Semver ? (Semver)var244 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof MapSoftwareVersion) {
         BdDetailInfoListNew var542 = this.list;
         Object var246 = detail.getValue();
         BdDetailInfoNew it$iv = var542.getMapSoftwareVersion(var246 instanceof Semver ? (Semver)var246 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof TripTime) {
         BdDetailInfoListNew var543 = this.list;
         Object var248 = detail.getValue();
         BdDetailInfoNew it$iv = var543.getTripTime$BwNAW2A(var248 instanceof Duration ? (Duration)var248 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof TripDistance) {
         BdDetailInfoListNew var544 = this.list;
         Object var250 = detail.getValue();
         BdDetailInfoNew it$iv = var544.getTripDistance(var250 instanceof Double ? (Double)var250 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof MaxSpeed) {
         BdDetailInfoListNew var545 = this.list;
         Object var252 = detail.getValue();
         BdDetailInfoNew it$iv = var545.getMaxSpeed(var252 instanceof Double ? (Double)var252 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof AbsPartNumberKit) {
         BdDetailInfoListNew var546 = this.list;
         Object var254 = detail.getValue();
         BdDetailInfoNew it$iv = var546.getAbsPartNumberKit(var254 instanceof String ? (String)var254 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof AbsPartNumberHydraulicUnit) {
         BdDetailInfoListNew var547 = this.list;
         Object var256 = detail.getValue();
         BdDetailInfoNew it$iv = var547.getAbsPartNumberHydraulicUnit(var256 instanceof String ? (String)var256 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof AbsManufactureDate) {
         BdDetailInfoListNew var548 = this.list;
         Object var258 = detail.getValue();
         BdDetailInfoNew it$iv = var548.getAbsManufactureDate(var258 instanceof LocalDate ? (LocalDate)var258 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof AbsSerialNumber) {
         BdDetailInfoListNew var549 = this.list;
         Object var260 = detail.getValue();
         BdDetailInfoNew it$iv = var549.getAbsSerialNumber(var260 instanceof String ? (String)var260 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof AbsSoftwareVersion) {
         BdDetailInfoListNew var550 = this.list;
         Object var262 = detail.getValue();
         BdDetailInfoNew it$iv = var550.getAbsSoftwareVersion(var262 instanceof Semver ? (Semver)var262 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof AbsHardwareVersion) {
         BdDetailInfoListNew var551 = this.list;
         Object var264 = detail.getValue();
         BdDetailInfoNew it$iv = var551.getAbsHardwareVersion(var264 instanceof Semver ? (Semver)var264 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof NumberOfAbsControls) {
         BdDetailInfoListNew var552 = this.list;
         Object var266 = detail.getValue();
         BdDetailInfoNew it$iv = var552.getAbsNumberOfControls(var266 instanceof Integer ? (Integer)var266 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof NumberOfFrontWheelSlipEvents) {
         BdDetailInfoListNew var553 = this.list;
         Object var268 = detail.getValue();
         BdDetailInfoNew it$iv = var553.getAbsNumberOfFrontWheelSlipEvents(var268 instanceof Integer ? (Integer)var268 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof NumberOfRearWheelLiftEvents) {
         BdDetailInfoListNew var554 = this.list;
         Object var270 = detail.getValue();
         BdDetailInfoNew it$iv = var554.getAbsNumberOfRearWheelLiftEvents(var270 instanceof Integer ? (Integer)var270 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof AbsSynchronizationStatus) {
         BdDetailInfoListNew var555 = this.list;
         Object var272 = detail.getValue();
         BdDetailInfoNew var273 = var555.getBes2AbsSynchronizationStatus(
            var272 instanceof Bes2AbsSynchronizationStatus ? (Bes2AbsSynchronizationStatus)var272 : null
         );
         int $i$f$typeCheck = 0;
         var10000 = var273;
      } else if (d instanceof AbsNumberOfSoftwareUpdates) {
         BdDetailInfoListNew var556 = this.list;
         Object var274 = detail.getValue();
         BdDetailInfoNew it$iv = var556.getAbsNumberOfSoftwareUpdates(var274 instanceof Integer ? (Integer)var274 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof WssTestStatusFront) {
         BdDetailInfoListNew var557 = this.list;
         Object var276 = detail.getValue();
         BdDetailInfoNew it$iv = var557.getAbsWssTestStatusFront(var276 instanceof AbsWssTestStatus ? (AbsWssTestStatus)var276 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof WssTestStatusBack) {
         BdDetailInfoListNew var558 = this.list;
         Object var278 = detail.getValue();
         BdDetailInfoNew it$iv = var558.getAbsWssTestStatusBack(var278 instanceof AbsWssTestStatus ? (AbsWssTestStatus)var278 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof StartupAssistModeConfiguration) {
         BdDetailInfoListNew var559 = this.list;
         Object var280 = detail.getValue();
         BdDetailInfoNew it$iv = var559.getStartAssistModeConfiguration(
            var280 instanceof StartAssistModePositionEnum ? (StartAssistModePositionEnum)var280 : null
         );
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else if (d instanceof ManufacturerName) {
         BdDetailInfoListNew var560 = this.list;
         Object var282 = detail.getValue();
         BdDetailInfoNew it$iv = var560.getManufacturerName(var282 instanceof String ? (String)var282 : null);
         int $i$f$typeCheck = 0;
         var10000 = it$iv;
      } else {
         BdDetailInfoBuilderNew.Companion var561 = BdDetailInfoBuilderNew.Companion;
         StringBinding this_$iv = Bindings.createStringBinding(DiagnosticDetailFormatterListNew::getDetailInfo$lambda$0);
         Intrinsics.checkNotNullExpressionValue(this_$iv, "createStringBinding({ \"\" })");
         var10000 = var561.create(d, this_$iv, null).build();
      }

      BdDetailInfoNew result = var10000;
      Intrinsics.checkNotNull(
         result,
         "null cannot be cast to non-null type com.bosch.ebike.diagnostic.bdp.ui.data.details.provider.BdDetailInfoNew<T of com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.details.formatter.DiagnosticDetailFormatterListNew.getDetailInfo, *>"
      );
      return result;
   }

   private final <T, S> BdDetailInfoNew<T, S> typeCheck(BdDetailInfoNew<T, S> it) {
      int $i$f$typeCheck = 0;
      return it;
   }

   private static final String getDetailInfo$lambda$0() {
      return "";
   }
}
