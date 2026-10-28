package com.bosch.ebike.diagnostic.bdp.ui.common.control.problem.common;

import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.BdPopupControl;
import com.google.inject.Inject;
import java.util.function.Consumer;

public class DeleteProblemPopupProviderImpl implements DeleteProblemPopupProvider {
   @Inject
   private DeleteIssuesOnBikeConfirmation.Provider deleteIssuesOnBikeConfirmationProvider;
   @Inject
   private DeleteIssuesOnBikePopup.Provider deleteIssuesOnBikePopupProvider;
   @Inject
   private DeleteAllIssuesErrorOccurredPopup.Provider deleteAllIssuesErrorOccurredPopupProvider;

   @Override
   public BdPopupControl<Boolean> getDeleteIssuesOnBike(Consumer<Boolean> consumer) {
      return this.deleteIssuesOnBikePopupProvider.get(consumer);
   }

   @Override
   public BdPopupControl<Void> getDeleteAllIssuesErrorOccurredPopup(Runnable deleteAllIssues) {
      return this.deleteAllIssuesErrorOccurredPopupProvider.get(deleteAllIssues);
   }

   @Override
   public BdPopupControl<Void> getDeleteIssuesOnBikeConfirmation() {
      return this.deleteIssuesOnBikeConfirmationProvider.get();
   }
}
