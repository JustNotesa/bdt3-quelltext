package com.bosch.ebike.diagnostic.communication.bike3.mcsp.impl;

import com.bosch.ebike.diagnostic.base.domain.bike.communication.mcsp.McspState;
import com.bosch.ebike.diagnostic.base.domain.bike.communication.mcsp.UsbCommunicationState;
import com.bosch.ebike.diagnostic.communication.bike3.mcsp.impl.definitions.SegmentationPacket;

public interface McspLayer {
   boolean onUsbConnected(UsbCommunicationState usbState, McspState initialState);

   void onUsbDisconnected();

   boolean controlChannelHasWriteRequest();

   boolean anyChannelHasWriteRequestAndCapacity();

   SegmentationPacket getNextPacket();

   void processNextReceiveSegmentationPackage(byte[] segmentationPackage);
}
