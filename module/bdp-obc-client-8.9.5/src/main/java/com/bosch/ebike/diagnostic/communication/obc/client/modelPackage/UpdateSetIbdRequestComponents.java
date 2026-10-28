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
   d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BQ\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003JU\u0010\u001a\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00032\b\b\u0003\u0010\u0006\u001a\u00020\u00032\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001e\u001a\u00020\u001fH\u00d6\u0001J\t\u0010 \u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f\u00a8\u0006!",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetIbdRequestComponents;",
         "",
         "productCode",
         "",
         "softwareVersion",
         "hardwareSoftwareVersion",
         "bootloaderVersion",
         "partNumber",
         "serialNumber",
         "hardwareVersion",
         "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V",
         "getBootloaderVersion",
         "()Ljava/lang/String;",
         "getHardwareSoftwareVersion",
         "getHardwareVersion",
         "getPartNumber",
         "getProductCode",
         "getSerialNumber",
         "getSoftwareVersion",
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
public final class UpdateSetIbdRequestComponents {
   @NotNull
   private final String productCode;
   @NotNull
   private final String softwareVersion;
   @NotNull
   private final String hardwareSoftwareVersion;
   @NotNull
   private final String bootloaderVersion;
   @Nullable
   private final String partNumber;
   @Nullable
   private final String serialNumber;
   @Nullable
   private final String hardwareVersion;

   public UpdateSetIbdRequestComponents(
      @Json(name = "productCode") @NotNull String productCode,
      @Json(name = "softwareVersion") @NotNull String softwareVersion,
      @Json(name = "hardwareSoftwareVersion") @NotNull String hardwareSoftwareVersion,
      @Json(name = "bootloaderVersion") @NotNull String bootloaderVersion,
      @Json(name = "partNumber") @Nullable String partNumber,
      @Json(name = "serialNumber") @Nullable String serialNumber,
      @Json(name = "hardwareVersion") @Nullable String hardwareVersion
   ) {
      super();
      Intrinsics.checkNotNullParameter(productCode, "productCode");
      Intrinsics.checkNotNullParameter(softwareVersion, "softwareVersion");
      Intrinsics.checkNotNullParameter(hardwareSoftwareVersion, "hardwareSoftwareVersion");
      Intrinsics.checkNotNullParameter(bootloaderVersion, "bootloaderVersion");
      this.productCode = productCode;
      this.softwareVersion = softwareVersion;
      this.hardwareSoftwareVersion = hardwareSoftwareVersion;
      this.bootloaderVersion = bootloaderVersion;
      this.partNumber = partNumber;
      this.serialNumber = serialNumber;
      this.hardwareVersion = hardwareVersion;
   }

