package com.bosch.ebike.diagnostic.bdp.ui.util.unitconversions;

import com.bosch.ebike.diagnostic.base.ui.style.BdFormatter;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.unitconversions.BaseUnitConversionWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.unitconversions.KilometerMilesUnitSystemWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.unitconversions.KmhMphUnitSystemWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.unitconversions.MilliMeterInchUnitSystemWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.unitconversions.TemperatureUnitWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.data.details.provider.UnitHint;
import java.math.RoundingMode;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0004\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B/\b\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ$\u0010\r\u001a\u00020\u000e2\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u000eH\u0002J \u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0013\u001a\u00020\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0017",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/util/unitconversions/UnitWrapper;",
         "",
         "formatter",
         "Lcom/bosch/ebike/diagnostic/base/ui/style/BdFormatter;",
         "temperatureUnitWrapper",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/unitconversions/TemperatureUnitWrapper;",
         "unitSystemWrapper",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/unitconversions/MilliMeterInchUnitSystemWrapper;",
         "kmhMphUnitSystemWrapper",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/unitconversions/KmhMphUnitSystemWrapper;",
         "kilometerMilesUnitSystemWrapper",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/unitconversions/KilometerMilesUnitSystemWrapper;",
         "(Lcom/bosch/ebike/diagnostic/base/ui/style/BdFormatter;Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/unitconversions/TemperatureUnitWrapper;Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/unitconversions/MilliMeterInchUnitSystemWrapper;Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/unitconversions/KmhMphUnitSystemWrapper;Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/unitconversions/KilometerMilesUnitSystemWrapper;)V",
         "convertWithUnit",
         "",
         "converter",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/unitconversions/BaseUnitConversionWrapper;",
         "value",
         "",
         "numberFormat",
         "formatNumberWithUnit",
         "unitHint",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/UnitHint;",
         "eds-bdp-ui"
   }
)
public final class UnitWrapper {
   @NotNull
   private final BdFormatter formatter;
   @NotNull
   private final TemperatureUnitWrapper temperatureUnitWrapper;
   @NotNull
   private final MilliMeterInchUnitSystemWrapper unitSystemWrapper;
   @NotNull
   private final KmhMphUnitSystemWrapper kmhMphUnitSystemWrapper;
   @NotNull
   private final KilometerMilesUnitSystemWrapper kilometerMilesUnitSystemWrapper;

   @Inject
   private UnitWrapper(
      BdFormatter formatter,
      TemperatureUnitWrapper temperatureUnitWrapper,
      MilliMeterInchUnitSystemWrapper unitSystemWrapper,
      KmhMphUnitSystemWrapper kmhMphUnitSystemWrapper,
      KilometerMilesUnitSystemWrapper kilometerMilesUnitSystemWrapper
   ) {
      this.formatter = formatter;
      this.temperatureUnitWrapper = temperatureUnitWrapper;
      this.unitSystemWrapper = unitSystemWrapper;
      this.kmhMphUnitSystemWrapper = kmhMphUnitSystemWrapper;
      this.kilometerMilesUnitSystemWrapper = kilometerMilesUnitSystemWrapper;
   }

   @NotNull
   public final String formatNumberWithUnit(@NotNull Number value, @Nullable UnitHint unitHint, @NotNull String numberFormat) {
      Intrinsics.checkNotNullParameter(value, "value");
      Intrinsics.checkNotNullParameter(numberFormat, "numberFormat");
      if (UnitHint.TEMPERATURE == unitHint) {
         return this.convertWithUnit(this.temperatureUnitWrapper, value, numberFormat);
      }

      if (UnitHint.MM_INCH == unitHint) {
         return this.convertWithUnit(this.unitSystemWrapper, value, numberFormat);
      }

      if (UnitHint.KMH_MPH == unitHint) {
         return this.convertWithUnit(this.kmhMphUnitSystemWrapper, value, numberFormat);
      }

      if (UnitHint.KM_MI == unitHint) {
         return this.convertWithUnit(this.kilometerMilesUnitSystemWrapper, value, numberFormat);
      }

      String suffix = unitHint != null ? unitHint.getUnitString() : "";
      return !(value instanceof Double) && !(value instanceof Float)
         ? value + suffix
         : this.formatter.formatNumber(value, numberFormat, RoundingMode.HALF_EVEN) + suffix;
   }

   private final String convertWithUnit(BaseUnitConversionWrapper<?> converter, Number value, String numberFormat) {
      String convertedString;
      if (!(value instanceof Double) && !(value instanceof Float)) {
         convertedString = converter.toUserString(value.intValue());
         Intrinsics.checkNotNullExpressionValue(convertedString, "{\n      converter.toUser\u2026ring(value.toInt())\n    }");
      } else {
         convertedString = converter.toUserString(value.doubleValue(), RoundingMode.HALF_EVEN, numberFormat);
         Intrinsics.checkNotNullExpressionValue(convertedString, "{\n      converter.toUser\u2026EVEN, numberFormat)\n    }");
      }

      return convertedString;
   }
}
