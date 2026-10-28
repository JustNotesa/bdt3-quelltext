package com.bosch.ebike.diagnostic.bdp.ui.bct.view.bctactionpopup;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority;
import com.google.inject.Inject;

public class BctActionPopup extends BdViewPopup<BctActionPopupView, BctActionPopupViewModel, Void> {
   private static final PopupPriority popupPriority = PopupPriority.BCT_ACTION;

   @Inject
   public BctActionPopup(BdFluentViewLoader viewLoader) {
      super(null, popupPriority.getContext(), popupPriority.getPriority(), viewLoader);
   }

   @Override
   protected void bindActions() {
      this.getViewModel().onCompleteExitProperty().set(() -> this.close(null));
      this.getViewModel().onCancelExitProperty().set(() -> this.getViewModel().showBctStopActionPopup());
   }

   public interface Provider {
      BctActionPopup get();
   }
}
