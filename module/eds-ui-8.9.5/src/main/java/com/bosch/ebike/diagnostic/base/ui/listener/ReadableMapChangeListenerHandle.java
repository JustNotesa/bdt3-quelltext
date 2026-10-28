package com.bosch.ebike.diagnostic.base.ui.listener;

import java.util.Map.Entry;
import javafx.beans.value.ObservableValue;
import javafx.collections.ObservableList;
import javafx.collections.ObservableMap;
import org.jetbrains.annotations.NotNull;

public class ReadableMapChangeListenerHandle<T, U> extends ListenerHandle {
   protected boolean attached = false;
   protected final ObservableMap<T, U> observable;
   protected final OnEntriesChangedBase<T, U> onChanged;

   public ReadableMapChangeListenerHandle(@NotNull ObservableMap<T, U> observable, @NotNull OnEntriesChangedBase<T, U> onChanged) {
      this.observable = observable;
      this.onChanged = onChanged;
   }

   public ObservableMap<T, U> getObservable() {
      return this.observable;
   }

   public ReadableMapChangeListenerHandle<T, U> subscribe() {
      if (!this.attached) {
         this.observable.addListener(this.onChanged);
         this.attached = true;
      }

      return this;
   }

   public ReadableMapChangeListenerHandle<T, U> unsubscribe() {
      if (this.attached) {
         this.observable.removeListener(this.onChanged);
         this.attached = false;
      }

      return this;
   }

   public ReadableMapChangeListenerHandle<T, U> read() {
      this.observable
         .entrySet()
         .forEach(entry -> this.onChanged.onChanged(new AddMapEntryChange<>(this.observable, (Entry<? extends T, ? extends U>)entry), true));
      if (0 == this.observable.entrySet().size()) {
         this.onChanged.runOnEntriesChanged();
      }

      return this;
   }

   public ReadableMapChangeListenerHandle<T, U> readAndSubscribe() {
      return this.read().subscribe();
   }

   public ReadableMapChangeListenerHandle<T, U> readAndSubscribeUntil(@NotNull ObservableValue<Boolean> observable) {
      this.read().subscribeUntil(observable);
      return this;
   }

   public ReadableMapChangeListenerHandle<T, U> readAndSubscribeAsLongAs(@NotNull ObservableValue<Boolean> observable) {
      this.read().subscribeAsLongAs(observable);
      return this;
   }

   public <V> ReadableMapChangeListenerHandle<T, U> readAndSubscribeUntilChangeOf(@NotNull ObservableValue<V> observable) {
      this.read().subscribeUntilChangeOf(observable);
      return this;
   }

   public <V> ReadableMapChangeListenerHandle<T, U> readAndSubscribeUntilObjectRemoved(@NotNull ObservableList<V> observableList, V object) {
      this.read().subscribeUntilObjectRemoved(observableList, object);
      return this;
   }
}
