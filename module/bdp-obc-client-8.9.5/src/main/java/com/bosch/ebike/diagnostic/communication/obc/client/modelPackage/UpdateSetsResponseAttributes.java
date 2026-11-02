package com.bosch.ebike.diagnostic.communication.obc.client.modelPackage;

import com.squareup.moshi.Json;
import java.time.OffsetDateTime;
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
   d1 = "\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b,\b\u0086\b\u0018\u00002\u00020\u0001:\u0001AB\u008b\u0001\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0007\u001a\u00020\b\u0012\b\b\u0001\u0010\t\u001a\u00020\u0003\u0012\b\b\u0001\u0010\n\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u000b\u001a\u00020\f\u0012\b\b\u0001\u0010\r\u001a\u00020\u000e\u0012\b\b\u0001\u0010\u000f\u001a\u00020\u0010\u0012\b\b\u0001\u0010\u0011\u001a\u00020\u0012\u0012\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u00a2\u0006\u0002\u0010\u0017J\t\u0010.\u001a\u00020\u0003H\u00c6\u0003J\t\u0010/\u001a\u00020\u0010H\u00c6\u0003J\t\u00100\u001a\u00020\u0012H\u00c6\u0003J\u0010\u00101\u001a\u0004\u0018\u00010\u0014H\u00c6\u0003\u00a2\u0006\u0002\u0010\"J\u000b\u00102\u001a\u0004\u0018\u00010\u0016H\u00c6\u0003J\t\u00103\u001a\u00020\u0003H\u00c6\u0003J\t\u00104\u001a\u00020\u0003H\u00c6\u0003J\t\u00105\u001a\u00020\u0003H\u00c6\u0003J\t\u00106\u001a\u00020\bH\u00c6\u0003J\t\u00107\u001a\u00020\u0003H\u00c6\u0003J\t\u00108\u001a\u00020\u0003H\u00c6\u0003J\t\u00109\u001a\u00020\fH\u00c6\u0003J\t\u0010:\u001a\u00020\u000eH\u00c6\u0003J\u0094\u0001\u0010;\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00032\b\b\u0003\u0010\u0006\u001a\u00020\u00032\b\b\u0003\u0010\u0007\u001a\u00020\b2\b\b\u0003\u0010\t\u001a\u00020\u00032\b\b\u0003\u0010\n\u001a\u00020\u00032\b\b\u0003\u0010\u000b\u001a\u00020\f2\b\b\u0003\u0010\r\u001a\u00020\u000e2\b\b\u0003\u0010\u000f\u001a\u00020\u00102\b\b\u0003\u0010\u0011\u001a\u00020\u00122\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u00c6\u0001\u00a2\u0006\u0002\u0010<J\u0013\u0010=\u001a\u00020\u00142\b\u0010>\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010?\u001a\u00020\u0010H\u00d6\u0001J\t\u0010@\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\t\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\n\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001dR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u001dR\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u00a2\u0006\n\n\u0002\u0010#\u001a\u0004\b!\u0010\"R\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001dR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001dR\u0011\u0010\u000f\u001a\u00020\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\u000b\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\r\u001a\u00020\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0011\u0010\u0011\u001a\u00020\u0012\u00a2\u0006\b\n\u0000\u001a\u0004\b,\u0010-\u00a8\u0006B",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetsResponseAttributes;",
         "",
         "name",
         "",
         "minimumBdpVersion",
         "minimumAndroidBikeAppVersion",
         "minimumIosBikeAppVersion",
         "bikeId",
         "Ljava/util/UUID;",
         "language",
         "localizedDescription",
         "releaseState",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetsResponseAttributes$ReleaseState;",
         "releaseStateChangedAt",
         "Ljava/time/OffsetDateTime;",
         "releaseIndex",
         "",
         "software",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetsResponseAttributesSoftware;",
         "minimumClientVersionSatisfied",
         "",
         "applications",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetsResponseAttributesApplications;",
         "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/UUID;Ljava/lang/String;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetsResponseAttributes$ReleaseState;Ljava/time/OffsetDateTime;ILcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetsResponseAttributesSoftware;Ljava/lang/Boolean;Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetsResponseAttributesApplications;)V",
         "getApplications",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetsResponseAttributesApplications;",
         "getBikeId",
         "()Ljava/util/UUID;",
         "getLanguage",
         "()Ljava/lang/String;",
         "getLocalizedDescription",
         "getMinimumAndroidBikeAppVersion",
         "getMinimumBdpVersion",
         "getMinimumClientVersionSatisfied",
         "()Ljava/lang/Boolean;",
         "Ljava/lang/Boolean;",
         "getMinimumIosBikeAppVersion",
         "getName",
         "getReleaseIndex",
         "()I",
         "getReleaseState",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetsResponseAttributes$ReleaseState;",
         "getReleaseStateChangedAt",
         "()Ljava/time/OffsetDateTime;",
         "getSoftware",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetsResponseAttributesSoftware;",
         "component1",
         "component10",
         "component11",
         "component12",
         "component13",
         "component2",
         "component3",
         "component4",
         "component5",
         "component6",
         "component7",
         "component8",
         "component9",
         "copy",
         "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/UUID;Ljava/lang/String;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetsResponseAttributes$ReleaseState;Ljava/time/OffsetDateTime;ILcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetsResponseAttributesSoftware;Ljava/lang/Boolean;Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetsResponseAttributesApplications;)Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetsResponseAttributes;",
         "equals",
         "other",
         "hashCode",
         "toString",
         "ReleaseState",
         "bdp-obc-client"
   }
)
public final class UpdateSetsResponseAttributes {
   @NotNull
   private final String name;
   @NotNull
   private final String minimumBdpVersion;
   @NotNull
   private final String minimumAndroidBikeAppVersion;
   @NotNull
   private final String minimumIosBikeAppVersion;
   @NotNull
   private final UUID bikeId;
   @NotNull
   private final String language;
   @NotNull
   private final String localizedDescription;
   @NotNull
   private final UpdateSetsResponseAttributes.ReleaseState releaseState;
   @NotNull
   private final OffsetDateTime releaseStateChangedAt;
   private final int releaseIndex;
   @NotNull
   private final UpdateSetsResponseAttributesSoftware software;
   @Nullable
   private final Boolean minimumClientVersionSatisfied;
   @Nullable
   private final UpdateSetsResponseAttributesApplications applications;

