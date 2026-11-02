package com.bosch.ebike.diagnostic.communication.obc.bes2.client.modelPackage;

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
   d1 = "\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0002&'BI\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0001\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0002\u0010\fJ\t\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0001H\u00c6\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\tH\u00c6\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u000bH\u00c6\u0003JM\u0010\u001e\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u000bH\u00c6\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\"\u001a\u00020#H\u00d6\u0001J\t\u0010$\u001a\u00020%H\u00d6\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0001\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017\u00a8\u0006(",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/InstallationReportApiRequest;",
         "",
         "status",
         "Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/InstallationReportApiRequest$Status;",
         "bikeProfileBeforeUpdate",
         "Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/UpdateSetJsonApiRequest;",
         "bikeProfileAfterUpdate",
         "statusFromClient",
         "errorCause",
         "Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/InstallationReportApiRequest$ErrorCause;",
         "failedCommand",
         "Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/InstallationReportApiRequestFailedCommand;",
         "(Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/InstallationReportApiRequest$Status;Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/UpdateSetJsonApiRequest;Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/UpdateSetJsonApiRequest;Ljava/lang/Object;Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/InstallationReportApiRequest$ErrorCause;Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/InstallationReportApiRequestFailedCommand;)V",
         "getBikeProfileAfterUpdate",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/UpdateSetJsonApiRequest;",
         "getBikeProfileBeforeUpdate",
         "getErrorCause",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/InstallationReportApiRequest$ErrorCause;",
         "getFailedCommand",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/InstallationReportApiRequestFailedCommand;",
         "getStatus",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/InstallationReportApiRequest$Status;",
         "getStatusFromClient",
         "()Ljava/lang/Object;",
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
         "",
         "ErrorCause",
         "Status",
         "bdp-obc-bes2-client"
   }
)
public final class InstallationReportApiRequest {
   @NotNull
   private final InstallationReportApiRequest.Status status;
   @NotNull
   private final UpdateSetJsonApiRequest bikeProfileBeforeUpdate;
   @Nullable
   private final UpdateSetJsonApiRequest bikeProfileAfterUpdate;
   @Nullable
   private final Object statusFromClient;
   @Nullable
   private final InstallationReportApiRequest.ErrorCause errorCause;
   @Nullable
   private final InstallationReportApiRequestFailedCommand failedCommand;

   public InstallationReportApiRequest(
      @Json(name = "status") @NotNull InstallationReportApiRequest.Status status,
      @Json(name = "bikeProfileBeforeUpdate") @NotNull UpdateSetJsonApiRequest bikeProfileBeforeUpdate,
      @Json(name = "bikeProfileAfterUpdate") @Nullable UpdateSetJsonApiRequest bikeProfileAfterUpdate,
      @Json(name = "statusFromClient") @Nullable Object statusFromClient,
      @Json(name = "errorCause") @Nullable InstallationReportApiRequest.ErrorCause errorCause,
      @Json(name = "failedCommand") @Nullable InstallationReportApiRequestFailedCommand failedCommand
   ) {
      super();
      Intrinsics.checkNotNullParameter(status, "status");
      Intrinsics.checkNotNullParameter(bikeProfileBeforeUpdate, "bikeProfileBeforeUpdate");
      this.status = status;
      this.bikeProfileBeforeUpdate = bikeProfileBeforeUpdate;
      this.bikeProfileAfterUpdate = bikeProfileAfterUpdate;
      this.statusFromClient = statusFromClient;
      this.errorCause = errorCause;
      this.failedCommand = failedCommand;
   }

   public InstallationReportApiRequest(
      InstallationReportApiRequest.Status status,
      UpdateSetJsonApiRequest bikeProfileBeforeUpdate,
      UpdateSetJsonApiRequest bikeProfileAfterUpdate,
      Object statusFromClient,
      InstallationReportApiRequest.ErrorCause errorCause,
      InstallationReportApiRequestFailedCommand failedCommand,
      int mask,
      DefaultConstructorMarker marker
   ) {
      this(status, bikeProfileBeforeUpdate, ((mask & 4) != 0 ? null : bikeProfileAfterUpdate), ((mask & 8) != 0 ? null : statusFromClient), ((mask & 16) != 0 ? null : errorCause), ((mask & 32) != 0 ? null : failedCommand));
   }

   @NotNull
   public final InstallationReportApiRequest.Status getStatus() {
      return this.status;
   }

   @NotNull
   public final UpdateSetJsonApiRequest getBikeProfileBeforeUpdate() {
      return this.bikeProfileBeforeUpdate;
   }

