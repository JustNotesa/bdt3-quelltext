package com.bosch.ebike.diagnostic.bdp.ui.data.details.provider;

import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.style.BdFormatter;
import com.bosch.ebike.diagnostic.base.ui.style.LanguageWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.details.BdDetail;
import com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BdDetailInfo;
import com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BdDetailManager;
import com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BooleanText;
import com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.FilterResult;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties.TxtProperties;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.unitconversions.BaseUnitConversionWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.unitconversions.KilometerMilesUnitSystemWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.unitconversions.KmhMphUnitSystemWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.unitconversions.MilliMeterInchUnitSystemWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.unitconversions.TemperatureUnitWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.data.ConfigurationDetailsI18n;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringBinding;
import javax.inject.Inject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Deprecated
public class BdDetailManagerImpl implements BdDetailManager {
   private final TxtProperties sharedPropertiesTexts;
   private final List<BdDetailMapping<?, ?>> dataPointsAndDetails = new ArrayList<>();
   @Inject
   private BdFormatter formatter;
   @Inject
   private LanguageWrapper language;
   @Inject
   private ConfigurationDetailsI18n configurationDetailsI18n;
   @Inject
   private TemperatureUnitWrapper temperatureUnitWrapper;
   @Inject
   private MilliMeterInchUnitSystemWrapper unitSystemWrapper;
   @Inject
   private KmhMphUnitSystemWrapper kmhMphUnitSystemWrapper;
   @Inject
   private KilometerMilesUnitSystemWrapper kilometerMilesUnitSystemWrapper;
   @Inject
   UiParticipantMixin mixin;

   @Inject
   private BdDetailManagerImpl(BdPropertiesFactory propertiesFactory) {
      this.sharedPropertiesTexts = propertiesFactory.createTextProperties(TxtProperties.class);
   }

   @NotNull
   private static List<BdDetail<?>> extractDetails(List<? extends BdDetailMapping<?, ?>> mappings) {
      return mappings.stream().map(BdDetailMapping::getDetail).collect(Collectors.toList());
   }

   @Override
   public <T> BdDetail<T> addDataPointWithValue(BdDetailInfo<T, ?> newDataPoint, T value) {
      BdDetailMapping<T, ?> mapping = this.createMapping(newDataPoint);
      this.dataPointsAndDetails.add(mapping);
      BdDetail<T> detail = mapping.getDetail();
      detail.setValue(value);
      return detail;
   }

   @Override
   public List<BdDetail<?>> getDetails() {
      return extractDetails(this.dataPointsAndDetails);
   }

   private <T, S> BdDetailMapping<T, S> createMapping(BdDetailInfo<T, S> bdDetailInfo) {
      String nodeId = bdDetailInfo.getId() + bdDetailInfo.getIdSuffix().getValue();
      StringBinding label = bdDetailInfo.getLabel();
      BdDetail<T> detail = new BdDetail<>(nodeId, label);
      BdDetailMapping<T, S> result = new BdDetailMapping<>(bdDetailInfo, detail);
      detail.visibleProperty()
         .bind(
            Bindings.createBooleanBinding(
               () -> this.calculateVisibility(bdDetailInfo, detail.getValue()),
               detail.valueProperty(),
               this.language.selectedLanguageProperty(),
               result.dirtyFlag()
            )
         );
      detail.managedProperty().bind(detail.visibleProperty());
      detail.displayValueProperty()
         .bind(
            Bindings.createStringBinding(
               () -> this.translateValue(bdDetailInfo, detail.getValue()),
               detail.valueProperty(),
               this.language.selectedLanguageProperty(),
               result.displayDirtyFlag()
            )
         );
      this.bindTooltipIfNotNull(bdDetailInfo, detail, result);
      return result;
   }

