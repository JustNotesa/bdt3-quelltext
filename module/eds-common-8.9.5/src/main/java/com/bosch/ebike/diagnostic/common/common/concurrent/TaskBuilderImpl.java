package com.bosch.ebike.diagnostic.common.common.concurrent;

import com.bosch.ebike.diagnostic.common.common.ThrowingFunction;
import com.bosch.ebike.diagnostic.common.common.ThrowingRunnable;
import com.bosch.ebike.diagnostic.common.common.concurrent.function.ContextThrowingConsumer;
import com.bosch.ebike.diagnostic.common.common.concurrent.function.ContextThrowingFunction;
import com.bosch.ebike.diagnostic.common.common.concurrent.function.ContextThrowingRunnable;
import com.bosch.ebike.diagnostic.common.common.concurrent.function.ContextThrowingSupplier;
import com.bosch.ebike.diagnostic.common.common.concurrent.function.ThrowingConsumer;
import com.bosch.ebike.diagnostic.common.common.concurrent.function.ThrowingSupplier;
import com.bosch.ebike.diagnostic.common.common.concurrent.support.CallbackExecutor;
import com.bosch.ebike.diagnostic.common.common.concurrent.support.TaskExecutor;
import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.IntConsumer;

public class TaskBuilderImpl<T> extends TaskStarterImpl<T> implements TaskBuilder<T> {
   public TaskBuilderImpl(
      TaskExecutor executor, CallbackExecutor callbackExecutor, CallbackExecutor uiCallbackExecutor, String taskName, ContextThrowingSupplier<T> callable
   ) {
      super(executor, callbackExecutor, uiCallbackExecutor, taskName, callable);
   }

   protected TaskBuilderImpl(TaskBuilderImpl<?> source, ContextThrowingSupplier<T> callable) {
      super(source, callable);
   }

   @Override
   public TaskBuilder<Void> background(ThrowingRunnable subTask) {
      return this.newTaskBuilder(subTask, TaskBuilderImpl::wrapRunnable, TaskBuilderImpl::combineRunnable);
   }

   @Override
   public TaskBuilder<Void> background(ContextThrowingRunnable subTask) {
      return this.newTaskBuilder(subTask, TaskBuilderImpl::wrapRunnable, TaskBuilderImpl::combineRunnable);
   }

   @Override
   public <R> TaskBuilder<R> backgroundCompute(ThrowingSupplier<R> subTask) {
      return this.newTaskBuilder(subTask, TaskBuilderImpl::wrapSupplier, TaskBuilderImpl::combineSupplier);
   }

   @Override
   public <R> TaskBuilder<R> backgroundCompute(ContextThrowingSupplier<R> subTask) {
      return this.newTaskBuilder(subTask, TaskBuilderImpl::wrapSupplier, TaskBuilderImpl::combineSupplier);
   }

   @Override
   public <R> TaskBuilder<R> backgroundMap(ThrowingFunction<T, R> subTask) {
      return this.newTaskBuilder(subTask, TaskBuilderImpl::wrapFunction, TaskBuilderImpl::combineFunction);
   }

   @Override
   public <R> TaskBuilder<R> backgroundMap(ContextThrowingFunction<T, R> subTask) {
      return this.newTaskBuilder(subTask, TaskBuilderImpl::wrapFunction, TaskBuilderImpl::combineFunction);
   }

   @Override
   public TaskBuilder<Void> backgroundAccept(ThrowingConsumer<T> subTask) {
      return this.newTaskBuilder(subTask, TaskBuilderImpl::wrapConsumer, TaskBuilderImpl::combineConsumer);
   }

   @Override
   public TaskBuilder<Void> backgroundAccept(ContextThrowingConsumer<T> subTask) {
      return this.newTaskBuilder(subTask, TaskBuilderImpl::wrapConsumer, TaskBuilderImpl::combineConsumer);
   }

   @Override
   public TaskBuilder<T> onStart(Runnable callback) {
      return (TaskBuilder<T>)super.onStart(callback);
   }

   @Override
   public TaskBuilder<T> onStartUI(Runnable callback) {
      return (TaskBuilder<T>)super.onStartUI(callback);
   }

   @Override
   public TaskBuilder<T> onDone(Runnable callback) {
      return (TaskBuilder<T>)super.onDone(callback);
   }

   @Override
   public TaskBuilder<T> onDoneUI(Runnable callback) {
      return (TaskBuilder<T>)super.onDoneUI(callback);
   }

   @Override
   public TaskBuilder<T> onFailure(Consumer<Throwable> callback) {
      return (TaskBuilder<T>)super.onFailure(callback);
   }

   @Override
   public TaskBuilder<T> onFailureUI(Consumer<Throwable> callback) {
      return (TaskBuilder<T>)super.onFailureUI(callback);
   }

   @Override
   public TaskBuilder<T> onCancel(Runnable callback) {
      return (TaskBuilder<T>)super.onCancel(callback);
   }

   @Override
   public TaskBuilder<T> onCancelUI(Runnable callback) {
      return (TaskBuilder<T>)super.onCancelUI(callback);
   }

