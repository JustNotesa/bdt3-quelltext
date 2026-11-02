package com.bosch.ebike.diagnostic.communication.obc.client.modelPackage;

import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001#BK\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0001\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0001\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u0001\u00a2\u0006\u0002\u0010\u000bJ\t\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0001H\u00c6\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0001H\u00c6\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\tH\u00c6\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0001H\u00c6\u0003JO\u0010\u001c\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u0001H\u00c6\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010 \u001a\u00020!H\u00d6\u0001J\t\u0010\"\u001a\u00020\u0005H\u00d6\u0001R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0001\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0001\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0001\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\r\u00a8\u0006$",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/InstallationReportRequest;",
         "",
         "status",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/InstallationReportRequest$Status;",
         "brandId",
         "",
         "statusFromClient",
         "softwareUpdateStatusFromBrc",
         "bootloaderErrorStatesFromBrc",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/InstallationReportRequestBootloaderErrorStatesFromBrc;",
         "bikeProfileBeforeUpdate",
         "(Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/InstallationReportRequest$Status;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/InstallationReportRequestBootloaderErrorStatesFromBrc;Ljava/lang/Object;)V",
         "getBikeProfileBeforeUpdate",
         "()Ljava/lang/Object;",
         "getBootloaderErrorStatesFromBrc",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/InstallationReportRequestBootloaderErrorStatesFromBrc;",
         "getBrandId",
         "()Ljava/lang/String;",
         "getSoftwareUpdateStatusFromBrc",
         "getStatus",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/InstallationReportRequest$Status;",
         "getStatusFromClient",
         "component1",
         "component2",
         "component3",
         "component4",
         "component5",
         "component6",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "Status",
         "bdp-obc-client"
   }
)
public final class InstallationReportRequest {
   @NotNull
   private final InstallationReportRequest.Status status;
   @Nullable
   private final String brandId;
   @Nullable
   private final Object statusFromClient;
   @Nullable
   private final Object softwareUpdateStatusFromBrc;
   @Nullable
   private final InstallationReportRequestBootloaderErrorStatesFromBrc bootloaderErrorStatesFromBrc;
   @Nullable
   private final Object bikeProfileBeforeUpdate;

   public InstallationReportRequest(
      @Json(name = "status") @NotNull InstallationReportRequest.Status status,
      @Json(name = "brandId") @Nullable String brandId,
      @Json(name = "statusFromClient") @Nullable Object statusFromClient,
      @Json(name = "softwareUpdateStatusFromBrc") @Nullable Object softwareUpdateStatusFromBrc,
      @Json(name = "bootloaderErrorStatesFromBrc") @Nullable InstallationReportRequestBootloaderErrorStatesFromBrc bootloaderErrorStatesFromBrc,
      @Json(name = "bikeProfileBeforeUpdate") @Nullable Object bikeProfileBeforeUpdate
   ) {
      super();
      Intrinsics.checkNotNullParameter(status, "status");
      this.status = status;
      this.brandId = brandId;
      this.statusFromClient = statusFromClient;
      this.softwareUpdateStatusFromBrc = softwareUpdateStatusFromBrc;
      this.bootloaderErrorStatesFromBrc = bootloaderErrorStatesFromBrc;
      this.bikeProfileBeforeUpdate = bikeProfileBeforeUpdate;
   }

   public InstallationReportRequest(
      InstallationReportRequest.Status status,
      String brandId,
      Object statusFromClient,
      Object softwareUpdateStatusFromBrc,
      InstallationReportRequestBootloaderErrorStatesFromBrc bootloaderErrorStatesFromBrc,
      Object bikeProfileBeforeUpdate,
      int mask,
      DefaultConstructorMarker marker
   ) {
      this(
         status,
         (String)((mask & 2) != 0 ? null : brandId),
         (Object)((mask & 4) != 0 ? null : statusFromClient),
         (Object)((mask & 8) != 0 ? null : softwareUpdateStatusFromBrc),
         (InstallationReportRequestBootloaderErrorStatesFromBrc)((mask & 16) != 0 ? null : bootloaderErrorStatesFromBrc),
         (Object)((mask & 32) != 0 ? null : bikeProfileBeforeUpdate)
      );
   }

   @NotNull
   public final InstallationReportRequest.Status getStatus() {
      return this.status;
   }

   @Nullable
   public final String getBrandId() {
      return this.brandId;
   }

   @Nullable
   public final Object getStatusFromClient() {
      return this.statusFromClient;
   }

   @Nullable
   public final Object getSoftwareUpdateStatusFromBrc() {
      return this.softwareUpdateStatusFromBrc;
   }

