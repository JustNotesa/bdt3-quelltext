package com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate;

import com.bosch.ebike.diagnostic.data.softwareupdate.SoftwareUpdateVersions;
import com.bosch.ebike.diagnostic.domain.common.productname.ProductName;
import com.vdurmont.semver4j.Semver;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u00a2\u0006\u0002\u0010\u000eJ\t\u0010\u001e\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J\t\u0010!\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\"\u001a\u00020\tH\u00c6\u0003J\t\u0010#\u001a\u00020\tH\u00c6\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\fH\u00c6\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\fH\u00c6\u0003Ja\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fH\u00c6\u0001J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010*\u001a\u00020+H\u00d6\u0001J\t\u0010,\u001a\u00020\u0003H\u00d6\u0001R\u001a\u0010\n\u001a\u00020\tX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012R\u0013\u0010\r\u001a\u0004\u0018\u00010\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0019\u00a8\u0006-",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/ibdupdate/ComponentSoftwareUpdateDetails;",
         "",
         "serialNumber",
         "",
         "partNumber",
         "productName",
         "Lcom/bosch/ebike/diagnostic/domain/common/productname/ProductName;",
         "productCode",
         "firmwareVersions",
         "Lcom/bosch/ebike/diagnostic/data/softwareupdate/SoftwareUpdateVersions;",
         "bootloaderVersions",
         "hardwareVersion",
         "Lcom/vdurmont/semver4j/Semver;",
         "hardwareSoftwareVersion",
         "(Ljava/lang/String;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/domain/common/productname/ProductName;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/data/softwareupdate/SoftwareUpdateVersions;Lcom/bosch/ebike/diagnostic/data/softwareupdate/SoftwareUpdateVersions;Lcom/vdurmont/semver4j/Semver;Lcom/vdurmont/semver4j/Semver;)V",
         "getBootloaderVersions",
         "()Lcom/bosch/ebike/diagnostic/data/softwareupdate/SoftwareUpdateVersions;",
         "setBootloaderVersions",
         "(Lcom/bosch/ebike/diagnostic/data/softwareupdate/SoftwareUpdateVersions;)V",
         "getFirmwareVersions",
         "setFirmwareVersions",
         "getHardwareSoftwareVersion",
         "()Lcom/vdurmont/semver4j/Semver;",
         "getHardwareVersion",
         "getPartNumber",
         "()Ljava/lang/String;",
         "getProductCode",
         "getProductName",
         "()Lcom/bosch/ebike/diagnostic/domain/common/productname/ProductName;",
         "getSerialNumber",
         "component1",
         "component2",
         "component3",
         "component4",
         "component5",
         "component6",
         "component7",
         "component8",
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
public final class ComponentSoftwareUpdateDetails {
   @NotNull
   private final String serialNumber;
   @Nullable
   private final String partNumber;
   @Nullable
   private final ProductName productName;
   @NotNull
   private final String productCode;
   @NotNull
   private SoftwareUpdateVersions firmwareVersions;
   @NotNull
   private SoftwareUpdateVersions bootloaderVersions;
   @Nullable
   private final Semver hardwareVersion;
   @Nullable
   private final Semver hardwareSoftwareVersion;

   public ComponentSoftwareUpdateDetails(
      @NotNull String serialNumber,
      @Nullable String partNumber,
      @Nullable ProductName productName,
      @NotNull String productCode,
      @NotNull SoftwareUpdateVersions firmwareVersions,
      @NotNull SoftwareUpdateVersions bootloaderVersions,
      @Nullable Semver hardwareVersion,
      @Nullable Semver hardwareSoftwareVersion
   ) {
      super();
      Intrinsics.checkNotNullParameter(serialNumber, "serialNumber");
      Intrinsics.checkNotNullParameter(productCode, "productCode");
      Intrinsics.checkNotNullParameter(firmwareVersions, "firmwareVersions");
      Intrinsics.checkNotNullParameter(bootloaderVersions, "bootloaderVersions");
      this.serialNumber = serialNumber;
      this.partNumber = partNumber;
      this.productName = productName;
      this.productCode = productCode;
      this.firmwareVersions = firmwareVersions;
      this.bootloaderVersions = bootloaderVersions;
      this.hardwareVersion = hardwareVersion;
      this.hardwareSoftwareVersion = hardwareSoftwareVersion;
   }

   @NotNull
   public final String getSerialNumber() {
      return this.serialNumber;
   }

   @Nullable
   public final String getPartNumber() {
      return this.partNumber;
   }

   @Nullable
   public final ProductName getProductName() {
      return this.productName;
   }

   @NotNull
   public final String getProductCode() {
      return this.productCode;
   }

   @NotNull
   public final SoftwareUpdateVersions getFirmwareVersions() {
      return this.firmwareVersions;
   }

   public final void setFirmwareVersions(@NotNull SoftwareUpdateVersions $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.firmwareVersions = $set$$$;
   }

   @NotNull
   public final SoftwareUpdateVersions getBootloaderVersions() {
      return this.bootloaderVersions;
   }

   public final void setBootloaderVersions(@NotNull SoftwareUpdateVersions $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.bootloaderVersions = $set$$$;
   }

