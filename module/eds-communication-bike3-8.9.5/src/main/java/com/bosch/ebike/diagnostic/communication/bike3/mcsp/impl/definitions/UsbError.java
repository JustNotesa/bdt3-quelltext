package com.bosch.ebike.diagnostic.communication.bike3.mcsp.impl.definitions;

public enum UsbError {
   OK((byte)0),
   BUFFER_OVERFLOW((byte)1),
   TRANSMISSION_TIMEOUT((byte)2),
   TRANSMISSION_ERROR((byte)3),
   MTU_CONFIG_INVALID((byte)4);

   private final byte repr;

   UsbError(byte repr) {
      this.repr = repr;
   }

   public byte getRepr() {
      return this.repr;
   }
}
