package com.bosch.ebike.diagnostic.common.common.concurrent.function;

import com.bosch.ebike.diagnostic.common.common.concurrent.TaskContext;

@FunctionalInterface
public interface ContextThrowingFunction<T, R> {
   R apply(TaskContext context, T value) throws Exception;
}
