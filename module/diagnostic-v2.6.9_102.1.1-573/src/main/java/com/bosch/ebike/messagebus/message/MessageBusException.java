package com.bosch.ebike.messagebus.message;

import com.bosch.ebike.messagebus.constants.ResponseMessageStatusCode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\u0002\u0010\u0005R\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
   d2 = {
         "Lcom/bosch/ebike/messagebus/message/MessageBusException;",
         "Ljava/lang/Exception;",
         "Lkotlin/Exception;",
         "statusCode",
         "Lcom/bosch/ebike/messagebus/constants/ResponseMessageStatusCode;",
         "(Lcom/bosch/ebike/messagebus/constants/ResponseMessageStatusCode;)V",
         "getStatusCode",
         "()Lcom/bosch/ebike/messagebus/constants/ResponseMessageStatusCode;",
         "MessageBus"
   }
)
public final class MessageBusException extends Exception {
   @NotNull
   private final ResponseMessageStatusCode statusCode;

   public MessageBusException(@NotNull ResponseMessageStatusCode statusCode) {
      super(statusCode.toString());
      Intrinsics.checkNotNullParameter(statusCode, "statusCode");
      this.statusCode = statusCode;
   }

   public MessageBusException(ResponseMessageStatusCode statusCodeValue, int mask, DefaultConstructorMarker $constructor_marker) {
      // Kotlin-Standardargumente in den Aufruf gezogen (Java verlangt this/super zuerst)
      this(((mask & 1) != 0 ? ResponseMessageStatusCode.UNKNOWN_ERROR : statusCodeValue));
   }

   @NotNull
   public final ResponseMessageStatusCode getStatusCode() {
      return this.statusCode;
   }

   public MessageBusException() {
      this(null, 1, null);
   }
}
