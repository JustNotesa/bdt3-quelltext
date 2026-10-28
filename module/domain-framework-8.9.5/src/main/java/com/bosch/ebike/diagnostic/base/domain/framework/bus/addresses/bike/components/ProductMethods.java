package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components;

import com.bosch.ebike.diagnostic.common.bus.Method;
import java.net.URI;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R!\u0010\u0005\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0007\u0012\u0004\u0012\u00020\b0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0002\u001a\u00020\u0003X\u0084\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\r",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ProductMethods;",
         "",
         "c",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Product;",
         "(Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Product;)V",
         "MessagBusDataPointName",
         "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
         "",
         "getMessagBusDataPointName",
         "()Lcom/bosch/ebike/diagnostic/common/bus/Method;",
         "getC",
         "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Product;",
         "domain-framework"
   }
)
public class ProductMethods {
   @NotNull
   private final Product c;
   @NotNull
   private final Method<BikeDataPoint<?>, String> MessagBusDataPointName;

   public ProductMethods(@NotNull Product c) {
      super();
      Intrinsics.checkNotNullParameter(c, "c");
      this.c = c;
      this.MessagBusDataPointName = new ProductMethods.MessagBusDataPointName$1(this);
   }

   @NotNull
   protected final Product getC() {
      return this.c;
   }

   @NotNull
   public final Method<BikeDataPoint<?>, String> getMessagBusDataPointName() {
      return this.MessagBusDataPointName;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0002\u0012\u0004\u0012\u00020\u00030\u0001R\u001c\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t",
      d2 = {
            "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ProductMethods$MessagBusDataPointName$1",
            "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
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
   public static final class MessagBusDataPointName$1 extends Method<BikeDataPoint<?>, String> {
      private final URI baseAddress;

      MessagBusDataPointName$1(ProductMethods $receiver) {
         this.baseAddress = $receiver.getC().getBase().resolve("GetMessagBusDataPointName/");
      }

      @Override
      public URI getBaseAddress() {
         return this.baseAddress;
      }
   }
}
