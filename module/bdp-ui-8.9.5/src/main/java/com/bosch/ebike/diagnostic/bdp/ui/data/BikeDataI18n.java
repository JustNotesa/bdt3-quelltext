package com.bosch.ebike.diagnostic.bdp.ui.data;

import com.bosch.ebike.bes3.messagebus.BikeCategoryEnumType.BikeCategoryEnum;
import com.bosch.ebike.bes3.messagebus.BikeLightConfigurationEnumType.BikeLightConfigurationEnum;
import com.bosch.ebike.bes3.messagebus.SpeedSourceConfigurationEnumType.SpeedSourceConfigurationEnum;
import com.bosch.ebike.bes3.messagebus.StartAssistModePositionEnumType.StartAssistModePositionEnum;
import com.bosch.ebike.bes3.messagebus.TimeFormatEnumType.TimeFormatEnum;
import com.bosch.ebike.bes3.messagebus.UnitEnumType.UnitEnum;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.EConnectModuleReadiness;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.MultiPurposePortStatus;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.Configuration.PowerPortStatus;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.connectmodule.AlarmFeatureSetting;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.connectmodule.InternalBatteryStatus;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.EnumProperties;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.style.BdFormatter;
import com.bosch.ebike.diagnostic.base.ui.style.LanguageWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.details.BdDetail;
import com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BooleanText;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.BooleanTextTranslator;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SystemLanguage;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties.TxtProperties;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.unitconversions.BaseUnitConversionWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.AbsBuiltIn;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.AbsCalibration;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.ArticleNumber;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.AssistModesConfigurableIbd;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.BatteryKeyLockNumber;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.BikeCategory;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.BikeId;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.Brand;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.ConnectModuleReadiness;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.DisplayLanguage;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.FrontBrakeDiscCalliper;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.FrontBrakeDiscDiameter;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.FrontWheelCircumference;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.FullPath;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.GearshiftType;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.GearshiftTypeId;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.HighPowerPortConfigurableIbd;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.HighPowerPortStatus;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.LengthUnit;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.LightAttached;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.LightConfigurableIbd;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.LightPower;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.LightStatus;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.LowPowerPortConfigurableIbd;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.LowPowerPortStatus;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.MaxGearRatio;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.MaxSpeed;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.MaxSpeedId;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.MultiPurposePortConfigurableIbd;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.Name;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.NumberOfBleDevices;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.OemBikeId;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.ProductLine;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.ProductLineId;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.ProductionDate;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.ProductionSite;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.RangeExtenderReadiness;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.RearWheelCircumferenceCorrected;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.RearWheelCircumferenceOem;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.ReleaseSet;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.SecondSpeedSource;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.SpeedSource;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.StartupAssistMode;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.StartupAssistModeConfigurableIbd;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.TimeFormat;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.WalkAssistanceConfigurableIbd;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.WalkAssistanceEnabled;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.WalkAssistanceSpeed;
import com.bosch.ebike.diagnostic.common.common.settings.data.UnitSystem;
import com.bosch.ebike.diagnostic.data.AbsWssTestStatus;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2AbsSynchronizationStatus;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2BikeCategory;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.function.Function;
import java.util.regex.Pattern;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringBinding;
import javafx.beans.binding.StringExpression;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.value.ObservableValue;
import kotlin.jvm.functions.Function1;

public abstract class BikeDataI18n<POJO> {
   protected static final Pattern mppDriveUnitApplicationRegex = Pattern.compile("BDU31..");
   protected final LanguageWrapper language;
   protected final BdPropertiesFactory propertiesFactory;
   protected final BdFormatter formatter;
   private final BooleanTextTranslator booleanTextTranslator;
   private BikeDataI18n.Translation translation;
   private BikeDataI18n.TranslationSpeedSourceConfigurationEnum translationSpeedSourceConfigurationEnum;
   private BikeDataI18n.TranslationSecondSpeedSourceConfigurationEnum translationSecondSpeedSourceConfigurationEnum;
   private BikeDataI18n.TranslationBikeCategoryEnum translationBikeCategoryEnum;
   private BikeDataI18n.TranslationAlarmFeatureSetting translationAlarmFeatureSetting;
   private BikeDataI18n.TranslationEConnectModuleReadinessEnum translationEConnectModuleReadinessEnum;
   private BikeDataI18n.TranslationPowerStatusEnum translationPowerStatusEnum;
   private BikeDataI18n.TranslationUnitEnum translationUnitEnum;
   private BikeDataI18n.TranslationInternalBatteryStatus translationInternalBatteryStatus;
   private BikeDataI18n.TranslationTimeFormatEnum translationTimeFormatEnum;
   private BikeDataI18n.TranslationBikeLightConfigurationEnum translationBikeLightConfigurationEnum;
   private BikeDataI18n.TranslationBes2WssTestResultEnum translationBes2WssTestResultEnum;
   private BikeDataI18n.TranslationBes2AbsSynchronizationStatusEnum translationBes2AbsSynchronizationStatusEnum;
   private BikeDataI18n.TranslationStartAssistModePositionEnum translationStartAssistModePositionEnum;
   private BikeDataI18n.TranslationMultiPurposePortStatusEnum translationMultiPurposePortStatusEnum;
   private BikeDataI18n.TranslationBes2BikeCategory translationBes2BikeCategory;
   private TxtProperties sharedProperties;
   private final Map<Detail<?>, BdDetail<?>> detailsMap = new HashMap<>();
   private final ObjectProperty<POJO> data = new SimpleObjectProperty<>();

