package com.bosch.ebike.diagnostic.data.softwareupdate;

import com.bosch.ebike.diagnostic.common.common.data.EConnectedState;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import com.vdurmont.semver4j.Semver;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0002\u0010\u000bJ\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0096\u0002J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0007H\u0016R\u0013\u0010\n\u001a\u0004\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\r\u00a8\u0006\u0018",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/data/softwareupdate/BikeUpdateComponentInfoBes3;",
         "Lcom/bosch/ebike/diagnostic/data/softwareupdate/BikeUpdateComponentInfo;",
         "connectedState",
         "Lcom/bosch/ebike/diagnostic/common/common/data/EConnectedState;",
         "typeVariant",
         "Lcom/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE_VARIANT;",
         "productCode",
         "",
         "softwareVersion",
         "Lcom/vdurmont/semver4j/Semver;",
         "hardwareSoftwareVersion",
         "(Lcom/bosch/ebike/diagnostic/common/common/data/EConnectedState;Lcom/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE_VARIANT;Ljava/lang/String;Lcom/vdurmont/semver4j/Semver;Lcom/vdurmont/semver4j/Semver;)V",
         "getHardwareSoftwareVersion",
         "()Lcom/vdurmont/semver4j/Semver;",
         "getProductCode",
         "()Ljava/lang/String;",
         "getSoftwareVersion",
         "equals",
         "",
         "other",
         "",
         "hashCode",
         "",
         "toString",
         "domain-bike"
   }
)
public final class BikeUpdateComponentInfoBes3 extends BikeUpdateComponentInfo {
   @Nullable
   private final String productCode;
   @Nullable
   private final Semver softwareVersion;
   @Nullable
   private final Semver hardwareSoftwareVersion;

   public BikeUpdateComponentInfoBes3(
      @NotNull EConnectedState connectedState,
      @NotNull TYPE_VARIANT typeVariant,
      @Nullable String productCode,
      @Nullable Semver softwareVersion,
      @Nullable Semver hardwareSoftwareVersion
   ) {
      super(connectedState, typeVariant, null);
      Intrinsics.checkNotNullParameter(connectedState, "connectedState");
      Intrinsics.checkNotNullParameter(typeVariant, "typeVariant");
      this.productCode = productCode;
      this.softwareVersion = softwareVersion;
      this.hardwareSoftwareVersion = hardwareSoftwareVersion;
   }

   public BikeUpdateComponentInfoBes3(EConnectedState connectedState, TYPE_VARIANT typeVariant, String productCode, Semver softwareVersion, Semver hardwareSoftwareVersion, int mask, DefaultConstructorMarker marker) {
      this(connectedState, typeVariant, ((mask & 4) != 0 ? null : productCode), ((mask & 8) != 0 ? null : softwareVersion), ((mask & 16) != 0 ? null : hardwareSoftwareVersion));
   }

   @Nullable
   public final String getProductCode() {
      return this.productCode;
   }

   @Nullable
   public final Semver getSoftwareVersion() {
      return this.softwareVersion;
   }

   @Nullable
   public final Semver getHardwareSoftwareVersion() {
      return this.hardwareSoftwareVersion;
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof BikeUpdateComponentInfoBes3)) {
         return false;
      } else if (!super.equals(other)) {
         return false;
      } else if (!Intrinsics.areEqual(this.productCode, ((BikeUpdateComponentInfoBes3)other).productCode)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.softwareVersion, ((BikeUpdateComponentInfoBes3)other).softwareVersion)
            ? false
            : Intrinsics.areEqual(this.hardwareSoftwareVersion, ((BikeUpdateComponentInfoBes3)other).hardwareSoftwareVersion);
      }
   }

   @Override
   public int hashCode() {
      int result = super.hashCode();
      result = 31 * result + (this.productCode != null ? this.productCode.hashCode() : 0);
      result = 31 * result + (this.softwareVersion != null ? this.softwareVersion.hashCode() : 0);
      return 31 * result + (this.hardwareSoftwareVersion != null ? this.hardwareSoftwareVersion.hashCode() : 0);
   }

   @NotNull
   @Override
   public String toString() {
      return "BikeUpdateComponentInfoBes3(productCode="
         + this.productCode
         + ", softwareVersion="
         + this.softwareVersion
         + ", hardwareSoftwareVersion="
         + this.hardwareSoftwareVersion
         + ") "
         + super.toString();
   }
}