   public UpdateSetsResponseAttributes(
      @Json(name = "name") @NotNull String name,
      @Json(name = "minimumBdpVersion") @NotNull String minimumBdpVersion,
      @Json(name = "minimumAndroidBikeAppVersion") @NotNull String minimumAndroidBikeAppVersion,
      @Json(name = "minimumIosBikeAppVersion") @NotNull String minimumIosBikeAppVersion,
      @Json(name = "bikeId") @NotNull UUID bikeId,
      @Json(name = "language") @NotNull String language,
      @Json(name = "localizedDescription") @NotNull String localizedDescription,
      @Json(name = "releaseState") @NotNull UpdateSetsResponseAttributes.ReleaseState releaseState,
      @Json(name = "releaseStateChangedAt") @NotNull OffsetDateTime releaseStateChangedAt,
      @Json(name = "releaseIndex") int releaseIndex,
      @Json(name = "software") @NotNull UpdateSetsResponseAttributesSoftware software,
      @Json(name = "minimumClientVersionSatisfied") @Nullable Boolean minimumClientVersionSatisfied,
      @Json(name = "applications") @Nullable UpdateSetsResponseAttributesApplications applications
   ) {
      super();
      Intrinsics.checkNotNullParameter(name, "name");
      Intrinsics.checkNotNullParameter(minimumBdpVersion, "minimumBdpVersion");
      Intrinsics.checkNotNullParameter(minimumAndroidBikeAppVersion, "minimumAndroidBikeAppVersion");
      Intrinsics.checkNotNullParameter(minimumIosBikeAppVersion, "minimumIosBikeAppVersion");
      Intrinsics.checkNotNullParameter(bikeId, "bikeId");
      Intrinsics.checkNotNullParameter(language, "language");
      Intrinsics.checkNotNullParameter(localizedDescription, "localizedDescription");
      Intrinsics.checkNotNullParameter(releaseState, "releaseState");
      Intrinsics.checkNotNullParameter(releaseStateChangedAt, "releaseStateChangedAt");
      Intrinsics.checkNotNullParameter(software, "software");
      this.name = name;
      this.minimumBdpVersion = minimumBdpVersion;
      this.minimumAndroidBikeAppVersion = minimumAndroidBikeAppVersion;
      this.minimumIosBikeAppVersion = minimumIosBikeAppVersion;
      this.bikeId = bikeId;
      this.language = language;
      this.localizedDescription = localizedDescription;
      this.releaseState = releaseState;
      this.releaseStateChangedAt = releaseStateChangedAt;
      this.releaseIndex = releaseIndex;
      this.software = software;
      this.minimumClientVersionSatisfied = minimumClientVersionSatisfied;
      this.applications = applications;
   }

