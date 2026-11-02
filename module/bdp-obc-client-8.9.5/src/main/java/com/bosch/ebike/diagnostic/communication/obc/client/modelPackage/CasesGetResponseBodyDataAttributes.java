package com.bosch.ebike.diagnostic.communication.obc.client.modelPackage;

import com.squareup.moshi.Json;
import java.time.OffsetDateTime;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u00010Bw\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\u0002\u0010\u0010J\t\u0010\u001f\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u000fH\u00c6\u0003J\t\u0010!\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\"\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\fH\u00c6\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J{\u0010)\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u00052\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u00c6\u0001J\u0013\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010-\u001a\u00020.H\u00d6\u0001J\t\u0010/\u001a\u00020\u0005H\u00d6\u0001R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0016\u00a8\u00061",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/CasesGetResponseBodyDataAttributes;",
         "",
         "createdAt",
         "Ljava/time/OffsetDateTime;",
         "description",
         "",
         "originalConfiguration",
         "lastModified",
         "ibdInternalReference",
         "updatedConfiguration",
         "oemBikeId",
         "state",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/RemoteConfigState;",
         "denyingReason",
         "bikeGeneration",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/CasesGetResponseBodyDataAttributes$BikeGeneration;",
         "(Ljava/time/OffsetDateTime;Ljava/lang/String;Ljava/lang/String;Ljava/time/OffsetDateTime;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/RemoteConfigState;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/CasesGetResponseBodyDataAttributes$BikeGeneration;)V",
         "getBikeGeneration",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/CasesGetResponseBodyDataAttributes$BikeGeneration;",
         "getCreatedAt",
         "()Ljava/time/OffsetDateTime;",
         "getDenyingReason",
         "()Ljava/lang/String;",
         "getDescription",
         "getIbdInternalReference",
         "getLastModified",
         "getOemBikeId",
         "getOriginalConfiguration",
         "getState",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/RemoteConfigState;",
         "getUpdatedConfiguration",
         "component1",
         "component10",
         "component2",
         "component3",
         "component4",
         "component5",
         "component6",
         "component7",
         "component8",
         "component9",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "BikeGeneration",
         "bdp-obc-client"
   }
)
public final class CasesGetResponseBodyDataAttributes {
   @NotNull
   private final OffsetDateTime createdAt;
   @NotNull
   private final String description;
   @NotNull
   private final String originalConfiguration;
   @Nullable
   private final OffsetDateTime lastModified;
   @Nullable
   private final String ibdInternalReference;
   @Nullable
   private final String updatedConfiguration;
   @Nullable
   private final String oemBikeId;
   @Nullable
   private final RemoteConfigState state;
   @Nullable
   private final String denyingReason;
   @Nullable
   private final CasesGetResponseBodyDataAttributes.BikeGeneration bikeGeneration;

   public CasesGetResponseBodyDataAttributes(
      @Json(name = "createdAt") @NotNull OffsetDateTime createdAt,
      @Json(name = "description") @NotNull String description,
      @Json(name = "originalConfiguration") @NotNull String originalConfiguration,
      @Json(name = "lastModified") @Nullable OffsetDateTime lastModified,
      @Json(name = "ibdInternalReference") @Nullable String ibdInternalReference,
      @Json(name = "updatedConfiguration") @Nullable String updatedConfiguration,
      @Json(name = "oemBikeId") @Nullable String oemBikeId,
      @Json(name = "state") @Nullable RemoteConfigState state,
      @Json(name = "denyingReason") @Nullable String denyingReason,
      @Json(name = "bikeGeneration") @Nullable CasesGetResponseBodyDataAttributes.BikeGeneration bikeGeneration
   ) {
      super();
      Intrinsics.checkNotNullParameter(createdAt, "createdAt");
      Intrinsics.checkNotNullParameter(description, "description");
      Intrinsics.checkNotNullParameter(originalConfiguration, "originalConfiguration");
      this.createdAt = createdAt;
      this.description = description;
      this.originalConfiguration = originalConfiguration;
      this.lastModified = lastModified;
      this.ibdInternalReference = ibdInternalReference;
      this.updatedConfiguration = updatedConfiguration;
      this.oemBikeId = oemBikeId;
      this.state = state;
      this.denyingReason = denyingReason;
      this.bikeGeneration = bikeGeneration;
   }

