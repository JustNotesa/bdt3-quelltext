package com.bosch.ebike.diagnostic.base.domain.bike.service.bike;

import com.bosch.ebike.diagnostic.common.service.IService;
import kotlin.Metadata;
import kotlinx.coroutines.flow.Flow;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\bf\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eR\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0018\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\b\u0010\u0006R\u0018\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u000b\u0010\u0006R\u0018\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\r\u0010\u0006\u00a8\u0006\u000f",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/bike/service/bike/BikeInformationService;",
         "Lcom/bosch/ebike/diagnostic/common/service/IService;",
         "bikeConnected",
         "Lkotlinx/coroutines/flow/Flow;",
         "",
         "getBikeConnected",
         "()Lkotlinx/coroutines/flow/Flow;",
         "bikeConnectedAndReadOut",
         "getBikeConnectedAndReadOut",
         "openRequestCount",
         "",
         "getOpenRequestCount",
         "readingOutOther",
         "getReadingOutOther",
         "Companion",
         "domain-bike"
   }
)
public interface BikeInformationService extends IService {
   @NotNull
   BikeInformationService.Companion Companion = BikeInformationService.Companion.$$INSTANCE;
   @NotNull
   String BES2 = "Bes2";
   @NotNull
   String BES3 = "Bes3";

   @NotNull
   Flow<Boolean> getBikeConnected();

   @NotNull
   Flow<Boolean> getBikeConnectedAndReadOut();

   @NotNull
   Flow<Integer> getOpenRequestCount();

   @NotNull
   Flow<Boolean> getReadingOutOther();

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006",
      d2 = {"Lcom/bosch/ebike/diagnostic/base/domain/bike/service/bike/BikeInformationService$Companion;", "", "()V", "BES2", "", "BES3", "domain-bike"}
   )
   final class Companion {
      static final BikeInformationService.Companion $$INSTANCE = new BikeInformationService.Companion();
      @NotNull
      public static final String BES2 = "Bes2";
      @NotNull
      public static final String BES3 = "Bes3";

      private Companion() {
      }
   }
}
