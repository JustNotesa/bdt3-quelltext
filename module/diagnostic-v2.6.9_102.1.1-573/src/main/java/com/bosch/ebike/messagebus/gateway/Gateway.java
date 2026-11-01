package com.bosch.ebike.messagebus.gateway;

import com.bosch.ebike.messagebus.internal.Addressable;
import com.bosch.ebike.messagebus.message.Message;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a6@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0006\u00f8\u0001\u0001\u0082\u0002\n\n\u0002\b\u0019\n\u0004\b!0\u0001\u00a8\u0006\u0007\u00c0\u0006\u0001",
   d2 = {
         "Lcom/bosch/ebike/messagebus/gateway/Gateway;",
         "Lcom/bosch/ebike/messagebus/internal/Addressable;",
         "handleMessageFromBroker",
         "",
         "message",
         "Lcom/bosch/ebike/messagebus/message/Message;",
         "(Lcom/bosch/ebike/messagebus/message/Message;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "MessageBus"
   }
)
public interface Gateway extends Addressable {
   @Nullable
   Object handleMessageFromBroker(@NotNull Message message, @NotNull Continuation<? super Unit> $completion);
}