   public Map<Detail<?>, BdDetail<?>> getDetailsMap() {
      return this.detailsMap;
   }

   public BikeDataI18n.Translation getTranslation() {
      if (this.translation == null) {
         this.translation = this.propertiesFactory.createTextProperties(BikeDataI18n.Translation.class);
      }

      return this.translation;
   }

   public BikeDataI18n.TranslationSpeedSourceConfigurationEnum getTranslationSpeedSourceConfigurationEnum() {
      if (this.translationSpeedSourceConfigurationEnum == null) {
         this.translationSpeedSourceConfigurationEnum = this.propertiesFactory.create(BikeDataI18n.TranslationSpeedSourceConfigurationEnum.class);
      }

      return this.translationSpeedSourceConfigurationEnum;
   }

   public BikeDataI18n.TranslationSecondSpeedSourceConfigurationEnum getTranslationSecondSpeedSourceConfigurationEnum() {
      if (this.translationSecondSpeedSourceConfigurationEnum == null) {
         this.translationSecondSpeedSourceConfigurationEnum = this.propertiesFactory.create(BikeDataI18n.TranslationSecondSpeedSourceConfigurationEnum.class);
      }

      return this.translationSecondSpeedSourceConfigurationEnum;
   }

   public BikeDataI18n.TranslationBikeCategoryEnum getTranslationBikeCategoryEnum() {
      if (this.translationBikeCategoryEnum == null) {
         this.translationBikeCategoryEnum = this.propertiesFactory.create(BikeDataI18n.TranslationBikeCategoryEnum.class);
      }

      return this.translationBikeCategoryEnum;
   }

   public BikeDataI18n.TranslationAlarmFeatureSetting getTranslationAlarmFeatureSetting() {
      if (this.translationAlarmFeatureSetting == null) {
         this.translationAlarmFeatureSetting = this.propertiesFactory.create(BikeDataI18n.TranslationAlarmFeatureSetting.class);
      }

      return this.translationAlarmFeatureSetting;
   }

   public BikeDataI18n.TranslationEConnectModuleReadinessEnum getTranslationEConnectModuleReadinessEnum() {
      if (this.translationEConnectModuleReadinessEnum == null) {
         this.translationEConnectModuleReadinessEnum = this.propertiesFactory.create(BikeDataI18n.TranslationEConnectModuleReadinessEnum.class);
      }

      return this.translationEConnectModuleReadinessEnum;
   }

   public BikeDataI18n.TranslationPowerStatusEnum getTranslationPowerStatusEnum() {
      if (this.translationPowerStatusEnum == null) {
         this.translationPowerStatusEnum = this.propertiesFactory.create(BikeDataI18n.TranslationPowerStatusEnum.class);
      }

      return this.translationPowerStatusEnum;
   }

   public BikeDataI18n.TranslationUnitEnum getTranslationUnitEnum() {
      if (this.translationUnitEnum == null) {
         this.translationUnitEnum = this.propertiesFactory.create(BikeDataI18n.TranslationUnitEnum.class);
      }

      return this.translationUnitEnum;
   }

   public BikeDataI18n.TranslationInternalBatteryStatus getTranslationInternalBatteryStatus() {
      if (this.translationInternalBatteryStatus == null) {
         this.translationInternalBatteryStatus = this.propertiesFactory.create(BikeDataI18n.TranslationInternalBatteryStatus.class);
      }

      return this.translationInternalBatteryStatus;
   }

   public BikeDataI18n.TranslationTimeFormatEnum getTranslationTimeFormatEnum() {
      if (this.translationTimeFormatEnum == null) {
         this.translationTimeFormatEnum = this.propertiesFactory.create(BikeDataI18n.TranslationTimeFormatEnum.class);
      }

      return this.translationTimeFormatEnum;
   }

