package com.bosch.ebike.diagnostic.bdp.ui.service.productname;

import com.bosch.ebike.bes3.messagebus.BleConnectionStateEnumType.BleConnectionStateEnum;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ble.BoschBleDevice;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;

class BoschBleProductNameService extends BaseProductNameService {
   private final BoschBleDevice device;

   @Inject
   private BoschBleProductNameService(@Assisted BoschBleDevice device) {
      this.device = device;
   }

   @Override
   void startSubscriptionForDiagnosable() {
      this.uiParticipantMixin.subscribeToDataPointFromUi(this.device.getDataPoints().getConnectionState(), this::updateProductName);
      this.uiParticipantMixin.subscribeToDataPointFromUi(this.device.getDataPoints().getProductName(), this::updateProductName);
      this.uiParticipantMixin.subscribeToDataPointFromUi(this.device.getDataPoints().getProductCode(), this::updateProductName);
   }

   @Override
   boolean isProductNameReadable() {
      BleConnectionStateEnum connectionState = this.uiParticipantMixin.getBus().read(this.device.getDataPoints().getConnectionState());
      return !BleConnectionStateEnum.UNRECOGNIZED.equals(connectionState);
   }

   @Override
   String getProductName() {
      return this.uiParticipantMixin.getBus().read(this.device.getDataPoints().getProductName());
   }

   @Override
   String getProductNameFallback() {
      return this.uiParticipantMixin.getBus().read(this.device.getDataPoints().getProductCode());
   }

   interface Provider {
      BoschBleProductNameService get(BoschBleDevice device);
   }
}
