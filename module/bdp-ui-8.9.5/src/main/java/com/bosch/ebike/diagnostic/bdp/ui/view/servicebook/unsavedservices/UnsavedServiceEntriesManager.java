package com.bosch.ebike.diagnostic.bdp.ui.view.servicebook.unsavedservices;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.CurrentRole;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.ServiceBookEntry;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.ServiceBookAddress.DataPoints.ConsentGrantedForCurrentBike;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.ServiceBookAddress.DataPoints.IdConflict;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.ServiceBookAddress.Methods.DiscardUnsavedEntries;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin;
import com.bosch.ebike.diagnostic.common.common.data.RoleType;
import com.bosch.ebike.diagnostic.common.common.util.SubscribableProgress;
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.api.BikeFlashService;
import com.google.inject.Inject;
import java.util.List;
import java.util.Objects;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class UnsavedServiceEntriesManager {
   private static final Logger LOGGER = LoggerFactory.getLogger(UnsavedServiceEntriesManager.class);
   private final UiParticipantMixin mixin;
   @Inject
   private BikeFlashService bikeFlashService;

   @Inject
   public UnsavedServiceEntriesManager(UiParticipantMixin mixin) {
      this.mixin = mixin;
   }

   RoleType getUserRole() {
      return this.mixin.getBus().read(CurrentRole.INSTANCE);
   }

   SubscribableProgress getFlashProgress() {
      return this.bikeFlashService.getCurrentProgress().getValue() != null ? this.bikeFlashService.getCurrentProgress().getValue().getProgress() : null;
   }

   protected void discardUnsavedServiceEntries(List<ServiceBookEntry> servicesToBeDiscarded) {
      LOGGER.info("Discarding service book entries and keeping states in the service sources");
      this.mixin
         .getBus()
         .rpcSync(DiscardUnsavedEntries.INSTANCE, servicesToBeDiscarded)
         .handle(e -> LOGGER.error("Error discarding selected service entries: {}", e), u -> LOGGER.info("Successfully discarded selected service entries"));
   }

   Boolean getConsentWasConfirmed() {
      return Objects.requireNonNullElse(this.mixin.getBus().read(ConsentGrantedForCurrentBike.INSTANCE), false);
   }

   Boolean hasIdConflict() {
      Boolean conflict = Objects.requireNonNullElse(this.mixin.getBus().read(IdConflict.INSTANCE), false);
      LOGGER.info("has id conflict: {}", conflict);
      return conflict;
   }
}
