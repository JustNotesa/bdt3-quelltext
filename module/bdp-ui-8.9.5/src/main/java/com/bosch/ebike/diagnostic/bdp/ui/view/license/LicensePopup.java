package com.bosch.ebike.diagnostic.bdp.ui.view.license;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority;
import com.google.inject.Inject;

public class LicensePopup extends BdViewPopup<LicensePopUpView, LicensePopUpViewModel, Void> {
   static final double FIXED_WIDTH = 600.0;
   private static final PopupPriority popup = PopupPriority.IBD_ASSIGN_LICENSE;

   @Inject
   public LicensePopup(BdFluentViewLoader loader) {
      super(discard -> {}, popup.getContext(), popup.getPriority(), loader);
      this.getPopup().setPrefWidth(600.0);
      this.getViewModel().setClosePopupCallback(() -> this.close(null));
   }

   @Override
   protected void bindActions() {
   }

   public interface Provider {
      LicensePopup get();
   }
}
