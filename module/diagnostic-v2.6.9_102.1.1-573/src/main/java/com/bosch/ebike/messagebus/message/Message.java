package com.bosch.ebike.messagebus.message;

import com.bosch.ebike.messagebus.internal.Address;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tH\u0016R\u0012\u0010\u0002\u001a\u00020\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u00f8\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001\u00a8\u0006\n\u00c0\u0006\u0001",
   d2 = {
         "Lcom/bosch/ebike/messagebus/message/Message;",
         "",
         "source",
         "Lcom/bosch/ebike/messagebus/internal/Address;",
         "getSource",
         "()Lcom/bosch/ebike/messagebus/internal/Address;",
         "toString",
         "",
         "includePayload",
         "",
         "MessageBus"
   }
)
public interface Message {
   @NotNull
   Address getSource();

   @NotNull
   default String toString(boolean includePayload) {
      return "Message type: "
         + MessageEncodingKt.getMessageType(this)
         + ", from "
         + this.getSource()
         + (this instanceof Directed ? ", to " + ((Directed)this).getDestination() : "")
         + (this instanceof ResponseMessage ? ", statuscode " + ((ResponseMessage)this).getStatusCode() : "")
         + (this instanceof Payloaded && includePayload ? ", payload: " + ((Payloaded)this).getPayload() : "");
   }

   static String toString$default(Message $this, boolean includePayload, int mask, Object marker) {
      if (marker != null) {
         throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toString");
      }

      if ((mask & 1) != 0) {
         includePayload = false;
      }

      return $this.toString(includePayload);
   }
}
