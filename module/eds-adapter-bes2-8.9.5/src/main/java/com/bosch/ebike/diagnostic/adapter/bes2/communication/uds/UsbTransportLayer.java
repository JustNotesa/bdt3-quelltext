package com.bosch.ebike.diagnostic.adapter.bes2.communication.uds;

public interface UsbTransportLayer {
   byte[] sendRequest(byte[] var1, long var2, long var4);

   byte[] readResponse(long var1);

   boolean writeRequest(byte[] var1, boolean var2);

   void setMinimumMessageInterval(long var1);
}
