package com.bosch.ebike.diagnostic.common.bus;

import com.google.inject.Provider;
import com.google.inject.Singleton;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Singleton
public class BusProvider implements Provider<Bus> {
   private final ExecutorService executor;
   private Bus instance = null;

   public BusProvider() {
      this(Executors.newCachedThreadPool());
   }

   public BusProvider(ExecutorService executor) {
      this.executor = executor;
   }

   public Bus get() {
      if (this.instance == null) {
         this.instance = new Bus(this.executor);
      }

      return this.instance;
   }
}
