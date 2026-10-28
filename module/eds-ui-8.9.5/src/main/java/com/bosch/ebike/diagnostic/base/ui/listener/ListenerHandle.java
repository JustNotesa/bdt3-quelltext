package com.bosch.ebike.diagnostic.base.ui.listener;

import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;
import javafx.beans.Observable;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.ListChangeListener;
import javafx.collections.MapChangeListener;
import javafx.collections.ObservableList;
import javafx.collections.ObservableMap;
import javafx.collections.WeakListChangeListener;
import javafx.collections.WeakMapChangeListener;
import org.jetbrains.annotations.NotNull;

public abstract class ListenerHandle {
   public static <T> ChangeListenerHandle<T> createFor(@NotNull ObservableValue<T> observable, @NotNull ChangeListener<T> onChanged) {
      return new ChangeListenerHandle<>(observable, onChanged);
   }

   public static <T> ChangeListenerHandle<T> createFor(@NotNull ObservableValue<T> observable, @NotNull BiConsumer<T, T> onChanged) {
      return new ChangeListenerHandle<>(observable, onChanged);
   }

   public static <T> ChangeListenerHandle<T> createWeakFor(@NotNull ObservableValue<T> observable, @NotNull BiConsumer<T, T> onChanged) {
      return new ChangeListenerHandle<>(observable, new WeakReadableListenerBiConsumer<>(onChanged));
   }

   public static <T> ReadableChangeListenerHandle<T> createReadableFor(@NotNull ObservableValue<T> observable, @NotNull Consumer<T> onChanged) {
      return new ReadableChangeListenerHandle<>(observable, (o, ov, nv) -> onChanged.accept(nv));
   }

   public static <T> ReadableChangeListenerHandle<T> createWeakReadableFor(@NotNull ObservableValue<T> observable, @NotNull Consumer<T> onChanged) {
      return new ReadableChangeListenerHandle<>(observable, new WeakReadableListenerConsumer<>(onChanged));
   }

   public static <T> ReadableChangeListenerHandle<T> createReadableFor(@NotNull ObservableValue<T> observable, @NotNull WeakReadableListenerBase<T> onChanged) {
      return new ReadableChangeListenerHandle<>(observable, onChanged);
   }

   public static <T> ReadableChangeListenerHandle<T> createReadableFor(@NotNull ObservableValue<T> observable, @NotNull Runnable onChanged) {
      return new ReadableChangeListenerHandle<>(observable, (o, ov, nv) -> onChanged.run());
   }

   public static <T> ReadableChangeListenerHandle<T> createWeakReadableFor(@NotNull ObservableValue<T> observable, @NotNull Runnable onChanged) {
      return new ReadableChangeListenerHandle<>(observable, new WeakReadableListenerRunnable<>(onChanged));
   }

   public static <T> ListChangeListenerHandle<T> createFor(@NotNull ObservableList<T> observableList, @NotNull ListChangeListener<T> onChanged) {
      return new ListChangeListenerHandle<>(observableList, onChanged);
   }

   public static <T> ListChangeListenerHandle<T> createWeakFor(@NotNull ObservableList<T> observableList, @NotNull ListChangeListener<T> onChanged) {
      return new ListChangeListenerHandle<>(observableList, new WeakListChangeListener<>(onChanged));
   }

   public static <T> ReadableListChangeListenerHandle<T> createReadableFor(@NotNull ObservableList<T> observableList, Runnable onChanged) {
      return new ReadableListChangeListenerHandle<>(observableList, new OnItemsAddedOrRemoved<>(onChanged, false));
   }

   public static <T> ReadableListChangeListenerHandle<T> createReadableFor(
      @NotNull ObservableList<T> observableList, Runnable onChanged, boolean considerPermutation
   ) {
      return new ReadableListChangeListenerHandle<>(observableList, new OnItemsAddedOrRemoved<>(onChanged, considerPermutation));
   }

   public static <T> ReadableListChangeListenerHandle<T> createWeakReadableFor(@NotNull ObservableList<T> observableList, Runnable onChanged) {
      return new ReadableListChangeListenerHandle<>(observableList, new WeakOnItemsAddedOrRemoved<>(onChanged, false));
   }

   public static <T> ReadableListChangeListenerHandle<T> createWeakReadableFor(
      @NotNull ObservableList<T> observableList, Runnable onChanged, boolean considerPermutation
   ) {
      return new ReadableListChangeListenerHandle<>(observableList, new WeakOnItemsAddedOrRemoved<>(onChanged, considerPermutation));
   }

