package com.bosch.ebike.diagnostic.domain.bct.api.communication;

import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0011",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/communication/BctError;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "status",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/communication/BctStatusInfo;",
         "(Lcom/bosch/ebike/diagnostic/domain/bct/api/communication/BctStatusInfo;)V",
         "getStatus",
         "()Lcom/bosch/ebike/diagnostic/domain/bct/api/communication/BctStatusInfo;",
         "component1",
         "copy",
         "equals",
         "",
         "other",
         "",
         "hashCode",
         "",
         "toString",
         "",
         "eds-domain-bct"
   }
)
public final class BctError extends ErrorResult {
   @NotNull
   private final BctStatusInfo status;

   public BctError(@NotNull BctStatusInfo status) {
      super();
      Intrinsics.checkNotNullParameter(status, "status");
      this.status = status;
   }

   @NotNull
   public final BctStatusInfo getStatus() {
      return this.status;
   }

   @NotNull
   public final BctStatusInfo component1() {
      return this.status;
   }

   @NotNull
   public final BctError copy(@NotNull BctStatusInfo status) {
      Intrinsics.checkNotNullParameter(status, "status");
      return new BctError(status);
   }

   public static BctError copy$default(BctError this$0, BctStatusInfo status, int mask, Object marker) {
      if ((mask & 1) != 0) {
         status = this$0.status;
      }

      return this$0.copy(status);
   }

   @NotNull
   @Override
   public String toString() {
      return "BctError(status=" + this.status + ")";
   }

   @Override
   public int hashCode() {
      return this.status.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else {
         return !(other instanceof BctError otherBctError) ? false : Intrinsics.areEqual(this.status, otherBctError.status);
      }
   }
}