   @Nullable
   public final Semver getHardwareVersion() {
      return this.hardwareVersion;
   }

   @Nullable
   public final Semver getHardwareSoftwareVersion() {
      return this.hardwareSoftwareVersion;
   }

   @NotNull
   public final String component1() {
      return this.serialNumber;
   }

   @Nullable
   public final String component2() {
      return this.partNumber;
   }

   @Nullable
   public final ProductName component3() {
      return this.productName;
   }

   @NotNull
   public final String component4() {
      return this.productCode;
   }

   @NotNull
   public final SoftwareUpdateVersions component5() {
      return this.firmwareVersions;
   }

   @NotNull
   public final SoftwareUpdateVersions component6() {
      return this.bootloaderVersions;
   }

   @Nullable
   public final Semver component7() {
      return this.hardwareVersion;
   }

   @Nullable
   public final Semver component8() {
      return this.hardwareSoftwareVersion;
   }

   @NotNull
   public final ComponentSoftwareUpdateDetails copy(
      @NotNull String serialNumber,
      @Nullable String partNumber,
      @Nullable ProductName productName,
      @NotNull String productCode,
      @NotNull SoftwareUpdateVersions firmwareVersions,
      @NotNull SoftwareUpdateVersions bootloaderVersions,
      @Nullable Semver hardwareVersion,
      @Nullable Semver hardwareSoftwareVersion
   ) {
      Intrinsics.checkNotNullParameter(serialNumber, "serialNumber");
      Intrinsics.checkNotNullParameter(productCode, "productCode");
      Intrinsics.checkNotNullParameter(firmwareVersions, "firmwareVersions");
      Intrinsics.checkNotNullParameter(bootloaderVersions, "bootloaderVersions");
      return new ComponentSoftwareUpdateDetails(
         serialNumber, partNumber, productName, productCode, firmwareVersions, bootloaderVersions, hardwareVersion, hardwareSoftwareVersion
      );
   }

   public static ComponentSoftwareUpdateDetails copy$default(
      ComponentSoftwareUpdateDetails var0,
      String var1,
      String var2,
      ProductName var3,
      String var4,
      SoftwareUpdateVersions var5,
      SoftwareUpdateVersions var6,
      Semver var7,
      Semver var8,
      int var9,
      Object var10
   ) {
      if ((var9 & 1) != 0) {
         var1 = var0.serialNumber;
      }

      if ((var9 & 2) != 0) {
         var2 = var0.partNumber;
      }

      if ((var9 & 4) != 0) {
         var3 = var0.productName;
      }

      if ((var9 & 8) != 0) {
         var4 = var0.productCode;
      }

      if ((var9 & 16) != 0) {
         var5 = var0.firmwareVersions;
      }

      if ((var9 & 32) != 0) {
         var6 = var0.bootloaderVersions;
      }

      if ((var9 & 64) != 0) {
         var7 = var0.hardwareVersion;
      }

      if ((var9 & 128) != 0) {
         var8 = var0.hardwareSoftwareVersion;
      }

      return var0.copy(var1, var2, var3, var4, var5, var6, var7, var8);
   }

   @NotNull
   @Override
   public String toString() {
      return "ComponentSoftwareUpdateDetails(serialNumber="
         + this.serialNumber
         + ", partNumber="
         + this.partNumber
         + ", productName="
         + this.productName
         + ", productCode="
         + this.productCode
         + ", firmwareVersions="
         + this.firmwareVersions
         + ", bootloaderVersions="
         + this.bootloaderVersions
         + ", hardwareVersion="
         + this.hardwareVersion
         + ", hardwareSoftwareVersion="
         + this.hardwareSoftwareVersion
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.serialNumber.hashCode();
      result = result * 31 + (this.partNumber == null ? 0 : this.partNumber.hashCode());
      result = result * 31 + (this.productName == null ? 0 : this.productName.hashCode());
      result = result * 31 + this.productCode.hashCode();
      result = result * 31 + this.firmwareVersions.hashCode();
      result = result * 31 + this.bootloaderVersions.hashCode();
      result = result * 31 + (this.hardwareVersion == null ? 0 : this.hardwareVersion.hashCode());
      return result * 31 + (this.hardwareSoftwareVersion == null ? 0 : this.hardwareSoftwareVersion.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof ComponentSoftwareUpdateDetails var2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.serialNumber, var2.serialNumber)) {
         return false;
      } else if (!Intrinsics.areEqual(this.partNumber, var2.partNumber)) {
         return false;
      } else if (!Intrinsics.areEqual(this.productName, var2.productName)) {
         return false;
      } else if (!Intrinsics.areEqual(this.productCode, var2.productCode)) {
         return false;
      } else if (!Intrinsics.areEqual(this.firmwareVersions, var2.firmwareVersions)) {
         return false;
      } else if (!Intrinsics.areEqual(this.bootloaderVersions, var2.bootloaderVersions)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.hardwareVersion, var2.hardwareVersion)
            ? false
            : Intrinsics.areEqual(this.hardwareSoftwareVersion, var2.hardwareSoftwareVersion);
      }
   }
}
