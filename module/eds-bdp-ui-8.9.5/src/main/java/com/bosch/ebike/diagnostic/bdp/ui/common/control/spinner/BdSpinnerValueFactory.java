package com.bosch.ebike.diagnostic.bdp.ui.common.control.spinner;

import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.style.LanguageWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.unitconversions.BaseUnitConversionWrapper;
import com.bosch.ebike.diagnostic.common.common.language.BdLanguage;
import com.bosch.ebike.diagnostic.common.common.settings.data.UnitSystem;
import java.math.BigDecimal;
import java.util.Locale;
import java.util.Optional;
import javafx.beans.binding.StringExpression;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.beans.property.ReadOnlyObjectProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.value.ObservableObjectValue;
import javafx.scene.control.SpinnerValueFactory;
import javafx.util.StringConverter;
import javafx.util.converter.NumberStringConverter;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;

public abstract class BdSpinnerValueFactory<T extends Comparable<T>> extends SpinnerValueFactory<T> {
   private final BooleanProperty valid = new SimpleBooleanProperty(false);
   protected final ObjectProperty<T> min = new SimpleObjectProperty<>();
   protected final ObjectProperty<T> max = new SimpleObjectProperty<>();
   protected final BooleanProperty internalIsValid = new SimpleBooleanProperty(true);

   protected BdSpinnerValueFactory() {
      Runnable evaluateValidity = () -> {
         T currentValue = this.getValue();
         T minValue = this.getMin();
         T maxValue = this.getMax();
         this.valid
            .set(
               this.internalIsValid.get()
                  && currentValue != null
                  && (minValue == null || minValue.compareTo(currentValue) <= 0)
                  && (maxValue == null || maxValue.compareTo(currentValue) >= 0)
            );
      };
      ListenerHandle.createReadableFor(this.internalIsValid, evaluateValidity).subscribe();
      ListenerHandle.createReadableFor(this.valueProperty(), evaluateValidity).subscribe();
      ListenerHandle.createReadableFor(this.minProperty(), evaluateValidity).subscribe();
      ListenerHandle.createReadableFor(this.maxProperty(), evaluateValidity).subscribe();
   }

   public boolean getValid() {
      return this.valid.get();
   }

   public ReadOnlyBooleanProperty validProperty() {
      return this.valid;
   }

   public T getMin() {
      return this.min.get();
   }

   public ReadOnlyObjectProperty<T> minProperty() {
      return this.min;
   }

   public void setMin(T min) {
      this.min.set(min);
   }

   public T getMax() {
      return this.max.get();
   }

   public ReadOnlyObjectProperty<T> maxProperty() {
      return this.max;
   }

   public void setMax(T max) {
      this.max.set(max);
   }

   protected Locale getLocale(LanguageWrapper language) {
      return Optional.ofNullable(language)
         .map(LanguageWrapper::selectedLanguageProperty)
         .map(ObservableObjectValue::get)
         .map(BdLanguage::getLocale)
         .orElse(Locale.getDefault());
   }

   static <T extends Number & Comparable<T>> double getIncrementValue(int steps, double stepSize, BdSpinnerValueFactory<T> spinnerValueFactory) {
      T oldValue = (T)ObjectUtils.defaultIfNull(spinnerValueFactory.getValue(), steps >= 0 ? spinnerValueFactory.getMin() : spinnerValueFactory.getMax());
      BigDecimal newValue = BigDecimal.valueOf(oldValue.doubleValue()).add(BigDecimal.valueOf(steps * stepSize));
      return Math.min(spinnerValueFactory.getMax().doubleValue(), Math.max(spinnerValueFactory.getMin().doubleValue(), newValue.doubleValue()));
   }

   class DoubleSpinnerStringConverter extends StringConverter<Double> {
      final NumberStringConverter fromDelegate = new NumberStringConverter(Locale.ENGLISH, "#.##");
      final NumberStringConverter toDelegate;

      public DoubleSpinnerStringConverter(LanguageWrapper language) {
         this.toDelegate = new NumberStringConverter(BdSpinnerValueFactory.this.getLocale(language), "#.##");
      }

      public String toString(Double num) {
         BdSpinnerValueFactory.this.internalIsValid.setValue(true);
         return num == null ? null : this.toDelegate.toString(num);
      }

