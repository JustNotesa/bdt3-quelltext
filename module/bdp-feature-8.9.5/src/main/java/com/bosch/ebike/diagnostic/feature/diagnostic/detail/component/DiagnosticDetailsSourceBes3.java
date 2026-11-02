package com.bosch.ebike.diagnostic.feature.diagnostic.detail.component;

import com.bosch.ebike.bes3.messagebus.ComponentLockConfiguration;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Diagnosable;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.BikeDataPoint;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.CanEShift;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Component;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ThirdPartyComponent;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.AntiLockBrakeSystem;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.Battery;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.ConnectModule;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.HeadUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.AntiLockBrakeSystem.AntiLockBrakeSystemDataPoints;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.Battery.BatteryDataPoints;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.ConnectModule.ConnectModuleSystemDataPoints;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit.DriveUnitDataPoints;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl.RemoteControlDataPoints;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ble.BleDevice;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ble.BoschBleDevice;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ble.BleDevice.BleDeviceDataPoints;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.CurrentRole;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.connectmodule.AlarmFeatureSettings;
import com.bosch.ebike.diagnostic.base.domain.framework.util.ProductCodeUtils;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.bus.legacy.BusFlowKt;
import com.bosch.ebike.diagnostic.common.common.data.RoleType;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetailId.BootloaderSoftwareVersion;
import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetailId.HardwareSoftwareVersion;
import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetailId.HardwareVersion;
import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetailId.ManufacturingDate;
import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetailId.PartNumber;
import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetailId.ProductCode;
import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetailId.SerialNumber;
import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetailId.SoftwareVersion;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetail;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetails;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailsGroup;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailsGroupType;
import com.bosch.ebike.diagnostic.feature.diagnostic.overview.Bes3DiagnosticOverviewComponent;
import com.bosch.ebike.diagnostic.feature.diagnostic.overview.DiagnosticOverviewSourceBes3;
import com.bosch.ebike.diagnostic.service.bes3.Bes3BusBikeInformationService;
import java.util.Collection;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u001f\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\b\u0010\u000f\u001a\u00020\u0010H\u0014J\u0012\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00130\u0012H\u0002J\u001a\u0010\u0014\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00130\u00122\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0012\u0010\u0017\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00130\u0012H\u0002J\u0012\u0010\u0018\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00130\u0012H\u0002J\u0012\u0010\u0019\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00130\u0012H\u0002J\u001a\u0010\u001a\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00130\u00122\u0006\u0010\u0015\u001a\u00020\u001bH\u0002J\u0012\u0010\u001c\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00130\u0012H\u0002J\u0012\u0010\u001d\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00130\u0012H\u0002J\u001a\u0010\u001e\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00130\u00122\u0006\u0010\u001f\u001a\u00020\u0003H\u0002J\u001a\u0010 \u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00130\u00122\u0006\u0010\u001f\u001a\u00020\u0003H\u0002J\u001a\u0010!\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00130\u00122\u0006\u0010\u0015\u001a\u00020\u0003H\u0002J\u0012\u0010\"\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00130\u0012H\u0002J\u001a\u0010#\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00130\u00122\u0006\u0010\u0015\u001a\u00020\u0003H\u0002J\u0010\u0010$\u001a\u00020%2\u0006\u0010\u001f\u001a\u00020\u0003H\u0002J\u0016\u0010&\u001a\b\u0012\u0004\u0012\u00020%0'2\u0006\u0010\u0015\u001a\u00020\u0003H\u0016J\u0016\u0010(\u001a\b\u0012\u0004\u0012\u00020)0\u00122\u0006\u0010\u001f\u001a\u00020\u0003H\u0002J\u001a\u0010*\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00130\u00122\u0006\u0010\u001f\u001a\u00020+H\u0002J\u001e\u0010*\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00130\u00122\n\u0010\u001f\u001a\u0006\u0012\u0002\b\u00030,H\u0002J\u001a\u0010*\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00130\u00122\u0006\u0010\u001f\u001a\u00020\u001bH\u0002J\u001a\u0010*\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00130\u00122\u0006\u0010\u001f\u001a\u00020\u0003H\u0002R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006-",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/component/DiagnosticDetailsSourceBes3;",
         "Lcom/bosch/ebike/diagnostic/common/service/AbstractService;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/component/DiagnosticDetailsSource;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/overview/Bes3DiagnosticOverviewComponent;",
         "bus",
         "Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
         "bikeInformationService",
         "Lcom/bosch/ebike/diagnostic/service/bes3/Bes3BusBikeInformationService;",
         "settings",
         "Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;",
         "(Lcom/bosch/ebike/diagnostic/common/bus/Bus;Lcom/bosch/ebike/diagnostic/service/bes3/Bes3BusBikeInformationService;Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;)V",
         "getBus",
         "()Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
         "getSettings",
         "()Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;",
         "doInit",
         "",
         "getBasComponentInformation",
         "",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetail;",
         "getBbpComponentInformation",
         "base",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$Battery;",
         "getBcmComponentInformation",
         "getBduComponentFeatureProperties",
         "getBduComponentInformation",
         "getBleComponentInformation",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ble/BleDevice;",
         "getBrcComponentFeatureProperties",
         "getBrcComponentInformation",
         "getComponentFeatureProperties",
         "comp",
         "getComponentInformation",
         "getComponentSettings",
         "getComponentSettingsAbs",
         "getComponentSettingsBdu",
         "getDetails",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetails;",
         "getDetailsFlow",
         "Lkotlinx/coroutines/flow/Flow;",
         "getDetailsGroups",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailsGroup;",
         "getManufacturerInformation",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Component;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ThirdPartyComponent;",
         "bdp-feature"
   }
)
public final class DiagnosticDetailsSourceBes3 extends AbstractService implements DiagnosticDetailsSource<Bes3DiagnosticOverviewComponent> {
   @NotNull
   private final Bus bus;
   @NotNull
   private final Settings settings;

