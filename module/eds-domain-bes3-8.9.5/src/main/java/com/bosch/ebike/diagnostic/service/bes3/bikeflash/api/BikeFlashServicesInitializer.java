package com.bosch.ebike.diagnostic.service.bes3.bikeflash.api;

import com.bosch.ebike.diagnostic.common.service.IService;
import com.bosch.ebike.diagnostic.common.service.ServicesInitializer;
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.impl.BikeFlashLogger;
import com.google.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\b\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006\u00a8\u0006\u0007",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/BikeFlashServicesInitializer;",
         "Lcom/bosch/ebike/diagnostic/common/service/ServicesInitializer;",
         "bikeFlashService",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/BikeFlashService;",
         "bikeFlashLogger",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/impl/BikeFlashLogger;",
         "(Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/BikeFlashService;Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/impl/BikeFlashLogger;)V",
         "eds-domain-bes3"
   }
)
public final class BikeFlashServicesInitializer extends ServicesInitializer {
   @Inject
   private BikeFlashServicesInitializer(BikeFlashService bikeFlashService, BikeFlashLogger bikeFlashLogger) {
      IService[] var3 = new IService[]{bikeFlashService, bikeFlashLogger};
      super(CollectionsKt.listOf(var3));
   }
}
