package com.bosch.ebike.diagnostic.bdp.ui.data.configuration;

import com.bosch.ebike.bes3.messagebus.BikeCategoryEnumType.BikeCategoryEnum;
import com.bosch.ebike.bes3.messagebus.BikeLightConfigurationEnumType.BikeLightConfigurationEnum;
import com.bosch.ebike.bes3.messagebus.SpeedSourceConfigurationEnumType.SpeedSourceConfigurationEnum;
import com.bosch.ebike.bes3.messagebus.TimeFormatEnumType.TimeFormatEnum;
import com.bosch.ebike.bes3.messagebus.UnitEnumType.UnitEnum;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.EConnectModuleReadiness;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.MultiPurposePortStatus;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.Configuration.PowerPortStatus;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.HasDirty;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ConfigurationData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ItemNumber;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.Gear;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.Product;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.ProductionContainerData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.SpeedRegion;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.bdp.ui.contract.configuration.HasValidity;
import com.bosch.ebike.diagnostic.common.bus.DataPoint;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.ReadOnlyObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableSet;
import org.jetbrains.annotations.Nullable;

public class ConfigurationDetails extends ConfigurationData implements HasDirty, HasValidity {
   protected Map<String, ObjectProperty<?>> propertyMap = new HashMap<>();
   protected ObservableSet<ItemNumber> itemNumberObservableSet = FXCollections.observableSet();
   private boolean isDirty;
   private final ObjectProperty<Long> parentIdProperty = new SimpleObjectProperty<>();
   private final ObjectProperty<Boolean> validityProperty = new SimpleObjectProperty<>(true);
   final Map<ObservableValue<?>, ObjectProperty<Boolean>> validityMap = new HashMap<>();
   final AtomicInteger nrOfRelevantButInvalidFields = new AtomicInteger(0);

   public ConfigurationDetails() {
      this.mustBeSet(this.getProperty(this.getAccessorBase().getDataPoints().getProductApplicationId()));
      this.mustBeSet(this.getProperty(this.getAccessorBase().getDataPoints().getGearshiftTypeId()));
   }

   public ConfigurationDetails(ConfigurationData other) {
      this(other, false);
   }

   public ConfigurationDetails(ConfigurationData other, boolean isDirty) {
      super(other);
      this.mustBeSet(this.getProperty(this.getAccessorBase().getDataPoints().getProductApplicationId()));
      this.mustBeSet(this.getProperty(this.getAccessorBase().getDataPoints().getGearshiftTypeId()));
      this.isDirty = isDirty;
      this.dataMap.forEach((s, o) -> {
         ObjectProperty p = this.propertyMap.get(s);
         if (p != null) {
            p.setValue(o);
         }
      });
      Set<ItemNumber> itemNumbers = other.getItemNumbers();
      if (itemNumbers != null) {
         this.itemNumberObservableSet.addAll(other.getItemNumbers());
      }
   }

   public static ConfigurationDetails lift(@Nullable ConfigurationData data) {
      return data == null ? null : new ConfigurationDetails(data);
   }

   protected <T> SimpleObjectProperty<T> createProperty(DataPoint<T> dp, T value) {
      SimpleObjectProperty<T> result = new SimpleObjectProperty<>(value);
      result.addListener((observable, oldValue, newValue) -> this.set(dp, (T)newValue));
      return result;
   }

   public <T> ObjectProperty<T> getProperty(DataPoint<T> dp) {
      return (ObjectProperty<T>)this.propertyMap.computeIfAbsent(this.getKey(dp), unused -> this.createProperty(dp, this.get(dp)));
   }

   @Override
   public <T> void set(DataPoint<T> dp, T value) {
      super.set(dp, value);
      this.makeDirty();
      this.getProperty(dp).setValue(value);
   }

   public ObjectProperty<Long> parentIdProperty() {
      return this.parentIdProperty;
   }

   public ObjectProperty<Boolean> absBuiltInProperty() {
      return this.getProperty(this.getAccessorBase().getDataPoints().getAbsBuiltIn());
   }

   public ObjectProperty<String> absCalibrationProperty() {
      return this.getProperty(this.getAccessorBase().getDataPoints().getAbsCalibration());
   }

   public ObjectProperty<String> articleNumbersProperty() {
      return new SimpleObjectProperty<>(this.itemNumberProperty().stream().map(ItemNumber::getValue).collect(Collectors.joining(", ")));
   }

   public ObjectProperty<BikeCategoryEnum> bikeCategoryProperty() {
      return this.getProperty(this.getAccessorBase().getDataPoints().getBikeCategory());
   }

   public Optional<String> getBrandName(ProductionContainerData productionContainer) {
      return productionContainer != null && productionContainer.getContainerBrandName() != null && !productionContainer.getContainerBrandName().isEmpty()
         ? Optional.of(productionContainer.getContainerBrandName())
         : Optional.empty();
   }

