package com.bosch.ebike.diagnostic.domain.hsm;

import com.bosch.ebike.diagnostic.common.common.Initializable;
import com.bosch.ebike.diagnostic.common.service.ServicesInitializer;
import com.bosch.ebike.diagnostic.domain.hsm.api.HsmService;
import com.google.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\b\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006\u00a8\u0006\u0007",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/domain/hsm/HsmServicesInitializer;",
         "Lcom/bosch/ebike/diagnostic/common/service/ServicesInitializer;",
         "hsmService",
         "Lcom/bosch/ebike/diagnostic/domain/hsm/api/HsmService;",
         "hsmParticipant",
         "Lcom/bosch/ebike/diagnostic/domain/hsm/HsmParticipant;",
         "(Lcom/bosch/ebike/diagnostic/domain/hsm/api/HsmService;Lcom/bosch/ebike/diagnostic/domain/hsm/HsmParticipant;)V",
         "eds-domain-hsm"
   }
)
public final class HsmServicesInitializer extends ServicesInitializer {
   @Inject
   private HsmServicesInitializer(HsmService hsmService, HsmParticipant hsmParticipant) {
      super(init$args$0(hsmService, hsmParticipant));
   }

   // Anweisungen vor super(...) aus dem Konstruktor ausgelagert (Java erlaubt sie dort nicht)
   private static <T> T init$args$0(HsmService hsmService, HsmParticipant hsmParticipant) {
      Initializable[] initializables = new Initializable[]{hsmService, hsmParticipant};
      return (T)(CollectionsKt.listOf(initializables));
   }
}
