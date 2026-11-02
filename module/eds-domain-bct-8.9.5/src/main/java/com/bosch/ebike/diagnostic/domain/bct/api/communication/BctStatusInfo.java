package com.bosch.ebike.diagnostic.domain.bct.api.communication;

import com.bosch.ebike.diagnostic.domain.bct.api.adapter.BctProtocolError;
import com.bosch.ebike.diagnostic.domain.bct.api.status.BctGeneralStatus;
import com.bosch.ebike.diagnostic.domain.bct.api.status.BctOperationStatus;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u0000  2\u00020\u0001:\u0001 B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0007H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\tH\u00c6\u0003J1\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tH\u00c6\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001b\u001a\u00020\u001cH\u00d6\u0001J\t\u0010\u001d\u001a\u00020\tH\u00d6\u0001J\u000e\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\tR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012\u00a8\u0006!",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/communication/BctStatusInfo;",
         "",
         "generalStatus",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/status/BctGeneralStatus;",
         "operationStatus",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/status/BctOperationStatus;",
         "bctProtocolError",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/adapter/BctProtocolError;",
         "optionalErrorText",
         "",
         "(Lcom/bosch/ebike/diagnostic/domain/bct/api/status/BctGeneralStatus;Lcom/bosch/ebike/diagnostic/domain/bct/api/status/BctOperationStatus;Lcom/bosch/ebike/diagnostic/domain/bct/api/adapter/BctProtocolError;Ljava/lang/String;)V",
         "getBctProtocolError",
         "()Lcom/bosch/ebike/diagnostic/domain/bct/api/adapter/BctProtocolError;",
         "getGeneralStatus",
         "()Lcom/bosch/ebike/diagnostic/domain/bct/api/status/BctGeneralStatus;",
         "getOperationStatus",
         "()Lcom/bosch/ebike/diagnostic/domain/bct/api/status/BctOperationStatus;",
         "getOptionalErrorText",
         "()Ljava/lang/String;",
         "component1",
         "component2",
         "component3",
         "component4",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "withErrorText",
         "message",
         "Companion",
         "eds-domain-bct"
   }
)
public final class BctStatusInfo {
   @NotNull
   public static final BctStatusInfo.Companion Companion = new BctStatusInfo.Companion(null);
   @NotNull
   private final BctGeneralStatus generalStatus;
   @NotNull
   private final BctOperationStatus operationStatus;
   @NotNull
   private final BctProtocolError bctProtocolError;
   @NotNull
   private final String optionalErrorText;
   @NotNull
   private static final BctStatusInfo NOT_CONNECTED_STATUS_INFO = new BctStatusInfo(
      BctGeneralStatus.UNKNOWN_HW_STATUS, BctOperationStatus.BCT_NOT_CONNECTED, BctProtocolError.NO_FAULT, null, 8, null
   );

   public BctStatusInfo(
      @NotNull BctGeneralStatus generalStatus,
      @NotNull BctOperationStatus operationStatus,
      @NotNull BctProtocolError bctProtocolError,
      @NotNull String optionalErrorText
   ) {
      super();
      Intrinsics.checkNotNullParameter(generalStatus, "generalStatus");
      Intrinsics.checkNotNullParameter(operationStatus, "operationStatus");
      Intrinsics.checkNotNullParameter(bctProtocolError, "bctProtocolError");
      Intrinsics.checkNotNullParameter(optionalErrorText, "optionalErrorText");
      this.generalStatus = generalStatus;
      this.operationStatus = operationStatus;
      this.bctProtocolError = bctProtocolError;
      this.optionalErrorText = optionalErrorText;
   }

   public BctStatusInfo(BctGeneralStatus generalStatus, BctOperationStatus operationStatus, BctProtocolError bctProtocolError, String optionalErrorText, int mask, DefaultConstructorMarker marker) {
      this(generalStatus, operationStatus, bctProtocolError, ((mask & 8) != 0 ? "" : optionalErrorText));
   }

   @NotNull
   public final BctGeneralStatus getGeneralStatus() {
      return this.generalStatus;
   }

   @NotNull
   public final BctOperationStatus getOperationStatus() {
      return this.operationStatus;
   }

