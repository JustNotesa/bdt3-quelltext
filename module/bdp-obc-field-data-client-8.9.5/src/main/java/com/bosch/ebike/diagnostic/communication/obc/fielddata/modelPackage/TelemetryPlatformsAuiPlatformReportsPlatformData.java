package com.bosch.ebike.diagnostic.communication.obc.fielddata.modelPackage;

import com.squareup.moshi.Json;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u00014B\u009b\u0001\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0003\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0010\u00a2\u0006\u0002\u0010\u0011J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0011\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0010H\u00c6\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\tH\u00c6\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u009f\u0001\u0010-\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u00032\u0010\b\u0003\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0010H\u00c6\u0001J\u0013\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u00101\u001a\u000202H\u00d6\u0001J\t\u00103\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0019\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0013R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0013R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0013R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u0013\u00a8\u00065",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/fielddata/modelPackage/TelemetryPlatformsAuiPlatformReportsPlatformData;",
         "",
         "aui",
         "",
         "osName",
         "osVersion",
         "systemType",
         "processor",
         "platformRole",
         "Lcom/bosch/ebike/diagnostic/communication/obc/fielddata/modelPackage/TelemetryPlatformsAuiPlatformReportsPlatformData$PlatformRole;",
         "physicalMemory",
         "screenResolution",
         "zoomFactor",
         "numberOfScreens",
         "bdpVersion",
         "displayEdids",
         "",
         "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/obc/fielddata/modelPackage/TelemetryPlatformsAuiPlatformReportsPlatformData$PlatformRole;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V",
         "getAui",
         "()Ljava/lang/String;",
         "getBdpVersion",
         "getDisplayEdids",
         "()Ljava/util/List;",
         "getNumberOfScreens",
         "getOsName",
         "getOsVersion",
         "getPhysicalMemory",
         "getPlatformRole",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/fielddata/modelPackage/TelemetryPlatformsAuiPlatformReportsPlatformData$PlatformRole;",
         "getProcessor",
         "getScreenResolution",
         "getSystemType",
         "getZoomFactor",
         "component1",
         "component10",
         "component11",
         "component12",
         "component2",
         "component3",
         "component4",
         "component5",
         "component6",
         "component7",
         "component8",
         "component9",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "PlatformRole",
         "bdp-obc-field-data-client"
   }
)
public final class TelemetryPlatformsAuiPlatformReportsPlatformData {
   @Nullable
   private final String aui;
   @Nullable
   private final String osName;
   @Nullable
   private final String osVersion;
   @Nullable
   private final String systemType;
   @Nullable
   private final String processor;
   @Nullable
   private final TelemetryPlatformsAuiPlatformReportsPlatformData.PlatformRole platformRole;
   @Nullable
   private final String physicalMemory;
   @Nullable
   private final String screenResolution;
   @Nullable
   private final String zoomFactor;
   @Nullable
   private final String numberOfScreens;
   @Nullable
   private final String bdpVersion;
   @Nullable
   private final List<String> displayEdids;

   public TelemetryPlatformsAuiPlatformReportsPlatformData(
      @Json(name = "aui") @Nullable String aui,
      @Json(name = "osName") @Nullable String osName,
      @Json(name = "osVersion") @Nullable String osVersion,
      @Json(name = "systemType") @Nullable String systemType,
      @Json(name = "processor") @Nullable String processor,
      @Json(name = "platformRole") @Nullable TelemetryPlatformsAuiPlatformReportsPlatformData.PlatformRole platformRole,
      @Json(name = "physicalMemory") @Nullable String physicalMemory,
      @Json(name = "screenResolution") @Nullable String screenResolution,
      @Json(name = "zoomFactor") @Nullable String zoomFactor,
      @Json(name = "numberOfScreens") @Nullable String numberOfScreens,
      @Json(name = "bdpVersion") @Nullable String bdpVersion,
      @Json(name = "displayEdids") @Nullable List<String> displayEdids
   ) {
      this.aui = aui;
      this.osName = osName;
      this.osVersion = osVersion;
      this.systemType = systemType;
      this.processor = processor;
      this.platformRole = platformRole;
      this.physicalMemory = physicalMemory;
      this.screenResolution = screenResolution;
      this.zoomFactor = zoomFactor;
      this.numberOfScreens = numberOfScreens;
      this.bdpVersion = bdpVersion;
      this.displayEdids = displayEdids;
   }