   public static <T> ReadableListChangeListenerHandle<T> createReadableFor(
      @NotNull ObservableList<T> observableList, Consumer<T> onItemAdded, Consumer<T> onItemRemoved
   ) {
      return new ReadableListChangeListenerHandle<>(observableList, new OnItemsAddedOrRemoved<>(onItemAdded, onItemRemoved));
   }

   public static <T> ReadableListChangeListenerHandle<T> createWeakReadableFor(
      @NotNull ObservableList<T> observableList, Consumer<T> onItemAdded, Consumer<T> onItemRemoved
   ) {
      return new ReadableListChangeListenerHandle<>(observableList, new WeakOnItemsAddedOrRemoved<>(onItemAdded, onItemRemoved));
   }

   public static <T> ReadableListChangeListenerHandle<T> createReadableFor(
      @NotNull ObservableList<T> observableList, Runnable onItemsAdded, Runnable onItemsRemoved
   ) {
      return new ReadableListChangeListenerHandle<>(observableList, new OnItemsAddedOrRemoved<>(onItemsAdded, onItemsRemoved));
   }

   public static <T> ReadableListChangeListenerHandle<T> createWeakReadableFor(
      @NotNull ObservableList<T> observableList, Runnable onItemsAdded, Runnable onItemsRemoved
   ) {
      return new ReadableListChangeListenerHandle<>(observableList, new WeakOnItemsAddedOrRemoved<>(onItemsAdded, onItemsRemoved));
   }

   public static <T, U> MapChangeListenerHandle<T, U> createFor(@NotNull ObservableMap<T, U> observableMap, @NotNull MapChangeListener<T, U> onChanged) {
      return new MapChangeListenerHandle<>(observableMap, onChanged);
   }

   public static <T, U> MapChangeListenerHandle<T, U> createWeakFor(@NotNull ObservableMap<T, U> observableMap, @NotNull MapChangeListener<T, U> onChanged) {
      return new MapChangeListenerHandle<>(observableMap, new WeakMapChangeListener<>(onChanged));
   }

   public static <T, U> ReadableMapChangeListenerHandle<T, U> createReadableFor(@NotNull ObservableMap<T, U> observableMap, Runnable onChanged) {
      return new ReadableMapChangeListenerHandle<>(observableMap, new OnEntriesChanged<>(onChanged));
   }

   public static <T, U> ReadableMapChangeListenerHandle<T, U> createWeakReadableFor(@NotNull ObservableMap<T, U> observableMap, Runnable onChanged) {
      return new ReadableMapChangeListenerHandle<>(observableMap, new WeakOnEntriesChanged<>(onChanged));
   }

   public static <T, U> ReadableMapChangeListenerHandle<T, U> createReadableFor(
      @NotNull ObservableMap<T, U> observableMap,
      BiConsumer<T, U> onEntryAdded,
      OnEntriesChangedBase.EntryChange<T, U> onEntryReplaced,
      BiConsumer<T, U> onEntryRemoved
   ) {
      return new ReadableMapChangeListenerHandle<>(observableMap, new OnEntriesChanged<>(onEntryAdded, onEntryReplaced, onEntryRemoved));
   }

   public static <T, U> ReadableMapChangeListenerHandle<T, U> createWeakReadableFor(
      @NotNull ObservableMap<T, U> observableMap,
      BiConsumer<T, U> onEntryAdded,
      OnEntriesChangedBase.EntryChange<T, U> onEntryReplaced,
      BiConsumer<T, U> onEntryRemoved
   ) {
      return new ReadableMapChangeListenerHandle<>(observableMap, new WeakOnEntriesChanged<>(onEntryAdded, onEntryReplaced, onEntryRemoved));
   }

   public static <T, U> ReadableMapChangeListenerHandle<T, U> createReadableFor(
      @NotNull ObservableMap<T, U> observableMap, Runnable onEntriesAdded, Runnable onEntriesReplaced, Runnable onEntriesRemoved
   ) {
      return new ReadableMapChangeListenerHandle<>(observableMap, new OnEntriesChanged<>(onEntriesAdded, onEntriesReplaced, onEntriesRemoved));
   }

   public static <T, U> ReadableMapChangeListenerHandle<T, U> createWeakReadableFor(
      @NotNull ObservableMap<T, U> observableMap, Runnable onEntriesAdded, Runnable onEntriesReplaced, Runnable onEntriesRemoved
   ) {
      return new ReadableMapChangeListenerHandle<>(observableMap, new WeakOnEntriesChanged<>(onEntriesAdded, onEntriesReplaced, onEntriesRemoved));
   }

