package com.bosch.ebike.diagnostic.service.bes2.data;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0005\n\u0002\b\n\b\u0086\u0001\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b\u00a8\u0006\r",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2CanBaudRate;",
         "",
         "id",
         "",
         "(Ljava/lang/String;IB)V",
         "getId",
         "()B",
         "INTERFACE_NOT_READY",
         "INTERFACE_STATE_PENDING",
         "BAUD_125k",
         "BAUD_500k",
         "DEACTIVATE_CYCLIC_CAN_MESSAGES",
         "Companion",
         "eds-domain-bes2"
   }
)
public enum Bes2CanBaudRate {
   INTERFACE_NOT_READY((byte)1),
   INTERFACE_STATE_PENDING((byte)2),
   BAUD_125k((byte)3),
   BAUD_500k((byte)4),
   DEACTIVATE_CYCLIC_CAN_MESSAGES((byte)5);

   @NotNull
   public static final Bes2CanBaudRate.Companion Companion = new Bes2CanBaudRate.Companion(null);
   private final byte id;
   private static final Bes2CanBaudRate[] $VALUES = $values();

   Bes2CanBaudRate(byte id) {
      this.id = id;
   }

   public final byte getId() {
      return this.id;
   }

   private static final Bes2CanBaudRate[] $values() {
      return new Bes2CanBaudRate[]{INTERFACE_NOT_READY, INTERFACE_STATE_PENDING, BAUD_125k, BAUD_500k, DEACTIVATE_CYCLIC_CAN_MESSAGES};
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2CanBaudRate$Companion;",
            "",
            "()V",
            "fromId",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2CanBaudRate;",
            "id",
            "",
            "eds-domain-bes2"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final Bes2CanBaudRate fromId(byte id) {
         Bes2CanBaudRate[] enumValues = Bes2CanBaudRate.values();
         int index = 0;

         for (int valuesLength = enumValues.length; index < valuesLength; index++) {
            Bes2CanBaudRate value = enumValues[index];
            if (value.getId() == id) {
               return value;
            }
         }

         return Bes2CanBaudRate.INTERFACE_NOT_READY;
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
}
