package com.bosch.ebike.diagnostic.communication.bike3.mcsp.impl.definitions;

import com.bosch.ebike.diagnostic.common.common.util.ByteUtils;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.StringJoiner;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public abstract class McspCommand {
   private static final Logger LOGGER = LoggerFactory.getLogger(McspCommand.class);
   public static final byte MCSP_VERSION = 3;
   public static final byte MCSP_VERSION_BYTE = 1;
   public static final byte ADVANCE_TRANSMIT_WINDOW_BYTE = 2;
   public static final byte DISABLE_FLOW_CONTROL_BYTE = 3;
   public static final byte MAXIMUM_SEGMENTATION_PACKET_BYTE = 4;
   protected final byte id;

   public static McspCommand decode(ByteBuffer data) {
      data.order(ByteOrder.BIG_ENDIAN);

      try {
         byte commandId = data.get();
         switch (commandId) {
            case 1:
               byte version = data.get();
               if (version != 3) {
                  LOGGER.error("Unexpected version: {}", version);
               } else {
                  if (!data.hasRemaining()) {
                     return new McspCommand.Version();
                  }

                  LOGGER.error("Command too long! Expected 2 bytes, got {}", ByteUtils.lazyBytesToHex(data.array()));
               }
               break;
            case 2:
               byte channelIdx = data.get();
               int windowSize = data.getInt();
               McspChannel channelx = McspChannel.valueOf(channelIdx);
               if (channelx == null) {
                  LOGGER.error("Unexpected channel! {}", channelIdx);
               } else {
                  if (!data.hasRemaining()) {
                     return new McspCommand.AdvanceTransmitWindow(channelx, windowSize);
                  }

                  LOGGER.error("Command too long! Expected 6 bytes, got {}", ByteUtils.lazyBytesToHex(data.array()));
               }
               break;
            case 3:
               byte channelId = data.get();
               McspChannel channel = McspChannel.valueOf(channelId);
               if (channel == null) {
                  LOGGER.error("Unexpected channel! {}", channelId);
               } else {
                  if (!data.hasRemaining()) {
                     return new McspCommand.DisableFlowControl(channel);
                  }

                  LOGGER.error("Command too long! Expected 6 bytes, got {}", ByteUtils.lazyBytesToHex(data.array()));
               }
               break;
            case 4:
               short size = data.getShort();
               if (!data.hasRemaining()) {
                  return new McspCommand.MaximumSegmentationPacketSize(size);
               }

               LOGGER.error("Command too long! Expected 2 bytes, got {}", ByteUtils.lazyBytesToHex(data.array()));
               break;
            default:
               LOGGER.error("Unknown command! {}", ByteUtils.lazyBytesToHex(data.array()));
         }

         return null;
      } catch (BufferUnderflowException e) {
         LOGGER.error("Input too small! {}", ByteUtils.lazyBytesToHex(data.array()), e);
         return null;
      }
   }

   public int getLength() {
      return 1 + this.getPayloadLength();
   }

   protected abstract int getPayloadLength();

   public byte[] encode() {
      ByteBuffer buf = ByteBuffer.allocate(this.getLength());
      this.encode(buf);
      return buf.array();
   }

   public void encode(ByteBuffer buf) {
      buf.order(ByteOrder.BIG_ENDIAN);
      buf.put(this.id);
      this.encodePayload(buf);
   }

   protected abstract void encodePayload(ByteBuffer var1);

   McspCommand(byte id) {
      this.id = id;
   }

   public static class AdvanceTransmitWindow extends McspCommand {
      protected final McspChannel channel;
      protected final int advance;

      public AdvanceTransmitWindow(McspChannel channel, int advance) {
         super((byte)2);
         this.channel = channel;
         this.advance = advance;
      }

      @Override
      protected int getPayloadLength() {
         return 5;
      }

      @Override
      protected void encodePayload(ByteBuffer buf) {
         buf.put(this.channel.getId());
         buf.putInt(this.advance);
      }

      public McspChannel getChannel() {
         return this.channel;
      }

      public int getAdvance() {
         return this.advance;
      }

      @Override
      public String toString() {
         return new StringJoiner(", ", McspCommand.AdvanceTransmitWindow.class.getSimpleName() + "[", "]")
            .add("channel=" + this.channel)
            .add("advance=" + this.advance)
            .toString();
      }
   }

   public static class DisableChannel extends McspCommand.AdvanceTransmitWindow {
      public DisableChannel(McspChannel channel) {
         super(channel, 0);
      }
   }

   public static class DisableFlowControl extends McspCommand {
      protected final McspChannel channel;

      public DisableFlowControl(McspChannel channel) {
         super((byte)3);
         this.channel = channel;
      }

      @Override
      protected int getPayloadLength() {
         return 1;
      }

      @Override
      protected void encodePayload(ByteBuffer buf) {
         buf.put(this.channel.getId());
      }

      public McspChannel getChannel() {
         return this.channel;
      }

      @Override
      public String toString() {
         return new StringJoiner(", ", McspCommand.DisableFlowControl.class.getSimpleName() + "[", "]").add("channel=" + this.channel).toString();
      }
   }

   public static class MaximumSegmentationPacketSize extends McspCommand {
      protected final short size;

      public MaximumSegmentationPacketSize(short size) {
         super((byte)4);
         this.size = size;
      }

      @Override
      protected int getPayloadLength() {
         return 2;
      }

      @Override
      protected void encodePayload(ByteBuffer buf) {
         buf.putShort(this.size);
      }

      public short getSize() {
         return this.size;
      }

      @Override
      public String toString() {
         return new StringJoiner(", ", McspCommand.MaximumSegmentationPacketSize.class.getSimpleName() + "[", "]").add("size=" + this.size).toString();
      }
   }

   public static class Version extends McspCommand {
      public Version() {
         super((byte)1);
      }

      @Override
      protected int getPayloadLength() {
         return 1;
      }

      @Override
      protected void encodePayload(ByteBuffer buf) {
         buf.put((byte)3);
      }

      @Override
      public String toString() {
         return new StringJoiner(", ", McspCommand.Version.class.getSimpleName() + "[", "]").toString();
      }
   }
}
