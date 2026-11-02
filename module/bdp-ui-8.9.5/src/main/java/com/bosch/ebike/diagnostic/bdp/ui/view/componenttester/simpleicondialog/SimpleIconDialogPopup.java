package com.bosch.ebike.diagnostic.bdp.ui.view.componenttester.simpleicondialog;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;

public class SimpleIconDialogPopup extends BdViewPopup<SimpleIconDialogView, SimpleIconDialogViewModel, Void> {
   private static final PopupPriority popupPriority = PopupPriority.SIMPLE_ICON;

   @Inject
   SimpleIconDialogPopup(BdFluentViewLoader viewLoader, @Assisted BdIcon icon) {
      super(null, popupPriority.getContext(), popupPriority.getPriority(), viewLoader);
      this.setIcon(icon);
   }

   @Override
   protected void bindActions() {
   }

   private void setIcon(BdIcon icon) {
      this.getViewModel().iconProperty().set(icon);
   }

   public interface Provider {
      SimpleIconDialogPopup get(BdIcon icon);
   }
}
