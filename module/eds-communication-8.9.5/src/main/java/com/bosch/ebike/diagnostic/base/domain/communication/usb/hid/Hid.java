package com.bosch.ebike.diagnostic.base.domain.communication.usb.hid;

import com.bosch.ebike.diagnostic.common.common.Initializable;

public interface Hid extends Initializable {
   int initDevice(short var1, short var2);

   byte[] readResponse(long var1);

   byte[] sendRequest(byte var1, byte[] var2, long var3);

   boolean writeRequest(byte var1, byte[] var2, boolean var3);

   void closeDevice();
}
