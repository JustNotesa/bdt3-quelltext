package com.bosch.ebike.diagnostic.adapter.bes2.communication.uds;

public interface UsbTransportLayer {
   byte[] sendRequest(byte[] requestBuffer, long waitTimeBetweenWriteRead, long readTimeout);

   byte[] readResponse(long readTimeout);

   boolean writeRequest(byte[] requestBuffer, boolean clearResponseBuffer);

   void setMinimumMessageInterval(long delay);
}
