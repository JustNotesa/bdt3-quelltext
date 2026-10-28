package com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage;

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
   d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bi\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001b\u001a\u00020\u0006H\u00c6\u0003J\t\u0010\u001c\u001a\u00020\u0006H\u00c6\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003Jm\u0010\"\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00062\b\b\u0003\u0010\u0007\u001a\u00020\u00062\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010&\u001a\u00020'H\u00d6\u0001J\t\u0010(\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000f\u00a8\u0006)",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceBookSwUpdateBikeUpdatedComponents;",
         "",
         "productCode",
         "",
         "serialNumber",
         "bootloaderVersion",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceBookSoftwareUpdateDetails;",
         "softwareVersion",
         "productName",
         "partNumber",
         "hardwareVersion",
         "hardwareSoftwareVersion",
         "localizedReleaseNotes",
         "(Ljava/lang/String;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceBookSoftwareUpdateDetails;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceBookSoftwareUpdateDetails;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V",
         "getBootloaderVersion",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceBookSoftwareUpdateDetails;",
         "getHardwareSoftwareVersion",
         "()Ljava/lang/String;",
         "getHardwareVersion",
         "getLocalizedReleaseNotes",
         "getPartNumber",
         "getProductCode",
         "getProductName",
         "getSerialNumber",
         "getSoftwareVersion",
         "component1",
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
         "bdp-obc-digital-service-book-client"
   }
)
public final class ServiceBookSwUpdateBikeUpdatedComponents {
   @NotNull
   private final String productCode;
   @NotNull
   private final String serialNumber;
   @NotNull
   private final ServiceBookSoftwareUpdateDetails bootloaderVersion;
   @NotNull
   private final ServiceBookSoftwareUpdateDetails softwareVersion;
   @Nullable
   private final String productName;
   @Nullable
   private final String partNumber;
   @Nullable
   private final String hardwareVersion;
   @Nullable
   private final String hardwareSoftwareVersion;
   @Nullable
   private final String localizedReleaseNotes;

   public ServiceBookSwUpdateBikeUpdatedComponents(
      @Json(name = "productCode") @NotNull String productCode,
      @Json(name = "serialNumber") @NotNull String serialNumber,
      @Json(name = "bootloaderVersion") @NotNull ServiceBookSoftwareUpdateDetails bootloaderVersion,
      @Json(name = "softwareVersion") @NotNull ServiceBookSoftwareUpdateDetails softwareVersion,
      @Json(name = "productName") @Nullable String productName,
      @Json(name = "partNumber") @Nullable String partNumber,
      @Json(name = "hardwareVersion") @Nullable String hardwareVersion,
      @Json(name = "hardwareSoftwareVersion") @Nullable String hardwareSoftwareVersion,
      @Json(name = "localizedReleaseNotes") @Nullable String localizedReleaseNotes
   ) {
      super();
      Intrinsics.checkNotNullParameter(productCode, "productCode");
      Intrinsics.checkNotNullParameter(serialNumber, "serialNumber");
      Intrinsics.checkNotNullParameter(bootloaderVersion, "bootloaderVersion");
      Intrinsics.checkNotNullParameter(softwareVersion, "softwareVersion");
      this.productCode = productCode;
      this.serialNumber = serialNumber;
      this.bootloaderVersion = bootloaderVersion;
      this.softwareVersion = softwareVersion;
      this.productName = productName;
      this.partNumber = partNumber;
      this.hardwareVersion = hardwareVersion;
      this.hardwareSoftwareVersion = hardwareSoftwareVersion;
      this.localizedReleaseNotes = localizedReleaseNotes;
   }

   public ServiceBookSwUpdateBikeUpdatedComponents(
      String var1,
      String var2,
      ServiceBookSoftwareUpdateDetails var3,
      ServiceBookSoftwareUpdateDetails var4,
      String var5,
      String var6,
      String var7,
      String var8,
      String var9,
      int var10,
      DefaultConstructorMarker var11
   ) {
      if ((var10 & 16) != 0) {
         var5 = null;
      }

      if ((var10 & 32) != 0) {
         var6 = null;
      }

      if ((var10 & 64) != 0) {
         var7 = null;
      }

      if ((var10 & 128) != 0) {
         var8 = null;
      }

      if ((var10 & 256) != 0) {
         var9 = null;
      }

      this(var1, var2, var3, var4, var5, var6, var7, var8, var9);
   }

   @NotNull
   public final String getProductCode() {
      return this.productCode;
   }

   @NotNull
   public final String getSerialNumber() {
      return this.serialNumber;
   }

   @NotNull
   public final ServiceBookSoftwareUpdateDetails getBootloaderVersion() {
      return this.bootloaderVersion;
   }

   @NotNull
   public final ServiceBookSoftwareUpdateDetails getSoftwareVersion() {
      return this.softwareVersion;
   }

   @Nullable
   public final String getProductName() {
      return this.productName;
   }

   @Nullable
   public final String getPartNumber() {
      return this.partNumber;
   }

   @Nullable
   public final String getHardwareVersion() {
      return this.hardwareVersion;
   }

   @Nullable
   public final String getHardwareSoftwareVersion() {
      return this.hardwareSoftwareVersion;
   }

   @Nullable
   public final String getLocalizedReleaseNotes() {
      return this.localizedReleaseNotes;
   }

   @NotNull
   public final String component1() {
      return this.productCode;
   }

   @NotNull
   public final String component2() {
      return this.serialNumber;
   }

   @NotNull
   public final ServiceBookSoftwareUpdateDetails component3() {
      return this.bootloaderVersion;
   }