   public BikeDataI18n.TranslationBikeLightConfigurationEnum getTranslationBikeLightConfigurationEnum() {
      if (this.translationBikeLightConfigurationEnum == null) {
         this.translationBikeLightConfigurationEnum = this.propertiesFactory.create(BikeDataI18n.TranslationBikeLightConfigurationEnum.class);
      }

      return this.translationBikeLightConfigurationEnum;
   }

   public BikeDataI18n.TranslationBes2WssTestResultEnum getTranslationBes2TestResultEnum() {
      if (this.translationBes2WssTestResultEnum == null) {
         this.translationBes2WssTestResultEnum = this.propertiesFactory.create(BikeDataI18n.TranslationBes2WssTestResultEnum.class);
      }

      return this.translationBes2WssTestResultEnum;
   }

   public BikeDataI18n.TranslationBes2AbsSynchronizationStatusEnum getTranslationBes2AbsSynchronizationStatusEnum() {
      if (this.translationBes2AbsSynchronizationStatusEnum == null) {
         this.translationBes2AbsSynchronizationStatusEnum = this.propertiesFactory.create(BikeDataI18n.TranslationBes2AbsSynchronizationStatusEnum.class);
      }

      return this.translationBes2AbsSynchronizationStatusEnum;
   }

   public BikeDataI18n.TranslationStartAssistModePositionEnum getTranslationStartAssistModePositionEnum() {
      if (this.translationStartAssistModePositionEnum == null) {
         this.translationStartAssistModePositionEnum = this.propertiesFactory.create(BikeDataI18n.TranslationStartAssistModePositionEnum.class);
      }

      return this.translationStartAssistModePositionEnum;
   }

   public BikeDataI18n.TranslationMultiPurposePortStatusEnum getTranslationMultiPurposePortStatusEnum() {
      if (this.translationMultiPurposePortStatusEnum == null) {
         this.translationMultiPurposePortStatusEnum = this.propertiesFactory.create(BikeDataI18n.TranslationMultiPurposePortStatusEnum.class);
      }

      return this.translationMultiPurposePortStatusEnum;
   }

   public BikeDataI18n.TranslationBes2BikeCategory getTranslationBes2BikeCategory() {
      if (this.translationBes2BikeCategory == null) {
         this.translationBes2BikeCategory = this.propertiesFactory.create(BikeDataI18n.TranslationBes2BikeCategory.class);
      }

      return this.translationBes2BikeCategory;
   }

   public TxtProperties getSharedProperties() {
      if (this.sharedProperties == null) {
         this.sharedProperties = this.propertiesFactory.createTextProperties(TxtProperties.class);
      }

      return this.sharedProperties;
   }

   public StringBinding translate(SpeedSourceConfigurationEnum value) {
      return value == null ? this.getTranslation().defaultValue() : this.getTranslationSpeedSourceConfigurationEnum().translate(value);
   }

   public StringBinding translateSecondSpeedSource(SpeedSourceConfigurationEnum value) {
      if (value == null) {
         return this.getTranslation().defaultValue();
      } else {
         return SpeedSourceConfigurationEnum.SPEED_SOURCE_NOT_CONFIGURED.equals(value)
            ? this.getTranslation().notRequired()
            : this.getTranslationSpeedSourceConfigurationEnum().translate(value);
      }
   }

   public StringBinding translateAbsCalibrationType(String value) {
      if (value == null) {
         return this.getTranslation().defaultValue();
      }

      switch (value.toUpperCase()) {
         case "TOURING":
            return this.getTranslation().touring();
         case "ALLROAD":
            return this.getTranslation().allroad();
         case "TRAIL":
            return this.getTranslation().trail();
         case "RACE":
            return this.getTranslation().race();
         case "CARGOLJ":
            return this.getTranslation().cargoLj();
         case "CARGOLT":
            return this.getTranslation().cargoLT();
         default:
            return Bindings.createStringBinding(() -> value);
      }
   }

   public StringBinding translateAbsFrontBrakeDiscCaliper(String value) {
      if (value == null) {
         return this.getTranslation().defaultValue();
      }

      return switch (value.toLowerCase()) {
         case "m2pfc" -> this.getTranslation().magura2Piston();
         case "m4pfc" -> this.getTranslation().magura4Piston();
         case "tek2pfc" -> this.getTranslation().tektro2Piston();
         case "tek4pfc" -> this.getTranslation().tektro4Piston();
         case "trp4pfc" -> this.getTranslation().trp4Piston();
         default -> this.getTranslation().unknown();
      };
   }