      public Double fromString(String str) {
         try {
            if (StringUtils.isBlank(str)) {
               BdSpinnerValueFactory.this.internalIsValid.setValue(true);
               return null;
            } else {
               double result = this.fromDelegate.fromString(str.replace(",", ".")).doubleValue();
               BdSpinnerValueFactory.this.internalIsValid.setValue(true);
               return result;
            }
         } catch (Exception e) {
            BdSpinnerValueFactory.this.internalIsValid.setValue(false);
            throw e;
         }
      }
   }

   public static class DoubleSpinnerValueFactory extends BdSpinnerValueFactory<Double> {
      protected final double stepSize;

      public DoubleSpinnerValueFactory(double min, double max) {
         this(min, max, min, 1.0, null);
      }

      public DoubleSpinnerValueFactory(double min, double max, double stepSize, LanguageWrapper language) {
         this.setMin(min);
         this.setMax(max);
         this.stepSize = stepSize;
         this.setConverter(new BdSpinnerValueFactory.DoubleSpinnerStringConverter(language));
      }

      public DoubleSpinnerValueFactory(double min, double max, double initial, double stepSize, LanguageWrapper language) {
         this(min, max, stepSize, language);
         this.setValue(initial);
      }

      @Override
      public void decrement(int steps) {
         this.increment(-steps);
      }

      @Override
      public void increment(int steps) {
         this.setValue(getIncrementValue(steps, this.stepSize, this));
      }
   }

   class DoubleSpinnerWithUnitStringConverter extends BdSpinnerValueFactory<T>.DoubleSpinnerStringConverter {
      private final StringExpression unit;

      DoubleSpinnerWithUnitStringConverter(LanguageWrapper language, StringExpression unit) {
         super(language);
         this.unit = unit;
      }

      @Override
      public String toString(Double num) {
         String str = super.toString(num);
         return str == null ? null : str + " " + this.unit.getValue();
      }
   }

   public static class DoubleSpinnerWithUnitValueFactory extends BdSpinnerValueFactory.DoubleSpinnerValueFactory {
      public DoubleSpinnerWithUnitValueFactory(double min, double max, StringExpression unit) {
         this(min, max, min, 1.0, null, unit);
      }

      public DoubleSpinnerWithUnitValueFactory(double min, double max, double stepSize, LanguageWrapper language, StringExpression unit) {
         super(min, max, stepSize, language);
         this.setMin(min);
         this.setMax(max);
         this.setConverter(new BdSpinnerValueFactory.DoubleSpinnerWithUnitStringConverter(language, unit));
      }

      public DoubleSpinnerWithUnitValueFactory(double min, double max, Double initial, double stepSize, LanguageWrapper language, StringExpression unit) {
         this(min, max, stepSize, language, unit);
         this.setValue(initial);
      }
   }

   class IntegerSpinnerStringConverter extends StringConverter<Integer> {
      private final BdSpinnerValueFactory<T>.DoubleSpinnerStringConverter delegateConverter;

      IntegerSpinnerStringConverter(LanguageWrapper language) {
         this.delegateConverter = BdSpinnerValueFactory.this.new DoubleSpinnerStringConverter(language);
      }

      public String toString(Integer ii) {
         return this.delegateConverter.toString(ii == null ? null : ii.doubleValue());
      }

      public Integer fromString(String str) {
         Double num = this.delegateConverter.fromString(str);
         return num == null ? null : num.intValue();
      }
   }

   public static class IntegerSpinnerValueFactory extends BdSpinnerValueFactory<Integer> {
      protected final int stepSize;

      public IntegerSpinnerValueFactory(int min, int max) {
         this(min, max, min, 1, null);
      }

      public IntegerSpinnerValueFactory(int min, int max, int stepSize, LanguageWrapper language) {
         this.setMin(min);
         this.setMax(max);
         this.stepSize = stepSize;
         this.setConverter(new BdSpinnerValueFactory.IntegerSpinnerStringConverter(language));
      }

      public IntegerSpinnerValueFactory(int min, int max, Integer initial, int stepSize, LanguageWrapper language) {
         this(min, max, stepSize, language);
         this.setValue(initial);
      }

      @Override
      public void decrement(int steps) {
         this.increment(-steps);
      }

      @Override
      public void increment(int steps) {
         this.setValue((int)Math.round(getIncrementValue(steps, this.stepSize, this)));
      }
   }

   class IntegerSpinnerWithUnitStringConverter extends BdSpinnerValueFactory<T>.IntegerSpinnerStringConverter {
      private final StringExpression unit;

      IntegerSpinnerWithUnitStringConverter(LanguageWrapper language, StringExpression unit) {
         super(language);
         this.unit = unit;
      }

