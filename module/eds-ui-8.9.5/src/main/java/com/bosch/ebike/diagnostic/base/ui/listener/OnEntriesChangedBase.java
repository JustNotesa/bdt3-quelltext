package com.bosch.ebike.diagnostic.base.ui.listener;

import javafx.collections.MapChangeListener;
import javafx.collections.MapChangeListener.Change;

public interface OnEntriesChangedBase<T, U> extends MapChangeListener<T, U> {
   void onChanged(Change<? extends T, ? extends U> var1, boolean var2);

   void runOnEntriesChanged();

   @FunctionalInterface
   interface EntryChange<T, U> {
      void accept(T var1, U var2, U var3);
   }
}
