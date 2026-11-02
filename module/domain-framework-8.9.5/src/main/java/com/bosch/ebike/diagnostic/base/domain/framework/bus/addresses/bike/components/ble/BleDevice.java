package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ble;

import com.bosch.ebike.bes3.messagebus.BleConnectionStateEnumType.BleConnectionStateEnum;
import com.bosch.ebike.bes3.messagebus.BleDeviceAddressTypeEnumType.BleDeviceAddressTypeEnum;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Diagnosable;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ComponentRuntimeState;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components;
import com.bosch.ebike.diagnostic.common.bus.AddressBook;
import com.bosch.ebike.diagnostic.common.bus.DataPoint;
import com.bosch.ebike.diagnostic.common.bus.Method;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import java.net.URI;
import java.util.Set;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u0019\u001aB\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\u0002\u0010\u0005J\b\u0010\u0017\u001a\u00020\u0018H\u0016R\u001b\u0010\u0006\u001a\u00020\u00078VX\u0096\u0084\u0002\u00a2\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u001b\u0010\f\u001a\u00020\r8VX\u0096\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u0012X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016\u00a8\u0006\u001b",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ble/BleDevice;",
         "Lcom/bosch/ebike/diagnostic/common/bus/AddressBook;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/Diagnosable;",
         "id",
         "",
         "(I)V",
         "DataPoints",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ble/BleDevice$BleDeviceDataPoints;",
         "getDataPoints",
         "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ble/BleDevice$BleDeviceDataPoints;",
         "DataPoints$delegate",
         "Lkotlin/Lazy;",
         "Methods",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ble/BleDevice$BleDeviceMethods;",
         "getMethods",
         "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ble/BleDevice$BleDeviceMethods;",
         "Methods$delegate",
         "address",
         "Ljava/net/URI;",
         "getAddress",
         "()Ljava/net/URI;",
         "getId",
         "()I",
         "toString",
         "",
         "BleDeviceDataPoints",
         "BleDeviceMethods",
         "domain-framework"
   }
)
@ExperimentalUnsignedTypes
public class BleDevice extends AddressBook implements Diagnosable {
   private final int id;
   @NotNull
   private final URI address;
   @NotNull
   private final Lazy DataPoints$delegate;
   @NotNull
   private final Lazy Methods$delegate;

   public BleDevice(int id) {
      this.id = id;
      URI resolvedAddress = Components.RemoteControl.INSTANCE.getAddress().resolve("BLE/" + this.id + "/*");
      Intrinsics.checkNotNullExpressionValue(resolvedAddress, "RemoteControl.address.resolve(\"BLE/${id}/*\")");
      this.address = resolvedAddress;
      this.DataPoints$delegate = LazyKt.lazy(new BleDevice.DataPoints$2(this));
      this.Methods$delegate = LazyKt.lazy(new BleDevice.Methods$2(this));
   }

   public final int getId() {
      return this.id;
   }

   @NotNull
   @Override
   public URI getAddress() {
      return this.address;
   }

   @NotNull
   public BleDevice.BleDeviceDataPoints getDataPoints() {
      Lazy dataPointsDelegate = this.DataPoints$delegate;
      return (BleDevice.BleDeviceDataPoints)dataPointsDelegate.getValue();
   }

   @NotNull
   public BleDevice.BleDeviceMethods getMethods() {
      Lazy methodsDelegate = this.Methods$delegate;
      return (BleDevice.BleDeviceMethods)methodsDelegate.getValue();
   }

