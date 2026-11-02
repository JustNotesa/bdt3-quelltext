package com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.modelPackage;

import com.squareup.moshi.Json;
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
   d1 = "\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0015",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/bikeconfiguration/modelPackage/ResetTuningDetectionContainerRequest;",
         "",
         "component",
         "Lcom/bosch/ebike/diagnostic/communication/obc/bikeconfiguration/modelPackage/BikeComponent;",
         "bikeId",
         "Ljava/util/UUID;",
         "(Lcom/bosch/ebike/diagnostic/communication/obc/bikeconfiguration/modelPackage/BikeComponent;Ljava/util/UUID;)V",
         "getBikeId",
         "()Ljava/util/UUID;",
         "getComponent",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/bikeconfiguration/modelPackage/BikeComponent;",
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
public final class ResetTuningDetectionContainerRequest {
   @NotNull
   private final BikeComponent component;
   @Nullable
   private final UUID bikeId;

   public ResetTuningDetectionContainerRequest(@Json(name = "component") @NotNull BikeComponent component, @Json(name = "bikeId") @Nullable UUID bikeId) {
      super();
      Intrinsics.checkNotNullParameter(component, "component");
      this.component = component;
      this.bikeId = bikeId;
   }

   public ResetTuningDetectionContainerRequest(BikeComponent component, UUID bikeId, int mask, DefaultConstructorMarker marker) {
      this(component, ((mask & 2) != 0 ? null : bikeId));
   }

   @NotNull
   public final BikeComponent getComponent() {
      return this.component;
   }

   @Nullable
   public final UUID getBikeId() {
      return this.bikeId;
   }

   @NotNull
   public final BikeComponent component1() {
      return this.component;
   }

   @Nullable
   public final UUID component2() {
      return this.bikeId;
   }

   @NotNull
   public final ResetTuningDetectionContainerRequest copy(
      @Json(name = "component") @NotNull BikeComponent component, @Json(name = "bikeId") @Nullable UUID bikeId
   ) {
      Intrinsics.checkNotNullParameter(component, "component");
      return new ResetTuningDetectionContainerRequest(component, bikeId);
   }

   public static ResetTuningDetectionContainerRequest copy$default(
      ResetTuningDetectionContainerRequest request, BikeComponent component, UUID bikeId, int mask, Object marker
   ) {
      if ((mask & 1) != 0) {
         component = request.component;
      }

      if ((mask & 2) != 0) {
         bikeId = request.bikeId;
      }

      return request.copy(component, bikeId);
   }

   @NotNull
   @Override
   public String toString() {
      return "ResetTuningDetectionContainerRequest(component=" + this.component + ", bikeId=" + this.bikeId + ")";
   }

   @Override
   public int hashCode() {
      int result = this.component.hashCode();
      return result * 31 + (this.bikeId == null ? 0 : this.bikeId.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof ResetTuningDetectionContainerRequest otherRequest)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.component, otherRequest.component) ? false : Intrinsics.areEqual(this.bikeId, otherRequest.bikeId);
      }
   }
}
