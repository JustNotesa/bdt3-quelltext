package com.bosch.ebike.diagnostic.service.bes2.container.cff;

import com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType;
import com.vdurmont.semver4j.Semver;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0005\u0018\u00002\u00020\u0001BT\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\f\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0096\u0002J\b\u0010\u0016\u001a\u00020\rH\u0016J\u000e\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0011J\b\u0010\u0019\u001a\u00020\u0003H\u0016R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u001a",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes2/container/cff/CffFirmwareInfo;",
         "Lcom/bosch/ebike/diagnostic/service/bes2/container/cff/CffBinaryInfo;",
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
         "compatibilities",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2ComponentType;",
         "(Ljava/lang/String;Lcom/vdurmont/semver4j/Semver;Lcom/vdurmont/semver4j/Semver;IZLjava/util/List;Lcom/bosch/ebike/diagnostic/service/bes2/container/cff/CryptoInfo;Ljava/util/List;Lkotlin/jvm/internal/DefaultConstructorMarker;)V",
         "equals",
         "other",
         "",
         "hashCode",
         "isCompatible",
         "type",
         "toString",
         "eds-domain-bes2"
   }
)
public final class CffFirmwareInfo extends CffBinaryInfo {
   @NotNull
   private final List<Bes2ComponentType> compatibilities;

   private CffFirmwareInfo(
      String fileName,
      Semver minimumRequiredSoftwareVersion,
      Semver softwareVersion,
      int checksum,
      boolean isEncrypted,
      List<Integer> blockSizes,
      CryptoInfo cryptoInfo,
      List<? extends Bes2ComponentType> compatibilities
   ) {
      super(fileName, minimumRequiredSoftwareVersion, softwareVersion, checksum, isEncrypted, blockSizes, cryptoInfo, null);
      this.compatibilities = (List<Bes2ComponentType>)(List)compatibilities;
   }

   public final boolean isCompatible(@NotNull Bes2ComponentType type) {
      Intrinsics.checkNotNullParameter(type, "type");
      return this.compatibilities.contains(type);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof CffFirmwareInfo)) {
         return false;
      } else {
         return !super.equals(other) ? false : Intrinsics.areEqual(this.compatibilities, ((CffFirmwareInfo)other).compatibilities);
      }
   }

   @Override
   public int hashCode() {
      int result = super.hashCode();
      return 31 * result + this.compatibilities.hashCode();
   }

   @NotNull
   @Override
   public String toString() {
      return "CffFirmwareInfo(compatibilities=" + this.compatibilities + ", base=" + super.toString() + ")";
   }

   public CffFirmwareInfo(
      String fileName,
      Semver minimumRequiredSoftwareVersion,
      Semver softwareVersion,
      int checksum,
      boolean isEncrypted,
      List blockSizes,
      CryptoInfo cryptoInfo,
      List compatibilities,
      DefaultConstructorMarker $constructor_marker
   ) {
      this(fileName, minimumRequiredSoftwareVersion, softwareVersion, checksum, isEncrypted, blockSizes, cryptoInfo, compatibilities);
   }
}
