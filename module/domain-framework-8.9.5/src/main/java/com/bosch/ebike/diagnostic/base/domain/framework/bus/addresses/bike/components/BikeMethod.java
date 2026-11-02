package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components;

import com.bosch.ebike.diagnostic.common.bus.Method;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import java.net.URI;
import java.util.concurrent.CompletableFuture;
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
   d1 = "\u0000 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u0003B\u0005\u00a2\u0006\u0002\u0010\u0004R/\u0010\u0005\u001a \u0012\u0004\u0012\u00028\u0000\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00010\u00070\u00060\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR/\u0010\u000b\u001a \u0012\u0004\u0012\u00028\u0000\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00010\u00070\u00060\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\n\u00a8\u0006\r",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeMethod;",
         "A",
         "R",
         "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
         "()V",
         "InBackgroundNativeAsync",
         "Ljava/util/concurrent/CompletableFuture;",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "getInBackgroundNativeAsync",
         "()Lcom/bosch/ebike/diagnostic/common/bus/Method;",
         "NativeAsync",
         "getNativeAsync",
         "domain-framework"
   }
)
public abstract class BikeMethod<A, R> extends Method<A, R> {
   @NotNull
   private final Method<A, CompletableFuture<Either<ErrorResult, R>>> NativeAsync = new BikeMethod.NativeAsync$1<>(this);
   @NotNull
   private final Method<A, CompletableFuture<Either<ErrorResult, R>>> InBackgroundNativeAsync = new BikeMethod.InBackgroundNativeAsync$1<>(this);

   @NotNull
   public final Method<A, CompletableFuture<Either<ErrorResult, R>>> getNativeAsync() {
      return this.NativeAsync;
   }

   @NotNull
   public final Method<A, CompletableFuture<Either<ErrorResult, R>>> getInBackgroundNativeAsync() {
      return this.InBackgroundNativeAsync;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002 \u0012\u0004\u0012\u00028\u0000\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00010\u00030\u00020\u0001R#\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u00068VX\u0096\u0084\u0002\u00a2\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\t\u00a8\u0006\f",
      d2 = {
            "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeMethod$InBackgroundNativeAsync$1",
            "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
            "Ljava/util/concurrent/CompletableFuture;",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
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
   public static final class InBackgroundNativeAsync$1<A, R> extends Method<A, CompletableFuture<Either<ErrorResult, R>>> {
      @NotNull
      private final Lazy baseAddress$delegate;

      InBackgroundNativeAsync$1(BikeMethod $receiver) {
         this.baseAddress$delegate = LazyKt.lazy(new BikeMethod.InBackgroundNativeAsync$1.baseAddress$2($receiver));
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
         d1 = "\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001\"\u0004\b\u0000\u0010\u0003\"\u0004\b\u0001\u0010\u0004H\n\u00a2\u0006\u0002\b\u0005",
         d2 = {"<anonymous>", "Ljava/net/URI;", "kotlin.jvm.PlatformType", "A", "R", "invoke"}
      )
      static final class baseAddress$2<A, R> extends Lambda<URI> implements Function0<URI> {
         final BikeMethod<A, R> this$0;

         baseAddress$2(BikeMethod $receiver) {
            super(0);
            this.this$0 = $receiver;
         }

         public final URI invoke() {
            return this.this$0.getBaseAddress().resolve("InBackground/");
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002 \u0012\u0004\u0012\u00028\u0000\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00010\u00030\u00020\u0001R#\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u00068VX\u0096\u0084\u0002\u00a2\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\t\u00a8\u0006\f",
      d2 = {
            "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeMethod$NativeAsync$1",
            "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
            "Ljava/util/concurrent/CompletableFuture;",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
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
   public static final class NativeAsync$1<A, R> extends Method<A, CompletableFuture<Either<ErrorResult, R>>> {
      @NotNull
      private final Lazy baseAddress$delegate;

      NativeAsync$1(BikeMethod $receiver) {
         this.baseAddress$delegate = LazyKt.lazy(new BikeMethod.NativeAsync$1.baseAddress$2($receiver));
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
         d1 = "\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001\"\u0004\b\u0000\u0010\u0003\"\u0004\b\u0001\u0010\u0004H\n\u00a2\u0006\u0002\b\u0005",
         d2 = {"<anonymous>", "Ljava/net/URI;", "kotlin.jvm.PlatformType", "A", "R", "invoke"}
      )
      static final class baseAddress$2<A, R> extends Lambda<URI> implements Function0<URI> {
         final BikeMethod<A, R> this$0;

         baseAddress$2(BikeMethod $receiver) {
            super(0);
            this.this$0 = $receiver;
         }

         public final URI invoke() {
            return this.this$0.getBaseAddress().resolve("Async/");
         }
      }
   }
}
