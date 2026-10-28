package com.bosch.ebike.diagnostic.service.bes3.bikeflash.api;

import com.bosch.ebike.diagnostic.data.softwareupdate.UpdatePlan;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/FlashInProgressBikeUpdateTransferDetails;",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/TransferDetails;",
         "updatePlan",
         "Lcom/bosch/ebike/diagnostic/data/softwareupdate/UpdatePlan;",
         "(Lcom/bosch/ebike/diagnostic/data/softwareupdate/UpdatePlan;)V",
         "getUpdatePlan",
         "()Lcom/bosch/ebike/diagnostic/data/softwareupdate/UpdatePlan;",
         "eds-domain-bes3"
   }
)
public final class FlashInProgressBikeUpdateTransferDetails implements TransferDetails {
   @NotNull
   private final UpdatePlan updatePlan;

   public FlashInProgressBikeUpdateTransferDetails(@NotNull UpdatePlan updatePlan) {
      super();
      Intrinsics.checkNotNullParameter(updatePlan, "updatePlan");
      this.updatePlan = updatePlan;
   }

   @NotNull
   public final UpdatePlan getUpdatePlan() {
      return this.updatePlan;
   }
}
