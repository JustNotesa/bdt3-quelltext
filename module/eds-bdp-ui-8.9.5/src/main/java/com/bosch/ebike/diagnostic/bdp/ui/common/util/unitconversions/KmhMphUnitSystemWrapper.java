package com.bosch.ebike.diagnostic.bdp.ui.common.util.unitconversions;

import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.style.BdFormatter;
import com.bosch.ebike.diagnostic.base.ui.style.LanguageWrapper;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.common.common.settings.data.UnitSystem;
import com.google.inject.Inject;
import com.google.inject.Singleton;

@Singleton
public class KmhMphUnitSystemWrapper extends BaseUnitConversionWrapper<UnitSystem> {
   public static final double KM_PER_MILES = 1.60934;

   @Inject
   public KmhMphUnitSystemWrapper(Settings settings, BdFormatter formatter, LanguageWrapper language, BdPropertiesFactory propertiesFactory) {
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
      return (UnitSystem.IMPERIAL == this.get() ? this.getUnitTranslations().mph() : this.getUnitTranslations().kmh()).get();
   }
}
