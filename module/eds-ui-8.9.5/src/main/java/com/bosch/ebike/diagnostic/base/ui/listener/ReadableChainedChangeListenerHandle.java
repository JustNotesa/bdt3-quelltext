package com.bosch.ebike.diagnostic.base.ui.listener;

import java.util.function.Consumer;
import java.util.function.Function;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import org.jetbrains.annotations.NotNull;

public class ReadableChainedChangeListenerHandle<T, U> extends ListenerHandle {
   protected boolean attached = false;
   protected final ObservableValue<T> observable;
   protected final Consumer<T> observeChainedValue;
   protected final ChangeListener<T> onChanged;
   protected final Function<T, U> chainedValueSupplier;
   protected final Consumer<U> onChainedObservableChanged;

   public ReadableChainedChangeListenerHandle(
      @NotNull ObservableValue<T> observable,
      @NotNull Function<T, ObservableValue<U>> chainedObservableSupplier,
      @NotNull Consumer<U> onChainedObservableChanged
   ) {
      this.observable = observable;
      this.observeChainedValue = object -> {
         if (null != object) {
            ObservableValue<U> newChainedObservable = chainedObservableSupplier.apply(object);
            if (null != newChainedObservable) {
               ListenerHandle.createReadableFor(newChainedObservable, onChainedObservableChanged).subscribeUntilChangeOf(observable);
            }
         }
      };
      this.chainedValueSupplier = object -> {
         U chainedValue = null;
         if (null != object) {
            ObservableValue<U> chainedObservable = chainedObservableSupplier.apply(object);
            if (null != chainedObservable) {
               chainedValue = chainedObservable.getValue();
            }
         }

         return chainedValue;
      };
      this.onChanged = (obs, oldObject, newObject) -> {
         this.observeChainedValue.accept(newObject);
         U oldChainedValue = this.chainedValueSupplier.apply(oldObject);
         U newChainedValue = this.chainedValueSupplier.apply(newObject);
         if (oldChainedValue != newChainedValue) {
            onChainedObservableChanged.accept(newChainedValue);
         }
      };
      this.onChainedObservableChanged = onChainedObservableChanged;
   }

   public ReadableChainedChangeListenerHandle(
      @NotNull ObservableValue<T> observable, @NotNull Function<T, ObservableValue<U>> chainedObservableSupplier, @NotNull Runnable onChainedObservableChanged
   ) {
      this(observable, chainedObservableSupplier, discard -> onChainedObservableChanged.run());
   }

   public ObservableValue<T> getObservable() {
      return this.observable;
   }

   public ReadableChainedChangeListenerHandle<T, U> subscribe() {
      if (!this.attached) {
         this.observable.addListener(this.onChanged);
         this.observeChainedValue.accept(this.observable.getValue());
         this.attached = true;
      }

      return this;
   }

   public ReadableChainedChangeListenerHandle<T, U> unsubscribe() {
      if (this.attached) {
         this.observable.removeListener(this.onChanged);
         this.attached = false;
      }

      return this;
   }

   public ReadableChainedChangeListenerHandle<T, U> read() {
      this.onChainedObservableChanged.accept(this.chainedValueSupplier.apply(this.observable.getValue()));
      return this;
   }

   public ReadableChainedChangeListenerHandle<T, U> readAndSubscribe() {
      return this.read().subscribe();
   }

   public <V> ReadableChainedChangeListenerHandle<T, U> readAndSubscribeUntilChangeOf(@NotNull ObservableValue<V> observable) {
      this.read().subscribeUntilChangeOf(observable);
      return this;
   }
}
