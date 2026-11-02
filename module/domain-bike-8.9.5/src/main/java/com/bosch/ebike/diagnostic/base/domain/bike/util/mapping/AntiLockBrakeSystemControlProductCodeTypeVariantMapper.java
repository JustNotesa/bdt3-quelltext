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
         "Lcom/bosch/ebike/diagnostic/base/domain/bike/util/mapping/AntiLockBrakeSystemControlProductCodeTypeVariantMapper;",
         "Lcom/bosch/ebike/diagnostic/base/domain/bike/util/mapping/AbstractProductCodeTypeVariantMapper;",
         "()V",
         "domain-bike"
   }
)
public final class AntiLockBrakeSystemControlProductCodeTypeVariantMapper extends AbstractProductCodeTypeVariantMapper {
   @NotNull
   public static final AntiLockBrakeSystemControlProductCodeTypeVariantMapper INSTANCE = new AntiLockBrakeSystemControlProductCodeTypeVariantMapper();

   private AntiLockBrakeSystemControlProductCodeTypeVariantMapper() {
      super(init$args$0(), TYPE_VARIANT.ANTI_LOCK_BRAKE_SYSTEM_UNKNOWN);
   }

   // Anweisungen vor super(...) aus dem Konstruktor ausgelagert (Java erlaubt sie dort nicht)
   private static <T> T init$args$0() {
      Pair[] productCodeTypeVariantPairs = new Pair[]{
         TuplesKt.to("BAS32xx", TYPE_VARIANT.ANTI_LOCK_BRAKE_SYSTEM_BAS32XX), TuplesKt.to("BAS33xx", TYPE_VARIANT.ANTI_LOCK_BRAKE_SYSTEM_BAS33XX)
      };
      Stream productCodeTypeVariants = Stream.of(productCodeTypeVariantPairs);
      Intrinsics.checkNotNullExpressionValue(productCodeTypeVariants, "of((\"BAS32xx\" to TYPE_VA\u2026CK_BRAKE_SYSTEM_BAS33XX))");
      return (T)(productCodeTypeVariants);
   }
}
