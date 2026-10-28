package com.bosch.ebike.diagnostic.communication.bike3.mcsp.impl;

import com.bosch.ebike.diagnostic.base.domain.bike.communication.mcsp.McspState;
import com.bosch.ebike.diagnostic.base.domain.bike.communication.mcsp.UsbCommunicationState;
import com.bosch.ebike.diagnostic.base.domain.communication.usb.api.UsbControlService;
import com.bosch.ebike.diagnostic.base.domain.communication.usb.api.UsbDevice;
import com.bosch.ebike.diagnostic.base.domain.communication.usb.api.UsbEventData;
import com.bosch.ebike.diagnostic.base.domain.communication.usb.api.UsbDevice.DeviceType;
import com.bosch.ebike.diagnostic.base.domain.communication.usb.api.UsbEventData.UsbEventType;
import com.bosch.ebike.diagnostic.base.domain.communication.usb.impl.winusb.WinUsb;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.common.common.util.ByteUtils;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.communication.bike3.mcsp.api.McspDataChannel;
import com.bosch.ebike.diagnostic.communication.bike3.mcsp.api.McspService;
import com.bosch.ebike.diagnostic.communication.bike3.mcsp.impl.definitions.McspChannel;
import com.bosch.ebike.diagnostic.communication.bike3.mcsp.impl.definitions.McspCommand;
import com.bosch.ebike.diagnostic.communication.bike3.mcsp.impl.definitions.SegmentationFrame;
import com.bosch.ebike.diagnostic.communication.bike3.mcsp.impl.definitions.SegmentationPacket;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinbruecke.KotlinBruecke;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 H2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001HB\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\b\u0010.\u001a\u00020\rH\u0016J\u001e\u0010/\u001a\u00020\r2\u0006\u00100\u001a\u00020\u000b2\f\u00101\u001a\b\u0012\u0004\u0012\u00020302H\u0002J\b\u00104\u001a\u000205H\u0002J\b\u00106\u001a\u00020\rH\u0016J\b\u00107\u001a\u000205H\u0014J\b\u00108\u001a\u000205H\u0016J\u0010\u00109\u001a\u00020\u00162\u0006\u0010:\u001a\u00020\u0014H\u0002J\b\u0010;\u001a\u00020<H\u0016J\u0010\u0010=\u001a\u0002052\u0006\u0010>\u001a\u00020?H\u0002J\b\u0010@\u001a\u000205H\u0002J\u0018\u0010A\u001a\u00020\r2\u0006\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020#H\u0016J\b\u0010E\u001a\u000205H\u0016J\u0010\u0010F\u001a\u0002052\u0006\u0010G\u001a\u00020?H\u0016R\u0016\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001c\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u000f8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011RN\u0010\u0012\u001aB\u0012\f\u0012\n \u0015*\u0004\u0018\u00010\u00140\u0014\u0012\f\u0012\n \u0015*\u0004\u0018\u00010\u00160\u0016 \u0015* \u0012\f\u0012\n \u0015*\u0004\u0018\u00010\u00140\u0014\u0012\f\u0012\n \u0015*\u0004\u0018\u00010\u00160\u0016\u0018\u00010\u00170\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\r0\u000f8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0019\u0010\u0011R\u0014\u0010\u001a\u001a\u00020\u001b8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\u001b8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u001f\u0010\u001dR\u0014\u0010 \u001a\u00020\u001b8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b!\u0010\u001dR\u001a\u0010\"\u001a\u00020#X\u0086.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001a\u0010(\u001a\u00020)X\u0086.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006I",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/bike3/mcsp/impl/McspServiceImpl;",
         "Lcom/bosch/ebike/diagnostic/common/service/AbstractService;",
         "Lcom/bosch/ebike/diagnostic/communication/bike3/mcsp/api/McspService;",
         "Lcom/bosch/ebike/diagnostic/communication/bike3/mcsp/impl/McspLayer;",
         "usbCommunicatorFactory",
         "Lcom/bosch/ebike/diagnostic/communication/bike3/mcsp/impl/UsbCommunicator$Factory;",
         "usbControl",
         "Lcom/bosch/ebike/diagnostic/base/domain/communication/usb/api/UsbControlService;",
         "(Lcom/bosch/ebike/diagnostic/communication/bike3/mcsp/impl/UsbCommunicator$Factory;Lcom/bosch/ebike/diagnostic/base/domain/communication/usb/api/UsbControlService;)V",
         "_brcUsbVersion",
         "Lkotlinx/coroutines/flow/MutableStateFlow;",
         "",
         "_connected",
         "",
         "brcUsbVersion",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "getBrcUsbVersion",
         "()Lkotlinx/coroutines/flow/StateFlow;",
         "channels",
         "",
         "Lcom/bosch/ebike/diagnostic/communication/bike3/mcsp/impl/definitions/McspChannel;",
         "kotlin.jvm.PlatformType",
         "Lcom/bosch/ebike/diagnostic/communication/bike3/mcsp/impl/McspDataChannelImpl;",
         "",
         "connected",
         "getConnected",
         "controlChannel",
         "Lcom/bosch/ebike/diagnostic/communication/bike3/mcsp/api/McspDataChannel;",
         "getControlChannel",
         "()Lcom/bosch/ebike/diagnostic/communication/bike3/mcsp/api/McspDataChannel;",
         "lbtpChannel",
         "getLbtpChannel",
         "messageBusChannel",
         "getMessageBusChannel",
         "state",
         "Lcom/bosch/ebike/diagnostic/base/domain/bike/communication/mcsp/McspState;",
         "getState",
         "()Lcom/bosch/ebike/diagnostic/base/domain/bike/communication/mcsp/McspState;",
         "setState",
         "(Lcom/bosch/ebike/diagnostic/base/domain/bike/communication/mcsp/McspState;)V",
         "usbCommunicator",
         "Lcom/bosch/ebike/diagnostic/communication/bike3/mcsp/impl/UsbCommunicator;",
         "getUsbCommunicator",
         "()Lcom/bosch/ebike/diagnostic/communication/bike3/mcsp/impl/UsbCommunicator;",
         "setUsbCommunicator",
         "(Lcom/bosch/ebike/diagnostic/communication/bike3/mcsp/impl/UsbCommunicator;)V",
         "anyChannelHasWriteRequestAndCapacity",
         "checkDataChannels",
         "remainingPackageSizeInitial",
         "frames",
         "",
         "Lcom/bosch/ebike/diagnostic/communication/bike3/mcsp/impl/definitions/SegmentationFrame;",
         "checkForInitialConnect",
         "",
         "controlChannelHasWriteRequest",
         "doInit",
         "doShutdown",
         "getChannel",
         "channel",
         "getNextPacket",
         "Lcom/bosch/ebike/diagnostic/communication/bike3/mcsp/impl/definitions/SegmentationPacket;",
         "handleMcspMessage",
         "data",
         "",
         "initUsbAndListDevices",
         "onUsbConnected",
         "usbState",
         "Lcom/bosch/ebike/diagnostic/base/domain/bike/communication/mcsp/UsbCommunicationState;",
         "initialState",
         "onUsbDisconnected",
         "processNextReceiveSegmentationPackage",
         "segmentationPackage",
         "Companion",
         "eds-communication-bike3"
   }
)
public final class McspServiceImpl extends AbstractService implements McspService, McspLayer {
   @NotNull
   public static final McspServiceImpl.Companion Companion = new McspServiceImpl.Companion(null);
   @NotNull
   private final UsbCommunicator.Factory usbCommunicatorFactory;
   @NotNull
   private final UsbControlService usbControl;
   private final Map<McspChannel, McspDataChannelImpl> channels;
   public McspState state;
   public UsbCommunicator usbCommunicator;
   @NotNull
   private final MutableStateFlow<Boolean> _connected;
   @NotNull
   private final MutableStateFlow<Integer> _brcUsbVersion;
   private static final Logger LOGGER = LoggerFactory.getLogger(McspServiceImpl.class);

