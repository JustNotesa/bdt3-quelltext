package com.bosch.ebike.diagnostic.base.ui.listener;

import javafx.collections.MapChangeListener;
import javafx.collections.MapChangeListener.Change;

public interface OnEntriesChangedBase<T, U> extends MapChangeListener<T, U> {
   void onChanged(Change<? extends T, ? extends U> change, boolean forceRunOnEntriesChanged);

   void runOnEntriesChanged();

   @FunctionalInterface
   interface EntryChange<T, U> {
      void accept(T key, U oldValue, U newValue);
   }
}
