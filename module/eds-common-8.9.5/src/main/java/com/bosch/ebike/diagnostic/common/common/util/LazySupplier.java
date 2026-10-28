package com.bosch.ebike.diagnostic.common.common.util;

import java.util.function.Supplier;

public class LazySupplier<T> {
   protected T value = (T)null;
   protected final Supplier<T> valueSupplier;
   protected volatile boolean evaluated = false;

   public LazySupplier(Supplier<T> valueSupplier) {
      this.valueSupplier = valueSupplier;
   }

   public T get() {
      if (!this.evaluated) {
         synchronized (this) {
            if (!this.evaluated) {
               this.evaluated = true;
               this.value = this.valueSupplier.get();
            }
         }
      }

      return this.value;
   }

   public boolean isEvaluated() {
      return this.evaluated;
   }

   public void invalidate() {
      this.evaluated = false;
      this.value = null;
   }
}
