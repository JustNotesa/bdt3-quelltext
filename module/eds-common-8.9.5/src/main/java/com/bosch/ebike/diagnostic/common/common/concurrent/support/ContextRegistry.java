package com.bosch.ebike.diagnostic.common.common.concurrent.support;

import java.util.Deque;
import java.util.LinkedList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

public class ContextRegistry {
   private final AtomicInteger progress = new AtomicInteger();
   private final AtomicBoolean progressUpdated = new AtomicBoolean();
   private final Deque<Object> publishedQueue = new LinkedList<>();

   public boolean hasProgress() {
      return this.progress.get() != 0;
   }

   public int getProgress() {
      return this.progress.get();
   }

   public int getProgressAndResetUpdated() {
      this.progressUpdated.set(false);
      return this.progress.get();
   }

   public boolean setProgressAndSetUpdated(int value) {
      this.progress.set(value);
      return this.progressUpdated.compareAndSet(false, true);
   }

   public synchronized boolean hasPublished() {
      return !this.publishedQueue.isEmpty();
   }

   public synchronized void publish(Object o) {
      this.publishedQueue.add(o);
   }

   public synchronized <P> P poll() {
      return (P)this.publishedQueue.poll();
   }
}