   @Nullable
   public final UpdateSetJsonApiRequest getBikeProfileAfterUpdate() {
      return this.bikeProfileAfterUpdate;
   }

   @Nullable
   public final Object getStatusFromClient() {
      return this.statusFromClient;
   }

   @Nullable
   public final InstallationReportApiRequest.ErrorCause getErrorCause() {
      return this.errorCause;
   }

   @Nullable
   public final InstallationReportApiRequestFailedCommand getFailedCommand() {
      return this.failedCommand;
   }

   @NotNull
   public final InstallationReportApiRequest.Status component1() {
      return this.status;
   }

   @NotNull
   public final UpdateSetJsonApiRequest component2() {
      return this.bikeProfileBeforeUpdate;
   }

   @Nullable
   public final UpdateSetJsonApiRequest component3() {
      return this.bikeProfileAfterUpdate;
   }

   @Nullable
   public final Object component4() {
      return this.statusFromClient;
   }

   @Nullable
   public final InstallationReportApiRequest.ErrorCause component5() {
      return this.errorCause;
   }

   @Nullable
   public final InstallationReportApiRequestFailedCommand component6() {
      return this.failedCommand;
   }

   @NotNull
   public final InstallationReportApiRequest copy(
      @Json(name = "status") @NotNull InstallationReportApiRequest.Status status,
      @Json(name = "bikeProfileBeforeUpdate") @NotNull UpdateSetJsonApiRequest bikeProfileBeforeUpdate,
      @Json(name = "bikeProfileAfterUpdate") @Nullable UpdateSetJsonApiRequest bikeProfileAfterUpdate,
      @Json(name = "statusFromClient") @Nullable Object statusFromClient,
      @Json(name = "errorCause") @Nullable InstallationReportApiRequest.ErrorCause errorCause,
      @Json(name = "failedCommand") @Nullable InstallationReportApiRequestFailedCommand failedCommand
   ) {
      Intrinsics.checkNotNullParameter(status, "status");
      Intrinsics.checkNotNullParameter(bikeProfileBeforeUpdate, "bikeProfileBeforeUpdate");
      return new InstallationReportApiRequest(status, bikeProfileBeforeUpdate, bikeProfileAfterUpdate, statusFromClient, errorCause, failedCommand);
   }

   public static InstallationReportApiRequest copy$default(
      InstallationReportApiRequest self,
      InstallationReportApiRequest.Status status,
      UpdateSetJsonApiRequest bikeProfileBeforeUpdate,
      UpdateSetJsonApiRequest bikeProfileAfterUpdate,
      Object statusFromClient,
      InstallationReportApiRequest.ErrorCause errorCause,
      InstallationReportApiRequestFailedCommand failedCommand,
      int mask,
      Object marker
   ) {
      if ((mask & 1) != 0) {
         status = self.status;
      }

      if ((mask & 2) != 0) {
         bikeProfileBeforeUpdate = self.bikeProfileBeforeUpdate;
      }

      if ((mask & 4) != 0) {
         bikeProfileAfterUpdate = self.bikeProfileAfterUpdate;
      }

      if ((mask & 8) != 0) {
         statusFromClient = self.statusFromClient;
      }

      if ((mask & 16) != 0) {
         errorCause = self.errorCause;
      }

      if ((mask & 32) != 0) {
         failedCommand = self.failedCommand;
      }

      return self.copy(status, bikeProfileBeforeUpdate, bikeProfileAfterUpdate, statusFromClient, errorCause, failedCommand);
   }

   @NotNull
   @Override
   public String toString() {
      return "InstallationReportApiRequest(status="
         + this.status
         + ", bikeProfileBeforeUpdate="
         + this.bikeProfileBeforeUpdate
         + ", bikeProfileAfterUpdate="
         + this.bikeProfileAfterUpdate
         + ", statusFromClient="
         + this.statusFromClient
         + ", errorCause="
         + this.errorCause
         + ", failedCommand="
         + this.failedCommand
         + ')';
   }

