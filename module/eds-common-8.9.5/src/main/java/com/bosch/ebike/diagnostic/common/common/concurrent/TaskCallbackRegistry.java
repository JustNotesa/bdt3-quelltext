package com.bosch.ebike.diagnostic.common.common.concurrent;

import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.IntConsumer;

public interface TaskCallbackRegistry<T, R extends TaskCallbackRegistry<T, R>> {
   R onStart(Runnable var1);

   R onStartUI(Runnable var1);

   R onDone(Runnable var1);

   R onDoneUI(Runnable var1);

   R onDone(BiConsumer<T, Throwable> var1);

   R onDoneUI(BiConsumer<T, Throwable> var1);

   R onSuccess(Consumer<T> var1);

   R onSuccessUI(Consumer<T> var1);

   R onFailure(Consumer<Throwable> var1);

   R onFailureUI(Consumer<Throwable> var1);

   R onCancel(Runnable var1);

   R onCancelUI(Runnable var1);

   R onProgress(IntConsumer var1);

   R onProgressUI(IntConsumer var1);

   R onPublish(Consumer<?> var1);

   R onPublishUI(Consumer<?> var1);
}
