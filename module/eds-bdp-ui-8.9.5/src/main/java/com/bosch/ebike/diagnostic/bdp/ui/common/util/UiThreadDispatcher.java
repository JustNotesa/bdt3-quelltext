package com.bosch.ebike.diagnostic.bdp.ui.common.util;

import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.common.common.concurrent.support.ThreadDispatcher;
import com.google.inject.Inject;
import java.util.function.Consumer;

public class UiThreadDispatcher<T> extends ThreadDispatcher<T> {
   @Inject
   public UiThreadDispatcher(UIExecutor executor) {
      super(executor);
   }

   public UiThreadDispatcher(UIExecutor executor, Consumer<T> uiCallback) {
      super(executor, uiCallback);
   }
}