   public static <T, U> ChainedChangeListenerHandle<T, U> createFor(
      @NotNull ObservableValue<T> observable,
      @NotNull Function<T, ObservableValue<U>> chainedObservableSupplier,
      @NotNull BiConsumer<U, U> onChainedObservableChanged
   ) {
      return new ChainedChangeListenerHandle<>(observable, chainedObservableSupplier, onChainedObservableChanged);
   }

   public static <T, U> ChainedChangeListenerHandle<T, U> createFor(
      @NotNull ObservableValue<T> observable,
      @NotNull Function<T, ObservableValue<U>> chainedObservableSupplier,
      @NotNull Consumer<U> onChainedObservableChanged
   ) {
      return new ChainedChangeListenerHandle<>(observable, chainedObservableSupplier, onChainedObservableChanged);
   }

   public static <T, U> ChainedChangeListenerHandle<T, U> createFor(
      @NotNull ObservableValue<T> observable, @NotNull Function<T, ObservableValue<U>> chainedObservableSupplier, @NotNull Runnable onChainedObservableChanged
   ) {
      return new ChainedChangeListenerHandle<>(observable, chainedObservableSupplier, onChainedObservableChanged);
   }

   public static <T, U> ReadableChainedChangeListenerHandle<T, U> createReadableFor(
      @NotNull ObservableValue<T> observable,
      @NotNull Function<T, ObservableValue<U>> chainedObservableSupplier,
      @NotNull Consumer<U> onChainedObservableChanged
   ) {
      return new ReadableChainedChangeListenerHandle<>(observable, chainedObservableSupplier, onChainedObservableChanged);
   }

   public static <T, U> ReadableChainedChangeListenerHandle<T, U> createReadableFor(
      @NotNull ObservableValue<T> observable, @NotNull Function<T, ObservableValue<U>> chainedObservableSupplier, @NotNull Runnable onChainedObservableChanged
   ) {
      return new ReadableChainedChangeListenerHandle<>(observable, chainedObservableSupplier, onChainedObservableChanged);
   }

   public abstract Observable getObservable();

   public abstract ListenerHandle subscribe();

   public abstract ListenerHandle unsubscribe();

   public ListenerHandle unsubscribeWhen(@NotNull ObservableValue<Boolean> condition) {
      BdListenerUtils.onceWhen(condition, this::unsubscribe);
      return this;
   }

   public ListenerHandle unsubscribeWhenNot(@NotNull ObservableValue<Boolean> condition) {
      BdListenerUtils.onceWhenNot(condition, this::unsubscribe);
      return this;
   }

   public <V> ListenerHandle unsubscribeOnChangeOf(@NotNull ObservableValue<V> observableValue) {
      BdListenerUtils.onceValueChanged(observableValue, this::unsubscribe);
      return this;
   }

   public <V> ListenerHandle unsubscribeOnObjectRemoved(@NotNull ObservableList<V> observableList, @NotNull V object) {
      BdListenerUtils.onceObjectRemoved(observableList, object, this::unsubscribe);
      return this;
   }

   public <V> ListenerHandle unsubscribeOnObjectRemoved(@NotNull ObservableMap<V, ?> observableMap, @NotNull V object) {
      BdListenerUtils.onceObjectRemoved(observableMap, object, this::unsubscribe);
      return this;
   }

   public ListenerHandle subscribeUntil(@NotNull ObservableValue<Boolean> condition) {
      return this.subscribe().unsubscribeWhen(condition);
   }

   public ListenerHandle subscribeAsLongAs(@NotNull ObservableValue<Boolean> condition) {
      return this.subscribe().unsubscribeWhenNot(condition);
   }

   public <V> ListenerHandle subscribeUntilChangeOf(@NotNull ObservableValue<V> observableValue) {
      return this.subscribe().unsubscribeOnChangeOf(observableValue);
   }

   public <V> ListenerHandle subscribeUntilObjectRemoved(@NotNull ObservableList<V> observableList, @NotNull V object) {
      return this.subscribe().unsubscribeOnObjectRemoved(observableList, object);
   }

   public <V> ListenerHandle subscribeUntilObjectRemoved(@NotNull ObservableMap<V, ?> observableMap, @NotNull V object) {
      return this.subscribe().unsubscribeOnObjectRemoved(observableMap, object);
   }
}
