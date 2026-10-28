package com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent;

import com.bosch.ebike.diagnostic.common.common.concurrent.support.CallbackExecutor;
import java.util.concurrent.CountDownLatch;
import java.util.function.Supplier;
import javafx.application.Platform;
import javax.inject.Singleton;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
public class JavaFXUIThreadCallbackExecutor implements CallbackExecutor, UIExecutor, UISupplierExecutor {
   private static final Logger LOGGER = LoggerFactory.getLogger(JavaFXUIThreadCallbackExecutor.class);

   @Override
   public void execute(Runnable callback) {
      if (Platform.isFxApplicationThread()) {
         callback.run();
      } else {
         Platform.runLater(callback);
      }
   }

   @Override
   public <T> T runSupplierAndWait(Supplier<T> supplier) {
      JavaFXUIThreadCallbackExecutor.SupplierRunnable<T> supplierRunnable = new JavaFXUIThreadCallbackExecutor.SupplierRunnable<>(supplier);
      return supplierRunnable.get();
   }

   private static class SupplierRunnable<T> implements Supplier<T>, Runnable {
      private final Supplier<T> supplier;
      private T result;
      private final CountDownLatch latch = new CountDownLatch(1);

      SupplierRunnable(Supplier<T> supplier) {
         this.supplier = supplier;
      }

      @Override
      public void run() {
         if (Platform.isFxApplicationThread()) {
            this.computeResult();
         } else {
            Platform.runLater(this);
         }
      }

      @Override
      public T get() {
         if (!this.hasResult()) {
            if (Platform.isFxApplicationThread()) {
               this.computeResult();
            } else {
               Platform.runLater(this);

               try {
                  this.latch.await();
               } catch (InterruptedException e) {
                  JavaFXUIThreadCallbackExecutor.LOGGER.error("waiting for UI thread to finish execution of supplier was interrupted.", e);
                  this.result = null;
                  Thread.currentThread().interrupt();
               }
            }
         }

         return this.result;
      }

      private boolean hasResult() {
         return this.latch.getCount() == 0L;
      }

      private void computeResult() {
         this.result = this.supplier.get();
         this.latch.countDown();
      }
   }
}
