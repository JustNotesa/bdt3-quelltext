package com.bosch.ebike.diagnostic.bdp.ui.view.servicebook.unsavedservices;

import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.ServiceBookEntry;
import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.BdPopupControl;
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider;
import com.google.inject.Inject;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import javafx.collections.ObservableList;
import org.jetbrains.annotations.NotNull;

public class UnsavedServicesPopupProvider {
   private boolean unsavedServicesPopupIsShowing = false;
   final BdPopupProvider popupProvider;

   @Inject
   public UnsavedServicesPopupProvider(BdPopupProvider popupProvider) {
      this.popupProvider = popupProvider;
   }

   public BdPopupProvider getPopupProvider() {
      return this.popupProvider;
   }

   public BdPopupControl<Boolean> showDiscardServicesPopup(@NotNull Runnable onDiscardConfirmed) {
      BdPopupControl<Boolean> discardServicesPopup = this.popupProvider.getDiscardServicesPopup(confirmed -> {
         if (Boolean.TRUE.equals(confirmed)) {
            onDiscardConfirmed.run();
         }
      });
      discardServicesPopup.show();
      return discardServicesPopup;
   }

   public BdPopupControl<Void> showUnsavedServicesPopup(
      @NotNull ObservableList<ServiceBookEntry> unsavedServices,
      boolean consentWasConfirmed,
      boolean hasIdConflict,
      @NotNull Function<ServiceBookEntry, Runnable> showPdfActionSupplier,
      @NotNull Consumer<List<ServiceBookEntry>> onDiscardAll,
      @NotNull Consumer<List<ServiceBookEntry>> onEnterConfirmed,
      Runnable onPopupCancelled,
      Runnable onPopupClosed
   ) {
      this.setUnsavedServicesPopupIsShowing(true);
      BdPopupControl<Void> unsavedServicesPopup = this.popupProvider
         .getUnsavedServicesPopup(
            discard -> this.setUnsavedServicesPopupIsShowing(false),
            unsavedServices,
            consentWasConfirmed,
            hasIdConflict,
            showPdfActionSupplier,
            onDiscardAll,
            onEnterConfirmed,
            onPopupCancelled,
            onPopupClosed
         );
      unsavedServicesPopup.show();
      return unsavedServicesPopup;
   }

   public boolean getUnsavedServicesPopupIsShowing() {
      return this.unsavedServicesPopupIsShowing;
   }

   private void setUnsavedServicesPopupIsShowing(boolean unsavedServicesPopupIsShowing) {
      this.unsavedServicesPopupIsShowing = unsavedServicesPopupIsShowing;
   }
}