   public CasesGetResponseBodyDataAttributes(
      OffsetDateTime createdAt,
      String description,
      String originalConfiguration,
      OffsetDateTime lastModified,
      String ibdInternalReference,
      String updatedConfiguration,
      String oemBikeId,
      RemoteConfigState state,
      String denyingReason,
      CasesGetResponseBodyDataAttributes.BikeGeneration bikeGeneration,
      int mask,
      DefaultConstructorMarker marker
   ) {
      this(
         createdAt,
         description,
         originalConfiguration,
         (OffsetDateTime)((mask & 8) != 0 ? null : lastModified),
         (String)((mask & 16) != 0 ? null : ibdInternalReference),
         (String)((mask & 32) != 0 ? null : updatedConfiguration),
         (String)((mask & 64) != 0 ? null : oemBikeId),
         (RemoteConfigState)((mask & 128) != 0 ? null : state),
         (String)((mask & 256) != 0 ? null : denyingReason),
         (CasesGetResponseBodyDataAttributes.BikeGeneration)((mask & 512) != 0 ? null : bikeGeneration)
      );
   }

   @NotNull
   public final OffsetDateTime getCreatedAt() {
      return this.createdAt;
   }

   @NotNull
   public final String getDescription() {
      return this.description;
   }

   @NotNull
   public final String getOriginalConfiguration() {
      return this.originalConfiguration;
   }

   @Nullable
   public final OffsetDateTime getLastModified() {
      return this.lastModified;
   }

   @Nullable
   public final String getIbdInternalReference() {
      return this.ibdInternalReference;
   }

   @Nullable
   public final String getUpdatedConfiguration() {
      return this.updatedConfiguration;
   }

   @Nullable
   public final String getOemBikeId() {
      return this.oemBikeId;
   }

   @Nullable
   public final RemoteConfigState getState() {
      return this.state;
   }

   @Nullable
   public final String getDenyingReason() {
      return this.denyingReason;
   }

   @Nullable
   public final CasesGetResponseBodyDataAttributes.BikeGeneration getBikeGeneration() {
      return this.bikeGeneration;
   }

   @NotNull
   public final OffsetDateTime component1() {
      return this.createdAt;
   }

   @NotNull
   public final String component2() {
      return this.description;
   }

   @NotNull
   public final String component3() {
      return this.originalConfiguration;
   }

   @Nullable
   public final OffsetDateTime component4() {
      return this.lastModified;
   }

   @Nullable
   public final String component5() {
      return this.ibdInternalReference;
   }

   @Nullable
   public final String component6() {
      return this.updatedConfiguration;
   }

   @Nullable
   public final String component7() {
      return this.oemBikeId;
   }

   @Nullable
   public final RemoteConfigState component8() {
      return this.state;
   }

   @Nullable
   public final String component9() {
      return this.denyingReason;
   }

   @Nullable
   public final CasesGetResponseBodyDataAttributes.BikeGeneration component10() {
      return this.bikeGeneration;
   }

   @NotNull
   public final CasesGetResponseBodyDataAttributes copy(
      @Json(name = "createdAt") @NotNull OffsetDateTime createdAt,
      @Json(name = "description") @NotNull String description,
      @Json(name = "originalConfiguration") @NotNull String originalConfiguration,
      @Json(name = "lastModified") @Nullable OffsetDateTime lastModified,
      @Json(name = "ibdInternalReference") @Nullable String ibdInternalReference,
      @Json(name = "updatedConfiguration") @Nullable String updatedConfiguration,
      @Json(name = "oemBikeId") @Nullable String oemBikeId,
      @Json(name = "state") @Nullable RemoteConfigState state,
      @Json(name = "denyingReason") @Nullable String denyingReason,
      @Json(name = "bikeGeneration") @Nullable CasesGetResponseBodyDataAttributes.BikeGeneration bikeGeneration
   ) {
      Intrinsics.checkNotNullParameter(createdAt, "createdAt");
      Intrinsics.checkNotNullParameter(description, "description");
      Intrinsics.checkNotNullParameter(originalConfiguration, "originalConfiguration");
      return new CasesGetResponseBodyDataAttributes(
         createdAt,
         description,
         originalConfiguration,
         lastModified,
         ibdInternalReference,
         updatedConfiguration,
         oemBikeId,
         state,
         denyingReason,
         bikeGeneration
      );
   }

