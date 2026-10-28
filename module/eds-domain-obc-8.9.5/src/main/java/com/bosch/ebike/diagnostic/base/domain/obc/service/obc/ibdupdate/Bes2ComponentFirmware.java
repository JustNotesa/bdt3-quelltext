package com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.IbdVersionInfo;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.IbdVersionInfo.Type;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType;
import com.vdurmont.semver4j.Semver;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u00a2\u0006\u0002\u0010\u0011J\t\u0010+\u001a\u00020\u0003H\u00c6\u0003J\t\u0010,\u001a\u00020\u0005H\u00c6\u0003J\t\u0010-\u001a\u00020\u0007H\u00c6\u0003J\t\u0010.\u001a\u00020\tH\u00c6\u0003J\t\u0010/\u001a\u00020\tH\u00c6\u0003J\t\u00100\u001a\u00020\fH\u00c6\u0003J\u000f\u00101\u001a\b\u0012\u0004\u0012\u00020\f0\u000eH\u00c6\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0010H\u00c6\u0003Ja\u00103\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u00c6\u0001J\u0013\u00104\u001a\u0002052\b\u00106\u001a\u0004\u0018\u000107H\u00d6\u0003J\t\u00108\u001a\u00020\fH\u00d6\u0001J\t\u00109\u001a\u00020\tH\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u000b\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\n\u001a\u00020\tX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\b\u001a\u00020\tX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0017R\u0016\u0010\u001d\u001a\u0004\u0018\u00010\tX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0017R\u0014\u0010\u001f\u001a\u00020\tX\u0096D\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u0017R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0016\u0010#\u001a\u0004\u0018\u00010$X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0014\u0010)\u001a\u00020\tX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b*\u0010\u0017\u00a8\u0006:",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/ibdupdate/Bes2ComponentFirmware;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/obc/IbdVersionInfo;",
         "componentType",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2ComponentType;",
         "version",
         "Lcom/vdurmont/semver4j/Semver;",
         "firmwareType",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/ibdupdate/Bes2SoftwareComponentType;",
         "localizedReleaseNotes",
         "",
         "downloadUrl",
         "downloadSize",
         "",
         "segments",
         "",
         "fblSignature",
         "",
         "(Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2ComponentType;Lcom/vdurmont/semver4j/Semver;Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/ibdupdate/Bes2SoftwareComponentType;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;[B)V",
         "getComponentType",
         "()Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2ComponentType;",
         "getDownloadSize",
         "()I",
         "getDownloadUrl",
         "()Ljava/lang/String;",
         "getFblSignature",
         "()[B",
         "getFirmwareType",
         "()Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/ibdupdate/Bes2SoftwareComponentType;",
         "getLocalizedReleaseNotes",
         "name",
         "getName",
         "pki",
         "getPki",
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
public final class Bes2ComponentFirmware implements IbdVersionInfo {
   @NotNull
   private final Bes2ComponentType componentType;
   @NotNull
   private final Semver version;
   @NotNull
   private final Bes2SoftwareComponentType firmwareType;
   @NotNull
   private final String localizedReleaseNotes;
   @NotNull
   private final String downloadUrl;
   private final int downloadSize;
   @NotNull
   private final List<Integer> segments;
   @Nullable
   private final byte[] fblSignature;
   @NotNull
   private final String pki;
   @Nullable
   private final String name = null;
   @NotNull
   private final String versionString;
   @Nullable
   private final Type type;

   public Bes2ComponentFirmware(
      @NotNull Bes2ComponentType componentType,
      @NotNull Semver version,
      @NotNull Bes2SoftwareComponentType firmwareType,
      @NotNull String localizedReleaseNotes,
      @NotNull String downloadUrl,
      int downloadSize,
      @NotNull List<Integer> segments,
      @Nullable byte[] fblSignature
   ) {
      super();
      Intrinsics.checkNotNullParameter(componentType, "componentType");
      Intrinsics.checkNotNullParameter(version, "version");
      Intrinsics.checkNotNullParameter(firmwareType, "firmwareType");
      Intrinsics.checkNotNullParameter(localizedReleaseNotes, "localizedReleaseNotes");
      Intrinsics.checkNotNullParameter(downloadUrl, "downloadUrl");
      Intrinsics.checkNotNullParameter(segments, "segments");
      this.componentType = componentType;
      this.version = version;
      this.firmwareType = firmwareType;
      this.localizedReleaseNotes = localizedReleaseNotes;
      this.downloadUrl = downloadUrl;
      this.downloadSize = downloadSize;
      this.segments = segments;
      this.fblSignature = fblSignature;
      this.pki = "prod";
      // REKONSTRUIERT aus Bytecode: versionString = version.toString()
      String var10001 = this.getVersion().toString();
      Intrinsics.checkNotNullExpressionValue(var10001, "version.toString()");
      this.versionString = var10001;

      this.type = switch (Bes2ComponentFirmware.WhenMappings.$EnumSwitchMapping$0[this.firmwareType.ordinal()]) {
         case 1 -> Type.BOOTLOADER;
         case 2 -> Type.FIRMWARE;
         case 3 -> null;
         case 4 -> null;
         default -> throw new NoWhenBranchMatchedException();
      };
   }

   @NotNull
   public final Bes2ComponentType getComponentType() {
      return this.componentType;
   }

   @NotNull
   @Override
   public Semver getVersion() {
      return this.version;
   }

