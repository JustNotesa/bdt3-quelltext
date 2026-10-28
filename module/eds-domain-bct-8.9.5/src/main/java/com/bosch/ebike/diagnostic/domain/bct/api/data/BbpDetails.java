package com.bosch.ebike.diagnostic.domain.bct.api.data;

import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetails;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b \n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0089\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\f\u00a2\u0006\u0002\u0010\u0010J\u000b\u0010!\u001a\u0004\u0018\u00010\u0002H\u00c6\u0003J\u0010\u0010\"\u001a\u0004\u0018\u00010\u000eH\u00c6\u0003\u00a2\u0006\u0002\u0010\u0014J\u0010\u0010#\u001a\u0004\u0018\u00010\fH\u00c6\u0003\u00a2\u0006\u0002\u0010\u0019J\u000b\u0010$\u001a\u0004\u0018\u00010\u0002H\u00c6\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0002H\u00c6\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0002H\u00c6\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0002H\u00c6\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0002H\u00c6\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0002H\u00c6\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0002H\u00c6\u0003J\u0010\u0010+\u001a\u0004\u0018\u00010\fH\u00c6\u0003\u00a2\u0006\u0002\u0010\u0019J\u0092\u0001\u0010,\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\fH\u00c6\u0001\u00a2\u0006\u0002\u0010-J\u0013\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u000101H\u00d6\u0003J\t\u00102\u001a\u00020\fH\u00d6\u0001J\t\u00103\u001a\u00020\u0002H\u00d6\u0001J\u0015\u00104\u001a\u00020\u00002\b\u00105\u001a\u0004\u0018\u00010\f\u00a2\u0006\u0002\u00106R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0002\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0015\u0010\r\u001a\u0004\u0018\u00010\u000e\u00a2\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\b\u001a\u0004\u0018\u00010\u0002X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\f\u00a2\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0002X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0012R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0002X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0012R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u0002X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0012R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0002X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0012R\u0015\u0010\u000f\u001a\u0004\u0018\u00010\f\u00a2\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u001f\u0010\u0019R\u0016\u0010\t\u001a\u0004\u0018\u00010\u0002X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u0012\u00a8\u00067",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BbpDetails;",
         "Lcom/bosch/ebike/diagnostic/feature/common/detail/HardwareDetails;",
         "",
         "productName",
         "partNumber",
         "productCode",
         "serialNumber",
         "manufacturingDate",
         "hwVersion",
         "swVersion",
         "bootloaderVersion",
         "nominalCapacity",
         "",
         "fullChargeCycles",
         "",
         "soc",
         "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/Integer;)V",
         "getBootloaderVersion",
         "()Ljava/lang/String;",
         "getFullChargeCycles",
         "()Ljava/lang/Double;",
         "Ljava/lang/Double;",
         "getHwVersion",
         "getManufacturingDate",
         "getNominalCapacity",
         "()Ljava/lang/Integer;",
         "Ljava/lang/Integer;",
         "getPartNumber",
         "getProductCode",
         "getProductName",
         "getSerialNumber",
         "getSoc",
         "getSwVersion",
         "component1",
         "component10",
         "component11",
         "component2",
         "component3",
         "component4",
         "component5",
         "component6",
         "component7",
         "component8",
         "component9",
         "copy",
         "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/Integer;)Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BbpDetails;",
         "equals",
         "",
         "other",
         "",
         "hashCode",
         "toString",
         "withSoc",
         "newSoc",
         "(Ljava/lang/Integer;)Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BbpDetails;",
         "eds-domain-bct"
   }
)
public final class BbpDetails implements HardwareDetails<String, String> {
   @Nullable
   private final String productName;
   @Nullable
   private final String partNumber;
   @Nullable
   private final String productCode;
   @Nullable
   private final String serialNumber;
   @Nullable
   private final String manufacturingDate;
   @Nullable
   private final String hwVersion;
   @Nullable
   private final String swVersion;
   @Nullable
   private final String bootloaderVersion;
   @Nullable
   private final Integer nominalCapacity;
   @Nullable
   private final Double fullChargeCycles;
   @Nullable
   private final Integer soc;

