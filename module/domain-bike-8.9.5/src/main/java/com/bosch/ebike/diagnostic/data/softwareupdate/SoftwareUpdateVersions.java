package com.bosch.ebike.diagnostic.data.softwareupdate;

import com.vdurmont.semver4j.Semver;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0002\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J-\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u00c6\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001J\t\u0010\u0016\u001a\u00020\u0006H\u00d6\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0017",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/data/softwareupdate/SoftwareUpdateVersions;",
         "",
         "before",
         "Lcom/vdurmont/semver4j/Semver;",
         "after",
         "localizedReleaseNotes",
         "",
         "(Lcom/vdurmont/semver4j/Semver;Lcom/vdurmont/semver4j/Semver;Ljava/lang/String;)V",
         "getAfter",
         "()Lcom/vdurmont/semver4j/Semver;",
         "getBefore",
         "getLocalizedReleaseNotes",
         "()Ljava/lang/String;",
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
         "domain-bike"
   }
)
public final class SoftwareUpdateVersions {
   @Nullable
   private final Semver before;
   @Nullable
   private final Semver after;
   @Nullable
   private final String localizedReleaseNotes;

   public SoftwareUpdateVersions(@Nullable Semver before, @Nullable Semver after, @Nullable String localizedReleaseNotes) {
      this.before = before;
      this.after = after;
      this.localizedReleaseNotes = localizedReleaseNotes;
   }

   @Nullable
   public final Semver getBefore() {
      return this.before;
   }

   @Nullable
   public final Semver getAfter() {
      return this.after;
   }

   @Nullable
   public final String getLocalizedReleaseNotes() {
      return this.localizedReleaseNotes;
   }

   @Nullable
   public final Semver component1() {
      return this.before;
   }

   @Nullable
   public final Semver component2() {
      return this.after;
   }

   @Nullable
   public final String component3() {
      return this.localizedReleaseNotes;
   }

   @NotNull
   public final SoftwareUpdateVersions copy(@Nullable Semver before, @Nullable Semver after, @Nullable String localizedReleaseNotes) {
      return new SoftwareUpdateVersions(before, after, localizedReleaseNotes);
   }

   public static SoftwareUpdateVersions copy$default(
      SoftwareUpdateVersions self, Semver before, Semver after, String localizedReleaseNotes, int mask, Object marker
   ) {
      if ((mask & 1) != 0) {
         before = self.before;
      }

      if ((mask & 2) != 0) {
         after = self.after;
      }

      if ((mask & 4) != 0) {
         localizedReleaseNotes = self.localizedReleaseNotes;
      }

      return self.copy(before, after, localizedReleaseNotes);
   }

   @NotNull
   @Override
   public String toString() {
      return "SoftwareUpdateVersions(before=" + this.before + ", after=" + this.after + ", localizedReleaseNotes=" + this.localizedReleaseNotes + ")";
   }

   @Override
   public int hashCode() {
      int result = this.before == null ? 0 : this.before.hashCode();
      result = result * 31 + (this.after == null ? 0 : this.after.hashCode());
      return result * 31 + (this.localizedReleaseNotes == null ? 0 : this.localizedReleaseNotes.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof SoftwareUpdateVersions otherVersions)) {
         return false;
      } else if (!Intrinsics.areEqual(this.before, otherVersions.before)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.after, otherVersions.after) ? false : Intrinsics.areEqual(this.localizedReleaseNotes, otherVersions.localizedReleaseNotes);
      }
   }
}
