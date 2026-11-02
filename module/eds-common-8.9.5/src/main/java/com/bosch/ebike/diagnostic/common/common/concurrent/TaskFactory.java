package com.bosch.ebike.diagnostic.common.common.concurrent;

import com.bosch.ebike.diagnostic.common.common.ThrowingRunnable;
import com.bosch.ebike.diagnostic.common.common.concurrent.function.ContextThrowingRunnable;
import com.bosch.ebike.diagnostic.common.common.concurrent.function.ContextThrowingSupplier;
import com.bosch.ebike.diagnostic.common.common.concurrent.function.ThrowingSupplier;

public interface TaskFactory {
   TaskBuilder<Void> create();

   TaskBuilder<Void> create(String name);

   TaskBuilder<Void> create(ThrowingRunnable task);

   <T> TaskBuilder<T> createFromSupplier(ThrowingSupplier<T> supplier);

   TaskBuilder<Void> create(ContextThrowingRunnable task);

   <T> TaskBuilder<T> createFromSupplier(ContextThrowingSupplier<T> supplier);

   TaskBuilder<Void> create(String name, ThrowingRunnable task);

   <T> TaskBuilder<T> createFromSupplier(String name, ThrowingSupplier<T> supplier);

   TaskBuilder<Void> create(String name, ContextThrowingRunnable task);

   <T> TaskBuilder<T> createFromSupplier(String name, ContextThrowingSupplier<T> supplier);
}
