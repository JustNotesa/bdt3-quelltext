package com.bosch.ebike.diagnostic.common.common.concurrent.support;

import com.bosch.ebike.diagnostic.common.common.concurrent.Task;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;

public interface ExecutableTask<T> extends Task<T>, Callable<T> {
   void setFuture(Future<T> future);

   default T wrappedExceptionCall() {
      try {
         return this.call();
      } catch (RuntimeException e) {
         throw e;
      } catch (Exception e) {
         throw new TaskExecutionException(e);
      }
   }
}
