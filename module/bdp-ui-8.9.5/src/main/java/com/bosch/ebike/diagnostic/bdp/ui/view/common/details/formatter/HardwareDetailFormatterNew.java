package com.bosch.ebike.diagnostic.bdp.ui.view.common.details.formatter;

import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BooleanText;
import com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.FilterResult;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties.TxtProperties;
import com.bosch.ebike.diagnostic.bdp.ui.data.ConfigurationDetailsI18n;
import com.bosch.ebike.diagnostic.bdp.ui.data.details.provider.BdDetailInfoNew;
import com.bosch.ebike.diagnostic.bdp.ui.data.details.provider.UnitHint;
import com.bosch.ebike.diagnostic.bdp.ui.util.unitconversions.UnitWrapper;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetail;
import com.vdurmont.semver4j.Semver;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJJ\u0010\u000e\u001a\u00020\u000f\"\u0004\b\u0000\u0010\u0010\"\u0004\b\u0001\u0010\u00112\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u0002H\u00110\u00132\u0010\u0010\u0014\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00160\u00152\u0010\u0010\u0017\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00160\u0015J\u0016\u0010\u0018\u001a\u00020\u000f2\u000e\u0010\u0012\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0013J\u0010\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0010\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u0001H\u0002J[\u0010\u001d\u001a\u00020\u000f\"\u0004\b\u0000\u0010\u0010\"\u0004\b\u0001\u0010\u00112\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u0002H\u00110\u00132\b\u0010\u001e\u001a\u0004\u0018\u0001H\u00102\u0010\u0010\u001f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00160\u00152\u0010\u0010\u0017\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00160\u0015H\u0002\u00a2\u0006\u0002\u0010 R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n \r*\u0004\u0018\u00010\f0\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006!",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/common/details/formatter/HardwareDetailFormatterNew;",
         "",
         "detailFormatterFilter",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/common/details/formatter/HardwareDetailFormatterFilter;",
         "configurationDetailsI18n",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/ConfigurationDetailsI18n;",
         "unitWrapper",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/util/unitconversions/UnitWrapper;",
         "propertiesFactory",
         "Lcom/bosch/ebike/diagnostic/base/ui/i18n/BdPropertiesFactory;",
         "(Lcom/bosch/ebike/diagnostic/bdp/ui/view/common/details/formatter/HardwareDetailFormatterFilter;Lcom/bosch/ebike/diagnostic/bdp/ui/data/ConfigurationDetailsI18n;Lcom/bosch/ebike/diagnostic/bdp/ui/util/unitconversions/UnitWrapper;Lcom/bosch/ebike/diagnostic/base/ui/i18n/BdPropertiesFactory;)V",
         "sharedPropertiesTexts",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$TxtProperties;",
         "kotlin.jvm.PlatformType",
         "formatDetailInfo",
         "",
         "T",
         "S",
         "bdDetailInfo",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/BdDetailInfoNew;",
         "bdDetailInfoList",
         "",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetail;",
         "dependencies",
         "getDescription",
         "translateBooleanText",
         "value",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/data/details/provider/BooleanText;",
         "translateByType",
         "translateValue",
         "rawValue",
         "bdDetailList",
         "(Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/BdDetailInfoNew;Ljava/lang/Object;Ljava/util/List;Ljava/util/List;)Ljava/lang/String;",
         "bdp-ui"
   }
)
public final class HardwareDetailFormatterNew {
   @NotNull
   private final HardwareDetailFormatterFilter detailFormatterFilter;
   @NotNull
   private final ConfigurationDetailsI18n configurationDetailsI18n;
   @NotNull
   private final UnitWrapper unitWrapper;
   private final TxtProperties sharedPropertiesTexts;

   @Inject
   public HardwareDetailFormatterNew(
      @NotNull HardwareDetailFormatterFilter detailFormatterFilter,
      @NotNull ConfigurationDetailsI18n configurationDetailsI18n,
      @NotNull UnitWrapper unitWrapper,
      @NotNull BdPropertiesFactory propertiesFactory
   ) {
      super();
      Intrinsics.checkNotNullParameter(detailFormatterFilter, "detailFormatterFilter");
      Intrinsics.checkNotNullParameter(configurationDetailsI18n, "configurationDetailsI18n");
      Intrinsics.checkNotNullParameter(unitWrapper, "unitWrapper");
      Intrinsics.checkNotNullParameter(propertiesFactory, "propertiesFactory");
      this.detailFormatterFilter = detailFormatterFilter;
      this.configurationDetailsI18n = configurationDetailsI18n;
      this.unitWrapper = unitWrapper;
      this.sharedPropertiesTexts = propertiesFactory.createTextProperties(TxtProperties.class);
   }

