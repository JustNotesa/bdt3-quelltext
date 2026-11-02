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
   d1 = "\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bc\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0001\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0014\b\u0001\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\t\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u000eJ\t\u0010\u0019\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u00c6\u0003J\u0015\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\tH\u00c6\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003Jg\u0010 \u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\u000e\b\u0003\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0014\b\u0003\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\t2\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010$\u001a\u00020%H\u00d6\u0001J\t\u0010&\u001a\u00020\u0003H\u00d6\u0001R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012\u00a8\u0006'",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/CreateSoftwareComponentRestModel;",
         "",
         "hexFile",
         "",
         "version",
         "compatibility",
         "",
         "Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/SoftwareComponentCompatibility;",
         "releaseNotesI18n",
         "",
         "Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/CreateSoftwareComponentRestModelReleaseNotesI18n;",
         "rsaFile",
         "fileSegmentSize",
         "internalDescription",
         "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V",
         "getCompatibility",
         "()Ljava/util/List;",
         "getFileSegmentSize",
         "()Ljava/lang/String;",
         "getHexFile",
         "getInternalDescription",
         "getReleaseNotesI18n",
         "()Ljava/util/Map;",
         "getRsaFile",
         "getVersion",
         "component1",
         "component2",
         "component3",
         "component4",
         "component5",
         "component6",
         "component7",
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
public final class CreateSoftwareComponentRestModel {
   @NotNull
   private final String hexFile;
   @NotNull
   private final String version;
   @NotNull
   private final List<SoftwareComponentCompatibility> compatibility;
   @NotNull
   private final Map<String, CreateSoftwareComponentRestModelReleaseNotesI18n> releaseNotesI18n;
   @Nullable
   private final String rsaFile;
   @Nullable
   private final String fileSegmentSize;
   @Nullable
   private final String internalDescription;

   public CreateSoftwareComponentRestModel(
      @Json(name = "hexFile") @NotNull String hexFile,
      @Json(name = "version") @NotNull String version,
      @Json(name = "compatibility") @NotNull List<SoftwareComponentCompatibility> compatibility,
      @Json(name = "releaseNotesI18n") @NotNull Map<String, CreateSoftwareComponentRestModelReleaseNotesI18n> releaseNotesI18n,
      @Json(name = "rsaFile") @Nullable String rsaFile,
      @Json(name = "fileSegmentSize") @Nullable String fileSegmentSize,
      @Json(name = "internalDescription") @Nullable String internalDescription
   ) {
      super();
      Intrinsics.checkNotNullParameter(hexFile, "hexFile");
      Intrinsics.checkNotNullParameter(version, "version");
      Intrinsics.checkNotNullParameter(compatibility, "compatibility");
      Intrinsics.checkNotNullParameter(releaseNotesI18n, "releaseNotesI18n");
      this.hexFile = hexFile;
      this.version = version;
      this.compatibility = compatibility;
      this.releaseNotesI18n = releaseNotesI18n;
      this.rsaFile = rsaFile;
      this.fileSegmentSize = fileSegmentSize;
      this.internalDescription = internalDescription;
   }

   public CreateSoftwareComponentRestModel(
      String hexFile, String version, List compatibility, Map releaseNotesI18n, String rsaFile, String fileSegmentSize, String internalDescription, int mask, DefaultConstructorMarker marker
   ) {
      this(hexFile, version, compatibility, releaseNotesI18n, ((mask & 16) != 0 ? null : rsaFile), ((mask & 32) != 0 ? null : fileSegmentSize), ((mask & 64) != 0 ? null : internalDescription));
   }

   @NotNull
   public final String getHexFile() {
      return this.hexFile;
   }

