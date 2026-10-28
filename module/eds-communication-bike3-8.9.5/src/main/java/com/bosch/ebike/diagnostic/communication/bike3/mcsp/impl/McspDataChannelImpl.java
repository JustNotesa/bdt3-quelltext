package com.bosch.ebike.diagnostic.communication.bike3.mcsp.impl;

import com.bosch.ebike.diagnostic.communication.bike3.mcsp.api.McspDataChannel;
import com.bosch.ebike.diagnostic.communication.bike3.mcsp.impl.definitions.McspChannel;
import com.bosch.ebike.diagnostic.communication.bike3.mcsp.impl.definitions.SegmentationFrame;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import kotlin.Pair;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

class McspDataChannelImpl implements McspDataChannel {
   private static final Logger LOGGER = LoggerFactory.getLogger(McspDataChannelImpl.class);
   public static final int MAX_RECEIVE_WINDOW = 32768;
   private final McspChannel channel;
   private final Map<Object, Consumer<byte[]>> receiverList = Collections.synchronizedMap(new HashMap<>());
   private final List<SegmentationFrame> incomingPartialFrames = new ArrayList<>();
   private final Queue<SegmentationFrame> dataQueue = new ConcurrentLinkedQueue<>();
   private SegmentationFrame currentSegmentationPackage;
   private final boolean defaultFlowControlEnabled;
   private boolean flowControlEnabled;
   private int transmitWindow;
   private int receiveWindow;

   public McspDataChannelImpl(McspChannel channel, boolean defaultFlowControlEnabled) {
      this.channel = channel;
      this.defaultFlowControlEnabled = defaultFlowControlEnabled;
      this.flowControlEnabled = defaultFlowControlEnabled;
   }

   @Override
   public void addReceiver(Object instance, Consumer<byte[]> receiver) {
      this.receiverList.put(instance, receiver);
   }

   @Override
   public void removeReceiver(Object instance) {
      this.receiverList.remove(instance);
   }

   @Override
   public void sendData(byte[] data) {
      this.dataQueue.add(new SegmentationFrame(true, this.channel, data));
   }

   @Override
   public synchronized void cancelCurrentTransferByTruncating() {
      if (this.currentSegmentationPackage != null) {
         this.currentSegmentationPackage = this.currentSegmentationPackage.split(3).getFirst().withEndFlag(true);
      }
   }

   void receiveData(SegmentationFrame frameData) {
      this.incomingPartialFrames.add(frameData);
      if (this.flowControlEnabled) {
         this.receiveWindow = this.receiveWindow - frameData.getDataSize();
         LOGGER.trace("receive window is {}", this.receiveWindow);
      }

      if (frameData.isEndFlag()) {
         if (!this.receiverList.isEmpty()) {
            List<byte[]> datas = this.incomingPartialFrames.stream().map(SegmentationFrame::getData).collect(Collectors.toList());
            int datasLength = datas.stream().mapToInt(it -> it.length).sum();
            byte[] resultData = new byte[datasLength];
            int idx = 0;

            for (byte[] data : datas) {
               System.arraycopy(data, 0, resultData, idx, data.length);
               idx += data.length;
            }

            this.publishData(resultData);
         }

         this.incomingPartialFrames.clear();
      }
   }

   void publishData(byte[] data) {
      this.receiverList.values().forEach(receiver -> receiver.accept(data));
   }

   public boolean isFlowControlEnabled() {
      return this.flowControlEnabled;
   }

   public void setFlowControlEnabled(boolean flowControlEnabled) {
      this.flowControlEnabled = flowControlEnabled;
   }

   public int getTransmitWindow() {
      return this.transmitWindow;
   }

   public void setTransmitWindow(int transmitWindow) {
      this.transmitWindow = transmitWindow;
   }

   public void decreaseTransmitWindow(int byHowMuch) {
      this.transmitWindow -= byHowMuch;
   }

   public void increaseTransmitWindow(int byHowMuch) {
      this.transmitWindow += byHowMuch;
   }

   public void increaseReceiveWindow(int byHowMuch) {
      this.receiveWindow += byHowMuch;
   }

   public synchronized SegmentationFrame getNextFrame(int outerMaxSize) {
      if (this.currentSegmentationPackage == null) {
         this.currentSegmentationPackage = this.dataQueue.poll();
      }

      if (this.currentSegmentationPackage == null) {
         return null;
      }

      int maxSize = this.flowControlEnabled ? Math.min(outerMaxSize, this.transmitWindow) : outerMaxSize;
      Pair<SegmentationFrame, SegmentationFrame> split = this.currentSegmentationPackage.split(maxSize);
      this.currentSegmentationPackage = split.getSecond();
      SegmentationFrame result = split.getFirst();
      if (this.flowControlEnabled && result != null) {
         this.decreaseTransmitWindow(result.getDataSize());
      }

      return result;
   }

   public void reset() {
      this.dataQueue.clear();
      this.partialReset();
   }

   public void partialReset() {
      this.incomingPartialFrames.clear();
      this.currentSegmentationPackage = null;
      this.flowControlEnabled = this.defaultFlowControlEnabled;
      this.transmitWindow = 0;
      this.receiveWindow = 0;
   }

   public McspChannel getChannel() {
      return this.channel;
   }

   public int getReceiveWindow() {
      return this.receiveWindow;
   }

   public synchronized boolean hasWriteRequestAndCapacity() {
      return (this.currentSegmentationPackage != null || !this.getDataQueue().isEmpty()) && this.canWriteCheckFlowControl();
   }

   private boolean canWriteCheckFlowControl() {
      return !this.isFlowControlEnabled() ? true : this.getTransmitWindow() > 2;
   }

   public Queue<SegmentationFrame> getDataQueue() {
      return this.dataQueue;
   }

   public SegmentationFrame getCurrentSegmentationPackage() {
      return this.currentSegmentationPackage;
   }
}
