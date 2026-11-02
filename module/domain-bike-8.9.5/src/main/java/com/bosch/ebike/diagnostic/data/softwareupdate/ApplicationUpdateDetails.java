package com.bosch.ebike.diagnostic.data.softwareupdate;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0006H\u00c6\u0003J+\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u00c6\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u00d6\u0003J\t\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001J\t\u0010\u0017\u001a\u00020\u0003H\u00d6\u0001R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0018",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/data/softwareupdate/ApplicationUpdateDetails;",
         "Lcom/bosch/ebike/diagnostic/data/softwareupdate/IApplicationUpdateDetails;",
         "longName",
         "",
         "appId",
         "versions",
         "Lcom/bosch/ebike/diagnostic/data/softwareupdate/SoftwareUpdateVersions;",
         "(Ljava/lang/String;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/data/softwareupdate/SoftwareUpdateVersions;)V",
         "getAppId",
         "()Ljava/lang/String;",
         "getLongName",
         "getVersions",
         "()Lcom/bosch/ebike/diagnostic/data/softwareupdate/SoftwareUpdateVersions;",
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
         "toString",
         "domain-bike"
   }
)
public final class ApplicationUpdateDetails implements IApplicationUpdateDetails {
   @Nullable
   private final String longName;
   @Nullable
   private final String appId;
   @NotNull
   private final SoftwareUpdateVersions versions;

   public ApplicationUpdateDetails(@Nullable String longName, @Nullable String appId, @NotNull SoftwareUpdateVersions versions) {
      super();
      Intrinsics.checkNotNullParameter(versions, "versions");
      this.longName = longName;
      this.appId = appId;
      this.versions = versions;
   }

   @Nullable
   @Override
   public String getLongName() {
      return this.longName;
   }

   @Nullable
   @Override
   public String getAppId() {
      return this.appId;
   }

   @NotNull
   @Override
   public SoftwareUpdateVersions getVersions() {
      return this.versions;
   }

   @Nullable
   public final String component1() {
      return this.getLongName();
   }

   @Nullable
   public final String component2() {
      return this.getAppId();
   }

   @NotNull
   public final SoftwareUpdateVersions component3() {
      return this.getVersions();
   }

   @NotNull
   public final ApplicationUpdateDetails copy(@Nullable String longName, @Nullable String appId, @NotNull SoftwareUpdateVersions versions) {
      Intrinsics.checkNotNullParameter(versions, "versions");
      return new ApplicationUpdateDetails(longName, appId, versions);
   }

   public static ApplicationUpdateDetails copy$default(
      ApplicationUpdateDetails self, String longName, String appId, SoftwareUpdateVersions versions, int mask, Object marker
   ) {
      if ((mask & 1) != 0) {
         longName = self.getLongName();
      }

      if ((mask & 2) != 0) {
         appId = self.getAppId();
      }

      if ((mask & 4) != 0) {
         versions = self.getVersions();
      }

      return self.copy(longName, appId, versions);
   }

   @NotNull
   @Override
   public String toString() {
      return "ApplicationUpdateDetails(longName=" + this.getLongName() + ", appId=" + this.getAppId() + ", versions=" + this.getVersions() + ")";
   }

   @Override
   public int hashCode() {
      int result = this.getLongName() == null ? 0 : this.getLongName().hashCode();
      result = result * 31 + (this.getAppId() == null ? 0 : this.getAppId().hashCode());
      return result * 31 + this.getVersions().hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof ApplicationUpdateDetails otherDetails)) {
         return false;
      } else if (!Intrinsics.areEqual(this.getLongName(), otherDetails.getLongName())) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.getAppId(), otherDetails.getAppId()) ? false : Intrinsics.areEqual(this.getVersions(), otherDetails.getVersions());
      }
   }
}
