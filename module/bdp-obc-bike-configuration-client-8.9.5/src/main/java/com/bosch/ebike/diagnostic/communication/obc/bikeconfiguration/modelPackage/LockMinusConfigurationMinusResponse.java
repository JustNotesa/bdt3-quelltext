package com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.modelPackage;

import com.squareup.moshi.Json;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0003\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u00c6\u0003J'\u0010\u000e\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0003\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0016",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/bikeconfiguration/modelPackage/LockMinusConfigurationMinusResponse;",
         "",
         "bikeId",
         "Ljava/util/UUID;",
         "configurationContainers",
         "",
         "Lcom/bosch/ebike/diagnostic/communication/obc/bikeconfiguration/modelPackage/LockConfigurationResponseConfigurationContainers;",
         "(Ljava/util/UUID;Ljava/util/List;)V",
         "getBikeId",
         "()Ljava/util/UUID;",
         "getConfigurationContainers",
         "()Ljava/util/List;",
         "component1",
         "component2",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "",
         "bdp-obc-bike-configuration-client"
   }
)
public final class LockMinusConfigurationMinusResponse {
   @Nullable
   private final UUID bikeId;
   @Nullable
   private final List<LockConfigurationResponseConfigurationContainers> configurationContainers;

   public LockMinusConfigurationMinusResponse(
      @Json(name = "bikeId") @Nullable UUID bikeId,
      @Json(name = "configurationContainers") @Nullable List<LockConfigurationResponseConfigurationContainers> configurationContainers
   ) {
      this.bikeId = bikeId;
      this.configurationContainers = configurationContainers;
   }

   public LockMinusConfigurationMinusResponse(UUID bikeId, List configurationContainers, int mask, DefaultConstructorMarker marker) {
      this(((mask & 1) != 0 ? null : bikeId), ((mask & 2) != 0 ? null : configurationContainers));
   }

   @Nullable
   public final UUID getBikeId() {
      return this.bikeId;
   }

   @Nullable
   public final List<LockConfigurationResponseConfigurationContainers> getConfigurationContainers() {
      return this.configurationContainers;
   }

   @Nullable
   public final UUID component1() {
      return this.bikeId;
   }

   @Nullable
   public final List<LockConfigurationResponseConfigurationContainers> component2() {
      return this.configurationContainers;
   }

   @NotNull
   public final LockMinusConfigurationMinusResponse copy(
      @Json(name = "bikeId") @Nullable UUID bikeId,
      @Json(name = "configurationContainers") @Nullable List<LockConfigurationResponseConfigurationContainers> configurationContainers
   ) {
      return new LockMinusConfigurationMinusResponse(bikeId, configurationContainers);
   }

   public static LockMinusConfigurationMinusResponse copy$default(LockMinusConfigurationMinusResponse response, UUID bikeId, List configurationContainers, int mask, Object marker) {
      if ((mask & 1) != 0) {
         bikeId = response.bikeId;
      }

      if ((mask & 2) != 0) {
         configurationContainers = response.configurationContainers;
      }

      return response.copy(bikeId, configurationContainers);
   }

   @NotNull
   @Override
   public String toString() {
      return "LockMinusConfigurationMinusResponse(bikeId=" + this.bikeId + ", configurationContainers=" + this.configurationContainers + ")";
   }

   @Override
   public int hashCode() {
      int result = this.bikeId == null ? 0 : this.bikeId.hashCode();
      return result * 31 + (this.configurationContainers == null ? 0 : this.configurationContainers.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof LockMinusConfigurationMinusResponse otherResponse)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.bikeId, otherResponse.bikeId) ? false : Intrinsics.areEqual(this.configurationContainers, otherResponse.configurationContainers);
      }
   }

   public LockMinusConfigurationMinusResponse() {
      this(null, null, 3, null);
   }
}
