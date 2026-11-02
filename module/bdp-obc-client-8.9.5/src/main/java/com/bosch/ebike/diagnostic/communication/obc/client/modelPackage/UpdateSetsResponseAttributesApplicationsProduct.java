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
   d1 = "\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b \n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u0001/Bq\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u000fJ\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010!\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0002\u0010\u001dJ\u000b\u0010\"\u001a\u0004\u0018\u00010\bH\u00c6\u0003J\u0010\u0010#\u001a\u0004\u0018\u00010\nH\u00c6\u0003\u00a2\u0006\u0002\u0010\u0014J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003Jz\u0010(\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001\u00a2\u0006\u0002\u0010)J\u0013\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010-\u001a\u00020\u0006H\u00d6\u0001J\t\u0010.\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0015\u0010\t\u001a\u0004\u0018\u00010\n\u00a2\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0011R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001c\u0010\u001d\u00a8\u00060",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetsResponseAttributesApplicationsProduct;",
         "",
         "productCode",
         "",
         "id",
         "version",
         "",
         "pki",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetsResponseAttributesApplicationsProduct$Pki;",
         "fileSizeBytes",
         "",
         "fileHash",
         "downloadUrl",
         "name",
         "localizedReleaseNotes",
         "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetsResponseAttributesApplicationsProduct$Pki;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V",
         "getDownloadUrl",
         "()Ljava/lang/String;",
         "getFileHash",
         "getFileSizeBytes",
         "()Ljava/lang/Long;",
         "Ljava/lang/Long;",
         "getId",
         "getLocalizedReleaseNotes",
         "getName",
         "getPki",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetsResponseAttributesApplicationsProduct$Pki;",
         "getProductCode",
         "getVersion",
         "()Ljava/lang/Integer;",
         "Ljava/lang/Integer;",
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
         "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetsResponseAttributesApplicationsProduct$Pki;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetsResponseAttributesApplicationsProduct;",
         "equals",
         "",
         "other",
         "hashCode",
         "toString",
         "Pki",
         "bdp-obc-client"
   }
)
public final class UpdateSetsResponseAttributesApplicationsProduct {
   @Nullable
   private final String productCode;
   @Nullable
   private final String id;
   @Nullable
   private final Integer version;
   @Nullable
   private final UpdateSetsResponseAttributesApplicationsProduct.Pki pki;
   @Nullable
   private final Long fileSizeBytes;
   @Nullable
   private final String fileHash;
   @Nullable
   private final String downloadUrl;
   @Nullable
   private final String name;
   @Nullable
   private final String localizedReleaseNotes;

   public UpdateSetsResponseAttributesApplicationsProduct(
      @Json(name = "productCode") @Nullable String productCode,
      @Json(name = "id") @Nullable String id,
      @Json(name = "version") @Nullable Integer version,
      @Json(name = "pki") @Nullable UpdateSetsResponseAttributesApplicationsProduct.Pki pki,
      @Json(name = "fileSizeBytes") @Nullable Long fileSizeBytes,
      @Json(name = "fileHash") @Nullable String fileHash,
      @Json(name = "downloadUrl") @Nullable String downloadUrl,
      @Json(name = "name") @Nullable String name,
      @Json(name = "localizedReleaseNotes") @Nullable String localizedReleaseNotes
   ) {
      this.productCode = productCode;
      this.id = id;
      this.version = version;
      this.pki = pki;
      this.fileSizeBytes = fileSizeBytes;
      this.fileHash = fileHash;
      this.downloadUrl = downloadUrl;
      this.name = name;
      this.localizedReleaseNotes = localizedReleaseNotes;
   }

