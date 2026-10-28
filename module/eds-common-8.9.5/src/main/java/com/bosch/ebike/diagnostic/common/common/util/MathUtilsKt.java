package com.bosch.ebike.diagnostic.common.common.util;

import java.math.BigDecimal;
import java.math.RoundingMode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 2,
   xi = 48,
   d1 = "\u0000\u0016\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u001a\"\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007",
   d2 = {"decimalRound", "", "d", "roundingMode", "Ljava/math/RoundingMode;", "scale", "", "eds-common"}
)
public final class MathUtilsKt {
   public static final double decimalRound(double d, @NotNull RoundingMode roundingMode, int scale) {
      Intrinsics.checkNotNullParameter(roundingMode, "roundingMode");
      return new BigDecimal(d).setScale(scale, roundingMode).doubleValue();
   }

   public static double decimalRound$default(double var0, RoundingMode var2, int var3, int var4, Object var5) {
      if ((var4 & 2) != 0) {
         var2 = RoundingMode.HALF_EVEN;
      }

      if ((var4 & 4) != 0) {
         var3 = 2;
      }

      return decimalRound(var0, var2, var3);
   }
}