   private <T, S> void bindTooltipIfNotNull(BdDetailInfo<T, S> bdDetailInfo, BdDetail<T> detail, BdDetailMapping<T, S> result) {
      if (bdDetailInfo.getTooltip() != null) {
         StringBinding toolTipBinding = Bindings.createStringBinding(
            () -> this.getTooltipString(bdDetailInfo.getTooltipVisibility(), bdDetailInfo.getTooltip(), detail),
            detail.valueProperty(),
            this.language.selectedLanguageProperty(),
            result.dirtyFlag()
         );
         toolTipBinding.addListener((observable, oldValue, newValue) -> this.bindTooltipIfNotNull(detail, toolTipBinding));
         this.bindTooltipIfNotNull(detail, toolTipBinding);
      } else {
         this.bindTooltipIfNotNull(detail, null);
      }
   }

   @Nullable
   private <T> String getTooltipString(@NotNull Predicate<T> tooltipVisibility, @NotNull StringBinding tooltip, BdDetail<T> detail) {
      T rawValue = detail.getValue();
      return tooltipVisibility.test(rawValue) ? tooltip.get() : null;
   }

   private <T> void bindTooltipIfNotNull(@NotNull BdDetail<T> detail, @Nullable StringBinding toolTipBinding) {
      if (toolTipBinding == null) {
         detail.tooltipProperty().unbind();
      } else {
         detail.tooltipProperty().bind(toolTipBinding);
      }
   }

   private <T, S> boolean calculateVisibility(BdDetailInfo<T, S> bdDetailInfo, T value) {
      return bdDetailInfo.getVisibility().test(value);
   }

   private <T, S> String translateValue(BdDetailInfo<T, S> bdDetailInfo, T rawValue) {
      switch ((FilterResult)bdDetailInfo.getGlobalStateFilter().invoke(rawValue)) {
         case NOT_AVAILABLE:
            return this.sharedPropertiesTexts.notAvailable().get();
         case NOT_APPLICABLE:
            return this.configurationDetailsI18n.getTranslation().defaultValue().get();
         default:
            if (rawValue == null) {
               return this.sharedPropertiesTexts.notAvailable().get();
            } else {
               S value = bdDetailInfo.getConverter().invoke(rawValue);
               UnitHint unitHint = bdDetailInfo.getUnitHint();
               return value instanceof Number
                  ? this.formatNumberWithUnit((Number)value, unitHint, bdDetailInfo.getNumberFormat())
                  : this.translateByType(value);
            }
      }
   }

   @NotNull
   private String formatNumberWithUnit(Number value, @Nullable UnitHint unitHint, @NotNull String numberFormat) {
      if (UnitHint.TEMPERATURE.equals(unitHint)) {
         return this.convertWithUnit(this.temperatureUnitWrapper, value, numberFormat);
      }

      if (UnitHint.MM_INCH.equals(unitHint)) {
         return this.convertWithUnit(this.unitSystemWrapper, value, numberFormat);
      }

      if (UnitHint.KM_MI.equals(unitHint)) {
         return this.convertWithUnit(this.kilometerMilesUnitSystemWrapper, value, numberFormat);
      }

      if (UnitHint.KMH_MPH.equals(unitHint)) {
         return this.convertWithUnit(this.kmhMphUnitSystemWrapper, value, numberFormat);
      }

      String suffix = unitHint != null ? unitHint.getUnitString() : "";
      return !(value instanceof Double) && !(value instanceof Float)
         ? value + suffix
         : this.formatter.formatNumber(value, numberFormat, RoundingMode.HALF_EVEN) + suffix;
   }

   private String convertWithUnit(BaseUnitConversionWrapper<?> converter, Number value, String numberFormat) {
      return !(value instanceof Double) && !(value instanceof Float)
         ? converter.toUserString(value.intValue())
         : converter.toUserString(value.doubleValue(), RoundingMode.HALF_EVEN, numberFormat);
   }

   private String translateByType(Object value) {
      return value instanceof BooleanText ? this.configurationDetailsI18n.translate((BooleanText)value).get() : value.toString();
   }
}