   public TelemetryPlatformsAuiPlatformReportsPlatformData(
      String var1,
      String var2,
      String var3,
      String var4,
      String var5,
      TelemetryPlatformsAuiPlatformReportsPlatformData.PlatformRole var6,
      String var7,
      String var8,
      String var9,
      String var10,
      String var11,
      List var12,
      int var13,
      DefaultConstructorMarker var14
   ) {
      if ((var13 & 1) != 0) {
         var1 = null;
      }

      if ((var13 & 2) != 0) {
         var2 = null;
      }

      if ((var13 & 4) != 0) {
         var3 = null;
      }

      if ((var13 & 8) != 0) {
         var4 = null;
      }

      if ((var13 & 16) != 0) {
         var5 = null;
      }

      if ((var13 & 32) != 0) {
         var6 = null;
      }

      if ((var13 & 64) != 0) {
         var7 = null;
      }

      if ((var13 & 128) != 0) {
         var8 = null;
      }

      if ((var13 & 256) != 0) {
         var9 = null;
      }

      if ((var13 & 512) != 0) {
         var10 = null;
      }

      if ((var13 & 1024) != 0) {
         var11 = null;
      }

      if ((var13 & 2048) != 0) {
         var12 = null;
      }

      this(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12);
   }

   @Nullable
   public final String getAui() {
      return this.aui;
   }

   @Nullable
   public final String getOsName() {
      return this.osName;
   }

   @Nullable
   public final String getOsVersion() {
      return this.osVersion;
   }

   @Nullable
   public final String getSystemType() {
      return this.systemType;
   }

   @Nullable
   public final String getProcessor() {
      return this.processor;
   }

   @Nullable
   public final TelemetryPlatformsAuiPlatformReportsPlatformData.PlatformRole getPlatformRole() {
      return this.platformRole;
   }

   @Nullable
   public final String getPhysicalMemory() {
      return this.physicalMemory;
   }

   @Nullable
   public final String getScreenResolution() {
      return this.screenResolution;
   }

   @Nullable
   public final String getZoomFactor() {
      return this.zoomFactor;
   }

   @Nullable
   public final String getNumberOfScreens() {
      return this.numberOfScreens;
   }

   @Nullable
   public final String getBdpVersion() {
      return this.bdpVersion;
   }

   @Nullable
   public final List<String> getDisplayEdids() {
      return this.displayEdids;
   }

   @Nullable
   public final String component1() {
      return this.aui;
   }

   @Nullable
   public final String component2() {
      return this.osName;
   }

   @Nullable
   public final String component3() {
      return this.osVersion;
   }

   @Nullable
   public final String component4() {
      return this.systemType;
   }

   @Nullable
   public final String component5() {
      return this.processor;
   }

   @Nullable
   public final TelemetryPlatformsAuiPlatformReportsPlatformData.PlatformRole component6() {
      return this.platformRole;
   }

   @Nullable
   public final String component7() {
      return this.physicalMemory;
   }

   @Nullable
   public final String component8() {
      return this.screenResolution;
   }

   @Nullable
   public final String component9() {
      return this.zoomFactor;
   }

   @Nullable
   public final String component10() {
      return this.numberOfScreens;
   }

   @Nullable
   public final String component11() {
      return this.bdpVersion;
   }

   @Nullable
   public final List<String> component12() {
      return this.displayEdids;
   }

   @NotNull
   public final TelemetryPlatformsAuiPlatformReportsPlatformData copy(
      @Json(name = "aui") @Nullable String aui,
      @Json(name = "osName") @Nullable String osName,
      @Json(name = "osVersion") @Nullable String osVersion,
      @Json(name = "systemType") @Nullable String systemType,
      @Json(name = "processor") @Nullable String processor,
      @Json(name = "platformRole") @Nullable TelemetryPlatformsAuiPlatformReportsPlatformData.PlatformRole platformRole,
      @Json(name = "physicalMemory") @Nullable String physicalMemory,
      @Json(name = "screenResolution") @Nullable String screenResolution,
      @Json(name = "zoomFactor") @Nullable String zoomFactor,
      @Json(name = "numberOfScreens") @Nullable String numberOfScreens,
      @Json(name = "bdpVersion") @Nullable String bdpVersion,
      @Json(name = "displayEdids") @Nullable List<String> displayEdids
   ) {
      return new TelemetryPlatformsAuiPlatformReportsPlatformData(
         aui, osName, osVersion, systemType, processor, platformRole, physicalMemory, screenResolution, zoomFactor, numberOfScreens, bdpVersion, displayEdids
      );
   }

