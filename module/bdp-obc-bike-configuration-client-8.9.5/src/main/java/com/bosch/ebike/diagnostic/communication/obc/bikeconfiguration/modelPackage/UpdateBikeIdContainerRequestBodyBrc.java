package com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.modelPackage;

import com.squareup.moshi.Json;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\tH\u00c6\u0003JG\u0010\u0019\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00032\b\b\u0003\u0010\u0006\u001a\u00020\u00032\b\b\u0003\u0010\u0007\u001a\u00020\u00032\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\tH\u00c6\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001d\u001a\u00020\u001eH\u00d6\u0001J\t\u0010\u001f\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f\u00a8\u0006 ",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/bikeconfiguration/modelPackage/UpdateBikeIdContainerRequestBodyBrc;",
         "",
         "serialNumber",
         "",
         "partNumber",
         "productCode",
         "softwareVersion",
         "hardwareSoftwareVersion",
         "previousBikeId",
         "Ljava/util/UUID;",
         "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/UUID;)V",
         "getHardwareSoftwareVersion",
         "()Ljava/lang/String;",
         "getPartNumber",
         "getPreviousBikeId",
         "()Ljava/util/UUID;",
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
         "",
         "toString",
         "bdp-obc-bike-configuration-client"
   }
)
public final class UpdateBikeIdContainerRequestBodyBrc {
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
   @Nullable
   private final UUID previousBikeId;

   public UpdateBikeIdContainerRequestBodyBrc(
      @Json(name = "serialNumber") @NotNull String serialNumber,
      @Json(name = "partNumber") @NotNull String partNumber,
      @Json(name = "productCode") @NotNull String productCode,
      @Json(name = "softwareVersion") @NotNull String softwareVersion,
      @Json(name = "hardwareSoftwareVersion") @NotNull String hardwareSoftwareVersion,
      @Json(name = "previousBikeId") @Nullable UUID previousBikeId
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
      this.previousBikeId = previousBikeId;
   }

   public UpdateBikeIdContainerRequestBodyBrc(
      String serialNumber, String partNumber, String productCode, String softwareVersion, String hardwareSoftwareVersion, UUID previousBikeId, int mask, DefaultConstructorMarker marker
   ) {
      this(serialNumber, partNumber, productCode, softwareVersion, hardwareSoftwareVersion, ((mask & 32) != 0 ? null : previousBikeId));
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

   @Nullable
   public final UUID getPreviousBikeId() {
      return this.previousBikeId;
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

   @Nullable
   public final UUID component6() {
      return this.previousBikeId;
   }

   @NotNull
   public final UpdateBikeIdContainerRequestBodyBrc copy(
      @Json(name = "serialNumber") @NotNull String serialNumber,
      @Json(name = "partNumber") @NotNull String partNumber,
      @Json(name = "productCode") @NotNull String productCode,
      @Json(name = "softwareVersion") @NotNull String softwareVersion,
      @Json(name = "hardwareSoftwareVersion") @NotNull String hardwareSoftwareVersion,
      @Json(name = "previousBikeId") @Nullable UUID previousBikeId
   ) {
      Intrinsics.checkNotNullParameter(serialNumber, "serialNumber");
      Intrinsics.checkNotNullParameter(partNumber, "partNumber");
      Intrinsics.checkNotNullParameter(productCode, "productCode");
      Intrinsics.checkNotNullParameter(softwareVersion, "softwareVersion");
      Intrinsics.checkNotNullParameter(hardwareSoftwareVersion, "hardwareSoftwareVersion");
      return new UpdateBikeIdContainerRequestBodyBrc(serialNumber, partNumber, productCode, softwareVersion, hardwareSoftwareVersion, previousBikeId);
   }

   public static UpdateBikeIdContainerRequestBodyBrc copy$default(
      UpdateBikeIdContainerRequestBodyBrc requestBody, String serialNumber, String partNumber, String productCode, String softwareVersion, String hardwareSoftwareVersion, UUID previousBikeId, int mask, Object marker
   ) {
      if ((mask & 1) != 0) {
         serialNumber = requestBody.serialNumber;
      }

      if ((mask & 2) != 0) {
         partNumber = requestBody.partNumber;
      }

      if ((mask & 4) != 0) {
         productCode = requestBody.productCode;
      }

      if ((mask & 8) != 0) {
         softwareVersion = requestBody.softwareVersion;
      }

      if ((mask & 16) != 0) {
         hardwareSoftwareVersion = requestBody.hardwareSoftwareVersion;
      }

      if ((mask & 32) != 0) {
         previousBikeId = requestBody.previousBikeId;
      }

      return requestBody.copy(serialNumber, partNumber, productCode, softwareVersion, hardwareSoftwareVersion, previousBikeId);
   }

   @NotNull
   @Override
   public String toString() {
      return "UpdateBikeIdContainerRequestBodyBrc(serialNumber="
         + this.serialNumber
         + ", partNumber="
         + this.partNumber
         + ", productCode="
         + this.productCode
         + ", softwareVersion="
         + this.softwareVersion
         + ", hardwareSoftwareVersion="
         + this.hardwareSoftwareVersion
         + ", previousBikeId="
         + this.previousBikeId
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.serialNumber.hashCode();
      result = result * 31 + this.partNumber.hashCode();
      result = result * 31 + this.productCode.hashCode();
      result = result * 31 + this.softwareVersion.hashCode();
      result = result * 31 + this.hardwareSoftwareVersion.hashCode();
      return result * 31 + (this.previousBikeId == null ? 0 : this.previousBikeId.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof UpdateBikeIdContainerRequestBodyBrc otherBody)) {
         return false;
      } else if (!Intrinsics.areEqual(this.serialNumber, otherBody.serialNumber)) {
         return false;
      } else if (!Intrinsics.areEqual(this.partNumber, otherBody.partNumber)) {
         return false;
      } else if (!Intrinsics.areEqual(this.productCode, otherBody.productCode)) {
         return false;
      } else if (!Intrinsics.areEqual(this.softwareVersion, otherBody.softwareVersion)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.hardwareSoftwareVersion, otherBody.hardwareSoftwareVersion)
            ? false
            : Intrinsics.areEqual(this.previousBikeId, otherBody.previousBikeId);
      }
   }
}
