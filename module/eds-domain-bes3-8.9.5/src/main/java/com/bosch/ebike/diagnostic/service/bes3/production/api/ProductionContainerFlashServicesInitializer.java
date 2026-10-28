package com.bosch.ebike.diagnostic.service.bes3.production.api;

import com.bosch.ebike.diagnostic.common.common.Initializable;
import com.bosch.ebike.diagnostic.common.service.ServicesInitializer;
import com.bosch.ebike.diagnostic.service.bes3.production.impl.ProductionContainerFlashParticipant;
import com.google.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\b\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006\u00a8\u0006\u0007",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes3/production/api/ProductionContainerFlashServicesInitializer;",
         "Lcom/bosch/ebike/diagnostic/common/service/ServicesInitializer;",
         "productionContainerFlashService",
         "Lcom/bosch/ebike/diagnostic/service/bes3/production/api/ProductionContainerFlashService;",
         "productionContainerFlashParticipant",
         "Lcom/bosch/ebike/diagnostic/service/bes3/production/impl/ProductionContainerFlashParticipant;",
         "(Lcom/bosch/ebike/diagnostic/service/bes3/production/api/ProductionContainerFlashService;Lcom/bosch/ebike/diagnostic/service/bes3/production/impl/ProductionContainerFlashParticipant;)V",
         "eds-domain-bes3"
   }
)
public final class ProductionContainerFlashServicesInitializer extends ServicesInitializer {
   @Inject
   private ProductionContainerFlashServicesInitializer(
      ProductionContainerFlashService productionContainerFlashService, ProductionContainerFlashParticipant productionContainerFlashParticipant
   ) {
      Initializable[] var3 = new Initializable[]{productionContainerFlashService, productionContainerFlashParticipant};
      super(CollectionsKt.listOf(var3));
   }
}
