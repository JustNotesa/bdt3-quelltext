package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Diagnosable;
import com.bosch.ebike.diagnostic.common.bus.DataPoint;
import com.bosch.ebike.diagnostic.common.common.data.EConnectedState;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import java.net.URI;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R \u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00190\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\tR\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0011R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u000eX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u0011R\u0014\u0010\u0002\u001a\u00020\u0003X\u0084\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\"\u00a8\u0006#",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ProductDataPoints;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/Diagnosable$DiagnosableDataPoints;",
         "c",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Product;",
         "(Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Product;)V",
         "ComponentConnectedAndFullyReadOut",
         "Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
         "",
         "getComponentConnectedAndFullyReadOut",
         "()Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
         "ConnectedState",
         "Lcom/bosch/ebike/diagnostic/common/common/data/EConnectedState;",
         "getConnectedState",
         "ManufacturingDate",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
         "",
         "getManufacturingDate",
         "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
         "PartNumber",
         "getPartNumber",
         "ProductCode",
         "getProductCode",
         "ProductName",
         "getProductName",
         "RuntimeStates",
         "",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentRuntimeState;",
         "getRuntimeStates",
         "SerialNumber",
         "getSerialNumber",
         "TypeVariant",
         "Lcom/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE_VARIANT;",
         "getTypeVariant",
         "getC",
         "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Product;",
         "domain-framework"
   }
)
public class ProductDataPoints implements Diagnosable.DiagnosableDataPoints {
   @NotNull
   private final Product c;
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
   private final DataPoint<EConnectedState> ConnectedState;
   @NotNull
   private final BikeDataPoint<TYPE_VARIANT> TypeVariant;
   @NotNull
   private final DataPoint<Set<ComponentRuntimeState>> RuntimeStates;
   @NotNull
   private final DataPoint<Boolean> ComponentConnectedAndFullyReadOut;

   public ProductDataPoints(@NotNull Product c) {
      super();
      Intrinsics.checkNotNullParameter(c, "c");
      this.c = c;
      this.ProductCode = new ProductDataPoints.ProductCode$1(this);
      this.ProductName = new ProductDataPoints.ProductName$1(this);
      this.SerialNumber = new ProductDataPoints.SerialNumber$1(this);
      this.PartNumber = new ProductDataPoints.PartNumber$1(this);
      this.ManufacturingDate = new ProductDataPoints.ManufacturingDate$1(this);
      this.ConnectedState = new ProductDataPoints.ConnectedState$1(this);
      this.TypeVariant = new ProductDataPoints.TypeVariant$1(this);
      this.RuntimeStates = new ProductDataPoints.RuntimeStates$1(this);
      this.ComponentConnectedAndFullyReadOut = new ProductDataPoints.ComponentConnectedAndFullyReadOut$1(this);
   }

   @NotNull
   protected final Product getC() {
      return this.c;
   }

   @NotNull
   public BikeDataPoint<String> getProductCode() {
      return this.ProductCode;
   }

   @NotNull
   public BikeDataPoint<String> getProductName() {
      return this.ProductName;
   }

   @NotNull
   public BikeDataPoint<String> getSerialNumber() {
      return this.SerialNumber;
   }

   @NotNull
   public BikeDataPoint<String> getPartNumber() {
      return this.PartNumber;
   }

   @NotNull
   public BikeDataPoint<String> getManufacturingDate() {
      return this.ManufacturingDate;
   }

   @NotNull
   public DataPoint<EConnectedState> getConnectedState() {
      return this.ConnectedState;
   }

   @NotNull
   public BikeDataPoint<TYPE_VARIANT> getTypeVariant() {
      return this.TypeVariant;
   }

   @NotNull
   @Override
   public DataPoint<Set<ComponentRuntimeState>> getRuntimeStates() {
      return this.RuntimeStates;
   }

   @NotNull
   public DataPoint<Boolean> getComponentConnectedAndFullyReadOut() {
      return this.ComponentConnectedAndFullyReadOut;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
      d2 = {
            "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ProductDataPoints$ComponentConnectedAndFullyReadOut$1",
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
   public static final class ComponentConnectedAndFullyReadOut$1 extends DataPoint<Boolean> {
      private final URI baseAddress;

      ComponentConnectedAndFullyReadOut$1(ProductDataPoints $receiver) {
         this.baseAddress = $receiver.getC().getBase().resolve("FullyReadOut/");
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
            "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ProductDataPoints$ConnectedState$1",
            "Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
            "Lcom/bosch/ebike/diagnostic/common/common/data/EConnectedState;",
            "baseAddress",
            "Ljava/net/URI;",
            "kotlin.jvm.PlatformType",
            "getBaseAddress",
            "()Ljava/net/URI;",
            "domain-framework"
      }
   )
   public static final class ConnectedState$1 extends DataPoint<EConnectedState> {
      private final URI baseAddress;

      ConnectedState$1(ProductDataPoints $receiver) {
         this.baseAddress = $receiver.getC().getBase().resolve("ConnectedState/");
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
            "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ProductDataPoints$ManufacturingDate$1",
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
   public static final class ManufacturingDate$1 extends BikeDataPoint<String> {
      private final URI baseAddress;

      ManufacturingDate$1(ProductDataPoints $receiver) {
         this.baseAddress = $receiver.getC().getBase().resolve("ManufacturingDate/");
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
            "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ProductDataPoints$PartNumber$1",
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
   public static final class PartNumber$1 extends BikeDataPoint<String> {
      private final URI baseAddress;

      PartNumber$1(ProductDataPoints $receiver) {
         this.baseAddress = $receiver.getC().getBase().resolve("PartNumber/");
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
            "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ProductDataPoints$ProductCode$1",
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
   public static final class ProductCode$1 extends BikeDataPoint<String> {
      private final URI baseAddress;

      ProductCode$1(ProductDataPoints $receiver) {
         this.baseAddress = $receiver.getC().getBase().resolve("ProductCode/");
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
            "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ProductDataPoints$ProductName$1",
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
   public static final class ProductName$1 extends BikeDataPoint<String> {
      private final URI baseAddress;

      ProductName$1(ProductDataPoints $receiver) {
         this.baseAddress = $receiver.getC().getBase().resolve("ProductName/");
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
            "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ProductDataPoints$RuntimeStates$1",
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

      RuntimeStates$1(ProductDataPoints $receiver) {
         this.baseAddress = $receiver.getC().getBase().resolve("RuntimeState/");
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
            "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ProductDataPoints$SerialNumber$1",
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
   public static final class SerialNumber$1 extends BikeDataPoint<String> {
      private final URI baseAddress;

      SerialNumber$1(ProductDataPoints $receiver) {
         this.baseAddress = $receiver.getC().getBase().resolve("SerialNumber/");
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
            "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ProductDataPoints$TypeVariant$1",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
            "Lcom/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE_VARIANT;",
            "baseAddress",
            "Ljava/net/URI;",
            "kotlin.jvm.PlatformType",
            "getBaseAddress",
            "()Ljava/net/URI;",
            "domain-framework"
      }
   )
   public static final class TypeVariant$1 extends BikeDataPoint<TYPE_VARIANT> {
      private final URI baseAddress;

      TypeVariant$1(ProductDataPoints $receiver) {
         this.baseAddress = $receiver.getC().getBase().resolve("TypeVariant/");
      }

      @Override
      public URI getBaseAddress() {
         return this.baseAddress;
      }
   }
}
