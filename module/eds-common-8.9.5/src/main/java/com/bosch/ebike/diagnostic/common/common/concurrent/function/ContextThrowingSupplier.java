package com.bosch.ebike.diagnostic.common.common.concurrent.function;

import com.bosch.ebike.diagnostic.common.common.concurrent.TaskContext;

@FunctionalInterface
public interface ContextThrowingSupplier<T> {
   T get(TaskContext context) throws Exception;
}
