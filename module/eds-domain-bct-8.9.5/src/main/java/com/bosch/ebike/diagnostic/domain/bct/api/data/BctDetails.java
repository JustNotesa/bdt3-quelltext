package com.bosch.ebike.diagnostic.domain.bct.api.data;

import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetails;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001BA\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0002\u0010\u000bJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0002H\u00c6\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003JQ\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007H\u00c6\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u00d6\u0003J\t\u0010 \u001a\u00020!H\u00d6\u0001J\t\u0010\"\u001a\u00020\u0007H\u00d6\u0001R\u0016\u0010\t\u001a\u0004\u0018\u00010\u0007X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0002X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\b\u001a\u0004\u0018\u00010\u0007X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u0016\u0010\n\u001a\u0004\u0018\u00010\u0007X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\r\u00a8\u0006#",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BctDetails;",
         "Lcom/bosch/ebike/diagnostic/feature/common/detail/HardwareDetails;",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BctDomain$BctDomainElement;",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BctDomain$BctProductCode;",
         "productName",
         "productCode",
         "partNumber",
         "",
         "serialNumber",
         "hwVersion",
         "swVersion",
         "(Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BctDomain$BctDomainElement;Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BctDomain$BctProductCode;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V",
         "getHwVersion",
         "()Ljava/lang/String;",
         "getPartNumber",
         "getProductCode",
         "()Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BctDomain$BctProductCode;",
         "getProductName",
         "()Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BctDomain$BctDomainElement;",
         "getSerialNumber",
         "getSwVersion",
         "component1",
         "component2",
         "component3",
         "component4",
         "component5",
         "component6",
         "copy",
         "equals",
         "",
         "other",
         "",
         "hashCode",
         "",
         "toString",
         "eds-domain-bct"
   }
)
public final class BctDetails implements HardwareDetails<BctDomain.BctDomainElement, BctDomain.BctProductCode> {
   @Nullable
   private final BctDomain.BctDomainElement productName;
   @Nullable
   private final BctDomain.BctProductCode productCode;
   @Nullable
   private final String partNumber;
   @Nullable
   private final String serialNumber;
   @Nullable
   private final String hwVersion;
   @Nullable
   private final String swVersion;

   public BctDetails(
      @Nullable BctDomain.BctDomainElement productName,
      @Nullable BctDomain.BctProductCode productCode,
      @Nullable String partNumber,
      @Nullable String serialNumber,
      @Nullable String hwVersion,
      @Nullable String swVersion
   ) {
      this.productName = productName;
      this.productCode = productCode;
      this.partNumber = partNumber;
      this.serialNumber = serialNumber;
      this.hwVersion = hwVersion;
      this.swVersion = swVersion;
   }

   @Nullable
   public BctDomain.BctDomainElement getProductName() {
      return this.productName;
   }

   @Nullable
   public BctDomain.BctProductCode getProductCode() {
      return this.productCode;
   }

   @Nullable
   @Override
   public String getPartNumber() {
      return this.partNumber;
   }

   @Nullable
   @Override
   public String getSerialNumber() {
      return this.serialNumber;
   }

   @Nullable
   @Override
   public String getHwVersion() {
      return this.hwVersion;
   }

   @Nullable
   @Override
   public String getSwVersion() {
      return this.swVersion;
   }

   @Nullable
   public final BctDomain.BctDomainElement component1() {
      return this.getProductName();
   }

   @Nullable
   public final BctDomain.BctProductCode component2() {
      return this.getProductCode();
   }

   @Nullable
   public final String component3() {
      return this.getPartNumber();
   }

   @Nullable
   public final String component4() {
      return this.getSerialNumber();
   }

   @Nullable
   public final String component5() {
      return this.getHwVersion();
   }

   @Nullable
   public final String component6() {
      return this.getSwVersion();
   }

   @NotNull
   public final BctDetails copy(
      @Nullable BctDomain.BctDomainElement productName,
      @Nullable BctDomain.BctProductCode productCode,
      @Nullable String partNumber,
      @Nullable String serialNumber,
      @Nullable String hwVersion,
      @Nullable String swVersion
   ) {
      return new BctDetails(productName, productCode, partNumber, serialNumber, hwVersion, swVersion);
   }

   public static BctDetails copy$default(
      BctDetails this$0,
      BctDomain.BctDomainElement productName,
      BctDomain.BctProductCode productCode,
      String partNumber,
      String serialNumber,
      String hwVersion,
      String swVersion,
      int mask,
      Object marker
   ) {
      if ((mask & 1) != 0) {
         productName = this$0.getProductName();
      }

      if ((mask & 2) != 0) {
         productCode = this$0.getProductCode();
      }

      if ((mask & 4) != 0) {
         partNumber = this$0.getPartNumber();
      }

      if ((mask & 8) != 0) {
         serialNumber = this$0.getSerialNumber();
      }

      if ((mask & 16) != 0) {
         hwVersion = this$0.getHwVersion();
      }

      if ((mask & 32) != 0) {
         swVersion = this$0.getSwVersion();
      }

      return this$0.copy(productName, productCode, partNumber, serialNumber, hwVersion, swVersion);
   }

   @NotNull
   @Override
   public String toString() {
      return "BctDetails(productName="
         + this.getProductName()
         + ", productCode="
         + this.getProductCode()
         + ", partNumber="
         + this.getPartNumber()
         + ", serialNumber="
         + this.getSerialNumber()
         + ", hwVersion="
         + this.getHwVersion()
         + ", swVersion="
         + this.getSwVersion()
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.getProductName() == null ? 0 : this.getProductName().hashCode();
      result = result * 31 + (this.getProductCode() == null ? 0 : this.getProductCode().hashCode());
      result = result * 31 + (this.getPartNumber() == null ? 0 : this.getPartNumber().hashCode());
      result = result * 31 + (this.getSerialNumber() == null ? 0 : this.getSerialNumber().hashCode());
      result = result * 31 + (this.getHwVersion() == null ? 0 : this.getHwVersion().hashCode());
      return result * 31 + (this.getSwVersion() == null ? 0 : this.getSwVersion().hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof BctDetails otherBctDetails)) {
         return false;
      } else if (this.getProductName() != otherBctDetails.getProductName()) {
         return false;
      } else if (this.getProductCode() != otherBctDetails.getProductCode()) {
         return false;
      } else if (!Intrinsics.areEqual(this.getPartNumber(), otherBctDetails.getPartNumber())) {
         return false;
      } else if (!Intrinsics.areEqual(this.getSerialNumber(), otherBctDetails.getSerialNumber())) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.getHwVersion(), otherBctDetails.getHwVersion()) ? false : Intrinsics.areEqual(this.getSwVersion(), otherBctDetails.getSwVersion());
      }
   }
}
