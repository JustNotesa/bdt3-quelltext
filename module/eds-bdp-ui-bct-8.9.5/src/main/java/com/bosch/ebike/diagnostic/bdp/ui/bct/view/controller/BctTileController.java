package com.bosch.ebike.diagnostic.bdp.ui.bct.view.controller;

import com.bosch.ebike.diagnostic.bdp.ui.bct.control.bct.BctOverviewTileIssueIconViewModel;
import com.google.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/controller/BctTileController;",
         "",
         "viewModel",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/control/bct/BctOverviewTileIssueIconViewModel;",
         "(Lcom/bosch/ebike/diagnostic/bdp/ui/bct/control/bct/BctOverviewTileIssueIconViewModel;)V",
         "getViewModel",
         "()Lcom/bosch/ebike/diagnostic/bdp/ui/bct/control/bct/BctOverviewTileIssueIconViewModel;",
         "eds-bdp-ui-bct"
   }
)
public final class BctTileController {
   @NotNull
   private final BctOverviewTileIssueIconViewModel viewModel;

   @Inject
   public BctTileController(@NotNull BctOverviewTileIssueIconViewModel viewModel) {
      super();
      Intrinsics.checkNotNullParameter(viewModel, "viewModel");
      this.viewModel = viewModel;
   }

   @NotNull
   public final BctOverviewTileIssueIconViewModel getViewModel() {
      return this.viewModel;
   }
}
