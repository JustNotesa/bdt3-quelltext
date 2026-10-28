package com.bosch.ebike.diagnostic.base.ui.listener;

import java.lang.ref.WeakReference;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.ListChangeListener;
import javafx.collections.MapChangeListener;
import javafx.collections.ObservableList;
import javafx.collections.ObservableMap;
import javafx.collections.ListChangeListener.Change;
import org.jetbrains.annotations.NotNull;

public class BdListenerUtils {
   public static <T> void listenUntilValueFullfills(@NotNull ObservableValue<T> observableValue, @NotNull final Function<T, Boolean> whenValueFullfills) {
      if (!whenValueFullfills.apply(observableValue.getValue())) {
         ChangeListener<T> detachListener = new ChangeListener<T>() {
            @Override
            public void changed(ObservableValue<? extends T> obs, T oldValue, T value) {
               if (whenValueFullfills.apply(value)) {
                  obs.removeListener(this);
               }
            }
         };
         observableValue.addListener(detachListener);
      }
   }

   public static void onceWhen(@NotNull ObservableValue<Boolean> observableValue, @NotNull Runnable runnable) {
      listenUntilValueFullfills(observableValue, value -> {
         if (Boolean.TRUE.equals(value)) {
            runnable.run();
            return true;
         } else {
            return false;
         }
      });
   }

   public static void onceWhenNot(@NotNull ObservableValue<Boolean> observableValue, @NotNull Runnable runnable) {
      listenUntilValueFullfills(observableValue, value -> {
         if (!Boolean.TRUE.equals(value)) {
            runnable.run();
            return true;
         } else {
            return false;
         }
      });
   }

   public static void onceValueNull(@NotNull ObservableValue<?> observableValue, @NotNull Runnable runnable) {
      listenUntilValueFullfills(observableValue, value -> {
         if (value == null) {
            runnable.run();
            return true;
         } else {
            return false;
         }
      });
   }

   public static void onceValueNotNull(@NotNull ObservableValue<?> observableValue, @NotNull Runnable runnable) {
      listenUntilValueFullfills(observableValue, value -> {
         if (value != null) {
            runnable.run();
            return true;
         } else {
            return false;
         }
      });
   }

   public static <T> void onceValueNotNull(@NotNull ObservableValue<T> observableValue, @NotNull Consumer<T> valueConsumer) {
      listenUntilValueFullfills(observableValue, value -> {
         if (value != null) {
            valueConsumer.accept(value);
            return true;
         } else {
            return false;
         }
      });
   }

   public static <T> void listenUntilValueChangeFullfills(
      @NotNull ObservableValue<T> observableValue, @NotNull final BiFunction<T, T, Boolean> whenOldAndNewValue
   ) {
      ChangeListener<T> detachListener = new ChangeListener<T>() {
         @Override
         public void changed(ObservableValue<? extends T> obs, T oldValue, T newValue) {
            if (whenOldAndNewValue.apply(oldValue, newValue)) {
               obs.removeListener(this);
            }
         }
      };
      observableValue.addListener(detachListener);
   }

   public static <T> void onceValueChanged(@NotNull ObservableValue<T> observableValue, @NotNull Runnable runnable) {
      listenUntilValueChangeFullfills(observableValue, (oldValue, newValue) -> {
         if (oldValue != newValue) {
            runnable.run();
            return true;
         } else {
            return false;
         }
      });
   }

   public static <T> void onceValueChanged(@NotNull ObservableValue<T> observableValue, @NotNull Consumer<T> consumer) {
      listenUntilValueChangeFullfills(observableValue, (oldValue, newValue) -> {
         if (oldValue != newValue) {
            consumer.accept(newValue);
            return true;
         } else {
            return false;
         }
      });
   }

   public static <T> void onceValueChanged(@NotNull ObservableValue<T> observableValue, @NotNull BiConsumer<T, T> biConsumer) {
      listenUntilValueChangeFullfills(observableValue, (oldValue, newValue) -> {
         if (oldValue != newValue) {
            biConsumer.accept(oldValue, newValue);
            return true;
         } else {
            return false;
         }
      });
   }

