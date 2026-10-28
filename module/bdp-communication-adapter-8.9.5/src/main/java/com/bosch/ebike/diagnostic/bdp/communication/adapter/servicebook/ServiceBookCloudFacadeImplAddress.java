package com.bosch.ebike.diagnostic.bdp.communication.adapter.servicebook;

import com.bosch.ebike.diagnostic.common.bus.AddressBook;
import java.net.URI;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/communication/adapter/servicebook/ServiceBookCloudFacadeImplAddress;",
         "Lcom/bosch/ebike/diagnostic/common/bus/AddressBook;",
         "()V",
         "address",
         "Ljava/net/URI;",
         "getAddress",
         "()Ljava/net/URI;",
         "bdp-communication-adapter"
   }
)
public final class ServiceBookCloudFacadeImplAddress extends AddressBook {
   @NotNull
   public static final ServiceBookCloudFacadeImplAddress INSTANCE = new ServiceBookCloudFacadeImplAddress();
   @NotNull
   private static final URI address;

   static {
      try {
         address = new URI("/ServiceBookCloudFacadeImpl/");
      } catch (java.net.URISyntaxException $e) {
         throw ServiceBookCloudFacadeImplAddress.<RuntimeException>$sneakyThrow($e); // Kotlin: ungeprüft, unverändert weiterwerfen
      }
   }

   private ServiceBookCloudFacadeImplAddress() {
   }

   @NotNull
   @Override
   public URI getAddress() {
      return address;
   }

   @SuppressWarnings("unchecked")
   private static <T extends Throwable> RuntimeException $sneakyThrow(Throwable t) throws T {
      throw (T)t;
   }
}
