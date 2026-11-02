package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components;

import com.bosch.ebike.diagnostic.common.bus.AddressBook;
import java.net.URI;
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
   d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u001b\u0010\u0005\u001a\u00020\u00068VX\u0096\u0084\u0002\u00a2\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u000b\u001a\u00020\f8VX\u0096\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u00038VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012\u00a8\u0006\u0014",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Product;",
         "Lcom/bosch/ebike/diagnostic/common/bus/AddressBook;",
         "base",
         "Ljava/net/URI;",
         "(Ljava/net/URI;)V",
         "DataPoints",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ProductDataPoints;",
         "getDataPoints",
         "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ProductDataPoints;",
         "DataPoints$delegate",
         "Lkotlin/Lazy;",
         "Methods",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ProductMethods;",
         "getMethods",
         "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ProductMethods;",
         "Methods$delegate",
         "address",
         "getAddress",
         "()Ljava/net/URI;",
         "getBase",
         "domain-framework"
   }
)
public class Product extends AddressBook {
   @NotNull
   private final URI base;
   @NotNull
   private final Lazy Methods$delegate;
   @NotNull
   private final Lazy DataPoints$delegate;

   public Product(@NotNull URI base) {
      super();
      Intrinsics.checkNotNullParameter(base, "base");
      this.base = base;
      this.Methods$delegate = LazyKt.lazy(new Product.Methods$2(this));
      this.DataPoints$delegate = LazyKt.lazy(new Product.DataPoints$2(this));
   }

   @NotNull
   public URI getBase() {
      return this.base;
   }

   @NotNull
   @Override
   public URI getAddress() {
      URI resolvedAddress = this.getBase().resolve("*");
      Intrinsics.checkNotNullExpressionValue(resolvedAddress, "base.resolve(\"*\")");
      return resolvedAddress;
   }

   @NotNull
   public ProductMethods getMethods() {
      Lazy methodsDelegate = this.Methods$delegate;
      return (ProductMethods)methodsDelegate.getValue();
   }

   @NotNull
   public ProductDataPoints getDataPoints() {
      Lazy dataPointsDelegate = this.DataPoints$delegate;
      return (ProductDataPoints)dataPointsDelegate.getValue();
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n\u00a2\u0006\u0002\b\u0002",
      d2 = {"<anonymous>", "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ProductDataPoints;", "invoke"}
   )
   static final class DataPoints$2 extends Lambda<ProductDataPoints> implements Function0<ProductDataPoints> {
      final Product this$0;

      DataPoints$2(Product $receiver) {
         super(0);
         this.this$0 = $receiver;
      }

      @NotNull
      public final ProductDataPoints invoke() {
         return new ProductDataPoints(this.this$0);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n\u00a2\u0006\u0002\b\u0002",
      d2 = {"<anonymous>", "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ProductMethods;", "invoke"}
   )
   static final class Methods$2 extends Lambda<ProductMethods> implements Function0<ProductMethods> {
      final Product this$0;

      Methods$2(Product $receiver) {
         super(0);
         this.this$0 = $receiver;
      }

      @NotNull
      public final ProductMethods invoke() {
         return new ProductMethods(this.this$0);
      }
   }
}
