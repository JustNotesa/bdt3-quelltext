package com.bosch.ebike.diagnostic.bdp.ui.data;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.ProductionContainerData;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.style.BdFormatter;
import com.bosch.ebike.diagnostic.base.ui.style.LanguageWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.details.BdDetail;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SystemLanguageStringConverter;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.unitconversions.MilliMeterInchUnitSystemWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ConfigurationDetails;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.AbsBuiltIn;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.AbsCalibration;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.ArticleNumber;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.AssistModesConfigurableIbd;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.BikeCategory;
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
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.LightConfigurableIbd;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.LightPower;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.LightStatus;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.LowPowerPortConfigurableIbd;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.LowPowerPortStatus;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.MaxGearRatio;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.MaxSpeed;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.MaxSpeedId;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.MultiPurposePortConfigurableIbd;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.MultiPurposePortStatus;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.Name;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.NumberOfBleDevices;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.ProductLine;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.ProductLineId;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.ProductionSite;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.RangeExtenderReadiness;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.RearWheelCircumferenceOem;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.ReleaseSet;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.SecondSpeedSource;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.SpeedSource;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.TimeFormat;
import com.google.common.base.Strings;
import com.google.inject.Inject;
import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.ReadOnlyObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.value.ObservableValue;
import org.jetbrains.annotations.NotNull;

public class ConfigurationDetailsI18n extends BikeDataI18nValidated<ConfigurationDetails> {
   private final MilliMeterInchUnitSystemWrapper unitSystem;
   private final ObjectProperty<ProductionContainerData> productionContainerData = new SimpleObjectProperty<>();

   public MilliMeterInchUnitSystemWrapper getUnitSystem() {
      return this.unitSystem;
   }

   public ProductionContainerData getProductionContainerData() {
      return this.productionContainerData.get();
   }

   public void setProductionContainerData(ProductionContainerData productionContainerData) {
      this.productionContainerData.set(productionContainerData);
   }

   @Inject
   public ConfigurationDetailsI18n(
      LanguageWrapper language, BdPropertiesFactory propertiesFactory, MilliMeterInchUnitSystemWrapper unitSystem, BdFormatter formatter
   ) {
      super(language, propertiesFactory, formatter);
      this.unitSystem = unitSystem;
      this.bindExtractorsToDetails();
      ListenerHandle.createReadableFor(this.productionContainerData, this::updateBindingsFromState).subscribe();
      ListenerHandle.createFor(this.data(), ConfigurationDetails::productApplicationIdProperty, this::updateBindingsFromState);
   }

   @Override
   protected boolean hasMultiPurposePort() {
      ConfigurationDetails data = this.getData();
      return data == null
         ? false
         : data.getProduct(this.getProductionContainerData())
            .map(product -> mppDriveUnitApplicationRegex.matcher(product.getProductCode()).matches())
            .orElse(false);
   }

   protected <T> void bind(
      Detail<T> key,
      BiFunction<ConfigurationDetails, ProductionContainerData, ObservableValue<T>> chainedObservableSupplier,
      Function<T, StringBinding> translator
   ) {
      this.bindValueProperty(key, chainedObservableSupplier, translator);
      this.bindErroneousProperty(key, chainedObservableSupplier);
   }

   protected <T> void bindValueProperty(
      Detail<T> key,
      BiFunction<ConfigurationDetails, ProductionContainerData, ObservableValue<T>> chainedObservableSupplier,
      Function<T, StringBinding> translator
   ) {
      Runnable updateDetail = () -> {
         BdDetail<T> detail = this.getDetail(key);
         ConfigurationDetails pojo = this.data().get();
         if (pojo == null) {
            detail.valueProperty().unbind();
            detail.valueProperty().set(null);
            detail.displayValueProperty().unbind();
            detail.displayValueProperty().set(this.getTranslation().defaultValue().get());
         } else {
            ObservableValue<T> observable = chainedObservableSupplier.apply(pojo, this.productionContainerData.get());
            detail.valueProperty().bind(observable);
            ListenerHandle.<T>createReadableFor(observable, value -> detail.displayValueProperty().bind(translator.apply(value)))
               .readAndSubscribe()
               .unsubscribeOnChangeOf(Bindings.createObjectBinding(() -> {
                  this.data().get();
                  this.productionContainerData.get();
                  return (T)(new Object());
               }, this.data(), this.productionContainerData));
         }
      };
      updateDetail.run();
      ListenerHandle.createReadableFor(this.productionContainerData, updateDetail).subscribe();
      ListenerHandle.createReadableFor(this.data(), updateDetail).subscribe();
   }

