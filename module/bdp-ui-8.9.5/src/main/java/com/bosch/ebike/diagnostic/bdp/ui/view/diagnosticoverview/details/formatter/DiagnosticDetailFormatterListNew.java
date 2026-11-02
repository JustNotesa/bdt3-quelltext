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
      BdDetailInfoNew resultRaw;
      if (d instanceof WrappedHardwareDetailId) {
         resultRaw = this.hardwareDetailFormatterList.getDetailInfo(new HardwareDetail<>(((WrappedHardwareDetailId)d).getHardwareDetailId(), detail.getValue()));
      } else if (d instanceof BleMacAddress) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object it$iv = detail.getValue();
         BdDetailInfoNew it$ivx = detailInfoList.getBleMacAddress(it$iv instanceof byte[] ? (byte[])it$iv : null);
         resultRaw = it$ivx;
      } else if (d instanceof BleVendorId) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getBleVendorId(detailValue instanceof Integer ? (Integer)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof BleComponentId) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getBleComponentId(detailValue instanceof Integer ? (Integer)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof HardwareVersionStr) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getBleHwVersion(detailValue instanceof String ? (String)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof ModemFirmwareVersion) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getModemFirmwareVersion(detailValue instanceof String ? (String)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof SoftwareVersionStr) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getBleSwVersion(detailValue instanceof String ? (String)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof HighPowerPortActive) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getHighPowerPortActive(detailValue instanceof Boolean ? (Boolean)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof BduLockFeatureEnabled) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getBduLockFeatureEnabled(detailValue instanceof Boolean ? (Boolean)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof BduLocked) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getComponentLockedBdu(detailValue instanceof Boolean ? (Boolean)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof LowPowerPortActive) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getLowPowerPortActive(detailValue instanceof Boolean ? (Boolean)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof MultiPurposePowerPort) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getMultiPurposePowerPort(
            detailValue instanceof MultiPurposePortConfigurationEnum ? (MultiPurposePortConfigurationEnum)detailValue : null
         );
         resultRaw = it$iv;
      } else if (d instanceof PrimarySpeedSource) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew infoToCheck = detailInfoList.getPrimarySpeedSource(detailValue instanceof SpeedSourceConfigurationEnum ? (SpeedSourceConfigurationEnum)detailValue : null);
         resultRaw = infoToCheck;
      } else if (d instanceof SecondarySpeedSource) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getSecondarySpeedSource(detailValue instanceof OemSpeedSourceConfiguration ? (OemSpeedSourceConfiguration)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof AbsBrakeDiskSizeFront) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getFrontBrakeDiscSize(detailValue instanceof Integer ? (Integer)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof AbsBrakeFoundationFront) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getFrontBrakeFoundation(detailValue instanceof String ? (String)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof AbsBrakeHoseLengthFromCaliper) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew infoToCheck = detailInfoList.getBrakeHoseLengthFromFrontAntiLockBrakeSystemToWheelCaliper(detailValue instanceof Integer ? (Integer)detailValue : null);
         resultRaw = infoToCheck;
      } else if (d instanceof AbsBrakeHoseLengthFromMasterCylinder) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew infoToCheck = detailInfoList.getBrakeHoseLengthFromMasterCylinderToFrontAntiLockBrakeSystem(detailValue instanceof Integer ? (Integer)detailValue : null);
         resultRaw = infoToCheck;
      } else if (d instanceof AbsCalibrationType) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getAbsCalibrationType(detailValue instanceof String ? (String)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof BduComponentLockNonce) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getComponentLockNonceBdu(detailValue instanceof ComponentLockConfiguration ? (ComponentLockConfiguration)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof BduMaximumMotorTorque) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getMaximumAvailableMotorTorque(detailValue instanceof MaximumMotorTorque ? (MaximumMotorTorque)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof BduSystemId) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getSystemIdBdu(detailValue instanceof UUID ? (UUID)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof BrcBatterySoc) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getInternalBatteryVoltageBrc(detailValue instanceof Integer ? (Integer)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof BrcSystemId) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getSystemIdBrc(detailValue instanceof UUID ? (UUID)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof BrcTime) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getTimeBrcOld(detailValue instanceof Timestamp ? (Timestamp)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof BcmShippingMode) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getShippingMode(detailValue instanceof Boolean ? (Boolean)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof BcmTransportationModeConfiguration) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew infoToCheck = detailInfoList.getTransportationModeConfiguration(
            detailValue instanceof TransportationModeConfiguration ? (TransportationModeConfiguration)detailValue : null
         );
         resultRaw = infoToCheck;
      } else if (d instanceof BcmBatteryStatus) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getBatteryStatusBcm(detailValue instanceof InternalBatteryStatus ? (InternalBatteryStatus)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof BcmBatteryVoltage) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getBatteryVoltageBcm(detailValue instanceof Integer ? (Integer)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof BcmLatestGnssTimestamp) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getLatestGnssTimestamp(detailValue instanceof Long ? (Long)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof BcmAlarmFeatureEnabledConfiguration) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew infoToCheck = detailInfoList.getAlarmFeatureEnabledConfiguration(detailValue instanceof Boolean ? (Boolean)detailValue : null);
         resultRaw = infoToCheck;
      } else if (d instanceof BcmAlarmFeatureSettingsMotionAlarm) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew infoToCheck = detailInfoList.getAlarmFeatureSettingsMotionAlarm(detailValue instanceof AlarmFeatureSetting ? (AlarmFeatureSetting)detailValue : null);
         resultRaw = infoToCheck;
      } else if (d instanceof BcmAlarmFeatureSettingsSignificantMotionAlarm) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew infoToCheck = detailInfoList.getAlarmFeatureSettingsSignificantMotionAlarm(detailValue instanceof AlarmFeatureSetting ? (AlarmFeatureSetting)detailValue : null);
         resultRaw = infoToCheck;
      } else if (d instanceof AbsMode) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getAbsMode(detailValue instanceof String ? (String)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof AbsReleasedAfterAssembly) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getAbsReleasedAfterAssembly(detailValue instanceof Boolean ? (Boolean)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof FrontWheelSpeedSensorAssemblyTest) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew infoToCheck = detailInfoList.getFrontWheelSpeedSensorAssemblyTest(detailValue instanceof TestResultEnum ? (TestResultEnum)detailValue : null);
         resultRaw = infoToCheck;
      } else if (d instanceof RearWheelSpeedSensorAssemblyTest) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew infoToCheck = detailInfoList.getRearWheelSpeedSensorAssemblyTest(detailValue instanceof TestResultEnum ? (TestResultEnum)detailValue : null);
         resultRaw = infoToCheck;
      } else if (d instanceof PresentCellVoltage) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getPresentCellVoltage(detailValue instanceof Double ? (Double)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof MinimumCellVoltage) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getMinimumCellVoltage(detailValue instanceof Double ? (Double)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof DeliveredWhOverLifetime) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getDeliveredWhOverLifetime(detailValue instanceof Long ? (Long)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof DurationInThermalProtection) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getDurationInThermalProtection(detailValue instanceof Long ? (Long)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof MaximumChargingCurrent) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getMaximumChargingCurrent(detailValue instanceof Double ? (Double)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof PresentCellTemperature) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getPresentCellTemperature(detailValue instanceof Double ? (Double)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof MaximumPackTemperature) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getMaximumPackTemperature(detailValue instanceof Double ? (Double)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof MinimumPackTemperature) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getMinimumPackTemperature(detailValue instanceof Double ? (Double)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof NumberOfChargeCycles) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getNumberOfChargeCycles(detailValue instanceof Double ? (Double)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof StateOfChargeBbp) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getStateOfChargeBbp(detailValue instanceof Short ? (Short)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof BleBatteryCharge) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getBleBatteryCharge(detailValue instanceof Integer ? (Integer)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof AutoGearEnabled) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getAutoGearEnabled(detailValue instanceof Boolean ? (Boolean)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof AutoDownShift) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getAutoDownShift(detailValue instanceof Boolean ? (Boolean)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof DefaultGear) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getDefaultGear(detailValue instanceof Integer ? (Integer)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof GearboxHwVersion) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getGearboxHwVersion(detailValue instanceof Semver ? (Semver)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof GearboxProductId) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getGearboxProductId(detailValue instanceof Integer ? (Integer)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof GearboxSerialNumber) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getGearboxSerialNumber(detailValue instanceof String ? (String)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof GearboxSwVersion) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getGearboxSoftwareVersion(detailValue instanceof Semver ? (Semver)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof GearboxVendorId) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getGearboxVendorId(detailValue instanceof Bes2VendorId ? (Bes2VendorId)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof GearboxType) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getGearboxType(detailValue instanceof Bes2GearboxType ? (Bes2GearboxType)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof NumberOfGears) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getNumberOfGears(detailValue instanceof Integer ? (Integer)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof EbikeDisablerFunction) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getDisablerFunction(detailValue instanceof Boolean ? (Boolean)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof StatusDisablerFunction) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getDisablerFunctionStatus(detailValue instanceof Boolean ? (Boolean)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof EbikeRecoveryIdentifier) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getDisablerRecoveryIdentifier(detailValue instanceof String ? (String)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof BatteryCode) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getBatteryCode(detailValue instanceof byte[] ? (byte[])detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof ComponentType) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getComponentType(detailValue instanceof Bes2ComponentType ? (Bes2ComponentType)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof ManufacturingDateUnformatted) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getManufacturingDateUnformatted(detailValue instanceof LocalDate ? (LocalDate)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof DeliveredAhOverLifetime) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getDeliveredAhOverLifetime(detailValue instanceof Double ? (Double)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof ApplicationGearshiftName) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getApplicationGearshiftCurrentName(detailValue instanceof String ? (String)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof ApplicationGearshiftId) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getApplicationGearshiftCurrentId(detailValue instanceof String ? (String)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof BatteryKeyLockNumber) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getBatteryKeyLockNumber(detailValue instanceof String ? (String)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof FrontWheelCircumference) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getFrontWheelCircumference(detailValue instanceof Double ? (Double)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof WalkAssistanceMaxSpeed) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getWalkAssistConfigurationMaximumSpeed(detailValue instanceof Double ? (Double)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof MaxAssistanceSpeed) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getMaxAssistantSpeed(detailValue instanceof Double ? (Double)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof MaximumGearRatio) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getMaximumGearRatio(detailValue instanceof Double ? (Double)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof OemBikeId) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getOemBikeId(detailValue instanceof String ? (String)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof OemBikeModelId) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getOemBikeModelId(detailValue instanceof String ? (String)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof OemBrandName) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getOemBrandName(detailValue instanceof String ? (String)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof OemManufacturingDate) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getOemManufacturingDate(detailValue instanceof LocalDate ? (LocalDate)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof OemManufacturingLine) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getOemManufacturingLine(detailValue instanceof String ? (String)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof OemManufacturingLocation) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getOemManufacturingLocation(detailValue instanceof String ? (String)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof RearWheelCircumferenceOem) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getRearWheelCircumferenceOem(detailValue instanceof Double ? (Double)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof RearWheelCircumferenceUser) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getRearWheelCircumferenceUser(detailValue instanceof Double ? (Double)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof SystemId) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getSystemIdBdu(detailValue instanceof UUID ? (UUID)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof TuningFlag) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getSpeedManipulation(detailValue instanceof Boolean ? (Boolean)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof WalkAssistConfigurableIbd) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getWalkAssistConfigurableIbd(detailValue instanceof Boolean ? (Boolean)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof WalkAssistEnabledIbd) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getWalkAssistEnabled(detailValue instanceof Boolean ? (Boolean)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof ApplicationProductId) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getApplicationProductCurrentId(detailValue instanceof String ? (String)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof ApplicationProductName) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getApplicationProductCurrentName(detailValue instanceof String ? (String)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof ApplicationRegioSpeedId) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getApplicationRegioSpeedCurrentId(detailValue instanceof String ? (String)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof ApplicationRegioSpeedName) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getApplicationRegioSpeedCurrentName(detailValue instanceof String ? (String)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof Bes3BikeCategory) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew infoToCheck = detailInfoList.getBikeCategory(
            detailValue instanceof com.bosch.ebike.diagnostic.service.bes3.data.Bes3BikeCategory
               ? (com.bosch.ebike.diagnostic.service.bes3.data.Bes3BikeCategory)detailValue
               : null
         );
         resultRaw = infoToCheck;
      } else if (d instanceof BikeLightAvailable) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getBikeLightAvailable(detailValue instanceof Boolean ? (Boolean)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof BikeLightConfigurableIbd) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getBikeLightConfigurableIbd(detailValue instanceof Boolean ? (Boolean)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof Bes3BikeLightConfiguration) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getBikeLightConfiguration(
            detailValue instanceof com.bosch.ebike.diagnostic.service.bes3.data.Bes3BikeLightConfiguration
               ? (com.bosch.ebike.diagnostic.service.bes3.data.Bes3BikeLightConfiguration)detailValue
               : null
         );
         resultRaw = it$iv;
      } else if (d instanceof BikeLightPower) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getBikeLightPower(detailValue instanceof Double ? (Double)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof HighPowerPortConfigurableByIbd) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew infoToCheck = detailInfoList.getHighPowerPortConfigurableByIbd(detailValue instanceof Bes3OemPortConfiguration ? (Bes3OemPortConfiguration)detailValue : null);
         resultRaw = infoToCheck;
      } else if (d instanceof Language) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getLanguage(detailValue instanceof String ? (String)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof LowPowerPortConfigurableByIbd) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew infoToCheck = detailInfoList.getLowPowerPortConfigurableByIbd(detailValue instanceof Bes3OemPortConfiguration ? (Bes3OemPortConfiguration)detailValue : null);
         resultRaw = infoToCheck;
      } else if (d instanceof MultiPurposePortConfigurableByIbd) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew infoToCheck = detailInfoList.getMultiPurposePortConfigurableByIbd(
            detailValue instanceof Bes3MultiPurposePortConfiguration ? (Bes3MultiPurposePortConfiguration)detailValue : null
         );
         resultRaw = infoToCheck;
      } else if (d instanceof OemFreeTextField) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getOemFreeTextField(detailValue instanceof String ? (String)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof Time) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getTimeBrc(detailValue instanceof Instant ? (Instant)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof TimeFormat) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getTimeFormat(detailValue instanceof BikeTimeFormat ? (BikeTimeFormat)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof TimeZone) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getTimeZone(detailValue instanceof String ? (String)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof Units) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getUnits(detailValue instanceof BikeUnits ? (BikeUnits)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof ConnectModuleReady) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getConnectModuleReady(detailValue instanceof Boolean ? (Boolean)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof SystemLockFeatureEnabled) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getSystemLockFeatureEnabled(detailValue instanceof Boolean ? (Boolean)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof SystemLocked) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getSystemLocked(detailValue instanceof Boolean ? (Boolean)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof RangeExtenderReady) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getRangeExtenderReady(detailValue instanceof Boolean ? (Boolean)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof PurionBatteryChargeState) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew infoToCheck = detailInfoList.getPurionBatteryChargeState(
            detailValue instanceof Bes2BuiPurionBatteryChargeState ? (Bes2BuiPurionBatteryChargeState)detailValue : null
         );
         resultRaw = infoToCheck;
      } else if (d instanceof AbsVariantChecksum) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getAbsVariantChecksum$3swpYEE(detailValue instanceof UByte ? (UByte)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof AbsVariantId) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getAbsVariantId$3swpYEE(detailValue instanceof UByte ? (UByte)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof ApplicationId) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getApplicationId(detailValue instanceof String ? (String)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof Bes2BikeCategory) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getBes2BikeCategory(
            detailValue instanceof com.bosch.ebike.diagnostic.service.bes2.data.Bes2BikeCategory
               ? (com.bosch.ebike.diagnostic.service.bes2.data.Bes2BikeCategory)detailValue
               : null
         );
         resultRaw = it$iv;
      } else if (d instanceof BikeLightOutput) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getBikeLightOutput(detailValue instanceof Bes2BduLightOutput ? (Bes2BduLightOutput)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof Bes2BikeLightConfiguration) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew infoToCheck = detailInfoList.getBes2BikeLightConfiguration(
            detailValue instanceof com.bosch.ebike.diagnostic.service.bes2.data.Bes2BikeLightConfiguration
               ? (com.bosch.ebike.diagnostic.service.bes2.data.Bes2BikeLightConfiguration)detailValue
               : null
         );
         resultRaw = infoToCheck;
      } else if (d instanceof DriveOffEnabled) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getDriveOffEnabled(detailValue instanceof Boolean ? (Boolean)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof MinimumGearRatio) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getMinimumGearRatio(detailValue instanceof Double ? (Double)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof ModelYear) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getModelYear(detailValue instanceof Bes2ModelYear ? (Bes2ModelYear)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof RearWheelCircumferenceChecksum) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getRearWheelCircumferenceChecksum$ffyZV3s(detailValue instanceof UShort ? (UShort)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof Bes2Language) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getBes2language(detailValue instanceof Bes2BuiLanguage ? (Bes2BuiLanguage)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof NyonBatteryChargeValue) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getNyonBatteryChargeValue(detailValue instanceof Integer ? (Integer)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof BackendSoftwareVersion) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getBackendSoftwareVersion(detailValue instanceof Semver ? (Semver)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof FrontendSoftwareVersion) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getFrontendSoftwareVersion(detailValue instanceof Semver ? (Semver)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof MapSoftwareVersion) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getMapSoftwareVersion(detailValue instanceof Semver ? (Semver)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof TripTime) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getTripTime$BwNAW2A(detailValue instanceof Duration ? (Duration)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof TripDistance) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getTripDistance(detailValue instanceof Double ? (Double)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof MaxSpeed) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getMaxSpeed(detailValue instanceof Double ? (Double)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof AbsPartNumberKit) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getAbsPartNumberKit(detailValue instanceof String ? (String)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof AbsPartNumberHydraulicUnit) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getAbsPartNumberHydraulicUnit(detailValue instanceof String ? (String)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof AbsManufactureDate) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getAbsManufactureDate(detailValue instanceof LocalDate ? (LocalDate)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof AbsSerialNumber) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getAbsSerialNumber(detailValue instanceof String ? (String)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof AbsSoftwareVersion) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getAbsSoftwareVersion(detailValue instanceof Semver ? (Semver)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof AbsHardwareVersion) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getAbsHardwareVersion(detailValue instanceof Semver ? (Semver)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof NumberOfAbsControls) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getAbsNumberOfControls(detailValue instanceof Integer ? (Integer)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof NumberOfFrontWheelSlipEvents) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getAbsNumberOfFrontWheelSlipEvents(detailValue instanceof Integer ? (Integer)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof NumberOfRearWheelLiftEvents) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getAbsNumberOfRearWheelLiftEvents(detailValue instanceof Integer ? (Integer)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof AbsSynchronizationStatus) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew infoToCheck = detailInfoList.getBes2AbsSynchronizationStatus(
            detailValue instanceof Bes2AbsSynchronizationStatus ? (Bes2AbsSynchronizationStatus)detailValue : null
         );
         resultRaw = infoToCheck;
      } else if (d instanceof AbsNumberOfSoftwareUpdates) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getAbsNumberOfSoftwareUpdates(detailValue instanceof Integer ? (Integer)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof WssTestStatusFront) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getAbsWssTestStatusFront(detailValue instanceof AbsWssTestStatus ? (AbsWssTestStatus)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof WssTestStatusBack) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getAbsWssTestStatusBack(detailValue instanceof AbsWssTestStatus ? (AbsWssTestStatus)detailValue : null);
         resultRaw = it$iv;
      } else if (d instanceof StartupAssistModeConfiguration) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getStartAssistModeConfiguration(
            detailValue instanceof StartAssistModePositionEnum ? (StartAssistModePositionEnum)detailValue : null
         );
         resultRaw = it$iv;
      } else if (d instanceof ManufacturerName) {
         BdDetailInfoListNew detailInfoList = this.list;
         Object detailValue = detail.getValue();
         BdDetailInfoNew it$iv = detailInfoList.getManufacturerName(detailValue instanceof String ? (String)detailValue : null);
         resultRaw = it$iv;
      } else {
         BdDetailInfoBuilderNew.Companion builderCompanion = BdDetailInfoBuilderNew.Companion;
         StringBinding this_$iv = Bindings.createStringBinding(DiagnosticDetailFormatterListNew::getDetailInfo$lambda$0);
         Intrinsics.checkNotNullExpressionValue(this_$iv, "createStringBinding({ \"\" })");
         resultRaw = builderCompanion.create(d, this_$iv, null).build();
      }

      BdDetailInfoNew result = resultRaw;
      Intrinsics.checkNotNull(
         result,
         "null cannot be cast to non-null type com.bosch.ebike.diagnostic.bdp.ui.data.details.provider.BdDetailInfoNew<T of com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.details.formatter.DiagnosticDetailFormatterListNew.getDetailInfo, *>"
      );
      return result;
   }

   private final <T, S> BdDetailInfoNew<T, S> typeCheck(BdDetailInfoNew<T, S> it) {
      return it;
   }

   private static final String getDetailInfo$lambda$0() {
      return "";
   }
}
