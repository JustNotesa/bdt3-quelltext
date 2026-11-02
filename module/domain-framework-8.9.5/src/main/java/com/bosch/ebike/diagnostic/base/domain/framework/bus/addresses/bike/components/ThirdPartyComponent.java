package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Diagnosable;
import com.bosch.ebike.diagnostic.common.bus.AddressBook;
import com.bosch.ebike.diagnostic.common.bus.DataPoint;
import com.bosch.ebike.diagnostic.common.bus.Method;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.vdurmont.semver4j.Semver;
import java.net.URI;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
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
   d1 = "\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u00032\u00020\u0004:\u0002\u0011\u0012B\u0005\u00a2\u0006\u0002\u0010\u0005R!\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00078VX\u0096\u0084\u0002\u00a2\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR!\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\r8VX\u0096\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u000e\u0010\u000f\u00a8\u0006\u0013",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ThirdPartyComponent;",
         "T",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ThirdPartyDeviceInfo;",
         "Lcom/bosch/ebike/diagnostic/common/bus/AddressBook;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/Diagnosable;",
         "()V",
         "DataPoints",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ThirdPartyComponent$ThirdPartyComponentDataPoints;",
         "getDataPoints",
         "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ThirdPartyComponent$ThirdPartyComponentDataPoints;",
         "DataPoints$delegate",
         "Lkotlin/Lazy;",
         "Methods",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ThirdPartyComponent$ThirdPartyComponentMethods;",
         "getMethods",
         "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ThirdPartyComponent$ThirdPartyComponentMethods;",
         "Methods$delegate",
         "ThirdPartyComponentDataPoints",
         "ThirdPartyComponentMethods",
         "domain-framework"
   }
)
public abstract class ThirdPartyComponent<T extends ThirdPartyDeviceInfo> extends AddressBook implements Diagnosable {
   @NotNull
   private final Lazy DataPoints$delegate = LazyKt.lazy(new ThirdPartyComponent.DataPoints$2<>(this));
   @NotNull
   private final Lazy Methods$delegate = LazyKt.lazy(new ThirdPartyComponent.Methods$2<>(this));

   @NotNull
   public ThirdPartyComponent.ThirdPartyComponentDataPoints<T> getDataPoints() {
      Lazy dataPointsDelegate = this.DataPoints$delegate;
      return (ThirdPartyComponent.ThirdPartyComponentDataPoints<T>)dataPointsDelegate.getValue();
   }

