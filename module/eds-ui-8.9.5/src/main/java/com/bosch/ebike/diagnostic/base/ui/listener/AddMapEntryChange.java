package com.bosch.ebike.diagnostic.base.ui.listener;

import java.util.Map.Entry;
import javafx.collections.ObservableMap;
import javafx.collections.MapChangeListener.Change;

public class AddMapEntryChange<T, U> extends Change<T, U> {
   protected final Entry<T, U> entry;

   public AddMapEntryChange(ObservableMap<T, U> observable, Entry<T, U> entry) {
      super(observable);
      this.entry = entry;
   }

   @Override
   public boolean wasAdded() {
      return this.entry != null;
   }

   @Override
   public boolean wasRemoved() {
      return false;
   }

   @Override
   public T getKey() {
      return this.entry != null ? this.entry.getKey() : null;
   }

   @Override
   public U getValueAdded() {
      return this.entry != null ? this.entry.getValue() : null;
   }

   @Override
   public U getValueRemoved() {
      return null;
   }
}