   public ObjectProperty<String> brandNameProperty(ProductionContainerData productionContainer) {
      Optional<String> brandName = this.getBrandName(productionContainer);
      return new SimpleObjectProperty<>(brandName.orElse(null));
   }

   public ObjectProperty<String> displayLanguageProperty() {
      return this.getProperty(this.getAccessorBase().getDataPoints().getDisplayLanguage());
   }

   public ObjectProperty<String> folderProperty() {
      return this.getProperty(ACCESSOR_FOLDER);
   }

   public ObjectProperty<String> frontBrakeDiscCalliperProperty() {
      return this.getProperty(this.getAccessorBase().getDataPoints().getFrontBrakeDiscCalliper());
   }

   public ObjectProperty<Integer> frontBrakeDiscDiameterProperty() {
      return this.getProperty(this.getAccessorBase().getDataPoints().getFrontBrakeDiscDiameter());
   }

   public ObjectProperty<Double> frontWheelCircumferenceProperty() {
      return this.getProperty(this.getAccessorBase().getDataPoints().getFrontWheelCircumference());
   }

   public Optional<String> getGearshiftType(ProductionContainerData productionContainer) {
      return this.getGearShift(productionContainer).map(Gear::getName);
   }

   public ObjectProperty<String> gearshiftTypeIdProperty() {
      return this.getProperty(this.getAccessorBase().getDataPoints().getGearshiftTypeId());
   }

   public ObjectProperty<PowerPortStatus> highPowerPortStatusProperty() {
      return this.getProperty(this.getAccessorBase().getDataPoints().getHighPowerPortStatus());
   }

   public ObjectProperty<Boolean> highPowerPortConfigurableIbdProperty() {
      return this.getProperty(this.getAccessorBase().getDataPoints().getHighPowerPortConfigurableIbd());
   }

   public ObjectProperty<PowerPortStatus> lowPowerPortStatusProperty() {
      return this.getProperty(this.getAccessorBase().getDataPoints().getLowPowerPortStatus());
   }

   public ObjectProperty<Boolean> lowPowerPortConfigurableIbdProperty() {
      return this.getProperty(this.getAccessorBase().getDataPoints().getLowPowerPortConfigurableIbd());
   }

   public ObjectProperty<MultiPurposePortStatus> multiPurposePortStatusProperty() {
      return this.getProperty(this.getAccessorBase().getDataPoints().getMultiPurposePortStatus());
   }

   public ObjectProperty<Boolean> multiPurposePortConfigurableIbdProperty() {
      return this.getProperty(this.getAccessorBase().getDataPoints().getMultiPurposePortConfigurableIbd());
   }

   public ObjectProperty<UnitEnum> lengthUnitProperty() {
      return this.getProperty(this.getAccessorBase().getDataPoints().getLengthUnit());
   }

   public ObjectProperty<Double> lightPowerProperty() {
      return this.getProperty(this.getAccessorBase().getDataPoints().getLightPower());
   }

   public ObjectProperty<BikeLightConfigurationEnum> lightStatusProperty() {
      return this.getProperty(this.getAccessorBase().getDataPoints().getLightStatus());
   }

   public ObjectProperty<Boolean> lightConfigurableIbdProperty() {
      return this.getProperty(this.getAccessorBase().getDataPoints().getLightConfigurableIbd());
   }

   public ObjectProperty<Double> maxGearTransmissionRatioProperty() {
      return this.getProperty(this.getAccessorBase().getDataPoints().getMaxGearTransmissionRatio());
   }

   public ObjectProperty<String> maxSpeedIdProperty() {
      return this.getProperty(this.getAccessorBase().getDataPoints().getRegioSpeedId());
   }

   public Optional<String> getSpeedRegionName(ProductionContainerData productionContainer) {
      return this.getSpeedRegion(productionContainer).map(SpeedRegion::getName);
   }

   public ObjectProperty<String> nameProperty() {
      return this.getProperty(this.getAccessorBase().getDataPoints().getName());
   }

   public ObjectProperty<String> productionSiteProperty() {
      return this.getProperty(this.getAccessorBase().getDataPoints().getProductionSite());
   }

   public Optional<String> getProductLine(ProductionContainerData productionContainer) {
      return this.getProduct(productionContainer).map(Product::getName);
   }

   public ObjectProperty<String> productApplicationIdProperty() {
      return this.getProperty(this.getAccessorBase().getDataPoints().getProductApplicationId());
   }

   public ObjectProperty<Double> rearWheelCircumferenceOemProperty() {
      return this.getProperty(this.getAccessorBase().getDataPoints().getRearWheelCircumferenceOem());
   }

