package com.bosch.ebike.diagnostic.base.domain.obc.service.http;

import com.bosch.ebike.diagnostic.common.common.util.SubscribableProgress;
import java.io.IOException;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class RequestProgress implements Callback {
   private static final Logger LOGGER = LoggerFactory.getLogger(RequestProgress.class);
   private final SubscribableProgress subscribableProgress;
   private final String url;
   private Call uploadFileAsyncCall;

   public RequestProgress(SubscribableProgress subscribableProgress, String url) {
      this.subscribableProgress = subscribableProgress;
      this.url = url;
   }

   public void setUploadFileAsyncCall(Call uploadFileAsyncCall) {
      this.uploadFileAsyncCall = uploadFileAsyncCall;
   }

   public void onRequestProgress(long bytesWritten, long contentLength, boolean done) {
      LOGGER.debug("onRequestProgress: bytesWritten={} contentLength={} done={}", bytesWritten, contentLength, done);
      if (this.subscribableProgress.isAborted()) {
         LOGGER.debug("onRequestProgress: Aborted");
         if (this.uploadFileAsyncCall != null) {
            this.uploadFileAsyncCall.cancel();
         }
      } else if (bytesWritten != contentLength && !done) {
         this.subscribableProgress.setProgress((float)bytesWritten / (float)contentLength);
      } else {
         this.subscribableProgress.setProgress(1.0);
      }
   }

   public void handleResult(Boolean b) {
      if (Boolean.TRUE.equals(b)) {
         LOGGER.info("Upload successfull");
         this.subscribableProgress.setCompleted(true);
      } else {
         LOGGER.error("Error during upload of file!");
         this.subscribableProgress.abort();
      }
   }

   @Override
   public void onFailure(@NotNull Call call, @NotNull IOException e) {
      LOGGER.error("General error occurred when uploading {}: {}", this.url, e.getMessage(), e);
      this.handleResult(false);
   }

   @Override
   public void onResponse(@NotNull Call call, Response response) {
      boolean success = response.code() >= 200 && response.code() < 300;
      this.handleResult(success);
      if (!success && LOGGER.isErrorEnabled()) {
         LOGGER.error("Upload failed with error ({}): {}", response.code(), response.message());
      }
   }
}
