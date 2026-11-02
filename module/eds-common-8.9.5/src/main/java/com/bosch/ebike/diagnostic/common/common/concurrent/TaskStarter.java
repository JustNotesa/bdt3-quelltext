package com.bosch.ebike.diagnostic.common.common.concurrent;

public interface TaskStarter<T> extends TaskCallbackRegistry<T, TaskStarter<T>> {
   Task<T> execute();

   Task<T> executeWithDelay(long initialDelay);

   Task<T> executeWithFixRate(long initialDelay, long period);
}
