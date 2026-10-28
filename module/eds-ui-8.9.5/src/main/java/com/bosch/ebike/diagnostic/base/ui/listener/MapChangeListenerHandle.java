package com.bosch.ebike.diagnostic.base.ui.listener;

import javafx.collections.MapChangeListener;
import javafx.collections.ObservableMap;
import org.jetbrains.annotations.NotNull;

public class MapChangeListenerHandle<T, U> extends ListenerHandle {
   protected boolean attached = false;
   protected final ObservableMap<T, U> observable;
   protected final MapChangeListener<T, U> onChanged;

   protected MapChangeListenerHandle(@NotNull ObservableMap<T, U> observable, @NotNull MapChangeListener<T, U> onChanged) {
      this.observable = observable;
      this.onChanged = onChanged;
   }

   public ObservableMap<T, U> getObservable() {
      return this.observable;
   }

   public MapChangeListenerHandle<T, U> subscribe() {
      if (!this.attached) {
         this.observable.addListener(this.onChanged);
         this.attached = true;
      }

      return this;
   }

   public MapChangeListenerHandle<T, U> unsubscribe() {
      if (this.attached) {
         this.observable.removeListener(this.onChanged);
         this.attached = false;
      }

      return this;
   }
}
