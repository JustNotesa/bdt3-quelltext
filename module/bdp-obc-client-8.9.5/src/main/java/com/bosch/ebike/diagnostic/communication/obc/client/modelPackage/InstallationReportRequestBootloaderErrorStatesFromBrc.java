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
   d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BY\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\nJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J]\u0010\u001a\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001e\u001a\u00020\u001fH\u00d6\u0001J\t\u0010 \u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f\u00a8\u0006!",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/InstallationReportRequestBootloaderErrorStatesFromBrc;",
         "",
         "antiLockBrakeSystem",
         "",
         "batteryPack1",
         "batteryPack2",
         "connectModule",
         "driveUnit",
         "headUnit",
         "remoteControl",
         "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V",
         "getAntiLockBrakeSystem",
         "()Ljava/lang/String;",
         "getBatteryPack1",
         "getBatteryPack2",
         "getConnectModule",
         "getDriveUnit",
         "getHeadUnit",
         "getRemoteControl",
         "component1",
         "component2",
         "component3",
         "component4",
         "component5",
         "component6",
         "component7",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "bdp-obc-client"
   }
)
public final class InstallationReportRequestBootloaderErrorStatesFromBrc {
   @Nullable
   private final String antiLockBrakeSystem;
   @Nullable
   private final String batteryPack1;
   @Nullable
   private final String batteryPack2;
   @Nullable
   private final String connectModule;
   @Nullable
   private final String driveUnit;
   @Nullable
   private final String headUnit;
   @Nullable
   private final String remoteControl;

   public InstallationReportRequestBootloaderErrorStatesFromBrc(
      @Json(name = "antiLockBrakeSystem") @Nullable String antiLockBrakeSystem,
      @Json(name = "batteryPack1") @Nullable String batteryPack1,
      @Json(name = "batteryPack2") @Nullable String batteryPack2,
      @Json(name = "connectModule") @Nullable String connectModule,
      @Json(name = "driveUnit") @Nullable String driveUnit,
      @Json(name = "headUnit") @Nullable String headUnit,
      @Json(name = "remoteControl") @Nullable String remoteControl
   ) {
      this.antiLockBrakeSystem = antiLockBrakeSystem;
      this.batteryPack1 = batteryPack1;
      this.batteryPack2 = batteryPack2;
      this.connectModule = connectModule;
      this.driveUnit = driveUnit;
      this.headUnit = headUnit;
      this.remoteControl = remoteControl;
   }

   public InstallationReportRequestBootloaderErrorStatesFromBrc(
      String var1, String var2, String var3, String var4, String var5, String var6, String var7, int var8, DefaultConstructorMarker var9
   ) {
      if ((var8 & 1) != 0) {
         var1 = null;
      }

      if ((var8 & 2) != 0) {
         var2 = null;
      }

      if ((var8 & 4) != 0) {
         var3 = null;
      }

      if ((var8 & 8) != 0) {
         var4 = null;
      }

      if ((var8 & 16) != 0) {
         var5 = null;
      }

      if ((var8 & 32) != 0) {
         var6 = null;
      }

      if ((var8 & 64) != 0) {
         var7 = null;
      }

      this(var1, var2, var3, var4, var5, var6, var7);
   }

   @Nullable
   public final String getAntiLockBrakeSystem() {
      return this.antiLockBrakeSystem;
   }

   @Nullable
   public final String getBatteryPack1() {
      return this.batteryPack1;
   }

   @Nullable
   public final String getBatteryPack2() {
      return this.batteryPack2;
   }

   @Nullable
   public final String getConnectModule() {
      return this.connectModule;
   }

   @Nullable
   public final String getDriveUnit() {
      return this.driveUnit;
   }

   @Nullable
   public final String getHeadUnit() {
      return this.headUnit;
   }

   @Nullable
   public final String getRemoteControl() {
      return this.remoteControl;
   }

   @Nullable
   public final String component1() {
      return this.antiLockBrakeSystem;
   }

   @Nullable
   public final String component2() {
      return this.batteryPack1;
   }

   @Nullable
   public final String component3() {
      return this.batteryPack2;
   }

