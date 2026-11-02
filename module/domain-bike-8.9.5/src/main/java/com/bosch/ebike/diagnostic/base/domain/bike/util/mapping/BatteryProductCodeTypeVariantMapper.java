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
         "Lcom/bosch/ebike/diagnostic/base/domain/bike/util/mapping/BatteryProductCodeTypeVariantMapper;",
         "Lcom/bosch/ebike/diagnostic/base/domain/bike/util/mapping/AbstractProductCodeTypeVariantMapper;",
         "()V",
         "domain-bike"
   }
)
public final class BatteryProductCodeTypeVariantMapper extends AbstractProductCodeTypeVariantMapper {
   @NotNull
   public static final BatteryProductCodeTypeVariantMapper INSTANCE = new BatteryProductCodeTypeVariantMapper();

   private BatteryProductCodeTypeVariantMapper() {
      super(init$args$0(), TYPE_VARIANT.BATTERY_UNKNOWN);
   }

   // Anweisungen vor super(...) aus dem Konstruktor ausgelagert (Java erlaubt sie dort nicht)
   private static <T> T init$args$0() {
      Pair[] productCodeTypeVariantPairs = new Pair[]{
         TuplesKt.to("BBP377x", TYPE_VARIANT.BATTERY_POWER_TUBE_750_BBP377X),
         TuplesKt.to("BBP324x", TYPE_VARIANT.BATTERY_COMPACT_TUBE_400_BBP324X),
         TuplesKt.to("BBP334x", TYPE_VARIANT.BATTERY_POWER_PACK_RACK_400_BBP334X),
         TuplesKt.to("BBP335x", TYPE_VARIANT.BATTERY_POWER_PACK_RACK_500_BBP335X),
         TuplesKt.to("BBP354x", TYPE_VARIANT.BATTERY_POWER_PACK_400_FRAME_BBP354X),
         TuplesKt.to("BBP355x", TYPE_VARIANT.BATTERY_POWER_PACK_500_FRAME_BBP355X),
         TuplesKt.to("BBP356x", TYPE_VARIANT.BATTERY_POWER_PACK_600_FRAME_BBP356X),
         TuplesKt.to("BBP357x", TYPE_VARIANT.BATTERY_POWER_PACK_725_FRAME_BBP357X),
         TuplesKt.to("BBP358x", TYPE_VARIANT.BATTERY_POWER_PACK_800_FRAME_BBP358X),
         TuplesKt.to("BBP362x", TYPE_VARIANT.BATTERY_POWER_MORE_250_BBP362X),
         TuplesKt.to("BBP375x", TYPE_VARIANT.BATTERY_POWER_TUBE_500_BBP375X),
         TuplesKt.to("BBP376x", TYPE_VARIANT.BATTERY_POWER_TUBE_625_BBP376X),
         TuplesKt.to("BBP386x", TYPE_VARIANT.BATTERY_POWER_TUBE_21700_600_BBP386X),
         TuplesKt.to("BBP388x", TYPE_VARIANT.BATTERY_POWER_TUBE_21700_800_BBP388X),
         TuplesKt.to("BBP33xx", TYPE_VARIANT.BATTERY_POWER_PACK_RACK_UNKNOWN),
         TuplesKt.to("BBP35xx", TYPE_VARIANT.BATTERY_POWER_PACK_FRAME_UNKNOWN),
         TuplesKt.to("BBP37xx", TYPE_VARIANT.BATTERY_POWER_TUBE_UNKNOWN)
      };
      Stream productCodeTypeVariants = Stream.of(productCodeTypeVariantPairs);
      Intrinsics.checkNotNullExpressionValue(productCodeTypeVariants, "of((\"BBP377x\" to TYPE_VA\u2026TERY_POWER_TUBE_UNKNOWN))");
      return (T)(productCodeTypeVariants);
   }
}
