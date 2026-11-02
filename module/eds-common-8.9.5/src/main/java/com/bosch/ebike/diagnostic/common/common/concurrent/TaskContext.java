package com.bosch.ebike.diagnostic.common.common.concurrent;

public interface TaskContext {
   void setProgress(int progress);

   void publish(Object value);
}
