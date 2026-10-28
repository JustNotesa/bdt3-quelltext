package com.bosch.ebike.diagnostic.base.domain.communication.usb.impl.winusb;

import com.sun.jna.Pointer;
import com.sun.jna.ptr.IntByReference;
import java.util.List;

public interface WinUsb {
   int open(Pointer var1, String var2);

   int close(Pointer var1);

   void addUsbConnectionStateListener(WinUsbJna.UsbDeviceConnectionStateListener var1, String var2);

   void removeUsbConnectionStateListener(WinUsbJna.UsbDeviceConnectionStateListener var1, String var2);

   int getUsbDeviceDetail(Pointer var1, String var2);

   int queryDeviceEndpoints(Pointer var1, Pointer var2);

   int pipeWrite(Pointer var1, short var2, byte[] var3, IntByReference var4);

   int pipeRead(Pointer var1, short var2, byte[] var3, IntByReference var4);

   int setTransferTimeoutPolicy(Pointer var1, short var2, int var3);

   int getTransferTimeoutPolicy(Pointer var1, short var2);

   int controlRead(Pointer var1, byte var2, byte var3, byte var4, short var5, short var6, byte[] var7, short var8);

   int controlWrite(Pointer var1, byte var2, byte var3, byte var4, short var5, short var6, byte[] var7, short var8);

   int commandRead(Pointer var1, byte var2, byte[] var3);

   int commandWrite(Pointer var1, byte var2, byte[] var3);

   List<String> listConnectedDevices(String var1);
}