   public Optional<String> getReleaseSet(ProductionContainerData productionContainer) {
      return productionContainer != null && productionContainer.getReleaseSetName() != null && !productionContainer.getReleaseSetName().isEmpty()
         ? Optional.of(productionContainer.getReleaseSetName())
         : Optional.empty();
   }

   public ObjectProperty<String> releaseSetProperty(ProductionContainerData productionContainer) {
      Optional<String> releaseSet = this.getReleaseSet(productionContainer);
      return new SimpleObjectProperty<>(releaseSet.orElse(null));
   }

   public ObjectProperty<Boolean> excludedFromProduction() {
      return this.getProperty(this.getAccessorBase().getDataPoints().getExcludedFromProduction());
   }

   public ObjectProperty<SpeedSourceConfigurationEnum> speedSourceProperty() {
      return this.getProperty(this.getAccessorBase().getDataPoints().getSpeedSource());
   }

   public ObjectProperty<SpeedSourceConfigurationEnum> secondSpeedSourceProperty() {
      return this.getProperty(this.getAccessorBase().getDataPoints().getSecondSpeedSource());
   }

   public ObjectProperty<TimeFormatEnum> timeFormatProperty() {
      return this.getProperty(this.getAccessorBase().getDataPoints().getTimeFormat());
   }

   public ObjectProperty<Boolean> assistModesConfigurableIbdProperty() {
      return this.getProperty(this.getAccessorBase().getDataPoints().getAssistModesConfigurableIbd());
   }

   public ObservableSet<ItemNumber> itemNumberProperty() {
      return this.itemNumberObservableSet;
   }

   public ObjectProperty<Integer> brakeHoseLengthFromCaliperProperty() {
      return this.getProperty(this.getAccessorBase().getDataPoints().getBrakeHoseLengthFromCaliper());
   }

   public ObjectProperty<Integer> brakeHoseLengthFromMasterCylinderProperty() {
      return this.getProperty(this.getAccessorBase().getDataPoints().getBrakeHoseLengthFromMasterCylinder());
   }

   public ObjectProperty<EConnectModuleReadiness> connectModuleReadinessProperty() {
      return this.getProperty(this.getAccessorBase().getDataPoints().getConnectModuleReadiness());
   }

   public ObjectProperty<Boolean> rangeExtenderReadinessProperty() {
      return this.getProperty(this.getAccessorBase().getDataPoints().getRangeExtenderReadiness());
   }

   public ObjectProperty<Boolean> connectBleDevicesProperty() {
      return this.getProperty(this.getAccessorBase().getDataPoints().getConnectBleDevices());
   }

   public ObjectProperty<Short> numberOfBleDevicesProperty() {
      return this.getProperty(this.getAccessorBase().getDataPoints().getNumberOfBleDevices());
   }

   @Override
   public void setItemNumbers(Set<ItemNumber> value) {
      if (value != null) {
         super.setItemNumbers(value);
         this.itemNumberObservableSet.retainAll(value);
         this.itemNumberObservableSet.addAll(value);
      }
   }

   @Override
   public ReadOnlyObjectProperty<Boolean> validityProperty(ObservableValue<?> field) {
      return this.getValidity(field);
   }

   public ReadOnlyObjectProperty<Boolean> validityProperty() {
      return this.validityProperty;
   }

   public boolean isValid(ObjectProperty<?> field) {
      return this.getValidity(field).get();
   }

   public Boolean isValid() {
      return this.validityProperty.get();
   }

   @Override
   public boolean isDirty() {
      return this.isDirty;
   }

   @Override
   public void setDirty(boolean isDirty) {
      this.isDirty = isDirty;
   }

   public void makeDirty() {
      this.setDirty(true);
   }

   public void makeClean() {
      this.setDirty(false);
   }

   ObjectProperty<Boolean> getValidity(ObservableValue<?> field) {
      ObjectProperty<Boolean> validity = this.validityMap.get(field);
      if (validity == null) {
         validity = new SimpleObjectProperty<>();
         validity.addListener((obs, prev, curr) -> {
            if (null != prev && !prev) {
               int currNrOfRelevantButInvalidFields = this.nrOfRelevantButInvalidFields.decrementAndGet();
               this.validityProperty.set(0 == currNrOfRelevantButInvalidFields);
            }

            if (null != curr && !curr) {
               int currNrOfRelevantButInvalidFields = this.nrOfRelevantButInvalidFields.incrementAndGet();
               this.validityProperty.set(0 == currNrOfRelevantButInvalidFields);
            }
         });
         this.validityMap.put(field, validity);
      }

      return validity;
   }

   void mustBeSet(ObjectProperty<?> objectProperty) {
      ListenerHandle.<Object>createReadableFor((ObservableValue<Object>)objectProperty, curr -> this.getValidity(objectProperty).set(null != curr))
         .readAndSubscribe();
   }
}
