package com.bosch.ebike.diagnostic.communication.bike3.mcsp.impl;

import com.bosch.ebike.diagnostic.base.domain.bike.communication.mcsp.McspState;
import com.bosch.ebike.diagnostic.base.domain.bike.communication.mcsp.UsbCommunicationState;
import com.bosch.ebike.diagnostic.base.domain.communication.usb.api.Pipe;
import com.bosch.ebike.diagnostic.base.domain.communication.usb.api.UsbDevice;
import com.bosch.ebike.diagnostic.base.domain.communication.usb.api.UsbEventData;
import com.bosch.ebike.diagnostic.base.domain.communication.usb.api.UsbIdentifier;
import com.bosch.ebike.diagnostic.base.domain.communication.usb.api.UsbDevice.DeviceType;
import com.bosch.ebike.diagnostic.base.domain.communication.usb.api.UsbEventData.UsbEventType;
import com.bosch.ebike.diagnostic.base.domain.communication.usb.impl.winusb.WinUsb;
import com.bosch.ebike.diagnostic.base.domain.communication.usb.impl.winusb.WinUsbJna.BUsbEndpoints;
import com.bosch.ebike.diagnostic.base.domain.communication.usb.impl.winusb.WinUsbJna.BUsbPipe;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.communication.mcsp.Mcsp;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.common.common.util.ByteUtils;
import com.bosch.ebike.diagnostic.communication.bike3.Bes3CommunicationSetting;
import com.bosch.ebike.diagnostic.communication.bike3.mcsp.impl.definitions.SegmentationPacket;
import com.bosch.ebike.diagnostic.communication.bike3.mcsp.impl.definitions.TransferStatus;
import com.bosch.ebike.diagnostic.communication.bike3.mcsp.impl.definitions.UsbCommand;
import com.bosch.ebike.diagnostic.communication.bike3.mcsp.impl.definitions.UsbError;
import com.google.inject.Inject;
import com.google.inject.Provider;
import com.google.inject.assistedinject.Assisted;
import com.google.inject.name.Named;
import com.sun.jna.ptr.IntByReference;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class UsbCommunicatorImpl implements UsbCommunicator {
   private static final Logger LOGGER = LoggerFactory.getLogger(UsbCommunicatorImpl.class);
   protected static final int MAX_WRITE_RETRIES = 10;
   protected static final int MAX_READ_RETRIES = 10;
   private static final String DEBUG_MSG_SLEEP = "Sleeping for {}ms";
   @Inject
   @Named("singleThreadedExecutor")
   private Provider<ExecutorService> executorProvider;
   @Inject
   private Settings settings;
   private final Set<UsbDevice> connectedBrcs = new HashSet<>();
   private final WinUsb usb;
   private final McspLayer mcspLayer;
   protected ExecutorService executor;
   protected UsbCommunicationState state = new UsbCommunicationState();

   @Inject
   protected UsbCommunicatorImpl(@Assisted McspLayer mcspLayer, @Assisted WinUsb usbInstance) {
      this.mcspLayer = mcspLayer;
      this.usb = usbInstance;
   }

   @Override
   public void init() {
      this.executor = this.executorProvider.get();
   }

   @Override
   public void shutdown() {
      ExecutorService currentExecutor = this.executor;
      currentExecutor.shutdown();
      this.state.setDisconnectForShutdown(true);

      try {
         if (!currentExecutor.awaitTermination(5000L, TimeUnit.MILLISECONDS)) {
            LOGGER.error("State machine did not shut down on its own!");
            this.disconnectDevice(true);
         }
      } catch (InterruptedException e) {
         LOGGER.error("Error shutting down executor", e);
         Thread.currentThread().interrupt();
      }
   }

   @Override
   public void usbEventHandler(UsbEventData usbEventData) {
      LOGGER.info("Received USB event: {}", usbEventData);
      UsbDevice usbDevice = usbEventData.getUsbDevice();
      if (usbDevice.getVid() == 4236 && usbDevice.getDeviceType() == DeviceType.BRC) {
         synchronized (this.state.getConnectLock()) {
            if (UsbIdentifier.getBrcApplicationPids().contains(Integer.valueOf(usbDevice.getPid()))) {
               if (usbEventData.getEventType() == UsbEventType.CONNECTED) {
                  this.connectedBrcs.add(usbDevice);
               } else {
                  this.connectedBrcs.remove(usbDevice);
               }

               if (this.connectedBrcs.size() == 1) {
                  if (!this.state.isStateMachineRunning()) {
                     this.executor.submit(() -> {
                        synchronized (this.state.getConnectLock()) {
                           if (this.connectedBrcs.size() != 1) {
                              return;
                           }

                           UsbDevice actualDevice = this.connectedBrcs.stream().findAny().get();
                           this.state.setStateMachineRunning(this.connectDevice(actualDevice.getDevicePath()));
                        }

                        this.runStateMachine();
                     });
                  }
               } else {
                  this.state.setStateMachineRunning(false);
               }
            } else if (UsbIdentifier.getBrcBootloaderPids().contains(Integer.valueOf(usbDevice.getPid()))) {
            }
         }
      }
   }

   private boolean connectDevice(String devicePath) {
      this.state.setDevicePath(devicePath);
      if (devicePath == null) {
         LOGGER.error("Error opening device: path is null");
         return false;
      }

      int retcode = 0;
      retcode = this.usb.open(this.state.getDeviceData().getPointer(), devicePath);
      if (retcode != 0) {
         LOGGER.error("Error opening device: {}", retcode);
         return false;
      }

      this.state.setUsbOpen(true);
      this.state.getDeviceData().read();
      BUsbEndpoints bEndpoints = new BUsbEndpoints();
      bEndpoints.bUsbPipeIn = new BUsbPipe();
      bEndpoints.bUsbPipeIn.pipeId = Pipe.MCSP.getIdIn();
      bEndpoints.bUsbPipeOut = new BUsbPipe();
      bEndpoints.bUsbPipeOut.pipeId = Pipe.MCSP.getIdOut();
      byte[] versionBuf = new byte[1];
      retcode = this.usb.commandRead(this.state.getWinusbHandle(), UsbCommand.GET_DEVICE_VERSION.get(Pipe.CONTROL), versionBuf);
      if (checkRetcode("connect: get version", retcode)) {
         byte version = versionBuf[0];
         this.state.setBrcUsbProtocolVersion(version);
         if (version < 6) {
            LOGGER.warn("Old MCSP version {}!", version);
         }

         if (version > 6) {
            LOGGER.error("Newer MCSP version {}!", version);
         }
      }

      McspState mcspState = new McspState();
      retcode = this.usb.commandWrite(this.state.getWinusbHandle(), UsbCommand.RESET_DEVICE.get(Pipe.CONTROL), null);
      checkRetcode("connect: reset device", retcode);
      byte[] dataLengthBuf = new byte[9];
      ByteBuffer dataLength = ByteBuffer.wrap(dataLengthBuf).order(ByteOrder.LITTLE_ENDIAN);
      Integer toMtuSize = this.settings.get(Bes3CommunicationSetting.ToBrcMcspMtuSize);
      this.state.setToBrcMtuSize(toMtuSize);
      mcspState.setMaxToBrcPacketSize(toMtuSize);
      Integer fromMtuSize = this.settings.get(Bes3CommunicationSetting.FromBrcMcspMtuSize);
      this.state.setFromBrcMtuSize(fromMtuSize);
      mcspState.setMaxFromBrcPacketSize(fromMtuSize);
      dataLength.putInt(toMtuSize);
      dataLength.putInt(fromMtuSize);
      dataLength.put((byte)0);
      retcode = this.usb.commandWrite(this.state.getWinusbHandle(), UsbCommand.SET_MTU.get(Pipe.MCSP), dataLengthBuf);
      checkRetcode("connect: set MTU(MCSP)", retcode);
      retcode = this.usb.commandWrite(this.state.getWinusbHandle(), UsbCommand.SET_MTU.get(Pipe.PIPE1), dataLengthBuf);
      checkRetcode("connect: set MTU(BSS)", retcode);
      retcode = this.usb.commandWrite(this.state.getWinusbHandle(), UsbCommand.ENABLE_CHANNEL.get(Pipe.MCSP), null);
      checkRetcode("connect: enable MCSP", retcode);
      retcode = this.usb.commandWrite(this.state.getWinusbHandle(), UsbCommand.ENABLE_CHANNEL.get(Pipe.PIPE1), null);
      checkRetcode("connect: enable BSS", retcode);
      Pair<Integer, byte[]> bssStatus = this.getMcspOutState(0, Pipe.PIPE1);
      this.state.setBssSupportedByBrc(bssStatus.getSecond() != null && bssStatus.getSecond()[0] != TransferStatus.CHANNEL_NOT_AVAILABLE.getId());
      LOGGER.info("BSS is {}available by BRC software version", this.state.getBssSupportedByBrc() ? "" : "not ");
      return this.mcspLayer.onUsbConnected(this.state, mcspState);
   }

   private void sendCloseAllChannels() {
      int retcode = this.usb.commandWrite(this.state.getWinusbHandle(), UsbCommand.DISABLE_ALL_CHANNELS.get(Pipe.CONTROL), null);
      checkRetcode("Shutdown: error closing channels", retcode);
   }

   private void runStateMachine() {
      CommunicationState communicationState = new CommunicationState(CommunicationState.Action.SLEEP);

      while (!Thread.currentThread().isInterrupted()) {
         if (this.state.getDisconnectForShutdown()) {
            this.sendCloseAllChannels();
            this.state.setStateMachineRunning(false);
         }

         if (!this.state.isStateMachineRunning()) {
            LOGGER.info("State machine halted");
            if (this.state.getUsbOpen()) {
               this.disconnectDevice(true);
            }

            return;
         }

         try {
            LOGGER.trace("next action: {}", communicationState);
            switch (communicationState.getNextAction()) {
               case READ:
                  communicationState = this.performRead(communicationState.getReadLength());
                  break;
               case WRITE:
                  communicationState = this.performWrite();
                  break;
               case SLEEP:
                  communicationState = this.performSleep(this.settings.get(Bes3CommunicationSetting.McspDelayBetweenStates));
                  break;
               case RECONNECT:
                  communicationState = this.performReconnect();
            }

            Long delay = this.settings.get(Bes3CommunicationSetting.McspMicroDelay);
            LOGGER.trace("Sleeping for {}ms", delay);
            Thread.sleep(delay);
         } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            LOGGER.debug("State machine halted");
            return;
         } catch (Exception e) {
            LOGGER.error("Error in MCSP, disconnecting!", e);
            return;
         }
      }
   }

   @NotNull
   private CommunicationState performReconnect() throws InterruptedException {
      CommunicationState communicationState = this.performSleep(this.settings.get(Bes3CommunicationSetting.McspDelayBeforeReconnect));
      if (!Thread.currentThread().isInterrupted() && this.state.isStateMachineRunning()) {
         this.reconnectToDevice();
      }

      return communicationState;
   }

   private void reconnectToDevice() {
      LOGGER.info("reconnecting to device...");
      String devicePath = this.state.getDevicePath();
      long disconnectTime = System.currentTimeMillis();
      this.disconnectDevice(false);

      try {
         Long totalDelay = this.settings.get(Bes3CommunicationSetting.UsbReconnectDelay);
         long timeToSleep = Math.max(0L, totalDelay - (System.currentTimeMillis() - disconnectTime));
         Thread.sleep(timeToSleep);
      } catch (InterruptedException e) {
         LOGGER.debug("state machine interrupted");
         Thread.currentThread().interrupt();
         return;
      }

      this.state.setStateMachineRunning(this.connectDevice(devicePath));
      this.runStateMachine();
   }

   private void disconnectDevice(boolean resetExecutor) {
      this.state.setStateMachineRunning(false);
      this.mcspLayer.onUsbDisconnected();
      if (resetExecutor) {
         this.executor.shutdownNow();
         this.executor = this.executorProvider.get();
      }

      if (this.usb != null && this.state.getUsbOpen() && this.state.getDeviceData().getPointer() != null) {
         this.usb.close(this.state.getDeviceData().getPointer());
         this.state.setUsbOpen(false);
      }

      this.state = new UsbCommunicationState();
   }

   private CommunicationState performWrite() {
      if (this.state.getWriteStart() == null) {
         this.state.setWriteStart(System.currentTimeMillis());
      }

      byte[] outState = this.getMcspOutState(0, Pipe.MCSP).getSecond();
      if (outState != null && writeBufferHasSomeCapacityLeft(outState)) {
         SegmentationPacket packet = this.mcspLayer.getNextPacket();
         byte[] sendData = packet.encodePacket();
         LOGGER.debug("sending data: {}", sendData.length);
         if (sendData.length > 0) {
            LOGGER.trace("Try to send data: {}", ByteUtils.lazyString(() -> ByteUtils.bytesToHex(sendData)));
            long startTime = System.currentTimeMillis();
            byte[] writeAcknowledge = this.writeDataPacket(sendData);
            if (writeAcknowledge == null) {
               LOGGER.error("write failed, try to reconnect");
               return new CommunicationState(CommunicationState.Action.RECONNECT);
            }

            LOGGER.trace(
               "### perform write in {} ms with acknowledge {}",
               System.currentTimeMillis() - startTime,
               ByteUtils.lazyString(() -> ByteUtils.bytesToHex(writeAcknowledge))
            );
         }

         this.state.setWriteStart(null);
         return this.computeNextState(CommunicationState.Action.WRITE);
      } else {
         return this.computeNextState(CommunicationState.Action.WRITE);
      }
   }

   private CommunicationState performRead(int dataLength) {
      byte[] data = this.readDataPacket(dataLength);
      if (data != null) {
         LOGGER.trace("Received data: {}", ByteUtils.lazyString(() -> ByteUtils.bytesToHex(data)));
         LOGGER.debug("Received data: {} | total: {}", data.length, this.state.preincrementIncomingPacketCounter());
         this.mcspLayer.processNextReceiveSegmentationPackage(data);
      }

      return this.computeNextState(CommunicationState.Action.READ);
   }

   private CommunicationState computeNextState(CommunicationState.Action lastState) {
      boolean wantToWriteControl = this.mcspLayer.controlChannelHasWriteRequest();
      if (wantToWriteControl) {
         return new CommunicationState(CommunicationState.Action.WRITE, 0);
      } else {
         boolean wantToWrite = this.mcspLayer.anyChannelHasWriteRequestAndCapacity();
         if (wantToWrite && lastState == CommunicationState.Action.READ) {
            return new CommunicationState(CommunicationState.Action.WRITE, 0);
         } else {
            Pair<TransferStatus, Integer> inState = this.getInPacketSizeAndInStateWithRetries();
            if (inState.getFirst() == TransferStatus.DISABLED) {
               return new CommunicationState(CommunicationState.Action.RECONNECT);
            } else {
               boolean wantToRead = inState.getSecond() > 0;
               if (wantToRead) {
                  return new CommunicationState(CommunicationState.Action.READ, inState.getSecond());
               } else {
                  return wantToWrite
                     ? new CommunicationState(CommunicationState.Action.WRITE, inState.getSecond())
                     : new CommunicationState(CommunicationState.Action.SLEEP);
               }
            }
         }
      }
   }

   @Nullable
   private byte[] readDataPacket(int len) {
      LOGGER.trace("In read: getting packet size returned length {}", len);
      if (len != 0) {
         ByteBuffer buffer = ByteBuffer.allocate(len).order(ByteOrder.LITTLE_ENDIAN);
         IntByReference bytesRead = new IntByReference();
         int retcode = this.usb.pipeRead(this.state.getWinusbHandle(), Pipe.MCSP.getIdIn(), buffer.array(), bytesRead);
         if (!checkRetcode("read: read", retcode)) {
            return null;
         }

         if (!checkRetcode("read: bytes read", len - bytesRead.getValue())) {
            return null;
         }

         retcode = this.usb.commandWrite(this.state.getWinusbHandle(), UsbCommand.SET_IN_DONE.get(Pipe.MCSP), null);
         return !checkRetcode("read: set read done", retcode) ? null : buffer.array();
      } else {
         return null;
      }
   }

   private void writeRetrySleep() throws InterruptedException {
      Long delay = this.settings.get(Bes3CommunicationSetting.UsbWriteRetryDelay);
      LOGGER.trace("Sleeping for {}ms", delay);
      Thread.sleep(delay);
   }

   @Nullable
   protected byte[] writeDataPacket(byte[] packet) {
      int tries = 0;

      do {
         if (tries > 0) {
            try {
               this.writeRetrySleep();
            } catch (InterruptedException e) {
               this.state.setStateMachineRunning(false);
               Thread.currentThread().interrupt();
               return null;
            }
         }

         ErrorResult error = this.doWrite(packet);
         if (error != null) {
            tries++;
         } else {
            Pair<Integer, byte[]> triesAndAck = this.getMcspOutState(tries, Pipe.MCSP);
            if (triesAndAck.getSecond() == null) {
               LOGGER.error("Couldn't get ack at all! Giving up on this packet...");
               return null;
            }

            tries = triesAndAck.getFirst();
            if (triesAndAck.getSecond()[1] != TransferStatus.DATA_TRANSFER_RUNNING.getId() && triesAndAck.getSecond()[2] == UsbError.OK.getRepr()) {
               return triesAndAck.getSecond();
            }

            LOGGER.warn("Packet retry due to status flags: {}|{}|{}", triesAndAck.getSecond());
            tries++;
         }
      } while (tries <= 10);

      LOGGER.error("Couldn't send packet after {} tries!", tries);
      return null;
   }

   @Nullable
   private ErrorResult doWrite(byte[] packet) {
      int padding = packet.length % 64;
      byte[] paddedPacket = new byte[packet.length + (64 - padding) % 64];
      System.arraycopy(packet, 0, paddedPacket, 0, packet.length);
      int retcode = 0;
      byte[] length = ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(packet.length).array();
      retcode = this.usb.commandWrite(this.state.getWinusbHandle(), UsbCommand.SET_OUT_PACKET_SIZE.get(Pipe.MCSP), length);
      if (!checkRetcode("write: set out size", retcode)) {
         return Mcsp.Errors.UsbError.INSTANCE;
      }

      IntByReference bytesWritten = new IntByReference();
      retcode = this.usb.pipeWrite(this.state.getWinusbHandle(), Pipe.MCSP.getIdOut(), paddedPacket, bytesWritten);
      if (!checkRetcode("write: mcsp config", retcode)) {
         return Mcsp.Errors.UsbError.INSTANCE;
      }

      int difference = paddedPacket.length - bytesWritten.getValue();
      return !checkRetcode("write: mcsp write difference", difference) ? Mcsp.Errors.SizeDifference.INSTANCE : null;
   }

   private Pair<Integer, byte[]> getMcspOutState(int tries, Pipe channel) {
      while (true) {
         byte[] acknowledge = new byte[3];
         int retcode = this.usb.commandRead(this.state.getWinusbHandle(), UsbCommand.GET_OUT_STATE.get(channel), acknowledge);
         if (!checkRetcode("write: get ACK", retcode)) {
            tries++;

            try {
               this.writeRetrySleep();
            } catch (InterruptedException e) {
               this.state.setStateMachineRunning(false);
               Thread.currentThread().interrupt();
               return new Pair<>(tries, null);
            }

            if (tries <= 10) {
               continue;
            }

            return new Pair<>(tries, null);
         }

         return new Pair<>(tries, acknowledge);
      }
   }

   private void readRetrySleep() throws InterruptedException {
      Long delay = this.settings.get(Bes3CommunicationSetting.UsbReadRetryDelay);
      LOGGER.trace("Sleeping for {}ms", delay);
      Thread.sleep(delay);
   }

   private Pair<TransferStatus, Integer> getInPacketSizeAndInStateWithRetries() {
      for (int tries = 0; tries < 10; tries++) {
         ByteBuffer readLength = ByteBuffer.allocate(7).order(ByteOrder.LITTLE_ENDIAN);
         int retcode = this.usb.commandRead(this.state.getWinusbHandle(), UsbCommand.GET_IN_PACKET_SIZE_AND_IN_STATE.get(Pipe.MCSP), readLength.array());
         if (checkRetcode("should read?: packet size", retcode)) {
            int length = readLength.getInt();
            TransferStatus transferStatus = TransferStatus.decode(readLength.get());
            byte bufferStatus = readLength.get();
            byte errorEnumeration = readLength.get();
            LOGGER.trace("Transfer status: {}", transferStatus);
            if (length == 0 && transferStatus == TransferStatus.DATA_TRANSFER_RUNNING) {
               LOGGER.warn("Transfer running even though length=0!");
            }

            LOGGER.trace("Buffer status: {}", bufferStatus);
            checkRetcode("should read?: status error register", errorEnumeration);
            return new Pair<>(transferStatus, length);
         }

         try {
            this.readRetrySleep();
         } catch (InterruptedException e) {
            this.state.setStateMachineRunning(false);
            Thread.currentThread().interrupt();
            return new Pair<>(TransferStatus.DISABLED, 0);
         }
      }

      return new Pair<>(TransferStatus.DISABLED, 0);
   }

   private static boolean writeBufferHasSomeCapacityLeft(byte[] acknowledge) {
      if (acknowledge[0] != TransferStatus.DISABLED.getId() && acknowledge[0] != TransferStatus.IDLE_AND_FULL.getId()) {
         int bufferSize = acknowledge[1] & 15;
         int actualSize = acknowledge[1] >> 4;
         return actualSize <= bufferSize - 1;
      } else {
         return false;
      }
   }

   private static boolean checkRetcode(String message, int retcode) {
      if (retcode != 0) {
         LOGGER.error("Error in {}: {}", message, retcode);
         return false;
      } else {
         return true;
      }
   }

   private CommunicationState performSleep(long delay) throws InterruptedException {
      LOGGER.trace("Sleeping for {}ms", delay);
      Thread.sleep(delay);
      return this.computeNextState(CommunicationState.Action.SLEEP);
   }

   @Override
   public UsbCommunicationState getState() {
      return this.state;
   }
}
