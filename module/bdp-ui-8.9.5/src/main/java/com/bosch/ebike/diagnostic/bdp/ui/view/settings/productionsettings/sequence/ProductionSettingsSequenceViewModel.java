package com.bosch.ebike.diagnostic.bdp.ui.view.settings.productionsettings.sequence;

import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.dropdown.BdDropDownProperty;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.EnumProperties;
import com.bosch.ebike.diagnostic.base.ui.style.BdBackgroundType;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.step.ProductionStepProperty;
import com.bosch.ebike.diagnostic.bdp.ui.view.settings.SubSettingsViewModel;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.common.common.settings.data.BikeFlashAutomatism;
import com.bosch.ebike.diagnostic.common.common.settings.data.ProductionStepNecessity;
import java.util.Objects;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.BooleanBinding;
import javafx.beans.binding.StringBinding;
import javafx.collections.FXCollections;
import javax.inject.Inject;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ProductionSettingsSequenceViewModel extends SubSettingsViewModel {
   private static final Logger LOGGER = LoggerFactory.getLogger(ProductionSettingsSequenceViewModel.class);
   public static final String ORDER_SEPARATOR = ",";
   @Inject
   private BdPropertiesFactory propertiesFactory;
   @Inject
   private Settings settings;
   private ProductionSettingsSequenceTexts textProperties;
   private final BdDropDownProperty<ProductionStepProperty.ProductionStep> stepThreeDropDownProperty = new BdDropDownProperty<>();
   private final BdDropDownProperty<ProductionStepNecessity> stepThreeOptionDropDownProperty = new BdDropDownProperty<>();
   private final BdDropDownProperty<ProductionStepProperty.ProductionStep> stepFourDropDownProperty = new BdDropDownProperty<>();
   private final BdDropDownProperty<ProductionStepNecessity> stepFourOptionDropDownProperty = new BdDropDownProperty<>();
   private final BdDropDownProperty<BikeFlashAutomatism> transferToBikeOptionDropDownProperty = new BdDropDownProperty<>();
   private ProductionSettingsSequenceViewModel.ProductionStepProperties productionStepProperties;
   private ProductionSettingsSequenceViewModel.ProductionStepOptionProperties productionStepOptionProperties;
   private ProductionSettingsSequenceViewModel.BikeTransferOptionProperties bikeTransferOptionProperties;

   @Override
   public void init() {
      this.textProperties = this.propertiesFactory.createTextProperties(ProductionSettingsSequenceTexts.class);
      this.productionStepProperties = this.propertiesFactory.create(ProductionSettingsSequenceViewModel.ProductionStepProperties.class);
      this.productionStepOptionProperties = this.propertiesFactory.create(ProductionSettingsSequenceViewModel.ProductionStepOptionProperties.class);
      this.bikeTransferOptionProperties = this.propertiesFactory.create(ProductionSettingsSequenceViewModel.BikeTransferOptionProperties.class);
      this.initStepThree();
      this.initStepFour();
      this.initTransferOption();
      this.initValidation();
      this.setValuesFromSettings();
   }

   private void initStepThree() {
      this.stepThreeDropDownProperty.labelTextProperty().bind(this.textProperties.stepThree());
      this.stepThreeDropDownProperty.setBackgroundType(BdBackgroundType.SECONDARY);
      this.stepThreeDropDownProperty.setItemTranslator(this.productionStepProperties::translate);
      this.stepThreeDropDownProperty
         .itemsProperty()
         .set(FXCollections.observableArrayList(ProductionStepProperty.ProductionStep.BATTERY_LOCK_KEY, ProductionStepProperty.ProductionStep.NOTES));
      this.stepThreeDropDownProperty.valueProperty().addListener((observable, oldValue, newValue) -> this.validateSteps());
      this.stepThreeOptionDropDownProperty.labelTextProperty().bind(this.textProperties.element());
      this.stepThreeOptionDropDownProperty.setBackgroundType(BdBackgroundType.SECONDARY);
      this.stepThreeOptionDropDownProperty.setItemTranslator(this.productionStepOptionProperties::translate);
      this.stepThreeOptionDropDownProperty.itemsProperty().setValue(FXCollections.observableArrayList(ProductionStepNecessity.values()));
      this.stepThreeOptionDropDownProperty.valueProperty().addListener((observable, oldValue, newValue) -> this.validateTransferMode());
   }

   private void initStepFour() {
      this.stepFourDropDownProperty.labelTextProperty().bind(this.textProperties.stepFour());
      this.stepFourDropDownProperty.setBackgroundType(BdBackgroundType.SECONDARY);
      this.stepFourDropDownProperty.setItemTranslator(this.productionStepProperties::translate);
      this.stepFourDropDownProperty
         .itemsProperty()
         .set(FXCollections.observableArrayList(ProductionStepProperty.ProductionStep.BATTERY_LOCK_KEY, ProductionStepProperty.ProductionStep.NOTES));
      this.stepFourDropDownProperty.valueProperty().addListener((observable, oldValue, newValue) -> this.validateSteps());
      this.stepFourOptionDropDownProperty.labelTextProperty().bind(this.textProperties.element());
      this.stepFourOptionDropDownProperty.setBackgroundType(BdBackgroundType.SECONDARY);
      this.stepFourOptionDropDownProperty.setItemTranslator(this.productionStepOptionProperties::translate);
      this.stepFourOptionDropDownProperty.itemsProperty().setValue(FXCollections.observableArrayList(ProductionStepNecessity.values()));
      this.stepFourOptionDropDownProperty.valueProperty().addListener((observable, oldValue, newValue) -> this.validateTransferMode());
   }

   private void initTransferOption() {
      this.transferToBikeOptionDropDownProperty.labelTextProperty().bind(this.textProperties.execution());
      this.transferToBikeOptionDropDownProperty.setBackgroundType(BdBackgroundType.SECONDARY);
      this.transferToBikeOptionDropDownProperty.setItemTranslator(this.bikeTransferOptionProperties::translate);
      this.transferToBikeOptionDropDownProperty.itemsProperty().setValue(FXCollections.observableArrayList(BikeFlashAutomatism.values()));
      this.transferToBikeOptionDropDownProperty.valueProperty().addListener((observable, oldValue, newValue) -> this.validateTransferMode());
   }

   private void initValidation() {
      BooleanBinding transferModeInvalidProperty = Bindings.createBooleanBinding(
         () -> this.transferToBikeOptionDropDownProperty.getErrorContent() != null, this.transferToBikeOptionDropDownProperty.errorContentProperty()
      );
      BooleanBinding stepOrderInvalidProperty = Bindings.createBooleanBinding(
         () -> this.stepThreeDropDownProperty.valueProperty().get() == this.stepFourDropDownProperty.valueProperty().get(),
         this.stepThreeDropDownProperty.valueProperty(),
         this.stepFourDropDownProperty.valueProperty()
      );
      this.hasInvalidValuesProperty().bind(transferModeInvalidProperty.or(stepOrderInvalidProperty));
   }

   private void validateTransferMode() {
      BikeFlashAutomatism transferMode = this.transferToBikeOptionDropDownProperty.valueProperty().get();
      if (transferMode != BikeFlashAutomatism.AUTOMATIC
         || this.stepThreeOptionDropDownProperty.valueProperty().get() != ProductionStepNecessity.OPTIONAL
            && this.stepFourOptionDropDownProperty.valueProperty().get() != ProductionStepNecessity.OPTIONAL) {
         this.transferToBikeOptionDropDownProperty.setErrorContent(null);
      } else {
         this.transferToBikeOptionDropDownProperty.setErrorContent(new BdText(this.textProperties.tooltipAutomaticTransferNotPossible().get()));
      }
   }

   private void validateSteps() {
      if (this.stepThreeDropDownProperty.valueProperty().get() == this.stepFourDropDownProperty.valueProperty().get()) {
         this.stepThreeDropDownProperty.setErrorContent(new BdText(this.textProperties.tooltipDuplicateStepsSelected().get()));
         this.stepFourDropDownProperty.setErrorContent(new BdText(this.textProperties.tooltipDuplicateStepsSelected().get()));
      } else {
         this.stepThreeDropDownProperty.setErrorContent(null);
         this.stepFourDropDownProperty.setErrorContent(null);
      }
   }

   public StringBinding headingTextProperty() {
      return this.textProperties.productionSteps();
   }

   public StringBinding transferToBikeTextProperty() {
      return this.textProperties.transferToBike();
   }

   public BdDropDownProperty<ProductionStepProperty.ProductionStep> stepThreeDropDownProperty() {
      return this.stepThreeDropDownProperty;
   }

   public BdDropDownProperty<ProductionStepNecessity> stepThreeOptionDropDownProperty() {
      return this.stepThreeOptionDropDownProperty;
   }

   public BdDropDownProperty<ProductionStepProperty.ProductionStep> stepFourDropDownProperty() {
      return this.stepFourDropDownProperty;
   }

   public BdDropDownProperty<ProductionStepNecessity> stepFourOptionDropDownProperty() {
      return this.stepFourOptionDropDownProperty;
   }

   public BdDropDownProperty<BikeFlashAutomatism> transferToBikeOptionDropDownProperty() {
      return this.transferToBikeOptionDropDownProperty;
   }

   @Override
   public void onCancel() {
      this.setValuesFromSettings();
   }

   @Override
   public void onSave() {
      LOGGER.debug("Saving settings for production sequence...");
      ProductionStepNecessity batteryLockKeyOption = this.getBatteryLockKeyStepOption();
      ProductionStepNecessity notesOption = this.getNotesStepOption();
      BikeFlashAutomatism transferToBikeOption = this.transferToBikeOptionDropDownProperty.valueProperty().get();
      String order;
      if (this.stepThreeDropDownProperty.valueProperty().get() != null && this.stepFourDropDownProperty.valueProperty().get() != null) {
         order = this.stepThreeDropDownProperty.valueProperty().get().name() + "," + this.stepFourDropDownProperty.valueProperty().get().name();
      } else {
         order = ProductionStepProperty.ProductionStep.BATTERY_LOCK_KEY.name() + "," + ProductionStepProperty.ProductionStep.NOTES.name();
      }

      this.settings.put(Setting.ProductionStepOrder, order);
      this.settings.put(Setting.ProductionBatteryLockNumberElement, batteryLockKeyOption);
      this.settings.put(Setting.ProductionNotesElement, notesOption);
      this.settings.put(Setting.ProductionTransferToBike, transferToBikeOption);
   }

   private void setValuesFromSettings() {
      LOGGER.debug("Initializing production settings from registry...");
      this.setOrderFromSettings();
      this.setBatteryLockKeyStepOptionFromSettings();
      this.setNotesStepOptionFromSettings();
      this.setTransferToBikeOptionFromSettings();
   }

   private void setTransferToBikeOptionFromSettings() {
      BikeFlashAutomatism transferToBikeOption = this.settings.get(Setting.ProductionTransferToBike);
      this.transferToBikeOptionDropDownProperty.valueProperty().set(Objects.requireNonNullElse(transferToBikeOption, BikeFlashAutomatism.MANUALLY));
   }

   private void setOrderFromSettings() {
      ProductionStepProperty.ProductionStep step3 = null;
      ProductionStepProperty.ProductionStep step4 = null;
      String orderString = this.settings.get(Setting.ProductionStepOrder);
      if (!StringUtils.isEmpty(orderString)) {
         String[] order = orderString.split(",");
         if (order.length == 2) {
            step3 = ProductionStepProperty.ProductionStep.valueOf(order[0]);
            step4 = ProductionStepProperty.ProductionStep.valueOf(order[1]);
         }
      }

      this.stepThreeDropDownProperty.valueProperty().set(Objects.requireNonNullElse(step3, ProductionStepProperty.ProductionStep.BATTERY_LOCK_KEY));
      this.stepFourDropDownProperty.valueProperty().set(Objects.requireNonNullElse(step4, ProductionStepProperty.ProductionStep.NOTES));
   }

   private ProductionStepNecessity getBatteryLockKeyStepOption() {
      if (this.stepThreeDropDownProperty.valueProperty().get() == ProductionStepProperty.ProductionStep.BATTERY_LOCK_KEY) {
         return this.stepThreeOptionDropDownProperty.valueProperty().get();
      }

      if (this.stepFourDropDownProperty.valueProperty().get() == ProductionStepProperty.ProductionStep.BATTERY_LOCK_KEY) {
         return this.stepFourOptionDropDownProperty.valueProperty().get();
      }

      LOGGER.warn("Battery lock key step step not set - setting battery lock key option to optional as fallback.");
      return ProductionStepNecessity.OPTIONAL;
   }

   private void setBatteryLockKeyStepOptionFromSettings() {
      ProductionStepNecessity option = this.settings.get(Setting.ProductionBatteryLockNumberElement);
      if (this.stepThreeDropDownProperty.valueProperty().get() == ProductionStepProperty.ProductionStep.BATTERY_LOCK_KEY) {
         this.stepThreeOptionDropDownProperty.valueProperty().set(Objects.requireNonNullElse(option, ProductionStepNecessity.OPTIONAL));
      }

      if (this.stepFourDropDownProperty.valueProperty().get() == ProductionStepProperty.ProductionStep.BATTERY_LOCK_KEY) {
         this.stepFourOptionDropDownProperty.valueProperty().set(Objects.requireNonNullElse(option, ProductionStepNecessity.OPTIONAL));
      }
   }

   private ProductionStepNecessity getNotesStepOption() {
      if (this.stepThreeDropDownProperty.valueProperty().get() == ProductionStepProperty.ProductionStep.NOTES) {
         return this.stepThreeOptionDropDownProperty.valueProperty().get();
      }

      if (this.stepFourDropDownProperty.valueProperty().get() == ProductionStepProperty.ProductionStep.NOTES) {
         return this.stepFourOptionDropDownProperty.valueProperty().get();
      }

      LOGGER.warn("Notes step not set - setting notes option to optional as fallback.");
      return ProductionStepNecessity.OPTIONAL;
   }

   private void setNotesStepOptionFromSettings() {
      ProductionStepNecessity option = this.settings.get(Setting.ProductionNotesElement);
      if (this.stepThreeDropDownProperty.valueProperty().get() == ProductionStepProperty.ProductionStep.NOTES) {
         this.stepThreeOptionDropDownProperty.valueProperty().set(Objects.requireNonNullElse(option, ProductionStepNecessity.OPTIONAL));
      }

      if (this.stepFourDropDownProperty.valueProperty().get() == ProductionStepProperty.ProductionStep.NOTES) {
         this.stepFourOptionDropDownProperty.valueProperty().set(Objects.requireNonNullElse(option, ProductionStepNecessity.OPTIONAL));
      }
   }

   @Bundle(tag = "enum", prefix = "ProductionSettingsSequenceReordablePanel")
   interface BikeTransferOptionProperties extends EnumProperties<BikeFlashAutomatism> {
   }

   @Bundle(tag = "enum", prefix = "ProductionSettingsSequenceReordablePanel")
   interface ProductionStepOptionProperties extends EnumProperties<ProductionStepNecessity> {
   }

   @Bundle(tag = "enum", prefix = "Production")
   interface ProductionStepProperties extends EnumProperties<ProductionStepProperty.ProductionStep> {
   }
}