   @Inject
   public DiagnosticDetailsSourceBes3(@NotNull Bus bus, @NotNull Bes3BusBikeInformationService bikeInformationService, @NotNull Settings settings) {
      super(CollectionsKt.listOf(bikeInformationService));
      Intrinsics.checkNotNullParameter(bus, "bus");
      Intrinsics.checkNotNullParameter(bikeInformationService, "bikeInformationService");
      Intrinsics.checkNotNullParameter(settings, "settings");
      this.bus = bus;
      this.settings = settings;
   }

   @NotNull
   public final Bus getBus() {
      return this.bus;
   }

   @NotNull
   public final Settings getSettings() {
      return this.settings;
   }

   @NotNull
   public Flow<DiagnosticDetails> getDetailsFlow(@NotNull Bes3DiagnosticOverviewComponent base) {
      Intrinsics.checkNotNullParameter(base, "base");
      List connectedDps = DiagnosticOverviewSourceBes3.Companion.getConnectedDps(base.getBase());
      Diagnosable b = base.getBase();
      List extraDpsRaw;
      if (b instanceof ConnectModule) {
         BikeDataPoint[] connectModuleDataPoints = new BikeDataPoint[]{
            ((ConnectModule)b).getDataPoints().getBatteryVoltage(),
            ((ConnectModule)b).getDataPoints().getShippingMode(),
            ((ConnectModule)b).getDataPoints().getBatteryStatus(),
            ((ConnectModule)b).getDataPoints().getLatestGnssTimestamp(),
            ((ConnectModule)b).getDataPoints().getAlarmFeatureSettings(),
            ((ConnectModule)b).getDataPoints().getModemFirmwareVersion()
         };
         extraDpsRaw = CollectionsKt.listOf(connectModuleDataPoints);
      } else if (b instanceof RemoteControl) {
         BikeDataPoint[] remoteControlDataPoints = new BikeDataPoint[]{
            ((RemoteControl)b).getDataPoints().getSystemLocked(),
            ((RemoteControl)b).getDataPoints().getTime(),
            ((RemoteControl)b).getDataPoints().getTimeZone(),
            ((RemoteControl)b).getDataPoints().getInternalBatteryVoltage()
         };
         extraDpsRaw = CollectionsKt.listOf(remoteControlDataPoints);
      } else {
         extraDpsRaw = b instanceof DriveUnit
            ? CollectionsKt.listOf(((DriveUnit)b).getDataPoints().getComponentLocked())
            : (
               b instanceof BleDevice
                  ? CollectionsKt.listOf(((BleDevice)b).getDataPoints().getBatteryLevel())
                  : (b instanceof CanEShift ? CollectionsKt.listOf(((CanEShift)b).getDataPoints().getFullInfo()) : CollectionsKt.emptyList())
            );
      }

      List extraDpsToSubscribeTo = extraDpsRaw;
      return BusFlowKt.busFlow(
         this.bus, CollectionsKt.plus(connectedDps, extraDpsToSubscribeTo), new DiagnosticDetailsSourceBes3.getDetailsFlow$1(this, base, null)
      );
   }

   private final DiagnosticDetails getDetails(Bes3DiagnosticOverviewComponent comp) {
      return new DiagnosticDetails(comp, this.getDetailsGroups(comp));
   }