   @Nullable
   public final InstallationReportRequestBootloaderErrorStatesFromBrc getBootloaderErrorStatesFromBrc() {
      return this.bootloaderErrorStatesFromBrc;
   }

   @Nullable
   public final Object getBikeProfileBeforeUpdate() {
      return this.bikeProfileBeforeUpdate;
   }

   @NotNull
   public final InstallationReportRequest.Status component1() {
      return this.status;
   }

   @Nullable
   public final String component2() {
      return this.brandId;
   }

   @Nullable
   public final Object component3() {
      return this.statusFromClient;
   }

   @Nullable
   public final Object component4() {
      return this.softwareUpdateStatusFromBrc;
   }

   @Nullable
   public final InstallationReportRequestBootloaderErrorStatesFromBrc component5() {
      return this.bootloaderErrorStatesFromBrc;
   }

   @Nullable
   public final Object component6() {
      return this.bikeProfileBeforeUpdate;
   }

   @NotNull
   public final InstallationReportRequest copy(
      @Json(name = "status") @NotNull InstallationReportRequest.Status status,
      @Json(name = "brandId") @Nullable String brandId,
      @Json(name = "statusFromClient") @Nullable Object statusFromClient,
      @Json(name = "softwareUpdateStatusFromBrc") @Nullable Object softwareUpdateStatusFromBrc,
      @Json(name = "bootloaderErrorStatesFromBrc") @Nullable InstallationReportRequestBootloaderErrorStatesFromBrc bootloaderErrorStatesFromBrc,
      @Json(name = "bikeProfileBeforeUpdate") @Nullable Object bikeProfileBeforeUpdate
   ) {
      Intrinsics.checkNotNullParameter(status, "status");
      return new InstallationReportRequest(
         status, brandId, statusFromClient, softwareUpdateStatusFromBrc, bootloaderErrorStatesFromBrc, bikeProfileBeforeUpdate
      );
   }

   public static InstallationReportRequest copy$default(
      InstallationReportRequest self,
      InstallationReportRequest.Status status,
      String brandId,
      Object statusFromClient,
      Object softwareUpdateStatusFromBrc,
      InstallationReportRequestBootloaderErrorStatesFromBrc bootloaderErrorStatesFromBrc,
      Object bikeProfileBeforeUpdate,
      int mask,
      Object marker
   ) {
      if ((mask & 1) != 0) {
         status = self.status;
      }

      if ((mask & 2) != 0) {
         brandId = self.brandId;
      }

      if ((mask & 4) != 0) {
         statusFromClient = self.statusFromClient;
      }

      if ((mask & 8) != 0) {
         softwareUpdateStatusFromBrc = self.softwareUpdateStatusFromBrc;
      }

      if ((mask & 16) != 0) {
         bootloaderErrorStatesFromBrc = self.bootloaderErrorStatesFromBrc;
      }

      if ((mask & 32) != 0) {
         bikeProfileBeforeUpdate = self.bikeProfileBeforeUpdate;
      }

      return self.copy(status, brandId, statusFromClient, softwareUpdateStatusFromBrc, bootloaderErrorStatesFromBrc, bikeProfileBeforeUpdate);
   }

