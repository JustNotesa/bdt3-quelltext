package com.bosch.ebike.diagnostic.adapter.bes2.communication.uds;

import com.bosch.ebike.diagnostic.adapter.bes2.communication.uds.definitions.UsbTransportType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class HandshakeHmiProtocol {
   private static final Logger LOGGER = LoggerFactory.getLogger(HandshakeHmiProtocol.class);
   private static final long WAIT_TIME_BETWEEN_WRITE_READ = 0L;
   private static final long READ_TIMEOUT = 100L;
   private final HidAdapter hidAdapter;

   public HandshakeHmiProtocol(HidAdapter hidAdapter) {
      this.hidAdapter = hidAdapter;
   }

   public UsbTransportType handshakeHMI(int protocolId) {
      UsbTransportType transportType = UsbTransportType.NONE;
      if (this.hidAdapter != null) {
         byte[] hidRX = this.sendPcHello(protocolId);
         if (hidRX.length == 0) {
            transportType = UsbTransportType.NOT_CONNECTED;
         } else if (hidRX[0] == 0) {
            if (hidRX[1] == -1) {
               transportType = UsbTransportType.HANDSHAKE_FAILURE;
            } else if (hidRX[1] == 1) {
               switch (hidRX[2]) {
                  case 1:
                     transportType = UsbTransportType.LEGACY;
                     break;
                  case 2:
                     transportType = UsbTransportType.SLIDING_WINDOW_A;
                     break;
                  case 3:
                     transportType = UsbTransportType.SLIDING_WINDOW_B;
                     break;
                  case 4:
                     transportType = UsbTransportType.SLIDING_WINDOW_C;
               }
            }
         }
      }

      return transportType;
   }

   private byte[] sendPcHello(int protocolId) {
      if (this.hidAdapter == null) {
         return new byte[0];
      }

      byte[] hidTX = new byte[64];
      hidTX[0] = 0;
      hidTX[1] = 0;
      switch (protocolId) {
         case 1:
         default:
            hidTX[2] = 1;
            hidTX[3] = 1;
            break;
         case 2:
            hidTX[2] = 2;
            hidTX[3] = 2;
            hidTX[4] = 1;
            break;
         case 3:
            hidTX[2] = 3;
            hidTX[3] = 3;
            hidTX[4] = 2;
            hidTX[5] = 1;
            break;
         case 4:
            hidTX[2] = 4;
            hidTX[3] = 4;
            hidTX[4] = 3;
            hidTX[5] = 2;
            hidTX[6] = 1;
      }

      LOGGER.debug("Handshake request buffer: {}", byteArrayToHexString(hidTX, hidTX.length));
      byte[] hidRx = this.hidAdapter.sendRequest((byte)0, hidTX, 0L, 100L);
      LOGGER.debug("Handshake response buffer: {}", byteArrayToHexString(hidRx, hidRx.length));
      return hidRx;
   }

   private static String byteArrayToHexString(byte[] bytes, int len) {
      String hexString = "";
      if (bytes != null) {
         for (int i = 0; i < len && i < bytes.length; i++) {
            hexString = hexString.concat(String.format("%02X", bytes[i] & 255));
         }
      } else {
         hexString = "null";
      }

      return hexString;
   }
}