   @NotNull
   public final String getVersion() {
      return this.version;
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
   public final String getRsaFile() {
      return this.rsaFile;
   }

   @Nullable
   public final String getFileSegmentSize() {
      return this.fileSegmentSize;
   }

   @Nullable
   public final String getInternalDescription() {
      return this.internalDescription;
   }

   @NotNull
   public final String component1() {
      return this.hexFile;
   }

   @NotNull
   public final String component2() {
      return this.version;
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
      return this.rsaFile;
   }

   @Nullable
   public final String component6() {
      return this.fileSegmentSize;
   }

   @Nullable
   public final String component7() {
      return this.internalDescription;
   }

   @NotNull
   public final CreateSoftwareComponentRestModel copy(
      @Json(name = "hexFile") @NotNull String hexFile,
      @Json(name = "version") @NotNull String version,
      @Json(name = "compatibility") @NotNull List<SoftwareComponentCompatibility> compatibility,
      @Json(name = "releaseNotesI18n") @NotNull Map<String, CreateSoftwareComponentRestModelReleaseNotesI18n> releaseNotesI18n,
      @Json(name = "rsaFile") @Nullable String rsaFile,
      @Json(name = "fileSegmentSize") @Nullable String fileSegmentSize,
      @Json(name = "internalDescription") @Nullable String internalDescription
   ) {
      Intrinsics.checkNotNullParameter(hexFile, "hexFile");
      Intrinsics.checkNotNullParameter(version, "version");
      Intrinsics.checkNotNullParameter(compatibility, "compatibility");
      Intrinsics.checkNotNullParameter(releaseNotesI18n, "releaseNotesI18n");
      return new CreateSoftwareComponentRestModel(hexFile, version, compatibility, releaseNotesI18n, rsaFile, fileSegmentSize, internalDescription);
   }

   public static CreateSoftwareComponentRestModel copy$default(
      CreateSoftwareComponentRestModel self, String hexFile, String version, List compatibility, Map releaseNotesI18n, String rsaFile, String fileSegmentSize, String internalDescription, int mask, Object marker
   ) {
      if ((mask & 1) != 0) {
         hexFile = self.hexFile;
      }

      if ((mask & 2) != 0) {
         version = self.version;
      }

      if ((mask & 4) != 0) {
         compatibility = self.compatibility;
      }

      if ((mask & 8) != 0) {
         releaseNotesI18n = self.releaseNotesI18n;
      }

      if ((mask & 16) != 0) {
         rsaFile = self.rsaFile;
      }

      if ((mask & 32) != 0) {
         fileSegmentSize = self.fileSegmentSize;
      }

      if ((mask & 64) != 0) {
         internalDescription = self.internalDescription;
      }

      return self.copy(hexFile, version, compatibility, releaseNotesI18n, rsaFile, fileSegmentSize, internalDescription);
   }

   @NotNull
   @Override
   public String toString() {
      return "CreateSoftwareComponentRestModel(hexFile="
         + this.hexFile
         + ", version="
         + this.version
         + ", compatibility="
         + this.compatibility
         + ", releaseNotesI18n="
         + this.releaseNotesI18n
         + ", rsaFile="
         + this.rsaFile
         + ", fileSegmentSize="
         + this.fileSegmentSize
         + ", internalDescription="
         + this.internalDescription
         + ')';
   }

   @Override
   public int hashCode() {
      int result = this.hexFile.hashCode();
      result = result * 31 + this.version.hashCode();
      result = result * 31 + this.compatibility.hashCode();
      result = result * 31 + this.releaseNotesI18n.hashCode();
      result = result * 31 + (this.rsaFile == null ? 0 : this.rsaFile.hashCode());
      result = result * 31 + (this.fileSegmentSize == null ? 0 : this.fileSegmentSize.hashCode());
      return result * 31 + (this.internalDescription == null ? 0 : this.internalDescription.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof CreateSoftwareComponentRestModel)) {
         return false;
      } else {
         CreateSoftwareComponentRestModel otherModel = (CreateSoftwareComponentRestModel)other;
         if (!Intrinsics.areEqual(this.hexFile, otherModel.hexFile)) {
            return false;
         } else if (!Intrinsics.areEqual(this.version, otherModel.version)) {
            return false;
         } else if (!Intrinsics.areEqual(this.compatibility, otherModel.compatibility)) {
            return false;
         } else if (!Intrinsics.areEqual(this.releaseNotesI18n, otherModel.releaseNotesI18n)) {
            return false;
         } else if (!Intrinsics.areEqual(this.rsaFile, otherModel.rsaFile)) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.fileSegmentSize, otherModel.fileSegmentSize)
               ? false
               : Intrinsics.areEqual(this.internalDescription, otherModel.internalDescription);
         }
      }
   }
}
