package com.bosch.ebike.diagnostic.common.common.concurrent;

import com.bosch.ebike.diagnostic.common.common.ThrowingFunction;
import com.bosch.ebike.diagnostic.common.common.ThrowingRunnable;
import com.bosch.ebike.diagnostic.common.common.concurrent.function.ContextThrowingConsumer;
import com.bosch.ebike.diagnostic.common.common.concurrent.function.ContextThrowingFunction;
import com.bosch.ebike.diagnostic.common.common.concurrent.function.ContextThrowingRunnable;
import com.bosch.ebike.diagnostic.common.common.concurrent.function.ContextThrowingSupplier;
import com.bosch.ebike.diagnostic.common.common.concurrent.function.ThrowingConsumer;
import com.bosch.ebike.diagnostic.common.common.concurrent.function.ThrowingSupplier;
import java.util.function.Consumer;
import java.util.function.IntConsumer;

public interface TaskBuilder<T> extends TaskStarter<T> {
   default TaskBuilder<Void> background(ThrowingRunnable subTask) {
      return this.background(taskContext -> subTask.run());
   }

   TaskBuilder<Void> background(ContextThrowingRunnable var1);

   default <R> TaskBuilder<R> backgroundCompute(ThrowingSupplier<R> subTask) {
      return this.backgroundCompute(taskContext -> subTask.get());
   }

   <R> TaskBuilder<R> backgroundCompute(ContextThrowingSupplier<R> var1);

   default <R> TaskBuilder<R> backgroundMap(ThrowingFunction<T, R> subTask) {
      return this.backgroundMap((taskContext, t) -> subTask.apply(t));
   }

   <R> TaskBuilder<R> backgroundMap(ContextThrowingFunction<T, R> var1);

   default TaskBuilder<Void> backgroundAccept(ThrowingConsumer<T> subTask) {
      return this.backgroundAccept((taskContext, t) -> subTask.accept(t));
   }

   TaskBuilder<Void> backgroundAccept(ContextThrowingConsumer<T> var1);

   TaskBuilder<T> onStart(Runnable var1);

   TaskBuilder<T> onStartUI(Runnable var1);

   TaskBuilder<T> onDone(Runnable var1);

   TaskBuilder<T> onDoneUI(Runnable var1);

   TaskBuilder<T> onFailure(Consumer<Throwable> var1);

   TaskBuilder<T> onFailureUI(Consumer<Throwable> var1);

   TaskBuilder<T> onCancel(Runnable var1);

   TaskBuilder<T> onCancelUI(Runnable var1);

   TaskBuilder<T> onProgress(IntConsumer var1);

   TaskBuilder<T> onProgressUI(IntConsumer var1);

   TaskBuilder<T> onPublish(Consumer<?> var1);

   TaskBuilder<T> onPublishUI(Consumer<?> var1);
}
