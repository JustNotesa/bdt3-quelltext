package com.bosch.ebike.diagnostic.base.domain.swsm;

import com.bosch.ebike.diagnostic.bdp.domain.service.swsm.SwsmParticipant;
import com.bosch.ebike.diagnostic.common.common.Initializable;
import com.bosch.ebike.diagnostic.common.service.ServicesInitializer;
import com.google.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\b\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006\u00a8\u0006\u0007",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/swsm/SwsmServicesInitializer;",
         "Lcom/bosch/ebike/diagnostic/common/service/ServicesInitializer;",
         "swsmService",
         "Lcom/bosch/ebike/diagnostic/base/domain/swsm/SwsmService;",
         "swsmParticipant",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/swsm/SwsmParticipant;",
         "(Lcom/bosch/ebike/diagnostic/base/domain/swsm/SwsmService;Lcom/bosch/ebike/diagnostic/bdp/domain/service/swsm/SwsmParticipant;)V",
         "eds-domain-swsm"
   }
)
public final class SwsmServicesInitializer extends ServicesInitializer {
   @Inject
   private SwsmServicesInitializer(SwsmService swsmService, SwsmParticipant swsmParticipant) {
      super(init$args$0(swsmService, swsmParticipant));
   }

   // Anweisungen vor super(...) aus dem Konstruktor ausgelagert (Java erlaubt sie dort nicht)
   private static <T> T init$args$0(SwsmService swsmService, SwsmParticipant swsmParticipant) {
      Initializable[] initializables = new Initializable[]{swsmService, swsmParticipant};
      return (T)(CollectionsKt.listOf(initializables));
   }
}
