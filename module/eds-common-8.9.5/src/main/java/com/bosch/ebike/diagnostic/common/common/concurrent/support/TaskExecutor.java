package com.bosch.ebike.diagnostic.common.common.concurrent.support;

import java.util.concurrent.Future;

public interface TaskExecutor {
   <T> Future<T> execute(ExecutableTask<T> var1);

   <T> Future<T> executeWithDelay(ExecutableTask<T> var1, long var2);

   <T> Future<?> executeWithFixRate(ExecutableTask<T> var1, long var2, long var4);
}
