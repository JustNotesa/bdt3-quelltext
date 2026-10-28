package com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.functionreset.bikelockreset;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority;
import com.google.inject.Inject;

public class BikeLockResetPopup extends BdViewPopup<BikeLockResetPopupView, BikeLockResetPopupViewModel, Void> {
   private static final PopupPriority popupPriority = PopupPriority.RESET_BIKE_LOCK;

   @Inject
   BikeLockResetPopup(BdFluentViewLoader viewLoader) {
      super(null, popupPriority.getContext(), popupPriority.getPriority(), viewLoader);
   }

   @Override
   protected void bindActions() {
      this.getViewModel().onCloseHandlerProperty().set(() -> this.close(null));
   }

   public interface Provider {
      BikeLockResetPopup get();
   }
}
