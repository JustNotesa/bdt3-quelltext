package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.base;

import com.google.common.collect.Iterables;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.function.BiConsumer;
import javafx.beans.InvalidationListener;
import javafx.beans.value.ChangeListener;

public class ListenerTrampoline {
   boolean trampolineRunning = false;
   private final Map<ListenerTrampoline.TrampolineCallback, ListenerTrampoline.TrampolineCallback> queuedUpdates = new LinkedHashMap<>();

   private void runTrampoline(ListenerTrampoline.TrampolineCallback cb) {
      this.enqueueCallback(cb);
      if (!this.trampolineRunning) {
         this.trampolineRunning = true;

         try {
            while (!this.queuedUpdates.isEmpty()) {
               ListenerTrampoline.TrampolineCallback nextCb = Iterables.getFirst(this.queuedUpdates.keySet(), null);
               this.queuedUpdates.remove(nextCb);
               this.invokeCallback(nextCb);
            }
         } finally {
            this.trampolineRunning = false;
         }
      }
   }

   private void enqueueCallback(ListenerTrampoline.TrampolineCallback cb) {
      if (!this.queuedUpdates.containsKey(cb)) {
         this.queuedUpdates.put(cb, cb);
      } else if (cb instanceof ListenerTrampoline.TrampolineCallback.ChangedCallback<?> newCb) {
         ListenerTrampoline.TrampolineCallback.ChangedCallback<Object> oldCb = (ListenerTrampoline.TrampolineCallback.ChangedCallback<Object>)this.queuedUpdates
            .get(cb);
         oldCb.setNewValue(newCb.newValue());
      }
   }

   private void invokeCallback(ListenerTrampoline.TrampolineCallback cb) {
      java.util.Objects.requireNonNull(cb);
      if (cb instanceof ListenerTrampoline.TrampolineCallback.ChangedCallback<?> changedCallback) {
            runChangedCallback(changedCallback);
      } else if (cb instanceof ListenerTrampoline.TrampolineCallback.InvalidationCallback invalidationCallback) {
            invalidationCallback.action().run();
      } else {
            throw new IncompatibleClassChangeError();
      }
   }

   private static <T> void runChangedCallback(ListenerTrampoline.TrampolineCallback.ChangedCallback<T> changedCallback) {
      changedCallback.action().accept(changedCallback.oldValue(), changedCallback.newValue());
   }

   public InvalidationListener createInvalidationListener(Runnable action) {
      ListenerTrampoline.TrampolineCallback.InvalidationCallback callback = new ListenerTrampoline.TrampolineCallback.InvalidationCallback(action);
      return obs -> this.runTrampoline(callback);
   }

   public <T> ChangeListener<T> createChangeListener(BiConsumer<T, T> action) {
      return (obs, ov, nv) -> this.runTrampoline(new ListenerTrampoline.TrampolineCallback.ChangedCallback<>(action, ov, nv));
   }

   private sealed interface TrampolineCallback
      permits ListenerTrampoline.TrampolineCallback.ChangedCallback,
      ListenerTrampoline.TrampolineCallback.InvalidationCallback {
      final class ChangedCallback<T> implements ListenerTrampoline.TrampolineCallback {
         private final BiConsumer<T, T> action;
         private final T oldValue;
         private T newValue;

         public ChangedCallback(BiConsumer<T, T> action, T oldValue, T newValue) {
            this.action = action;
            this.oldValue = oldValue;
            this.newValue = newValue;
         }

         public BiConsumer<T, T> action() {
            return this.action;
         }

         public T oldValue() {
            return this.oldValue;
         }

         public T newValue() {
            return this.newValue;
         }

         public void setNewValue(T newValue) {
            this.newValue = newValue;
         }

         @Override
         public boolean equals(Object obj) {
            if (obj == this) {
               return true;
            } else if (obj != null && obj.getClass() == this.getClass()) {
               ListenerTrampoline.TrampolineCallback.ChangedCallback<?> that = (ListenerTrampoline.TrampolineCallback.ChangedCallback<?>)obj;
               return Objects.equals(this.action, that.action);
            } else {
               return false;
            }
         }

         @Override
         public int hashCode() {
            return Objects.hash(this.action);
         }
      }

      record InvalidationCallback(Runnable action) implements ListenerTrampoline.TrampolineCallback {
      }
   }
}
