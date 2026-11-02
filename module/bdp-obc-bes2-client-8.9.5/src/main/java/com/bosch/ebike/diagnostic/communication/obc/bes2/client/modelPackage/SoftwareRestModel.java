package com.bosch.ebike.diagnostic.communication.obc.bes2.client.modelPackage;

import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0001\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\tH\u00c6\u0003J;\u0010\u0018\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u00032\b\b\u0003\u0010\u0007\u001a\u00020\u00032\b\b\u0003\u0010\b\u001a\u00020\tH\u00c6\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001c\u001a\u00020\u001dH\u00d6\u0001J\t\u0010\u001e\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000e\u00a8\u0006\u001f",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/SoftwareRestModel;",
         "",
         "productCode",
         "",
         "type",
         "Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/SoftwareComponentType;",
         "version",
         "releaseNotesI18n",
         "files",
         "Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/SoftwareRestModelFiles;",
         "(Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/SoftwareComponentType;Ljava/lang/String;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/SoftwareRestModelFiles;)V",
         "getFiles",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/SoftwareRestModelFiles;",
         "getProductCode",
         "()Ljava/lang/String;",
         "getReleaseNotesI18n",
         "getType",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/SoftwareComponentType;",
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
public final class SoftwareRestModel {
   @NotNull
   private final String productCode;
   @NotNull
   private final SoftwareComponentType type;
   @NotNull
   private final String version;
   @NotNull
   private final String releaseNotesI18n;
   @NotNull
   private final SoftwareRestModelFiles files;

   public SoftwareRestModel(
      @Json(name = "productCode") @NotNull String productCode,
      @Json(name = "type") @NotNull SoftwareComponentType type,
      @Json(name = "version") @NotNull String version,
      @Json(name = "releaseNotesI18n") @NotNull String releaseNotesI18n,
      @Json(name = "files") @NotNull SoftwareRestModelFiles files
   ) {
      super();
      Intrinsics.checkNotNullParameter(productCode, "productCode");
      Intrinsics.checkNotNullParameter(type, "type");
      Intrinsics.checkNotNullParameter(version, "version");
      Intrinsics.checkNotNullParameter(releaseNotesI18n, "releaseNotesI18n");
      Intrinsics.checkNotNullParameter(files, "files");
      this.productCode = productCode;
      this.type = type;
      this.version = version;
      this.releaseNotesI18n = releaseNotesI18n;
      this.files = files;
   }

   @NotNull
   public final String getProductCode() {
      return this.productCode;
   }

   @NotNull
   public final SoftwareComponentType getType() {
      return this.type;
   }

   @NotNull
   public final String getVersion() {
      return this.version;
   }

   @NotNull
   public final String getReleaseNotesI18n() {
      return this.releaseNotesI18n;
   }

   @NotNull
   public final SoftwareRestModelFiles getFiles() {
      return this.files;
   }

   @NotNull
   public final String component1() {
      return this.productCode;
   }

   @NotNull
   public final SoftwareComponentType component2() {
      return this.type;
   }

   @NotNull
   public final String component3() {
      return this.version;
   }

   @NotNull
   public final String component4() {
      return this.releaseNotesI18n;
   }

   @NotNull
   public final SoftwareRestModelFiles component5() {
      return this.files;
   }

   @NotNull
   public final SoftwareRestModel copy(
      @Json(name = "productCode") @NotNull String productCode,
      @Json(name = "type") @NotNull SoftwareComponentType type,
      @Json(name = "version") @NotNull String version,
      @Json(name = "releaseNotesI18n") @NotNull String releaseNotesI18n,
      @Json(name = "files") @NotNull SoftwareRestModelFiles files
   ) {
      Intrinsics.checkNotNullParameter(productCode, "productCode");
      Intrinsics.checkNotNullParameter(type, "type");
      Intrinsics.checkNotNullParameter(version, "version");
      Intrinsics.checkNotNullParameter(releaseNotesI18n, "releaseNotesI18n");
      Intrinsics.checkNotNullParameter(files, "files");
      return new SoftwareRestModel(productCode, type, version, releaseNotesI18n, files);
   }

   public static SoftwareRestModel copy$default(
      SoftwareRestModel self, String productCode, SoftwareComponentType type, String version, String releaseNotesI18n, SoftwareRestModelFiles files, int mask, Object marker
   ) {
      if ((mask & 1) != 0) {
         productCode = self.productCode;
      }

      if ((mask & 2) != 0) {
         type = self.type;
      }

      if ((mask & 4) != 0) {
         version = self.version;
      }

      if ((mask & 8) != 0) {
         releaseNotesI18n = self.releaseNotesI18n;
      }

      if ((mask & 16) != 0) {
         files = self.files;
      }

      return self.copy(productCode, type, version, releaseNotesI18n, files);
   }

   @NotNull
   @Override
   public String toString() {
      return "SoftwareRestModel(productCode="
         + this.productCode
         + ", type="
         + this.type
         + ", version="
         + this.version
         + ", releaseNotesI18n="
         + this.releaseNotesI18n
         + ", files="
         + this.files
         + ')';
   }

   @Override
   public int hashCode() {
      int result = this.productCode.hashCode();
      result = result * 31 + this.type.hashCode();
      result = result * 31 + this.version.hashCode();
      result = result * 31 + this.releaseNotesI18n.hashCode();
      return result * 31 + this.files.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof SoftwareRestModel)) {
         return false;
      } else {
         SoftwareRestModel otherModel = (SoftwareRestModel)other;
         if (!Intrinsics.areEqual(this.productCode, otherModel.productCode)) {
            return false;
         } else if (this.type != otherModel.type) {
            return false;
         } else if (!Intrinsics.areEqual(this.version, otherModel.version)) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.releaseNotesI18n, otherModel.releaseNotesI18n) ? false : Intrinsics.areEqual(this.files, otherModel.files);
         }
      }
   }
}
