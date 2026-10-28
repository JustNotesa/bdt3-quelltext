package com.bosch.ebike.diagnostic.base.domain.obc.service.obc.datetime;

import com.bosch.ebike.bes3.messagebus.TimeZone;
import com.bosch.ebike.bes3.messagebus.Timestamp;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.System.Methods.ReadCloudDateTime;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.CurrentRole;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.timedate.TimeDateAddress;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.timedate.TimeDateAddress.BrcClockState;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.timedate.TimeDateAddress.DataPoints.BrcTimeState;
import com.bosch.ebike.diagnostic.common.bus.AbstractParticipant;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.InvalidArgument;
import com.bosch.ebike.diagnostic.common.common.data.EConnectedState;
import com.bosch.ebike.diagnostic.common.common.data.RoleType;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import java.time.Instant;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Unit;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
public class DateTimeSyncService extends AbstractParticipant {
   private static final Logger LOGGER = LoggerFactory.getLogger(DateTimeSyncService.class);
   private static final int BRC_CLOCK_FUTURE_GRACE_PERIOD_DAYS = 7;
   private static final int BRC_CLOCK_FUTURE_WARNING_DAYS = 1;
   private volatile boolean timeSyncCheckStarted = false;

   @Inject
   public DateTimeSyncService() {
      super(TimeDateAddress.INSTANCE, List.of(BrcTimeState.INSTANCE));
   }

   @Override
   public void doInit() {
      this.update(BrcTimeState.INSTANCE, BrcClockState.NOT_CHECKED);
      this.subscribeToDataPointAndRead(RemoteControl.INSTANCE.getDataPoints().getComponentConnectedAndFullyReadOut(), this::onBrcReadOut);
      this.subscribeToDataPointAndRead(CurrentRole.INSTANCE, this::onRoleChange);
   }

   private void onBrcReadOut(Boolean isConnectedAndReadOut) {
      if (Boolean.TRUE.equals(isConnectedAndReadOut)) {
         this.onBrcConnectionChanged();
      } else {
         this.resetState();
      }
   }

   private void onRoleChange(RoleType roleType) {
      Boolean hasBeenReadOut = this.bus.read(RemoteControl.INSTANCE.getDataPoints().getComponentConnectedAndFullyReadOut());
      this.onBrcReadOut(hasBeenReadOut);
   }

   private void onBrcConnectionChanged() {
      EConnectedState connectionState = this.bus.read(RemoteControl.INSTANCE.getDataPoints().getConnectedState());
      if (connectionState == EConnectedState.APPLICATION) {
         this.checkDateTime(true);
      } else {
         this.resetState();
      }
   }

   private void resetState() {
      this.update(BrcTimeState.INSTANCE, BrcClockState.NOT_CHECKED);
      this.timeSyncCheckStarted = false;
   }

   protected void checkDateTime(boolean connected) {
      if (!this.timeSyncCheckStarted && connected) {
         this.timeSyncCheckStarted = true;
         this.getBus().rpcAsync(ReadCloudDateTime.INSTANCE, Unit.INSTANCE, result -> {
            result = result.observeLeft(EitherUtils.log(LOGGER, "Could not get date from cloud"));
            RoleType currentRole = this.bus.read(CurrentRole.INSTANCE);
            if (result.isLeft() && currentRole != null && currentRole.isOem()) {
               result = this.getSystemTime();
            }

            result.andThen(this::publishBrcTimeStatusAndUpdateIfMinorMismatch).handleLeft(EitherUtils.log(LOGGER, "error checking date time"));
         });
      }
   }

   protected Either<ErrorResult, OffsetDateTime> getSystemTime() {
      OffsetDateTime systemTime = OffsetDateTime.now();
      if (systemTime.getYear() > 2040) {
         LOGGER.error("system data time is later than 2040");
         return Either.left(InvalidArgument.INSTANCE);
      } else {
         return Either.right(systemTime);
      }
   }

