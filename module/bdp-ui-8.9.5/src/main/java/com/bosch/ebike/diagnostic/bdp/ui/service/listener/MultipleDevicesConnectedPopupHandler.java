package com.bosch.ebike.diagnostic.bdp.ui.service.listener;

import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.BdPopupControl;
import com.bosch.ebike.diagnostic.bdp.ui.common.event.UserActionEventPublisher;
import com.bosch.ebike.diagnostic.bdp.ui.common.event.type.MenuItem;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider;
import com.bosch.ebike.diagnostic.bdp.ui.view.multipledevices.MultipleDevicesConnected;
import com.bosch.ebike.diagnostic.common.bus.ParticipantMixin;
import com.bosch.ebike.diagnostic.communication.bike3.usb.api.Brc.DataPoints.BrcCount;
import com.bosch.ebike.diagnostic.domain.bct.api.client.BctAddress.DataPoints.NumberOfBcts;
import javax.inject.Inject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MultipleDevicesConnectedPopupHandler {
   private static final Logger LOGGER = LoggerFactory.getLogger(MultipleDevicesConnectedPopupHandler.class);
   @Inject
   private BdPopupProvider popupProvider;
   private BdPopupControl<Void> multipleDevicesConnectedPopup;
   @Inject
   protected ParticipantMixin mixin;
   @Inject
   private UIExecutor uiExecutor;
   @Inject
   private UserActionEventPublisher eventPublisher;
   private Integer brcCount;
   private Integer bctCount;

   private void updateBrcCount(Integer count) {
      this.brcCount = count;
      this.onDeviceConnectionStateChange();
   }

   private void updateBctCount(Integer count) {
      this.bctCount = count;
      this.onDeviceConnectionStateChange();
   }

   private void onDeviceConnectionStateChange() {
      LOGGER.debug("Received DeviceConnectionStateChangeEvent for BES3 bike or Bct with brcCount: '{}' and bctCount:'{}'", this.brcCount, this.bctCount);
      this.uiExecutor.execute(() -> {
         if (this.brcCount != null && this.brcCount >= 2) {
            this.uponMultipleDevicesConnected(MultipleDevicesConnected.TWO_BIKES);
         } else if (this.bctCount != null && this.bctCount >= 2) {
            this.eventPublisher.publishEvent(MenuItem.HOME);
            this.uponMultipleDevicesConnected(MultipleDevicesConnected.TWO_BCT);
         } else if (this.brcCount != null && this.bctCount != null && this.brcCount >= 1 && this.bctCount >= 1) {
            this.eventPublisher.publishEvent(MenuItem.HOME);
            this.uponMultipleDevicesConnected(MultipleDevicesConnected.BIKE_AND_BCT);
         } else {
            this.uponLessThanTwoDevicesConnected();
         }
      });
   }

   private void uponMultipleDevicesConnected(MultipleDevicesConnected multipleDevicesConnected) {
      if (this.multipleDevicesConnectedPopup == null) {
         this.multipleDevicesConnectedPopup = this.popupProvider.getMultipleDevicesConnected(multipleDevicesConnected);
      }

      LOGGER.info("More than one Device connected, so show multiple devices connected popup");
      this.multipleDevicesConnectedPopup.show();
   }

   private void uponLessThanTwoDevicesConnected() {
      if (this.multipleDevicesConnectedPopup != null) {
         LOGGER.info("Less than two devices are connected, so hide multiple devices connected popup");
         this.multipleDevicesConnectedPopup.close(null);
         this.multipleDevicesConnectedPopup = null;
      }
   }

   public void init() {
      this.mixin.subscribeToDataPointAndRead(BrcCount.INSTANCE, this::updateBrcCount);
      this.mixin.subscribeToDataPointAndRead(NumberOfBcts.INSTANCE, this::updateBctCount);
   }
}
