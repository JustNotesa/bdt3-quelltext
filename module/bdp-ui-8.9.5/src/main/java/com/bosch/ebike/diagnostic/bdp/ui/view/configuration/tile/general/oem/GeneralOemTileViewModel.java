package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.general.oem;

import com.bosch.ebike.bes3.messagebus.BikeCategoryEnumType.BikeCategoryEnum;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.Brand;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationSet;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.CurrentRole;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ItemNumber;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.control.dropdown.BdDropDownProperty;
import com.bosch.ebike.diagnostic.base.ui.control.labeltext.BdLabelTextProperty;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.property.BdLabelProperty;
import com.bosch.ebike.diagnostic.base.ui.property.BdSwitchProperty;
import com.bosch.ebike.diagnostic.base.ui.style.BdBackgroundType;
import com.bosch.ebike.diagnostic.base.ui.style.LanguageWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.spinner.BdSpinnerProperty;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.spinner.BdSpinnerValueFactory.DoubleSpinnerWithUnitValueFactory;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.unitconversions.MilliMeterInchUnitSystemWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.overview.tileoverview.TileOverviewViewTexts;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.MultiUserGroupConfigurationTileViewModel;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.bus.Constraint;
import com.bosch.ebike.diagnostic.common.bus.Constraint.And;
import com.bosch.ebike.diagnostic.common.bus.Constraint.Range;
import com.bosch.ebike.diagnostic.common.common.data.RoleType;
import com.google.inject.Inject;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class GeneralOemTileViewModel extends MultiUserGroupConfigurationTileViewModel implements BdViewModel {
   private static final Logger LOGGER = LoggerFactory.getLogger(GeneralOemTileViewModel.class);
   private final GeneralOemTileViewTexts textProperties;
   private final TileOverviewViewTexts tileOverviewViewTexts;
   private final BooleanProperty partNumberLabelTextButtonDisableProperty = new SimpleBooleanProperty(false);
   private final BooleanProperty partNumberRegionVisibility = new SimpleBooleanProperty(true);
   private final BooleanProperty isRemoteConfigChange = new SimpleBooleanProperty(false);
   private final BdLabelTextProperty configNameLabelTextProperty = new BdLabelTextProperty();
   private final BdDropDownProperty<Brand> brandDropDownProperty = new BdDropDownProperty<>();
   private final BdDropDownProperty<ConfigurationSet> configurationSetDropDownProperty = new BdDropDownProperty<>();
   private final BdLabelTextProperty productionLocationLabelTextProperty = new BdLabelTextProperty();
   private final StringProperty partNumberLabelTextButtonTextfieldTextProperty = new SimpleStringProperty("");
   private final BooleanProperty itemNumberListDisabled = new SimpleBooleanProperty(false);
   private final ObservableList<ItemNumber> itemNumbers = FXCollections.observableArrayList();
   private final ObservableList<ItemNumber> duplicateItemNumbers = FXCollections.observableArrayList();
   private final BdDropDownProperty<String> productLineDropDownProperty = new BdDropDownProperty<>();
   private final BdDropDownProperty<BikeCategoryEnum> modelDropDownProperty = new BdDropDownProperty<>();
   private final BdDropDownProperty<String> gearsDropDownProperty = new BdDropDownProperty<>();
   private final BdDropDownProperty<String> speedDropDownProperty = new BdDropDownProperty<>();
   private final BdSpinnerProperty<Double> rearWheelCircumferenceProperty;
   private final BdSwitchProperty spApplicationRenderWithIdSwitch = new BdSwitchProperty(false);
   private final MilliMeterInchUnitSystemWrapper unitSystem;
   private final BdLabelTextProperty itemNumberInputProperty = new BdLabelTextProperty();
   private final BdLabelProperty mandatoryFieldLabelProperty = new BdLabelProperty();
   @Inject
   private UiParticipantMixin mixin;
   @Inject
   private UIExecutor uiExecutor;
   @Inject
   private LanguageWrapper language;

   @Inject
   public GeneralOemTileViewModel(BdPropertiesFactory propertiesFactory, MilliMeterInchUnitSystemWrapper unitSystem) {
      this.textProperties = propertiesFactory.createTextProperties(GeneralOemTileViewTexts.class);
      this.tileOverviewViewTexts = propertiesFactory.createTextProperties(TileOverviewViewTexts.class);
      this.rearWheelCircumferenceProperty = new BdSpinnerProperty<>();
      this.unitSystem = unitSystem;
      this.brandDropDownProperty.itemsProperty().set(FXCollections.observableArrayList());
      this.configurationSetDropDownProperty.itemsProperty().set(FXCollections.observableArrayList());
      this.productLineDropDownProperty.itemsProperty().set(FXCollections.observableArrayList());
      this.modelDropDownProperty.itemsProperty().set(FXCollections.observableArrayList());
      this.gearsDropDownProperty.itemsProperty().set(FXCollections.observableArrayList());
      this.speedDropDownProperty.itemsProperty().set(FXCollections.observableArrayList());
   }

   protected DoubleSpinnerWithUnitValueFactory createRearWheelCircumferenceSpinnerValueProperty(MilliMeterInchUnitSystemWrapper unitSystem) {
      Constraint<Double> constraint = this.getBus().getConstraints(DriveUnit.INSTANCE.getDataPoints().getRearWheelCircumferenceOem());
      double min = 750.0;
      double max = 3000.0;
      if (constraint instanceof And && ((And)constraint).getRight() instanceof Range) {
         Range<Double> c = (Range<Double>)((And)constraint).getRight();
         min = c.getLowerLimit();
         max = c.getUpperLimit();
      }

      return new DoubleSpinnerWithUnitValueFactory(min, max, 1.0, this.language, unitSystem.getUnitTranslations().millimeter());
   }

   @Override
   public void init() {
      this.brandDropDownProperty.backgroundTypeProperty().set(BdBackgroundType.SECONDARY);
      this.configurationSetDropDownProperty.backgroundTypeProperty().set(BdBackgroundType.SECONDARY);
      this.productLineDropDownProperty.backgroundTypeProperty().set(BdBackgroundType.SECONDARY);
      this.modelDropDownProperty.backgroundTypeProperty().set(BdBackgroundType.SECONDARY);
      this.gearsDropDownProperty.backgroundTypeProperty().set(BdBackgroundType.SECONDARY);
      this.speedDropDownProperty.backgroundTypeProperty().set(BdBackgroundType.SECONDARY);
      this.bindTexts();
      this.bindSpinner();
      this.bindVisibilityToRole();
   }

   @Override
   public void load() {
      BdViewModel.super.load();
      this.mixin
         .subscribeToDataPointAndReadFromUi(
            CurrentRole.INSTANCE, roleType -> this.uiExecutor.execute(() -> this.isServicePartnerModeProperty.set(roleType == RoleType.SP))
         );
   }

   @Override
   public void unload() {
      BdViewModel.super.unload();
      this.mixin.getAllOpenSubscriptions().forEach(this.mixin::unsubscribeAll);
   }

   private void bindVisibilityToRole() {
      this.partNumberRegionVisibility.bind(this.isRemoteConfigChange.or(this.isServicePartnerModeProperty).not());
      this.spApplicationRenderWithIdSwitch.visibleProperty().bind(this.isServicePartnerModeProperty);
      this.spApplicationRenderWithIdSwitch.managedProperty().bind(this.isServicePartnerModeProperty);
   }

   private void bindSpinner() {
      this.rearWheelCircumferenceProperty.setSpinnerValueFactory(this.createRearWheelCircumferenceSpinnerValueProperty(this.unitSystem));
      this.rearWheelCircumferenceProperty.setInitialDecrementDisabled(true);
   }

   private void bindTexts() {
      this.brandDropDownProperty.labelTextProperty().bind(this.textProperties.brandSelectionHeading());
      this.configurationSetDropDownProperty.labelTextProperty().bind(this.textProperties.configurationSetSelectionHeading());
      this.configNameLabelTextProperty.labelTextProperty().bind(this.textProperties.configNameSelectionHeading());
      this.productionLocationLabelTextProperty.labelTextProperty().bind(this.textProperties.productionLocationSelectionHeading());
      this.productLineDropDownProperty.labelTextProperty().bind(this.textProperties.productLineSelectionHeading());
      this.modelDropDownProperty.labelTextProperty().bind(this.textProperties.modelSelectionHeading());
      this.gearsDropDownProperty.labelTextProperty().bind(this.textProperties.gearsSelectionHeading());
      this.speedDropDownProperty.labelTextProperty().bind(this.textProperties.speedSelectionHeading());
      this.rearWheelCircumferenceProperty.labelTextProperty().bind(this.textProperties.wheelSizeBackSelectionHeading());
      this.mandatoryFieldLabelProperty.textProperty().bind(this.tileOverviewViewTexts.mandatoryFieldsMessage());
      this.mandatoryFieldLabelProperty.visibleProperty().bind(this.isIbdModeProperty().not());
   }

   public GeneralOemTileViewTexts textProperties() {
      return this.textProperties;
   }

   public BdLabelTextProperty configNameLabelTextProperty() {
      return this.configNameLabelTextProperty;
   }

   public BdDropDownProperty<Brand> getBrandDropDownProperty() {
      return this.brandDropDownProperty;
   }

   public BdDropDownProperty<ConfigurationSet> getConfigurationSetDropDownProperty() {
      return this.configurationSetDropDownProperty;
   }

   public BdLabelTextProperty productionLocationLabelTextProperty() {
      return this.productionLocationLabelTextProperty;
   }

   public StringProperty partNumberLabelTextButtonTextfieldTextProperty() {
      return this.partNumberLabelTextButtonTextfieldTextProperty;
   }

   public BooleanProperty partNumberLabelTextButtonDisableProperty() {
      return this.partNumberLabelTextButtonDisableProperty;
   }

   public ObservableList<ItemNumber> getItemNumbers() {
      return this.itemNumbers;
   }

   public boolean isItemNumberListDisabled() {
      return this.itemNumberListDisabled.get();
   }

   public BooleanProperty itemNumberListDisabledProperty() {
      return this.itemNumberListDisabled;
   }

   public void setItemNumberListDisabled(boolean itemNumberListDisabled) {
      this.itemNumberListDisabled.set(itemNumberListDisabled);
   }

   public ObservableList<ItemNumber> getDuplicateItemNumbers() {
      return this.duplicateItemNumbers;
   }

   public BooleanProperty partNumberRegionVisibilityProperty() {
      return this.partNumberRegionVisibility;
   }

   public BooleanProperty isRemoteConfigChangeProperty() {
      return this.isRemoteConfigChange;
   }

   public BdDropDownProperty<String> productLineDropDownProperty() {
      return this.productLineDropDownProperty;
   }

   public BdDropDownProperty<BikeCategoryEnum> modelDropDownProperty() {
      return this.modelDropDownProperty;
   }

   public BdDropDownProperty<String> gearsDropDownProperty() {
      return this.gearsDropDownProperty;
   }

   public BdDropDownProperty<String> speedDropDownProperty() {
      return this.speedDropDownProperty;
   }

   public BdSpinnerProperty<Double> rearWheelCircumferenceProperty() {
      return this.rearWheelCircumferenceProperty;
   }

   public BdSwitchProperty spApplicationRenderWithIdSwitchProperty() {
      return this.spApplicationRenderWithIdSwitch;
   }

   public Runnable createPartNumberLabelTextButtonAction(Runnable onDoneOnUi) {
      return () -> {
         boolean duplicateExists = this.itemNumberInputProperty.getValidationImpl().hasWarning();
         if (!this.itemNumberInputProperty.getValidationImpl().hasError()) {
            String itemNumberValue = this.partNumberLabelTextButtonTextfieldTextProperty.get();
            LOGGER.info("Adding '{}' to part number list", itemNumberValue);
            onDoneOnUi.run();
            ItemNumber itemNumber = new ItemNumber();
            itemNumber.setValue(itemNumberValue);
            if (duplicateExists) {
               this.duplicateItemNumbers.add(itemNumber);
            }

            this.itemNumbers.add(itemNumber);
         }
      };
   }

   public BdLabelTextProperty getItemNumberInputProperty() {
      return this.itemNumberInputProperty;
   }

   public BdLabelProperty mandatoryFieldLabelProperty() {
      return this.mandatoryFieldLabelProperty;
   }

   private Bus getBus() {
      return this.mixin.getBus();
   }
}
