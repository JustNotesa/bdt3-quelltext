package com.bosch.ebike.diagnostic.domain.bct.internal;

import com.bosch.ebike.diagnostic.common.common.Initializable;
import com.bosch.ebike.diagnostic.common.service.ServicesInitializer;
import com.bosch.ebike.diagnostic.domain.bct.api.client.BctService;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001f\b\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\b\u00a8\u0006\t",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/domain/bct/internal/BctServicesInitializer;",
         "Lcom/bosch/ebike/diagnostic/common/service/ServicesInitializer;",
         "bctService",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/client/BctService;",
         "bctParticipant",
         "Lcom/bosch/ebike/diagnostic/domain/bct/internal/BctParticipant;",
         "bctDataMiningService",
         "Lcom/bosch/ebike/diagnostic/domain/bct/internal/BctDataMiningService;",
         "(Lcom/bosch/ebike/diagnostic/domain/bct/api/client/BctService;Lcom/bosch/ebike/diagnostic/domain/bct/internal/BctParticipant;Lcom/bosch/ebike/diagnostic/domain/bct/internal/BctDataMiningService;)V",
         "eds-domain-bct"
   }
)
public final class BctServicesInitializer extends ServicesInitializer {
   @Inject
   private BctServicesInitializer(BctService bctService, BctParticipant bctParticipant, BctDataMiningService bctDataMiningService) {
      super(init$args$0(bctService, bctParticipant, bctDataMiningService));
   }

   // Anweisungen vor super(...) aus dem Konstruktor ausgelagert (Java erlaubt sie dort nicht)
   private static <T> T init$args$0(BctService bctService, BctParticipant bctParticipant, BctDataMiningService bctDataMiningService) {
      Initializable[] initializables = new Initializable[]{bctService, bctParticipant, bctDataMiningService};
      return (T)(CollectionsKt.listOf(initializables));
   }
}
