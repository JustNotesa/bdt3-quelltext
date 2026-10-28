package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components;

import java.net.URI;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/CanEShift;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ThirdPartyComponent;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ThirdPartyDeviceInfo;",
         "()V",
         "address",
         "Ljava/net/URI;",
         "getAddress",
         "()Ljava/net/URI;",
         "domain-framework"
   }
)
public final class CanEShift extends ThirdPartyComponent<ThirdPartyDeviceInfo> {
   @NotNull
   public static final CanEShift INSTANCE = new CanEShift();
   @NotNull
   private static final URI address = uri$init("/CanEShift/*");

   private CanEShift() {
   }

   @NotNull
   @Override
   public URI getAddress() {
      return address;
   }

   // Kotlin kennt keine geprüften Ausnahmen: new URI(...) wirft URISyntaxException unverändert weiter (sneakyThrow)
   private static java.net.URI uri$init(String uri) {
      try {
         return new java.net.URI(uri);
      } catch (java.net.URISyntaxException e) {
         throw uri$sneakyThrow(e);
      }
   }

   @SuppressWarnings("unchecked")
   private static <E extends Throwable> E uri$sneakyThrow(Throwable e) throws E {
      throw (E)e;
   }
}
