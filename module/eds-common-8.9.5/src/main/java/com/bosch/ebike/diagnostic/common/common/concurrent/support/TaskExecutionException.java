package com.bosch.ebike.diagnostic.common.common.concurrent.support;

public class TaskExecutionException extends RuntimeException {
   private static final long serialVersionUID = 9108073073960738059L;

   public TaskExecutionException(Exception cause) {
      super(cause);
   }

   public Exception getOriginalException() {
      return (Exception)this.getCause();
   }
}
