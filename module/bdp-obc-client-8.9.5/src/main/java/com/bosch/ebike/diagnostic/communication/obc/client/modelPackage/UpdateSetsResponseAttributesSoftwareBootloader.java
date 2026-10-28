package com.bosch.ebike.diagnostic.communication.obc.client.modelPackage;

import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001.Bm\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0007\u001a\u00020\b\u0012\b\b\u0001\u0010\t\u001a\u00020\n\u0012\b\b\u0001\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0001\u0010\f\u001a\u00020\u0003\u0012\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u000fJ\t\u0010\u001d\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010\u001f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010 \u001a\u00020\u0003H\u00c6\u0003J\t\u0010!\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\"\u001a\u00020\bH\u00c6\u0003J\t\u0010#\u001a\u00020\nH\u00c6\u0003J\t\u0010$\u001a\u00020\u0003H\u00c6\u0003J\t\u0010%\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003Jq\u0010'\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00032\b\b\u0003\u0010\u0006\u001a\u00020\u00032\b\b\u0003\u0010\u0007\u001a\u00020\b2\b\b\u0003\u0010\t\u001a\u00020\n2\b\b\u0003\u0010\u000b\u001a\u00020\u00032\b\b\u0003\u0010\f\u001a\u00020\u00032\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010+\u001a\u00020,H\u00d6\u0001J\t\u0010-\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\f\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u000b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0011\u00a8\u0006/",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetsResponseAttributesSoftwareBootloader;",
         "",
         "productCode",
         "",
         "localizedReleaseNotes",
         "softwareVersion",
         "hardwareSoftwareVersion",
         "pki",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetsResponseAttributesSoftwareBootloader$Pki;",
         "fileSizeBytes",
         "",
         "fileHash",
         "downloadUrl",
         "partNumber",
         "serialNumber",
         "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetsResponseAttributesSoftwareBootloader$Pki;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V",
         "getDownloadUrl",
         "()Ljava/lang/String;",
         "getFileHash",
         "getFileSizeBytes",
         "()J",
         "getHardwareSoftwareVersion",
         "getLocalizedReleaseNotes",
         "getPartNumber",
         "getPki",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetsResponseAttributesSoftwareBootloader$Pki;",
         "getProductCode",
         "getSerialNumber",
         "getSoftwareVersion",
         "component1",
         "component10",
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
         "Pki",
         "bdp-obc-client"
   }
)
public final class UpdateSetsResponseAttributesSoftwareBootloader {
   @NotNull
   private final String productCode;
   @NotNull
   private final String localizedReleaseNotes;
   @NotNull
   private final String softwareVersion;
   @NotNull
   private final String hardwareSoftwareVersion;
   @NotNull
   private final UpdateSetsResponseAttributesSoftwareBootloader.Pki pki;
   private final long fileSizeBytes;
   @NotNull
   private final String fileHash;
   @NotNull
   private final String downloadUrl;
   @Nullable
   private final String partNumber;
   @Nullable
   private final String serialNumber;

   public UpdateSetsResponseAttributesSoftwareBootloader(
      @Json(name = "productCode") @NotNull String productCode,
      @Json(name = "localizedReleaseNotes") @NotNull String localizedReleaseNotes,
      @Json(name = "softwareVersion") @NotNull String softwareVersion,
      @Json(name = "hardwareSoftwareVersion") @NotNull String hardwareSoftwareVersion,
      @Json(name = "pki") @NotNull UpdateSetsResponseAttributesSoftwareBootloader.Pki pki,
      @Json(name = "fileSizeBytes") long fileSizeBytes,
      @Json(name = "fileHash") @NotNull String fileHash,
      @Json(name = "downloadUrl") @NotNull String downloadUrl,
      @Json(name = "partNumber") @Nullable String partNumber,
      @Json(name = "serialNumber") @Nullable String serialNumber
   ) {
      super();
      Intrinsics.checkNotNullParameter(productCode, "productCode");
      Intrinsics.checkNotNullParameter(localizedReleaseNotes, "localizedReleaseNotes");
      Intrinsics.checkNotNullParameter(softwareVersion, "softwareVersion");
      Intrinsics.checkNotNullParameter(hardwareSoftwareVersion, "hardwareSoftwareVersion");
      Intrinsics.checkNotNullParameter(pki, "pki");
      Intrinsics.checkNotNullParameter(fileHash, "fileHash");
      Intrinsics.checkNotNullParameter(downloadUrl, "downloadUrl");
      this.productCode = productCode;
      this.localizedReleaseNotes = localizedReleaseNotes;
      this.softwareVersion = softwareVersion;
      this.hardwareSoftwareVersion = hardwareSoftwareVersion;
      this.pki = pki;
      this.fileSizeBytes = fileSizeBytes;
      this.fileHash = fileHash;
      this.downloadUrl = downloadUrl;
      this.partNumber = partNumber;
      this.serialNumber = serialNumber;
   }