   @NotNull
   @Override
   public String toString() {
      return "InstallationReportRequest(status="
         + this.status
         + ", brandId="
         + this.brandId
         + ", statusFromClient="
         + this.statusFromClient
         + ", softwareUpdateStatusFromBrc="
         + this.softwareUpdateStatusFromBrc
         + ", bootloaderErrorStatesFromBrc="
         + this.bootloaderErrorStatesFromBrc
         + ", bikeProfileBeforeUpdate="
         + this.bikeProfileBeforeUpdate
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.status.hashCode();
      result = result * 31 + (this.brandId == null ? 0 : this.brandId.hashCode());
      result = result * 31 + (this.statusFromClient == null ? 0 : this.statusFromClient.hashCode());
      result = result * 31 + (this.softwareUpdateStatusFromBrc == null ? 0 : this.softwareUpdateStatusFromBrc.hashCode());
      result = result * 31 + (this.bootloaderErrorStatesFromBrc == null ? 0 : this.bootloaderErrorStatesFromBrc.hashCode());
      return result * 31 + (this.bikeProfileBeforeUpdate == null ? 0 : this.bikeProfileBeforeUpdate.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof InstallationReportRequest otherInstallationReportRequest)) {
         return false;
      } else if (this.status != otherInstallationReportRequest.status) {
         return false;
      } else if (!Intrinsics.areEqual(this.brandId, otherInstallationReportRequest.brandId)) {
         return false;
      } else if (!Intrinsics.areEqual(this.statusFromClient, otherInstallationReportRequest.statusFromClient)) {
         return false;
      } else if (!Intrinsics.areEqual(this.softwareUpdateStatusFromBrc, otherInstallationReportRequest.softwareUpdateStatusFromBrc)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.bootloaderErrorStatesFromBrc, otherInstallationReportRequest.bootloaderErrorStatesFromBrc)
            ? false
            : Intrinsics.areEqual(this.bikeProfileBeforeUpdate, otherInstallationReportRequest.bikeProfileBeforeUpdate);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014\u00a8\u0006\u0015",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/InstallationReportRequest$Status;",
            "",
            "value",
            "",
            "(Ljava/lang/String;ILjava/lang/String;)V",
            "getValue",
            "()Ljava/lang/String;",
            "iNSTALLATIONUNKNOWN",
            "iNSTALLATIONSUCCESSFUL",
            "iNSTALLATIONERRORGENERAL",
            "iNSTALLATIONERRORNETWORK",
            "iNSTALLATIONERRORPRECONDITIONS",
            "tRANSFERFAILED",
            "iNSTALLATIONBRCFAILED",
            "iNSTALLATIONBDUFAILED",
            "iNSTALLATIONBHUFAILED",
            "iNSTALLATIONBASFAILED",
            "iNSTALLATIONBBP1FAILED",
            "iNSTALLATIONBBP2FAILED",
            "iNSTALLATIONBBP3FAILED",
            "iNSTALLATIONBCMFAILED",
            "bdp-obc-client"
      }
   )
   public enum Status {
      @Json(name = "INSTALLATION_UNKNOWN")
      iNSTALLATIONUNKNOWN("INSTALLATION_UNKNOWN"),
      @Json(name = "INSTALLATION_SUCCESSFUL")
      iNSTALLATIONSUCCESSFUL("INSTALLATION_SUCCESSFUL"),
      @Json(name = "INSTALLATION_ERROR_GENERAL")
      iNSTALLATIONERRORGENERAL("INSTALLATION_ERROR_GENERAL"),
      @Json(name = "INSTALLATION_ERROR_NETWORK")
      iNSTALLATIONERRORNETWORK("INSTALLATION_ERROR_NETWORK"),
      @Json(name = "INSTALLATION_ERROR_PRECONDITIONS")
      iNSTALLATIONERRORPRECONDITIONS("INSTALLATION_ERROR_PRECONDITIONS"),
      @Json(name = "TRANSFER_FAILED")
      tRANSFERFAILED("TRANSFER_FAILED"),
      @Json(name = "INSTALLATION_BRC_FAILED")
      iNSTALLATIONBRCFAILED("INSTALLATION_BRC_FAILED"),
      @Json(name = "INSTALLATION_BDU_FAILED")
      iNSTALLATIONBDUFAILED("INSTALLATION_BDU_FAILED"),
      @Json(name = "INSTALLATION_BHU_FAILED")
      iNSTALLATIONBHUFAILED("INSTALLATION_BHU_FAILED"),
      @Json(name = "INSTALLATION_BAS_FAILED")
      iNSTALLATIONBASFAILED("INSTALLATION_BAS_FAILED"),
      @Json(name = "INSTALLATION_BBP1_FAILED")
      iNSTALLATIONBBP1FAILED("INSTALLATION_BBP1_FAILED"),
      @Json(name = "INSTALLATION_BBP2_FAILED")
      iNSTALLATIONBBP2FAILED("INSTALLATION_BBP2_FAILED"),
      @Json(name = "INSTALLATION_BBP3_FAILED")
      iNSTALLATIONBBP3FAILED("INSTALLATION_BBP3_FAILED"),
      @Json(name = "INSTALLATION_BCM_FAILED")
      iNSTALLATIONBCMFAILED("INSTALLATION_BCM_FAILED");

      @NotNull
      private final String value;
      private static final InstallationReportRequest.Status[] $VALUES = $values();

      Status(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final InstallationReportRequest.Status[] $values() {
         return new InstallationReportRequest.Status[]{
            iNSTALLATIONUNKNOWN,
            iNSTALLATIONSUCCESSFUL,
            iNSTALLATIONERRORGENERAL,
            iNSTALLATIONERRORNETWORK,
            iNSTALLATIONERRORPRECONDITIONS,
            tRANSFERFAILED,
            iNSTALLATIONBRCFAILED,
            iNSTALLATIONBDUFAILED,
            iNSTALLATIONBHUFAILED,
            iNSTALLATIONBASFAILED,
            iNSTALLATIONBBP1FAILED,
            iNSTALLATIONBBP2FAILED,
            iNSTALLATIONBBP3FAILED,
            iNSTALLATIONBCMFAILED
         };
      }
   }
}
