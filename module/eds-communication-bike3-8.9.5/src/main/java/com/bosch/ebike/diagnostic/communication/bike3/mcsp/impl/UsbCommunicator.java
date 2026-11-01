package com.bosch.ebike.diagnostic.communication.bike3.mcsp.impl;

import com.bosch.ebike.diagnostic.base.domain.bike.communication.mcsp.UsbCommunicationState;
import com.bosch.ebike.diagnostic.base.domain.communication.usb.api.UsbEventData;
import com.bosch.ebike.diagnostic.base.domain.communication.usb.impl.winusb.WinUsb;
import com.bosch.ebike.diagnostic.common.common.Initializable;

public interface UsbCommunicator extends Initializable {
   int BOSCH_VID = 4236;
   int DEFAULT_TO_BRC_MTU_SIZE = 32768;
   int DEFAULT_FROM_BRC_MTU_SIZE = 1024;

   UsbCommunicationState getState();

   void usbEventHandler(UsbEventData usbEventData);

   interface Factory {
      UsbCommunicator get(McspLayer layer, WinUsb usbInstance);
   }
}
