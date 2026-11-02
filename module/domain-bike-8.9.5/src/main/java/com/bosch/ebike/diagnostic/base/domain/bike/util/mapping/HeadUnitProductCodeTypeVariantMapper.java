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
         "Lcom/bosch/ebike/diagnostic/base/domain/bike/util/mapping/HeadUnitProductCodeTypeVariantMapper;",
         "Lcom/bosch/ebike/diagnostic/base/domain/bike/util/mapping/AbstractProductCodeTypeVariantMapper;",
         "()V",
         "domain-bike"
   }
)
public final class HeadUnitProductCodeTypeVariantMapper extends AbstractProductCodeTypeVariantMapper {
   @NotNull
   public static final HeadUnitProductCodeTypeVariantMapper INSTANCE = new HeadUnitProductCodeTypeVariantMapper();

   private HeadUnitProductCodeTypeVariantMapper() {
      super(init$args$0(), TYPE_VARIANT.DISPLAY_UNKNOWN);
   }

   // Anweisungen vor super(...) aus dem Konstruktor ausgelagert (Java erlaubt sie dort nicht)
   private static <T> T init$args$0() {
      Pair[] productCodeTypeVariantPairs = new Pair[]{
         TuplesKt.to("BHU3600", TYPE_VARIANT.DISPLAY_KIOX_300_BHU3600),
         TuplesKt.to("BHU3700", TYPE_VARIANT.DISPLAY_KIOX_500_BHU3700),
         TuplesKt.to("BHU3500", TYPE_VARIANT.DISPLAY_PURION_400_BHU3500)
      };
      Stream productCodeTypeVariants = Stream.of(productCodeTypeVariantPairs);
      Intrinsics.checkNotNullExpressionValue(productCodeTypeVariants, "of((\"BHU3600\" to TYPE_VA\u2026PLAY_PURION_400_BHU3500))");
      return (T)(productCodeTypeVariants);
   }
}
