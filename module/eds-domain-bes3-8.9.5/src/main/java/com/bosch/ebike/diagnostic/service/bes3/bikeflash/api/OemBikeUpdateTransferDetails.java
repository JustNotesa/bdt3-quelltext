package com.bosch.ebike.diagnostic.service.bes3.bikeflash.api;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.BikeProductionData;
import com.bosch.ebike.diagnostic.data.softwareupdate.UpdatePlan;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u000b",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/OemBikeUpdateTransferDetails;",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/TransferDetails;",
         "productionData",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/configuration/BikeProductionData;",
         "updatePlan",
         "Lcom/bosch/ebike/diagnostic/data/softwareupdate/UpdatePlan;",
         "(Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/configuration/BikeProductionData;Lcom/bosch/ebike/diagnostic/data/softwareupdate/UpdatePlan;)V",
         "getProductionData",
         "()Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/configuration/BikeProductionData;",
         "getUpdatePlan",
         "()Lcom/bosch/ebike/diagnostic/data/softwareupdate/UpdatePlan;",
         "eds-domain-bes3"
   }
)
public final class OemBikeUpdateTransferDetails implements TransferDetails {
   @NotNull
   private final BikeProductionData productionData;
   @NotNull
   private final UpdatePlan updatePlan;

   public OemBikeUpdateTransferDetails(@NotNull BikeProductionData productionData, @NotNull UpdatePlan updatePlan) {
      super();
      Intrinsics.checkNotNullParameter(productionData, "productionData");
      Intrinsics.checkNotNullParameter(updatePlan, "updatePlan");
      this.productionData = productionData;
      this.updatePlan = updatePlan;
   }

   @NotNull
   public final BikeProductionData getProductionData() {
      return this.productionData;
   }

   @NotNull
   public final UpdatePlan getUpdatePlan() {
      return this.updatePlan;
   }
}
