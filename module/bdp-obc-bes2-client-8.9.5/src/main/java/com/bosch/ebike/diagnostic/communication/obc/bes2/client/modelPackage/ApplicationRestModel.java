package com.bosch.ebike.diagnostic.communication.obc.bes2.client.modelPackage;

import com.squareup.moshi.Json;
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
   d1 = "\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u001e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bm\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\u0014\b\u0001\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\b\u0001\u0010\t\u001a\u00020\n\u0012\b\b\u0001\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0001\u0010\f\u001a\u00020\u0005\u0012\b\b\u0001\u0010\r\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u000e\u001a\u00020\u0005\u0012\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u00a2\u0006\u0002\u0010\u0011J\t\u0010!\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\"\u001a\u00020\u0005H\u00c6\u0003J\u0015\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007H\u00c6\u0003J\t\u0010$\u001a\u00020\nH\u00c6\u0003J\t\u0010%\u001a\u00020\u0005H\u00c6\u0003J\t\u0010&\u001a\u00020\u0005H\u00c6\u0003J\t\u0010'\u001a\u00020\u0005H\u00c6\u0003J\t\u0010(\u001a\u00020\u0005H\u00c6\u0003J\u0010\u0010)\u001a\u0004\u0018\u00010\u0010H\u00c6\u0003\u00a2\u0006\u0002\u0010\u001dJv\u0010*\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\u0014\b\u0003\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0003\u0010\t\u001a\u00020\n2\b\b\u0003\u0010\u000b\u001a\u00020\u00052\b\b\u0003\u0010\f\u001a\u00020\u00052\b\b\u0003\u0010\r\u001a\u00020\u00052\b\b\u0003\u0010\u000e\u001a\u00020\u00052\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u00c6\u0001\u00a2\u0006\u0002\u0010+J\u0013\u0010,\u001a\u00020\u00102\b\u0010-\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010.\u001a\u00020/H\u00d6\u0001J\t\u00100\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\f\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\r\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u000b\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u00a2\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u000e\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u0015\u00a8\u00061",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/ApplicationRestModel;",
         "",
         "files",
         "Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/SoftwareComponentRestModelFiles;",
         "version",
         "",
         "publicDescriptionI18n",
         "",
         "Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/DescriptionItem;",
         "bikeType",
         "Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/BikeType;",
         "productLine",
         "eBikeManufacturer",
         "eBikeModel",
         "variant",
         "supportsAbs",
         "",
         "(Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/SoftwareComponentRestModelFiles;Ljava/lang/String;Ljava/util/Map;Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/BikeType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V",
         "getBikeType",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/BikeType;",
         "getEBikeManufacturer",
         "()Ljava/lang/String;",
         "getEBikeModel",
         "getFiles",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/SoftwareComponentRestModelFiles;",
         "getProductLine",
         "getPublicDescriptionI18n",
         "()Ljava/util/Map;",
         "getSupportsAbs",
         "()Ljava/lang/Boolean;",
         "Ljava/lang/Boolean;",
         "getVariant",
         "getVersion",
         "component1",
         "component2",
         "component3",
         "component4",
         "component5",
         "component6",
         "component7",
         "component8",
         "component9",
         "copy",
         "(Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/SoftwareComponentRestModelFiles;Ljava/lang/String;Ljava/util/Map;Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/BikeType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/ApplicationRestModel;",
         "equals",
         "other",
         "hashCode",
         "",
         "toString",
         "bdp-obc-bes2-client"
   }
)
public final class ApplicationRestModel {
   @NotNull
   private final SoftwareComponentRestModelFiles files;
   @NotNull
   private final String version;
   @NotNull
   private final Map<String, DescriptionItem> publicDescriptionI18n;
   @NotNull
   private final BikeType bikeType;
   @NotNull
   private final String productLine;
   @NotNull
   private final String eBikeManufacturer;
   @NotNull
   private final String eBikeModel;
   @NotNull
   private final String variant;
   @Nullable
   private final Boolean supportsAbs;

