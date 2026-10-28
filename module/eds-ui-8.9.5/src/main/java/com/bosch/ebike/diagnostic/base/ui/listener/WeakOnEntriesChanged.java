package com.bosch.ebike.diagnostic.base.ui.listener;

import java.lang.ref.WeakReference;
import java.util.function.BiConsumer;
import javafx.beans.WeakListener;
import javafx.collections.MapChangeListener.Change;

public class WeakOnEntriesChanged<T, U> implements OnEntriesChangedBase<T, U>, WeakListener {
   private final WeakReference<BiConsumer<T, U>> weakOnEntryAdded;
   private final WeakReference<OnEntriesChangedBase.EntryChange<T, U>> weakOnEntryReplaced;
   private final WeakReference<BiConsumer<T, U>> weakOnEntryRemoved;
   private final WeakReference<Runnable> weakOnEntriesAdded;
   private final WeakReference<Runnable> weakOnEntriesReplaced;
   private final WeakReference<Runnable> weakOnEntriesRemoved;
   private final WeakReference<Runnable> weakOnEntriesChanged;

   public WeakOnEntriesChanged(BiConsumer<T, U> onEntryAdded, OnEntriesChangedBase.EntryChange<T, U> onEntryReplaced, BiConsumer<T, U> onEntryRemoved) {
      this.weakOnEntryAdded = onEntryAdded != null ? new WeakReference<>(onEntryAdded) : null;
      this.weakOnEntryReplaced = onEntryReplaced != null ? new WeakReference<>(onEntryReplaced) : null;
      this.weakOnEntryRemoved = onEntryRemoved != null ? new WeakReference<>(onEntryRemoved) : null;
      this.weakOnEntriesAdded = null;
      this.weakOnEntriesReplaced = null;
      this.weakOnEntriesRemoved = null;
      this.weakOnEntriesChanged = null;
   }

   public WeakOnEntriesChanged(Runnable onEntriesAdded, Runnable onEntriesReplaced, Runnable onEntriesRemoved) {
      this.weakOnEntryAdded = null;
      this.weakOnEntryReplaced = null;
      this.weakOnEntryRemoved = null;
      this.weakOnEntriesAdded = onEntriesAdded != null ? new WeakReference<>(onEntriesAdded) : null;
      this.weakOnEntriesReplaced = onEntriesReplaced != null ? new WeakReference<>(onEntriesReplaced) : null;
      this.weakOnEntriesRemoved = onEntriesRemoved != null ? new WeakReference<>(onEntriesRemoved) : null;
      this.weakOnEntriesChanged = null;
   }

   public WeakOnEntriesChanged(Runnable onEntriesChanged) {
      this.weakOnEntryAdded = null;
      this.weakOnEntryReplaced = null;
      this.weakOnEntryRemoved = null;
      this.weakOnEntriesAdded = null;
      this.weakOnEntriesReplaced = null;
      this.weakOnEntriesRemoved = null;
      this.weakOnEntriesChanged = new WeakReference<>(onEntriesChanged);
   }

   @Override
   public boolean wasGarbageCollected() {
      return (this.weakOnEntryAdded == null || this.weakOnEntryAdded.get() == null)
         && (this.weakOnEntryReplaced == null || this.weakOnEntryReplaced.get() == null)
         && (this.weakOnEntryRemoved == null || this.weakOnEntryRemoved.get() == null)
         && (this.weakOnEntriesAdded == null || this.weakOnEntriesAdded.get() == null)
         && (this.weakOnEntriesReplaced == null || this.weakOnEntriesReplaced.get() == null)
         && (this.weakOnEntriesRemoved == null || this.weakOnEntriesRemoved.get() == null)
         && (this.weakOnEntriesChanged == null || this.weakOnEntriesChanged.get() == null);
   }

   @Override
   public void runOnEntriesChanged() {
      if (this.weakOnEntriesChanged != null) {
         Runnable onEntriesChanged = this.weakOnEntriesChanged.get();
         if (onEntriesChanged != null) {
            onEntriesChanged.run();
         }
      }
   }

   @Override
   public void onChanged(Change<? extends T, ? extends U> change) {
      this.onChanged(change, false);
   }

   void safeAccept(WeakReference<BiConsumer<T, U>> weakBiConsumer, T key, U value) {
      if (weakBiConsumer != null) {
         BiConsumer<T, U> biConsumer = weakBiConsumer.get();
         if (biConsumer != null) {
            biConsumer.accept(key, value);
         }
      }
   }

   void safeAccept(WeakReference<OnEntriesChangedBase.EntryChange<T, U>> weakEntryChange, T key, U oldValue, U newValue) {
      if (weakEntryChange != null) {
         OnEntriesChangedBase.EntryChange<T, U> entryChange = weakEntryChange.get();
         if (entryChange != null) {
            entryChange.accept(key, oldValue, newValue);
         }
      }
   }

   void safeRun(WeakReference<Runnable> weakRunnable) {
      if (weakRunnable != null) {
         Runnable runnable = weakRunnable.get();
         if (runnable != null) {
            runnable.run();
         }
      }
   }

   @Override
   public void onChanged(Change<? extends T, ? extends U> change, boolean forceRunOnEntriesChanged) {
      if (!this.wasGarbageCollected()) {
         if (!change.wasAdded() && change.wasRemoved()) {
            this.safeAccept(this.weakOnEntryRemoved, (T)change.getKey(), (U)change.getValueRemoved());
            this.safeRun(this.weakOnEntriesRemoved);
         } else if (!change.wasRemoved() && change.wasAdded()) {
            this.safeAccept(this.weakOnEntryAdded, (T)change.getKey(), (U)change.getValueAdded());
            this.safeRun(this.weakOnEntriesAdded);
         } else if (change.wasRemoved() && change.wasAdded()) {
            this.safeAccept(this.weakOnEntryReplaced, (T)change.getKey(), (U)change.getValueRemoved(), (U)change.getValueAdded());
            this.safeRun(this.weakOnEntriesReplaced);
         }

         if ((change.wasAdded() || change.wasRemoved() || forceRunOnEntriesChanged) && this.weakOnEntriesChanged != null) {
            this.safeRun(this.weakOnEntriesChanged);
         }
      } else {
         change.getMap().removeListener(this);
      }
   }
}
