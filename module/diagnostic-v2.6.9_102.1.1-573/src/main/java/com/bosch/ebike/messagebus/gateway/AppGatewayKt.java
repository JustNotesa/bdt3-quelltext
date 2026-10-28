package com.bosch.ebike.messagebus.gateway;

import kotlin.Metadata;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

@Metadata(
   mv = {1, 7, 1},
   k = 2,
   xi = 48,
   d1 = "\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0000\"\u0019\u0010\u0000\u001a\u00020\u0001X\u0080\u0004\u00f8\u0001\u0000\u00a2\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0002\u0010\u0003\"\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T\u00a2\u0006\u0002\n\u0000*L\b\u0002\u0010\u0007\"\"\b\u0001\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\b2\"\b\u0001\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\b\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\r",
   d2 = {
         "DEFAULT_TIMEOUT",
         "Lkotlin/time/Duration;",
         "getDEFAULT_TIMEOUT",
         "()J",
         "J",
         "DEFAULT_TIMEOUT_SECONDS",
         "",
         "NotificationCallback",
         "Lkotlin/Function2;",
         "Lcom/bosch/ebike/messagebus/message/NotifyMessage;",
         "Lkotlin/coroutines/Continuation;",
         "",
         "",
         "MessageBus"
   }
)
public final class AppGatewayKt {
   private static final int DEFAULT_TIMEOUT_SECONDS = 2;
   private static final long DEFAULT_TIMEOUT = DurationKt.toDuration(2, DurationUnit.SECONDS);

   public static final long getDEFAULT_TIMEOUT() {
      return DEFAULT_TIMEOUT;
   }
}
