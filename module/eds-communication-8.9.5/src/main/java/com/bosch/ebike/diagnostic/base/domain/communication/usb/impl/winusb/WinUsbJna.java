package com.bosch.ebike.diagnostic.base.domain.communication.usb.impl.winusb;

import com.sun.jna.Callback;
import com.sun.jna.Library;
import com.sun.jna.Pointer;
import com.sun.jna.Structure;
import com.sun.jna.WString;
import com.sun.jna.Structure.ByReference;
import com.sun.jna.ptr.IntByReference;
import java.util.Arrays;
import java.util.List;

public interface WinUsbJna extends Library {
   void RegisterForDeviceNotification(WinUsbJna.UsbDeviceConnectionStateListener usbDeviceListener, WString guid);

   void CmRegisterNotification(WinUsbJna.UsbDeviceConnectionStateListener usbDeviceListener, WString guid);

   void CmUnregisterNotification(WinUsbJna.UsbDeviceConnectionStateListener usbDeviceListener, WString guid);

   int OpenDevice(Pointer deviceData, String devicePath);

   int CloseDevice(Pointer deviceData);

   int GetUsbDeviceDetail(Pointer deviceInfo, String path);

   int QueryDeviceEndpoints(Pointer winusbHandle, Pointer bUsbEndpoints);

   int SetTransferTimeoutPolicy(Pointer winHandle, short pipeId, int timeout);

   int GetTransferTimeoutPolicy(Pointer winHandle, short pipeId, IntByReference timeout);

   int ControlRead(Pointer winHandle, byte requestType, byte recipient, byte request, short value, short index, byte[] data, short length);

   int ControlWrite(Pointer winHandle, byte requestType, byte recipient, byte request, short value, short index, byte[] data, short length);

   void ListConnectedDevices(Pointer usbDevice, WString guid);

   int ControlWriteCmdVendorInterface(Pointer winHandle, byte command, byte[] data, short dataSize);

   int ControlReadCmdVendorInterface(Pointer winHandle, byte command, byte[] data, short dataSize);

   int PipeWriteSynchronized(Pointer winHandle, short pipeId, byte[] pbyData, int dwBytesCount, IntByReference dwWritten);

   int PipeReadSynchronized(Pointer winHandle, short pipeId, byte[] pbyData, int dwBytesCount, IntByReference pdwRead);

   class BUsbEndpoints extends Structure {
      public WinUsbJna.BUsbPipe bUsbPipeIn;
      public WinUsbJna.BUsbPipe bUsbPipeOut;

      @Override
      protected List<String> getFieldOrder() {
         return Arrays.asList("bUsbPipeIn", "bUsbPipeOut");
      }
   }

   class BUsbPipe extends Structure {
      public short pipeType;
      public short pipeId;
      public short maximumPacketSize;
      public byte interval;
      public short maximumBytesPerInterval;
      public short outBytesPerFrame;
      public short isochOutBytesPerFrame;

      @Override
      protected List<String> getFieldOrder() {
         return Arrays.asList("pipeType", "pipeId", "maximumPacketSize", "interval", "maximumBytesPerInterval", "outBytesPerFrame", "isochOutBytesPerFrame");
      }
   }

   class DeviceData extends Structure {
      public int HandlesOpen;
      public Pointer WinusbHandle;
      public Pointer DeviceHandle;

      @Override
      protected List<String> getFieldOrder() {
         return Arrays.asList("HandlesOpen", "WinusbHandle", "DeviceHandle");
      }
   }

   final class SetupPacket {
      public static final int BMREQUEST_STANDARD = 0;
      public static final int BMREQUEST_CLASS = 1;
      public static final int BMREQUEST_VENDOR = 2;
      public static final int BMREQUEST_TO_DEVICE = 0;
      public static final int BMREQUEST_TO_INTERFACE = 1;
      public static final int BMREQUEST_TO_ENDPOINT = 2;
      public static final int BMREQUEST_TO_OTHER = 3;
   }

   class UsbDevice extends Structure implements ByReference {
      public String devicePath;
      public WinUsbJna.UsbDevice next;

      @Override
      protected List<String> getFieldOrder() {
         return Arrays.asList("devicePath", "next");
      }
   }

   interface UsbDeviceConnectionStateListener extends Callback {
      void onStateChanged(boolean connected, String path) throws InterruptedException;
   }

   class UsbDeviceInfo extends Structure {
      public String manufacturer;
      public String product;
      public String serial;
      public short VID;
      public short PID;

      public UsbDeviceInfo() {
         this(null, (short)-1, (short)-1);
      }

      public UsbDeviceInfo(String serial, short vID, short pID) {
         this.serial = serial;
         this.VID = vID;
         this.PID = pID;
         this.product = null;
         this.manufacturer = null;
      }

      @Override
      protected List<String> getFieldOrder() {
         return Arrays.asList("manufacturer", "product", "serial", "VID", "PID");
      }
   }
}
