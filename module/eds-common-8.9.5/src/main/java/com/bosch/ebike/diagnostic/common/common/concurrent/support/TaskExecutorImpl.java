package com.bosch.ebike.diagnostic.common.common.concurrent.support;

import com.google.inject.Inject;
import com.google.inject.Singleton;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

@Singleton
public class TaskExecutorImpl implements TaskExecutor, CallbackExecutor {
   private final ScheduledExecutorService service;

   @Inject
   public TaskExecutorImpl(ScheduledExecutorService service) {
      this.service = service;
   }

   @Override
   public void execute(Runnable runnable) {
      this.service.execute(runnable);
   }

   @Override
   public <T> Future<T> execute(ExecutableTask<T> task) {
      return this.service.submit(task);
   }

   @Override
   public <T> Future<T> executeWithDelay(ExecutableTask<T> task, long initialDelay) {
      return this.service.schedule(task, initialDelay, TimeUnit.MILLISECONDS);
   }

   @Override
   public <T> Future<?> executeWithFixRate(ExecutableTask<T> task, long initialDelay, long period) {
      return this.service.scheduleAtFixedRate(task::wrappedExceptionCall, initialDelay, period, TimeUnit.MILLISECONDS);
   }
}
