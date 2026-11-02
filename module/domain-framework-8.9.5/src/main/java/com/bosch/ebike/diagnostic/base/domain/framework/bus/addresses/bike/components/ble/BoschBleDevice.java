package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ble;

import com.bosch.ebike.diagnostic.common.bus.DataPoint;
import com.vdurmont.semver4j.Semver;
import java.net.URI;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0001\u000bB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u001b\u0010\u0005\u001a\u00020\u00068VX\u0096\u0084\u0002\u00a2\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\f",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ble/BoschBleDevice;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ble/BleDevice;",
         "id",
         "",
         "(I)V",
         "DataPoints",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ble/BoschBleDevice$BoschBleDeviceDataPoints;",
         "getDataPoints",
         "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ble/BoschBleDevice$BoschBleDeviceDataPoints;",
         "DataPoints$delegate",
         "Lkotlin/Lazy;",
         "BoschBleDeviceDataPoints",
         "domain-framework"
   }
)
@ExperimentalUnsignedTypes
public final class BoschBleDevice extends BleDevice {
   @NotNull
   private final Lazy DataPoints$delegate = LazyKt.lazy(new BoschBleDevice.DataPoints$2(this));

   public BoschBleDevice(int id) {
      super(id);
   }

   @NotNull
   public BoschBleDevice.BoschBleDeviceDataPoints getDataPoints() {
      Lazy dataPointsDelegate = this.DataPoints$delegate;
      return (BoschBleDevice.BoschBleDeviceDataPoints)dataPointsDelegate.getValue();
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\tR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\t\u00a8\u0006\u0011",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ble/BoschBleDevice$BoschBleDeviceDataPoints;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ble/BleDevice$BleDeviceDataPoints;",
            "base",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ble/BoschBleDevice;",
            "(Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ble/BoschBleDevice;)V",
            "BootloaderSoftwareVersion",
            "Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
            "Lcom/vdurmont/semver4j/Semver;",
            "getBootloaderSoftwareVersion",
            "()Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
            "HardwareSoftwareVersion",
            "getHardwareSoftwareVersion",
            "ManufacturingDate",
            "",
            "getManufacturingDate",
            "ProductCode",
            "getProductCode",
            "domain-framework"
      }
   )
   public static final class BoschBleDeviceDataPoints extends BleDevice.BleDeviceDataPoints {
      @NotNull
      private final DataPoint<String> ProductCode;
      @NotNull
      private final DataPoint<String> ManufacturingDate;
      @NotNull
      private final DataPoint<Semver> BootloaderSoftwareVersion;
      @NotNull
      private final DataPoint<Semver> HardwareSoftwareVersion;

      public BoschBleDeviceDataPoints(@NotNull BoschBleDevice base) {
         super(base);
         Intrinsics.checkNotNullParameter(base, "base");
         this.ProductCode = new BoschBleDevice.BoschBleDeviceDataPoints.ProductCode$1(base);
         this.ManufacturingDate = new BoschBleDevice.BoschBleDeviceDataPoints.ManufacturingDate$1(base);
         this.BootloaderSoftwareVersion = new BoschBleDevice.BoschBleDeviceDataPoints.BootloaderSoftwareVersion$1(base);
         this.HardwareSoftwareVersion = new BoschBleDevice.BoschBleDeviceDataPoints.HardwareSoftwareVersion$1(base);
      }

      @NotNull
      public final DataPoint<String> getProductCode() {
         return this.ProductCode;
      }

      @NotNull
      public final DataPoint<String> getManufacturingDate() {
         return this.ManufacturingDate;
      }

      @NotNull
      public final DataPoint<Semver> getBootloaderSoftwareVersion() {
         return this.BootloaderSoftwareVersion;
      }

      @NotNull
      public final DataPoint<Semver> getHardwareSoftwareVersion() {
         return this.HardwareSoftwareVersion;
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
         d2 = {
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ble/BoschBleDevice$BoschBleDeviceDataPoints$BootloaderSoftwareVersion$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
               "Lcom/vdurmont/semver4j/Semver;",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class BootloaderSoftwareVersion$1 extends DataPoint<Semver> {
         private final URI baseAddress;

         BootloaderSoftwareVersion$1(BoschBleDevice $base) {
            this.baseAddress = $base.getAddress().resolve("BootloaderSoftwareVersion/");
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
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ble/BoschBleDevice$BoschBleDeviceDataPoints$HardwareSoftwareVersion$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
               "Lcom/vdurmont/semver4j/Semver;",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class HardwareSoftwareVersion$1 extends DataPoint<Semver> {
         private final URI baseAddress;

         HardwareSoftwareVersion$1(BoschBleDevice $base) {
            this.baseAddress = $base.getAddress().resolve("HardwareSoftwareVersion/");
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
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ble/BoschBleDevice$BoschBleDeviceDataPoints$ManufacturingDate$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
               "",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class ManufacturingDate$1 extends DataPoint<String> {
         private final URI baseAddress;

         ManufacturingDate$1(BoschBleDevice $base) {
            this.baseAddress = $base.getAddress().resolve("ManufacturingDate/");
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
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ble/BoschBleDevice$BoschBleDeviceDataPoints$ProductCode$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
               "",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class ProductCode$1 extends DataPoint<String> {
         private final URI baseAddress;

         ProductCode$1(BoschBleDevice $base) {
            this.baseAddress = $base.getAddress().resolve("ProductCode/");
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
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ble/BoschBleDevice$BoschBleDeviceDataPoints;",
            "invoke"
      }
   )
   static final class DataPoints$2 extends Lambda<BoschBleDevice.BoschBleDeviceDataPoints> implements Function0<BoschBleDevice.BoschBleDeviceDataPoints> {
      final BoschBleDevice this$0;

      DataPoints$2(BoschBleDevice $receiver) {
         super(0);
         this.this$0 = $receiver;
      }

      @NotNull
      public final BoschBleDevice.BoschBleDeviceDataPoints invoke() {
         return new BoschBleDevice.BoschBleDeviceDataPoints(this.this$0);
      }
   }
}
