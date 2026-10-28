package com.bosch.ebike.diagnostic.common.common.concurrent.function;

import com.bosch.ebike.diagnostic.common.common.concurrent.TaskContext;

@FunctionalInterface
public interface ContextThrowingFunction<T, R> {
   R apply(TaskContext var1, T var2) throws Exception;
}
