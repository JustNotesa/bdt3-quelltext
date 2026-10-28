package com.bosch.ebike.diagnostic.bdp.ui.bct.view.bctactiontimeoutpopup;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority;
import com.google.inject.Inject;

public class BctActionTimeoutPopup extends BdViewPopup<BctActionTimeoutPopupView, BctActionTimeoutPopupViewModel, Void> {
   private static final PopupPriority popupPriority = PopupPriority.BCT_ACTION_TIMEOUT;

   @Inject
   public BctActionTimeoutPopup(BdFluentViewLoader viewLoader) {
      super(null, popupPriority.getContext(), popupPriority.getPriority(), viewLoader);
      BctActionTimeoutPopupViewModel vm = this.getViewModel();
      vm.setClosePopup(() -> this.close(null));
   }

   public interface Provider {
      BctActionTimeoutPopup get();
   }
}
