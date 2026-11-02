package com.bosch.ebike.diagnostic.communication.obc.client.modelPackage;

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
   d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J-\u0010\u000e\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b\u00a8\u0006\u0015",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/ReleaseSetOemResponseAttributesUpdateArtifacts;",
         "",
         "productCode",
         "",
         "hardwareSoftwareVersion",
         "softwareVersion",
         "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V",
         "getHardwareSoftwareVersion",
         "()Ljava/lang/String;",
         "getProductCode",
         "getSoftwareVersion",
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
         "bdp-obc-client"
   }
)
public final class ReleaseSetOemResponseAttributesUpdateArtifacts {
   @Nullable
   private final String productCode;
   @Nullable
   private final String hardwareSoftwareVersion;
   @Nullable
   private final String softwareVersion;

   public ReleaseSetOemResponseAttributesUpdateArtifacts(
      @Json(name = "productCode") @Nullable String productCode,
      @Json(name = "hardwareSoftwareVersion") @Nullable String hardwareSoftwareVersion,
      @Json(name = "softwareVersion") @Nullable String softwareVersion
   ) {
      this.productCode = productCode;
      this.hardwareSoftwareVersion = hardwareSoftwareVersion;
      this.softwareVersion = softwareVersion;
   }

   public ReleaseSetOemResponseAttributesUpdateArtifacts(
      String productCode,
      String hardwareSoftwareVersion,
      String softwareVersion,
      int mask,
      DefaultConstructorMarker marker
   ) {
      this(
         (String)((mask & 1) != 0 ? null : productCode),
         (String)((mask & 2) != 0 ? null : hardwareSoftwareVersion),
         (String)((mask & 4) != 0 ? null : softwareVersion)
      );
   }

   @Nullable
   public final String getProductCode() {
      return this.productCode;
   }

   @Nullable
   public final String getHardwareSoftwareVersion() {
      return this.hardwareSoftwareVersion;
   }

   @Nullable
   public final String getSoftwareVersion() {
      return this.softwareVersion;
   }

   @Nullable
   public final String component1() {
      return this.productCode;
   }

   @Nullable
   public final String component2() {
      return this.hardwareSoftwareVersion;
   }

   @Nullable
   public final String component3() {
      return this.softwareVersion;
   }

   @NotNull
   public final ReleaseSetOemResponseAttributesUpdateArtifacts copy(
      @Json(name = "productCode") @Nullable String productCode,
      @Json(name = "hardwareSoftwareVersion") @Nullable String hardwareSoftwareVersion,
      @Json(name = "softwareVersion") @Nullable String softwareVersion
   ) {
      return new ReleaseSetOemResponseAttributesUpdateArtifacts(productCode, hardwareSoftwareVersion, softwareVersion);
   }

   public static ReleaseSetOemResponseAttributesUpdateArtifacts copy$default(
      ReleaseSetOemResponseAttributesUpdateArtifacts self,
      String productCode,
      String hardwareSoftwareVersion,
      String softwareVersion,
      int mask,
      Object marker
   ) {
      if ((mask & 1) != 0) {
         productCode = self.productCode;
      }

      if ((mask & 2) != 0) {
         hardwareSoftwareVersion = self.hardwareSoftwareVersion;
      }

      if ((mask & 4) != 0) {
         softwareVersion = self.softwareVersion;
      }

      return self.copy(productCode, hardwareSoftwareVersion, softwareVersion);
   }

   @NotNull
   @Override
   public String toString() {
      return "ReleaseSetOemResponseAttributesUpdateArtifacts(productCode="
         + this.productCode
         + ", hardwareSoftwareVersion="
         + this.hardwareSoftwareVersion
         + ", softwareVersion="
         + this.softwareVersion
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.productCode == null ? 0 : this.productCode.hashCode();
      result = result * 31 + (this.hardwareSoftwareVersion == null ? 0 : this.hardwareSoftwareVersion.hashCode());
      return result * 31 + (this.softwareVersion == null ? 0 : this.softwareVersion.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof ReleaseSetOemResponseAttributesUpdateArtifacts otherReleaseSetOemResponseAttributesUpdateArtifacts)) {
         return false;
      } else if (!Intrinsics.areEqual(this.productCode, otherReleaseSetOemResponseAttributesUpdateArtifacts.productCode)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.hardwareSoftwareVersion, otherReleaseSetOemResponseAttributesUpdateArtifacts.hardwareSoftwareVersion)
            ? false
            : Intrinsics.areEqual(this.softwareVersion, otherReleaseSetOemResponseAttributesUpdateArtifacts.softwareVersion);
      }
   }

   public ReleaseSetOemResponseAttributesUpdateArtifacts() {
      this(null, null, null, 7, null);
   }
}
