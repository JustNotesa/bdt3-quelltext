package com.bosch.ebike.diagnostic.bdp.communication.adapter.servicebook;

import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetailId.PartNumber;
import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetailId.SerialNumber;
import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetailId.SoftwareVersion;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.AbsMode;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.ApplicationGearshiftName;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.ApplicationProductName;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.ApplicationRegioSpeedName;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BatteryKeyLockNumber;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BcmAlarmFeatureEnabledConfiguration;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BcmAlarmFeatureSettingsMotionAlarm;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BcmAlarmFeatureSettingsSignificantMotionAlarm;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BcmShippingMode;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BcmTransportationModeConfiguration;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BduFeaturePropertiesRelease1;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BduLockFeatureEnabled;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BduLocked;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BduMaximumMotorTorque;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.Bes3BikeCategory;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.Bes3BikeLightConfiguration;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BikeLightAvailable;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BikeLightPower;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BleBatteryCharge;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BleComponentId;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BleMacAddress;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BleSignalStrength;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BleVendorId;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BrcFeaturePropertiesRelease2;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.ConnectModuleReady;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.DeliveredWhOverLifetime;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.FrontWheelCircumference;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.Language;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.ManufacturerName;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.MaximumPackTemperature;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.MinimumPackTemperature;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.ModemFirmwareVersion;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.NumberOfChargeCycles;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.OemBikeId;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.OemBikeModelId;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.OemBrandName;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.PresentCellTemperature;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.PresentCellVoltage;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.RangeExtenderReady;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.RearWheelCircumferenceOem;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.RearWheelCircumferenceUser;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.SoftwareVersionStr;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.StartupAssistModeConfiguration;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.StateOfChargeBbp;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.SystemId;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.SystemLockFeatureEnabled;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.SystemLocked;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.Units;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.WalkAssistEnabledIbd;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.WalkAssistanceMaxSpeed;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.WrappedHardwareDetailId;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import java.util.Map.Entry;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0005\u00a2\u0006\u0002\u0010\u0002J\u0018\u0010\t\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0001\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\u0005J\u0014\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u0006R(\u0010\u0003\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00060\u0004X\u0080\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\u000e",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/communication/adapter/servicebook/DetailToDataPointMapper;",
         "",
         "()V",
         "dataPointNameToDiagnosticDetailId",
         "",
         "",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
         "getDataPointNameToDiagnosticDetailId$bdp_communication_adapter",
         "()Ljava/util/Map;",
         "cloudModelIdToDetailId",
         "cloudModelId",
         "detailIdToCloudModelId",
         "detailId",
         "Companion",
         "bdp-communication-adapter"
   }
)
public final class DetailToDataPointMapper {
   @NotNull
   public static final DetailToDataPointMapper.Companion Companion = new DetailToDataPointMapper.Companion(null);
   @NotNull
   private final Map<String, DiagnosticDetailId<? extends Object>> dataPointNameToDiagnosticDetailId;
   @NotNull
   private static final Map<DiagnosticDetailId<? extends Object>, String> diagnosticDetailIdToDataPointName;

   public DetailToDataPointMapper() {
      Map $this$map$iv = diagnosticDetailIdToDataPointName;
      DetailToDataPointMapper var10 = this;
      int $i$f$map = 0;
      Map $this$mapTo$iv$iv = $this$map$iv;
      var destination$iv$iv = new ArrayList($this$map$iv.size());
      int $i$f$mapTo = 0;

      for (Object item$iv$iv0 : $this$mapTo$iv$iv.entrySet()) {
         Entry item$iv$iv = (Entry)item$iv$iv0;
         Entry it = item$iv$iv;
         Collection var11 = destination$iv$iv;
         int $i$a$$map$DetailToDataPointMapper$dataPointNameToDiagnosticDetailId$1 = 0;
         var11.add(new Pair<>(it.getValue(), it.getKey()));
      }

      this.dataPointNameToDiagnosticDetailId = MapsKt.toMap(destination$iv$iv); // var10 == this
   }