   public static CasesGetResponseBodyDataAttributes copy$default(
      CasesGetResponseBodyDataAttributes self,
      OffsetDateTime createdAt,
      String description,
      String originalConfiguration,
      OffsetDateTime lastModified,
      String ibdInternalReference,
      String updatedConfiguration,
      String oemBikeId,
      RemoteConfigState state,
      String denyingReason,
      CasesGetResponseBodyDataAttributes.BikeGeneration bikeGeneration,
      int mask,
      Object marker
   ) {
      if ((mask & 1) != 0) {
         createdAt = self.createdAt;
      }

      if ((mask & 2) != 0) {
         description = self.description;
      }

      if ((mask & 4) != 0) {
         originalConfiguration = self.originalConfiguration;
      }

      if ((mask & 8) != 0) {
         lastModified = self.lastModified;
      }

      if ((mask & 16) != 0) {
         ibdInternalReference = self.ibdInternalReference;
      }

      if ((mask & 32) != 0) {
         updatedConfiguration = self.updatedConfiguration;
      }

      if ((mask & 64) != 0) {
         oemBikeId = self.oemBikeId;
      }

      if ((mask & 128) != 0) {
         state = self.state;
      }

      if ((mask & 256) != 0) {
         denyingReason = self.denyingReason;
      }

      if ((mask & 512) != 0) {
         bikeGeneration = self.bikeGeneration;
      }

      return self.copy(
         createdAt,
         description,
         originalConfiguration,
         lastModified,
         ibdInternalReference,
         updatedConfiguration,
         oemBikeId,
         state,
         denyingReason,
         bikeGeneration
      );
   }

   @NotNull
   @Override
   public String toString() {
      return "CasesGetResponseBodyDataAttributes(createdAt="
         + this.createdAt
         + ", description="
         + this.description
         + ", originalConfiguration="
         + this.originalConfiguration
         + ", lastModified="
         + this.lastModified
         + ", ibdInternalReference="
         + this.ibdInternalReference
         + ", updatedConfiguration="
         + this.updatedConfiguration
         + ", oemBikeId="
         + this.oemBikeId
         + ", state="
         + this.state
         + ", denyingReason="
         + this.denyingReason
         + ", bikeGeneration="
         + this.bikeGeneration
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.createdAt.hashCode();
      result = result * 31 + this.description.hashCode();
      result = result * 31 + this.originalConfiguration.hashCode();
      result = result * 31 + (this.lastModified == null ? 0 : this.lastModified.hashCode());
      result = result * 31 + (this.ibdInternalReference == null ? 0 : this.ibdInternalReference.hashCode());
      result = result * 31 + (this.updatedConfiguration == null ? 0 : this.updatedConfiguration.hashCode());
      result = result * 31 + (this.oemBikeId == null ? 0 : this.oemBikeId.hashCode());
      result = result * 31 + (this.state == null ? 0 : this.state.hashCode());
      result = result * 31 + (this.denyingReason == null ? 0 : this.denyingReason.hashCode());
      return result * 31 + (this.bikeGeneration == null ? 0 : this.bikeGeneration.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof CasesGetResponseBodyDataAttributes otherCasesGetResponseBodyDataAttributes)) {
         return false;
      } else if (!Intrinsics.areEqual(this.createdAt, otherCasesGetResponseBodyDataAttributes.createdAt)) {
         return false;
      } else if (!Intrinsics.areEqual(this.description, otherCasesGetResponseBodyDataAttributes.description)) {
         return false;
      } else if (!Intrinsics.areEqual(this.originalConfiguration, otherCasesGetResponseBodyDataAttributes.originalConfiguration)) {
         return false;
      } else if (!Intrinsics.areEqual(this.lastModified, otherCasesGetResponseBodyDataAttributes.lastModified)) {
         return false;
      } else if (!Intrinsics.areEqual(this.ibdInternalReference, otherCasesGetResponseBodyDataAttributes.ibdInternalReference)) {
         return false;
      } else if (!Intrinsics.areEqual(this.updatedConfiguration, otherCasesGetResponseBodyDataAttributes.updatedConfiguration)) {
         return false;
      } else if (!Intrinsics.areEqual(this.oemBikeId, otherCasesGetResponseBodyDataAttributes.oemBikeId)) {
         return false;
      } else if (this.state != otherCasesGetResponseBodyDataAttributes.state) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.denyingReason, otherCasesGetResponseBodyDataAttributes.denyingReason)
            ? false
            : this.bikeGeneration == otherCasesGetResponseBodyDataAttributes.bikeGeneration;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b\u00a8\u0006\t",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/CasesGetResponseBodyDataAttributes$BikeGeneration;",
            "",
            "value",
            "",
            "(Ljava/lang/String;ILjava/lang/String;)V",
            "getValue",
            "()Ljava/lang/String;",
            "bES2",
            "bES3",
            "bdp-obc-client"
      }
   )
   public enum BikeGeneration {
      @Json(name = "BES2")
      bES2("BES2"),
      @Json(name = "BES3")
      bES3("BES3");

      @NotNull
      private final String value;
      private static final CasesGetResponseBodyDataAttributes.BikeGeneration[] $VALUES = $values();

      BikeGeneration(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final CasesGetResponseBodyDataAttributes.BikeGeneration[] $values() {
         return new CasesGetResponseBodyDataAttributes.BikeGeneration[]{bES2, bES3};
      }
   }
}
