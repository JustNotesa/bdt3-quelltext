package com.bosch.ebike.diagnostic.bdp.ui.bct.view;

import com.bosch.ebike.diagnostic.bdp.ui.bct.view.controller.BbpTileController;
import com.bosch.ebike.diagnostic.bdp.ui.bct.view.controller.BctTileController;
import com.bosch.ebike.diagnostic.bdp.ui.bct.view.controller.CapacityTestTileController;
import com.bosch.ebike.diagnostic.bdp.ui.bct.view.controller.WinterStorageTileController;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctDomain.BctDomainElement;
import com.google.inject.Inject;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B'\b\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012\u00a8\u0006\u0013",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/BctOverviewTileControllerHolder;",
         "",
         "bctTileController",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/controller/BctTileController;",
         "bbpTileController",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/controller/BbpTileController;",
         "capacityTestTileController",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/controller/CapacityTestTileController;",
         "winterStorageTileController",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/controller/WinterStorageTileController;",
         "(Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/controller/BctTileController;Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/controller/BbpTileController;Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/controller/CapacityTestTileController;Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/controller/WinterStorageTileController;)V",
         "getBbpTileController",
         "()Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/controller/BbpTileController;",
         "getBctTileController",
         "()Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/controller/BctTileController;",
         "getCapacityTestTileController",
         "()Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/controller/CapacityTestTileController;",
         "getWinterStorageTileController",
         "()Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/controller/WinterStorageTileController;",
         "eds-bdp-ui-bct"
   }
)
public final class BctOverviewTileControllerHolder {
   @NotNull
   private final BctTileController bctTileController;
   @NotNull
   private final BbpTileController bbpTileController;
   @NotNull
   private final CapacityTestTileController capacityTestTileController;
   @NotNull
   private final WinterStorageTileController winterStorageTileController;

   @Inject
   private BctOverviewTileControllerHolder(
      BctTileController bctTileController,
      BbpTileController bbpTileController,
      CapacityTestTileController capacityTestTileController,
      WinterStorageTileController winterStorageTileController
   ) {
      this.bctTileController = bctTileController;
      this.bbpTileController = bbpTileController;
      this.capacityTestTileController = capacityTestTileController;
      this.winterStorageTileController = winterStorageTileController;
      this.bctTileController.getViewModel().setBctDomainElement(BctDomainElement.BCT);
      this.bbpTileController.getViewModel().setBctDomainElement(BctDomainElement.BATTERY);
      this.capacityTestTileController.getViewModel().setBctDomainElement(BctDomainElement.CAPACITY_TEST);
      this.winterStorageTileController.getViewModel().setBctDomainElement(BctDomainElement.WINTER_STORAGE);
   }

   @NotNull
   public final BctTileController getBctTileController() {
      return this.bctTileController;
   }

   @NotNull
   public final BbpTileController getBbpTileController() {
      return this.bbpTileController;
   }

   @NotNull
   public final CapacityTestTileController getCapacityTestTileController() {
      return this.capacityTestTileController;
   }

   @NotNull
   public final WinterStorageTileController getWinterStorageTileController() {
      return this.winterStorageTileController;
   }
}
