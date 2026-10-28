package com.bosch.ebike.diagnostic.service.bes2.container.cff;

import com.vdurmont.semver4j.Semver;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinbruecke.KotlinBruecke;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\b&\u0018\u00002\u00020\u0001BF\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0010J\u0013\u0010\u001e\u001a\u00020\n2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010 \u001a\u00020\rH\u0016J\b\u0010!\u001a\u00020\u0003H\u0016R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0007\u001a\u00020\b\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u000e\u001a\u00020\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u001aR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001c\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b\u00a1\u001e0\u0001\n\u0002\b!\u00a8\u0006\"",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes2/container/cff/CffBinaryInfo;",
         "",
         "fileName",
         "",
         "minimumRequiredSoftwareVersion",
         "Lcom/vdurmont/semver4j/Semver;",
         "softwareVersion",
         "checksum",
         "Lkotlin/UInt;",
         "isEncrypted",
         "",
         "blockSizes",
         "",
         "",
         "cryptoInfo",
         "Lcom/bosch/ebike/diagnostic/service/bes2/container/cff/CryptoInfo;",
         "(Ljava/lang/String;Lcom/vdurmont/semver4j/Semver;Lcom/vdurmont/semver4j/Semver;IZLjava/util/List;Lcom/bosch/ebike/diagnostic/service/bes2/container/cff/CryptoInfo;Lkotlin/jvm/internal/DefaultConstructorMarker;)V",
         "getBlockSizes",
         "()Ljava/util/List;",
         "getChecksum-pVg5ArA",
         "()I",
         "I",
         "getCryptoInfo",
         "()Lcom/bosch/ebike/diagnostic/service/bes2/container/cff/CryptoInfo;",
         "getFileName",
         "()Ljava/lang/String;",
         "()Z",
         "getMinimumRequiredSoftwareVersion",
         "()Lcom/vdurmont/semver4j/Semver;",
         "getSoftwareVersion",
         "equals",
         "other",
         "hashCode",
         "toString",
         "eds-domain-bes2"
   }
)
public abstract class CffBinaryInfo {
   @NotNull
   private final String fileName;
   @NotNull
   private final Semver minimumRequiredSoftwareVersion;
   @NotNull
   private final Semver softwareVersion;
   private final int checksum;
   private final boolean isEncrypted;
   @NotNull
   private final List<Integer> blockSizes;
   @NotNull
   private final CryptoInfo cryptoInfo;

   private CffBinaryInfo(
      String fileName,
      Semver minimumRequiredSoftwareVersion,
      Semver softwareVersion,
      int checksum,
      boolean isEncrypted,
      List<Integer> blockSizes,
      CryptoInfo cryptoInfo
   ) {
      this.fileName = fileName;
      this.minimumRequiredSoftwareVersion = minimumRequiredSoftwareVersion;
      this.softwareVersion = softwareVersion;
      this.checksum = checksum;
      this.isEncrypted = isEncrypted;
      this.blockSizes = blockSizes;
      this.cryptoInfo = cryptoInfo;
   }

   @NotNull
   public final String getFileName() {
      return this.fileName;
   }

   @NotNull
   public final Semver getMinimumRequiredSoftwareVersion() {
      return this.minimumRequiredSoftwareVersion;
   }

   @NotNull
   public final Semver getSoftwareVersion() {
      return this.softwareVersion;
   }

   public final int getChecksum$pVg5ArA() {
      return this.checksum;
   }

   public final boolean isEncrypted() {
      return this.isEncrypted;
   }

   @NotNull
   public final List<Integer> getBlockSizes() {
      return this.blockSizes;
   }

   @NotNull
   public final CryptoInfo getCryptoInfo() {
      return this.cryptoInfo;
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof CffBinaryInfo)) {
         return false;
      } else if (!Intrinsics.areEqual(this.fileName, ((CffBinaryInfo)other).fileName)) {
         return false;
      } else if (!Intrinsics.areEqual(this.minimumRequiredSoftwareVersion, ((CffBinaryInfo)other).minimumRequiredSoftwareVersion)) {
         return false;
      } else if (!Intrinsics.areEqual(this.softwareVersion, ((CffBinaryInfo)other).softwareVersion)) {
         return false;
      } else if (this.checksum != ((CffBinaryInfo)other).checksum) {
         return false;
      } else if (this.isEncrypted != ((CffBinaryInfo)other).isEncrypted) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.blockSizes, ((CffBinaryInfo)other).blockSizes)
            ? false
            : Intrinsics.areEqual(this.cryptoInfo, ((CffBinaryInfo)other).cryptoInfo);
      }
   }

   @Override
   public int hashCode() {
      int result = this.fileName.hashCode();
      result = 31 * result + this.minimumRequiredSoftwareVersion.hashCode();
      result = 31 * result + this.softwareVersion.hashCode();
      result = 31 * result + KotlinBruecke.UInt_hashCode$impl(this.checksum);
      result = 31 * result + Boolean.hashCode(this.isEncrypted);
      result = 31 * result + this.blockSizes.hashCode();
      return 31 * result + this.cryptoInfo.hashCode();
   }

   @NotNull
   @Override
   public String toString() {
      return "CffBinaryInfo(fileName='"
         + this.fileName
         + "', minimumRequiredSoftwareVersion="
         + this.minimumRequiredSoftwareVersion
         + ", softwareVersion="
         + this.softwareVersion
         + ", checksum="
         + KotlinBruecke.UInt_toString$impl(this.checksum)
         + ", isEncrypted="
         + this.isEncrypted
         + ", blockSizes="
         + this.blockSizes
         + ", cryptoInfo="
         + this.cryptoInfo
         + ")";
   }

   public CffBinaryInfo(
      String fileName,
      Semver minimumRequiredSoftwareVersion,
      Semver softwareVersion,
      int checksum,
      boolean isEncrypted,
      List blockSizes,
      CryptoInfo cryptoInfo,
      DefaultConstructorMarker $constructor_marker
   ) {
      this(fileName, minimumRequiredSoftwareVersion, softwareVersion, checksum, isEncrypted, blockSizes, cryptoInfo);
   }
}
