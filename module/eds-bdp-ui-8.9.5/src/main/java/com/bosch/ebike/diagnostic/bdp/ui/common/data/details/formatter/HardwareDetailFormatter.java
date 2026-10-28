package com.bosch.ebike.diagnostic.bdp.ui.common.data.details.formatter;

import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.base.ui.style.BdFormatter;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.details.BdDetail;
import com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BdDetailInfo;
import com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BooleanText;
import com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.FilterResult;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.BooleanTextTranslator;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.unitconversions.BaseUnitConversionWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.unitconversions.KilometerMilesUnitSystemWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.unitconversions.KmhMphUnitSystemWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.unitconversions.MilliMeterInchUnitSystemWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.unitconversions.TemperatureUnitWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.data.details.provider.UnitHint;
import com.vdurmont.semver4j.Semver;
import java.math.RoundingMode;
import javafx.beans.binding.StringBinding;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0004\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u00016B?\b\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u00a2\u0006\u0002\u0010\u0010J7\u0010\u0015\u001a\u00020\u0016\"\u0004\b\u0000\u0010\u0017\"\u0004\b\u0001\u0010\u00182\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u0002H\u0017\u0012\u0004\u0012\u0002H\u00180\u001a2\b\u0010\u001b\u001a\u0004\u0018\u0001H\u0017H\u0002\u00a2\u0006\u0002\u0010\u001cJ$\u0010\u001d\u001a\u00020\u001e2\n\u0010\u001f\u001a\u0006\u0012\u0002\b\u00030 2\u0006\u0010\u001b\u001a\u00020!2\u0006\u0010\"\u001a\u00020\u001eH\u0002J\"\u0010#\u001a\u00020\u001e2\u0006\u0010\u001b\u001a\u00020!2\b\u0010$\u001a\u0004\u0018\u00010%2\u0006\u0010\"\u001a\u00020\u001eH\u0002J/\u0010&\u001a\u00020\u001e\"\u0004\b\u0000\u0010\u00172\u0010\u0010\u0019\u001a\f\u0012\u0004\u0012\u0002H\u0017\u0012\u0002\b\u00030\u001a2\b\u0010\u001b\u001a\u0004\u0018\u0001H\u0017H\u0002\u00a2\u0006\u0002\u0010'J\u0018\u0010(\u001a\u00020)2\u000e\u0010\u0019\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u001aH\u0002J\u0018\u0010*\u001a\u00020\u001e2\u000e\u0010\u0019\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u001aH\u0002J1\u0010+\u001a\u0004\u0018\u00010\u001e\"\u0004\b\u0000\u0010\u00172\b\u0010,\u001a\u0004\u0018\u0001H\u00172\u0010\u0010\u0019\u001a\f\u0012\u0004\u0012\u0002H\u0017\u0012\u0002\b\u00030\u001aH\u0002\u00a2\u0006\u0002\u0010-J3\u0010.\u001a\b\u0012\u0004\u0012\u0002H\u00170/\"\u0004\b\u0000\u0010\u00172\u0010\u0010\u0019\u001a\f\u0012\u0004\u0012\u0002H\u0017\u0012\u0002\b\u00030\u001a2\b\u0010,\u001a\u0004\u0018\u0001H\u0017\u00a2\u0006\u0002\u00100J\u0010\u00101\u001a\u00020\u001e2\u0006\u0010\u001b\u001a\u000202H\u0002J\u0010\u00103\u001a\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\u0001H\u0002J7\u00104\u001a\u00020\u001e\"\u0004\b\u0000\u0010\u0017\"\u0004\b\u0001\u0010\u00182\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u0002H\u0017\u0012\u0004\u0012\u0002H\u00180\u001a2\b\u00105\u001a\u0004\u0018\u0001H\u0017H\u0002\u00a2\u0006\u0002\u0010'R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u00067",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/data/details/formatter/HardwareDetailFormatter;",
         "",
         "formatter",
         "Lcom/bosch/ebike/diagnostic/base/ui/style/BdFormatter;",
         "booleanTextTranslator",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/BooleanTextTranslator;",
         "temperatureUnitWrapper",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/unitconversions/TemperatureUnitWrapper;",
         "unitSystemWrapper",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/unitconversions/MilliMeterInchUnitSystemWrapper;",
         "kmhMphUnitSystemWrapper",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/unitconversions/KmhMphUnitSystemWrapper;",
         "kilometerMilesUnitSystemWrapper",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/unitconversions/KilometerMilesUnitSystemWrapper;",
         "propertiesFactory",
         "Lcom/bosch/ebike/diagnostic/base/ui/i18n/BdPropertiesFactory;",
         "(Lcom/bosch/ebike/diagnostic/base/ui/style/BdFormatter;Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/BooleanTextTranslator;Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/unitconversions/TemperatureUnitWrapper;Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/unitconversions/MilliMeterInchUnitSystemWrapper;Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/unitconversions/KmhMphUnitSystemWrapper;Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/unitconversions/KilometerMilesUnitSystemWrapper;Lcom/bosch/ebike/diagnostic/base/ui/i18n/BdPropertiesFactory;)V",
         "sharedPropertiesTexts",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$TxtProperties;",
         "translation",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/data/details/formatter/HardwareDetailFormatter$Translation;",
         "calculateVisibility",
         "",
         "T",
         "S",
         "bdDetailInfo",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/data/details/provider/BdDetailInfo;",
         "value",
         "(Lcom/bosch/ebike/diagnostic/bdp/ui/common/data/details/provider/BdDetailInfo;Ljava/lang/Object;)Z",
         "convertWithUnit",
         "",
         "converter",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/unitconversions/BaseUnitConversionWrapper;",
         "",
         "numberFormat",
         "formatNumberWithUnit",
         "unitHint",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/UnitHint;",
         "formatValue",
         "(Lcom/bosch/ebike/diagnostic/bdp/ui/common/data/details/provider/BdDetailInfo;Ljava/lang/Object;)Ljava/lang/String;",
         "getDescription",
         "Ljavafx/beans/binding/StringBinding;",
         "getNodeId",
         "getTooltip",
         "detailValue",
         "(Ljava/lang/Object;Lcom/bosch/ebike/diagnostic/bdp/ui/common/data/details/provider/BdDetailInfo;)Ljava/lang/String;",
         "toBdDetail",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/control/details/BdDetail;",
         "(Lcom/bosch/ebike/diagnostic/bdp/ui/common/data/details/provider/BdDetailInfo;Ljava/lang/Object;)Lcom/bosch/ebike/diagnostic/bdp/ui/common/control/details/BdDetail;",
         "translateBooleanText",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/data/details/provider/BooleanText;",
         "translateByType",
         "translateValue",
         "rawValue",
         "Translation",
         "eds-bdp-ui"
   }
)
public final class HardwareDetailFormatter {
   // REKONSTRUIERT aus Bytecode (Kotlin-WhenMappings, von Vineflower ausgelassen)
   public static final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] var0 = new int[com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.FilterResult.values().length];
         var0[com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.FilterResult.NOT_AVAILABLE.ordinal()] = 1;
         var0[com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.FilterResult.NOT_APPLICABLE.ordinal()] = 2;
         var0[com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.FilterResult.PASSED.ordinal()] = 3;
         $EnumSwitchMapping$0 = var0;
      }
   }

   @NotNull
   private final BdFormatter formatter;
   @NotNull
   private final BooleanTextTranslator booleanTextTranslator;
   @NotNull
   private final TemperatureUnitWrapper temperatureUnitWrapper;
   @NotNull
   private final MilliMeterInchUnitSystemWrapper unitSystemWrapper;
   @NotNull
   private final KmhMphUnitSystemWrapper kmhMphUnitSystemWrapper;
   @NotNull
   private final KilometerMilesUnitSystemWrapper kilometerMilesUnitSystemWrapper;
   @NotNull
   private final SharedProperties.TxtProperties sharedPropertiesTexts;
   @NotNull
   private final HardwareDetailFormatter.Translation translation;

   @Inject
   private HardwareDetailFormatter(
      BdFormatter formatter,
      BooleanTextTranslator booleanTextTranslator,
      TemperatureUnitWrapper temperatureUnitWrapper,
      MilliMeterInchUnitSystemWrapper unitSystemWrapper,
      KmhMphUnitSystemWrapper kmhMphUnitSystemWrapper,
      KilometerMilesUnitSystemWrapper kilometerMilesUnitSystemWrapper,
      BdPropertiesFactory propertiesFactory
   ) {
      this.formatter = formatter;
      this.booleanTextTranslator = booleanTextTranslator;
      this.temperatureUnitWrapper = temperatureUnitWrapper;
      this.unitSystemWrapper = unitSystemWrapper;
      this.kmhMphUnitSystemWrapper = kmhMphUnitSystemWrapper;
      this.kilometerMilesUnitSystemWrapper = kilometerMilesUnitSystemWrapper;
      TextProperties var10001 = propertiesFactory.createTextProperties(SharedProperties.TxtProperties.class);
      Intrinsics.checkNotNullExpressionValue(var10001, "propertiesFactory.create\u2026xtProperties::class.java)");
      this.sharedPropertiesTexts = (SharedProperties.TxtProperties)var10001;
      var10001 = propertiesFactory.createTextProperties(HardwareDetailFormatter.Translation.class);
      Intrinsics.checkNotNullExpressionValue(var10001, "propertiesFactory.create\u2026(Translation::class.java)");
      this.translation = (HardwareDetailFormatter.Translation)var10001;
   }

   @NotNull
   public final <T> BdDetail<T> toBdDetail(@NotNull BdDetailInfo<T, ?> bdDetailInfo, @Nullable T detailValue) {
      Intrinsics.checkNotNullParameter(bdDetailInfo, "bdDetailInfo");
      BdDetail result = new BdDetail<>(
         this.getDescription(bdDetailInfo), detailValue, this.formatValue(bdDetailInfo, detailValue), this.getNodeId(bdDetailInfo)
      );
      result.setVisible(this.calculateVisibility(bdDetailInfo, detailValue));
      result.setManaged(result.getVisible());
      result.setTooltip(this.getTooltip(detailValue, bdDetailInfo));
      return result;
   }

   private final String getNodeId(BdDetailInfo<?, ?> bdDetailInfo) {
      return bdDetailInfo.getId() + bdDetailInfo.getIdSuffix().getValue();
   }

   private final StringBinding getDescription(BdDetailInfo<?, ?> bdDetailInfo) {
      return bdDetailInfo.getLabel();
   }

   private final <T> String formatValue(BdDetailInfo<T, ?> bdDetailInfo, T value) {
      return this.translateValue(bdDetailInfo, value);
   }

   private final <T, S> boolean calculateVisibility(BdDetailInfo<T, S> bdDetailInfo, T value) {
      return bdDetailInfo.getVisibility().test(value);
   }

   private final <T> String getTooltip(T detailValue, BdDetailInfo<T, ?> bdDetailInfo) {
      if (bdDetailInfo.getTooltipVisibility().test(detailValue)) {
         StringBinding var10000 = bdDetailInfo.getTooltip();
         return var10000 != null ? var10000.get() : null;
      } else {
         return null;
      }
   }

   private final <T, S> String translateValue(BdDetailInfo<T, S> bdDetailInfo, T rawValue) {
      switch (HardwareDetailFormatter.WhenMappings.$EnumSwitchMapping$0[((FilterResult)bdDetailInfo.getGlobalStateFilter().invoke(rawValue)).ordinal()]) {
         case 1:
            String var7 = this.sharedPropertiesTexts.notAvailable().get();
            Intrinsics.checkNotNullExpressionValue(var7, "sharedPropertiesTexts.notAvailable().get()");
            return var7;
         case 2:
            String var6 = this.translation.defaultValue().get();
            Intrinsics.checkNotNullExpressionValue(var6, "translation.defaultValue().get()");
            return var6;
         case 3:
         default:
            if (rawValue == null) {
               String var5 = this.sharedPropertiesTexts.notAvailable().get();
               Intrinsics.checkNotNullExpressionValue(var5, "sharedPropertiesTexts.notAvailable().get()");
               return var5;
            } else {
               Object var10000 = bdDetailInfo.getConverter().invoke(rawValue);
               Intrinsics.checkNotNull(var10000);
               Object value = var10000;
               UnitHint unitHint = bdDetailInfo.getUnitHint();
               return value instanceof Number
                  ? this.formatNumberWithUnit((Number)value, unitHint, bdDetailInfo.getNumberFormat())
                  : this.translateByType(value);
            }
      }
   }

   private final String formatNumberWithUnit(Number value, UnitHint unitHint, String numberFormat) {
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
      String var10000;
      if (!(value instanceof Double) && !(value instanceof Float)) {
         var10000 = converter.toUserString(value.intValue());
         Intrinsics.checkNotNullExpressionValue(var10000, "{\n      converter.toUser\u2026ring(value.toInt())\n    }");
      } else {
         var10000 = converter.toUserString(value.doubleValue(), RoundingMode.HALF_EVEN, numberFormat);
         Intrinsics.checkNotNullExpressionValue(var10000, "{\n      converter.toUser\u2026EVEN, numberFormat)\n    }");
      }

      return var10000;
   }

   private final String translateByType(Object value) {
      String var10000;
      if (value instanceof BooleanText) {
         var10000 = this.translateBooleanText((BooleanText)value);
      } else {
         if (value instanceof Semver && ((Semver)value).getBuild() != null) {
            var10000 = ((Semver)value).getBuild();
            Intrinsics.checkNotNullExpressionValue(var10000, "value.build");
            if (var10000.length() > 0) {
               return ((Semver)value).getMajor() + "." + ((Semver)value).getMinor() + "." + ((Semver)value).getPatch() + "." + ((Semver)value).getBuild();
            }
         }

         var10000 = value.toString();
      }

      return var10000;
   }

   private final String translateBooleanText(BooleanText value) {
      String var10000 = this.booleanTextTranslator.translate(value).get();
      Intrinsics.checkNotNullExpressionValue(var10000, "booleanTextTranslator.translate(value).get()");
      return var10000;
   }

   @Bundle(tag = "diagnostic", prefix = "ConfigurationDetailsI18n")
   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/common/data/details/formatter/HardwareDetailFormatter$Translation;",
            "Lcom/bosch/ebike/diagnostic/base/ui/i18n/TextProperties;",
            "defaultValue",
            "Ljavafx/beans/binding/StringBinding;",
            "eds-bdp-ui"
      }
   )
   public interface Translation extends TextProperties {
      @NotNull
      StringBinding defaultValue();
   }
}