   private final List<DiagnosticDetailsGroup> getDetailsGroups(Bes3DiagnosticOverviewComponent comp) {
      DiagnosticDetailsGroup[] groups = new DiagnosticDetailsGroup[]{
         new DiagnosticDetailsGroup(DiagnosticDetailsGroupType.MANUFACTURE_INFORMATION, this.getManufacturerInformation(comp)),
         new DiagnosticDetailsGroup(DiagnosticDetailsGroupType.COMPONENT_SETTINGS, this.getComponentSettings(comp)),
         new DiagnosticDetailsGroup(DiagnosticDetailsGroupType.COMPONENT_INFORMATION, this.getComponentInformation(comp)),
         new DiagnosticDetailsGroup(DiagnosticDetailsGroupType.FEATURE_PROPERTY, this.getComponentFeatureProperties(comp))
      };
      return CollectionsKt.listOf(groups);
   }

   private final List<DiagnosticDetail<?>> getManufacturerInformation(Bes3DiagnosticOverviewComponent comp) {
      Diagnosable base = comp.getBase();
      return base instanceof Component
         ? this.getManufacturerInformation((Component)base)
         : (
            base instanceof BleDevice
               ? this.getManufacturerInformation((BleDevice)base)
               : (base instanceof ThirdPartyComponent ? this.getManufacturerInformation((ThirdPartyComponent<?>)base) : CollectionsKt.emptyList())
         );
   }

   private final List<DiagnosticDetail<?>> getManufacturerInformation(Component comp) {
      RoleType role = this.bus.read(CurrentRole.INSTANCE);
      List manufacturingDateIfNotIbd = (role != null ? role.isIbd() : false)
         ? CollectionsKt.emptyList()
         : CollectionsKt.listOf(
            new DiagnosticDetail<>(
               new DiagnosticDetailId.WrappedHardwareDetailId<>(ManufacturingDate.INSTANCE), this.bus.read(comp.getDataPoints().getManufacturingDate())
            )
         );
      DiagnosticDetail[] details = new DiagnosticDetail[]{
         new DiagnosticDetail<>(new DiagnosticDetailId.WrappedHardwareDetailId<>(PartNumber.INSTANCE), this.bus.read(comp.getDataPoints().getPartNumber())),
         new DiagnosticDetail<>(new DiagnosticDetailId.WrappedHardwareDetailId<>(ProductCode.INSTANCE), this.bus.read(comp.getDataPoints().getProductCode())),
         new DiagnosticDetail<>(new DiagnosticDetailId.WrappedHardwareDetailId<>(SerialNumber.INSTANCE), this.bus.read(comp.getDataPoints().getSerialNumber()))
      };
      Collection detailsWithDate = CollectionsKt.plus(CollectionsKt.listOf(details), manufacturingDateIfNotIbd);
      details = new DiagnosticDetail[]{
         new DiagnosticDetail<>(
            new DiagnosticDetailId.WrappedHardwareDetailId<>(HardwareVersion.INSTANCE), this.bus.read(comp.getDataPoints().getHardwareVersion())
         ),
         new DiagnosticDetail<>(
            new DiagnosticDetailId.WrappedHardwareDetailId<>(HardwareSoftwareVersion.INSTANCE),
            this.bus.read(comp.getDataPoints().getHardwareSoftwareVersion())
         ),
         new DiagnosticDetail<>(
            new DiagnosticDetailId.WrappedHardwareDetailId<>(SoftwareVersion.INSTANCE), this.bus.read(comp.getDataPoints().getSoftwareVersion())
         ),
         new DiagnosticDetail<>(
            new DiagnosticDetailId.WrappedHardwareDetailId<>(BootloaderSoftwareVersion.INSTANCE),
            this.bus.read(comp.getDataPoints().getBootloaderSoftwareVersion())
         )
      };
      List baseDetails = CollectionsKt.plus(detailsWithDate, CollectionsKt.listOf(details));
      return Intrinsics.areEqual(comp, ConnectModule.INSTANCE)
         ? CollectionsKt.plus(
            baseDetails,
            CollectionsKt.listOf(
               new DiagnosticDetail<>(
                  DiagnosticDetailId.ModemFirmwareVersion.INSTANCE, this.bus.read(ConnectModule.INSTANCE.getDataPoints().getModemFirmwareVersion())
               )
            )
         )
         : baseDetails;
   }

