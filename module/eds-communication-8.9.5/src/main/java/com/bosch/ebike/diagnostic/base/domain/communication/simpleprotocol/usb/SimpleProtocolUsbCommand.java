package com.bosch.ebike.diagnostic.base.domain.communication.simpleprotocol.usb;

import kotlin.Metadata;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0005\n\u0002\b\t\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b\u00a8\u0006\f",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/communication/simpleprotocol/usb/SimpleProtocolUsbCommand;",
         "",
         "value",
         "",
         "(Ljava/lang/String;IB)V",
         "getValue",
         "()B",
         "RESET",
         "GET_VERSION",
         "GET_RETURN_SIZE",
         "NEXT_PACKET_SIZE",
         "TX_DONE",
         "eds-communication"
   }
)
public enum SimpleProtocolUsbCommand {
   RESET((byte)-128),
   GET_VERSION((byte)-127),
   GET_RETURN_SIZE((byte)-126),
   NEXT_PACKET_SIZE((byte)-125),
   TX_DONE((byte)-124);

   private final byte value;
   private static final SimpleProtocolUsbCommand[] $VALUES = $values();

   SimpleProtocolUsbCommand(byte value) {
      this.value = value;
   }

   public final byte getValue() {
      return this.value;
   }

   private static final SimpleProtocolUsbCommand[] $values() {
      return new SimpleProtocolUsbCommand[]{RESET, GET_VERSION, GET_RETURN_SIZE, NEXT_PACKET_SIZE, TX_DONE};
   }
}
