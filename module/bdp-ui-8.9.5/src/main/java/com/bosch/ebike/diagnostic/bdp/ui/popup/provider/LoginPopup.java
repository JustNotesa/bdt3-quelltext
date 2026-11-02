package com.bosch.ebike.diagnostic.bdp.ui.popup.provider;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.BdButtons;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority;
import com.bosch.ebike.diagnostic.bdp.ui.data.login.LoginRole;
import com.bosch.ebike.diagnostic.bdp.ui.view.login.LoginView;
import com.bosch.ebike.diagnostic.bdp.ui.view.login.LoginViewModel;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import java.util.function.Consumer;
import javax.annotation.Nullable;

public class LoginPopup extends BdViewPopup<LoginView, LoginViewModel, BdButtons> {
   private static final PopupPriority popupPriority = PopupPriority.LOGIN_ALL_ROLES;
   public static final double FIXED_WIDTH = 600.0;

   @Inject
   public LoginPopup(
      @Assisted Consumer<BdButtons> consumer, @Assisted LoginRole role, @Assisted @Nullable Runnable loginFailedCallback, BdFluentViewLoader loader
   ) {
      super(consumer, popupPriority.getContext(), popupPriority.getPriority(), loader);
      this.getPopup().setPrefWidth(600.0);
      this.getViewModel().setCancelCallback(() -> this.getPopup().popupDone(BdButtons.CANCEL));
      this.getViewModel().setLoginSuccessfulCallback(() -> this.getPopup().popupDone(BdButtons.LOGIN));
      if (null != loginFailedCallback) {
         this.getViewModel().setLoginFailedCallback(loginFailedCallback);
      }

      switch (role) {
         case IBD:
            this.getViewModel().customizeForIBD();
            break;
         case OEM:
            this.getViewModel().customizeForOEM();
            break;
         case SP:
            this.getViewModel().customizeForSP();
      }
   }

   public interface Provider {
      LoginPopup get(Consumer<BdButtons> consumer, LoginRole role, @Nullable Runnable loginFailedCallback);
   }
}