   @Inject
   public McspServiceImpl(@NotNull UsbCommunicator.Factory usbCommunicatorFactory, @NotNull UsbControlService usbControl) {
      super(CollectionsKt.listOf(usbControl));
      Intrinsics.checkNotNullParameter(usbCommunicatorFactory, "usbCommunicatorFactory");
      Intrinsics.checkNotNullParameter(usbControl, "usbControl");
      this.usbCommunicatorFactory = usbCommunicatorFactory;
      this.usbControl = usbControl;
      this.channels = Collections.synchronizedMap(new LinkedHashMap<>());
      this._connected = AbstractService.Companion.state(false);
      this._brcUsbVersion = AbstractService.Companion.state();
   }

   @NotNull
   public final McspState getState() {
      if (this.state != null) {
         return this.state;
      }

      Intrinsics.throwUninitializedPropertyAccessException("state");
      return null;
   }

   public final void setState(@NotNull McspState $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.state = $set$$$;
   }

   @NotNull
   public final UsbCommunicator getUsbCommunicator() {
      if (this.usbCommunicator != null) {
         return this.usbCommunicator;
      }

      Intrinsics.throwUninitializedPropertyAccessException("usbCommunicator");
      return null;
   }

   public final void setUsbCommunicator(@NotNull UsbCommunicator $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.usbCommunicator = $set$$$;
   }

