package com.bosch.ebike.diagnostic.service.bes3;

import com.bosch.ebike.diagnostic.base.domain.bike.service.bike.BikeInformationService;
import com.bosch.ebike.diagnostic.service.bes3.production.api.ProductionContainerFlashService;
import com.bosch.ebike.diagnostic.service.bes3.production.impl.ProductionContainerFlashServiceImpl;
import com.google.inject.AbstractModule;
import com.google.inject.name.Names;
import kotlin.Metadata;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0014\u00a8\u0006\u0005",
   d2 = {"Lcom/bosch/ebike/diagnostic/service/bes3/Bes3ServicesModule;", "Lcom/google/inject/AbstractModule;", "()V", "configure", "", "eds-domain-bes3"}
)
public final class Bes3ServicesModule extends AbstractModule {
   @Override
   protected void configure() {
      super.configure();
      this.bind(BikeInformationService.class).annotatedWith(Names.named("Bes3")).to(Bes3BusBikeInformationService.class);
      this.bind(ProductionContainerFlashService.class).to(ProductionContainerFlashServiceImpl.class);
      this.bind(Bes3BaseBikeInformationService.class).to(Bes3BusBikeInformationService.class);
   }
}