   private final List<DiagnosticDetail<?>> getManufacturerInformation(BleDevice comp) {
      DiagnosticDetail partNumber = new DiagnosticDetail<>(
         new DiagnosticDetailId.WrappedHardwareDetailId<>(PartNumber.INSTANCE), this.bus.read(comp.getDataPoints().getModelNumber())
      );
      DiagnosticDetail serialNumber = new DiagnosticDetail<>(
         new DiagnosticDetailId.WrappedHardwareDetailId<>(SerialNumber.INSTANCE), this.bus.read(comp.getDataPoints().getSerialNumber())
      );
      DiagnosticDetail hwVersion = new DiagnosticDetail<>(
         DiagnosticDetailId.HardwareVersionStr.INSTANCE, this.bus.read(comp.getDataPoints().getHardwareRevision())
      );
      DiagnosticDetail swVersion = new DiagnosticDetail<>(
         DiagnosticDetailId.SoftwareVersionStr.INSTANCE, this.bus.read(comp.getDataPoints().getSoftwareRevision())
      );
      DiagnosticDetail bleAddress = new DiagnosticDetail<>(DiagnosticDetailId.BleMacAddress.INSTANCE, this.bus.read(comp.getDataPoints().getBleAddress()));
      if (comp instanceof BoschBleDevice) {
         RoleType role = this.bus.read(CurrentRole.INSTANCE);
         List manufacturingDateIfNotIbd = (role != null ? role.isIbd() : false)
            ? CollectionsKt.emptyList()
            : CollectionsKt.listOf(
               new DiagnosticDetail<>(
                  new DiagnosticDetailId.WrappedHardwareDetailId<>(ManufacturingDate.INSTANCE),
                  this.bus.read(((BoschBleDevice)comp).getDataPoints().getManufacturingDate())
               )
            );
         DiagnosticDetail[] details = new DiagnosticDetail[]{
            partNumber,
            new DiagnosticDetail<>(
               new DiagnosticDetailId.WrappedHardwareDetailId<>(ProductCode.INSTANCE), this.bus.read(((BoschBleDevice)comp).getDataPoints().getProductCode())
            ),
            serialNumber
         };
         Collection detailsWithDate = CollectionsKt.plus(CollectionsKt.listOf(details), manufacturingDateIfNotIbd);
         details = new DiagnosticDetail[]{
            hwVersion,
            swVersion,
            new DiagnosticDetail<>(
               new DiagnosticDetailId.WrappedHardwareDetailId<>(BootloaderSoftwareVersion.INSTANCE),
               this.bus.read(((BoschBleDevice)comp).getDataPoints().getBootloaderSoftwareVersion())
            ),
            bleAddress
         };
         return CollectionsKt.plus(detailsWithDate, CollectionsKt.listOf(details));
      } else if (this.bus.read(comp.getDataPoints().getTypeVariant()) == TYPE_VARIANT.BLE_E_SHIFT_DEVICE) {
         DiagnosticDetail[] shiftDeviceDetails = new DiagnosticDetail[]{
            serialNumber,
            new DiagnosticDetail<>(DiagnosticDetailId.BleVendorId.INSTANCE, this.bus.read(comp.getDataPoints().getVendorId())),
            new DiagnosticDetail<>(DiagnosticDetailId.BleComponentId.INSTANCE, this.bus.read(comp.getDataPoints().getComponentId())),
            hwVersion,
            swVersion,
            bleAddress
         };
         return CollectionsKt.listOf(shiftDeviceDetails);
      } else {
         DiagnosticDetail[] manufacturingDateIfNotIbd = new DiagnosticDetail[]{partNumber, serialNumber, hwVersion, swVersion, bleAddress};
         return CollectionsKt.listOf(manufacturingDateIfNotIbd);
      }
   }

   private final List<DiagnosticDetail<?>> getManufacturerInformation(ThirdPartyComponent<?> comp) {
      DiagnosticDetail manufacturerName = new DiagnosticDetail<>(
         DiagnosticDetailId.ManufacturerName.INSTANCE, this.bus.read(comp.getDataPoints().getManufacturerName())
      );
      DiagnosticDetail serialNumber = new DiagnosticDetail<>(
         new DiagnosticDetailId.WrappedHardwareDetailId<>(SerialNumber.INSTANCE), this.bus.read(comp.getDataPoints().getSerialNumber())
      );
      DiagnosticDetail hwVersion = new DiagnosticDetail<>(
         new DiagnosticDetailId.WrappedHardwareDetailId<>(HardwareVersion.INSTANCE), this.bus.read(comp.getDataPoints().getHardwareVersion())
      );
      DiagnosticDetail swVersion = new DiagnosticDetail<>(
         new DiagnosticDetailId.WrappedHardwareDetailId<>(SoftwareVersion.INSTANCE), this.bus.read(comp.getDataPoints().getSoftwareVersion())
      );
      DiagnosticDetail[] details = new DiagnosticDetail[]{manufacturerName, serialNumber, hwVersion, swVersion};
      return CollectionsKt.listOf(details);
   }

   private final List<DiagnosticDetail<?>> getComponentSettings(Bes3DiagnosticOverviewComponent base) {
      Diagnosable component = base.getBase();
      return Intrinsics.areEqual(component, DriveUnit.INSTANCE)
         ? this.getComponentSettingsBdu(base)
         : (
            Intrinsics.areEqual(component, HeadUnit.INSTANCE)
               ? CollectionsKt.emptyList()
               : (Intrinsics.areEqual(component, AntiLockBrakeSystem.INSTANCE) ? this.getComponentSettingsAbs() : CollectionsKt.emptyList())
         );
   }

