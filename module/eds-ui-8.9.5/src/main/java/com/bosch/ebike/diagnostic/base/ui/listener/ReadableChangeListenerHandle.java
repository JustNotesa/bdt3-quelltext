package com.bosch.ebike.diagnostic.base.ui.listener;

import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.ObservableList;
import javafx.collections.ObservableMap;
import org.jetbrains.annotations.NotNull;

public class ReadableChangeListenerHandle<T> extends ChangeListenerHandle<T> {
   protected ReadableChangeListenerHandle(@NotNull ObservableValue<T> observable, @NotNull ChangeListener<T> onChanged) {
      super(observable, onChanged);
   }

   public ReadableChangeListenerHandle<T> subscribe() {
      if (!this.attached) {
         this.observable.addListener(this.onChanged);
         this.attached = true;
      }

      return this;
   }

   public ReadableChangeListenerHandle<T> unsubscribe() {
      if (this.attached) {
         this.observable.removeListener(this.onChanged);
         this.attached = false;
      }

      return this;
   }

   public ReadableChangeListenerHandle<T> read() {
      this.onChanged.changed(this.observable, null, this.observable.getValue());
      return this;
   }

   public ReadableChangeListenerHandle<T> readAndSubscribe() {
      return this.read().subscribe();
   }

   public ReadableChangeListenerHandle<T> readAndSubscribeUntil(@NotNull ObservableValue<Boolean> observable) {
      this.read().subscribeUntil(observable);
      return this;
   }

   public ReadableChangeListenerHandle<T> readAndSubscribeAsLongAs(@NotNull ObservableValue<Boolean> observable) {
      this.read().subscribeAsLongAs(observable);
      return this;
   }

   public <U> ReadableChangeListenerHandle<T> readAndSubscribeUntilChangeOf(@NotNull ObservableValue<U> observable) {
      this.read().subscribeUntilChangeOf(observable);
      return this;
   }

   public <U> ReadableChangeListenerHandle<T> readAndSubscribeUntilObjectRemoved(@NotNull ObservableList<U> observableList, U object) {
      this.read().subscribeUntilObjectRemoved(observableList, object);
      return this;
   }

   public <U> ReadableChangeListenerHandle<T> readAndSubscribeUntilObjectRemoved(@NotNull ObservableMap<U, ?> observableMap, U object) {
      this.read().subscribeUntilObjectRemoved(observableMap, object);
      return this;
   }
}