   public ApplicationRestModel(
      @Json(name = "files") @NotNull SoftwareComponentRestModelFiles files,
      @Json(name = "version") @NotNull String version,
      @Json(name = "publicDescriptionI18n") @NotNull Map<String, DescriptionItem> publicDescriptionI18n,
      @Json(name = "bikeType") @NotNull BikeType bikeType,
      @Json(name = "productLine") @NotNull String productLine,
      @Json(name = "eBikeManufacturer") @NotNull String eBikeManufacturer,
      @Json(name = "eBikeModel") @NotNull String eBikeModel,
      @Json(name = "variant") @NotNull String variant,
      @Json(name = "supportsAbs") @Nullable Boolean supportsAbs
   ) {
      super();
      Intrinsics.checkNotNullParameter(files, "files");
      Intrinsics.checkNotNullParameter(version, "version");
      Intrinsics.checkNotNullParameter(publicDescriptionI18n, "publicDescriptionI18n");
      Intrinsics.checkNotNullParameter(bikeType, "bikeType");
      Intrinsics.checkNotNullParameter(productLine, "productLine");
      Intrinsics.checkNotNullParameter(eBikeManufacturer, "eBikeManufacturer");
      Intrinsics.checkNotNullParameter(eBikeModel, "eBikeModel");
      Intrinsics.checkNotNullParameter(variant, "variant");
      this.files = files;
      this.version = version;
      this.publicDescriptionI18n = publicDescriptionI18n;
      this.bikeType = bikeType;
      this.productLine = productLine;
      this.eBikeManufacturer = eBikeManufacturer;
      this.eBikeModel = eBikeModel;
      this.variant = variant;
      this.supportsAbs = supportsAbs;
   }

   public ApplicationRestModel(
      SoftwareComponentRestModelFiles files,
      String version,
      Map publicDescriptionI18n,
      BikeType bikeType,
      String productLine,
      String eBikeManufacturer,
      String eBikeModel,
      String variant,
      Boolean supportsAbs,
      int mask,
      DefaultConstructorMarker marker
   ) {
      this(files, version, publicDescriptionI18n, bikeType, productLine, eBikeManufacturer, eBikeModel, variant, ((mask & 256) != 0 ? null : supportsAbs));
   }

   @NotNull
   public final SoftwareComponentRestModelFiles getFiles() {
      return this.files;
   }

   @NotNull
   public final String getVersion() {
      return this.version;
   }

   @NotNull
   public final Map<String, DescriptionItem> getPublicDescriptionI18n() {
      return this.publicDescriptionI18n;
   }

   @NotNull
   public final BikeType getBikeType() {
      return this.bikeType;
   }

   @NotNull
   public final String getProductLine() {
      return this.productLine;
   }

   @NotNull
   public final String getEBikeManufacturer() {
      return this.eBikeManufacturer;
   }

   @NotNull
   public final String getEBikeModel() {
      return this.eBikeModel;
   }

   @NotNull
   public final String getVariant() {
      return this.variant;
   }

   @Nullable
   public final Boolean getSupportsAbs() {
      return this.supportsAbs;
   }

   @NotNull
   public final SoftwareComponentRestModelFiles component1() {
      return this.files;
   }

   @NotNull
   public final String component2() {
      return this.version;
   }

   @NotNull
   public final Map<String, DescriptionItem> component3() {
      return this.publicDescriptionI18n;
   }

   @NotNull
   public final BikeType component4() {
      return this.bikeType;
   }

   @NotNull
   public final String component5() {
      return this.productLine;
   }

   @NotNull
   public final String component6() {
      return this.eBikeManufacturer;
   }

   @NotNull
   public final String component7() {
      return this.eBikeModel;
   }

   @NotNull
   public final String component8() {
      return this.variant;
   }

   @Nullable
   public final Boolean component9() {
      return this.supportsAbs;
   }

