package com.bosch.ebike.diagnostic.base.domain.bike.service.bike.subcomponents.ble;

import com.bosch.ebike.bes3.messagebus.BleBoschDeviceInformationServiceNullable;
import com.bosch.ebike.bes3.messagebus.BleCentralPeripheralConfigurationData;
import com.bosch.ebike.bes3.messagebus.BleDeviceInformationServiceNullable;
import com.bosch.ebike.diagnostic.base.domain.bike.service.bike.subcomponents.RemoteControlParticipant;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl.RemoteControlMethods;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ble.BoschBleDevice;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.common.common.util.SemverUtils;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import java.util.concurrent.ExecutorService;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0002\u001a\u001bB%\b\u0005\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\b\u0010\r\u001a\u00020\u000eH\u0014J\b\u0010\u000f\u001a\u00020\u000eH\u0002J\b\u0010\u0010\u001a\u00020\u000eH\u0014J\u000e\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0013J\u0010\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0016H\u0014J\u0010\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u000eH\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u001c",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/bike/service/bike/subcomponents/ble/BoschBleDeviceParticipant;",
         "Lcom/bosch/ebike/diagnostic/base/domain/bike/service/bike/subcomponents/ble/BleDeviceParticipant;",
         "base",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ble/BoschBleDevice;",
         "executorService",
         "Ljava/util/concurrent/ExecutorService;",
         "parent",
         "Lcom/bosch/ebike/diagnostic/base/domain/bike/service/bike/subcomponents/RemoteControlParticipant;",
         "(Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ble/BoschBleDevice;Ljava/util/concurrent/ExecutorService;Lcom/bosch/ebike/diagnostic/base/domain/bike/service/bike/subcomponents/RemoteControlParticipant;)V",
         "getBase",
         "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ble/BoschBleDevice;",
         "getParent",
         "()Lcom/bosch/ebike/diagnostic/base/domain/bike/service/bike/subcomponents/RemoteControlParticipant;",
         "clearBleDeviceRuntimeInfo",
         "",
         "clearBoschDeviceInformation",
         "doInit",
         "readBoschDeviceInformation",
         "deviceInfo",
         "Lcom/bosch/ebike/bes3/messagebus/BleBoschDeviceInformationServiceNullable;",
         "readConfiguration",
         "configuration",
         "Lcom/bosch/ebike/bes3/messagebus/BleCentralPeripheralConfigurationData;",
         "readDeviceInformation",
         "Lcom/bosch/ebike/bes3/messagebus/BleDeviceInformationServiceNullable;",
         "readInfoForConnectedBleDevice",
         "Companion",
         "Provider",
         "eds-domain-bes3"
   }
)
@ExperimentalUnsignedTypes
public final class BoschBleDeviceParticipant extends BleDeviceParticipant {
   @NotNull
   public static final BoschBleDeviceParticipant.Companion Companion = new BoschBleDeviceParticipant.Companion(null);
   @NotNull
   private final BoschBleDevice base;
   @NotNull
   private final RemoteControlParticipant parent;
   private static final Logger LOGGER = LoggerFactory.getLogger(BoschBleDeviceParticipant.class);
   @NotNull
   public static final String PRODUCT_CODE_BHU_3200 = "BHU3200";
   @NotNull
   public static final String PRODUCT_CODE_BRC_3300 = "BRC3300";
   @NotNull
   public static final String PRODUCT_CODE_BRC_3310 = "BRC3310";

   @Inject
   protected BoschBleDeviceParticipant(
      @Assisted @NotNull BoschBleDevice base, @Assisted @NotNull ExecutorService executorService, @Assisted @NotNull RemoteControlParticipant parent
   ) {
      super(base, executorService);
      Intrinsics.checkNotNullParameter(base, "base");
      Intrinsics.checkNotNullParameter(executorService, "executorService");
      Intrinsics.checkNotNullParameter(parent, "parent");
      this.base = base;
      this.parent = parent;
   }

   @NotNull
   public BoschBleDevice getBase() {
      return this.base;
   }

   @NotNull
   public final RemoteControlParticipant getParent() {
      return this.parent;
   }

   @Override
   protected void doInit() {
      super.doInit();
      this.registerDataPoint(this.getBase().getDataPoints().getProductCode());
      this.registerDataPoint(this.getBase().getDataPoints().getManufacturingDate());
      this.registerDataPoint(this.getBase().getDataPoints().getBootloaderSoftwareVersion());
      this.registerDataPoint(this.getBase().getDataPoints().getHardwareSoftwareVersion());
   }

