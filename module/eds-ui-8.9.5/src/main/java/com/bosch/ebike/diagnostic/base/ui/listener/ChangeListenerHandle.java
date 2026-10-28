package com.bosch.ebike.diagnostic.base.ui.listener;

import java.util.function.BiConsumer;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import org.jetbrains.annotations.NotNull;

public class ChangeListenerHandle<T> extends ListenerHandle {
   protected boolean attached = false;
   protected final ObservableValue<T> observable;
   protected final ChangeListener<T> onChanged;

   protected ChangeListenerHandle(@NotNull ObservableValue<T> observable, @NotNull ChangeListener<T> onChanged) {
      this.observable = observable;
      this.onChanged = onChanged;
   }

   protected ChangeListenerHandle(@NotNull ObservableValue<T> observable, @NotNull BiConsumer<T, T> onChanged) {
      this.observable = observable;
      this.onChanged = (obs, prev, curr) -> onChanged.accept(prev, curr);
   }

   public ObservableValue<T> getObservable() {
      return this.observable;
   }

   public ChangeListenerHandle<T> subscribe() {
      if (!this.attached) {
         this.observable.addListener(this.onChanged);
         this.attached = true;
      }

      return this;
   }

   public ChangeListenerHandle<T> unsubscribe() {
      if (this.attached) {
         this.observable.removeListener(this.onChanged);
         this.attached = false;
      }

      return this;
   }
}
