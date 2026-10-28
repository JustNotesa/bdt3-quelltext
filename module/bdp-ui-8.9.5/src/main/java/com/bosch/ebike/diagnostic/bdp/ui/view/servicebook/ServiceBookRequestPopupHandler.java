package com.bosch.ebike.diagnostic.bdp.ui.view.servicebook;

import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.BdPopupControl;
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider;
import com.bosch.ebike.diagnostic.bdp.ui.contract.progress.ProgressSpinnerTexts;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.util.SubscribableProgress;
import com.google.inject.Inject;
import javafx.beans.binding.StringBinding;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ServiceBookRequestPopupHandler {
   private static final Logger LOGGER = LoggerFactory.getLogger(ServiceBookRequestPopupHandler.class);
   private final BdPopupProvider popupProvider;
   private ServiceBookRequestPopupHandler.ProgressPopupTextProperties progressPopupTextProperties;

   @Inject
   public ServiceBookRequestPopupHandler(BdPopupProvider popupProvider, BdPropertiesFactory propertiesFactory) {
      this.popupProvider = popupProvider;
      this.progressPopupTextProperties = propertiesFactory.createTextProperties(ServiceBookRequestPopupHandler.ProgressPopupTextProperties.class);
   }

   public void onRequestFailure(ErrorResult error) {
      LOGGER.error("Request failed: {}", error);
      this.popupProvider.getServiceBookErrorPopup().show();
   }

   public void onRequestSuccess(SubscribableProgress progress) {
      BdPopupControl<Void> progressPopup = this.popupProvider.getServiceBookRequestProgressSpinner(new ProgressSpinnerTexts() {
         @Override
         public StringBinding header() {
            return ServiceBookRequestPopupHandler.this.progressPopupTextProperties.title();
         }

         @Override
         public StringBinding progress() {
            return ServiceBookRequestPopupHandler.this.progressPopupTextProperties.progress();
         }
      }, progress);
      progressPopup.show();
      progress.subscribeAndReadProgress(p -> LOGGER.info("Request progress: {}", p));
      progress.subscribeAndReadAborted(error -> {
         if (error != null) {
            LOGGER.error("Request failed: {}", error);
            this.popupProvider.getServiceBookErrorPopup().show();
         }
      });
      progress.subscribeAndReadCompleted(isCompleted -> {
         if (Boolean.TRUE.equals(isCompleted)) {
            if (!progress.isAborted()) {
               LOGGER.info("Request was successful.");
            }

            progressPopup.close(null);
         }
      });
   }

   @Bundle(tag = "diagnostic", prefix = "ServiceBookProgress")
   public interface ProgressPopupTextProperties extends TextProperties {
      StringBinding title();

      StringBinding progress();
   }
}
