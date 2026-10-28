package com.bosch.ebike.messagebus.message;

import com.bosch.ebike.messagebus.constants.ResponseMessageStatusCode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u00012\u00020\u0002J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016R\u0012\u0010\u0003\u001a\u00020\u0004X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\u00f8\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001\u00a8\u0006\u000b\u00c0\u0006\u0001",
   d2 = {
         "Lcom/bosch/ebike/messagebus/message/ResponseMessage;",
         "Lcom/bosch/ebike/messagebus/message/Sequential;",
         "Lcom/bosch/ebike/messagebus/message/Directed;",
         "statusCode",
         "Lcom/bosch/ebike/messagebus/constants/ResponseMessageStatusCode;",
         "getStatusCode",
         "()Lcom/bosch/ebike/messagebus/constants/ResponseMessageStatusCode;",
         "isResponseTo",
         "",
         "request",
         "Lcom/bosch/ebike/messagebus/message/RequestMessage;",
         "MessageBus"
   }
)
public interface ResponseMessage extends Sequential, Directed {
   @NotNull
   ResponseMessageStatusCode getStatusCode();

   default boolean isResponseTo(@NotNull RequestMessage request) {
      Intrinsics.checkNotNullParameter(request, "request");
      ResponseMessage response = this;
      return Intrinsics.areEqual(response.getSource(), request.getDestination())
         && response.getSequenceNumber$w2LRezQ() == request.getSequenceNumber$w2LRezQ()
         && (
            request instanceof ReadMessage && response instanceof ReadResponseMessage
               || request instanceof WriteMessage && response instanceof WriteResponseMessage
               || request instanceof SubscribeMessage && response instanceof SubscribeResponseMessage
               || request instanceof UnSubscribeMessage && response instanceof UnSubscribeResponseMessage
               || request instanceof RpcCallMessage && response instanceof RpcResponseMessage
         );
   }
}
