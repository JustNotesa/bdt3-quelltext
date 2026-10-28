package com.bosch.ebike.diagnostic.communication.bike3.mcsp.impl.definitions;

import java.util.Arrays;

public enum TransferStatus {
   DISABLED((byte)0),
   IDLE((byte)1),
   IDLE_AND_FULL((byte)2),
   DATA_TRANSFER_RUNNING((byte)3),
   CHANNEL_NOT_AVAILABLE((byte)4);

   private final byte id;

   TransferStatus(byte id) {
      this.id = id;
   }

   public byte getId() {
      return this.id;
   }

   public static TransferStatus decode(byte b) {
      return Arrays.stream(values()).filter(it -> it.id == b).findAny().orElse(DISABLED);
   }
}
