package com.bosch.ebike.diagnostic.base.domain.communication.usb.impl.winusb.mock;

import com.bosch.ebike.diagnostic.base.domain.communication.usb.impl.winusb.WinUsbJna;
import com.sun.jna.Pointer;
import com.sun.jna.WString;
import com.sun.jna.ptr.IntByReference;

public class WinUsbJnaMock implements WinUsbJna {
   @Override
   public void RegisterForDeviceNotification(WinUsbJna.UsbDeviceConnectionStateListener usbDeviceListener, WString guid) {
   }

   @Override
   public void CmRegisterNotification(WinUsbJna.UsbDeviceConnectionStateListener usbDeviceListener, WString guid) {
   }

   @Override
   public void CmUnregisterNotification(WinUsbJna.UsbDeviceConnectionStateListener usbDeviceListener, WString guid) {
   }

   @Override
   public int OpenDevice(Pointer deviceData, String devicePath) {
      return 0;
   }

   @Override
   public int CloseDevice(Pointer deviceData) {
      return 0;
   }

   @Override
   public int GetUsbDeviceDetail(Pointer deviceInfo, String path) {
      return 0;
   }

   @Override
   public int QueryDeviceEndpoints(Pointer winusbHandle, Pointer bUsbEndpoints) {
      return 0;
   }

   @Override
   public int SetTransferTimeoutPolicy(Pointer winHandle, short pipeId, int timeout) {
      return 0;
   }

   @Override
   public int GetTransferTimeoutPolicy(Pointer winHandle, short pipeId, IntByReference timeout) {
      return 0;
   }

   @Override
   public int ControlRead(Pointer winHandle, byte requestType, byte recipient, byte request, short value, short index, byte[] data, short length) {
      return 0;
   }

   @Override
   public int ControlWrite(Pointer winHandle, byte requestType, byte recipient, byte request, short value, short index, byte[] data, short length) {
      return 0;
   }

   @Override
   public void ListConnectedDevices(Pointer usbDevice, WString guid) {
   }

   @Override
   public int ControlWriteCmdVendorInterface(Pointer winHandle, byte command, byte[] data, short dataSize) {
      return 0;
   }

   @Override
   public int ControlReadCmdVendorInterface(Pointer winHandle, byte command, byte[] data, short dataSize) {
      return 0;
   }

   @Override
   public int PipeWriteSynchronized(Pointer winHandle, short pipeId, byte[] pbyData, int dwBytesCount, IntByReference dwWritten) {
      return 0;
   }

   @Override
   public int PipeReadSynchronized(Pointer winHandle, short pipeId, byte[] pbyData, int dwBytesCount, IntByReference pdwRead) {
      return 0;
   }
}
