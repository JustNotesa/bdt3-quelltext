package com.bosch.ebike.diagnostic.bdp.ui.view.ticketing;

import com.bosch.ebike.diagnostic.bdp.ui.bct.view.BctRunnable;
import com.google.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\n",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/ticketing/BctRunnableImpl;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/BctRunnable;",
         "createNewServiceCaseAction",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/ticketing/CreateNewServiceCaseAction;",
         "updateServiceCaseAction",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/ticketing/EditServiceCaseServicePartnerAction;",
         "(Lcom/bosch/ebike/diagnostic/bdp/ui/view/ticketing/CreateNewServiceCaseAction;Lcom/bosch/ebike/diagnostic/bdp/ui/view/ticketing/EditServiceCaseServicePartnerAction;)V",
         "createServiceCase",
         "",
         "updateServiceCase",
         "bdp-ui"
   }
)
public final class BctRunnableImpl implements BctRunnable {
   @NotNull
   private final CreateNewServiceCaseAction createNewServiceCaseAction;
   @NotNull
   private final EditServiceCaseServicePartnerAction updateServiceCaseAction;

   @Inject
   public BctRunnableImpl(@NotNull CreateNewServiceCaseAction createNewServiceCaseAction, @NotNull EditServiceCaseServicePartnerAction updateServiceCaseAction) {
      super();
      Intrinsics.checkNotNullParameter(createNewServiceCaseAction, "createNewServiceCaseAction");
      Intrinsics.checkNotNullParameter(updateServiceCaseAction, "updateServiceCaseAction");
      this.createNewServiceCaseAction = createNewServiceCaseAction;
      this.updateServiceCaseAction = updateServiceCaseAction;
   }

   @Override
   public void createServiceCase() {
      this.createNewServiceCaseAction.action();
   }

   @Override
   public void updateServiceCase() {
      this.updateServiceCaseAction.action();
   }
}
