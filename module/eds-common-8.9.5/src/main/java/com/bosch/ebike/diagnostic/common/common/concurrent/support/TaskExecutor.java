package com.bosch.ebike.diagnostic.common.common.concurrent.support;

import java.util.concurrent.Future;

public interface TaskExecutor {
   <T> Future<T> execute(ExecutableTask<T> task);

   <T> Future<T> executeWithDelay(ExecutableTask<T> task, long initialDelay);

   <T> Future<?> executeWithFixRate(ExecutableTask<T> task, long initialDelay, long period);
}
