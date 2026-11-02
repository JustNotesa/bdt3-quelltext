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
   d1 = "\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B_\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0001\u0010\b\u001a\u00020\t\u0012\b\b\u0001\u0010\n\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0001\u0010\f\u001a\u00020\u0003\u0012\b\b\u0001\u0010\r\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u000eJ\t\u0010\u001b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001c\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001d\u001a\u00020\u0006H\u00c6\u0003J\t\u0010\u001e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001f\u001a\u00020\tH\u00c6\u0003J\t\u0010 \u001a\u00020\u0003H\u00c6\u0003J\t\u0010!\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\"\u001a\u00020\u0003H\u00c6\u0003J\t\u0010#\u001a\u00020\u0003H\u00c6\u0003Jc\u0010$\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00062\b\b\u0003\u0010\u0007\u001a\u00020\u00032\b\b\u0003\u0010\b\u001a\u00020\t2\b\b\u0003\u0010\n\u001a\u00020\u00032\b\b\u0003\u0010\u000b\u001a\u00020\u00032\b\b\u0003\u0010\f\u001a\u00020\u00032\b\b\u0003\u0010\r\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010(\u001a\u00020)H\u00d6\u0001J\t\u0010*\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u000b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\f\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0011\u0010\n\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0011\u0010\r\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012\u00a8\u0006+",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/ApplicationRestModel1;",
         "",
         "id",
         "",
         "version",
         "files",
         "Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/ApplicationRestModel1Files;",
         "publicDescriptionI18n",
         "bikeType",
         "Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/BikeType;",
         "productLine",
         "eBikeManufacturer",
         "eBikeModel",
         "variant",
         "(Ljava/lang/String;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/ApplicationRestModel1Files;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/BikeType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V",
         "getBikeType",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/BikeType;",
         "getEBikeManufacturer",
         "()Ljava/lang/String;",
         "getEBikeModel",
         "getFiles",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/ApplicationRestModel1Files;",
         "getId",
         "getProductLine",
         "getPublicDescriptionI18n",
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
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "bdp-obc-bes2-client"
   }
)
public final class ApplicationRestModel1 {
   @NotNull
   private final String id;
   @NotNull
   private final String version;
   @NotNull
   private final ApplicationRestModel1Files files;
   @NotNull
   private final String publicDescriptionI18n;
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

   public ApplicationRestModel1(
      @Json(name = "id") @NotNull String id,
      @Json(name = "version") @NotNull String version,
      @Json(name = "files") @NotNull ApplicationRestModel1Files files,
      @Json(name = "publicDescriptionI18n") @NotNull String publicDescriptionI18n,
      @Json(name = "bikeType") @NotNull BikeType bikeType,
      @Json(name = "productLine") @NotNull String productLine,
      @Json(name = "eBikeManufacturer") @NotNull String eBikeManufacturer,
      @Json(name = "eBikeModel") @NotNull String eBikeModel,
      @Json(name = "variant") @NotNull String variant
   ) {
      super();
      Intrinsics.checkNotNullParameter(id, "id");
      Intrinsics.checkNotNullParameter(version, "version");
      Intrinsics.checkNotNullParameter(files, "files");
      Intrinsics.checkNotNullParameter(publicDescriptionI18n, "publicDescriptionI18n");
      Intrinsics.checkNotNullParameter(bikeType, "bikeType");
      Intrinsics.checkNotNullParameter(productLine, "productLine");
      Intrinsics.checkNotNullParameter(eBikeManufacturer, "eBikeManufacturer");
      Intrinsics.checkNotNullParameter(eBikeModel, "eBikeModel");
      Intrinsics.checkNotNullParameter(variant, "variant");
      this.id = id;
      this.version = version;
      this.files = files;
      this.publicDescriptionI18n = publicDescriptionI18n;
      this.bikeType = bikeType;
      this.productLine = productLine;
      this.eBikeManufacturer = eBikeManufacturer;
      this.eBikeModel = eBikeModel;
      this.variant = variant;
   }

   @NotNull
   public final String getId() {
      return this.id;
   }

   @NotNull
   public final String getVersion() {
      return this.version;
   }

   @NotNull
   public final ApplicationRestModel1Files getFiles() {
      return this.files;
   }

