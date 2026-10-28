package com.bosch.ebike.diagnostic.base.ui.listener;

import java.util.Collections;
import java.util.List;
import javafx.collections.ObservableList;
import javafx.collections.ListChangeListener.Change;

public class AddListItemsChange<T> extends Change<T> {
   int cursor = -1;

   public AddListItemsChange(ObservableList<T> observable) {
      super(observable);
   }

   @Override
   public boolean next() {
      if (this.cursor < 0 && this.wasAdded()) {
         this.cursor++;
         return true;
      } else {
         return false;
      }
   }

   @Override
   public void reset() {
      this.cursor = -1;
   }

   @Override
   public int getFrom() {
      return 0;
   }

   @Override
   public int getTo() {
      return this.getList().size();
   }

   @Override
   public List<T> getRemoved() {
      return Collections.emptyList();
   }

   @Override
   protected int[] getPermutation() {
      return new int[0];
   }
}