   public UpdateSetsResponseAttributesApplicationsProduct(
      String productCode,
      String id,
      Integer version,
      UpdateSetsResponseAttributesApplicationsProduct.Pki pki,
      Long fileSizeBytes,
      String fileHash,
      String downloadUrl,
      String name,
      String localizedReleaseNotes,
      int mask,
      DefaultConstructorMarker marker
   ) {
      this(
         (String)((mask & 1) != 0 ? null : productCode),
         (String)((mask & 2) != 0 ? null : id),
         (Integer)((mask & 4) != 0 ? null : version),
         (UpdateSetsResponseAttributesApplicationsProduct.Pki)((mask & 8) != 0 ? null : pki),
         (Long)((mask & 16) != 0 ? null : fileSizeBytes),
         (String)((mask & 32) != 0 ? null : fileHash),
         (String)((mask & 64) != 0 ? null : downloadUrl),
         (String)((mask & 128) != 0 ? null : name),
         (String)((mask & 256) != 0 ? null : localizedReleaseNotes)
      );
   }

   @Nullable
   public final String getProductCode() {
      return this.productCode;
   }

   @Nullable
   public final String getId() {
      return this.id;
   }

   @Nullable
   public final Integer getVersion() {
      return this.version;
   }

   @Nullable
   public final UpdateSetsResponseAttributesApplicationsProduct.Pki getPki() {
      return this.pki;
   }

   @Nullable
   public final Long getFileSizeBytes() {
      return this.fileSizeBytes;
   }

   @Nullable
   public final String getFileHash() {
      return this.fileHash;
   }

   @Nullable
   public final String getDownloadUrl() {
      return this.downloadUrl;
   }

   @Nullable
   public final String getName() {
      return this.name;
   }

   @Nullable
   public final String getLocalizedReleaseNotes() {
      return this.localizedReleaseNotes;
   }

   @Nullable
   public final String component1() {
      return this.productCode;
   }

   @Nullable
   public final String component2() {
      return this.id;
   }

   @Nullable
   public final Integer component3() {
      return this.version;
   }

   @Nullable
   public final UpdateSetsResponseAttributesApplicationsProduct.Pki component4() {
      return this.pki;
   }

   @Nullable
   public final Long component5() {
      return this.fileSizeBytes;
   }

   @Nullable
   public final String component6() {
      return this.fileHash;
   }

   @Nullable
   public final String component7() {
      return this.downloadUrl;
   }

   @Nullable
   public final String component8() {
      return this.name;
   }

   @Nullable
   public final String component9() {
      return this.localizedReleaseNotes;
   }

   @NotNull
   public final UpdateSetsResponseAttributesApplicationsProduct copy(
      @Json(name = "productCode") @Nullable String productCode,
      @Json(name = "id") @Nullable String id,
      @Json(name = "version") @Nullable Integer version,
      @Json(name = "pki") @Nullable UpdateSetsResponseAttributesApplicationsProduct.Pki pki,
      @Json(name = "fileSizeBytes") @Nullable Long fileSizeBytes,
      @Json(name = "fileHash") @Nullable String fileHash,
      @Json(name = "downloadUrl") @Nullable String downloadUrl,
      @Json(name = "name") @Nullable String name,
      @Json(name = "localizedReleaseNotes") @Nullable String localizedReleaseNotes
   ) {
      return new UpdateSetsResponseAttributesApplicationsProduct(
         productCode, id, version, pki, fileSizeBytes, fileHash, downloadUrl, name, localizedReleaseNotes
      );
   }

   public static UpdateSetsResponseAttributesApplicationsProduct copy$default(
      UpdateSetsResponseAttributesApplicationsProduct self,
      String productCode,
      String id,
      Integer version,
      UpdateSetsResponseAttributesApplicationsProduct.Pki pki,
      Long fileSizeBytes,
      String fileHash,
      String downloadUrl,
      String name,
      String localizedReleaseNotes,
      int mask,
      Object marker
   ) {
      if ((mask & 1) != 0) {
         productCode = self.productCode;
      }

      if ((mask & 2) != 0) {
         id = self.id;
      }

      if ((mask & 4) != 0) {
         version = self.version;
      }

      if ((mask & 8) != 0) {
         pki = self.pki;
      }

      if ((mask & 16) != 0) {
         fileSizeBytes = self.fileSizeBytes;
      }

      if ((mask & 32) != 0) {
         fileHash = self.fileHash;
      }

      if ((mask & 64) != 0) {
         downloadUrl = self.downloadUrl;
      }

      if ((mask & 128) != 0) {
         name = self.name;
      }

      if ((mask & 256) != 0) {
         localizedReleaseNotes = self.localizedReleaseNotes;
      }

      return self.copy(productCode, id, version, pki, fileSizeBytes, fileHash, downloadUrl, name, localizedReleaseNotes);
   }

