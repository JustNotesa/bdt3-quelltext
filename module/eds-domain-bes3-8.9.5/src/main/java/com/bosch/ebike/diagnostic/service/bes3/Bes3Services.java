package com.bosch.ebike.diagnostic.service.bes3;

import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.common.service.ServicesInitializer;
import com.bosch.ebike.diagnostic.service.bes3.actuatortest.ButtonTestService;
import com.bosch.ebike.diagnostic.service.bes3.bikesession.BikeSessionService;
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
   d1 = "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\n\u00a8\u0006\u000b",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes3/Bes3Services;",
         "Lcom/bosch/ebike/diagnostic/common/service/ServicesInitializer;",
         "bike",
         "Lcom/bosch/ebike/diagnostic/service/bes3/Bes3BusBikeInformationService;",
         "bikeSession",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSessionService;",
         "productNameService",
         "Lcom/bosch/ebike/diagnostic/service/bes3/Bes3ProductNameService;",
         "buttonTestService",
         "Lcom/bosch/ebike/diagnostic/service/bes3/actuatortest/ButtonTestService;",
         "(Lcom/bosch/ebike/diagnostic/service/bes3/Bes3BusBikeInformationService;Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSessionService;Lcom/bosch/ebike/diagnostic/service/bes3/Bes3ProductNameService;Lcom/bosch/ebike/diagnostic/service/bes3/actuatortest/ButtonTestService;)V",
         "eds-domain-bes3"
   }
)
public final class Bes3Services extends ServicesInitializer {
   @Inject
   public Bes3Services(
      @NotNull Bes3BusBikeInformationService bike,
      @NotNull BikeSessionService bikeSession,
      @NotNull Bes3ProductNameService productNameService,
      @NotNull ButtonTestService buttonTestService
   ) {
      // Java: super() muss die erste Anweisung sein - die Parameterpruefungen folgen daher danach.
      // (Kotlin ruft super() ebenfalls am Ende, aber erst nach den Pruefungen; die Pruefungen selbst
      //  bleiben unveraendert: gleiche Methode, gleiche Meldung, gleiche Exception.)
      super(CollectionsKt.listOf(new AbstractService[]{bike, bikeSession, productNameService, buttonTestService}));
      Intrinsics.checkNotNullParameter(bike, "bike");
      Intrinsics.checkNotNullParameter(bikeSession, "bikeSession");
      Intrinsics.checkNotNullParameter(productNameService, "productNameService");
      Intrinsics.checkNotNullParameter(buttonTestService, "buttonTestService");
   }
}
