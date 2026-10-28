package com.bosch.ebike.diagnostic.bdp.ui.view.confirmation;

import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.BdPopupControl;
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider;
import com.bosch.ebike.diagnostic.common.common.Tracker;
import com.google.inject.Inject;
import javafx.application.Platform;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ConfirmationController {
   private static final Logger LOGGER = LoggerFactory.getLogger(ConfirmationViewModel.class);
   @Inject
   protected BdPopupProvider popupProvider;
   protected final BooleanProperty dontAskAgain = new SimpleBooleanProperty(false);
   protected Boolean dontAskAgainValue = null;

   public boolean overwriteExisting(String localizedType, String localizedName) {
      if (this.dontAskAgain.get()) {
         return this.dontAskAgainValue;
      }

      Tracker<Boolean> resultTracker = new Tracker<>();
      Platform.runLater(() -> {
         BdPopupControl<Boolean> popup = this.popupProvider.getConfirmation(this.dontAskAgain, resultTracker::setValue, localizedType, localizedName);
         popup.show();
      });

      while (resultTracker.getValue() == null) {
         try {
            Thread.sleep(50L);
         } catch (InterruptedException e) {
            LOGGER.error(e.getMessage(), e);
            Thread.currentThread().interrupt();
         }
      }

      if (this.dontAskAgain.get()) {
         this.dontAskAgainValue = resultTracker.getValue();
      }

      return resultTracker.getValue();
   }
}
