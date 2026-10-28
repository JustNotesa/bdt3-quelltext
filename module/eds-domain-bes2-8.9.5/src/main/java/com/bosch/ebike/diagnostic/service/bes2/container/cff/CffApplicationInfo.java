package com.bosch.ebike.diagnostic.service.bes2.container.cff;

import com.bosch.ebike.diagnostic.service.bes2.data.Bes2DuProductLine;
import com.vdurmont.semver4j.Semver;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001BV\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0013J\u0013\u0010\u0018\u001a\u00020\n2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0096\u0002J\b\u0010\u001b\u001a\u00020\rH\u0016J\b\u0010\u001c\u001a\u00020\u0003H\u0016R\u0011\u0010\u0012\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0010\u001a\u00020\u0011\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u001d",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes2/container/cff/CffApplicationInfo;",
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
         "productLine",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2DuProductLine;",
         "parameterId",
         "(Ljava/lang/String;Lcom/vdurmont/semver4j/Semver;Lcom/vdurmont/semver4j/Semver;IZLjava/util/List;Lcom/bosch/ebike/diagnostic/service/bes2/container/cff/CryptoInfo;Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2DuProductLine;Ljava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V",
         "getParameterId",
         "()Ljava/lang/String;",
         "getProductLine",
         "()Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2DuProductLine;",
         "equals",
         "other",
         "",
         "hashCode",
         "toString",
         "eds-domain-bes2"
   }
)
public final class CffApplicationInfo extends CffBinaryInfo {
   @NotNull
   private final Bes2DuProductLine productLine;
   @NotNull
   private final String parameterId;

   private CffApplicationInfo(
      String fileName,
      Semver minimumRequiredSoftwareVersion,
      Semver softwareVersion,
      int checksum,
      boolean isEncrypted,
      List<Integer> blockSizes,
      CryptoInfo cryptoInfo,
      Bes2DuProductLine productLine,
      String parameterId
   ) {
      super(fileName, minimumRequiredSoftwareVersion, softwareVersion, checksum, isEncrypted, blockSizes, cryptoInfo, null);
      this.productLine = productLine;
      this.parameterId = parameterId;
   }

   @NotNull
   public final Bes2DuProductLine getProductLine() {
      return this.productLine;
   }

   @NotNull
   public final String getParameterId() {
      return this.parameterId;
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof CffApplicationInfo)) {
         return false;
      } else {
         return !super.equals(other) ? false : this.productLine == ((CffApplicationInfo)other).productLine;
      }
   }

   @Override
   public int hashCode() {
      int result = super.hashCode();
      return 31 * result + this.productLine.hashCode();
   }

   @NotNull
   @Override
   public String toString() {
      return "CffApplicationInfo(productLine=" + this.productLine + ", base=" + super.toString() + ")";
   }

   public CffApplicationInfo(
      String fileName,
      Semver minimumRequiredSoftwareVersion,
      Semver softwareVersion,
      int checksum,
      boolean isEncrypted,
      List blockSizes,
      CryptoInfo cryptoInfo,
      Bes2DuProductLine productLine,
      String parameterId,
      DefaultConstructorMarker $constructor_marker
   ) {
      this(fileName, minimumRequiredSoftwareVersion, softwareVersion, checksum, isEncrypted, blockSizes, cryptoInfo, productLine, parameterId);
   }
}
