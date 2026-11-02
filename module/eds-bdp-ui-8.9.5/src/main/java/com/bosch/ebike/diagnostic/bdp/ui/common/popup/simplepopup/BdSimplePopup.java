package com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdJavaViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority;
import com.google.inject.assistedinject.Assisted;
import javax.inject.Inject;

public final class BdSimplePopup extends BdJavaViewPopup<BdSimplePopupView, BdSimplePopupViewModel, Void> {
   @Inject
   public BdSimplePopup(@Assisted PopupPriority popupPriority, BdFluentViewLoader viewLoader) {
      super(null, popupPriority.getContext(), popupPriority.getPriority(), viewLoader);
   }

   public interface Provider {
      BdSimplePopup get(PopupPriority popupPriority);
   }
}