      @Override
      public String toString(Integer num) {
         String str = super.toString(num);
         return str == null ? null : str + " " + this.unit.getValue();
      }
   }

   public static class IntegerSpinnerWithUnitValueFactory extends BdSpinnerValueFactory.IntegerSpinnerValueFactory {
      public IntegerSpinnerWithUnitValueFactory(int min, int max, StringExpression unit) {
         this(min, max, min, 1, null, unit);
      }

      public IntegerSpinnerWithUnitValueFactory(int min, int max, int stepSize, LanguageWrapper language, StringExpression unit) {
         super(min, max, stepSize, language);
         this.setMin(min);
         this.setMax(max);
         this.setConverter(new BdSpinnerValueFactory.IntegerSpinnerWithUnitStringConverter(language, unit));
      }

      public IntegerSpinnerWithUnitValueFactory(int min, int max, Integer initial, int stepSize, LanguageWrapper language, StringExpression unit) {
         this(min, max, stepSize, language, unit);
         this.setValue(initial);
      }
   }

   class ShortSpinnerStringConverter extends StringConverter<Short> {
      private final BdSpinnerValueFactory<T>.DoubleSpinnerStringConverter delegateConverter = BdSpinnerValueFactory.this.new DoubleSpinnerStringConverter(
         () -> new SimpleObjectProperty<>(BdLanguage.ENGLISH)
      );

      public String toString(Short sh) {
         return this.delegateConverter.toString(sh == null ? null : sh.doubleValue());
      }

      public Short fromString(String str) {
         Double num = this.delegateConverter.fromString(str);
         return num == null ? null : num.shortValue();
      }
   }

   public static class ShortSpinnerValueFactory extends BdSpinnerValueFactory<Short> {
      protected final short stepSize;

      public ShortSpinnerValueFactory(short min, short max) {
         this(min, max, min, (short)1);
      }

      public ShortSpinnerValueFactory(short min, short max, short initial, short stepSize) {
         this.setMin(min);
         this.setMax(max);
         this.stepSize = stepSize;
         this.setValue(initial);
         this.setConverter(new BdSpinnerValueFactory.ShortSpinnerStringConverter());
      }

      @Override
      public void decrement(int steps) {
         this.increment(-steps);
      }

      @Override
      public void increment(int steps) {
         this.setValue((short)Math.round(getIncrementValue(steps, this.stepSize, this)));
      }
   }

   class UnitConvertedDoubleSpinnerStringConverter extends BdSpinnerValueFactory<T>.DoubleSpinnerStringConverter {
      private final BaseUnitConversionWrapper<UnitSystem> unitSystem;

      public UnitConvertedDoubleSpinnerStringConverter(LanguageWrapper language, BaseUnitConversionWrapper<UnitSystem> unitSystem) {
         super(language);
         this.unitSystem = unitSystem;
      }

      @Override
      public String toString(Double num) {
         if (num == null) {
            return null;
         }

         String result = super.toString(this.unitSystem.convertToUser(num));
         return result + " " + this.unitSystem.getUnitString();
      }

      @Override
      public Double fromString(String str) {
         Double result = super.fromString(str);
         return result == null ? null : this.unitSystem.convertToInternal(result);
      }
   }

   public static class UnitConvertedDoubleSpinnerValueFactory extends BdSpinnerValueFactory<Double> {
      private final BaseUnitConversionWrapper<UnitSystem> unitSystem;
      protected final double stepSize;

      public UnitConvertedDoubleSpinnerValueFactory(
         double min, double max, double stepSize, BaseUnitConversionWrapper<UnitSystem> unitSystem, LanguageWrapper language
      ) {
         this.setMin(min);
         this.setMax(max);
         this.stepSize = stepSize;
         this.unitSystem = unitSystem;
         this.setConverter(new BdSpinnerValueFactory.UnitConvertedDoubleSpinnerStringConverter(language, unitSystem));
      }

      public UnitConvertedDoubleSpinnerValueFactory(
         double min, double max, double initial, double stepSize, BaseUnitConversionWrapper<UnitSystem> unitSystem, LanguageWrapper language
      ) {
         this(min, max, stepSize, unitSystem, language);
         this.setValue(initial);
      }

      @Override
      public void decrement(int steps) {
         this.increment(-steps);
      }

      @Override
      public void increment(int steps) {
         this.setValue(getIncrementValue(steps, this.unitSystem.convertToInternal(this.stepSize), this));
      }
   }
}