   public UpdateSetsResponseAttributesSoftwareBootloader(
      String var1,
      String var2,
      String var3,
      String var4,
      UpdateSetsResponseAttributesSoftwareBootloader.Pki var5,
      long var6,
      String var8,
      String var9,
      String var10,
      String var11,
      int var12,
      DefaultConstructorMarker var13
   ) {
      this(
         var1,
         var2,
         var3,
         var4,
         var5,
         var6,
         var8,
         var9,
         (String)((var12 & 256) != 0 ? null : var10),
         (String)((var12 & 512) != 0 ? null : var11)
      );
   }

   @NotNull
   public final String getProductCode() {
      return this.productCode;
   }

   @NotNull
   public final String getLocalizedReleaseNotes() {
      return this.localizedReleaseNotes;
   }

   @NotNull
   public final String getSoftwareVersion() {
      return this.softwareVersion;
   }

   @NotNull
   public final String getHardwareSoftwareVersion() {
      return this.hardwareSoftwareVersion;
   }

   @NotNull
   public final UpdateSetsResponseAttributesSoftwareBootloader.Pki getPki() {
      return this.pki;
   }

   public final long getFileSizeBytes() {
      return this.fileSizeBytes;
   }

   @NotNull
   public final String getFileHash() {
      return this.fileHash;
   }

   @NotNull
   public final String getDownloadUrl() {
      return this.downloadUrl;
   }

   @Nullable
   public final String getPartNumber() {
      return this.partNumber;
   }

   @Nullable
   public final String getSerialNumber() {
      return this.serialNumber;
   }

   @NotNull
   public final String component1() {
      return this.productCode;
   }

   @NotNull
   public final String component2() {
      return this.localizedReleaseNotes;
   }

   @NotNull
   public final String component3() {
      return this.softwareVersion;
   }

   @NotNull
   public final String component4() {
      return this.hardwareSoftwareVersion;
   }

   @NotNull
   public final UpdateSetsResponseAttributesSoftwareBootloader.Pki component5() {
      return this.pki;
   }

   public final long component6() {
      return this.fileSizeBytes;
   }

   @NotNull
   public final String component7() {
      return this.fileHash;
   }

   @NotNull
   public final String component8() {
      return this.downloadUrl;
   }

   @Nullable
   public final String component9() {
      return this.partNumber;
   }

   @Nullable
   public final String component10() {
      return this.serialNumber;
   }

   @NotNull
   public final UpdateSetsResponseAttributesSoftwareBootloader copy(
      @Json(name = "productCode") @NotNull String productCode,
      @Json(name = "localizedReleaseNotes") @NotNull String localizedReleaseNotes,
      @Json(name = "softwareVersion") @NotNull String softwareVersion,
      @Json(name = "hardwareSoftwareVersion") @NotNull String hardwareSoftwareVersion,
      @Json(name = "pki") @NotNull UpdateSetsResponseAttributesSoftwareBootloader.Pki pki,
      @Json(name = "fileSizeBytes") long fileSizeBytes,
      @Json(name = "fileHash") @NotNull String fileHash,
      @Json(name = "downloadUrl") @NotNull String downloadUrl,
      @Json(name = "partNumber") @Nullable String partNumber,
      @Json(name = "serialNumber") @Nullable String serialNumber
   ) {
      Intrinsics.checkNotNullParameter(productCode, "productCode");
      Intrinsics.checkNotNullParameter(localizedReleaseNotes, "localizedReleaseNotes");
      Intrinsics.checkNotNullParameter(softwareVersion, "softwareVersion");
      Intrinsics.checkNotNullParameter(hardwareSoftwareVersion, "hardwareSoftwareVersion");
      Intrinsics.checkNotNullParameter(pki, "pki");
      Intrinsics.checkNotNullParameter(fileHash, "fileHash");
      Intrinsics.checkNotNullParameter(downloadUrl, "downloadUrl");
      return new UpdateSetsResponseAttributesSoftwareBootloader(
         productCode, localizedReleaseNotes, softwareVersion, hardwareSoftwareVersion, pki, fileSizeBytes, fileHash, downloadUrl, partNumber, serialNumber
      );
   }

