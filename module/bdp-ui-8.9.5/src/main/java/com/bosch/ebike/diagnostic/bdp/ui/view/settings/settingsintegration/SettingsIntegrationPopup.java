package com.bosch.ebike.diagnostic.bdp.ui.view.settings.settingsintegration;

import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority;
import de.saxsys.mvvmfx.utils.commands.Action;

public class SettingsIntegrationPopup extends BdViewPopup<SettingsIntegrationView, SettingsIntegrationViewModel, Void> {
   private static final PopupPriority popupPriority = PopupPriority.SETTINGS;

   public SettingsIntegrationPopup() {
      super(unused -> {}, popupPriority.getContext(), popupPriority.getPriority());
   }

   @Override
   protected void bindActions() {
      this.getPopup().getFullScreenProperty().set(true);
      this.getViewModel().setCloseIconAction(new Action() {
         @Override
         protected void action() {
            SettingsIntegrationPopup.this.close(null);
         }
      });
   }

   public interface Provider {
      SettingsIntegrationPopup get();
   }
}
