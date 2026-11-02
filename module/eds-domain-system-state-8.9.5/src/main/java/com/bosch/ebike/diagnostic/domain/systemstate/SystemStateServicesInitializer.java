package com.bosch.ebike.diagnostic.domain.systemstate;

import com.bosch.ebike.diagnostic.common.service.IService;
import com.bosch.ebike.diagnostic.common.service.ServicesInitializer;
import com.bosch.ebike.diagnostic.domain.systemstate.context.ContextService;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006\u00a8\u0006\u0007",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/domain/systemstate/SystemStateServicesInitializer;",
         "Lcom/bosch/ebike/diagnostic/common/service/ServicesInitializer;",
         "contextService",
         "Lcom/bosch/ebike/diagnostic/domain/systemstate/context/ContextService;",
         "systemStateService",
         "Lcom/bosch/ebike/diagnostic/domain/systemstate/SystemStateService;",
         "(Lcom/bosch/ebike/diagnostic/domain/systemstate/context/ContextService;Lcom/bosch/ebike/diagnostic/domain/systemstate/SystemStateService;)V",
         "eds-domain-system-state"
   }
)
public final class SystemStateServicesInitializer extends ServicesInitializer {
   @Inject
   private SystemStateServicesInitializer(ContextService contextService, SystemStateService systemStateService) {
      super(init$args$0(contextService, systemStateService));
   }

   // Anweisungen vor super(...) aus dem Konstruktor ausgelagert (Java erlaubt sie dort nicht)
   private static <T> T init$args$0(ContextService contextService, SystemStateService systemStateService) {
      IService[] servicesRaw = new IService[]{contextService, systemStateService};
      return (T)(CollectionsKt.listOf(servicesRaw));
   }
}
