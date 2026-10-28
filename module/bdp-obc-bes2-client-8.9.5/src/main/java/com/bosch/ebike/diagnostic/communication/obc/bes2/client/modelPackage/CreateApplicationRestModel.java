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
   d1 = "\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b#\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0091\u0001\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\u0014\b\u0001\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\b\u0001\u0010\b\u001a\u00020\u0003\u0012\b\b\u0001\u0010\t\u001a\u00020\n\u0012\b\b\u0001\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0001\u0010\f\u001a\u00020\u0003\u0012\b\b\u0001\u0010\r\u001a\u00020\u0003\u0012\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u00a2\u0006\u0002\u0010\u0013J\t\u0010%\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010(\u001a\u0004\u0018\u00010\u0012H\u00c6\u0003\u00a2\u0006\u0002\u0010!J\t\u0010)\u001a\u00020\u0003H\u00c6\u0003J\u0015\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u0006H\u00c6\u0003J\t\u0010+\u001a\u00020\u0003H\u00c6\u0003J\t\u0010,\u001a\u00020\nH\u00c6\u0003J\t\u0010-\u001a\u00020\u0003H\u00c6\u0003J\t\u0010.\u001a\u00020\u0003H\u00c6\u0003J\t\u0010/\u001a\u00020\u0003H\u00c6\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u009a\u0001\u00101\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\u0014\b\u0003\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0003\u0010\b\u001a\u00020\u00032\b\b\u0003\u0010\t\u001a\u00020\n2\b\b\u0003\u0010\u000b\u001a\u00020\u00032\b\b\u0003\u0010\f\u001a\u00020\u00032\b\b\u0003\u0010\r\u001a\u00020\u00032\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u00c6\u0001\u00a2\u0006\u0002\u00102J\u0013\u00103\u001a\u00020\u00122\b\u00104\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u00105\u001a\u000206H\u00d6\u0001J\t\u00107\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u000b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\f\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u0011\u0010\b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0017R\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0017R\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u00a2\u0006\n\n\u0002\u0010\"\u001a\u0004\b \u0010!R\u0011\u0010\r\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0017\u00a8\u00068",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/CreateApplicationRestModel;",
         "",
         "hexFile",
         "",
         "version",
         "publicDescriptionI18n",
         "",
         "Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/DescriptionItem;",
         "productLine",
         "bikeType",
         "Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/BikeType;",
         "eBikeManufacturer",
         "eBikeModel",
         "variant",
         "rsaFile",
         "fileSegmentSize",
         "internalDescription",
         "supportsAbs",
         "",
         "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/BikeType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V",
         "getBikeType",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/BikeType;",
         "getEBikeManufacturer",
         "()Ljava/lang/String;",
         "getEBikeModel",
         "getFileSegmentSize",
         "getHexFile",
         "getInternalDescription",
         "getProductLine",
         "getPublicDescriptionI18n",
         "()Ljava/util/Map;",
         "getRsaFile",
         "getSupportsAbs",
         "()Ljava/lang/Boolean;",
         "Ljava/lang/Boolean;",
         "getVariant",
         "getVersion",
         "component1",
         "component10",
         "component11",
         "component12",
         "component2",
         "component3",
         "component4",
         "component5",
         "component6",
         "component7",
         "component8",
         "component9",
         "copy",
         "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/BikeType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/CreateApplicationRestModel;",
         "equals",
         "other",
         "hashCode",
         "",
         "toString",
         "bdp-obc-bes2-client"
   }
)
public final class CreateApplicationRestModel {
   @NotNull
   private final String hexFile;
   @NotNull
   private final String version;
   @NotNull
   private final Map<String, DescriptionItem> publicDescriptionI18n;
   @NotNull
   private final String productLine;
   @NotNull
   private final BikeType bikeType;
   @NotNull
   private final String eBikeManufacturer;
   @NotNull
   private final String eBikeModel;
   @NotNull
   private final String variant;
   @Nullable
   private final String rsaFile;
   @Nullable
   private final String fileSegmentSize;
   @Nullable
   private final String internalDescription;
   @Nullable
   private final Boolean supportsAbs;

