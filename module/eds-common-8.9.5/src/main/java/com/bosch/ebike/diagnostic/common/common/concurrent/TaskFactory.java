package com.bosch.ebike.diagnostic.common.common.concurrent;

import com.bosch.ebike.diagnostic.common.common.ThrowingRunnable;
import com.bosch.ebike.diagnostic.common.common.concurrent.function.ContextThrowingRunnable;
import com.bosch.ebike.diagnostic.common.common.concurrent.function.ContextThrowingSupplier;
import com.bosch.ebike.diagnostic.common.common.concurrent.function.ThrowingSupplier;

public interface TaskFactory {
   TaskBuilder<Void> create();

   TaskBuilder<Void> create(String var1);

   TaskBuilder<Void> create(ThrowingRunnable var1);

   <T> TaskBuilder<T> createFromSupplier(ThrowingSupplier<T> var1);

   TaskBuilder<Void> create(ContextThrowingRunnable var1);

   <T> TaskBuilder<T> createFromSupplier(ContextThrowingSupplier<T> var1);

   TaskBuilder<Void> create(String var1, ThrowingRunnable var2);

   <T> TaskBuilder<T> createFromSupplier(String var1, ThrowingSupplier<T> var2);

   TaskBuilder<Void> create(String var1, ContextThrowingRunnable var2);

   <T> TaskBuilder<T> createFromSupplier(String var1, ContextThrowingSupplier<T> var2);
}