   public StringBinding translate(SystemLanguage value) {
      return null == value
         ? this.getTranslation().defaultValue()
         : Bindings.createStringBinding(() -> value.getNameI18n(this.language.selectedLanguageProperty().get()), this.language.selectedLanguageProperty());
   }

   public StringBinding translate(BikeCategoryEnum value) {
      return null == value ? this.getTranslation().defaultValue() : this.getTranslationBikeCategoryEnum().translate(value);
   }

   public StringBinding translate(AlarmFeatureSetting value) {
      return null == value ? this.getTranslation().defaultValue() : this.getTranslationAlarmFeatureSetting().translate(value);
   }

   public StringBinding translate(EConnectModuleReadiness value) {
      return null == value ? this.getTranslation().defaultValue() : this.getTranslationEConnectModuleReadinessEnum().translate(value);
   }

   public StringBinding translateRangeExtenderReadiness(Boolean value) {
      if (null == value) {
         return this.getTranslation().defaultValue();
      } else {
         return Boolean.TRUE.equals(value) ? this.getSharedProperties().ready() : this.getSharedProperties().notReady();
      }
   }

   public StringBinding translate(PowerPortStatus value) {
      return null == value ? this.getTranslation().defaultValue() : this.getTranslationPowerStatusEnum().translate(value);
   }

   public StringBinding translate(UnitEnum value) {
      return null == value ? this.getTranslation().defaultValue() : this.getTranslationUnitEnum().translate(value);
   }

   public StringBinding translate(InternalBatteryStatus value) {
      return null == value ? this.getTranslation().defaultValue() : this.getTranslationInternalBatteryStatus().translate(value);
   }

   public StringBinding translate(TimeFormatEnum value) {
      return null == value ? this.getTranslation().defaultValue() : this.getTranslationTimeFormatEnum().translate(value);
   }

   public StringBinding translate(BikeLightConfigurationEnum value) {
      return null == value ? this.getTranslation().defaultValue() : this.getTranslationBikeLightConfigurationEnum().translate(value);
   }

   public StringBinding translate(AbsWssTestStatus value) {
      return null == value ? this.getTranslation().defaultValue() : this.getTranslationBes2TestResultEnum().translate(value);
   }

   public StringBinding translate(Bes2AbsSynchronizationStatus value) {
      return null == value ? this.getTranslation().defaultValue() : this.getTranslationBes2AbsSynchronizationStatusEnum().translate(value);
   }

   public StringBinding translate(StartAssistModePositionEnum value) {
      return null == value ? this.getTranslation().defaultValue() : this.getTranslationStartAssistModePositionEnum().translate(value);
   }

   public StringBinding translate(MultiPurposePortStatus value) {
      return null == value ? this.getTranslation().defaultValue() : this.getTranslationMultiPurposePortStatusEnum().translate(value);
   }

   public StringBinding translate(Bes2BikeCategory value) {
      return null == value ? this.getTranslation().defaultValue() : this.getTranslationBes2BikeCategory().translate(value);
   }

   public StringBinding translate(Number value) {
      return null == value ? this.getTranslation().defaultValue() : this.formatter.localizeNumber(value, "#0.0");
   }

   public StringBinding translate(String value) {
      return null != value && !value.isEmpty() ? Bindings.createStringBinding(() -> value) : this.getTranslation().defaultValue();
   }

   public StringBinding translate(Boolean value) {
      return Boolean.TRUE.equals(value) ? this.getSharedProperties().enabled() : this.getSharedProperties().disabled();
   }

   public StringBinding translate(BooleanText value) {
      return this.booleanTextTranslator.translate(value);
   }

   public StringBinding translateBooleanToReadyNotReady(Boolean value) {
      return Boolean.TRUE.equals(value) ? this.getSharedProperties().ready() : this.getSharedProperties().notReady();
   }

   public StringBinding translate(UUID value) {
      return Bindings.createStringBinding(value::toString);
   }