   private final List<DiagnosticDetail<?>> getComponentSettingsBdu(Bes3DiagnosticOverviewComponent base) {
      DiagnosticDetail hpp = new DiagnosticDetail<>(
         DiagnosticDetailId.HighPowerPortActive.INSTANCE, this.bus.read(DriveUnit.INSTANCE.getDataPoints().getHighPowerPortActive())
      );
      DiagnosticDetail lpp = new DiagnosticDetail<>(
         DiagnosticDetailId.LowPowerPortActive.INSTANCE, this.bus.read(DriveUnit.INSTANCE.getDataPoints().getLowPowerPortActive())
      );
      DiagnosticDetail mpp = new DiagnosticDetail<>(
         DiagnosticDetailId.MultiPurposePowerPort.INSTANCE, this.bus.read(DriveUnit.INSTANCE.getDataPoints().getMultiPurposePortStatus())
      );
      DiagnosticDetail primarySpeedSource = new DiagnosticDetail<>(
         DiagnosticDetailId.PrimarySpeedSource.INSTANCE, this.bus.read(DriveUnit.INSTANCE.getDataPoints().getSpeedSource())
      );
      DiagnosticDetail isLocked = new DiagnosticDetail<>(
         DiagnosticDetailId.BduLocked.INSTANCE, this.bus.read(DriveUnit.INSTANCE.getDataPoints().getComponentLocked())
      );
      DiagnosticDetailId bduLockFeatureEnabledId = DiagnosticDetailId.BduLockFeatureEnabled.INSTANCE;
      ComponentLockConfiguration componentLockConfiguration = this.bus.read(DriveUnit.INSTANCE.getDataPoints().getComponentLockConfiguration());
      DiagnosticDetail bduLockFeatureEnabled = new DiagnosticDetail<>(bduLockFeatureEnabledId, componentLockConfiguration != null ? componentLockConfiguration.getComponentLockFeatureEnabled() : null);
      DiagnosticDetail startupAssistModeConfiguration = new DiagnosticDetail<>(
         DiagnosticDetailId.StartupAssistModeConfiguration.INSTANCE, this.bus.read(DriveUnit.INSTANCE.getDataPoints().getStartAssistModeConfiguration())
      );
      List componentSettings;
      if (ProductCodeUtils.matches("BDU3x8x", base.getProductCode())) {
         DiagnosticDetail secondarySpeedSource = new DiagnosticDetail<>(
            DiagnosticDetailId.SecondarySpeedSource.INSTANCE, this.bus.read(DriveUnit.INSTANCE.getDataPoints().getOemSpeedSourceConfiguration())
         );
         DiagnosticDetail[] detailsWithSecondarySpeedSource = new DiagnosticDetail[]{
            hpp, lpp, mpp, primarySpeedSource, secondarySpeedSource, bduLockFeatureEnabled, isLocked, startupAssistModeConfiguration
         };
         componentSettings = CollectionsKt.listOf(detailsWithSecondarySpeedSource);
      } else {
         DiagnosticDetail[] detailsWithoutSecondarySpeedSource = new DiagnosticDetail[]{hpp, lpp, mpp, primarySpeedSource, bduLockFeatureEnabled, isLocked, startupAssistModeConfiguration};
         componentSettings = CollectionsKt.listOf(detailsWithoutSecondarySpeedSource);
      }

      return componentSettings;
   }

   private final List<DiagnosticDetail<?>> getComponentSettingsAbs() {
      AntiLockBrakeSystemDataPoints absDps = AntiLockBrakeSystem.INSTANCE.getDataPoints();
      DiagnosticDetail absFrontWheelCircumference = new DiagnosticDetail<>(
         DiagnosticDetailId.FrontWheelCircumference.INSTANCE, this.bus.read(absDps.getFrontWheelCircumference())
      );
      DiagnosticDetail absBrakeDiskSizeFront = new DiagnosticDetail<>(
         DiagnosticDetailId.AbsBrakeDiskSizeFront.INSTANCE, this.bus.read(absDps.getFrontBrakeDiscSize())
      );
      DiagnosticDetail absBrakeFoundationFront = new DiagnosticDetail<>(
         DiagnosticDetailId.AbsBrakeFoundationFront.INSTANCE, this.bus.read(absDps.getFrontBrakeFoundation())
      );
      DiagnosticDetail absCalibrationType = new DiagnosticDetail<>(
         DiagnosticDetailId.AbsCalibrationType.INSTANCE, this.bus.read(absDps.getAbsCalibrationType())
      );
      DiagnosticDetail absBrakeHoseLengthFromCaliper = new DiagnosticDetail<>(
         DiagnosticDetailId.AbsBrakeHoseLengthFromCaliper.INSTANCE, this.bus.read(absDps.getBrakeHoseLengthFromFrontAntiLockBrakeSystemToWheelCaliper())
      );
      DiagnosticDetail absBrakeHoseLengthFromMasterCylinder = new DiagnosticDetail<>(
         DiagnosticDetailId.AbsBrakeHoseLengthFromMasterCylinder.INSTANCE,
         this.bus.read(absDps.getBrakeHoseLengthFromMasterCylinderToFrontAntiLockBrakeSystem())
      );
      DiagnosticDetail[] absDetails = new DiagnosticDetail[]{
         absFrontWheelCircumference,
         absBrakeDiskSizeFront,
         absBrakeFoundationFront,
         absCalibrationType,
         absBrakeHoseLengthFromCaliper,
         absBrakeHoseLengthFromMasterCylinder
      };
      return CollectionsKt.listOf(absDetails);
   }