   public UpdateSetsResponseAttributes(
      String name,
      String minimumBdpVersion,
      String minimumAndroidBikeAppVersion,
      String minimumIosBikeAppVersion,
      UUID bikeId,
      String language,
      String localizedDescription,
      UpdateSetsResponseAttributes.ReleaseState releaseState,
      OffsetDateTime releaseStateChangedAt,
      int releaseIndex,
      UpdateSetsResponseAttributesSoftware software,
      Boolean minimumClientVersionSatisfied,
      UpdateSetsResponseAttributesApplications applications,
      int mask,
      DefaultConstructorMarker marker
   ) {
      this(
         name,
         minimumBdpVersion,
         minimumAndroidBikeAppVersion,
         minimumIosBikeAppVersion,
         bikeId,
         language,
         localizedDescription,
         releaseState,
         releaseStateChangedAt,
         releaseIndex,
         software,
         (Boolean)((mask & 2048) != 0 ? null : minimumClientVersionSatisfied),
         (UpdateSetsResponseAttributesApplications)((mask & 4096) != 0 ? null : applications)
      );
   }

   @NotNull
   public final String getName() {
      return this.name;
   }

   @NotNull
   public final String getMinimumBdpVersion() {
      return this.minimumBdpVersion;
   }

   @NotNull
   public final String getMinimumAndroidBikeAppVersion() {
      return this.minimumAndroidBikeAppVersion;
   }

   @NotNull
   public final String getMinimumIosBikeAppVersion() {
      return this.minimumIosBikeAppVersion;
   }

   @NotNull
   public final UUID getBikeId() {
      return this.bikeId;
   }

   @NotNull
   public final String getLanguage() {
      return this.language;
   }

   @NotNull
   public final String getLocalizedDescription() {
      return this.localizedDescription;
   }

   @NotNull
   public final UpdateSetsResponseAttributes.ReleaseState getReleaseState() {
      return this.releaseState;
   }

   @NotNull
   public final OffsetDateTime getReleaseStateChangedAt() {
      return this.releaseStateChangedAt;
   }

   public final int getReleaseIndex() {
      return this.releaseIndex;
   }

   @NotNull
   public final UpdateSetsResponseAttributesSoftware getSoftware() {
      return this.software;
   }

   @Nullable
   public final Boolean getMinimumClientVersionSatisfied() {
      return this.minimumClientVersionSatisfied;
   }

   @Nullable
   public final UpdateSetsResponseAttributesApplications getApplications() {
      return this.applications;
   }

   @NotNull
   public final String component1() {
      return this.name;
   }

   @NotNull
   public final String component2() {
      return this.minimumBdpVersion;
   }

   @NotNull
   public final String component3() {
      return this.minimumAndroidBikeAppVersion;
   }

   @NotNull
   public final String component4() {
      return this.minimumIosBikeAppVersion;
   }

   @NotNull
   public final UUID component5() {
      return this.bikeId;
   }

   @NotNull
   public final String component6() {
      return this.language;
   }

   @NotNull
   public final String component7() {
      return this.localizedDescription;
   }

   @NotNull
   public final UpdateSetsResponseAttributes.ReleaseState component8() {
      return this.releaseState;
   }

   @NotNull
   public final OffsetDateTime component9() {
      return this.releaseStateChangedAt;
   }

   public final int component10() {
      return this.releaseIndex;
   }

   @NotNull
   public final UpdateSetsResponseAttributesSoftware component11() {
      return this.software;
   }

   @Nullable
   public final Boolean component12() {
      return this.minimumClientVersionSatisfied;
   }

   @Nullable
   public final UpdateSetsResponseAttributesApplications component13() {
      return this.applications;
   }

