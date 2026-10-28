package com.bosch.ebike.diagnostic.base.domain.framework.util;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;
import kotlin.Pair;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class WatchableActionRunner {
   private static final Logger LOGGER = LoggerFactory.getLogger(WatchableActionRunner.class);
   protected List<Pair<Runnable, Runnable>> callbacks = new ArrayList<>();

   public void registerActionCallbacks(Runnable before, Runnable after) {
      this.callbacks.add(new Pair<>(before, after));
   }

   public synchronized <T> T executeAction(Supplier<T> action) {
      ArrayList<Pair<Runnable, Runnable>> beforesThatWereRun = new ArrayList<>();
      ArrayList<Exception> exceptions = new ArrayList<>();

      try {
         this.callbacks.forEach(cs -> {
            beforesThatWereRun.add((Pair<Runnable, Runnable>)cs);
            cs.getFirst().run();
         });
         return action.get();
      } catch (Exception e) {
         LOGGER.error("Error executing action", e);
         exceptions.add(e);
      } finally {
         beforesThatWereRun.forEach(cs -> {
            try {
               cs.getSecond().run();
            } catch (Exception e) {
               LOGGER.error("Error executing cleanup", e);
               exceptions.add(e);
            }
         });
      }

      if (!exceptions.isEmpty()) {
         throw ComposedException.getIfNotNull(exceptions);
      } else {
         return null;
      }
   }

   private Supplier<Void> runnableToSupplier(Runnable runnable) {
      return () -> {
         runnable.run();
         return null;
      };
   }

   protected void executeAction(Runnable action) {
      this.executeAction(this.runnableToSupplier(action));
   }
}
