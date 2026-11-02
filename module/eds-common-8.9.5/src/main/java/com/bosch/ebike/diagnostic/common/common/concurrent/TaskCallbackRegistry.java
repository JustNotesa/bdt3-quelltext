package com.bosch.ebike.diagnostic.common.common.concurrent;

import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.IntConsumer;

public interface TaskCallbackRegistry<T, R extends TaskCallbackRegistry<T, R>> {
   R onStart(Runnable action);

   R onStartUI(Runnable action);

   R onDone(Runnable action);

   R onDoneUI(Runnable action);

   R onDone(BiConsumer<T, Throwable> consumer);

   R onDoneUI(BiConsumer<T, Throwable> consumer);

   R onSuccess(Consumer<T> consumer);

   R onSuccessUI(Consumer<T> consumer);

   R onFailure(Consumer<Throwable> consumer);

   R onFailureUI(Consumer<Throwable> consumer);

   R onCancel(Runnable action);

   R onCancelUI(Runnable action);

   R onProgress(IntConsumer progressListener);

   R onProgressUI(IntConsumer progressListener);

   R onPublish(Consumer<?> publisher);

   R onPublishUI(Consumer<?> publisher);
}