   @NotNull
   public final ServiceBookSoftwareUpdateDetails component4() {
      return this.softwareVersion;
   }

   @Nullable
   public final String component5() {
      return this.productName;
   }

   @Nullable
   public final String component6() {
      return this.partNumber;
   }

   @Nullable
   public final String component7() {
      return this.hardwareVersion;
   }

   @Nullable
   public final String component8() {
      return this.hardwareSoftwareVersion;
   }

   @Nullable
   public final String component9() {
      return this.localizedReleaseNotes;
   }

   @NotNull
   public final ServiceBookSwUpdateBikeUpdatedComponents copy(
      @Json(name = "productCode") @NotNull String productCode,
      @Json(name = "serialNumber") @NotNull String serialNumber,
      @Json(name = "bootloaderVersion") @NotNull ServiceBookSoftwareUpdateDetails bootloaderVersion,
      @Json(name = "softwareVersion") @NotNull ServiceBookSoftwareUpdateDetails softwareVersion,
      @Json(name = "productName") @Nullable String productName,
      @Json(name = "partNumber") @Nullable String partNumber,
      @Json(name = "hardwareVersion") @Nullable String hardwareVersion,
      @Json(name = "hardwareSoftwareVersion") @Nullable String hardwareSoftwareVersion,
      @Json(name = "localizedReleaseNotes") @Nullable String localizedReleaseNotes
   ) {
      Intrinsics.checkNotNullParameter(productCode, "productCode");
      Intrinsics.checkNotNullParameter(serialNumber, "serialNumber");
      Intrinsics.checkNotNullParameter(bootloaderVersion, "bootloaderVersion");
      Intrinsics.checkNotNullParameter(softwareVersion, "softwareVersion");
      return new ServiceBookSwUpdateBikeUpdatedComponents(
         productCode,
         serialNumber,
         bootloaderVersion,
         softwareVersion,
         productName,
         partNumber,
         hardwareVersion,
         hardwareSoftwareVersion,
         localizedReleaseNotes
      );
   }

   public static ServiceBookSwUpdateBikeUpdatedComponents copy$default(
      ServiceBookSwUpdateBikeUpdatedComponents var0,
      String var1,
      String var2,
      ServiceBookSoftwareUpdateDetails var3,
      ServiceBookSoftwareUpdateDetails var4,
      String var5,
      String var6,
      String var7,
      String var8,
      String var9,
      int var10,
      Object var11
   ) {
      if ((var10 & 1) != 0) {
         var1 = var0.productCode;
      }

      if ((var10 & 2) != 0) {
         var2 = var0.serialNumber;
      }

      if ((var10 & 4) != 0) {
         var3 = var0.bootloaderVersion;
      }

      if ((var10 & 8) != 0) {
         var4 = var0.softwareVersion;
      }

      if ((var10 & 16) != 0) {
         var5 = var0.productName;
      }

      if ((var10 & 32) != 0) {
         var6 = var0.partNumber;
      }

      if ((var10 & 64) != 0) {
         var7 = var0.hardwareVersion;
      }

      if ((var10 & 128) != 0) {
         var8 = var0.hardwareSoftwareVersion;
      }

      if ((var10 & 256) != 0) {
         var9 = var0.localizedReleaseNotes;
      }

      return var0.copy(var1, var2, var3, var4, var5, var6, var7, var8, var9);
   }

   @NotNull
   @Override
   public String toString() {
      return "ServiceBookSwUpdateBikeUpdatedComponents(productCode="
         + this.productCode
         + ", serialNumber="
         + this.serialNumber
         + ", bootloaderVersion="
         + this.bootloaderVersion
         + ", softwareVersion="
         + this.softwareVersion
         + ", productName="
         + this.productName
         + ", partNumber="
         + this.partNumber
         + ", hardwareVersion="
         + this.hardwareVersion
         + ", hardwareSoftwareVersion="
         + this.hardwareSoftwareVersion
         + ", localizedReleaseNotes="
         + this.localizedReleaseNotes
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.productCode.hashCode();
      result = result * 31 + this.serialNumber.hashCode();
      result = result * 31 + this.bootloaderVersion.hashCode();
      result = result * 31 + this.softwareVersion.hashCode();
      result = result * 31 + (this.productName == null ? 0 : this.productName.hashCode());
      result = result * 31 + (this.partNumber == null ? 0 : this.partNumber.hashCode());
      result = result * 31 + (this.hardwareVersion == null ? 0 : this.hardwareVersion.hashCode());
      result = result * 31 + (this.hardwareSoftwareVersion == null ? 0 : this.hardwareSoftwareVersion.hashCode());
      return result * 31 + (this.localizedReleaseNotes == null ? 0 : this.localizedReleaseNotes.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof ServiceBookSwUpdateBikeUpdatedComponents var2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.productCode, var2.productCode)) {
         return false;
      } else if (!Intrinsics.areEqual(this.serialNumber, var2.serialNumber)) {
         return false;
      } else if (!Intrinsics.areEqual(this.bootloaderVersion, var2.bootloaderVersion)) {
         return false;
      } else if (!Intrinsics.areEqual(this.softwareVersion, var2.softwareVersion)) {
         return false;
      } else if (!Intrinsics.areEqual(this.productName, var2.productName)) {
         return false;
      } else if (!Intrinsics.areEqual(this.partNumber, var2.partNumber)) {
         return false;
      } else if (!Intrinsics.areEqual(this.hardwareVersion, var2.hardwareVersion)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.hardwareSoftwareVersion, var2.hardwareSoftwareVersion)
            ? false
            : Intrinsics.areEqual(this.localizedReleaseNotes, var2.localizedReleaseNotes);
      }
   }
}