   @Override
   public int hashCode() {
      int result = this.status.hashCode();
      result = result * 31 + this.bikeProfileBeforeUpdate.hashCode();
      result = result * 31 + (this.bikeProfileAfterUpdate == null ? 0 : this.bikeProfileAfterUpdate.hashCode());
      result = result * 31 + (this.statusFromClient == null ? 0 : this.statusFromClient.hashCode());
      result = result * 31 + (this.errorCause == null ? 0 : this.errorCause.hashCode());
      return result * 31 + (this.failedCommand == null ? 0 : this.failedCommand.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof InstallationReportApiRequest)) {
         return false;
      } else {
         InstallationReportApiRequest otherModel = (InstallationReportApiRequest)other;
         if (this.status != otherModel.status) {
            return false;
         } else if (!Intrinsics.areEqual(this.bikeProfileBeforeUpdate, otherModel.bikeProfileBeforeUpdate)) {
            return false;
         } else if (!Intrinsics.areEqual(this.bikeProfileAfterUpdate, otherModel.bikeProfileAfterUpdate)) {
            return false;
         } else if (!Intrinsics.areEqual(this.statusFromClient, otherModel.statusFromClient)) {
            return false;
         } else {
            return this.errorCause != otherModel.errorCause ? false : Intrinsics.areEqual(this.failedCommand, otherModel.failedCommand);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t\u00a8\u0006\n",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/InstallationReportApiRequest$ErrorCause;",
            "",
            "value",
            "",
            "(Ljava/lang/String;ILjava/lang/String;)V",
            "getValue",
            "()Ljava/lang/String;",
            "bIKEDISCONNECTED",
            "cOMPONENTDISCONNECTED",
            "bUIREMOVEDFROMSOCKET",
            "bdp-obc-bes2-client"
      }
   )
   public enum ErrorCause {
      @Json(name = "BIKE_DISCONNECTED")
      bIKEDISCONNECTED("BIKE_DISCONNECTED"),
      @Json(name = "COMPONENT_DISCONNECTED")
      cOMPONENTDISCONNECTED("COMPONENT_DISCONNECTED"),
      @Json(name = "BUI_REMOVED_FROM_SOCKET")
      bUIREMOVEDFROMSOCKET("BUI_REMOVED_FROM_SOCKET");

      @NotNull
      private final String value;
      private static final InstallationReportApiRequest.ErrorCause[] $VALUES = $values();

      ErrorCause(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final InstallationReportApiRequest.ErrorCause[] $values() {
         return new InstallationReportApiRequest.ErrorCause[]{bIKEDISCONNECTED, cOMPONENTDISCONNECTED, bUIREMOVEDFROMSOCKET};
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010\u00a8\u0006\u0011",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/InstallationReportApiRequest$Status;",
            "",
            "value",
            "",
            "(Ljava/lang/String;ILjava/lang/String;)V",
            "getValue",
            "()Ljava/lang/String;",
            "uNKNOWN",
            "sUCCESSFUL",
            "eRRORGENERAL",
            "eRRORNETWORK",
            "eRRORPRECONDITIONS",
            "bDUFAILED",
            "bUIFAILED",
            "bASFAILED",
            "bBP1FAILED",
            "bBP2FAILED",
            "bdp-obc-bes2-client"
      }
   )
   public enum Status {
      @Json(name = "INSTALLATION_UNKNOWN")
      uNKNOWN("INSTALLATION_UNKNOWN"),
      @Json(name = "INSTALLATION_SUCCESSFUL")
      sUCCESSFUL("INSTALLATION_SUCCESSFUL"),
      @Json(name = "INSTALLATION_ERROR_GENERAL")
      eRRORGENERAL("INSTALLATION_ERROR_GENERAL"),
      @Json(name = "INSTALLATION_ERROR_NETWORK")
      eRRORNETWORK("INSTALLATION_ERROR_NETWORK"),
      @Json(name = "INSTALLATION_ERROR_PRECONDITIONS")
      eRRORPRECONDITIONS("INSTALLATION_ERROR_PRECONDITIONS"),
      @Json(name = "INSTALLATION_BDU_FAILED")
      bDUFAILED("INSTALLATION_BDU_FAILED"),
      @Json(name = "INSTALLATION_BUI_FAILED")
      bUIFAILED("INSTALLATION_BUI_FAILED"),
      @Json(name = "INSTALLATION_BAS_FAILED")
      bASFAILED("INSTALLATION_BAS_FAILED"),
      @Json(name = "INSTALLATION_BBP1_FAILED")
      bBP1FAILED("INSTALLATION_BBP1_FAILED"),
      @Json(name = "INSTALLATION_BBP2_FAILED")
      bBP2FAILED("INSTALLATION_BBP2_FAILED");

      @NotNull
      private final String value;
      private static final InstallationReportApiRequest.Status[] $VALUES = $values();

      Status(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final InstallationReportApiRequest.Status[] $values() {
         return new InstallationReportApiRequest.Status[]{
            uNKNOWN, sUCCESSFUL, eRRORGENERAL, eRRORNETWORK, eRRORPRECONDITIONS, bDUFAILED, bUIFAILED, bASFAILED, bBP1FAILED, bBP2FAILED
         };
      }
   }
}
