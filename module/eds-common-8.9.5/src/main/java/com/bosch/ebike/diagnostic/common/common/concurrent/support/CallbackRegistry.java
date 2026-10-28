package com.bosch.ebike.diagnostic.common.common.concurrent.support;

import java.util.ArrayList;
import java.util.Deque;
import java.util.EnumMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

public class CallbackRegistry {
   private final Map<TaskState, List<Runnable>> callbackMap = new EnumMap<>(TaskState.class);
   private final Deque<Runnable> callbackQueue = new LinkedList<>();
   private boolean running;

   public synchronized void addCallback(TaskState state, boolean fireCallback, Runnable callback) {
      List<Runnable> callbacks = this.callbackMap.computeIfAbsent(state, s -> new ArrayList<>());
      callbacks.add(callback);
      if (fireCallback) {
         this.callbackQueue.addLast(callback);
         this.executeIfNecessary();
      }
   }

   public synchronized void fireCallbacks(TaskState state) {
      List<Runnable> callbacks = this.callbackMap.get(state);
      if (callbacks != null) {
         this.callbackQueue.addAll(callbacks);
         this.executeIfNecessary();
      }
   }

   public void executeNextCallback() {
      Runnable callback = this.pollNextCallback();
      if (callback != null) {
         callback.run();
      }
   }

   private synchronized Runnable pollNextCallback() {
      Runnable callback = this.callbackQueue.poll();
      this.running = callback != null;
      return callback;
   }

   private void executeIfNecessary() {
      if (!this.running) {
         this.executeNextCallback();
      }
   }
}
