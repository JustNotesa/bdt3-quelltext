package com.bosch.ebike.diagnostic.bdp.ui.common.util;

import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.google.inject.Inject;

public class UiThreadDispatcherArgumentless extends UiThreadDispatcher<Void> {
   @Inject
   public UiThreadDispatcherArgumentless(UIExecutor executor) {
      super(executor);
   }

   public UiThreadDispatcherArgumentless(UIExecutor executor, Runnable uiCallback) {
      super(executor, nul -> uiCallback.run());
   }

   public boolean callOnThread() {
      return this.callOnThread(null);
   }

   public void setCallback(Runnable uiCallback) {
      this.setCallback(nul -> uiCallback.run());
   }
}
