package com.bosch.ebike.diagnostic.communication.bike3.lbtp.impl;

import kotlin.Metadata;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e\u00a8\u0006\u000f",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/EResourcePullStatus;",
         "",
         "errorneous",
         "",
         "(Ljava/lang/String;IZ)V",
         "getErrorneous",
         "()Z",
         "Waiting",
         "PullReceived",
         "ResourceOpened",
         "SendingResource",
         "SendComplete",
         "ResourceNotFound",
         "ErrorInSend",
         "OtherError",
         "eds-communication-bike3"
   }
)
public enum EResourcePullStatus {
   Waiting(false),
   PullReceived(false),
   ResourceOpened(false),
   SendingResource(false),
   SendComplete(false),
   ResourceNotFound(true),
   ErrorInSend(true),
   OtherError(true);

   private final boolean errorneous;
   private static final EResourcePullStatus[] $VALUES = $values();

   EResourcePullStatus(boolean errorneous) {
      this.errorneous = errorneous;
   }

   public final boolean getErrorneous() {
      return this.errorneous;
   }

   private static final EResourcePullStatus[] $values() {
      return new EResourcePullStatus[]{Waiting, PullReceived, ResourceOpened, SendingResource, SendComplete, ResourceNotFound, ErrorInSend, OtherError};
   }
}
