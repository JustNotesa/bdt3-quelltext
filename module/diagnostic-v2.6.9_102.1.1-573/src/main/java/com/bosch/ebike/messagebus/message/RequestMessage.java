package com.bosch.ebike.messagebus.message;

import com.bosch.ebike.messagebus.constants.ResponseMessageStatusCode;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u00012\u00020\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H&\u00f8\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001\u00a8\u0006\u0007\u00c0\u0006\u0001",
   d2 = {
         "Lcom/bosch/ebike/messagebus/message/RequestMessage;",
         "Lcom/bosch/ebike/messagebus/message/Sequential;",
         "Lcom/bosch/ebike/messagebus/message/Directed;",
         "createResponse",
         "Lcom/bosch/ebike/messagebus/message/ResponseMessage;",
         "statusCode",
         "Lcom/bosch/ebike/messagebus/constants/ResponseMessageStatusCode;",
         "MessageBus"
   }
)
public interface RequestMessage extends Sequential, Directed {
   @NotNull
   ResponseMessage createResponse(@NotNull ResponseMessageStatusCode statusCode);
}
