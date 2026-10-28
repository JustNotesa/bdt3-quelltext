package com.bosch.ebike.diagnostic.communication.bike3.mcsp.impl.definitions;

import com.bosch.ebike.diagnostic.base.domain.communication.usb.api.Pipe;

public enum UsbCommand {
   RESET_DEVICE((byte)0),
   GET_DEVICE_VERSION((byte)1),
   DISABLE_ALL_CHANNELS((byte)2),
   ENABLE_ALL_CHANNELS((byte)3),
   DISABLE_CHANNEL((byte)0),
   ENABLE_CHANNEL((byte)1),
   GET_BUFFER_SIZE((byte)2),
   SET_MTU((byte)3),
   GET_IN_PACKET_SIZE_AND_IN_STATE((byte)4),
   SET_IN_DONE((byte)5),
   SET_IN_FAIL((byte)6),
   GET_OUT_STATE((byte)7),
   SET_OUT_PACKET_SIZE((byte)8);

   private final byte repr;

   UsbCommand(byte repr) {
      this.repr = repr;
   }

   public byte get(Pipe pipe) {
      int channelMask = pipe.getRepr();
      return (byte)(channelMask | this.repr);
   }

   public byte getRepr() {
      return this.repr;
   }
}
