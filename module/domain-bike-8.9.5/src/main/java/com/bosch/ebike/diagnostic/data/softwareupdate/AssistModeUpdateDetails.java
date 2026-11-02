package com.bosch.ebike.diagnostic.data.softwareupdate;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u00a2\u0006\u0002\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0006H\u00c6\u0003J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\bH\u00c6\u0003\u00a2\u0006\u0002\u0010\fJ<\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bH\u00c6\u0001\u00a2\u0006\u0002\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u00d6\u0003J\t\u0010\u001a\u001a\u00020\u001bH\u00d6\u0001J\t\u0010\u001c\u001a\u00020\u0003H\u00d6\u0001R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b\u00a2\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u0007\u0010\fR\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010\u00a8\u0006\u001d",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/data/softwareupdate/AssistModeUpdateDetails;",
         "Lcom/bosch/ebike/diagnostic/data/softwareupdate/IApplicationUpdateDetails;",
         "longName",
         "",
         "appId",
         "versions",
         "Lcom/bosch/ebike/diagnostic/data/softwareupdate/SoftwareUpdateVersions;",
         "isActive",
         "",
         "(Ljava/lang/String;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/data/softwareupdate/SoftwareUpdateVersions;Ljava/lang/Boolean;)V",
         "getAppId",
         "()Ljava/lang/String;",
         "()Ljava/lang/Boolean;",
         "Ljava/lang/Boolean;",
         "getLongName",
         "getVersions",
         "()Lcom/bosch/ebike/diagnostic/data/softwareupdate/SoftwareUpdateVersions;",
         "component1",
         "component2",
         "component3",
         "component4",
         "copy",
         "(Ljava/lang/String;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/data/softwareupdate/SoftwareUpdateVersions;Ljava/lang/Boolean;)Lcom/bosch/ebike/diagnostic/data/softwareupdate/AssistModeUpdateDetails;",
         "equals",
         "other",
         "",
         "hashCode",
         "",
         "toString",
         "domain-bike"
   }
)
public final class AssistModeUpdateDetails implements IApplicationUpdateDetails {
   @Nullable
   private final String longName;
   @Nullable
   private final String appId;
   @NotNull
   private final SoftwareUpdateVersions versions;
   @Nullable
   private final Boolean isActive;

   public AssistModeUpdateDetails(@Nullable String longName, @Nullable String appId, @NotNull SoftwareUpdateVersions versions, @Nullable Boolean isActive) {
      super();
      Intrinsics.checkNotNullParameter(versions, "versions");
      this.longName = longName;
      this.appId = appId;
      this.versions = versions;
      this.isActive = isActive;
   }

   public AssistModeUpdateDetails(String longName, String appId, SoftwareUpdateVersions versions, Boolean isActive, int mask, DefaultConstructorMarker marker) {
      this(longName, appId, versions, ((mask & 8) != 0 ? null : isActive));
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
   public final Boolean isActive() {
      return this.isActive;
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

   @Nullable
   public final Boolean component4() {
      return this.isActive;
   }

   @NotNull
   public final AssistModeUpdateDetails copy(
      @Nullable String longName, @Nullable String appId, @NotNull SoftwareUpdateVersions versions, @Nullable Boolean isActive
   ) {
      Intrinsics.checkNotNullParameter(versions, "versions");
      return new AssistModeUpdateDetails(longName, appId, versions, isActive);
   }

   public static AssistModeUpdateDetails copy$default(
      AssistModeUpdateDetails self, String longName, String appId, SoftwareUpdateVersions versions, Boolean isActive, int mask, Object marker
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

      if ((mask & 8) != 0) {
         isActive = self.isActive;
      }

      return self.copy(longName, appId, versions, isActive);
   }

   @NotNull
   @Override
   public String toString() {
      return "AssistModeUpdateDetails(longName="
         + this.getLongName()
         + ", appId="
         + this.getAppId()
         + ", versions="
         + this.getVersions()
         + ", isActive="
         + this.isActive
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.getLongName() == null ? 0 : this.getLongName().hashCode();
      result = result * 31 + (this.getAppId() == null ? 0 : this.getAppId().hashCode());
      result = result * 31 + this.getVersions().hashCode();
      return result * 31 + (this.isActive == null ? 0 : this.isActive.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof AssistModeUpdateDetails otherDetails)) {
         return false;
      } else if (!Intrinsics.areEqual(this.getLongName(), otherDetails.getLongName())) {
         return false;
      } else if (!Intrinsics.areEqual(this.getAppId(), otherDetails.getAppId())) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.getVersions(), otherDetails.getVersions()) ? false : Intrinsics.areEqual(this.isActive, otherDetails.isActive);
      }
   }
}
