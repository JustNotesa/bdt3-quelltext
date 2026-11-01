package com.bosch.ebike.diagnostic.base.domain.communication.usb.hid;

import com.bosch.ebike.diagnostic.common.common.Initializable;

public interface Hid extends Initializable {
   int initDevice(short vid, short pid);

   byte[] readResponse(long readTimeout);

   byte[] sendRequest(byte reportId, byte[] data, long readTimeout);

   boolean writeRequest(byte reportId, byte[] data, boolean clearResponseBuffer);

   void closeDevice();
}
