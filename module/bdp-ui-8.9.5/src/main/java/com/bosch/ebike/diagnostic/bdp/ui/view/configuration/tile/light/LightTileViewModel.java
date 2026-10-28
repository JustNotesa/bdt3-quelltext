package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.light;

import com.bosch.ebike.bes3.messagebus.BikeLightConfigurationEnumType.BikeLightConfigurationEnum;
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
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.MultiUserGroupConfigurationTileViewModel;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.bus.Constraint;
import com.bosch.ebike.diagnostic.common.bus.Constraint.Range;
import com.google.inject.Inject;
import javafx.beans.binding.StringBinding;

public class LightTileViewModel extends MultiUserGroupConfigurationTileViewModel implements BdViewModel {
   @Inject
   private SharedProperties sharedProperties;
   private final LanguageWrapper language;
   private final LightTileViewTexts textProperties;
   private final BdSwitchProperty lightBuildInSwitchProperty = new BdSwitchProperty(true);
   private final BdDropDownProperty<BikeLightConfigurationEnum> lightStateDropDownProperty = new BdDropDownProperty<>();
   private final BdSwitchProperty ibdEnabledSettingSwitchProperty = new BdSwitchProperty(true);
   private final BdSpinnerProperty<Double> lightPowerProperty = new BdSpinnerProperty<>();
   private final BdLabelProperty informationLabelProperty = new BdLabelProperty();
   @Inject
   private Bus bus;

   @Inject
   public LightTileViewModel(BdPropertiesFactory propertiesFactory, LanguageWrapper language) {
      this.language = language;
      this.textProperties = propertiesFactory.createTextProperties(LightTileViewTexts.class);
   }

   @Override
   public void init() {
      this.lightStateDropDownProperty.backgroundTypeProperty().set(BdBackgroundType.SECONDARY);
      this.bindTexts();
   }

   private void bindTexts() {
      this.lightStateDropDownProperty.labelTextProperty().bind(this.textProperties.lightStateSelectionHeading());
      this.lightPowerProperty.labelTextProperty().bind(this.lightPowerTextProperty());
      this.lightPowerProperty.setSpinnerValueFactory(this.createLightPowerSpinnerProperty());
      this.informationLabelProperty.textProperty().bind(this.textProperties.disabledInfo());
   }

   private DoubleSpinnerValueFactory createLightPowerSpinnerProperty() {
      Constraint<Double> constraint = this.bus.getConstraints(DriveUnit.INSTANCE.getDataPoints().getBikeLightPower());
      double min = 1.0;
      double max = 18.0;
      if (constraint instanceof Range) {
         // Bytecode: checkcast java/lang/Double vor doubleValue()
         min = ((Double)((Range)constraint).getLowerLimit()).doubleValue();
         max = ((Double)((Range)constraint).getUpperLimit()).doubleValue();
      }

      return new DoubleSpinnerValueFactory(min, max, min, 0.1, this.language);
   }

   public BdSwitchProperty lightBuiltInSwitchProperty() {
      return this.lightBuildInSwitchProperty;
   }

   public BdDropDownProperty<BikeLightConfigurationEnum> lightStateDropDownProperty() {
      return this.lightStateDropDownProperty;
   }

   public StringBinding lightPowerTextProperty() {
      return this.textProperties.lightPowerSelectionHeading();
   }

   public BdSwitchProperty ibdEnabledSettingSwitchProperty() {
      return this.ibdEnabledSettingSwitchProperty;
   }

   public LightTileViewTexts getTextProperties() {
      return this.textProperties;
   }

   public BdSpinnerProperty<Double> lightPowerProperty() {
      return this.lightPowerProperty;
   }

   public BdLabelProperty informationLabelProperty() {
      return this.informationLabelProperty;
   }
}
