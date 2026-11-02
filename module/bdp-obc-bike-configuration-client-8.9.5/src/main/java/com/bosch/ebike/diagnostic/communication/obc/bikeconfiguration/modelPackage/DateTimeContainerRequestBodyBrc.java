package com.bosch.ebike.diagnostic.communication.obc.bikeconfiguration.modelPackage;

import com.squareup.moshi.Json;
import java.time.OffsetDateTime;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0001\u0010\b\u001a\u00020\u0005\u0012\b\b\u0001\u0010\t\u001a\u00020\u0005\u0012\b\b\u0001\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u001b\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u001c\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u001d\u001a\u00020\u000bH\u00c6\u0003JO\u0010\u001e\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u00052\b\b\u0003\u0010\u0007\u001a\u00020\u00052\b\b\u0003\u0010\b\u001a\u00020\u00052\b\b\u0003\u0010\t\u001a\u00020\u00052\b\b\u0003\u0010\n\u001a\u00020\u000bH\u00c6\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\"\u001a\u00020\u0003H\u00d6\u0001J\t\u0010#\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\n\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\t\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010\u00a8\u0006$",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/bikeconfiguration/modelPackage/DateTimeContainerRequestBodyBrc;",
         "",
         "nonce",
         "",
         "productCode",
         "",
         "serialNumber",
         "partNumber",
         "softwareVersion",
         "hardwareSoftwareVersion",
         "currentDateTime",
         "Ljava/time/OffsetDateTime;",
         "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/time/OffsetDateTime;)V",
         "getCurrentDateTime",
         "()Ljava/time/OffsetDateTime;",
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
         "component7",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "toString",
         "bdp-obc-bike-configuration-client"
   }
)
public final class DateTimeContainerRequestBodyBrc {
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
   @NotNull
   private final OffsetDateTime currentDateTime;

   public DateTimeContainerRequestBodyBrc(
      @Json(name = "nonce") int nonce,
      @Json(name = "productCode") @NotNull String productCode,
      @Json(name = "serialNumber") @NotNull String serialNumber,
      @Json(name = "partNumber") @NotNull String partNumber,
      @Json(name = "softwareVersion") @NotNull String softwareVersion,
      @Json(name = "hardwareSoftwareVersion") @NotNull String hardwareSoftwareVersion,
      @Json(name = "currentDateTime") @NotNull OffsetDateTime currentDateTime
   ) {
      super();
      Intrinsics.checkNotNullParameter(productCode, "productCode");
      Intrinsics.checkNotNullParameter(serialNumber, "serialNumber");
      Intrinsics.checkNotNullParameter(partNumber, "partNumber");
      Intrinsics.checkNotNullParameter(softwareVersion, "softwareVersion");
      Intrinsics.checkNotNullParameter(hardwareSoftwareVersion, "hardwareSoftwareVersion");
      Intrinsics.checkNotNullParameter(currentDateTime, "currentDateTime");
      this.nonce = nonce;
      this.productCode = productCode;
      this.serialNumber = serialNumber;
      this.partNumber = partNumber;
      this.softwareVersion = softwareVersion;
      this.hardwareSoftwareVersion = hardwareSoftwareVersion;
      this.currentDateTime = currentDateTime;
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

   @NotNull
   public final OffsetDateTime getCurrentDateTime() {
      return this.currentDateTime;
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
   public final OffsetDateTime component7() {
      return this.currentDateTime;
   }

   @NotNull
   public final DateTimeContainerRequestBodyBrc copy(
      @Json(name = "nonce") int nonce,
      @Json(name = "productCode") @NotNull String productCode,
      @Json(name = "serialNumber") @NotNull String serialNumber,
      @Json(name = "partNumber") @NotNull String partNumber,
      @Json(name = "softwareVersion") @NotNull String softwareVersion,
      @Json(name = "hardwareSoftwareVersion") @NotNull String hardwareSoftwareVersion,
      @Json(name = "currentDateTime") @NotNull OffsetDateTime currentDateTime
   ) {
      Intrinsics.checkNotNullParameter(productCode, "productCode");
      Intrinsics.checkNotNullParameter(serialNumber, "serialNumber");
      Intrinsics.checkNotNullParameter(partNumber, "partNumber");
      Intrinsics.checkNotNullParameter(softwareVersion, "softwareVersion");
      Intrinsics.checkNotNullParameter(hardwareSoftwareVersion, "hardwareSoftwareVersion");
      Intrinsics.checkNotNullParameter(currentDateTime, "currentDateTime");
      return new DateTimeContainerRequestBodyBrc(nonce, productCode, serialNumber, partNumber, softwareVersion, hardwareSoftwareVersion, currentDateTime);
   }

   public static DateTimeContainerRequestBodyBrc copy$default(
      DateTimeContainerRequestBodyBrc requestBody,
      int nonce,
      String productCode,
      String serialNumber,
      String partNumber,
      String softwareVersion,
      String hardwareSoftwareVersion,
      OffsetDateTime currentDateTime,
      int mask,
      Object marker
   ) {
      if ((mask & 1) != 0) {
         nonce = requestBody.nonce;
      }

      if ((mask & 2) != 0) {
         productCode = requestBody.productCode;
      }

      if ((mask & 4) != 0) {
         serialNumber = requestBody.serialNumber;
      }

      if ((mask & 8) != 0) {
         partNumber = requestBody.partNumber;
      }

      if ((mask & 16) != 0) {
         softwareVersion = requestBody.softwareVersion;
      }

      if ((mask & 32) != 0) {
         hardwareSoftwareVersion = requestBody.hardwareSoftwareVersion;
      }

      if ((mask & 64) != 0) {
         currentDateTime = requestBody.currentDateTime;
      }

      return requestBody.copy(nonce, productCode, serialNumber, partNumber, softwareVersion, hardwareSoftwareVersion, currentDateTime);
   }

   @NotNull
   @Override
   public String toString() {
      return "DateTimeContainerRequestBodyBrc(nonce="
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
         + ", currentDateTime="
         + this.currentDateTime
         + ")";
   }

   @Override
   public int hashCode() {
      int result = Integer.hashCode(this.nonce);
      result = result * 31 + this.productCode.hashCode();
      result = result * 31 + this.serialNumber.hashCode();
      result = result * 31 + this.partNumber.hashCode();
      result = result * 31 + this.softwareVersion.hashCode();
      result = result * 31 + this.hardwareSoftwareVersion.hashCode();
      return result * 31 + this.currentDateTime.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof DateTimeContainerRequestBodyBrc otherBody)) {
         return false;
      } else if (this.nonce != otherBody.nonce) {
         return false;
      } else if (!Intrinsics.areEqual(this.productCode, otherBody.productCode)) {
         return false;
      } else if (!Intrinsics.areEqual(this.serialNumber, otherBody.serialNumber)) {
         return false;
      } else if (!Intrinsics.areEqual(this.partNumber, otherBody.partNumber)) {
         return false;
      } else if (!Intrinsics.areEqual(this.softwareVersion, otherBody.softwareVersion)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.hardwareSoftwareVersion, otherBody.hardwareSoftwareVersion)
            ? false
            : Intrinsics.areEqual(this.currentDateTime, otherBody.currentDateTime);
      }
   }
}
