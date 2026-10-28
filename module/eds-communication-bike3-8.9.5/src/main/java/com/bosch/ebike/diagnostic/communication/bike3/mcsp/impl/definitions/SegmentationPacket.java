package com.bosch.ebike.diagnostic.communication.bike3.mcsp.impl.definitions;

import java.util.List;
import java.util.stream.Collectors;

public class SegmentationPacket {
   protected final List<SegmentationFrame> frames;

   public SegmentationPacket(List<SegmentationFrame> frames) {
      this.frames = frames;
   }

   public List<SegmentationFrame> getFrames() {
      return this.frames;
   }

   public byte[] encodePacket() {
      List<byte[]> framesEncoded = this.frames.stream().map(SegmentationFrame::encodeFrame).collect(Collectors.toList());
      int totalSize = framesEncoded.stream().mapToInt(it -> it.length).sum();
      byte[] buf = new byte[totalSize];
      int runningSize = 0;

      for (byte[] frame : framesEncoded) {
         System.arraycopy(frame, 0, buf, runningSize, frame.length);
         runningSize += frame.length;
      }

      return buf;
   }
}
