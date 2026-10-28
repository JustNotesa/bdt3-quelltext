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
public class MilliMeterInchUnitSystemWrapper extends BaseUnitConversionWrapper<UnitSystem> {
   public static final double MILLIMETER_PER_INCH = 25.4;

   @Inject
   public MilliMeterInchUnitSystemWrapper(Settings settings, BdPropertiesFactory propertiesFactory, BdFormatter formatter, LanguageWrapper language) {
      super(settings, Setting.UnitSystem, formatter, language, propertiesFactory);
   }

   protected double getFactorForSetting(UnitSystem value) {
      return UnitSystem.IMPERIAL.equals(value) ? 0.03937007874015748 : 1.0;
   }

   protected double getOffsetForSetting(UnitSystem value) {
      return 0.0;
   }

   @Override
   public String getUnitString() {
      return (UnitSystem.IMPERIAL == this.get() ? this.getUnitTranslations().inch() : this.getUnitTranslations().millimeter()).get();
   }
}
