package com.bosch.ebike.diagnostic.common.common.concurrent;

import com.bosch.ebike.diagnostic.common.common.ThrowingRunnable;
import com.bosch.ebike.diagnostic.common.common.concurrent.function.ContextThrowingRunnable;
import com.bosch.ebike.diagnostic.common.common.concurrent.function.ContextThrowingSupplier;
import com.bosch.ebike.diagnostic.common.common.concurrent.function.ThrowingSupplier;
import com.bosch.ebike.diagnostic.common.common.concurrent.support.CallbackExecutor;
import com.bosch.ebike.diagnostic.common.common.concurrent.support.TaskExecutor;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import com.google.inject.name.Named;

@Singleton
public class TaskFactoryImpl implements TaskFactory {
   private final TaskExecutor executor;
   private final CallbackExecutor callbackExecutor;
   private final CallbackExecutor uiCallbackExecutor;

   @Inject
   public TaskFactoryImpl(
      TaskExecutor executor, @Named("callbackExecutor") CallbackExecutor callbackExecutor, @Named("uiCallbackExecutor") CallbackExecutor uiCallbackExecutor
   ) {
      this.executor = executor;
      this.callbackExecutor = callbackExecutor;
      this.uiCallbackExecutor = uiCallbackExecutor;
   }

   @Override
   public TaskBuilder<Void> create() {
      return this.createFromSupplier(null, (ContextThrowingSupplier<Void>)null);
   }

   @Override
   public TaskBuilder<Void> create(String taskName) {
      return this.createFromSupplier(taskName, (ContextThrowingSupplier<Void>)null);
   }

   @Override
   public TaskBuilder<Void> create(ThrowingRunnable subTask) {
      return this.create(null, subTask);
   }

   @Override
   public <T> TaskBuilder<T> createFromSupplier(ThrowingSupplier<T> subTask) {
      return this.createFromSupplier(null, subTask);
   }

   @Override
   public TaskBuilder<Void> create(ContextThrowingRunnable subTask) {
      return this.create(null, subTask);
   }

   @Override
   public <T> TaskBuilder<T> createFromSupplier(ContextThrowingSupplier<T> subTask) {
      return this.createFromSupplier(null, subTask);
   }

   @Override
   public TaskBuilder<Void> create(String taskName, ThrowingRunnable subTask) {
      return this.createFromSupplier(taskName, taskContext -> {
         subTask.run();
         return null;
      });
   }

   @Override
   public <T> TaskBuilder<T> createFromSupplier(String taskName, ThrowingSupplier<T> subTask) {
      return this.createFromSupplier(taskName, taskContext -> subTask.get());
   }

   @Override
   public TaskBuilder<Void> create(String taskName, ContextThrowingRunnable subTask) {
      return this.createFromSupplier(taskName, taskContext -> {
         subTask.run(taskContext);
         return null;
      });
   }

   @Override
   public <T> TaskBuilder<T> createFromSupplier(String taskName, ContextThrowingSupplier<T> subTask) {
      return new TaskBuilderImpl<>(this.executor, this.callbackExecutor, this.uiCallbackExecutor, taskName, subTask);
   }
}
