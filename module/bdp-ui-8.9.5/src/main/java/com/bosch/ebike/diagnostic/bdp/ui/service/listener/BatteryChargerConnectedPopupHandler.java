package com.bosch.ebike.diagnostic.bdp.ui.service.listener;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.PrimaryBattery;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.BdPopupControl;
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider;
import com.bosch.ebike.diagnostic.common.bus.ParticipantMixin;
import com.bosch.ebike.diagnostic.common.common.data.EConnectedState;
import javax.inject.Inject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BatteryChargerConnectedPopupHandler {
   private static final Logger LOGGER = LoggerFactory.getLogger(BatteryChargerConnectedPopupHandler.class);
   public static final String CHARGER_DETECTED_VIEW = "chargerDetectedView";
   private BdPopupControl<Void> popup;
   private volatile boolean popupIsShowing = false;
   @Inject
   protected ParticipantMixin participantMixin;
   @Inject
   private BdPopupProvider popupProvider;

   private synchronized void onBatteryChargerConnectionStateChange(Boolean newState) {
      LOGGER.debug("Received BatteryChargerConnectionStateChangeEvent: '{}'", newState);
      if (Boolean.TRUE.equals(newState)) {
         this.handleChargerConnected();
      }
   }

   private synchronized void onBikeConnectionStateChange(EConnectedState state) {
      LOGGER.debug("BRC connection state changed to: '{}'", state);
      if (!EConnectedState.isConnected(state)) {
         this.handleBikeDisconnected();
      }
   }

   private synchronized void handleChargerConnected() {
      this.createBatteryChargerPopupIfNotExisting();
      if (!this.popupIsShowing) {
         LOGGER.info("Battery charger detected, tell user to remove the charger");
         this.popup.show();
      }

      this.popupIsShowing = true;
   }

   private synchronized void createBatteryChargerPopupIfNotExisting() {
      if (this.popup == null) {
         this.popup = this.popupProvider.getChargerDetected("chargerDetectedView");
      }
   }

   private synchronized void handleBikeDisconnected() {
      if (this.popup != null) {
         LOGGER.info("Bike disconnected, close popup");
         this.popup.close(null);
         this.popupIsShowing = false;
      }
   }

   public void init() {
      this.participantMixin
         .subscribeToDataPointAndRead(PrimaryBattery.INSTANCE.getDataPoints().getChargerConnected(), this::onBatteryChargerConnectionStateChange);
      this.participantMixin.subscribeToDataPointAndRead(RemoteControl.INSTANCE.getDataPoints().getConnectedState(), this::onBikeConnectionStateChange);
   }
}
