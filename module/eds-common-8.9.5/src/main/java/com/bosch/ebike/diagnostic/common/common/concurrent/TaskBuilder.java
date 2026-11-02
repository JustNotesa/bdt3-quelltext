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

   TaskBuilder<Void> background(ContextThrowingRunnable subTask);

   default <R> TaskBuilder<R> backgroundCompute(ThrowingSupplier<R> subTask) {
      return this.backgroundCompute(taskContext -> subTask.get());
   }

   <R> TaskBuilder<R> backgroundCompute(ContextThrowingSupplier<R> subTask);

   default <R> TaskBuilder<R> backgroundMap(ThrowingFunction<T, R> subTask) {
      return this.backgroundMap((taskContext, t) -> subTask.apply(t));
   }

   <R> TaskBuilder<R> backgroundMap(ContextThrowingFunction<T, R> subTask);

   default TaskBuilder<Void> backgroundAccept(ThrowingConsumer<T> subTask) {
      return this.backgroundAccept((taskContext, t) -> subTask.accept(t));
   }

   TaskBuilder<Void> backgroundAccept(ContextThrowingConsumer<T> subTask);

   TaskBuilder<T> onStart(Runnable action);

   TaskBuilder<T> onStartUI(Runnable action);

   TaskBuilder<T> onDone(Runnable action);

   TaskBuilder<T> onDoneUI(Runnable action);

   TaskBuilder<T> onFailure(Consumer<Throwable> consumer);

   TaskBuilder<T> onFailureUI(Consumer<Throwable> consumer);

   TaskBuilder<T> onCancel(Runnable action);

   TaskBuilder<T> onCancelUI(Runnable action);

   TaskBuilder<T> onProgress(IntConsumer progressListener);

   TaskBuilder<T> onProgressUI(IntConsumer progressListener);

   TaskBuilder<T> onPublish(Consumer<?> publisher);

   TaskBuilder<T> onPublishUI(Consumer<?> publisher);
}
