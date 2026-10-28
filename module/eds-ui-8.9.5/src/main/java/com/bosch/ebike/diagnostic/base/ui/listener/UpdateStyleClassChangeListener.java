package com.bosch.ebike.diagnostic.base.ui.listener;

import java.util.Objects;
import java.util.function.Function;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.ObservableList;

public class UpdateStyleClassChangeListener<T> implements ChangeListener<T> {
   private final ObservableList<String> styleClassList;
   private final Function<T, String> toStyleClass;

   public static ChangeListener<Boolean> booleanStyleClassChangeListener(ObservableList<String> styleClassList, String styleClass) {
      return new UpdateStyleClassChangeListener<>(styleClassList, value -> value != null && value ? styleClass : null);
   }

   public static <E extends Enum<?>> ChangeListener<E> enumStyleClassChangeListener(ObservableList<String> styleClassList, String prefix) {
      String styleClassPrefix = prefix == null ? "" : prefix;
      return (ChangeListener<E>)(new UpdateStyleClassChangeListener<>(
         styleClassList, value -> value == null ? null : styleClassPrefix + value.name().toLowerCase()
      ));
   }

   public UpdateStyleClassChangeListener(ObservableList<String> styleClassList, Function<T, String> toStyleClass) {
      this.styleClassList = Objects.requireNonNull(styleClassList);
      this.toStyleClass = Objects.requireNonNull(toStyleClass);
   }

   @Override
   public void changed(ObservableValue<? extends T> observable, T oldValue, T newValue) {
      String styleClass;
      if ((styleClass = this.toStyleClass.apply(oldValue)) != null) {
         this.styleClassList.remove(styleClass);
      }

      if ((styleClass = this.toStyleClass.apply(newValue)) != null) {
         this.styleClassList.add(styleClass);
      }
   }
}