   public final void readBoschDeviceInformation(@NotNull BleBoschDeviceInformationServiceNullable deviceInfo) {
      Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
      if (this.isActive() && deviceInfo.hasValue()) {
         if (deviceInfo.getValue().hasProductCode()) {
            TYPE_VARIANT typeVariantRaw;
            label45: {
               this.update(this.getBase().getDataPoints().getProductCode(), deviceInfo.getValue().getProductCode().getValue());
               String productCode = deviceInfo.getValue().getProductCode().getValue();
               if (productCode != null) {
                  switch (productCode.hashCode()) {
                     case 587067886:
                        if (productCode.equals("BHU3200")) {
                           typeVariantRaw = TYPE_VARIANT.BOSCH_BLE_DEVICE_BHU3200;
                           break label45;
                        }
                        break;
                     case 856736979:
                        if (productCode.equals("BRC3300")) {
                           typeVariantRaw = TYPE_VARIANT.BOSCH_BLE_DEVICE_BRC3300;
                           break label45;
                        }
                        break;
                     case 856737010:
                        if (productCode.equals("BRC3310")) {
                           typeVariantRaw = TYPE_VARIANT.BOSCH_BLE_DEVICE_BRC3310;
                           break label45;
                        }
                  }
               }

               typeVariantRaw = TYPE_VARIANT.BOSCH_BLE_DEVICE_UNKNOWN;
            }

            TYPE_VARIANT typeVariant = typeVariantRaw;
            this.update(this.getBase().getDataPoints().getTypeVariant(), typeVariant);
         } else {
            this.update(this.getBase().getDataPoints().getProductCode(), null);
         }

         if (deviceInfo.getValue().hasManufacturingDate()) {
            this.update(this.getBase().getDataPoints().getManufacturingDate(), deviceInfo.getValue().getManufacturingDate());
         } else {
            this.update(this.getBase().getDataPoints().getManufacturingDate(), null);
         }

         if (deviceInfo.getValue().hasBootloaderSoftwareVersion()) {
            this.update(
               this.getBase().getDataPoints().getBootloaderSoftwareVersion(),
               SemverUtils.tryParseVersion(deviceInfo.getValue().getBootloaderSoftwareVersion().getValue())
            );
         } else {
            this.update(this.getBase().getDataPoints().getBootloaderSoftwareVersion(), null);
         }

         if (deviceInfo.getValue().hasHardwareSoftwareVersion()) {
            this.update(
               this.getBase().getDataPoints().getHardwareSoftwareVersion(),
               SemverUtils.tryParseVersion(deviceInfo.getValue().getHardwareSoftwareVersion().getValue())
            );
         } else {
            this.update(this.getBase().getDataPoints().getHardwareSoftwareVersion(), null);
         }

         this.parent.updateConfiguredMiniRemotes();
      }
   }

   private final void clearBoschDeviceInformation() {
      this.update(this.getBase().getDataPoints().getProductCode(), null);
      this.update(this.getBase().getDataPoints().getManufacturingDate(), null);
      this.update(this.getBase().getDataPoints().getBootloaderSoftwareVersion(), null);
      this.update(this.getBase().getDataPoints().getHardwareSoftwareVersion(), null);
   }

   @Override
   protected void readConfiguration(@NotNull BleCentralPeripheralConfigurationData configuration) {
      Intrinsics.checkNotNullParameter(configuration, "configuration");
      super.readConfiguration(configuration);
      if (this.isActive()) {
         this.parent.updateConfiguredMiniRemotes();
      }
   }

   @Override
   public void readDeviceInformation(@NotNull BleDeviceInformationServiceNullable deviceInfo) {
      Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
      super.readDeviceInformation(deviceInfo);
      this.parent.updateConfiguredMiniRemotes();
   }

   @Override
   public void readInfoForConnectedBleDevice() {
      super.readInfoForConnectedBleDevice();
      RemoteControlMethods methods = RemoteControl.INSTANCE.getMethods();
      this.addDataPointToBulkReadQueue(methods.getBleCentralGetBoschDeviceInformationService());
      this.getBus()
         .rpcAsyncNative(methods.getBleCentralGetBoschDeviceInformationService().getNativeAsync(), this.getBleIdentifier())
         .whenCompleteAsync((lp$0, lp$1) -> BoschBleDeviceParticipant.readInfoForConnectedBleDevice$lambda$1(this, methods, lp$0, lp$1), this.getExecutorService());
   }

   @Override
   protected void clearBleDeviceRuntimeInfo() {
      super.clearBleDeviceRuntimeInfo();
      this.clearBoschDeviceInformation();
      this.parent.updateConfiguredMiniRemotes();
   }

   private static final void readInfoForConnectedBleDevice$lambda$1$lambda$0(
      BoschBleDeviceParticipant this$0, BleBoschDeviceInformationServiceNullable deviceInfo
   ) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullExpressionValue(deviceInfo, "deviceInfo");
      this$0.readBoschDeviceInformation(deviceInfo);
   }

   private static final void readInfoForConnectedBleDevice$lambda$1(BoschBleDeviceParticipant this$0, RemoteControlMethods $methods, Either r, Throwable throwable) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($methods, "$methods");
      LOGGER.debug("getBoschDeviceInformationService done: {} ({})", r, this$0.getBase().getId());
      r.handle(
         EitherUtils.log(LOGGER, "error getting bosch device information (" + this$0.getBase().getId() + ")"),
         lp$0 -> BoschBleDeviceParticipant.readInfoForConnectedBleDevice$lambda$1$lambda$0(this$0, (com.bosch.ebike.bes3.messagebus.BleBoschDeviceInformationServiceNullable)lp$0)
      );
      this$0.removeDataPointFromBulkReadQueue($methods.getBleCentralGetBoschDeviceInformationService());
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\n",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/bike/service/bike/subcomponents/ble/BoschBleDeviceParticipant$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "PRODUCT_CODE_BHU_3200",
            "",
            "PRODUCT_CODE_BRC_3300",
            "PRODUCT_CODE_BRC_3310",
            "eds-domain-bes3"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&\u00a8\u0006\n",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/bike/service/bike/subcomponents/ble/BoschBleDeviceParticipant$Provider;",
            "",
            "get",
            "Lcom/bosch/ebike/diagnostic/base/domain/bike/service/bike/subcomponents/ble/BoschBleDeviceParticipant;",
            "addressBook",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ble/BoschBleDevice;",
            "executorService",
            "Ljava/util/concurrent/ExecutorService;",
            "parent",
            "Lcom/bosch/ebike/diagnostic/base/domain/bike/service/bike/subcomponents/RemoteControlParticipant;",
            "eds-domain-bes3"
      }
   )
   public interface Provider {
      @NotNull
      BoschBleDeviceParticipant get(@NotNull BoschBleDevice addressBook, @NotNull ExecutorService executorService, @NotNull RemoteControlParticipant parent);
   }
}
