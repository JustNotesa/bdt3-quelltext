package com.bosch.ebike.diagnostic.base.ui.listener;

import java.lang.ref.WeakReference;
import java.util.function.Consumer;
import javafx.beans.value.ObservableValue;

public class WeakReadableListenerConsumer<T> extends WeakReadableListenerBase<T> {
   private final WeakReference<Consumer<T>> reference;

   public WeakReadableListenerConsumer(Consumer<T> callback) {
      this.reference = new WeakReference<>(callback);
   }

   @Override
   public boolean wasGarbageCollected() {
      return this.reference.get() == null;
   }

   @Override
   public void changed(ObservableValue<? extends T> observable, T oldValue, T newValue) {
      Consumer<T> callback = this.reference.get();
      if (callback != null) {
         callback.accept(newValue);
      } else {
         observable.removeListener(this);
      }
   }
}
