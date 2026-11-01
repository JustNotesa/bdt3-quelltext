package com.bosch.ebike.diagnostic.base.domain.communication.usb.impl.winusb;

import com.sun.jna.Pointer;
import com.sun.jna.ptr.IntByReference;
import java.util.List;

public interface WinUsb {
   int open(Pointer deviceData, String path);

   int close(Pointer deviceData);

   void addUsbConnectionStateListener(WinUsbJna.UsbDeviceConnectionStateListener listener, String guid);

   void removeUsbConnectionStateListener(WinUsbJna.UsbDeviceConnectionStateListener listener, String guid);

   int getUsbDeviceDetail(Pointer usbInfo, String path);

   int queryDeviceEndpoints(Pointer winusbHandle, Pointer bUsbEndpoints);

   int pipeWrite(Pointer winusbHandle, short pipeOutId, byte[] buffer, IntByReference lengthTransferred);

   int pipeRead(Pointer winusbHandle, short pipeInId, byte[] buffer, IntByReference lengthTransferred);

   int setTransferTimeoutPolicy(Pointer winHandle, short pipeId, int timeout);

   int getTransferTimeoutPolicy(Pointer winHandle, short pipeId);

   int controlRead(Pointer winHandle, byte requestType, byte recipient, byte request, short value, short index, byte[] data, short length);

   int controlWrite(Pointer winHandle, byte requestType, byte recipient, byte request, short value, short index, byte[] data, short length);

   int commandRead(Pointer winHandle, byte command, byte[] buffer);

   int commandWrite(Pointer winHandle, byte command, byte[] buffer);

   List<String> listConnectedDevices(String guid);
}
