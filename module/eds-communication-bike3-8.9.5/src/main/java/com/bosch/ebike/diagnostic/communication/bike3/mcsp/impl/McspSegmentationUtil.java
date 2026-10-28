package com.bosch.ebike.diagnostic.communication.bike3.mcsp.impl;

import com.bosch.ebike.diagnostic.communication.bike3.mcsp.impl.definitions.McspChannel;
import com.bosch.ebike.diagnostic.communication.bike3.mcsp.impl.definitions.SegmentationFrame;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

public class McspSegmentationUtil {
   public static final int HEADER_SIZE = 2;
   public static final int MAX_SEGMENT_SIZE = 4095;

   private McspSegmentationUtil() {
   }

   static List<SegmentationFrame> splitFramesByChannel(byte[] receivedData) {
      int offset = 0;
      ArrayList<SegmentationFrame> frames = new ArrayList<>();

      while (offset < receivedData.length) {
         int payloadSize = getPayloadSize(receivedData, offset);
         McspChannel channel = getChannel(receivedData, offset);
         boolean isEndOfFrame = isEndOfFrame(receivedData, offset);
         ByteBuffer frameData = ByteBuffer.allocate(payloadSize);
         frameData.put(receivedData, offset + 2, payloadSize);
         offset += 2 + payloadSize;
         frames.add(new SegmentationFrame(isEndOfFrame, channel, frameData.array()));
      }

      return frames;
   }

   private static boolean isEndOfFrame(byte[] header, int offset) {
      return (header[offset] >> 4 & 1) == 1;
   }

   private static int getPayloadSize(byte[] frame, int offset) {
      int value = 0;
      value |= frame[offset] & 15;
      value <<= 8;
      return value | frame[1 + offset] & 0xFF;
   }

   private static McspChannel getChannel(byte[] frame, int offset) {
      int id = frame[offset] >> 5 & 7;
      return McspChannel.valueOf(id);
   }
}