   @Override
   protected void doInit() {
      this.getChannel(McspChannel.CONTROL).addReceiver(this, data -> McspServiceImpl.doInit$lambda$0(this, data));
      this.getChannel(McspChannel.MESSAGE_BUS);
      this.getChannel(McspChannel.LBTP);
      this.initUsbAndListDevices();
   }

   @Override
   public void doShutdown() {
      this.getUsbCommunicator().shutdown();
   }

   @NotNull
   @Override
   public StateFlow<Boolean> getConnected() {
      return FlowKt.asStateFlow(this._connected);
   }

   @NotNull
   @Override
   public StateFlow<Integer> getBrcUsbVersion() {
      return FlowKt.asStateFlow(this._brcUsbVersion);
   }

   @NotNull
   @Override
   public McspDataChannel getControlChannel() {
      return this.getChannel(McspChannel.CONTROL);
   }

   @NotNull
   @Override
   public McspDataChannel getMessageBusChannel() {
      return this.getChannel(McspChannel.MESSAGE_BUS);
   }

   @NotNull
   @Override
   public McspDataChannel getLbtpChannel() {
      return this.getChannel(McspChannel.LBTP);
   }

   private final McspDataChannelImpl getChannel(McspChannel channel) {
      boolean isFlowControlEnabledByDefault = channel != McspChannel.CONTROL;
      Object var10000 = this.channels.computeIfAbsent(channel, it -> McspServiceImpl.getChannel$lambda$1(channel, isFlowControlEnabledByDefault, it));
      Intrinsics.checkNotNullExpressionValue(var10000, "channels.computeIfAbsent\u2026olEnabledByDefault)\n    }");
      return (McspDataChannelImpl)var10000;
   }

   @Override
   public void processNextReceiveSegmentationPackage(@NotNull byte[] segmentationPackage) {
      Intrinsics.checkNotNullParameter(segmentationPackage, "segmentationPackage");
      if (this.getState().getUsbVersionCompatible()) {
         List frames = McspSegmentationUtil.splitFramesByChannel(segmentationPackage);
         Intrinsics.checkNotNullExpressionValue(frames, "frames");
         Iterable $this$forEach$iv = frames;
         int $i$f$forEach = 0;

         for (Object element$iv : $this$forEach$iv) {
            SegmentationFrame frame = (SegmentationFrame)element$iv;
            int $i$a$$forEach$McspServiceImpl$processNextReceiveSegmentationPackage$1 = 0;
            McspDataChannelImpl channel = this.channels.get(frame.getChannel());
            if (channel != null) {
               channel.receiveData(frame);
               LOGGER.trace("Channel {} has capacity left {}", channel.getChannel().name(), channel.getReceiveWindow());
               if (channel.isFlowControlEnabled() && channel.getReceiveWindow() < 8192.0) {
                  int difference = 32768 - channel.getReceiveWindow();
                  McspCommand.AdvanceTransmitWindow command = new McspCommand.AdvanceTransmitWindow(channel.getChannel(), difference);
                  channel.increaseReceiveWindow(difference);
                  LOGGER.info("Channel {} increased capacity to {}", channel.getChannel().name(), channel.getReceiveWindow());
                  this.getChannel(McspChannel.CONTROL).sendData(command.encode());
               }
            }
         }
      }
   }

