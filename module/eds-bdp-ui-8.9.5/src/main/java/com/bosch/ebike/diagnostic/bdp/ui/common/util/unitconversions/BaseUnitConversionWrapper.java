package com.bosch.ebike.diagnostic.bdp.ui.common.util.unitconversions;

import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.i18n.UnitTranslations;
import com.bosch.ebike.diagnostic.base.ui.style.BdFormatter;
import com.bosch.ebike.diagnostic.base.ui.style.LanguageWrapper;
import com.bosch.ebike.diagnostic.common.common.settings.SettingBase;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import java.math.RoundingMode;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.value.ObservableValue;
import org.apache.commons.lang3.StringUtils;
import org.jetbrains.annotations.NotNull;

public abstract class BaseUnitConversionWrapper<T extends Enum<T>> extends SimpleObjectProperty<T> {
   protected final BdFormatter formatter;
   protected final LanguageWrapper language;
   protected BdPropertiesFactory propertiesFactory;
   protected UnitTranslations unitTranslations;
   private static final String NBSP_UNICODE_ESCAPE = "\u00a0";

   protected BaseUnitConversionWrapper(
      Settings settings, SettingBase<T> setting, BdFormatter formatter, LanguageWrapper language, BdPropertiesFactory propertiesFactory
   ) {
      this.formatter = formatter;
      this.language = language;
      this.propertiesFactory = propertiesFactory;
      settings.readAndSubscribe(setting, this::set);
   }

   protected abstract double getFactorForSetting(T value);

   protected abstract double getOffsetForSetting(T value);

   private double getFactor() {
      return this.getFactorForSetting(this.get());
   }

   private double getOffset() {
      return this.getOffsetForSetting(this.get());
   }

   public double convertToUser(double internalValue) {
      return internalValue * this.getFactor() + this.getOffset();
   }

   public int convertToUser(int internalValue) {
      return (int)(this.convertToUser((double)internalValue) + 0.5);
   }

   public double convertToInternal(double userValue) {
      return (userValue - this.getOffset()) / this.getFactor();
   }

   public int convertToInternal(int userValue) {
      return (int)(this.convertToInternal((double)userValue) + 0.5);
   }

   public String getUnitStringWithLeadingSpace() {
      return "\u00a0" + this.getUnitString();
   }

   public abstract String getUnitString();

   public String trimUnit(String str) {
      return StringUtils.removeEnd(str, this.getUnitStringWithLeadingSpace());
   }

   @NotNull
   public String toUserString(Integer value) {
      return value == null ? "" : this.formatter.localizeNumber(this.convertToUser(value), "#0.##").get() + this.getUnitStringWithLeadingSpace();
   }

   @NotNull
   public String toUserString(Double value) {
      return this.toUserString(value, RoundingMode.HALF_EVEN);
   }

   @NotNull
   public String toUserString(Double value, RoundingMode roundingMode) {
      return this.toUserString(value, roundingMode, "#0.##");
   }

   @NotNull
   public String toUserString(Double value, RoundingMode roundingMode, String numberFormat) {
      return value == null
         ? ""
         : this.formatter.localizeNumber(this.convertToUser(value), numberFormat, roundingMode).get() + this.getUnitStringWithLeadingSpace();
   }

   @NotNull
   public String toMillimeterUserString(Double value, RoundingMode roundingMode) {
      return value == null ? "" : this.formatter.localizeNumber(value, "#0.##", roundingMode).get() + "\u00a0" + this.getUnitTranslations().millimeter().get();
   }

   @NotNull
   public String toMillimeterUserString(Integer value) {
      return value == null ? "" : value + "\u00a0" + this.getUnitTranslations().millimeter().get();
   }

   @NotNull
   public String toUserWithoutUnitString(Double value) {
      return this.toUserWithoutUnitString(value, RoundingMode.HALF_UP);
   }

   @NotNull
   public String toUserWithoutUnitString(Double value, RoundingMode roundingMode) {
      return value == null ? "" : this.formatter.localizeNumber(this.convertToUser(value), "#0.##", roundingMode).get();
   }

   public StringBinding getFormattedIntegerBinding(ObservableValue<Integer> b) {
      return Bindings.createStringBinding(() -> this.toUserString(b.getValue()), this, b);
   }

   public StringBinding getFormattedDoubleBinding(ObservableValue<Double> b) {
      return this.getFormattedDoubleBinding(b, RoundingMode.HALF_EVEN);
   }

   public StringBinding getFormattedDoubleBinding(ObservableValue<Double> b, RoundingMode roundingMode) {
      return Bindings.createStringBinding(() -> this.toUserString(b.getValue(), roundingMode), this, b, this.language.selectedLanguageProperty());
   }

   public StringBinding getMillimeterIntBinding(ObservableValue<Integer> b) {
      return Bindings.createStringBinding(() -> this.toMillimeterUserString(b.getValue()), this, b, this.language.selectedLanguageProperty());
   }

   public StringBinding getMillimeterDoubleBinding(ObservableValue<Double> b) {
      return this.getMillimeterDoubleBinding(b, RoundingMode.HALF_EVEN);
   }

   public StringBinding getMillimeterDoubleBinding(ObservableValue<Double> b, RoundingMode roundingMode) {
      return Bindings.createStringBinding(() -> this.toMillimeterUserString(b.getValue(), roundingMode), this, b, this.language.selectedLanguageProperty());
   }

   public final UnitTranslations getUnitTranslations() {
      if (this.unitTranslations == null) {
         this.unitTranslations = this.propertiesFactory.createTextProperties(UnitTranslations.class);
      }

      return this.unitTranslations;
   }

   public StringBinding getUnitBinding() {
      return Bindings.createStringBinding(() -> this.getUnitStringWithLeadingSpace().trim(), this, this.language.selectedLanguageProperty());
   }
}