   public static TelemetryPlatformsAuiPlatformReportsPlatformData copy$default(
      TelemetryPlatformsAuiPlatformReportsPlatformData var0,
      String var1,
      String var2,
      String var3,
      String var4,
      String var5,
      TelemetryPlatformsAuiPlatformReportsPlatformData.PlatformRole var6,
      String var7,
      String var8,
      String var9,
      String var10,
      String var11,
      List var12,
      int var13,
      Object var14
   ) {
      if ((var13 & 1) != 0) {
         var1 = var0.aui;
      }

      if ((var13 & 2) != 0) {
         var2 = var0.osName;
      }

      if ((var13 & 4) != 0) {
         var3 = var0.osVersion;
      }

      if ((var13 & 8) != 0) {
         var4 = var0.systemType;
      }

      if ((var13 & 16) != 0) {
         var5 = var0.processor;
      }

      if ((var13 & 32) != 0) {
         var6 = var0.platformRole;
      }

      if ((var13 & 64) != 0) {
         var7 = var0.physicalMemory;
      }

      if ((var13 & 128) != 0) {
         var8 = var0.screenResolution;
      }

      if ((var13 & 256) != 0) {
         var9 = var0.zoomFactor;
      }

      if ((var13 & 512) != 0) {
         var10 = var0.numberOfScreens;
      }

      if ((var13 & 1024) != 0) {
         var11 = var0.bdpVersion;
      }

      if ((var13 & 2048) != 0) {
         var12 = var0.displayEdids;
      }

      return var0.copy(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12);
   }

   @NotNull
   @Override
   public String toString() {
      return "TelemetryPlatformsAuiPlatformReportsPlatformData(aui="
         + this.aui
         + ", osName="
         + this.osName
         + ", osVersion="
         + this.osVersion
         + ", systemType="
         + this.systemType
         + ", processor="
         + this.processor
         + ", platformRole="
         + this.platformRole
         + ", physicalMemory="
         + this.physicalMemory
         + ", screenResolution="
         + this.screenResolution
         + ", zoomFactor="
         + this.zoomFactor
         + ", numberOfScreens="
         + this.numberOfScreens
         + ", bdpVersion="
         + this.bdpVersion
         + ", displayEdids="
         + this.displayEdids
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.aui == null ? 0 : this.aui.hashCode();
      result = result * 31 + (this.osName == null ? 0 : this.osName.hashCode());
      result = result * 31 + (this.osVersion == null ? 0 : this.osVersion.hashCode());
      result = result * 31 + (this.systemType == null ? 0 : this.systemType.hashCode());
      result = result * 31 + (this.processor == null ? 0 : this.processor.hashCode());
      result = result * 31 + (this.platformRole == null ? 0 : this.platformRole.hashCode());
      result = result * 31 + (this.physicalMemory == null ? 0 : this.physicalMemory.hashCode());
      result = result * 31 + (this.screenResolution == null ? 0 : this.screenResolution.hashCode());
      result = result * 31 + (this.zoomFactor == null ? 0 : this.zoomFactor.hashCode());
      result = result * 31 + (this.numberOfScreens == null ? 0 : this.numberOfScreens.hashCode());
      result = result * 31 + (this.bdpVersion == null ? 0 : this.bdpVersion.hashCode());
      return result * 31 + (this.displayEdids == null ? 0 : this.displayEdids.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof TelemetryPlatformsAuiPlatformReportsPlatformData var2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.aui, var2.aui)) {
         return false;
      } else if (!Intrinsics.areEqual(this.osName, var2.osName)) {
         return false;
      } else if (!Intrinsics.areEqual(this.osVersion, var2.osVersion)) {
         return false;
      } else if (!Intrinsics.areEqual(this.systemType, var2.systemType)) {
         return false;
      } else if (!Intrinsics.areEqual(this.processor, var2.processor)) {
         return false;
      } else if (this.platformRole != var2.platformRole) {
         return false;
      } else if (!Intrinsics.areEqual(this.physicalMemory, var2.physicalMemory)) {
         return false;
      } else if (!Intrinsics.areEqual(this.screenResolution, var2.screenResolution)) {
         return false;
      } else if (!Intrinsics.areEqual(this.zoomFactor, var2.zoomFactor)) {
         return false;
      } else if (!Intrinsics.areEqual(this.numberOfScreens, var2.numberOfScreens)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.bdpVersion, var2.bdpVersion) ? false : Intrinsics.areEqual(this.displayEdids, var2.displayEdids);
      }
   }

   public TelemetryPlatformsAuiPlatformReportsPlatformData() {
      this(null, null, null, null, null, null, null, null, null, null, null, null, 4095, null);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b\u00a8\u0006\t",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/obc/fielddata/modelPackage/TelemetryPlatformsAuiPlatformReportsPlatformData$PlatformRole;",
            "",
            "value",
            "",
            "(Ljava/lang/String;ILjava/lang/String;)V",
            "getValue",
            "()Ljava/lang/String;",
            "desktop",
            "mobile",
            "bdp-obc-field-data-client"
      }
   )
   public enum PlatformRole {
      @Json(name = "desktop")
      desktop("desktop"),
      @Json(name = "mobile")
      mobile("mobile");

      @NotNull
      private final String value;
      private static final TelemetryPlatformsAuiPlatformReportsPlatformData.PlatformRole[] $VALUES = $values();

      PlatformRole(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final TelemetryPlatformsAuiPlatformReportsPlatformData.PlatformRole[] $values() {
         return new TelemetryPlatformsAuiPlatformReportsPlatformData.PlatformRole[]{desktop, mobile};
      }
   }
}
