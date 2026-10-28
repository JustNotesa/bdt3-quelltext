package com.bosch.ebike.diagnostic.common.common.concurrent;

import com.bosch.ebike.diagnostic.common.common.concurrent.function.ContextThrowingSupplier;
import com.bosch.ebike.diagnostic.common.common.concurrent.support.CallbackExecutor;
import com.bosch.ebike.diagnostic.common.common.concurrent.support.CallbackRegistry;
import com.bosch.ebike.diagnostic.common.common.concurrent.support.ContextRegistry;
import com.bosch.ebike.diagnostic.common.common.concurrent.support.ExecutableTask;
import com.bosch.ebike.diagnostic.common.common.concurrent.support.TaskExecutionException;
import com.bosch.ebike.diagnostic.common.common.concurrent.support.TaskState;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.IntConsumer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TaskImpl<T> implements ExecutableTask<T>, TaskContext {
   private static final Logger LOGGER = LoggerFactory.getLogger(TaskImpl.class);
   private final String name;
   private final ContextThrowingSupplier<T> supplier;
   private final CallbackRegistry callbackRegistry;
   private final ContextRegistry contextRegistry;
   private final CallbackExecutor callbackExecutor;
   private final CallbackExecutor uiCallbackExecutor;
   private final Set<TaskState> states;
   private final AtomicReference<T> result;
   private final AtomicReference<Throwable> throwable;
   private Future<T> future;

   public TaskImpl(
      String name,
      ContextThrowingSupplier<T> supplier,
      CallbackRegistry callbackRegistry,
      ContextRegistry contextRegistry,
      CallbackExecutor callbackExecutor,
      CallbackExecutor uiCallbackExecutor
   ) {
      this.name = name;
      this.supplier = supplier;
      this.callbackRegistry = callbackRegistry;
      this.contextRegistry = contextRegistry;
      this.callbackExecutor = callbackExecutor;
      this.uiCallbackExecutor = uiCallbackExecutor;
      this.states = Collections.synchronizedSet(EnumSet.noneOf(TaskState.class));
      this.result = new AtomicReference<>();
      this.throwable = new AtomicReference<>();
   }

   @Override
   public void setFuture(Future<T> future) {
      this.future = future;
   }

   @Override
   public T call() throws Exception {
      Thread currentThread = Thread.currentThread();
      String currentThreadName = currentThread.getName();

      try {
         if (this.name != null) {
            currentThread.setName(currentThreadName + "/" + this.name);
         }

         this.states.clear();
         this.switchState(TaskState.START);
         T t = this.supplier.get(this);
         this.result.set(t);
         this.switchState(TaskState.SUCCESS);
         return t;
      } catch (Exception e) {
         this.throwable.set(e);
         this.switchState(TaskState.FAILURE);
         throw e;
      } finally {
         this.switchState(TaskState.DONE);
         if (this.name != null) {
            currentThread.setName(currentThreadName);
         }
      }
   }

   @Override
   public String getName() {
      return this.name;
   }

   @Override
   public boolean isStarted() {
      return this.states.contains(TaskState.START);
   }

   @Override
   public boolean isDone() {
      return this.states.contains(TaskState.DONE);
   }

   @Override
   public boolean isSuccess() {
      return this.states.contains(TaskState.SUCCESS);
   }

   @Override
   public boolean isFailure() {
      return this.states.contains(TaskState.FAILURE);
   }

   @Override
   public boolean isCancelled() {
      return this.states.contains(TaskState.CANCEL);
   }

   @Override
   public T getResult() throws InterruptedException, ExecutionException {
      try {
         return this.future.get();
      } catch (ExecutionException e) {
         throw this.unwrapException(e);
      }
   }

   @Override
   public Throwable getFailure() throws InterruptedException {
      try {
         this.future.get();
         return null;
      } catch (ExecutionException e) {
         return this.unwrapException(e).getCause();
      }
   }

   @Override
   public void cancel() {
      this.cancel(false);
   }

   @Override
   public void cancelNow() {
      this.cancel(true);
   }

   @Override
   public void awaitDone(long timeout) throws InterruptedException, ExecutionException, TimeoutException {
      try {
         this.future.get(timeout, TimeUnit.MILLISECONDS);
      } catch (ExecutionException e) {
         ExecutionException ex = this.unwrapException(e);
         throw ex;
      }
   }

   @Override
   public Task<T> onStart(Runnable callback) {
      Objects.requireNonNull(callback);
      return this.addCallback(TaskState.START, this.callbackExecutor, callback, this.states.contains(TaskState.START));
   }

   @Override
   public Task<T> onStartUI(Runnable callback) {
      Objects.requireNonNull(callback);
      return this.addCallback(TaskState.START, this.uiCallbackExecutor, callback, this.states.contains(TaskState.START));
   }

   @Override
   public Task<T> onDone(Runnable callback) {
      Objects.requireNonNull(callback);
      return this.addCallback(TaskState.DONE, this.callbackExecutor, callback, this.states.contains(TaskState.DONE));
   }

   @Override
   public Task<T> onDoneUI(Runnable callback) {
      Objects.requireNonNull(callback);
      return this.addCallback(TaskState.DONE, this.uiCallbackExecutor, callback, this.states.contains(TaskState.DONE));
   }

   @Override
   public Task<T> onDone(BiConsumer<T, Throwable> callback) {
      Objects.requireNonNull(callback);
      return this.addCallback(TaskState.DONE, this.callbackExecutor, () -> this.callDoneCallback(callback), this.states.contains(TaskState.DONE));
   }

   @Override
   public Task<T> onDoneUI(BiConsumer<T, Throwable> callback) {
      Objects.requireNonNull(callback);
      return this.addCallback(TaskState.DONE, this.uiCallbackExecutor, () -> this.callDoneCallback(callback), this.states.contains(TaskState.DONE));
   }

   @Override
   public Task<T> onSuccess(Consumer<T> callback) {
      Objects.requireNonNull(callback);
      return this.addCallback(TaskState.SUCCESS, this.callbackExecutor, () -> callback.accept(this.result.get()), this.states.contains(TaskState.SUCCESS));
   }

   @Override
   public Task<T> onSuccessUI(Consumer<T> callback) {
      Objects.requireNonNull(callback);
      return this.addCallback(TaskState.SUCCESS, this.uiCallbackExecutor, () -> callback.accept(this.result.get()), this.states.contains(TaskState.SUCCESS));
   }

   @Override
   public Task<T> onFailure(Consumer<Throwable> callback) {
      Objects.requireNonNull(callback);
      return this.addCallback(
         TaskState.FAILURE, this.callbackExecutor, () -> callback.accept((T)((Throwable)this.throwable.get())), this.states.contains(TaskState.FAILURE)
      );
   }

   @Override
   public Task<T> onFailureUI(Consumer<Throwable> callback) {
      Objects.requireNonNull(callback);
      return this.addCallback(
         TaskState.FAILURE, this.uiCallbackExecutor, () -> callback.accept((T)((Throwable)this.throwable.get())), this.states.contains(TaskState.FAILURE)
      );
   }

   @Override
   public Task<T> onCancel(Runnable callback) {
      Objects.requireNonNull(callback);
      return this.addCallback(TaskState.CANCEL, this.callbackExecutor, callback, this.states.contains(TaskState.CANCEL));
   }

   @Override
   public Task<T> onCancelUI(Runnable callback) {
      Objects.requireNonNull(callback);
      return this.addCallback(TaskState.CANCEL, this.uiCallbackExecutor, callback, this.states.contains(TaskState.CANCEL));
   }

   @Override
   public Task<T> onProgress(IntConsumer callback) {
      Objects.requireNonNull(callback);
      return this.addCallback(
         TaskState.PROGRESS,
         this.callbackExecutor,
         () -> callback.accept(this.contextRegistry.getProgressAndResetUpdated()),
         this.contextRegistry.hasProgress()
      );
   }

   @Override
   public Task<T> onProgressUI(IntConsumer callback) {
      Objects.requireNonNull(callback);
      return this.addCallback(
         TaskState.PROGRESS,
         this.uiCallbackExecutor,
         () -> callback.accept(this.contextRegistry.getProgressAndResetUpdated()),
         this.contextRegistry.hasProgress()
      );
   }

   @Override
   public Task<T> onPublish(Consumer<?> callback) {
      Objects.requireNonNull(callback);
      return this.addCallback(TaskState.PUBLISH, this.callbackExecutor, () -> callback.accept(this.contextRegistry.poll()), this.contextRegistry.hasPublished());
   }

   @Override
   public Task<T> onPublishUI(Consumer<?> callback) {
      Objects.requireNonNull(callback);
      return this.addCallback(
         TaskState.PUBLISH, this.uiCallbackExecutor, () -> callback.accept(this.contextRegistry.poll()), this.contextRegistry.hasPublished()
      );
   }

   @Override
   public int getProgress() {
      return this.contextRegistry.getProgress();
   }

   @Override
   public void setProgress(int progress) {
      if (this.contextRegistry.setProgressAndSetUpdated(progress)) {
         this.callbackRegistry.fireCallbacks(TaskState.PROGRESS);
      }
   }

   @Override
   public void publish(Object p) {
      this.contextRegistry.publish(p);
      this.callbackRegistry.fireCallbacks(TaskState.PUBLISH);
   }

   private Task<T> addCallback(TaskState state, CallbackExecutor executor, Runnable callback, boolean fireCallback) {
      this.callbackRegistry.addCallback(state, fireCallback, () -> executor.execute(() -> this.executeCallback(callback)));
      return this;
   }

   private void cancel(boolean mayInterruptIfRunning) {
      this.switchState(TaskState.CANCEL);
      this.future.cancel(mayInterruptIfRunning);
   }

   private void switchState(TaskState state) {
      if (this.states.add(state)) {
         this.callbackRegistry.fireCallbacks(state);
      }
   }

   private ExecutionException unwrapException(ExecutionException e) {
      if (e.getCause() instanceof TaskExecutionException) {
         TaskExecutionException wrapper = (TaskExecutionException)e.getCause();
         return new ExecutionException(wrapper.getOriginalException());
      } else {
         return e;
      }
   }

   private void callDoneCallback(BiConsumer<T, Throwable> callback) {
      try {
         callback.accept(this.result.get(), this.throwable.get());
      } catch (NullPointerException e) {
         if (e.getStackTrace().length <= 0 || !this.getClass().getName().equals(e.getStackTrace()[0].getClassName())) {
            throw e;
         }

         LOGGER.error(
            "Invalid signature of the onDone callback: primitive type is used as a parameter. The callback will be skipped. See documentation of the callback registration method for more details., callback={}",
            callback
         );
      }
   }

   private void executeCallback(Runnable runnable) {
      Thread currentThread = Thread.currentThread();
      String currentThreadName = currentThread.getName();

      try {
         if (this.name != null) {
            currentThread.setName(currentThreadName + "/" + this.name + "-callback");
         }

         runnable.run();
      } catch (RuntimeException e) {
         LOGGER.error("Failed to execute a callback, skipping.", e);
      } finally {
         if (this.name != null) {
            currentThread.setName(currentThreadName);
         }

         this.callbackRegistry.executeNextCallback();
      }
   }
}
