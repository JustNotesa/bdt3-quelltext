package com.bosch.ebike.diagnostic.common.common.concurrent.function;

import com.bosch.ebike.diagnostic.common.common.concurrent.TaskContext;

@FunctionalInterface
public interface ContextThrowingRunnable {
   void run(TaskContext context) throws Exception;
}