   @NotNull
   @Override
   public String toString() {
      return "UpdateSetsResponseAttributesApplicationsProduct(productCode="
         + this.productCode
         + ", id="
         + this.id
         + ", version="
         + this.version
         + ", pki="
         + this.pki
         + ", fileSizeBytes="
         + this.fileSizeBytes
         + ", fileHash="
         + this.fileHash
         + ", downloadUrl="
         + this.downloadUrl
         + ", name="
         + this.name
         + ", localizedReleaseNotes="
         + this.localizedReleaseNotes
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.productCode == null ? 0 : this.productCode.hashCode();
      result = result * 31 + (this.id == null ? 0 : this.id.hashCode());
      result = result * 31 + (this.version == null ? 0 : this.version.hashCode());
      result = result * 31 + (this.pki == null ? 0 : this.pki.hashCode());
      result = result * 31 + (this.fileSizeBytes == null ? 0 : this.fileSizeBytes.hashCode());
      result = result * 31 + (this.fileHash == null ? 0 : this.fileHash.hashCode());
      result = result * 31 + (this.downloadUrl == null ? 0 : this.downloadUrl.hashCode());
      result = result * 31 + (this.name == null ? 0 : this.name.hashCode());
      return result * 31 + (this.localizedReleaseNotes == null ? 0 : this.localizedReleaseNotes.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof UpdateSetsResponseAttributesApplicationsProduct otherUpdateSetsResponseAttributesApplicationsProduct)) {
         return false;
      } else if (!Intrinsics.areEqual(this.productCode, otherUpdateSetsResponseAttributesApplicationsProduct.productCode)) {
         return false;
      } else if (!Intrinsics.areEqual(this.id, otherUpdateSetsResponseAttributesApplicationsProduct.id)) {
         return false;
      } else if (!Intrinsics.areEqual(this.version, otherUpdateSetsResponseAttributesApplicationsProduct.version)) {
         return false;
      } else if (this.pki != otherUpdateSetsResponseAttributesApplicationsProduct.pki) {
         return false;
      } else if (!Intrinsics.areEqual(this.fileSizeBytes, otherUpdateSetsResponseAttributesApplicationsProduct.fileSizeBytes)) {
         return false;
      } else if (!Intrinsics.areEqual(this.fileHash, otherUpdateSetsResponseAttributesApplicationsProduct.fileHash)) {
         return false;
      } else if (!Intrinsics.areEqual(this.downloadUrl, otherUpdateSetsResponseAttributesApplicationsProduct.downloadUrl)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.name, otherUpdateSetsResponseAttributesApplicationsProduct.name) ? false : Intrinsics.areEqual(this.localizedReleaseNotes, otherUpdateSetsResponseAttributesApplicationsProduct.localizedReleaseNotes);
      }
   }

   public UpdateSetsResponseAttributesApplicationsProduct() {
      this(null, null, null, null, null, null, null, null, null, 511, null);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n\u00a8\u0006\u000b",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetsResponseAttributesApplicationsProduct$Pki;",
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
      private static final UpdateSetsResponseAttributesApplicationsProduct.Pki[] $VALUES = $values();

      Pki(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final UpdateSetsResponseAttributesApplicationsProduct.Pki[] $values() {
         return new UpdateSetsResponseAttributesApplicationsProduct.Pki[]{prod, dev, aws, sample};
      }
   }
}
