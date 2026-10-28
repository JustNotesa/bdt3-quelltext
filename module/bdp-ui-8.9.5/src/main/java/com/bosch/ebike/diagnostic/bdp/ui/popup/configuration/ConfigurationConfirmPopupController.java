package com.bosch.ebike.diagnostic.bdp.ui.popup.configuration;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ConfigurationData;
import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.BdPopupControl;
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ConfigurationMovingUserChoice;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ProductionConfiguration;
import com.google.inject.Inject;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ConfigurationConfirmPopupController {
   private static final Logger LOGGER = LoggerFactory.getLogger(ConfigurationConfirmPopupController.class);
   @Inject
   private BdPopupProvider popupProvider;
   private ConfigurationMovingUserChoice selectedChoice;
   private boolean allItemsMoved = true;

   public ConfigurationMovingUserChoice showPopup(ProductionConfiguration configuration) {
      if (this.selectedChoice != null && this.selectedChoice.isForAllSelected()) {
         return this.selectedChoice;
      }

      CompletableFuture<ConfigurationMovingUserChoice> completableFuture = new CompletableFuture<>();
      BdPopupControl<ConfigurationMovingUserChoice> popup = this.popupProvider
         .getConfigurationConfirmPopup(discard -> {}, completableFuture, new ConfigurationData(configuration.getDetails()));
      popup.show();

      try {
         this.selectedChoice = completableFuture.get();
         if (this.selectedChoice.isSkip()) {
            this.allItemsMoved = false;
         }
      } catch (InterruptedException e) {
         LOGGER.error("Popup error copying configuration", e);
         Thread.currentThread().interrupt();
         this.selectedChoice = ConfigurationMovingUserChoice.SKIP_ALL;
      } catch (ExecutionException e) {
         LOGGER.error("Popup error copying configuration", e);
         this.selectedChoice = ConfigurationMovingUserChoice.SKIP_ALL;
      }

      return this.selectedChoice;
   }

   public boolean areAllItemsMoved() {
      return this.allItemsMoved;
   }
}
