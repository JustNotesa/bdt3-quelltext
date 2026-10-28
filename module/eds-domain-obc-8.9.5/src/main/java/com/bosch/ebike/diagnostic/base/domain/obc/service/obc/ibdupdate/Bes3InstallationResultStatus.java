package com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Bes3IbdUpdateInstallationResultStatus;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IbdUpdateReleaseSetBes3;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.bikeupdate.Bes3BikeUpdateProgress;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\tH\u00c6\u0003J5\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tH\u00c6\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001b\u001a\u00020\u001cH\u00d6\u0001J\t\u0010\u001d\u001a\u00020\u0007H\u00d6\u0001R\u0013\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012\u00a8\u0006\u001e",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/ibdupdate/Bes3InstallationResultStatus;",
         "",
         "updateSet",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IbdUpdateReleaseSetBes3;",
         "status",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Bes3IbdUpdateInstallationResultStatus;",
         "message",
         "",
         "brcStatus",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/bikeupdate/Bes3BikeUpdateProgress;",
         "(Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IbdUpdateReleaseSetBes3;Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Bes3IbdUpdateInstallationResultStatus;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/bikeupdate/Bes3BikeUpdateProgress;)V",
         "getBrcStatus",
         "()Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/bikeupdate/Bes3BikeUpdateProgress;",
         "getMessage",
         "()Ljava/lang/String;",
         "getStatus",
         "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Bes3IbdUpdateInstallationResultStatus;",
         "getUpdateSet",
         "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IbdUpdateReleaseSetBes3;",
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
         "eds-domain-obc"
   }
)
public final class Bes3InstallationResultStatus {
   @NotNull
   private final IbdUpdateReleaseSetBes3 updateSet;
   @NotNull
   private final Bes3IbdUpdateInstallationResultStatus status;
   @Nullable
   private final String message;
   @Nullable
   private final Bes3BikeUpdateProgress brcStatus;

   public Bes3InstallationResultStatus(
      @NotNull IbdUpdateReleaseSetBes3 updateSet,
      @NotNull Bes3IbdUpdateInstallationResultStatus status,
      @Nullable String message,
      @Nullable Bes3BikeUpdateProgress brcStatus
   ) {
      super();
      Intrinsics.checkNotNullParameter(updateSet, "updateSet");
      Intrinsics.checkNotNullParameter(status, "status");
      this.updateSet = updateSet;
      this.status = status;
      this.message = message;
      this.brcStatus = brcStatus;
   }

   @NotNull
   public final IbdUpdateReleaseSetBes3 getUpdateSet() {
      return this.updateSet;
   }

   @NotNull
   public final Bes3IbdUpdateInstallationResultStatus getStatus() {
      return this.status;
   }

   @Nullable
   public final String getMessage() {
      return this.message;
   }

   @Nullable
   public final Bes3BikeUpdateProgress getBrcStatus() {
      return this.brcStatus;
   }

   @NotNull
   public final IbdUpdateReleaseSetBes3 component1() {
      return this.updateSet;
   }

   @NotNull
   public final Bes3IbdUpdateInstallationResultStatus component2() {
      return this.status;
   }

   @Nullable
   public final String component3() {
      return this.message;
   }

   @Nullable
   public final Bes3BikeUpdateProgress component4() {
      return this.brcStatus;
   }

   @NotNull
   public final Bes3InstallationResultStatus copy(
      @NotNull IbdUpdateReleaseSetBes3 updateSet,
      @NotNull Bes3IbdUpdateInstallationResultStatus status,
      @Nullable String message,
      @Nullable Bes3BikeUpdateProgress brcStatus
   ) {
      Intrinsics.checkNotNullParameter(updateSet, "updateSet");
      Intrinsics.checkNotNullParameter(status, "status");
      return new Bes3InstallationResultStatus(updateSet, status, message, brcStatus);
   }

   public static Bes3InstallationResultStatus copy$default(
      Bes3InstallationResultStatus var0,
      IbdUpdateReleaseSetBes3 var1,
      Bes3IbdUpdateInstallationResultStatus var2,
      String var3,
      Bes3BikeUpdateProgress var4,
      int var5,
      Object var6
   ) {
      if ((var5 & 1) != 0) {
         var1 = var0.updateSet;
      }

      if ((var5 & 2) != 0) {
         var2 = var0.status;
      }

      if ((var5 & 4) != 0) {
         var3 = var0.message;
      }

      if ((var5 & 8) != 0) {
         var4 = var0.brcStatus;
      }

      return var0.copy(var1, var2, var3, var4);
   }

   @NotNull
   @Override
   public String toString() {
      return "Bes3InstallationResultStatus(updateSet="
         + this.updateSet
         + ", status="
         + this.status
         + ", message="
         + this.message
         + ", brcStatus="
         + this.brcStatus
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.updateSet.hashCode();
      result = result * 31 + this.status.hashCode();
      result = result * 31 + (this.message == null ? 0 : this.message.hashCode());
      return result * 31 + (this.brcStatus == null ? 0 : this.brcStatus.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof Bes3InstallationResultStatus var2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.updateSet, var2.updateSet)) {
         return false;
      } else if (this.status != var2.status) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.message, var2.message) ? false : Intrinsics.areEqual(this.brcStatus, var2.brcStatus);
      }
   }
}
