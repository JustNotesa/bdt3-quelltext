package com.bosch.ebike.diagnostic.common.common.concurrent.function;

import com.bosch.ebike.diagnostic.common.common.concurrent.TaskContext;

@FunctionalInterface
public interface ContextThrowingConsumer<T> {
   void accept(TaskContext context, T value) throws Exception;
}
