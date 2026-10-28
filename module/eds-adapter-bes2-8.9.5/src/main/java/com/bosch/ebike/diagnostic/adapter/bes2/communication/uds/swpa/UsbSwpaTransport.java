package com.bosch.ebike.diagnostic.adapter.bes2.communication.uds.swpa;

import com.bosch.ebike.diagnostic.adapter.bes2.communication.uds.HidAdapter;
import com.bosch.ebike.diagnostic.adapter.bes2.communication.uds.UsbTransportLayer;
import com.bosch.ebike.diagnostic.adapter.bes2.communication.uds.utils.IsoTpUtils;
import com.bosch.ebike.diagnostic.adapter.bes2.communication.uds.utils.UdsUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class UsbSwpaTransport implements UsbTransportLayer {
   private static final Logger LOGGER = LoggerFactory.getLogger(UsbSwpaTransport.class);
   private final SyncMessageInputBuffer inputBuffer;
   private final HmiFreeBufferLength hmiFreeBufferLength;
   private final HmiMessageSequenceNumber hmiMessageSequenceNumber;
   private final HmiMessageAcknowledgeNumber hmiMessageAcknowledgeNumber;
   private final HidAdapter hidAdapter;
   private HidBufferReader hidBufferReader;
   private final short hmiCanId;
   private byte protocolId;
   private static final byte COMPAR_CAN_FRAME_FILLER_BYTE = 0;
   private static final boolean COMPAR_FILLER_BYTE_HANDLING = true;

   public UsbSwpaTransport(
      HidAdapter hidAdapter,
      SyncMessageInputBuffer inputBuffer,
      HmiFreeBufferLength hmiFreeBufferLength,
      HmiMessageSequenceNumber hmiMessageSequenceNumber,
      HmiMessageAcknowledgeNumber hmiMessageAcknowledgeNumber,
      short hmiCanId,
      byte protocolId
   ) {
      this.hidAdapter = hidAdapter;
      this.inputBuffer = inputBuffer;
      this.hmiFreeBufferLength = hmiFreeBufferLength;
      this.hmiMessageSequenceNumber = hmiMessageSequenceNumber;
      this.hmiMessageAcknowledgeNumber = hmiMessageAcknowledgeNumber;
      this.hmiCanId = hmiCanId;
      this.protocolId = protocolId;
   }

   public synchronized byte[] sendSegmentedMessage(short toCanId, short fromCanId, byte[] data, long readTimeout) {
      byte[] flowControlFrame = this.sendFirstFrame(toCanId, fromCanId, data, readTimeout);
      this.sendConsecutiveFrames(toCanId, fromCanId, data, flowControlFrame, readTimeout);
      return this.readResponse(readTimeout);
   }

   private byte[] sendFirstFrame(short toCanId, short fromCanId, byte[] data, long readTimeout) {
      byte[] udsRX = new byte[0];
      byte[] canData = new byte[8];
      canData[0] = (byte)((data.length >>> 8 & 15) + 16);
      canData[1] = (byte)(data.length & 0xFF);
      System.arraycopy(data, 0, canData, 2, 6);
      byte[] canFrame = this.createCANFrameBuffer(toCanId, canData);
      if (this.writeRequest(canFrame, true)) {
         this.hidBufferReader.readFromHidInputBuffer(readTimeout);

         for (int index = 0; index < this.inputBuffer.getBufferLength(); index++) {
            CanMessage inputMessage = this.inputBuffer.get(index);
            if (inputMessage.getCanId() == fromCanId) {
               this.inputBuffer.remove(index);
               udsRX = new byte[inputMessage.getPayload().length];
               System.arraycopy(inputMessage.getPayload(), 0, udsRX, 0, udsRX.length);
            }
         }
      }

      return udsRX;
   }

   private void sendConsecutiveFrames(short toCanId, short fromCanId, byte[] data, byte[] flowControlFrame, long readTimeout) {
      byte[] canData = new byte[8];
      int bufferReaderCalls = 0;
      if (!UdsUtils.handleFlowControlFrame(flowControlFrame)) {
         LOGGER.error("Flow control frame expected, but not received");
      } else {
         int blockSize = flowControlFrame[1];
         int numCanFrames = (data.length - 6) / 7;
         int lastFrameLength = (data.length - 6) % 7;
         int dataIndex = 6;
         int dataLen = 7;
         int frameSequenceNumber = 1;
         int consecutiveFramesSentCount = 0;
         if (lastFrameLength > 0) {
            numCanFrames++;
         }

         while (numCanFrames > 0) {
            int framesToSend = this.hmiFreeBufferLength.get() / 11;
            if (framesToSend == 0) {
               this.getHmiBufferSize(readTimeout);
               if (++bufferReaderCalls > 100) {
                  break;
               }
            } else {
               bufferReaderCalls = 0;
               int numMsg = numCanFrames;
               if (numMsg > 5) {
                  numMsg = 5;
               }

               if (numMsg > framesToSend) {
                  numMsg = framesToSend;
               }

               byte[] hidTX = this.createHidBuffer(this.hidBufferReader.getMsgSequenceNumber(), numMsg, 0);
               int payloadStartIndex = 8;

               while (numMsg > 0 && (consecutiveFramesSentCount < blockSize || blockSize == 0)) {
                  canData[0] = (byte)(frameSequenceNumber % 16 + 32);
                  if (dataIndex + dataLen > data.length) {
                     dataLen = data.length - dataIndex;
                  }

                  System.arraycopy(data, dataIndex, canData, 1, dataLen);
                  byte[] canFrame = this.createCANFrameBuffer(toCanId, canData);
                  System.arraycopy(canFrame, 0, hidTX, payloadStartIndex, canFrame.length);
                  dataIndex += dataLen;
                  payloadStartIndex += 11;
                  framesToSend--;
                  consecutiveFramesSentCount++;
                  numCanFrames--;
                  frameSequenceNumber++;
                  numMsg--;
               }

               if (!this.transmitHidMessage(hidTX, true)) {
                  LOGGER.error("Transmission of a consecutive frame failed.");
                  return;
               }

               if (consecutiveFramesSentCount == blockSize) {
                  consecutiveFramesSentCount = 0;
                  this.hidBufferReader.readFromHidInputBuffer(readTimeout);

                  for (int index = 0; index < this.inputBuffer.getBufferLength(); index++) {
                     CanMessage inputMessage = this.inputBuffer.get(index);
                     if (inputMessage.getCanId() == fromCanId) {
                        this.inputBuffer.remove(index);
                        flowControlFrame = inputMessage.getPayload();
                        if (!UdsUtils.handleFlowControlFrame(flowControlFrame)) {
                           LOGGER.error("Flow control frame expected, but not received");
                           return;
                        }
                        break;
                     }
                  }
               }
            }
         }
      }
   }

   public boolean initCommunication(long readTimeout, int protocolId) {
      this.hidBufferReader = new HidBufferReader(
         this.inputBuffer, this.hidAdapter, this.hmiFreeBufferLength, this.hmiMessageSequenceNumber, this.hmiMessageAcknowledgeNumber, protocolId
      );
      this.protocolId = (byte)protocolId;
      return this.getHmiBufferSize(readTimeout) != 0;
   }

   private int getHmiBufferSize(long readTimeout) {
      int result = 0;
      switch (this.protocolId) {
         case 2:
         case 4:
            result = this.checkDeviceStateAndGetBufferSize(readTimeout) ? this.hmiFreeBufferLength.get() : 0;
            break;
         case 3:
            result = 1;
            this.hmiFreeBufferLength.set(2000);
      }

      return result;
   }

   private boolean checkDeviceStateAndGetBufferSize(long readTimeout) {
      if (this.hidAdapter.writeRequest((byte)0, this.createHidBuffer(0, 0, 0), true)) {
         byte[] hidRx = this.hidAdapter.readResponse(readTimeout);
         if (hidRx.length > 0) {
            this.hmiFreeBufferLength.set((hidRx[4] & 255) << 8 | hidRx[5] & 255);
            return true;
         }
      }

      LOGGER.warn("HID device response buffer size could not be read from the device.");
      return false;
   }

   @Override
   public synchronized byte[] sendRequest(byte[] requestBuffer, long waitTimeBetweenWriteRead, long readTimeout) {
      if (requestBuffer != null && requestBuffer.length >= 8) {
         byte[] newRequestBuffer = this.createHidBuffer(this.hidBufferReader.getMsgSequenceNumber(), 1, 0);
         short canID = IsoTpUtils.getShortFromByteArray(requestBuffer, 1);
         if (canID == this.hmiCanId) {
            newRequestBuffer[7] = 1;
         } else {
            newRequestBuffer[7] = 0;
         }

         System.arraycopy(requestBuffer, 1, newRequestBuffer, 8, requestBuffer.length - 8);
         int messageLength = requestBuffer[6];
         if (messageLength <= this.hmiFreeBufferLength.get() && this.transmitHidMessage(newRequestBuffer, true)) {
            UdsUtils.waitMilliSeconds(waitTimeBetweenWriteRead);
            return this.readResponse(readTimeout);
         } else {
            return new byte[0];
         }
      } else {
         return new byte[0];
      }
   }

   @Override
   public byte[] readResponse(long readTimeout) {
      this.hidBufferReader.readFromHidInputBuffer(readTimeout);
      if (this.inputBuffer.getBufferLength() > 0) {
         byte[] responseBuffer = new byte[64];
         CanMessage canRX = this.inputBuffer.get(0);
         this.inputBuffer.remove(0);
         responseBuffer[0] = 0;
         IsoTpUtils.putShortInByteArray(canRX.getCanId(), responseBuffer, 1);
         responseBuffer[3] = (byte)canRX.getPayload().length;
         System.arraycopy(canRX.getPayload(), 0, responseBuffer, 4, canRX.getPayload().length);
         return responseBuffer;
      } else {
         return new byte[0];
      }
   }

   @Override
   public synchronized boolean writeRequest(byte[] requestBuffer, boolean clearResponseBuffer) {
      byte[] hidTX = this.createHidBuffer(this.hidBufferReader.getMsgSequenceNumber(), 1, 0);
      int buffersize = requestBuffer.length;
      short canID = IsoTpUtils.getShortFromByteArray(requestBuffer, 0);
      if (canID == this.hmiCanId) {
         hidTX[7] = 1;
      } else {
         hidTX[7] = 0;
      }

      if (buffersize + 8 > 64) {
         buffersize = 56;
      }

      System.arraycopy(requestBuffer, 0, hidTX, 8, buffersize);
      int hmiBufferSize = this.hmiFreeBufferLength.get();
      if (buffersize > hmiBufferSize) {
         LOGGER.warn("HMI has not enough buffer ({} bytes) for HID message ({} bytes).", hmiBufferSize, buffersize);
         return false;
      } else {
         return this.transmitHidMessage(hidTX, clearResponseBuffer);
      }
   }

   private void refreshPcMessageSequenceNumber() {
      int number = this.hidBufferReader.getMsgSequenceNumber();
      if (++number > 254) {
         number = 0;
      }

      this.hidBufferReader.setMsgSequenceNumber(number);
   }

   private byte[] createHidBuffer(int msgSequenceNumber, int msgCount, int msgType) {
      byte[] hidTX = new byte[64];
      hidTX[0] = this.protocolId;
      hidTX[1] = 0;
      hidTX[2] = (byte)msgSequenceNumber;
      hidTX[3] = 0;
      hidTX[4] = -1;
      hidTX[5] = -1;
      hidTX[6] = (byte)(msgCount * 11);
      hidTX[7] = (byte)msgType;
      return hidTX;
   }

   private byte[] createCANFrameBuffer(short canID, byte[] data) {
      byte[] canFrame = new byte[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
      if (data.length <= 8) {
         IsoTpUtils.putShortInByteArray(canID, canFrame, 0);
         canFrame[2] = (byte)data.length;
         System.arraycopy(data, 0, canFrame, 3, data.length);
         canFrame[2] = 8;
      }

      return canFrame;
   }

   private boolean transmitHidMessage(byte[] hidTX, boolean clearResponseBuffer) {
      boolean result = this.hidAdapter.writeRequest((byte)0, hidTX, clearResponseBuffer);
      if (result) {
         this.hmiFreeBufferLength.subtract(hidTX[6] & 255);
         this.refreshPcMessageSequenceNumber();
         if (this.protocolId == 4) {
            int loopCounter = 0;

            while (loopCounter++ < 10 && result && this.hidBufferReader.readFromHidInputBuffer(100L) <= 0) {
               result = this.hidAdapter.writeRequest((byte)0, hidTX, clearResponseBuffer);
            }
         }
      }

      return result;
   }

   @Override
   public void setMinimumMessageInterval(long delay) {
      this.hidAdapter.setMinimumMessageInterval(delay);
   }
}
