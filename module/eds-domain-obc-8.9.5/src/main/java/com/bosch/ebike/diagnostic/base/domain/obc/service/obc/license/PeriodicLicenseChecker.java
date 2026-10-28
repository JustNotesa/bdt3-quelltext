package com.bosch.ebike.diagnostic.base.domain.obc.service.obc.license;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IbdLicense.Methods.DoPeriodicLicenseCheck;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.CurrentRole;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.bus.ParticipantMixin;
import com.bosch.ebike.diagnostic.common.common.concurrent.Task;
import com.bosch.ebike.diagnostic.common.common.concurrent.TaskFactory;
import com.bosch.ebike.diagnostic.common.common.data.RoleType;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.google.inject.Inject;
import java.util.Objects;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class PeriodicLicenseChecker {
   private static final Logger LOGGER = LoggerFactory.getLogger(PeriodicLicenseChecker.class);
   private static final long DEFAULT_MAX_DELAY_NEXT_CHECK_MS = 86400000L;
   private final ParticipantMixin mixin;
   private final TaskFactory taskFactory;
   private final Bus bus;
   private final Settings settings;
   private Task<Void> plannedLicenseCheckTask;

   @Inject
   public PeriodicLicenseChecker(ParticipantMixin mixin, TaskFactory taskFactory, Bus bus, Settings settings) {
      this.mixin = mixin;
      this.taskFactory = taskFactory;
      this.bus = bus;
      this.settings = settings;
   }

   public void planPeriodicChecksOnRoleChange() {
      LOGGER.info("Planning periodic license check on role change");
      this.mixin.subscribeToDataPointAndRead(CurrentRole.INSTANCE, this::onRoleChange);
   }

   private synchronized void onRoleChange(RoleType role) {
      LOGGER.info("User role changed to '{}'", role);
      if (!this.isLicenseCheckPlanned() && Objects.nonNull(role) && role.isIbd()) {
         this.planLicenseCheck();
      } else if (this.isLicenseCheckPlanned() && (Objects.isNull(role) || !role.isIbd())) {
         this.killLicenseCheck();
      }
   }

   private void killLicenseCheck() {
      LOGGER.info("Killing planned license check");
      this.plannedLicenseCheckTask.cancelNow();
      this.plannedLicenseCheckTask = null;
   }

   private synchronized void planLicenseCheck() {
      long delay = this.getNextCheckDelay();
      LOGGER.info("Plan new license check task in '{}' ms", delay);
      this.plannedLicenseCheckTask = this.taskFactory.create("PeriodicLicenseChecker", this::checkLicense).executeWithDelay(delay);
   }

   private long getNextCheckDelay() {
      Long delay = this.settings.get(Setting.IbdSwLicenseCheckPeriodMs);
      if (delay > 86400000L) {
         LOGGER.warn("Delay to next license check is bigger than allowed, use fallback value '{}' ms", 86400000L);
         delay = 86400000L;
      }

      return delay;
   }

   private synchronized void checkLicense() {
      LOGGER.info("Schedule planned license check now");
      if (this.isLicenseCheckPlanned()) {
         LOGGER.info("Execute planned license check now");
         this.plannedLicenseCheckTask = null;
         this.planLicenseCheck();
         this.bus.rpcSync(DoPeriodicLicenseCheck.INSTANCE);
      }
   }

   boolean isLicenseCheckPlanned() {
      return Objects.nonNull(this.plannedLicenseCheckTask);
   }
}
