package com.bosch.ebike.diagnostic.adapter.bes2.communication.uds;

import java.security.InvalidParameterException;

public class UsbLegacyTransport implements UsbTransportLayer {
   private final HidAdapter hidAdapter;

   public UsbLegacyTransport(HidAdapter hidAdapter) {
      if (hidAdapter == null) {
         throw new InvalidParameterException();
      }

      this.hidAdapter = hidAdapter;
   }

   @Override
   public byte[] sendRequest(byte[] requestBuffer, long waitTimeBetweenWriteRead, long readTimeout) {
      if (requestBuffer == null) {
         return new byte[0];
      }

      byte[] hidTX = new byte[64];
      System.arraycopy(requestBuffer, 1, hidTX, 1, requestBuffer.length - 1);
      hidTX[0] = 1;
      byte[] responseBuffer = this.hidAdapter.sendRequest((byte)0, hidTX, waitTimeBetweenWriteRead, readTimeout);
      if (responseBuffer.length > 0) {
         responseBuffer[0] = 0;
      }

      return responseBuffer;
   }

   @Override
   public byte[] readResponse(long readTimeout) {
      byte[] responseBuffer = this.hidAdapter.readResponse(readTimeout);
      if (responseBuffer.length > 0) {
         responseBuffer[0] = 0;
      }

      return responseBuffer;
   }

   @Override
   public boolean writeRequest(byte[] requestBuffer, boolean clearResponseBuffer) {
      byte[] hidTX = new byte[64];
      hidTX[0] = 1;
      System.arraycopy(requestBuffer, 0, hidTX, 1, requestBuffer.length - 1);
      return this.hidAdapter.writeRequest((byte)0, hidTX, clearResponseBuffer);
   }

   @Override
   public void setMinimumMessageInterval(long delay) {
      this.hidAdapter.setMinimumMessageInterval(delay);
   }
}