   public UpdateSetIbdRequestComponents(
      String var1, String var2, String var3, String var4, String var5, String var6, String var7, int var8, DefaultConstructorMarker var9
   ) {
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

   @NotNull
   public final String getProductCode() {
      return this.productCode;
   }

   @NotNull
   public final String getSoftwareVersion() {
      return this.softwareVersion;
   }

   @NotNull
   public final String getHardwareSoftwareVersion() {
      return this.hardwareSoftwareVersion;
   }

   @NotNull
   public final String getBootloaderVersion() {
      return this.bootloaderVersion;
   }

   @Nullable
   public final String getPartNumber() {
      return this.partNumber;
   }

   @Nullable
   public final String getSerialNumber() {
      return this.serialNumber;
   }

   @Nullable
   public final String getHardwareVersion() {
      return this.hardwareVersion;
   }

   @NotNull
   public final String component1() {
      return this.productCode;
   }

   @NotNull
   public final String component2() {
      return this.softwareVersion;
   }

   @NotNull
   public final String component3() {
      return this.hardwareSoftwareVersion;
   }

   @NotNull
   public final String component4() {
      return this.bootloaderVersion;
   }

   @Nullable
   public final String component5() {
      return this.partNumber;
   }

   @Nullable
   public final String component6() {
      return this.serialNumber;
   }

   @Nullable
   public final String component7() {
      return this.hardwareVersion;
   }

   @NotNull
   public final UpdateSetIbdRequestComponents copy(
      @Json(name = "productCode") @NotNull String productCode,
      @Json(name = "softwareVersion") @NotNull String softwareVersion,
      @Json(name = "hardwareSoftwareVersion") @NotNull String hardwareSoftwareVersion,
      @Json(name = "bootloaderVersion") @NotNull String bootloaderVersion,
      @Json(name = "partNumber") @Nullable String partNumber,
      @Json(name = "serialNumber") @Nullable String serialNumber,
      @Json(name = "hardwareVersion") @Nullable String hardwareVersion
   ) {
      Intrinsics.checkNotNullParameter(productCode, "productCode");
      Intrinsics.checkNotNullParameter(softwareVersion, "softwareVersion");
      Intrinsics.checkNotNullParameter(hardwareSoftwareVersion, "hardwareSoftwareVersion");
      Intrinsics.checkNotNullParameter(bootloaderVersion, "bootloaderVersion");
      return new UpdateSetIbdRequestComponents(
         productCode, softwareVersion, hardwareSoftwareVersion, bootloaderVersion, partNumber, serialNumber, hardwareVersion
      );
   }

   public static UpdateSetIbdRequestComponents copy$default(
      UpdateSetIbdRequestComponents var0, String var1, String var2, String var3, String var4, String var5, String var6, String var7, int var8, Object var9
   ) {
      if ((var8 & 1) != 0) {
         var1 = var0.productCode;
      }

      if ((var8 & 2) != 0) {
         var2 = var0.softwareVersion;
      }

      if ((var8 & 4) != 0) {
         var3 = var0.hardwareSoftwareVersion;
      }

      if ((var8 & 8) != 0) {
         var4 = var0.bootloaderVersion;
      }

      if ((var8 & 16) != 0) {
         var5 = var0.partNumber;
      }

      if ((var8 & 32) != 0) {
         var6 = var0.serialNumber;
      }

      if ((var8 & 64) != 0) {
         var7 = var0.hardwareVersion;
      }

      return var0.copy(var1, var2, var3, var4, var5, var6, var7);
   }

   @NotNull
   @Override
   public String toString() {
      return "UpdateSetIbdRequestComponents(productCode="
         + this.productCode
         + ", softwareVersion="
         + this.softwareVersion
         + ", hardwareSoftwareVersion="
         + this.hardwareSoftwareVersion
         + ", bootloaderVersion="
         + this.bootloaderVersion
         + ", partNumber="
         + this.partNumber
         + ", serialNumber="
         + this.serialNumber
         + ", hardwareVersion="
         + this.hardwareVersion
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.productCode.hashCode();
      result = result * 31 + this.softwareVersion.hashCode();
      result = result * 31 + this.hardwareSoftwareVersion.hashCode();
      result = result * 31 + this.bootloaderVersion.hashCode();
      result = result * 31 + (this.partNumber == null ? 0 : this.partNumber.hashCode());
      result = result * 31 + (this.serialNumber == null ? 0 : this.serialNumber.hashCode());
      return result * 31 + (this.hardwareVersion == null ? 0 : this.hardwareVersion.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof UpdateSetIbdRequestComponents var2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.productCode, var2.productCode)) {
         return false;
      } else if (!Intrinsics.areEqual(this.softwareVersion, var2.softwareVersion)) {
         return false;
      } else if (!Intrinsics.areEqual(this.hardwareSoftwareVersion, var2.hardwareSoftwareVersion)) {
         return false;
      } else if (!Intrinsics.areEqual(this.bootloaderVersion, var2.bootloaderVersion)) {
         return false;
      } else if (!Intrinsics.areEqual(this.partNumber, var2.partNumber)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.serialNumber, var2.serialNumber) ? false : Intrinsics.areEqual(this.hardwareVersion, var2.hardwareVersion);
      }
   }
}
