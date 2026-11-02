package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.oemimport;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import de.saxsys.mvvmfx.utils.commands.Action;
import java.util.function.Consumer;

public class ConfigurationImportViewPopup extends BdViewPopup<ConfigurationImportView, ConfigurationImportViewModel, Void> {
   private static final PopupPriority popupPriority = PopupPriority.CONFIGURATION_IMPORT;

   @Inject
   ConfigurationImportViewPopup(BdFluentViewLoader viewLoader, @Assisted Consumer<Void> listener) {
      super(listener, popupPriority.getContext(), popupPriority.getPriority(), viewLoader);
   }

   @Override
   protected void bindActions() {
      this.getViewModel().setCompleteButtonAction(new Action() {
         @Override
         protected void action() {
            ConfigurationImportViewPopup.this.close(null);
         }
      });
      this.getViewModel().setCancelButtonAction(new Action() {
         @Override
         protected void action() {
            ConfigurationImportViewPopup.this.close(null);
         }
      });
   }

   public interface Provider {
      ConfigurationImportViewPopup get(Consumer<Void> listener);
   }
}
