package com.bosch.ebike.diagnostic.bdp.ui.service.productname;

import com.bosch.ebike.bes3.messagebus.BleConnectionStateEnumType.BleConnectionStateEnum;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ble.BleDevice;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;

class BleProductNameService extends BaseProductNameService {
   private final BleDevice device;

   @Inject
   private BleProductNameService(@Assisted BleDevice device) {
      this.device = device;
   }

   @Override
   void startSubscriptionForDiagnosable() {
      this.uiParticipantMixin.subscribeToDataPointFromUi(this.device.getDataPoints().getProductName(), this::updateProductName);
      this.uiParticipantMixin.subscribeToDataPointFromUi(this.device.getDataPoints().getConnectionState(), this::updateProductName);
   }

   @Override
   boolean isProductNameReadable() {
      return BleConnectionStateEnum.BLE_CONNECTED.equals(this.uiParticipantMixin.getBus().read(this.device.getDataPoints().getConnectionState()));
   }

   @Override
   String getProductName() {
      return this.uiParticipantMixin.getBus().read(this.device.getDataPoints().getProductName());
   }

   @Override
   String getProductNameFallback() {
      return "";
   }

   interface Provider {
      BleProductNameService get(BleDevice device);
   }
}
