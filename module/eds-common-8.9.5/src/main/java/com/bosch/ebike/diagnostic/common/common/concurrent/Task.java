package com.bosch.ebike.diagnostic.common.common.concurrent;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.IntConsumer;

public interface Task<T> extends TaskCallbackRegistry<T, Task<T>> {
   String getName();

   int getProgress();

   boolean isStarted();

   boolean isDone();

   boolean isSuccess();

   boolean isFailure();

   boolean isCancelled();

   T getResult() throws InterruptedException, ExecutionException;

   Throwable getFailure() throws InterruptedException;

   void cancel();

   void cancelNow();

   void awaitDone(long timeoutMillis) throws InterruptedException, ExecutionException, TimeoutException;

   Task<T> onStart(Runnable action);

   Task<T> onStartUI(Runnable action);

   Task<T> onDone(Runnable action);

   Task<T> onDoneUI(Runnable action);

   Task<T> onDone(BiConsumer<T, Throwable> consumer);

   Task<T> onDoneUI(BiConsumer<T, Throwable> consumer);

   Task<T> onSuccess(Consumer<T> consumer);

   Task<T> onSuccessUI(Consumer<T> consumer);

   Task<T> onFailure(Consumer<Throwable> consumer);

   Task<T> onFailureUI(Consumer<Throwable> consumer);

   Task<T> onCancel(Runnable action);

   Task<T> onCancelUI(Runnable action);

   Task<T> onProgress(IntConsumer progressListener);

   Task<T> onProgressUI(IntConsumer progressListener);

   Task<T> onPublish(Consumer<?> publisher);

   Task<T> onPublishUI(Consumer<?> publisher);
}
