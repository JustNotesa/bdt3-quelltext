package com.bosch.ebike.diagnostic.bdp.domain.service.fielddata;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Bike;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.ObcStatus;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.System.Methods.GetObcStatus;
import com.bosch.ebike.diagnostic.common.bus.ParticipantMixin;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.communication.obc.fielddata.modelPackage.TelemetryPlatformsAuiSessionsSessionIdSessionData;
import com.google.inject.Inject;
import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import kotlin.Unit;
import org.apache.commons.lang3.Validate;

public class SessionDataCollector {
   private final long startTimeMs = System.currentTimeMillis();
   private final ParticipantMixin participantMixin;
   private final Set<UUID> bikesConnected = new HashSet<>();
   private long numberOfBikeConnectionsOffline = 0L;

   @Inject
   public SessionDataCollector(ParticipantMixin participantMixin) {
      this.participantMixin = participantMixin;
      this.participantMixin.subscribeToDataPointAndRead(Bike.INSTANCE.getDataPoints().getBikeConnectedAndReadOut(), this::bikeConnected);
   }

   public TelemetryPlatformsAuiSessionsSessionIdSessionData getData(String aui) {
      Validate.notBlank(aui, "Parameter aui may not be null, empty or blank: %s", aui);
      return new TelemetryPlatformsAuiSessionsSessionIdSessionData(
         aui,
         BigDecimal.valueOf(this.bikesConnected.size()),
         BigDecimal.valueOf(this.numberOfBikeConnectionsOffline),
         BigDecimal.valueOf(System.currentTimeMillis() - this.startTimeMs)
      );
   }

   void bikeConnected(Boolean connected) {
      if (Boolean.TRUE.equals(connected)) {
         this.participantMixin.getBus().rpcAsync(GetObcStatus.INSTANCE, Unit.INSTANCE, this::countAccordingToCloudReachableResult);
      }
   }

   void countAccordingToCloudReachableResult(Either<ErrorResult, ObcStatus> cloudReachableResult) {
      UUID uuid = this.participantMixin.getBus().read(Bike.INSTANCE.getDataPoints().getID());
      if (uuid != null && this.bikesConnected.add(uuid) && this.cloudIsNotReachable(cloudReachableResult)) {
         this.numberOfBikeConnectionsOffline++;
      }
   }

   private boolean cloudIsNotReachable(Either<ErrorResult, ObcStatus> cloudReachableResult) {
      return cloudReachableResult.isLeft() || cloudReachableResult.isRight() && !ObcStatus.UP.equals(cloudReachableResult.getRight());
   }
}