   public CreateApplicationRestModel(
      @Json(name = "hexFile") @NotNull String hexFile,
      @Json(name = "version") @NotNull String version,
      @Json(name = "publicDescriptionI18n") @NotNull Map<String, DescriptionItem> publicDescriptionI18n,
      @Json(name = "productLine") @NotNull String productLine,
      @Json(name = "bikeType") @NotNull BikeType bikeType,
      @Json(name = "eBikeManufacturer") @NotNull String eBikeManufacturer,
      @Json(name = "eBikeModel") @NotNull String eBikeModel,
      @Json(name = "variant") @NotNull String variant,
      @Json(name = "rsaFile") @Nullable String rsaFile,
      @Json(name = "fileSegmentSize") @Nullable String fileSegmentSize,
      @Json(name = "internalDescription") @Nullable String internalDescription,
      @Json(name = "supportsAbs") @Nullable Boolean supportsAbs
   ) {
      super();
      Intrinsics.checkNotNullParameter(hexFile, "hexFile");
      Intrinsics.checkNotNullParameter(version, "version");
      Intrinsics.checkNotNullParameter(publicDescriptionI18n, "publicDescriptionI18n");
      Intrinsics.checkNotNullParameter(productLine, "productLine");
      Intrinsics.checkNotNullParameter(bikeType, "bikeType");
      Intrinsics.checkNotNullParameter(eBikeManufacturer, "eBikeManufacturer");
      Intrinsics.checkNotNullParameter(eBikeModel, "eBikeModel");
      Intrinsics.checkNotNullParameter(variant, "variant");
      this.hexFile = hexFile;
      this.version = version;
      this.publicDescriptionI18n = publicDescriptionI18n;
      this.productLine = productLine;
      this.bikeType = bikeType;
      this.eBikeManufacturer = eBikeManufacturer;
      this.eBikeModel = eBikeModel;
      this.variant = variant;
      this.rsaFile = rsaFile;
      this.fileSegmentSize = fileSegmentSize;
      this.internalDescription = internalDescription;
      this.supportsAbs = supportsAbs;
   }

