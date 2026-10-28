package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.driveunit;

import com.bosch.ebike.bes3.messagebus.SpeedSourceConfigurationEnumType.SpeedSourceConfigurationEnum;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.MultiPurposePortStatus;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.control.dropdown.BdDropDownProperty;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.property.BdLabelProperty;
import com.bosch.ebike.diagnostic.base.ui.property.BdSwitchProperty;
import com.bosch.ebike.diagnostic.base.ui.style.BdBackgroundType;
import com.bosch.ebike.diagnostic.base.ui.style.LanguageWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.spinner.BdSpinnerProperty;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.spinner.BdSpinnerValueFactory.DoubleSpinnerValueFactory;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.overview.tileoverview.TileOverviewViewTexts;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.MultiUserGroupConfigurationTileViewModel;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.bus.Constraint;
import com.bosch.ebike.diagnostic.common.bus.Constraint.And;
import com.bosch.ebike.diagnostic.common.bus.Constraint.Range;
import com.google.inject.Inject;

public class DriveUnitTileViewModel extends MultiUserGroupConfigurationTileViewModel implements BdViewModel {
   private DriveUnitTileViewTexts textProperties;
   private final TileOverviewViewTexts tileOverviewViewTexts;
   private final BdSpinnerProperty<Double> maximumGearRatioProperty = new BdSpinnerProperty<>();
   private final BdDropDownProperty<SpeedSourceConfigurationEnum> speedSensorDropDownProperty = new BdDropDownProperty<>();
   private final BdDropDownProperty<SpeedSourceConfigurationEnum> secondSpeedSensorDropDownProperty = new BdDropDownProperty<>();
   private final BdSwitchProperty lowPowerPortActiveSwitchProperty = new BdSwitchProperty(false);
   private final BdSwitchProperty lowPowerPortIbdEnableSwitchProperty = new BdSwitchProperty(false);
   private final BdSwitchProperty highPowerPortActiveSwitchProperty = new BdSwitchProperty(false);
   private final BdSwitchProperty highPowerPortIbdEnableSwitchProperty = new BdSwitchProperty(false);
   private final BdDropDownProperty<MultiPurposePortStatus> multiPurposePortDropDown = new BdDropDownProperty<>();
   private final BdSwitchProperty multiPurposePortIbdEnableSwitch = new BdSwitchProperty(false);
   private final BdLabelProperty mandatoryFieldLabelProperty = new BdLabelProperty();
   @Inject
   private Bus bus;
   @Inject
   private LanguageWrapper language;

   @Inject
   public DriveUnitTileViewModel(BdPropertiesFactory propertiesFactory) {
      this.textProperties = propertiesFactory.createTextProperties(DriveUnitTileViewTexts.class);
      this.tileOverviewViewTexts = propertiesFactory.createTextProperties(TileOverviewViewTexts.class);
   }

   @Override
   public void init() {
      this.speedSensorDropDownProperty.backgroundTypeProperty().set(BdBackgroundType.SECONDARY);
      this.secondSpeedSensorDropDownProperty.backgroundTypeProperty().set(BdBackgroundType.SECONDARY);
      this.bindLogic();
      this.bindTexts();
   }

   private void bindLogic() {
      this.speedSensorDropDownProperty.visibleProperty().bind(this.isOemModeProperty);
      this.speedSensorDropDownProperty.managedProperty().bind(this.isOemModeProperty);
      this.secondSpeedSensorDropDownProperty.visibleProperty().bind(this.isOemModeProperty);
      this.secondSpeedSensorDropDownProperty.managedProperty().bind(this.isOemModeProperty);
      this.maximumGearRatioProperty.visibleProperty().bind(this.isOemModeProperty);
      this.maximumGearRatioProperty.managedProperty().bind(this.isOemModeProperty);
      this.maximumGearRatioProperty.setInitialDecrementDisabled(true);
   }

   private void bindTexts() {
      this.speedSensorDropDownProperty.labelTextProperty().bind(this.textProperties.speedSensorSelectionHeading());
      this.secondSpeedSensorDropDownProperty.labelTextProperty().bind(this.textProperties.secondSpeedSensorSelectionHeading());
      this.maximumGearRatioProperty.labelTextProperty().bind(this.textProperties.maxGearRatioSelectionHeading());
      this.maximumGearRatioProperty.setSpinnerValueFactory(this.createMaximumGearRatioSpinnerValueFactory());
      this.lowPowerPortActiveSwitchProperty.labelTextProperty().bind(this.textProperties.lowPowerPortActiveSwitchDescription());
      this.lowPowerPortIbdEnableSwitchProperty.labelTextProperty().bind(this.textProperties.lowPowerPortIbdEnableSwitchDescription());
      this.highPowerPortActiveSwitchProperty.labelTextProperty().bind(this.textProperties.highPowerPortActiveSwitchDescription());
      this.highPowerPortIbdEnableSwitchProperty.labelTextProperty().bind(this.textProperties.highPowerPortIbdEnableSwitchDescription());
      this.multiPurposePortDropDown.labelTextProperty().bind(this.textProperties.mppSettingDescription());
      this.multiPurposePortIbdEnableSwitch.labelTextProperty().bind(this.textProperties.mppIbdEnable());
      this.mandatoryFieldLabelProperty.textProperty().bind(this.tileOverviewViewTexts.mandatoryFieldsMessage());
      this.mandatoryFieldLabelProperty.visibleProperty().bind(this.isIbdModeProperty().not());
   }

   private DoubleSpinnerValueFactory createMaximumGearRatioSpinnerValueFactory() {
      Constraint<Double> constraint = this.bus.getConstraints(DriveUnit.INSTANCE.getDataPoints().getMaximumGearRatio());
      double min = 0.25;
      double max = 6.0;
      if (constraint instanceof And && ((And)constraint).getRight() instanceof Range) {
         Range<Double> c = (Range<Double>)((And)constraint).getRight();
         min = c.getLowerLimit();
         max = c.getUpperLimit();
      }

      return new DoubleSpinnerValueFactory(min, max, 0.01, this.language);
   }

   public BdDropDownProperty<SpeedSourceConfigurationEnum> speedSensorDropDownProperty() {
      return this.speedSensorDropDownProperty;
   }

   public BdDropDownProperty<SpeedSourceConfigurationEnum> secondSpeedSensorDropDownProperty() {
      return this.secondSpeedSensorDropDownProperty;
   }

   public BdSwitchProperty lowPowerPortActiveSwitchProperty() {
      return this.lowPowerPortActiveSwitchProperty;
   }

   public BdSwitchProperty lowPowerPortIbdEnableSwitchProperty() {
      return this.lowPowerPortIbdEnableSwitchProperty;
   }

   public BdSwitchProperty highPowerPortActiveSwitchProperty() {
      return this.highPowerPortActiveSwitchProperty;
   }

   public BdSwitchProperty highPowerPortIbdEnableSwitchProperty() {
      return this.highPowerPortIbdEnableSwitchProperty;
   }

   public DriveUnitTileViewTexts getTextProperties() {
      return this.textProperties;
   }

   public BdSpinnerProperty<Double> maximumGearRatioProperty() {
      return this.maximumGearRatioProperty;
   }

   public BdDropDownProperty<MultiPurposePortStatus> multiPurposePortDropDownProperty() {
      return this.multiPurposePortDropDown;
   }

   public BdSwitchProperty multiPurposePortIbdEnableSwitchProperty() {
      return this.multiPurposePortIbdEnableSwitch;
   }

   public BdLabelProperty mandatoryFieldLabelProperty() {
      return this.mandatoryFieldLabelProperty;
   }
}
