package com.bosch.ebike.diagnostic.communication.obc.bes2.client.modelPackage;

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
   d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J)\u0010\u000e\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b\u00a8\u0006\u0015",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/SoftwareComponentCompatibility;",
         "",
         "productCode",
         "",
         "hardwareVersion",
         "productLine",
         "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V",
         "getHardwareVersion",
         "()Ljava/lang/String;",
         "getProductCode",
         "getProductLine",
         "component1",
         "component2",
         "component3",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "bdp-obc-bes2-client"
   }
)
public final class SoftwareComponentCompatibility {
   @NotNull
   private final String productCode;
   @NotNull
   private final String hardwareVersion;
   @Nullable
   private final String productLine;

   public SoftwareComponentCompatibility(
      @Json(name = "productCode") @NotNull String productCode,
      @Json(name = "hardwareVersion") @NotNull String hardwareVersion,
      @Json(name = "productLine") @Nullable String productLine
   ) {
      super();
      Intrinsics.checkNotNullParameter(productCode, "productCode");
      Intrinsics.checkNotNullParameter(hardwareVersion, "hardwareVersion");
      this.productCode = productCode;
      this.hardwareVersion = hardwareVersion;
      this.productLine = productLine;
   }

   public SoftwareComponentCompatibility(String productCode, String hardwareVersion, String productLine, int mask, DefaultConstructorMarker marker) {
      this(productCode, hardwareVersion, ((mask & 4) != 0 ? null : productLine));
   }

   @NotNull
   public final String getProductCode() {
      return this.productCode;
   }

   @NotNull
   public final String getHardwareVersion() {
      return this.hardwareVersion;
   }

   @Nullable
   public final String getProductLine() {
      return this.productLine;
   }

   @NotNull
   public final String component1() {
      return this.productCode;
   }

   @NotNull
   public final String component2() {
      return this.hardwareVersion;
   }

   @Nullable
   public final String component3() {
      return this.productLine;
   }

   @NotNull
   public final SoftwareComponentCompatibility copy(
      @Json(name = "productCode") @NotNull String productCode,
      @Json(name = "hardwareVersion") @NotNull String hardwareVersion,
      @Json(name = "productLine") @Nullable String productLine
   ) {
      Intrinsics.checkNotNullParameter(productCode, "productCode");
      Intrinsics.checkNotNullParameter(hardwareVersion, "hardwareVersion");
      return new SoftwareComponentCompatibility(productCode, hardwareVersion, productLine);
   }

   public static SoftwareComponentCompatibility copy$default(SoftwareComponentCompatibility self, String productCode, String hardwareVersion, String productLine, int mask, Object marker) {
      if ((mask & 1) != 0) {
         productCode = self.productCode;
      }

      if ((mask & 2) != 0) {
         hardwareVersion = self.hardwareVersion;
      }

      if ((mask & 4) != 0) {
         productLine = self.productLine;
      }

      return self.copy(productCode, hardwareVersion, productLine);
   }

   @NotNull
   @Override
   public String toString() {
      return "SoftwareComponentCompatibility(productCode="
         + this.productCode
         + ", hardwareVersion="
         + this.hardwareVersion
         + ", productLine="
         + this.productLine
         + ')';
   }

   @Override
   public int hashCode() {
      int result = this.productCode.hashCode();
      result = result * 31 + this.hardwareVersion.hashCode();
      return result * 31 + (this.productLine == null ? 0 : this.productLine.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof SoftwareComponentCompatibility)) {
         return false;
      } else {
         SoftwareComponentCompatibility otherModel = (SoftwareComponentCompatibility)other;
         if (!Intrinsics.areEqual(this.productCode, otherModel.productCode)) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.hardwareVersion, otherModel.hardwareVersion) ? false : Intrinsics.areEqual(this.productLine, otherModel.productLine);
         }
      }
   }
}
