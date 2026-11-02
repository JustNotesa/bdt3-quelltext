package com.bosch.ebike.diagnostic.communication.obc.client.modelPackage;

import com.squareup.moshi.Json;
import java.net.URI;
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
   d1 = "\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0002$%B?\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0002\u0010\fJ\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\tH\u00c6\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u000bH\u00c6\u0003JC\u0010\u001c\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u000bH\u00c6\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010 \u001a\u00020!H\u00d6\u0001J\t\u0010\"\u001a\u00020#H\u00d6\u0001R\u0013\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016\u00a8\u0006&",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/SystemStatusResponse;",
         "",
         "overallStatus",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/SystemStatusResponse$OverallStatus;",
         "detailsUrl",
         "Ljava/net/URI;",
         "statusMessageCode",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/SystemStatusResponse$StatusMessageCode;",
         "anticipatedEndOfInterruption",
         "Ljava/time/OffsetDateTime;",
         "featureStatus",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/SystemStatusResponseFeatureStatus;",
         "(Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/SystemStatusResponse$OverallStatus;Ljava/net/URI;Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/SystemStatusResponse$StatusMessageCode;Ljava/time/OffsetDateTime;Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/SystemStatusResponseFeatureStatus;)V",
         "getAnticipatedEndOfInterruption",
         "()Ljava/time/OffsetDateTime;",
         "getDetailsUrl",
         "()Ljava/net/URI;",
         "getFeatureStatus",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/SystemStatusResponseFeatureStatus;",
         "getOverallStatus",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/SystemStatusResponse$OverallStatus;",
         "getStatusMessageCode",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/SystemStatusResponse$StatusMessageCode;",
         "component1",
         "component2",
         "component3",
         "component4",
         "component5",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "",
         "OverallStatus",
         "StatusMessageCode",
         "bdp-obc-client"
   }
)
public final class SystemStatusResponse {
   @NotNull
   private final SystemStatusResponse.OverallStatus overallStatus;
   @Nullable
   private final URI detailsUrl;
   @Nullable
   private final SystemStatusResponse.StatusMessageCode statusMessageCode;
   @Nullable
   private final OffsetDateTime anticipatedEndOfInterruption;
   @Nullable
   private final SystemStatusResponseFeatureStatus featureStatus;

   public SystemStatusResponse(
      @Json(name = "overallStatus") @NotNull SystemStatusResponse.OverallStatus overallStatus,
      @Json(name = "detailsUrl") @Nullable URI detailsUrl,
      @Json(name = "statusMessageCode") @Nullable SystemStatusResponse.StatusMessageCode statusMessageCode,
      @Json(name = "anticipatedEndOfInterruption") @Nullable OffsetDateTime anticipatedEndOfInterruption,
      @Json(name = "featureStatus") @Nullable SystemStatusResponseFeatureStatus featureStatus
   ) {
      super();
      Intrinsics.checkNotNullParameter(overallStatus, "overallStatus");
      this.overallStatus = overallStatus;
      this.detailsUrl = detailsUrl;
      this.statusMessageCode = statusMessageCode;
      this.anticipatedEndOfInterruption = anticipatedEndOfInterruption;
      this.featureStatus = featureStatus;
   }

   public SystemStatusResponse(
      SystemStatusResponse.OverallStatus overallStatus,
      URI detailsUrl,
      SystemStatusResponse.StatusMessageCode statusMessageCode,
      OffsetDateTime anticipatedEndOfInterruption,
      SystemStatusResponseFeatureStatus featureStatus,
      int mask,
      DefaultConstructorMarker marker
   ) {
      this(
         overallStatus,
         (URI)((mask & 2) != 0 ? null : detailsUrl),
         (SystemStatusResponse.StatusMessageCode)((mask & 4) != 0 ? null : statusMessageCode),
         (OffsetDateTime)((mask & 8) != 0 ? null : anticipatedEndOfInterruption),
         (SystemStatusResponseFeatureStatus)((mask & 16) != 0 ? null : featureStatus)
      );
   }

   @NotNull
   public final SystemStatusResponse.OverallStatus getOverallStatus() {
      return this.overallStatus;
   }

   @Nullable
   public final URI getDetailsUrl() {
      return this.detailsUrl;
   }

   @Nullable
   public final SystemStatusResponse.StatusMessageCode getStatusMessageCode() {
      return this.statusMessageCode;
   }

   @Nullable
   public final OffsetDateTime getAnticipatedEndOfInterruption() {
      return this.anticipatedEndOfInterruption;
   }

   @Nullable
   public final SystemStatusResponseFeatureStatus getFeatureStatus() {
      return this.featureStatus;
   }

   @NotNull
   public final SystemStatusResponse.OverallStatus component1() {
      return this.overallStatus;
   }

   @Nullable
   public final URI component2() {
      return this.detailsUrl;
   }

   @Nullable
   public final SystemStatusResponse.StatusMessageCode component3() {
      return this.statusMessageCode;
   }

   @Nullable
   public final OffsetDateTime component4() {
      return this.anticipatedEndOfInterruption;
   }

   @Nullable
   public final SystemStatusResponseFeatureStatus component5() {
      return this.featureStatus;
   }

