package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components;

import com.bosch.ebike.bes3.messagebus.AntiLockBrakeSystemFeaturePropertiesRelease3;
import com.bosch.ebike.bes3.messagebus.ArrayOf4ActiveAssistModeIdentifier;
import com.bosch.ebike.bes3.messagebus.AssistModeInformationNullable;
import com.bosch.ebike.bes3.messagebus.AssistModeStatisticsNullable;
import com.bosch.ebike.bes3.messagebus.BatteryFeaturePropertiesRelease1;
import com.bosch.ebike.bes3.messagebus.BikeCategoryConfiguration;
import com.bosch.ebike.bes3.messagebus.BikeLightConfigurationOem;
import com.bosch.ebike.bes3.messagebus.BleBatteryServiceNullable;
import com.bosch.ebike.bes3.messagebus.BleBoschDeviceInformationServiceNullable;
import com.bosch.ebike.bes3.messagebus.BleCentralBookmarkParameter;
import com.bosch.ebike.bes3.messagebus.BleCentralPeripheralBatteryServiceChanged;
import com.bosch.ebike.bes3.messagebus.BleCentralPeripheralConfigurationDataChanged;
import com.bosch.ebike.bes3.messagebus.BleCentralPeripheralConfigurationDataNullable;
import com.bosch.ebike.bes3.messagebus.BleCentralPeripheralConnectionDataChanged;
import com.bosch.ebike.bes3.messagebus.BleCentralPeripheralConnectionDataNullable;
import com.bosch.ebike.bes3.messagebus.BleCentralPeripheralIdentifier;
import com.bosch.ebike.bes3.messagebus.BleCentralPeripheralIdentifierNullable;
import com.bosch.ebike.bes3.messagebus.BleCentralPeripheralRssiChanged;
import com.bosch.ebike.bes3.messagebus.BleCentralScanFilters;
import com.bosch.ebike.bes3.messagebus.BleCentralScanResult;
import com.bosch.ebike.bes3.messagebus.BleDeviceInformationServiceNullable;
import com.bosch.ebike.bes3.messagebus.BootloaderErrorStates;
import com.bosch.ebike.bes3.messagebus.BrightnessConfiguration;
import com.bosch.ebike.bes3.messagebus.ButtonEvent;
import com.bosch.ebike.bes3.messagebus.CertificateNullable;
import com.bosch.ebike.bes3.messagebus.ComponentLockConfiguration;
import com.bosch.ebike.bes3.messagebus.ConfigId;
import com.bosch.ebike.bes3.messagebus.ConfigurationBackupRecordNullable;
import com.bosch.ebike.bes3.messagebus.DateDDMMYYYY;
import com.bosch.ebike.bes3.messagebus.DriveUnitFeaturePropertiesRelease1;
import com.bosch.ebike.bes3.messagebus.DriveUnitFeaturePropertiesRelease2;
import com.bosch.ebike.bes3.messagebus.EShiftAvailableAtSomePoint;
import com.bosch.ebike.bes3.messagebus.IdentifierAvailableApplication;
import com.bosch.ebike.bes3.messagebus.InstallSoftwareUpdateParameters;
import com.bosch.ebike.bes3.messagebus.ListOfButtons;
import com.bosch.ebike.bes3.messagebus.OemMultiPurposePortConfiguration;
import com.bosch.ebike.bes3.messagebus.OemPortConfiguration;
import com.bosch.ebike.bes3.messagebus.OemSpeedSourceConfiguration;
import com.bosch.ebike.bes3.messagebus.OverwriteSoftwareUpdateFinalizeBehaviourParameters;
import com.bosch.ebike.bes3.messagebus.RearWheelCircumferenceUserLimits;
import com.bosch.ebike.bes3.messagebus.RemoteControlFeaturePropertiesRelease1;
import com.bosch.ebike.bes3.messagebus.RemoteControlFeaturePropertiesRelease2;
import com.bosch.ebike.bes3.messagebus.RemoteControlFeaturePropertiesRelease4;
import com.bosch.ebike.bes3.messagebus.RemoteControlStaticFeatureProperties;
import com.bosch.ebike.bes3.messagebus.RideStatistics;
import com.bosch.ebike.bes3.messagebus.ServiceDue;
import com.bosch.ebike.bes3.messagebus.SetUdamValuesParameters;
import com.bosch.ebike.bes3.messagebus.SignalLampControl;
import com.bosch.ebike.bes3.messagebus.SoftwareUpdateStatus;
import com.bosch.ebike.bes3.messagebus.SpeedManipulationStatus;
import com.bosch.ebike.bes3.messagebus.StartAssistModeConfigurationOem;
import com.bosch.ebike.bes3.messagebus.StoreConfigurationBackupRecordParameters;
import com.bosch.ebike.bes3.messagebus.TimeZone;
import com.bosch.ebike.bes3.messagebus.Timestamp;
import com.bosch.ebike.bes3.messagebus.TransportationModeConfiguration;
import com.bosch.ebike.bes3.messagebus.TuningDetectionInformation;
import com.bosch.ebike.bes3.messagebus.UdamLimits;
import com.bosch.ebike.bes3.messagebus.UdamParams;
import com.bosch.ebike.bes3.messagebus.UdsIdentificationData;
import com.bosch.ebike.bes3.messagebus.WalkAssistConfiguration;
import com.bosch.ebike.bes3.messagebus.WalkAssistConfigurationOem;
import com.bosch.ebike.bes3.messagebus.ArrayOf4ActiveAssistModeIdentifier.Builder;
import com.bosch.ebike.bes3.messagebus.BikeCategoryEnumType.BikeCategoryEnum;
import com.bosch.ebike.bes3.messagebus.BikeLightConfigurationEnumType.BikeLightConfigurationEnum;
import com.bosch.ebike.bes3.messagebus.DownloadRequestReturnEnumType.DownloadRequestReturnEnum;
import com.bosch.ebike.bes3.messagebus.DownloadStatusEnumType.DownloadStatusEnum;
import com.bosch.ebike.bes3.messagebus.InstallConfigurationContainersReturnEnumType.InstallConfigurationContainersReturnEnum;
import com.bosch.ebike.bes3.messagebus.InstallSoftwareUpdateReturnEnumType.InstallSoftwareUpdateReturnEnum;
import com.bosch.ebike.bes3.messagebus.LcdTestModeEnumType.LcdTestModeEnum;
import com.bosch.ebike.bes3.messagebus.MultiPurposePortConfigurationEnumType.MultiPurposePortConfigurationEnum;
import com.bosch.ebike.bes3.messagebus.ServiceChargeStateEnumType.ServiceChargeStateEnum;
import com.bosch.ebike.bes3.messagebus.SoftwareUpdateAvailableForInstallationEnumType.SoftwareUpdateAvailableForInstallationEnum;
import com.bosch.ebike.bes3.messagebus.SpeedSourceConfigurationEnumType.SpeedSourceConfigurationEnum;
import com.bosch.ebike.bes3.messagebus.StartAssistModePositionEnumType.StartAssistModePositionEnum;
import com.bosch.ebike.bes3.messagebus.TestResultEnumType.TestResultEnum;
import com.bosch.ebike.bes3.messagebus.TimeFormatEnumType.TimeFormatEnum;
import com.bosch.ebike.bes3.messagebus.UnitEnumType.UnitEnum;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.BduApplications;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Bike;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.SettableBikeDataPoint;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ble.BleDevice;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ble.BoschBleDevice;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.BduApplication;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.IbdAssistMode;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.MaximumMotorTorque;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.connectmodule.AlarmFeatureSettings;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.connectmodule.InternalBatteryStatus;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.VersionInfo;
import com.bosch.ebike.diagnostic.common.bus.DataPoint;
import com.bosch.ebike.diagnostic.common.bus.Event;
import com.bosch.ebike.diagnostic.common.bus.Method;
import com.bosch.ebike.diagnostic.common.bus.WritableDataPoint;
import com.vdurmont.semver4j.Semver;
import java.net.URI;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.UByte;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\t\b\u00c7\u0002\u0018\u00002\u00020\u0001:\u0007\t\u0007\n\u000b\f\r\u000eB\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0005R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components;",
         "",
         "()V",
         "batteries",
         "",
         "",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$Battery;",
         "Battery",
         "id",
         "AntiLockBrakeSystem",
         "ConnectModule",
         "DriveUnit",
         "HeadUnit",
         "PrimaryBattery",
         "RemoteControl",
         "domain-framework"
   }
)
@ExperimentalUnsignedTypes
public final class Components {
   @NotNull
   public static final Components INSTANCE = new Components();
   @NotNull
   private static final Map<Integer, Components.Battery> batteries;

   private Components() {
   }

   @NotNull
   public final Components.Battery Battery(int id) {
      Map $this$getOrPut$iv = batteries;
      Object key$iv = id;
      Object value$iv = $this$getOrPut$iv.get(key$iv);
      Object battery;
      if (value$iv == null) {
         Object answer$iv = new Components.Battery(id, Bike.BikeMethods.Companion.GetBattery(id));
         $this$getOrPut$iv.put(key$iv, answer$iv);
         battery = answer$iv;
      } else {
         battery = value$iv;
      }

      return (Components.Battery)battery;
   }

