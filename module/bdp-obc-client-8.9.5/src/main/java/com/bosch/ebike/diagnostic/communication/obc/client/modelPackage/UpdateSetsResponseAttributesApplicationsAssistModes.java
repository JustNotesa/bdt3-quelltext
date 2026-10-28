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
   d1 = "\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b,\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u0001;B\u00a1\u0001\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0013J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010-\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0002\u0010\u001fJ\u000b\u0010.\u001a\u0004\u0018\u00010\bH\u00c6\u0003J\u0010\u0010/\u001a\u0004\u0018\u00010\nH\u00c6\u0003\u00a2\u0006\u0002\u0010\u0018J\u0010\u00100\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0002\u0010\u001fJ\u0010\u00101\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0002\u0010\u001fJ\u000b\u00102\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u00aa\u0001\u00104\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001\u00a2\u0006\u0002\u00105J\u0013\u00106\u001a\u0002072\b\u00108\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u00109\u001a\u00020\u0006H\u00d6\u0001J\t\u0010:\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0015\u0010\t\u001a\u0004\u0018\u00010\n\u00a2\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0015R\u0015\u0010\f\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\n\n\u0002\u0010 \u001a\u0004\b\u001e\u0010\u001fR\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\n\n\u0002\u0010 \u001a\u0004\b!\u0010\u001fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0015R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0015R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\n\n\u0002\u0010 \u001a\u0004\b&\u0010\u001f\u00a8\u0006<",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetsResponseAttributesApplicationsAssistModes;",
         "",
         "productCode",
         "",
         "id",
         "version",
         "",
         "pki",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetsResponseAttributesApplicationsAssistModes$Pki;",
         "fileSizeBytes",
         "",
         "modeStrength",
         "modeRange",
         "fileHash",
         "downloadUrl",
         "shortName",
         "localizedName",
         "localizedDescription",
         "localizedReleaseNotes",
         "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetsResponseAttributesApplicationsAssistModes$Pki;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V",
         "getDownloadUrl",
         "()Ljava/lang/String;",
         "getFileHash",
         "getFileSizeBytes",
         "()Ljava/lang/Long;",
         "Ljava/lang/Long;",
         "getId",
         "getLocalizedDescription",
         "getLocalizedName",
         "getLocalizedReleaseNotes",
         "getModeRange",
         "()Ljava/lang/Integer;",
         "Ljava/lang/Integer;",
         "getModeStrength",
         "getPki",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetsResponseAttributesApplicationsAssistModes$Pki;",
         "getProductCode",
         "getShortName",
         "getVersion",
         "component1",
         "component10",
         "component11",
         "component12",
         "component13",
         "component2",
         "component3",
         "component4",
         "component5",
         "component6",
         "component7",
         "component8",
         "component9",
         "copy",
         "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetsResponseAttributesApplicationsAssistModes$Pki;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetsResponseAttributesApplicationsAssistModes;",
         "equals",
         "",
         "other",
         "hashCode",
         "toString",
         "Pki",
         "bdp-obc-client"
   }
)
public final class UpdateSetsResponseAttributesApplicationsAssistModes {
   @Nullable
   private final String productCode;
   @Nullable
   private final String id;
   @Nullable
   private final Integer version;
   @Nullable
   private final UpdateSetsResponseAttributesApplicationsAssistModes.Pki pki;
   @Nullable
   private final Long fileSizeBytes;
   @Nullable
   private final Integer modeStrength;
   @Nullable
   private final Integer modeRange;
   @Nullable
   private final String fileHash;
   @Nullable
   private final String downloadUrl;
   @Nullable
   private final String shortName;
   @Nullable
   private final String localizedName;
   @Nullable
   private final String localizedDescription;
   @Nullable
   private final String localizedReleaseNotes;

   public UpdateSetsResponseAttributesApplicationsAssistModes(
      @Json(name = "productCode") @Nullable String productCode,
      @Json(name = "id") @Nullable String id,
      @Json(name = "version") @Nullable Integer version,
      @Json(name = "pki") @Nullable UpdateSetsResponseAttributesApplicationsAssistModes.Pki pki,
      @Json(name = "fileSizeBytes") @Nullable Long fileSizeBytes,
      @Json(name = "modeStrength") @Nullable Integer modeStrength,
      @Json(name = "modeRange") @Nullable Integer modeRange,
      @Json(name = "fileHash") @Nullable String fileHash,
      @Json(name = "downloadUrl") @Nullable String downloadUrl,
      @Json(name = "shortName") @Nullable String shortName,
      @Json(name = "localizedName") @Nullable String localizedName,
      @Json(name = "localizedDescription") @Nullable String localizedDescription,
      @Json(name = "localizedReleaseNotes") @Nullable String localizedReleaseNotes
   ) {
      this.productCode = productCode;
      this.id = id;
      this.version = version;
      this.pki = pki;
      this.fileSizeBytes = fileSizeBytes;
      this.modeStrength = modeStrength;
      this.modeRange = modeRange;
      this.fileHash = fileHash;
      this.downloadUrl = downloadUrl;
      this.shortName = shortName;
      this.localizedName = localizedName;
      this.localizedDescription = localizedDescription;
      this.localizedReleaseNotes = localizedReleaseNotes;
   }

