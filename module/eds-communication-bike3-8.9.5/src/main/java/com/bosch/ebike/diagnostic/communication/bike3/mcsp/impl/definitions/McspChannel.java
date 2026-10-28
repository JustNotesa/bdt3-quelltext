package com.bosch.ebike.diagnostic.communication.bike3.mcsp.impl.definitions;

public enum McspChannel {
   CONTROL((byte)0),
   MESSAGE_BUS((byte)1),
   LBTP((byte)2),
   CHANNEL3((byte)3),
   CHANNEL4((byte)4),
   CHANNEL5((byte)5),
   CHANNEL6((byte)6),
   CHANNEL7((byte)7);

   private final byte id;

   McspChannel(byte id) {
      this.id = id;
   }

   public byte getId() {
      return this.id;
   }

   public static McspChannel valueOf(int id) {
      switch (id) {
         case 0:
            return CONTROL;
         case 1:
            return MESSAGE_BUS;
         case 2:
            return LBTP;
         case 3:
            return CHANNEL3;
         case 4:
            return CHANNEL4;
         case 5:
            return CHANNEL5;
         case 6:
            return CHANNEL6;
         case 7:
            return CHANNEL7;
         default:
            return null;
      }
   }
}