   protected <T> void bindErroneousProperty(
      Detail<T> key, BiFunction<ConfigurationDetails, ProductionContainerData, ObservableValue<T>> chainedObservableSupplier
   ) {
      Runnable updateErroneous = () -> {
         BdDetail<T> detail = this.getDetail(key);
         detail.erroneousProperty().unbind();
         ConfigurationDetails pojo = this.data().get();
         if (null != pojo) {
            ObservableValue<T> observable = chainedObservableSupplier.apply(pojo, this.getProductionContainerData());
            ReadOnlyObjectProperty<Boolean> validityProperty = pojo.validityProperty(observable);
            detail.erroneousProperty().bind(Bindings.createBooleanBinding(() -> {
               Boolean validity = validityProperty.get();
               boolean valid = null == validity || validity;
               return !valid;
            }, validityProperty));
         } else {
            detail.erroneousProperty().set(false);
         }
      };
      updateErroneous.run();
      ListenerHandle.createReadableFor(this.productionContainerData, updateErroneous).subscribe();
      ListenerHandle.createReadableFor(this.data(), updateErroneous).subscribe();
   }

   protected void bindExtractorsToDetails() {
      SystemLanguageStringConverter converter = new SystemLanguageStringConverter();
      this.bind(AbsBuiltIn.INSTANCE, ConfigurationDetails::absBuiltInProperty, this.translateAbsBuiltInProperty());
      this.bind(AbsCalibration.INSTANCE, ConfigurationDetails::absCalibrationProperty, this::translateAbsCalibrationType);
      this.bind(ArticleNumber.INSTANCE, ConfigurationDetails::articleNumbersProperty);
      this.getDetail(ArticleNumber.INSTANCE).setValueMaxLines(1);
      this.getDetail(ArticleNumber.INSTANCE).setPreferNoEllipsisProperty(false);
      this.bind(AssistModesConfigurableIbd.INSTANCE, ConfigurationDetails::assistModesConfigurableIbdProperty);
      this.bind(BikeCategory.INSTANCE, ConfigurationDetails::bikeCategoryProperty);
      this.bind(Brand.INSTANCE, ConfigurationDetails::brandNameProperty, this::translate);
      this.bind(
         DisplayLanguage.INSTANCE,
         configurationDetails -> Bindings.createStringBinding(
            () -> this.translate(converter.fromString(configurationDetails.displayLanguageProperty().get())).get(),
            configurationDetails.displayLanguageProperty(),
            this.language.selectedLanguageProperty()
         )
      );
      this.bind(FrontBrakeDiscCalliper.INSTANCE, ConfigurationDetails::frontBrakeDiscCalliperProperty, this::translateAbsFrontBrakeDiscCaliper);
      this.bind(FrontBrakeDiscDiameter.INSTANCE, ConfigurationDetails::frontBrakeDiscDiameterProperty, this.translateFrontBrakeDiscDiameter());
      this.bind(FrontWheelCircumference.INSTANCE, ConfigurationDetails::frontWheelCircumferenceProperty, this.translateFrontWheelCircumference());
      this.bind(GearshiftType.INSTANCE, ConfigurationDetails::gearshiftTypeIdProperty, this.translateGearshiftType());
      this.bind(GearshiftTypeId.INSTANCE, ConfigurationDetails::gearshiftTypeIdProperty);
      this.bind(HighPowerPortConfigurableIbd.INSTANCE, ConfigurationDetails::highPowerPortConfigurableIbdProperty);
      this.bind(HighPowerPortStatus.INSTANCE, ConfigurationDetails::highPowerPortStatusProperty);
      this.bind(LengthUnit.INSTANCE, ConfigurationDetails::lengthUnitProperty);
      this.bind(LightConfigurableIbd.INSTANCE, ConfigurationDetails::lightConfigurableIbdProperty);
      this.bind(LightPower.INSTANCE, ConfigurationDetails::lightPowerProperty);
      this.bind(LightStatus.INSTANCE, ConfigurationDetails::lightStatusProperty);
      this.bind(LowPowerPortConfigurableIbd.INSTANCE, ConfigurationDetails::lowPowerPortConfigurableIbdProperty);
      this.bind(LowPowerPortStatus.INSTANCE, ConfigurationDetails::lowPowerPortStatusProperty);
      this.bind(MultiPurposePortConfigurableIbd.INSTANCE, ConfigurationDetails::multiPurposePortConfigurableIbdProperty);
      this.bind(MultiPurposePortStatus.INSTANCE, ConfigurationDetails::multiPurposePortStatusProperty);
      this.bind(MaxGearRatio.INSTANCE, ConfigurationDetails::maxGearTransmissionRatioProperty, null, "#.##");
      this.bind(MaxSpeed.INSTANCE, ConfigurationDetails::maxSpeedIdProperty, this.translateMaxSpeed());
      this.bind(MaxSpeedId.INSTANCE, ConfigurationDetails::maxSpeedIdProperty);
      this.bind(Name.INSTANCE, ConfigurationDetails::nameProperty);
      this.bind(ProductLine.INSTANCE, ConfigurationDetails::productApplicationIdProperty, this.translateProductLine());
      this.bind(ProductLineId.INSTANCE, ConfigurationDetails::productApplicationIdProperty);
      this.bind(ProductionSite.INSTANCE, ConfigurationDetails::productionSiteProperty);
      this.bind(RearWheelCircumferenceOem.INSTANCE, ConfigurationDetails::rearWheelCircumferenceOemProperty, this.translateRearWheelCircumferenceOem());
      this.bind(ReleaseSet.INSTANCE, ConfigurationDetails::releaseSetProperty, this::translate);
      this.bind(SecondSpeedSource.INSTANCE, ConfigurationDetails::secondSpeedSourceProperty);
      this.bind(SpeedSource.INSTANCE, ConfigurationDetails::speedSourceProperty);
      this.bind(TimeFormat.INSTANCE, ConfigurationDetails::timeFormatProperty);
      this.bind(FullPath.INSTANCE, (config, container) -> Bindings.createStringBinding(() -> {
         Stream<String> segments;
         if (container == null) {
            segments = Stream.of(Objects.toString(config.getParentId(), ""), config.getFolder(), config.getName());
         } else {
            segments = Stream.of(container.getReleaseSetName(), config.getFolder(), config.getName());
         }

         return segments.filter(s -> !Strings.isNullOrEmpty(s)).collect(Collectors.joining("/"));
      }), this::translate);
      this.bind(ConnectModuleReadiness.INSTANCE, ConfigurationDetails::connectModuleReadinessProperty);
      this.bind(RangeExtenderReadiness.INSTANCE, ConfigurationDetails::rangeExtenderReadinessProperty, this::translateRangeExtenderReadiness);
      this.bind(NumberOfBleDevices.INSTANCE, ConfigurationDetails::numberOfBleDevicesProperty, null, "#.##");
   }

