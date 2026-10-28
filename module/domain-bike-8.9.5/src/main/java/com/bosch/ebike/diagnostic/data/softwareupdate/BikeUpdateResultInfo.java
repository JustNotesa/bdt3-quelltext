package com.bosch.ebike.diagnostic.data.softwareupdate;

import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.InstallationReportRequest.Status;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\fJ\t\u0010\u0012\u001a\u00020\u0007H\u00c6\u0003J0\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u00c6\u0001\u00a2\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0017\u001a\u00020\u0018H\u00d6\u0001J\t\u0010\u0019\u001a\u00020\u001aH\u00d6\u0001R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f\u00a8\u0006\u001b",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/data/softwareupdate/BikeUpdateResultInfo;",
         "",
         "status",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/InstallationReportRequest$Status;",
         "odometer",
         "",
         "forcedUpdate",
         "",
         "(Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/InstallationReportRequest$Status;Ljava/lang/Long;Z)V",
         "getForcedUpdate",
         "()Z",
         "getOdometer",
         "()Ljava/lang/Long;",
         "Ljava/lang/Long;",
         "getStatus",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/InstallationReportRequest$Status;",
         "component1",
         "component2",
         "component3",
         "copy",
         "(Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/InstallationReportRequest$Status;Ljava/lang/Long;Z)Lcom/bosch/ebike/diagnostic/data/softwareupdate/BikeUpdateResultInfo;",
         "equals",
         "other",
         "hashCode",
         "",
         "toString",
         "",
         "domain-bike"
   }
)
public final class BikeUpdateResultInfo {
   @Nullable
   private final Status status;
   @Nullable
   private final Long odometer;
   private final boolean forcedUpdate;

   public BikeUpdateResultInfo(@Nullable Status status, @Nullable Long odometer, boolean forcedUpdate) {
      this.status = status;
      this.odometer = odometer;
      this.forcedUpdate = forcedUpdate;
   }

   @Nullable
   public final Status getStatus() {
      return this.status;
   }

   @Nullable
   public final Long getOdometer() {
      return this.odometer;
   }

   public final boolean getForcedUpdate() {
      return this.forcedUpdate;
   }

   @Nullable
   public final Status component1() {
      return this.status;
   }

   @Nullable
   public final Long component2() {
      return this.odometer;
   }

   public final boolean component3() {
      return this.forcedUpdate;
   }

   @NotNull
   public final BikeUpdateResultInfo copy(@Nullable Status status, @Nullable Long odometer, boolean forcedUpdate) {
      return new BikeUpdateResultInfo(status, odometer, forcedUpdate);
   }

   public static BikeUpdateResultInfo copy$default(BikeUpdateResultInfo var0, Status var1, Long var2, boolean var3, int var4, Object var5) {
      if ((var4 & 1) != 0) {
         var1 = var0.status;
      }

      if ((var4 & 2) != 0) {
         var2 = var0.odometer;
      }

      if ((var4 & 4) != 0) {
         var3 = var0.forcedUpdate;
      }

      return var0.copy(var1, var2, var3);
   }

   @NotNull
   @Override
   public String toString() {
      return "BikeUpdateResultInfo(status=" + this.status + ", odometer=" + this.odometer + ", forcedUpdate=" + this.forcedUpdate + ")";
   }

   @Override
   public int hashCode() {
      int result = this.status == null ? 0 : this.status.hashCode();
      result = result * 31 + (this.odometer == null ? 0 : this.odometer.hashCode());
      int var10000 = result * 31;
      byte var10001 = (byte)(this.forcedUpdate ? 1 : 0);
      if (this.forcedUpdate) {
         var10001 = 1;
      }

      return var10000 + var10001;
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof BikeUpdateResultInfo var2)) {
         return false;
      } else if (this.status != var2.status) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.odometer, var2.odometer) ? false : this.forcedUpdate == var2.forcedUpdate;
      }
   }
}
