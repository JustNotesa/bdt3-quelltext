package com.bosch.ebike.diagnostic.adapter.bes2.communication.uds;

public interface HidAdapter {
   int HID_MESSAGE_BYTE_ARRAY_LENGTH = 64;

   int initHidDevice(short var1, short var2) throws UnsatisfiedLinkError;

   byte[] sendRequest(byte var1, byte[] var2, long var3, long var5);

   byte[] readResponse(long var1);

   boolean writeRequest(byte var1, byte[] var2, boolean var3);

   void closeHidDevice();

   void setMinimumMessageInterval(long var1);
}
