package com.bosch.ebike.diagnostic.bdp.domain.service.sleepmode;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.DeepSleep;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.DeepSleep.Events.DeepSleepDetected;
import com.bosch.ebike.diagnostic.base.domain.service.systeminformation.SystemInformation;
import com.bosch.ebike.diagnostic.base.domain.service.systeminformation.SystemInformationCollector;
import com.bosch.ebike.diagnostic.common.bus.AbstractParticipant;
import com.google.inject.Inject;
import java.lang.management.ManagementFactory;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import org.apache.commons.lang3.concurrent.BasicThreadFactory.Builder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DeepSleepParticipant extends AbstractParticipant {
   private static final Logger LOGGER = LoggerFactory.getLogger(DeepSleepParticipant.class);
   private static final long UPDATE_PERIOD = 3000L;
   protected static final long DEEP_SLEEP_DETECTION_LIMIT = 10000L;
   @Inject
   private SystemInformationCollector systemInformationCollector;
   private ScheduledExecutorService scheduledExecutorService;
   private Long lastDeepSleepCheck = null;
   private boolean isWin11 = false;

   public DeepSleepParticipant() {
      super(DeepSleep.INSTANCE, List.of());
   }

   @Override
   protected void doInit() {
      if (this.runsOnWindows10or11() && !this.isDebug()) {
         this.scheduleCheckForDeepSleep();
      }
   }

   private boolean isDebug() {
      boolean isDebug = ManagementFactory.getRuntimeMXBean().getInputArguments().stream().anyMatch(arg -> arg.startsWith("-agentlib:jdwp"));
      LOGGER.info("DebugMode detected: " + isDebug);
      return isDebug;
   }

   protected boolean runsOnWindows10or11() {
      String osVersion = this.systemInformationCollector
         .getInfos(List.of(SystemInformation.OPERATION_SYSTEM_VERSION))
         .get(SystemInformation.OPERATION_SYSTEM_VERSION);
      LOGGER.info("Operating system version: {}", osVersion);
      this.isWin11 = "11".equals(osVersion);
      return "10".equals(osVersion) || this.isWin11;
   }

   protected static long getCurrentTimeMillis() {
      return System.currentTimeMillis();
   }

   protected synchronized Boolean checkForDeepSleep() {
      long now = getCurrentTimeMillis();
      Long lastTime = this.getLastDeepSleepCheck();
      Boolean deepSleepDetected = lastTime != null && now - lastTime > 10000L;
      this.lastDeepSleepCheck = now;
      if (Boolean.TRUE.equals(deepSleepDetected)) {
         if (this.isWin11) {
            this.bus.publish(DeepSleepDetected.INSTANCE, Unit.INSTANCE);
         }

         LOGGER.warn("Deep Sleep / Hibernate detected. BDP must be restarted.");
      }

      this.scheduleCheckForDeepSleep();
      return deepSleepDetected;
   }

   private synchronized void scheduleCheckForDeepSleep() {
      this.cancelUpdateScheduleTask();
      long initialDelay = 3000L;
      LOGGER.trace("schedule scheduleCheckForUpdates({})", initialDelay);
      this.scheduledExecutorService = Executors.newSingleThreadScheduledExecutor(new Builder().namingPattern("standby-detector-%d").priority(10).build());
      this.scheduledExecutorService.schedule(this::checkForDeepSleep, initialDelay, TimeUnit.MILLISECONDS);
   }

   private synchronized void cancelUpdateScheduleTask() {
      if (this.scheduledExecutorService != null) {
         this.scheduledExecutorService.shutdownNow();
         this.scheduledExecutorService = null;
      }
   }

   public Long getLastDeepSleepCheck() {
      return this.lastDeepSleepCheck;
   }
}
