package com.bosch.ebike.diagnostic.base.domain.obc.service.http;

import java.io.IOException;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.Buffer;
import okio.BufferedSink;
import okio.ForwardingSink;
import okio.Okio;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class ProgressRequestBody extends RequestBody {
   private final RequestBody requestBody;
   private final RequestProgress requestProgress;
   protected long totalBytesWritten = 0L;
   private BufferedSink progressListeningSink;

   public ProgressRequestBody(RequestBody requestBody, RequestProgress requestProgress) {
      this.requestBody = requestBody;
      this.requestProgress = requestProgress;
   }

   @Override
   public long contentLength() throws IOException {
      return this.requestBody.contentLength();
   }

   @Nullable
   @Override
   public MediaType contentType() {
      return this.requestBody.contentType();
   }

   @Override
   public void writeTo(@NotNull BufferedSink bufferedSink) throws IOException {
      BufferedSink sink = this.getProgressListeningSink(bufferedSink);
      this.requestBody.writeTo(sink);
      sink.flush();
   }

   private BufferedSink getProgressListeningSink(BufferedSink bufferedSink) {
      if (this.progressListeningSink == null) {
         this.progressListeningSink = Okio.buffer(
            new ForwardingSink(bufferedSink) {
               @Override
               public void write(@NotNull Buffer source, long byteCount) throws IOException {
                  super.write(source, byteCount);
                  ProgressRequestBody.this.totalBytesWritten += byteCount;
                  ProgressRequestBody.this.requestProgress
                     .onRequestProgress(ProgressRequestBody.this.totalBytesWritten, ProgressRequestBody.this.requestBody.contentLength(), false);
               }
            }
         );
      }

      return this.progressListeningSink;
   }
}
