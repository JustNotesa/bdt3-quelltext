package com.bosch.ebike.diagnostic.domain.bct.internal;

import com.bosch.ebike.diagnostic.common.common.either.KEitherUtilsKt;
import com.bosch.ebike.diagnostic.domain.bct.api.communication.BctInterface;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BbpDetails;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0005\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\t\u00a8\u0006\u000b",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/domain/bct/internal/BctDataAggregator;",
         "",
         "()V",
         "getBbpDetails",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BbpDetails;",
         "bct",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/communication/BctInterface;",
         "getSoc",
         "",
         "(Lcom/bosch/ebike/diagnostic/domain/bct/api/communication/BctInterface;)Ljava/lang/Integer;",
         "Companion",
         "eds-domain-bct"
   }
)
public final class BctDataAggregator {
   @NotNull
   public static final BctDataAggregator.Companion Companion = new BctDataAggregator.Companion(null);
   @NotNull
   private static final Logger LOGGER;

   @NotNull
   public final BbpDetails getBbpDetails(@NotNull BctInterface bct) {
      Intrinsics.checkNotNullParameter(bct, "bct");
      String partNumber = bct.getPartNumberBbp().orElse(null);
      String productCode = bct.getProductCodeBbp().orElse(null);
      String serialNumber = bct.getSerialNumberBbp().orElse(null);
      String manufacturingDate = bct.getManufacturingDateBbp().orElse(null);
      String hwVersion = bct.getHwVersionBbp().orElse(null);
      String swVersion = bct.getSwVersionBbp().orElse(null);
      String bootloaderVersion = bct.getBootloaderVersionBbp().orElse(null);
      String productName = bct.getProductNameBbp().orElse(null);
      Integer nominalCapacity = KEitherUtilsKt.nonNegativeOrNull(bct.getNomCapacity());
      Double fullChargeCycles = KEitherUtilsKt.nonNegativeOrNull(bct.getFullChargeCycles());
      Integer soc = this.getSoc(bct);
      Logger var10000 = LOGGER;
      Object[] var13 = new Object[]{
         productName, partNumber, productCode, serialNumber, manufacturingDate, hwVersion, swVersion, bootloaderVersion, nominalCapacity, fullChargeCycles, soc
      };
      var10000.debug(
         "getBbpDetails() was called,\nproductName: {}, \npartNumber: {}, \nproductCode: {}, \nserialNumber: {}, \nmanufacturingDate: {}, \nhwVersion: {}, \nswVersion: {}, \nbootloaderVersion: {}, \nnominalCapacity: {}, \nfullChargeCycles {},\nsoc {}",
         var13
      );
      return new BbpDetails(
         productName, partNumber, productCode, serialNumber, manufacturingDate, hwVersion, swVersion, bootloaderVersion, nominalCapacity, fullChargeCycles, soc
      );
   }

   @Nullable
   public final Integer getSoc(@NotNull BctInterface bct) {
      Intrinsics.checkNotNullParameter(bct, "bct");
      return KEitherUtilsKt.nonNegativeOrNull(bct.getSoc());
   }

   public static final Logger access$getLOGGER$cp() {
      return LOGGER;
   }

   static {
      Logger var10000 = LoggerFactory.getLogger(BctDataAggregator.class);
      Intrinsics.checkNotNullExpressionValue(var10000, "getLogger(BctDataAggregator::class.java)");
      LOGGER = var10000;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/domain/bct/internal/BctDataAggregator$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "getLOGGER",
            "()Lorg/slf4j/Logger;",
            "eds-domain-bct"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final Logger getLOGGER() {
         return BctDataAggregator.access$getLOGGER$cp();
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
}
