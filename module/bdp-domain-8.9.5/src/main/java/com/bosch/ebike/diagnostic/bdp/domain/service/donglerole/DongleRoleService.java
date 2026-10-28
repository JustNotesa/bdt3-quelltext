package com.bosch.ebike.diagnostic.bdp.domain.service.donglerole;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.DongleRole;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.RoleTypeUnknownReason;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.DongleRole.DataPoints.CurrentDongleRole;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.DongleRole.DataPoints.CurrentDongleRoleUnknownReason;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.DongleRole.Methods.RequestOemAdminWorkerToggle;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.WorkerMode;
import com.bosch.ebike.diagnostic.base.domain.swsm.SwsmRole;
import com.bosch.ebike.diagnostic.bdp.domain.service.swsm.Swsm.DataPoints.Role;
import com.bosch.ebike.diagnostic.common.bus.AbstractParticipant;
import com.bosch.ebike.diagnostic.common.bus.DataPoint;
import com.bosch.ebike.diagnostic.common.common.data.RoleType;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.domain.hsm.Dongle;
import com.bosch.ebike.diagnostic.domain.hsm.Hsm.Events.ClearDongles;
import com.bosch.ebike.diagnostic.domain.hsm.Hsm.Events.DongleAdded;
import com.bosch.ebike.diagnostic.domain.hsm.Hsm.Events.DongleRemoved;
import com.bosch.ebike.diagnostic.domain.hsm.Hsm.Methods.GetDongles;
import com.google.inject.Singleton;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
public class DongleRoleService extends AbstractParticipant {
   protected static final Logger LOGGER = LoggerFactory.getLogger(DongleRoleService.class);
   protected static final DataPoint<ArrayList<Dongle>> dongles = new DataPoint<ArrayList<Dongle>>() {
      @NotNull
      @Override
      public URI getBaseAddress() {
         return DongleRole.INSTANCE.getAddress();
      }
   };
   private boolean isSettingWorkerDeskSet = false;
   private SwsmRole swsmRole = null;

   public DongleRoleService() {
      super(DongleRole.INSTANCE, List.of(CurrentDongleRole.INSTANCE, CurrentDongleRoleUnknownReason.INSTANCE, dongles));
   }

   @Override
   protected void doInit() {
      this.update(dongles, new ArrayList<>());
      this.subscribeToDataPointAndRead(WorkerMode.INSTANCE, this::handleWorkerDeskSetting);
      this.subscribeToDataPointAndRead(Role.INSTANCE, this::handleSwsmRole);
      this.subscribe(DongleAdded.INSTANCE, this::handleDongleAdded);
      this.subscribe(DongleRemoved.INSTANCE, this::handleDongleRemoved);
      this.subscribe(ClearDongles.INSTANCE, this::handleClearEvent);
      this.registerMethod(RequestOemAdminWorkerToggle.INSTANCE, unit -> {
         this.requestOemAdminWorkerToggle();
         return Either.right(Unit.INSTANCE);
      });
      this.bus.rpcSync(GetDongles.INSTANCE).handle(EitherUtils.log(LOGGER, "Error getting dongles"), this.readOwn(dongles)::addAll);
      this.evaluateDongleRole();
   }

   protected void handleDongleAdded(Dongle d) {
      LOGGER.debug("Adding new dongle {} on DongleEvent", d);
      this.readOwn(dongles).add(d);
      this.evaluateDongleRole();
   }

   protected void handleDongleRemoved(Dongle d) {
      LOGGER.debug("Removing dongle {} on DongleEvent", d);
      this.readOwn(dongles).remove(d);
      this.evaluateDongleRole();
   }

   protected void handleClearEvent(Unit unit) {
      LOGGER.debug("Dongle clear event received");
      this.readOwn(dongles).clear();
      this.bus.rpcSync(GetDongles.INSTANCE).handle(EitherUtils.log(LOGGER, "Error getting dongles"), this.readOwn(dongles)::addAll);
      this.evaluateDongleRole();
   }