   public CreateApplicationRestModel(
      String var1,
      String var2,
      Map var3,
      String var4,
      BikeType var5,
      String var6,
      String var7,
      String var8,
      String var9,
      String var10,
      String var11,
      Boolean var12,
      int var13,
      DefaultConstructorMarker var14
   ) {
      if ((var13 & 256) != 0) {
         var9 = null;
      }

      if ((var13 & 512) != 0) {
         var10 = null;
      }

      if ((var13 & 1024) != 0) {
         var11 = null;
      }

      if ((var13 & 2048) != 0) {
         var12 = null;
      }

      this(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12);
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
   public final Map<String, DescriptionItem> getPublicDescriptionI18n() {
      return this.publicDescriptionI18n;
   }

   @NotNull
   public final String getProductLine() {
      return this.productLine;
   }

   @NotNull
   public final BikeType getBikeType() {
      return this.bikeType;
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

   @Nullable
   public final Boolean getSupportsAbs() {
      return this.supportsAbs;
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
   public final Map<String, DescriptionItem> component3() {
      return this.publicDescriptionI18n;
   }

   @NotNull
   public final String component4() {
      return this.productLine;
   }

   @NotNull
   public final BikeType component5() {
      return this.bikeType;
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
   public final String component9() {
      return this.rsaFile;
   }

   @Nullable
   public final String component10() {
      return this.fileSegmentSize;
   }

   @Nullable
   public final String component11() {
      return this.internalDescription;
   }

   @Nullable
   public final Boolean component12() {
      return this.supportsAbs;
   }

   @NotNull
   public final CreateApplicationRestModel copy(
      @Json(name = "hexFile") @NotNull String hexFile,
      @Json(name = "version") @NotNull String version,
      @Json(name = "publicDescriptionI18n") @NotNull Map<String, DescriptionItem> publicDescriptionI18n,
      @Json(name = "productLine") @NotNull String productLine,
      @Json(name = "bikeType") @NotNull BikeType bikeType,
      @Json(name = "eBikeManufacturer") @NotNull String eBikeManufacturer,
      @Json(name = "eBikeModel") @NotNull String eBikeModel,
      @Json(name = "variant") @NotNull String variant,
      @Json(name = "rsaFile") @Nullable String rsaFile,
      @Json(name = "fileSegmentSize") @Nullable String fileSegmentSize,
      @Json(name = "internalDescription") @Nullable String internalDescription,
      @Json(name = "supportsAbs") @Nullable Boolean supportsAbs
   ) {
      Intrinsics.checkNotNullParameter(hexFile, "hexFile");
      Intrinsics.checkNotNullParameter(version, "version");
      Intrinsics.checkNotNullParameter(publicDescriptionI18n, "publicDescriptionI18n");
      Intrinsics.checkNotNullParameter(productLine, "productLine");
      Intrinsics.checkNotNullParameter(bikeType, "bikeType");
      Intrinsics.checkNotNullParameter(eBikeManufacturer, "eBikeManufacturer");
      Intrinsics.checkNotNullParameter(eBikeModel, "eBikeModel");
      Intrinsics.checkNotNullParameter(variant, "variant");
      return new CreateApplicationRestModel(
         hexFile,
         version,
         publicDescriptionI18n,
         productLine,
         bikeType,
         eBikeManufacturer,
         eBikeModel,
         variant,
         rsaFile,
         fileSegmentSize,
         internalDescription,
         supportsAbs
      );
   }

   public static CreateApplicationRestModel copy$default(
      CreateApplicationRestModel var0,
      String var1,
      String var2,
      Map var3,
      String var4,
      BikeType var5,
      String var6,
      String var7,
      String var8,
      String var9,
      String var10,
      String var11,
      Boolean var12,
      int var13,
      Object var14
   ) {
      if ((var13 & 1) != 0) {
         var1 = var0.hexFile;
      }

      if ((var13 & 2) != 0) {
         var2 = var0.version;
      }

      if ((var13 & 4) != 0) {
         var3 = var0.publicDescriptionI18n;
      }

      if ((var13 & 8) != 0) {
         var4 = var0.productLine;
      }

      if ((var13 & 16) != 0) {
         var5 = var0.bikeType;
      }

      if ((var13 & 32) != 0) {
         var6 = var0.eBikeManufacturer;
      }

      if ((var13 & 64) != 0) {
         var7 = var0.eBikeModel;
      }

      if ((var13 & 128) != 0) {
         var8 = var0.variant;
      }

      if ((var13 & 256) != 0) {
         var9 = var0.rsaFile;
      }

      if ((var13 & 512) != 0) {
         var10 = var0.fileSegmentSize;
      }

      if ((var13 & 1024) != 0) {
         var11 = var0.internalDescription;
      }

      if ((var13 & 2048) != 0) {
         var12 = var0.supportsAbs;
      }

      return var0.copy(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12);
   }

   @NotNull
   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("CreateApplicationRestModel(hexFile=")
         .append(this.hexFile)
         .append(", version=")
         .append(this.version)
         .append(", publicDescriptionI18n=")
         .append(this.publicDescriptionI18n)
         .append(", productLine=")
         .append(this.productLine)
         .append(", bikeType=")
         .append(this.bikeType)
         .append(", eBikeManufacturer=")
         .append(this.eBikeManufacturer)
         .append(", eBikeModel=")
         .append(this.eBikeModel)
         .append(", variant=")
         .append(this.variant)
         .append(", rsaFile=")
         .append(this.rsaFile)
         .append(", fileSegmentSize=")
         .append(this.fileSegmentSize)
         .append(", internalDescription=")
         .append(this.internalDescription)
         .append(", supportsAbs=");
      var1.append(this.supportsAbs).append(')');
      return var1.toString();
   }

   @Override
   public int hashCode() {
      int result = this.hexFile.hashCode();
      result = result * 31 + this.version.hashCode();
      result = result * 31 + this.publicDescriptionI18n.hashCode();
      result = result * 31 + this.productLine.hashCode();
      result = result * 31 + this.bikeType.hashCode();
      result = result * 31 + this.eBikeManufacturer.hashCode();
      result = result * 31 + this.eBikeModel.hashCode();
      result = result * 31 + this.variant.hashCode();
      result = result * 31 + (this.rsaFile == null ? 0 : this.rsaFile.hashCode());
      result = result * 31 + (this.fileSegmentSize == null ? 0 : this.fileSegmentSize.hashCode());
      result = result * 31 + (this.internalDescription == null ? 0 : this.internalDescription.hashCode());
      return result * 31 + (this.supportsAbs == null ? 0 : this.supportsAbs.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof CreateApplicationRestModel)) {
         return false;
      } else {
         CreateApplicationRestModel var2 = (CreateApplicationRestModel)other;
         if (!Intrinsics.areEqual(this.hexFile, var2.hexFile)) {
            return false;
         } else if (!Intrinsics.areEqual(this.version, var2.version)) {
            return false;
         } else if (!Intrinsics.areEqual(this.publicDescriptionI18n, var2.publicDescriptionI18n)) {
            return false;
         } else if (!Intrinsics.areEqual(this.productLine, var2.productLine)) {
            return false;
         } else if (this.bikeType != var2.bikeType) {
            return false;
         } else if (!Intrinsics.areEqual(this.eBikeManufacturer, var2.eBikeManufacturer)) {
            return false;
         } else if (!Intrinsics.areEqual(this.eBikeModel, var2.eBikeModel)) {
            return false;
         } else if (!Intrinsics.areEqual(this.variant, var2.variant)) {
            return false;
         } else if (!Intrinsics.areEqual(this.rsaFile, var2.rsaFile)) {
            return false;
         } else if (!Intrinsics.areEqual(this.fileSegmentSize, var2.fileSegmentSize)) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.internalDescription, var2.internalDescription) ? false : Intrinsics.areEqual(this.supportsAbs, var2.supportsAbs);
         }
      }
   }
}
