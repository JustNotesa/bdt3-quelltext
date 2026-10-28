package com.bosch.ebike.diagnostic.adapter.bes2.communication.uds;

import com.bosch.ebike.diagnostic.adapter.bes2.communication.uds.utils.UdsUtils;
import com.bosch.ebike.diagnostic.base.domain.communication.usb.hid.Hid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class HidAdapterImpl implements HidAdapter {
   private static final Logger LOGGER = LoggerFactory.getLogger(HidAdapterImpl.class);
   private final Hid hidApi;
   private long nanoMinMessageInterval = 2500000L;
   private long nanoTimeLastMessage;

   public HidAdapterImpl(Hid hidApi) {
      this.hidApi = hidApi;
   }

   @Override
   public synchronized int initHidDevice(short vendorId, short productId) throws UnsatisfiedLinkError {
      return this.hidApi.initDevice(vendorId, productId);
   }

   @Override
   public synchronized byte[] sendRequest(byte reportId, byte[] data, long waitTimeBetweenWriteRead, long readTimeout) {
      UdsUtils.waitNanoSeconds(this.nanoMinMessageInterval - (System.nanoTime() - this.nanoTimeLastMessage));
      byte[] result = this.hidApi.sendRequest(reportId, data, readTimeout);
      this.nanoTimeLastMessage = System.nanoTime();
      return result;
   }

   @Override
   public synchronized byte[] readResponse(long readTimeout) {
      return this.hidApi.readResponse(readTimeout);
   }

   @Override
   public synchronized boolean writeRequest(byte reportId, byte[] data, boolean clearResponseBuffer) {
      UdsUtils.waitNanoSeconds(this.nanoMinMessageInterval - (System.nanoTime() - this.nanoTimeLastMessage));
      boolean result = this.hidApi.writeRequest(reportId, data, clearResponseBuffer);
      this.nanoTimeLastMessage = System.nanoTime();
      return result;
   }

   @Override
   public synchronized void closeHidDevice() {
      this.hidApi.closeDevice();
   }

   @Override
   public synchronized void setMinimumMessageInterval(long delay) {
      this.nanoMinMessageInterval = delay;
      LOGGER.debug("Hid message interval set to {} nano seconds.", this.nanoMinMessageInterval);
   }
}