   @NotNull
   public final UpdateSetsResponseAttributes copy(
      @Json(name = "name") @NotNull String name,
      @Json(name = "minimumBdpVersion") @NotNull String minimumBdpVersion,
      @Json(name = "minimumAndroidBikeAppVersion") @NotNull String minimumAndroidBikeAppVersion,
      @Json(name = "minimumIosBikeAppVersion") @NotNull String minimumIosBikeAppVersion,
      @Json(name = "bikeId") @NotNull UUID bikeId,
      @Json(name = "language") @NotNull String language,
      @Json(name = "localizedDescription") @NotNull String localizedDescription,
      @Json(name = "releaseState") @NotNull UpdateSetsResponseAttributes.ReleaseState releaseState,
      @Json(name = "releaseStateChangedAt") @NotNull OffsetDateTime releaseStateChangedAt,
      @Json(name = "releaseIndex") int releaseIndex,
      @Json(name = "software") @NotNull UpdateSetsResponseAttributesSoftware software,
      @Json(name = "minimumClientVersionSatisfied") @Nullable Boolean minimumClientVersionSatisfied,
      @Json(name = "applications") @Nullable UpdateSetsResponseAttributesApplications applications
   ) {
      Intrinsics.checkNotNullParameter(name, "name");
      Intrinsics.checkNotNullParameter(minimumBdpVersion, "minimumBdpVersion");
      Intrinsics.checkNotNullParameter(minimumAndroidBikeAppVersion, "minimumAndroidBikeAppVersion");
      Intrinsics.checkNotNullParameter(minimumIosBikeAppVersion, "minimumIosBikeAppVersion");
      Intrinsics.checkNotNullParameter(bikeId, "bikeId");
      Intrinsics.checkNotNullParameter(language, "language");
      Intrinsics.checkNotNullParameter(localizedDescription, "localizedDescription");
      Intrinsics.checkNotNullParameter(releaseState, "releaseState");
      Intrinsics.checkNotNullParameter(releaseStateChangedAt, "releaseStateChangedAt");
      Intrinsics.checkNotNullParameter(software, "software");
      return new UpdateSetsResponseAttributes(
         name,
         minimumBdpVersion,
         minimumAndroidBikeAppVersion,
         minimumIosBikeAppVersion,
         bikeId,
         language,
         localizedDescription,
         releaseState,
         releaseStateChangedAt,
         releaseIndex,
         software,
         minimumClientVersionSatisfied,
         applications
      );
   }

   public static UpdateSetsResponseAttributes copy$default(
      UpdateSetsResponseAttributes self,
      String name,
      String minimumBdpVersion,
      String minimumAndroidBikeAppVersion,
      String minimumIosBikeAppVersion,
      UUID bikeId,
      String language,
      String localizedDescription,
      UpdateSetsResponseAttributes.ReleaseState releaseState,
      OffsetDateTime releaseStateChangedAt,
      int releaseIndex,
      UpdateSetsResponseAttributesSoftware software,
      Boolean minimumClientVersionSatisfied,
      UpdateSetsResponseAttributesApplications applications,
      int mask,
      Object marker
   ) {
      if ((mask & 1) != 0) {
         name = self.name;
      }

      if ((mask & 2) != 0) {
         minimumBdpVersion = self.minimumBdpVersion;
      }

      if ((mask & 4) != 0) {
         minimumAndroidBikeAppVersion = self.minimumAndroidBikeAppVersion;
      }

      if ((mask & 8) != 0) {
         minimumIosBikeAppVersion = self.minimumIosBikeAppVersion;
      }

      if ((mask & 16) != 0) {
         bikeId = self.bikeId;
      }

      if ((mask & 32) != 0) {
         language = self.language;
      }

      if ((mask & 64) != 0) {
         localizedDescription = self.localizedDescription;
      }

      if ((mask & 128) != 0) {
         releaseState = self.releaseState;
      }

      if ((mask & 256) != 0) {
         releaseStateChangedAt = self.releaseStateChangedAt;
      }

      if ((mask & 512) != 0) {
         releaseIndex = self.releaseIndex;
      }

      if ((mask & 1024) != 0) {
         software = self.software;
      }

      if ((mask & 2048) != 0) {
         minimumClientVersionSatisfied = self.minimumClientVersionSatisfied;
      }

      if ((mask & 4096) != 0) {
         applications = self.applications;
      }

      return self.copy(
         name,
         minimumBdpVersion,
         minimumAndroidBikeAppVersion,
         minimumIosBikeAppVersion,
         bikeId,
         language,
         localizedDescription,
         releaseState,
         releaseStateChangedAt,
         releaseIndex,
         software,
         minimumClientVersionSatisfied,
         applications
      );
   }

