package com.bosch.ebike.diagnostic.base.ui.listener;

import java.lang.ref.WeakReference;
import java.util.function.Consumer;
import javafx.beans.WeakListener;
import javafx.collections.ListChangeListener.Change;

public class WeakOnItemsAddedOrRemoved<T> implements OnItemsAddedOrRemovedBase<T>, WeakListener {
   private final WeakReference<Consumer<T>> weakOnItemAdded;
   private final WeakReference<Consumer<T>> weakOnItemRemoved;
   private final WeakReference<Runnable> weakOnItemsAdded;
   private final WeakReference<Runnable> weakOnItemsRemoved;
   private final WeakReference<Runnable> weakOnItemsChanged;
   private final boolean considerPermutationAsChange;

   public WeakOnItemsAddedOrRemoved(Consumer<T> onItemAdded, Consumer<T> onItemRemoved) {
      this.weakOnItemAdded = onItemAdded != null ? new WeakReference<>(onItemAdded) : null;
      this.weakOnItemRemoved = onItemRemoved != null ? new WeakReference<>(onItemRemoved) : null;
      this.weakOnItemsAdded = null;
      this.weakOnItemsRemoved = null;
      this.weakOnItemsChanged = null;
      this.considerPermutationAsChange = false;
   }

   public WeakOnItemsAddedOrRemoved(Runnable onItemsAdded, Runnable onItemsRemoved) {
      this.weakOnItemAdded = null;
      this.weakOnItemRemoved = null;
      this.weakOnItemsAdded = onItemsAdded != null ? new WeakReference<>(onItemsAdded) : null;
      this.weakOnItemsRemoved = onItemsRemoved != null ? new WeakReference<>(onItemsRemoved) : null;
      this.weakOnItemsChanged = null;
      this.considerPermutationAsChange = false;
   }

   public WeakOnItemsAddedOrRemoved(Runnable onItemsChanged, boolean considerPermutationAsChange) {
      this.weakOnItemAdded = null;
      this.weakOnItemRemoved = null;
      this.weakOnItemsAdded = null;
      this.weakOnItemsRemoved = null;
      this.weakOnItemsChanged = new WeakReference<>(onItemsChanged);
      this.considerPermutationAsChange = considerPermutationAsChange;
   }

   @Override
   public boolean wasGarbageCollected() {
      return (this.weakOnItemAdded == null || this.weakOnItemAdded.get() == null)
         && (this.weakOnItemRemoved == null || this.weakOnItemRemoved.get() == null)
         && (this.weakOnItemsAdded == null || this.weakOnItemsAdded.get() == null)
         && (this.weakOnItemsRemoved == null || this.weakOnItemsRemoved.get() == null)
         && (this.weakOnItemsChanged == null || this.weakOnItemsChanged.get() == null);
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
   public void onChanged(Change<? extends T> change) {
      this.onChanged(change, false);
   }

   @Override
   public void onChanged(Change<? extends T> change, boolean forceRunOnItemsChanged) {
      if (!this.wasGarbageCollected()) {
         boolean itemsAdded = false;
         boolean itemsRemoved = false;
         boolean permutationChange = false;
         Consumer<T> onItemAdded = this.weakOnItemAdded != null ? this.weakOnItemAdded.get() : null;
         Consumer<T> onItemRemoved = this.weakOnItemRemoved != null ? this.weakOnItemRemoved.get() : null;

         while (change.next()) {
            itemsAdded = itemsAdded || !change.getAddedSubList().isEmpty();
            itemsRemoved = itemsRemoved || !change.getRemoved().isEmpty();
            if (onItemRemoved != null) {
               change.getRemoved().forEach(onItemRemoved);
            }

            if (onItemAdded != null) {
               change.getAddedSubList().forEach(onItemAdded);
            }

            if (this.changeDueToPermutation(change)) {
               permutationChange = true;
            }
         }

         Runnable onItemsRemoved = this.weakOnItemsRemoved != null ? this.weakOnItemsRemoved.get() : null;
         if (itemsRemoved && onItemsRemoved != null) {
            onItemsRemoved.run();
         }

         Runnable onItemsAdded = this.weakOnItemsAdded != null ? this.weakOnItemsAdded.get() : null;
         if (itemsAdded && onItemsAdded != null) {
            onItemsAdded.run();
         }

         Runnable onItemsChanged = this.weakOnItemsChanged != null ? this.weakOnItemsChanged.get() : null;
         if (onItemsChanged != null && (itemsAdded || itemsRemoved || permutationChange || forceRunOnItemsChanged)) {
            onItemsChanged.run();
         }
      } else {
         change.getList().removeListener(this);
      }
   }
}