   @NotNull
   public ThirdPartyComponent.ThirdPartyComponentMethods<T> getMethods() {
      Lazy methodsDelegate = this.Methods$delegate;
      return (ThirdPartyComponent.ThirdPartyComponentMethods<T>)methodsDelegate.getValue();
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003H\n\u00a2\u0006\u0002\b\u0004",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ThirdPartyComponent$ThirdPartyComponentDataPoints;",
            "T",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ThirdPartyDeviceInfo;",
            "invoke"
      }
   )
   static final class DataPoints$2<T extends ThirdPartyDeviceInfo>
      extends Lambda<ThirdPartyComponent.ThirdPartyComponentDataPoints<T>>
      implements Function0<ThirdPartyComponent.ThirdPartyComponentDataPoints<T>> {
      final ThirdPartyComponent<T> this$0;

      DataPoints$2(ThirdPartyComponent $receiver) {
         super(0);
         this.this$0 = $receiver;
      }

      @NotNull
      public final ThirdPartyComponent.ThirdPartyComponentDataPoints<T> invoke() {
         return new ThirdPartyComponent.ThirdPartyComponentDataPoints<>(this.this$0);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003H\n\u00a2\u0006\u0002\b\u0004",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ThirdPartyComponent$ThirdPartyComponentMethods;",
            "T",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ThirdPartyDeviceInfo;",
            "invoke"
      }
   )
   static final class Methods$2<T extends ThirdPartyDeviceInfo>
      extends Lambda<ThirdPartyComponent.ThirdPartyComponentMethods<T>>
      implements Function0<ThirdPartyComponent.ThirdPartyComponentMethods<T>> {
      final ThirdPartyComponent<T> this$0;

      Methods$2(ThirdPartyComponent $receiver) {
         super(0);
         this.this$0 = $receiver;
      }

      @NotNull
      public final ThirdPartyComponent.ThirdPartyComponentMethods<T> invoke() {
         return new ThirdPartyComponent.ThirdPartyComponentMethods<>(this.this$0);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u0000*\b\b\u0001\u0010\u0001*\u00020\u00022\u00020\u0003B\u0013\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005\u00a2\u0006\u0002\u0010\u0006R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00010\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000bR\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000bR\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000bR\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00140\bX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000bR \u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00190\bX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u000bR\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00140\bX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u000bR\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000f0\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u000bR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\bX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u000bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010$\u00a8\u0006%",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ThirdPartyComponent$ThirdPartyComponentDataPoints;",
            "T",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ThirdPartyDeviceInfo;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/Diagnosable$DiagnosableDataPoints;",
            "base",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ThirdPartyComponent;",
            "(Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ThirdPartyComponent;)V",
            "AvailableAtSomePoint",
            "Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
            "",
            "getAvailableAtSomePoint",
            "()Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
            "FullInfo",
            "getFullInfo",
            "HardwareVersion",
            "Lcom/vdurmont/semver4j/Semver;",
            "getHardwareVersion",
            "IsConnected",
            "getIsConnected",
            "ManufacturerName",
            "",
            "getManufacturerName",
            "ProductName",
            "getProductName",
            "RuntimeStates",
            "",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentRuntimeState;",
            "getRuntimeStates",
            "SerialNumber",
            "getSerialNumber",
            "SoftwareVersion",
            "getSoftwareVersion",
            "TypeVariant",
            "Lcom/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE_VARIANT;",
            "getTypeVariant",
            "getBase",
            "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ThirdPartyComponent;",
            "domain-framework"
      }
   )
   public static class ThirdPartyComponentDataPoints<T extends ThirdPartyDeviceInfo> implements Diagnosable.DiagnosableDataPoints {
      @NotNull
      private final ThirdPartyComponent<T> base;
      @NotNull
      private final DataPoint<T> FullInfo;
      @NotNull
      private final DataPoint<String> ManufacturerName;
      @NotNull
      private final DataPoint<Semver> HardwareVersion;
      @NotNull
      private final DataPoint<Semver> SoftwareVersion;
      @NotNull
      private final DataPoint<Boolean> IsConnected;
      @NotNull
      private final DataPoint<Boolean> AvailableAtSomePoint;
      @NotNull
      private final DataPoint<TYPE_VARIANT> TypeVariant;
      @NotNull
      private final DataPoint<String> ProductName;
      @NotNull
      private final DataPoint<Set<ComponentRuntimeState>> RuntimeStates;
      @NotNull
      private final DataPoint<String> SerialNumber;

      public ThirdPartyComponentDataPoints(@NotNull ThirdPartyComponent<T> base) {
         super();
         Intrinsics.checkNotNullParameter(base, "base");
         this.base = base;
         this.FullInfo = new ThirdPartyComponent.ThirdPartyComponentDataPoints.FullInfo$1<>(this);
         this.ManufacturerName = new ThirdPartyComponent.ThirdPartyComponentDataPoints.ManufacturerName$1(this);
         this.HardwareVersion = new ThirdPartyComponent.ThirdPartyComponentDataPoints.HardwareVersion$1(this);
         this.SoftwareVersion = new ThirdPartyComponent.ThirdPartyComponentDataPoints.SoftwareVersion$1(this);
         this.IsConnected = new ThirdPartyComponent.ThirdPartyComponentDataPoints.IsConnected$1(this);
         this.AvailableAtSomePoint = new ThirdPartyComponent.ThirdPartyComponentDataPoints.AvailableAtSomePoint$1(this);
         this.TypeVariant = new ThirdPartyComponent.ThirdPartyComponentDataPoints.TypeVariant$1(this);
         this.ProductName = new ThirdPartyComponent.ThirdPartyComponentDataPoints.ProductName$1(this);
         this.RuntimeStates = new ThirdPartyComponent.ThirdPartyComponentDataPoints.RuntimeStates$1(this);
         this.SerialNumber = new ThirdPartyComponent.ThirdPartyComponentDataPoints.SerialNumber$1(this);
      }

      @NotNull
      public final ThirdPartyComponent<T> getBase() {
         return this.base;
      }

      @NotNull
      public final DataPoint<T> getFullInfo() {
         return this.FullInfo;
      }

      @NotNull
      public final DataPoint<String> getManufacturerName() {
         return this.ManufacturerName;
      }

      @NotNull
      public final DataPoint<Semver> getHardwareVersion() {
         return this.HardwareVersion;
      }

      @NotNull
      public final DataPoint<Semver> getSoftwareVersion() {
         return this.SoftwareVersion;
      }

      @NotNull
      public final DataPoint<Boolean> getIsConnected() {
         return this.IsConnected;
      }

      @NotNull
      public final DataPoint<Boolean> getAvailableAtSomePoint() {
         return this.AvailableAtSomePoint;
      }

      @NotNull
      @Override
      public DataPoint<TYPE_VARIANT> getTypeVariant() {
         return this.TypeVariant;
      }

      @NotNull
      @Override
      public DataPoint<String> getProductName() {
         return this.ProductName;
      }

      @NotNull
      @Override
      public DataPoint<Set<ComponentRuntimeState>> getRuntimeStates() {
         return this.RuntimeStates;
      }

      @NotNull
      @Override
      public DataPoint<String> getSerialNumber() {
         return this.SerialNumber;
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
         d2 = {
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ThirdPartyComponent$ThirdPartyComponentDataPoints$AvailableAtSomePoint$1",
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
      public static final class AvailableAtSomePoint$1<T extends ThirdPartyDeviceInfo> extends DataPoint<Boolean> {
         private final URI baseAddress;

         AvailableAtSomePoint$1(ThirdPartyComponent.ThirdPartyComponentDataPoints $receiver) {
            this.baseAddress = $receiver.getBase().getAddress().resolve("AvailableAtSomePoint/");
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
         d1 = "\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001R\u001c\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007",
         d2 = {
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ThirdPartyComponent$ThirdPartyComponentDataPoints$FullInfo$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class FullInfo$1<T extends ThirdPartyDeviceInfo> extends DataPoint<T> {
         private final URI baseAddress;

         FullInfo$1(ThirdPartyComponent.ThirdPartyComponentDataPoints $receiver) {
            this.baseAddress = $receiver.getBase().getAddress().resolve("FullInfo/");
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
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ThirdPartyComponent$ThirdPartyComponentDataPoints$HardwareVersion$1",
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
      public static final class HardwareVersion$1<T extends ThirdPartyDeviceInfo> extends DataPoint<Semver> {
         private final URI baseAddress;

         HardwareVersion$1(ThirdPartyComponent.ThirdPartyComponentDataPoints $receiver) {
            this.baseAddress = $receiver.getBase().getAddress().resolve("HardwareVersion/");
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
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ThirdPartyComponent$ThirdPartyComponentDataPoints$IsConnected$1",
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
      public static final class IsConnected$1<T extends ThirdPartyDeviceInfo> extends DataPoint<Boolean> {
         private final URI baseAddress;

         IsConnected$1(ThirdPartyComponent.ThirdPartyComponentDataPoints $receiver) {
            this.baseAddress = $receiver.getBase().getAddress().resolve("IsConnected/");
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
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ThirdPartyComponent$ThirdPartyComponentDataPoints$ManufacturerName$1",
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
      public static final class ManufacturerName$1<T extends ThirdPartyDeviceInfo> extends DataPoint<String> {
         private final URI baseAddress;

         ManufacturerName$1(ThirdPartyComponent.ThirdPartyComponentDataPoints $receiver) {
            this.baseAddress = $receiver.getBase().getAddress().resolve("ManufacturerName/");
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
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ThirdPartyComponent$ThirdPartyComponentDataPoints$ProductName$1",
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
      public static final class ProductName$1<T extends ThirdPartyDeviceInfo> extends DataPoint<String> {
         private final URI baseAddress;

         ProductName$1(ThirdPartyComponent.ThirdPartyComponentDataPoints $receiver) {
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
         d1 = "\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001R\u001c\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t",
         d2 = {
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ThirdPartyComponent$ThirdPartyComponentDataPoints$RuntimeStates$1",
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
      public static final class RuntimeStates$1<T extends ThirdPartyDeviceInfo> extends DataPoint<Set<ComponentRuntimeState>> {
         private final URI baseAddress;

         RuntimeStates$1(ThirdPartyComponent.ThirdPartyComponentDataPoints $receiver) {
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
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ThirdPartyComponent$ThirdPartyComponentDataPoints$SerialNumber$1",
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
      public static final class SerialNumber$1<T extends ThirdPartyDeviceInfo> extends DataPoint<String> {
         private final URI baseAddress;

         SerialNumber$1(ThirdPartyComponent.ThirdPartyComponentDataPoints $receiver) {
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
         d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
         d2 = {
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ThirdPartyComponent$ThirdPartyComponentDataPoints$SoftwareVersion$1",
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
      public static final class SoftwareVersion$1<T extends ThirdPartyDeviceInfo> extends DataPoint<Semver> {
         private final URI baseAddress;

         SoftwareVersion$1(ThirdPartyComponent.ThirdPartyComponentDataPoints $receiver) {
            this.baseAddress = $receiver.getBase().getAddress().resolve("SoftwareVersion/");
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
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ThirdPartyComponent$ThirdPartyComponentDataPoints$TypeVariant$1",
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
      public static final class TypeVariant$1<T extends ThirdPartyDeviceInfo> extends DataPoint<TYPE_VARIANT> {
         private final URI baseAddress;

         TypeVariant$1(ThirdPartyComponent.ThirdPartyComponentDataPoints $receiver) {
            this.baseAddress = $receiver.getBase().getAddress().resolve("TypeVariant/");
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
      d1 = "\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000*\b\b\u0001\u0010\u0001*\u00020\u00022\u00020\u0003B\u0013\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005\u00a2\u0006\u0002\u0010\u0006R/\u0010\u0007\u001a \u0012\u0004\u0012\u00020\t\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t0\u000b0\n0\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u000f",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ThirdPartyComponent$ThirdPartyComponentMethods;",
            "T",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ThirdPartyDeviceInfo;",
            "",
            "base",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ThirdPartyComponent;",
            "(Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ThirdPartyComponent;)V",
            "Remove",
            "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
            "",
            "Ljava/util/concurrent/CompletableFuture;",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "getRemove",
            "()Lcom/bosch/ebike/diagnostic/common/bus/Method;",
            "domain-framework"
      }
   )
   public static final class ThirdPartyComponentMethods<T extends ThirdPartyDeviceInfo> {
      @NotNull
      private final Method<Unit, CompletableFuture<Either<ErrorResult, Unit>>> Remove;

      public ThirdPartyComponentMethods(@NotNull ThirdPartyComponent<T> base) {
         super();
         Intrinsics.checkNotNullParameter(base, "base");
         this.Remove = new ThirdPartyComponent.ThirdPartyComponentMethods.Remove$1(base);
      }

      @NotNull
      public final Method<Unit, CompletableFuture<Either<ErrorResult, Unit>>> getRemove() {
         return this.Remove;
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002 \u0012\u0004\u0012\u00020\u0002\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00020\u00040\u00030\u0001R\u001c\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u000b",
         d2 = {
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ThirdPartyComponent$ThirdPartyComponentMethods$Remove$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
               "",
               "Ljava/util/concurrent/CompletableFuture;",
               "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
               "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class Remove$1<T extends ThirdPartyDeviceInfo> extends Method<Unit, CompletableFuture<Either<ErrorResult, Unit>>> {
         private final URI baseAddress;

         Remove$1(ThirdPartyComponent $base) {
            this.baseAddress = $base.getAddress().resolve("Remove/");
         }

         @Override
         public URI getBaseAddress() {
            return this.baseAddress;
         }
      }
   }
}
