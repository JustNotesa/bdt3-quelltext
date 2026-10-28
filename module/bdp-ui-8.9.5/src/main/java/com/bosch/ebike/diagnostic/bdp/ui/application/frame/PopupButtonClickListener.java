package com.bosch.ebike.diagnostic.bdp.ui.application.frame;

import com.bosch.ebike.diagnostic.bdp.ui.common.control.BdButtons;
import java.util.function.Consumer;

public class PopupButtonClickListener implements Consumer<BdButtons> {
   BdApplicationViewModel viewModel = null;

   PopupButtonClickListener(BdApplicationViewModel viewModel) {
      this.viewModel = viewModel;
   }

   public void accept(BdButtons clickedButton) {
      if (clickedButton != null) {
         switch (clickedButton) {
            case OK:
               this.viewModel.relayClickOk();
               break;
            case CANCEL:
               this.viewModel.relayClickCancel();
               break;
            case LOGIN:
               this.viewModel.relayClickLogin();
               break;
            case LOGOUT:
               this.viewModel.relayClickLogout();
               break;
            case SHUTDOWN:
               this.viewModel.relayClickShutdown();
               break;
            default:
               throw new UnsupportedOperationException(clickedButton + " is not supported");
         }
      }
   }
}
