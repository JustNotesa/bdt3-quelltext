package com.bosch.ebike.diagnostic.base.domain.bike.communication.mcsp;

import com.bosch.ebike.diagnostic.base.domain.communication.usb.impl.winusb.WinUsbJna.DeviceData;
import com.sun.jna.Pointer;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0006\u0010;\u001a\u00020 R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\u0001\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\u00020\nX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\f\"\u0004\b\u001e\u0010\u000eR\u001a\u0010\u001f\u001a\u00020 X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001a\u0010%\u001a\u00020 X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\"\"\u0004\b'\u0010$R\u001a\u0010(\u001a\u00020\nX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\f\"\u0004\b)\u0010\u000eR\u001a\u0010*\u001a\u00020 X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\"\"\u0004\b,\u0010$R\u001a\u0010-\u001a\u00020\nX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\f\"\u0004\b/\u0010\u000eR\u0013\u00100\u001a\u0004\u0018\u0001018F\u00a2\u0006\u0006\u001a\u0004\b2\u00103R\u001e\u00104\u001a\u0004\u0018\u000105X\u0086\u000e\u00a2\u0006\u0010\n\u0002\u0010:\u001a\u0004\b6\u00107\"\u0004\b8\u00109\u00a8\u0006<",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/bike/communication/mcsp/UsbCommunicationState;",
         "",
         "()V",
         "brcUsbProtocolVersion",
         "",
         "getBrcUsbProtocolVersion",
         "()B",
         "setBrcUsbProtocolVersion",
         "(B)V",
         "bssSupportedByBrc",
         "",
         "getBssSupportedByBrc",
         "()Z",
         "setBssSupportedByBrc",
         "(Z)V",
         "connectLock",
         "getConnectLock",
         "()Ljava/lang/Object;",
         "deviceData",
         "Lcom/bosch/ebike/diagnostic/base/domain/communication/usb/impl/winusb/WinUsbJna$DeviceData;",
         "getDeviceData",
         "()Lcom/bosch/ebike/diagnostic/base/domain/communication/usb/impl/winusb/WinUsbJna$DeviceData;",
         "devicePath",
         "",
         "getDevicePath",
         "()Ljava/lang/String;",
         "setDevicePath",
         "(Ljava/lang/String;)V",
         "disconnectForShutdown",
         "getDisconnectForShutdown",
         "setDisconnectForShutdown",
         "fromBrcMtuSize",
         "",
         "getFromBrcMtuSize",
         "()I",
         "setFromBrcMtuSize",
         "(I)V",
         "incomingPacketCounter",
         "getIncomingPacketCounter",
         "setIncomingPacketCounter",
         "isStateMachineRunning",
         "setStateMachineRunning",
         "toBrcMtuSize",
         "getToBrcMtuSize",
         "setToBrcMtuSize",
         "usbOpen",
         "getUsbOpen",
         "setUsbOpen",
         "winusbHandle",
         "Lcom/sun/jna/Pointer;",
         "getWinusbHandle",
         "()Lcom/sun/jna/Pointer;",
         "writeStart",
         "",
         "getWriteStart",
         "()Ljava/lang/Long;",
         "setWriteStart",
         "(Ljava/lang/Long;)V",
         "Ljava/lang/Long;",
         "preincrementIncomingPacketCounter",
         "eds-communication-bike3"
   }
)
public final class UsbCommunicationState {
   private int toBrcMtuSize = -1;
   private int fromBrcMtuSize = -1;
   @Nullable
   private String devicePath;
   @NotNull
   private final DeviceData deviceData = new DeviceData();
   private boolean usbOpen;
   private byte brcUsbProtocolVersion;
   private boolean bssSupportedByBrc;
   private volatile boolean isStateMachineRunning;
   private volatile boolean disconnectForShutdown;
   @NotNull
   private final Object connectLock = new Object();
   @Nullable
   private Long writeStart;
   private int incomingPacketCounter;

   public final int getToBrcMtuSize() {
      return this.toBrcMtuSize;
   }

   public final void setToBrcMtuSize(int $set$$$) {
      this.toBrcMtuSize = $set$$$;
   }

   public final int getFromBrcMtuSize() {
      return this.fromBrcMtuSize;
   }

   public final void setFromBrcMtuSize(int $set$$$) {
      this.fromBrcMtuSize = $set$$$;
   }

   @Nullable
   public final String getDevicePath() {
      return this.devicePath;
   }

   public final void setDevicePath(@Nullable String $set$$$) {
      this.devicePath = $set$$$;
   }

   @NotNull
   public final DeviceData getDeviceData() {
      return this.deviceData;
   }

   public final boolean getUsbOpen() {
      return this.usbOpen;
   }

   public final void setUsbOpen(boolean $set$$$) {
      this.usbOpen = $set$$$;
   }

   public final byte getBrcUsbProtocolVersion() {
      return this.brcUsbProtocolVersion;
   }

   public final void setBrcUsbProtocolVersion(byte $set$$$) {
      this.brcUsbProtocolVersion = $set$$$;
   }

   public final boolean getBssSupportedByBrc() {
      return this.bssSupportedByBrc;
   }

   public final void setBssSupportedByBrc(boolean $set$$$) {
      this.bssSupportedByBrc = $set$$$;
   }

   public final boolean isStateMachineRunning() {
      return this.isStateMachineRunning;
   }

   public final void setStateMachineRunning(boolean $set$$$) {
      this.isStateMachineRunning = $set$$$;
   }

   public final boolean getDisconnectForShutdown() {
      return this.disconnectForShutdown;
   }

   public final void setDisconnectForShutdown(boolean $set$$$) {
      this.disconnectForShutdown = $set$$$;
   }

   @NotNull
   public final Object getConnectLock() {
      return this.connectLock;
   }

   @Nullable
   public final Long getWriteStart() {
      return this.writeStart;
   }

   public final void setWriteStart(@Nullable Long $set$$$) {
      this.writeStart = $set$$$;
   }

   public final int getIncomingPacketCounter() {
      return this.incomingPacketCounter;
   }

   public final void setIncomingPacketCounter(int $set$$$) {
      this.incomingPacketCounter = $set$$$;
   }

   public final int preincrementIncomingPacketCounter() {
      this.incomingPacketCounter++;
      return this.incomingPacketCounter;
   }

   @Nullable
   public final Pointer getWinusbHandle() {
      return this.deviceData.WinusbHandle;
   }
}