   public <T> StringBinding dispatchTranslate(T value) {
      if (null == value) {
         return this.getSharedProperties().notAvailable();
      }

      java.util.Objects.requireNonNull(value);
      if (value instanceof EConnectModuleReadiness readiness) {
         return this.translate(readiness);
      }
      if (value instanceof SpeedSourceConfigurationEnum speedSource) {
         return this.translate(speedSource);
      }
      if (value instanceof BikeCategoryEnum bikeCategory) {
         return this.translate(bikeCategory);
      }
      if (value instanceof AlarmFeatureSetting alarmFeature) {
         return this.translate(alarmFeature);
      }
      if (value instanceof PowerPortStatus powerPort) {
         return this.translate(powerPort);
      }
      if (value instanceof UnitEnum unit) {
         return this.translate(unit);
      }
      if (value instanceof InternalBatteryStatus internalBattery) {
         return this.translate(internalBattery);
      }
      if (value instanceof TimeFormatEnum timeFormat) {
         return this.translate(timeFormat);
      }
      if (value instanceof BikeLightConfigurationEnum bikeLightConfiguration) {
         return this.translate(bikeLightConfiguration);
      }
      if (value instanceof StartAssistModePositionEnum startAssistModePosition) {
         return this.translate(startAssistModePosition);
      }
      if (value instanceof MultiPurposePortStatus multiPurposePort) {
         return this.translate(multiPurposePort);
      }
      if (value instanceof Number number) {
         return this.translate(number);
      }
      if (value instanceof String text) {
         return this.translate(text);
      }
      if (value instanceof Boolean bool) {
         return this.translate(bool);
      }
      if (value instanceof UUID uuid) {
         return this.translate(uuid);
      }
      throw new IllegalArgumentException("functionality missing...");
   }

   public <T> void setDetail(Detail<T> key, BdDetail<T> value) {
      this.detailsMap.put(key, value);
   }

   public <T> BdDetail<T> getDetail(Detail<T> key) {
      return (BdDetail<T>)this.detailsMap.get(key);
   }

   public ObjectProperty<POJO> data() {
      return this.data;
   }

   public void setData(POJO configurationData) {
      this.data.set(configurationData);
   }

   public POJO getData() {
      return this.data.get();
   }

   protected <T> void addDetail(Detail<T> mapKey, StringExpression key) {
      this.setDetail(mapKey, new BdDetail<>(key, null, this.getTranslation().defaultValue()));
   }

   protected <T> void bind(Detail<T> key, Function<POJO, ObservableValue<T>> chainedObservableSupplier) {
      this.bind(key, chainedObservableSupplier, this::dispatchTranslate);
   }

   protected <T> void bind(Detail<T> key, Function<POJO, ObservableValue<T>> chainedObservableSupplier, Function<T, StringBinding> translator) {
      this.bindValueProperty(key, chainedObservableSupplier, translator);
   }

   protected <T> void bind(
      Detail<T> key, Function<POJO, ObservableValue<T>> chainedObservableSupplier, BaseUnitConversionWrapper<UnitSystem> unitSystem, String numberFormatPattern
   ) {
      this.bindNumberValueProperty(key, chainedObservableSupplier, unitSystem, numberFormatPattern);
   }

   protected void bindBoolean(
      Detail<Boolean> key, Function<POJO, ObservableValue<Boolean>> chainedObservableSupplier, Function1<Boolean, BooleanText> displayConverter
   ) {
      this.bind(key, chainedObservableSupplier, it -> this.translate(displayConverter.invoke(it)));
   }

   protected <T> void bindValueProperty(Detail<T> key, Function<POJO, ObservableValue<T>> chainedObservableSupplier, Function<T, StringBinding> translator) {
      ListenerHandle.<POJO>createReadableFor(
            this.data,
            pojo -> {
               BdDetail<T> detail = this.getDetail(key);
               detail.displayValueProperty().unbind();
               if (pojo == null) {
                  detail.valueProperty().unbind();
                  detail.valueProperty().set(null);
                  detail.displayValueProperty().set(this.getTranslation().defaultValue().get());
               } else {
                  ObservableValue<T> observable = chainedObservableSupplier.apply(pojo);
                  if (observable == null) {
                     detail.valueProperty().unbind();
                     detail.valueProperty().set(null);
                     detail.displayValueProperty().bind(this.getTranslation().defaultValue());
                  } else {
                     detail.valueProperty().bind(observable);
                     ListenerHandle.<T>createReadableFor(observable, value -> detail.displayValueProperty().bind(translator.apply(value)))
                        .readAndSubscribeUntilChangeOf(this.data);
                  }
               }
            }
         )
         .readAndSubscribe();
   }

