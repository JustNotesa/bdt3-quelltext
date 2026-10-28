package com.bosch.ebike.diagnostic.bdp.ui.view.help;

import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority;
import de.saxsys.mvvmfx.utils.commands.Action;
import de.saxsys.mvvmfx.utils.commands.Command;
import de.saxsys.mvvmfx.utils.commands.DelegateCommand;
import javafx.geometry.Pos;

public class HelpViewPopup extends BdViewPopup<HelpView, HelpViewModel, Void> {
   private static final PopupPriority popupPriority = PopupPriority.HELP_VIEW;

   public HelpViewPopup() {
      super(unused -> {}, popupPriority.getContext(), popupPriority.getPriority());
   }

   @Override
   protected void bindActions() {
      this.getPopup().setOnDone(unused -> this.getViewModel().unload());
      this.getViewModel().setCloseAction(this.createCloseAction());
      this.getPopup().alignmentProperty().set(Pos.TOP_RIGHT);
      this.getPopup().prefHeightProperty().unbind();
      this.getPopup().prefHeightProperty().set(1.0);
   }

   private Command createCloseAction() {
      return new DelegateCommand(() -> new Action() {
         @Override
         protected void action() {
            HelpViewPopup.this.close(null);
         }
      });
   }

   public interface Provider {
      HelpViewPopup get();
   }
}
