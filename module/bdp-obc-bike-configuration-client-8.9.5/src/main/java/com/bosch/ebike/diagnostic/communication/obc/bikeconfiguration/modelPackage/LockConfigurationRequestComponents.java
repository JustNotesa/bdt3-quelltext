package com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.modelPackage;

import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0001\u0010\b\u001a\u00020\u0005\u0012\b\b\u0001\u0010\t\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0005H\u00c6\u0003JE\u0010\u0019\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u00052\b\b\u0003\u0010\u0007\u001a\u00020\u00052\b\b\u0003\u0010\b\u001a\u00020\u00052\b\b\u0003\u0010\t\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001d\u001a\u00020\u0003H\u00d6\u0001J\t\u0010\u001e\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\t\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0011\u0010\b\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f\u00a8\u0006\u001f",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/bikeconfiguration/modelPackage/LockConfigurationRequestComponents;",
         "",
         "nonce",
         "",
         "productCode",
         "",
         "serialNumber",
         "partNumber",
         "softwareVersion",
         "hardwareSoftwareVersion",
         "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V",
         "getHardwareSoftwareVersion",
         "()Ljava/lang/String;",
         "getNonce",
         "()I",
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
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "toString",
         "bdp-obc-bike-configuration-client"
   }
)
public final class LockConfigurationRequestComponents {
   private final int nonce;
   @NotNull
   private final String productCode;
   @NotNull
   private final String serialNumber;
   @NotNull
   private final String partNumber;
   @NotNull
   private final String softwareVersion;
   @NotNull
   private final String hardwareSoftwareVersion;

   public LockConfigurationRequestComponents(
      @Json(name = "nonce") int nonce,
      @Json(name = "productCode") @NotNull String productCode,
      @Json(name = "serialNumber") @NotNull String serialNumber,
      @Json(name = "partNumber") @NotNull String partNumber,
      @Json(name = "softwareVersion") @NotNull String softwareVersion,
      @Json(name = "hardwareSoftwareVersion") @NotNull String hardwareSoftwareVersion
   ) {
      super();
      Intrinsics.checkNotNullParameter(productCode, "productCode");
      Intrinsics.checkNotNullParameter(serialNumber, "serialNumber");
      Intrinsics.checkNotNullParameter(partNumber, "partNumber");
      Intrinsics.checkNotNullParameter(softwareVersion, "softwareVersion");
      Intrinsics.checkNotNullParameter(hardwareSoftwareVersion, "hardwareSoftwareVersion");
      this.nonce = nonce;
      this.productCode = productCode;
      this.serialNumber = serialNumber;
      this.partNumber = partNumber;
      this.softwareVersion = softwareVersion;
      this.hardwareSoftwareVersion = hardwareSoftwareVersion;
   }

   public final int getNonce() {
      return this.nonce;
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
   public final String getPartNumber() {
      return this.partNumber;
   }

   @NotNull
   public final String getSoftwareVersion() {
      return this.softwareVersion;
   }

   @NotNull
   public final String getHardwareSoftwareVersion() {
      return this.hardwareSoftwareVersion;
   }

   public final int component1() {
      return this.nonce;
   }

   @NotNull
   public final String component2() {
      return this.productCode;
   }

   @NotNull
   public final String component3() {
      return this.serialNumber;
   }

   @NotNull
   public final String component4() {
      return this.partNumber;
   }

   @NotNull
   public final String component5() {
      return this.softwareVersion;
   }

   @NotNull
   public final String component6() {
      return this.hardwareSoftwareVersion;
   }

   @NotNull
   public final LockConfigurationRequestComponents copy(
      @Json(name = "nonce") int nonce,
      @Json(name = "productCode") @NotNull String productCode,
      @Json(name = "serialNumber") @NotNull String serialNumber,
      @Json(name = "partNumber") @NotNull String partNumber,
      @Json(name = "softwareVersion") @NotNull String softwareVersion,
      @Json(name = "hardwareSoftwareVersion") @NotNull String hardwareSoftwareVersion
   ) {
      Intrinsics.checkNotNullParameter(productCode, "productCode");
      Intrinsics.checkNotNullParameter(serialNumber, "serialNumber");
      Intrinsics.checkNotNullParameter(partNumber, "partNumber");
      Intrinsics.checkNotNullParameter(softwareVersion, "softwareVersion");
      Intrinsics.checkNotNullParameter(hardwareSoftwareVersion, "hardwareSoftwareVersion");
      return new LockConfigurationRequestComponents(nonce, productCode, serialNumber, partNumber, softwareVersion, hardwareSoftwareVersion);
   }

   public static LockConfigurationRequestComponents copy$default(
      LockConfigurationRequestComponents components, int nonce, String productCode, String serialNumber, String partNumber, String softwareVersion, String hardwareSoftwareVersion, int mask, Object marker
   ) {
      if ((mask & 1) != 0) {
         nonce = components.nonce;
      }

      if ((mask & 2) != 0) {
         productCode = components.productCode;
      }

      if ((mask & 4) != 0) {
         serialNumber = components.serialNumber;
      }

      if ((mask & 8) != 0) {
         partNumber = components.partNumber;
      }

      if ((mask & 16) != 0) {
         softwareVersion = components.softwareVersion;
      }

      if ((mask & 32) != 0) {
         hardwareSoftwareVersion = components.hardwareSoftwareVersion;
      }

      return components.copy(nonce, productCode, serialNumber, partNumber, softwareVersion, hardwareSoftwareVersion);
   }

   @NotNull
   @Override
   public String toString() {
      return "LockConfigurationRequestComponents(nonce="
         + this.nonce
         + ", productCode="
         + this.productCode
         + ", serialNumber="
         + this.serialNumber
         + ", partNumber="
         + this.partNumber
         + ", softwareVersion="
         + this.softwareVersion
         + ", hardwareSoftwareVersion="
         + this.hardwareSoftwareVersion
         + ")";
   }

   @Override
   public int hashCode() {
      int result = Integer.hashCode(this.nonce);
      result = result * 31 + this.productCode.hashCode();
      result = result * 31 + this.serialNumber.hashCode();
      result = result * 31 + this.partNumber.hashCode();
      result = result * 31 + this.softwareVersion.hashCode();
      return result * 31 + this.hardwareSoftwareVersion.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof LockConfigurationRequestComponents otherComponents)) {
         return false;
      } else if (this.nonce != otherComponents.nonce) {
         return false;
      } else if (!Intrinsics.areEqual(this.productCode, otherComponents.productCode)) {
         return false;
      } else if (!Intrinsics.areEqual(this.serialNumber, otherComponents.serialNumber)) {
         return false;
      } else if (!Intrinsics.areEqual(this.partNumber, otherComponents.partNumber)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.softwareVersion, otherComponents.softwareVersion)
            ? false
            : Intrinsics.areEqual(this.hardwareSoftwareVersion, otherComponents.hardwareSoftwareVersion);
      }
   }
}