   protected <T> void bindNumberValueProperty(
      Detail<T> key, Function<POJO, ObservableValue<T>> chainedObservableSupplier, BaseUnitConversionWrapper<UnitSystem> unitSystem, String numberFormatPattern
   ) {
      ListenerHandle.<POJO>createReadableFor(this.data, pojo -> {
         BdDetail<T> detail = this.getDetail(key);
         if (pojo == null) {
            detail.valueProperty().unbind();
            detail.valueProperty().set(null);
            detail.displayValueProperty().unbind();
            detail.displayValueProperty().set(this.getTranslation().defaultValue().get());
         } else {
            ObservableValue<T> observable = chainedObservableSupplier.apply(pojo);
            if (observable == null) {
               detail.valueProperty().unbind();
               detail.valueProperty().set(null);
               detail.displayValueProperty().bind(this.getTranslation().defaultValue());
            } else {
               detail.valueProperty().bind(observable);
               ListenerHandle.<T>createReadableFor(observable, value -> {
                  if (value == null) {
                     detail.displayValueProperty().bind(this.getTranslation().defaultValue());
                  } else {
                     StringBinding numberBinding = this.getNumberFormatBinding(unitSystem, numberFormatPattern, value);
                     detail.displayValueProperty().bind(numberBinding);
                  }
               }).readAndSubscribeUntilChangeOf(this.data);
            }
         }
      }).readAndSubscribe();
   }

   private <T> StringBinding getNumberFormatBinding(BaseUnitConversionWrapper<UnitSystem> unitSystem, String numberFormatPattern, T value) {
      if (value instanceof Double number) {
         return unitSystem != null
            ? unitSystem.getFormattedDoubleBinding(new SimpleDoubleProperty(number).asObject())
            : this.formatter.localizeNumber((Double)value, numberFormatPattern);
      } else if (value instanceof Integer number) {
         return unitSystem != null
            ? Bindings.createStringBinding(() -> unitSystem.toUserString(number))
            : this.formatter.localizeNumber((Integer)value, numberFormatPattern);
      } else {
         return Bindings.createStringBinding(() -> String.valueOf(value));
      }
   }

   protected BikeDataI18n(LanguageWrapper language, BdPropertiesFactory propertiesFactory, BdFormatter formatter) {
      this.language = language;
      this.propertiesFactory = propertiesFactory;
      this.formatter = formatter;
      this.booleanTextTranslator = new BooleanTextTranslator(propertiesFactory);
      this.addDetail(AbsBuiltIn.INSTANCE, this.getTranslation().absBuiltIn());
      this.addDetail(AbsCalibration.INSTANCE, this.getTranslation().calibration());
      this.addDetail(ArticleNumber.INSTANCE, this.getTranslation().partNumber());
      this.addDetail(AssistModesConfigurableIbd.INSTANCE, this.getTranslation().assistModesConfigurableIbd());
      this.addDetail(BatteryKeyLockNumber.INSTANCE, this.getTranslation().batteryKeyLockNumber());
      this.addDetail(BikeCategory.INSTANCE, this.getTranslation().category());
      this.addDetail(BikeId.INSTANCE, this.getTranslation().bike());
      this.addDetail(Brand.INSTANCE, this.getTranslation().brand());
      this.addDetail(DisplayLanguage.INSTANCE, this.getTranslation().displayLanguage());
      this.addDetail(FrontBrakeDiscCalliper.INSTANCE, this.getTranslation().frontBrakeDiscCalliper());
      this.addDetail(FrontBrakeDiscDiameter.INSTANCE, this.getTranslation().frontBrakeDiscDiameter());
      this.addDetail(FrontWheelCircumference.INSTANCE, this.getTranslation().frontWheelCircumference());
      this.addDetail(GearshiftType.INSTANCE, this.getTranslation().gearshift());
      this.addDetail(GearshiftTypeId.INSTANCE, this.getTranslation().gearshiftID());
      this.addDetail(HighPowerPortConfigurableIbd.INSTANCE, this.getTranslation().highPowerPortConfigurableIbd());
      this.addDetail(HighPowerPortStatus.INSTANCE, this.getTranslation().highPowerPort());
      this.addDetail(LengthUnit.INSTANCE, this.getTranslation().lengthUnit());
      this.addDetail(LightConfigurableIbd.INSTANCE, this.getTranslation().lightConfigurableIbd());
      this.addDetail(LightPower.INSTANCE, this.getTranslation().lightPower());
      this.addDetail(LightAttached.INSTANCE, this.getTranslation().lightAttached());
      this.addDetail(LightStatus.INSTANCE, this.getTranslation().lightStatus());
      this.addDetail(LowPowerPortConfigurableIbd.INSTANCE, this.getTranslation().lowPowerPortConfigurableIbd());
      this.addDetail(LowPowerPortStatus.INSTANCE, this.getTranslation().lowPowerPort());
      this.addDetail(com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.MultiPurposePortStatus.INSTANCE, this.getTranslation().multiPurposePort());
      this.addDetail(MultiPurposePortConfigurableIbd.INSTANCE, this.getTranslation().multiPurposePortConfigurableIbd());
      this.addDetail(MaxGearRatio.INSTANCE, this.getTranslation().maxGearTransmissionRatio());
      this.addDetail(MaxSpeed.INSTANCE, this.getTranslation().maxSpeed());
      this.addDetail(MaxSpeedId.INSTANCE, this.getTranslation().maxSpeedID());
      this.addDetail(Name.INSTANCE, this.getTranslation().name());
      this.addDetail(ProductLine.INSTANCE, this.getTranslation().productLine());
      this.addDetail(ProductLineId.INSTANCE, this.getTranslation().productLineID());
      this.addDetail(ProductionDate.INSTANCE, this.getTranslation().productionDate());
      this.addDetail(ProductionSite.INSTANCE, this.getTranslation().productionSite());
      this.addDetail(RearWheelCircumferenceCorrected.INSTANCE, this.getTranslation().rearWheelCircumferenceCorrected());
      this.addDetail(RearWheelCircumferenceOem.INSTANCE, this.getTranslation().rearWheelCircumferenceOem());
      this.addDetail(ReleaseSet.INSTANCE, this.getTranslation().releaseSet());
      this.addDetail(SpeedSource.INSTANCE, this.getTranslation().speedSource());
      this.addDetail(SecondSpeedSource.INSTANCE, this.getTranslation().secondSpeedSource());
      this.addDetail(StartupAssistMode.INSTANCE, this.getTranslation().startupAssistMode());
      this.addDetail(StartupAssistModeConfigurableIbd.INSTANCE, this.getTranslation().startupAssistModeConfigurableIbd());
      this.addDetail(OemBikeId.INSTANCE, this.getTranslation().bike());
      this.detailsMap.get(OemBikeId.INSTANCE).valuePreferNoWordSplitProperty().set(false);
      this.addDetail(TimeFormat.INSTANCE, this.getTranslation().timeFormat());
      this.addDetail(WalkAssistanceConfigurableIbd.INSTANCE, this.getTranslation().walkAssistConfigurableIbd());
      this.addDetail(WalkAssistanceEnabled.INSTANCE, this.getTranslation().walkAssistEnabled());
      this.addDetail(WalkAssistanceSpeed.INSTANCE, this.getTranslation().walkAssistSpeed());
      this.addDetail(FullPath.INSTANCE, this.getTranslation().fullPath());
      this.addDetail(ConnectModuleReadiness.INSTANCE, this.getTranslation().connectModuleReadiness());
      this.addDetail(RangeExtenderReadiness.INSTANCE, this.getTranslation().rangeExtenderHeading());
      this.addDetail(NumberOfBleDevices.INSTANCE, this.getTranslation().bleDevicesHeading());
      ListenerHandle.createReadableFor(this.data(), this::updateBindingsFromState).readAndSubscribe();
   }