   @NotNull
   public final BctProtocolError getBctProtocolError() {
      return this.bctProtocolError;
   }

   @NotNull
   public final String getOptionalErrorText() {
      return this.optionalErrorText;
   }

   @NotNull
   public final BctStatusInfo withErrorText(@NotNull String message) {
      Intrinsics.checkNotNullParameter(message, "message");
      return new BctStatusInfo(this.generalStatus, this.operationStatus, this.bctProtocolError, message);
   }

   @NotNull
   public final BctGeneralStatus component1() {
      return this.generalStatus;
   }

   @NotNull
   public final BctOperationStatus component2() {
      return this.operationStatus;
   }

   @NotNull
   public final BctProtocolError component3() {
      return this.bctProtocolError;
   }

   @NotNull
   public final String component4() {
      return this.optionalErrorText;
   }

   @NotNull
   public final BctStatusInfo copy(
      @NotNull BctGeneralStatus generalStatus,
      @NotNull BctOperationStatus operationStatus,
      @NotNull BctProtocolError bctProtocolError,
      @NotNull String optionalErrorText
   ) {
      Intrinsics.checkNotNullParameter(generalStatus, "generalStatus");
      Intrinsics.checkNotNullParameter(operationStatus, "operationStatus");
      Intrinsics.checkNotNullParameter(bctProtocolError, "bctProtocolError");
      Intrinsics.checkNotNullParameter(optionalErrorText, "optionalErrorText");
      return new BctStatusInfo(generalStatus, operationStatus, bctProtocolError, optionalErrorText);
   }

   public static BctStatusInfo copy$default(
      BctStatusInfo this$0, BctGeneralStatus generalStatus, BctOperationStatus operationStatus, BctProtocolError bctProtocolError, String optionalErrorText, int mask, Object marker
   ) {
      if ((mask & 1) != 0) {
         generalStatus = this$0.generalStatus;
      }

      if ((mask & 2) != 0) {
         operationStatus = this$0.operationStatus;
      }

      if ((mask & 4) != 0) {
         bctProtocolError = this$0.bctProtocolError;
      }

      if ((mask & 8) != 0) {
         optionalErrorText = this$0.optionalErrorText;
      }

      return this$0.copy(generalStatus, operationStatus, bctProtocolError, optionalErrorText);
   }

   @NotNull
   @Override
   public String toString() {
      return "BctStatusInfo(generalStatus="
         + this.generalStatus
         + ", operationStatus="
         + this.operationStatus
         + ", bctProtocolError="
         + this.bctProtocolError
         + ", optionalErrorText="
         + this.optionalErrorText
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.generalStatus.hashCode();
      result = result * 31 + this.operationStatus.hashCode();
      result = result * 31 + this.bctProtocolError.hashCode();
      return result * 31 + this.optionalErrorText.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof BctStatusInfo otherBctStatusInfo)) {
         return false;
      } else if (this.generalStatus != otherBctStatusInfo.generalStatus) {
         return false;
      } else if (this.operationStatus != otherBctStatusInfo.operationStatus) {
         return false;
      } else {
         return this.bctProtocolError != otherBctStatusInfo.bctProtocolError ? false : Intrinsics.areEqual(this.optionalErrorText, otherBctStatusInfo.optionalErrorText);
      }
   }

   public static final BctStatusInfo access$getNOT_CONNECTED_STATUS_INFO$cp() {
      return NOT_CONNECTED_STATUS_INFO;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/domain/bct/api/communication/BctStatusInfo$Companion;",
            "",
            "()V",
            "NOT_CONNECTED_STATUS_INFO",
            "Lcom/bosch/ebike/diagnostic/domain/bct/api/communication/BctStatusInfo;",
            "getNOT_CONNECTED_STATUS_INFO",
            "()Lcom/bosch/ebike/diagnostic/domain/bct/api/communication/BctStatusInfo;",
            "eds-domain-bct"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final BctStatusInfo getNOT_CONNECTED_STATUS_INFO() {
         return BctStatusInfo.access$getNOT_CONNECTED_STATUS_INFO$cp();
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
}
