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
   d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J3\u0010\u0011\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001J\t\u0010\u0017\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t\u00a8\u0006\u0018",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/UpdateSetBikeComponent;",
         "",
         "productCode",
         "",
         "softwareVersion",
         "hardwareVersion",
         "productLine",
         "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V",
         "getHardwareVersion",
         "()Ljava/lang/String;",
         "getProductCode",
         "getProductLine",
         "getSoftwareVersion",
         "component1",
         "component2",
         "component3",
         "component4",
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
public final class UpdateSetBikeComponent {
   @NotNull
   private final String productCode;
   @NotNull
   private final String softwareVersion;
   @NotNull
   private final String hardwareVersion;
   @Nullable
   private final String productLine;

   public UpdateSetBikeComponent(
      @Json(name = "productCode") @NotNull String productCode,
      @Json(name = "softwareVersion") @NotNull String softwareVersion,
      @Json(name = "hardwareVersion") @NotNull String hardwareVersion,
      @Json(name = "productLine") @Nullable String productLine
   ) {
      super();
      Intrinsics.checkNotNullParameter(productCode, "productCode");
      Intrinsics.checkNotNullParameter(softwareVersion, "softwareVersion");
      Intrinsics.checkNotNullParameter(hardwareVersion, "hardwareVersion");
      this.productCode = productCode;
      this.softwareVersion = softwareVersion;
      this.hardwareVersion = hardwareVersion;
      this.productLine = productLine;
   }

   public UpdateSetBikeComponent(String productCode, String softwareVersion, String hardwareVersion, String productLine, int mask, DefaultConstructorMarker marker) {
      this(productCode, softwareVersion, hardwareVersion, ((mask & 8) != 0 ? null : productLine));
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
      return this.softwareVersion;
   }

   @NotNull
   public final String component3() {
      return this.hardwareVersion;
   }

   @Nullable
   public final String component4() {
      return this.productLine;
   }

   @NotNull
   public final UpdateSetBikeComponent copy(
      @Json(name = "productCode") @NotNull String productCode,
      @Json(name = "softwareVersion") @NotNull String softwareVersion,
      @Json(name = "hardwareVersion") @NotNull String hardwareVersion,
      @Json(name = "productLine") @Nullable String productLine
   ) {
      Intrinsics.checkNotNullParameter(productCode, "productCode");
      Intrinsics.checkNotNullParameter(softwareVersion, "softwareVersion");
      Intrinsics.checkNotNullParameter(hardwareVersion, "hardwareVersion");
      return new UpdateSetBikeComponent(productCode, softwareVersion, hardwareVersion, productLine);
   }

   public static UpdateSetBikeComponent copy$default(UpdateSetBikeComponent self, String productCode, String softwareVersion, String hardwareVersion, String productLine, int mask, Object marker) {
      if ((mask & 1) != 0) {
         productCode = self.productCode;
      }

      if ((mask & 2) != 0) {
         softwareVersion = self.softwareVersion;
      }

      if ((mask & 4) != 0) {
         hardwareVersion = self.hardwareVersion;
      }

      if ((mask & 8) != 0) {
         productLine = self.productLine;
      }

      return self.copy(productCode, softwareVersion, hardwareVersion, productLine);
   }

   @NotNull
   @Override
   public String toString() {
      return "UpdateSetBikeComponent(productCode="
         + this.productCode
         + ", softwareVersion="
         + this.softwareVersion
         + ", hardwareVersion="
         + this.hardwareVersion
         + ", productLine="
         + this.productLine
         + ')';
   }

   @Override
   public int hashCode() {
      int result = this.productCode.hashCode();
      result = result * 31 + this.softwareVersion.hashCode();
      result = result * 31 + this.hardwareVersion.hashCode();
      return result * 31 + (this.productLine == null ? 0 : this.productLine.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof UpdateSetBikeComponent)) {
         return false;
      } else {
         UpdateSetBikeComponent otherComponent = (UpdateSetBikeComponent)other;
         if (!Intrinsics.areEqual(this.productCode, otherComponent.productCode)) {
            return false;
         } else if (!Intrinsics.areEqual(this.softwareVersion, otherComponent.softwareVersion)) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.hardwareVersion, otherComponent.hardwareVersion) ? false : Intrinsics.areEqual(this.productLine, otherComponent.productLine);
         }
      }
   }
}
