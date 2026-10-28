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
   void RegisterForDeviceNotification(WinUsbJna.UsbDeviceConnectionStateListener var1, WString var2);

   void CmRegisterNotification(WinUsbJna.UsbDeviceConnectionStateListener var1, WString var2);

   void CmUnregisterNotification(WinUsbJna.UsbDeviceConnectionStateListener var1, WString var2);

   int OpenDevice(Pointer var1, String var2);

   int CloseDevice(Pointer var1);

   int GetUsbDeviceDetail(Pointer var1, String var2);

   int QueryDeviceEndpoints(Pointer var1, Pointer var2);

   int SetTransferTimeoutPolicy(Pointer var1, short var2, int var3);

   int GetTransferTimeoutPolicy(Pointer var1, short var2, IntByReference var3);

   int ControlRead(Pointer var1, byte var2, byte var3, byte var4, short var5, short var6, byte[] var7, short var8);

   int ControlWrite(Pointer var1, byte var2, byte var3, byte var4, short var5, short var6, byte[] var7, short var8);

   void ListConnectedDevices(Pointer var1, WString var2);

   int ControlWriteCmdVendorInterface(Pointer var1, byte var2, byte[] var3, short var4);

   int ControlReadCmdVendorInterface(Pointer var1, byte var2, byte[] var3, short var4);

   int PipeWriteSynchronized(Pointer var1, short var2, byte[] var3, int var4, IntByReference var5);

   int PipeReadSynchronized(Pointer var1, short var2, byte[] var3, int var4, IntByReference var5);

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
      void onStateChanged(boolean var1, String var2) throws InterruptedException;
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
