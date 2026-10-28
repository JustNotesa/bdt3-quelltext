package com.bosch.ebike.diagnostic.bdp.ui.view.idconflict;

import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority;
import com.google.inject.Inject;

public class ResolveIdConflictPopup extends BdViewPopup<ResolveIdConflictPopupView, ResolveIdConflictPopupViewModel, Void> {
   private static final PopupPriority popupPriority = PopupPriority.RESOLVE_ID_CONFLICT;

   @Inject
   public ResolveIdConflictPopup() {
      super(null, popupPriority.getContext(), popupPriority.getPriority());
   }

   @Override
   protected void bindActions() {
      this.getViewModel().closeButtonProperty().setOnAction(e -> this.close(null));
   }

   public interface Provider {
      ResolveIdConflictPopup get();
   }
}
