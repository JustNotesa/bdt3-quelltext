package com.bosch.ebike.diagnostic.adapter.bes2.communication.uds.swpa;

public class CanMessage {
   private final short canId;
   private final byte[] payload;

   public CanMessage(short canId, byte[] payload) {
      this.canId = canId;
      this.payload = payload;
   }

   public short getCanId() {
      return this.canId;
   }

   public byte[] getPayload() {
      return this.payload;
   }
}