   @NotNull
   public final String getPublicDescriptionI18n() {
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

   @NotNull
   public final String component1() {
      return this.id;
   }

   @NotNull
   public final String component2() {
      return this.version;
   }

   @NotNull
   public final ApplicationRestModel1Files component3() {
      return this.files;
   }

   @NotNull
   public final String component4() {
      return this.publicDescriptionI18n;
   }

   @NotNull
   public final BikeType component5() {
      return this.bikeType;
   }

   @NotNull
   public final String component6() {
      return this.productLine;
   }

   @NotNull
   public final String component7() {
      return this.eBikeManufacturer;
   }

   @NotNull
   public final String component8() {
      return this.eBikeModel;
   }

   @NotNull
   public final String component9() {
      return this.variant;
   }

   @NotNull
   public final ApplicationRestModel1 copy(
      @Json(name = "id") @NotNull String id,
      @Json(name = "version") @NotNull String version,
      @Json(name = "files") @NotNull ApplicationRestModel1Files files,
      @Json(name = "publicDescriptionI18n") @NotNull String publicDescriptionI18n,
      @Json(name = "bikeType") @NotNull BikeType bikeType,
      @Json(name = "productLine") @NotNull String productLine,
      @Json(name = "eBikeManufacturer") @NotNull String eBikeManufacturer,
      @Json(name = "eBikeModel") @NotNull String eBikeModel,
      @Json(name = "variant") @NotNull String variant
   ) {
      Intrinsics.checkNotNullParameter(id, "id");
      Intrinsics.checkNotNullParameter(version, "version");
      Intrinsics.checkNotNullParameter(files, "files");
      Intrinsics.checkNotNullParameter(publicDescriptionI18n, "publicDescriptionI18n");
      Intrinsics.checkNotNullParameter(bikeType, "bikeType");
      Intrinsics.checkNotNullParameter(productLine, "productLine");
      Intrinsics.checkNotNullParameter(eBikeManufacturer, "eBikeManufacturer");
      Intrinsics.checkNotNullParameter(eBikeModel, "eBikeModel");
      Intrinsics.checkNotNullParameter(variant, "variant");
      return new ApplicationRestModel1(id, version, files, publicDescriptionI18n, bikeType, productLine, eBikeManufacturer, eBikeModel, variant);
   }

   public static ApplicationRestModel1 copy$default(
      ApplicationRestModel1 self,
      String id,
      String version,
      ApplicationRestModel1Files files,
      String publicDescriptionI18n,
      BikeType bikeType,
      String productLine,
      String eBikeManufacturer,
      String eBikeModel,
      String variant,
      int mask,
      Object marker
   ) {
      if ((mask & 1) != 0) {
         id = self.id;
      }

      if ((mask & 2) != 0) {
         version = self.version;
      }

      if ((mask & 4) != 0) {
         files = self.files;
      }

      if ((mask & 8) != 0) {
         publicDescriptionI18n = self.publicDescriptionI18n;
      }

      if ((mask & 16) != 0) {
         bikeType = self.bikeType;
      }

      if ((mask & 32) != 0) {
         productLine = self.productLine;
      }

      if ((mask & 64) != 0) {
         eBikeManufacturer = self.eBikeManufacturer;
      }

      if ((mask & 128) != 0) {
         eBikeModel = self.eBikeModel;
      }

      if ((mask & 256) != 0) {
         variant = self.variant;
      }

      return self.copy(id, version, files, publicDescriptionI18n, bikeType, productLine, eBikeManufacturer, eBikeModel, variant);
   }

   @NotNull
   @Override
   public String toString() {
      return "ApplicationRestModel1(id="
         + this.id
         + ", version="
         + this.version
         + ", files="
         + this.files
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
         + ')';
   }

   @Override
   public int hashCode() {
      int result = this.id.hashCode();
      result = result * 31 + this.version.hashCode();
      result = result * 31 + this.files.hashCode();
      result = result * 31 + this.publicDescriptionI18n.hashCode();
      result = result * 31 + this.bikeType.hashCode();
      result = result * 31 + this.productLine.hashCode();
      result = result * 31 + this.eBikeManufacturer.hashCode();
      result = result * 31 + this.eBikeModel.hashCode();
      return result * 31 + this.variant.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof ApplicationRestModel1)) {
         return false;
      } else {
         ApplicationRestModel1 otherModel = (ApplicationRestModel1)other;
         if (!Intrinsics.areEqual(this.id, otherModel.id)) {
            return false;
         } else if (!Intrinsics.areEqual(this.version, otherModel.version)) {
            return false;
         } else if (!Intrinsics.areEqual(this.files, otherModel.files)) {
            return false;
         } else if (!Intrinsics.areEqual(this.publicDescriptionI18n, otherModel.publicDescriptionI18n)) {
            return false;
         } else if (this.bikeType != otherModel.bikeType) {
            return false;
         } else if (!Intrinsics.areEqual(this.productLine, otherModel.productLine)) {
            return false;
         } else if (!Intrinsics.areEqual(this.eBikeManufacturer, otherModel.eBikeManufacturer)) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.eBikeModel, otherModel.eBikeModel) ? false : Intrinsics.areEqual(this.variant, otherModel.variant);
         }
      }
   }
}
