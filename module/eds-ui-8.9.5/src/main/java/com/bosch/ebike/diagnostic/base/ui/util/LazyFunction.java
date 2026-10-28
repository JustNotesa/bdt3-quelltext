package com.bosch.ebike.diagnostic.base.ui.util;

import java.util.Objects;
import java.util.function.Function;

public class LazyFunction<K, T> {
   protected K key = (K)null;
   protected T value = (T)null;
   protected final Function<K, T> key2value;
   protected volatile boolean evaluated = false;

   public LazyFunction(Function<K, T> key2value) {
      this.key2value = key2value;
   }

   public T get(K key) {
      if (!this.isEvaluatedFor(key)) {
         synchronized (this) {
            if (!this.isEvaluatedFor(key)) {
               this.evaluated = true;
               this.key = key;
               this.value = this.key2value.apply(key);
            }
         }
      }

      return this.value;
   }

   public boolean isEvaluatedFor(K key) {
      return this.evaluated && Objects.equals(this.key, key);
   }

   public void invalidate() {
      this.evaluated = false;
      this.key = null;
      this.value = null;
   }
}