   @NotNull
   @Override
   public String toString() {
      return "UpdateSetsResponseAttributes(name="
         + this.name
         + ", minimumBdpVersion="
         + this.minimumBdpVersion
         + ", minimumAndroidBikeAppVersion="
         + this.minimumAndroidBikeAppVersion
         + ", minimumIosBikeAppVersion="
         + this.minimumIosBikeAppVersion
         + ", bikeId="
         + this.bikeId
         + ", language="
         + this.language
         + ", localizedDescription="
         + this.localizedDescription
         + ", releaseState="
         + this.releaseState
         + ", releaseStateChangedAt="
         + this.releaseStateChangedAt
         + ", releaseIndex="
         + this.releaseIndex
         + ", software="
         + this.software
         + ", minimumClientVersionSatisfied="
         + this.minimumClientVersionSatisfied
         + ", applications="
         + this.applications
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.name.hashCode();
      result = result * 31 + this.minimumBdpVersion.hashCode();
      result = result * 31 + this.minimumAndroidBikeAppVersion.hashCode();
      result = result * 31 + this.minimumIosBikeAppVersion.hashCode();
      result = result * 31 + this.bikeId.hashCode();
      result = result * 31 + this.language.hashCode();
      result = result * 31 + this.localizedDescription.hashCode();
      result = result * 31 + this.releaseState.hashCode();
      result = result * 31 + this.releaseStateChangedAt.hashCode();
      result = result * 31 + Integer.hashCode(this.releaseIndex);
      result = result * 31 + this.software.hashCode();
      result = result * 31 + (this.minimumClientVersionSatisfied == null ? 0 : this.minimumClientVersionSatisfied.hashCode());
      return result * 31 + (this.applications == null ? 0 : this.applications.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof UpdateSetsResponseAttributes otherUpdateSetsResponseAttributes)) {
         return false;
      } else if (!Intrinsics.areEqual(this.name, otherUpdateSetsResponseAttributes.name)) {
         return false;
      } else if (!Intrinsics.areEqual(this.minimumBdpVersion, otherUpdateSetsResponseAttributes.minimumBdpVersion)) {
         return false;
      } else if (!Intrinsics.areEqual(this.minimumAndroidBikeAppVersion, otherUpdateSetsResponseAttributes.minimumAndroidBikeAppVersion)) {
         return false;
      } else if (!Intrinsics.areEqual(this.minimumIosBikeAppVersion, otherUpdateSetsResponseAttributes.minimumIosBikeAppVersion)) {
         return false;
      } else if (!Intrinsics.areEqual(this.bikeId, otherUpdateSetsResponseAttributes.bikeId)) {
         return false;
      } else if (!Intrinsics.areEqual(this.language, otherUpdateSetsResponseAttributes.language)) {
         return false;
      } else if (!Intrinsics.areEqual(this.localizedDescription, otherUpdateSetsResponseAttributes.localizedDescription)) {
         return false;
      } else if (this.releaseState != otherUpdateSetsResponseAttributes.releaseState) {
         return false;
      } else if (!Intrinsics.areEqual(this.releaseStateChangedAt, otherUpdateSetsResponseAttributes.releaseStateChangedAt)) {
         return false;
      } else if (this.releaseIndex != otherUpdateSetsResponseAttributes.releaseIndex) {
         return false;
      } else if (!Intrinsics.areEqual(this.software, otherUpdateSetsResponseAttributes.software)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.minimumClientVersionSatisfied, otherUpdateSetsResponseAttributes.minimumClientVersionSatisfied)
            ? false
            : Intrinsics.areEqual(this.applications, otherUpdateSetsResponseAttributes.applications);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b\u00a8\u0006\f",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetsResponseAttributes$ReleaseState;",
            "",
            "value",
            "",
            "(Ljava/lang/String;ILjava/lang/String;)V",
            "getValue",
            "()Ljava/lang/String;",
            "daily",
            "sprint",
            "eca",
            "preMinusRelease",
            "stable",
            "bdp-obc-client"
      }
   )
   public enum ReleaseState {
      @Json(name = "daily")
      daily("daily"),
      @Json(name = "sprint")
      sprint("sprint"),
      @Json(name = "eca")
      eca("eca"),
      @Json(name = "pre-release")
      preMinusRelease("pre-release"),
      @Json(name = "stable")
      stable("stable");

      @NotNull
      private final String value;
      private static final UpdateSetsResponseAttributes.ReleaseState[] $VALUES = $values();

      ReleaseState(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final UpdateSetsResponseAttributes.ReleaseState[] $values() {
         return new UpdateSetsResponseAttributes.ReleaseState[]{daily, sprint, eca, preMinusRelease, stable};
      }
   }
}