   public UpdateSetsResponseAttributesApplicationsAssistModes(
      String var1,
      String var2,
      Integer var3,
      UpdateSetsResponseAttributesApplicationsAssistModes.Pki var4,
      Long var5,
      Integer var6,
      Integer var7,
      String var8,
      String var9,
      String var10,
      String var11,
      String var12,
      String var13,
      int var14,
      DefaultConstructorMarker var15
   ) {
      if ((var14 & 1) != 0) {
         var1 = null;
      }

      if ((var14 & 2) != 0) {
         var2 = null;
      }

      if ((var14 & 4) != 0) {
         var3 = null;
      }

      if ((var14 & 8) != 0) {
         var4 = null;
      }

      if ((var14 & 16) != 0) {
         var5 = null;
      }

      if ((var14 & 32) != 0) {
         var6 = null;
      }

      if ((var14 & 64) != 0) {
         var7 = null;
      }

      if ((var14 & 128) != 0) {
         var8 = null;
      }

      if ((var14 & 256) != 0) {
         var9 = null;
      }

      if ((var14 & 512) != 0) {
         var10 = null;
      }

      if ((var14 & 1024) != 0) {
         var11 = null;
      }

      if ((var14 & 2048) != 0) {
         var12 = null;
      }

      if ((var14 & 4096) != 0) {
         var13 = null;
      }

      this(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13);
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
   public final UpdateSetsResponseAttributesApplicationsAssistModes.Pki getPki() {
      return this.pki;
   }

   @Nullable
   public final Long getFileSizeBytes() {
      return this.fileSizeBytes;
   }

   @Nullable
   public final Integer getModeStrength() {
      return this.modeStrength;
   }

   @Nullable
   public final Integer getModeRange() {
      return this.modeRange;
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
   public final String getShortName() {
      return this.shortName;
   }

   @Nullable
   public final String getLocalizedName() {
      return this.localizedName;
   }

   @Nullable
   public final String getLocalizedDescription() {
      return this.localizedDescription;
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
   public final UpdateSetsResponseAttributesApplicationsAssistModes.Pki component4() {
      return this.pki;
   }

   @Nullable
   public final Long component5() {
      return this.fileSizeBytes;
   }

   @Nullable
   public final Integer component6() {
      return this.modeStrength;
   }

   @Nullable
   public final Integer component7() {
      return this.modeRange;
   }

   @Nullable
   public final String component8() {
      return this.fileHash;
   }

   @Nullable
   public final String component9() {
      return this.downloadUrl;
   }

   @Nullable
   public final String component10() {
      return this.shortName;
   }

   @Nullable
   public final String component11() {
      return this.localizedName;
   }

   @Nullable
   public final String component12() {
      return this.localizedDescription;
   }

   @Nullable
   public final String component13() {
      return this.localizedReleaseNotes;
   }

   @NotNull
   public final UpdateSetsResponseAttributesApplicationsAssistModes copy(
      @Json(name = "productCode") @Nullable String productCode,
      @Json(name = "id") @Nullable String id,
      @Json(name = "version") @Nullable Integer version,
      @Json(name = "pki") @Nullable UpdateSetsResponseAttributesApplicationsAssistModes.Pki pki,
      @Json(name = "fileSizeBytes") @Nullable Long fileSizeBytes,
      @Json(name = "modeStrength") @Nullable Integer modeStrength,
      @Json(name = "modeRange") @Nullable Integer modeRange,
      @Json(name = "fileHash") @Nullable String fileHash,
      @Json(name = "downloadUrl") @Nullable String downloadUrl,
      @Json(name = "shortName") @Nullable String shortName,
      @Json(name = "localizedName") @Nullable String localizedName,
      @Json(name = "localizedDescription") @Nullable String localizedDescription,
      @Json(name = "localizedReleaseNotes") @Nullable String localizedReleaseNotes
   ) {
      return new UpdateSetsResponseAttributesApplicationsAssistModes(
         productCode,
         id,
         version,
         pki,
         fileSizeBytes,
         modeStrength,
         modeRange,
         fileHash,
         downloadUrl,
         shortName,
         localizedName,
         localizedDescription,
         localizedReleaseNotes
      );
   }

   public static UpdateSetsResponseAttributesApplicationsAssistModes copy$default(
      UpdateSetsResponseAttributesApplicationsAssistModes var0,
      String var1,
      String var2,
      Integer var3,
      UpdateSetsResponseAttributesApplicationsAssistModes.Pki var4,
      Long var5,
      Integer var6,
      Integer var7,
      String var8,
      String var9,
      String var10,
      String var11,
      String var12,
      String var13,
      int var14,
      Object var15
   ) {
      if ((var14 & 1) != 0) {
         var1 = var0.productCode;
      }

      if ((var14 & 2) != 0) {
         var2 = var0.id;
      }

      if ((var14 & 4) != 0) {
         var3 = var0.version;
      }

      if ((var14 & 8) != 0) {
         var4 = var0.pki;
      }

      if ((var14 & 16) != 0) {
         var5 = var0.fileSizeBytes;
      }

      if ((var14 & 32) != 0) {
         var6 = var0.modeStrength;
      }

      if ((var14 & 64) != 0) {
         var7 = var0.modeRange;
      }

      if ((var14 & 128) != 0) {
         var8 = var0.fileHash;
      }

      if ((var14 & 256) != 0) {
         var9 = var0.downloadUrl;
      }

      if ((var14 & 512) != 0) {
         var10 = var0.shortName;
      }

      if ((var14 & 1024) != 0) {
         var11 = var0.localizedName;
      }

      if ((var14 & 2048) != 0) {
         var12 = var0.localizedDescription;
      }

      if ((var14 & 4096) != 0) {
         var13 = var0.localizedReleaseNotes;
      }

      return var0.copy(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13);
   }

   @NotNull
   @Override
   public String toString() {
      return "UpdateSetsResponseAttributesApplicationsAssistModes(productCode="
         + this.productCode
         + ", id="
         + this.id
         + ", version="
         + this.version
         + ", pki="
         + this.pki
         + ", fileSizeBytes="
         + this.fileSizeBytes
         + ", modeStrength="
         + this.modeStrength
         + ", modeRange="
         + this.modeRange
         + ", fileHash="
         + this.fileHash
         + ", downloadUrl="
         + this.downloadUrl
         + ", shortName="
         + this.shortName
         + ", localizedName="
         + this.localizedName
         + ", localizedDescription="
         + this.localizedDescription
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
      result = result * 31 + (this.modeStrength == null ? 0 : this.modeStrength.hashCode());
      result = result * 31 + (this.modeRange == null ? 0 : this.modeRange.hashCode());
      result = result * 31 + (this.fileHash == null ? 0 : this.fileHash.hashCode());
      result = result * 31 + (this.downloadUrl == null ? 0 : this.downloadUrl.hashCode());
      result = result * 31 + (this.shortName == null ? 0 : this.shortName.hashCode());
      result = result * 31 + (this.localizedName == null ? 0 : this.localizedName.hashCode());
      result = result * 31 + (this.localizedDescription == null ? 0 : this.localizedDescription.hashCode());
      return result * 31 + (this.localizedReleaseNotes == null ? 0 : this.localizedReleaseNotes.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof UpdateSetsResponseAttributesApplicationsAssistModes var2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.productCode, var2.productCode)) {
         return false;
      } else if (!Intrinsics.areEqual(this.id, var2.id)) {
         return false;
      } else if (!Intrinsics.areEqual(this.version, var2.version)) {
         return false;
      } else if (this.pki != var2.pki) {
         return false;
      } else if (!Intrinsics.areEqual(this.fileSizeBytes, var2.fileSizeBytes)) {
         return false;
      } else if (!Intrinsics.areEqual(this.modeStrength, var2.modeStrength)) {
         return false;
      } else if (!Intrinsics.areEqual(this.modeRange, var2.modeRange)) {
         return false;
      } else if (!Intrinsics.areEqual(this.fileHash, var2.fileHash)) {
         return false;
      } else if (!Intrinsics.areEqual(this.downloadUrl, var2.downloadUrl)) {
         return false;
      } else if (!Intrinsics.areEqual(this.shortName, var2.shortName)) {
         return false;
      } else if (!Intrinsics.areEqual(this.localizedName, var2.localizedName)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.localizedDescription, var2.localizedDescription)
            ? false
            : Intrinsics.areEqual(this.localizedReleaseNotes, var2.localizedReleaseNotes);
      }
   }

   public UpdateSetsResponseAttributesApplicationsAssistModes() {
      this(null, null, null, null, null, null, null, null, null, null, null, null, null, 8191, null);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n\u00a8\u0006\u000b",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetsResponseAttributesApplicationsAssistModes$Pki;",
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
      private static final UpdateSetsResponseAttributesApplicationsAssistModes.Pki[] $VALUES = $values();

      Pki(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final UpdateSetsResponseAttributesApplicationsAssistModes.Pki[] $values() {
         return new UpdateSetsResponseAttributesApplicationsAssistModes.Pki[]{prod, dev, aws, sample};
      }
   }
}
