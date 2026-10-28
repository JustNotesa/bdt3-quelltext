package com.bosch.ebike.diagnostic.bdp.ui.service.listener;

import com.bosch.ebike.bes3.messagebus.ServiceChargeStateEnumType.ServiceChargeStateEnum;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.PrimaryBattery;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.BdPopupControl;
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider;
import com.bosch.ebike.diagnostic.common.bus.ParticipantMixin;
import com.bosch.ebike.diagnostic.common.common.data.EConnectedState;
import javax.inject.Inject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ServiceChargePopupHandler {
   private static final Logger LOGGER = LoggerFactory.getLogger(ServiceChargePopupHandler.class);
   public static final String SERVICE_CHARGE_STATE_VIEW = "serviceChargeStateView";
   private BdPopupControl<Void> popup;
   @Inject
   protected ParticipantMixin participantMixin;
   @Inject
   private BdPopupProvider popupProvider;

   private synchronized void onServiceChargeStateChange(ServiceChargeStateEnum newState) {
      LOGGER.debug("Received ServiceChargeStateChangeEvent: '{}'", newState);
      if (ServiceChargeStateEnum.SERVICE_CHARGE_ACTIVE.equals(newState)) {
         this.handleServiceChargeState();
      }
   }

   private synchronized void onBikeConnectionStateChange(EConnectedState state) {
      LOGGER.debug("BRC connection state changed to: '{}'", state);
      if (!EConnectedState.isConnected(state)) {
         this.handleBikeDisconnected();
      }
   }

   private void handleServiceChargeState() {
      this.createServiceChargePopupIfNotExisting();
      LOGGER.info("Service charge detected, tell user to disconnect bike and restart it");
      this.popup.show();
   }

   private void createServiceChargePopupIfNotExisting() {
      if (this.popup == null) {
         this.popup = this.popupProvider.getServiceCharge("serviceChargeStateView");
      }
   }

   private void handleBikeDisconnected() {
      if (this.popup != null) {
         LOGGER.info("Bike disconnected, close popup");
         this.popup.close(null);
      }
   }

   public void init() {
      this.participantMixin.subscribeToDataPointAndRead(PrimaryBattery.INSTANCE.getDataPoints().getServiceChargeState(), this::onServiceChargeStateChange);
      this.participantMixin.subscribeToDataPointAndRead(RemoteControl.INSTANCE.getDataPoints().getConnectedState(), this::onBikeConnectionStateChange);
   }
}
