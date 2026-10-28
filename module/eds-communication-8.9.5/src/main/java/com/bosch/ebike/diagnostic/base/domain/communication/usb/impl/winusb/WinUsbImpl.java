package com.bosch.ebike.diagnostic.base.domain.communication.usb.impl.winusb;

import com.sun.jna.Pointer;
import com.sun.jna.WString;
import com.sun.jna.ptr.IntByReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class WinUsbImpl implements WinUsb {
   private static final String NULL_PARAMETER_MESSAGE = "Parameters may not be null";
   private WinUsbJna winUsbApiLib;

   public WinUsbImpl(WinUsbJna winUsbApiLib) {
      this.winUsbApiLib = winUsbApiLib;
   }

   @Override
   public int open(Pointer deviceData, String path) {
      if (deviceData != null && path != null) {
         return this.winUsbApiLib.OpenDevice(deviceData, path);
      } else {
         throw new IllegalArgumentException("Parameters may not be null");
      }
   }

   @Override
   public int close(Pointer deviceData) {
      if (deviceData == null) {
         throw new IllegalArgumentException("Parameters may not be null");
      } else {
         return this.winUsbApiLib.CloseDevice(deviceData);
      }
   }

   @Override
   public void addUsbConnectionStateListener(WinUsbJna.UsbDeviceConnectionStateListener listener, String guid) {
      if (listener != null && guid != null) {
         this.winUsbApiLib.CmRegisterNotification(listener, new WString(guid));
      } else {
         throw new IllegalArgumentException("Parameters may not be null");
      }
   }

   @Override
   public void removeUsbConnectionStateListener(WinUsbJna.UsbDeviceConnectionStateListener listener, String guid) {
      if (listener != null && guid != null) {
         this.winUsbApiLib.CmUnregisterNotification(listener, new WString(guid));
      } else {
         throw new IllegalArgumentException("Parameters may not be null");
      }
   }

   @Override
   public int getUsbDeviceDetail(Pointer deviceInfo, String path) {
      if (deviceInfo != null && path != null) {
         return this.winUsbApiLib.GetUsbDeviceDetail(deviceInfo, path);
      } else {
         throw new IllegalArgumentException("Parameters may not be null");
      }
   }

   @Override
   public int queryDeviceEndpoints(Pointer winusbHandle, Pointer bUsbEndpoints) {
      if (winusbHandle != null && bUsbEndpoints != null) {
         return this.winUsbApiLib.QueryDeviceEndpoints(winusbHandle, bUsbEndpoints);
      } else {
         throw new IllegalArgumentException("Parameters may not be null");
      }
   }

   @Override
   public int pipeWrite(Pointer winusbHandle, short pipeOutId, byte[] buffer, IntByReference lengthTransferred) {
      if (winusbHandle != null && buffer != null && buffer.length != 0) {
         return this.winUsbApiLib
            .PipeWriteSynchronized(winusbHandle, pipeOutId, buffer, buffer.length, Optional.ofNullable(lengthTransferred).orElse(new IntByReference()));
      } else {
         throw new IllegalArgumentException("Parameters may not be null");
      }
   }

   @Override
   public int pipeRead(Pointer winusbHandle, short pipeInId, byte[] buffer, IntByReference lengthTransferred) {
      if (winusbHandle != null && buffer != null && buffer.length != 0) {
         return this.winUsbApiLib
            .PipeReadSynchronized(winusbHandle, pipeInId, buffer, buffer.length, Optional.ofNullable(lengthTransferred).orElse(new IntByReference()));
      } else {
         throw new IllegalArgumentException("Parameters may not be null");
      }
   }

   @Override
   public int setTransferTimeoutPolicy(Pointer winHandle, short pipeId, int timeout) {
      return this.winUsbApiLib.SetTransferTimeoutPolicy(winHandle, pipeId, timeout);
   }

   @Override
   public int getTransferTimeoutPolicy(Pointer winHandle, short pipeId) {
      IntByReference timeout = new IntByReference();
      int status = this.winUsbApiLib.GetTransferTimeoutPolicy(winHandle, pipeId, timeout);
      return status < 0 ? -1 : timeout.getValue();
   }

   @Override
   public int controlRead(Pointer winHandle, byte requestType, byte recipient, byte request, short value, short index, byte[] data, short length) {
      return this.winUsbApiLib.ControlRead(winHandle, requestType, recipient, request, value, index, data, length);
   }

   @Override
   public int controlWrite(Pointer winHandle, byte requestType, byte recipient, byte request, short value, short index, byte[] data, short length) {
      return this.winUsbApiLib.ControlWrite(winHandle, requestType, recipient, request, value, index, data, length);
   }

   @Override
   public int commandRead(Pointer winHandle, byte command, byte[] buffer) {
      return this.winUsbApiLib.ControlReadCmdVendorInterface(winHandle, command, buffer, (short)(buffer != null ? (short)buffer.length : 0));
   }

   @Override
   public int commandWrite(Pointer winHandle, byte command, byte[] buffer) {
      return this.winUsbApiLib.ControlWriteCmdVendorInterface(winHandle, command, buffer, (short)(buffer != null ? (short)buffer.length : 0));
   }

   @Override
   public List<String> listConnectedDevices(String guid) {
      WinUsbJna.UsbDevice usbDevice = new WinUsbJna.UsbDevice();
      this.winUsbApiLib.ListConnectedDevices(usbDevice.getPointer(), new WString(guid));
      usbDevice.read();
      ArrayList<String> devicePaths = new ArrayList<>();

      while (usbDevice != null) {
         if (usbDevice.devicePath != null) {
            devicePaths.add(usbDevice.devicePath);
         }

         usbDevice = usbDevice.next;
      }

      return devicePaths;
   }
}