   public void handleWorkerDeskSetting(Boolean isSettingWorkerDeskSet) {
      LOGGER.debug("SettingWorkerDesk is {}", isSettingWorkerDeskSet);
      this.isSettingWorkerDeskSet = Boolean.TRUE.equals(isSettingWorkerDeskSet);
      this.evaluateDongleRole();
   }

   public void handleSwsmRole(SwsmRole swsmRolePresent) {
      LOGGER.debug("SwsmRole is {}", swsmRolePresent);
      this.swsmRole = swsmRolePresent;
      this.evaluateDongleRole();
   }

   private void evaluateDongleRole() {
      LOGGER.debug("Re-evaluating dongle role");
      this.silentUpdate(CurrentDongleRoleUnknownReason.INSTANCE, RoleTypeUnknownReason.UNKNOWN);
      ArrayList<Dongle> dongleList = Objects.requireNonNull(this.readOwn(dongles));
      if (this.swsmRole != null) {
         this.evaluateRoleForSwsm(dongleList);
      } else {
         this.evaluateRoleForDongle(dongleList);
      }
   }

   private void evaluateRoleForDongle(List<Dongle> dongleList) {
      if (dongleList.size() > 1) {
         this.update(CurrentDongleRoleUnknownReason.INSTANCE, RoleTypeUnknownReason.MULTIPLE_DONGLES);
         this.update(CurrentDongleRole.INSTANCE, RoleType.UNKNOWN);
      } else if (this.isSettingWorkerDeskSet) {
         this.evaluateDongleRoleForWorkerMode();
      } else if (dongleList.size() == 1 && dongleList.contains(Dongle.OEM)) {
         this.update(CurrentDongleRole.INSTANCE, RoleType.OEM);
      } else if (dongleList.size() == 1 && dongleList.contains(Dongle.SP)) {
         this.update(CurrentDongleRole.INSTANCE, RoleType.SP);
      } else if (dongleList.isEmpty()) {
         this.update(CurrentDongleRole.INSTANCE, RoleType.IBD);
      }
   }

   private void evaluateRoleForSwsm(List<Dongle> dongleList) {
      if (!dongleList.isEmpty()) {
         this.update(CurrentDongleRoleUnknownReason.INSTANCE, RoleTypeUnknownReason.MULTIPLE_DONGLES);
         this.update(CurrentDongleRole.INSTANCE, RoleType.UNKNOWN);
      } else if (this.swsmRole == SwsmRole.OEM) {
         if (this.isSettingWorkerDeskSet) {
            this.update(CurrentDongleRole.INSTANCE, RoleType.OEM_WORKER);
         } else {
            this.update(CurrentDongleRole.INSTANCE, RoleType.OEM);
         }
      } else {
         this.update(CurrentDongleRole.INSTANCE, RoleType.SP);
      }
   }

   private void evaluateDongleRoleForWorkerMode() {
      if (this.isSettingWorkerDeskSet) {
         if (!this.readOwn(dongles).contains(Dongle.OEM)) {
            this.update(CurrentDongleRoleUnknownReason.INSTANCE, RoleTypeUnknownReason.OEM_WORKER_NO_DONGLE);
            this.update(CurrentDongleRole.INSTANCE, RoleType.UNKNOWN);
         } else {
            this.update(CurrentDongleRole.INSTANCE, RoleType.OEM_WORKER);
         }
      }
   }

   private void requestOemAdminWorkerToggle() {
      RoleType role = this.readOwn(CurrentDongleRole.INSTANCE);
      if (RoleType.OEM_WORKER == role) {
         LOGGER.debug("Toggling from {} to {}", role, RoleType.OEM);
         this.update(CurrentDongleRole.INSTANCE, RoleType.OEM);
      } else if (RoleType.OEM == role && this.isSettingWorkerDeskSet) {
         LOGGER.debug("Toggling from {} to {}", role, RoleType.OEM_WORKER);
         this.update(CurrentDongleRole.INSTANCE, RoleType.OEM_WORKER);
      }
   }
}
