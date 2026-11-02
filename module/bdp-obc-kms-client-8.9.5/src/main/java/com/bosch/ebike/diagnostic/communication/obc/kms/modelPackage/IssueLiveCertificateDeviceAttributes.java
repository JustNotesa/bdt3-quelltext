package com.bosch.ebike.diagnostic.communication.obc.kms.modelPackage;

import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\n\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001J\t\u0010\u0011\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007\u00a8\u0006\u0012",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/kms/modelPackage/IssueLiveCertificateDeviceAttributes;",
         "",
         "partNumber",
         "",
         "productCode",
         "(Ljava/lang/String;Ljava/lang/String;)V",
         "getPartNumber",
         "()Ljava/lang/String;",
         "getProductCode",
         "component1",
         "component2",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "bdp-obc-kms-client"
   }
)
public final class IssueLiveCertificateDeviceAttributes {
   @NotNull
   private final String partNumber;
   @NotNull
   private final String productCode;

   public IssueLiveCertificateDeviceAttributes(@Json(name = "partNumber") @NotNull String partNumber, @Json(name = "productCode") @NotNull String productCode) {
      super();
      Intrinsics.checkNotNullParameter(partNumber, "partNumber");
      Intrinsics.checkNotNullParameter(productCode, "productCode");
      this.partNumber = partNumber;
      this.productCode = productCode;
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
   public final String component1() {
      return this.partNumber;
   }

   @NotNull
   public final String component2() {
      return this.productCode;
   }

   @NotNull
   public final IssueLiveCertificateDeviceAttributes copy(
      @Json(name = "partNumber") @NotNull String partNumber, @Json(name = "productCode") @NotNull String productCode
   ) {
      Intrinsics.checkNotNullParameter(partNumber, "partNumber");
      Intrinsics.checkNotNullParameter(productCode, "productCode");
      return new IssueLiveCertificateDeviceAttributes(partNumber, productCode);
   }

   public static IssueLiveCertificateDeviceAttributes copy$default(IssueLiveCertificateDeviceAttributes self, String partNumber, String productCode, int mask, Object marker) {
      if ((mask & 1) != 0) {
         partNumber = self.partNumber;
      }

      if ((mask & 2) != 0) {
         productCode = self.productCode;
      }

      return self.copy(partNumber, productCode);
   }

   @NotNull
   @Override
   public String toString() {
      return "IssueLiveCertificateDeviceAttributes(partNumber=" + this.partNumber + ", productCode=" + this.productCode + ")";
   }

   @Override
   public int hashCode() {
      int result = this.partNumber.hashCode();
      return result * 31 + this.productCode.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof IssueLiveCertificateDeviceAttributes otherIssueLiveCertificateDeviceAttributes)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.partNumber, otherIssueLiveCertificateDeviceAttributes.partNumber) ? false : Intrinsics.areEqual(this.productCode, otherIssueLiveCertificateDeviceAttributes.productCode);
      }
   }
}
