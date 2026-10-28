package com.bosch.ebike.diagnostic.communication.bike3.mcsp.impl.definitions;

import kotlin.Pair;

public class SegmentationFrame {
   public static final int HEADER_SIZE = 2;
   protected final boolean endFlag;
   protected final McspChannel channel;
   protected final byte[] data;
   protected final int startIdx;
   protected final int endIdx;

   public SegmentationFrame(boolean endFlag, McspChannel channel, byte[] data) {
      this(endFlag, channel, data, 0, data.length);
   }

   public SegmentationFrame(boolean endFlag, McspChannel channel, byte[] data, int startIdx, int endIdx) {
      this.endFlag = endFlag;
      this.channel = channel;
      this.data = data;
      this.startIdx = startIdx;
      this.endIdx = endIdx;
   }

   public int getDataSize() {
      return this.endIdx - this.startIdx;
   }

   public int getEncodedSize() {
      return this.getDataSize() + 2;
   }

   public byte[] encodeFrame() {
      int dataSize = this.getDataSize();
      int totalSize = this.getEncodedSize();
      byte[] frameData = new byte[totalSize];
      byte firstByte = (byte)(dataSize >> 8 & 15);
      if (this.endFlag) {
         firstByte = (byte)(firstByte | 16);
      }

      firstByte = (byte)(firstByte | this.channel.getId() << 5);
      byte secondByte = (byte)(dataSize & 0xFF);
      frameData[0] = firstByte;
      frameData[1] = secondByte;
      System.arraycopy(this.data, this.startIdx, frameData, 2, dataSize);
      return frameData;
   }

   public Pair<SegmentationFrame, SegmentationFrame> split(int maxSize) {
      maxSize -= 2;
      if (maxSize <= 0) {
         return new Pair<>(null, this);
      } else {
         return maxSize >= this.getDataSize()
            ? new Pair<>(this, null)
            : new Pair<>(
               new SegmentationFrame(false, this.channel, this.data, this.startIdx, this.startIdx + maxSize),
               new SegmentationFrame(this.endFlag, this.channel, this.data, this.startIdx + maxSize, this.endIdx)
            );
      }
   }

   public SegmentationFrame withEndFlag(boolean endFlag) {
      return new SegmentationFrame(endFlag, this.channel, this.data, this.startIdx, this.endIdx);
   }

   public boolean isEndFlag() {
      return this.endFlag;
   }

   public McspChannel getChannel() {
      return this.channel;
   }

   public byte[] getData() {
      return this.data;
   }
}
