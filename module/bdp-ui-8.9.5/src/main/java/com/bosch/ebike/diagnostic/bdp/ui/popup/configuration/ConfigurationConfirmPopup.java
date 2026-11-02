package com.bosch.ebike.diagnostic.bdp.ui.popup.configuration;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ConfigurationData;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdJavaViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ConfigurationMovingUserChoice;
import com.google.inject.assistedinject.Assisted;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;
import javax.inject.Inject;

public class ConfigurationConfirmPopup extends BdJavaViewPopup<ConfigurationConfirmPopupView, ConfigurationConfirmPopupViewModel, ConfigurationMovingUserChoice> {
   private static final PopupPriority popupPriority = PopupPriority.CONFIRM_CONFIGURATION;

   @Inject
   ConfigurationConfirmPopup(
      BdFluentViewLoader viewLoader,
      @Assisted Consumer<ConfigurationMovingUserChoice> consumer,
      @Assisted CompletableFuture<ConfigurationMovingUserChoice> future,
      @Assisted ConfigurationData data
   ) {
      super(consumer, popupPriority.getContext(), popupPriority.getPriority(), viewLoader);
      ConfigurationConfirmPopupViewModel vm = this.getViewModel();
      vm.setConfigurationName(data.getName());
      vm.closeActionProperty().set(() -> {
         future.complete(ConfigurationMovingUserChoice.SKIP_ALL);
         this.close(ConfigurationMovingUserChoice.SKIP_ALL);
      });
      vm.btnSkipProperty().setOnAction(event -> {
         ConfigurationMovingUserChoice result = vm.isForAllSelected() ? ConfigurationMovingUserChoice.SKIP_ALL : ConfigurationMovingUserChoice.SKIP;
         future.complete(result);
         this.close(result);
      });
      vm.btnReplaceProperty().setOnAction(event -> {
         ConfigurationMovingUserChoice result = vm.isForAllSelected() ? ConfigurationMovingUserChoice.REPLACE_ALL : ConfigurationMovingUserChoice.REPLACE;
         future.complete(result);
         this.close(result);
      });
      vm.btnRenameProperty().setOnAction(event -> {
         ConfigurationMovingUserChoice result = vm.isForAllSelected() ? ConfigurationMovingUserChoice.RENAME_ALL : ConfigurationMovingUserChoice.RENAME;
         future.complete(result);
         this.close(result);
      });
   }

   public interface Provider {
      ConfigurationConfirmPopup get(Consumer<ConfigurationMovingUserChoice> consumer, CompletableFuture<ConfigurationMovingUserChoice> future, ConfigurationData data);
   }
}
