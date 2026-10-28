package com.bosch.ebike.diagnostic.base.ui.listener;

import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;
import org.jetbrains.annotations.NotNull;

public class ListChangeListenerHandle<T> extends ListenerHandle {
   protected boolean attached = false;
   protected final ObservableList<T> observable;
   protected final ListChangeListener<T> onChanged;

   public ListChangeListenerHandle(@NotNull ObservableList<T> observable, @NotNull ListChangeListener<T> onChanged) {
      this.observable = observable;
      this.onChanged = onChanged;
   }

   public ObservableList<T> getObservable() {
      return this.observable;
   }

   public ListChangeListenerHandle<T> subscribe() {
      if (!this.attached) {
         this.observable.addListener(this.onChanged);
         this.attached = true;
      }

      return this;
   }

   public ListChangeListenerHandle<T> unsubscribe() {
      if (this.attached) {
         this.observable.removeListener(this.onChanged);
         this.attached = false;
      }

      return this;
   }
}
