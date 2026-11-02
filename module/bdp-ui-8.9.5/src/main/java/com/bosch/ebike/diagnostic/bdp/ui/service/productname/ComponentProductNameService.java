package com.bosch.ebike.diagnostic.bdp.ui.service.productname;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Component;
import com.bosch.ebike.diagnostic.common.common.data.EConnectedState;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;

public class ComponentProductNameService extends BaseProductNameService {
   private final Component device;

   @Inject
   private ComponentProductNameService(@Assisted Component device) {
      this.device = device;
   }

   @Override
   void startSubscriptionForDiagnosable() {
      this.uiParticipantMixin.subscribeToDataPointFromUi(this.device.getDataPoints().getProductName(), this::updateProductName);
      this.uiParticipantMixin.subscribeToDataPointFromUi(this.device.getDataPoints().getProductCode(), this::updateProductName);
      this.uiParticipantMixin.subscribeToDataPointFromUi(this.device.getDataPoints().getConnectedState(), this::updateProductName);
   }

   @Override
   boolean isProductNameReadable() {
      return !EConnectedState.DISCONNECTED.equals(this.uiParticipantMixin.getBus().read(this.device.getDataPoints().getConnectedState()));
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
      ComponentProductNameService get(Component device);
   }
}
