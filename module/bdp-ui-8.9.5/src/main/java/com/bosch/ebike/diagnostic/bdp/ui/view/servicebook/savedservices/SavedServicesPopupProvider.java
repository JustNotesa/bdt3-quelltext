package com.bosch.ebike.diagnostic.bdp.ui.view.servicebook.savedservices;

import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.BdPopupControl;
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider;
import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;

public class SavedServicesPopupProvider {
   final BdPopupProvider popupProvider;

   @Inject
   public SavedServicesPopupProvider(BdPopupProvider popupProvider) {
      this.popupProvider = popupProvider;
   }

   public BdPopupControl<Boolean> showDeleteServicePopup(@NotNull Runnable onDeletionConfirmed) {
      BdPopupControl<Boolean> deleteServicePopup = this.popupProvider.getDeleteServicePopup(isConfirmed -> {
         if (Boolean.TRUE.equals(isConfirmed)) {
            onDeletionConfirmed.run();
         }
      });
      deleteServicePopup.show();
      return deleteServicePopup;
   }

   public BdPopupControl<Boolean> showDeleteAllServicesPopup(@NotNull Runnable onDeletionConfirmed) {
      BdPopupControl<Boolean> deleteAllServicesPopup = this.popupProvider.getDeleteAllServicesPopup(isConfirmed -> {
         if (Boolean.TRUE.equals(isConfirmed)) {
            onDeletionConfirmed.run();
         }
      });
      deleteAllServicesPopup.show();
      return deleteAllServicesPopup;
   }
}
