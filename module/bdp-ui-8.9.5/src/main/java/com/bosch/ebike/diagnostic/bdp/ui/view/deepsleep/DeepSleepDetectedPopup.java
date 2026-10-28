package com.bosch.ebike.diagnostic.bdp.ui.view.deepsleep;

import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdJavaViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority;
import com.google.inject.Inject;

public class DeepSleepDetectedPopup extends BdJavaViewPopup<DeepSleepDetectedPopupView, DeepSleepDetectedPopupViewModel, Void> {
   private static final PopupPriority popupPriority = PopupPriority.DEEP_SLEEP;

   @Inject
   public DeepSleepDetectedPopup() {
      super(null, popupPriority.getContext(), popupPriority.getPriority());
   }

   public interface Provider {
      DeepSleepDetectedPopup get();
   }
}
