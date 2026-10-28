package com.bosch.ebike.diagnostic.communication.bike3.mcsp.api;

import java.util.function.Consumer;

public interface McspDataChannel {
   void addReceiver(Object var1, Consumer<byte[]> var2);

   void removeReceiver(Object var1);

   void sendData(byte[] var1);

   void cancelCurrentTransferByTruncating();
}