   protected Either<ErrorResult, Unit> publishBrcTimeStatusAndUpdateIfMinorMismatch(OffsetDateTime systemTime) {
      long startTime = System.currentTimeMillis();
      Timestamp bikeTimestamp = this.getBus()
         .rpcSync(RemoteControl.INSTANCE.getDataPoints().getTime().getForceUpdate(), true)
         .orElseGet(left -> Timestamp.newBuilder().setValue(0L).build());
      TimeZone timeZone = this.getBus().read(RemoteControl.INSTANCE.getDataPoints().getTimeZone());
      if (timeZone == null) {
         LOGGER.error("Time zone is null!");
         return Either.left(InvalidArgument.INSTANCE);
      }

      OffsetDateTime bikeTime = OffsetDateTime.ofInstant(Instant.ofEpochMilli(bikeTimestamp.getValue() * 1000L), ZoneId.of(timeZone.getValue()));
      long secondsDifference = bikeTime.until(systemTime, ChronoUnit.SECONDS);
      if (Math.abs(secondsDifference) <= 30L) {
         this.handleCaseOfMinorDifference(secondsDifference);
      } else if (this.isBrcTimeAtLeastNDaysInFuture(bikeTime, systemTime, 7)) {
         this.handleCaseOfBrcTimeAtLeast7DaysInFuture();
      } else {
         this.handleCaseOfBrcTimeInPastOrUpTo7DaysInFuture(systemTime, bikeTime, startTime);
      }

      return Either.right(Unit.INSTANCE);
   }

   private void handleCaseOfMinorDifference(long secondsDifference) {
      LOGGER.info("Time diff between bike and cloud is {} seconds. Do nothing.", secondsDifference);
      this.update(BrcTimeState.INSTANCE, BrcClockState.OK);
   }

   private void handleCaseOfBrcTimeInPastOrUpTo7DaysInFuture(OffsetDateTime systemTime, OffsetDateTime bikeTime, long startTime) {
      this.updateBrcClockStatusDatapoint(systemTime, bikeTime);
      this.setBrcTimeViaMessagebus(systemTime, startTime);
   }

   private void updateBrcClockStatusDatapoint(OffsetDateTime systemTime, OffsetDateTime bikeTime) {
      boolean isAtLeastOneDayInFuture = this.isBrcTimeAtLeastNDaysInFuture(bikeTime, systemTime, 1);
      boolean isAtLeastSevenDaysInFuture = this.isBrcTimeAtLeastNDaysInFuture(bikeTime, systemTime, 7);
      if (isAtLeastOneDayInFuture && !isAtLeastSevenDaysInFuture) {
         this.update(BrcTimeState.INSTANCE, BrcClockState.BRC_BETWEEN_1_AND_7_DAYS_IN_FUTURE);
      } else {
         this.update(BrcTimeState.INSTANCE, BrcClockState.BRC_IN_PAST_OR_AT_MOST_1_DAY_IN_FUTURE);
      }
   }

   private void setBrcTimeViaMessagebus(OffsetDateTime systemTime, long startTime) {
      long endTime = System.currentTimeMillis();
      long epochSeconds = systemTime.toEpochSecond() + (endTime - startTime) / 1000L;
      LOGGER.info("set time in background to epochSeconds: {} = {} + ({} - {}) / 1000", epochSeconds, systemTime, endTime, startTime);
      this.getBus()
         .rpcSync(RemoteControl.INSTANCE.getDataPoints().getTime().getSetInBackground(), Timestamp.newBuilder().setValue(epochSeconds).build())
         .handle(error -> LOGGER.error("Could not set bike date. {}", error), success -> {
            LOGGER.info("Successfully set bike date. {}", success);
            this.update(BrcTimeState.INSTANCE, BrcClockState.OK);
         });
   }

   private void handleCaseOfBrcTimeAtLeast7DaysInFuture() {
      this.update(BrcTimeState.INSTANCE, BrcClockState.BRC_AT_LEAST_7_DAYS_IN_FUTURE);
   }

   private boolean isBrcTimeAtLeastNDaysInFuture(OffsetDateTime bikeTime, OffsetDateTime systemTime, int numberOfDays) {
      return systemTime.plus(numberOfDays, ChronoUnit.DAYS).isBefore(bikeTime);
   }
}
