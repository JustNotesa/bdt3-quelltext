package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.oem;

import com.bosch.ebike.bes3.messagebus.SpeedSourceConfigurationEnumType.SpeedSourceConfigurationEnum;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.MultiPurposePortStatus;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ConfigurationData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.Product;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.util.BindingUtils;
import com.bosch.ebike.diagnostic.bdp.ui.data.ConfigurationDetailsI18n;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ConfigurationDetails;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.base.BaseController;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.driveunit.DriveUnitTileViewModel;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.regex.Pattern;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.BooleanBinding;
import javafx.beans.binding.BooleanExpression;
import javafx.beans.binding.StringExpression;
import javafx.beans.property.ListProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleListProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class DriveUnitSpeedSourcesController extends ConfigurationDetailsController {
   @Inject
   protected BdPropertiesFactory propertiesFactory;
   @Inject
   protected ConfigurationDetailsI18n configurationDetailsI18n;
   protected final DriveUnitTileViewModel model;
   protected static final Pattern sPedelecPattern = Pattern.compile("BDU3.8.");
   private final ListProperty<SpeedSourceConfigurationEnum> ss1AllowedValues = new SimpleListProperty<>(FXCollections.observableArrayList());
   private final ListProperty<SpeedSourceConfigurationEnum> ss2AllowedValues = new SimpleListProperty<>(FXCollections.observableArrayList());
   private SpeedSourceConfigurationEnum lastSelectedNonNullSpeedSource = null;
   private String lastSelectedProductCode = null;

   @Inject
   protected DriveUnitSpeedSourcesController(@Assisted DriveUnitTileViewModel model) {
      this.model = model;
   }

   @Override
   public void initBindings() {
      super.initBindings();
      this.bindFirstSpeedSource();
      this.bindSecondSpeedSource();
      this.createListenersForSpeedSourcesEnabled();
      this.bindIsValid();
   }

   @Override
   protected List<BaseController<ConfigurationDetails, ConfigurationDetailsWrapper>> getChildren() {
      return List.of();
   }

   public DriveUnitTileViewModel getModel() {
      return this.model;
   }

   private void bindIsValid() {
      ObjectProperty<SpeedSourceConfigurationEnum> ss1Value = this.getWrapper().speedSourceProperty();
      ObjectProperty<SpeedSourceConfigurationEnum> ss2Value = this.getWrapper().secondSpeedSourceProperty();
      BooleanBinding ss2Enabled = this.getModel().secondSpeedSensorDropDownProperty().disabledProperty().not();
      BooleanBinding speedSourcesAreDifferent = BindingUtils.createWhenThenBinding(ss2Enabled, ss1Value.isNotEqualTo(ss2Value));
      LinkedHashMap<BooleanExpression, StringExpression> ss1ChecksAndMessages = new LinkedHashMap<>();
      ss1ChecksAndMessages.put(
         ss1Value.isNotNull().and(ss1Value.isNotEqualTo(SpeedSourceConfigurationEnum.SPEED_SOURCE_NOT_CONFIGURED)),
         this.getModel().getTextProperties().mustNotBeEmpty()
      );
      ss1ChecksAndMessages.put(
         Bindings.createBooleanBinding(() -> this.ss1AllowedValues.contains(ss1Value.getValue()), this.ss1AllowedValues, ss1Value),
         this.model.getTextProperties().speedSourceInvalid()
      );
      ss1ChecksAndMessages.put(speedSourcesAreDifferent, this.getModel().getTextProperties().speedSourcesMustBeDifferent());
      BooleanExpression firstSpeedSourceValidation = this.addInvalidInputListener(this.getModel().speedSensorDropDownProperty(), ss1ChecksAndMessages);
      LinkedHashMap<BooleanExpression, StringExpression> ss2ChecksAndMessages = new LinkedHashMap<>();
      ss2ChecksAndMessages.put(BindingUtils.createWhenThenBinding(ss2Enabled, ss2Value.isNotNull()), this.getModel().getTextProperties().mustNotBeEmpty());
      ss2ChecksAndMessages.put(
         BindingUtils.createWhenThenBinding(
            ss2Enabled, Bindings.createBooleanBinding(() -> this.ss2AllowedValues.contains(ss2Value.getValue()), this.ss2AllowedValues, ss2Value)
         ),
         this.model.getTextProperties().speedSourceInvalid()
      );
      ss2ChecksAndMessages.put(speedSourcesAreDifferent, this.getModel().getTextProperties().speedSourcesMustBeDifferent());
      BooleanExpression secondSpeedSourceValidation = this.addInvalidInputListener(this.getModel().secondSpeedSensorDropDownProperty(), ss2ChecksAndMessages);
      this.selfIsValid.bind(BindingUtils.createAndBinding(List.of(firstSpeedSourceValidation, secondSpeedSourceValidation, speedSourcesAreDifferent)));
   }

   private void bindFirstSpeedSource() {
      this.model.speedSensorDropDownProperty().automaticallyAddUnknownValuesProperty().set(true);
      ObservableList<SpeedSourceConfigurationEnum> values = FXCollections.observableArrayList(SpeedSourceConfigurationEnum.values());
      values.remove(SpeedSourceConfigurationEnum.UNRECOGNIZED);
      values.remove(SpeedSourceConfigurationEnum.SPEED_SOURCE_NOT_CONFIGURED);
      values.remove(SpeedSourceConfigurationEnum.ABS_FRONT);
      values.remove(SpeedSourceConfigurationEnum.CADENCE);
      this.model.speedSensorDropDownProperty().itemsProperty().set(values);
      this.model.speedSensorDropDownProperty().setItemTranslator(this.configurationDetailsI18n::translate);
      this.model.speedSensorDropDownProperty().valueProperty().bindBidirectional(this.getWrapper().speedSourceProperty());
   }

   private void setInitialSecondSpeedSourceValues() {
      ObservableList<SpeedSourceConfigurationEnum> values = FXCollections.observableArrayList(SpeedSourceConfigurationEnum.values());
      values.remove(SpeedSourceConfigurationEnum.UNRECOGNIZED);
      values.remove(SpeedSourceConfigurationEnum.ABS_FRONT);
      values.remove(SpeedSourceConfigurationEnum.CADENCE);
      this.model.secondSpeedSensorDropDownProperty().itemsProperty().set(values);
   }

   private void bindSecondSpeedSource() {
      this.model.secondSpeedSensorDropDownProperty().automaticallyAddUnknownValuesProperty().set(true);
      this.setInitialSecondSpeedSourceValues();
      this.model.secondSpeedSensorDropDownProperty().setItemTranslator(this.configurationDetailsI18n::translateSecondSpeedSource);
      this.model.secondSpeedSensorDropDownProperty().valueProperty().bindBidirectional(this.getWrapper().secondSpeedSourceProperty());
   }

   private void createListenersForSpeedSourcesEnabled() {
      this.getWrapper()
         .getModelWrapper()
         .modelProperty()
         .addListener((observable, oldValue, newValue) -> this.evaluateSecondSpeedSourceEnabledForProductCode(false));
      this.productionContainerProperty().addListener((observable, oldValue, newValue) -> this.evaluateSecondSpeedSourceEnabledForProductCode(false));
      this.getWrapper()
         .productApplicationIdProperty()
         .addListener((observable, oldValue, newValue) -> this.evaluateSecondSpeedSourceEnabledForProductCode(true));
      this.getWrapper().absBuiltInProperty().addListener((observable, oldValue, newValue) -> this.evaluateSpeedSourceItems());
      this.getWrapper().multiPurposePortStatusProperty().addListener((obs, ov, nv) -> this.evaluateSpeedSourceItems());
      this.hasMultiPurposePortProperty().addListener((obs, ov, nv) -> this.evaluateSpeedSourceItems());
      this.evaluateSecondSpeedSourceEnabledForProductCode(false);
      this.evaluateSpeedSourceItems();
   }

   private void rememberLastValidSecondSpeedSource() {
      SpeedSourceConfigurationEnum currentValue = this.getWrapper().secondSpeedSourceProperty().getValue();
      if (currentValue != null) {
         this.lastSelectedNonNullSpeedSource = currentValue;
      }
   }

   private void clearLastValidSecondSpeedSource() {
      this.lastSelectedNonNullSpeedSource = null;
   }

   private void evaluateSecondSpeedSourceEnabledForProductCode(boolean productLineChanged) {
      this.rememberLastValidSecondSpeedSource();
      Product product = ConfigurationData.getProduct(this.getProductionContainer(), this.getWrapper().getProductApplicationId()).orElse(null);
      String productCode = product == null ? null : product.getProductCode();
      if (productCode != null) {
         if (sPedelecPattern.matcher(productCode).matches()) {
            this.model.secondSpeedSensorDropDownProperty().disableProperty().setValue(false);
            if (productLineChanged && !productCode.equals(this.lastSelectedProductCode)) {
               this.clearLastValidSecondSpeedSource();
               this.model.secondSpeedSensorDropDownProperty().valueProperty().setValue(null);
            }

            if (productLineChanged && productCode.equals(this.lastSelectedProductCode)) {
               this.model.secondSpeedSensorDropDownProperty().valueProperty().setValue(this.lastSelectedNonNullSpeedSource);
            }
         } else {
            this.model.secondSpeedSensorDropDownProperty().disableProperty().setValue(true);
            this.model.secondSpeedSensorDropDownProperty().valueProperty().setValue(SpeedSourceConfigurationEnum.SPEED_SOURCE_NOT_CONFIGURED);
         }

         this.lastSelectedProductCode = productCode;
      } else {
         this.model.secondSpeedSensorDropDownProperty().disableProperty().setValue(true);
      }
   }

   private void evaluateSpeedSourceItems() {
      boolean absIntegrated = this.getWrapper().isAbsBuiltIn();
      boolean mppIsThirdParty = this.getWrapper().getMultiPurposePortStatus() == MultiPurposePortStatus.THIRD_PARTY && this.hasMultiPurposePort();
      ObservableList<SpeedSourceConfigurationEnum> ss1Items = this.getModel().speedSensorDropDownProperty().itemsProperty().get();
      ObservableList<SpeedSourceConfigurationEnum> ss2Items = this.getModel().secondSpeedSensorDropDownProperty().itemsProperty().get();
      SpeedSourceConfigurationEnum ss1Value = this.getModel().speedSensorDropDownProperty().valueProperty().get();
      SpeedSourceConfigurationEnum ss2Value = this.getModel().secondSpeedSensorDropDownProperty().valueProperty().get();
      List<SpeedSourceConfigurationEnum> ss1NewItems;
      List<SpeedSourceConfigurationEnum> ss2NewItems;
      if (absIntegrated) {
         if (mppIsThirdParty) {
            ss1NewItems = List.of(SpeedSourceConfigurationEnum.RIM_MAGNET, SpeedSourceConfigurationEnum.ABS_REAR);
            ss2NewItems = List.of(
               SpeedSourceConfigurationEnum.SPEED_SOURCE_NOT_CONFIGURED, SpeedSourceConfigurationEnum.RIM_MAGNET, SpeedSourceConfigurationEnum.ABS_REAR
            );
         } else {
            ss1NewItems = List.of(SpeedSourceConfigurationEnum.RIM_MAGNET, SpeedSourceConfigurationEnum.REED, SpeedSourceConfigurationEnum.ABS_REAR);
            ss2NewItems = List.of(
               SpeedSourceConfigurationEnum.SPEED_SOURCE_NOT_CONFIGURED,
               SpeedSourceConfigurationEnum.RIM_MAGNET,
               SpeedSourceConfigurationEnum.REED,
               SpeedSourceConfigurationEnum.ABS_REAR
            );
         }
      } else if (mppIsThirdParty) {
         ss1NewItems = List.of(SpeedSourceConfigurationEnum.RIM_MAGNET);
         ss2NewItems = List.of(SpeedSourceConfigurationEnum.SPEED_SOURCE_NOT_CONFIGURED, SpeedSourceConfigurationEnum.RIM_MAGNET);
      } else {
         ss1NewItems = List.of(SpeedSourceConfigurationEnum.RIM_MAGNET, SpeedSourceConfigurationEnum.REED);
         ss2NewItems = List.of(
            SpeedSourceConfigurationEnum.SPEED_SOURCE_NOT_CONFIGURED, SpeedSourceConfigurationEnum.RIM_MAGNET, SpeedSourceConfigurationEnum.REED
         );
      }

      this.ss1AllowedValues.setAll(ss1NewItems);
      this.ss2AllowedValues.setAll(ss2NewItems);
      synchronizeListContent(ss1Items, ss1NewItems);
      synchronizeListContent(ss2Items, ss2NewItems);
      this.clearInvalidSpeedSources(ss1Value, ss2Value);
      if (ss2Value == null) {
         this.getModel().secondSpeedSensorDropDownProperty().valueProperty().set(ss2Value);
      }
   }

   private void clearInvalidSpeedSources(SpeedSourceConfigurationEnum ss1Value, SpeedSourceConfigurationEnum ss2Value) {
      if (!this.getModel().speedSensorDropDownProperty().itemsProperty().get().contains(ss1Value)) {
         this.getModel().speedSensorDropDownProperty().valueProperty().set(null);
      }

      if (!this.getModel().secondSpeedSensorDropDownProperty().itemsProperty().get().contains(ss2Value)) {
         this.getModel().secondSpeedSensorDropDownProperty().valueProperty().set(null);
      }
   }

   public interface Factory {
      DriveUnitSpeedSourcesController get(DriveUnitTileViewModel model);
   }
}
