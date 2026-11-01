package com.bosch.ebike.diagnostic.communication.bike3.mcsp.api;

import java.util.function.Consumer;

public interface McspDataChannel {
   void addReceiver(Object instance, Consumer<byte[]> receiver);

   void removeReceiver(Object instance);

   void sendData(byte[] data);

   void cancelCurrentTransferByTruncating();
}
