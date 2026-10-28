package com.bosch.ebike.diagnostic.communication.bike3.lbtp.impl;

import kotlin.Metadata;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n\u00a8\u0006\u000b",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpState;",
         "",
         "(Ljava/lang/String;I)V",
         "Idle",
         "PushReceived",
         "ReceivePayload",
         "PullReceived",
         "SendPayload",
         "SendComplete",
         "WaitForComplete",
         "ErrorOccurred",
         "eds-communication-bike3"
   }
)
public enum LbtpState {
   Idle,
   PushReceived,
   ReceivePayload,
   PullReceived,
   SendPayload,
   SendComplete,
   WaitForComplete,
   ErrorOccurred;

   private static final LbtpState[] $VALUES = $values();

   private static final LbtpState[] $values() {
      return new LbtpState[]{Idle, PushReceived, ReceivePayload, PullReceived, SendPayload, SendComplete, WaitForComplete, ErrorOccurred};
   }
}