   public BbpDetails(
      @Nullable String productName,
      @Nullable String partNumber,
      @Nullable String productCode,
      @Nullable String serialNumber,
      @Nullable String manufacturingDate,
      @Nullable String hwVersion,
      @Nullable String swVersion,
      @Nullable String bootloaderVersion,
      @Nullable Integer nominalCapacity,
      @Nullable Double fullChargeCycles,
      @Nullable Integer soc
   ) {
      this.productName = productName;
      this.partNumber = partNumber;
      this.productCode = productCode;
      this.serialNumber = serialNumber;
      this.manufacturingDate = manufacturingDate;
      this.hwVersion = hwVersion;
      this.swVersion = swVersion;
      this.bootloaderVersion = bootloaderVersion;
      this.nominalCapacity = nominalCapacity;
      this.fullChargeCycles = fullChargeCycles;
      this.soc = soc;
   }

   public BbpDetails(
      String var1,
      String var2,
      String var3,
      String var4,
      String var5,
      String var6,
      String var7,
      String var8,
      Integer var9,
      Double var10,
      Integer var11,
      int var12,
      DefaultConstructorMarker var13
   ) {
      if ((var12 & 1) != 0) {
         var1 = null;
      }

      if ((var12 & 2) != 0) {
         var2 = null;
      }

      if ((var12 & 4) != 0) {
         var3 = null;
      }

      if ((var12 & 8) != 0) {
         var4 = null;
      }

      if ((var12 & 16) != 0) {
         var5 = null;
      }

      if ((var12 & 32) != 0) {
         var6 = null;
      }

      if ((var12 & 64) != 0) {
         var7 = null;
      }

      if ((var12 & 128) != 0) {
         var8 = null;
      }

      if ((var12 & 256) != 0) {
         var9 = null;
      }

      if ((var12 & 512) != 0) {
         var10 = null;
      }

      if ((var12 & 1024) != 0) {
         var11 = null;
      }

      this(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
   }

   @Nullable
   public String getProductName() {
      return this.productName;
   }

   @Nullable
   @Override
   public String getPartNumber() {
      return this.partNumber;
   }

   @Nullable
   public String getProductCode() {
      return this.productCode;
   }

   @Nullable
   @Override
   public String getSerialNumber() {
      return this.serialNumber;
   }

   @Nullable
   public final String getManufacturingDate() {
      return this.manufacturingDate;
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
   public final String getBootloaderVersion() {
      return this.bootloaderVersion;
   }

   @Nullable
   public final Integer getNominalCapacity() {
      return this.nominalCapacity;
   }

   @Nullable
   public final Double getFullChargeCycles() {
      return this.fullChargeCycles;
   }

   @Nullable
   public final Integer getSoc() {
      return this.soc;
   }

   @NotNull
   public final BbpDetails withSoc(@Nullable Integer newSoc) {
      return new BbpDetails(
         this.getProductName(),
         this.getPartNumber(),
         this.getProductCode(),
         this.getSerialNumber(),
         this.manufacturingDate,
         this.getHwVersion(),
         this.getSwVersion(),
         this.bootloaderVersion,
         this.nominalCapacity,
         this.fullChargeCycles,
         newSoc
      );
   }

   @Nullable
   public final String component1() {
      return this.getProductName();
   }

   @Nullable
   public final String component2() {
      return this.getPartNumber();
   }

   @Nullable
   public final String component3() {
      return this.getProductCode();
   }

   @Nullable
   public final String component4() {
      return this.getSerialNumber();
   }

   @Nullable
   public final String component5() {
      return this.manufacturingDate;
   }

   @Nullable
   public final String component6() {
      return this.getHwVersion();
   }

   @Nullable
   public final String component7() {
      return this.getSwVersion();
   }

   @Nullable
   public final String component8() {
      return this.bootloaderVersion;
   }

   @Nullable
   public final Integer component9() {
      return this.nominalCapacity;
   }

   @Nullable
   public final Double component10() {
      return this.fullChargeCycles;
   }

   @Nullable
   public final Integer component11() {
      return this.soc;
   }

   @NotNull
   public final BbpDetails copy(
      @Nullable String productName,
      @Nullable String partNumber,
      @Nullable String productCode,
      @Nullable String serialNumber,
      @Nullable String manufacturingDate,
      @Nullable String hwVersion,
      @Nullable String swVersion,
      @Nullable String bootloaderVersion,
      @Nullable Integer nominalCapacity,
      @Nullable Double fullChargeCycles,
      @Nullable Integer soc
   ) {
      return new BbpDetails(
         productName, partNumber, productCode, serialNumber, manufacturingDate, hwVersion, swVersion, bootloaderVersion, nominalCapacity, fullChargeCycles, soc
      );
   }

   public static BbpDetails copy$default(
      BbpDetails var0,
      String var1,
      String var2,
      String var3,
      String var4,
      String var5,
      String var6,
      String var7,
      String var8,
      Integer var9,
      Double var10,
      Integer var11,
      int var12,
      Object var13
   ) {
      if ((var12 & 1) != 0) {
         var1 = var0.getProductName();
      }

      if ((var12 & 2) != 0) {
         var2 = var0.getPartNumber();
      }

      if ((var12 & 4) != 0) {
         var3 = var0.getProductCode();
      }

      if ((var12 & 8) != 0) {
         var4 = var0.getSerialNumber();
      }

      if ((var12 & 16) != 0) {
         var5 = var0.manufacturingDate;
      }

      if ((var12 & 32) != 0) {
         var6 = var0.getHwVersion();
      }

      if ((var12 & 64) != 0) {
         var7 = var0.getSwVersion();
      }

      if ((var12 & 128) != 0) {
         var8 = var0.bootloaderVersion;
      }

      if ((var12 & 256) != 0) {
         var9 = var0.nominalCapacity;
      }

      if ((var12 & 512) != 0) {
         var10 = var0.fullChargeCycles;
      }

      if ((var12 & 1024) != 0) {
         var11 = var0.soc;
      }

      return var0.copy(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
   }

   @NotNull
   @Override
   public String toString() {
      return "BbpDetails(productName="
         + this.getProductName()
         + ", partNumber="
         + this.getPartNumber()
         + ", productCode="
         + this.getProductCode()
         + ", serialNumber="
         + this.getSerialNumber()
         + ", manufacturingDate="
         + this.manufacturingDate
         + ", hwVersion="
         + this.getHwVersion()
         + ", swVersion="
         + this.getSwVersion()
         + ", bootloaderVersion="
         + this.bootloaderVersion
         + ", nominalCapacity="
         + this.nominalCapacity
         + ", fullChargeCycles="
         + this.fullChargeCycles
         + ", soc="
         + this.soc
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.getProductName() == null ? 0 : this.getProductName().hashCode();
      result = result * 31 + (this.getPartNumber() == null ? 0 : this.getPartNumber().hashCode());
      result = result * 31 + (this.getProductCode() == null ? 0 : this.getProductCode().hashCode());
      result = result * 31 + (this.getSerialNumber() == null ? 0 : this.getSerialNumber().hashCode());
      result = result * 31 + (this.manufacturingDate == null ? 0 : this.manufacturingDate.hashCode());
      result = result * 31 + (this.getHwVersion() == null ? 0 : this.getHwVersion().hashCode());
      result = result * 31 + (this.getSwVersion() == null ? 0 : this.getSwVersion().hashCode());
      result = result * 31 + (this.bootloaderVersion == null ? 0 : this.bootloaderVersion.hashCode());
      result = result * 31 + (this.nominalCapacity == null ? 0 : this.nominalCapacity.hashCode());
      result = result * 31 + (this.fullChargeCycles == null ? 0 : this.fullChargeCycles.hashCode());
      return result * 31 + (this.soc == null ? 0 : this.soc.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof BbpDetails var2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.getProductName(), var2.getProductName())) {
         return false;
      } else if (!Intrinsics.areEqual(this.getPartNumber(), var2.getPartNumber())) {
         return false;
      } else if (!Intrinsics.areEqual(this.getProductCode(), var2.getProductCode())) {
         return false;
      } else if (!Intrinsics.areEqual(this.getSerialNumber(), var2.getSerialNumber())) {
         return false;
      } else if (!Intrinsics.areEqual(this.manufacturingDate, var2.manufacturingDate)) {
         return false;
      } else if (!Intrinsics.areEqual(this.getHwVersion(), var2.getHwVersion())) {
         return false;
      } else if (!Intrinsics.areEqual(this.getSwVersion(), var2.getSwVersion())) {
         return false;
      } else if (!Intrinsics.areEqual(this.bootloaderVersion, var2.bootloaderVersion)) {
         return false;
      } else if (!Intrinsics.areEqual(this.nominalCapacity, var2.nominalCapacity)) {
         return false;
      } else {
         return !Intrinsics.areEqual((Object)this.fullChargeCycles, (Object)var2.fullChargeCycles) ? false : Intrinsics.areEqual(this.soc, var2.soc);
      }
   }

   public BbpDetails() {
      this(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
   }
}
