package com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.IbdVersionInfo;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.IbdVersionInfo.Type;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2DuProductLine;
import com.vdurmont.semver4j.Semver;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0011J\t\u0010)\u001a\u00020\u0003H\u00c6\u0003J\t\u0010*\u001a\u00020\u0005H\u00c6\u0003J\t\u0010+\u001a\u00020\u0003H\u00c6\u0003J\t\u0010,\u001a\u00020\u0003H\u00c6\u0003J\t\u0010-\u001a\u00020\tH\u00c6\u0003J\u0011\u0010.\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u000bH\u00c6\u0003J\t\u0010/\u001a\u00020\rH\u00c6\u0003J\t\u00100\u001a\u00020\u000fH\u00c6\u0003J\t\u00101\u001a\u00020\u0003H\u00c6\u0003Jk\u00102\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u0003H\u00c6\u0001J\u0013\u00103\u001a\u0002042\b\u00105\u001a\u0004\u0018\u000106H\u00d6\u0003J\t\u00107\u001a\u00020\tH\u00d6\u0001J\t\u00108\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0010\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\u0003X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\f\u001a\u00020\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0006\u001a\u00020\u0003X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0014\u0010\u001b\u001a\u00020\u0003X\u0096D\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0013R\u0011\u0010\u000e\u001a\u00020\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0014\u0010!\u001a\u00020\"X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0014\u0010'\u001a\u00020\u0003X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0013\u00a8\u00069",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/ibdupdate/Bes2DuApplication;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/obc/IbdVersionInfo;",
         "name",
         "",
         "version",
         "Lcom/vdurmont/semver4j/Semver;",
         "localizedReleaseNotes",
         "downloadUrl",
         "downloadSize",
         "",
         "segments",
         "",
         "fblSignature",
         "",
         "productLine",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2DuProductLine;",
         "bikeModel",
         "(Ljava/lang/String;Lcom/vdurmont/semver4j/Semver;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;[BLcom/bosch/ebike/diagnostic/service/bes2/data/Bes2DuProductLine;Ljava/lang/String;)V",
         "getBikeModel",
         "()Ljava/lang/String;",
         "getDownloadSize",
         "()I",
         "getDownloadUrl",
         "getFblSignature",
         "()[B",
         "getLocalizedReleaseNotes",
         "getName",
         "pki",
         "getPki",
         "getProductLine",
         "()Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2DuProductLine;",
         "getSegments",
         "()Ljava/util/List;",
         "type",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/obc/IbdVersionInfo$Type;",
         "getType",
         "()Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/obc/IbdVersionInfo$Type;",
         "getVersion",
         "()Lcom/vdurmont/semver4j/Semver;",
         "versionString",
         "getVersionString",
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
         "",
         "hashCode",
         "toString",
         "eds-domain-obc"
   }
)
public final class Bes2DuApplication implements IbdVersionInfo {
   @NotNull
   private final String name;
   @NotNull
   private final Semver version;
   @NotNull
   private final String localizedReleaseNotes;
   @NotNull
   private final String downloadUrl;
   private final int downloadSize;
   @Nullable
   private final List<Integer> segments;
   @NotNull
   private final byte[] fblSignature;
   @NotNull
   private final Bes2DuProductLine productLine;
   @NotNull
   private final String bikeModel;
   @NotNull
   private final String pki;
   @NotNull
   private final Type type;
   @NotNull
   private final String versionString;

   public Bes2DuApplication(
      @NotNull String name,
      @NotNull Semver version,
      @NotNull String localizedReleaseNotes,
      @NotNull String downloadUrl,
      int downloadSize,
      @Nullable List<Integer> segments,
      @NotNull byte[] fblSignature,
      @NotNull Bes2DuProductLine productLine,
      @NotNull String bikeModel
   ) {
      super();
      Intrinsics.checkNotNullParameter(name, "name");
      Intrinsics.checkNotNullParameter(version, "version");
      Intrinsics.checkNotNullParameter(localizedReleaseNotes, "localizedReleaseNotes");
      Intrinsics.checkNotNullParameter(downloadUrl, "downloadUrl");
      Intrinsics.checkNotNullParameter(fblSignature, "fblSignature");
      Intrinsics.checkNotNullParameter(productLine, "productLine");
      Intrinsics.checkNotNullParameter(bikeModel, "bikeModel");
      this.name = name;
      this.version = version;
      this.localizedReleaseNotes = localizedReleaseNotes;
      this.downloadUrl = downloadUrl;
      this.downloadSize = downloadSize;
      this.segments = segments;
      this.fblSignature = fblSignature;
      this.productLine = productLine;
      this.bikeModel = bikeModel;
      this.pki = "prod";
      this.type = Type.APPLICATION;
      String var10001 = this.getVersion().toString();
      Intrinsics.checkNotNullExpressionValue(var10001, "version.toString()");
      this.versionString = var10001;
   }

   @NotNull
   @Override
   public String getName() {
      return this.name;
   }

   @NotNull
   @Override
   public Semver getVersion() {
      return this.version;
   }

   @NotNull
   @Override
   public String getLocalizedReleaseNotes() {
      return this.localizedReleaseNotes;
   }

   @NotNull
   @Override
   public String getDownloadUrl() {
      return this.downloadUrl;
   }

   public final int getDownloadSize() {
      return this.downloadSize;
   }

   @Nullable
   public final List<Integer> getSegments() {
      return this.segments;
   }

   @NotNull
   public final byte[] getFblSignature() {
      return this.fblSignature;
   }