   @Nullable
   public final String component4() {
      return this.connectModule;
   }

   @Nullable
   public final String component5() {
      return this.driveUnit;
   }

   @Nullable
   public final String component6() {
      return this.headUnit;
   }

   @Nullable
   public final String component7() {
      return this.remoteControl;
   }

   @NotNull
   public final InstallationReportRequestBootloaderErrorStatesFromBrc copy(
      @Json(name = "antiLockBrakeSystem") @Nullable String antiLockBrakeSystem,
      @Json(name = "batteryPack1") @Nullable String batteryPack1,
      @Json(name = "batteryPack2") @Nullable String batteryPack2,
      @Json(name = "connectModule") @Nullable String connectModule,
      @Json(name = "driveUnit") @Nullable String driveUnit,
      @Json(name = "headUnit") @Nullable String headUnit,
      @Json(name = "remoteControl") @Nullable String remoteControl
   ) {
      return new InstallationReportRequestBootloaderErrorStatesFromBrc(
         antiLockBrakeSystem, batteryPack1, batteryPack2, connectModule, driveUnit, headUnit, remoteControl
      );
   }

   public static InstallationReportRequestBootloaderErrorStatesFromBrc copy$default(
      InstallationReportRequestBootloaderErrorStatesFromBrc var0,
      String var1,
      String var2,
      String var3,
      String var4,
      String var5,
      String var6,
      String var7,
      int var8,
      Object var9
   ) {
      if ((var8 & 1) != 0) {
         var1 = var0.antiLockBrakeSystem;
      }

      if ((var8 & 2) != 0) {
         var2 = var0.batteryPack1;
      }

      if ((var8 & 4) != 0) {
         var3 = var0.batteryPack2;
      }

      if ((var8 & 8) != 0) {
         var4 = var0.connectModule;
      }

      if ((var8 & 16) != 0) {
         var5 = var0.driveUnit;
      }

      if ((var8 & 32) != 0) {
         var6 = var0.headUnit;
      }

      if ((var8 & 64) != 0) {
         var7 = var0.remoteControl;
      }

      return var0.copy(var1, var2, var3, var4, var5, var6, var7);
   }

   @NotNull
   @Override
   public String toString() {
      return "InstallationReportRequestBootloaderErrorStatesFromBrc(antiLockBrakeSystem="
         + this.antiLockBrakeSystem
         + ", batteryPack1="
         + this.batteryPack1
         + ", batteryPack2="
         + this.batteryPack2
         + ", connectModule="
         + this.connectModule
         + ", driveUnit="
         + this.driveUnit
         + ", headUnit="
         + this.headUnit
         + ", remoteControl="
         + this.remoteControl
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.antiLockBrakeSystem == null ? 0 : this.antiLockBrakeSystem.hashCode();
      result = result * 31 + (this.batteryPack1 == null ? 0 : this.batteryPack1.hashCode());
      result = result * 31 + (this.batteryPack2 == null ? 0 : this.batteryPack2.hashCode());
      result = result * 31 + (this.connectModule == null ? 0 : this.connectModule.hashCode());
      result = result * 31 + (this.driveUnit == null ? 0 : this.driveUnit.hashCode());
      result = result * 31 + (this.headUnit == null ? 0 : this.headUnit.hashCode());
      return result * 31 + (this.remoteControl == null ? 0 : this.remoteControl.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof InstallationReportRequestBootloaderErrorStatesFromBrc var2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.antiLockBrakeSystem, var2.antiLockBrakeSystem)) {
         return false;
      } else if (!Intrinsics.areEqual(this.batteryPack1, var2.batteryPack1)) {
         return false;
      } else if (!Intrinsics.areEqual(this.batteryPack2, var2.batteryPack2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.connectModule, var2.connectModule)) {
         return false;
      } else if (!Intrinsics.areEqual(this.driveUnit, var2.driveUnit)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.headUnit, var2.headUnit) ? false : Intrinsics.areEqual(this.remoteControl, var2.remoteControl);
      }
   }

   public InstallationReportRequestBootloaderErrorStatesFromBrc() {
      this(null, null, null, null, null, null, null, 127, null);
   }
}