   @NotNull
   public final ApplicationRestModel copy(
      @Json(name = "files") @NotNull SoftwareComponentRestModelFiles files,
      @Json(name = "version") @NotNull String version,
      @Json(name = "publicDescriptionI18n") @NotNull Map<String, DescriptionItem> publicDescriptionI18n,
      @Json(name = "bikeType") @NotNull BikeType bikeType,
      @Json(name = "productLine") @NotNull String productLine,
      @Json(name = "eBikeManufacturer") @NotNull String eBikeManufacturer,
      @Json(name = "eBikeModel") @NotNull String eBikeModel,
      @Json(name = "variant") @NotNull String variant,
      @Json(name = "supportsAbs") @Nullable Boolean supportsAbs
   ) {
      Intrinsics.checkNotNullParameter(files, "files");
      Intrinsics.checkNotNullParameter(version, "version");
      Intrinsics.checkNotNullParameter(publicDescriptionI18n, "publicDescriptionI18n");
      Intrinsics.checkNotNullParameter(bikeType, "bikeType");
      Intrinsics.checkNotNullParameter(productLine, "productLine");
      Intrinsics.checkNotNullParameter(eBikeManufacturer, "eBikeManufacturer");
      Intrinsics.checkNotNullParameter(eBikeModel, "eBikeModel");
      Intrinsics.checkNotNullParameter(variant, "variant");
      return new ApplicationRestModel(files, version, publicDescriptionI18n, bikeType, productLine, eBikeManufacturer, eBikeModel, variant, supportsAbs);
   }

   public static ApplicationRestModel copy$default(
      ApplicationRestModel self,
      SoftwareComponentRestModelFiles files,
      String version,
      Map publicDescriptionI18n,
      BikeType bikeType,
      String productLine,
      String eBikeManufacturer,
      String eBikeModel,
      String variant,
      Boolean supportsAbs,
      int mask,
      Object marker
   ) {
      if ((mask & 1) != 0) {
         files = self.files;
      }

      if ((mask & 2) != 0) {
         version = self.version;
      }

      if ((mask & 4) != 0) {
         publicDescriptionI18n = self.publicDescriptionI18n;
      }

      if ((mask & 8) != 0) {
         bikeType = self.bikeType;
      }

      if ((mask & 16) != 0) {
         productLine = self.productLine;
      }

      if ((mask & 32) != 0) {
         eBikeManufacturer = self.eBikeManufacturer;
      }

      if ((mask & 64) != 0) {
         eBikeModel = self.eBikeModel;
      }

      if ((mask & 128) != 0) {
         variant = self.variant;
      }

      if ((mask & 256) != 0) {
         supportsAbs = self.supportsAbs;
      }

      return self.copy(files, version, publicDescriptionI18n, bikeType, productLine, eBikeManufacturer, eBikeModel, variant, supportsAbs);
   }

   @NotNull
   @Override
   public String toString() {
      return "ApplicationRestModel(files="
         + this.files
         + ", version="
         + this.version
         + ", publicDescriptionI18n="
         + this.publicDescriptionI18n
         + ", bikeType="
         + this.bikeType
         + ", productLine="
         + this.productLine
         + ", eBikeManufacturer="
         + this.eBikeManufacturer
         + ", eBikeModel="
         + this.eBikeModel
         + ", variant="
         + this.variant
         + ", supportsAbs="
         + this.supportsAbs
         + ')';
   }

   @Override
   public int hashCode() {
      int result = this.files.hashCode();
      result = result * 31 + this.version.hashCode();
      result = result * 31 + this.publicDescriptionI18n.hashCode();
      result = result * 31 + this.bikeType.hashCode();
      result = result * 31 + this.productLine.hashCode();
      result = result * 31 + this.eBikeManufacturer.hashCode();
      result = result * 31 + this.eBikeModel.hashCode();
      result = result * 31 + this.variant.hashCode();
      return result * 31 + (this.supportsAbs == null ? 0 : this.supportsAbs.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof ApplicationRestModel)) {
         return false;
      } else {
         ApplicationRestModel otherModel = (ApplicationRestModel)other;
         if (!Intrinsics.areEqual(this.files, otherModel.files)) {
            return false;
         } else if (!Intrinsics.areEqual(this.version, otherModel.version)) {
            return false;
         } else if (!Intrinsics.areEqual(this.publicDescriptionI18n, otherModel.publicDescriptionI18n)) {
            return false;
         } else if (this.bikeType != otherModel.bikeType) {
            return false;
         } else if (!Intrinsics.areEqual(this.productLine, otherModel.productLine)) {
            return false;
         } else if (!Intrinsics.areEqual(this.eBikeManufacturer, otherModel.eBikeManufacturer)) {
            return false;
         } else if (!Intrinsics.areEqual(this.eBikeModel, otherModel.eBikeModel)) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.variant, otherModel.variant) ? false : Intrinsics.areEqual(this.supportsAbs, otherModel.supportsAbs);
         }
      }
   }
}