   @NotNull
   public final Map<String, DiagnosticDetailId<? extends Object>> getDataPointNameToDiagnosticDetailId$bdp_communication_adapter() {
      return this.dataPointNameToDiagnosticDetailId;
   }

   @Nullable
   public final String detailIdToCloudModelId(@NotNull DiagnosticDetailId<?> detailId) {
      Intrinsics.checkNotNullParameter(detailId, "detailId");
      return diagnosticDetailIdToDataPointName.get(detailId);
   }

   @Nullable
   public final DiagnosticDetailId<? extends Object> cloudModelIdToDetailId(@NotNull String cloudModelId) {
      Intrinsics.checkNotNullParameter(cloudModelId, "cloudModelId");
      return this.dataPointNameToDiagnosticDetailId.get(cloudModelId);
   }

   public static final Map access$getDiagnosticDetailIdToDataPointName$cp() {
      return diagnosticDetailIdToDataPointName;
   }

   static {
      Pair[] var0 = new Pair[]{
         TuplesKt.to(OemBikeId.INSTANCE, "DriveUnit/OemBikeId"),
         TuplesKt.to(OemBikeModelId.INSTANCE, "DriveUnit/OemBikeModelId"),
         TuplesKt.to(OemBrandName.INSTANCE, "DriveUnit/OemBrandName"),
         TuplesKt.to(SystemId.INSTANCE, "DriveUnit/BikeId"),
         TuplesKt.to(BatteryKeyLockNumber.INSTANCE, "DriveUnit/BatteryKeyLockNumber"),
         TuplesKt.to(FrontWheelCircumference.INSTANCE, "AntiLockBrakeSystem/FrontWheelCircumference"),
         TuplesKt.to(RearWheelCircumferenceOem.INSTANCE, "DriveUnit/RearWheelCircumferenceOem"),
         TuplesKt.to(RearWheelCircumferenceUser.INSTANCE, "DriveUnit/RearWheelCircumferenceUser"),
         TuplesKt.to(ApplicationGearshiftName.INSTANCE, "DriveUnit/GearshiftApplicationAvailable.name"),
         TuplesKt.to(WalkAssistEnabledIbd.INSTANCE, "DriveUnit/WalkAssistConfiguration.enabled"),
         TuplesKt.to(ApplicationProductName.INSTANCE, "DriveUnit/ProductApplicationAvailable.name"),
         TuplesKt.to(ApplicationRegioSpeedName.INSTANCE, "DriveUnit/RegioSpeedApplicationAvailable.name"),
         TuplesKt.to(BikeLightAvailable.INSTANCE, "DriveUnit/BikeLightAvailable"),
         TuplesKt.to(BikeLightPower.INSTANCE, "DriveUnit/BikeLightPower"),
         TuplesKt.to(ConnectModuleReady.INSTANCE, "DriveUnit/ConnectModuleReady"),
         TuplesKt.to(RangeExtenderReady.INSTANCE, "DriveUnit/RangeExtenderReady"),
         TuplesKt.to(SystemLockFeatureEnabled.INSTANCE, "RemoteControl/SystemLockFeatureEnabled"),
         TuplesKt.to(SystemLocked.INSTANCE, "RemoteControl/SystemLocked"),
         TuplesKt.to(Language.INSTANCE, "RemoteControl/Language"),
         TuplesKt.to(Bes3BikeCategory.INSTANCE, "DriveUnit/BikeCategory"),
         TuplesKt.to(Units.INSTANCE, "RemoteControl/Units"),
         TuplesKt.to(Bes3BikeLightConfiguration.INSTANCE, "DriveUnit/BikeLightConfiguration"),
         TuplesKt.to(BduLocked.INSTANCE, "DriveUnit/IsLocked"),
         TuplesKt.to(BduLockFeatureEnabled.INSTANCE, "DriveUnit/ComponentLockConfiguration.componentLockFeatureEnabled"),
         TuplesKt.to(StartupAssistModeConfiguration.INSTANCE, "DriveUnit/StartupAssistModeConfiguration"),
         TuplesKt.to(BduMaximumMotorTorque.INSTANCE, "DriveUnit/MaximumAvailableMotorTorque"),
         TuplesKt.to(PresentCellVoltage.INSTANCE, "Battery/PresentCellVoltage"),
         TuplesKt.to(DeliveredWhOverLifetime.INSTANCE, "Battery/DeliveredWhOverLifetime"),
         TuplesKt.to(PresentCellTemperature.INSTANCE, "Battery/PresentCellTemperature"),
         TuplesKt.to(MaximumPackTemperature.INSTANCE, "Battery/MaximumPackTemperature"),
         TuplesKt.to(MinimumPackTemperature.INSTANCE, "Battery/MinimumPackTemperature"),
         TuplesKt.to(NumberOfChargeCycles.INSTANCE, "Battery/NumberOfFullChargeCycles"),
         TuplesKt.to(StateOfChargeBbp.INSTANCE, "Battery/StateOfCharge"),
         TuplesKt.to(AbsMode.INSTANCE, "AntiLockBrakeSystem/AbsMode"),
         TuplesKt.to(ModemFirmwareVersion.INSTANCE, "ConnectModule/ModemFirmwareVersion"),
         TuplesKt.to(BcmShippingMode.INSTANCE, "ConnectModule/ShippingMode"),
         TuplesKt.to(BcmTransportationModeConfiguration.INSTANCE, "ConnectModule/TransportationModeConfiguration"),
         TuplesKt.to(BcmAlarmFeatureEnabledConfiguration.INSTANCE, "ConnectModule/AlarmFeatureEnabledConfiguration"),
         TuplesKt.to(BcmAlarmFeatureSettingsMotionAlarm.INSTANCE, "ConnectModule/AlarmFeatureSettings.alarmOnMovement"),
         TuplesKt.to(BcmAlarmFeatureSettingsSignificantMotionAlarm.INSTANCE, "ConnectModule/AlarmFeatureSettings.alarmOnSignificantMovement"),
         TuplesKt.to(SoftwareVersionStr.INSTANCE, "BleDevice/SoftwareRevision"),
         TuplesKt.to(BleMacAddress.INSTANCE, "BleDevice/BleAddress"),
         TuplesKt.to(BleBatteryCharge.INSTANCE, "BleDevice/BatteryLevel"),
         TuplesKt.to(BleSignalStrength.INSTANCE, "BleDevice/Rssi"),
         TuplesKt.to(BleVendorId.INSTANCE, "BleDevice/VendorId"),
         TuplesKt.to(BleComponentId.INSTANCE, "BleDevice/ComponentId"),
         TuplesKt.to(BduFeaturePropertiesRelease1.INSTANCE, "DriveUnit/DriveUnitFeaturePropertiesRelease1"),
         TuplesKt.to(BrcFeaturePropertiesRelease2.INSTANCE, "RemoteControl/RemoteControlFeaturePropertiesRelease2"),
         TuplesKt.to(new WrappedHardwareDetailId<>(PartNumber.INSTANCE), "PartNumber"),
         TuplesKt.to(new WrappedHardwareDetailId<>(SerialNumber.INSTANCE), "SerialNumber"),
         TuplesKt.to(new WrappedHardwareDetailId<>(SoftwareVersion.INSTANCE), "SoftwareVersion"),
         TuplesKt.to(WalkAssistanceMaxSpeed.INSTANCE, "DriveUnit/WalkAssistanceMaxSpeed"),
         TuplesKt.to(ManufacturerName.INSTANCE, "RemoteControl/CanEShiftDeviceInformation.manufacturerName")
      };
      diagnosticDetailIdToDataPointName = MapsKt.mapOf(var0);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R(\u0010\u0003\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0080\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/communication/adapter/servicebook/DetailToDataPointMapper$Companion;",
            "",
            "()V",
            "diagnosticDetailIdToDataPointName",
            "",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "",
            "getDiagnosticDetailIdToDataPointName$bdp_communication_adapter",
            "()Ljava/util/Map;",
            "bdp-communication-adapter"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final Map<DiagnosticDetailId<? extends Object>, String> getDiagnosticDetailIdToDataPointName$bdp_communication_adapter() {
         return DetailToDataPointMapper.access$getDiagnosticDetailIdToDataPointName$cp();
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
}
