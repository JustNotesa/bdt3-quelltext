package com.bosch.ebike.diagnostic.base.ui.listener;

import java.util.Collections;
import java.util.List;
import java.util.WeakHashMap;
import java.util.function.Consumer;
import java.util.function.Function;
import javafx.beans.binding.BooleanExpression;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.ObservableMap;
import org.jetbrains.annotations.NotNull;

public class ListenerHandleHelper {
   private ListenerHandleHelper() {
      throw new IllegalStateException("Utility class");
   }

   public static <U, T> void readAndSubscribeDuringAssignment(
      ObservableValue<U> observableParentHolder, Function<U, ObservableValue<T>> observableSupplier, Consumer<T> consumer
   ) {
      Consumer<U> observableParentConsumer = observableParent -> {
         if (observableParent != null) {
            ObservableValue<T> observable = observableSupplier.apply(observableParent);
            if (observable != null) {
               ListenerHandle.createReadableFor(observable, consumer).read().subscribeUntilChangeOf(observableParentHolder);
            }
         }
      };
      ListenerHandle.createReadableFor(observableParentHolder, observableParentConsumer).readAndSubscribe();
   }

   public static <U> void readAndSubscribeDuringAssignment(
      ObservableValue<U> observableParentHolder, Function<U, ObservableValue<?>> observableSupplier, Runnable runnable
   ) {
      Consumer<U> observableParentConsumer = observableParent -> {
         if (observableParent != null) {
            ObservableValue<?> observable = observableSupplier.apply(observableParent);
            if (observable != null) {
               ListenerHandle.createReadableFor(observable, runnable).read().subscribeUntilChangeOf(observableParentHolder);
            }
         }
      };
      ListenerHandle.createReadableFor(observableParentHolder, observableParentConsumer).readAndSubscribe();
   }

   public static <T> ObjectProperty<List<T>> filterItems(
      @NotNull final ObjectProperty<ObservableList<T>> itemListProperty, @NotNull final Function<T, BooleanExpression> predicateExpressionFunction
   ) {
      return new SimpleObjectProperty<List<T>>() {
         private ObservableMap<T, BooleanExpression> predicateExpressions = FXCollections.observableMap(Collections.synchronizedMap(new WeakHashMap<>()));

         {
            Consumer<ObservableList<T>> processItemList = itemList -> {
               if (itemList != null) {
                  ListenerHandle.<T>createWeakReadableFor(
                        itemList,
                        addedItem -> {
                           BooleanExpression predicateExpression = predicateExpressionFunction.apply(addedItem);
                           this.predicateExpressions.put(addedItem, predicateExpression);
                           ListenerHandle.createReadableFor(predicateExpression, this::update)
                              .readAndSubscribeUntilObjectRemoved(this.predicateExpressions, addedItem);
                        },
                        removedItem -> {
                           this.predicateExpressions.remove(removedItem);
                           this.update();
                        }
                     )
                     .readAndSubscribeUntilChangeOf(itemListProperty);
                  if (itemList.isEmpty()) {
                     this.update();
                  }
               } else {
                  this.update();
               }
            };
            ListenerHandle.<ObservableList<T>>createFor(itemListProperty, (prevItemList, currItemList) -> {
               if (prevItemList != null) {
                  prevItemList.forEach(this.predicateExpressions::remove);
                  this.update();
               }

               processItemList.accept(currItemList);
            }).subscribe();
            processItemList.accept(itemListProperty.get());
         }

         private void update() {
            List<T> filteredList = List.of();
            if (itemListProperty.get() != null) {
               filteredList = itemListProperty.get().stream().filter(item -> {
                  BooleanExpression predicate = this.predicateExpressions.get(item);
                  return predicate != null && predicate.get();
               }).toList();
            }

            this.set(filteredList);
         }
      };
   }
}
