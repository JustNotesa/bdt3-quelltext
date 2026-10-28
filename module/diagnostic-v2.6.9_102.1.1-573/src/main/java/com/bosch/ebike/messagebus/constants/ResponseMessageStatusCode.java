package com.bosch.ebike.messagebus.constants;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0086\u0001\u0018\u0000 \u00132\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0013B\u0012\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0004R\u001c\u0010\u0002\u001a\u00020\u0003\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b\u00a1\u001e0\u0001\n\u0002\b!\u00a8\u0006\u0014",
   d2 = {
         "Lcom/bosch/ebike/messagebus/constants/ResponseMessageStatusCode;",
         "",
         "value",
         "Lkotlin/UByte;",
         "(Ljava/lang/String;IB)V",
         "getValue-w2LRezQ",
         "()B",
         "B",
         "SUCCESS",
         "OVERLOADED",
         "NO_ROUTE_FOUND",
         "NOT_READY",
         "UNSUPPORTED",
         "DENIED",
         "INVALID_VALUE",
         "MALFORMED",
         "TIMEOUT",
         "TOO_LARGE",
         "UNKNOWN_ERROR",
         "Companion",
         "MessageBus"
   }
)
public enum ResponseMessageStatusCode {
   SUCCESS((byte)0),
   OVERLOADED((byte)1),
   NO_ROUTE_FOUND((byte)2),
   NOT_READY((byte)3),
   UNSUPPORTED((byte)4),
   DENIED((byte)6),
   INVALID_VALUE((byte)7),
   MALFORMED((byte)8),
   TIMEOUT((byte)9),
   TOO_LARGE((byte)10),
   UNKNOWN_ERROR((byte)-1);

   @NotNull
   public static final ResponseMessageStatusCode.Companion Companion = new ResponseMessageStatusCode.Companion(null);
   private final byte value;
   private static final ResponseMessageStatusCode[] $VALUES = $values();

   ResponseMessageStatusCode(byte value) {
      this.value = value;
   }

   public final byte getValue$w2LRezQ() {
      return this.value;
   }

   private static final ResponseMessageStatusCode[] $values() {
      return new ResponseMessageStatusCode[]{
         SUCCESS, OVERLOADED, NO_ROUTE_FOUND, NOT_READY, UNSUPPORTED, DENIED, INVALID_VALUE, MALFORMED, TIMEOUT, TOO_LARGE, UNKNOWN_ERROR
      };
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u001b\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u0007\u0010\b\u0082\u0002\u000b\n\u0005\b\u00a1\u001e0\u0001\n\u0002\b\u0019\u00a8\u0006\t",
      d2 = {
            "Lcom/bosch/ebike/messagebus/constants/ResponseMessageStatusCode$Companion;",
            "",
            "()V",
            "fromValue",
            "Lcom/bosch/ebike/messagebus/constants/ResponseMessageStatusCode;",
            "value",
            "Lkotlin/UByte;",
            "fromValue-7apg3OU",
            "(B)Lcom/bosch/ebike/messagebus/constants/ResponseMessageStatusCode;",
            "MessageBus"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final ResponseMessageStatusCode fromValue$7apg3OU(byte value) {
         Object[] $this$firstOrNull$iv = ResponseMessageStatusCode.values();
         int $i$f$firstOrNull = 0;
         int var4 = 0;
         int var5 = $this$firstOrNull$iv.length;

         Object var10000;
         while (true) {
            if (var4 >= var5) {
               var10000 = null;
               break;
            }

            Object element$iv = $this$firstOrNull$iv[var4];
            ResponseMessageStatusCode it = (ResponseMessageStatusCode)element$iv;
            int $i$a$$firstOrNull$ResponseMessageStatusCode$Companion$fromValue$1 = 0;
            if (it.getValue$w2LRezQ() == value) {
               var10000 = element$iv;
               break;
            }

            var4++;
         }

         if (var10000 == null) {
            var10000 = ResponseMessageStatusCode.UNKNOWN_ERROR;
         }

         return (ResponseMessageStatusCode)var10000;
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
}