   @Override
   public boolean controlChannelHasWriteRequest() {
      return this.getState().getInitialCommandsReceived() && this.getState().getUsbVersionCompatible()
         ? this.getChannel(McspChannel.CONTROL).hasWriteRequestAndCapacity()
         : false;
   }

   @Override
   public boolean anyChannelHasWriteRequestAndCapacity() {
      if (this.getState().getInitialCommandsReceived() && this.getState().getUsbVersionCompatible()) {
         boolean result = this.channels.values().stream().anyMatch(McspServiceImpl::anyChannelHasWriteRequestAndCapacity$lambda$3);
         if (result) {
            LOGGER.debug("channels with data: {}", ByteUtils.lazyString(() -> McspServiceImpl.anyChannelHasWriteRequestAndCapacity$lambda$5(this)));
         }

         return result;
      } else {
         return false;
      }
   }

   @NotNull
   @Override
   public SegmentationPacket getNextPacket() {
      int remainingPackageSize = this.getState().getMaxToBrcPacketSize();
      List frames = new ArrayList();

      while (remainingPackageSize > 0 && this.checkDataChannels(remainingPackageSize, frames)) {
      }

      if (!frames.isEmpty()) {
         this.getState().setInitialCommandsSent(true);
      }

      return new SegmentationPacket(frames);
   }

   private final boolean checkDataChannels(int remainingPackageSizeInitial, List<SegmentationFrame> frames) {
      int remainingPackageSize = remainingPackageSizeInitial;
      boolean anyData = false;

      for (McspDataChannelImpl dataChannel : this.channels.values()) {
         if (this.getState().getInitialCommandsSent() || dataChannel.getChannel() == McspChannel.CONTROL) {
            SegmentationFrame data = dataChannel.getNextFrame(Math.min(4097, remainingPackageSize));
            if (data != null) {
               if (dataChannel.getChannel() == McspChannel.LBTP) {
                  LOGGER.debug("Sending to LBTP: no of bytes: {}", data.getEncodedSize());
               }

               frames.add(data);
               remainingPackageSize -= data.getEncodedSize();
               anyData = true;
            }
         }
      }

      return anyData;
   }

   private final void initUsbAndListDevices() {
      WinUsb usbInstance = this.usbControl.getUsbHardwareInterface();
      UsbCommunicator var10001 = this.usbCommunicatorFactory.get(this, usbInstance);
      Intrinsics.checkNotNullExpressionValue(var10001, "usbCommunicatorFactory[this, usbInstance]");
      this.setUsbCommunicator(var10001);
      this.getUsbCommunicator().init();
      FlowKt.launchIn(FlowKt.onEach(this.usbControl.getUsbEvent(), new McspServiceImpl.initUsbAndListDevices$1(this, null)), this.getScope());
      this.usbControl.getUsbDevices(DeviceType.BRC).handle(EitherUtils.log(LOGGER), devices -> McspServiceImpl.initUsbAndListDevices$lambda$8(this, devices));
   }

   private final void handleMcspMessage(byte[] data) {
      McspCommand command = McspCommand.decode(ByteBuffer.wrap(data));
      LOGGER.debug("Received MCSP command: {} ({})", command, System.identityHashCode(command));
      McspCommand var3 = command;
      if (var3 instanceof McspCommand.MaximumSegmentationPacketSize) {
         this.checkForInitialConnect();
         this.getState()
            .setMaxToBrcPacketSize(
               Math.min(this.getUsbCommunicator().getState().getToBrcMtuSize(), 65535 & ((McspCommand.MaximumSegmentationPacketSize)command).getSize())
            );
      } else if (var3 instanceof McspCommand.DisableFlowControl) {
         McspChannel var10001 = ((McspCommand.DisableFlowControl)command).getChannel();
         Intrinsics.checkNotNullExpressionValue(var10001, "command.channel");
         this.getChannel(var10001).setFlowControlEnabled(false);
      } else if (var3 instanceof McspCommand.AdvanceTransmitWindow) {
         McspChannel var5 = ((McspCommand.AdvanceTransmitWindow)command).getChannel();
         Intrinsics.checkNotNullExpressionValue(var5, "command.channel");
         McspDataChannelImpl channel = this.getChannel(var5);
         channel.setFlowControlEnabled(true);
         channel.increaseTransmitWindow(((McspCommand.AdvanceTransmitWindow)command).getAdvance());
         LOGGER.debug("Channel {} now has capacity {}", ByteUtils.lazyString(() -> McspServiceImpl.handleMcspMessage$lambda$9(channel)), channel.getTransmitWindow());
      }
   }

