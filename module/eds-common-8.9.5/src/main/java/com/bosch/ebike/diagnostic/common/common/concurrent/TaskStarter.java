package com.bosch.ebike.diagnostic.common.common.concurrent;

public interface TaskStarter<T> extends TaskCallbackRegistry<T, TaskStarter<T>> {
   Task<T> execute();

   Task<T> executeWithDelay(long var1);

   Task<T> executeWithFixRate(long var1, long var3);
}
