package com.bosch.ebike.diagnostic.bdp.ui.common.util.unitconversions;

import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.style.BdFormatter;
import com.bosch.ebike.diagnostic.base.ui.style.LanguageWrapper;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.common.common.settings.data.UnitSystem;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import java.math.RoundingMode;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringBinding;
import javafx.beans.value.ObservableValue;
import org.apache.commons.lang3.StringUtils;

@Singleton
public class KilometerMilesUnitSystemWrapper extends BaseUnitConversionWrapper<UnitSystem> {
   public static final double KM_PER_MILE = 1.60934;

   @Inject
   public KilometerMilesUnitSystemWrapper(Settings settings, BdPropertiesFactory propertiesFactory, BdFormatter formatter, LanguageWrapper language) {
      super(settings, Setting.UnitSystem, formatter, language, propertiesFactory);
   }

   protected double getFactorForSetting(UnitSystem value) {
      return UnitSystem.IMPERIAL.equals(value) ? 0.6213727366498067 : 1.0;
   }

   protected double getOffsetForSetting(UnitSystem value) {
      return 0.0;
   }

   @Override
   public String getUnitString() {
      return UnitSystem.IMPERIAL.equals(this.get()) ? this.getUnitTranslations().miles().get() : this.getUnitTranslations().kilometer().get();
   }

   public StringBinding getFormattedLongBinding(ObservableValue<Long> b, double divisor, String defaultIfNull) {
      return Bindings.createStringBinding(() -> this.getFormattedLong(b.getValue(), divisor, defaultIfNull), this, b, this.language.selectedLanguageProperty());
   }

   public String getFormattedLong(Long b, double divisor, String defaultIfNull) {
      return StringUtils.defaultIfEmpty(this.toUserString(b != null ? b.doubleValue() / divisor : null, RoundingMode.DOWN, "#0.##"), defaultIfNull);
   }

   public String getFormattedLongWithoutDecimals(Long b, double divisor, String defaultIfNull) {
      return StringUtils.defaultIfEmpty(this.toUserString(b != null ? b.doubleValue() / divisor : null, RoundingMode.HALF_DOWN, "#0"), defaultIfNull);
   }

   public StringBinding getFormattedLongWithoutUnitBinding(ObservableValue<Long> b, double divisor, String defaultIfNull) {
      return Bindings.createStringBinding(
         () -> StringUtils.defaultIfEmpty(this.toUserWithoutUnitString(b.getValue() != null ? b.getValue().doubleValue() / divisor : null), defaultIfNull),
         this,
         b,
         this.language.selectedLanguageProperty()
      );
   }
}