   private final void checkForInitialConnect() {
      if (!this.getState().getInitialCommandsReceived()) {
         this.getState().setInitialCommandsReceived(true);
         int receiveTransmitWindow = 32768;
         McspCommand[] var3 = new McspCommand[]{
            new McspCommand.Version(),
            new McspCommand.MaximumSegmentationPacketSize((short)this.getState().getMaxFromBrcPacketSize()),
            new McspCommand.AdvanceTransmitWindow(McspChannel.MESSAGE_BUS, receiveTransmitWindow),
            new McspCommand.AdvanceTransmitWindow(McspChannel.LBTP, receiveTransmitWindow),
            new McspCommand.DisableChannel(McspChannel.CHANNEL3),
            new McspCommand.DisableChannel(McspChannel.CHANNEL4),
            new McspCommand.DisableChannel(McspChannel.CHANNEL5),
            new McspCommand.DisableChannel(McspChannel.CHANNEL6),
            new McspCommand.DisableChannel(McspChannel.CHANNEL7)
         };
         List mcspConfigCommands = CollectionsKt.listOf(var3);
         this.getChannel(McspChannel.MESSAGE_BUS).increaseReceiveWindow(receiveTransmitWindow);
         this.getChannel(McspChannel.LBTP).increaseReceiveWindow(receiveTransmitWindow);
         mcspConfigCommands.stream().map(it -> McspServiceImpl.checkForInitialConnect$lambda$10((McspCommand)it)).forEach(data -> McspServiceImpl.checkForInitialConnect$lambda$11(this, (byte[])data));
      }
   }

   @Override
   public boolean onUsbConnected(@NotNull UsbCommunicationState usbState, @NotNull McspState initialState) {
      Intrinsics.checkNotNullParameter(usbState, "usbState");
      Intrinsics.checkNotNullParameter(initialState, "initialState");
      this.setState(initialState);
      this._connected.setValue(true);
      this._brcUsbVersion.setValue(Integer.valueOf(usbState.getBrcUsbProtocolVersion()));
      this.getState().setUsbVersionCompatible(usbState.getBrcUsbProtocolVersion() <= 6);
      return true;
   }

   @Override
   public void onUsbDisconnected() {
      this._connected.setValue(false);
      this._brcUsbVersion.setValue(null);
      Iterable $this$forEach$iv = this.channels.values();
      int $i$f$forEach = 0;

      for (Object element$iv : $this$forEach$iv) {
         McspDataChannelImpl it = (McspDataChannelImpl)element$iv;
         int $i$a$$forEach$McspServiceImpl$onUsbDisconnected$1 = 0;
         it.reset();
      }
   }