   public static <T> void listenUntilRemovedObjectFullfills(@NotNull ObservableList<T> observableList, @NotNull final Function<T, Boolean> whenRemovedObject) {
      ListChangeListener<T> detachListener = new ListChangeListener<T>() {
         @Override
         public void onChanged(Change<? extends T> change) {
            while (change.next()) {
               change.getRemoved().forEach(removedObject -> {
                  if (whenRemovedObject.apply((T)removedObject)) {
                     change.getList().removeListener(this);
                  }
               });
            }
         }
      };
      observableList.addListener(detachListener);
   }

   public static <T, V> void listenUntilRemovedObjectFullfills(
      @NotNull ObservableMap<T, V> observableMap, @NotNull final Function<T, Boolean> whenRemovedObject
   ) {
      MapChangeListener<T, V> detachListener = new MapChangeListener<T, V>() {
         @Override
         public void onChanged(javafx.collections.MapChangeListener.Change<? extends T, ? extends V> change) {
            if (change.wasRemoved() && whenRemovedObject.apply((T)change.getKey())) {
               change.getMap().removeListener(this);
            }
         }
      };
      observableMap.addListener(detachListener);
   }

   public static <T> void onceObjectRemoved(@NotNull ObservableList<T> observableList, @NotNull T object, @NotNull Runnable runnable) {
      WeakReference<T> weakObject = new WeakReference<>(object);
      listenUntilRemovedObjectFullfills(observableList, removedObject -> {
         T objectRef = weakObject.get();
         if (objectRef == null) {
            return true;
         } else if (removedObject == objectRef) {
            runnable.run();
            return true;
         } else {
            return false;
         }
      });
   }

   public static <T> void weakOnceObjectRemoved(@NotNull ObservableList<T> observableList, @NotNull T object, @NotNull Runnable runnable) {
      WeakReference<T> weakObject = new WeakReference<>(object);
      WeakReference<Runnable> weakRunnable = new WeakReference<>(runnable);
      listenUntilRemovedObjectFullfills(observableList, removedObject -> {
         T objectRef = weakObject.get();
         Runnable runnableRef = weakRunnable.get();
         if (objectRef == null || runnableRef == null) {
            return true;
         } else if (removedObject == objectRef) {
            runnableRef.run();
            return true;
         } else {
            return false;
         }
      });
   }

   public static <T> void onceObjectRemoved(@NotNull ObservableList<T> observableList, @NotNull T object, @NotNull Consumer<T> consumer) {
      WeakReference<T> weakObject = new WeakReference<>(object);
      listenUntilRemovedObjectFullfills(observableList, removedObject -> {
         T objectRef = weakObject.get();
         if (objectRef == null) {
            return true;
         } else if (removedObject == weakObject.get()) {
            consumer.accept(removedObject);
            return true;
         } else {
            return false;
         }
      });
   }

   public static <T> void weakOnceObjectRemoved(@NotNull ObservableList<T> observableList, @NotNull T object, @NotNull Consumer<T> consumer) {
      WeakReference<T> weakObject = new WeakReference<>(object);
      WeakReference<Consumer<T>> weakConsumer = new WeakReference<>(consumer);
      listenUntilRemovedObjectFullfills(observableList, removedObject -> {
         T objectRef = weakObject.get();
         Consumer<T> consumerRef = weakConsumer.get();
         if (objectRef == null || consumerRef == null) {
            return true;
         } else if (removedObject == weakObject.get()) {
            consumerRef.accept(removedObject);
            return true;
         } else {
            return false;
         }
      });
   }

   public static <T> void onceObjectRemoved(@NotNull ObservableMap<T, ?> observableMap, @NotNull T object, @NotNull Runnable runnable) {
      WeakReference<T> weakObject = new WeakReference<>(object);
      listenUntilRemovedObjectFullfills(observableMap, removedObject -> {
         T objectRef = weakObject.get();
         if (objectRef == null) {
            return true;
         } else if (removedObject == objectRef) {
            runnable.run();
            return true;
         } else {
            return false;
         }
      });
   }
}
