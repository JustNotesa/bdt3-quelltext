package com.bosch.ebike.diagnostic.adapter.bes2.bike;

import com.bosch.ebike.diagnostic.adapter.bes2.communication.uds.Bes2UdsAdapter;
import com.bosch.ebike.diagnostic.common.common.Initializable;
import com.bosch.ebike.diagnostic.common.service.ServicesInitializer;
import com.bosch.ebike.diagnostic.service.bes2.Bes2BasAdapter;
import com.bosch.ebike.diagnostic.service.bes2.Bes2BbpAdapter;
import com.bosch.ebike.diagnostic.service.bes2.Bes2BduAdapter;
import com.bosch.ebike.diagnostic.service.bes2.Bes2BikeAdapter;
import com.bosch.ebike.diagnostic.service.bes2.Bes2BikeConnectionStateService;
import com.bosch.ebike.diagnostic.service.bes2.Bes2BuiAdapter;
import com.google.inject.name.Named;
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
   d1 = "\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001BS\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\b\u0001\u0010\f\u001a\u00020\r\u0012\b\b\u0001\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u00a2\u0006\u0002\u0010\u0013\u00a8\u0006\u0014",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/Bes2AdapterServiceInitializer;",
         "Lcom/bosch/ebike/diagnostic/common/service/ServicesInitializer;",
         "uds",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/communication/uds/Bes2UdsAdapter;",
         "bike",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BikeAdapter;",
         "bui",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BuiAdapter;",
         "bdu",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BduAdapter;",
         "bas",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BasAdapter;",
         "bbp1",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BbpAdapter;",
         "bbp2",
         "bbpManager",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/BbpManagerImpl;",
         "bes2BikeConnectionStateService",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BikeConnectionStateService;",
         "(Lcom/bosch/ebike/diagnostic/adapter/bes2/communication/uds/Bes2UdsAdapter;Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BikeAdapter;Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BuiAdapter;Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BduAdapter;Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BasAdapter;Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BbpAdapter;Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BbpAdapter;Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/BbpManagerImpl;Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BikeConnectionStateService;)V",
         "eds-adapter-bes2"
   }
)
public final class Bes2AdapterServiceInitializer extends ServicesInitializer {
   @Inject
   public Bes2AdapterServiceInitializer(
      @NotNull Bes2UdsAdapter uds,
      @NotNull Bes2BikeAdapter bike,
      @NotNull Bes2BuiAdapter bui,
      @NotNull Bes2BduAdapter bdu,
      @NotNull Bes2BasAdapter bas,
      @Named("BBP1") @NotNull Bes2BbpAdapter bbp1,
      @Named("BBP2") @NotNull Bes2BbpAdapter bbp2,
      @NotNull BbpManagerImpl bbpManager,
      @NotNull Bes2BikeConnectionStateService bes2BikeConnectionStateService
   ) {
      super($superArg$0(uds, bike, bui, bdu, bas, bbp1, bbp2, bbpManager, bes2BikeConnectionStateService));
   }

   // Kotlin prüft die Parameter vor dem super-Aufruf; in Java über diese Hilfsmethode (gleiche Reihenfolge)
   private static java.util.List $superArg$0(Bes2UdsAdapter uds, Bes2BikeAdapter bike, Bes2BuiAdapter bui, Bes2BduAdapter bdu, Bes2BasAdapter bas, Bes2BbpAdapter bbp1, Bes2BbpAdapter bbp2, BbpManagerImpl bbpManager, Bes2BikeConnectionStateService bes2BikeConnectionStateService) {
      Intrinsics.checkNotNullParameter(uds, "uds");
      Intrinsics.checkNotNullParameter(bike, "bike");
      Intrinsics.checkNotNullParameter(bui, "bui");
      Intrinsics.checkNotNullParameter(bdu, "bdu");
      Intrinsics.checkNotNullParameter(bas, "bas");
      Intrinsics.checkNotNullParameter(bbp1, "bbp1");
      Intrinsics.checkNotNullParameter(bbp2, "bbp2");
      Intrinsics.checkNotNullParameter(bbpManager, "bbpManager");
      Intrinsics.checkNotNullParameter(bes2BikeConnectionStateService, "bes2BikeConnectionStateService");
      return CollectionsKt.listOf(new Initializable[]{uds, bike, bui, bdu, bas, bbp1, bbp2, bbpManager, bes2BikeConnectionStateService});
   }
}
