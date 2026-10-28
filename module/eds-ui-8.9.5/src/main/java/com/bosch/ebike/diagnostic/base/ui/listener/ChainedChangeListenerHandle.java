package com.bosch.ebike.diagnostic.base.ui.listener;

import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import org.jetbrains.annotations.NotNull;

public class ChainedChangeListenerHandle<T, U> extends ListenerHandle {
   protected boolean attached = false;
   protected final ObservableValue<T> observable;
   protected final Function<T, ObservableValue<U>> chainedObservableSupplier;
   protected final BiConsumer<U, U> onChainedObservableChanged;
   protected final ChangeListener<T> onChanged;
   protected ListenerHandle innerChangeListener;

   public ChainedChangeListenerHandle(
      @NotNull ObservableValue<T> observable,
      @NotNull Function<T, ObservableValue<U>> chainedObservableSupplier,
      @NotNull BiConsumer<U, U> onChainedObservableChanged
   ) {
      this.observable = observable;
      this.chainedObservableSupplier = chainedObservableSupplier;
      this.onChainedObservableChanged = onChainedObservableChanged;
      this.onChanged = (obs, oldObject, newObject) -> {
         this.onOuterObservableChanged(newObject);
         Function<T, U> chainedValueSupplier = object -> {
            U chainedValue = null;
            if (null != object) {
               ObservableValue<U> chainedObservable = chainedObservableSupplier.apply(object);
               if (null != chainedObservable) {
                  chainedValue = chainedObservable.getValue();
               }
            }

            return chainedValue;
         };
         U oldChainedValue = chainedValueSupplier.apply(oldObject);
         U newChainedValue = chainedValueSupplier.apply(newObject);
         if (oldChainedValue != newChainedValue) {
            onChainedObservableChanged.accept(oldChainedValue, newChainedValue);
         }
      };
   }

   public ChainedChangeListenerHandle(
      @NotNull ObservableValue<T> observable,
      @NotNull Function<T, ObservableValue<U>> chainedObservableSupplier,
      @NotNull Consumer<U> onChainedObservableChanged
   ) {
      this(observable, chainedObservableSupplier, (ignore, it) -> onChainedObservableChanged.accept(it));
   }

   public ChainedChangeListenerHandle(
      @NotNull ObservableValue<T> observable, @NotNull Function<T, ObservableValue<U>> chainedObservableSupplier, @NotNull Runnable onChainedObservableChanged
   ) {
      this(observable, chainedObservableSupplier, (ignore1, ignore2) -> onChainedObservableChanged.run());
   }

   private void onOuterObservableChanged(T newOuter) {
      if (null != newOuter) {
         ObservableValue<U> newChainedObservable = this.chainedObservableSupplier.apply(newOuter);
         if (null != newChainedObservable) {
            this.innerChangeListener = ListenerHandle.createFor(newChainedObservable, this.onChainedObservableChanged).subscribeUntilChangeOf(this.observable);
         } else {
            this.innerChangeListener = null;
         }
      } else {
         this.innerChangeListener = null;
      }
   }

   public ObservableValue<T> getObservable() {
      return this.observable;
   }

   public ChainedChangeListenerHandle<T, U> subscribe() {
      if (!this.attached) {
         this.observable.addListener(this.onChanged);
         this.onOuterObservableChanged(this.observable.getValue());
         this.attached = true;
      }

      return this;
   }

   public ChainedChangeListenerHandle<T, U> unsubscribe() {
      if (this.attached) {
         this.observable.removeListener(this.onChanged);
         if (this.innerChangeListener != null) {
            this.innerChangeListener.unsubscribe();
            this.innerChangeListener = null;
         }

         this.attached = false;
      }

      return this;
   }
}