   static {
      Pair[] initialEntries = new Pair[]{TuplesKt.to(0, Components.PrimaryBattery.INSTANCE)};
      batteries = MapsKt.mutableMapOf(initialEntries);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0002\u0012\u0013B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u001b\u0010\u0003\u001a\u00020\u00048VX\u0096\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\nX\u0096D\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\r\u001a\u00020\u000e8VX\u0096\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0011\u0010\b\u001a\u0004\b\u000f\u0010\u0010\u00a8\u0006\u0014",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$AntiLockBrakeSystem;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Component;",
            "()V",
            "DataPoints",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$AntiLockBrakeSystem$AntiLockBrakeSystemDataPoints;",
            "getDataPoints",
            "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$AntiLockBrakeSystem$AntiLockBrakeSystemDataPoints;",
            "DataPoints$delegate",
            "Lkotlin/Lazy;",
            "Identifier",
            "",
            "getIdentifier",
            "()Ljava/lang/String;",
            "Methods",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$AntiLockBrakeSystem$AntiLockBrakeSystemMethods;",
            "getMethods",
            "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$AntiLockBrakeSystem$AntiLockBrakeSystemMethods;",
            "Methods$delegate",
            "AntiLockBrakeSystemDataPoints",
            "AntiLockBrakeSystemMethods",
            "domain-framework"
      }
   )
   public static final class AntiLockBrakeSystem extends Component {
      @NotNull
      public static final Components.AntiLockBrakeSystem INSTANCE = new Components.AntiLockBrakeSystem();
      @NotNull
      private static final Lazy DataPoints$delegate = LazyKt.lazy(Components.AntiLockBrakeSystem.DataPoints$2.INSTANCE);
      @NotNull
      private static final Lazy Methods$delegate = LazyKt.lazy(Components.AntiLockBrakeSystem.Methods$2.INSTANCE);
      @NotNull
      private static final String Identifier = "antiLockBrakeSystem";

      private AntiLockBrakeSystem() {
         super(init$args$0());
      }

      // Anweisungen vor super(...) aus dem Konstruktor ausgelagert (Java erlaubt sie dort nicht)
      private static <T> T init$args$0() {
         URI antiLockBrakeSystemUri = Bike.INSTANCE.getMethods().getGetAntiLockBrakeSystem();
         Intrinsics.checkNotNullExpressionValue(antiLockBrakeSystemUri, "Bike.Methods.GetAntiLockBrakeSystem");
         return (T)(antiLockBrakeSystemUri);
      }

      @NotNull
      public Components.AntiLockBrakeSystem.AntiLockBrakeSystemDataPoints getDataPoints() {
         Lazy dataPointsDelegate = DataPoints$delegate;
         return (Components.AntiLockBrakeSystem.AntiLockBrakeSystemDataPoints)dataPointsDelegate.getValue();
      }

      @NotNull
      public Components.AntiLockBrakeSystem.AntiLockBrakeSystemMethods getMethods() {
         Lazy methodsDelegate = Methods$delegate;
         return (Components.AntiLockBrakeSystem.AntiLockBrakeSystemMethods)methodsDelegate.getValue();
      }

      @NotNull
      @Override
      public String getIdentifier() {
         return Identifier;
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\tR\u001d\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00100\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\tR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\tR\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\tR\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00160\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\tR\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\tR\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00160\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\tR\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\tR\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010\tR\u0017\u0010$\u001a\b\u0012\u0004\u0012\u00020%0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b&\u0010\tR\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00130\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b(\u0010\tR\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00130\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b*\u0010\tR\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020\r0\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b,\u0010\tR\u0017\u0010-\u001a\b\u0012\u0004\u0012\u00020\r0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b.\u0010\tR\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b0\u0010\tR\u0017\u00101\u001a\b\u0012\u0004\u0012\u00020\u00160\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b2\u0010\tR\u001a\u00103\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b4\u0010\tR\u001a\u00105\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b6\u0010\tR\u001a\u00107\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b8\u0010\tR\u0017\u00109\u001a\b\u0012\u0004\u0012\u00020%0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b:\u0010\tR\u001a\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b<\u0010\tR\u0017\u0010=\u001a\b\u0012\u0004\u0012\u00020>0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b?\u0010\tR\u001a\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00130\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bA\u0010\t\u00a8\u0006B",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$AntiLockBrakeSystem$AntiLockBrakeSystemDataPoints;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentDataPoints;",
               "c",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$AntiLockBrakeSystem;",
               "(Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$AntiLockBrakeSystem;)V",
               "AbsCalibrationType",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
               "",
               "getAbsCalibrationType",
               "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
               "AbsMode",
               "getAbsMode",
               "AbsReleasedAfterAssembly",
               "",
               "getAbsReleasedAfterAssembly",
               "AvailableAbsModes",
               "",
               "getAvailableAbsModes",
               "BootloaderSoftwareVersion",
               "Lcom/vdurmont/semver4j/Semver;",
               "getBootloaderSoftwareVersion",
               "BrakeHoseLengthFromFrontAntiLockBrakeSystemToWheelCaliper",
               "",
               "getBrakeHoseLengthFromFrontAntiLockBrakeSystemToWheelCaliper",
               "BrakeHoseLengthFromMasterCylinderToFrontAntiLockBrakeSystem",
               "getBrakeHoseLengthFromMasterCylinderToFrontAntiLockBrakeSystem",
               "FeaturePropertiesRelease3",
               "Lcom/bosch/ebike/bes3/messagebus/AntiLockBrakeSystemFeaturePropertiesRelease3;",
               "getFeaturePropertiesRelease3",
               "FrontBrakeDiscSize",
               "getFrontBrakeDiscSize",
               "FrontBrakeFoundation",
               "getFrontBrakeFoundation",
               "FrontWheelCircumference",
               "",
               "getFrontWheelCircumference",
               "FrontWheelSpeedSensorAssemblyTest",
               "Lcom/bosch/ebike/bes3/messagebus/TestResultEnumType$TestResultEnum;",
               "getFrontWheelSpeedSensorAssemblyTest",
               "HardwareSoftwareVersion",
               "getHardwareSoftwareVersion",
               "HardwareVersion",
               "getHardwareVersion",
               "IsSampleSoftware",
               "getIsSampleSoftware",
               "IsTwoChannelSystem",
               "getIsTwoChannelSystem",
               "ManufacturingDate",
               "getManufacturingDate",
               "NumberOfSoftwareUpdates",
               "getNumberOfSoftwareUpdates",
               "PartNumber",
               "getPartNumber",
               "ProductCode",
               "getProductCode",
               "ProductName",
               "getProductName",
               "RearWheelSpeedSensorAssemblyTest",
               "getRearWheelSpeedSensorAssemblyTest",
               "SerialNumber",
               "getSerialNumber",
               "SignalLampControl",
               "Lcom/bosch/ebike/bes3/messagebus/SignalLampControl;",
               "getSignalLampControl",
               "SoftwareVersion",
               "getSoftwareVersion",
               "domain-framework"
         }
      )
      public static final class AntiLockBrakeSystemDataPoints extends ComponentDataPoints {
         @NotNull
         private final BikeDataPoint<String> ProductCode;
         @NotNull
         private final BikeDataPoint<String> ProductName;
         @NotNull
         private final BikeDataPoint<String> ManufacturingDate;
         @NotNull
         private final BikeDataPoint<Semver> SoftwareVersion;
         @NotNull
         private final BikeDataPoint<Semver> HardwareSoftwareVersion;
         @NotNull
         private final BikeDataPoint<Semver> HardwareVersion;
         @NotNull
         private final BikeDataPoint<Semver> BootloaderSoftwareVersion;
         @NotNull
         private final BikeDataPoint<String> SerialNumber;
         @NotNull
         private final BikeDataPoint<String> PartNumber;
         @NotNull
         private final BikeDataPoint<Boolean> IsSampleSoftware;
         @NotNull
         private final BikeDataPoint<String> AbsMode;
         @NotNull
         private final BikeDataPoint<List<String>> AvailableAbsModes;
         @NotNull
         private final BikeDataPoint<Integer> NumberOfSoftwareUpdates;
         @NotNull
         private final BikeDataPoint<Boolean> AbsReleasedAfterAssembly;
         @NotNull
         private final BikeDataPoint<TestResultEnum> RearWheelSpeedSensorAssemblyTest;
         @NotNull
         private final BikeDataPoint<TestResultEnum> FrontWheelSpeedSensorAssemblyTest;
         @NotNull
         private final BikeDataPoint<SignalLampControl> SignalLampControl;
         @NotNull
         private final BikeDataPoint<String> AbsCalibrationType;
         @NotNull
         private final BikeDataPoint<String> FrontBrakeFoundation;
         @NotNull
         private final BikeDataPoint<Integer> FrontBrakeDiscSize;
         @NotNull
         private final BikeDataPoint<Double> FrontWheelCircumference;
         @NotNull
         private final BikeDataPoint<Boolean> IsTwoChannelSystem;
         @NotNull
         private final BikeDataPoint<Integer> BrakeHoseLengthFromMasterCylinderToFrontAntiLockBrakeSystem;
         @NotNull
         private final BikeDataPoint<Integer> BrakeHoseLengthFromFrontAntiLockBrakeSystemToWheelCaliper;
         @NotNull
         private final BikeDataPoint<AntiLockBrakeSystemFeaturePropertiesRelease3> FeaturePropertiesRelease3;

         public AntiLockBrakeSystemDataPoints(@NotNull Components.AntiLockBrakeSystem c) {
            super(c);
            Intrinsics.checkNotNullParameter(c, "c");
            this.ProductCode = super.getProductCode();
            this.ProductName = super.getProductName();
            this.ManufacturingDate = super.getManufacturingDate();
            this.SoftwareVersion = super.getSoftwareVersion();
            this.HardwareSoftwareVersion = super.getHardwareSoftwareVersion();
            this.HardwareVersion = super.getHardwareVersion();
            this.BootloaderSoftwareVersion = super.getBootloaderSoftwareVersion();
            this.SerialNumber = super.getSerialNumber();
            this.PartNumber = super.getPartNumber();
            this.IsSampleSoftware = super.getIsSampleSoftware();
            this.AbsMode = new Components.AntiLockBrakeSystem.AntiLockBrakeSystemDataPoints.AbsMode$1(c);
            this.AvailableAbsModes = (BikeDataPoint)(new Components.AntiLockBrakeSystem.AntiLockBrakeSystemDataPoints.AvailableAbsModes$1(c));
            this.NumberOfSoftwareUpdates = new Components.AntiLockBrakeSystem.AntiLockBrakeSystemDataPoints.NumberOfSoftwareUpdates$1(c);
            this.AbsReleasedAfterAssembly = new Components.AntiLockBrakeSystem.AntiLockBrakeSystemDataPoints.AbsReleasedAfterAssembly$1(c);
            this.RearWheelSpeedSensorAssemblyTest = new Components.AntiLockBrakeSystem.AntiLockBrakeSystemDataPoints.RearWheelSpeedSensorAssemblyTest$1(c);
            this.FrontWheelSpeedSensorAssemblyTest = new Components.AntiLockBrakeSystem.AntiLockBrakeSystemDataPoints.FrontWheelSpeedSensorAssemblyTest$1(c);
            this.SignalLampControl = new Components.AntiLockBrakeSystem.AntiLockBrakeSystemDataPoints.SignalLampControl$1(c);
            this.AbsCalibrationType = new Components.AntiLockBrakeSystem.AntiLockBrakeSystemDataPoints.AbsCalibrationType$1(c);
            this.FrontBrakeFoundation = new Components.AntiLockBrakeSystem.AntiLockBrakeSystemDataPoints.FrontBrakeFoundation$1(c);
            this.FrontBrakeDiscSize = new Components.AntiLockBrakeSystem.AntiLockBrakeSystemDataPoints.FrontBrakeDiscSize$1(c);
            this.FrontWheelCircumference = new Components.AntiLockBrakeSystem.AntiLockBrakeSystemDataPoints.FrontWheelCircumference$1(c);
            this.IsTwoChannelSystem = new Components.AntiLockBrakeSystem.AntiLockBrakeSystemDataPoints.IsTwoChannelSystem$1(c);
            this.BrakeHoseLengthFromMasterCylinderToFrontAntiLockBrakeSystem = new Components.AntiLockBrakeSystem.AntiLockBrakeSystemDataPoints.BrakeHoseLengthFromMasterCylinderToFrontAntiLockBrakeSystem$1(
               c
            );
            this.BrakeHoseLengthFromFrontAntiLockBrakeSystemToWheelCaliper = new Components.AntiLockBrakeSystem.AntiLockBrakeSystemDataPoints.BrakeHoseLengthFromFrontAntiLockBrakeSystemToWheelCaliper$1(
               c
            );
            this.FeaturePropertiesRelease3 = new Components.AntiLockBrakeSystem.AntiLockBrakeSystemDataPoints.FeaturePropertiesRelease3$1(c);
         }

         @NotNull
         @Override
         public BikeDataPoint<String> getProductCode() {
            return this.ProductCode;
         }

         @NotNull
         @Override
         public BikeDataPoint<String> getProductName() {
            return this.ProductName;
         }

         @NotNull
         @Override
         public BikeDataPoint<String> getManufacturingDate() {
            return this.ManufacturingDate;
         }

         @NotNull
         @Override
         public BikeDataPoint<Semver> getSoftwareVersion() {
            return this.SoftwareVersion;
         }

         @NotNull
         @Override
         public BikeDataPoint<Semver> getHardwareSoftwareVersion() {
            return this.HardwareSoftwareVersion;
         }

         @NotNull
         @Override
         public BikeDataPoint<Semver> getHardwareVersion() {
            return this.HardwareVersion;
         }

         @NotNull
         @Override
         public BikeDataPoint<Semver> getBootloaderSoftwareVersion() {
            return this.BootloaderSoftwareVersion;
         }

         @NotNull
         @Override
         public BikeDataPoint<String> getSerialNumber() {
            return this.SerialNumber;
         }

         @NotNull
         @Override
         public BikeDataPoint<String> getPartNumber() {
            return this.PartNumber;
         }

         @NotNull
         @Override
         public BikeDataPoint<Boolean> getIsSampleSoftware() {
            return this.IsSampleSoftware;
         }

         @NotNull
         public final BikeDataPoint<String> getAbsMode() {
            return this.AbsMode;
         }

         @NotNull
         public final BikeDataPoint<List<String>> getAvailableAbsModes() {
            return this.AvailableAbsModes;
         }

         @NotNull
         public final BikeDataPoint<Integer> getNumberOfSoftwareUpdates() {
            return this.NumberOfSoftwareUpdates;
         }

         @NotNull
         public final BikeDataPoint<Boolean> getAbsReleasedAfterAssembly() {
            return this.AbsReleasedAfterAssembly;
         }

         @NotNull
         public final BikeDataPoint<TestResultEnum> getRearWheelSpeedSensorAssemblyTest() {
            return this.RearWheelSpeedSensorAssemblyTest;
         }

         @NotNull
         public final BikeDataPoint<TestResultEnum> getFrontWheelSpeedSensorAssemblyTest() {
            return this.FrontWheelSpeedSensorAssemblyTest;
         }

         @NotNull
         public final BikeDataPoint<SignalLampControl> getSignalLampControl() {
            return this.SignalLampControl;
         }

         @NotNull
         public final BikeDataPoint<String> getAbsCalibrationType() {
            return this.AbsCalibrationType;
         }

         @NotNull
         public final BikeDataPoint<String> getFrontBrakeFoundation() {
            return this.FrontBrakeFoundation;
         }

         @NotNull
         public final BikeDataPoint<Integer> getFrontBrakeDiscSize() {
            return this.FrontBrakeDiscSize;
         }

         @NotNull
         public final BikeDataPoint<Double> getFrontWheelCircumference() {
            return this.FrontWheelCircumference;
         }

         @NotNull
         public final BikeDataPoint<Boolean> getIsTwoChannelSystem() {
            return this.IsTwoChannelSystem;
         }

         @NotNull
         public final BikeDataPoint<Integer> getBrakeHoseLengthFromMasterCylinderToFrontAntiLockBrakeSystem() {
            return this.BrakeHoseLengthFromMasterCylinderToFrontAntiLockBrakeSystem;
         }

         @NotNull
         public final BikeDataPoint<Integer> getBrakeHoseLengthFromFrontAntiLockBrakeSystemToWheelCaliper() {
            return this.BrakeHoseLengthFromFrontAntiLockBrakeSystemToWheelCaliper;
         }

         @NotNull
         public final BikeDataPoint<AntiLockBrakeSystemFeaturePropertiesRelease3> getFeaturePropertiesRelease3() {
            return this.FeaturePropertiesRelease3;
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$AntiLockBrakeSystem$AntiLockBrakeSystemDataPoints$AbsCalibrationType$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class AbsCalibrationType$1 extends BikeDataPoint<String> {
            private final URI baseAddress;

            AbsCalibrationType$1(Components.AntiLockBrakeSystem $c) {
               this.baseAddress = $c.getBase().resolve("AbsCalibrationType/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$AntiLockBrakeSystem$AntiLockBrakeSystemDataPoints$AbsMode$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class AbsMode$1 extends BikeDataPoint<String> {
            private final URI baseAddress;

            AbsMode$1(Components.AntiLockBrakeSystem $c) {
               this.baseAddress = $c.getBase().resolve("AbsMode/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$AntiLockBrakeSystem$AntiLockBrakeSystemDataPoints$AbsReleasedAfterAssembly$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class AbsReleasedAfterAssembly$1 extends BikeDataPoint<Boolean> {
            private final URI baseAddress;

            AbsReleasedAfterAssembly$1(Components.AntiLockBrakeSystem $c) {
               this.baseAddress = $c.getBase().resolve("AbsReleasedAfterAssembly/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001R\u001c\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$AntiLockBrakeSystem$AntiLockBrakeSystemDataPoints$AvailableAbsModes$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class AvailableAbsModes$1 extends BikeDataPoint<List<? extends String>> {
            private final URI baseAddress;

            AvailableAbsModes$1(Components.AntiLockBrakeSystem $c) {
               this.baseAddress = $c.getBase().resolve("AvailableAbsModes/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$AntiLockBrakeSystem$AntiLockBrakeSystemDataPoints$BrakeHoseLengthFromFrontAntiLockBrakeSystemToWheelCaliper$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class BrakeHoseLengthFromFrontAntiLockBrakeSystemToWheelCaliper$1 extends BikeDataPoint<Integer> {
            private final URI baseAddress;

            BrakeHoseLengthFromFrontAntiLockBrakeSystemToWheelCaliper$1(Components.AntiLockBrakeSystem $c) {
               this.baseAddress = $c.getBase().resolve("BrakeHoseLengthFromFrontAntiLockBrakeSystemToWheelCaliper/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$AntiLockBrakeSystem$AntiLockBrakeSystemDataPoints$BrakeHoseLengthFromMasterCylinderToFrontAntiLockBrakeSystem$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class BrakeHoseLengthFromMasterCylinderToFrontAntiLockBrakeSystem$1 extends BikeDataPoint<Integer> {
            private final URI baseAddress;

            BrakeHoseLengthFromMasterCylinderToFrontAntiLockBrakeSystem$1(Components.AntiLockBrakeSystem $c) {
               this.baseAddress = $c.getBase().resolve("BrakeHoseLengthFromMasterCylinderToFrontAntiLockBrakeSystem/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$AntiLockBrakeSystem$AntiLockBrakeSystemDataPoints$FeaturePropertiesRelease3$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "Lcom/bosch/ebike/bes3/messagebus/AntiLockBrakeSystemFeaturePropertiesRelease3;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class FeaturePropertiesRelease3$1 extends BikeDataPoint<AntiLockBrakeSystemFeaturePropertiesRelease3> {
            private final URI baseAddress;

            FeaturePropertiesRelease3$1(Components.AntiLockBrakeSystem $c) {
               this.baseAddress = $c.getBase().resolve("featurePropertiesRelease3/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$AntiLockBrakeSystem$AntiLockBrakeSystemDataPoints$FrontBrakeDiscSize$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class FrontBrakeDiscSize$1 extends BikeDataPoint<Integer> {
            private final URI baseAddress;

            FrontBrakeDiscSize$1(Components.AntiLockBrakeSystem $c) {
               this.baseAddress = $c.getBase().resolve("FrontBrakeDiscSize/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$AntiLockBrakeSystem$AntiLockBrakeSystemDataPoints$FrontBrakeFoundation$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class FrontBrakeFoundation$1 extends BikeDataPoint<String> {
            private final URI baseAddress;

            FrontBrakeFoundation$1(Components.AntiLockBrakeSystem $c) {
               this.baseAddress = $c.getBase().resolve("FrontBrakeFoundation/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$AntiLockBrakeSystem$AntiLockBrakeSystemDataPoints$FrontWheelCircumference$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class FrontWheelCircumference$1 extends BikeDataPoint<Double> {
            private final URI baseAddress;

            FrontWheelCircumference$1(Components.AntiLockBrakeSystem $c) {
               this.baseAddress = $c.getBase().resolve("FrontWheelCircumference/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$AntiLockBrakeSystem$AntiLockBrakeSystemDataPoints$FrontWheelSpeedSensorAssemblyTest$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "Lcom/bosch/ebike/bes3/messagebus/TestResultEnumType$TestResultEnum;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class FrontWheelSpeedSensorAssemblyTest$1 extends BikeDataPoint<TestResultEnum> {
            private final URI baseAddress;

            FrontWheelSpeedSensorAssemblyTest$1(Components.AntiLockBrakeSystem $c) {
               this.baseAddress = $c.getBase().resolve("FrontWheelSpeedSensorAssemblyTest/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$AntiLockBrakeSystem$AntiLockBrakeSystemDataPoints$IsTwoChannelSystem$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class IsTwoChannelSystem$1 extends BikeDataPoint<Boolean> {
            private final URI baseAddress;

            IsTwoChannelSystem$1(Components.AntiLockBrakeSystem $c) {
               this.baseAddress = $c.getBase().resolve("IsTwoChannelSystem/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$AntiLockBrakeSystem$AntiLockBrakeSystemDataPoints$NumberOfSoftwareUpdates$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class NumberOfSoftwareUpdates$1 extends BikeDataPoint<Integer> {
            private final URI baseAddress;

            NumberOfSoftwareUpdates$1(Components.AntiLockBrakeSystem $c) {
               this.baseAddress = $c.getBase().resolve("NumberOfSoftwareUpdates/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$AntiLockBrakeSystem$AntiLockBrakeSystemDataPoints$RearWheelSpeedSensorAssemblyTest$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "Lcom/bosch/ebike/bes3/messagebus/TestResultEnumType$TestResultEnum;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class RearWheelSpeedSensorAssemblyTest$1 extends BikeDataPoint<TestResultEnum> {
            private final URI baseAddress;

            RearWheelSpeedSensorAssemblyTest$1(Components.AntiLockBrakeSystem $c) {
               this.baseAddress = $c.getBase().resolve("RearWheelSpeedSensorAssemblyTest/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$AntiLockBrakeSystem$AntiLockBrakeSystemDataPoints$SignalLampControl$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "Lcom/bosch/ebike/bes3/messagebus/SignalLampControl;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class SignalLampControl$1 extends BikeDataPoint<SignalLampControl> {
            private final URI baseAddress;

            SignalLampControl$1(Components.AntiLockBrakeSystem $c) {
               this.baseAddress = $c.getBase().resolve("SignalLampControl/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001d\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u001d\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\t\u00a8\u0006\u000e",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$AntiLockBrakeSystem$AntiLockBrakeSystemMethods;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentMethods;",
               "c",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$AntiLockBrakeSystem;",
               "(Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$AntiLockBrakeSystem;)V",
               "ResetWheelSpeedSensorAssemblyTestResult",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeMethod;",
               "",
               "getResetWheelSpeedSensorAssemblyTestResult",
               "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeMethod;",
               "TriggerFrontWheelSpeedSensorAssemblyTest",
               "getTriggerFrontWheelSpeedSensorAssemblyTest",
               "TriggerRearWheelSpeedSensorAssemblyTest",
               "getTriggerRearWheelSpeedSensorAssemblyTest",
               "domain-framework"
         }
      )
      public static final class AntiLockBrakeSystemMethods extends ComponentMethods {
         @NotNull
         private final BikeMethod<Unit, Unit> TriggerFrontWheelSpeedSensorAssemblyTest;
         @NotNull
         private final BikeMethod<Unit, Unit> TriggerRearWheelSpeedSensorAssemblyTest;
         @NotNull
         private final BikeMethod<Unit, Unit> ResetWheelSpeedSensorAssemblyTestResult;

         public AntiLockBrakeSystemMethods(@NotNull Components.AntiLockBrakeSystem c) {
            super(c);
            Intrinsics.checkNotNullParameter(c, "c");
            this.TriggerFrontWheelSpeedSensorAssemblyTest = new Components.AntiLockBrakeSystem.AntiLockBrakeSystemMethods.TriggerFrontWheelSpeedSensorAssemblyTest$1(
               c
            );
            this.TriggerRearWheelSpeedSensorAssemblyTest = new Components.AntiLockBrakeSystem.AntiLockBrakeSystemMethods.TriggerRearWheelSpeedSensorAssemblyTest$1(
               c
            );
            this.ResetWheelSpeedSensorAssemblyTestResult = new Components.AntiLockBrakeSystem.AntiLockBrakeSystemMethods.ResetWheelSpeedSensorAssemblyTestResult$1(
               c
            );
         }

         @NotNull
         public final BikeMethod<Unit, Unit> getTriggerFrontWheelSpeedSensorAssemblyTest() {
            return this.TriggerFrontWheelSpeedSensorAssemblyTest;
         }

         @NotNull
         public final BikeMethod<Unit, Unit> getTriggerRearWheelSpeedSensorAssemblyTest() {
            return this.TriggerRearWheelSpeedSensorAssemblyTest;
         }

         @NotNull
         public final BikeMethod<Unit, Unit> getResetWheelSpeedSensorAssemblyTestResult() {
            return this.ResetWheelSpeedSensorAssemblyTestResult;
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$AntiLockBrakeSystem$AntiLockBrakeSystemMethods$ResetWheelSpeedSensorAssemblyTestResult$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeMethod;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class ResetWheelSpeedSensorAssemblyTestResult$1 extends BikeMethod<Unit, Unit> {
            private final URI baseAddress;

            ResetWheelSpeedSensorAssemblyTestResult$1(Components.AntiLockBrakeSystem $c) {
               this.baseAddress = $c.getBase().resolve("ResetWheelSpeedSensorAssemblyTestResult/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$AntiLockBrakeSystem$AntiLockBrakeSystemMethods$TriggerFrontWheelSpeedSensorAssemblyTest$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeMethod;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class TriggerFrontWheelSpeedSensorAssemblyTest$1 extends BikeMethod<Unit, Unit> {
            private final URI baseAddress;

            TriggerFrontWheelSpeedSensorAssemblyTest$1(Components.AntiLockBrakeSystem $c) {
               this.baseAddress = $c.getBase().resolve("TriggerFrontWheelSpeedSensorAssemblyTest/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$AntiLockBrakeSystem$AntiLockBrakeSystemMethods$TriggerRearWheelSpeedSensorAssemblyTest$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeMethod;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class TriggerRearWheelSpeedSensorAssemblyTest$1 extends BikeMethod<Unit, Unit> {
            private final URI baseAddress;

            TriggerRearWheelSpeedSensorAssemblyTest$1(Components.AntiLockBrakeSystem $c) {
               this.baseAddress = $c.getBase().resolve("TriggerRearWheelSpeedSensorAssemblyTest/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n\u00a2\u0006\u0002\b\u0002",
         d2 = {
               "<anonymous>",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$AntiLockBrakeSystem$AntiLockBrakeSystemDataPoints;",
               "invoke"
         }
      )
      static final class DataPoints$2
         extends Lambda<Components.AntiLockBrakeSystem.AntiLockBrakeSystemDataPoints>
         implements Function0<Components.AntiLockBrakeSystem.AntiLockBrakeSystemDataPoints> {
         public static final Components.AntiLockBrakeSystem.DataPoints$2 INSTANCE = new Components.AntiLockBrakeSystem.DataPoints$2();

         DataPoints$2() {
            super(0);
         }

         @NotNull
         public final Components.AntiLockBrakeSystem.AntiLockBrakeSystemDataPoints invoke() {
            return new Components.AntiLockBrakeSystem.AntiLockBrakeSystemDataPoints(Components.AntiLockBrakeSystem.INSTANCE);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n\u00a2\u0006\u0002\b\u0002",
         d2 = {
               "<anonymous>",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$AntiLockBrakeSystem$AntiLockBrakeSystemMethods;",
               "invoke"
         }
      )
      static final class Methods$2
         extends Lambda<Components.AntiLockBrakeSystem.AntiLockBrakeSystemMethods>
         implements Function0<Components.AntiLockBrakeSystem.AntiLockBrakeSystemMethods> {
         public static final Components.AntiLockBrakeSystem.Methods$2 INSTANCE = new Components.AntiLockBrakeSystem.Methods$2();

         Methods$2() {
            super(0);
         }

         @NotNull
         public final Components.AntiLockBrakeSystem.AntiLockBrakeSystemMethods invoke() {
            return new Components.AntiLockBrakeSystem.AntiLockBrakeSystemMethods(Components.AntiLockBrakeSystem.INSTANCE);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001:\u0001\u0013B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006R\u001b\u0010\u0007\u001a\u00020\b8VX\u0096\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\u000eX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012\u00a8\u0006\u0014",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$Battery;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Component;",
            "id",
            "",
            "base",
            "Ljava/net/URI;",
            "(ILjava/net/URI;)V",
            "DataPoints",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$Battery$BatteryDataPoints;",
            "getDataPoints",
            "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$Battery$BatteryDataPoints;",
            "DataPoints$delegate",
            "Lkotlin/Lazy;",
            "Identifier",
            "",
            "getIdentifier",
            "()Ljava/lang/String;",
            "getId",
            "()I",
            "BatteryDataPoints",
            "domain-framework"
      }
   )
   public static class Battery extends Component {
      private final int id;
      @NotNull
      private final Lazy DataPoints$delegate;
      @NotNull
      private final String Identifier;

      public Battery(int id, @NotNull URI base) {
         super(base);
         Intrinsics.checkNotNullParameter(base, "base");
         this.id = id;
         this.DataPoints$delegate = LazyKt.lazy(new Components.Battery.DataPoints$2(this));
         this.Identifier = "battery" + (this.id + 1);
      }

      public final int getId() {
         return this.id;
      }

      @NotNull
      public Components.Battery.BatteryDataPoints getDataPoints() {
         Lazy dataPointsDelegate = this.DataPoints$delegate;
         return (Components.Battery.BatteryDataPoints)dataPointsDelegate.getValue();
      }

      @NotNull
      @Override
      public String getIdentifier() {
         return this.Identifier;
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0018\n\u0002\u0010\n\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\tR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\tR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\tR\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00100\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0015\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0015\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\tR\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\tR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\tR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010\tR\u0017\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010\tR\u0017\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0015\u00a2\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0017R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020)0\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b*\u0010\tR\u0017\u0010+\u001a\b\u0012\u0004\u0012\u00020,0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b-\u0010\tR\u0017\u0010.\u001a\b\u0012\u0004\u0012\u00020,0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b/\u0010\tR\u0017\u00100\u001a\b\u0012\u0004\u0012\u00020,0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b1\u0010\tR\u0017\u00102\u001a\b\u0012\u0004\u0012\u00020,0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b3\u0010\tR\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020)0\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b5\u0010\tR\u0017\u00106\u001a\b\u0012\u0004\u0012\u00020,0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b7\u0010\tR\u0017\u00108\u001a\b\u0012\u0004\u0012\u00020,0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b9\u0010\tR\u001a\u0010:\u001a\b\u0012\u0004\u0012\u00020)0\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b;\u0010\tR\u001a\u0010<\u001a\b\u0012\u0004\u0012\u00020)0\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b=\u0010\tR\u0017\u0010>\u001a\b\u0012\u0004\u0012\u00020$0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b?\u0010\tR\u001a\u0010@\u001a\b\u0012\u0004\u0012\u00020)0\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bA\u0010\tR\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bC\u0010\tR\u0017\u0010D\u001a\b\u0012\u0004\u0012\u00020E0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\bF\u0010\t\u00a8\u0006G",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$Battery$BatteryDataPoints;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentDataPoints;",
               "c",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$Battery;",
               "(Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$Battery;)V",
               "BootloaderSoftwareVersion",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
               "Lcom/vdurmont/semver4j/Semver;",
               "getBootloaderSoftwareVersion",
               "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
               "ButtonPressed",
               "",
               "getButtonPressed",
               "ComponentLocked",
               "getComponentLocked",
               "DeliveredWhOverLifetime",
               "",
               "getDeliveredWhOverLifetime",
               "DurationInThermalProtection",
               "getDurationInThermalProtection",
               "EnableButtonTestMode",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/SettableBikeDataPoint;",
               "getEnableButtonTestMode",
               "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/SettableBikeDataPoint;",
               "EnableLedTestMode",
               "getEnableLedTestMode",
               "FeaturePropertiesRelease1",
               "Lcom/bosch/ebike/bes3/messagebus/BatteryFeaturePropertiesRelease1;",
               "getFeaturePropertiesRelease1",
               "HardwareSoftwareVersion",
               "getHardwareSoftwareVersion",
               "HardwareVersion",
               "getHardwareVersion",
               "IsSampleSoftware",
               "getIsSampleSoftware",
               "LastEndOfChargeVoltage",
               "",
               "getLastEndOfChargeVoltage",
               "LedTestPatternOn",
               "getLedTestPatternOn",
               "ManufacturingDate",
               "",
               "getManufacturingDate",
               "MaximumChargingCurrent",
               "",
               "getMaximumChargingCurrent",
               "MaximumPackTemperature",
               "getMaximumPackTemperature",
               "MinimumPackTemperature",
               "getMinimumPackTemperature",
               "NumberOfFullChargeCycles",
               "getNumberOfFullChargeCycles",
               "PartNumber",
               "getPartNumber",
               "PresentCellTemperature",
               "getPresentCellTemperature",
               "PresentCellVoltage",
               "getPresentCellVoltage",
               "ProductCode",
               "getProductCode",
               "ProductName",
               "getProductName",
               "RemainingEnergy",
               "getRemainingEnergy",
               "SerialNumber",
               "getSerialNumber",
               "SoftwareVersion",
               "getSoftwareVersion",
               "StateOfCharge",
               "",
               "getStateOfCharge",
               "domain-framework"
         }
      )
      public static class BatteryDataPoints extends ComponentDataPoints {
         @NotNull
         private final BikeDataPoint<String> ProductCode;
         @NotNull
         private final BikeDataPoint<String> ProductName;
         @NotNull
         private final BikeDataPoint<Semver> SoftwareVersion;
         @NotNull
         private final BikeDataPoint<Semver> HardwareSoftwareVersion;
         @NotNull
         private final BikeDataPoint<Semver> HardwareVersion;
         @NotNull
         private final BikeDataPoint<Semver> BootloaderSoftwareVersion;
         @NotNull
         private final BikeDataPoint<Boolean> IsSampleSoftware;
         @NotNull
         private final BikeDataPoint<String> SerialNumber;
         @NotNull
         private final BikeDataPoint<String> PartNumber;
         @NotNull
         private final BikeDataPoint<String> ManufacturingDate;
         @NotNull
         private final BikeDataPoint<Boolean> ComponentLocked;
         @NotNull
         private final BikeDataPoint<Short> StateOfCharge;
         @NotNull
         private final BikeDataPoint<Double> PresentCellTemperature;
         @NotNull
         private final BikeDataPoint<Double> PresentCellVoltage;
         @NotNull
         private final BikeDataPoint<Integer> RemainingEnergy;
         @NotNull
         private final SettableBikeDataPoint<Boolean> EnableLedTestMode;
         @NotNull
         private final SettableBikeDataPoint<Boolean> LedTestPatternOn;
         @NotNull
         private final SettableBikeDataPoint<Boolean> EnableButtonTestMode;
         @NotNull
         private final BikeDataPoint<Boolean> ButtonPressed;
         @NotNull
         private final BikeDataPoint<Long> DeliveredWhOverLifetime;
         @NotNull
         private final BikeDataPoint<Long> DurationInThermalProtection;
         @NotNull
         private final BikeDataPoint<Integer> LastEndOfChargeVoltage;
         @NotNull
         private final BikeDataPoint<Double> MaximumChargingCurrent;
         @NotNull
         private final BikeDataPoint<Double> NumberOfFullChargeCycles;
         @NotNull
         private final BikeDataPoint<Double> MaximumPackTemperature;
         @NotNull
         private final BikeDataPoint<Double> MinimumPackTemperature;
         @NotNull
         private final BikeDataPoint<BatteryFeaturePropertiesRelease1> FeaturePropertiesRelease1;

         public BatteryDataPoints(@NotNull Components.Battery c) {
            super(c);
            Intrinsics.checkNotNullParameter(c, "c");
            this.ProductCode = super.getProductCode();
            this.ProductName = super.getProductName();
            this.SoftwareVersion = super.getSoftwareVersion();
            this.HardwareSoftwareVersion = super.getHardwareSoftwareVersion();
            this.HardwareVersion = super.getHardwareVersion();
            this.BootloaderSoftwareVersion = super.getBootloaderSoftwareVersion();
            this.IsSampleSoftware = super.getIsSampleSoftware();
            this.SerialNumber = super.getSerialNumber();
            this.PartNumber = super.getPartNumber();
            this.ManufacturingDate = super.getManufacturingDate();
            this.ComponentLocked = new Components.Battery.BatteryDataPoints.ComponentLocked$1(c);
            this.StateOfCharge = new Components.Battery.BatteryDataPoints.StateOfCharge$1(c);
            this.PresentCellTemperature = new Components.Battery.BatteryDataPoints.PresentCellTemperature$1(c);
            this.PresentCellVoltage = new Components.Battery.BatteryDataPoints.PresentCellVoltage$1(c);
            this.RemainingEnergy = new Components.Battery.BatteryDataPoints.RemainingEnergy$1(c);
            this.EnableLedTestMode = new Components.Battery.BatteryDataPoints.EnableLedTestMode$1(c);
            this.LedTestPatternOn = new Components.Battery.BatteryDataPoints.LedTestPatternOn$1(c);
            this.EnableButtonTestMode = new Components.Battery.BatteryDataPoints.EnableButtonTestMode$1(c);
            this.ButtonPressed = new Components.Battery.BatteryDataPoints.ButtonPressed$1(c);
            this.DeliveredWhOverLifetime = new Components.Battery.BatteryDataPoints.DeliveredWhOverLifetime$1(c);
            this.DurationInThermalProtection = new Components.Battery.BatteryDataPoints.DurationInThermalProtection$1(c);
            this.LastEndOfChargeVoltage = new Components.Battery.BatteryDataPoints.LastEndOfChargeVoltage$1(c);
            this.MaximumChargingCurrent = new Components.Battery.BatteryDataPoints.MaximumChargingCurrent$1(c);
            this.NumberOfFullChargeCycles = new Components.Battery.BatteryDataPoints.NumberOfFullChargeCycles$1(c);
            this.MaximumPackTemperature = new Components.Battery.BatteryDataPoints.MaximumPackTemperature$1(c);
            this.MinimumPackTemperature = new Components.Battery.BatteryDataPoints.MinimumPackTemperature$1(c);
            this.FeaturePropertiesRelease1 = new Components.Battery.BatteryDataPoints.FeaturePropertiesRelease1$1(c);
         }

         @NotNull
         @Override
         public BikeDataPoint<String> getProductCode() {
            return this.ProductCode;
         }

         @NotNull
         @Override
         public BikeDataPoint<String> getProductName() {
            return this.ProductName;
         }

         @NotNull
         @Override
         public BikeDataPoint<Semver> getSoftwareVersion() {
            return this.SoftwareVersion;
         }

         @NotNull
         @Override
         public BikeDataPoint<Semver> getHardwareSoftwareVersion() {
            return this.HardwareSoftwareVersion;
         }

         @NotNull
         @Override
         public BikeDataPoint<Semver> getHardwareVersion() {
            return this.HardwareVersion;
         }

         @NotNull
         @Override
         public BikeDataPoint<Semver> getBootloaderSoftwareVersion() {
            return this.BootloaderSoftwareVersion;
         }

         @NotNull
         @Override
         public BikeDataPoint<Boolean> getIsSampleSoftware() {
            return this.IsSampleSoftware;
         }

         @NotNull
         @Override
         public BikeDataPoint<String> getSerialNumber() {
            return this.SerialNumber;
         }

         @NotNull
         @Override
         public BikeDataPoint<String> getPartNumber() {
            return this.PartNumber;
         }

         @NotNull
         @Override
         public BikeDataPoint<String> getManufacturingDate() {
            return this.ManufacturingDate;
         }

         @NotNull
         public final BikeDataPoint<Boolean> getComponentLocked() {
            return this.ComponentLocked;
         }

         @NotNull
         public final BikeDataPoint<Short> getStateOfCharge() {
            return this.StateOfCharge;
         }

         @NotNull
         public final BikeDataPoint<Double> getPresentCellTemperature() {
            return this.PresentCellTemperature;
         }

         @NotNull
         public final BikeDataPoint<Double> getPresentCellVoltage() {
            return this.PresentCellVoltage;
         }

         @NotNull
         public final BikeDataPoint<Integer> getRemainingEnergy() {
            return this.RemainingEnergy;
         }

         @NotNull
         public final SettableBikeDataPoint<Boolean> getEnableLedTestMode() {
            return this.EnableLedTestMode;
         }

         @NotNull
         public final SettableBikeDataPoint<Boolean> getLedTestPatternOn() {
            return this.LedTestPatternOn;
         }

         @NotNull
         public final SettableBikeDataPoint<Boolean> getEnableButtonTestMode() {
            return this.EnableButtonTestMode;
         }

         @NotNull
         public final BikeDataPoint<Boolean> getButtonPressed() {
            return this.ButtonPressed;
         }

         @NotNull
         public final BikeDataPoint<Long> getDeliveredWhOverLifetime() {
            return this.DeliveredWhOverLifetime;
         }

         @NotNull
         public final BikeDataPoint<Long> getDurationInThermalProtection() {
            return this.DurationInThermalProtection;
         }

         @NotNull
         public final BikeDataPoint<Integer> getLastEndOfChargeVoltage() {
            return this.LastEndOfChargeVoltage;
         }

         @NotNull
         public final BikeDataPoint<Double> getMaximumChargingCurrent() {
            return this.MaximumChargingCurrent;
         }

         @NotNull
         public final BikeDataPoint<Double> getNumberOfFullChargeCycles() {
            return this.NumberOfFullChargeCycles;
         }

         @NotNull
         public final BikeDataPoint<Double> getMaximumPackTemperature() {
            return this.MaximumPackTemperature;
         }

         @NotNull
         public final BikeDataPoint<Double> getMinimumPackTemperature() {
            return this.MinimumPackTemperature;
         }

         @NotNull
         public final BikeDataPoint<BatteryFeaturePropertiesRelease1> getFeaturePropertiesRelease1() {
            return this.FeaturePropertiesRelease1;
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$Battery$BatteryDataPoints$ButtonPressed$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class ButtonPressed$1 extends BikeDataPoint<Boolean> {
            private final URI baseAddress;

            ButtonPressed$1(Components.Battery $c) {
               this.baseAddress = $c.getBase().resolve("ButtonPressed/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$Battery$BatteryDataPoints$ComponentLocked$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class ComponentLocked$1 extends BikeDataPoint<Boolean> {
            private final URI baseAddress;

            ComponentLocked$1(Components.Battery $c) {
               this.baseAddress = $c.getBase().resolve("ComponentLocked/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$Battery$BatteryDataPoints$DeliveredWhOverLifetime$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class DeliveredWhOverLifetime$1 extends BikeDataPoint<Long> {
            private final URI baseAddress;

            DeliveredWhOverLifetime$1(Components.Battery $c) {
               this.baseAddress = $c.getBase().resolve("DeliveredWhOverLifetime/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$Battery$BatteryDataPoints$DurationInThermalProtection$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class DurationInThermalProtection$1 extends BikeDataPoint<Long> {
            private final URI baseAddress;

            DurationInThermalProtection$1(Components.Battery $c) {
               this.baseAddress = $c.getBase().resolve("DurationInThermalProtection/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$Battery$BatteryDataPoints$EnableButtonTestMode$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/SettableBikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class EnableButtonTestMode$1 extends SettableBikeDataPoint<Boolean> {
            private final URI baseAddress;

            EnableButtonTestMode$1(Components.Battery $c) {
               this.baseAddress = $c.getBase().resolve("EnableButtonTestMode/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$Battery$BatteryDataPoints$EnableLedTestMode$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/SettableBikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class EnableLedTestMode$1 extends SettableBikeDataPoint<Boolean> {
            private final URI baseAddress;

            EnableLedTestMode$1(Components.Battery $c) {
               this.baseAddress = $c.getBase().resolve("EnableLedTestMode/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$Battery$BatteryDataPoints$FeaturePropertiesRelease1$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "Lcom/bosch/ebike/bes3/messagebus/BatteryFeaturePropertiesRelease1;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class FeaturePropertiesRelease1$1 extends BikeDataPoint<BatteryFeaturePropertiesRelease1> {
            private final URI baseAddress;

            FeaturePropertiesRelease1$1(Components.Battery $c) {
               this.baseAddress = $c.getBase().resolve("FeaturePropertiesRelease1/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$Battery$BatteryDataPoints$LastEndOfChargeVoltage$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class LastEndOfChargeVoltage$1 extends BikeDataPoint<Integer> {
            private final URI baseAddress;

            LastEndOfChargeVoltage$1(Components.Battery $c) {
               this.baseAddress = $c.getBase().resolve("LastEndOfChargeVoltage/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$Battery$BatteryDataPoints$LedTestPatternOn$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/SettableBikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class LedTestPatternOn$1 extends SettableBikeDataPoint<Boolean> {
            private final URI baseAddress;

            LedTestPatternOn$1(Components.Battery $c) {
               this.baseAddress = $c.getBase().resolve("LedTestPatternOn/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$Battery$BatteryDataPoints$MaximumChargingCurrent$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class MaximumChargingCurrent$1 extends BikeDataPoint<Double> {
            private final URI baseAddress;

            MaximumChargingCurrent$1(Components.Battery $c) {
               this.baseAddress = $c.getBase().resolve("MaximumChargingCurrent/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$Battery$BatteryDataPoints$MaximumPackTemperature$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class MaximumPackTemperature$1 extends BikeDataPoint<Double> {
            private final URI baseAddress;

            MaximumPackTemperature$1(Components.Battery $c) {
               this.baseAddress = $c.getBase().resolve("MaximumPackTemperature/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$Battery$BatteryDataPoints$MinimumPackTemperature$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class MinimumPackTemperature$1 extends BikeDataPoint<Double> {
            private final URI baseAddress;

            MinimumPackTemperature$1(Components.Battery $c) {
               this.baseAddress = $c.getBase().resolve("MinimumPackTemperature/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$Battery$BatteryDataPoints$NumberOfFullChargeCycles$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class NumberOfFullChargeCycles$1 extends BikeDataPoint<Double> {
            private final URI baseAddress;

            NumberOfFullChargeCycles$1(Components.Battery $c) {
               this.baseAddress = $c.getBase().resolve("NumberOfFullChargeCycles/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$Battery$BatteryDataPoints$PresentCellTemperature$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class PresentCellTemperature$1 extends BikeDataPoint<Double> {
            private final URI baseAddress;

            PresentCellTemperature$1(Components.Battery $c) {
               this.baseAddress = $c.getBase().resolve("PresentCellTemperature/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$Battery$BatteryDataPoints$PresentCellVoltage$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class PresentCellVoltage$1 extends BikeDataPoint<Double> {
            private final URI baseAddress;

            PresentCellVoltage$1(Components.Battery $c) {
               this.baseAddress = $c.getBase().resolve("PresentCellVoltage/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$Battery$BatteryDataPoints$RemainingEnergy$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class RemainingEnergy$1 extends BikeDataPoint<Integer> {
            private final URI baseAddress;

            RemainingEnergy$1(Components.Battery $c) {
               this.baseAddress = $c.getBase().resolve("RemainingEnergy/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$Battery$BatteryDataPoints$StateOfCharge$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class StateOfCharge$1 extends BikeDataPoint<Short> {
            private final URI baseAddress;

            StateOfCharge$1(Components.Battery $c) {
               this.baseAddress = $c.getBase().resolve("StateOfCharge/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n\u00a2\u0006\u0002\b\u0002",
         d2 = {"<anonymous>", "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$Battery$BatteryDataPoints;", "invoke"}
      )
      static final class DataPoints$2 extends Lambda<Components.Battery.BatteryDataPoints> implements Function0<Components.Battery.BatteryDataPoints> {
         final Components.Battery this$0;

         DataPoints$2(Components.Battery $receiver) {
            super(0);
            this.this$0 = $receiver;
         }

         @NotNull
         public final Components.Battery.BatteryDataPoints invoke() {
            return new Components.Battery.BatteryDataPoints(this.this$0);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0001\rB\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u001b\u0010\u0003\u001a\u00020\u00048VX\u0096\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\nX\u0096D\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u000e",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$ConnectModule;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Component;",
            "()V",
            "DataPoints",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$ConnectModule$ConnectModuleSystemDataPoints;",
            "getDataPoints",
            "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$ConnectModule$ConnectModuleSystemDataPoints;",
            "DataPoints$delegate",
            "Lkotlin/Lazy;",
            "Identifier",
            "",
            "getIdentifier",
            "()Ljava/lang/String;",
            "ConnectModuleSystemDataPoints",
            "domain-framework"
      }
   )
   public static final class ConnectModule extends Component {
      @NotNull
      public static final Components.ConnectModule INSTANCE = new Components.ConnectModule();
      @NotNull
      private static final Lazy DataPoints$delegate = LazyKt.lazy(Components.ConnectModule.DataPoints$2.INSTANCE);
      @NotNull
      private static final String Identifier = "connectModule";

      private ConnectModule() {
         super(init$args$1());
      }

      // Anweisungen vor super(...) aus dem Konstruktor ausgelagert (Java erlaubt sie dort nicht)
      private static <T> T init$args$1() {
         URI connectModuleUri = Bike.INSTANCE.getMethods().getGetConnectModule();
         Intrinsics.checkNotNullExpressionValue(connectModuleUri, "Bike.Methods.GetConnectModule");
         return (T)(connectModuleUri);
      }

      @NotNull
      public Components.ConnectModule.ConnectModuleSystemDataPoints getDataPoints() {
         Lazy dataPointsDelegate = DataPoints$delegate;
         return (Components.ConnectModule.ConnectModuleSystemDataPoints)dataPointsDelegate.getValue();
      }

      @NotNull
      @Override
      public String getIdentifier() {
         return Identifier;
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\tR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\tR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\tR\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\tR\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00140\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\tR\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00140\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\tR\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\tR\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\tR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\tR\u0017\u0010\"\u001a\b\u0012\u0004\u0012\u00020 0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010\tR\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020 0\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010\tR\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020 0\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b'\u0010\tR\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020 0\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b)\u0010\tR\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020 0\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b+\u0010\tR\u0017\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b-\u0010\tR\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00140\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b/\u0010\tR\u0017\u00100\u001a\b\u0012\u0004\u0012\u0002010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b2\u0010\t\u00a8\u00063",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$ConnectModule$ConnectModuleSystemDataPoints;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentDataPoints;",
               "c",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$ConnectModule;",
               "(Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$ConnectModule;)V",
               "AlarmFeatureEnabledConfiguration",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
               "",
               "getAlarmFeatureEnabledConfiguration",
               "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
               "AlarmFeatureSettings",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/data/connectmodule/AlarmFeatureSettings;",
               "getAlarmFeatureSettings",
               "BatteryStatus",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/data/connectmodule/InternalBatteryStatus;",
               "getBatteryStatus",
               "BatteryVoltage",
               "",
               "getBatteryVoltage",
               "BootloaderSoftwareVersion",
               "Lcom/vdurmont/semver4j/Semver;",
               "getBootloaderSoftwareVersion",
               "HardwareSoftwareVersion",
               "getHardwareSoftwareVersion",
               "HardwareVersion",
               "getHardwareVersion",
               "IsSampleSoftware",
               "getIsSampleSoftware",
               "LatestGnssTimestamp",
               "",
               "getLatestGnssTimestamp",
               "ManufacturingDate",
               "",
               "getManufacturingDate",
               "ModemFirmwareVersion",
               "getModemFirmwareVersion",
               "PartNumber",
               "getPartNumber",
               "ProductCode",
               "getProductCode",
               "ProductName",
               "getProductName",
               "SerialNumber",
               "getSerialNumber",
               "ShippingMode",
               "getShippingMode",
               "SoftwareVersion",
               "getSoftwareVersion",
               "TransportationModeConfiguration",
               "Lcom/bosch/ebike/bes3/messagebus/TransportationModeConfiguration;",
               "getTransportationModeConfiguration",
               "domain-framework"
         }
      )
      public static final class ConnectModuleSystemDataPoints extends ComponentDataPoints {
         @NotNull
         private final BikeDataPoint<String> ProductCode;
         @NotNull
         private final BikeDataPoint<String> ProductName;
         @NotNull
         private final BikeDataPoint<String> SerialNumber;
         @NotNull
         private final BikeDataPoint<String> PartNumber;
         @NotNull
         private final BikeDataPoint<String> ManufacturingDate;
         @NotNull
         private final BikeDataPoint<Semver> SoftwareVersion;
         @NotNull
         private final BikeDataPoint<Semver> HardwareSoftwareVersion;
         @NotNull
         private final BikeDataPoint<Semver> HardwareVersion;
         @NotNull
         private final BikeDataPoint<Semver> BootloaderSoftwareVersion;
         @NotNull
         private final BikeDataPoint<Boolean> IsSampleSoftware;
         @NotNull
         private final BikeDataPoint<Integer> BatteryVoltage;
         @NotNull
         private final BikeDataPoint<TransportationModeConfiguration> TransportationModeConfiguration;
         @NotNull
         private final BikeDataPoint<Boolean> ShippingMode;
         @NotNull
         private final BikeDataPoint<InternalBatteryStatus> BatteryStatus;
         @NotNull
         private final BikeDataPoint<Long> LatestGnssTimestamp;
         @NotNull
         private final BikeDataPoint<Boolean> AlarmFeatureEnabledConfiguration;
         @NotNull
         private final BikeDataPoint<AlarmFeatureSettings> AlarmFeatureSettings;
         @NotNull
         private final BikeDataPoint<String> ModemFirmwareVersion;

         public ConnectModuleSystemDataPoints(@NotNull Components.ConnectModule c) {
            super(c);
            Intrinsics.checkNotNullParameter(c, "c");
            this.ProductCode = super.getProductCode();
            this.ProductName = super.getProductName();
            this.SerialNumber = super.getSerialNumber();
            this.PartNumber = super.getPartNumber();
            this.ManufacturingDate = super.getManufacturingDate();
            this.SoftwareVersion = super.getSoftwareVersion();
            this.HardwareSoftwareVersion = super.getHardwareSoftwareVersion();
            this.HardwareVersion = super.getHardwareVersion();
            this.BootloaderSoftwareVersion = super.getBootloaderSoftwareVersion();
            this.IsSampleSoftware = super.getIsSampleSoftware();
            this.BatteryVoltage = new Components.ConnectModule.ConnectModuleSystemDataPoints.BatteryVoltage$1(c);
            this.TransportationModeConfiguration = new Components.ConnectModule.ConnectModuleSystemDataPoints.TransportationModeConfiguration$1(c);
            this.ShippingMode = new Components.ConnectModule.ConnectModuleSystemDataPoints.ShippingMode$1(c);
            this.BatteryStatus = new Components.ConnectModule.ConnectModuleSystemDataPoints.BatteryStatus$1(c);
            this.LatestGnssTimestamp = new Components.ConnectModule.ConnectModuleSystemDataPoints.LatestGnssTimestamp$1(c);
            this.AlarmFeatureEnabledConfiguration = new Components.ConnectModule.ConnectModuleSystemDataPoints.AlarmFeatureEnabledConfiguration$1(c);
            this.AlarmFeatureSettings = new Components.ConnectModule.ConnectModuleSystemDataPoints.AlarmFeatureSettings$1(c);
            this.ModemFirmwareVersion = new Components.ConnectModule.ConnectModuleSystemDataPoints.ModemFirmwareVersion$1(c);
         }

         @NotNull
         @Override
         public BikeDataPoint<String> getProductCode() {
            return this.ProductCode;
         }

         @NotNull
         @Override
         public BikeDataPoint<String> getProductName() {
            return this.ProductName;
         }

         @NotNull
         @Override
         public BikeDataPoint<String> getSerialNumber() {
            return this.SerialNumber;
         }

         @NotNull
         @Override
         public BikeDataPoint<String> getPartNumber() {
            return this.PartNumber;
         }

         @NotNull
         @Override
         public BikeDataPoint<String> getManufacturingDate() {
            return this.ManufacturingDate;
         }

         @NotNull
         @Override
         public BikeDataPoint<Semver> getSoftwareVersion() {
            return this.SoftwareVersion;
         }

         @NotNull
         @Override
         public BikeDataPoint<Semver> getHardwareSoftwareVersion() {
            return this.HardwareSoftwareVersion;
         }

         @NotNull
         @Override
         public BikeDataPoint<Semver> getHardwareVersion() {
            return this.HardwareVersion;
         }

         @NotNull
         @Override
         public BikeDataPoint<Semver> getBootloaderSoftwareVersion() {
            return this.BootloaderSoftwareVersion;
         }

         @NotNull
         @Override
         public BikeDataPoint<Boolean> getIsSampleSoftware() {
            return this.IsSampleSoftware;
         }

         @NotNull
         public final BikeDataPoint<Integer> getBatteryVoltage() {
            return this.BatteryVoltage;
         }

         @NotNull
         public final BikeDataPoint<TransportationModeConfiguration> getTransportationModeConfiguration() {
            return this.TransportationModeConfiguration;
         }

         @NotNull
         public final BikeDataPoint<Boolean> getShippingMode() {
            return this.ShippingMode;
         }

         @NotNull
         public final BikeDataPoint<InternalBatteryStatus> getBatteryStatus() {
            return this.BatteryStatus;
         }

         @NotNull
         public final BikeDataPoint<Long> getLatestGnssTimestamp() {
            return this.LatestGnssTimestamp;
         }

         @NotNull
         public final BikeDataPoint<Boolean> getAlarmFeatureEnabledConfiguration() {
            return this.AlarmFeatureEnabledConfiguration;
         }

         @NotNull
         public final BikeDataPoint<AlarmFeatureSettings> getAlarmFeatureSettings() {
            return this.AlarmFeatureSettings;
         }

         @NotNull
         public final BikeDataPoint<String> getModemFirmwareVersion() {
            return this.ModemFirmwareVersion;
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$ConnectModule$ConnectModuleSystemDataPoints$AlarmFeatureEnabledConfiguration$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class AlarmFeatureEnabledConfiguration$1 extends BikeDataPoint<Boolean> {
            private final URI baseAddress;

            AlarmFeatureEnabledConfiguration$1(Components.ConnectModule $c) {
               this.baseAddress = $c.getBase().resolve("AlarmFeatureEnabledConfiguration/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$ConnectModule$ConnectModuleSystemDataPoints$AlarmFeatureSettings$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/data/connectmodule/AlarmFeatureSettings;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class AlarmFeatureSettings$1 extends BikeDataPoint<AlarmFeatureSettings> {
            private final URI baseAddress;

            AlarmFeatureSettings$1(Components.ConnectModule $c) {
               this.baseAddress = $c.getBase().resolve("AlarmFeatureSettings/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$ConnectModule$ConnectModuleSystemDataPoints$BatteryStatus$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/data/connectmodule/InternalBatteryStatus;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class BatteryStatus$1 extends BikeDataPoint<InternalBatteryStatus> {
            private final URI baseAddress;

            BatteryStatus$1(Components.ConnectModule $c) {
               this.baseAddress = $c.getBase().resolve("BatteryStatus/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$ConnectModule$ConnectModuleSystemDataPoints$BatteryVoltage$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class BatteryVoltage$1 extends BikeDataPoint<Integer> {
            private final URI baseAddress;

            BatteryVoltage$1(Components.ConnectModule $c) {
               this.baseAddress = $c.getBase().resolve("BatteryVoltage/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$ConnectModule$ConnectModuleSystemDataPoints$LatestGnssTimestamp$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class LatestGnssTimestamp$1 extends BikeDataPoint<Long> {
            private final URI baseAddress;

            LatestGnssTimestamp$1(Components.ConnectModule $c) {
               this.baseAddress = $c.getBase().resolve("LatestGnssTimestamp/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$ConnectModule$ConnectModuleSystemDataPoints$ModemFirmwareVersion$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class ModemFirmwareVersion$1 extends BikeDataPoint<String> {
            private final URI baseAddress;

            ModemFirmwareVersion$1(Components.ConnectModule $c) {
               this.baseAddress = $c.getBase().resolve("ModemFirmwareVersion/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$ConnectModule$ConnectModuleSystemDataPoints$ShippingMode$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class ShippingMode$1 extends BikeDataPoint<Boolean> {
            private final URI baseAddress;

            ShippingMode$1(Components.ConnectModule $c) {
               this.baseAddress = $c.getBase().resolve("ShippingMode/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$ConnectModule$ConnectModuleSystemDataPoints$TransportationModeConfiguration$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "Lcom/bosch/ebike/bes3/messagebus/TransportationModeConfiguration;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class TransportationModeConfiguration$1 extends BikeDataPoint<TransportationModeConfiguration> {
            private final URI baseAddress;

            TransportationModeConfiguration$1(Components.ConnectModule $c) {
               this.baseAddress = $c.getBase().resolve("TransportationModeConfiguration/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n\u00a2\u0006\u0002\b\u0002",
         d2 = {
               "<anonymous>",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$ConnectModule$ConnectModuleSystemDataPoints;",
               "invoke"
         }
      )
      static final class DataPoints$2
         extends Lambda<Components.ConnectModule.ConnectModuleSystemDataPoints>
         implements Function0<Components.ConnectModule.ConnectModuleSystemDataPoints> {
         public static final Components.ConnectModule.DataPoints$2 INSTANCE = new Components.ConnectModule.DataPoints$2();

         DataPoints$2() {
            super(0);
         }

         @NotNull
         public final Components.ConnectModule.ConnectModuleSystemDataPoints invoke() {
            return new Components.ConnectModule.ConnectModuleSystemDataPoints(Components.ConnectModule.INSTANCE);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0002\u0016\u0017B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0012\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\u0015H\u0007R\u001b\u0010\u0003\u001a\u00020\u00048VX\u0096\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\nX\u0096D\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\r\u001a\u00020\u000e8VX\u0096\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0011\u0010\b\u001a\u0004\b\u000f\u0010\u0010\u00a8\u0006\u0018",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Component;",
            "()V",
            "DataPoints",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitDataPoints;",
            "getDataPoints",
            "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitDataPoints;",
            "DataPoints$delegate",
            "Lkotlin/Lazy;",
            "Identifier",
            "",
            "getIdentifier",
            "()Ljava/lang/String;",
            "Methods",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitMethods;",
            "getMethods",
            "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitMethods;",
            "Methods$delegate",
            "createPaddedAssistModeIdentifierArray",
            "Lcom/bosch/ebike/bes3/messagebus/ArrayOf4ActiveAssistModeIdentifier;",
            "ids",
            "Ljava/util/stream/Stream;",
            "DriveUnitDataPoints",
            "DriveUnitMethods",
            "domain-framework"
      }
   )
   public static final class DriveUnit extends Component {
      @NotNull
      public static final Components.DriveUnit INSTANCE = new Components.DriveUnit();
      @NotNull
      private static final String Identifier = "driveUnit";
      @NotNull
      private static final Lazy DataPoints$delegate = LazyKt.lazy(Components.DriveUnit.DataPoints$2.INSTANCE);
      @NotNull
      private static final Lazy Methods$delegate = LazyKt.lazy(Components.DriveUnit.Methods$2.INSTANCE);

      private DriveUnit() {
         super(init$args$2());
      }

      // Anweisungen vor super(...) aus dem Konstruktor ausgelagert (Java erlaubt sie dort nicht)
      private static <T> T init$args$2() {
         URI driveUnitUri = Bike.INSTANCE.getMethods().getGetDriveUnit();
         Intrinsics.checkNotNullExpressionValue(driveUnitUri, "Bike.Methods.GetDriveUnit");
         return (T)(driveUnitUri);
      }

      @NotNull
      @Override
      public String getIdentifier() {
         return Identifier;
      }

      @JvmStatic
      @NotNull
      public static final ArrayOf4ActiveAssistModeIdentifier createPaddedAssistModeIdentifierArray(@NotNull Stream<String> ids) {
         Intrinsics.checkNotNullParameter(ids, "ids");
         Builder result = ArrayOf4ActiveAssistModeIdentifier.newBuilder()
            .addAllValue(ids.map(Components.DriveUnit::createPaddedAssistModeIdentifierArray$lambda$0).collect(Collectors.toList()));

         while (result.getValueList().size() < 4) {
            result.addValue(ConfigId.newBuilder().build());
         }

         ArrayOf4ActiveAssistModeIdentifier assistModeIdentifiers = result.build();
         Intrinsics.checkNotNullExpressionValue(assistModeIdentifiers, "result.build()");
         return assistModeIdentifiers;
      }

      @NotNull
      public Components.DriveUnit.DriveUnitDataPoints getDataPoints() {
         Lazy dataPointsDelegate = DataPoints$delegate;
         return (Components.DriveUnit.DriveUnitDataPoints)dataPointsDelegate.getValue();
      }

      @NotNull
      public Components.DriveUnit.DriveUnitMethods getMethods() {
         Lazy methodsDelegate = Methods$delegate;
         return (Components.DriveUnit.DriveUnitMethods)methodsDelegate.getValue();
      }

      private static final ConfigId createPaddedAssistModeIdentifierArray$lambda$0(String it) {
         return ConfigId.newBuilder().setValue(it).build();
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n\u00a2\u0006\u0002\b\u0002",
         d2 = {
               "<anonymous>",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitDataPoints;",
               "invoke"
         }
      )
      static final class DataPoints$2 extends Lambda<Components.DriveUnit.DriveUnitDataPoints> implements Function0<Components.DriveUnit.DriveUnitDataPoints> {
         public static final Components.DriveUnit.DataPoints$2 INSTANCE = new Components.DriveUnit.DataPoints$2();

         DataPoints$2() {
            super(0);
         }

         @NotNull
         public final Components.DriveUnit.DriveUnitDataPoints invoke() {
            return new Components.DriveUnit.DriveUnitDataPoints(Components.DriveUnit.INSTANCE);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u00c6\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u001d\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u001d\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u001d\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00140\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000fR\u001d\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00140\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u000fR\u001d\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u00070\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u000fR#\u0010\u001e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00150\u001f0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\nR#\u0010!\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020#0\u001f0\"\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010%R#\u0010&\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00150\u001f0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b'\u0010\nR\u0017\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00110\f\u00a2\u0006\b\n\u0000\u001a\u0004\b)\u0010\u000fR\u0017\u0010*\u001a\b\u0012\u0004\u0012\u00020\b0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b+\u0010\nR\u0017\u0010,\u001a\b\u0012\u0004\u0012\u00020-0\f\u00a2\u0006\b\n\u0000\u001a\u0004\b.\u0010\u000fR\u0017\u0010/\u001a\b\u0012\u0004\u0012\u0002000\f\u00a2\u0006\b\n\u0000\u001a\u0004\b1\u0010\u000fR\u0017\u00102\u001a\b\u0012\u0004\u0012\u0002030\f\u00a2\u0006\b\n\u0000\u001a\u0004\b4\u0010\u000fR\u0017\u00105\u001a\b\u0012\u0004\u0012\u00020\r0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b6\u0010\nR\u0017\u00107\u001a\b\u0012\u0004\u0012\u00020\r0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b8\u0010\nR\u0017\u00109\u001a\b\u0012\u0004\u0012\u00020:0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b;\u0010\nR\u0017\u0010<\u001a\b\u0012\u0004\u0012\u00020=0\f\u00a2\u0006\b\n\u0000\u001a\u0004\b>\u0010\u000fR\u0017\u0010?\u001a\b\u0012\u0004\u0012\u00020@0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\bA\u0010\nR\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020C0\fX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bD\u0010\u000fR\u0017\u0010E\u001a\b\u0012\u0004\u0012\u00020F0\f\u00a2\u0006\b\n\u0000\u001a\u0004\bG\u0010\u000fR\u0017\u0010H\u001a\b\u0012\u0004\u0012\u00020\r0\f\u00a2\u0006\b\n\u0000\u001a\u0004\bI\u0010\u000fR\u0017\u0010J\u001a\b\u0012\u0004\u0012\u00020\r0\f\u00a2\u0006\b\n\u0000\u001a\u0004\bK\u0010\u000fR\u0017\u0010L\u001a\b\u0012\u0004\u0012\u00020@0\f\u00a2\u0006\b\n\u0000\u001a\u0004\bM\u0010\u000fR#\u0010N\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020@\u0012\u0004\u0012\u00020@0O0\f\u00a2\u0006\b\n\u0000\u001a\u0004\bP\u0010\u000fR\u0017\u0010Q\u001a\b\u0012\u0004\u0012\u00020R0\f\u00a2\u0006\b\n\u0000\u001a\u0004\bS\u0010\u000fR\u0017\u0010T\u001a\b\u0012\u0004\u0012\u00020U0\f\u00a2\u0006\b\n\u0000\u001a\u0004\bV\u0010\u000fR\u0017\u0010W\u001a\b\u0012\u0004\u0012\u00020\r0\f\u00a2\u0006\b\n\u0000\u001a\u0004\bX\u0010\u000fR\u0017\u0010Y\u001a\b\u0012\u0004\u0012\u00020\b0\f\u00a2\u0006\b\n\u0000\u001a\u0004\bZ\u0010\u000fR\u0017\u0010[\u001a\b\u0012\u0004\u0012\u00020\\0\f\u00a2\u0006\b\n\u0000\u001a\u0004\b]\u0010\u000fR\u0017\u0010^\u001a\b\u0012\u0004\u0012\u00020#0\"\u00a2\u0006\b\n\u0000\u001a\u0004\b_\u0010%R\u0017\u0010`\u001a\b\u0012\u0004\u0012\u00020a0\f\u00a2\u0006\b\n\u0000\u001a\u0004\bb\u0010\u000fR\u001a\u0010c\u001a\b\u0012\u0004\u0012\u00020C0\fX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bd\u0010\u000fR\u001a\u0010e\u001a\b\u0012\u0004\u0012\u00020C0\fX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bf\u0010\u000fR\u0017\u0010g\u001a\b\u0012\u0004\u0012\u00020\r0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\bh\u0010\nR\u001a\u0010i\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bj\u0010\u000fR\u0017\u0010k\u001a\b\u0012\u0004\u0012\u00020\r0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\bl\u0010\nR\u001a\u0010m\u001a\b\u0012\u0004\u0012\u00020\b0\fX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bn\u0010\u000fR\u0017\u0010o\u001a\b\u0012\u0004\u0012\u00020p0\f\u00a2\u0006\b\n\u0000\u001a\u0004\bq\u0010\u000fR\u0017\u0010r\u001a\b\u0012\u0004\u0012\u00020@0\f\u00a2\u0006\b\n\u0000\u001a\u0004\bs\u0010\u000fR\u0017\u0010t\u001a\b\u0012\u0004\u0012\u00020u0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\bv\u0010\nR\u0017\u0010w\u001a\b\u0012\u0004\u0012\u00020x0\f\u00a2\u0006\b\n\u0000\u001a\u0004\by\u0010\u000fR\u0017\u0010z\u001a\b\u0012\u0004\u0012\u00020\b0\f\u00a2\u0006\b\n\u0000\u001a\u0004\b{\u0010\u000fR\u0017\u0010|\u001a\b\u0012\u0004\u0012\u00020\b0\f\u00a2\u0006\b\n\u0000\u001a\u0004\b}\u0010\u000fR\u0017\u0010~\u001a\b\u0012\u0004\u0012\u00020\b0\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u007f\u0010\u000fR\u0019\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00020\b0\f\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0081\u0001\u0010\u000fR\u0019\u0010\u0082\u0001\u001a\b\u0012\u0004\u0012\u00020\b0\f\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0083\u0001\u0010\u000fR\u001a\u0010\u0084\u0001\u001a\t\u0012\u0005\u0012\u00030\u0085\u00010\f\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0086\u0001\u0010\u000fR\u0019\u0010\u0087\u0001\u001a\b\u0012\u0004\u0012\u00020\b0\f\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0088\u0001\u0010\u000fR\u0019\u0010\u0089\u0001\u001a\b\u0012\u0004\u0012\u00020\b0\f\u00a2\u0006\t\n\u0000\u001a\u0005\b\u008a\u0001\u0010\u000fR\u001a\u0010\u008b\u0001\u001a\t\u0012\u0005\u0012\u00030\u008c\u00010\f\u00a2\u0006\t\n\u0000\u001a\u0005\b\u008d\u0001\u0010\u000fR\u001a\u0010\u008e\u0001\u001a\t\u0012\u0005\u0012\u00030\u008f\u00010\f\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0090\u0001\u0010\u000fR\u001a\u0010\u0091\u0001\u001a\t\u0012\u0005\u0012\u00030\u0092\u00010\f\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0093\u0001\u0010\u000fR\u001c\u0010\u0094\u0001\u001a\b\u0012\u0004\u0012\u00020\b0\fX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0095\u0001\u0010\u000fR\u0019\u0010\u0096\u0001\u001a\b\u0012\u0004\u0012\u00020\u00150\f\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0097\u0001\u0010\u000fR\u0019\u0010\u0098\u0001\u001a\b\u0012\u0004\u0012\u00020\u00150\f\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0099\u0001\u0010\u000fR\u0019\u0010\u009a\u0001\u001a\b\u0012\u0004\u0012\u00020\\0\f\u00a2\u0006\t\n\u0000\u001a\u0005\b\u009b\u0001\u0010\u000fR\u0019\u0010\u009c\u0001\u001a\b\u0012\u0004\u0012\u00020#0\"\u00a2\u0006\t\n\u0000\u001a\u0005\b\u009d\u0001\u0010%R\u0019\u0010\u009e\u0001\u001a\b\u0012\u0004\u0012\u00020a0\f\u00a2\u0006\t\n\u0000\u001a\u0005\b\u009f\u0001\u0010\u000fR\u001c\u0010\u00a0\u0001\u001a\b\u0012\u0004\u0012\u00020\b0\fX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00a1\u0001\u0010\u000fR\u0019\u0010\u00a2\u0001\u001a\b\u0012\u0004\u0012\u00020\b0\f\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00a3\u0001\u0010\u000fR\u001c\u0010\u00a4\u0001\u001a\b\u0012\u0004\u0012\u00020\b0\fX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00a5\u0001\u0010\u000fR\u0019\u0010\u00a6\u0001\u001a\b\u0012\u0004\u0012\u00020\r0\f\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00a7\u0001\u0010\u000fR\u0019\u0010\u00a8\u0001\u001a\b\u0012\u0004\u0012\u00020@0\f\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00a9\u0001\u0010\u000fR\u0019\u0010\u00aa\u0001\u001a\b\u0012\u0004\u0012\u00020@0\u0006\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00ab\u0001\u0010\nR\u001a\u0010\u00ac\u0001\u001a\t\u0012\u0005\u0012\u00030\u00ad\u00010\f\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00ae\u0001\u0010\u000fR\u0019\u0010\u00af\u0001\u001a\b\u0012\u0004\u0012\u00020\\0\f\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00b0\u0001\u0010\u000fR\u0019\u0010\u00b1\u0001\u001a\b\u0012\u0004\u0012\u00020#0\"\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00b2\u0001\u0010%R\u0019\u0010\u00b3\u0001\u001a\b\u0012\u0004\u0012\u00020a0\f\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00b4\u0001\u0010\u000fR\u0019\u0010\u00b5\u0001\u001a\b\u0012\u0004\u0012\u00020\r0\f\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00b6\u0001\u0010\u000fR%\u0010\u00b7\u0001\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00150\u001f0\f\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00b8\u0001\u0010\u000fR%\u0010\u00b9\u0001\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00150\u001f0\f\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00ba\u0001\u0010\u000fR\u001a\u0010\u00bb\u0001\u001a\t\u0012\u0005\u0012\u00030\u00bc\u00010\f\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00bd\u0001\u0010\u000fR\u001c\u0010\u00be\u0001\u001a\b\u0012\u0004\u0012\u00020\b0\fX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00bf\u0001\u0010\u000fR\u001c\u0010\u00c0\u0001\u001a\b\u0012\u0004\u0012\u00020C0\fX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00c1\u0001\u0010\u000fR\u001a\u0010\u00c2\u0001\u001a\t\u0012\u0005\u0012\u00030\u00c3\u00010\f\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00c4\u0001\u0010\u000fR\u001a\u0010\u00c5\u0001\u001a\t\u0012\u0005\u0012\u00030\u00c6\u00010\u0006\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00c7\u0001\u0010\nR\u001a\u0010\u00c8\u0001\u001a\t\u0012\u0005\u0012\u00030\u00c9\u00010\u0006\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00ca\u0001\u0010\nR\u001a\u0010\u00cb\u0001\u001a\t\u0012\u0005\u0012\u00030\u00cc\u00010\f\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00cd\u0001\u0010\u000fR\u001a\u0010\u00ce\u0001\u001a\t\u0012\u0005\u0012\u00030\u00cf\u00010\f\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00d0\u0001\u0010\u000fR\u001a\u0010\u00d1\u0001\u001a\t\u0012\u0005\u0012\u00030\u00d2\u00010\u0006\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00d3\u0001\u0010\nR\u001a\u0010\u00d4\u0001\u001a\t\u0012\u0005\u0012\u00030\u00d5\u00010\f\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00d6\u0001\u0010\u000f\u00a8\u0006\u00d7\u0001",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitDataPoints;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentDataPoints;",
               "c",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit;",
               "(Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit;)V",
               "ActiveAssistModes",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/SettableBikeDataPoint;",
               "",
               "",
               "getActiveAssistModes",
               "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/SettableBikeDataPoint;",
               "AddingAssistModesLocked",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
               "",
               "getAddingAssistModesLocked",
               "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
               "AssistMode",
               "",
               "getAssistMode",
               "AssistModeColors",
               "",
               "",
               "getAssistModeColors",
               "AssistModeLongNames",
               "getAssistModeLongNames",
               "AssistModeShortNames",
               "getAssistModeShortNames",
               "AssistModesInformation",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/data/IbdAssistMode;",
               "getAssistModesInformation",
               "AvailableAssistModesLower",
               "",
               "getAvailableAssistModesLower",
               "AvailableAssistModesUpdates",
               "Lcom/bosch/ebike/diagnostic/common/bus/WritableDataPoint;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/obc/VersionInfo;",
               "getAvailableAssistModesUpdates",
               "()Lcom/bosch/ebike/diagnostic/common/bus/WritableDataPoint;",
               "AvailableAssistModesUpper",
               "getAvailableAssistModesUpper",
               "AverageRiderCadence",
               "getAverageRiderCadence",
               "BatteryKeyLockNumber",
               "getBatteryKeyLockNumber",
               "BikeCategory",
               "Lcom/bosch/ebike/bes3/messagebus/BikeCategoryEnumType$BikeCategoryEnum;",
               "getBikeCategory",
               "BikeCategoryConfiguration",
               "Lcom/bosch/ebike/bes3/messagebus/BikeCategoryConfiguration;",
               "getBikeCategoryConfiguration",
               "BikeId",
               "Ljava/util/UUID;",
               "getBikeId",
               "BikeLight",
               "getBikeLight",
               "BikeLightAvailable",
               "getBikeLightAvailable",
               "BikeLightConfiguration",
               "Lcom/bosch/ebike/bes3/messagebus/BikeLightConfigurationEnumType$BikeLightConfigurationEnum;",
               "getBikeLightConfiguration",
               "BikeLightConfigurationOem",
               "Lcom/bosch/ebike/bes3/messagebus/BikeLightConfigurationOem;",
               "getBikeLightConfigurationOem",
               "BikeLightPower",
               "",
               "getBikeLightPower",
               "BootloaderSoftwareVersion",
               "Lcom/vdurmont/semver4j/Semver;",
               "getBootloaderSoftwareVersion",
               "ComponentLockConfiguration",
               "Lcom/bosch/ebike/bes3/messagebus/ComponentLockConfiguration;",
               "getComponentLockConfiguration",
               "ComponentLocked",
               "getComponentLocked",
               "ConnectModuleReady",
               "getConnectModuleReady",
               "DisplayedBikeSpeed",
               "getDisplayedBikeSpeed",
               "ExtendedBikeSpeed",
               "Lkotlin/Pair;",
               "getExtendedBikeSpeed",
               "FeaturePropertiesRelease1",
               "Lcom/bosch/ebike/bes3/messagebus/DriveUnitFeaturePropertiesRelease1;",
               "getFeaturePropertiesRelease1",
               "FeaturePropertiesRelease2",
               "Lcom/bosch/ebike/bes3/messagebus/DriveUnitFeaturePropertiesRelease2;",
               "getFeaturePropertiesRelease2",
               "FrontAntiLockBrakeSystemAssembled",
               "getFrontAntiLockBrakeSystemAssembled",
               "GearingSystem",
               "getGearingSystem",
               "GearshiftApplicationAvailable",
               "Lcom/bosch/ebike/bes3/messagebus/IdentifierAvailableApplication;",
               "getGearshiftApplicationAvailable",
               "GearshiftApplicationAvailableUpdate",
               "getGearshiftApplicationAvailableUpdate",
               "GearshiftApplicationRequired",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/data/BduApplication;",
               "getGearshiftApplicationRequired",
               "HardwareSoftwareVersion",
               "getHardwareSoftwareVersion",
               "HardwareVersion",
               "getHardwareVersion",
               "HighPowerPortActive",
               "getHighPowerPortActive",
               "IsSampleSoftware",
               "getIsSampleSoftware",
               "LowPowerPortActive",
               "getLowPowerPortActive",
               "ManufacturingDate",
               "getManufacturingDate",
               "MaximumAvailableMotorTorque",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/data/MaximumMotorTorque;",
               "getMaximumAvailableMotorTorque",
               "MaximumGearRatio",
               "getMaximumGearRatio",
               "MultiPurposePortStatus",
               "Lcom/bosch/ebike/bes3/messagebus/MultiPurposePortConfigurationEnumType$MultiPurposePortConfigurationEnum;",
               "getMultiPurposePortStatus",
               "Odometer",
               "",
               "getOdometer",
               "OemBikeId",
               "getOemBikeId",
               "OemBikeModelId",
               "getOemBikeModelId",
               "OemBrandIdentifier",
               "getOemBrandIdentifier",
               "OemBrandName",
               "getOemBrandName",
               "OemFreeTextField",
               "getOemFreeTextField",
               "OemManufacturingDate",
               "Lcom/bosch/ebike/bes3/messagebus/DateDDMMYYYY;",
               "getOemManufacturingDate",
               "OemManufacturingLine",
               "getOemManufacturingLine",
               "OemManufacturingLocation",
               "getOemManufacturingLocation",
               "OemMultiPurposePortConfiguration",
               "Lcom/bosch/ebike/bes3/messagebus/OemMultiPurposePortConfiguration;",
               "getOemMultiPurposePortConfiguration",
               "OemPortConfiguration",
               "Lcom/bosch/ebike/bes3/messagebus/OemPortConfiguration;",
               "getOemPortConfiguration",
               "OemSpeedSourceConfiguration",
               "Lcom/bosch/ebike/bes3/messagebus/OemSpeedSourceConfiguration;",
               "getOemSpeedSourceConfiguration",
               "PartNumber",
               "getPartNumber",
               "PowerOnTime",
               "getPowerOnTime",
               "PowerOnTimeWithMotorSupport",
               "getPowerOnTimeWithMotorSupport",
               "ProductApplicationAvailable",
               "getProductApplicationAvailable",
               "ProductApplicationAvailableUpdate",
               "getProductApplicationAvailableUpdate",
               "ProductApplicationRequired",
               "getProductApplicationRequired",
               "ProductCode",
               "getProductCode",
               "ProductLine",
               "getProductLine",
               "ProductName",
               "getProductName",
               "RangeExtenderReady",
               "getRangeExtenderReady",
               "RearWheelCircumferenceOem",
               "getRearWheelCircumferenceOem",
               "RearWheelCircumferenceUser",
               "getRearWheelCircumferenceUser",
               "RearWheelCircumferenceUserLimits",
               "Lcom/bosch/ebike/bes3/messagebus/RearWheelCircumferenceUserLimits;",
               "getRearWheelCircumferenceUserLimits",
               "RegioSpeedApplicationAvailable",
               "getRegioSpeedApplicationAvailable",
               "RegioSpeedApplicationAvailableUpdate",
               "getRegioSpeedApplicationAvailableUpdate",
               "RegioSpeedApplicationRequired",
               "getRegioSpeedApplicationRequired",
               "RemoveAssistMode",
               "getRemoveAssistMode",
               "RequiredAssistModesLower",
               "getRequiredAssistModesLower",
               "RequiredAssistModesUpper",
               "getRequiredAssistModesUpper",
               "RideStatistics",
               "Lcom/bosch/ebike/bes3/messagebus/RideStatistics;",
               "getRideStatistics",
               "SerialNumber",
               "getSerialNumber",
               "SoftwareVersion",
               "getSoftwareVersion",
               "SpeedManipulationStatus",
               "Lcom/bosch/ebike/bes3/messagebus/SpeedManipulationStatus;",
               "getSpeedManipulationStatus",
               "SpeedSource",
               "Lcom/bosch/ebike/bes3/messagebus/SpeedSourceConfigurationEnumType$SpeedSourceConfigurationEnum;",
               "getSpeedSource",
               "StartAssistModeConfiguration",
               "Lcom/bosch/ebike/bes3/messagebus/StartAssistModePositionEnumType$StartAssistModePositionEnum;",
               "getStartAssistModeConfiguration",
               "StartAssistModeConfigurationOem",
               "Lcom/bosch/ebike/bes3/messagebus/StartAssistModeConfigurationOem;",
               "getStartAssistModeConfigurationOem",
               "TuningDetection",
               "Lcom/bosch/ebike/bes3/messagebus/TuningDetectionInformation;",
               "getTuningDetection",
               "WalkAssistConfiguration",
               "Lcom/bosch/ebike/bes3/messagebus/WalkAssistConfiguration;",
               "getWalkAssistConfiguration",
               "WalkAssistConfigurationOem",
               "Lcom/bosch/ebike/bes3/messagebus/WalkAssistConfigurationOem;",
               "getWalkAssistConfigurationOem",
               "domain-framework"
         }
      )
      public static final class DriveUnitDataPoints extends ComponentDataPoints {
         @NotNull
         private final BikeDataPoint<String> ProductCode;
         @NotNull
         private final BikeDataPoint<String> ProductLine;
         @NotNull
         private final BikeDataPoint<String> ProductName;
         @NotNull
         private final BikeDataPoint<Semver> SoftwareVersion;
         @NotNull
         private final BikeDataPoint<Boolean> IsSampleSoftware;
         @NotNull
         private final BikeDataPoint<Semver> BootloaderSoftwareVersion;
         @NotNull
         private final BikeDataPoint<Semver> HardwareSoftwareVersion;
         @NotNull
         private final BikeDataPoint<Semver> HardwareVersion;
         @NotNull
         private final BikeDataPoint<String> SerialNumber;
         @NotNull
         private final BikeDataPoint<String> PartNumber;
         @NotNull
         private final BikeDataPoint<String> ManufacturingDate;
         @NotNull
         private final BikeDataPoint<String> OemBrandIdentifier;
         @NotNull
         private final BikeDataPoint<String> OemBrandName;
         @NotNull
         private final BikeDataPoint<String> OemBikeModelId;
         @NotNull
         private final BikeDataPoint<String> OemBikeId;
         @NotNull
         private final BikeDataPoint<String> OemManufacturingLocation;
         @NotNull
         private final BikeDataPoint<String> OemManufacturingLine;
         @NotNull
         private final BikeDataPoint<DateDDMMYYYY> OemManufacturingDate;
         @NotNull
         private final BikeDataPoint<String> OemFreeTextField;
         @NotNull
         private final BikeDataPoint<UUID> BikeId;
         @NotNull
         private final BikeDataPoint<Double> MaximumGearRatio;
         @NotNull
         private final BikeDataPoint<String> GearingSystem;
         @NotNull
         private final BikeDataPoint<StartAssistModeConfigurationOem> StartAssistModeConfigurationOem;
         @NotNull
         private final SettableBikeDataPoint<StartAssistModePositionEnum> StartAssistModeConfiguration;
         @NotNull
         private final BikeDataPoint<Double> RearWheelCircumferenceOem;
         @NotNull
         private final BikeDataPoint<RearWheelCircumferenceUserLimits> RearWheelCircumferenceUserLimits;
         @NotNull
         private final SettableBikeDataPoint<Boolean> BikeLightAvailable;
         @NotNull
         private final BikeDataPoint<BikeLightConfigurationOem> BikeLightConfigurationOem;
         @NotNull
         private final SettableBikeDataPoint<Double> RearWheelCircumferenceUser;
         @NotNull
         private final SettableBikeDataPoint<BikeLightConfigurationEnum> BikeLightConfiguration;
         @NotNull
         private final SettableBikeDataPoint<Double> BikeLightPower;
         @NotNull
         private final SettableBikeDataPoint<Boolean> BikeLight;
         @NotNull
         private final BikeDataPoint<OemPortConfiguration> OemPortConfiguration;
         @NotNull
         private final BikeDataPoint<OemMultiPurposePortConfiguration> OemMultiPurposePortConfiguration;
         @NotNull
         private final SettableBikeDataPoint<Boolean> LowPowerPortActive;
         @NotNull
         private final SettableBikeDataPoint<Boolean> HighPowerPortActive;
         @NotNull
         private final SettableBikeDataPoint<MultiPurposePortConfigurationEnum> MultiPurposePortStatus;
         @NotNull
         private final BikeDataPoint<BduApplication> ProductApplicationRequired;
         @NotNull
         private final BikeDataPoint<IdentifierAvailableApplication> ProductApplicationAvailable;
         @NotNull
         private final BikeDataPoint<BduApplication> GearshiftApplicationRequired;
         @NotNull
         private final WritableDataPoint<VersionInfo> ProductApplicationAvailableUpdate;
         @NotNull
         private final BikeDataPoint<IdentifierAvailableApplication> GearshiftApplicationAvailable;
         @NotNull
         private final WritableDataPoint<VersionInfo> GearshiftApplicationAvailableUpdate;
         @NotNull
         private final BikeDataPoint<BduApplication> RegioSpeedApplicationRequired;
         @NotNull
         private final BikeDataPoint<IdentifierAvailableApplication> RegioSpeedApplicationAvailable;
         @NotNull
         private final WritableDataPoint<VersionInfo> RegioSpeedApplicationAvailableUpdate;
         @NotNull
         private final BikeDataPoint<Map<String, Integer>> RequiredAssistModesLower;
         @NotNull
         private final BikeDataPoint<Map<String, Integer>> RequiredAssistModesUpper;
         @NotNull
         private final BikeDataPoint<Boolean> AddingAssistModesLocked;
         @NotNull
         private final BikeDataPoint<Boolean> RemoveAssistMode;
         @NotNull
         private final BikeDataPoint<OemSpeedSourceConfiguration> OemSpeedSourceConfiguration;
         @NotNull
         private final SettableBikeDataPoint<SpeedSourceConfigurationEnum> SpeedSource;
         @NotNull
         private final BikeDataPoint<BikeCategoryEnum> BikeCategory;
         @NotNull
         private final BikeDataPoint<BikeCategoryConfiguration> BikeCategoryConfiguration;
         @NotNull
         private final BikeDataPoint<WalkAssistConfigurationOem> WalkAssistConfigurationOem;
         @NotNull
         private final SettableBikeDataPoint<WalkAssistConfiguration> WalkAssistConfiguration;
         @NotNull
         private final SettableBikeDataPoint<String> BatteryKeyLockNumber;
         @NotNull
         private final SettableBikeDataPoint<Set<String>> ActiveAssistModes;
         @NotNull
         private final WritableDataPoint<Map<String, VersionInfo>> AvailableAssistModesUpdates;
         @NotNull
         private final SettableBikeDataPoint<Map<String, Integer>> AvailableAssistModesUpper;
         @NotNull
         private final SettableBikeDataPoint<Map<String, Integer>> AvailableAssistModesLower;
         @NotNull
         private final BikeDataPoint<Boolean> ConnectModuleReady;
         @NotNull
         private final BikeDataPoint<Boolean> RangeExtenderReady;
         @NotNull
         private final BikeDataPoint<MaximumMotorTorque> MaximumAvailableMotorTorque;
         @NotNull
         private final BikeDataPoint<Short> AssistMode;
         @NotNull
         private final BikeDataPoint<List<String>> AssistModeShortNames;
         @NotNull
         private final BikeDataPoint<List<String>> AssistModeLongNames;
         @NotNull
         private final BikeDataPoint<List<Integer>> AssistModeColors;
         @NotNull
         private final BikeDataPoint<Long> Odometer;
         @NotNull
         private final BikeDataPoint<Integer> PowerOnTime;
         @NotNull
         private final BikeDataPoint<Integer> PowerOnTimeWithMotorSupport;
         @NotNull
         private final BikeDataPoint<Boolean> ComponentLocked;
         @NotNull
         private final BikeDataPoint<ComponentLockConfiguration> ComponentLockConfiguration;
         @NotNull
         private final BikeDataPoint<TuningDetectionInformation> TuningDetection;
         @NotNull
         private final BikeDataPoint<Boolean> FrontAntiLockBrakeSystemAssembled;
         @NotNull
         private final BikeDataPoint<SpeedManipulationStatus> SpeedManipulationStatus;
         @NotNull
         private final BikeDataPoint<Double> DisplayedBikeSpeed;
         @NotNull
         private final BikeDataPoint<Pair<Double, Double>> ExtendedBikeSpeed;
         @NotNull
         private final BikeDataPoint<RideStatistics> RideStatistics;
         @NotNull
         private final BikeDataPoint<Short> AverageRiderCadence;
         @NotNull
         private final BikeDataPoint<Set<IbdAssistMode>> AssistModesInformation;
         @NotNull
         private final BikeDataPoint<DriveUnitFeaturePropertiesRelease1> FeaturePropertiesRelease1;
         @NotNull
         private final BikeDataPoint<DriveUnitFeaturePropertiesRelease2> FeaturePropertiesRelease2;

         public DriveUnitDataPoints(@NotNull Components.DriveUnit c) {
            super(c);
            Intrinsics.checkNotNullParameter(c, "c");
            this.ProductCode = super.getProductCode();
            this.ProductLine = new Components.DriveUnit.DriveUnitDataPoints.ProductLine$1(c);
            this.ProductName = super.getProductName();
            this.SoftwareVersion = super.getSoftwareVersion();
            this.IsSampleSoftware = super.getIsSampleSoftware();
            this.BootloaderSoftwareVersion = super.getBootloaderSoftwareVersion();
            this.HardwareSoftwareVersion = super.getHardwareSoftwareVersion();
            this.HardwareVersion = super.getHardwareVersion();
            this.SerialNumber = super.getSerialNumber();
            this.PartNumber = super.getPartNumber();
            this.ManufacturingDate = super.getManufacturingDate();
            this.OemBrandIdentifier = new Components.DriveUnit.DriveUnitDataPoints.OemBrandIdentifier$1(c);
            this.OemBrandName = new Components.DriveUnit.DriveUnitDataPoints.OemBrandName$1(c);
            this.OemBikeModelId = new Components.DriveUnit.DriveUnitDataPoints.OemBikeModelId$1(c);
            this.OemBikeId = new Components.DriveUnit.DriveUnitDataPoints.OemBikeId$1(c);
            this.OemManufacturingLocation = new Components.DriveUnit.DriveUnitDataPoints.OemManufacturingLocation$1(c);
            this.OemManufacturingLine = new Components.DriveUnit.DriveUnitDataPoints.OemManufacturingLine$1(c);
            this.OemManufacturingDate = new Components.DriveUnit.DriveUnitDataPoints.OemManufacturingDate$1(c);
            this.OemFreeTextField = new Components.DriveUnit.DriveUnitDataPoints.OemFreeTextField$1(c);
            this.BikeId = new Components.DriveUnit.DriveUnitDataPoints.BikeId$1(c);
            this.MaximumGearRatio = new Components.DriveUnit.DriveUnitDataPoints.MaximumGearRatio$1(c);
            this.GearingSystem = new Components.DriveUnit.DriveUnitDataPoints.GearingSystem$1(c);
            this.StartAssistModeConfigurationOem = new Components.DriveUnit.DriveUnitDataPoints.StartAssistModeConfigurationOem$1(c);
            this.StartAssistModeConfiguration = new Components.DriveUnit.DriveUnitDataPoints.StartAssistModeConfiguration$1(c);
            this.RearWheelCircumferenceOem = new Components.DriveUnit.DriveUnitDataPoints.RearWheelCircumferenceOem$1(c);
            this.RearWheelCircumferenceUserLimits = new Components.DriveUnit.DriveUnitDataPoints.RearWheelCircumferenceUserLimits$1(c);
            this.BikeLightAvailable = new Components.DriveUnit.DriveUnitDataPoints.BikeLightAvailable$1(c);
            this.BikeLightConfigurationOem = new Components.DriveUnit.DriveUnitDataPoints.BikeLightConfigurationOem$1(c);
            this.RearWheelCircumferenceUser = new Components.DriveUnit.DriveUnitDataPoints.RearWheelCircumferenceUser$1(c);
            this.BikeLightConfiguration = new Components.DriveUnit.DriveUnitDataPoints.BikeLightConfiguration$1(c);
            this.BikeLightPower = new Components.DriveUnit.DriveUnitDataPoints.BikeLightPower$1(c);
            this.BikeLight = new Components.DriveUnit.DriveUnitDataPoints.BikeLight$1(c);
            this.OemPortConfiguration = new Components.DriveUnit.DriveUnitDataPoints.OemPortConfiguration$1(c);
            this.OemMultiPurposePortConfiguration = new Components.DriveUnit.DriveUnitDataPoints.OemMultiPurposePortConfiguration$1(c);
            this.LowPowerPortActive = new Components.DriveUnit.DriveUnitDataPoints.LowPowerPortActive$1(c);
            this.HighPowerPortActive = new Components.DriveUnit.DriveUnitDataPoints.HighPowerPortActive$1(c);
            this.MultiPurposePortStatus = new Components.DriveUnit.DriveUnitDataPoints.MultiPurposePortStatus$1(c);
            this.ProductApplicationRequired = new Components.DriveUnit.DriveUnitDataPoints.ProductApplicationRequired$1(c);
            this.ProductApplicationAvailable = new Components.DriveUnit.DriveUnitDataPoints.ProductApplicationAvailable$1(c);
            this.GearshiftApplicationRequired = new Components.DriveUnit.DriveUnitDataPoints.GearshiftApplicationRequired$1(c);
            this.ProductApplicationAvailableUpdate = new Components.DriveUnit.DriveUnitDataPoints.ProductApplicationAvailableUpdate$1(c);
            this.GearshiftApplicationAvailable = new Components.DriveUnit.DriveUnitDataPoints.GearshiftApplicationAvailable$1(c);
            this.GearshiftApplicationAvailableUpdate = new Components.DriveUnit.DriveUnitDataPoints.GearshiftApplicationAvailableUpdate$1(c);
            this.RegioSpeedApplicationRequired = new Components.DriveUnit.DriveUnitDataPoints.RegioSpeedApplicationRequired$1(c);
            this.RegioSpeedApplicationAvailable = new Components.DriveUnit.DriveUnitDataPoints.RegioSpeedApplicationAvailable$1(c);
            this.RegioSpeedApplicationAvailableUpdate = new Components.DriveUnit.DriveUnitDataPoints.RegioSpeedApplicationAvailableUpdate$1(c);
            this.RequiredAssistModesLower = new Components.DriveUnit.DriveUnitDataPoints.RequiredAssistModesLower$1(c);
            this.RequiredAssistModesUpper = new Components.DriveUnit.DriveUnitDataPoints.RequiredAssistModesUpper$1(c);
            this.AddingAssistModesLocked = new Components.DriveUnit.DriveUnitDataPoints.AddingAssistModesLocked$1(c);
            this.RemoveAssistMode = new Components.DriveUnit.DriveUnitDataPoints.RemoveAssistMode$1(c);
            this.OemSpeedSourceConfiguration = new Components.DriveUnit.DriveUnitDataPoints.OemSpeedSourceConfiguration$1(c);
            this.SpeedSource = new Components.DriveUnit.DriveUnitDataPoints.SpeedSource$1(c);
            this.BikeCategory = new Components.DriveUnit.DriveUnitDataPoints.BikeCategory$1(c);
            this.BikeCategoryConfiguration = new Components.DriveUnit.DriveUnitDataPoints.BikeCategoryConfiguration$1(c);
            this.WalkAssistConfigurationOem = new Components.DriveUnit.DriveUnitDataPoints.WalkAssistConfigurationOem$1(c);
            this.WalkAssistConfiguration = new Components.DriveUnit.DriveUnitDataPoints.WalkAssistConfiguration$1(c);
            this.BatteryKeyLockNumber = new Components.DriveUnit.DriveUnitDataPoints.BatteryKeyLockNumber$1(c);
            this.ActiveAssistModes = new Components.DriveUnit.DriveUnitDataPoints.ActiveAssistModes$1(c);
            this.AvailableAssistModesUpdates = new Components.DriveUnit.DriveUnitDataPoints.AvailableAssistModesUpdates$1(c);
            this.AvailableAssistModesUpper = new Components.DriveUnit.DriveUnitDataPoints.AvailableAssistModesUpper$1(c);
            this.AvailableAssistModesLower = new Components.DriveUnit.DriveUnitDataPoints.AvailableAssistModesLower$1(c);
            this.ConnectModuleReady = new Components.DriveUnit.DriveUnitDataPoints.ConnectModuleReady$1(c);
            this.RangeExtenderReady = new Components.DriveUnit.DriveUnitDataPoints.RangeExtenderReady$1(c);
            this.MaximumAvailableMotorTorque = new Components.DriveUnit.DriveUnitDataPoints.MaximumAvailableMotorTorque$1(c);
            this.AssistMode = new Components.DriveUnit.DriveUnitDataPoints.AssistMode$1(c);
            this.AssistModeShortNames = new Components.DriveUnit.DriveUnitDataPoints.AssistModeShortNames$1(c);
            this.AssistModeLongNames = new Components.DriveUnit.DriveUnitDataPoints.AssistModeLongNames$1(c);
            this.AssistModeColors = new Components.DriveUnit.DriveUnitDataPoints.AssistModeColors$1(c);
            this.Odometer = new Components.DriveUnit.DriveUnitDataPoints.Odometer$1(c);
            this.PowerOnTime = new Components.DriveUnit.DriveUnitDataPoints.PowerOnTime$1(c);
            this.PowerOnTimeWithMotorSupport = new Components.DriveUnit.DriveUnitDataPoints.PowerOnTimeWithMotorSupport$1(c);
            this.ComponentLocked = new Components.DriveUnit.DriveUnitDataPoints.ComponentLocked$1(c);
            this.ComponentLockConfiguration = new Components.DriveUnit.DriveUnitDataPoints.ComponentLockConfiguration$1(c);
            this.TuningDetection = new Components.DriveUnit.DriveUnitDataPoints.TuningDetection$1(c);
            this.FrontAntiLockBrakeSystemAssembled = new Components.DriveUnit.DriveUnitDataPoints.FrontAntiLockBrakeSystemAssembled$1(c);
            this.SpeedManipulationStatus = new Components.DriveUnit.DriveUnitDataPoints.SpeedManipulationStatus$1(c);
            this.DisplayedBikeSpeed = new Components.DriveUnit.DriveUnitDataPoints.DisplayedBikeSpeed$1(c);
            this.ExtendedBikeSpeed = (BikeDataPoint)(new Components.DriveUnit.DriveUnitDataPoints.ExtendedBikeSpeed$1(c));
            this.RideStatistics = new Components.DriveUnit.DriveUnitDataPoints.RideStatistics$1(c);
            this.AverageRiderCadence = new Components.DriveUnit.DriveUnitDataPoints.AverageRiderCadence$1(c);
            this.AssistModesInformation = new Components.DriveUnit.DriveUnitDataPoints.AssistModesInformation$1(c);
            this.FeaturePropertiesRelease1 = new Components.DriveUnit.DriveUnitDataPoints.FeaturePropertiesRelease1$1(c);
            this.FeaturePropertiesRelease2 = new Components.DriveUnit.DriveUnitDataPoints.FeaturePropertiesRelease2$1(c);
         }

         @NotNull
         @Override
         public BikeDataPoint<String> getProductCode() {
            return this.ProductCode;
         }

         @NotNull
         public final BikeDataPoint<String> getProductLine() {
            return this.ProductLine;
         }

         @NotNull
         @Override
         public BikeDataPoint<String> getProductName() {
            return this.ProductName;
         }

         @NotNull
         @Override
         public BikeDataPoint<Semver> getSoftwareVersion() {
            return this.SoftwareVersion;
         }

         @NotNull
         @Override
         public BikeDataPoint<Boolean> getIsSampleSoftware() {
            return this.IsSampleSoftware;
         }

         @NotNull
         @Override
         public BikeDataPoint<Semver> getBootloaderSoftwareVersion() {
            return this.BootloaderSoftwareVersion;
         }

         @NotNull
         @Override
         public BikeDataPoint<Semver> getHardwareSoftwareVersion() {
            return this.HardwareSoftwareVersion;
         }

         @NotNull
         @Override
         public BikeDataPoint<Semver> getHardwareVersion() {
            return this.HardwareVersion;
         }

         @NotNull
         @Override
         public BikeDataPoint<String> getSerialNumber() {
            return this.SerialNumber;
         }

         @NotNull
         @Override
         public BikeDataPoint<String> getPartNumber() {
            return this.PartNumber;
         }

         @NotNull
         @Override
         public BikeDataPoint<String> getManufacturingDate() {
            return this.ManufacturingDate;
         }

         @NotNull
         public final BikeDataPoint<String> getOemBrandIdentifier() {
            return this.OemBrandIdentifier;
         }

         @NotNull
         public final BikeDataPoint<String> getOemBrandName() {
            return this.OemBrandName;
         }

         @NotNull
         public final BikeDataPoint<String> getOemBikeModelId() {
            return this.OemBikeModelId;
         }

         @NotNull
         public final BikeDataPoint<String> getOemBikeId() {
            return this.OemBikeId;
         }

         @NotNull
         public final BikeDataPoint<String> getOemManufacturingLocation() {
            return this.OemManufacturingLocation;
         }

         @NotNull
         public final BikeDataPoint<String> getOemManufacturingLine() {
            return this.OemManufacturingLine;
         }

         @NotNull
         public final BikeDataPoint<DateDDMMYYYY> getOemManufacturingDate() {
            return this.OemManufacturingDate;
         }

         @NotNull
         public final BikeDataPoint<String> getOemFreeTextField() {
            return this.OemFreeTextField;
         }

         @NotNull
         public final BikeDataPoint<UUID> getBikeId() {
            return this.BikeId;
         }

         @NotNull
         public final BikeDataPoint<Double> getMaximumGearRatio() {
            return this.MaximumGearRatio;
         }

         @NotNull
         public final BikeDataPoint<String> getGearingSystem() {
            return this.GearingSystem;
         }

         @NotNull
         public final BikeDataPoint<StartAssistModeConfigurationOem> getStartAssistModeConfigurationOem() {
            return this.StartAssistModeConfigurationOem;
         }

         @NotNull
         public final SettableBikeDataPoint<StartAssistModePositionEnum> getStartAssistModeConfiguration() {
            return this.StartAssistModeConfiguration;
         }

         @NotNull
         public final BikeDataPoint<Double> getRearWheelCircumferenceOem() {
            return this.RearWheelCircumferenceOem;
         }

         @NotNull
         public final BikeDataPoint<RearWheelCircumferenceUserLimits> getRearWheelCircumferenceUserLimits() {
            return this.RearWheelCircumferenceUserLimits;
         }

         @NotNull
         public final SettableBikeDataPoint<Boolean> getBikeLightAvailable() {
            return this.BikeLightAvailable;
         }

         @NotNull
         public final BikeDataPoint<BikeLightConfigurationOem> getBikeLightConfigurationOem() {
            return this.BikeLightConfigurationOem;
         }

         @NotNull
         public final SettableBikeDataPoint<Double> getRearWheelCircumferenceUser() {
            return this.RearWheelCircumferenceUser;
         }

         @NotNull
         public final SettableBikeDataPoint<BikeLightConfigurationEnum> getBikeLightConfiguration() {
            return this.BikeLightConfiguration;
         }

         @NotNull
         public final SettableBikeDataPoint<Double> getBikeLightPower() {
            return this.BikeLightPower;
         }

         @NotNull
         public final SettableBikeDataPoint<Boolean> getBikeLight() {
            return this.BikeLight;
         }

         @NotNull
         public final BikeDataPoint<OemPortConfiguration> getOemPortConfiguration() {
            return this.OemPortConfiguration;
         }

         @NotNull
         public final BikeDataPoint<OemMultiPurposePortConfiguration> getOemMultiPurposePortConfiguration() {
            return this.OemMultiPurposePortConfiguration;
         }

         @NotNull
         public final SettableBikeDataPoint<Boolean> getLowPowerPortActive() {
            return this.LowPowerPortActive;
         }

         @NotNull
         public final SettableBikeDataPoint<Boolean> getHighPowerPortActive() {
            return this.HighPowerPortActive;
         }

         @NotNull
         public final SettableBikeDataPoint<MultiPurposePortConfigurationEnum> getMultiPurposePortStatus() {
            return this.MultiPurposePortStatus;
         }

         @NotNull
         public final BikeDataPoint<BduApplication> getProductApplicationRequired() {
            return this.ProductApplicationRequired;
         }

         @NotNull
         public final BikeDataPoint<IdentifierAvailableApplication> getProductApplicationAvailable() {
            return this.ProductApplicationAvailable;
         }

         @NotNull
         public final BikeDataPoint<BduApplication> getGearshiftApplicationRequired() {
            return this.GearshiftApplicationRequired;
         }

         @NotNull
         public final WritableDataPoint<VersionInfo> getProductApplicationAvailableUpdate() {
            return this.ProductApplicationAvailableUpdate;
         }

         @NotNull
         public final BikeDataPoint<IdentifierAvailableApplication> getGearshiftApplicationAvailable() {
            return this.GearshiftApplicationAvailable;
         }

         @NotNull
         public final WritableDataPoint<VersionInfo> getGearshiftApplicationAvailableUpdate() {
            return this.GearshiftApplicationAvailableUpdate;
         }

         @NotNull
         public final BikeDataPoint<BduApplication> getRegioSpeedApplicationRequired() {
            return this.RegioSpeedApplicationRequired;
         }

         @NotNull
         public final BikeDataPoint<IdentifierAvailableApplication> getRegioSpeedApplicationAvailable() {
            return this.RegioSpeedApplicationAvailable;
         }

         @NotNull
         public final WritableDataPoint<VersionInfo> getRegioSpeedApplicationAvailableUpdate() {
            return this.RegioSpeedApplicationAvailableUpdate;
         }

         @NotNull
         public final BikeDataPoint<Map<String, Integer>> getRequiredAssistModesLower() {
            return this.RequiredAssistModesLower;
         }

         @NotNull
         public final BikeDataPoint<Map<String, Integer>> getRequiredAssistModesUpper() {
            return this.RequiredAssistModesUpper;
         }

         @NotNull
         public final BikeDataPoint<Boolean> getAddingAssistModesLocked() {
            return this.AddingAssistModesLocked;
         }

         @NotNull
         public final BikeDataPoint<Boolean> getRemoveAssistMode() {
            return this.RemoveAssistMode;
         }

         @NotNull
         public final BikeDataPoint<OemSpeedSourceConfiguration> getOemSpeedSourceConfiguration() {
            return this.OemSpeedSourceConfiguration;
         }

         @NotNull
         public final SettableBikeDataPoint<SpeedSourceConfigurationEnum> getSpeedSource() {
            return this.SpeedSource;
         }

         @NotNull
         public final BikeDataPoint<BikeCategoryEnum> getBikeCategory() {
            return this.BikeCategory;
         }

         @NotNull
         public final BikeDataPoint<BikeCategoryConfiguration> getBikeCategoryConfiguration() {
            return this.BikeCategoryConfiguration;
         }

         @NotNull
         public final BikeDataPoint<WalkAssistConfigurationOem> getWalkAssistConfigurationOem() {
            return this.WalkAssistConfigurationOem;
         }

         @NotNull
         public final SettableBikeDataPoint<WalkAssistConfiguration> getWalkAssistConfiguration() {
            return this.WalkAssistConfiguration;
         }

         @NotNull
         public final SettableBikeDataPoint<String> getBatteryKeyLockNumber() {
            return this.BatteryKeyLockNumber;
         }

         @NotNull
         public final SettableBikeDataPoint<Set<String>> getActiveAssistModes() {
            return this.ActiveAssistModes;
         }

         @NotNull
         public final WritableDataPoint<Map<String, VersionInfo>> getAvailableAssistModesUpdates() {
            return this.AvailableAssistModesUpdates;
         }

         @NotNull
         public final SettableBikeDataPoint<Map<String, Integer>> getAvailableAssistModesUpper() {
            return this.AvailableAssistModesUpper;
         }

         @NotNull
         public final SettableBikeDataPoint<Map<String, Integer>> getAvailableAssistModesLower() {
            return this.AvailableAssistModesLower;
         }

         @NotNull
         public final BikeDataPoint<Boolean> getConnectModuleReady() {
            return this.ConnectModuleReady;
         }

         @NotNull
         public final BikeDataPoint<Boolean> getRangeExtenderReady() {
            return this.RangeExtenderReady;
         }

         @NotNull
         public final BikeDataPoint<MaximumMotorTorque> getMaximumAvailableMotorTorque() {
            return this.MaximumAvailableMotorTorque;
         }

         @NotNull
         public final BikeDataPoint<Short> getAssistMode() {
            return this.AssistMode;
         }

         @NotNull
         public final BikeDataPoint<List<String>> getAssistModeShortNames() {
            return this.AssistModeShortNames;
         }

         @NotNull
         public final BikeDataPoint<List<String>> getAssistModeLongNames() {
            return this.AssistModeLongNames;
         }

         @NotNull
         public final BikeDataPoint<List<Integer>> getAssistModeColors() {
            return this.AssistModeColors;
         }

         @NotNull
         public final BikeDataPoint<Long> getOdometer() {
            return this.Odometer;
         }

         @NotNull
         public final BikeDataPoint<Integer> getPowerOnTime() {
            return this.PowerOnTime;
         }

         @NotNull
         public final BikeDataPoint<Integer> getPowerOnTimeWithMotorSupport() {
            return this.PowerOnTimeWithMotorSupport;
         }

         @NotNull
         public final BikeDataPoint<Boolean> getComponentLocked() {
            return this.ComponentLocked;
         }

         @NotNull
         public final BikeDataPoint<ComponentLockConfiguration> getComponentLockConfiguration() {
            return this.ComponentLockConfiguration;
         }

         @NotNull
         public final BikeDataPoint<TuningDetectionInformation> getTuningDetection() {
            return this.TuningDetection;
         }

         @NotNull
         public final BikeDataPoint<Boolean> getFrontAntiLockBrakeSystemAssembled() {
            return this.FrontAntiLockBrakeSystemAssembled;
         }

         @NotNull
         public final BikeDataPoint<SpeedManipulationStatus> getSpeedManipulationStatus() {
            return this.SpeedManipulationStatus;
         }

         @NotNull
         public final BikeDataPoint<Double> getDisplayedBikeSpeed() {
            return this.DisplayedBikeSpeed;
         }

         @NotNull
         public final BikeDataPoint<Pair<Double, Double>> getExtendedBikeSpeed() {
            return this.ExtendedBikeSpeed;
         }

         @NotNull
         public final BikeDataPoint<RideStatistics> getRideStatistics() {
            return this.RideStatistics;
         }

         @NotNull
         public final BikeDataPoint<Short> getAverageRiderCadence() {
            return this.AverageRiderCadence;
         }

         @NotNull
         public final BikeDataPoint<Set<IbdAssistMode>> getAssistModesInformation() {
            return this.AssistModesInformation;
         }

         @NotNull
         public final BikeDataPoint<DriveUnitFeaturePropertiesRelease1> getFeaturePropertiesRelease1() {
            return this.FeaturePropertiesRelease1;
         }

         @NotNull
         public final BikeDataPoint<DriveUnitFeaturePropertiesRelease2> getFeaturePropertiesRelease2() {
            return this.FeaturePropertiesRelease2;
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001R\u001c\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitDataPoints$ActiveAssistModes$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/SettableBikeDataPoint;",
                  "",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class ActiveAssistModes$1 extends SettableBikeDataPoint<Set<String>> {
            private final URI baseAddress;

            ActiveAssistModes$1(Components.DriveUnit $c) {
               this.baseAddress = $c.getBase().resolve("ActiveAssistModes/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitDataPoints$AddingAssistModesLocked$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class AddingAssistModesLocked$1 extends BikeDataPoint<Boolean> {
            private final URI baseAddress;

            AddingAssistModesLocked$1(Components.DriveUnit $c) {
               this.baseAddress = $c.getBase().resolve("AddingAssistModesLocked/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitDataPoints$AssistMode$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class AssistMode$1 extends BikeDataPoint<Short> {
            private final URI baseAddress;

            AssistMode$1(Components.DriveUnit $c) {
               this.baseAddress = $c.getBase().resolve("AssistMode/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001R\u001c\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitDataPoints$AssistModeColors$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class AssistModeColors$1 extends BikeDataPoint<List<Integer>> {
            private final URI baseAddress;

            AssistModeColors$1(Components.DriveUnit $c) {
               this.baseAddress = $c.getBase().resolve("AssistModeColors/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001R\u001c\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitDataPoints$AssistModeLongNames$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class AssistModeLongNames$1 extends BikeDataPoint<List<String>> {
            private final URI baseAddress;

            AssistModeLongNames$1(Components.DriveUnit $c) {
               this.baseAddress = $c.getBase().resolve("AssistModeLongNames/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001R\u001c\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitDataPoints$AssistModeShortNames$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class AssistModeShortNames$1 extends BikeDataPoint<List<String>> {
            private final URI baseAddress;

            AssistModeShortNames$1(Components.DriveUnit $c) {
               this.baseAddress = $c.getBase().resolve("AssistModeShortNames/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001R\u001c\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitDataPoints$AssistModesInformation$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/data/IbdAssistMode;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class AssistModesInformation$1 extends BikeDataPoint<Set<IbdAssistMode>> {
            private final URI baseAddress;

            AssistModesInformation$1(Components.DriveUnit $c) {
               this.baseAddress = $c.getBase().resolve("AssistModesInformation/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001R\u001c\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t\u00a8\u0006\n",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitDataPoints$AvailableAssistModesLower$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/SettableBikeDataPoint;",
                  "",
                  "",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class AvailableAssistModesLower$1 extends SettableBikeDataPoint<Map<String, Integer>> {
            private final URI baseAddress;

            AvailableAssistModesLower$1(Components.DriveUnit $c) {
               this.baseAddress = $c.getBase().resolve("AvailableAssistModesLower/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001R\u001c\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t\u00a8\u0006\n",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitDataPoints$AvailableAssistModesUpdates$1",
                  "Lcom/bosch/ebike/diagnostic/common/bus/WritableDataPoint;",
                  "",
                  "",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/obc/VersionInfo;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class AvailableAssistModesUpdates$1 extends WritableDataPoint<Map<String, VersionInfo>> {
            private final URI baseAddress;

            AvailableAssistModesUpdates$1(Components.DriveUnit $c) {
               this.baseAddress = $c.getBase().resolve("AvailableAssistModesUpdates/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001R\u001c\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t\u00a8\u0006\n",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitDataPoints$AvailableAssistModesUpper$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/SettableBikeDataPoint;",
                  "",
                  "",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class AvailableAssistModesUpper$1 extends SettableBikeDataPoint<Map<String, Integer>> {
            private final URI baseAddress;

            AvailableAssistModesUpper$1(Components.DriveUnit $c) {
               this.baseAddress = $c.getBase().resolve("AvailableAssistModesUpper/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitDataPoints$AverageRiderCadence$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class AverageRiderCadence$1 extends BikeDataPoint<Short> {
            private final URI baseAddress;

            AverageRiderCadence$1(Components.DriveUnit $c) {
               this.baseAddress = $c.getBase().resolve("AverageRiderCadence/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitDataPoints$BatteryKeyLockNumber$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/SettableBikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class BatteryKeyLockNumber$1 extends SettableBikeDataPoint<String> {
            private final URI baseAddress;

            BatteryKeyLockNumber$1(Components.DriveUnit $c) {
               this.baseAddress = $c.getBase().resolve("BatteryKeyLockNumber/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitDataPoints$BikeCategory$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "Lcom/bosch/ebike/bes3/messagebus/BikeCategoryEnumType$BikeCategoryEnum;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class BikeCategory$1 extends BikeDataPoint<BikeCategoryEnum> {
            private final URI baseAddress;

            BikeCategory$1(Components.DriveUnit $c) {
               this.baseAddress = $c.getBase().resolve("BikeCategory/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitDataPoints$BikeCategoryConfiguration$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "Lcom/bosch/ebike/bes3/messagebus/BikeCategoryConfiguration;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class BikeCategoryConfiguration$1 extends BikeDataPoint<BikeCategoryConfiguration> {
            private final URI baseAddress;

            BikeCategoryConfiguration$1(Components.DriveUnit $c) {
               this.baseAddress = $c.getBase().resolve("BikeCategoryConfiguration/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitDataPoints$BikeId$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "Ljava/util/UUID;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class BikeId$1 extends BikeDataPoint<UUID> {
            private final URI baseAddress;

            BikeId$1(Components.DriveUnit $c) {
               this.baseAddress = $c.getBase().resolve("BikeId/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitDataPoints$BikeLight$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/SettableBikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class BikeLight$1 extends SettableBikeDataPoint<Boolean> {
            private final URI baseAddress;

            BikeLight$1(Components.DriveUnit $c) {
               this.baseAddress = $c.getBase().resolve("BikeLight/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitDataPoints$BikeLightAvailable$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/SettableBikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class BikeLightAvailable$1 extends SettableBikeDataPoint<Boolean> {
            private final URI baseAddress;

            BikeLightAvailable$1(Components.DriveUnit $c) {
               this.baseAddress = $c.getBase().resolve("BikeLightAvailable/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitDataPoints$BikeLightConfiguration$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/SettableBikeDataPoint;",
                  "Lcom/bosch/ebike/bes3/messagebus/BikeLightConfigurationEnumType$BikeLightConfigurationEnum;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class BikeLightConfiguration$1 extends SettableBikeDataPoint<BikeLightConfigurationEnum> {
            private final URI baseAddress;

            BikeLightConfiguration$1(Components.DriveUnit $c) {
               this.baseAddress = $c.getBase().resolve("BikeLightConfiguration/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitDataPoints$BikeLightConfigurationOem$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "Lcom/bosch/ebike/bes3/messagebus/BikeLightConfigurationOem;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class BikeLightConfigurationOem$1 extends BikeDataPoint<BikeLightConfigurationOem> {
            private final URI baseAddress;

            BikeLightConfigurationOem$1(Components.DriveUnit $c) {
               this.baseAddress = $c.getBase().resolve("BikeLightConfigurationOem/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitDataPoints$BikeLightPower$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/SettableBikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class BikeLightPower$1 extends SettableBikeDataPoint<Double> {
            private final URI baseAddress;

            BikeLightPower$1(Components.DriveUnit $c) {
               this.baseAddress = $c.getBase().resolve("BikeLightPower/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitDataPoints$ComponentLockConfiguration$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "Lcom/bosch/ebike/bes3/messagebus/ComponentLockConfiguration;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class ComponentLockConfiguration$1 extends BikeDataPoint<ComponentLockConfiguration> {
            private final URI baseAddress;

            ComponentLockConfiguration$1(Components.DriveUnit $c) {
               this.baseAddress = $c.getBase().resolve("ComponentLockConfiguration/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitDataPoints$ComponentLocked$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class ComponentLocked$1 extends BikeDataPoint<Boolean> {
            private final URI baseAddress;

            ComponentLocked$1(Components.DriveUnit $c) {
               this.baseAddress = $c.getBase().resolve("ComponentLocked/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitDataPoints$ConnectModuleReady$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class ConnectModuleReady$1 extends BikeDataPoint<Boolean> {
            private final URI baseAddress;

            ConnectModuleReady$1(Components.DriveUnit $c) {
               this.baseAddress = $c.getBase().resolve("ConnectModuleReady/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitDataPoints$DisplayedBikeSpeed$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class DisplayedBikeSpeed$1 extends BikeDataPoint<Double> {
            private final URI baseAddress;

            DisplayedBikeSpeed$1(Components.DriveUnit $c) {
               this.baseAddress = $c.getBase().resolve("DisplayedBikeSpeed/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00020\u0001R\u001c\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitDataPoints$ExtendedBikeSpeed$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "Lkotlin/Pair;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class ExtendedBikeSpeed$1 extends BikeDataPoint<Pair<? extends Double, ? extends Double>> {
            private final URI baseAddress;

            ExtendedBikeSpeed$1(Components.DriveUnit $c) {
               this.baseAddress = $c.getBase().resolve("ExtendedBikeSpeed/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitDataPoints$FeaturePropertiesRelease1$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "Lcom/bosch/ebike/bes3/messagebus/DriveUnitFeaturePropertiesRelease1;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class FeaturePropertiesRelease1$1 extends BikeDataPoint<DriveUnitFeaturePropertiesRelease1> {
            private final URI baseAddress;

            FeaturePropertiesRelease1$1(Components.DriveUnit $c) {
               this.baseAddress = $c.getBase().resolve("FeaturePropertiesRelease1/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitDataPoints$FeaturePropertiesRelease2$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "Lcom/bosch/ebike/bes3/messagebus/DriveUnitFeaturePropertiesRelease2;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class FeaturePropertiesRelease2$1 extends BikeDataPoint<DriveUnitFeaturePropertiesRelease2> {
            private final URI baseAddress;

            FeaturePropertiesRelease2$1(Components.DriveUnit $c) {
               this.baseAddress = $c.getBase().resolve("FeaturePropertiesRelease2/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitDataPoints$FrontAntiLockBrakeSystemAssembled$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class FrontAntiLockBrakeSystemAssembled$1 extends BikeDataPoint<Boolean> {
            private final URI baseAddress;

            FrontAntiLockBrakeSystemAssembled$1(Components.DriveUnit $c) {
               this.baseAddress = $c.getBase().resolve("AntiLockBrakeSystemConfigured/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitDataPoints$GearingSystem$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class GearingSystem$1 extends BikeDataPoint<String> {
            private final URI baseAddress;

            GearingSystem$1(Components.DriveUnit $c) {
               this.baseAddress = $c.getBase().resolve("GearingSystem/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitDataPoints$GearshiftApplicationAvailable$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "Lcom/bosch/ebike/bes3/messagebus/IdentifierAvailableApplication;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class GearshiftApplicationAvailable$1 extends BikeDataPoint<IdentifierAvailableApplication> {
            private final URI baseAddress;

            GearshiftApplicationAvailable$1(Components.DriveUnit $c) {
               this.baseAddress = $c.getBase().resolve("GearshiftApplicationAvailable/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitDataPoints$GearshiftApplicationAvailableUpdate$1",
                  "Lcom/bosch/ebike/diagnostic/common/bus/WritableDataPoint;",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/obc/VersionInfo;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class GearshiftApplicationAvailableUpdate$1 extends WritableDataPoint<VersionInfo> {
            private final URI baseAddress;

            GearshiftApplicationAvailableUpdate$1(Components.DriveUnit $c) {
               this.baseAddress = $c.getBase().resolve("GearshiftApplicationAvailableUpdate/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitDataPoints$GearshiftApplicationRequired$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/data/BduApplication;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class GearshiftApplicationRequired$1 extends BikeDataPoint<BduApplication> {
            private final URI baseAddress;

            GearshiftApplicationRequired$1(Components.DriveUnit $c) {
               this.baseAddress = $c.getBase().resolve("GearshiftApplicationRequired/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitDataPoints$HighPowerPortActive$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/SettableBikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class HighPowerPortActive$1 extends SettableBikeDataPoint<Boolean> {
            private final URI baseAddress;

            HighPowerPortActive$1(Components.DriveUnit $c) {
               this.baseAddress = $c.getBase().resolve("HighPowerPortActive/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitDataPoints$LowPowerPortActive$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/SettableBikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class LowPowerPortActive$1 extends SettableBikeDataPoint<Boolean> {
            private final URI baseAddress;

            LowPowerPortActive$1(Components.DriveUnit $c) {
               this.baseAddress = $c.getBase().resolve("LowPowerPortActive/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitDataPoints$MaximumAvailableMotorTorque$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/data/MaximumMotorTorque;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class MaximumAvailableMotorTorque$1 extends BikeDataPoint<MaximumMotorTorque> {
            private final URI baseAddress;

            MaximumAvailableMotorTorque$1(Components.DriveUnit $c) {
               this.baseAddress = $c.getBase().resolve("MaximumAvailableMotorTorque/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitDataPoints$MaximumGearRatio$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class MaximumGearRatio$1 extends BikeDataPoint<Double> {
            private final URI baseAddress;

            MaximumGearRatio$1(Components.DriveUnit $c) {
               this.baseAddress = $c.getBase().resolve("MaximumGearRatio/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitDataPoints$MultiPurposePortStatus$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/SettableBikeDataPoint;",
                  "Lcom/bosch/ebike/bes3/messagebus/MultiPurposePortConfigurationEnumType$MultiPurposePortConfigurationEnum;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class MultiPurposePortStatus$1 extends SettableBikeDataPoint<MultiPurposePortConfigurationEnum> {
            private final URI baseAddress;

            MultiPurposePortStatus$1(Components.DriveUnit $c) {
               this.baseAddress = $c.getBase().resolve("MultiPurposePortStatus/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitDataPoints$Odometer$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class Odometer$1 extends BikeDataPoint<Long> {
            private final URI baseAddress;

            Odometer$1(Components.DriveUnit $c) {
               this.baseAddress = $c.getBase().resolve("Odometer/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitDataPoints$OemBikeId$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class OemBikeId$1 extends BikeDataPoint<String> {
            private final URI baseAddress;

            OemBikeId$1(Components.DriveUnit $c) {
               this.baseAddress = $c.getBase().resolve("OemBikeId/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitDataPoints$OemBikeModelId$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class OemBikeModelId$1 extends BikeDataPoint<String> {
            private final URI baseAddress;

            OemBikeModelId$1(Components.DriveUnit $c) {
               this.baseAddress = $c.getBase().resolve("OemBikeModelId/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitDataPoints$OemBrandIdentifier$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class OemBrandIdentifier$1 extends BikeDataPoint<String> {
            private final URI baseAddress;

            OemBrandIdentifier$1(Components.DriveUnit $c) {
               this.baseAddress = $c.getBase().resolve("OemBrandIdentifier/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitDataPoints$OemBrandName$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class OemBrandName$1 extends BikeDataPoint<String> {
            private final URI baseAddress;

            OemBrandName$1(Components.DriveUnit $c) {
               this.baseAddress = $c.getBase().resolve("OemBrandName/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitDataPoints$OemFreeTextField$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class OemFreeTextField$1 extends BikeDataPoint<String> {
            private final URI baseAddress;

            OemFreeTextField$1(Components.DriveUnit $c) {
               this.baseAddress = $c.getBase().resolve("OemFreeTextField/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitDataPoints$OemManufacturingDate$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "Lcom/bosch/ebike/bes3/messagebus/DateDDMMYYYY;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class OemManufacturingDate$1 extends BikeDataPoint<DateDDMMYYYY> {
            private final URI baseAddress;

            OemManufacturingDate$1(Components.DriveUnit $c) {
               this.baseAddress = $c.getBase().resolve("OemManufacturingDate/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitDataPoints$OemManufacturingLine$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class OemManufacturingLine$1 extends BikeDataPoint<String> {
            private final URI baseAddress;

            OemManufacturingLine$1(Components.DriveUnit $c) {
               this.baseAddress = $c.getBase().resolve("OemManufacturingLine/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitDataPoints$OemManufacturingLocation$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class OemManufacturingLocation$1 extends BikeDataPoint<String> {
            private final URI baseAddress;

            OemManufacturingLocation$1(Components.DriveUnit $c) {
               this.baseAddress = $c.getBase().resolve("OemManufacturingLocation/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitDataPoints$OemMultiPurposePortConfiguration$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "Lcom/bosch/ebike/bes3/messagebus/OemMultiPurposePortConfiguration;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class OemMultiPurposePortConfiguration$1 extends BikeDataPoint<OemMultiPurposePortConfiguration> {
            private final URI baseAddress;

            OemMultiPurposePortConfiguration$1(Components.DriveUnit $c) {
               this.baseAddress = $c.getBase().resolve("OemMultiPurposePortConfiguration/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitDataPoints$OemPortConfiguration$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "Lcom/bosch/ebike/bes3/messagebus/OemPortConfiguration;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class OemPortConfiguration$1 extends BikeDataPoint<OemPortConfiguration> {
            private final URI baseAddress;

            OemPortConfiguration$1(Components.DriveUnit $c) {
               this.baseAddress = $c.getBase().resolve("OemPortConfiguration/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitDataPoints$OemSpeedSourceConfiguration$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "Lcom/bosch/ebike/bes3/messagebus/OemSpeedSourceConfiguration;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class OemSpeedSourceConfiguration$1 extends BikeDataPoint<OemSpeedSourceConfiguration> {
            private final URI baseAddress;

            OemSpeedSourceConfiguration$1(Components.DriveUnit $c) {
               this.baseAddress = $c.getBase().resolve("OemSpeedSourceConfiguration/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitDataPoints$PowerOnTime$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class PowerOnTime$1 extends BikeDataPoint<Integer> {
            private final URI baseAddress;

            PowerOnTime$1(Components.DriveUnit $c) {
               this.baseAddress = $c.getBase().resolve("PowerOnTime/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitDataPoints$PowerOnTimeWithMotorSupport$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class PowerOnTimeWithMotorSupport$1 extends BikeDataPoint<Integer> {
            private final URI baseAddress;

            PowerOnTimeWithMotorSupport$1(Components.DriveUnit $c) {
               this.baseAddress = $c.getBase().resolve("PowerOnTimeWithMotorSupport/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitDataPoints$ProductApplicationAvailable$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "Lcom/bosch/ebike/bes3/messagebus/IdentifierAvailableApplication;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class ProductApplicationAvailable$1 extends BikeDataPoint<IdentifierAvailableApplication> {
            private final URI baseAddress;

            ProductApplicationAvailable$1(Components.DriveUnit $c) {
               this.baseAddress = $c.getBase().resolve("ProductApplicationAvailable/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitDataPoints$ProductApplicationAvailableUpdate$1",
                  "Lcom/bosch/ebike/diagnostic/common/bus/WritableDataPoint;",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/obc/VersionInfo;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class ProductApplicationAvailableUpdate$1 extends WritableDataPoint<VersionInfo> {
            private final URI baseAddress;

            ProductApplicationAvailableUpdate$1(Components.DriveUnit $c) {
               this.baseAddress = $c.getBase().resolve("ProductApplicationAvailableUpdate/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitDataPoints$ProductApplicationRequired$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/data/BduApplication;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class ProductApplicationRequired$1 extends BikeDataPoint<BduApplication> {
            private final URI baseAddress;

            ProductApplicationRequired$1(Components.DriveUnit $c) {
               this.baseAddress = $c.getBase().resolve("ProductApplicationRequired/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitDataPoints$ProductLine$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class ProductLine$1 extends BikeDataPoint<String> {
            private final URI baseAddress;

            ProductLine$1(Components.DriveUnit $c) {
               this.baseAddress = $c.getBase().resolve("ProductLine/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitDataPoints$RangeExtenderReady$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class RangeExtenderReady$1 extends BikeDataPoint<Boolean> {
            private final URI baseAddress;

            RangeExtenderReady$1(Components.DriveUnit $c) {
               this.baseAddress = $c.getBase().resolve("RangeExtenderReady/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitDataPoints$RearWheelCircumferenceOem$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class RearWheelCircumferenceOem$1 extends BikeDataPoint<Double> {
            private final URI baseAddress;

            RearWheelCircumferenceOem$1(Components.DriveUnit $c) {
               this.baseAddress = $c.getBase().resolve("RearWheelCircumferenceOem/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitDataPoints$RearWheelCircumferenceUser$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/SettableBikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class RearWheelCircumferenceUser$1 extends SettableBikeDataPoint<Double> {
            private final URI baseAddress;

            RearWheelCircumferenceUser$1(Components.DriveUnit $c) {
               this.baseAddress = $c.getBase().resolve("RearWheelCircumferenceUser/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitDataPoints$RearWheelCircumferenceUserLimits$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "Lcom/bosch/ebike/bes3/messagebus/RearWheelCircumferenceUserLimits;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class RearWheelCircumferenceUserLimits$1 extends BikeDataPoint<RearWheelCircumferenceUserLimits> {
            private final URI baseAddress;

            RearWheelCircumferenceUserLimits$1(Components.DriveUnit $c) {
               this.baseAddress = $c.getBase().resolve("RearWheelCircumferenceUserLimits/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitDataPoints$RegioSpeedApplicationAvailable$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "Lcom/bosch/ebike/bes3/messagebus/IdentifierAvailableApplication;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class RegioSpeedApplicationAvailable$1 extends BikeDataPoint<IdentifierAvailableApplication> {
            private final URI baseAddress;

            RegioSpeedApplicationAvailable$1(Components.DriveUnit $c) {
               this.baseAddress = $c.getBase().resolve("RegioSpeedApplicationAvailable/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitDataPoints$RegioSpeedApplicationAvailableUpdate$1",
                  "Lcom/bosch/ebike/diagnostic/common/bus/WritableDataPoint;",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/obc/VersionInfo;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class RegioSpeedApplicationAvailableUpdate$1 extends WritableDataPoint<VersionInfo> {
            private final URI baseAddress;

            RegioSpeedApplicationAvailableUpdate$1(Components.DriveUnit $c) {
               this.baseAddress = $c.getBase().resolve("RegioSpeedApplicationAvailableUpdate/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitDataPoints$RegioSpeedApplicationRequired$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/data/BduApplication;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class RegioSpeedApplicationRequired$1 extends BikeDataPoint<BduApplication> {
            private final URI baseAddress;

            RegioSpeedApplicationRequired$1(Components.DriveUnit $c) {
               this.baseAddress = $c.getBase().resolve("RegioSpeedApplicationRequired/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitDataPoints$RemoveAssistMode$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class RemoveAssistMode$1 extends BikeDataPoint<Boolean> {
            private final URI baseAddress;

            RemoveAssistMode$1(Components.DriveUnit $c) {
               this.baseAddress = $c.getBase().resolve("RemoveAssistMode/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001R\u001c\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t\u00a8\u0006\n",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitDataPoints$RequiredAssistModesLower$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "",
                  "",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class RequiredAssistModesLower$1 extends BikeDataPoint<Map<String, Integer>> {
            private final URI baseAddress;

            RequiredAssistModesLower$1(Components.DriveUnit $c) {
               this.baseAddress = $c.getBase().resolve("RequiredAssistModesLower/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001R\u001c\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t\u00a8\u0006\n",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitDataPoints$RequiredAssistModesUpper$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "",
                  "",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class RequiredAssistModesUpper$1 extends BikeDataPoint<Map<String, Integer>> {
            private final URI baseAddress;

            RequiredAssistModesUpper$1(Components.DriveUnit $c) {
               this.baseAddress = $c.getBase().resolve("RequiredAssistModesUpper/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitDataPoints$RideStatistics$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "Lcom/bosch/ebike/bes3/messagebus/RideStatistics;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class RideStatistics$1 extends BikeDataPoint<RideStatistics> {
            private final URI baseAddress;

            RideStatistics$1(Components.DriveUnit $c) {
               this.baseAddress = $c.getBase().resolve("RideStatistics/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitDataPoints$SpeedManipulationStatus$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "Lcom/bosch/ebike/bes3/messagebus/SpeedManipulationStatus;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class SpeedManipulationStatus$1 extends BikeDataPoint<SpeedManipulationStatus> {
            private final URI baseAddress;

            SpeedManipulationStatus$1(Components.DriveUnit $c) {
               this.baseAddress = $c.getBase().resolve("SpeedManipulationStatus/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitDataPoints$SpeedSource$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/SettableBikeDataPoint;",
                  "Lcom/bosch/ebike/bes3/messagebus/SpeedSourceConfigurationEnumType$SpeedSourceConfigurationEnum;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class SpeedSource$1 extends SettableBikeDataPoint<SpeedSourceConfigurationEnum> {
            private final URI baseAddress;

            SpeedSource$1(Components.DriveUnit $c) {
               this.baseAddress = $c.getBase().resolve("SpeedSource/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitDataPoints$StartAssistModeConfiguration$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/SettableBikeDataPoint;",
                  "Lcom/bosch/ebike/bes3/messagebus/StartAssistModePositionEnumType$StartAssistModePositionEnum;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class StartAssistModeConfiguration$1 extends SettableBikeDataPoint<StartAssistModePositionEnum> {
            private final URI baseAddress;

            StartAssistModeConfiguration$1(Components.DriveUnit $c) {
               this.baseAddress = $c.getBase().resolve("StartAssistModeConfiguration/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitDataPoints$StartAssistModeConfigurationOem$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "Lcom/bosch/ebike/bes3/messagebus/StartAssistModeConfigurationOem;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class StartAssistModeConfigurationOem$1 extends BikeDataPoint<StartAssistModeConfigurationOem> {
            private final URI baseAddress;

            StartAssistModeConfigurationOem$1(Components.DriveUnit $c) {
               this.baseAddress = $c.getBase().resolve("StartAssistModeConfigurationOem/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitDataPoints$TuningDetection$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "Lcom/bosch/ebike/bes3/messagebus/TuningDetectionInformation;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class TuningDetection$1 extends BikeDataPoint<TuningDetectionInformation> {
            private final URI baseAddress;

            TuningDetection$1(Components.DriveUnit $c) {
               this.baseAddress = $c.getBase().resolve("TuningDetection/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitDataPoints$WalkAssistConfiguration$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/SettableBikeDataPoint;",
                  "Lcom/bosch/ebike/bes3/messagebus/WalkAssistConfiguration;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class WalkAssistConfiguration$1 extends SettableBikeDataPoint<WalkAssistConfiguration> {
            private final URI baseAddress;

            WalkAssistConfiguration$1(Components.DriveUnit $c) {
               this.baseAddress = $c.getBase().resolve("WalkAssistConfiguration/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitDataPoints$WalkAssistConfigurationOem$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "Lcom/bosch/ebike/bes3/messagebus/WalkAssistConfigurationOem;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class WalkAssistConfigurationOem$1 extends BikeDataPoint<WalkAssistConfigurationOem> {
            private final URI baseAddress;

            WalkAssistConfigurationOem$1(Components.DriveUnit $c) {
               this.baseAddress = $c.getBase().resolve("WalkAssistConfigurationOem/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001d\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\f0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u001d\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00150\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\nR\u001d\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00180\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\nR\u001d\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u001b0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\nR\u001d\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u001e0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\nR\u001d\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u001b0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\nR\u001d\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010\nR\u001d\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\b0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010\nR\u001d\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\b0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b'\u0010\nR\u001d\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b)\u0010\nR\u001d\u0010*\u001a\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020\b0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b,\u0010\n\u00a8\u0006-",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitMethods;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentMethods;",
               "c",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit;",
               "(Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit;)V",
               "AssistModeIsOemAdjustable",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeMethod;",
               "Lcom/bosch/ebike/bes3/messagebus/ConfigId;",
               "",
               "getAssistModeIsOemAdjustable",
               "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeMethod;",
               "AssistModeStrength",
               "",
               "getAssistModeStrength",
               "GetApplications",
               "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
               "",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/BduApplications;",
               "getGetApplications",
               "()Lcom/bosch/ebike/diagnostic/common/bus/Method;",
               "GetAssistModeInformation",
               "Lcom/bosch/ebike/bes3/messagebus/AssistModeInformationNullable;",
               "getGetAssistModeInformation",
               "GetAssistModeStatistics",
               "Lcom/bosch/ebike/bes3/messagebus/AssistModeStatisticsNullable;",
               "getGetAssistModeStatistics",
               "ReadUdamDefaultValues",
               "Lcom/bosch/ebike/bes3/messagebus/UdamParams;",
               "getReadUdamDefaultValues",
               "ReadUdamLimits",
               "Lcom/bosch/ebike/bes3/messagebus/UdamLimits;",
               "getReadUdamLimits",
               "ReadUdamValues",
               "getReadUdamValues",
               "RemoveAssistMode",
               "getRemoveAssistMode",
               "ResetRangeCalculation",
               "getResetRangeCalculation",
               "ResetRideStatistics",
               "getResetRideStatistics",
               "ResetUdamValues",
               "getResetUdamValues",
               "SetUdamValuesParameters",
               "Lcom/bosch/ebike/bes3/messagebus/SetUdamValuesParameters;",
               "getSetUdamValuesParameters",
               "domain-framework"
         }
      )
      public static final class DriveUnitMethods extends ComponentMethods {
         @NotNull
         private final BikeMethod<ConfigId, Boolean> RemoveAssistMode;
         @NotNull
         private final BikeMethod<Unit, Boolean> ResetRideStatistics;
         @NotNull
         private final BikeMethod<SetUdamValuesParameters, Boolean> SetUdamValuesParameters;
         @NotNull
         private final BikeMethod<ConfigId, Boolean> ResetUdamValues;
         @NotNull
         private final BikeMethod<Unit, Boolean> ResetRangeCalculation;
         @NotNull
         private final BikeMethod<ConfigId, AssistModeInformationNullable> GetAssistModeInformation;
         @NotNull
         private final BikeMethod<ConfigId, AssistModeStatisticsNullable> GetAssistModeStatistics;
         @NotNull
         private final BikeMethod<ConfigId, Integer> AssistModeStrength;
         @NotNull
         private final BikeMethod<ConfigId, Boolean> AssistModeIsOemAdjustable;
         @NotNull
         private final BikeMethod<ConfigId, UdamParams> ReadUdamValues;
         @NotNull
         private final BikeMethod<ConfigId, UdamParams> ReadUdamDefaultValues;
         @NotNull
         private final BikeMethod<ConfigId, UdamLimits> ReadUdamLimits;
         @NotNull
         private final Method<Unit, BduApplications> GetApplications;

         public DriveUnitMethods(@NotNull Components.DriveUnit c) {
            super(c);
            Intrinsics.checkNotNullParameter(c, "c");
            this.RemoveAssistMode = new Components.DriveUnit.DriveUnitMethods.RemoveAssistMode$1(c);
            this.ResetRideStatistics = new Components.DriveUnit.DriveUnitMethods.ResetRideStatistics$1(c);
            this.SetUdamValuesParameters = new Components.DriveUnit.DriveUnitMethods.SetUdamValuesParameters$1(c);
            this.ResetUdamValues = new Components.DriveUnit.DriveUnitMethods.ResetUdamValues$1(c);
            this.ResetRangeCalculation = new Components.DriveUnit.DriveUnitMethods.ResetRangeCalculation$1(c);
            this.GetAssistModeInformation = new Components.DriveUnit.DriveUnitMethods.GetAssistModeInformation$1(c);
            this.GetAssistModeStatistics = new Components.DriveUnit.DriveUnitMethods.GetAssistModeStatistics$1(c);
            this.AssistModeStrength = new Components.DriveUnit.DriveUnitMethods.AssistModeStrength$1(c);
            this.AssistModeIsOemAdjustable = new Components.DriveUnit.DriveUnitMethods.AssistModeIsOemAdjustable$1(c);
            this.ReadUdamValues = new Components.DriveUnit.DriveUnitMethods.ReadUdamValues$1(c);
            this.ReadUdamDefaultValues = new Components.DriveUnit.DriveUnitMethods.ReadUdamDefaultValues$1(c);
            this.ReadUdamLimits = new Components.DriveUnit.DriveUnitMethods.ReadUdamLimits$1(c);
            this.GetApplications = new Components.DriveUnit.DriveUnitMethods.GetApplications$1(c);
         }

         @NotNull
         public final BikeMethod<ConfigId, Boolean> getRemoveAssistMode() {
            return this.RemoveAssistMode;
         }

         @NotNull
         public final BikeMethod<Unit, Boolean> getResetRideStatistics() {
            return this.ResetRideStatistics;
         }

         @NotNull
         public final BikeMethod<SetUdamValuesParameters, Boolean> getSetUdamValuesParameters() {
            return this.SetUdamValuesParameters;
         }

         @NotNull
         public final BikeMethod<ConfigId, Boolean> getResetUdamValues() {
            return this.ResetUdamValues;
         }

         @NotNull
         public final BikeMethod<Unit, Boolean> getResetRangeCalculation() {
            return this.ResetRangeCalculation;
         }

         @NotNull
         public final BikeMethod<ConfigId, AssistModeInformationNullable> getGetAssistModeInformation() {
            return this.GetAssistModeInformation;
         }

         @NotNull
         public final BikeMethod<ConfigId, AssistModeStatisticsNullable> getGetAssistModeStatistics() {
            return this.GetAssistModeStatistics;
         }

         @NotNull
         public final BikeMethod<ConfigId, Integer> getAssistModeStrength() {
            return this.AssistModeStrength;
         }

         @NotNull
         public final BikeMethod<ConfigId, Boolean> getAssistModeIsOemAdjustable() {
            return this.AssistModeIsOemAdjustable;
         }

         @NotNull
         public final BikeMethod<ConfigId, UdamParams> getReadUdamValues() {
            return this.ReadUdamValues;
         }

         @NotNull
         public final BikeMethod<ConfigId, UdamParams> getReadUdamDefaultValues() {
            return this.ReadUdamDefaultValues;
         }

         @NotNull
         public final BikeMethod<ConfigId, UdamLimits> getReadUdamLimits() {
            return this.ReadUdamLimits;
         }

         @NotNull
         public final Method<Unit, BduApplications> getGetApplications() {
            return this.GetApplications;
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001R\u001c\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitMethods$AssistModeIsOemAdjustable$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeMethod;",
                  "Lcom/bosch/ebike/bes3/messagebus/ConfigId;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class AssistModeIsOemAdjustable$1 extends BikeMethod<ConfigId, Boolean> {
            private final URI baseAddress;

            AssistModeIsOemAdjustable$1(Components.DriveUnit $c) {
               this.baseAddress = $c.getBase().resolve("AssistModeIsOemAdjustable/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001R\u001c\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitMethods$AssistModeStrength$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeMethod;",
                  "Lcom/bosch/ebike/bes3/messagebus/ConfigId;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class AssistModeStrength$1 extends BikeMethod<ConfigId, Integer> {
            private final URI baseAddress;

            AssistModeStrength$1(Components.DriveUnit $c) {
               this.baseAddress = $c.getBase().resolve("AssistModeStrength/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001R\u001c\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitMethods$GetApplications$1",
                  "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
                  "",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/BduApplications;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class GetApplications$1 extends Method<Unit, BduApplications> {
            private final URI baseAddress;

            GetApplications$1(Components.DriveUnit $c) {
               this.baseAddress = $c.getBase().resolve("GetApplications/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001R\u001c\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitMethods$GetAssistModeInformation$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeMethod;",
                  "Lcom/bosch/ebike/bes3/messagebus/ConfigId;",
                  "Lcom/bosch/ebike/bes3/messagebus/AssistModeInformationNullable;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class GetAssistModeInformation$1 extends BikeMethod<ConfigId, AssistModeInformationNullable> {
            private final URI baseAddress;

            GetAssistModeInformation$1(Components.DriveUnit $c) {
               this.baseAddress = $c.getBase().resolve("GetAssistModeInformation/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001R\u001c\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitMethods$GetAssistModeStatistics$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeMethod;",
                  "Lcom/bosch/ebike/bes3/messagebus/ConfigId;",
                  "Lcom/bosch/ebike/bes3/messagebus/AssistModeStatisticsNullable;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class GetAssistModeStatistics$1 extends BikeMethod<ConfigId, AssistModeStatisticsNullable> {
            private final URI baseAddress;

            GetAssistModeStatistics$1(Components.DriveUnit $c) {
               this.baseAddress = $c.getBase().resolve("GetAssistModeStatistics/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001R\u001c\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitMethods$ReadUdamDefaultValues$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeMethod;",
                  "Lcom/bosch/ebike/bes3/messagebus/ConfigId;",
                  "Lcom/bosch/ebike/bes3/messagebus/UdamParams;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class ReadUdamDefaultValues$1 extends BikeMethod<ConfigId, UdamParams> {
            private final URI baseAddress;

            ReadUdamDefaultValues$1(Components.DriveUnit $c) {
               this.baseAddress = $c.getBase().resolve("ReadUdamDefaultValues/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001R\u001c\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitMethods$ReadUdamLimits$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeMethod;",
                  "Lcom/bosch/ebike/bes3/messagebus/ConfigId;",
                  "Lcom/bosch/ebike/bes3/messagebus/UdamLimits;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class ReadUdamLimits$1 extends BikeMethod<ConfigId, UdamLimits> {
            private final URI baseAddress;

            ReadUdamLimits$1(Components.DriveUnit $c) {
               this.baseAddress = $c.getBase().resolve("ReadUdamLimits/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001R\u001c\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitMethods$ReadUdamValues$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeMethod;",
                  "Lcom/bosch/ebike/bes3/messagebus/ConfigId;",
                  "Lcom/bosch/ebike/bes3/messagebus/UdamParams;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class ReadUdamValues$1 extends BikeMethod<ConfigId, UdamParams> {
            private final URI baseAddress;

            ReadUdamValues$1(Components.DriveUnit $c) {
               this.baseAddress = $c.getBase().resolve("ReadUdamValues/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001R\u001c\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitMethods$RemoveAssistMode$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeMethod;",
                  "Lcom/bosch/ebike/bes3/messagebus/ConfigId;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class RemoveAssistMode$1 extends BikeMethod<ConfigId, Boolean> {
            private final URI baseAddress;

            RemoveAssistMode$1(Components.DriveUnit $c) {
               this.baseAddress = $c.getBase().resolve("RemoveAssistMode/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001R\u001c\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitMethods$ResetRangeCalculation$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeMethod;",
                  "",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class ResetRangeCalculation$1 extends BikeMethod<Unit, Boolean> {
            private final URI baseAddress;

            ResetRangeCalculation$1(Components.DriveUnit $c) {
               this.baseAddress = $c.getBase().resolve("ResetRangeCalculation/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001R\u001c\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitMethods$ResetRideStatistics$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeMethod;",
                  "",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class ResetRideStatistics$1 extends BikeMethod<Unit, Boolean> {
            private final URI baseAddress;

            ResetRideStatistics$1(Components.DriveUnit $c) {
               this.baseAddress = $c.getBase().resolve("ResetRideStatistics/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001R\u001c\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitMethods$ResetUdamValues$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeMethod;",
                  "Lcom/bosch/ebike/bes3/messagebus/ConfigId;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class ResetUdamValues$1 extends BikeMethod<ConfigId, Boolean> {
            private final URI baseAddress;

            ResetUdamValues$1(Components.DriveUnit $c) {
               this.baseAddress = $c.getBase().resolve("ResetUdamValues/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001R\u001c\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitMethods$SetUdamValuesParameters$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeMethod;",
                  "Lcom/bosch/ebike/bes3/messagebus/SetUdamValuesParameters;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class SetUdamValuesParameters$1 extends BikeMethod<SetUdamValuesParameters, Boolean> {
            private final URI baseAddress;

            SetUdamValuesParameters$1(Components.DriveUnit $c) {
               this.baseAddress = $c.getBase().resolve("SetUdamValuesParameters/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n\u00a2\u0006\u0002\b\u0002",
         d2 = {
               "<anonymous>",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$DriveUnit$DriveUnitMethods;",
               "invoke"
         }
      )
      static final class Methods$2 extends Lambda<Components.DriveUnit.DriveUnitMethods> implements Function0<Components.DriveUnit.DriveUnitMethods> {
         public static final Components.DriveUnit.Methods$2 INSTANCE = new Components.DriveUnit.Methods$2();

         Methods$2() {
            super(0);
         }

         @NotNull
         public final Components.DriveUnit.DriveUnitMethods invoke() {
            return new Components.DriveUnit.DriveUnitMethods(Components.DriveUnit.INSTANCE);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0001\rB\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u001b\u0010\u0003\u001a\u00020\u00048VX\u0096\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\nX\u0096D\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u000e",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$HeadUnit;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Component;",
            "()V",
            "DataPoints",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$HeadUnit$HeadUnitDataPoints;",
            "getDataPoints",
            "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$HeadUnit$HeadUnitDataPoints;",
            "DataPoints$delegate",
            "Lkotlin/Lazy;",
            "Identifier",
            "",
            "getIdentifier",
            "()Ljava/lang/String;",
            "HeadUnitDataPoints",
            "domain-framework"
      }
   )
   public static final class HeadUnit extends Component {
      @NotNull
      public static final Components.HeadUnit INSTANCE = new Components.HeadUnit();
      @NotNull
      private static final Lazy DataPoints$delegate = LazyKt.lazy(Components.HeadUnit.DataPoints$2.INSTANCE);
      @NotNull
      private static final String Identifier = "headUnit";

      private HeadUnit() {
         super(init$args$3());
      }

      // Anweisungen vor super(...) aus dem Konstruktor ausgelagert (Java erlaubt sie dort nicht)
      private static <T> T init$args$3() {
         URI headUnitUri = Bike.INSTANCE.getMethods().getGetHeadUnit();
         Intrinsics.checkNotNullExpressionValue(headUnitUri, "Bike.Methods.GetHeadUnit");
         return (T)(headUnitUri);
      }

      @NotNull
      public Components.HeadUnit.HeadUnitDataPoints getDataPoints() {
         Lazy dataPointsDelegate = DataPoints$delegate;
         return (Components.HeadUnit.HeadUnitDataPoints)dataPointsDelegate.getValue();
      }

      @NotNull
      @Override
      public String getIdentifier() {
         return Identifier;
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n\u00a2\u0006\u0002\b\u0002",
         d2 = {
               "<anonymous>",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$HeadUnit$HeadUnitDataPoints;",
               "invoke"
         }
      )
      static final class DataPoints$2 extends Lambda<Components.HeadUnit.HeadUnitDataPoints> implements Function0<Components.HeadUnit.HeadUnitDataPoints> {
         public static final Components.HeadUnit.DataPoints$2 INSTANCE = new Components.HeadUnit.DataPoints$2();

         DataPoints$2() {
            super(0);
         }

         @NotNull
         public final Components.HeadUnit.HeadUnitDataPoints invoke() {
            return new Components.HeadUnit.HeadUnitDataPoints(Components.HeadUnit.INSTANCE);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\tR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\tR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\tR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\tR\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\tR\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\tR\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00170\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\tR\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00170\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\tR\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00170\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\tR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00170\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\tR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010\t\u00a8\u0006#",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$HeadUnit$HeadUnitDataPoints;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentDataPoints;",
               "c",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$HeadUnit;",
               "(Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$HeadUnit;)V",
               "BootloaderSoftwareVersion",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
               "Lcom/vdurmont/semver4j/Semver;",
               "getBootloaderSoftwareVersion",
               "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
               "ComponentLocked",
               "",
               "getComponentLocked",
               "DisplayBrightnessConfiguration",
               "Lcom/bosch/ebike/bes3/messagebus/BrightnessConfiguration;",
               "getDisplayBrightnessConfiguration",
               "HardwareSoftwareVersion",
               "getHardwareSoftwareVersion",
               "HardwareVersion",
               "getHardwareVersion",
               "IsSampleSoftware",
               "getIsSampleSoftware",
               "ManufacturingDate",
               "",
               "getManufacturingDate",
               "PartNumber",
               "getPartNumber",
               "ProductCode",
               "getProductCode",
               "ProductName",
               "getProductName",
               "SerialNumber",
               "getSerialNumber",
               "SoftwareVersion",
               "getSoftwareVersion",
               "domain-framework"
         }
      )
      public static final class HeadUnitDataPoints extends ComponentDataPoints {
         @NotNull
         private final BikeDataPoint<String> ProductCode;
         @NotNull
         private final BikeDataPoint<String> ProductName;
         @NotNull
         private final BikeDataPoint<Semver> SoftwareVersion;
         @NotNull
         private final BikeDataPoint<Semver> HardwareSoftwareVersion;
         @NotNull
         private final BikeDataPoint<Semver> HardwareVersion;
         @NotNull
         private final BikeDataPoint<Semver> BootloaderSoftwareVersion;
         @NotNull
         private final BikeDataPoint<Boolean> IsSampleSoftware;
         @NotNull
         private final BikeDataPoint<String> SerialNumber;
         @NotNull
         private final BikeDataPoint<String> PartNumber;
         @NotNull
         private final BikeDataPoint<String> ManufacturingDate;
         @NotNull
         private final BikeDataPoint<Boolean> ComponentLocked;
         @NotNull
         private final BikeDataPoint<BrightnessConfiguration> DisplayBrightnessConfiguration;

         public HeadUnitDataPoints(@NotNull Components.HeadUnit c) {
            super(c);
            Intrinsics.checkNotNullParameter(c, "c");
            this.ProductCode = super.getProductCode();
            this.ProductName = super.getProductName();
            this.SoftwareVersion = super.getSoftwareVersion();
            this.HardwareSoftwareVersion = super.getHardwareSoftwareVersion();
            this.HardwareVersion = super.getHardwareVersion();
            this.BootloaderSoftwareVersion = super.getBootloaderSoftwareVersion();
            this.IsSampleSoftware = super.getIsSampleSoftware();
            this.SerialNumber = super.getSerialNumber();
            this.PartNumber = super.getPartNumber();
            this.ManufacturingDate = super.getManufacturingDate();
            this.ComponentLocked = new Components.HeadUnit.HeadUnitDataPoints.ComponentLocked$1(c);
            this.DisplayBrightnessConfiguration = new Components.HeadUnit.HeadUnitDataPoints.DisplayBrightnessConfiguration$1(c);
         }

         @NotNull
         @Override
         public BikeDataPoint<String> getProductCode() {
            return this.ProductCode;
         }

         @NotNull
         @Override
         public BikeDataPoint<String> getProductName() {
            return this.ProductName;
         }

         @NotNull
         @Override
         public BikeDataPoint<Semver> getSoftwareVersion() {
            return this.SoftwareVersion;
         }

         @NotNull
         @Override
         public BikeDataPoint<Semver> getHardwareSoftwareVersion() {
            return this.HardwareSoftwareVersion;
         }

         @NotNull
         @Override
         public BikeDataPoint<Semver> getHardwareVersion() {
            return this.HardwareVersion;
         }

         @NotNull
         @Override
         public BikeDataPoint<Semver> getBootloaderSoftwareVersion() {
            return this.BootloaderSoftwareVersion;
         }

         @NotNull
         @Override
         public BikeDataPoint<Boolean> getIsSampleSoftware() {
            return this.IsSampleSoftware;
         }

         @NotNull
         @Override
         public BikeDataPoint<String> getSerialNumber() {
            return this.SerialNumber;
         }

         @NotNull
         @Override
         public BikeDataPoint<String> getPartNumber() {
            return this.PartNumber;
         }

         @NotNull
         @Override
         public BikeDataPoint<String> getManufacturingDate() {
            return this.ManufacturingDate;
         }

         @NotNull
         public final BikeDataPoint<Boolean> getComponentLocked() {
            return this.ComponentLocked;
         }

         @NotNull
         public final BikeDataPoint<BrightnessConfiguration> getDisplayBrightnessConfiguration() {
            return this.DisplayBrightnessConfiguration;
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$HeadUnit$HeadUnitDataPoints$ComponentLocked$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class ComponentLocked$1 extends BikeDataPoint<Boolean> {
            private final URI baseAddress;

            ComponentLocked$1(Components.HeadUnit $c) {
               this.baseAddress = $c.getBase().resolve("ComponentLocked/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$HeadUnit$HeadUnitDataPoints$DisplayBrightnessConfiguration$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "Lcom/bosch/ebike/bes3/messagebus/BrightnessConfiguration;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class DisplayBrightnessConfiguration$1 extends BikeDataPoint<BrightnessConfiguration> {
            private final URI baseAddress;

            DisplayBrightnessConfiguration$1(Components.HeadUnit $c) {
               this.baseAddress = $c.getBase().resolve("DisplayBrightnessConfiguration/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0001\tB\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u001b\u0010\u0003\u001a\u00020\u00048VX\u0096\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\n",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$PrimaryBattery;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$Battery;",
            "()V",
            "DataPoints",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$PrimaryBattery$PrimaryBatteryDataPoints;",
            "getDataPoints",
            "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$PrimaryBattery$PrimaryBatteryDataPoints;",
            "DataPoints$delegate",
            "Lkotlin/Lazy;",
            "PrimaryBatteryDataPoints",
            "domain-framework"
      }
   )
   public static final class PrimaryBattery extends Components.Battery {
      @NotNull
      public static final Components.PrimaryBattery INSTANCE = new Components.PrimaryBattery();
      @NotNull
      private static final Lazy DataPoints$delegate = LazyKt.lazy(Components.PrimaryBattery.DataPoints$2.INSTANCE);

      private PrimaryBattery() {
         super(0, Bike.BikeMethods.Companion.GetBattery(0));
      }

      @NotNull
      public Components.PrimaryBattery.PrimaryBatteryDataPoints getDataPoints() {
         Lazy dataPointsDelegate = DataPoints$delegate;
         return (Components.PrimaryBattery.PrimaryBatteryDataPoints)dataPointsDelegate.getValue();
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n\u00a2\u0006\u0002\b\u0002",
         d2 = {
               "<anonymous>",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$PrimaryBattery$PrimaryBatteryDataPoints;",
               "invoke"
         }
      )
      static final class DataPoints$2
         extends Lambda<Components.PrimaryBattery.PrimaryBatteryDataPoints>
         implements Function0<Components.PrimaryBattery.PrimaryBatteryDataPoints> {
         public static final Components.PrimaryBattery.DataPoints$2 INSTANCE = new Components.PrimaryBattery.DataPoints$2();

         DataPoints$2() {
            super(0);
         }

         @NotNull
         public final Components.PrimaryBattery.PrimaryBatteryDataPoints invoke() {
            return new Components.PrimaryBattery.PrimaryBatteryDataPoints(Components.PrimaryBattery.INSTANCE);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\tR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\t\u00a8\u0006\u0012",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$PrimaryBattery$PrimaryBatteryDataPoints;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$Battery$BatteryDataPoints;",
               "c",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$PrimaryBattery;",
               "(Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$PrimaryBattery;)V",
               "ChargerConnected",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
               "",
               "getChargerConnected",
               "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
               "ChargingActive",
               "getChargingActive",
               "RemainingEnergyForRider",
               "",
               "getRemainingEnergyForRider",
               "ServiceChargeState",
               "Lcom/bosch/ebike/bes3/messagebus/ServiceChargeStateEnumType$ServiceChargeStateEnum;",
               "getServiceChargeState",
               "domain-framework"
         }
      )
      public static final class PrimaryBatteryDataPoints extends Components.Battery.BatteryDataPoints {
         @NotNull
         private final BikeDataPoint<Boolean> ChargerConnected;
         @NotNull
         private final BikeDataPoint<Boolean> ChargingActive;
         @NotNull
         private final BikeDataPoint<Integer> RemainingEnergyForRider;
         @NotNull
         private final BikeDataPoint<ServiceChargeStateEnum> ServiceChargeState;

         public PrimaryBatteryDataPoints(@NotNull Components.PrimaryBattery c) {
            super(c);
            Intrinsics.checkNotNullParameter(c, "c");
            this.ChargerConnected = new Components.PrimaryBattery.PrimaryBatteryDataPoints.ChargerConnected$1(c);
            this.ChargingActive = new Components.PrimaryBattery.PrimaryBatteryDataPoints.ChargingActive$1(c);
            this.RemainingEnergyForRider = new Components.PrimaryBattery.PrimaryBatteryDataPoints.RemainingEnergyForRider$1(c);
            this.ServiceChargeState = new Components.PrimaryBattery.PrimaryBatteryDataPoints.ServiceChargeState$1(c);
         }

         @NotNull
         public final BikeDataPoint<Boolean> getChargerConnected() {
            return this.ChargerConnected;
         }

         @NotNull
         public final BikeDataPoint<Boolean> getChargingActive() {
            return this.ChargingActive;
         }

         @NotNull
         public final BikeDataPoint<Integer> getRemainingEnergyForRider() {
            return this.RemainingEnergyForRider;
         }

         @NotNull
         public final BikeDataPoint<ServiceChargeStateEnum> getServiceChargeState() {
            return this.ServiceChargeState;
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$PrimaryBattery$PrimaryBatteryDataPoints$ChargerConnected$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class ChargerConnected$1 extends BikeDataPoint<Boolean> {
            private final URI baseAddress;

            ChargerConnected$1(Components.PrimaryBattery $c) {
               this.baseAddress = $c.getBase().resolve("ChargerConnected/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$PrimaryBattery$PrimaryBatteryDataPoints$ChargingActive$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class ChargingActive$1 extends BikeDataPoint<Boolean> {
            private final URI baseAddress;

            ChargingActive$1(Components.PrimaryBattery $c) {
               this.baseAddress = $c.getBase().resolve("ChargingActive/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$PrimaryBattery$PrimaryBatteryDataPoints$RemainingEnergyForRider$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class RemainingEnergyForRider$1 extends BikeDataPoint<Integer> {
            private final URI baseAddress;

            RemainingEnergyForRider$1(Components.PrimaryBattery $c) {
               this.baseAddress = $c.getBase().resolve("RemainingEnergyForRider/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$PrimaryBattery$PrimaryBatteryDataPoints$ServiceChargeState$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "Lcom/bosch/ebike/bes3/messagebus/ServiceChargeStateEnumType$ServiceChargeStateEnum;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class ServiceChargeState$1 extends BikeDataPoint<ServiceChargeStateEnum> {
            private final URI baseAddress;

            ServiceChargeState$1(Components.PrimaryBattery $c) {
               this.baseAddress = $c.getBase().resolve("ServiceChargeState/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0004\u0017\u0018\u0019\u001aB\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u001b\u0010\u0003\u001a\u00020\u00048VX\u0096\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\t\u001a\u00020\n8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\r\u0010\b\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\u000fX\u0096D\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0012\u001a\u00020\u00138VX\u0096\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0016\u0010\b\u001a\u0004\b\u0014\u0010\u0015\u00a8\u0006\u001b",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Component;",
            "()V",
            "DataPoints",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlDataPoints;",
            "getDataPoints",
            "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlDataPoints;",
            "DataPoints$delegate",
            "Lkotlin/Lazy;",
            "Events",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlEvents;",
            "getEvents",
            "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlEvents;",
            "Events$delegate",
            "Identifier",
            "",
            "getIdentifier",
            "()Ljava/lang/String;",
            "Methods",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlMethods;",
            "getMethods",
            "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlMethods;",
            "Methods$delegate",
            "MiniRemote",
            "RemoteControlDataPoints",
            "RemoteControlEvents",
            "RemoteControlMethods",
            "domain-framework"
      }
   )
   public static final class RemoteControl extends Component {
      @NotNull
      public static final Components.RemoteControl INSTANCE = new Components.RemoteControl();
      @NotNull
      private static final String Identifier = "remoteControl";
      @NotNull
      private static final Lazy Methods$delegate = LazyKt.lazy(Components.RemoteControl.Methods$2.INSTANCE);
      @NotNull
      private static final Lazy DataPoints$delegate = LazyKt.lazy(Components.RemoteControl.DataPoints$2.INSTANCE);
      @NotNull
      private static final Lazy Events$delegate = LazyKt.lazy(Components.RemoteControl.Events$2.INSTANCE);

      private RemoteControl() {
         super(init$args$4());
      }

      // Anweisungen vor super(...) aus dem Konstruktor ausgelagert (Java erlaubt sie dort nicht)
      private static <T> T init$args$4() {
         URI remoteControlUri = Bike.INSTANCE.getMethods().getGetRemoteControl();
         Intrinsics.checkNotNullExpressionValue(remoteControlUri, "Bike.Methods.GetRemoteControl");
         return (T)(remoteControlUri);
      }

      @NotNull
      @Override
      public String getIdentifier() {
         return Identifier;
      }

      @NotNull
      public Components.RemoteControl.RemoteControlMethods getMethods() {
         Lazy methodsDelegate = Methods$delegate;
         return (Components.RemoteControl.RemoteControlMethods)methodsDelegate.getValue();
      }

      @NotNull
      public Components.RemoteControl.RemoteControlDataPoints getDataPoints() {
         Lazy dataPointsDelegate = DataPoints$delegate;
         return (Components.RemoteControl.RemoteControlDataPoints)dataPointsDelegate.getValue();
      }

      @NotNull
      public final Components.RemoteControl.RemoteControlEvents getEvents() {
         Lazy eventsDelegate = Events$delegate;
         return (Components.RemoteControl.RemoteControlEvents)eventsDelegate.getValue();
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n\u00a2\u0006\u0002\b\u0002",
         d2 = {
               "<anonymous>",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlDataPoints;",
               "invoke"
         }
      )
      static final class DataPoints$2
         extends Lambda<Components.RemoteControl.RemoteControlDataPoints>
         implements Function0<Components.RemoteControl.RemoteControlDataPoints> {
         public static final Components.RemoteControl.DataPoints$2 INSTANCE = new Components.RemoteControl.DataPoints$2();

         DataPoints$2() {
            super(0);
         }

         @NotNull
         public final Components.RemoteControl.RemoteControlDataPoints invoke() {
            return new Components.RemoteControl.RemoteControlDataPoints(Components.RemoteControl.INSTANCE);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n\u00a2\u0006\u0002\b\u0002",
         d2 = {
               "<anonymous>",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlEvents;",
               "invoke"
         }
      )
      static final class Events$2
         extends Lambda<Components.RemoteControl.RemoteControlEvents>
         implements Function0<Components.RemoteControl.RemoteControlEvents> {
         public static final Components.RemoteControl.Events$2 INSTANCE = new Components.RemoteControl.Events$2();

         Events$2() {
            super(0);
         }

         @NotNull
         public final Components.RemoteControl.RemoteControlEvents invoke() {
            return new Components.RemoteControl.RemoteControlEvents();
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n\u00a2\u0006\u0002\b\u0002",
         d2 = {
               "<anonymous>",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlMethods;",
               "invoke"
         }
      )
      static final class Methods$2
         extends Lambda<Components.RemoteControl.RemoteControlMethods>
         implements Function0<Components.RemoteControl.RemoteControlMethods> {
         public static final Components.RemoteControl.Methods$2 INSTANCE = new Components.RemoteControl.Methods$2();

         Methods$2() {
            super(0);
         }

         @NotNull
         public final Components.RemoteControl.RemoteControlMethods invoke() {
            return new Components.RemoteControl.RemoteControlMethods(Components.RemoteControl.INSTANCE);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0018\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0002\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\u0007H\u00c6\u0003J\t\u0010\u001b\u001a\u00020\tH\u00c6\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u000bH\u00c6\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u000bH\u00c6\u0003JI\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bH\u00c6\u0001J\u0013\u0010\u001f\u001a\u00020\u00032\b\u0010 \u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010!\u001a\u00020\u0005H\u0016J\t\u0010\"\u001a\u00020\u000bH\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0012R\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\f\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016\u00a8\u0006#",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$MiniRemote;",
               "",
               "isConnected",
               "",
               "deviceId",
               "",
               "diagnosable",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ble/BoschBleDevice;",
               "macAddress",
               "",
               "serialNumber",
               "",
               "productCode",
               "(ZILcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ble/BoschBleDevice;[BLjava/lang/String;Ljava/lang/String;)V",
               "getDeviceId",
               "()I",
               "getDiagnosable",
               "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ble/BoschBleDevice;",
               "()Z",
               "getMacAddress",
               "()[B",
               "getProductCode",
               "()Ljava/lang/String;",
               "getSerialNumber",
               "component1",
               "component2",
               "component3",
               "component4",
               "component5",
               "component6",
               "copy",
               "equals",
               "other",
               "hashCode",
               "toString",
               "domain-framework"
         }
      )
      public static final class MiniRemote {
         private final boolean isConnected;
         private final int deviceId;
         @NotNull
         private final BoschBleDevice diagnosable;
         @NotNull
         private final byte[] macAddress;
         @Nullable
         private final String serialNumber;
         @Nullable
         private final String productCode;

         public MiniRemote(
            boolean isConnected,
            int deviceId,
            @NotNull BoschBleDevice diagnosable,
            @NotNull byte[] macAddress,
            @Nullable String serialNumber,
            @Nullable String productCode
         ) {
            super();
            Intrinsics.checkNotNullParameter(diagnosable, "diagnosable");
            Intrinsics.checkNotNullParameter(macAddress, "macAddress");
            this.isConnected = isConnected;
            this.deviceId = deviceId;
            this.diagnosable = diagnosable;
            this.macAddress = macAddress;
            this.serialNumber = serialNumber;
            this.productCode = productCode;
         }

         public final boolean isConnected() {
            return this.isConnected;
         }

         public final int getDeviceId() {
            return this.deviceId;
         }

         @NotNull
         public final BoschBleDevice getDiagnosable() {
            return this.diagnosable;
         }

         @NotNull
         public final byte[] getMacAddress() {
            return this.macAddress;
         }

         @Nullable
         public final String getSerialNumber() {
            return this.serialNumber;
         }

         @Nullable
         public final String getProductCode() {
            return this.productCode;
         }

         @Override
         public boolean equals(@Nullable Object other) {
            if (this == other) {
               return true;
            } else if (!Intrinsics.areEqual(this.getClass(), other != null ? other.getClass() : null)) {
               return false;
            } else {
               Intrinsics.checkNotNull(
                  other,
                  "null cannot be cast to non-null type com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl.MiniRemote"
               );
               if (this.deviceId != ((Components.RemoteControl.MiniRemote)other).deviceId) {
                  return false;
               } else {
                  return !Intrinsics.areEqual(this.serialNumber, ((Components.RemoteControl.MiniRemote)other).serialNumber)
                     ? false
                     : Intrinsics.areEqual(this.productCode, ((Components.RemoteControl.MiniRemote)other).productCode);
               }
            }
         }

         @Override
         public int hashCode() {
            int result = this.deviceId;
            result = 31 * result + (this.serialNumber != null ? this.serialNumber.hashCode() : 0);
            return 31 * result + (this.productCode != null ? this.productCode.hashCode() : 0);
         }

         public final boolean component1() {
            return this.isConnected;
         }

         public final int component2() {
            return this.deviceId;
         }

         @NotNull
         public final BoschBleDevice component3() {
            return this.diagnosable;
         }

         @NotNull
         public final byte[] component4() {
            return this.macAddress;
         }

         @Nullable
         public final String component5() {
            return this.serialNumber;
         }

         @Nullable
         public final String component6() {
            return this.productCode;
         }

         @NotNull
         public final Components.RemoteControl.MiniRemote copy(
            boolean isConnected,
            int deviceId,
            @NotNull BoschBleDevice diagnosable,
            @NotNull byte[] macAddress,
            @Nullable String serialNumber,
            @Nullable String productCode
         ) {
            Intrinsics.checkNotNullParameter(diagnosable, "diagnosable");
            Intrinsics.checkNotNullParameter(macAddress, "macAddress");
            return new Components.RemoteControl.MiniRemote(isConnected, deviceId, diagnosable, macAddress, serialNumber, productCode);
         }

         public static Components.RemoteControl.MiniRemote copy$default(
            Components.RemoteControl.MiniRemote original, boolean isConnected, int deviceId, BoschBleDevice diagnosable, byte[] macAddress, String serialNumber, String productCode, int mask, Object marker
         ) {
            if ((mask & 1) != 0) {
               isConnected = original.isConnected;
            }

            if ((mask & 2) != 0) {
               deviceId = original.deviceId;
            }

            if ((mask & 4) != 0) {
               diagnosable = original.diagnosable;
            }

            if ((mask & 8) != 0) {
               macAddress = original.macAddress;
            }

            if ((mask & 16) != 0) {
               serialNumber = original.serialNumber;
            }

            if ((mask & 32) != 0) {
               productCode = original.productCode;
            }

            return original.copy(isConnected, deviceId, diagnosable, macAddress, serialNumber, productCode);
         }

         @NotNull
         @Override
         public String toString() {
            return "MiniRemote(isConnected="
               + this.isConnected
               + ", deviceId="
               + this.deviceId
               + ", diagnosable="
               + this.diagnosable
               + ", macAddress="
               + Arrays.toString(this.macAddress)
               + ", serialNumber="
               + this.serialNumber
               + ", productCode="
               + this.productCode
               + ")";
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u00a2\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\tR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\tR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\tR\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\tR\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\tR\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\tR\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00100\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\tR\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\tR\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\tR\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\tR\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010\tR\u001d\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070%0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b&\u0010\tR\u0017\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00130\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b(\u0010\tR\u0017\u0010)\u001a\b\u0012\u0004\u0012\u00020\u000b0*\u00a2\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0017\u0010-\u001a\b\u0012\u0004\u0012\u00020.0*\u00a2\u0006\b\n\u0000\u001a\u0004\b/\u0010,R\u0017\u00100\u001a\b\u0012\u0004\u0012\u00020\u000b0*\u00a2\u0006\b\n\u0000\u001a\u0004\b1\u0010,R\u001d\u00102\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002040%03\u00a2\u0006\b\n\u0000\u001a\u0004\b5\u00106R\u0017\u00107\u001a\b\u0012\u0004\u0012\u0002080\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b9\u0010\tR\u001a\u0010:\u001a\b\u0012\u0004\u0012\u00020;0\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b<\u0010\tR\u0017\u0010=\u001a\b\u0012\u0004\u0012\u00020\u000b0*\u00a2\u0006\b\n\u0000\u001a\u0004\b>\u0010,R\u0017\u0010?\u001a\b\u0012\u0004\u0012\u00020@03\u00a2\u0006\b\n\u0000\u001a\u0004\bA\u00106R\u0017\u0010B\u001a\b\u0012\u0004\u0012\u00020C0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\bD\u0010\tR\u001d\u0010E\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020F0%03\u00a2\u0006\b\n\u0000\u001a\u0004\bG\u00106R\u0017\u0010H\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\bI\u0010\tR\u0017\u0010J\u001a\b\u0012\u0004\u0012\u00020\u000b0*\u00a2\u0006\b\n\u0000\u001a\u0004\bK\u0010,R\u0017\u0010L\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\bM\u0010\tR\u0017\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00100\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\bO\u0010\tR\u0017\u0010P\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\bQ\u0010\tR\u0017\u0010R\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\bS\u0010\tR\u0017\u0010T\u001a\b\u0012\u0004\u0012\u00020\u00100\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\bU\u0010\tR\u0017\u0010V\u001a\b\u0012\u0004\u0012\u00020W0*\u00a2\u0006\b\n\u0000\u001a\u0004\bX\u0010,R\u0017\u0010Y\u001a\b\u0012\u0004\u0012\u00020Z0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b[\u0010\tR\u0017\u0010\\\u001a\b\u0012\u0004\u0012\u00020]0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b^\u0010\tR\u001a\u0010_\u001a\b\u0012\u0004\u0012\u00020;0\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b`\u0010\tR\u001a\u0010a\u001a\b\u0012\u0004\u0012\u00020;0\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bb\u0010\tR\u0017\u0010c\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\bd\u0010\tR\u0017\u0010e\u001a\b\u0012\u0004\u0012\u00020\u000b0*\u00a2\u0006\b\n\u0000\u001a\u0004\bf\u0010,R\u0017\u0010g\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\bh\u0010\tR\u0017\u0010i\u001a\b\u0012\u0004\u0012\u00020\u00100\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\bj\u0010\tR\u0017\u0010k\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\bl\u0010\tR\u001a\u0010m\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bn\u0010\tR\u0017\u0010o\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\bp\u0010\tR\u0017\u0010q\u001a\b\u0012\u0004\u0012\u00020r0*\u00a2\u0006\b\n\u0000\u001a\u0004\bs\u0010,R\u0017\u0010t\u001a\b\u0012\u0004\u0012\u00020u0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\bv\u0010\tR\u0017\u0010w\u001a\b\u0012\u0004\u0012\u00020x0*\u00a2\u0006\b\n\u0000\u001a\u0004\by\u0010,R\u0017\u0010z\u001a\b\u0012\u0004\u0012\u00020{0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b|\u0010\tR\u001d\u0010}\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070~0*\u00a2\u0006\b\n\u0000\u001a\u0004\b\u007f\u0010,R\u0019\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00020\u000b0*\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0081\u0001\u0010,R\u001c\u0010\u0082\u0001\u001a\b\u0012\u0004\u0012\u00020r0\u0006X\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0083\u0001\u0010\tR\u0019\u0010\u0084\u0001\u001a\b\u0012\u0004\u0012\u00020\u00070*\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0085\u0001\u0010,R\u001c\u0010\u0086\u0001\u001a\b\u0012\u0004\u0012\u00020r0\u0006X\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0087\u0001\u0010\tR\u001a\u0010\u0088\u0001\u001a\t\u0012\u0005\u0012\u00030\u0089\u00010\u0006\u00a2\u0006\t\n\u0000\u001a\u0005\b\u008a\u0001\u0010\tR\u001c\u0010\u008b\u0001\u001a\b\u0012\u0004\u0012\u00020r0\u0006X\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u008c\u0001\u0010\tR\u001c\u0010\u008d\u0001\u001a\b\u0012\u0004\u0012\u00020r0\u0006X\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u008e\u0001\u0010\tR\u001a\u0010\u008f\u0001\u001a\t\u0012\u0005\u0012\u00030\u0090\u00010\u0006\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0091\u0001\u0010\tR\u001a\u0010\u0092\u0001\u001a\t\u0012\u0005\u0012\u00030\u0093\u00010\u0006\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0094\u0001\u0010\tR\u001a\u0010\u0095\u0001\u001a\t\u0012\u0005\u0012\u00030\u0096\u00010\u0006\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0097\u0001\u0010\tR\u001c\u0010\u0098\u0001\u001a\b\u0012\u0004\u0012\u00020r0\u0006X\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0099\u0001\u0010\tR\u001a\u0010\u009a\u0001\u001a\t\u0012\u0005\u0012\u00030\u009b\u00010*\u00a2\u0006\t\n\u0000\u001a\u0005\b\u009c\u0001\u0010,R\u0019\u0010\u009d\u0001\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006\u00a2\u0006\t\n\u0000\u001a\u0005\b\u009e\u0001\u0010\tR\u0019\u0010\u009f\u0001\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00a0\u0001\u0010\tR\u001a\u0010\u00a1\u0001\u001a\t\u0012\u0005\u0012\u00030\u00a2\u00010\u0006\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00a3\u0001\u0010\tR\u0019\u0010\u00a4\u0001\u001a\b\u0012\u0004\u0012\u00020C0\u0006\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00a5\u0001\u0010\tR\u001a\u0010\u00a6\u0001\u001a\t\u0012\u0005\u0012\u00030\u00a7\u00010\u0006\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00a8\u0001\u0010\tR\u001c\u0010\u00a9\u0001\u001a\b\u0012\u0004\u0012\u00020;0\u0006X\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00aa\u0001\u0010\tR\u0019\u0010\u00ab\u0001\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00ac\u0001\u0010\tR\u0019\u0010\u00ad\u0001\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00ae\u0001\u0010\tR\u001a\u0010\u00af\u0001\u001a\t\u0012\u0005\u0012\u00030\u00b0\u00010*\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00b1\u0001\u0010,R\u001a\u0010\u00b2\u0001\u001a\t\u0012\u0005\u0012\u00030\u00b3\u00010*\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00b4\u0001\u0010,R\u001a\u0010\u00b5\u0001\u001a\t\u0012\u0005\u0012\u00030\u00b6\u00010\u0006\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00b7\u0001\u0010\tR\u001a\u0010\u00b8\u0001\u001a\t\u0012\u0005\u0012\u00030\u00b9\u00010*\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00ba\u0001\u0010,\u00a8\u0006\u00bb\u0001",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlDataPoints;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentDataPoints;",
               "c",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl;",
               "(Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl;)V",
               "AmbientBrightness",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
               "",
               "getAmbientBrightness",
               "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
               "AntiLockBrakeSystemAvailable",
               "",
               "getAntiLockBrakeSystemAvailable",
               "AntiLockBrakeSystemInBootloaderAvailable",
               "getAntiLockBrakeSystemInBootloaderAvailable",
               "AntiLockBrakeSystemUdsIdentificationData",
               "Lcom/bosch/ebike/bes3/messagebus/UdsIdentificationData;",
               "getAntiLockBrakeSystemUdsIdentificationData",
               "AvailableConfigurationBackupSlots",
               "",
               "getAvailableConfigurationBackupSlots",
               "Battery1Available",
               "getBattery1Available",
               "Battery1InBootloaderAvailable",
               "getBattery1InBootloaderAvailable",
               "Battery1UdsIdentificationData",
               "getBattery1UdsIdentificationData",
               "Battery2Available",
               "getBattery2Available",
               "Battery2InBootloaderAvailable",
               "getBattery2InBootloaderAvailable",
               "Battery2UdsIdentificationData",
               "getBattery2UdsIdentificationData",
               "BikeId",
               "Ljava/util/UUID;",
               "getBikeId",
               "BleCentralDatabase",
               "",
               "getBleCentralDatabase",
               "BleCentralGetAvailableDatabaseSlots",
               "getBleCentralGetAvailableDatabaseSlots",
               "BleCentralRssiPollingEnabled",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/SettableBikeDataPoint;",
               "getBleCentralRssiPollingEnabled",
               "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/SettableBikeDataPoint;",
               "BleCentralScanFilter",
               "Lcom/bosch/ebike/bes3/messagebus/BleCentralScanFilters;",
               "getBleCentralScanFilter",
               "BleCentralScanningEnabled",
               "getBleCentralScanningEnabled",
               "BleDevices",
               "Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ble/BleDevice;",
               "getBleDevices",
               "()Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
               "BootloaderErrorStates",
               "Lcom/bosch/ebike/bes3/messagebus/BootloaderErrorStates;",
               "getBootloaderErrorStates",
               "BootloaderSoftwareVersion",
               "Lcom/vdurmont/semver4j/Semver;",
               "getBootloaderSoftwareVersion",
               "ButtonEventsEnabled",
               "getButtonEventsEnabled",
               "CanEShiftDeviceInfo",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ThirdPartyDeviceInfo;",
               "getCanEShiftDeviceInfo",
               "ConfigurationContainerDownloadsFinished",
               "Lcom/bosch/ebike/bes3/messagebus/DownloadStatusEnumType$DownloadStatusEnum;",
               "getConfigurationContainerDownloadsFinished",
               "ConfiguredMiniRemotes",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$MiniRemote;",
               "getConfiguredMiniRemotes",
               "ConnectModuleAvailable",
               "getConnectModuleAvailable",
               "ConnectModuleAvailableAtSomePoint",
               "getConnectModuleAvailableAtSomePoint",
               "ConnectModuleInBootloaderAvailable",
               "getConnectModuleInBootloaderAvailable",
               "ConnectModuleUdsIdentificationData",
               "getConnectModuleUdsIdentificationData",
               "DriveUnitAvailable",
               "getDriveUnitAvailable",
               "DriveUnitInBootloaderAvailable",
               "getDriveUnitInBootloaderAvailable",
               "DriveUnitUdsIdentificationData",
               "getDriveUnitUdsIdentificationData",
               "EShiftAvailableAtSomePoint",
               "Lcom/bosch/ebike/bes3/messagebus/EShiftAvailableAtSomePoint;",
               "getEShiftAvailableAtSomePoint",
               "FeaturePropertiesRelease1",
               "Lcom/bosch/ebike/bes3/messagebus/RemoteControlFeaturePropertiesRelease1;",
               "getFeaturePropertiesRelease1",
               "FeaturePropertiesRelease2",
               "Lcom/bosch/ebike/bes3/messagebus/RemoteControlFeaturePropertiesRelease2;",
               "getFeaturePropertiesRelease2",
               "HardwareSoftwareVersion",
               "getHardwareSoftwareVersion",
               "HardwareVersion",
               "getHardwareVersion",
               "HeadUnitAvailable",
               "getHeadUnitAvailable",
               "HeadUnitAvailableAtSomePoint",
               "getHeadUnitAvailableAtSomePoint",
               "HeadUnitInBootloaderAvailable",
               "getHeadUnitInBootloaderAvailable",
               "HeadUnitUdsIdentificationData",
               "getHeadUnitUdsIdentificationData",
               "InternalBatteryVoltage",
               "getInternalBatteryVoltage",
               "IsSampleSoftware",
               "getIsSampleSoftware",
               "KeyExchangePending",
               "getKeyExchangePending",
               "Language",
               "",
               "getLanguage",
               "LastStoredTimeResetNonce",
               "",
               "getLastStoredTimeResetNonce",
               "LcdTestMode",
               "Lcom/bosch/ebike/bes3/messagebus/LcdTestModeEnumType$LcdTestModeEnum;",
               "getLcdTestMode",
               "LedBrightnessConfiguration",
               "Lcom/bosch/ebike/bes3/messagebus/BrightnessConfiguration;",
               "getLedBrightnessConfiguration",
               "LedColors",
               "",
               "getLedColors",
               "LedTestModeEnabled",
               "getLedTestModeEnabled",
               "ManufacturingDate",
               "getManufacturingDate",
               "MaximumBatteriesAvailableAtSomePoint",
               "getMaximumBatteriesAvailableAtSomePoint",
               "PartNumber",
               "getPartNumber",
               "PressedButtons",
               "Lcom/bosch/ebike/bes3/messagebus/ListOfButtons;",
               "getPressedButtons",
               "ProductCode",
               "getProductCode",
               "ProductName",
               "getProductName",
               "RemoteControlFeaturePropertiesRelease4",
               "Lcom/bosch/ebike/bes3/messagebus/RemoteControlFeaturePropertiesRelease4;",
               "getRemoteControlFeaturePropertiesRelease4",
               "RemoteControlStaticFeatureProperties",
               "Lcom/bosch/ebike/bes3/messagebus/RemoteControlStaticFeatureProperties;",
               "getRemoteControlStaticFeatureProperties",
               "RootCertificate",
               "Lcom/bosch/ebike/bes3/messagebus/CertificateNullable;",
               "getRootCertificate",
               "SerialNumber",
               "getSerialNumber",
               "ServiceDue",
               "Lcom/bosch/ebike/bes3/messagebus/ServiceDue;",
               "getServiceDue",
               "SiLaLedEnabled",
               "getSiLaLedEnabled",
               "SoftwareInstallationStateRequested",
               "getSoftwareInstallationStateRequested",
               "SoftwareUpdateAvailableForInstallation",
               "Lcom/bosch/ebike/bes3/messagebus/SoftwareUpdateAvailableForInstallationEnumType$SoftwareUpdateAvailableForInstallationEnum;",
               "getSoftwareUpdateAvailableForInstallation",
               "SoftwareUpdateDownloadsFinished",
               "getSoftwareUpdateDownloadsFinished",
               "SoftwareUpdateStatus",
               "Lcom/bosch/ebike/bes3/messagebus/SoftwareUpdateStatus;",
               "getSoftwareUpdateStatus",
               "SoftwareVersion",
               "getSoftwareVersion",
               "SystemLockFeatureEnabled",
               "getSystemLockFeatureEnabled",
               "SystemLocked",
               "getSystemLocked",
               "Time",
               "Lcom/bosch/ebike/bes3/messagebus/Timestamp;",
               "getTime",
               "TimeFormat",
               "Lcom/bosch/ebike/bes3/messagebus/TimeFormatEnumType$TimeFormatEnum;",
               "getTimeFormat",
               "TimeZone",
               "Lcom/bosch/ebike/bes3/messagebus/TimeZone;",
               "getTimeZone",
               "Units",
               "Lcom/bosch/ebike/bes3/messagebus/UnitEnumType$UnitEnum;",
               "getUnits",
               "domain-framework"
         }
      )
      public static final class RemoteControlDataPoints extends ComponentDataPoints {
         @NotNull
         private final BikeDataPoint<UUID> BikeId;
         @NotNull
         private final BikeDataPoint<String> ProductCode;
         @NotNull
         private final BikeDataPoint<Semver> SoftwareVersion;
         @NotNull
         private final BikeDataPoint<Semver> HardwareSoftwareVersion;
         @NotNull
         private final BikeDataPoint<Semver> HardwareVersion;
         @NotNull
         private final BikeDataPoint<Semver> BootloaderSoftwareVersion;
         @NotNull
         private final BikeDataPoint<String> SerialNumber;
         @NotNull
         private final BikeDataPoint<String> PartNumber;
         @NotNull
         private final BikeDataPoint<String> ProductName;
         @NotNull
         private final BikeDataPoint<String> ManufacturingDate;
         @NotNull
         private final BikeDataPoint<Boolean> IsSampleSoftware;
         @NotNull
         private final BikeDataPoint<DownloadStatusEnum> ConfigurationContainerDownloadsFinished;
         @NotNull
         private final BikeDataPoint<DownloadStatusEnum> SoftwareUpdateDownloadsFinished;
         @NotNull
         private final BikeDataPoint<SoftwareUpdateAvailableForInstallationEnum> SoftwareUpdateAvailableForInstallation;
         @NotNull
         private final BikeDataPoint<SoftwareUpdateStatus> SoftwareUpdateStatus;
         @NotNull
         private final BikeDataPoint<Boolean> DriveUnitAvailable;
         @NotNull
         private final BikeDataPoint<Boolean> DriveUnitInBootloaderAvailable;
         @NotNull
         private final BikeDataPoint<Boolean> Battery1Available;
         @NotNull
         private final BikeDataPoint<Boolean> Battery1InBootloaderAvailable;
         @NotNull
         private final BikeDataPoint<Boolean> Battery2Available;
         @NotNull
         private final BikeDataPoint<Boolean> Battery2InBootloaderAvailable;
         @NotNull
         private final BikeDataPoint<Boolean> HeadUnitAvailable;
         @NotNull
         private final BikeDataPoint<Boolean> HeadUnitInBootloaderAvailable;
         @NotNull
         private final BikeDataPoint<Boolean> ConnectModuleAvailable;
         @NotNull
         private final BikeDataPoint<Boolean> ConnectModuleInBootloaderAvailable;
         @NotNull
         private final BikeDataPoint<Boolean> AntiLockBrakeSystemAvailable;
         @NotNull
         private final BikeDataPoint<Boolean> AntiLockBrakeSystemInBootloaderAvailable;
         @NotNull
         private final BikeDataPoint<Boolean> SoftwareInstallationStateRequested;
         @NotNull
         private final BikeDataPoint<UdsIdentificationData> DriveUnitUdsIdentificationData;
         @NotNull
         private final BikeDataPoint<UdsIdentificationData> Battery1UdsIdentificationData;
         @NotNull
         private final BikeDataPoint<UdsIdentificationData> Battery2UdsIdentificationData;
         @NotNull
         private final BikeDataPoint<UdsIdentificationData> HeadUnitUdsIdentificationData;
         @NotNull
         private final BikeDataPoint<UdsIdentificationData> ConnectModuleUdsIdentificationData;
         @NotNull
         private final BikeDataPoint<UdsIdentificationData> AntiLockBrakeSystemUdsIdentificationData;
         @NotNull
         private final BikeDataPoint<Boolean> KeyExchangePending;
         @NotNull
         private final BikeDataPoint<BootloaderErrorStates> BootloaderErrorStates;
         @NotNull
         private final BikeDataPoint<CertificateNullable> RootCertificate;
         @NotNull
         private final SettableBikeDataPoint<String> Language;
         @NotNull
         private final SettableBikeDataPoint<UnitEnum> Units;
         @NotNull
         private final BikeDataPoint<BrightnessConfiguration> LedBrightnessConfiguration;
         @NotNull
         private final SettableBikeDataPoint<TimeFormatEnum> TimeFormat;
         @NotNull
         private final BikeDataPoint<TimeZone> TimeZone;
         @NotNull
         private final SettableBikeDataPoint<Timestamp> Time;
         @NotNull
         private final BikeDataPoint<Long> LastStoredTimeResetNonce;
         @NotNull
         private final DataPoint<List<BleDevice>> BleDevices;
         @NotNull
         private final BikeDataPoint<List<Integer>> BleCentralDatabase;
         @NotNull
         private final SettableBikeDataPoint<BleCentralScanFilters> BleCentralScanFilter;
         @NotNull
         private final SettableBikeDataPoint<Boolean> BleCentralScanningEnabled;
         @NotNull
         private final BikeDataPoint<Short> BleCentralGetAvailableDatabaseSlots;
         @NotNull
         private final SettableBikeDataPoint<Boolean> BleCentralRssiPollingEnabled;
         @NotNull
         private final BikeDataPoint<RemoteControlFeaturePropertiesRelease4> RemoteControlFeaturePropertiesRelease4;
         @NotNull
         private final BikeDataPoint<Integer> InternalBatteryVoltage;
         @NotNull
         private final SettableBikeDataPoint<Boolean> HeadUnitAvailableAtSomePoint;
         @NotNull
         private final SettableBikeDataPoint<Integer> MaximumBatteriesAvailableAtSomePoint;
         @NotNull
         private final SettableBikeDataPoint<Boolean> ConnectModuleAvailableAtSomePoint;
         @NotNull
         private final BikeDataPoint<Boolean> SystemLocked;
         @NotNull
         private final BikeDataPoint<Boolean> SystemLockFeatureEnabled;
         @NotNull
         private final SettableBikeDataPoint<Boolean> ButtonEventsEnabled;
         @NotNull
         private final SettableBikeDataPoint<List<Integer>> LedColors;
         @NotNull
         private final SettableBikeDataPoint<Boolean> LedTestModeEnabled;
         @NotNull
         private final SettableBikeDataPoint<LcdTestModeEnum> LcdTestMode;
         @NotNull
         private final BikeDataPoint<Integer> AmbientBrightness;
         @NotNull
         private final BikeDataPoint<ListOfButtons> PressedButtons;
         @NotNull
         private final BikeDataPoint<Boolean> SiLaLedEnabled;
         @NotNull
         private final SettableBikeDataPoint<ServiceDue> ServiceDue;
         @NotNull
         private final BikeDataPoint<Short> AvailableConfigurationBackupSlots;
         @NotNull
         private final BikeDataPoint<RemoteControlFeaturePropertiesRelease1> FeaturePropertiesRelease1;
         @NotNull
         private final BikeDataPoint<RemoteControlFeaturePropertiesRelease2> FeaturePropertiesRelease2;
         @NotNull
         private final DataPoint<List<Components.RemoteControl.MiniRemote>> ConfiguredMiniRemotes;
         @NotNull
         private final BikeDataPoint<RemoteControlStaticFeatureProperties> RemoteControlStaticFeatureProperties;
         @NotNull
         private final DataPoint<ThirdPartyDeviceInfo> CanEShiftDeviceInfo;
         @NotNull
         private final SettableBikeDataPoint<EShiftAvailableAtSomePoint> EShiftAvailableAtSomePoint;

         public RemoteControlDataPoints(@NotNull Components.RemoteControl c) {
            super(c);
            Intrinsics.checkNotNullParameter(c, "c");
            this.BikeId = new Components.RemoteControl.RemoteControlDataPoints.BikeId$1(c);
            this.ProductCode = super.getProductCode();
            this.SoftwareVersion = super.getSoftwareVersion();
            this.HardwareSoftwareVersion = super.getHardwareSoftwareVersion();
            this.HardwareVersion = super.getHardwareVersion();
            this.BootloaderSoftwareVersion = super.getBootloaderSoftwareVersion();
            this.SerialNumber = super.getSerialNumber();
            this.PartNumber = super.getPartNumber();
            this.ProductName = super.getProductName();
            this.ManufacturingDate = super.getManufacturingDate();
            this.IsSampleSoftware = super.getIsSampleSoftware();
            this.ConfigurationContainerDownloadsFinished = new Components.RemoteControl.RemoteControlDataPoints.ConfigurationContainerDownloadsFinished$1(c);
            this.SoftwareUpdateDownloadsFinished = new Components.RemoteControl.RemoteControlDataPoints.SoftwareUpdateDownloadsFinished$1(c);
            this.SoftwareUpdateAvailableForInstallation = new Components.RemoteControl.RemoteControlDataPoints.SoftwareUpdateAvailableForInstallation$1(c);
            this.SoftwareUpdateStatus = new Components.RemoteControl.RemoteControlDataPoints.SoftwareUpdateStatus$1(c);
            this.DriveUnitAvailable = new Components.RemoteControl.RemoteControlDataPoints.DriveUnitAvailable$1(c);
            this.DriveUnitInBootloaderAvailable = new Components.RemoteControl.RemoteControlDataPoints.DriveUnitInBootloaderAvailable$1(c);
            this.Battery1Available = new Components.RemoteControl.RemoteControlDataPoints.Battery1Available$1(c);
            this.Battery1InBootloaderAvailable = new Components.RemoteControl.RemoteControlDataPoints.Battery1InBootloaderAvailable$1(c);
            this.Battery2Available = new Components.RemoteControl.RemoteControlDataPoints.Battery2Available$1(c);
            this.Battery2InBootloaderAvailable = new Components.RemoteControl.RemoteControlDataPoints.Battery2InBootloaderAvailable$1(c);
            this.HeadUnitAvailable = new Components.RemoteControl.RemoteControlDataPoints.HeadUnitAvailable$1(c);
            this.HeadUnitInBootloaderAvailable = new Components.RemoteControl.RemoteControlDataPoints.HeadUnitInBootloaderAvailable$1(c);
            this.ConnectModuleAvailable = new Components.RemoteControl.RemoteControlDataPoints.ConnectModuleAvailable$1(c);
            this.ConnectModuleInBootloaderAvailable = new Components.RemoteControl.RemoteControlDataPoints.ConnectModuleInBootloaderAvailable$1(c);
            this.AntiLockBrakeSystemAvailable = new Components.RemoteControl.RemoteControlDataPoints.AntiLockBrakeSystemAvailable$1(c);
            this.AntiLockBrakeSystemInBootloaderAvailable = new Components.RemoteControl.RemoteControlDataPoints.AntiLockBrakeSystemInBootloaderAvailable$1(c);
            this.SoftwareInstallationStateRequested = new Components.RemoteControl.RemoteControlDataPoints.SoftwareInstallationStateRequested$1(c);
            this.DriveUnitUdsIdentificationData = new Components.RemoteControl.RemoteControlDataPoints.DriveUnitUdsIdentificationData$1(c);
            this.Battery1UdsIdentificationData = new Components.RemoteControl.RemoteControlDataPoints.Battery1UdsIdentificationData$1(c);
            this.Battery2UdsIdentificationData = new Components.RemoteControl.RemoteControlDataPoints.Battery2UdsIdentificationData$1(c);
            this.HeadUnitUdsIdentificationData = new Components.RemoteControl.RemoteControlDataPoints.HeadUnitUdsIdentificationData$1(c);
            this.ConnectModuleUdsIdentificationData = new Components.RemoteControl.RemoteControlDataPoints.ConnectModuleUdsIdentificationData$1(c);
            this.AntiLockBrakeSystemUdsIdentificationData = new Components.RemoteControl.RemoteControlDataPoints.AntiLockBrakeSystemUdsIdentificationData$1(c);
            this.KeyExchangePending = new Components.RemoteControl.RemoteControlDataPoints.KeyExchangePending$1(c);
            this.BootloaderErrorStates = new Components.RemoteControl.RemoteControlDataPoints.BootloaderErrorStates$1(c);
            this.RootCertificate = new Components.RemoteControl.RemoteControlDataPoints.RootCertificate$1(c);
            this.Language = new Components.RemoteControl.RemoteControlDataPoints.Language$1(c);
            this.Units = new Components.RemoteControl.RemoteControlDataPoints.Units$1(c);
            this.LedBrightnessConfiguration = new Components.RemoteControl.RemoteControlDataPoints.LedBrightnessConfiguration$1(c);
            this.TimeFormat = new Components.RemoteControl.RemoteControlDataPoints.TimeFormat$1(c);
            this.TimeZone = new Components.RemoteControl.RemoteControlDataPoints.TimeZone$1(c);
            this.Time = new Components.RemoteControl.RemoteControlDataPoints.Time$1(c);
            this.LastStoredTimeResetNonce = new Components.RemoteControl.RemoteControlDataPoints.LastStoredTimeResetNonce$1(c);
            this.BleDevices = (DataPoint)(new Components.RemoteControl.RemoteControlDataPoints.BleDevices$1(c));
            this.BleCentralDatabase = (BikeDataPoint)(new Components.RemoteControl.RemoteControlDataPoints.BleCentralDatabase$1(c));
            this.BleCentralScanFilter = new Components.RemoteControl.RemoteControlDataPoints.BleCentralScanFilter$1(c);
            this.BleCentralScanningEnabled = new Components.RemoteControl.RemoteControlDataPoints.BleCentralScanningEnabled$1(c);
            this.BleCentralGetAvailableDatabaseSlots = new Components.RemoteControl.RemoteControlDataPoints.BleCentralGetAvailableDatabaseSlots$1(c);
            this.BleCentralRssiPollingEnabled = new Components.RemoteControl.RemoteControlDataPoints.BleCentralRssiPollingEnabled$1(c);
            this.RemoteControlFeaturePropertiesRelease4 = new Components.RemoteControl.RemoteControlDataPoints.RemoteControlFeaturePropertiesRelease4$1(c);
            this.InternalBatteryVoltage = new Components.RemoteControl.RemoteControlDataPoints.InternalBatteryVoltage$1(c);
            this.HeadUnitAvailableAtSomePoint = new Components.RemoteControl.RemoteControlDataPoints.HeadUnitAvailableAtSomePoint$1(c);
            this.MaximumBatteriesAvailableAtSomePoint = new Components.RemoteControl.RemoteControlDataPoints.MaximumBatteriesAvailableAtSomePoint$1(c);
            this.ConnectModuleAvailableAtSomePoint = new Components.RemoteControl.RemoteControlDataPoints.ConnectModuleAvailableAtSomePoint$1(c);
            this.SystemLocked = new Components.RemoteControl.RemoteControlDataPoints.SystemLocked$1(c);
            this.SystemLockFeatureEnabled = new Components.RemoteControl.RemoteControlDataPoints.SystemLockFeatureEnabled$1(c);
            this.ButtonEventsEnabled = new Components.RemoteControl.RemoteControlDataPoints.ButtonEventsEnabled$1(c);
            this.LedColors = new Components.RemoteControl.RemoteControlDataPoints.LedColors$1(c);
            this.LedTestModeEnabled = new Components.RemoteControl.RemoteControlDataPoints.LedTestModeEnabled$1(c);
            this.LcdTestMode = new Components.RemoteControl.RemoteControlDataPoints.LcdTestMode$1(c);
            this.AmbientBrightness = new Components.RemoteControl.RemoteControlDataPoints.AmbientBrightness$1(c);
            this.PressedButtons = new Components.RemoteControl.RemoteControlDataPoints.PressedButtons$1(c);
            this.SiLaLedEnabled = new Components.RemoteControl.RemoteControlDataPoints.SiLaLedEnabled$1(c);
            this.ServiceDue = new Components.RemoteControl.RemoteControlDataPoints.ServiceDue$1(c);
            this.AvailableConfigurationBackupSlots = new Components.RemoteControl.RemoteControlDataPoints.AvailableConfigurationBackupSlots$1(c);
            this.FeaturePropertiesRelease1 = new Components.RemoteControl.RemoteControlDataPoints.FeaturePropertiesRelease1$1(c);
            this.FeaturePropertiesRelease2 = new Components.RemoteControl.RemoteControlDataPoints.FeaturePropertiesRelease2$1(c);
            this.ConfiguredMiniRemotes = (DataPoint)(new Components.RemoteControl.RemoteControlDataPoints.ConfiguredMiniRemotes$1(c));
            this.RemoteControlStaticFeatureProperties = new Components.RemoteControl.RemoteControlDataPoints.RemoteControlStaticFeatureProperties$1(c);
            this.CanEShiftDeviceInfo = new Components.RemoteControl.RemoteControlDataPoints.CanEShiftDeviceInfo$1(c);
            this.EShiftAvailableAtSomePoint = new Components.RemoteControl.RemoteControlDataPoints.EShiftAvailableAtSomePoint$1(c);
         }

         @NotNull
         public final BikeDataPoint<UUID> getBikeId() {
            return this.BikeId;
         }

         @NotNull
         @Override
         public BikeDataPoint<String> getProductCode() {
            return this.ProductCode;
         }

         @NotNull
         @Override
         public BikeDataPoint<Semver> getSoftwareVersion() {
            return this.SoftwareVersion;
         }

         @NotNull
         @Override
         public BikeDataPoint<Semver> getHardwareSoftwareVersion() {
            return this.HardwareSoftwareVersion;
         }

         @NotNull
         @Override
         public BikeDataPoint<Semver> getHardwareVersion() {
            return this.HardwareVersion;
         }

         @NotNull
         @Override
         public BikeDataPoint<Semver> getBootloaderSoftwareVersion() {
            return this.BootloaderSoftwareVersion;
         }

         @NotNull
         @Override
         public BikeDataPoint<String> getSerialNumber() {
            return this.SerialNumber;
         }

         @NotNull
         @Override
         public BikeDataPoint<String> getPartNumber() {
            return this.PartNumber;
         }

         @NotNull
         @Override
         public BikeDataPoint<String> getProductName() {
            return this.ProductName;
         }

         @NotNull
         @Override
         public BikeDataPoint<String> getManufacturingDate() {
            return this.ManufacturingDate;
         }

         @NotNull
         @Override
         public BikeDataPoint<Boolean> getIsSampleSoftware() {
            return this.IsSampleSoftware;
         }

         @NotNull
         public final BikeDataPoint<DownloadStatusEnum> getConfigurationContainerDownloadsFinished() {
            return this.ConfigurationContainerDownloadsFinished;
         }

         @NotNull
         public final BikeDataPoint<DownloadStatusEnum> getSoftwareUpdateDownloadsFinished() {
            return this.SoftwareUpdateDownloadsFinished;
         }

         @NotNull
         public final BikeDataPoint<SoftwareUpdateAvailableForInstallationEnum> getSoftwareUpdateAvailableForInstallation() {
            return this.SoftwareUpdateAvailableForInstallation;
         }

         @NotNull
         public final BikeDataPoint<SoftwareUpdateStatus> getSoftwareUpdateStatus() {
            return this.SoftwareUpdateStatus;
         }

         @NotNull
         public final BikeDataPoint<Boolean> getDriveUnitAvailable() {
            return this.DriveUnitAvailable;
         }

         @NotNull
         public final BikeDataPoint<Boolean> getDriveUnitInBootloaderAvailable() {
            return this.DriveUnitInBootloaderAvailable;
         }

         @NotNull
         public final BikeDataPoint<Boolean> getBattery1Available() {
            return this.Battery1Available;
         }

         @NotNull
         public final BikeDataPoint<Boolean> getBattery1InBootloaderAvailable() {
            return this.Battery1InBootloaderAvailable;
         }

         @NotNull
         public final BikeDataPoint<Boolean> getBattery2Available() {
            return this.Battery2Available;
         }

         @NotNull
         public final BikeDataPoint<Boolean> getBattery2InBootloaderAvailable() {
            return this.Battery2InBootloaderAvailable;
         }

         @NotNull
         public final BikeDataPoint<Boolean> getHeadUnitAvailable() {
            return this.HeadUnitAvailable;
         }

         @NotNull
         public final BikeDataPoint<Boolean> getHeadUnitInBootloaderAvailable() {
            return this.HeadUnitInBootloaderAvailable;
         }

         @NotNull
         public final BikeDataPoint<Boolean> getConnectModuleAvailable() {
            return this.ConnectModuleAvailable;
         }

         @NotNull
         public final BikeDataPoint<Boolean> getConnectModuleInBootloaderAvailable() {
            return this.ConnectModuleInBootloaderAvailable;
         }

         @NotNull
         public final BikeDataPoint<Boolean> getAntiLockBrakeSystemAvailable() {
            return this.AntiLockBrakeSystemAvailable;
         }

         @NotNull
         public final BikeDataPoint<Boolean> getAntiLockBrakeSystemInBootloaderAvailable() {
            return this.AntiLockBrakeSystemInBootloaderAvailable;
         }

         @NotNull
         public final BikeDataPoint<Boolean> getSoftwareInstallationStateRequested() {
            return this.SoftwareInstallationStateRequested;
         }

         @NotNull
         public final BikeDataPoint<UdsIdentificationData> getDriveUnitUdsIdentificationData() {
            return this.DriveUnitUdsIdentificationData;
         }

         @NotNull
         public final BikeDataPoint<UdsIdentificationData> getBattery1UdsIdentificationData() {
            return this.Battery1UdsIdentificationData;
         }

         @NotNull
         public final BikeDataPoint<UdsIdentificationData> getBattery2UdsIdentificationData() {
            return this.Battery2UdsIdentificationData;
         }

         @NotNull
         public final BikeDataPoint<UdsIdentificationData> getHeadUnitUdsIdentificationData() {
            return this.HeadUnitUdsIdentificationData;
         }

         @NotNull
         public final BikeDataPoint<UdsIdentificationData> getConnectModuleUdsIdentificationData() {
            return this.ConnectModuleUdsIdentificationData;
         }

         @NotNull
         public final BikeDataPoint<UdsIdentificationData> getAntiLockBrakeSystemUdsIdentificationData() {
            return this.AntiLockBrakeSystemUdsIdentificationData;
         }

         @NotNull
         public final BikeDataPoint<Boolean> getKeyExchangePending() {
            return this.KeyExchangePending;
         }

         @NotNull
         public final BikeDataPoint<BootloaderErrorStates> getBootloaderErrorStates() {
            return this.BootloaderErrorStates;
         }

         @NotNull
         public final BikeDataPoint<CertificateNullable> getRootCertificate() {
            return this.RootCertificate;
         }

         @NotNull
         public final SettableBikeDataPoint<String> getLanguage() {
            return this.Language;
         }

         @NotNull
         public final SettableBikeDataPoint<UnitEnum> getUnits() {
            return this.Units;
         }

         @NotNull
         public final BikeDataPoint<BrightnessConfiguration> getLedBrightnessConfiguration() {
            return this.LedBrightnessConfiguration;
         }

         @NotNull
         public final SettableBikeDataPoint<TimeFormatEnum> getTimeFormat() {
            return this.TimeFormat;
         }

         @NotNull
         public final BikeDataPoint<TimeZone> getTimeZone() {
            return this.TimeZone;
         }

         @NotNull
         public final SettableBikeDataPoint<Timestamp> getTime() {
            return this.Time;
         }

         @NotNull
         public final BikeDataPoint<Long> getLastStoredTimeResetNonce() {
            return this.LastStoredTimeResetNonce;
         }

         @NotNull
         public final DataPoint<List<BleDevice>> getBleDevices() {
            return this.BleDevices;
         }

         @NotNull
         public final BikeDataPoint<List<Integer>> getBleCentralDatabase() {
            return this.BleCentralDatabase;
         }

         @NotNull
         public final SettableBikeDataPoint<BleCentralScanFilters> getBleCentralScanFilter() {
            return this.BleCentralScanFilter;
         }

         @NotNull
         public final SettableBikeDataPoint<Boolean> getBleCentralScanningEnabled() {
            return this.BleCentralScanningEnabled;
         }

         @NotNull
         public final BikeDataPoint<Short> getBleCentralGetAvailableDatabaseSlots() {
            return this.BleCentralGetAvailableDatabaseSlots;
         }

         @NotNull
         public final SettableBikeDataPoint<Boolean> getBleCentralRssiPollingEnabled() {
            return this.BleCentralRssiPollingEnabled;
         }

         @NotNull
         public final BikeDataPoint<RemoteControlFeaturePropertiesRelease4> getRemoteControlFeaturePropertiesRelease4() {
            return this.RemoteControlFeaturePropertiesRelease4;
         }

         @NotNull
         public final BikeDataPoint<Integer> getInternalBatteryVoltage() {
            return this.InternalBatteryVoltage;
         }

         @NotNull
         public final SettableBikeDataPoint<Boolean> getHeadUnitAvailableAtSomePoint() {
            return this.HeadUnitAvailableAtSomePoint;
         }

         @NotNull
         public final SettableBikeDataPoint<Integer> getMaximumBatteriesAvailableAtSomePoint() {
            return this.MaximumBatteriesAvailableAtSomePoint;
         }

         @NotNull
         public final SettableBikeDataPoint<Boolean> getConnectModuleAvailableAtSomePoint() {
            return this.ConnectModuleAvailableAtSomePoint;
         }

         @NotNull
         public final BikeDataPoint<Boolean> getSystemLocked() {
            return this.SystemLocked;
         }

         @NotNull
         public final BikeDataPoint<Boolean> getSystemLockFeatureEnabled() {
            return this.SystemLockFeatureEnabled;
         }

         @NotNull
         public final SettableBikeDataPoint<Boolean> getButtonEventsEnabled() {
            return this.ButtonEventsEnabled;
         }

         @NotNull
         public final SettableBikeDataPoint<List<Integer>> getLedColors() {
            return this.LedColors;
         }

         @NotNull
         public final SettableBikeDataPoint<Boolean> getLedTestModeEnabled() {
            return this.LedTestModeEnabled;
         }

         @NotNull
         public final SettableBikeDataPoint<LcdTestModeEnum> getLcdTestMode() {
            return this.LcdTestMode;
         }

         @NotNull
         public final BikeDataPoint<Integer> getAmbientBrightness() {
            return this.AmbientBrightness;
         }

         @NotNull
         public final BikeDataPoint<ListOfButtons> getPressedButtons() {
            return this.PressedButtons;
         }

         @NotNull
         public final BikeDataPoint<Boolean> getSiLaLedEnabled() {
            return this.SiLaLedEnabled;
         }

         @NotNull
         public final SettableBikeDataPoint<ServiceDue> getServiceDue() {
            return this.ServiceDue;
         }

         @NotNull
         public final BikeDataPoint<Short> getAvailableConfigurationBackupSlots() {
            return this.AvailableConfigurationBackupSlots;
         }

         @NotNull
         public final BikeDataPoint<RemoteControlFeaturePropertiesRelease1> getFeaturePropertiesRelease1() {
            return this.FeaturePropertiesRelease1;
         }

         @NotNull
         public final BikeDataPoint<RemoteControlFeaturePropertiesRelease2> getFeaturePropertiesRelease2() {
            return this.FeaturePropertiesRelease2;
         }

         @NotNull
         public final DataPoint<List<Components.RemoteControl.MiniRemote>> getConfiguredMiniRemotes() {
            return this.ConfiguredMiniRemotes;
         }

         @NotNull
         public final BikeDataPoint<RemoteControlStaticFeatureProperties> getRemoteControlStaticFeatureProperties() {
            return this.RemoteControlStaticFeatureProperties;
         }

         @NotNull
         public final DataPoint<ThirdPartyDeviceInfo> getCanEShiftDeviceInfo() {
            return this.CanEShiftDeviceInfo;
         }

         @NotNull
         public final SettableBikeDataPoint<EShiftAvailableAtSomePoint> getEShiftAvailableAtSomePoint() {
            return this.EShiftAvailableAtSomePoint;
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlDataPoints$AmbientBrightness$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class AmbientBrightness$1 extends BikeDataPoint<Integer> {
            private final URI baseAddress;

            AmbientBrightness$1(Components.RemoteControl $c) {
               this.baseAddress = $c.getBase().resolve("AmbientBrightness/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlDataPoints$AntiLockBrakeSystemAvailable$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class AntiLockBrakeSystemAvailable$1 extends BikeDataPoint<Boolean> {
            private final URI baseAddress;

            AntiLockBrakeSystemAvailable$1(Components.RemoteControl $c) {
               this.baseAddress = $c.getBase().resolve("AntiLockBrakeSystemAvailable/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlDataPoints$AntiLockBrakeSystemInBootloaderAvailable$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class AntiLockBrakeSystemInBootloaderAvailable$1 extends BikeDataPoint<Boolean> {
            private final URI baseAddress;

            AntiLockBrakeSystemInBootloaderAvailable$1(Components.RemoteControl $c) {
               this.baseAddress = $c.getBase().resolve("AntiLockBrakeSystemInBootloaderAvailable/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlDataPoints$AntiLockBrakeSystemUdsIdentificationData$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "Lcom/bosch/ebike/bes3/messagebus/UdsIdentificationData;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class AntiLockBrakeSystemUdsIdentificationData$1 extends BikeDataPoint<UdsIdentificationData> {
            private final URI baseAddress;

            AntiLockBrakeSystemUdsIdentificationData$1(Components.RemoteControl $c) {
               this.baseAddress = $c.getBase().resolve("AntiLockBrakeSystemUdsIdentificationData/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlDataPoints$AvailableConfigurationBackupSlots$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class AvailableConfigurationBackupSlots$1 extends BikeDataPoint<Short> {
            private final URI baseAddress;

            AvailableConfigurationBackupSlots$1(Components.RemoteControl $c) {
               this.baseAddress = $c.getBase().resolve("AvailableConfigurationBackupSlots/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlDataPoints$Battery1Available$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class Battery1Available$1 extends BikeDataPoint<Boolean> {
            private final URI baseAddress;

            Battery1Available$1(Components.RemoteControl $c) {
               this.baseAddress = $c.getBase().resolve("Battery1Available/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlDataPoints$Battery1InBootloaderAvailable$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class Battery1InBootloaderAvailable$1 extends BikeDataPoint<Boolean> {
            private final URI baseAddress;

            Battery1InBootloaderAvailable$1(Components.RemoteControl $c) {
               this.baseAddress = $c.getBase().resolve("Battery1InBootloaderAvailable/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlDataPoints$Battery1UdsIdentificationData$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "Lcom/bosch/ebike/bes3/messagebus/UdsIdentificationData;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class Battery1UdsIdentificationData$1 extends BikeDataPoint<UdsIdentificationData> {
            private final URI baseAddress;

            Battery1UdsIdentificationData$1(Components.RemoteControl $c) {
               this.baseAddress = $c.getBase().resolve("Battery1UdsIdentificationData/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlDataPoints$Battery2Available$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class Battery2Available$1 extends BikeDataPoint<Boolean> {
            private final URI baseAddress;

            Battery2Available$1(Components.RemoteControl $c) {
               this.baseAddress = $c.getBase().resolve("Battery2Available/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlDataPoints$Battery2InBootloaderAvailable$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class Battery2InBootloaderAvailable$1 extends BikeDataPoint<Boolean> {
            private final URI baseAddress;

            Battery2InBootloaderAvailable$1(Components.RemoteControl $c) {
               this.baseAddress = $c.getBase().resolve("Battery2InBootloaderAvailable/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlDataPoints$Battery2UdsIdentificationData$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "Lcom/bosch/ebike/bes3/messagebus/UdsIdentificationData;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class Battery2UdsIdentificationData$1 extends BikeDataPoint<UdsIdentificationData> {
            private final URI baseAddress;

            Battery2UdsIdentificationData$1(Components.RemoteControl $c) {
               this.baseAddress = $c.getBase().resolve("Battery2UdsIdentificationData/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlDataPoints$BikeId$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "Ljava/util/UUID;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class BikeId$1 extends BikeDataPoint<UUID> {
            private final URI baseAddress;

            BikeId$1(Components.RemoteControl $c) {
               this.baseAddress = $c.getBase().resolve("BikeId/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001R\u001c\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlDataPoints$BleCentralDatabase$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class BleCentralDatabase$1 extends BikeDataPoint<List<? extends Integer>> {
            private final URI baseAddress;

            BleCentralDatabase$1(Components.RemoteControl $c) {
               this.baseAddress = $c.getBase().resolve("BleCentralDatabase/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlDataPoints$BleCentralGetAvailableDatabaseSlots$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class BleCentralGetAvailableDatabaseSlots$1 extends BikeDataPoint<Short> {
            private final URI baseAddress;

            BleCentralGetAvailableDatabaseSlots$1(Components.RemoteControl $c) {
               this.baseAddress = $c.getBase().resolve("BleCentralGetAvailableDatabaseSlots/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlDataPoints$BleCentralRssiPollingEnabled$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/SettableBikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class BleCentralRssiPollingEnabled$1 extends SettableBikeDataPoint<Boolean> {
            private final URI baseAddress;

            BleCentralRssiPollingEnabled$1(Components.RemoteControl $c) {
               this.baseAddress = $c.getBase().resolve("BleCentralRssiPollingEnabled/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlDataPoints$BleCentralScanFilter$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/SettableBikeDataPoint;",
                  "Lcom/bosch/ebike/bes3/messagebus/BleCentralScanFilters;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class BleCentralScanFilter$1 extends SettableBikeDataPoint<BleCentralScanFilters> {
            private final URI baseAddress;

            BleCentralScanFilter$1(Components.RemoteControl $c) {
               this.baseAddress = $c.getBase().resolve("BleCentralScanFilter/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlDataPoints$BleCentralScanningEnabled$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/SettableBikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class BleCentralScanningEnabled$1 extends SettableBikeDataPoint<Boolean> {
            private final URI baseAddress;

            BleCentralScanningEnabled$1(Components.RemoteControl $c) {
               this.baseAddress = $c.getBase().resolve("BleCentralScanningEnabled/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001R\u001c\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlDataPoints$BleDevices$1",
                  "Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
                  "",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ble/BleDevice;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class BleDevices$1 extends DataPoint<List<? extends BleDevice>> {
            private final URI baseAddress;

            BleDevices$1(Components.RemoteControl $c) {
               this.baseAddress = $c.getBase().resolve("BleDevices/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlDataPoints$BootloaderErrorStates$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "Lcom/bosch/ebike/bes3/messagebus/BootloaderErrorStates;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class BootloaderErrorStates$1 extends BikeDataPoint<BootloaderErrorStates> {
            private final URI baseAddress;

            BootloaderErrorStates$1(Components.RemoteControl $c) {
               this.baseAddress = $c.getBase().resolve("BootloaderErrorStates/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlDataPoints$ButtonEventsEnabled$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/SettableBikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class ButtonEventsEnabled$1 extends SettableBikeDataPoint<Boolean> {
            private final URI baseAddress;

            ButtonEventsEnabled$1(Components.RemoteControl $c) {
               this.baseAddress = $c.getBase().resolve("ButtonEventsEnabled/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlDataPoints$CanEShiftDeviceInfo$1",
                  "Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ThirdPartyDeviceInfo;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class CanEShiftDeviceInfo$1 extends DataPoint<ThirdPartyDeviceInfo> {
            private final URI baseAddress;

            CanEShiftDeviceInfo$1(Components.RemoteControl $c) {
               this.baseAddress = $c.getBase().resolve("CanEShiftDeviceInfo/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlDataPoints$ConfigurationContainerDownloadsFinished$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "Lcom/bosch/ebike/bes3/messagebus/DownloadStatusEnumType$DownloadStatusEnum;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class ConfigurationContainerDownloadsFinished$1 extends BikeDataPoint<DownloadStatusEnum> {
            private final URI baseAddress;

            ConfigurationContainerDownloadsFinished$1(Components.RemoteControl $c) {
               this.baseAddress = $c.getBase().resolve("ConfigurationContainerDownloadsFinished/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001R\u001c\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlDataPoints$ConfiguredMiniRemotes$1",
                  "Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
                  "",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$MiniRemote;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class ConfiguredMiniRemotes$1 extends DataPoint<List<? extends Components.RemoteControl.MiniRemote>> {
            private final URI baseAddress;

            ConfiguredMiniRemotes$1(Components.RemoteControl $c) {
               this.baseAddress = $c.getBase().resolve("ConfiguredMiniRemotes/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlDataPoints$ConnectModuleAvailable$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class ConnectModuleAvailable$1 extends BikeDataPoint<Boolean> {
            private final URI baseAddress;

            ConnectModuleAvailable$1(Components.RemoteControl $c) {
               this.baseAddress = $c.getBase().resolve("ConnectModuleAvailable/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlDataPoints$ConnectModuleAvailableAtSomePoint$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/SettableBikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class ConnectModuleAvailableAtSomePoint$1 extends SettableBikeDataPoint<Boolean> {
            private final URI baseAddress;

            ConnectModuleAvailableAtSomePoint$1(Components.RemoteControl $c) {
               this.baseAddress = $c.getBase().resolve("ConnectModuleAvailableAtSomePoint/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlDataPoints$ConnectModuleInBootloaderAvailable$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class ConnectModuleInBootloaderAvailable$1 extends BikeDataPoint<Boolean> {
            private final URI baseAddress;

            ConnectModuleInBootloaderAvailable$1(Components.RemoteControl $c) {
               this.baseAddress = $c.getBase().resolve("ConnectModuleInBootloaderAvailable/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlDataPoints$ConnectModuleUdsIdentificationData$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "Lcom/bosch/ebike/bes3/messagebus/UdsIdentificationData;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class ConnectModuleUdsIdentificationData$1 extends BikeDataPoint<UdsIdentificationData> {
            private final URI baseAddress;

            ConnectModuleUdsIdentificationData$1(Components.RemoteControl $c) {
               this.baseAddress = $c.getBase().resolve("ConnectModuleUdsIdentificationData/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlDataPoints$DriveUnitAvailable$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class DriveUnitAvailable$1 extends BikeDataPoint<Boolean> {
            private final URI baseAddress;

            DriveUnitAvailable$1(Components.RemoteControl $c) {
               this.baseAddress = $c.getBase().resolve("DriveUnitAvailable/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlDataPoints$DriveUnitInBootloaderAvailable$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class DriveUnitInBootloaderAvailable$1 extends BikeDataPoint<Boolean> {
            private final URI baseAddress;

            DriveUnitInBootloaderAvailable$1(Components.RemoteControl $c) {
               this.baseAddress = $c.getBase().resolve("DriveUnitInBootloaderAvailable/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlDataPoints$DriveUnitUdsIdentificationData$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "Lcom/bosch/ebike/bes3/messagebus/UdsIdentificationData;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class DriveUnitUdsIdentificationData$1 extends BikeDataPoint<UdsIdentificationData> {
            private final URI baseAddress;

            DriveUnitUdsIdentificationData$1(Components.RemoteControl $c) {
               this.baseAddress = $c.getBase().resolve("DriveUnitUdsIdentificationData/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlDataPoints$EShiftAvailableAtSomePoint$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/SettableBikeDataPoint;",
                  "Lcom/bosch/ebike/bes3/messagebus/EShiftAvailableAtSomePoint;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class EShiftAvailableAtSomePoint$1 extends SettableBikeDataPoint<EShiftAvailableAtSomePoint> {
            private final URI baseAddress;

            EShiftAvailableAtSomePoint$1(Components.RemoteControl $c) {
               this.baseAddress = $c.getBase().resolve("EShiftAvailableAtSomePoint/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlDataPoints$FeaturePropertiesRelease1$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "Lcom/bosch/ebike/bes3/messagebus/RemoteControlFeaturePropertiesRelease1;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class FeaturePropertiesRelease1$1 extends BikeDataPoint<RemoteControlFeaturePropertiesRelease1> {
            private final URI baseAddress;

            FeaturePropertiesRelease1$1(Components.RemoteControl $c) {
               this.baseAddress = $c.getBase().resolve("FeaturePropertiesRelease1/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlDataPoints$FeaturePropertiesRelease2$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "Lcom/bosch/ebike/bes3/messagebus/RemoteControlFeaturePropertiesRelease2;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class FeaturePropertiesRelease2$1 extends BikeDataPoint<RemoteControlFeaturePropertiesRelease2> {
            private final URI baseAddress;

            FeaturePropertiesRelease2$1(Components.RemoteControl $c) {
               this.baseAddress = $c.getBase().resolve("FeaturePropertiesRelease2/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlDataPoints$HeadUnitAvailable$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class HeadUnitAvailable$1 extends BikeDataPoint<Boolean> {
            private final URI baseAddress;

            HeadUnitAvailable$1(Components.RemoteControl $c) {
               this.baseAddress = $c.getBase().resolve("HeadUnitAvailable/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlDataPoints$HeadUnitAvailableAtSomePoint$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/SettableBikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class HeadUnitAvailableAtSomePoint$1 extends SettableBikeDataPoint<Boolean> {
            private final URI baseAddress;

            HeadUnitAvailableAtSomePoint$1(Components.RemoteControl $c) {
               this.baseAddress = $c.getBase().resolve("HeadUnitAvailableAtSomePoint/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlDataPoints$HeadUnitInBootloaderAvailable$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class HeadUnitInBootloaderAvailable$1 extends BikeDataPoint<Boolean> {
            private final URI baseAddress;

            HeadUnitInBootloaderAvailable$1(Components.RemoteControl $c) {
               this.baseAddress = $c.getBase().resolve("HeadUnitInBootloaderAvailable/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlDataPoints$HeadUnitUdsIdentificationData$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "Lcom/bosch/ebike/bes3/messagebus/UdsIdentificationData;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class HeadUnitUdsIdentificationData$1 extends BikeDataPoint<UdsIdentificationData> {
            private final URI baseAddress;

            HeadUnitUdsIdentificationData$1(Components.RemoteControl $c) {
               this.baseAddress = $c.getBase().resolve("HeadUnitUdsIdentificationData/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlDataPoints$InternalBatteryVoltage$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class InternalBatteryVoltage$1 extends BikeDataPoint<Integer> {
            private final URI baseAddress;

            InternalBatteryVoltage$1(Components.RemoteControl $c) {
               this.baseAddress = $c.getBase().resolve("InternalBatteryVoltage/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlDataPoints$KeyExchangePending$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class KeyExchangePending$1 extends BikeDataPoint<Boolean> {
            private final URI baseAddress;

            KeyExchangePending$1(Components.RemoteControl $c) {
               this.baseAddress = $c.getBase().resolve("KeyExchangePending/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlDataPoints$Language$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/SettableBikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class Language$1 extends SettableBikeDataPoint<String> {
            private final URI baseAddress;

            Language$1(Components.RemoteControl $c) {
               this.baseAddress = $c.getBase().resolve("Language/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlDataPoints$LastStoredTimeResetNonce$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class LastStoredTimeResetNonce$1 extends BikeDataPoint<Long> {
            private final URI baseAddress;

            LastStoredTimeResetNonce$1(Components.RemoteControl $c) {
               this.baseAddress = $c.getBase().resolve("LastStoredTimeResetNonce/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlDataPoints$LcdTestMode$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/SettableBikeDataPoint;",
                  "Lcom/bosch/ebike/bes3/messagebus/LcdTestModeEnumType$LcdTestModeEnum;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class LcdTestMode$1 extends SettableBikeDataPoint<LcdTestModeEnum> {
            private final URI baseAddress;

            LcdTestMode$1(Components.RemoteControl $c) {
               this.baseAddress = $c.getBase().resolve("LcdTestMode/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlDataPoints$LedBrightnessConfiguration$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "Lcom/bosch/ebike/bes3/messagebus/BrightnessConfiguration;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class LedBrightnessConfiguration$1 extends BikeDataPoint<BrightnessConfiguration> {
            private final URI baseAddress;

            LedBrightnessConfiguration$1(Components.RemoteControl $c) {
               this.baseAddress = $c.getBase().resolve("LedBrightnessConfiguration/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001R\u001c\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlDataPoints$LedColors$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/SettableBikeDataPoint;",
                  "",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class LedColors$1 extends SettableBikeDataPoint<List<Integer>> {
            private final URI baseAddress;

            LedColors$1(Components.RemoteControl $c) {
               this.baseAddress = $c.getBase().resolve("LedColors/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlDataPoints$LedTestModeEnabled$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/SettableBikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class LedTestModeEnabled$1 extends SettableBikeDataPoint<Boolean> {
            private final URI baseAddress;

            LedTestModeEnabled$1(Components.RemoteControl $c) {
               this.baseAddress = $c.getBase().resolve("LedTestModeEnabled/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlDataPoints$MaximumBatteriesAvailableAtSomePoint$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/SettableBikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class MaximumBatteriesAvailableAtSomePoint$1 extends SettableBikeDataPoint<Integer> {
            private final URI baseAddress;

            MaximumBatteriesAvailableAtSomePoint$1(Components.RemoteControl $c) {
               this.baseAddress = $c.getBase().resolve("MaximumBatteriesAvailableAtSomePoint/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlDataPoints$PressedButtons$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "Lcom/bosch/ebike/bes3/messagebus/ListOfButtons;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class PressedButtons$1 extends BikeDataPoint<ListOfButtons> {
            private final URI baseAddress;

            PressedButtons$1(Components.RemoteControl $c) {
               this.baseAddress = $c.getBase().resolve("PressedButtons/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlDataPoints$RemoteControlFeaturePropertiesRelease4$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "Lcom/bosch/ebike/bes3/messagebus/RemoteControlFeaturePropertiesRelease4;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class RemoteControlFeaturePropertiesRelease4$1 extends BikeDataPoint<RemoteControlFeaturePropertiesRelease4> {
            private final URI baseAddress;

            RemoteControlFeaturePropertiesRelease4$1(Components.RemoteControl $c) {
               this.baseAddress = $c.getBase().resolve("RemoteControlFeaturePropertiesRelease4/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlDataPoints$RemoteControlStaticFeatureProperties$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "Lcom/bosch/ebike/bes3/messagebus/RemoteControlStaticFeatureProperties;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class RemoteControlStaticFeatureProperties$1 extends BikeDataPoint<RemoteControlStaticFeatureProperties> {
            private final URI baseAddress;

            RemoteControlStaticFeatureProperties$1(Components.RemoteControl $c) {
               this.baseAddress = $c.getBase().resolve("RemoteControlStaticFeatureProperties/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlDataPoints$RootCertificate$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "Lcom/bosch/ebike/bes3/messagebus/CertificateNullable;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class RootCertificate$1 extends BikeDataPoint<CertificateNullable> {
            private final URI baseAddress;

            RootCertificate$1(Components.RemoteControl $c) {
               this.baseAddress = $c.getBase().resolve("RootCertificate/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlDataPoints$ServiceDue$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/SettableBikeDataPoint;",
                  "Lcom/bosch/ebike/bes3/messagebus/ServiceDue;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class ServiceDue$1 extends SettableBikeDataPoint<ServiceDue> {
            private final URI baseAddress;

            ServiceDue$1(Components.RemoteControl $c) {
               this.baseAddress = $c.getBase().resolve("ServiceDue/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlDataPoints$SiLaLedEnabled$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class SiLaLedEnabled$1 extends BikeDataPoint<Boolean> {
            private final URI baseAddress;

            SiLaLedEnabled$1(Components.RemoteControl $c) {
               this.baseAddress = $c.getBase().resolve("SiLaLedEnabled/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlDataPoints$SoftwareInstallationStateRequested$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class SoftwareInstallationStateRequested$1 extends BikeDataPoint<Boolean> {
            private final URI baseAddress;

            SoftwareInstallationStateRequested$1(Components.RemoteControl $c) {
               this.baseAddress = $c.getBase().resolve("SoftwareInstallationStateRequested/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlDataPoints$SoftwareUpdateAvailableForInstallation$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "Lcom/bosch/ebike/bes3/messagebus/SoftwareUpdateAvailableForInstallationEnumType$SoftwareUpdateAvailableForInstallationEnum;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class SoftwareUpdateAvailableForInstallation$1 extends BikeDataPoint<SoftwareUpdateAvailableForInstallationEnum> {
            private final URI baseAddress;

            SoftwareUpdateAvailableForInstallation$1(Components.RemoteControl $c) {
               this.baseAddress = $c.getBase().resolve("SoftwareUpdateAvailableForInstallation/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlDataPoints$SoftwareUpdateDownloadsFinished$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "Lcom/bosch/ebike/bes3/messagebus/DownloadStatusEnumType$DownloadStatusEnum;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class SoftwareUpdateDownloadsFinished$1 extends BikeDataPoint<DownloadStatusEnum> {
            private final URI baseAddress;

            SoftwareUpdateDownloadsFinished$1(Components.RemoteControl $c) {
               this.baseAddress = $c.getBase().resolve("SoftwareUpdateDownloadsFinished/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlDataPoints$SoftwareUpdateStatus$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "Lcom/bosch/ebike/bes3/messagebus/SoftwareUpdateStatus;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class SoftwareUpdateStatus$1 extends BikeDataPoint<SoftwareUpdateStatus> {
            private final URI baseAddress;

            SoftwareUpdateStatus$1(Components.RemoteControl $c) {
               this.baseAddress = $c.getBase().resolve("SoftwareUpdateStatus/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlDataPoints$SystemLockFeatureEnabled$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class SystemLockFeatureEnabled$1 extends BikeDataPoint<Boolean> {
            private final URI baseAddress;

            SystemLockFeatureEnabled$1(Components.RemoteControl $c) {
               this.baseAddress = $c.getBase().resolve("SystemLockFeatureEnabled/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlDataPoints$SystemLocked$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class SystemLocked$1 extends BikeDataPoint<Boolean> {
            private final URI baseAddress;

            SystemLocked$1(Components.RemoteControl $c) {
               this.baseAddress = $c.getBase().resolve("SystemLocked/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlDataPoints$Time$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/SettableBikeDataPoint;",
                  "Lcom/bosch/ebike/bes3/messagebus/Timestamp;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class Time$1 extends SettableBikeDataPoint<Timestamp> {
            private final URI baseAddress;

            Time$1(Components.RemoteControl $c) {
               this.baseAddress = $c.getBase().resolve("Time/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlDataPoints$TimeFormat$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/SettableBikeDataPoint;",
                  "Lcom/bosch/ebike/bes3/messagebus/TimeFormatEnumType$TimeFormatEnum;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class TimeFormat$1 extends SettableBikeDataPoint<TimeFormatEnum> {
            private final URI baseAddress;

            TimeFormat$1(Components.RemoteControl $c) {
               this.baseAddress = $c.getBase().resolve("TimeFormat/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlDataPoints$TimeZone$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
                  "Lcom/bosch/ebike/bes3/messagebus/TimeZone;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class TimeZone$1 extends BikeDataPoint<TimeZone> {
            private final URI baseAddress;

            TimeZone$1(Components.RemoteControl $c) {
               this.baseAddress = $c.getBase().resolve("TimeZone/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlDataPoints$Units$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/SettableBikeDataPoint;",
                  "Lcom/bosch/ebike/bes3/messagebus/UnitEnumType$UnitEnum;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class Units$1 extends SettableBikeDataPoint<UnitEnum> {
            private final URI baseAddress;

            Units$1(Components.RemoteControl $c) {
               this.baseAddress = $c.getBase().resolve("Units/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0007R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0007R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u0004\u00f8\u0001\u0000\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0007R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0007\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u001a",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlEvents;",
               "",
               "()V",
               "BleCentralBatteryServiceChanged",
               "Lcom/bosch/ebike/diagnostic/common/bus/Event;",
               "Lcom/bosch/ebike/bes3/messagebus/BleCentralPeripheralBatteryServiceChanged;",
               "getBleCentralBatteryServiceChanged",
               "()Lcom/bosch/ebike/diagnostic/common/bus/Event;",
               "BleCentralConfigurationDataChanged",
               "Lcom/bosch/ebike/bes3/messagebus/BleCentralPeripheralConfigurationDataChanged;",
               "getBleCentralConfigurationDataChanged",
               "BleCentralConnectionDataChanged",
               "Lcom/bosch/ebike/bes3/messagebus/BleCentralPeripheralConnectionDataChanged;",
               "getBleCentralConnectionDataChanged",
               "BleCentralRssiChanged",
               "Lcom/bosch/ebike/bes3/messagebus/BleCentralPeripheralRssiChanged;",
               "getBleCentralRssiChanged",
               "BleCentralScanResults",
               "Lcom/bosch/ebike/bes3/messagebus/BleCentralScanResult;",
               "getBleCentralScanResults",
               "BlePeripheralDatabaseEntryUpdated",
               "Lkotlin/UByte;",
               "getBlePeripheralDatabaseEntryUpdated",
               "ButtonEvent",
               "Lcom/bosch/ebike/bes3/messagebus/ButtonEvent;",
               "getButtonEvent",
               "domain-framework"
         }
      )
      public static final class RemoteControlEvents {
         @NotNull
         private final Event<ButtonEvent> ButtonEvent = new Components.RemoteControl.RemoteControlEvents.ButtonEvent$1();
         @NotNull
         private final Event<BleCentralPeripheralConnectionDataChanged> BleCentralConnectionDataChanged = new Components.RemoteControl.RemoteControlEvents.BleCentralConnectionDataChanged$1();
         @NotNull
         private final Event<BleCentralPeripheralConfigurationDataChanged> BleCentralConfigurationDataChanged = new Components.RemoteControl.RemoteControlEvents.BleCentralConfigurationDataChanged$1();
         @NotNull
         private final Event<BleCentralPeripheralBatteryServiceChanged> BleCentralBatteryServiceChanged = new Components.RemoteControl.RemoteControlEvents.BleCentralBatteryServiceChanged$1();
         @NotNull
         private final Event<BleCentralPeripheralRssiChanged> BleCentralRssiChanged = new Components.RemoteControl.RemoteControlEvents.BleCentralRssiChanged$1();
         @NotNull
         private final Event<BleCentralScanResult> BleCentralScanResults = new Components.RemoteControl.RemoteControlEvents.BleCentralScanResults$1();
         @NotNull
         private final Event<UByte> BlePeripheralDatabaseEntryUpdated = new Components.RemoteControl.RemoteControlEvents.BlePeripheralDatabaseEntryUpdated$1();

         @NotNull
         public final Event<ButtonEvent> getButtonEvent() {
            return this.ButtonEvent;
         }

         @NotNull
         public final Event<BleCentralPeripheralConnectionDataChanged> getBleCentralConnectionDataChanged() {
            return this.BleCentralConnectionDataChanged;
         }

         @NotNull
         public final Event<BleCentralPeripheralConfigurationDataChanged> getBleCentralConfigurationDataChanged() {
            return this.BleCentralConfigurationDataChanged;
         }

         @NotNull
         public final Event<BleCentralPeripheralBatteryServiceChanged> getBleCentralBatteryServiceChanged() {
            return this.BleCentralBatteryServiceChanged;
         }

         @NotNull
         public final Event<BleCentralPeripheralRssiChanged> getBleCentralRssiChanged() {
            return this.BleCentralRssiChanged;
         }

         @NotNull
         public final Event<BleCentralScanResult> getBleCentralScanResults() {
            return this.BleCentralScanResults;
         }

         @NotNull
         public final Event<UByte> getBlePeripheralDatabaseEntryUpdated() {
            return this.BlePeripheralDatabaseEntryUpdated;
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001\u00a8\u0006\u0003",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlEvents$BleCentralBatteryServiceChanged$1",
                  "Lcom/bosch/ebike/diagnostic/common/bus/Event;",
                  "Lcom/bosch/ebike/bes3/messagebus/BleCentralPeripheralBatteryServiceChanged;",
                  "domain-framework"
            }
         )
         public static final class BleCentralBatteryServiceChanged$1 extends Event<BleCentralPeripheralBatteryServiceChanged> {
            BleCentralBatteryServiceChanged$1() {
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001\u00a8\u0006\u0003",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlEvents$BleCentralConfigurationDataChanged$1",
                  "Lcom/bosch/ebike/diagnostic/common/bus/Event;",
                  "Lcom/bosch/ebike/bes3/messagebus/BleCentralPeripheralConfigurationDataChanged;",
                  "domain-framework"
            }
         )
         public static final class BleCentralConfigurationDataChanged$1 extends Event<BleCentralPeripheralConfigurationDataChanged> {
            BleCentralConfigurationDataChanged$1() {
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001\u00a8\u0006\u0003",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlEvents$BleCentralConnectionDataChanged$1",
                  "Lcom/bosch/ebike/diagnostic/common/bus/Event;",
                  "Lcom/bosch/ebike/bes3/messagebus/BleCentralPeripheralConnectionDataChanged;",
                  "domain-framework"
            }
         )
         public static final class BleCentralConnectionDataChanged$1 extends Event<BleCentralPeripheralConnectionDataChanged> {
            BleCentralConnectionDataChanged$1() {
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001\u00a8\u0006\u0003",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlEvents$BleCentralRssiChanged$1",
                  "Lcom/bosch/ebike/diagnostic/common/bus/Event;",
                  "Lcom/bosch/ebike/bes3/messagebus/BleCentralPeripheralRssiChanged;",
                  "domain-framework"
            }
         )
         public static final class BleCentralRssiChanged$1 extends Event<BleCentralPeripheralRssiChanged> {
            BleCentralRssiChanged$1() {
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001\u00a8\u0006\u0003",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlEvents$BleCentralScanResults$1",
                  "Lcom/bosch/ebike/diagnostic/common/bus/Event;",
                  "Lcom/bosch/ebike/bes3/messagebus/BleCentralScanResult;",
                  "domain-framework"
            }
         )
         public static final class BleCentralScanResults$1 extends Event<BleCentralScanResult> {
            BleCentralScanResults$1() {
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001\u00f8\u0001\u0000\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u0003",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlEvents$BlePeripheralDatabaseEntryUpdated$1",
                  "Lcom/bosch/ebike/diagnostic/common/bus/Event;",
                  "Lkotlin/UByte;",
                  "domain-framework"
            }
         )
         public static final class BlePeripheralDatabaseEntryUpdated$1 extends Event<UByte> {
            BlePeripheralDatabaseEntryUpdated$1() {
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001\u00a8\u0006\u0003",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlEvents$ButtonEvent$1",
                  "Lcom/bosch/ebike/diagnostic/common/bus/Event;",
                  "Lcom/bosch/ebike/bes3/messagebus/ButtonEvent;",
                  "domain-framework"
            }
         )
         public static final class ButtonEvent$1 extends Event<ButtonEvent> {
            ButtonEvent$1() {
            }
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u00b6\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001d\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u001d\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\f0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\nR\u001d\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\f0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\nR\u001d\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\f0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\nR\u001d\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\f0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\nR\u001d\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00180\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\nR\u001d\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u001b0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\nR\u001d\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u001e0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\nR\u001d\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020!0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010\nR\u001d\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020$0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010\nR\u001d\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\f0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b'\u0010\nR\u001d\u0010(\u001a\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020+0)\u00a2\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u001d\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020/0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b0\u0010\nR\u001d\u00101\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020/0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b2\u0010\nR\u001d\u00103\u001a\u000e\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u0002050\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b6\u0010\nR\u001d\u00107\u001a\u000e\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u0002050\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b8\u0010\nR\u001d\u00109\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b:\u0010\nR\u001d\u0010;\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020<0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b=\u0010\nR\u001d\u0010>\u001a\u000e\u0012\u0004\u0012\u00020?\u0012\u0004\u0012\u00020@0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\bA\u0010\nR\u001d\u0010B\u001a\u000e\u0012\u0004\u0012\u00020C\u0012\u0004\u0012\u00020D0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\bE\u0010\nR\u001d\u0010F\u001a\u000e\u0012\u0004\u0012\u00020G\u0012\u0004\u0012\u00020/0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\bH\u0010\nR\u001d\u0010I\u001a\u000e\u0012\u0004\u0012\u00020J\u0012\u0004\u0012\u00020\f0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\bK\u0010\nR\u001d\u0010L\u001a\u000e\u0012\u0004\u0012\u00020M\u0012\u0004\u0012\u00020/0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\bN\u0010\n\u00a8\u0006O",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlMethods;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentMethods;",
               "c",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl;",
               "(Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl;)V",
               "BleCentralBookmark",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeMethod;",
               "Lcom/bosch/ebike/bes3/messagebus/BleCentralBookmarkParameter;",
               "Lcom/bosch/ebike/bes3/messagebus/BleCentralPeripheralIdentifierNullable;",
               "getBleCentralBookmark",
               "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeMethod;",
               "BleCentralClearDatabase",
               "",
               "getBleCentralClearDatabase",
               "BleCentralConnect",
               "Lcom/bosch/ebike/bes3/messagebus/BleCentralPeripheralIdentifier;",
               "getBleCentralConnect",
               "BleCentralDisableAutoReconnect",
               "getBleCentralDisableAutoReconnect",
               "BleCentralDisconnect",
               "getBleCentralDisconnect",
               "BleCentralEnableAutoReconnect",
               "getBleCentralEnableAutoReconnect",
               "BleCentralGetBatteryService",
               "Lcom/bosch/ebike/bes3/messagebus/BleBatteryServiceNullable;",
               "getBleCentralGetBatteryService",
               "BleCentralGetBoschDeviceInformationService",
               "Lcom/bosch/ebike/bes3/messagebus/BleBoschDeviceInformationServiceNullable;",
               "getBleCentralGetBoschDeviceInformationService",
               "BleCentralGetConfigurationData",
               "Lcom/bosch/ebike/bes3/messagebus/BleCentralPeripheralConfigurationDataNullable;",
               "getBleCentralGetConfigurationData",
               "BleCentralGetConnectionData",
               "Lcom/bosch/ebike/bes3/messagebus/BleCentralPeripheralConnectionDataNullable;",
               "getBleCentralGetConnectionData",
               "BleCentralGetDeviceInformationService",
               "Lcom/bosch/ebike/bes3/messagebus/BleDeviceInformationServiceNullable;",
               "getBleCentralGetDeviceInformationService",
               "BleCentralUnbookmark",
               "getBleCentralUnbookmark",
               "BleIdentifierForDevice",
               "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BleDeviceIdentifier;",
               "",
               "getBleIdentifierForDevice",
               "()Lcom/bosch/ebike/diagnostic/common/bus/Method;",
               "CancelConfigurationContainerDownloads",
               "",
               "getCancelConfigurationContainerDownloads",
               "CancelSoftwareUpdateDownloads",
               "getCancelSoftwareUpdateDownloads",
               "DownloadConfigurationContainer",
               "",
               "Lcom/bosch/ebike/bes3/messagebus/DownloadRequestReturnEnumType$DownloadRequestReturnEnum;",
               "getDownloadConfigurationContainer",
               "DownloadSoftwareUpdateManifest",
               "getDownloadSoftwareUpdateManifest",
               "EnterBootloader",
               "getEnterBootloader",
               "InstallConfigurationContainers",
               "Lcom/bosch/ebike/bes3/messagebus/InstallConfigurationContainersReturnEnumType$InstallConfigurationContainersReturnEnum;",
               "getInstallConfigurationContainers",
               "InstallSoftwareUpdate",
               "Lcom/bosch/ebike/bes3/messagebus/InstallSoftwareUpdateParameters;",
               "Lcom/bosch/ebike/bes3/messagebus/InstallSoftwareUpdateReturnEnumType$InstallSoftwareUpdateReturnEnum;",
               "getInstallSoftwareUpdate",
               "LoadConfigurationBackupRecord",
               "",
               "Lcom/bosch/ebike/bes3/messagebus/ConfigurationBackupRecordNullable;",
               "getLoadConfigurationBackupRecord",
               "OverwriteSoftwareUpdateFinalizeBehaviour",
               "Lcom/bosch/ebike/bes3/messagebus/OverwriteSoftwareUpdateFinalizeBehaviourParameters;",
               "getOverwriteSoftwareUpdateFinalizeBehaviour",
               "SimulateButtonEvent",
               "Lcom/bosch/ebike/bes3/messagebus/ButtonEvent;",
               "getSimulateButtonEvent",
               "StoreConfigurationBackupRecord",
               "Lcom/bosch/ebike/bes3/messagebus/StoreConfigurationBackupRecordParameters;",
               "getStoreConfigurationBackupRecord",
               "domain-framework"
         }
      )
      public static final class RemoteControlMethods extends ComponentMethods {
         @NotNull
         private final BikeMethod<String, DownloadRequestReturnEnum> DownloadConfigurationContainer;
         @NotNull
         private final BikeMethod<Unit, Boolean> CancelConfigurationContainerDownloads;
         @NotNull
         private final BikeMethod<Unit, InstallConfigurationContainersReturnEnum> InstallConfigurationContainers;
         @NotNull
         private final BikeMethod<String, DownloadRequestReturnEnum> DownloadSoftwareUpdateManifest;
         @NotNull
         private final BikeMethod<Unit, Boolean> CancelSoftwareUpdateDownloads;
         @NotNull
         private final BikeMethod<InstallSoftwareUpdateParameters, InstallSoftwareUpdateReturnEnum> InstallSoftwareUpdate;
         @NotNull
         private final BikeMethod<OverwriteSoftwareUpdateFinalizeBehaviourParameters, Boolean> OverwriteSoftwareUpdateFinalizeBehaviour;
         @NotNull
         private final BikeMethod<Unit, Unit> EnterBootloader;
         @NotNull
         private final BikeMethod<BleCentralBookmarkParameter, BleCentralPeripheralIdentifierNullable> BleCentralBookmark;
         @NotNull
         private final BikeMethod<Unit, Unit> BleCentralClearDatabase;
         @NotNull
         private final BikeMethod<BleCentralPeripheralIdentifier, Unit> BleCentralConnect;
         @NotNull
         private final BikeMethod<BleCentralPeripheralIdentifier, Unit> BleCentralDisableAutoReconnect;
         @NotNull
         private final BikeMethod<BleCentralPeripheralIdentifier, Unit> BleCentralDisconnect;
         @NotNull
         private final BikeMethod<BleCentralPeripheralIdentifier, Unit> BleCentralEnableAutoReconnect;
         @NotNull
         private final BikeMethod<BleCentralPeripheralIdentifier, BleBatteryServiceNullable> BleCentralGetBatteryService;
         @NotNull
         private final BikeMethod<BleCentralPeripheralIdentifier, BleBoschDeviceInformationServiceNullable> BleCentralGetBoschDeviceInformationService;
         @NotNull
         private final BikeMethod<BleCentralPeripheralIdentifier, BleCentralPeripheralConfigurationDataNullable> BleCentralGetConfigurationData;
         @NotNull
         private final BikeMethod<BleCentralPeripheralIdentifier, BleCentralPeripheralConnectionDataNullable> BleCentralGetConnectionData;
         @NotNull
         private final BikeMethod<BleCentralPeripheralIdentifier, BleDeviceInformationServiceNullable> BleCentralGetDeviceInformationService;
         @NotNull
         private final BikeMethod<BleCentralPeripheralIdentifier, Unit> BleCentralUnbookmark;
         @NotNull
         private final BikeMethod<ButtonEvent, Unit> SimulateButtonEvent;
         @NotNull
         private final BikeMethod<StoreConfigurationBackupRecordParameters, Boolean> StoreConfigurationBackupRecord;
         @NotNull
         private final BikeMethod<Short, ConfigurationBackupRecordNullable> LoadConfigurationBackupRecord;
         @NotNull
         private final Method<BleDeviceIdentifier, Integer> BleIdentifierForDevice;

         public RemoteControlMethods(@NotNull Components.RemoteControl c) {
            super(c);
            Intrinsics.checkNotNullParameter(c, "c");
            this.DownloadConfigurationContainer = new Components.RemoteControl.RemoteControlMethods.DownloadConfigurationContainer$1(c);
            this.CancelConfigurationContainerDownloads = new Components.RemoteControl.RemoteControlMethods.CancelConfigurationContainerDownloads$1(c);
            this.InstallConfigurationContainers = new Components.RemoteControl.RemoteControlMethods.InstallConfigurationContainers$1(c);
            this.DownloadSoftwareUpdateManifest = new Components.RemoteControl.RemoteControlMethods.DownloadSoftwareUpdateManifest$1(c);
            this.CancelSoftwareUpdateDownloads = new Components.RemoteControl.RemoteControlMethods.CancelSoftwareUpdateDownloads$1(c);
            this.InstallSoftwareUpdate = new Components.RemoteControl.RemoteControlMethods.InstallSoftwareUpdate$1(c);
            this.OverwriteSoftwareUpdateFinalizeBehaviour = new Components.RemoteControl.RemoteControlMethods.OverwriteSoftwareUpdateFinalizeBehaviour$1(c);
            this.EnterBootloader = new Components.RemoteControl.RemoteControlMethods.EnterBootloader$1(c);
            this.BleCentralBookmark = new Components.RemoteControl.RemoteControlMethods.BleCentralBookmark$1(c);
            this.BleCentralClearDatabase = new Components.RemoteControl.RemoteControlMethods.BleCentralClearDatabase$1(c);
            this.BleCentralConnect = new Components.RemoteControl.RemoteControlMethods.BleCentralConnect$1(c);
            this.BleCentralDisableAutoReconnect = new Components.RemoteControl.RemoteControlMethods.BleCentralDisableAutoReconnect$1(c);
            this.BleCentralDisconnect = new Components.RemoteControl.RemoteControlMethods.BleCentralDisconnect$1(c);
            this.BleCentralEnableAutoReconnect = new Components.RemoteControl.RemoteControlMethods.BleCentralEnableAutoReconnect$1(c);
            this.BleCentralGetBatteryService = new Components.RemoteControl.RemoteControlMethods.BleCentralGetBatteryService$1(c);
            this.BleCentralGetBoschDeviceInformationService = new Components.RemoteControl.RemoteControlMethods.BleCentralGetBoschDeviceInformationService$1(c);
            this.BleCentralGetConfigurationData = new Components.RemoteControl.RemoteControlMethods.BleCentralGetConfigurationData$1(c);
            this.BleCentralGetConnectionData = new Components.RemoteControl.RemoteControlMethods.BleCentralGetConnectionData$1(c);
            this.BleCentralGetDeviceInformationService = new Components.RemoteControl.RemoteControlMethods.BleCentralGetDeviceInformationService$1(c);
            this.BleCentralUnbookmark = new Components.RemoteControl.RemoteControlMethods.BleCentralUnbookmark$1(c);
            this.SimulateButtonEvent = new Components.RemoteControl.RemoteControlMethods.SimulateButtonEvent$1(c);
            this.StoreConfigurationBackupRecord = new Components.RemoteControl.RemoteControlMethods.StoreConfigurationBackupRecord$1(c);
            this.LoadConfigurationBackupRecord = new Components.RemoteControl.RemoteControlMethods.LoadConfigurationBackupRecord$1(c);
            this.BleIdentifierForDevice = new Components.RemoteControl.RemoteControlMethods.BleIdentifierForDevice$1(c);
         }

         @NotNull
         public final BikeMethod<String, DownloadRequestReturnEnum> getDownloadConfigurationContainer() {
            return this.DownloadConfigurationContainer;
         }

         @NotNull
         public final BikeMethod<Unit, Boolean> getCancelConfigurationContainerDownloads() {
            return this.CancelConfigurationContainerDownloads;
         }

         @NotNull
         public final BikeMethod<Unit, InstallConfigurationContainersReturnEnum> getInstallConfigurationContainers() {
            return this.InstallConfigurationContainers;
         }

         @NotNull
         public final BikeMethod<String, DownloadRequestReturnEnum> getDownloadSoftwareUpdateManifest() {
            return this.DownloadSoftwareUpdateManifest;
         }

         @NotNull
         public final BikeMethod<Unit, Boolean> getCancelSoftwareUpdateDownloads() {
            return this.CancelSoftwareUpdateDownloads;
         }

         @NotNull
         public final BikeMethod<InstallSoftwareUpdateParameters, InstallSoftwareUpdateReturnEnum> getInstallSoftwareUpdate() {
            return this.InstallSoftwareUpdate;
         }

         @NotNull
         public final BikeMethod<OverwriteSoftwareUpdateFinalizeBehaviourParameters, Boolean> getOverwriteSoftwareUpdateFinalizeBehaviour() {
            return this.OverwriteSoftwareUpdateFinalizeBehaviour;
         }

         @NotNull
         public final BikeMethod<Unit, Unit> getEnterBootloader() {
            return this.EnterBootloader;
         }

         @NotNull
         public final BikeMethod<BleCentralBookmarkParameter, BleCentralPeripheralIdentifierNullable> getBleCentralBookmark() {
            return this.BleCentralBookmark;
         }

         @NotNull
         public final BikeMethod<Unit, Unit> getBleCentralClearDatabase() {
            return this.BleCentralClearDatabase;
         }

         @NotNull
         public final BikeMethod<BleCentralPeripheralIdentifier, Unit> getBleCentralConnect() {
            return this.BleCentralConnect;
         }

         @NotNull
         public final BikeMethod<BleCentralPeripheralIdentifier, Unit> getBleCentralDisableAutoReconnect() {
            return this.BleCentralDisableAutoReconnect;
         }

         @NotNull
         public final BikeMethod<BleCentralPeripheralIdentifier, Unit> getBleCentralDisconnect() {
            return this.BleCentralDisconnect;
         }

         @NotNull
         public final BikeMethod<BleCentralPeripheralIdentifier, Unit> getBleCentralEnableAutoReconnect() {
            return this.BleCentralEnableAutoReconnect;
         }

         @NotNull
         public final BikeMethod<BleCentralPeripheralIdentifier, BleBatteryServiceNullable> getBleCentralGetBatteryService() {
            return this.BleCentralGetBatteryService;
         }

         @NotNull
         public final BikeMethod<BleCentralPeripheralIdentifier, BleBoschDeviceInformationServiceNullable> getBleCentralGetBoschDeviceInformationService() {
            return this.BleCentralGetBoschDeviceInformationService;
         }

         @NotNull
         public final BikeMethod<BleCentralPeripheralIdentifier, BleCentralPeripheralConfigurationDataNullable> getBleCentralGetConfigurationData() {
            return this.BleCentralGetConfigurationData;
         }

         @NotNull
         public final BikeMethod<BleCentralPeripheralIdentifier, BleCentralPeripheralConnectionDataNullable> getBleCentralGetConnectionData() {
            return this.BleCentralGetConnectionData;
         }

         @NotNull
         public final BikeMethod<BleCentralPeripheralIdentifier, BleDeviceInformationServiceNullable> getBleCentralGetDeviceInformationService() {
            return this.BleCentralGetDeviceInformationService;
         }

         @NotNull
         public final BikeMethod<BleCentralPeripheralIdentifier, Unit> getBleCentralUnbookmark() {
            return this.BleCentralUnbookmark;
         }

         @NotNull
         public final BikeMethod<ButtonEvent, Unit> getSimulateButtonEvent() {
            return this.SimulateButtonEvent;
         }

         @NotNull
         public final BikeMethod<StoreConfigurationBackupRecordParameters, Boolean> getStoreConfigurationBackupRecord() {
            return this.StoreConfigurationBackupRecord;
         }

         @NotNull
         public final BikeMethod<Short, ConfigurationBackupRecordNullable> getLoadConfigurationBackupRecord() {
            return this.LoadConfigurationBackupRecord;
         }

         @NotNull
         public final Method<BleDeviceIdentifier, Integer> getBleIdentifierForDevice() {
            return this.BleIdentifierForDevice;
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001R\u001c\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlMethods$BleCentralBookmark$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeMethod;",
                  "Lcom/bosch/ebike/bes3/messagebus/BleCentralBookmarkParameter;",
                  "Lcom/bosch/ebike/bes3/messagebus/BleCentralPeripheralIdentifierNullable;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class BleCentralBookmark$1 extends BikeMethod<BleCentralBookmarkParameter, BleCentralPeripheralIdentifierNullable> {
            private final URI baseAddress;

            BleCentralBookmark$1(Components.RemoteControl $c) {
               this.baseAddress = $c.getBase().resolve("BleCentralBookmark/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlMethods$BleCentralClearDatabase$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeMethod;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class BleCentralClearDatabase$1 extends BikeMethod<Unit, Unit> {
            private final URI baseAddress;

            BleCentralClearDatabase$1(Components.RemoteControl $c) {
               this.baseAddress = $c.getBase().resolve("BleCentralClearDatabase/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001R\u001c\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlMethods$BleCentralConnect$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeMethod;",
                  "Lcom/bosch/ebike/bes3/messagebus/BleCentralPeripheralIdentifier;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class BleCentralConnect$1 extends BikeMethod<BleCentralPeripheralIdentifier, Unit> {
            private final URI baseAddress;

            BleCentralConnect$1(Components.RemoteControl $c) {
               this.baseAddress = $c.getBase().resolve("BleCentralConnect/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001R\u001c\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlMethods$BleCentralDisableAutoReconnect$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeMethod;",
                  "Lcom/bosch/ebike/bes3/messagebus/BleCentralPeripheralIdentifier;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class BleCentralDisableAutoReconnect$1 extends BikeMethod<BleCentralPeripheralIdentifier, Unit> {
            private final URI baseAddress;

            BleCentralDisableAutoReconnect$1(Components.RemoteControl $c) {
               this.baseAddress = $c.getBase().resolve("BleCentralDisableAutoReconnect/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001R\u001c\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlMethods$BleCentralDisconnect$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeMethod;",
                  "Lcom/bosch/ebike/bes3/messagebus/BleCentralPeripheralIdentifier;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class BleCentralDisconnect$1 extends BikeMethod<BleCentralPeripheralIdentifier, Unit> {
            private final URI baseAddress;

            BleCentralDisconnect$1(Components.RemoteControl $c) {
               this.baseAddress = $c.getBase().resolve("BleCentralDisconnect/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001R\u001c\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlMethods$BleCentralEnableAutoReconnect$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeMethod;",
                  "Lcom/bosch/ebike/bes3/messagebus/BleCentralPeripheralIdentifier;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class BleCentralEnableAutoReconnect$1 extends BikeMethod<BleCentralPeripheralIdentifier, Unit> {
            private final URI baseAddress;

            BleCentralEnableAutoReconnect$1(Components.RemoteControl $c) {
               this.baseAddress = $c.getBase().resolve("BleCentralEnableAutoReconnect/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001R\u001c\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlMethods$BleCentralGetBatteryService$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeMethod;",
                  "Lcom/bosch/ebike/bes3/messagebus/BleCentralPeripheralIdentifier;",
                  "Lcom/bosch/ebike/bes3/messagebus/BleBatteryServiceNullable;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class BleCentralGetBatteryService$1 extends BikeMethod<BleCentralPeripheralIdentifier, BleBatteryServiceNullable> {
            private final URI baseAddress;

            BleCentralGetBatteryService$1(Components.RemoteControl $c) {
               this.baseAddress = $c.getBase().resolve("BleCentralGetBatteryService/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001R\u001c\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlMethods$BleCentralGetBoschDeviceInformationService$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeMethod;",
                  "Lcom/bosch/ebike/bes3/messagebus/BleCentralPeripheralIdentifier;",
                  "Lcom/bosch/ebike/bes3/messagebus/BleBoschDeviceInformationServiceNullable;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class BleCentralGetBoschDeviceInformationService$1
            extends BikeMethod<BleCentralPeripheralIdentifier, BleBoschDeviceInformationServiceNullable> {
            private final URI baseAddress;

            BleCentralGetBoschDeviceInformationService$1(Components.RemoteControl $c) {
               this.baseAddress = $c.getBase().resolve("BleCentralGetBoschDeviceInformationService/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001R\u001c\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlMethods$BleCentralGetConfigurationData$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeMethod;",
                  "Lcom/bosch/ebike/bes3/messagebus/BleCentralPeripheralIdentifier;",
                  "Lcom/bosch/ebike/bes3/messagebus/BleCentralPeripheralConfigurationDataNullable;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class BleCentralGetConfigurationData$1
            extends BikeMethod<BleCentralPeripheralIdentifier, BleCentralPeripheralConfigurationDataNullable> {
            private final URI baseAddress;

            BleCentralGetConfigurationData$1(Components.RemoteControl $c) {
               this.baseAddress = $c.getBase().resolve("BleCentralGetConfigurationData/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001R\u001c\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlMethods$BleCentralGetConnectionData$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeMethod;",
                  "Lcom/bosch/ebike/bes3/messagebus/BleCentralPeripheralIdentifier;",
                  "Lcom/bosch/ebike/bes3/messagebus/BleCentralPeripheralConnectionDataNullable;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class BleCentralGetConnectionData$1 extends BikeMethod<BleCentralPeripheralIdentifier, BleCentralPeripheralConnectionDataNullable> {
            private final URI baseAddress;

            BleCentralGetConnectionData$1(Components.RemoteControl $c) {
               this.baseAddress = $c.getBase().resolve("BleCentralGetConnectionData/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001R\u001c\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlMethods$BleCentralGetDeviceInformationService$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeMethod;",
                  "Lcom/bosch/ebike/bes3/messagebus/BleCentralPeripheralIdentifier;",
                  "Lcom/bosch/ebike/bes3/messagebus/BleDeviceInformationServiceNullable;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class BleCentralGetDeviceInformationService$1
            extends BikeMethod<BleCentralPeripheralIdentifier, BleDeviceInformationServiceNullable> {
            private final URI baseAddress;

            BleCentralGetDeviceInformationService$1(Components.RemoteControl $c) {
               this.baseAddress = $c.getBase().resolve("BleCentralGetDeviceInformationService/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001R\u001c\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlMethods$BleCentralUnbookmark$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeMethod;",
                  "Lcom/bosch/ebike/bes3/messagebus/BleCentralPeripheralIdentifier;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class BleCentralUnbookmark$1 extends BikeMethod<BleCentralPeripheralIdentifier, Unit> {
            private final URI baseAddress;

            BleCentralUnbookmark$1(Components.RemoteControl $c) {
               this.baseAddress = $c.getBase().resolve("BleCentralUnbookmark/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001R\u001c\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlMethods$BleIdentifierForDevice$1",
                  "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BleDeviceIdentifier;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class BleIdentifierForDevice$1 extends Method<BleDeviceIdentifier, Integer> {
            private final URI baseAddress;

            BleIdentifierForDevice$1(Components.RemoteControl $c) {
               this.baseAddress = $c.getBase().resolve("BleIdentifierForDevice/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001R\u001c\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlMethods$CancelConfigurationContainerDownloads$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeMethod;",
                  "",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class CancelConfigurationContainerDownloads$1 extends BikeMethod<Unit, Boolean> {
            private final URI baseAddress;

            CancelConfigurationContainerDownloads$1(Components.RemoteControl $c) {
               this.baseAddress = $c.getBase().resolve("CancelConfigurationContainerDownloads/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001R\u001c\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlMethods$CancelSoftwareUpdateDownloads$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeMethod;",
                  "",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class CancelSoftwareUpdateDownloads$1 extends BikeMethod<Unit, Boolean> {
            private final URI baseAddress;

            CancelSoftwareUpdateDownloads$1(Components.RemoteControl $c) {
               this.baseAddress = $c.getBase().resolve("CancelSoftwareUpdateDownloads/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001R\u001c\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlMethods$DownloadConfigurationContainer$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeMethod;",
                  "",
                  "Lcom/bosch/ebike/bes3/messagebus/DownloadRequestReturnEnumType$DownloadRequestReturnEnum;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class DownloadConfigurationContainer$1 extends BikeMethod<String, DownloadRequestReturnEnum> {
            private final URI baseAddress;

            DownloadConfigurationContainer$1(Components.RemoteControl $c) {
               this.baseAddress = $c.getBase().resolve("DownloadConfigurationContainer/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001R\u001c\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlMethods$DownloadSoftwareUpdateManifest$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeMethod;",
                  "",
                  "Lcom/bosch/ebike/bes3/messagebus/DownloadRequestReturnEnumType$DownloadRequestReturnEnum;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class DownloadSoftwareUpdateManifest$1 extends BikeMethod<String, DownloadRequestReturnEnum> {
            private final URI baseAddress;

            DownloadSoftwareUpdateManifest$1(Components.RemoteControl $c) {
               this.baseAddress = $c.getBase().resolve("DownloadSoftwareUpdateManifest/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlMethods$EnterBootloader$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeMethod;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class EnterBootloader$1 extends BikeMethod<Unit, Unit> {
            private final URI baseAddress;

            EnterBootloader$1(Components.RemoteControl $c) {
               this.baseAddress = $c.getBase().resolve("EnterBootloader/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001R\u001c\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlMethods$InstallConfigurationContainers$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeMethod;",
                  "",
                  "Lcom/bosch/ebike/bes3/messagebus/InstallConfigurationContainersReturnEnumType$InstallConfigurationContainersReturnEnum;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class InstallConfigurationContainers$1 extends BikeMethod<Unit, InstallConfigurationContainersReturnEnum> {
            private final URI baseAddress;

            InstallConfigurationContainers$1(Components.RemoteControl $c) {
               this.baseAddress = $c.getBase().resolve("InstallConfigurationContainers/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001R\u001c\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlMethods$InstallSoftwareUpdate$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeMethod;",
                  "Lcom/bosch/ebike/bes3/messagebus/InstallSoftwareUpdateParameters;",
                  "Lcom/bosch/ebike/bes3/messagebus/InstallSoftwareUpdateReturnEnumType$InstallSoftwareUpdateReturnEnum;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class InstallSoftwareUpdate$1 extends BikeMethod<InstallSoftwareUpdateParameters, InstallSoftwareUpdateReturnEnum> {
            private final URI baseAddress;

            InstallSoftwareUpdate$1(Components.RemoteControl $c) {
               this.baseAddress = $c.getBase().resolve("InstallSoftwareUpdate/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001R\u001c\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlMethods$LoadConfigurationBackupRecord$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeMethod;",
                  "",
                  "Lcom/bosch/ebike/bes3/messagebus/ConfigurationBackupRecordNullable;",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class LoadConfigurationBackupRecord$1 extends BikeMethod<Short, ConfigurationBackupRecordNullable> {
            private final URI baseAddress;

            LoadConfigurationBackupRecord$1(Components.RemoteControl $c) {
               this.baseAddress = $c.getBase().resolve("LoadConfigurationBackupRecord/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001R\u001c\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlMethods$OverwriteSoftwareUpdateFinalizeBehaviour$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeMethod;",
                  "Lcom/bosch/ebike/bes3/messagebus/OverwriteSoftwareUpdateFinalizeBehaviourParameters;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class OverwriteSoftwareUpdateFinalizeBehaviour$1 extends BikeMethod<OverwriteSoftwareUpdateFinalizeBehaviourParameters, Boolean> {
            private final URI baseAddress;

            OverwriteSoftwareUpdateFinalizeBehaviour$1(Components.RemoteControl $c) {
               this.baseAddress = $c.getBase().resolve("OverwriteSoftwareUpdateFinalizeBehaviour/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001R\u001c\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlMethods$SimulateButtonEvent$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeMethod;",
                  "Lcom/bosch/ebike/bes3/messagebus/ButtonEvent;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class SimulateButtonEvent$1 extends BikeMethod<ButtonEvent, Unit> {
            private final URI baseAddress;

            SimulateButtonEvent$1(Components.RemoteControl $c) {
               this.baseAddress = $c.getBase().resolve("SimulateButtonEvent/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001R\u001c\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t",
            d2 = {
                  "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$RemoteControl$RemoteControlMethods$StoreConfigurationBackupRecord$1",
                  "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeMethod;",
                  "Lcom/bosch/ebike/bes3/messagebus/StoreConfigurationBackupRecordParameters;",
                  "",
                  "baseAddress",
                  "Ljava/net/URI;",
                  "kotlin.jvm.PlatformType",
                  "getBaseAddress",
                  "()Ljava/net/URI;",
                  "domain-framework"
            }
         )
         public static final class StoreConfigurationBackupRecord$1 extends BikeMethod<StoreConfigurationBackupRecordParameters, Boolean> {
            private final URI baseAddress;

            StoreConfigurationBackupRecord$1(Components.RemoteControl $c) {
               this.baseAddress = $c.getBase().resolve("StoreConfigurationBackupRecord/");
            }

            @Override
            public URI getBaseAddress() {
               return this.baseAddress;
            }
         }
      }
   }
}