   @NotNull
   @Override
   public String toString() {
      return "BLE" + this.id;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\tR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\tR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\tR\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\tR\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\tR\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00160\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\tR\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00160\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\tR\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\tR\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\tR \u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\"0\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010\tR\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00160\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b&\u0010\tR\u0017\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00160\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b(\u0010\tR\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020*0\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b+\u0010\tR\u0017\u0010,\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b-\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b.\u0010/\u00a8\u00060",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ble/BleDevice$BleDeviceDataPoints;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/Diagnosable$DiagnosableDataPoints;",
            "base",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ble/BleDevice;",
            "(Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ble/BleDevice;)V",
            "AddressType",
            "Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
            "Lcom/bosch/ebike/bes3/messagebus/BleDeviceAddressTypeEnumType$BleDeviceAddressTypeEnum;",
            "getAddressType",
            "()Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
            "BatteryLevel",
            "",
            "getBatteryLevel",
            "BleAddress",
            "",
            "getBleAddress",
            "ComponentId",
            "getComponentId",
            "ConnectionState",
            "Lcom/bosch/ebike/bes3/messagebus/BleConnectionStateEnumType$BleConnectionStateEnum;",
            "getConnectionState",
            "HardwareRevision",
            "",
            "getHardwareRevision",
            "ModelNumber",
            "getModelNumber",
            "ProductName",
            "getProductName",
            "ReadingDataFromDevice",
            "",
            "getReadingDataFromDevice",
            "Rssi",
            "getRssi",
            "RuntimeStates",
            "",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentRuntimeState;",
            "getRuntimeStates",
            "SerialNumber",
            "getSerialNumber",
            "SoftwareRevision",
            "getSoftwareRevision",
            "TypeVariant",
            "Lcom/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE_VARIANT;",
            "getTypeVariant",
            "VendorId",
            "getVendorId",
            "getBase",
            "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ble/BleDevice;",
            "domain-framework"
      }
   )
   public static class BleDeviceDataPoints implements Diagnosable.DiagnosableDataPoints {
      @NotNull
      private final BleDevice base;
      @NotNull
      private final DataPoint<BleConnectionStateEnum> ConnectionState;
      @NotNull
      private final DataPoint<String> ProductName;
      @NotNull
      private final DataPoint<byte[]> BleAddress;
      @NotNull
      private final DataPoint<String> ModelNumber;
      @NotNull
      private final DataPoint<String> SerialNumber;
      @NotNull
      private final DataPoint<String> SoftwareRevision;
      @NotNull
      private final DataPoint<String> HardwareRevision;
      @NotNull
      private final DataPoint<Integer> BatteryLevel;
      @NotNull
      private final DataPoint<Integer> Rssi;
      @NotNull
      private final DataPoint<BleDeviceAddressTypeEnum> AddressType;
      @NotNull
      private final DataPoint<Integer> VendorId;
      @NotNull
      private final DataPoint<Integer> ComponentId;
      @NotNull
      private final DataPoint<TYPE_VARIANT> TypeVariant;
      @NotNull
      private final DataPoint<Boolean> ReadingDataFromDevice;
      @NotNull
      private final DataPoint<Set<ComponentRuntimeState>> RuntimeStates;

      public BleDeviceDataPoints(@NotNull BleDevice base) {
         super();
         Intrinsics.checkNotNullParameter(base, "base");
         this.base = base;
         this.ConnectionState = new BleDevice.BleDeviceDataPoints.ConnectionState$1(this);
         this.ProductName = new BleDevice.BleDeviceDataPoints.ProductName$1(this);
         this.BleAddress = new BleDevice.BleDeviceDataPoints.BleAddress$1(this);
         this.ModelNumber = new BleDevice.BleDeviceDataPoints.ModelNumber$1(this);
         this.SerialNumber = new BleDevice.BleDeviceDataPoints.SerialNumber$1(this);
         this.SoftwareRevision = new BleDevice.BleDeviceDataPoints.SoftwareRevision$1(this);
         this.HardwareRevision = new BleDevice.BleDeviceDataPoints.HardwareRevision$1(this);
         this.BatteryLevel = new BleDevice.BleDeviceDataPoints.BatteryLevel$1(this);
         this.Rssi = new BleDevice.BleDeviceDataPoints.Rssi$1(this);
         this.AddressType = new BleDevice.BleDeviceDataPoints.AddressType$1(this);
         this.VendorId = new BleDevice.BleDeviceDataPoints.VendorId$1(this);
         this.ComponentId = new BleDevice.BleDeviceDataPoints.ComponentId$1(this);
         this.TypeVariant = new BleDevice.BleDeviceDataPoints.TypeVariant$1(this);
         this.ReadingDataFromDevice = new BleDevice.BleDeviceDataPoints.ReadingDataFromDevice$1(this);
         this.RuntimeStates = new BleDevice.BleDeviceDataPoints.RuntimeStates$1(this);
      }

      @NotNull
      public final BleDevice getBase() {
         return this.base;
      }

      @NotNull
      public final DataPoint<BleConnectionStateEnum> getConnectionState() {
         return this.ConnectionState;
      }

      @NotNull
      @Override
      public DataPoint<String> getProductName() {
         return this.ProductName;
      }

      @NotNull
      public final DataPoint<byte[]> getBleAddress() {
         return this.BleAddress;
      }

      @NotNull
      public final DataPoint<String> getModelNumber() {
         return this.ModelNumber;
      }

      @NotNull
      @Override
      public DataPoint<String> getSerialNumber() {
         return this.SerialNumber;
      }

      @NotNull
      public final DataPoint<String> getSoftwareRevision() {
         return this.SoftwareRevision;
      }

      @NotNull
      public final DataPoint<String> getHardwareRevision() {
         return this.HardwareRevision;
      }

      @NotNull
      public final DataPoint<Integer> getBatteryLevel() {
         return this.BatteryLevel;
      }

      @NotNull
      public final DataPoint<Integer> getRssi() {
         return this.Rssi;
      }

      @NotNull
      public final DataPoint<BleDeviceAddressTypeEnum> getAddressType() {
         return this.AddressType;
      }

      @NotNull
      public final DataPoint<Integer> getVendorId() {
         return this.VendorId;
      }

      @NotNull
      public final DataPoint<Integer> getComponentId() {
         return this.ComponentId;
      }

      @NotNull
      @Override
      public DataPoint<TYPE_VARIANT> getTypeVariant() {
         return this.TypeVariant;
      }

      @NotNull
      public final DataPoint<Boolean> getReadingDataFromDevice() {
         return this.ReadingDataFromDevice;
      }

      @NotNull
      @Override
      public DataPoint<Set<ComponentRuntimeState>> getRuntimeStates() {
         return this.RuntimeStates;
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
         d2 = {
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ble/BleDevice$BleDeviceDataPoints$AddressType$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
               "Lcom/bosch/ebike/bes3/messagebus/BleDeviceAddressTypeEnumType$BleDeviceAddressTypeEnum;",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class AddressType$1 extends DataPoint<BleDeviceAddressTypeEnum> {
         private final URI baseAddress;

         AddressType$1(BleDevice.BleDeviceDataPoints $receiver) {
            this.baseAddress = $receiver.getBase().getAddress().resolve("AddressType/");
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
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ble/BleDevice$BleDeviceDataPoints$BatteryLevel$1",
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
      public static final class BatteryLevel$1 extends DataPoint<Integer> {
         private final URI baseAddress;

         BatteryLevel$1(BleDevice.BleDeviceDataPoints $receiver) {
            this.baseAddress = $receiver.getBase().getAddress().resolve("BatteryLevel/");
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
         d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
         d2 = {
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ble/BleDevice$BleDeviceDataPoints$BleAddress$1",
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
      public static final class BleAddress$1 extends DataPoint<byte[]> {
         private final URI baseAddress;

         BleAddress$1(BleDevice.BleDeviceDataPoints $receiver) {
            this.baseAddress = $receiver.getBase().getAddress().resolve("BleAddress/");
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
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ble/BleDevice$BleDeviceDataPoints$ComponentId$1",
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
      public static final class ComponentId$1 extends DataPoint<Integer> {
         private final URI baseAddress;

         ComponentId$1(BleDevice.BleDeviceDataPoints $receiver) {
            this.baseAddress = $receiver.getBase().getAddress().resolve("ComponentId/");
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
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ble/BleDevice$BleDeviceDataPoints$ConnectionState$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
               "Lcom/bosch/ebike/bes3/messagebus/BleConnectionStateEnumType$BleConnectionStateEnum;",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class ConnectionState$1 extends DataPoint<BleConnectionStateEnum> {
         private final URI baseAddress;

         ConnectionState$1(BleDevice.BleDeviceDataPoints $receiver) {
            this.baseAddress = $receiver.getBase().getAddress().resolve("ConnectionState/");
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
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ble/BleDevice$BleDeviceDataPoints$HardwareRevision$1",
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
      public static final class HardwareRevision$1 extends DataPoint<String> {
         private final URI baseAddress;

         HardwareRevision$1(BleDevice.BleDeviceDataPoints $receiver) {
            this.baseAddress = $receiver.getBase().getAddress().resolve("HardwareRevision/");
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
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ble/BleDevice$BleDeviceDataPoints$ModelNumber$1",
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
      public static final class ModelNumber$1 extends DataPoint<String> {
         private final URI baseAddress;

         ModelNumber$1(BleDevice.BleDeviceDataPoints $receiver) {
            this.baseAddress = $receiver.getBase().getAddress().resolve("ModelNumber/");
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
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ble/BleDevice$BleDeviceDataPoints$ProductName$1",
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
      public static final class ProductName$1 extends DataPoint<String> {
         private final URI baseAddress;

         ProductName$1(BleDevice.BleDeviceDataPoints $receiver) {
            this.baseAddress = $receiver.getBase().getAddress().resolve("Name/");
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
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ble/BleDevice$BleDeviceDataPoints$ReadingDataFromDevice$1",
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
      public static final class ReadingDataFromDevice$1 extends DataPoint<Boolean> {
         private final URI baseAddress;

         ReadingDataFromDevice$1(BleDevice.BleDeviceDataPoints $receiver) {
            this.baseAddress = $receiver.getBase().getAddress().resolve("ReadingDataFromDevice/");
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
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ble/BleDevice$BleDeviceDataPoints$Rssi$1",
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
      public static final class Rssi$1 extends DataPoint<Integer> {
         private final URI baseAddress;

         Rssi$1(BleDevice.BleDeviceDataPoints $receiver) {
            this.baseAddress = $receiver.getBase().getAddress().resolve("Rssi/");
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
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ble/BleDevice$BleDeviceDataPoints$RuntimeStates$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
               "",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentRuntimeState;",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class RuntimeStates$1 extends DataPoint<Set<ComponentRuntimeState>> {
         private final URI baseAddress;

         RuntimeStates$1(BleDevice.BleDeviceDataPoints $receiver) {
            this.baseAddress = $receiver.getBase().getAddress().resolve("RuntimeState/");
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
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ble/BleDevice$BleDeviceDataPoints$SerialNumber$1",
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
      public static final class SerialNumber$1 extends DataPoint<String> {
         private final URI baseAddress;

         SerialNumber$1(BleDevice.BleDeviceDataPoints $receiver) {
            this.baseAddress = $receiver.getBase().getAddress().resolve("PartNumber/");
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
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ble/BleDevice$BleDeviceDataPoints$SoftwareRevision$1",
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
      public static final class SoftwareRevision$1 extends DataPoint<String> {
         private final URI baseAddress;

         SoftwareRevision$1(BleDevice.BleDeviceDataPoints $receiver) {
            this.baseAddress = $receiver.getBase().getAddress().resolve("SoftwareRevision/");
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
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ble/BleDevice$BleDeviceDataPoints$TypeVariant$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
               "Lcom/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE_VARIANT;",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class TypeVariant$1 extends DataPoint<TYPE_VARIANT> {
         private final URI baseAddress;

         TypeVariant$1(BleDevice.BleDeviceDataPoints $receiver) {
            this.baseAddress = $receiver.getBase().getAddress().resolve("TypeVariant/");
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
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ble/BleDevice$BleDeviceDataPoints$VendorId$1",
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
      public static final class VendorId$1 extends DataPoint<Integer> {
         private final URI baseAddress;

         VendorId$1(BleDevice.BleDeviceDataPoints $receiver) {
            this.baseAddress = $receiver.getBase().getAddress().resolve("VendorId/");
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
      d1 = "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\f",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ble/BleDevice$BleDeviceMethods;",
            "",
            "base",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ble/BleDevice;",
            "(Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ble/BleDevice;)V",
            "Unbookmark",
            "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
            "",
            "getUnbookmark",
            "()Lcom/bosch/ebike/diagnostic/common/bus/Method;",
            "getBase",
            "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ble/BleDevice;",
            "domain-framework"
      }
   )
   public static class BleDeviceMethods {
      @NotNull
      private final BleDevice base;
      @NotNull
      private final Method<Unit, Unit> Unbookmark;

      public BleDeviceMethods(@NotNull BleDevice base) {
         super();
         Intrinsics.checkNotNullParameter(base, "base");
         this.base = base;
         this.Unbookmark = new BleDevice.BleDeviceMethods.Unbookmark$1(this);
      }

      @NotNull
      public final BleDevice getBase() {
         return this.base;
      }

      @NotNull
      public final Method<Unit, Unit> getUnbookmark() {
         return this.Unbookmark;
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
         d2 = {
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ble/BleDevice$BleDeviceMethods$Unbookmark$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
               "",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class Unbookmark$1 extends Method<Unit, Unit> {
         private final URI baseAddress;

         Unbookmark$1(BleDevice.BleDeviceMethods $receiver) {
            this.baseAddress = $receiver.getBase().getAddress().resolve("Unbookmark/");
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
      d2 = {"<anonymous>", "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ble/BleDevice$BleDeviceDataPoints;", "invoke"}
   )
   static final class DataPoints$2 extends Lambda<BleDevice.BleDeviceDataPoints> implements Function0<BleDevice.BleDeviceDataPoints> {
      final BleDevice this$0;

      DataPoints$2(BleDevice $receiver) {
         super(0);
         this.this$0 = $receiver;
      }

      @NotNull
      public final BleDevice.BleDeviceDataPoints invoke() {
         return new BleDevice.BleDeviceDataPoints(this.this$0);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n\u00a2\u0006\u0002\b\u0002",
      d2 = {"<anonymous>", "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ble/BleDevice$BleDeviceMethods;", "invoke"}
   )
   static final class Methods$2 extends Lambda<BleDevice.BleDeviceMethods> implements Function0<BleDevice.BleDeviceMethods> {
      final BleDevice this$0;

      Methods$2(BleDevice $receiver) {
         super(0);
         this.this$0 = $receiver;
      }

      @NotNull
      public final BleDevice.BleDeviceMethods invoke() {
         return new BleDevice.BleDeviceMethods(this.this$0);
      }
   }
}
