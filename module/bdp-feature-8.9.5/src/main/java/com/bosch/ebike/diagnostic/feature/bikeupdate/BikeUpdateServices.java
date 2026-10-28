package com.bosch.ebike.diagnostic.feature.bikeupdate;

import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.common.service.ServicesInitializer;
import com.bosch.ebike.diagnostic.feature.bikeupdate.api.BikeUpdateBikeInformationService;
import com.bosch.ebike.diagnostic.feature.bikeupdate.api.BikeUpdateService;
import com.bosch.ebike.diagnostic.feature.bikeupdate.api.IbdBikeUpdateService;
import com.bosch.ebike.diagnostic.feature.bikeupdate.impl.BikeUpdateBikeInformationServiceBes2;
import com.bosch.ebike.diagnostic.feature.bikeupdate.impl.BikeUpdateBikeInformationServiceBes3;
import com.bosch.ebike.diagnostic.feature.bikeupdate.impl.BikeUpdateServiceBes2;
import com.bosch.ebike.diagnostic.feature.bikeupdate.impl.BikeUpdateServiceBes3;
import com.bosch.ebike.diagnostic.feature.bikeupdate.impl.IbdBikeUpdateServiceBes2;
import com.bosch.ebike.diagnostic.feature.bikeupdate.impl.IbdBikeUpdateServiceBes3;
import com.google.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001BO\b\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u00a2\u0006\u0002\u0010\u0014\u00a8\u0006\u0015",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/BikeUpdateServices;",
         "Lcom/bosch/ebike/diagnostic/common/service/ServicesInitializer;",
         "bikeUpdateService",
         "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/api/BikeUpdateService;",
         "bikeUpdateServiceBes2",
         "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/impl/BikeUpdateServiceBes2;",
         "bikeUpdateServiceBes3",
         "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/impl/BikeUpdateServiceBes3;",
         "ibdBikeUpdateService",
         "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/api/IbdBikeUpdateService;",
         "ibdBikeUpdateServiceBes2",
         "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/impl/IbdBikeUpdateServiceBes2;",
         "ibdBikeUpdateServiceBes3",
         "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/impl/IbdBikeUpdateServiceBes3;",
         "bikeUpdateBikeInformationService",
         "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/api/BikeUpdateBikeInformationService;",
         "bikeUpdateBikeInformationServiceBes2",
         "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/impl/BikeUpdateBikeInformationServiceBes2;",
         "bikeUpdateBikeInformationServiceBes3",
         "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/impl/BikeUpdateBikeInformationServiceBes3;",
         "(Lcom/bosch/ebike/diagnostic/feature/bikeupdate/api/BikeUpdateService;Lcom/bosch/ebike/diagnostic/feature/bikeupdate/impl/BikeUpdateServiceBes2;Lcom/bosch/ebike/diagnostic/feature/bikeupdate/impl/BikeUpdateServiceBes3;Lcom/bosch/ebike/diagnostic/feature/bikeupdate/api/IbdBikeUpdateService;Lcom/bosch/ebike/diagnostic/feature/bikeupdate/impl/IbdBikeUpdateServiceBes2;Lcom/bosch/ebike/diagnostic/feature/bikeupdate/impl/IbdBikeUpdateServiceBes3;Lcom/bosch/ebike/diagnostic/feature/bikeupdate/api/BikeUpdateBikeInformationService;Lcom/bosch/ebike/diagnostic/feature/bikeupdate/impl/BikeUpdateBikeInformationServiceBes2;Lcom/bosch/ebike/diagnostic/feature/bikeupdate/impl/BikeUpdateBikeInformationServiceBes3;)V",
         "bdp-feature"
   }
)
public final class BikeUpdateServices extends ServicesInitializer {
   @Inject
   private BikeUpdateServices(
      BikeUpdateService bikeUpdateService,
      BikeUpdateServiceBes2 bikeUpdateServiceBes2,
      BikeUpdateServiceBes3 bikeUpdateServiceBes3,
      IbdBikeUpdateService ibdBikeUpdateService,
      IbdBikeUpdateServiceBes2 ibdBikeUpdateServiceBes2,
      IbdBikeUpdateServiceBes3 ibdBikeUpdateServiceBes3,
      BikeUpdateBikeInformationService bikeUpdateBikeInformationService,
      BikeUpdateBikeInformationServiceBes2 bikeUpdateBikeInformationServiceBes2,
      BikeUpdateBikeInformationServiceBes3 bikeUpdateBikeInformationServiceBes3
   ) {
      AbstractService[] var10 = new AbstractService[]{
         bikeUpdateService,
         bikeUpdateServiceBes2,
         bikeUpdateServiceBes3,
         ibdBikeUpdateService,
         ibdBikeUpdateServiceBes2,
         ibdBikeUpdateServiceBes3,
         bikeUpdateBikeInformationService,
         bikeUpdateBikeInformationServiceBes2,
         bikeUpdateBikeInformationServiceBes3
      };
      super(CollectionsKt.listOf(var10));
   }
}
