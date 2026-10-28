package com.bosch.ebike.diagnostic.bdp.domain.service.manufacturelog;

import com.bosch.ebike.diagnostic.base.domain.obc.service.http.ProgressListener;
import java.util.function.Consumer;

public class ManufactureLogUploadProgressListener implements ProgressListener {
   private final Consumer<Double> delegate;

   public ManufactureLogUploadProgressListener(Consumer<Double> delegate) {
      this.delegate = delegate;
   }

   @Override
   public void onNewBytesTransferred(long bytesRead, long contentLength) {
      double progress = (double)bytesRead / contentLength;
      this.delegate.accept(progress);
   }
}
