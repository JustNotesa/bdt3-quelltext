package com.bosch.ebike.diagnostic.bdp.ui.view.profile;

import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority;
import de.saxsys.mvvmfx.utils.commands.Action;
import de.saxsys.mvvmfx.utils.commands.DelegateCommand;
import javafx.geometry.Pos;

public class ProfileViewPopup extends BdViewPopup<ProfileView, ProfileViewModel, Void> {
   private static final PopupPriority popupPriority = PopupPriority.PROFILE;

   public ProfileViewPopup() {
      super(unused -> {}, popupPriority.getContext(), popupPriority.getPriority());
   }

   @Override
   protected void bindActions() {
      this.getViewModel().setCloseAction(this.createCloseAction());
      this.getPopup().alignmentProperty().set(Pos.TOP_RIGHT);
      this.getPopup().prefHeightProperty().unbind();
      this.getPopup().prefHeightProperty().set(1.0);
   }

   private DelegateCommand createCloseAction() {
      return new DelegateCommand(() -> new Action() {
         @Override
         protected void action() {
            ProfileViewPopup.this.close(null);
         }
      });
   }

   public interface Provider {
      ProfileViewPopup get();
   }
}
