package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike;

import com.vdurmont.semver4j.Semver;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\f\u00a2\u0006\u0002\u0010\rJ\u0013\u0010\u0019\u001a\u00020\f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u001b\u001a\u00020\u001cH\u0016J\b\u0010\u001d\u001a\u00020\u0003H\u0016R\u0011\u0010\n\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u000b\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000f\u00a8\u0006\u001e",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/IdentificationData;",
         "",
         "serialNumber",
         "",
         "partNumber",
         "productCode",
         "softwareVersion",
         "Lcom/vdurmont/semver4j/Semver;",
         "hardwareSoftwareVersion",
         "hardwareVersion",
         "bootloaderVersion",
         "inBootloader",
         "",
         "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/vdurmont/semver4j/Semver;Lcom/vdurmont/semver4j/Semver;Lcom/vdurmont/semver4j/Semver;Lcom/vdurmont/semver4j/Semver;Z)V",
         "getBootloaderVersion",
         "()Lcom/vdurmont/semver4j/Semver;",
         "getHardwareSoftwareVersion",
         "getHardwareVersion",
         "getInBootloader",
         "()Z",
         "getPartNumber",
         "()Ljava/lang/String;",
         "getProductCode",
         "getSerialNumber",
         "getSoftwareVersion",
         "equals",
         "other",
         "hashCode",
         "",
         "toString",
         "domain-framework"
   }
)
public class IdentificationData {
   @NotNull
   private final String serialNumber;
   @Nullable
   private final String partNumber;
   @NotNull
   private final String productCode;
   @NotNull
   private final Semver softwareVersion;
   @NotNull
   private final Semver hardwareSoftwareVersion;
   @Nullable
   private final Semver hardwareVersion;
   @NotNull
   private final Semver bootloaderVersion;
   private final boolean inBootloader;

   public IdentificationData(
      @NotNull String serialNumber,
      @Nullable String partNumber,
      @NotNull String productCode,
      @NotNull Semver softwareVersion,
      @NotNull Semver hardwareSoftwareVersion,
      @Nullable Semver hardwareVersion,
      @NotNull Semver bootloaderVersion,
      boolean inBootloader
   ) {
      super();
      Intrinsics.checkNotNullParameter(serialNumber, "serialNumber");
      Intrinsics.checkNotNullParameter(productCode, "productCode");
      Intrinsics.checkNotNullParameter(softwareVersion, "softwareVersion");
      Intrinsics.checkNotNullParameter(hardwareSoftwareVersion, "hardwareSoftwareVersion");
      Intrinsics.checkNotNullParameter(bootloaderVersion, "bootloaderVersion");
      this.serialNumber = serialNumber;
      this.partNumber = partNumber;
      this.productCode = productCode;
      this.softwareVersion = softwareVersion;
      this.hardwareSoftwareVersion = hardwareSoftwareVersion;
      this.hardwareVersion = hardwareVersion;
      this.bootloaderVersion = bootloaderVersion;
      this.inBootloader = inBootloader;
   }

   @NotNull
   public final String getSerialNumber() {
      return this.serialNumber;
   }

   @Nullable
   public final String getPartNumber() {
      return this.partNumber;
   }

   @NotNull
   public final String getProductCode() {
      return this.productCode;
   }

   @NotNull
   public final Semver getSoftwareVersion() {
      return this.softwareVersion;
   }

   @NotNull
   public final Semver getHardwareSoftwareVersion() {
      return this.hardwareSoftwareVersion;
   }

   @Nullable
   public final Semver getHardwareVersion() {
      return this.hardwareVersion;
   }

   @NotNull
   public final Semver getBootloaderVersion() {
      return this.bootloaderVersion;
   }

   public final boolean getInBootloader() {
      return this.inBootloader;
   }

   @NotNull
   @Override
   public String toString() {
      return "IdentificationData(serialNumber='"
         + this.serialNumber
         + "', partNumber="
         + this.partNumber
         + ", productCode='"
         + this.productCode
         + "', softwareVersion="
         + this.softwareVersion
         + ", hardwareVersion="
         + this.hardwareVersion
         + ", hardwareSoftwareVersion="
         + this.hardwareSoftwareVersion
         + ", bootloaderVersion="
         + this.bootloaderVersion
         + ", inBootloader="
         + this.inBootloader
         + ")";
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof IdentificationData)) {
         return false;
      } else if (!Intrinsics.areEqual(this.serialNumber, ((IdentificationData)other).serialNumber)) {
         return false;
      } else if (!Intrinsics.areEqual(this.partNumber, ((IdentificationData)other).partNumber)) {
         return false;
      } else if (!Intrinsics.areEqual(this.productCode, ((IdentificationData)other).productCode)) {
         return false;
      } else if (!Intrinsics.areEqual(this.softwareVersion, ((IdentificationData)other).softwareVersion)) {
         return false;
      } else if (!Intrinsics.areEqual(this.hardwareVersion, ((IdentificationData)other).hardwareVersion)) {
         return false;
      } else if (!Intrinsics.areEqual(this.hardwareSoftwareVersion, ((IdentificationData)other).hardwareSoftwareVersion)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.bootloaderVersion, ((IdentificationData)other).bootloaderVersion)
            ? false
            : this.inBootloader == ((IdentificationData)other).inBootloader;
      }
   }

   @Override
   public int hashCode() {
      int result = this.serialNumber.hashCode();
      result = 31 * result + (this.partNumber != null ? this.partNumber.hashCode() : 0);
      result = 31 * result + this.productCode.hashCode();
      result = 31 * result + this.softwareVersion.hashCode();
      result = 31 * result + this.hardwareSoftwareVersion.hashCode();
      result = 31 * result + (this.hardwareVersion != null ? this.hardwareVersion.hashCode() : 0);
      result = 31 * result + this.bootloaderVersion.hashCode();
      return 31 * result + Boolean.hashCode(this.inBootloader);
   }
}
