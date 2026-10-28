package com.bosch.ebike.diagnostic.bdp.ui.common.control.problem.common;

import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.BdPopupControl;
import java.util.function.Consumer;

public interface DeleteProblemPopupProvider {
   BdPopupControl<Boolean> getDeleteIssuesOnBike(Consumer<Boolean> var1);

   BdPopupControl<Void> getDeleteAllIssuesErrorOccurredPopup(Runnable var1);

   BdPopupControl<Void> getDeleteIssuesOnBikeConfirmation();
}
