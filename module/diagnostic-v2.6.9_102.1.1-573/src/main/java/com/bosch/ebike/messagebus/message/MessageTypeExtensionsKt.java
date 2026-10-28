package com.bosch.ebike.messagebus.message;

import com.bosch.ebike.messagebus.constants.MessageType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 2,
   xi = 48,
   d1 = "\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0001*\u00020\u0002\u00a8\u0006\u0004",
   d2 = {"hasPayload", "", "Lcom/bosch/ebike/messagebus/constants/MessageType;", "isResponse", "MessageBus"}
)
public final class MessageTypeExtensionsKt {
   public static final boolean hasPayload(@NotNull MessageType $this$hasPayload) {
      Intrinsics.checkNotNullParameter($this$hasPayload, "<this>");
      return $this$hasPayload == MessageType.READ_RESPONSE
         || $this$hasPayload == MessageType.NOTIFY
         || $this$hasPayload == MessageType.WRITE
         || $this$hasPayload == MessageType.RPC
         || $this$hasPayload == MessageType.RPC_RESPONSE;
   }

   public static final boolean isResponse(@NotNull MessageType $this$isResponse) {
      Intrinsics.checkNotNullParameter($this$isResponse, "<this>");
      return $this$isResponse == MessageType.READ_RESPONSE
         || $this$isResponse == MessageType.SUBSCRIBE_RESPONSE
         || $this$isResponse == MessageType.WRITE_RESPONSE
         || $this$isResponse == MessageType.UNSUBSCRIBE_RESPONSE
         || $this$isResponse == MessageType.RPC_RESPONSE;
   }
}
