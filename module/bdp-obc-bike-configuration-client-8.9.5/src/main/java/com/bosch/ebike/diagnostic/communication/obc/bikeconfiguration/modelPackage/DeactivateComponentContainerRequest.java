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
   d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J;\u0010\u0014\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00032\b\b\u0003\u0010\u0006\u001a\u00020\u00032\b\b\u0003\u0010\u0007\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0018\u001a\u00020\u0019H\u00d6\u0001J\t\u0010\u001a\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n\u00a8\u0006\u001b",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/bikeconfiguration/modelPackage/DeactivateComponentContainerRequest;",
         "",
         "serialNumber",
         "",
         "partNumber",
         "productCode",
         "softwareVersion",
         "hardwareSoftwareVersion",
         "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V",
         "getHardwareSoftwareVersion",
         "()Ljava/lang/String;",
         "getPartNumber",
         "getProductCode",
         "getSerialNumber",
         "getSoftwareVersion",
         "component1",
         "component2",
         "component3",
         "component4",
         "component5",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "bdp-obc-bike-configuration-client"
   }
)
public final class DeactivateComponentContainerRequest {
   @NotNull
   private final String serialNumber;
   @NotNull
   private final String partNumber;
   @NotNull
   private final String productCode;
   @NotNull
   private final String softwareVersion;
   @NotNull
   private final String hardwareSoftwareVersion;

   public DeactivateComponentContainerRequest(
      @Json(name = "serialNumber") @NotNull String serialNumber,
      @Json(name = "partNumber") @NotNull String partNumber,
      @Json(name = "productCode") @NotNull String productCode,
      @Json(name = "softwareVersion") @NotNull String softwareVersion,
      @Json(name = "hardwareSoftwareVersion") @NotNull String hardwareSoftwareVersion
   ) {
      super();
      Intrinsics.checkNotNullParameter(serialNumber, "serialNumber");
      Intrinsics.checkNotNullParameter(partNumber, "partNumber");
      Intrinsics.checkNotNullParameter(productCode, "productCode");
      Intrinsics.checkNotNullParameter(softwareVersion, "softwareVersion");
      Intrinsics.checkNotNullParameter(hardwareSoftwareVersion, "hardwareSoftwareVersion");
      this.serialNumber = serialNumber;
      this.partNumber = partNumber;
      this.productCode = productCode;
      this.softwareVersion = softwareVersion;
      this.hardwareSoftwareVersion = hardwareSoftwareVersion;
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
   public final String component1() {
      return this.serialNumber;
   }

   @NotNull
   public final String component2() {
      return this.partNumber;
   }

   @NotNull
   public final String component3() {
      return this.productCode;
   }

   @NotNull
   public final String component4() {
      return this.softwareVersion;
   }

   @NotNull
   public final String component5() {
      return this.hardwareSoftwareVersion;
   }

   @NotNull
   public final DeactivateComponentContainerRequest copy(
      @Json(name = "serialNumber") @NotNull String serialNumber,
      @Json(name = "partNumber") @NotNull String partNumber,
      @Json(name = "productCode") @NotNull String productCode,
      @Json(name = "softwareVersion") @NotNull String softwareVersion,
      @Json(name = "hardwareSoftwareVersion") @NotNull String hardwareSoftwareVersion
   ) {
      Intrinsics.checkNotNullParameter(serialNumber, "serialNumber");
      Intrinsics.checkNotNullParameter(partNumber, "partNumber");
      Intrinsics.checkNotNullParameter(productCode, "productCode");
      Intrinsics.checkNotNullParameter(softwareVersion, "softwareVersion");
      Intrinsics.checkNotNullParameter(hardwareSoftwareVersion, "hardwareSoftwareVersion");
      return new DeactivateComponentContainerRequest(serialNumber, partNumber, productCode, softwareVersion, hardwareSoftwareVersion);
   }

   public static DeactivateComponentContainerRequest copy$default(
      DeactivateComponentContainerRequest request, String serialNumber, String partNumber, String productCode, String softwareVersion, String hardwareSoftwareVersion, int mask, Object marker
   ) {
      if ((mask & 1) != 0) {
         serialNumber = request.serialNumber;
      }

      if ((mask & 2) != 0) {
         partNumber = request.partNumber;
      }

      if ((mask & 4) != 0) {
         productCode = request.productCode;
      }

      if ((mask & 8) != 0) {
         softwareVersion = request.softwareVersion;
      }

      if ((mask & 16) != 0) {
         hardwareSoftwareVersion = request.hardwareSoftwareVersion;
      }

      return request.copy(serialNumber, partNumber, productCode, softwareVersion, hardwareSoftwareVersion);
   }

   @NotNull
   @Override
   public String toString() {
      return "DeactivateComponentContainerRequest(serialNumber="
         + this.serialNumber
         + ", partNumber="
         + this.partNumber
         + ", productCode="
         + this.productCode
         + ", softwareVersion="
         + this.softwareVersion
         + ", hardwareSoftwareVersion="
         + this.hardwareSoftwareVersion
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.serialNumber.hashCode();
      result = result * 31 + this.partNumber.hashCode();
      result = result * 31 + this.productCode.hashCode();
      result = result * 31 + this.softwareVersion.hashCode();
      return result * 31 + this.hardwareSoftwareVersion.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof DeactivateComponentContainerRequest otherRequest)) {
         return false;
      } else if (!Intrinsics.areEqual(this.serialNumber, otherRequest.serialNumber)) {
         return false;
      } else if (!Intrinsics.areEqual(this.partNumber, otherRequest.partNumber)) {
         return false;
      } else if (!Intrinsics.areEqual(this.productCode, otherRequest.productCode)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.softwareVersion, otherRequest.softwareVersion)
            ? false
            : Intrinsics.areEqual(this.hardwareSoftwareVersion, otherRequest.hardwareSoftwareVersion);
      }
   }
}
