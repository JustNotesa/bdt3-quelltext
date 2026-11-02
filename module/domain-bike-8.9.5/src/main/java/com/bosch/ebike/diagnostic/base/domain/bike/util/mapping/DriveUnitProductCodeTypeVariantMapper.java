package com.bosch.ebike.diagnostic.base.domain.bike.util.mapping;

import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import java.util.stream.Stream;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/bike/util/mapping/DriveUnitProductCodeTypeVariantMapper;",
         "Lcom/bosch/ebike/diagnostic/base/domain/bike/util/mapping/AbstractProductCodeTypeVariantMapper;",
         "()V",
         "domain-bike"
   }
)
public final class DriveUnitProductCodeTypeVariantMapper extends AbstractProductCodeTypeVariantMapper {
   @NotNull
   public static final DriveUnitProductCodeTypeVariantMapper INSTANCE = new DriveUnitProductCodeTypeVariantMapper();

   private DriveUnitProductCodeTypeVariantMapper() {
      super(init$args$0(), TYPE_VARIANT.DRIVE_UNIT_UNKNOWN);
   }

   // Anweisungen vor super(...) aus dem Konstruktor ausgelagert (Java erlaubt sie dort nicht)
   private static <T> T init$args$0() {
      Pair[] productCodeTypeVariantPairs = new Pair[]{
         TuplesKt.to("BDU314x", TYPE_VARIANT.DRIVE_UNIT_PERFORMANCE_LINE_SX_BDU314X),
         TuplesKt.to("BDU318x", TYPE_VARIANT.DRIVE_UNIT_PERFORMANCE_LINE_SPRINT_BDU318X),
         TuplesKt.to("BDU332x", TYPE_VARIANT.DRIVE_UNIT_ACTIVE_LINE_BDU332X),
         TuplesKt.to("BDU334x", TYPE_VARIANT.DRIVE_UNIT_ACTIVE_LINE_PLUS_BDU334X),
         TuplesKt.to("BDU336x", TYPE_VARIANT.DRIVE_UNIT_PERFORMANCE_LINE_BDU336X),
         TuplesKt.to("BDU338x", TYPE_VARIANT.DRIVE_UNIT_PERFORMANCE_LINE_SPORT_BDU338X),
         TuplesKt.to("BDU374x", TYPE_VARIANT.DRIVE_UNIT_BDU374X_UNKNOWN_PRODUCT_ID),
         TuplesKt.to("BDU376x", TYPE_VARIANT.DRIVE_UNIT_PERFORMANCE_LINE_CX_RACE_BDU376X),
         TuplesKt.to("BDU378x", TYPE_VARIANT.DRIVE_UNIT_SPEED_BDU378X),
         TuplesKt.to("BDU384x", TYPE_VARIANT.DRIVE_UNIT_BDU384X_UNKNOWN_PRODUCT_ID),
         TuplesKt.to("BDU388x", TYPE_VARIANT.DRIVE_UNIT_PERFORMANCE_LINE_SPEED_BDU388X)
      };
      Stream productCodeTypeVariants = Stream.of(productCodeTypeVariantPairs);
      Intrinsics.checkNotNullExpressionValue(productCodeTypeVariants, "of((\"BDU314x\" to TYPE_VA\u2026ANCE_LINE_SPEED_BDU388X))");
      return (T)(productCodeTypeVariants);
   }
}