   @NotNull
   public final Bes2SoftwareComponentType getFirmwareType() {
      return this.firmwareType;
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

   @NotNull
   public final List<Integer> getSegments() {
      return this.segments;
   }

   @Nullable
   public final byte[] getFblSignature() {
      return this.fblSignature;
   }

   @NotNull
   @Override
   public String getPki() {
      return this.pki;
   }

   @Nullable
   @Override
   public String getName() {
      return this.name;
   }

   @NotNull
   @Override
   public String getVersionString() {
      return this.versionString;
   }

   @Nullable
   @Override
   public Type getType() {
      return this.type;
   }

   @NotNull
   public final Bes2ComponentType component1() {
      return this.componentType;
   }

   @NotNull
   public final Semver component2() {
      return this.getVersion();
   }

   @NotNull
   public final Bes2SoftwareComponentType component3() {
      return this.firmwareType;
   }

   @NotNull
   public final String component4() {
      return this.getLocalizedReleaseNotes();
   }

   @NotNull
   public final String component5() {
      return this.getDownloadUrl();
   }

   public final int component6() {
      return this.downloadSize;
   }

   @NotNull
   public final List<Integer> component7() {
      return this.segments;
   }

   @Nullable
   public final byte[] component8() {
      return this.fblSignature;
   }

   @NotNull
   public final Bes2ComponentFirmware copy(
      @NotNull Bes2ComponentType componentType,
      @NotNull Semver version,
      @NotNull Bes2SoftwareComponentType firmwareType,
      @NotNull String localizedReleaseNotes,
      @NotNull String downloadUrl,
      int downloadSize,
      @NotNull List<Integer> segments,
      @Nullable byte[] fblSignature
   ) {
      Intrinsics.checkNotNullParameter(componentType, "componentType");
      Intrinsics.checkNotNullParameter(version, "version");
      Intrinsics.checkNotNullParameter(firmwareType, "firmwareType");
      Intrinsics.checkNotNullParameter(localizedReleaseNotes, "localizedReleaseNotes");
      Intrinsics.checkNotNullParameter(downloadUrl, "downloadUrl");
      Intrinsics.checkNotNullParameter(segments, "segments");
      return new Bes2ComponentFirmware(componentType, version, firmwareType, localizedReleaseNotes, downloadUrl, downloadSize, segments, fblSignature);
   }

   public static Bes2ComponentFirmware copy$default(
      Bes2ComponentFirmware var0,
      Bes2ComponentType var1,
      Semver var2,
      Bes2SoftwareComponentType var3,
      String var4,
      String var5,
      int var6,
      List var7,
      byte[] var8,
      int var9,
      Object var10
   ) {
      if ((var9 & 1) != 0) {
         var1 = var0.componentType;
      }

      if ((var9 & 2) != 0) {
         var2 = var0.getVersion();
      }

      if ((var9 & 4) != 0) {
         var3 = var0.firmwareType;
      }

      if ((var9 & 8) != 0) {
         var4 = var0.getLocalizedReleaseNotes();
      }

      if ((var9 & 16) != 0) {
         var5 = var0.getDownloadUrl();
      }

      if ((var9 & 32) != 0) {
         var6 = var0.downloadSize;
      }

      if ((var9 & 64) != 0) {
         var7 = var0.segments;
      }

      if ((var9 & 128) != 0) {
         var8 = var0.fblSignature;
      }

      return var0.copy(var1, var2, var3, var4, var5, var6, var7, var8);
   }

   @NotNull
   @Override
   public String toString() {
      return "Bes2ComponentFirmware(componentType="
         + this.componentType
         + ", version="
         + this.getVersion()
         + ", firmwareType="
         + this.firmwareType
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
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.componentType.hashCode();
      result = result * 31 + this.getVersion().hashCode();
      result = result * 31 + this.firmwareType.hashCode();
      result = result * 31 + this.getLocalizedReleaseNotes().hashCode();
      result = result * 31 + this.getDownloadUrl().hashCode();
      result = result * 31 + Integer.hashCode(this.downloadSize);
      result = result * 31 + this.segments.hashCode();
      return result * 31 + (this.fblSignature == null ? 0 : Arrays.hashCode(this.fblSignature));
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof Bes2ComponentFirmware var2)) {
         return false;
      } else if (this.componentType != var2.componentType) {
         return false;
      } else if (!Intrinsics.areEqual(this.getVersion(), var2.getVersion())) {
         return false;
      } else if (this.firmwareType != var2.firmwareType) {
         return false;
      } else if (!Intrinsics.areEqual(this.getLocalizedReleaseNotes(), var2.getLocalizedReleaseNotes())) {
         return false;
      } else if (!Intrinsics.areEqual(this.getDownloadUrl(), var2.getDownloadUrl())) {
         return false;
      } else if (this.downloadSize != var2.downloadSize) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.segments, var2.segments) ? false : Intrinsics.areEqual(this.fblSignature, var2.fblSignature);
      }
   }

   // $FF: synthetic class
   // REKONSTRUIERT aus Bytecode: Kotlin-WhenMappings
   public static final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] var0 = new int[com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.Bes2SoftwareComponentType.values().length];
         var0[com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.Bes2SoftwareComponentType.FLASH_DRIVER.ordinal()] = 1;
         var0[com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.Bes2SoftwareComponentType.FIRMWARE.ordinal()] = 2;
         var0[com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.Bes2SoftwareComponentType.FRONTEND_APP.ordinal()] = 3;
         var0[com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.Bes2SoftwareComponentType.BACKEND_APP.ordinal()] = 4;
         $EnumSwitchMapping$0 = var0;
      }
   }
}