   private static final void doInit$lambda$0(McspServiceImpl this$0, byte[] data) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullExpressionValue(data, "data");
      this$0.handleMcspMessage(data);
   }

   private static final McspDataChannelImpl getChannel$lambda$1(McspChannel $channel, boolean $isFlowControlEnabledByDefault, McspChannel it) {
      Intrinsics.checkNotNullParameter($channel, "$channel");
      return new McspDataChannelImpl($channel, $isFlowControlEnabledByDefault);
   }

   private static final boolean anyChannelHasWriteRequestAndCapacity$lambda$3(McspDataChannelImpl it) {
      return it.hasWriteRequestAndCapacity();
   }

   private static final String anyChannelHasWriteRequestAndCapacity$lambda$5(McspServiceImpl this$0) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Iterable $this$filter$iv = this$0.channels.values();
      int $i$f$filter = 0;
      Iterable $this$filterTo$iv$iv = $this$filter$iv;
      var destination$iv$iv = new ArrayList();
      int $i$f$filterTo = 0;

      for (Object element$iv$iv : $this$filterTo$iv$iv) {
         McspDataChannelImpl it = (McspDataChannelImpl)element$iv$iv;
         int $i$a$$filter$McspServiceImpl$anyChannelHasWriteRequestAndCapacity$1$1 = 0;
         if (it.hasWriteRequestAndCapacity()) {
            destination$iv$iv.add(element$iv$iv);
         }
      }

      return KotlinBruecke.CollectionsKt_joinToString$default(
         (Iterable & List)destination$iv$iv, ", ", null, null, 0, null, McspServiceImpl.anyChannelHasWriteRequestAndCapacity$1$2.INSTANCE, 30, null
      );
   }

   private static final UsbEventData initUsbAndListDevices$lambda$8$lambda$6(UsbDevice it) {
      return new UsbEventData(UsbEventType.CONNECTED, it);
   }

   private static final void initUsbAndListDevices$lambda$8$lambda$7(McspServiceImpl this$0, UsbEventData usbEventData) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      this$0.getUsbCommunicator().usbEventHandler(usbEventData);
   }

   private static final void initUsbAndListDevices$lambda$8(McspServiceImpl this$0, Stream devices) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      devices.map(it -> McspServiceImpl.initUsbAndListDevices$lambda$8$lambda$6((UsbDevice)it)).forEach(usbEventData -> McspServiceImpl.initUsbAndListDevices$lambda$8$lambda$7(this$0, (UsbEventData)usbEventData));
   }

   private static final String handleMcspMessage$lambda$9(McspDataChannelImpl $channel) {
      Intrinsics.checkNotNullParameter($channel, "$channel");
      return $channel.getChannel().name();
   }

   private static final byte[] checkForInitialConnect$lambda$10(McspCommand it) {
      return it.encode();
   }

   private static final void checkForInitialConnect$lambda$11(McspServiceImpl this$0, byte[] data) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      this$0.getChannel(McspChannel.CONTROL).sendData(data);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/bike3/mcsp/impl/McspServiceImpl$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "eds-communication-bike3"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n\u00a2\u0006\u0002\b\u0005",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/diagnostic/communication/bike3/mcsp/impl/McspDataChannelImpl;", "kotlin.jvm.PlatformType", "invoke"}
   )
   static final class anyChannelHasWriteRequestAndCapacity$1$2 extends Lambda<CharSequence> implements Function1<McspDataChannelImpl, CharSequence> {
      public static final McspServiceImpl.anyChannelHasWriteRequestAndCapacity$1$2 INSTANCE = new McspServiceImpl.anyChannelHasWriteRequestAndCapacity$1$2();

      anyChannelHasWriteRequestAndCapacity$1$2() {
         super(1);
      }

      @NotNull
      public final CharSequence invoke(McspDataChannelImpl it) {
         return it.getChannel().name()
            + ": "
            + (it.getCurrentSegmentationPackage() != null)
            + " | "
            + it.getDataQueue().isEmpty()
            + " | "
            + it.getTransmitWindow();
      }
   }

   @DebugMetadata(
      f = "McspServiceImpl.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.communication.bike3.mcsp.impl.McspServiceImpl$initUsbAndListDevices$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "usbEventData", "Lcom/bosch/ebike/diagnostic/base/domain/communication/usb/api/UsbEventData;"}
   )
   static final class initUsbAndListDevices$1 extends SuspendLambda implements Function2<UsbEventData, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final McspServiceImpl this$0;

      initUsbAndListDevices$1(McspServiceImpl $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               UsbEventData usbEventData = (UsbEventData)this.L$0;
               this.this$0.getUsbCommunicator().usbEventHandler(usbEventData);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         McspServiceImpl.initUsbAndListDevices$1 var3 = new McspServiceImpl.initUsbAndListDevices$1(this.this$0, $completion);
         var3.L$0 = value;
         return var3;
      }

      @Nullable
      public final Object invoke(@NotNull UsbEventData p1, @Nullable Continuation<? super Unit> p2) {
         return ((McspServiceImpl.initUsbAndListDevices$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }
}
