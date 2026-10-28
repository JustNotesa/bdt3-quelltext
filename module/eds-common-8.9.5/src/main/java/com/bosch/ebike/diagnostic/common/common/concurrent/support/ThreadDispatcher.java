package com.bosch.ebike.diagnostic.common.common.concurrent.support;

import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import kotlin.Pair;

public class ThreadDispatcher<T> {
   protected Consumer<T> callback;
   private final CallbackExecutor executor;
   private final AtomicReference<Pair<Boolean, T>> dispatchedAndArgument = new AtomicReference<>(new Pair<>(false, null));

   public ThreadDispatcher(CallbackExecutor executor) {
      this.executor = executor;
   }

   public ThreadDispatcher(CallbackExecutor executor, Consumer<T> callback) {
      this(executor);
      this.callback = callback;
   }

   public boolean callOnThread(T arg) {
      if (!Boolean.TRUE.equals(this.dispatchedAndArgument.getAndSet(new Pair<>(true, arg)).getFirst())) {
         this.executor.execute(() -> this.callback.accept(this.dispatchedAndArgument.getAndSet(new Pair<>(false, null)).getSecond()));
         return true;
      } else {
         return false;
      }
   }

   public void setCallback(Consumer<T> uiCallback) {
      this.callback = uiCallback;
   }
}
