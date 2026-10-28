package com.bosch.ebike.diagnostic.base.ui.control.bdview;

import de.saxsys.mvvmfx.ViewModel;

public interface BdViewModel extends ViewModel {
   default void init() {
   }

   default void load() {
   }

   default void unload() {
   }

   default void afterShow() {
   }

   default boolean isViewSwitchAllowed(Runnable handler) {
      return true;
   }
}
