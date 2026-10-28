package com.bosch.ebike.diagnostic.base.domain.obc.service.http;

import java.util.function.DoubleConsumer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ProgressListenerImpl implements ProgressListener {
   protected static final Logger LOGGER = LoggerFactory.getLogger(ProgressListenerImpl.class);
   private final String prefix;
   private final DoubleConsumer onProgress;
   private boolean isFirstUpdate = true;

   public ProgressListenerImpl(String prefix, DoubleConsumer onProgress) {
      this.prefix = prefix;
      this.onProgress = onProgress;
   }

   @Override
   public void onNewBytesTransferred(long noBytesTransferred, long contentLength) {
      if (this.isFirstUpdate) {
         this.isFirstUpdate = false;
         LOGGER.debug("{}: first bytes transferred. content-length: {}", this.prefix, contentLength);
      }

      LOGGER.trace("{}: Number of bytes transferred so far {}", this.prefix, noBytesTransferred);
      if (contentLength > 0L) {
         double part = (double)noBytesTransferred / contentLength;
         LOGGER.debug("{}: {} parts have been transferred so far", this.prefix, part);
         this.onProgress.accept(part);
      }
   }
}
