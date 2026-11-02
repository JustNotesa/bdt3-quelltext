package com.bosch.ebike.diagnostic.communication.obc.bes2.client.modelPackage;

import com.squareup.moshi.Json;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0001\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0014\b\u0001\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b0\n\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0005H\u00c6\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u00c6\u0003J\u0015\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b0\nH\u00c6\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003JO\u0010\u001c\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\u000e\b\u0003\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0014\b\u0003\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b0\n2\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010 \u001a\u00020!H\u00d6\u0001J\t\u0010\"\u001a\u00020\u0003H\u00d6\u0001R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001d\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b0\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013\u00a8\u0006#",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/SoftwareComponentRestModel;",
         "",
         "version",
         "",
         "files",
         "Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/SoftwareComponentRestModelFiles;",
         "compatibility",
         "",
         "Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/SoftwareComponentCompatibility;",
         "releaseNotesI18n",
         "",
         "Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/CreateSoftwareComponentRestModelReleaseNotesI18n;",
         "internalDescription",
         "(Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/SoftwareComponentRestModelFiles;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;)V",
         "getCompatibility",
         "()Ljava/util/List;",
         "getFiles",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/SoftwareComponentRestModelFiles;",
         "getInternalDescription",
         "()Ljava/lang/String;",
         "getReleaseNotesI18n",
         "()Ljava/util/Map;",
         "getVersion",
         "component1",
         "component2",
         "component3",
         "component4",
         "component5",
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
public final class SoftwareComponentRestModel {
   @NotNull
   private final String version;
   @NotNull
   private final SoftwareComponentRestModelFiles files;
   @NotNull
   private final List<SoftwareComponentCompatibility> compatibility;
   @NotNull
   private final Map<String, CreateSoftwareComponentRestModelReleaseNotesI18n> releaseNotesI18n;
   @Nullable
   private final String internalDescription;

   public SoftwareComponentRestModel(
      @Json(name = "version") @NotNull String version,
      @Json(name = "files") @NotNull SoftwareComponentRestModelFiles files,
      @Json(name = "compatibility") @NotNull List<SoftwareComponentCompatibility> compatibility,
      @Json(name = "releaseNotesI18n") @NotNull Map<String, CreateSoftwareComponentRestModelReleaseNotesI18n> releaseNotesI18n,
      @Json(name = "internalDescription") @Nullable String internalDescription
   ) {
      super();
      Intrinsics.checkNotNullParameter(version, "version");
      Intrinsics.checkNotNullParameter(files, "files");
      Intrinsics.checkNotNullParameter(compatibility, "compatibility");
      Intrinsics.checkNotNullParameter(releaseNotesI18n, "releaseNotesI18n");
      this.version = version;
      this.files = files;
      this.compatibility = compatibility;
      this.releaseNotesI18n = releaseNotesI18n;
      this.internalDescription = internalDescription;
   }

   public SoftwareComponentRestModel(
      String version, SoftwareComponentRestModelFiles files, List compatibility, Map releaseNotesI18n, String internalDescription, int mask, DefaultConstructorMarker marker
   ) {
      this(version, files, compatibility, releaseNotesI18n, ((mask & 16) != 0 ? null : internalDescription));
   }

   @NotNull
   public final String getVersion() {
      return this.version;
   }

   @NotNull
   public final SoftwareComponentRestModelFiles getFiles() {
      return this.files;
   }

   @NotNull
   public final List<SoftwareComponentCompatibility> getCompatibility() {
      return this.compatibility;
   }

   @NotNull
   public final Map<String, CreateSoftwareComponentRestModelReleaseNotesI18n> getReleaseNotesI18n() {
      return this.releaseNotesI18n;
   }

   @Nullable
   public final String getInternalDescription() {
      return this.internalDescription;
   }

   @NotNull
   public final String component1() {
      return this.version;
   }

   @NotNull
   public final SoftwareComponentRestModelFiles component2() {
      return this.files;
   }

   @NotNull
   public final List<SoftwareComponentCompatibility> component3() {
      return this.compatibility;
   }

   @NotNull
   public final Map<String, CreateSoftwareComponentRestModelReleaseNotesI18n> component4() {
      return this.releaseNotesI18n;
   }

   @Nullable
   public final String component5() {
      return this.internalDescription;
   }

   @NotNull
   public final SoftwareComponentRestModel copy(
      @Json(name = "version") @NotNull String version,
      @Json(name = "files") @NotNull SoftwareComponentRestModelFiles files,
      @Json(name = "compatibility") @NotNull List<SoftwareComponentCompatibility> compatibility,
      @Json(name = "releaseNotesI18n") @NotNull Map<String, CreateSoftwareComponentRestModelReleaseNotesI18n> releaseNotesI18n,
      @Json(name = "internalDescription") @Nullable String internalDescription
   ) {
      Intrinsics.checkNotNullParameter(version, "version");
      Intrinsics.checkNotNullParameter(files, "files");
      Intrinsics.checkNotNullParameter(compatibility, "compatibility");
      Intrinsics.checkNotNullParameter(releaseNotesI18n, "releaseNotesI18n");
      return new SoftwareComponentRestModel(version, files, compatibility, releaseNotesI18n, internalDescription);
   }

   public static SoftwareComponentRestModel copy$default(
      SoftwareComponentRestModel self, String version, SoftwareComponentRestModelFiles files, List compatibility, Map releaseNotesI18n, String internalDescription, int mask, Object marker
   ) {
      if ((mask & 1) != 0) {
         version = self.version;
      }

      if ((mask & 2) != 0) {
         files = self.files;
      }

      if ((mask & 4) != 0) {
         compatibility = self.compatibility;
      }

      if ((mask & 8) != 0) {
         releaseNotesI18n = self.releaseNotesI18n;
      }

      if ((mask & 16) != 0) {
         internalDescription = self.internalDescription;
      }

      return self.copy(version, files, compatibility, releaseNotesI18n, internalDescription);
   }

   @NotNull
   @Override
   public String toString() {
      return "SoftwareComponentRestModel(version="
         + this.version
         + ", files="
         + this.files
         + ", compatibility="
         + this.compatibility
         + ", releaseNotesI18n="
         + this.releaseNotesI18n
         + ", internalDescription="
         + this.internalDescription
         + ')';
   }

   @Override
   public int hashCode() {
      int result = this.version.hashCode();
      result = result * 31 + this.files.hashCode();
      result = result * 31 + this.compatibility.hashCode();
      result = result * 31 + this.releaseNotesI18n.hashCode();
      return result * 31 + (this.internalDescription == null ? 0 : this.internalDescription.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof SoftwareComponentRestModel)) {
         return false;
      } else {
         SoftwareComponentRestModel otherModel = (SoftwareComponentRestModel)other;
         if (!Intrinsics.areEqual(this.version, otherModel.version)) {
            return false;
         } else if (!Intrinsics.areEqual(this.files, otherModel.files)) {
            return false;
         } else if (!Intrinsics.areEqual(this.compatibility, otherModel.compatibility)) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.releaseNotesI18n, otherModel.releaseNotesI18n)
               ? false
               : Intrinsics.areEqual(this.internalDescription, otherModel.internalDescription);
         }
      }
   }
}