   @NotNull
   public final String getDescription(@NotNull BdDetailInfoNew<?, ?> bdDetailInfo) {
      Intrinsics.checkNotNullParameter(bdDetailInfo, "bdDetailInfo");
      String label = bdDetailInfo.getLabel().get();
      Intrinsics.checkNotNullExpressionValue(label, "bdDetailInfo.label.get()");
      return label;
   }

   @NotNull
   public final <T, S> String formatDetailInfo(
      @NotNull BdDetailInfoNew<T, S> bdDetailInfo,
      @NotNull List<? extends DiagnosticDetail<?>> bdDetailInfoList,
      @NotNull List<? extends DiagnosticDetail<?>> dependencies
   ) {
      Intrinsics.checkNotNullParameter(bdDetailInfo, "bdDetailInfo");
      Intrinsics.checkNotNullParameter(bdDetailInfoList, "bdDetailInfoList");
      Intrinsics.checkNotNullParameter(dependencies, "dependencies");
      return this.translateValue(bdDetailInfo, bdDetailInfo.getValue(), bdDetailInfoList, dependencies);
   }

   private final <T, S> String translateValue(
      BdDetailInfoNew<T, S> bdDetailInfo, T rawValue, List<? extends DiagnosticDetail<?>> bdDetailList, List<? extends DiagnosticDetail<?>> dependencies
   ) {
      // Kotlin-Enum-when (WhenMappings.$EnumSwitchMapping$0): NOT_AVAILABLE->1, NOT_APPLICABLE->2, PASSED->3, sonst 'default'
      switch (this.detailFormatterFilter.filterDetail(bdDetailInfo, bdDetailList, dependencies)) {
         case NOT_AVAILABLE:
            String notAvailableText = this.sharedPropertiesTexts.notAvailable().get();
            Intrinsics.checkNotNullExpressionValue(notAvailableText, "sharedPropertiesTexts.notAvailable().get()");
            return notAvailableText;
         case NOT_APPLICABLE:
            String notApplicableText = this.configurationDetailsI18n.getTranslation().defaultValue().get();
            Intrinsics.checkNotNullExpressionValue(notApplicableText, "configurationDetailsI18n\u2026tion.defaultValue().get()");
            return notApplicableText;
         case PASSED:
         default:
            if (rawValue == null) {
               String notAvailableTextForNullValue = this.sharedPropertiesTexts.notAvailable().get();
               Intrinsics.checkNotNullExpressionValue(notAvailableTextForNullValue, "sharedPropertiesTexts.notAvailable().get()");
               return notAvailableTextForNullValue;
            } else {
               Object convertedValue = bdDetailInfo.getConverter().invoke(rawValue);
               Intrinsics.checkNotNull(convertedValue);
               Object value = convertedValue;
               UnitHint unitHint = bdDetailInfo.getUnitHint();
               return value instanceof Number
                  ? this.unitWrapper.formatNumberWithUnit((Number)value, unitHint, bdDetailInfo.getNumberFormat())
                  : this.translateByType(value);
            }
      }
   }

   private final String translateByType(Object value) {
      String translatedText;
      if (value instanceof BooleanText) {
         translatedText = this.translateBooleanText((BooleanText)value);
      } else {
         if (value instanceof Semver && ((Semver)value).getBuild() != null) {
            translatedText = ((Semver)value).getBuild();
            Intrinsics.checkNotNullExpressionValue(translatedText, "value.build");
            if (translatedText.length() > 0) {
               return ((Semver)value).getMajor() + "." + ((Semver)value).getMinor() + "." + ((Semver)value).getPatch() + "." + ((Semver)value).getBuild();
            }
         }

         translatedText = value.toString();
      }

      return translatedText;
   }

   private final String translateBooleanText(BooleanText value) {
      String translatedText = this.configurationDetailsI18n.translate(value).get();
      Intrinsics.checkNotNullExpressionValue(translatedText, "configurationDetailsI18n.translate(value).get()");
      return translatedText;
   }
}
