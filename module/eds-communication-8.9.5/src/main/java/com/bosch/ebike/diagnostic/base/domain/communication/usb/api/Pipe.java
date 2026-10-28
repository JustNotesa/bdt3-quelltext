package com.bosch.ebike.diagnostic.base.domain.communication.usb.api;

public enum Pipe {
   CONTROL(128, 0, 0),
   PIPE1(129, 2, 32),
   MCSP(131, 4, 64);

   private final byte idIn;
   private final byte idOut;
   private final int repr;

   Pipe(int idIn, int idOut, int repr) {
      this.idIn = (byte)idIn;
      this.idOut = (byte)idOut;
      this.repr = repr;
   }

   public byte getIdIn() {
      return this.idIn;
   }

   public byte getIdOut() {
      return this.idOut;
   }

   public int getRepr() {
      return this.repr;
   }
}