   private final List<DiagnosticDetail<?>> getComponentInformation(Bes3DiagnosticOverviewComponent comp) {
      Diagnosable base = comp.getBase();
      return Intrinsics.areEqual(base, RemoteControl.INSTANCE)
         ? this.getBrcComponentInformation()
         : (
            Intrinsics.areEqual(base, DriveUnit.INSTANCE)
               ? this.getBduComponentInformation()
               : (
                  Intrinsics.areEqual(base, AntiLockBrakeSystem.INSTANCE)
                     ? this.getBasComponentInformation()
                     : (
                        Intrinsics.areEqual(base, ConnectModule.INSTANCE)
                           ? this.getBcmComponentInformation()
                           : (
                              base instanceof Battery
                                 ? this.getBbpComponentInformation((Battery)base)
                                 : (base instanceof BleDevice ? this.getBleComponentInformation((BleDevice)base) : CollectionsKt.emptyList())
                           )
                     )
               )
         );
   }

   private final List<DiagnosticDetail<?>> getBrcComponentInformation() {
      RemoteControlDataPoints brcDps = RemoteControl.INSTANCE.getDataPoints();
      DiagnosticDetail brcSystemId = new DiagnosticDetail<>(DiagnosticDetailId.BrcSystemId.INSTANCE, this.bus.read(brcDps.getBikeId()));
      DiagnosticDetail time = new DiagnosticDetail<>(DiagnosticDetailId.BrcTime.INSTANCE, this.bus.read(brcDps.getTime()));
      DiagnosticDetail internalSoc = new DiagnosticDetail<>(DiagnosticDetailId.BrcBatterySoc.INSTANCE, this.bus.read(brcDps.getInternalBatteryVoltage()));
      DiagnosticDetail[] brcDetails = new DiagnosticDetail[]{brcSystemId, time, internalSoc};
      return CollectionsKt.listOf(brcDetails);
   }

   private final List<DiagnosticDetail<?>> getBasComponentInformation() {
      AntiLockBrakeSystemDataPoints absDps = AntiLockBrakeSystem.INSTANCE.getDataPoints();
      DiagnosticDetail absMode = new DiagnosticDetail<>(DiagnosticDetailId.AbsMode.INSTANCE, this.bus.read(absDps.getAbsMode()));
      DiagnosticDetail absStatusSynchronization = new DiagnosticDetail<>(
         DiagnosticDetailId.AbsReleasedAfterAssembly.INSTANCE, this.bus.read(absDps.getAbsReleasedAfterAssembly())
      );
      DiagnosticDetail absFrontWheelSpeedSensorTest = new DiagnosticDetail<>(
         DiagnosticDetailId.FrontWheelSpeedSensorAssemblyTest.INSTANCE, this.bus.read(absDps.getFrontWheelSpeedSensorAssemblyTest())
      );
      DiagnosticDetail absRearWheelSpeedSensorTest = new DiagnosticDetail<>(
         DiagnosticDetailId.RearWheelSpeedSensorAssemblyTest.INSTANCE, this.bus.read(absDps.getRearWheelSpeedSensorAssemblyTest())
      );
      DiagnosticDetail[] absDetails = new DiagnosticDetail[]{absMode, absStatusSynchronization, absFrontWheelSpeedSensorTest, absRearWheelSpeedSensorTest};
      return CollectionsKt.listOf(absDetails);
   }