   @Override
   public TaskBuilder<T> onProgress(IntConsumer callback) {
      return (TaskBuilder<T>)super.onProgress(callback);
   }

   @Override
   public TaskBuilder<T> onProgressUI(IntConsumer callback) {
      return (TaskBuilder<T>)super.onProgressUI(callback);
   }

   @Override
   public TaskBuilder<T> onPublish(Consumer<?> callback) {
      return (TaskBuilder<T>)super.onPublish(callback);
   }

   @Override
   public TaskBuilder<T> onPublishUI(Consumer<?> callback) {
      return (TaskBuilder<T>)super.onPublishUI(callback);
   }

   private <R, S> TaskBuilder<R> newTaskBuilder(
      S subTask,
      Function<S, ContextThrowingSupplier<R>> wrapSubTaskFunction,
      BiFunction<ContextThrowingSupplier<T>, S, ContextThrowingSupplier<R>> combineSubTaskFunction
   ) {
      Objects.requireNonNull(subTask);
      return this.getSupplier() == null
         ? new TaskBuilderImpl<>(this, wrapSubTaskFunction.apply(subTask))
         : new TaskBuilderImpl<>(this, combineSubTaskFunction.apply(this.getSupplier(), subTask));
   }

   private static ContextThrowingSupplier<Void> wrapRunnable(ThrowingRunnable subTask) {
      return taskContext -> {
         subTask.run();
         return null;
      };
   }

   private static <T> ContextThrowingSupplier<Void> combineRunnable(ContextThrowingSupplier<T> currentSubTask, ThrowingRunnable subTask) {
      return taskContext -> {
         currentSubTask.get(taskContext);
         subTask.run();
         return null;
      };
   }

   private static ContextThrowingSupplier<Void> wrapRunnable(ContextThrowingRunnable subTask) {
      return taskContext -> {
         subTask.run(taskContext);
         return null;
      };
   }

   private static <T> ContextThrowingSupplier<Void> combineRunnable(ContextThrowingSupplier<T> currentSubTask, ContextThrowingRunnable subTask) {
      return taskContext -> {
         currentSubTask.get(taskContext);
         subTask.run(taskContext);
         return null;
      };
   }

   private static <R> ContextThrowingSupplier<R> wrapSupplier(ThrowingSupplier<R> subTask) {
      return taskContext -> subTask.get();
   }

   private static <T, R> ContextThrowingSupplier<R> combineSupplier(ContextThrowingSupplier<T> currentSubTask, ThrowingSupplier<R> subTask) {
      return taskContext -> {
         currentSubTask.get(taskContext);
         return subTask.get();
      };
   }

   private static <R> ContextThrowingSupplier<R> wrapSupplier(ContextThrowingSupplier<R> subTask) {
      return subTask;
   }

   private static <T, R> ContextThrowingSupplier<R> combineSupplier(ContextThrowingSupplier<T> currentSubTask, ContextThrowingSupplier<R> subTask) {
      return taskContext -> {
         currentSubTask.get(taskContext);
         return subTask.get(taskContext);
      };
   }

   private static <T, R> ContextThrowingSupplier<R> wrapFunction(ThrowingFunction<T, R> subTask) {
      return taskContext -> subTask.apply(null);
   }

   private static <T, R> ContextThrowingSupplier<R> combineFunction(ContextThrowingSupplier<T> currentSubTask, ThrowingFunction<T, R> subTask) {
      return taskContext -> {
         T t = currentSubTask.get(taskContext);
         return subTask.apply(t);
      };
   }

   private static <T, R> ContextThrowingSupplier<R> wrapFunction(ContextThrowingFunction<T, R> subTask) {
      return taskContext -> subTask.apply(taskContext, null);
   }

   private static <T, R> ContextThrowingSupplier<R> combineFunction(ContextThrowingSupplier<T> currentSubTask, ContextThrowingFunction<T, R> subTask) {
      return taskContext -> {
         T t = currentSubTask.get(taskContext);
         return subTask.apply(taskContext, t);
      };
   }

   private static <T> ContextThrowingSupplier<Void> wrapConsumer(ThrowingConsumer<T> subTask) {
      return taskContext -> {
         subTask.accept(null);
         return null;
      };
   }

   private static <T> ContextThrowingSupplier<Void> combineConsumer(ContextThrowingSupplier<T> currentSubTask, ThrowingConsumer<T> subTask) {
      return taskContext -> {
         T t = currentSubTask.get(taskContext);
         subTask.accept(t);
         return null;
      };
   }

   private static <T> ContextThrowingSupplier<Void> wrapConsumer(ContextThrowingConsumer<T> subTask) {
      return taskContext -> {
         subTask.accept(taskContext, null);
         return null;
      };
   }

   private static <T> ContextThrowingSupplier<Void> combineConsumer(ContextThrowingSupplier<T> currentSubTask, ContextThrowingConsumer<T> subTask) {
      return taskContext -> {
         T t = currentSubTask.get(taskContext);
         subTask.accept(taskContext, t);
         return null;
      };
   }
}