   @NotNull
   private Function<Double, StringBinding> translateRearWheelCircumferenceOem() {
      return id -> Bindings.createStringBinding(
         () -> {
            ConfigurationDetails d = this.getData();
            return d != null && d.rearWheelCircumferenceOemProperty().get() != null
               ? this.getUnitSystem().getMillimeterDoubleBinding(d.rearWheelCircumferenceOemProperty()).get()
               : this.getTranslation().defaultValue().get();
         },
         this.productionContainerData,
         this.data()
      );
   }

   @NotNull
   private Function<String, StringBinding> translateProductLine() {
      return id -> Bindings.createStringBinding(() -> {
         ConfigurationDetails data = this.getData();
         return data == null ? this.getTranslation().defaultValue().get() : data.getProductLine(this.getProductionContainerData()).orElse(id);
      }, this.productionContainerData, this.data());
   }

   @NotNull
   private Function<String, StringBinding> translateMaxSpeed() {
      return id -> Bindings.createStringBinding(() -> {
         ConfigurationDetails data = this.getData();
         return data == null ? this.getTranslation().defaultValue().get() : data.getSpeedRegionName(this.getProductionContainerData()).orElse(id);
      }, this.productionContainerData, this.data());
   }

   @NotNull
   private Function<String, StringBinding> translateGearshiftType() {
      return id -> Bindings.createStringBinding(() -> {
         ConfigurationDetails data = this.getData();
         return data == null ? this.getTranslation().defaultValue().get() : data.getGearshiftType(this.getProductionContainerData()).orElse(id);
      }, this.productionContainerData, this.data());
   }

   @NotNull
   private Function<Double, StringBinding> translateFrontWheelCircumference() {
      return id -> Bindings.createStringBinding(
         () -> {
            ConfigurationDetails d = this.getData();
            return d != null && d.frontWheelCircumferenceProperty().get() != null
               ? this.getUnitSystem().getMillimeterDoubleBinding(d.frontWheelCircumferenceProperty()).get()
               : this.getTranslation().defaultValue().get();
         },
         this.productionContainerData,
         this.data()
      );
   }

   @NotNull
   private Function<Integer, StringBinding> translateFrontBrakeDiscDiameter() {
      return id -> Bindings.createStringBinding(
         () -> {
            ConfigurationDetails d = this.getData();
            return d != null && d.frontBrakeDiscDiameterProperty().get() != null
               ? this.getUnitSystem().toMillimeterUserString(d.frontBrakeDiscDiameterProperty().get())
               : this.getTranslation().defaultValue().get();
         },
         this.productionContainerData,
         this.data()
      );
   }

   @NotNull
   private Function<Boolean, StringBinding> translateAbsBuiltInProperty() {
      return id -> Bindings.createStringBinding(
         () -> Boolean.TRUE.equals(id) ? this.getSharedProperties().yes().get() : this.getSharedProperties().no().get(),
         this.productionContainerData,
         this.data()
      );
   }
}
