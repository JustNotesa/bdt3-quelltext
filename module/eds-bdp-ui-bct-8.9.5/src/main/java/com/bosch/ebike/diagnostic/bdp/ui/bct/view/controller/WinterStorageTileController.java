package com.bosch.ebike.diagnostic.bdp.ui.bct.view.controller;

import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.bdp.ui.bct.control.bct.BctOverviewTileViewModel;
import com.bosch.ebike.diagnostic.domain.bct.api.status.BctOperationStatus;
import com.google.inject.Inject;
import java.util.EnumSet;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\f",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/controller/WinterStorageTileController;",
         "",
         "viewModel",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/control/bct/BctOverviewTileViewModel;",
         "(Lcom/bosch/ebike/diagnostic/bdp/ui/bct/control/bct/BctOverviewTileViewModel;)V",
         "getViewModel",
         "()Lcom/bosch/ebike/diagnostic/bdp/ui/bct/control/bct/BctOverviewTileViewModel;",
         "updateTileState",
         "",
         "status",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/status/BctOperationStatus;",
         "Companion",
         "eds-bdp-ui-bct"
   }
)
public final class WinterStorageTileController {
   @NotNull
   public static final WinterStorageTileController.Companion Companion = new WinterStorageTileController.Companion(null);
   @NotNull
   private final BctOverviewTileViewModel viewModel;
   private static final EnumSet<BctOperationStatus> INTERRUPTED_ERROR_STATES = EnumSet.of(
      BctOperationStatus.DISCHARGE_INTERRUPTED, BctOperationStatus.DISCHARGE_ERROR
   );

   @Inject
   public WinterStorageTileController(@NotNull BctOverviewTileViewModel viewModel) {
      super();
      Intrinsics.checkNotNullParameter(viewModel, "viewModel");
      this.viewModel = viewModel;
      this.viewModel.getComponentStateVisibilityProperty().set(true);
      ListenerHandle.createReadableFor(this.viewModel.getOperationState(), operationState -> WinterStorageTileController._init_$lambda$0(this, operationState)).readAndSubscribe();
   }

   @NotNull
   public final BctOverviewTileViewModel getViewModel() {
      return this.viewModel;
   }

   private final void updateTileState(BctOperationStatus status) {
      BctOperationStatus currentStatus = status;
      if (currentStatus == BctOperationStatus.DISCHARGE_FINISHED) {
         this.viewModel.setActionTileStateFinished();
      } else if (INTERRUPTED_ERROR_STATES.contains(currentStatus)) {
         this.viewModel.setActionTileStateError();
      } else {
         this.viewModel.setActionTileStateIdle();
      }
   }

   private static final void _init_$lambda$0(WinterStorageTileController this$0, Pair operationState) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      BctOperationStatus status = (BctOperationStatus)operationState.component1();
      Intrinsics.checkNotNullExpressionValue(status, "status");
      this$0.updateTileState(status);
   }

   public static final EnumSet access$getINTERRUPTED_ERROR_STATES$cp() {
      return INTERRUPTED_ERROR_STATES;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R8\u0010\u0003\u001a&\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005 \u0006*\u0012\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005\u0018\u00010\u00040\u0004X\u0080\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/controller/WinterStorageTileController$Companion;",
            "",
            "()V",
            "INTERRUPTED_ERROR_STATES",
            "Ljava/util/EnumSet;",
            "Lcom/bosch/ebike/diagnostic/domain/bct/api/status/BctOperationStatus;",
            "kotlin.jvm.PlatformType",
            "getINTERRUPTED_ERROR_STATES$eds_bdp_ui_bct",
            "()Ljava/util/EnumSet;",
            "eds-bdp-ui-bct"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      public final EnumSet<BctOperationStatus> getINTERRUPTED_ERROR_STATES$eds_bdp_ui_bct() {
         return WinterStorageTileController.access$getINTERRUPTED_ERROR_STATES$cp();
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
}
