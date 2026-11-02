package com.bosch.ebike.diagnostic.bdp.ui.view.proxysettings;

import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import de.saxsys.mvvmfx.utils.commands.Action;
import java.util.function.Consumer;

public class ProxySettingsPopup extends BdViewPopup<ProxySettingsView, ProxySettingsViewModel, Boolean> {
   private static final PopupPriority popupPriority = PopupPriority.PROXY_SETTINGS;

   @Inject
   public ProxySettingsPopup(@Assisted Consumer<Boolean> listener) {
      super(listener, popupPriority.getContext(), popupPriority.getPriority());
   }

   @Override
   protected void bindActions() {
      this.getViewModel().setSaveCommand(new Action() {
         @Override
         protected void action() {
            ProxySettingsPopup.this.getViewModel().writeProxySettings();
            ProxySettingsPopup.this.getPopup().popupDone(true);
         }
      });
      this.getViewModel().setCancelCommand(new Action() {
         @Override
         protected void action() {
            ProxySettingsPopup.this.getPopup().popupDone(false);
         }
      });
   }

   public interface Provider {
      ProxySettingsPopup get(Consumer<Boolean> listener);
   }
}
