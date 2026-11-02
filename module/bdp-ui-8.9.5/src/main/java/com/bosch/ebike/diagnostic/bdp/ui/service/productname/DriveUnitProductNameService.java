package com.bosch.ebike.diagnostic.bdp.ui.service.productname;

import com.bosch.ebike.bes3.messagebus.IdentifierAvailableApplication;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit;
import com.bosch.ebike.diagnostic.common.common.data.EConnectedState;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;

class DriveUnitProductNameService extends BaseProductNameService {
   private final DriveUnit device;

   @Inject
   private DriveUnitProductNameService(@Assisted DriveUnit device) {
      this.device = device;
   }

   @Override
   void startSubscriptionForDiagnosable() {
      this.uiParticipantMixin.subscribeToDataPointFromUi(this.device.getDataPoints().getProductApplicationAvailable(), this::updateProductName);
      this.uiParticipantMixin.subscribeToDataPointFromUi(this.device.getDataPoints().getProductCode(), this::updateProductName);
      this.uiParticipantMixin.subscribeToDataPointFromUi(this.device.getDataPoints().getConnectedState(), this::updateProductName);
   }

   @Override
   boolean isProductNameReadable() {
      return !EConnectedState.DISCONNECTED.equals(this.uiParticipantMixin.getBus().read(this.device.getDataPoints().getConnectedState()));
   }

   @Override
   String getProductName() {
      IdentifierAvailableApplication product = this.uiParticipantMixin.getBus().read(this.device.getDataPoints().getProductApplicationAvailable());
      return product != null ? product.getName() : "";
   }

   @Override
   String getProductNameFallback() {
      return this.uiParticipantMixin.getBus().read(this.device.getDataPoints().getProductCode());
   }

   interface Provider {
      DriveUnitProductNameService get(DriveUnit device);
   }
}