   @NotNull
   public final Bes2DuProductLine getProductLine() {
      return this.productLine;
   }

   @NotNull
   public final String getBikeModel() {
      return this.bikeModel;
   }

   @NotNull
   @Override
   public String getPki() {
      return this.pki;
   }

   @NotNull
   @Override
   public Type getType() {
      return this.type;
   }

   @NotNull
   @Override
   public String getVersionString() {
      return this.versionString;
   }

   @NotNull
   public final String component1() {
      return this.getName();
   }

   @NotNull
   public final Semver component2() {
      return this.getVersion();
   }

   @NotNull
   public final String component3() {
      return this.getLocalizedReleaseNotes();
   }

   @NotNull
   public final String component4() {
      return this.getDownloadUrl();
   }

   public final int component5() {
      return this.downloadSize;
   }

   @Nullable
   public final List<Integer> component6() {
      return this.segments;
   }

   @NotNull
   public final byte[] component7() {
      return this.fblSignature;
   }

   @NotNull
   public final Bes2DuProductLine component8() {
      return this.productLine;
   }

   @NotNull
   public final String component9() {
      return this.bikeModel;
   }

   @NotNull
   public final Bes2DuApplication copy(
      @NotNull String name,
      @NotNull Semver version,
      @NotNull String localizedReleaseNotes,
      @NotNull String downloadUrl,
      int downloadSize,
      @Nullable List<Integer> segments,
      @NotNull byte[] fblSignature,
      @NotNull Bes2DuProductLine productLine,
      @NotNull String bikeModel
   ) {
      Intrinsics.checkNotNullParameter(name, "name");
      Intrinsics.checkNotNullParameter(version, "version");
      Intrinsics.checkNotNullParameter(localizedReleaseNotes, "localizedReleaseNotes");
      Intrinsics.checkNotNullParameter(downloadUrl, "downloadUrl");
      Intrinsics.checkNotNullParameter(fblSignature, "fblSignature");
      Intrinsics.checkNotNullParameter(productLine, "productLine");
      Intrinsics.checkNotNullParameter(bikeModel, "bikeModel");
      return new Bes2DuApplication(name, version, localizedReleaseNotes, downloadUrl, downloadSize, segments, fblSignature, productLine, bikeModel);
   }

   public static Bes2DuApplication copy$default(
      Bes2DuApplication var0,
      String var1,
      Semver var2,
      String var3,
      String var4,
      int var5,
      List var6,
      byte[] var7,
      Bes2DuProductLine var8,
      String var9,
      int var10,
      Object var11
   ) {
      if ((var10 & 1) != 0) {
         var1 = var0.getName();
      }

      if ((var10 & 2) != 0) {
         var2 = var0.getVersion();
      }

      if ((var10 & 4) != 0) {
         var3 = var0.getLocalizedReleaseNotes();
      }

      if ((var10 & 8) != 0) {
         var4 = var0.getDownloadUrl();
      }

      if ((var10 & 16) != 0) {
         var5 = var0.downloadSize;
      }

      if ((var10 & 32) != 0) {
         var6 = var0.segments;
      }

      if ((var10 & 64) != 0) {
         var7 = var0.fblSignature;
      }

      if ((var10 & 128) != 0) {
         var8 = var0.productLine;
      }

      if ((var10 & 256) != 0) {
         var9 = var0.bikeModel;
      }

      return var0.copy(var1, var2, var3, var4, var5, var6, var7, var8, var9);
   }

   @NotNull
   @Override
   public String toString() {
      return "Bes2DuApplication(name="
         + this.getName()
         + ", version="
         + this.getVersion()
         + ", localizedReleaseNotes="
         + this.getLocalizedReleaseNotes()
         + ", downloadUrl="
         + this.getDownloadUrl()
         + ", downloadSize="
         + this.downloadSize
         + ", segments="
         + this.segments
         + ", fblSignature="
         + Arrays.toString(this.fblSignature)
         + ", productLine="
         + this.productLine
         + ", bikeModel="
         + this.bikeModel
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.getName().hashCode();
      result = result * 31 + this.getVersion().hashCode();
      result = result * 31 + this.getLocalizedReleaseNotes().hashCode();
      result = result * 31 + this.getDownloadUrl().hashCode();
      result = result * 31 + Integer.hashCode(this.downloadSize);
      result = result * 31 + (this.segments == null ? 0 : this.segments.hashCode());
      result = result * 31 + Arrays.hashCode(this.fblSignature);
      result = result * 31 + this.productLine.hashCode();
      return result * 31 + this.bikeModel.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof Bes2DuApplication var2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.getName(), var2.getName())) {
         return false;
      } else if (!Intrinsics.areEqual(this.getVersion(), var2.getVersion())) {
         return false;
      } else if (!Intrinsics.areEqual(this.getLocalizedReleaseNotes(), var2.getLocalizedReleaseNotes())) {
         return false;
      } else if (!Intrinsics.areEqual(this.getDownloadUrl(), var2.getDownloadUrl())) {
         return false;
      } else if (this.downloadSize != var2.downloadSize) {
         return false;
      } else if (!Intrinsics.areEqual(this.segments, var2.segments)) {
         return false;
      } else if (!Intrinsics.areEqual(this.fblSignature, var2.fblSignature)) {
         return false;
      } else {
         return this.productLine != var2.productLine ? false : Intrinsics.areEqual(this.bikeModel, var2.bikeModel);
      }
   }
}