   @NotNull
   public final SystemStatusResponse copy(
      @Json(name = "overallStatus") @NotNull SystemStatusResponse.OverallStatus overallStatus,
      @Json(name = "detailsUrl") @Nullable URI detailsUrl,
      @Json(name = "statusMessageCode") @Nullable SystemStatusResponse.StatusMessageCode statusMessageCode,
      @Json(name = "anticipatedEndOfInterruption") @Nullable OffsetDateTime anticipatedEndOfInterruption,
      @Json(name = "featureStatus") @Nullable SystemStatusResponseFeatureStatus featureStatus
   ) {
      Intrinsics.checkNotNullParameter(overallStatus, "overallStatus");
      return new SystemStatusResponse(overallStatus, detailsUrl, statusMessageCode, anticipatedEndOfInterruption, featureStatus);
   }

   public static SystemStatusResponse copy$default(
      SystemStatusResponse self,
      SystemStatusResponse.OverallStatus overallStatus,
      URI detailsUrl,
      SystemStatusResponse.StatusMessageCode statusMessageCode,
      OffsetDateTime anticipatedEndOfInterruption,
      SystemStatusResponseFeatureStatus featureStatus,
      int mask,
      Object marker
   ) {
      if ((mask & 1) != 0) {
         overallStatus = self.overallStatus;
      }

      if ((mask & 2) != 0) {
         detailsUrl = self.detailsUrl;
      }

      if ((mask & 4) != 0) {
         statusMessageCode = self.statusMessageCode;
      }

      if ((mask & 8) != 0) {
         anticipatedEndOfInterruption = self.anticipatedEndOfInterruption;
      }

      if ((mask & 16) != 0) {
         featureStatus = self.featureStatus;
      }

      return self.copy(overallStatus, detailsUrl, statusMessageCode, anticipatedEndOfInterruption, featureStatus);
   }

   @NotNull
   @Override
   public String toString() {
      return "SystemStatusResponse(overallStatus="
         + this.overallStatus
         + ", detailsUrl="
         + this.detailsUrl
         + ", statusMessageCode="
         + this.statusMessageCode
         + ", anticipatedEndOfInterruption="
         + this.anticipatedEndOfInterruption
         + ", featureStatus="
         + this.featureStatus
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.overallStatus.hashCode();
      result = result * 31 + (this.detailsUrl == null ? 0 : this.detailsUrl.hashCode());
      result = result * 31 + (this.statusMessageCode == null ? 0 : this.statusMessageCode.hashCode());
      result = result * 31 + (this.anticipatedEndOfInterruption == null ? 0 : this.anticipatedEndOfInterruption.hashCode());
      return result * 31 + (this.featureStatus == null ? 0 : this.featureStatus.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof SystemStatusResponse otherSystemStatusResponse)) {
         return false;
      } else if (this.overallStatus != otherSystemStatusResponse.overallStatus) {
         return false;
      } else if (!Intrinsics.areEqual(this.detailsUrl, otherSystemStatusResponse.detailsUrl)) {
         return false;
      } else if (this.statusMessageCode != otherSystemStatusResponse.statusMessageCode) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.anticipatedEndOfInterruption, otherSystemStatusResponse.anticipatedEndOfInterruption)
            ? false
            : Intrinsics.areEqual(this.featureStatus, otherSystemStatusResponse.featureStatus);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t\u00a8\u0006\n",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/SystemStatusResponse$OverallStatus;",
            "",
            "value",
            "",
            "(Ljava/lang/String;ILjava/lang/String;)V",
            "getValue",
            "()Ljava/lang/String;",
            "uP",
            "dEGRADED",
            "dOWN",
            "bdp-obc-client"
      }
   )
   public enum OverallStatus {
      @Json(name = "UP")
      uP("UP"),
      @Json(name = "DEGRADED")
      dEGRADED("DEGRADED"),
      @Json(name = "DOWN")
      dOWN("DOWN");

      @NotNull
      private final String value;
      private static final SystemStatusResponse.OverallStatus[] $VALUES = $values();

      OverallStatus(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final SystemStatusResponse.OverallStatus[] $values() {
         return new SystemStatusResponse.OverallStatus[]{uP, dEGRADED, dOWN};
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b\u00a8\u0006\t",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/SystemStatusResponse$StatusMessageCode;",
            "",
            "value",
            "",
            "(Ljava/lang/String;ILjava/lang/String;)V",
            "getValue",
            "()Ljava/lang/String;",
            "mAINTENANCE",
            "gENERALERROR",
            "bdp-obc-client"
      }
   )
   public enum StatusMessageCode {
      @Json(name = "MAINTENANCE")
      mAINTENANCE("MAINTENANCE"),
      @Json(name = "GENERAL_ERROR")
      gENERALERROR("GENERAL_ERROR");

      @NotNull
      private final String value;
      private static final SystemStatusResponse.StatusMessageCode[] $VALUES = $values();

      StatusMessageCode(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final SystemStatusResponse.StatusMessageCode[] $values() {
         return new SystemStatusResponse.StatusMessageCode[]{mAINTENANCE, gENERALERROR};
      }
   }
}
