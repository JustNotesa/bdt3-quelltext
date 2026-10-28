package com.bosch.ebike.diagnostic.base.ui.i18n;

import javafx.beans.binding.StringBinding;

@Bundle(tag = "units", prefix = "UnitTranslations")
public interface UnitTranslations extends TextProperties {
   StringBinding ampere();

   StringBinding celsius();

   StringBinding fahrenheit();

   StringBinding hours();

   StringBinding inch();

   StringBinding kilometer();

   StringBinding kmh();

   StringBinding kWh();

   StringBinding miles();

   StringBinding millimeter();

   StringBinding minutes();

   StringBinding mph();

   StringBinding percent();

   StringBinding seconds();

   StringBinding volt();

   StringBinding watt();

   StringBinding rpm();
}