   public static UpdateSetsResponseAttributesSoftwareBootloader copy$default(
      UpdateSetsResponseAttributesSoftwareBootloader var0,
      String var1,
      String var2,
      String var3,
      String var4,
      UpdateSetsResponseAttributesSoftwareBootloader.Pki var5,
      long var6,
      String var8,
      String var9,
      String var10,
      String var11,
      int var12,
      Object var13
   ) {
      if ((var12 & 1) != 0) {
         var1 = var0.productCode;
      }

      if ((var12 & 2) != 0) {
         var2 = var0.localizedReleaseNotes;
      }

      if ((var12 & 4) != 0) {
         var3 = var0.softwareVersion;
      }

      if ((var12 & 8) != 0) {
         var4 = var0.hardwareSoftwareVersion;
      }

      if ((var12 & 16) != 0) {
         var5 = var0.pki;
      }

      if ((var12 & 32) != 0) {
         var6 = var0.fileSizeBytes;
      }

      if ((var12 & 64) != 0) {
         var8 = var0.fileHash;
      }

      if ((var12 & 128) != 0) {
         var9 = var0.downloadUrl;
      }

      if ((var12 & 256) != 0) {
         var10 = var0.partNumber;
      }

      if ((var12 & 512) != 0) {
         var11 = var0.serialNumber;
      }

      return var0.copy(var1, var2, var3, var4, var5, var6, var8, var9, var10, var11);
   }

   @NotNull
   @Override
   public String toString() {
      return "UpdateSetsResponseAttributesSoftwareBootloader(productCode="
         + this.productCode
         + ", localizedReleaseNotes="
         + this.localizedReleaseNotes
         + ", softwareVersion="
         + this.softwareVersion
         + ", hardwareSoftwareVersion="
         + this.hardwareSoftwareVersion
         + ", pki="
         + this.pki
         + ", fileSizeBytes="
         + this.fileSizeBytes
         + ", fileHash="
         + this.fileHash
         + ", downloadUrl="
         + this.downloadUrl
         + ", partNumber="
         + this.partNumber
         + ", serialNumber="
         + this.serialNumber
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.productCode.hashCode();
      result = result * 31 + this.localizedReleaseNotes.hashCode();
      result = result * 31 + this.softwareVersion.hashCode();
      result = result * 31 + this.hardwareSoftwareVersion.hashCode();
      result = result * 31 + this.pki.hashCode();
      result = result * 31 + Long.hashCode(this.fileSizeBytes);
      result = result * 31 + this.fileHash.hashCode();
      result = result * 31 + this.downloadUrl.hashCode();
      result = result * 31 + (this.partNumber == null ? 0 : this.partNumber.hashCode());
      return result * 31 + (this.serialNumber == null ? 0 : this.serialNumber.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof UpdateSetsResponseAttributesSoftwareBootloader var2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.productCode, var2.productCode)) {
         return false;
      } else if (!Intrinsics.areEqual(this.localizedReleaseNotes, var2.localizedReleaseNotes)) {
         return false;
      } else if (!Intrinsics.areEqual(this.softwareVersion, var2.softwareVersion)) {
         return false;
      } else if (!Intrinsics.areEqual(this.hardwareSoftwareVersion, var2.hardwareSoftwareVersion)) {
         return false;
      } else if (this.pki != var2.pki) {
         return false;
      } else if (this.fileSizeBytes != var2.fileSizeBytes) {
         return false;
      } else if (!Intrinsics.areEqual(this.fileHash, var2.fileHash)) {
         return false;
      } else if (!Intrinsics.areEqual(this.downloadUrl, var2.downloadUrl)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.partNumber, var2.partNumber) ? false : Intrinsics.areEqual(this.serialNumber, var2.serialNumber);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n\u00a8\u0006\u000b",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetsResponseAttributesSoftwareBootloader$Pki;",
            "",
            "value",
            "",
            "(Ljava/lang/String;ILjava/lang/String;)V",
            "getValue",
            "()Ljava/lang/String;",
            "prod",
            "dev",
            "aws",
            "sample",
            "bdp-obc-client"
      }
   )
   public enum Pki {
      @Json(name = "prod")
      prod("prod"),
      @Json(name = "dev")
      dev("dev"),
      @Json(name = "aws")
      aws("aws"),
      @Json(name = "sample")
      sample("sample");

      @NotNull
      private final String value;
      private static final UpdateSetsResponseAttributesSoftwareBootloader.Pki[] $VALUES = $values();

      Pki(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final UpdateSetsResponseAttributesSoftwareBootloader.Pki[] $values() {
         return new UpdateSetsResponseAttributesSoftwareBootloader.Pki[]{prod, dev, aws, sample};
      }
   }
}
