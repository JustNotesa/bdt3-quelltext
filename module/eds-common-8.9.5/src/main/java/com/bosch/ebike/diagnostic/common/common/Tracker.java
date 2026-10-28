package com.bosch.ebike.diagnostic.common.common;

import java.util.function.UnaryOperator;

public class Tracker<T> {
   private T value;

   public Tracker() {
      this(null);
   }

   public Tracker(T initalValue) {
      this.value = initalValue;
   }

   public T getValue() {
      return this.value;
   }

   public void setValue(T value) {
      this.value = value;
   }

   public T modify(UnaryOperator<T> f) {
      T result = f.apply(this.getValue());
      this.setValue(result);
      return result;
   }

   public T modifyAtomic(UnaryOperator<T> f) {
      synchronized (this) {
         return this.modify(f);
      }
   }

   public boolean hasNonNullValue() {
      return this.value != null;
   }
}
