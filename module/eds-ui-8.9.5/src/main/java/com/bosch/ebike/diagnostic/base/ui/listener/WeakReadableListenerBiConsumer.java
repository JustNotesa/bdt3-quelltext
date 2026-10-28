package com.bosch.ebike.diagnostic.base.ui.listener;

import java.lang.ref.WeakReference;
import java.util.function.BiConsumer;
import javafx.beans.value.ObservableValue;

public class WeakReadableListenerBiConsumer<T> extends WeakReadableListenerBase<T> {
   private final WeakReference<BiConsumer<T, T>> reference;

   public WeakReadableListenerBiConsumer(BiConsumer<T, T> callback) {
      this.reference = new WeakReference<>(callback);
   }

   @Override
   public boolean wasGarbageCollected() {
      return this.reference.get() == null;
   }

   @Override
   public void changed(ObservableValue<? extends T> observable, T oldValue, T newValue) {
      BiConsumer<T, T> callback = this.reference.get();
      if (callback != null) {
         callback.accept(oldValue, newValue);
      } else {
         observable.removeListener(this);
      }
   }
}
