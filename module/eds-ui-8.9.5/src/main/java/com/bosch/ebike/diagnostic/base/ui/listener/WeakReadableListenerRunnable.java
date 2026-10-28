package com.bosch.ebike.diagnostic.base.ui.listener;

import java.lang.ref.WeakReference;
import javafx.beans.value.ObservableValue;
import javafx.collections.ListChangeListener;
import javafx.collections.ListChangeListener.Change;

public class WeakReadableListenerRunnable<T> extends WeakReadableListenerBase<T> implements ListChangeListener<T> {
   private final WeakReference<Runnable> reference;

   public WeakReadableListenerRunnable(Runnable callback) {
      this.reference = new WeakReference<>(callback);
   }

   @Override
   public boolean wasGarbageCollected() {
      return this.reference.get() == null;
   }

   @Override
   public void changed(ObservableValue<? extends T> observable, T oldValue, T newValue) {
      Runnable callback = this.reference.get();
      if (callback != null) {
         callback.run();
      } else {
         observable.removeListener(this);
      }
   }

   @Override
   public void onChanged(Change<? extends T> c) {
      Runnable callback = this.reference.get();
      if (callback != null) {
         callback.run();
      } else {
         c.getList().removeListener(this);
      }
   }
}