   private final List<DiagnosticDetail<?>> getBcmComponentInformation() {
      ConnectModuleSystemDataPoints bcmDps = ConnectModule.INSTANCE.getDataPoints();
      DiagnosticDetail shippingMode = new DiagnosticDetail<>(DiagnosticDetailId.BcmShippingMode.INSTANCE, this.bus.read(bcmDps.getShippingMode()));
      DiagnosticDetail transportModeActivated = new DiagnosticDetail<>(
         DiagnosticDetailId.BcmTransportationModeConfiguration.INSTANCE, this.bus.read(bcmDps.getTransportationModeConfiguration())
      );
      DiagnosticDetail batteryState = new DiagnosticDetail<>(DiagnosticDetailId.BcmBatteryStatus.INSTANCE, this.bus.read(bcmDps.getBatteryStatus()));
      DiagnosticDetail internalBatterySOC = new DiagnosticDetail<>(DiagnosticDetailId.BcmBatteryVoltage.INSTANCE, this.bus.read(bcmDps.getBatteryVoltage()));
      DiagnosticDetail lastGPSTimestamp = new DiagnosticDetail<>(
         DiagnosticDetailId.BcmLatestGnssTimestamp.INSTANCE, this.bus.read(bcmDps.getLatestGnssTimestamp())
      );
      DiagnosticDetail alarmActivated = new DiagnosticDetail<>(
         DiagnosticDetailId.BcmAlarmFeatureEnabledConfiguration.INSTANCE, this.bus.read(bcmDps.getAlarmFeatureEnabledConfiguration())
      );
      DiagnosticDetailId detailId = DiagnosticDetailId.BcmAlarmFeatureSettingsMotionAlarm.INSTANCE;
      AlarmFeatureSettings alarmFeatureSettings = this.bus.read(bcmDps.getAlarmFeatureSettings());
      DiagnosticDetail motionAlarm = new DiagnosticDetail<>(detailId, alarmFeatureSettings != null ? alarmFeatureSettings.getAlarmOnMovement() : null);
      detailId = DiagnosticDetailId.BcmAlarmFeatureSettingsSignificantMotionAlarm.INSTANCE;
      alarmFeatureSettings = this.bus.read(bcmDps.getAlarmFeatureSettings());
      DiagnosticDetail significantMotionAlarm = new DiagnosticDetail<>(detailId, alarmFeatureSettings != null ? alarmFeatureSettings.getAlarmOnSignificantMovement() : null);
      DiagnosticDetail[] bcmDetails = new DiagnosticDetail[]{
         shippingMode, transportModeActivated, batteryState, internalBatterySOC, lastGPSTimestamp, alarmActivated, motionAlarm, significantMotionAlarm
      };
      return CollectionsKt.listOf(bcmDetails);
   }

   private final List<DiagnosticDetail<?>> getBduComponentInformation() {
      DriveUnitDataPoints bduDps = DriveUnit.INSTANCE.getDataPoints();
      DiagnosticDetail bduSystemId = new DiagnosticDetail<>(DiagnosticDetailId.BduSystemId.INSTANCE, this.bus.read(bduDps.getBikeId()));
      DiagnosticDetail nonceValue = new DiagnosticDetail<>(
         DiagnosticDetailId.BduComponentLockNonce.INSTANCE, this.bus.read(bduDps.getComponentLockConfiguration())
      );
      DiagnosticDetail maximumMotorTorque = new DiagnosticDetail<>(
         DiagnosticDetailId.BduMaximumMotorTorque.INSTANCE, this.bus.read(bduDps.getMaximumAvailableMotorTorque())
      );
      DiagnosticDetail[] bduDetails = new DiagnosticDetail[]{bduSystemId, nonceValue, maximumMotorTorque};
      return CollectionsKt.listOf(bduDetails);
   }

