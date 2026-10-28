package com.bosch.ebike.diagnostic.base.ui.control;

import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Supplier;
import javafx.beans.value.ObservableValue;

public class BdDataStream<T> {
   private final Supplier<T> supplier;
   private final List<Consumer<T>> consumers = new ArrayList<>();
   private final List<ListenerHandle> dependencyListeners = new ArrayList<>();
   private T _value = (T)null;

   public BdDataStream(Supplier<T> supplier, ObservableValue<?>... dependencies) {
      this.supplier = supplier;
      Runnable update = () -> {
         T prevValue;
         T newValue;
         synchronized (this) {
            prevValue = this._value;
            this._value = supplier.get();
            newValue = this._value;
         }

         if (!Objects.equals(prevValue, newValue)) {
            List<Consumer<T>> consumersCopy;
            synchronized (this.consumers) {
               consumersCopy = new ArrayList<>(this.consumers);
            }

            consumersCopy.forEach(action -> action.accept(newValue));
         }
      };

      for (ObservableValue<?> dependency : dependencies) {
         this.dependencyListeners.add(ListenerHandle.createReadableFor(dependency, update));
      }
   }

   public void unsubscribe(Consumer<T> consumer) {
      synchronized (this.consumers) {
         this.consumers.remove(consumer);
         if (this.consumers.isEmpty()) {
            this.dependencyListeners.forEach(ListenerHandle::unsubscribe);
         }
      }
   }

   public void subscribe(Consumer<T> consumer) {
      if (null != consumer) {
         synchronized (this.consumers) {
            if (this.consumers.isEmpty()) {
               this._value = this.supplier.get();
               this.dependencyListeners.forEach(ListenerHandle::subscribe);
            }

            this.consumers.add(consumer);
         }
      }
   }

   public void readAndSubscribe(Consumer<T> consumer) {
      this.subscribe(consumer);
      consumer.accept(this._value);
   }
}
