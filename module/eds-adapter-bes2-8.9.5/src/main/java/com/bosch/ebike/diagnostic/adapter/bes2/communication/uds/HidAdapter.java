package com.bosch.ebike.diagnostic.adapter.bes2.communication.uds;

public interface HidAdapter {
   int HID_MESSAGE_BYTE_ARRAY_LENGTH = 64;

   int initHidDevice(short vendorId, short productId) throws UnsatisfiedLinkError;

   byte[] sendRequest(byte reportId, byte[] data, long waitTimeBetweenWriteRead, long readTimeout);

   byte[] readResponse(long readTimeout);

   boolean writeRequest(byte reportId, byte[] data, boolean clearResponseBuffer);

   void closeHidDevice();

   void setMinimumMessageInterval(long delay);
}