   protected abstract boolean hasMultiPurposePort();

   protected void updateBindingsFromState() {
      boolean hasMultiPurposePort = this.hasMultiPurposePort();
      List<Detail<?>> detailsWithoutMpp = List.of(
         LowPowerPortStatus.INSTANCE, LowPowerPortConfigurableIbd.INSTANCE, HighPowerPortStatus.INSTANCE, HighPowerPortConfigurableIbd.INSTANCE
      );
      detailsWithoutMpp.forEach(it -> {
         this.getDetail(it).visibleProperty().set(!hasMultiPurposePort);
         this.getDetail(it).managedProperty().set(!hasMultiPurposePort);
      });
      List<Detail<?>> detailsWithMpp = List.of(
         com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.MultiPurposePortStatus.INSTANCE, MultiPurposePortConfigurableIbd.INSTANCE
      );
      detailsWithMpp.forEach(it -> {
         this.getDetail(it).visibleProperty().set(hasMultiPurposePort);
         this.getDetail(it).managedProperty().set(hasMultiPurposePort);
      });
   }

   @Bundle(tag = "diagnostic", prefix = "ConfigurationDetailsI18n")
   public interface Translation extends TextProperties {
      StringBinding absBuiltIn();

      StringBinding assistModesConfigurableIbd();

      StringBinding partNumber();

      StringBinding bike();

      StringBinding brand();

      StringBinding calibration();

      StringBinding category();

      StringBinding defaultValue();

      StringBinding displayLanguage();

      StringBinding frontBrakeDiscCalliper();

      StringBinding frontBrakeDiscDiameter();

      StringBinding frontWheelCircumference();

      StringBinding gearshift();

      StringBinding gearshiftID();

      StringBinding highPowerPort();

      StringBinding highPowerPortConfigurableIbd();

      StringBinding lengthUnit();

      StringBinding lightAttached();

      StringBinding lightConfigurableIbd();

      StringBinding lightPower();

      StringBinding lightStatus();