   private final List<DiagnosticDetail<?>> getBbpComponentInformation(Battery base) {
      BatteryDataPoints bbpDps = base.getDataPoints();
      DiagnosticDetail presentCellVoltage = new DiagnosticDetail<>(
         DiagnosticDetailId.PresentCellVoltage.INSTANCE, this.bus.read(bbpDps.getPresentCellVoltage())
      );
      DiagnosticDetail deliveredWhOverLifetime = new DiagnosticDetail<>(
         DiagnosticDetailId.DeliveredWhOverLifetime.INSTANCE, this.bus.read(bbpDps.getDeliveredWhOverLifetime())
      );
      DiagnosticDetail durationInThermalProtection = new DiagnosticDetail<>(
         DiagnosticDetailId.DurationInThermalProtection.INSTANCE, this.bus.read(bbpDps.getDurationInThermalProtection())
      );
      DiagnosticDetail maximumChargingCurrent = new DiagnosticDetail<>(
         DiagnosticDetailId.MaximumChargingCurrent.INSTANCE, this.bus.read(bbpDps.getMaximumChargingCurrent())
      );
      DiagnosticDetail currentPackTemperature = new DiagnosticDetail<>(
         DiagnosticDetailId.PresentCellTemperature.INSTANCE, this.bus.read(bbpDps.getPresentCellTemperature())
      );
      DiagnosticDetail maximumPackTemperature = new DiagnosticDetail<>(
         DiagnosticDetailId.MaximumPackTemperature.INSTANCE, this.bus.read(bbpDps.getMaximumPackTemperature())
      );
      DiagnosticDetail minimumPackTemperature = new DiagnosticDetail<>(
         DiagnosticDetailId.MinimumPackTemperature.INSTANCE, this.bus.read(bbpDps.getMinimumPackTemperature())
      );
      DiagnosticDetail numberOfChargeCycles = new DiagnosticDetail<>(
         DiagnosticDetailId.NumberOfChargeCycles.INSTANCE, this.bus.read(bbpDps.getNumberOfFullChargeCycles())
      );
      DiagnosticDetail stateOfCharge = new DiagnosticDetail<>(DiagnosticDetailId.StateOfChargeBbp.INSTANCE, this.bus.read(bbpDps.getStateOfCharge()));
      DiagnosticDetail[] bbpDetails = new DiagnosticDetail[]{
         presentCellVoltage,
         deliveredWhOverLifetime,
         durationInThermalProtection,
         maximumChargingCurrent,
         currentPackTemperature,
         maximumPackTemperature,
         minimumPackTemperature,
         numberOfChargeCycles,
         stateOfCharge
      };
      return CollectionsKt.listOf(bbpDetails);
   }

   private final List<DiagnosticDetail<?>> getBleComponentInformation(BleDevice base) {
      BleDeviceDataPoints bleDps = base.getDataPoints();
      List bleDetails;
      if (this.bus.read(base.getDataPoints().getTypeVariant()) != TYPE_VARIANT.BLE_E_SHIFT_DEVICE) {
         DiagnosticDetail bleBatteryCharge = new DiagnosticDetail<>(DiagnosticDetailId.BleBatteryCharge.INSTANCE, this.bus.read(bleDps.getBatteryLevel()));
         bleDetails = CollectionsKt.listOf(bleBatteryCharge);
      } else {
         bleDetails = CollectionsKt.emptyList();
      }

      return bleDetails;
   }

   private final List<DiagnosticDetail<?>> getComponentFeatureProperties(Bes3DiagnosticOverviewComponent comp) {
      Diagnosable component = comp.getBase();
      return Intrinsics.areEqual(component, RemoteControl.INSTANCE)
         ? this.getBrcComponentFeatureProperties()
         : (Intrinsics.areEqual(component, DriveUnit.INSTANCE) ? this.getBduComponentFeatureProperties() : CollectionsKt.emptyList());
   }

   private final List<DiagnosticDetail<?>> getBrcComponentFeatureProperties() {
      DiagnosticDetail brcFeaturePropertiesRelease2 = new DiagnosticDetail<>(
         DiagnosticDetailId.BrcFeaturePropertiesRelease2.INSTANCE, this.bus.read(RemoteControl.INSTANCE.getDataPoints().getFeaturePropertiesRelease2())
      );
      return CollectionsKt.listOf(brcFeaturePropertiesRelease2);
   }

   private final List<DiagnosticDetail<?>> getBduComponentFeatureProperties() {
      DiagnosticDetail bduFeaturePropertiesRelease1 = new DiagnosticDetail<>(
         DiagnosticDetailId.BduFeaturePropertiesRelease1.INSTANCE, this.bus.read(DriveUnit.INSTANCE.getDataPoints().getFeaturePropertiesRelease1())
      );
      return CollectionsKt.listOf(bduFeaturePropertiesRelease1);
   }

   @Override
   protected void doInit() {
   }

   public static final DiagnosticDetails access$getDetails(DiagnosticDetailsSourceBes3 $this, Bes3DiagnosticOverviewComponent comp) {
      return $this.getDetails(comp);
   }

   @DebugMetadata(
      f = "DiagnosticDetailsSourceBes3.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.feature.diagnostic.detail.component.DiagnosticDetailsSourceBes3$getDetailsFlow$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetails;", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class getDetailsFlow$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super DiagnosticDetails>, Object> {
      int label;
      final DiagnosticDetailsSourceBes3 this$0;
      final Bes3DiagnosticOverviewComponent $base;

      getDetailsFlow$1(DiagnosticDetailsSourceBes3 $receiver, Bes3DiagnosticOverviewComponent $base, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
         this.$base = $base;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               return DiagnosticDetailsSourceBes3.access$getDetails(this.this$0, this.$base);
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return (Continuation<Unit>)(Object)new DiagnosticDetailsSourceBes3.getDetailsFlow$1(this.this$0, this.$base, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super DiagnosticDetails> p2) {
         return ((DiagnosticDetailsSourceBes3.getDetailsFlow$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }
}
