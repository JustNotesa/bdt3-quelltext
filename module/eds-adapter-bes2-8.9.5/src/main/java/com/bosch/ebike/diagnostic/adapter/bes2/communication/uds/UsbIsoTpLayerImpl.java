package com.bosch.ebike.diagnostic.adapter.bes2.communication.uds;

import com.bosch.ebike.diagnostic.adapter.bes2.communication.uds.definitions.UsbTransportType;
import com.bosch.ebike.diagnostic.adapter.bes2.communication.uds.swpa.HmiFreeBufferLength;
import com.bosch.ebike.diagnostic.adapter.bes2.communication.uds.swpa.HmiMessageAcknowledgeNumber;
import com.bosch.ebike.diagnostic.adapter.bes2.communication.uds.swpa.HmiMessageSequenceNumber;
import com.bosch.ebike.diagnostic.adapter.bes2.communication.uds.swpa.SyncMessageInputBuffer;
import com.bosch.ebike.diagnostic.adapter.bes2.communication.uds.swpa.UsbSwpaTransport;
import com.bosch.ebike.diagnostic.adapter.bes2.communication.uds.utils.IsoTpUtils;
import com.bosch.ebike.diagnostic.adapter.bes2.communication.uds.utils.UdsUtils;
import com.bosch.ebike.diagnostic.base.domain.communication.usb.hid.Hid;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.communication.uds.BuiDevice;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.DelayKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\n\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0005\n\u0002\b?\b\u0007\u0018\u0000 z2\u00020\u0001:\u0001zB\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J(\u00105\u001a\u0002062\u0006\u00107\u001a\u0002082\u0006\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020\u0015H\u0002J\u0018\u0010>\u001a\u00020:2\u0006\u0010?\u001a\u0002082\u0006\u0010@\u001a\u00020:H\u0002J\u0010\u0010A\u001a\u0002062\u0006\u0010B\u001a\u00020:H\u0002J\b\u0010C\u001a\u000206H\u0002J\u0010\u0010D\u001a\u00020\u00062\u0006\u0010E\u001a\u000208H\u0016J\b\u0010F\u001a\u000206H\u0016J\u0010\u0010G\u001a\u00020:2\u0006\u0010H\u001a\u00020:H\u0002J\u0018\u0010I\u001a\u00020:2\u0006\u0010J\u001a\u00020:2\u0006\u0010H\u001a\u00020:H\u0002J\b\u0010K\u001a\u000206H\u0016J\b\u0010L\u001a\u00020\u0006H\u0002J\u000e\u0010L\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0006J\u0010\u0010M\u001a\u00020\u00152\u0006\u0010N\u001a\u00020<H\u0002J \u0010O\u001a\u00020:2\u0006\u0010P\u001a\u0002082\u0006\u0010Q\u001a\u0002082\u0006\u0010R\u001a\u00020:H\u0002J\b\u0010S\u001a\u00020:H\u0002J1\u0010T\u001a\u00020:2\u0006\u00107\u001a\u0002082\u0006\u0010U\u001a\u0002082\u0006\u0010J\u001a\u00020:2\u0006\u0010H\u001a\u00020:H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010VJ9\u0010W\u001a\u00020:2\u0006\u00107\u001a\u0002082\u0006\u0010U\u001a\u0002082\u0006\u0010J\u001a\u00020:2\u0006\u0010X\u001a\u00020:2\u0006\u0010Y\u001a\u00020\u0015H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010ZJ\u0010\u0010[\u001a\u00020\f2\u0006\u0010N\u001a\u00020\fH\u0016J\b\u0010\\\u001a\u000206H\u0002J0\u0010]\u001a\u0002062\u0006\u00107\u001a\u0002082\u0006\u0010J\u001a\u00020:2\u0006\u0010^\u001a\u00020\f2\u0006\u0010_\u001a\u00020\f2\u0006\u0010`\u001a\u00020\fH\u0002J(\u0010a\u001a\u0002062\u0006\u00107\u001a\u0002082\u0006\u0010U\u001a\u0002082\u0006\u0010J\u001a\u00020:2\u0006\u0010b\u001a\u00020:H\u0002J)\u0010c\u001a\u00020:2\u0006\u00107\u001a\u0002082\u0006\u0010U\u001a\u0002082\u0006\u0010J\u001a\u00020:H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010dJ\u0010\u0010e\u001a\u00020\u00152\u0006\u0010P\u001a\u000208H\u0002J\u0010\u0010f\u001a\u00020:2\u0006\u0010B\u001a\u00020:H\u0002J)\u0010g\u001a\u00020:2\u0006\u00107\u001a\u0002082\u0006\u0010U\u001a\u0002082\u0006\u0010J\u001a\u00020:H\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010dJ)\u0010h\u001a\u00020:2\u0006\u00107\u001a\u0002082\u0006\u0010U\u001a\u0002082\u0006\u0010J\u001a\u00020:H\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010dJ)\u0010i\u001a\u00020:2\u0006\u00107\u001a\u0002082\u0006\u0010U\u001a\u0002082\u0006\u0010J\u001a\u00020:H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010dJ\u0018\u0010j\u001a\u00020:2\u0006\u00107\u001a\u0002082\u0006\u0010J\u001a\u00020:H\u0002J\u0010\u0010k\u001a\u0002062\u0006\u0010l\u001a\u00020\u0010H\u0016J\b\u0010m\u001a\u000206H\u0016J\u0010\u0010n\u001a\u0002062\u0006\u0010o\u001a\u000208H\u0002J\u000e\u0010p\u001a\u0002062\u0006\u0010q\u001a\u00020\fJ\u000e\u0010r\u001a\u0002062\u0006\u00104\u001a\u00020\u0010J\b\u0010s\u001a\u000206H\u0016J\u0011\u0010t\u001a\u000206H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010uJ)\u0010v\u001a\u00020:2\u0006\u00107\u001a\u0002082\u0006\u0010U\u001a\u0002082\u0006\u0010J\u001a\u00020:H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010dJ\u0018\u0010w\u001a\u00020\u00152\u0006\u0010B\u001a\u00020:2\u0006\u0010x\u001a\u00020\u0015H\u0002J\u0018\u0010y\u001a\u00020\u00152\u0006\u00107\u001a\u0002082\u0006\u0010J\u001a\u00020:H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0011\u001a\u00020\u00068F\u00a2\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\nX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0010X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u001c\u001a\u00020\u00158BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u000e\u0010\u001e\u001a\u00020\u0010X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001e\u0010 \u001a\u00020!8\u0006@\u0006X\u0087.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u000e\u0010&\u001a\u00020\fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001a\u0010(\u001a\u00020\fX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001a\u0010-\u001a\u00020\fX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b.\u0010*\"\u0004\b/\u0010,R\u000e\u00100\u001a\u00020\fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u00101\u001a\u0004\u0018\u000102X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0010X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006{",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/communication/uds/UsbIsoTpLayerImpl;",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/communication/uds/UsbIsoTpLayer;",
         "hid",
         "Lcom/bosch/ebike/diagnostic/base/domain/communication/usb/hid/Hid;",
         "(Lcom/bosch/ebike/diagnostic/base/domain/communication/usb/hid/Hid;)V",
         "activeDevice",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/uds/BuiDevice;",
         "actualUsbTransportType",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/communication/uds/definitions/UsbTransportType;",
         "bui27xHidDelay",
         "",
         "bui350CanTimeout",
         "",
         "bui350HidDelay",
         "bui350HidTimeout",
         "customHidDelay",
         "",
         "device",
         "getDevice",
         "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/uds/BuiDevice;",
         "deviceOpen",
         "",
         "generalHidDelay",
         "handshakeProtocol",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/communication/uds/HandshakeHmiProtocol;",
         "hidAdapter",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/communication/uds/HidAdapter;",
         "hidDelay",
         "isInterrupted",
         "()Z",
         "readTimeout",
         "selectedDevice",
         "settings",
         "Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;",
         "getSettings",
         "()Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;",
         "setSettings",
         "(Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;)V",
         "timeOutCan",
         "timeOutUsb",
         "timeoutPending",
         "getTimeoutPending",
         "()I",
         "setTimeoutPending",
         "(I)V",
         "timeoutPendingMax",
         "getTimeoutPendingMax",
         "setTimeoutPendingMax",
         "usbProtocolId",
         "usbTransportLayer",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/communication/uds/UsbTransportLayer;",
         "userDefinedCanTimeout",
         "waitTimeBetweenWriteRead",
         "addHidOverhead",
         "",
         "toCanId",
         "",
         "message",
         "",
         "udsMessageLength",
         "",
         "considerPciByte",
         "checkAndWaitForHidResponseFromExpectedCanId",
         "expectedCanId",
         "_hidResponse",
         "checkCanFrameFillerByteHandling",
         "hidTX",
         "closeHidDeviceHandle",
         "connectDevice",
         "pid",
         "disconnectDevice",
         "extractIsoTpResponseFromHidResponse",
         "hidResponse",
         "extractUdsResponseFromHidResponse",
         "udsRequest",
         "init",
         "initHidDevice",
         "initSlidingWindowProtocol",
         "protocolId",
         "receiveConsecutiveFrames",
         "txCanId",
         "rxCanId",
         "udsResponse",
         "receiveMessage",
         "receiveResponseCanMessage",
         "fromCanId",
         "(SS[B[BLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "receiveUdsResponseMessage",
         "hidBuffer",
         "flowControlFrameExpected",
         "(SS[B[BZLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "selectProtocol",
         "selectProtocolAndCloseDeviceOnError",
         "sendConsecutiveFrame",
         "frameLength",
         "dataBufferByteIndex",
         "frameSequenceNumber",
         "sendConsecutiveFrames",
         "_flowControlFrame",
         "sendFirstFrame",
         "(SS[BLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "sendFlowControlFrame",
         "sendMessage",
         "sendRequest",
         "sendRequestWithoutIsoTp",
         "sendSegmentedMessage",
         "sendSingleFrame",
         "setHidMessageInterval",
         "interval",
         "setHidMessageIntervalDefault",
         "setReadTimeout",
         "canID",
         "setUserdefinedCanReadTimeout",
         "timeout",
         "setWaitTimeBetweenWriteRead",
         "shutdown",
         "sleepForTesterPresentTimer",
         "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "waitForPendingUdsResponse",
         "writeMessage",
         "clearResponseBuffer",
         "writeNonSynchronizedRequest",
         "Companion",
         "eds-adapter-bes2"
   }
)
public final class UsbIsoTpLayerImpl implements UsbIsoTpLayer {
   @NotNull
   public static final UsbIsoTpLayerImpl.Companion Companion = new UsbIsoTpLayerImpl.Companion(null);
   @NotNull
   private final Hid hid;
   @Inject
   public Settings settings;
   private volatile boolean deviceOpen;
   @NotNull
   private final HidAdapter hidAdapter;
   @Nullable
   private UsbTransportLayer usbTransportLayer;
   private long waitTimeBetweenWriteRead;
   private long readTimeout;
   @NotNull
   private BuiDevice activeDevice;
   @NotNull
   private BuiDevice selectedDevice;
   private double generalHidDelay;
   private double bui27xHidDelay;
   private double bui350HidDelay;
   private long customHidDelay;
   private long hidDelay;
   private int bui350HidTimeout;
   private int bui350CanTimeout;
   private int timeOutUsb;
   private int timeOutCan;
   private int userDefinedCanTimeout;
   private int usbProtocolId;
   @NotNull
   private UsbTransportType actualUsbTransportType;
   @NotNull
   private final HandshakeHmiProtocol handshakeProtocol;
   private int timeoutPending;
   private int timeoutPendingMax;
   @NotNull
   private static final byte[] EMPTY_RESPONSE = new byte[0];
   private static final int TESTER_PRESENT_TIME_SLICE = 10;
   private static final int TIMEOUT_RX_CAN = 100;
   private static final int TIMEOUT_RX_CAN_NYON = 200;
   private static final int TIMEOUT_RX_CAN_BCT = 500;
   private static final int TIMEOUT_RX_USB_BOOT = 3000;
   private static final int TIMEOUT_RX_PENDING = 5000;
   private static final int TIMEOUT_RX_PENDING_MAX = 60000;
   private static final byte COMPAR_CAN_FRAME_FILLER_BYTE = 0;
   private static final boolean COMPAR_FILLER_BYTE_HANDLING = true;
   private static final Logger LOGGER = LoggerFactory.getLogger(UsbIsoTpLayerImpl.class);
   private static final int CONSECUTIVE_FRAME_SEPARATION_TIME = 5;
   private static final byte CONSECUTIVE_FRAME_BLOCK_SIZE = 16;
   private static final int FIRST_FRAME_DATA_SIZE = 6;
   private static final int CONSECUTIVE_FRAME_DATA_SIZE = 7;

   @Inject
   public UsbIsoTpLayerImpl(@NotNull Hid hid) {
      super();
      Intrinsics.checkNotNullParameter(hid, "hid");
      this.hid = hid;
      this.hidAdapter = new HidAdapterImpl(this.hid);
      this.readTimeout = 100L;
      this.activeDevice = BuiDevice.NONE;
      this.selectedDevice = BuiDevice.NONE;
      this.bui27xHidDelay = 10.0;
      this.bui350HidTimeout = BuiDevice.BUI350_APP.getTimeoutUsb();
      this.bui350CanTimeout = 200;
      this.timeOutUsb = 3000;
      this.timeOutCan = 100;
      this.usbProtocolId = 1;
      this.actualUsbTransportType = UsbTransportType.NOT_CONNECTED;
      this.handshakeProtocol = new HandshakeHmiProtocol(this.hidAdapter);
      this.timeoutPending = 5000;
      this.timeoutPendingMax = 60000;
   }

   @NotNull
   public final Settings getSettings() {
      if (this.settings != null) {
         return this.settings;
      }

      Intrinsics.throwUninitializedPropertyAccessException("settings");
      return null;
   }

   public final void setSettings(@NotNull Settings $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.settings = $set$$$;
   }

   @Override
   public void init() {
      this.generalHidDelay = this.getSettings().get(Setting.Bes2HidMessageInterval).doubleValue();
      LOGGER.info("Set general hid delay to {} ms", this.generalHidDelay);
      this.bui27xHidDelay = this.getSettings().get(Setting.Bes2Bui27xHidMessageInterval).doubleValue();
      LOGGER.info("Set Bui27x hid delay to {} ms", this.bui27xHidDelay);
      this.bui350HidDelay = this.getSettings().get(Setting.Bes2Bui350HidMessageInterval).doubleValue();
      LOGGER.info("Set Bui350 hid delay to {} ms", this.bui350HidDelay);
      this.bui350HidTimeout = this.getSettings().get(Setting.Bes2Bui350HidTimeout).intValue();
      LOGGER.info("Set Bui350 hid timeout to {} ms", this.bui350HidTimeout);
      this.bui350CanTimeout = this.getSettings().get(Setting.Bes2Bui350CanTimeout).intValue();
      LOGGER.info("Set Bui350 can timeout to {} ms", this.bui350CanTimeout);
      this.hidDelay = (long)(1000000 * this.generalHidDelay);
      this.customHidDelay = 0L;
      this.hid.init();
   }

   @Override
   public void shutdown() {
      this.disconnectDevice();
      this.hid.shutdown();
   }

   @NotNull
   public final synchronized BuiDevice getDevice() {
      LOGGER.trace("getDevice {}", this.activeDevice);
      return this.activeDevice;
   }

   @NotNull
   @Override
   public synchronized BuiDevice connectDevice(short pid) {
      this.closeHidDeviceHandle();
      BuiDevice device = BuiDevice.fromPid(pid);
      BuiDevice connectedDevice;
      if (device != BuiDevice.NONE) {
         Intrinsics.checkNotNullExpressionValue(device, "device");
         this.initHidDevice(device);
         connectedDevice = this.activeDevice;
      } else {
         connectedDevice = BuiDevice.NONE;
      }

      return connectedDevice;
   }

   @Override
   public synchronized void setHidMessageInterval(long interval) {
      this.customHidDelay = interval;
      this.hidAdapter.setMinimumMessageInterval(interval);
   }

   @Override
   public synchronized void setHidMessageIntervalDefault() {
      this.customHidDelay = 0L;
      this.hidAdapter.setMinimumMessageInterval(this.hidDelay);
   }

   public final synchronized void setWaitTimeBetweenWriteRead(long waitTimeBetweenWriteRead) {
      this.waitTimeBetweenWriteRead = waitTimeBetweenWriteRead;
   }

   @NotNull
   public final synchronized BuiDevice initHidDevice(@NotNull BuiDevice device) {
      Intrinsics.checkNotNullParameter(device, "device");
      this.selectedDevice = device;
      return this.initHidDevice();
   }

   private final BuiDevice initHidDevice() {
      int iResult = this.hidAdapter.initHidDevice(this.selectedDevice.getVid(), this.selectedDevice.getPid());
      LOGGER.info("initHidDevice {} = {}", this.selectedDevice, iResult);
      if (iResult == 1) {
         this.activeDevice = this.selectedDevice;
         this.deviceOpen = true;
         this.timeOutUsb = this.activeDevice != BuiDevice.BUI350_APP && this.activeDevice != BuiDevice.BUI350_FBL
            ? this.selectedDevice.getTimeoutUsb()
            : this.bui350HidTimeout;
      } else {
         this.activeDevice = BuiDevice.NONE;
         this.timeOutUsb = 3000;
         this.deviceOpen = false;
      }

      switch (UsbIsoTpLayerImpl.WhenMappings.$EnumSwitchMapping$0[this.activeDevice.ordinal()]) {
         case 1:
         case 2:
         case 3:
         case 4:
         case 5:
         case 6:
         case 7:
         case 8:
            this.timeOutCan = 100;
            this.selectProtocolAndCloseDeviceOnError();
            break;
         case 9:
         case 10:
            this.timeOutCan = this.bui350CanTimeout;
            this.selectProtocolAndCloseDeviceOnError();
            break;
         case 11:
         case 12:
            this.timeOutCan = 500;
            this.selectProtocolAndCloseDeviceOnError();
            break;
         case 13:
         case 14:
            this.timeOutCan = 200;
            this.selectProtocolAndCloseDeviceOnError();
            break;
         case 15:
         case 16:
         case 17:
         case 18:
            LOGGER.info("Detected {} -> CloseHidDevice to free for MfgToolLib", this.activeDevice);
            this.closeHidDeviceHandle();
         case 19:
      }

      return this.activeDevice;
   }

   private final void selectProtocolAndCloseDeviceOnError() {
      if (this.selectProtocol(this.usbProtocolId) < 0) {
         LOGGER.error("Detected {} -> Handshake failed with error {}", this.activeDevice, this.usbProtocolId);
         this.closeHidDeviceHandle();
      }
   }

   @Override
   public synchronized int selectProtocol(int protocolId) {
      int iProtocolResult = 0;
      this.usbProtocolId = protocolId;
      // REKONSTRUIERT aus Bytecode: Vineflower hatte den handshakeHMI-Aufruf hinter die Zuweisung verschoben (Aufruf genau einmal)
      UsbTransportType actualUsbTransportTypeValue = this.handshakeProtocol.handshakeHMI(protocolId);
      Intrinsics.checkNotNullExpressionValue(actualUsbTransportTypeValue, "handshakeProtocol.handshakeHMI(protocolId)");
      this.actualUsbTransportType = actualUsbTransportTypeValue;
      LOGGER.debug("'actualUsbTransportType' is now '{}'", this.actualUsbTransportType);

      return switch (UsbIsoTpLayerImpl.WhenMappings.$EnumSwitchMapping$1[this.actualUsbTransportType.ordinal()]) {
         case 1 -> {
            this.usbTransportLayer = new UsbLegacyTransport(this.hidAdapter);
            yield 0;
         }
         case 2 -> this.initSlidingWindowProtocol((byte)2) ? 0 : -1;
         case 3 -> this.initSlidingWindowProtocol((byte)3) ? 0 : -1;
         case 4 -> this.initSlidingWindowProtocol((byte)4) ? 0 : -1;
         default -> -1;
      };
   }

   private final boolean initSlidingWindowProtocol(byte protocolId) {
      this.hidDelay = this.activeDevice.isNyon()
         ? (long)(1000000 * this.bui27xHidDelay)
         : (this.activeDevice.isBui35x() ? (long)(1000000 * this.bui350HidDelay) : (long)(1000000 * this.generalHidDelay));
      this.hidAdapter.setMinimumMessageInterval(this.customHidDelay != 0L ? this.customHidDelay : this.hidDelay);
      this.usbTransportLayer = new UsbSwpaTransport(
         this.hidAdapter,
         new SyncMessageInputBuffer(),
         new HmiFreeBufferLength(),
         new HmiMessageSequenceNumber(),
         new HmiMessageAcknowledgeNumber(),
         (short)58,
         protocolId
      );
      UsbTransportLayer usbTransportLayerValue = this.usbTransportLayer;
      Intrinsics.checkNotNull(
         this.usbTransportLayer, "null cannot be cast to non-null type com.bosch.ebike.diagnostic.adapter.bes2.communication.uds.swpa.UsbSwpaTransport"
      );
      return ((UsbSwpaTransport)usbTransportLayerValue).initCommunication(3000L, protocolId);
   }

   @Override
   public synchronized void disconnectDevice() {
      this.closeHidDeviceHandle();
      this.activeDevice = BuiDevice.NONE;
   }

   private final void closeHidDeviceHandle() {
      if (this.deviceOpen) {
         LOGGER.info("Close hid device");
         this.hidAdapter.closeHidDevice();
         this.deviceOpen = false;
      }

      BuiDevice[] activeDevicesArray = new BuiDevice[]{BuiDevice.BUI270_FBL, BuiDevice.BUI270_STO, BuiDevice.BUI275_FBL, BuiDevice.BUI275_STO};
      List activeDevices = CollectionsKt.listOf(activeDevicesArray);
      if (!activeDevices.contains(this.activeDevice)) {
         this.activeDevice = BuiDevice.NONE;
      }

      this.timeOutUsb = 3000;
   }

   @Nullable
   @Override
   public Object sendRequestWithoutIsoTp(short toCanId, short fromCanId, @NotNull byte[] udsRequest, @NotNull Continuation<byte[]> continuation) {
      UsbIsoTpLayerImpl.sendRequestWithoutIsoTp$1 $continuation;
      label72: {
         if ((Object)continuation instanceof UsbIsoTpLayerImpl.sendRequestWithoutIsoTp$1) {
            $continuation = (UsbIsoTpLayerImpl.sendRequestWithoutIsoTp$1)(Object)continuation;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label72;
            }
         }

         $continuation = new UsbIsoTpLayerImpl.sendRequestWithoutIsoTp$1(this, continuation);
      }

      Object $result = $continuation.result;
      Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            byte[] udsResponse = new byte[0];
            this.setReadTimeout((short)toCanId);
            switch (UsbIsoTpLayerImpl.WhenMappings.$EnumSwitchMapping$1[this.actualUsbTransportType.ordinal()]) {
               case 1:
               case 2:
               case 4:
                  byte[] hidResponse = this.sendSingleFrame((short)toCanId, udsRequest);
                  if (hidResponse.length == 0) {
                     return udsResponse;
                  } else {
                     short toCanIdValue = (short)toCanId;
                     short fromCanIdValue = (short)fromCanId;
                     $continuation.label = 1;
                     Object receiveResponseResult = this.receiveUdsResponseMessage(toCanIdValue, fromCanIdValue, udsRequest, hidResponse, false, (Continuation)$continuation);
                     if (receiveResponseResult == coroutineSuspended) {
                        return coroutineSuspended;
                     }

                     return (byte[])receiveResponseResult;
                  }
               case 3:
                  short requestToCanId = (short)toCanId;
                  short requestFromCanId = (short)fromCanId;
                  $continuation.label = 2;
                  Object sendRequestResult = this.sendRequest(requestToCanId, requestFromCanId, udsRequest, (Continuation)$continuation);
                  if (sendRequestResult == coroutineSuspended) {
                     return coroutineSuspended;
                  }

                  return (byte[])sendRequestResult;
               case 5:
               case 6:
               case 7:
                  this.closeHidDeviceHandle();
                  BuiDevice mode = this.initHidDevice();
                  if (mode != BuiDevice.NONE
                     && mode != BuiDevice.BUI270_FBL
                     && mode != BuiDevice.BUI275_FBL
                     && mode != BuiDevice.BUI270_STO
                     && mode != BuiDevice.BUI275_STO) {
                     short retryToCanId = (short)toCanId;
                     short retryFromCanId = (short)fromCanId;
                     $continuation.label = 3;
                     Object retryResult = this.sendRequestWithoutIsoTp(retryToCanId, retryFromCanId, udsRequest, (Continuation)$continuation);
                     if (retryResult == coroutineSuspended) {
                        return coroutineSuspended;
                     }

                     return (byte[])retryResult;
                  }

                  return udsResponse;
               default:
                  return udsResponse;
            }
         case 1:
            ResultKt.throwOnFailure($result);
            return (byte[])$result;
         case 2:
            ResultKt.throwOnFailure($result);
            return (byte[])$result;
         case 3:
            ResultKt.throwOnFailure($result);
            return (byte[])$result;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }
   }

   @Nullable
   @Override
   public Object sendRequest(short toCanId, short fromCanId, @NotNull byte[] udsRequest, @NotNull Continuation<byte[]> continuation) {
      UsbIsoTpLayerImpl.sendRequest$1 $continuation;
      label67: {
         if ((Object)continuation instanceof UsbIsoTpLayerImpl.sendRequest$1) {
            $continuation = (UsbIsoTpLayerImpl.sendRequest$1)(Object)continuation;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label67;
            }
         }

         $continuation = new UsbIsoTpLayerImpl.sendRequest$1(this, continuation);
      }

      Object suspendResult;
      label70: {
         byte[] hidResponse;
         byte[] udsResponse;
         Object coroutineSuspended;
         label58: {
            Object $result = $continuation.result;
            coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  hidResponse = EMPTY_RESPONSE;
                  udsResponse = EMPTY_RESPONSE;
                  this.setReadTimeout((short)toCanId);
                  int requestLength = udsRequest.length;
                  if (1 <= requestLength ? requestLength < 8 : false) {
                     hidResponse = this.sendSingleFrame((short)toCanId, udsRequest);
                     break label58;
                  }

                  if (udsRequest.length <= 7) {
                     break label58;
                  }

                  short toCanIdValue = (short)toCanId;
                  short fromCanIdValue = (short)fromCanId;
                  $continuation.L$0 = this;
                  $continuation.L$1 = udsRequest;
                  $continuation.L$2 = udsResponse;
                  $continuation.S$0 = toCanId;
                  $continuation.S$1 = fromCanId;
                  $continuation.label = 1;
                  suspendResult = this.sendSegmentedMessage(toCanIdValue, fromCanIdValue, udsRequest, (Continuation)$continuation);
                  if (suspendResult == coroutineSuspended) {
                     return coroutineSuspended;
                  }
                  break;
               case 1:
                  fromCanId = $continuation.S$1;
                  toCanId = $continuation.S$0;
                  udsResponse = (byte[])$continuation.L$2;
                  udsRequest = (byte[])$continuation.L$1;

                  ResultKt.throwOnFailure($result);
                  suspendResult = $result;
                  break;
               case 2:
                  ResultKt.throwOnFailure($result);
                  suspendResult = $result;
                  break label70;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            hidResponse = (byte[])suspendResult;
         }

         if (hidResponse.length == 0) {
            return udsResponse;
         }

         short toCanIdValue = (short)toCanId;
         short fromCanIdValue = (short)fromCanId;
         $continuation.L$0 = null;
         $continuation.L$1 = null;
         $continuation.L$2 = null;
         $continuation.label = 2;
         suspendResult = this.receiveResponseCanMessage(toCanIdValue, fromCanIdValue, udsRequest, hidResponse, (Continuation)$continuation);
         if (suspendResult == coroutineSuspended) {
            return coroutineSuspended;
         }
      }

      byte[] udsResponse = (byte[])suspendResult;
      return udsResponse;
   }

   @Override
   public boolean writeNonSynchronizedRequest(short toCanId, @NotNull byte[] udsRequest) {
      Intrinsics.checkNotNullParameter(udsRequest, "udsRequest");
      byte[] hidTX = new byte[64];
      int requestLength = udsRequest.length;
      if (1 <= requestLength ? requestLength < 8 : false) {
         this.addHidOverhead(toCanId, hidTX, (byte)udsRequest.length, true);
         hidTX[4] = (byte)udsRequest.length;
         System.arraycopy(udsRequest, 0, hidTX, 5, udsRequest.length);
         return this.writeMessage(hidTX, false);
      } else {
         return false;
      }
   }

   private final byte[] sendSingleFrame(short toCanId, byte[] udsRequest) {
      byte[] hidRequest = new byte[64];
      int size = Math.min(udsRequest.length, 59);
      hidRequest[0] = 0;
      hidRequest[1] = (byte)(toCanId & 0xFF00);
      hidRequest[2] = (byte)(toCanId & 0xFF);
      hidRequest[3] = (byte)(size + 1);
      hidRequest[4] = (byte)size;
      System.arraycopy(udsRequest, 0, hidRequest, 5, size);
      return this.sendMessage(hidRequest);
   }

   private final Object sendSegmentedMessage(short toCanId, short fromCanId, byte[] udsRequest, Continuation<byte[]> continuation) {
      UsbIsoTpLayerImpl.sendSegmentedMessage$1 $continuation;
      label26: {
         if ((Object)continuation instanceof UsbIsoTpLayerImpl.sendSegmentedMessage$1) {
            $continuation = (UsbIsoTpLayerImpl.sendSegmentedMessage$1)(Object)continuation;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label26;
            }
         }

         $continuation = new UsbIsoTpLayerImpl.sendSegmentedMessage$1(this, continuation);
      }

      Object flowControlFrameRaw;
      Object $result = $continuation.result;
      Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      label21:
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            switch (UsbIsoTpLayerImpl.WhenMappings.$EnumSwitchMapping$1[this.actualUsbTransportType.ordinal()]) {
               case 1:
                  short toCanIdValue = (short)toCanId;
                  short fromCanIdValue = (short)fromCanId;
                  $continuation.L$0 = this;
                  $continuation.L$1 = udsRequest;
                  $continuation.S$0 = toCanId;
                  $continuation.S$1 = fromCanId;
                  $continuation.label = 1;
                  flowControlFrameRaw = this.sendFirstFrame(toCanIdValue, fromCanIdValue, udsRequest, (Continuation)$continuation);
                  if (flowControlFrameRaw == coroutineSuspended) {
                     return coroutineSuspended;
                  }
                  break label21;
               case 2:
               case 3:
               case 4:
                  if (this.usbTransportLayer instanceof UsbSwpaTransport) {
                     UsbTransportLayer usbTransportLayerValue = this.usbTransportLayer;
                     Intrinsics.checkNotNull(
                        this.usbTransportLayer,
                        "null cannot be cast to non-null type com.bosch.ebike.diagnostic.adapter.bes2.communication.uds.swpa.UsbSwpaTransport"
                     );
                     byte[] segmentedMessageResult = ((UsbSwpaTransport)usbTransportLayerValue).sendSegmentedMessage((short)toCanId, (short)fromCanId, udsRequest, this.timeOutUsb);
                     Intrinsics.checkNotNullExpressionValue(segmentedMessageResult, "usbTransportLayer as Usb\u2026     timeOutUsb.toLong())");
                     return segmentedMessageResult;
                  }
               case 5:
               case 6:
               case 7:
               default:
                  return EMPTY_RESPONSE;
            }
         case 1:
            fromCanId = $continuation.S$1;
            toCanId = $continuation.S$0;
            udsRequest = (byte[])$continuation.L$1;

            ResultKt.throwOnFailure($result);
            flowControlFrameRaw = $result;
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      byte[] flowControlFrame = (byte[])flowControlFrameRaw;
      this.sendConsecutiveFrames((short)toCanId, (short)fromCanId, udsRequest, flowControlFrame);
      return this.receiveMessage();
   }

   private final Object sendFirstFrame(short toCanId, short fromCanId, byte[] udsRequest, Continuation<byte[]> continuation) {
      UsbIsoTpLayerImpl.sendFirstFrame$1 $continuation;
      label46: {
         if ((Object)continuation instanceof UsbIsoTpLayerImpl.sendFirstFrame$1) {
            $continuation = (UsbIsoTpLayerImpl.sendFirstFrame$1)(Object)continuation;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label46;
            }
         }

         $continuation = new UsbIsoTpLayerImpl.sendFirstFrame$1(this, continuation);
      }

      Object $result = $continuation.result;
      Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Object udsResponseRaw;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            byte[] hidRequest = new byte[64];
            byte[] udsResponse = EMPTY_RESPONSE;
            this.addHidOverhead((short)toCanId, hidRequest, (byte)7, true);
            byte b1 = (byte)(udsRequest.length & 0xFF);
            byte b2 = (byte)((udsRequest.length >>> 8 & 15) + 16);
            hidRequest[4] = (byte)b2;
            hidRequest[5] = (byte)b1;
            System.arraycopy(udsRequest, 0, hidRequest, 6, 6);
            byte[] hidResponse = this.sendMessage(hidRequest);
            if (hidResponse.length == 0) {
               hidResponse = this.sendMessage(hidRequest);
            }

            if (hidResponse.length == 0) {
               return udsResponse;
            }

            short toCanIdValue = (short)toCanId;
            short fromCanIdValue = (short)fromCanId;
            $continuation.label = 1;
            udsResponseRaw = this.receiveUdsResponseMessage(toCanIdValue, fromCanIdValue, udsRequest, hidResponse, true, (Continuation)$continuation);
            if (udsResponseRaw == coroutineSuspended) {
               return coroutineSuspended;
            }
            break;
         case 1:
            ResultKt.throwOnFailure($result);
            udsResponseRaw = $result;
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      byte[] udsResponse = (byte[])udsResponseRaw;
      return udsResponse;
   }

   private final void sendConsecutiveFrames(short toCanId, short fromCanId, byte[] udsRequest, byte[] _flowControlFrame) {
      byte[] flowControlFrame = _flowControlFrame;
      if (UdsUtils.handleFlowControlFrame(flowControlFrame)) {
         byte blockSize = flowControlFrame[1];
         long separationTime = flowControlFrame[2] & 0xFF;
         int frameCount = (udsRequest.length - 6) / 7;
         int lastFrameLength = (udsRequest.length - 6) % 7;
         int dataBufferByteIndex = 6;
         int frameSequenceNumber = 1;
         int consecutiveFramesSentCount = 0;

         while (frameCount-- > 0) {
            this.sendConsecutiveFrame(toCanId, udsRequest, 7, dataBufferByteIndex, frameSequenceNumber);
            dataBufferByteIndex += 7;
            frameSequenceNumber++;
            consecutiveFramesSentCount++;
            if (separationTime > 1L) {
               UdsUtils.waitMilliSeconds(separationTime);
            }

            if (blockSize > 0 && consecutiveFramesSentCount == blockSize) {
               byte[] hidRx = this.receiveMessage();
               if (IsoTpUtils.isFromCanId(fromCanId, hidRx)) {
                  flowControlFrame = this.extractIsoTpResponseFromHidResponse(hidRx);
                  if (!UdsUtils.handleFlowControlFrame(flowControlFrame)) {
                     LOGGER.error("Flow control frame expected, but not received");
                     return;
                  }

                  consecutiveFramesSentCount = 0;
               }
            }
         }

         if (lastFrameLength > 0) {
            this.sendConsecutiveFrame(toCanId, udsRequest, lastFrameLength, dataBufferByteIndex, frameSequenceNumber);
         }
      }
   }

   private final void sendConsecutiveFrame(short toCanId, byte[] udsRequest, int frameLength, int dataBufferByteIndex, int frameSequenceNumber) {
      byte[] hidRequest = new byte[64];
      this.addHidOverhead(toCanId, hidRequest, (byte)(frameLength + 1), false);
      hidRequest[4] = (byte)(frameSequenceNumber % 16 + 32);
      System.arraycopy(udsRequest, dataBufferByteIndex, hidRequest, 5, frameLength);
      if (!this.writeMessage(hidRequest, true)) {
         LOGGER.error("Transmission of consecutive frame failed");
      }
   }

   private final Object receiveResponseCanMessage(short toCanId, short fromCanId, byte[] udsRequest, byte[] hidResponse, Continuation<byte[]> $completion) {
      if (!IsoTpUtils.isHidDevice(toCanId) && IsoTpUtils.isFirstFrame(hidResponse)) {
         int responseLength = IsoTpUtils.getDataLengthFromFirstFrame(hidResponse);
         byte[] udsResponse = new byte[responseLength];
         System.arraycopy(hidResponse, 6, udsResponse, 0, 6);
         return this.sendFlowControlFrame(toCanId) ? this.receiveConsecutiveFrames(toCanId, fromCanId, udsResponse) : EMPTY_RESPONSE;
      } else {
         return this.receiveUdsResponseMessage(toCanId, fromCanId, udsRequest, hidResponse, false, $completion);
      }
   }

   private final byte[] receiveConsecutiveFrames(short txCanId, short rxCanId, byte[] udsResponse) {
      int frameCount = (udsResponse.length - 6) / 7;
      int lastFrameLength = (udsResponse.length - 6) % 7;
      int udsResponseIndex = 6;
      int frameIndex = 0;
      int timeOutCounter = 0;

      while (frameIndex < frameCount && timeOutCounter < 20) {
         byte[] hidResponse = this.receiveMessage();
         if (IsoTpUtils.isFromCanId(rxCanId, hidResponse)) {
            frameIndex++;
            timeOutCounter = 0;
            System.arraycopy(hidResponse, 5, udsResponse, udsResponseIndex, 7);
            udsResponseIndex += 7;
            if (frameIndex % 16 == 0) {
               this.sendFlowControlFrame(txCanId);
            }
         } else {
            LOGGER.error("Timeout waiting for consecutive frame.");
            timeOutCounter++;
         }
      }

      if (timeOutCounter != 0) {
         LOGGER.error("Error while receiving consecutive frames.");
         return EMPTY_RESPONSE;
      }

      if (lastFrameLength > 0) {
         byte[] hidResponse = this.receiveMessage();
         if (hidResponse.length == 0) {
            LOGGER.error("Timeout waiting for final consecutive frame.");
            return EMPTY_RESPONSE;
         }

         System.arraycopy(hidResponse, 5, udsResponse, udsResponseIndex, lastFrameLength);
      }

      return udsResponse;
   }

   private final boolean sendFlowControlFrame(short txCanId) {
      byte[] txHid = new byte[64];
      this.addHidOverhead(txCanId, txHid, (byte)3, false);
      txHid[4] = 48;
      txHid[5] = 16;
      txHid[6] = 5;
      return this.writeMessage(txHid, false);
   }

   private final Object receiveUdsResponseMessage(
      short toCanId, short fromCanId, byte[] udsRequest, byte[] hidBuffer, boolean flowControlFrameExpected, Continuation<byte[]> continuation
   ) {
      UsbIsoTpLayerImpl.receiveUdsResponseMessage$1 $continuation;
      label49: {
         if ((Object)continuation instanceof UsbIsoTpLayerImpl.receiveUdsResponseMessage$1) {
            $continuation = (UsbIsoTpLayerImpl.receiveUdsResponseMessage$1)(Object)continuation;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label49;
            }
         }

         $continuation = new UsbIsoTpLayerImpl.receiveUdsResponseMessage$1(this, continuation);
      }

      Object $result = $continuation.result;
      Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Object suspendResult;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            byte[] hidResponse = this.checkAndWaitForHidResponseFromExpectedCanId((short)fromCanId, hidBuffer);
            byte[] udsResponse = EMPTY_RESPONSE;
            if (IsoTpUtils.getResponseLengthFromHidResponse(hidResponse) <= 0) {
               return udsResponse;
            }

            if (!IsoTpUtils.isFromCanId((short)fromCanId, hidResponse)) {
               short toCanIdValue = (short)toCanId;
               short fromCanIdValue = (short)fromCanId;
               $continuation.label = 1;
               suspendResult = this.waitForPendingUdsResponse(toCanIdValue, fromCanIdValue, udsRequest, (Continuation)$continuation);
               if (suspendResult == coroutineSuspended) {
                  return coroutineSuspended;
               }

               return (byte[])suspendResult;
            }

            if (flowControlFrameExpected && IsoTpUtils.isFlowControlFrame(hidResponse)) {
               udsResponse = new byte[hidResponse[3]];
               System.arraycopy(hidResponse, 4, udsResponse, 0, udsResponse.length);
               return udsResponse;
            }

            udsResponse = this.extractUdsResponseFromHidResponse(udsRequest, hidResponse);
            if (!UdsUtils.isPendingResponse(udsResponse)) {
               return udsResponse;
            }

            short pendingToCanId = (short)toCanId;
            short pendingFromCanId = (short)fromCanId;
            $continuation.label = 2;
            suspendResult = this.waitForPendingUdsResponse(pendingToCanId, pendingFromCanId, udsRequest, (Continuation)$continuation);
            if (suspendResult == coroutineSuspended) {
               return coroutineSuspended;
            }
            break;
         case 1:
            ResultKt.throwOnFailure($result);
            return (byte[])$result;
         case 2:
            ResultKt.throwOnFailure($result);
            suspendResult = $result;
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      return (byte[])suspendResult;
   }

   private final byte[] checkAndWaitForHidResponseFromExpectedCanId(short expectedCanId, byte[] _hidResponse) {
      byte[] hidResponse = _hidResponse;

      for (long timeout = System.currentTimeMillis() + this.readTimeout; System.currentTimeMillis() < timeout; hidResponse = this.receiveMessage()) {
         if (IsoTpUtils.getResponseLengthFromHidResponse(hidResponse) > 0 && IsoTpUtils.isFromCanId(expectedCanId, hidResponse)) {
            return hidResponse;
         }
      }

      LOGGER.debug("Timeout while waiting for a hid response from CAN id {}.", expectedCanId);
      return EMPTY_RESPONSE;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private final Object waitForPendingUdsResponse(short toCanId, short fromCanId, byte[] udsRequest, Continuation<byte[]> continuation) {
      UsbIsoTpLayerImpl.waitForPendingUdsResponse$1 $continuation;
      label71: {
         if ((Object)continuation instanceof UsbIsoTpLayerImpl.waitForPendingUdsResponse$1) {
            $continuation = (UsbIsoTpLayerImpl.waitForPendingUdsResponse$1)(Object)continuation;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label71;
            }
         }

         $continuation = new UsbIsoTpLayerImpl.waitForPendingUdsResponse$1(this, continuation);
      }

      Object $result = $continuation.result;
      Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      byte[] udsResponse;
      long currentTime;
      long serviceTimeout;
      long responseTimeout;
      boolean pending;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            udsResponse = EMPTY_RESPONSE;
            currentTime = System.currentTimeMillis();
            serviceTimeout = currentTime + this.timeoutPendingMax;
            responseTimeout = currentTime + this.timeoutPending;
            pending = true;
            break;
         case 1:
            pending = $continuation.I$0 != 0;
            responseTimeout = $continuation.J$2;
            serviceTimeout = $continuation.J$1;
            currentTime = $continuation.J$0;
            fromCanId = $continuation.S$1;
            toCanId = $continuation.S$0;
            byte[] hidResponse = (byte[])$continuation.L$3;
            udsResponse = (byte[])$continuation.L$2;
            udsRequest = (byte[])$continuation.L$1;

            ResultKt.throwOnFailure($result);
            if (IsoTpUtils.isFromCanId((short)fromCanId, hidResponse) && IsoTpUtils.getResponseLengthFromHidResponse(hidResponse) > 0) {
               udsResponse = this.extractUdsResponseFromHidResponse(udsRequest, hidResponse);
               pending = UdsUtils.isPendingResponse(udsResponse);
               if (pending) {
                  responseTimeout = currentTime + this.timeoutPending;
               } else {
                  short toCanIdValue = (short)toCanId;
                  short fromCanIdValue = (short)fromCanId;
                  $continuation.L$0 = this;
                  $continuation.L$1 = udsRequest;
                  $continuation.L$2 = null;
                  $continuation.L$3 = null;
                  $continuation.S$0 = toCanId;
                  $continuation.S$1 = fromCanId;
                  $continuation.J$0 = currentTime;
                  $continuation.J$1 = serviceTimeout;
                  $continuation.J$2 = responseTimeout;
                  $continuation.Z$0 = pending;
                  $continuation.label = 2;
                  Object receiveResponseResult = this.receiveResponseCanMessage(toCanIdValue, fromCanIdValue, udsRequest, hidResponse, (Continuation)$continuation);
                  if (receiveResponseResult == coroutineSuspended) {
                     return coroutineSuspended;
                  }

                  udsResponse = (byte[])receiveResponseResult;
               }
            }
            break;
         case 2:
            pending = $continuation.Z$0;
            responseTimeout = $continuation.J$2;
            serviceTimeout = $continuation.J$1;
            currentTime = $continuation.J$0;
            fromCanId = $continuation.S$1;
            toCanId = $continuation.S$0;
            udsRequest = (byte[])$continuation.L$1;

            ResultKt.throwOnFailure($result);
            udsResponse = (byte[])$result;
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      while (
         (pending || !UdsUtils.isMatchingResponse(udsRequest, udsResponse))
            && currentTime < serviceTimeout
            && currentTime < responseTimeout
            && !this.isInterrupted()
      ) {
         byte[] hidResponse = this.receiveMessage();
         currentTime = System.currentTimeMillis();
         $continuation.L$0 = this;
         $continuation.L$1 = udsRequest;
         $continuation.L$2 = udsResponse;
         $continuation.L$3 = hidResponse;
         $continuation.S$0 = toCanId;
         $continuation.S$1 = fromCanId;
         $continuation.J$0 = currentTime;
         $continuation.J$1 = serviceTimeout;
         $continuation.J$2 = responseTimeout;
         $continuation.I$0 = pending ? 1 : 0;
         $continuation.label = 1;
         if (this.sleepForTesterPresentTimer($continuation) == coroutineSuspended) {
            return coroutineSuspended;
         }

         if (IsoTpUtils.isFromCanId((short)fromCanId, hidResponse) && IsoTpUtils.getResponseLengthFromHidResponse(hidResponse) > 0) {
            udsResponse = this.extractUdsResponseFromHidResponse(udsRequest, hidResponse);
            pending = UdsUtils.isPendingResponse(udsResponse);
            if (pending) {
               responseTimeout = currentTime + this.timeoutPending;
            } else {
               short responseToCanId = (short)toCanId;
               short responseFromCanId = (short)fromCanId;
               $continuation.L$0 = this;
               $continuation.L$1 = udsRequest;
               $continuation.L$2 = null;
               $continuation.L$3 = null;
               $continuation.S$0 = toCanId;
               $continuation.S$1 = fromCanId;
               $continuation.J$0 = currentTime;
               $continuation.J$1 = serviceTimeout;
               $continuation.J$2 = responseTimeout;
               $continuation.Z$0 = pending;
               $continuation.label = 2;
               Object receiveResponseResult = this.receiveResponseCanMessage(responseToCanId, responseFromCanId, udsRequest, hidResponse, (Continuation)$continuation);
               if (receiveResponseResult == coroutineSuspended) {
                  return coroutineSuspended;
               }

               udsResponse = (byte[])receiveResponseResult;
            }
         }
      }

      return udsResponse;
   }

   private final byte[] extractUdsResponseFromHidResponse(byte[] udsRequest, byte[] hidResponse) {
      int len = IsoTpUtils.getResponseLengthFromHidResponse(hidResponse);
      if (len > 59) {
         len = 59;
      }

      if (len == 1 && hidResponse[5] == 110 && udsRequest.length > 2 && hidResponse[6] == udsRequest[1] && hidResponse[7] == udsRequest[2]) {
         len = 3;
      }

      byte[] udsResponse = new byte[len];
      System.arraycopy(hidResponse, 5, udsResponse, 0, udsResponse.length);
      return UdsUtils.isMatchingResponse(udsRequest, udsResponse) ? udsResponse : EMPTY_RESPONSE;
   }

   private final Object sleepForTesterPresentTimer(Continuation<? super Unit> $completion) {
      Object delayResult = DelayKt.delay(10L, $completion);
      return delayResult == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? delayResult : Unit.INSTANCE;
   }

   private final boolean isInterrupted() {
      return Thread.currentThread().isInterrupted();
   }

   private final byte[] extractIsoTpResponseFromHidResponse(byte[] hidResponse) {
      byte[] isoTpResponse = EMPTY_RESPONSE;
      if (hidResponse.length >= 5 && hidResponse[3] > 0) {
         isoTpResponse = new byte[hidResponse[3]];
         System.arraycopy(hidResponse, 4, isoTpResponse, 0, isoTpResponse.length);
      }

      return isoTpResponse;
   }

   private final void addHidOverhead(short toCanId, byte[] message, byte udsMessageLength, boolean considerPciByte) {
      IsoTpUtils.putShortInByteArray(toCanId, message, 1);
      if (considerPciByte) {
         message[3] = (byte)(udsMessageLength + 1);
      } else {
         message[3] = udsMessageLength;
      }
   }

   private final boolean writeMessage(byte[] hidTX, boolean clearResponseBuffer) {
      if (this.usbTransportLayer != null) {
         this.checkCanFrameFillerByteHandling(hidTX);
         byte[] hidTXpure = new byte[64];
         System.arraycopy(hidTX, 1, hidTXpure, 0, 63);
         UsbTransportLayer usbTransportLayerValue = this.usbTransportLayer;
         Intrinsics.checkNotNull(this.usbTransportLayer);
         return usbTransportLayerValue.writeRequest(hidTXpure, clearResponseBuffer);
      } else {
         return false;
      }
   }

   private final byte[] sendMessage(byte[] hidTX) {
      if (this.usbTransportLayer != null) {
         this.checkCanFrameFillerByteHandling(hidTX);
         UsbTransportLayer usbTransportLayerValue = this.usbTransportLayer;
         Intrinsics.checkNotNull(this.usbTransportLayer);
         byte[] response = usbTransportLayerValue.sendRequest(hidTX, this.waitTimeBetweenWriteRead, this.readTimeout);
         Intrinsics.checkNotNullExpressionValue(response, "usbTransportLayer!!.send\u2026enWriteRead, readTimeout)");
         return response;
      } else {
         return EMPTY_RESPONSE;
      }
   }

   private final byte[] receiveMessage() {
      byte[] response;
      if (this.usbTransportLayer != null) {
         UsbTransportLayer usbTransportLayerValue = this.usbTransportLayer;
         Intrinsics.checkNotNull(this.usbTransportLayer);
         response = usbTransportLayerValue.readResponse(this.readTimeout);
         Intrinsics.checkNotNullExpressionValue(response, "{\n      usbTransportLaye\u2026sponse(readTimeout)\n    }");
      } else {
         response = EMPTY_RESPONSE;
      }

      return response;
   }

   private final void setReadTimeout(short canID) {
      this.readTimeout = IsoTpUtils.isHidDevice(canID) ? this.timeOutUsb : (this.userDefinedCanTimeout == 0 ? this.timeOutCan : this.userDefinedCanTimeout);
   }

   public final synchronized void setUserdefinedCanReadTimeout(int timeout) {
      this.userDefinedCanTimeout = timeout;
      LOGGER.info("Set user defined CAN timeout to '{}' ms.", this.userDefinedCanTimeout);
   }

   private final void checkCanFrameFillerByteHandling(byte[] hidTX) {
      int dlc = hidTX[3];
      if (hidTX[3] < 8) {
         hidTX[3] = 8;

         for (int n = dlc; n < 8; n++) {
            hidTX[5 + n] = 0;
         }
      }
   }

   public final int getTimeoutPending() {
      return this.timeoutPending;
   }

   public final void setTimeoutPending(int $set$$$) {
      this.timeoutPending = $set$$$;
   }

   public final int getTimeoutPendingMax() {
      return this.timeoutPendingMax;
   }

   public final void setTimeoutPendingMax(int $set$$$) {
      this.timeoutPendingMax = $set$$$;
   }

   public static final Object access$sendSegmentedMessage(UsbIsoTpLayerImpl $this, short toCanId, short fromCanId, byte[] udsRequest, Continuation $completion) {
      return $this.sendSegmentedMessage(toCanId, fromCanId, udsRequest, $completion);
   }

   public static final Object access$sendFirstFrame(UsbIsoTpLayerImpl $this, short toCanId, short fromCanId, byte[] udsRequest, Continuation $completion) {
      return $this.sendFirstFrame(toCanId, fromCanId, udsRequest, $completion);
   }

   public static final Object access$receiveResponseCanMessage(
      UsbIsoTpLayerImpl $this, short toCanId, short fromCanId, byte[] udsRequest, byte[] hidResponse, Continuation $completion
   ) {
      return $this.receiveResponseCanMessage(toCanId, fromCanId, udsRequest, hidResponse, $completion);
   }

   public static final Object access$receiveUdsResponseMessage(
      UsbIsoTpLayerImpl $this, short toCanId, short fromCanId, byte[] udsRequest, byte[] hidBuffer, boolean flowControlFrameExpected, Continuation $completion
   ) {
      return $this.receiveUdsResponseMessage(toCanId, fromCanId, udsRequest, hidBuffer, flowControlFrameExpected, $completion);
   }

   public static final Object access$waitForPendingUdsResponse(
      UsbIsoTpLayerImpl $this, short toCanId, short fromCanId, byte[] udsRequest, Continuation $completion
   ) {
      return $this.waitForPendingUdsResponse(toCanId, fromCanId, udsRequest, $completion);
   }

   public static final Object access$sleepForTesterPresentTimer(UsbIsoTpLayerImpl $this, Continuation $completion) {
      return $this.sleepForTesterPresentTimer($completion);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\tX\u0082T\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\n \u0010*\u0004\u0018\u00010\u000f0\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\tX\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\tX\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\tX\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\tX\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\tX\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\tX\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\tX\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0018",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/communication/uds/UsbIsoTpLayerImpl$Companion;",
            "",
            "()V",
            "COMPAR_CAN_FRAME_FILLER_BYTE",
            "",
            "COMPAR_FILLER_BYTE_HANDLING",
            "",
            "CONSECUTIVE_FRAME_BLOCK_SIZE",
            "CONSECUTIVE_FRAME_DATA_SIZE",
            "",
            "CONSECUTIVE_FRAME_SEPARATION_TIME",
            "EMPTY_RESPONSE",
            "",
            "FIRST_FRAME_DATA_SIZE",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "TESTER_PRESENT_TIME_SLICE",
            "TIMEOUT_RX_CAN",
            "TIMEOUT_RX_CAN_BCT",
            "TIMEOUT_RX_CAN_NYON",
            "TIMEOUT_RX_PENDING",
            "TIMEOUT_RX_PENDING_MAX",
            "TIMEOUT_RX_USB_BOOT",
            "eds-adapter-bes2"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }

   @DebugMetadata(
      f = "UsbIsoTpLayerImpl.kt",
      l = {729, 736},
      i = {},
      s = {},
      n = {},
      m = "receiveUdsResponseMessage",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.communication.uds.UsbIsoTpLayerImpl"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class receiveUdsResponseMessage$1 extends ContinuationImpl {
      Object result;
      final UsbIsoTpLayerImpl this$0;
      int label;

      receiveUdsResponseMessage$1(UsbIsoTpLayerImpl this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return UsbIsoTpLayerImpl.access$receiveUdsResponseMessage(this.this$0, (short)0, (short)0, null, null, false, this);
      }
   }

   @DebugMetadata(
      f = "UsbIsoTpLayerImpl.kt",
      l = 539,
      i = {},
      s = {},
      n = {},
      m = "sendFirstFrame",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.communication.uds.UsbIsoTpLayerImpl"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class sendFirstFrame$1 extends ContinuationImpl {
      Object result;
      final UsbIsoTpLayerImpl this$0;
      int label;

      sendFirstFrame$1(UsbIsoTpLayerImpl this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return UsbIsoTpLayerImpl.access$sendFirstFrame(this.this$0, (short)0, (short)0, null, this);
      }
   }

   @DebugMetadata(
      f = "UsbIsoTpLayerImpl.kt",
      l = {421, 426},
      i = {0, 0, 0, 0, 0},
      s = {"L$0", "L$1", "L$2", "S$0", "S$1"},
      n = {"this", "udsRequest", "udsResponse", "toCanId", "fromCanId"},
      m = "sendRequest",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.communication.uds.UsbIsoTpLayerImpl"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class sendRequest$1 extends ContinuationImpl {
      Object L$0;
      Object L$1;
      Object L$2;
      short S$0;
      short S$1;
      Object result;
      final UsbIsoTpLayerImpl this$0;
      int label;

      sendRequest$1(UsbIsoTpLayerImpl this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return this.this$0.sendRequest((short)0, (short)0, null, (Continuation)this);
      }
   }

   @DebugMetadata(
      f = "UsbIsoTpLayerImpl.kt",
      l = {386, 390, 395},
      i = {},
      s = {},
      n = {},
      m = "sendRequestWithoutIsoTp",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.communication.uds.UsbIsoTpLayerImpl"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class sendRequestWithoutIsoTp$1 extends ContinuationImpl {
      Object result;
      final UsbIsoTpLayerImpl this$0;
      int label;

      sendRequestWithoutIsoTp$1(UsbIsoTpLayerImpl this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return this.this$0.sendRequestWithoutIsoTp((short)0, (short)0, null, (Continuation)this);
      }
   }

   @DebugMetadata(
      f = "UsbIsoTpLayerImpl.kt",
      l = 495,
      i = {0, 0, 0, 0},
      s = {"L$0", "L$1", "S$0", "S$1"},
      n = {"this", "udsRequest", "toCanId", "fromCanId"},
      m = "sendSegmentedMessage",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.communication.uds.UsbIsoTpLayerImpl"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class sendSegmentedMessage$1 extends ContinuationImpl {
      Object L$0;
      Object L$1;
      short S$0;
      short S$1;
      Object result;
      final UsbIsoTpLayerImpl this$0;
      int label;

      sendSegmentedMessage$1(UsbIsoTpLayerImpl this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return UsbIsoTpLayerImpl.access$sendSegmentedMessage(this.this$0, (short)0, (short)0, null, this);
      }
   }

   @DebugMetadata(
      f = "UsbIsoTpLayerImpl.kt",
      l = {767, 780},
      i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1},
      s = {"L$0", "L$1", "L$2", "L$3", "S$0", "S$1", "J$0", "J$1", "J$2", "I$0", "L$0", "L$1", "S$0", "S$1", "J$0", "J$1", "J$2", "Z$0"},
      n = {
            "this",
            "udsRequest",
            "udsResponse",
            "hidResponse",
            "toCanId",
            "fromCanId",
            "currentTime",
            "serviceTimeout",
            "responseTimeout",
            "pending",
            "this",
            "udsRequest",
            "toCanId",
            "fromCanId",
            "currentTime",
            "serviceTimeout",
            "responseTimeout",
            "pending"
      },
      m = "waitForPendingUdsResponse",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.communication.uds.UsbIsoTpLayerImpl"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class waitForPendingUdsResponse$1 extends ContinuationImpl {
      Object L$0;
      Object L$1;
      Object L$2;
      Object L$3;
      short S$0;
      short S$1;
      long J$0;
      long J$1;
      long J$2;
      int I$0;
      boolean Z$0;
      Object result;
      final UsbIsoTpLayerImpl this$0;
      int label;

      waitForPendingUdsResponse$1(UsbIsoTpLayerImpl this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return UsbIsoTpLayerImpl.access$waitForPendingUdsResponse(this.this$0, (short)0, (short)0, null, this);
      }
   }

   // $FF: synthetic class
   // REKONSTRUIERT aus Bytecode: Kotlin-WhenMappings
   public static final class WhenMappings {
      private WhenMappings() {
      }

      public static final int[] $EnumSwitchMapping$0;
      public static final int[] $EnumSwitchMapping$1;

      static {
         int[] deviceMapping = new int[com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.communication.uds.BuiDevice.values().length];
         deviceMapping[com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.communication.uds.BuiDevice.BUI21X_APP.ordinal()] = 1;
         deviceMapping[com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.communication.uds.BuiDevice.BUI21X_FBL.ordinal()] = 2;
         deviceMapping[com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.communication.uds.BuiDevice.BUI25X_APP.ordinal()] = 3;
         deviceMapping[com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.communication.uds.BuiDevice.BUI25X_FBL.ordinal()] = 4;
         deviceMapping[com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.communication.uds.BuiDevice.COBI_EAIR_APP.ordinal()] = 5;
         deviceMapping[com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.communication.uds.BuiDevice.COBI_EAIR_FBL.ordinal()] = 6;
         deviceMapping[com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.communication.uds.BuiDevice.BUI330_APP.ordinal()] = 7;
         deviceMapping[com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.communication.uds.BuiDevice.BUI330_FBL.ordinal()] = 8;
         deviceMapping[com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.communication.uds.BuiDevice.BUI350_APP.ordinal()] = 9;
         deviceMapping[com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.communication.uds.BuiDevice.BUI350_FBL.ordinal()] = 10;
         deviceMapping[com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.communication.uds.BuiDevice.BCT_APP.ordinal()] = 11;
         deviceMapping[com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.communication.uds.BuiDevice.BCT_FBL.ordinal()] = 12;
         deviceMapping[com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.communication.uds.BuiDevice.BUI270_APP.ordinal()] = 13;
         deviceMapping[com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.communication.uds.BuiDevice.BUI275_APP.ordinal()] = 14;
         deviceMapping[com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.communication.uds.BuiDevice.BUI270_FBL.ordinal()] = 15;
         deviceMapping[com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.communication.uds.BuiDevice.BUI275_FBL.ordinal()] = 16;
         deviceMapping[com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.communication.uds.BuiDevice.BUI270_STO.ordinal()] = 17;
         deviceMapping[com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.communication.uds.BuiDevice.BUI275_STO.ordinal()] = 18;
         deviceMapping[com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.communication.uds.BuiDevice.NONE.ordinal()] = 19;
         $EnumSwitchMapping$0 = deviceMapping;
         int[] transportTypeMapping = new int[com.bosch.ebike.diagnostic.adapter.bes2.communication.uds.definitions.UsbTransportType.values().length];
         transportTypeMapping[com.bosch.ebike.diagnostic.adapter.bes2.communication.uds.definitions.UsbTransportType.LEGACY.ordinal()] = 1;
         transportTypeMapping[com.bosch.ebike.diagnostic.adapter.bes2.communication.uds.definitions.UsbTransportType.SLIDING_WINDOW_A.ordinal()] = 2;
         transportTypeMapping[com.bosch.ebike.diagnostic.adapter.bes2.communication.uds.definitions.UsbTransportType.SLIDING_WINDOW_B.ordinal()] = 3;
         transportTypeMapping[com.bosch.ebike.diagnostic.adapter.bes2.communication.uds.definitions.UsbTransportType.SLIDING_WINDOW_C.ordinal()] = 4;
         transportTypeMapping[com.bosch.ebike.diagnostic.adapter.bes2.communication.uds.definitions.UsbTransportType.NONE.ordinal()] = 5;
         transportTypeMapping[com.bosch.ebike.diagnostic.adapter.bes2.communication.uds.definitions.UsbTransportType.NOT_CONNECTED.ordinal()] = 6;
         transportTypeMapping[com.bosch.ebike.diagnostic.adapter.bes2.communication.uds.definitions.UsbTransportType.HANDSHAKE_FAILURE.ordinal()] = 7;
         $EnumSwitchMapping$1 = transportTypeMapping;
      }
   }
}
