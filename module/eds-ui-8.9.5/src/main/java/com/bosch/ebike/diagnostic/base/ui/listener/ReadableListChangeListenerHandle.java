package com.bosch.ebike.diagnostic.base.ui.listener;

import javafx.beans.value.ObservableValue;
import javafx.collections.ObservableList;
import org.jetbrains.annotations.NotNull;

public class ReadableListChangeListenerHandle<T> extends ListenerHandle {
   protected boolean attached = false;
   protected final ObservableList<T> observable;
   protected final OnItemsAddedOrRemovedBase<T> onChanged;

   public ReadableListChangeListenerHandle(@NotNull ObservableList<T> observable, @NotNull OnItemsAddedOrRemovedBase<T> onChanged) {
      this.observable = observable;
      this.onChanged = onChanged;
   }

   public ObservableList<T> getObservable() {
      return this.observable;
   }

   public ReadableListChangeListenerHandle<T> subscribe() {
      if (!this.attached) {
         this.observable.addListener(this.onChanged);
         this.attached = true;
      }

      return this;
   }

   public ReadableListChangeListenerHandle<T> unsubscribe() {
      if (this.attached) {
         this.observable.removeListener(this.onChanged);
         this.attached = false;
      }

      return this;
   }

   public ReadableListChangeListenerHandle<T> read() {
      this.onChanged.onChanged(new AddListItemsChange<>(this.observable), true);
      return this;
   }

   public ReadableListChangeListenerHandle<T> readAndSubscribe() {
      return this.read().subscribe();
   }

   public ReadableListChangeListenerHandle<T> readAndSubscribeUntil(@NotNull ObservableValue<Boolean> observable) {
      this.read().subscribeUntil(observable);
      return this;
   }

   public ReadableListChangeListenerHandle<T> readAndSubscribeAsLongAs(@NotNull ObservableValue<Boolean> observable) {
      this.read().subscribeAsLongAs(observable);
      return this;
   }

   public <U> ReadableListChangeListenerHandle<T> readAndSubscribeUntilChangeOf(@NotNull ObservableValue<U> observable) {
      this.read().subscribeUntilChangeOf(observable);
      return this;
   }

   public <U> ReadableListChangeListenerHandle<T> readAndSubscribeUntilObjectRemoved(@NotNull ObservableList<U> observableList, U object) {
      this.read().subscribeUntilObjectRemoved(observableList, object);
      return this;
   }
}
