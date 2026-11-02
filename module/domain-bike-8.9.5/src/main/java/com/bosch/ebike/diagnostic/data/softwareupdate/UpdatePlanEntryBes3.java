package com.bosch.ebike.diagnostic.data.softwareupdate;

import com.bosch.ebike.diagnostic.feature.releaseset.IbdUpdateComponentId;
import com.vdurmont.semver4j.Semver;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007J\t\u0010\b\u001a\u00020\u0003H\u00c2\u0003J\t\u0010\t\u001a\u00020\u0003H\u00c2\u0003J\t\u0010\n\u001a\u00020\u0006H\u00c2\u0003J'\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u00c6\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u00d6\u0003J\t\u0010\u0010\u001a\u00020\u0011H\u00d6\u0001J\u0018\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0010\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\t\u0010\u0018\u001a\u00020\u0019H\u00d6\u0001R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001a",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/data/softwareupdate/UpdatePlanEntryBes3;",
         "Lcom/bosch/ebike/diagnostic/data/softwareupdate/IUpdatePlanEntryBes3;",
         "minimumRequiredSoftwareVersion",
         "Lcom/vdurmont/semver4j/Semver;",
         "hardwareSoftwareVersion",
         "productCodeRegex",
         "Lkotlin/text/Regex;",
         "(Lcom/vdurmont/semver4j/Semver;Lcom/vdurmont/semver4j/Semver;Lkotlin/text/Regex;)V",
         "component1",
         "component2",
         "component3",
         "copy",
         "equals",
         "",
         "other",
         "",
         "hashCode",
         "",
         "isApplicable",
         "id",
         "Lcom/bosch/ebike/diagnostic/feature/releaseset/IbdUpdateComponentId;",
         "c",
         "Lcom/bosch/ebike/diagnostic/data/softwareupdate/BikeUpdateComponentInfoBes3;",
         "isUpToDate",
         "toString",
         "",
         "domain-bike"
   }
)
public final class UpdatePlanEntryBes3 implements IUpdatePlanEntryBes3 {
   @NotNull
   private final Semver minimumRequiredSoftwareVersion;
   @NotNull
   private final Semver hardwareSoftwareVersion;
   @NotNull
   private final Regex productCodeRegex;

   public UpdatePlanEntryBes3(@NotNull Semver minimumRequiredSoftwareVersion, @NotNull Semver hardwareSoftwareVersion, @NotNull Regex productCodeRegex) {
      super();
      Intrinsics.checkNotNullParameter(minimumRequiredSoftwareVersion, "minimumRequiredSoftwareVersion");
      Intrinsics.checkNotNullParameter(hardwareSoftwareVersion, "hardwareSoftwareVersion");
      Intrinsics.checkNotNullParameter(productCodeRegex, "productCodeRegex");
      this.minimumRequiredSoftwareVersion = minimumRequiredSoftwareVersion;
      this.hardwareSoftwareVersion = hardwareSoftwareVersion;
      this.productCodeRegex = productCodeRegex;
   }

   public boolean isApplicable(@NotNull IbdUpdateComponentId id, @NotNull BikeUpdateComponentInfoBes3 c) {
      Intrinsics.checkNotNullParameter(id, "id");
      Intrinsics.checkNotNullParameter(c, "c");
      return c.getProductCode() != null
         && c.getHardwareSoftwareVersion() != null
         && this.productCodeRegex.matches(c.getProductCode())
         && Intrinsics.areEqual(c.getHardwareSoftwareVersion().getMajor(), this.hardwareSoftwareVersion.getMajor());
   }

   public boolean isUpToDate(@NotNull BikeUpdateComponentInfoBes3 c) {
      Intrinsics.checkNotNullParameter(c, "c");
      return c.getSoftwareVersion() != null
         && c.getSoftwareVersion().withClearedSuffixAndBuild().compareTo(this.minimumRequiredSoftwareVersion.withClearedSuffixAndBuild()) >= 0;
   }

   private final Semver component1() {
      return this.minimumRequiredSoftwareVersion;
   }

   private final Semver component2() {
      return this.hardwareSoftwareVersion;
   }

   private final Regex component3() {
      return this.productCodeRegex;
   }

   @NotNull
   public final UpdatePlanEntryBes3 copy(
      @NotNull Semver minimumRequiredSoftwareVersion, @NotNull Semver hardwareSoftwareVersion, @NotNull Regex productCodeRegex
   ) {
      Intrinsics.checkNotNullParameter(minimumRequiredSoftwareVersion, "minimumRequiredSoftwareVersion");
      Intrinsics.checkNotNullParameter(hardwareSoftwareVersion, "hardwareSoftwareVersion");
      Intrinsics.checkNotNullParameter(productCodeRegex, "productCodeRegex");
      return new UpdatePlanEntryBes3(minimumRequiredSoftwareVersion, hardwareSoftwareVersion, productCodeRegex);
   }

   public static UpdatePlanEntryBes3 copy$default(
      UpdatePlanEntryBes3 self, Semver minimumRequiredSoftwareVersion, Semver hardwareSoftwareVersion, Regex productCodeRegex, int mask, Object marker
   ) {
      if ((mask & 1) != 0) {
         minimumRequiredSoftwareVersion = self.minimumRequiredSoftwareVersion;
      }

      if ((mask & 2) != 0) {
         hardwareSoftwareVersion = self.hardwareSoftwareVersion;
      }

      if ((mask & 4) != 0) {
         productCodeRegex = self.productCodeRegex;
      }

      return self.copy(minimumRequiredSoftwareVersion, hardwareSoftwareVersion, productCodeRegex);
   }

   @NotNull
   @Override
   public String toString() {
      return "UpdatePlanEntryBes3(minimumRequiredSoftwareVersion="
         + this.minimumRequiredSoftwareVersion
         + ", hardwareSoftwareVersion="
         + this.hardwareSoftwareVersion
         + ", productCodeRegex="
         + this.productCodeRegex
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.minimumRequiredSoftwareVersion.hashCode();
      result = result * 31 + this.hardwareSoftwareVersion.hashCode();
      return result * 31 + this.productCodeRegex.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof UpdatePlanEntryBes3 otherEntryBes3)) {
         return false;
      } else if (!Intrinsics.areEqual(this.minimumRequiredSoftwareVersion, otherEntryBes3.minimumRequiredSoftwareVersion)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.hardwareSoftwareVersion, otherEntryBes3.hardwareSoftwareVersion)
            ? false
            : Intrinsics.areEqual(this.productCodeRegex, otherEntryBes3.productCodeRegex);
      }
   }
}
