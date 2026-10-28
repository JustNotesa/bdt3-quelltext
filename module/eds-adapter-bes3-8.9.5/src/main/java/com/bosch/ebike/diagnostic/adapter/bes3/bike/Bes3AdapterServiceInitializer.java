package com.bosch.ebike.diagnostic.adapter.bes3.bike;

import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.common.service.ServicesInitializer;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001BO\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u00a2\u0006\u0002\u0010\u0014\u00a8\u0006\u0015",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3AdapterServiceInitializer;",
         "Lcom/bosch/ebike/diagnostic/common/service/ServicesInitializer;",
         "bike",
         "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3BikeAdapterImpl;",
         "brc",
         "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3BrcAdapterImpl;",
         "bdu",
         "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3BduAdapterImpl;",
         "bbp1",
         "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3Bbp1AdapterImpl;",
         "bbp2",
         "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3Bbp2AdapterImpl;",
         "bbp3",
         "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3Bbp3AdapterImpl;",
         "bhu",
         "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3BhuAdapterImpl;",
         "bas",
         "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3BasAdapterImpl;",
         "bcm",
         "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3BcmAdapterImpl;",
         "(Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3BikeAdapterImpl;Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3BrcAdapterImpl;Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3BduAdapterImpl;Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3Bbp1AdapterImpl;Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3Bbp2AdapterImpl;Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3Bbp3AdapterImpl;Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3BhuAdapterImpl;Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3BasAdapterImpl;Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3BcmAdapterImpl;)V",
         "eds-adapter-bes3"
   }
)
public final class Bes3AdapterServiceInitializer extends ServicesInitializer {
   @Inject
   public Bes3AdapterServiceInitializer(
      @NotNull Bes3BikeAdapterImpl bike,
      @NotNull Bes3BrcAdapterImpl brc,
      @NotNull Bes3BduAdapterImpl bdu,
      @NotNull Bes3Bbp1AdapterImpl bbp1,
      @NotNull Bes3Bbp2AdapterImpl bbp2,
      @NotNull Bes3Bbp3AdapterImpl bbp3,
      @NotNull Bes3BhuAdapterImpl bhu,
      @NotNull Bes3BasAdapterImpl bas,
      @NotNull Bes3BcmAdapterImpl bcm
   ) {
      super(superArgs$(bike, brc, bdu, bbp1, bbp2, bbp3, bhu, bas, bcm));
   }

   // Kotlin prüft die Parameter vor dem super-Aufruf; Java erlaubt davor keine Anweisungen -> Hilfsmethode (gleiche Reihenfolge)
   private static java.util.List superArgs$(
      Bes3BikeAdapterImpl bike, Bes3BrcAdapterImpl brc, Bes3BduAdapterImpl bdu, Bes3Bbp1AdapterImpl bbp1, Bes3Bbp2AdapterImpl bbp2,
      Bes3Bbp3AdapterImpl bbp3, Bes3BhuAdapterImpl bhu, Bes3BasAdapterImpl bas, Bes3BcmAdapterImpl bcm
   ) {
      Intrinsics.checkNotNullParameter(bike, "bike");
      Intrinsics.checkNotNullParameter(brc, "brc");
      Intrinsics.checkNotNullParameter(bdu, "bdu");
      Intrinsics.checkNotNullParameter(bbp1, "bbp1");
      Intrinsics.checkNotNullParameter(bbp2, "bbp2");
      Intrinsics.checkNotNullParameter(bbp3, "bbp3");
      Intrinsics.checkNotNullParameter(bhu, "bhu");
      Intrinsics.checkNotNullParameter(bas, "bas");
      Intrinsics.checkNotNullParameter(bcm, "bcm");
      return CollectionsKt.listOf(new AbstractService[]{bike, brc, bdu, bbp1, bbp2, bbp3, bhu, bas, bcm});
   }
}
