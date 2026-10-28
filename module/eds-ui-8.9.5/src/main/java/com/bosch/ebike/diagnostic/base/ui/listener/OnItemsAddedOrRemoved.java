package com.bosch.ebike.diagnostic.base.ui.listener;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import javafx.collections.ListChangeListener.Change;

public class OnItemsAddedOrRemoved<T> implements OnItemsAddedOrRemovedBase<T> {
   private final Consumer<T> onItemAdded;
   private final Consumer<T> onItemRemoved;
   private final Runnable onItemsAdded;
   private final Runnable onItemsRemoved;
   private final Runnable onItemsChanged;
   private final boolean considerPermutationAsChange;

   public OnItemsAddedOrRemoved(Consumer<T> onItemAdded, Consumer<T> onItemRemoved) {
      this.onItemAdded = onItemAdded;
      this.onItemRemoved = onItemRemoved;
      this.onItemsAdded = null;
      this.onItemsRemoved = null;
      this.onItemsChanged = null;
      this.considerPermutationAsChange = false;
   }

   public OnItemsAddedOrRemoved(Runnable onItemsAdded, Runnable onItemsRemoved) {
      this.onItemAdded = null;
      this.onItemRemoved = null;
      this.onItemsAdded = onItemsAdded;
      this.onItemsRemoved = onItemsRemoved;
      this.onItemsChanged = null;
      this.considerPermutationAsChange = false;
   }

   public OnItemsAddedOrRemoved(Runnable onItemsChanged, boolean considerPermutationAsChange) {
      this.onItemAdded = null;
      this.onItemRemoved = null;
      this.onItemsAdded = null;
      this.onItemsRemoved = null;
      this.onItemsChanged = onItemsChanged;
      this.considerPermutationAsChange = considerPermutationAsChange;
   }

   @Override
   public void onChanged(Change<? extends T> change) {
      this.onChanged(change, false);
   }

   public boolean changeDueToPermutation(Change<? extends T> change) {
      if (this.considerPermutationAsChange && change.wasPermutated()) {
         for (int pos = change.getFrom(); pos < change.getTo(); pos++) {
            if (pos != change.getPermutation(pos)) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   @Override
   public void onChanged(Change<? extends T> change, boolean forceRunOnItemsChanged) {
      boolean permutationChange = false;
      List<T> added = new ArrayList<>();
      List<T> removed = new ArrayList<>();

      while (change.next()) {
         added.addAll(change.getAddedSubList());
         removed.addAll(change.getRemoved());
         if (this.changeDueToPermutation(change)) {
            permutationChange = true;
         }
      }

      if (this.onItemRemoved != null) {
         removed.forEach(this.onItemRemoved);
      }

      boolean itemsRemoved = 0 < removed.size();
      if (itemsRemoved && this.onItemsRemoved != null) {
         this.onItemsRemoved.run();
      }

      if (this.onItemAdded != null) {
         added.forEach(this.onItemAdded);
      }

      boolean itemsAdded = 0 < added.size();
      if (itemsAdded && this.onItemsAdded != null) {
         this.onItemsAdded.run();
      }

      if (this.onItemsChanged != null && (itemsAdded || itemsRemoved || permutationChange || forceRunOnItemsChanged)) {
         this.onItemsChanged.run();
      }
   }
}
