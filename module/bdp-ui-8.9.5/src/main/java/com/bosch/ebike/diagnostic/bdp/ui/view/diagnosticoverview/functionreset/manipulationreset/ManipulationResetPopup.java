package com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.functionreset.manipulationreset;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority;
import com.google.inject.Inject;

public class ManipulationResetPopup extends BdViewPopup<ManipulationResetView, ManipulationResetViewModel, Void> {
   private static final PopupPriority popupPriority = PopupPriority.RESET_MANIPULATION;

   @Inject
   ManipulationResetPopup(BdFluentViewLoader viewLoader) {
      super(null, popupPriority.getContext(), popupPriority.getPriority(), viewLoader);
   }

   @Override
   protected void bindActions() {
      this.getViewModel().onCloseHandlerProperty().set(() -> this.close(null));
   }

   public interface Provider {
      ManipulationResetPopup get();
   }
}
