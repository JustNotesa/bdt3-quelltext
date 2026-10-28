package com.bosch.ebike.diagnostic.base.ui.listener;

import java.util.function.BiConsumer;
import javafx.collections.MapChangeListener.Change;

public class OnEntriesChanged<T, U> implements OnEntriesChangedBase<T, U> {
   private final BiConsumer<T, U> onEntryAdded;
   private final OnEntriesChangedBase.EntryChange<T, U> onEntryReplaced;
   private final BiConsumer<T, U> onEntryRemoved;
   private final Runnable onEntriesAdded;
   private final Runnable onEntriesReplaced;
   private final Runnable onEntriesRemoved;
   private final Runnable onEntriesChanged;

   public OnEntriesChanged(BiConsumer<T, U> onEntryAdded, OnEntriesChangedBase.EntryChange<T, U> onEntryReplaced, BiConsumer<T, U> onEntryRemoved) {
      this.onEntryAdded = onEntryAdded;
      this.onEntryReplaced = onEntryReplaced;
      this.onEntryRemoved = onEntryRemoved;
      this.onEntriesAdded = null;
      this.onEntriesReplaced = null;
      this.onEntriesRemoved = null;
      this.onEntriesChanged = null;
   }

   public OnEntriesChanged(Runnable onEntriesAdded, Runnable onEntriesReplaced, Runnable onEntriesRemoved) {
      this.onEntryAdded = null;
      this.onEntryReplaced = null;
      this.onEntryRemoved = null;
      this.onEntriesAdded = onEntriesAdded;
      this.onEntriesReplaced = onEntriesReplaced;
      this.onEntriesRemoved = onEntriesRemoved;
      this.onEntriesChanged = null;
   }

   public OnEntriesChanged(Runnable onEntriesChanged) {
      this.onEntryAdded = null;
      this.onEntryReplaced = null;
      this.onEntryRemoved = null;
      this.onEntriesAdded = null;
      this.onEntriesReplaced = null;
      this.onEntriesRemoved = null;
      this.onEntriesChanged = onEntriesChanged;
   }

   @Override
   public void runOnEntriesChanged() {
      if (this.onEntriesChanged != null) {
         this.onEntriesChanged.run();
      }
   }

   @Override
   public void onChanged(Change<? extends T, ? extends U> change) {
      this.onChanged(change, false);
   }

   @Override
   public synchronized void onChanged(Change<? extends T, ? extends U> change, boolean forceRunOnEntriesChanged) {
      if (!change.wasAdded() && change.wasRemoved()) {
         if (this.onEntryRemoved != null) {
            this.onEntryRemoved.accept((T)change.getKey(), (U)change.getValueRemoved());
         }

         if (this.onEntriesRemoved != null) {
            this.onEntriesRemoved.run();
         }
      } else if (!change.wasRemoved() && change.wasAdded()) {
         if (this.onEntryAdded != null) {
            this.onEntryAdded.accept((T)change.getKey(), (U)change.getValueAdded());
         }

         if (this.onEntriesAdded != null) {
            this.onEntriesAdded.run();
         }
      } else if (change.wasRemoved() && change.wasAdded()) {
         if (this.onEntryReplaced != null) {
            this.onEntryReplaced.accept((T)change.getKey(), (U)change.getValueRemoved(), (U)change.getValueAdded());
         }

         if (this.onEntriesReplaced != null) {
            this.onEntriesReplaced.run();
         }
      }

      if ((change.wasAdded() || change.wasRemoved() || forceRunOnEntriesChanged) && this.onEntriesChanged != null) {
         this.onEntriesChanged.run();
      }
   }
}