      StringBinding lowPowerPort();

      StringBinding lowPowerPortConfigurableIbd();

      StringBinding multiPurposePort();

      StringBinding multiPurposePortConfigurableIbd();

      StringBinding maxGearTransmissionRatio();

      StringBinding maxSpeed();

      StringBinding maxSpeedID();

      StringBinding name();

      StringBinding productionDate();

      StringBinding productionSite();

      StringBinding productLine();

      StringBinding productLineID();

      StringBinding rearWheelCircumferenceOem();

      StringBinding releaseSet();

      StringBinding speedSource();

      StringBinding startupAssistMode();

      StringBinding startupAssistModeConfigurableIbd();

      StringBinding secondSpeedSource();

      StringBinding boschSystemId();

      StringBinding timeFormat();

      StringBinding touring();

      StringBinding allroad();

      StringBinding trail();

      StringBinding race();

      StringBinding cargoLj();

      StringBinding cargoLT();

      StringBinding magura2Piston();

      StringBinding magura4Piston();

      StringBinding tektro2Piston();

      StringBinding tektro4Piston();

      StringBinding trp4Piston();

      StringBinding batteryKeyLockNumber();

      StringBinding walkAssistConfigurableIbd();

      StringBinding walkAssistEnabled();

      StringBinding walkAssistSpeed();

      StringBinding rearWheelCircumferenceCorrected();

      StringBinding fullPath();

      StringBinding connectModuleReadiness();

      StringBinding unknown();

      StringBinding rangeExtenderHeading();

      StringBinding bleDevicesHeading();

      StringBinding notRequired();
   }

   @Bundle(tag = "enum", prefix = "ConfigurationDetailsI18n")
   public interface TranslationAlarmFeatureSetting extends EnumProperties<AlarmFeatureSetting> {
   }

   @Bundle(tag = "enum", prefix = "ConfigurationDetailsI18n")
   public interface TranslationBes2AbsSynchronizationStatusEnum extends EnumProperties<Bes2AbsSynchronizationStatus> {
   }

   @Bundle(tag = "enum", prefix = "ConfigurationDetailsI18n")
   public interface TranslationBes2BikeCategory extends EnumProperties<Bes2BikeCategory> {
   }

   @Bundle(tag = "enum", prefix = "ConfigurationDetailsI18n")
   public interface TranslationBes2WssTestResultEnum extends EnumProperties<AbsWssTestStatus> {
   }

   @Bundle(tag = "enum", prefix = "ConfigurationDetailsI18n")
   public interface TranslationBikeCategoryEnum extends EnumProperties<BikeCategoryEnum> {
   }

   @Bundle(tag = "enum", prefix = "ConfigurationDetailsI18n")
   public interface TranslationBikeLightConfigurationEnum extends EnumProperties<BikeLightConfigurationEnum> {
   }

   @Bundle(tag = "enum", prefix = "ConfigurationDetailsI18n")
   public interface TranslationEConnectModuleReadinessEnum extends EnumProperties<EConnectModuleReadiness> {
   }

   @Bundle(tag = "enum", prefix = "ConfigurationDetailsI18n")
   public interface TranslationInternalBatteryStatus extends EnumProperties<InternalBatteryStatus> {
   }

   @Bundle(tag = "enum", prefix = "ConfigurationDetailsI18n")
   public interface TranslationMultiPurposePortStatusEnum extends EnumProperties<MultiPurposePortStatus> {
   }

   @Bundle(tag = "enum", prefix = "ConfigurationDetailsI18n")
   public interface TranslationPowerStatusEnum extends EnumProperties<PowerPortStatus> {
   }

   @Bundle(tag = "enum", prefix = "ConfigurationDetailsI18n")
   public interface TranslationSecondSpeedSourceConfigurationEnum extends EnumProperties<SpeedSourceConfigurationEnum> {
   }

   @Bundle(tag = "enum", prefix = "ConfigurationDetailsI18n")
   public interface TranslationSpeedSourceConfigurationEnum extends EnumProperties<SpeedSourceConfigurationEnum> {
   }

   @Bundle(tag = "enum", prefix = "RemoteControl")
   public interface TranslationStartAssistModePositionEnum extends EnumProperties<StartAssistModePositionEnum> {
   }

   @Bundle(tag = "enum", prefix = "ConfigurationDetailsI18n")
   public interface TranslationTimeFormatEnum extends EnumProperties<TimeFormatEnum> {
   }

   @Bundle(tag = "enum", prefix = "ConfigurationDetailsI18n")
   public interface TranslationUnitEnum extends EnumProperties<UnitEnum> {
   }
}
