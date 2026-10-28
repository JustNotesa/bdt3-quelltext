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

   void awaitDone(long var1) throws InterruptedException, ExecutionException, TimeoutException;

   Task<T> onStart(Runnable var1);

   Task<T> onStartUI(Runnable var1);

   Task<T> onDone(Runnable var1);

   Task<T> onDoneUI(Runnable var1);

   Task<T> onDone(BiConsumer<T, Throwable> var1);

   Task<T> onDoneUI(BiConsumer<T, Throwable> var1);

   Task<T> onSuccess(Consumer<T> var1);

   Task<T> onSuccessUI(Consumer<T> var1);

   Task<T> onFailure(Consumer<Throwable> var1);

   Task<T> onFailureUI(Consumer<Throwable> var1);

   Task<T> onCancel(Runnable var1);

   Task<T> onCancelUI(Runnable var1);

   Task<T> onProgress(IntConsumer var1);

   Task<T> onProgressUI(IntConsumer var1);

   Task<T> onPublish(Consumer<?> var1);

   Task<T> onPublishUI(Consumer<?> var1);
}
