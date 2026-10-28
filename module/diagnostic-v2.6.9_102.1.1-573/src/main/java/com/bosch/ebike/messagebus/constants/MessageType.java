package com.bosch.ebike.messagebus.constants;

import java.util.NoSuchElementException;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0087\u0001\u0018\u0000 \u00132\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0013B\u0012\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0004R\u001c\u0010\u0002\u001a\u00020\u0003\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b\u00a1\u001e0\u0001\n\u0002\b!\u00a8\u0006\u0014",
   d2 = {
         "Lcom/bosch/ebike/messagebus/constants/MessageType;",
         "",
         "value",
         "Lkotlin/UByte;",
         "(Ljava/lang/String;IB)V",
         "getValue-w2LRezQ",
         "()B",
         "B",
         "READ",
         "READ_RESPONSE",
         "WRITE",
         "WRITE_RESPONSE",
         "RPC",
         "RPC_RESPONSE",
         "SUBSCRIBE",
         "SUBSCRIBE_RESPONSE",
         "UNSUBSCRIBE",
         "UNSUBSCRIBE_RESPONSE",
         "NOTIFY",
         "Companion",
         "MessageBus"
   }
)
@ExperimentalUnsignedTypes
public enum MessageType {
   READ((byte)0),
   READ_RESPONSE((byte)1),
   WRITE((byte)2),
   WRITE_RESPONSE((byte)3),
   RPC((byte)4),
   RPC_RESPONSE((byte)5),
   SUBSCRIBE((byte)6),
   SUBSCRIBE_RESPONSE((byte)7),
   UNSUBSCRIBE((byte)8),
   UNSUBSCRIBE_RESPONSE((byte)9),
   NOTIFY((byte)16);

   @NotNull
   public static final MessageType.Companion Companion = new MessageType.Companion(null);
   private final byte value;
   private static final MessageType[] $VALUES = $values();

   MessageType(byte value) {
      this.value = value;
   }

   public final byte getValue$w2LRezQ() {
      return this.value;
   }

   private static final MessageType[] $values() {
      return new MessageType[]{
         READ, READ_RESPONSE, WRITE, WRITE_RESPONSE, RPC, RPC_RESPONSE, SUBSCRIBE, SUBSCRIBE_RESPONSE, UNSUBSCRIBE, UNSUBSCRIBE_RESPONSE, NOTIFY
      };
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u001b\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u0007\u0010\b\u0082\u0002\u000b\n\u0005\b\u00a1\u001e0\u0001\n\u0002\b\u0019\u00a8\u0006\t",
      d2 = {
            "Lcom/bosch/ebike/messagebus/constants/MessageType$Companion;",
            "",
            "()V",
            "fromValue",
            "Lcom/bosch/ebike/messagebus/constants/MessageType;",
            "value",
            "Lkotlin/UByte;",
            "fromValue-7apg3OU",
            "(B)Lcom/bosch/ebike/messagebus/constants/MessageType;",
            "MessageBus"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final MessageType fromValue$7apg3OU(byte value) {
         Object[] $this$first$iv = MessageType.values();
         int $i$f$first = 0;
         int var4 = 0;

         for (int var5 = $this$first$iv.length; var4 < var5; var4++) {
            Object element$iv = $this$first$iv[var4];
            MessageType it = (MessageType)element$iv;
            int $i$a$$first$MessageType$Companion$fromValue$1 = 0;
            if (it.getValue$w2LRezQ() == value) {
               return (MessageType)element$iv;
            }
         }

         throw new NoSuchElementException("Array contains no element matching the predicate.");
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
}
