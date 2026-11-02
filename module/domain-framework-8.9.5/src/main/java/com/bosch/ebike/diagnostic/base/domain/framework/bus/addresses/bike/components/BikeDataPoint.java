package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components;

import com.bosch.ebike.diagnostic.common.bus.DataPoint;
import java.net.URI;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0005\u00a2\u0006\u0002\u0010\u0003R\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00028\u00000\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0002\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\r",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
         "T",
         "Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
         "()V",
         "ForceUpdate",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeMethod;",
         "",
         "getForceUpdate",
         "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeMethod;",
         "RawValue",
         "",
         "getRawValue",
         "()Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
         "domain-framework"
   }
)
public abstract class BikeDataPoint<T> extends DataPoint<T> {
   @NotNull
   private final BikeMethod<Boolean, T> ForceUpdate = (BikeMethod<Boolean, T>)(new BikeDataPoint.ForceUpdate$1<>(this));
   @NotNull
   private final DataPoint<Object> RawValue = new BikeDataPoint.RawValue$1(this);

   @NotNull
   public final BikeMethod<Boolean, T> getForceUpdate() {
      return this.ForceUpdate;
   }

   @NotNull
   public final DataPoint<Object> getRawValue() {
      return this.RawValue;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001R#\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u00048VX\u0096\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\n",
      d2 = {
            "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint$ForceUpdate$1",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeMethod;",
            "",
            "baseAddress",
            "Ljava/net/URI;",
            "kotlin.jvm.PlatformType",
            "getBaseAddress",
            "()Ljava/net/URI;",
            "baseAddress$delegate",
            "Lkotlin/Lazy;",
            "domain-framework"
      }
   )
   public static final class ForceUpdate$1<T> extends BikeMethod<Boolean, T> {
      @NotNull
      private final Lazy baseAddress$delegate;

      ForceUpdate$1(BikeDataPoint $receiver) {
         this.baseAddress$delegate = LazyKt.lazy(new BikeDataPoint.ForceUpdate$1.baseAddress$2($receiver));
      }

      @Override
      public URI getBaseAddress() {
         Lazy baseAddressDelegate = this.baseAddress$delegate;
         return (URI)baseAddressDelegate.getValue();
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001\"\u0004\b\u0000\u0010\u0003H\n\u00a2\u0006\u0002\b\u0004",
         d2 = {"<anonymous>", "Ljava/net/URI;", "kotlin.jvm.PlatformType", "T", "invoke"}
      )
      static final class baseAddress$2<T> extends Lambda<URI> implements Function0<URI> {
         final BikeDataPoint<T> this$0;

         baseAddress$2(BikeDataPoint $receiver) {
            super(0);
            this.this$0 = $receiver;
         }

         public final URI invoke() {
            return this.this$0.getBaseAddress().resolve("ForceUpdate/");
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R#\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u00048VX\u0096\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\n",
      d2 = {
            "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint$RawValue$1",
            "Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
            "",
            "baseAddress",
            "Ljava/net/URI;",
            "kotlin.jvm.PlatformType",
            "getBaseAddress",
            "()Ljava/net/URI;",
            "baseAddress$delegate",
            "Lkotlin/Lazy;",
            "domain-framework"
      }
   )
   public static final class RawValue$1<T> extends DataPoint<Object> {
      @NotNull
      private final Lazy baseAddress$delegate;

      RawValue$1(BikeDataPoint $receiver) {
         this.baseAddress$delegate = LazyKt.lazy(new BikeDataPoint.RawValue$1.baseAddress$2($receiver));
      }

      @Override
      public URI getBaseAddress() {
         Lazy baseAddressDelegate = this.baseAddress$delegate;
         return (URI)baseAddressDelegate.getValue();
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001\"\u0004\b\u0000\u0010\u0003H\n\u00a2\u0006\u0002\b\u0004",
         d2 = {"<anonymous>", "Ljava/net/URI;", "kotlin.jvm.PlatformType", "T", "invoke"}
      )
      static final class baseAddress$2<T> extends Lambda<URI> implements Function0<URI> {
         final BikeDataPoint<T> this$0;

         baseAddress$2(BikeDataPoint $receiver) {
            super(0);
            this.this$0 = $receiver;
         }

         public final URI invoke() {
            return this.this$0.getBaseAddress().resolve("RawValue/");
         }
      }
   }
}
