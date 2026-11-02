package com.bosch.ebike.diagnostic.communication.bct.bes3.error;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0007H\u00c6\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u00c6\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001J\t\u0010\u0018\u001a\u00020\u0019H\u00d6\u0001R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u001a",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/bct/bes3/error/Bes3BctStatus;",
         "",
         "generalStatus",
         "Lcom/bosch/ebike/diagnostic/communication/bct/bes3/error/Bes3BctGeneralStatus;",
         "operationStatus",
         "Lcom/bosch/ebike/diagnostic/communication/bct/bes3/error/Bes3BctOperationStatus;",
         "bctError",
         "Lcom/bosch/ebike/diagnostic/communication/bct/bes3/error/Bes3BctError;",
         "(Lcom/bosch/ebike/diagnostic/communication/bct/bes3/error/Bes3BctGeneralStatus;Lcom/bosch/ebike/diagnostic/communication/bct/bes3/error/Bes3BctOperationStatus;Lcom/bosch/ebike/diagnostic/communication/bct/bes3/error/Bes3BctError;)V",
         "getBctError",
         "()Lcom/bosch/ebike/diagnostic/communication/bct/bes3/error/Bes3BctError;",
         "getGeneralStatus",
         "()Lcom/bosch/ebike/diagnostic/communication/bct/bes3/error/Bes3BctGeneralStatus;",
         "getOperationStatus",
         "()Lcom/bosch/ebike/diagnostic/communication/bct/bes3/error/Bes3BctOperationStatus;",
         "component1",
         "component2",
         "component3",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "",
         "eds-communication-bct"
   }
)
public final class Bes3BctStatus {
   @NotNull
   private final Bes3BctGeneralStatus generalStatus;
   @NotNull
   private final Bes3BctOperationStatus operationStatus;
   @NotNull
   private final Bes3BctError bctError;

   public Bes3BctStatus(@NotNull Bes3BctGeneralStatus generalStatus, @NotNull Bes3BctOperationStatus operationStatus, @NotNull Bes3BctError bctError) {
      super();
      Intrinsics.checkNotNullParameter(generalStatus, "generalStatus");
      Intrinsics.checkNotNullParameter(operationStatus, "operationStatus");
      Intrinsics.checkNotNullParameter(bctError, "bctError");
      this.generalStatus = generalStatus;
      this.operationStatus = operationStatus;
      this.bctError = bctError;
   }

   @NotNull
   public final Bes3BctGeneralStatus getGeneralStatus() {
      return this.generalStatus;
   }

   @NotNull
   public final Bes3BctOperationStatus getOperationStatus() {
      return this.operationStatus;
   }

   @NotNull
   public final Bes3BctError getBctError() {
      return this.bctError;
   }

   @NotNull
   public final Bes3BctGeneralStatus component1() {
      return this.generalStatus;
   }

   @NotNull
   public final Bes3BctOperationStatus component2() {
      return this.operationStatus;
   }

   @NotNull
   public final Bes3BctError component3() {
      return this.bctError;
   }

   @NotNull
   public final Bes3BctStatus copy(@NotNull Bes3BctGeneralStatus generalStatus, @NotNull Bes3BctOperationStatus operationStatus, @NotNull Bes3BctError bctError) {
      Intrinsics.checkNotNullParameter(generalStatus, "generalStatus");
      Intrinsics.checkNotNullParameter(operationStatus, "operationStatus");
      Intrinsics.checkNotNullParameter(bctError, "bctError");
      return new Bes3BctStatus(generalStatus, operationStatus, bctError);
   }

   public static Bes3BctStatus copy$default(
      Bes3BctStatus this$0, Bes3BctGeneralStatus generalStatus, Bes3BctOperationStatus operationStatus, Bes3BctError bctError, int mask, Object marker
   ) {
      if ((mask & 1) != 0) {
         generalStatus = this$0.generalStatus;
      }

      if ((mask & 2) != 0) {
         operationStatus = this$0.operationStatus;
      }

      if ((mask & 4) != 0) {
         bctError = this$0.bctError;
      }

      return this$0.copy(generalStatus, operationStatus, bctError);
   }

   @NotNull
   @Override
   public String toString() {
      return "Bes3BctStatus(generalStatus=" + this.generalStatus + ", operationStatus=" + this.operationStatus + ", bctError=" + this.bctError + ")";
   }

   @Override
   public int hashCode() {
      int result = this.generalStatus.hashCode();
      result = result * 31 + this.operationStatus.hashCode();
      return result * 31 + this.bctError.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof Bes3BctStatus otherBes3BctStatus)) {
         return false;
      } else if (this.generalStatus != otherBes3BctStatus.generalStatus) {
         return false;
      } else {
         return this.operationStatus != otherBes3BctStatus.operationStatus ? false : this.bctError == otherBes3BctStatus.bctError;
      }
   }
}
