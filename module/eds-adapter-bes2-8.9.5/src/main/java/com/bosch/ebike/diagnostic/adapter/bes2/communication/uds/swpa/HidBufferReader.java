package com.bosch.ebike.diagnostic.adapter.bes2.communication.uds.swpa;

import com.bosch.ebike.diagnostic.adapter.bes2.communication.uds.HandshakeHmiProtocol;
import com.bosch.ebike.diagnostic.adapter.bes2.communication.uds.HidAdapter;
import org.jetbrains.annotations.NotNull;

public class HidBufferReader {
   private final SyncMessageInputBuffer inputBuffer;
   private final HidAdapter communication;
   private final HmiFreeBufferLength hmiFreeBufferLength;
   private final HmiMessageSequenceNumber messageSequenceNumber;
   private final HmiMessageAcknowledgeNumber messageAcknowledgeNumber;
   private final int protocolId;

   public HidBufferReader(
      @NotNull SyncMessageInputBuffer inputBuffer,
      @NotNull HidAdapter communication,
      @NotNull HmiFreeBufferLength hmiFreeBufferLength,
      @NotNull HmiMessageSequenceNumber messageSequenceNumber,
      @NotNull HmiMessageAcknowledgeNumber messageAcknowledgeNumber,
      int protocolId
   ) {
      this.inputBuffer = inputBuffer;
      this.communication = communication;
      this.hmiFreeBufferLength = hmiFreeBufferLength;
      this.messageSequenceNumber = messageSequenceNumber;
      this.messageAcknowledgeNumber = messageAcknowledgeNumber;
      this.protocolId = protocolId;
   }

   public void setMsgSequenceNumber(int num) {
      this.messageSequenceNumber.set(num);
   }

   public int getMsgSequenceNumber() {
      return this.messageSequenceNumber.get();
   }

   public int readFromHidInputBuffer(long readTimeout) {
      byte[] hidRX = this.communication.readResponse(readTimeout);
      if (hidRX.length > 0) {
         switch (hidRX[0]) {
            case 0:
               if (hidRX[1] == -1) {
                  HandshakeHmiProtocol handshake = new HandshakeHmiProtocol(this.communication);
                  handshake.handshakeHMI(this.protocolId);
                  this.messageSequenceNumber.set(0);
               }
            case 1:
            default:
               break;
            case 2:
            case 4:
               this.updateInputBuffer(hidRX);
               this.hmiFreeBufferLength.set((hidRX[4] & 255) << 8 | hidRX[5] & 255);
               this.messageAcknowledgeNumber.set(hidRX[2]);
               break;
            case 3:
               this.updateInputBuffer(hidRX);
               this.hmiFreeBufferLength.set(200);
               this.messageAcknowledgeNumber.set(hidRX[2]);
         }
      }

      return hidRX.length;
   }

   public int getHidAcknowledgeMessage() {
      byte[] hidRX = this.communication.readResponse(10L);
      if (hidRX.length > 0) {
         this.hmiFreeBufferLength.set((hidRX[4] & 255) << 8 | hidRX[5] & 255);
         this.messageAcknowledgeNumber.set(hidRX[2]);
         this.updateInputBuffer(hidRX);
      }

      return hidRX.length;
   }

   private void updateInputBuffer(byte[] hidRX) {
      byte mt = hidRX[1];
      byte ibc = hidRX[6];
      byte idt = hidRX[7];
      if (mt == 0) {
         switch (idt) {
            case 0:
               int index = 8;

               while (index < ibc) {
                  short canIdx = (short)((hidRX[index] & 255) << 8 | hidRX[index + 1] & 0xFF);
                  int dlcx = hidRX[index + 2];
                  byte[] payloadx = new byte[dlcx];
                  System.arraycopy(hidRX, index + 3, payloadx, 0, dlcx);
                  this.inputBuffer.add(new CanMessage(canIdx, payloadx));
                  index = index + 3 + dlcx;
               }
               break;
            case 1:
               short canId = (short)((hidRX[8] & 255) << 8 | hidRX[9] & 0xFF);
               int dlc = hidRX[10];
               byte[] payload = new byte[dlc];
               System.arraycopy(hidRX, 11, payload, 0, dlc);
               this.inputBuffer.add(new CanMessage(canId, payload));
         }
      }
   }
}
