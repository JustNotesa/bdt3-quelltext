package com.bosch.ebike.diagnostic.bdp.ui.common.util.unitconversions;

import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.style.BdFormatter;
import com.bosch.ebike.diagnostic.base.ui.style.LanguageWrapper;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.common.common.settings.data.TemperatureUnit;
import com.google.inject.Inject;
import com.google.inject.Singleton;

@Singleton
public class TemperatureUnitWrapper extends BaseUnitConversionWrapper<TemperatureUnit> {
   public static final int OFFSET = 32;
   public static final double FACTOR = 1.8;

   @Inject
   public TemperatureUnitWrapper(Settings settings, BdPropertiesFactory propertiesFactory, BdFormatter formatter, LanguageWrapper language) {
      super(settings, Setting.TemperatureUnit, formatter, language, propertiesFactory);
   }

   protected double getFactorForSetting(TemperatureUnit value) {
      return TemperatureUnit.FAHRENHEIT.equals(value) ? 1.8 : 1.0;
   }

   protected double getOffsetForSetting(TemperatureUnit value) {
      return TemperatureUnit.FAHRENHEIT.equals(value) ? 32.0 : 0.0;
   }

   @Override
   public String getUnitString() {
      return (TemperatureUnit.FAHRENHEIT == this.get() ? this.getUnitTranslations().fahrenheit() : this.getUnitTranslations().celsius()).get();
   }
}
