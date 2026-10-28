package com.bosch.ebike.diagnostic.common.common.concurrent;

import com.bosch.ebike.diagnostic.common.common.concurrent.function.ContextThrowingSupplier;
import com.bosch.ebike.diagnostic.common.common.concurrent.support.CallbackExecutor;
import com.bosch.ebike.diagnostic.common.common.concurrent.support.CallbackRegistry;
import com.bosch.ebike.diagnostic.common.common.concurrent.support.ContextRegistry;
import com.bosch.ebike.diagnostic.common.common.concurrent.support.ExecutableTask;
import com.bosch.ebike.diagnostic.common.common.concurrent.support.TaskExecutor;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Future;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.IntConsumer;

public class TaskStarterImpl<T> implements TaskStarter<T> {
   private final TaskExecutor executor;
   private final CallbackExecutor callbackExecutor;
   private final CallbackExecutor uiCallbackExecutor;
   private final String taskName;
   private final ContextThrowingSupplier<T> supplier;
   private final List<Consumer<Task<T>>> callbackList;
   private boolean resultCallbackRegistered;

   public TaskStarterImpl(
      TaskExecutor executor, CallbackExecutor callbackExecutor, CallbackExecutor uiCallbackExecutor, String taskName, ContextThrowingSupplier<T> supplier
   ) {
      if (taskName != null && taskName.isBlank()) {
         throw new IllegalArgumentException("taskName is blank");
      }

      this.executor = executor;
      this.callbackExecutor = callbackExecutor;
      this.uiCallbackExecutor = uiCallbackExecutor;
      this.taskName = taskName;
      this.supplier = supplier;
      this.callbackList = new ArrayList<>();
   }

   protected TaskStarterImpl(TaskStarterImpl<?> source, ContextThrowingSupplier<T> supplier) {
      if (source.resultCallbackRegistered) {
         throw new IllegalStateException(
            "source.callbackList already has a \"onSuccess\" or \"onDone\" callback which receives the result of the task, couldn't change the type of the task"
         );
      }

      this.executor = source.executor;
      this.callbackExecutor = source.callbackExecutor;
      this.uiCallbackExecutor = source.uiCallbackExecutor;
      this.taskName = source.taskName;
      this.supplier = supplier;
      this.callbackList = this.castCallbackList(source.callbackList);
   }

   @Override
   public Task<T> execute() {
      return this.buildAndExecute(this.executor::execute);
   }

   @Override
   public Task<T> executeWithDelay(long initialDelay) {
      return this.buildAndExecute(task -> this.executor.executeWithDelay(task, initialDelay));
   }

   @Override
   public Task<T> executeWithFixRate(long initialDelay, long period) {
      return this.buildAndExecute(task -> (Future<T>)this.executor.executeWithFixRate(task, initialDelay, period));
   }

   public TaskStarter<T> onStart(Runnable callback) {
      this.callbackList.add(task -> task.onStart(callback));
      return this;
   }

   public TaskStarter<T> onStartUI(Runnable callback) {
      this.callbackList.add(task -> task.onStartUI(callback));
      return this;
   }

   public TaskStarter<T> onDone(Runnable callback) {
      this.callbackList.add(task -> task.onDone(callback));
      return this;
   }

   public TaskStarter<T> onDoneUI(Runnable callback) {
      this.callbackList.add(task -> task.onDoneUI(callback));
      return this;
   }

   public TaskStarter<T> onDone(BiConsumer<T, Throwable> callback) {
      this.callbackList.add(task -> task.onDone(callback));
      this.resultCallbackRegistered = true;
      return this;
   }

   public TaskStarter<T> onDoneUI(BiConsumer<T, Throwable> callback) {
      this.callbackList.add(task -> task.onDoneUI(callback));
      this.resultCallbackRegistered = true;
      return this;
   }

   public TaskStarter<T> onSuccess(Consumer<T> callback) {
      this.callbackList.add(task -> task.onSuccess(callback));
      this.resultCallbackRegistered = true;
      return this;
   }

   public TaskStarter<T> onSuccessUI(Consumer<T> callback) {
      this.callbackList.add(task -> task.onSuccessUI(callback));
      this.resultCallbackRegistered = true;
      return this;
   }

   public TaskStarter<T> onFailure(Consumer<Throwable> callback) {
      this.callbackList.add(task -> task.onFailure(callback));
      return this;
   }

   public TaskStarter<T> onFailureUI(Consumer<Throwable> callback) {
      this.callbackList.add(task -> task.onFailureUI(callback));
      return this;
   }

   public TaskStarter<T> onCancel(Runnable callback) {
      this.callbackList.add(task -> task.onCancel(callback));
      return this;
   }

   public TaskStarter<T> onCancelUI(Runnable callback) {
      this.callbackList.add(task -> task.onCancelUI(callback));
      return this;
   }

   public TaskStarter<T> onProgress(IntConsumer callback) {
      this.callbackList.add(task -> task.onProgress(callback));
      return this;
   }

   public TaskStarter<T> onProgressUI(IntConsumer callback) {
      this.callbackList.add(task -> task.onProgressUI(callback));
      return this;
   }

   public TaskStarter<T> onPublish(Consumer<?> callback) {
      this.callbackList.add(task -> task.onPublish(callback));
      return this;
   }

   public TaskStarter<T> onPublishUI(Consumer<?> callback) {
      this.callbackList.add(task -> task.onPublishUI(callback));
      return this;
   }

   protected ContextThrowingSupplier<T> getSupplier() {
      return this.supplier;
   }

   private Task<T> buildAndExecute(Function<ExecutableTask<T>, Future<T>> executionFunction) {
      ExecutableTask<T> task = this.build();
      Future<T> future = executionFunction.apply(task);
      task.setFuture(future);
      return task;
   }

   private ExecutableTask<T> build() {
      Objects.requireNonNull(this.supplier, "A task to execute is not specified. Use background methods before execution start.");
      CallbackRegistry callbackRegistry = new CallbackRegistry();
      ContextRegistry taskContextRegistry = new ContextRegistry();
      TaskImpl<T> task = new TaskImpl<>(this.taskName, this.supplier, callbackRegistry, taskContextRegistry, this.callbackExecutor, this.uiCallbackExecutor);
      this.callbackList.forEach(taskConsumer -> taskConsumer.accept(task));
      return task;
   }

   private List<Consumer<Task<T>>> castCallbackList(List<?> callbackList) {
      return (List<Consumer<Task<T>>>)callbackList;
   }
}
