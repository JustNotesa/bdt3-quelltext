package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.ibd.component;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.control.slider.BdSliderProperty;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.property.BdSwitchProperty;
import com.bosch.ebike.diagnostic.base.ui.style.BdBackgroundType;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.MultiUserGroupConfigurationTileViewModel;
import com.google.inject.Inject;
import javafx.beans.property.DoubleProperty;

public class ComponentTileViewModel extends MultiUserGroupConfigurationTileViewModel implements BdViewModel {
   private ComponentTileViewTexts textProperties;
   private BdSwitchProperty brightnessHeadUnitSwitchProperty = new BdSwitchProperty(false);
   private BdSwitchProperty brightnessControlUnitSwitchProperty = new BdSwitchProperty(false);
   private BdSliderProperty brightnessHeadUnitSliderProperty = new BdSliderProperty();
   private BdSliderProperty brightnessControlUnitSliderProperty = new BdSliderProperty();

   @Inject
   public ComponentTileViewModel(BdPropertiesFactory propertiesFactory) {
      this.textProperties = propertiesFactory.createTextProperties(ComponentTileViewTexts.class);
      this.initBinding();
   }

   private void initBinding() {
      this.brightnessHeadUnitSliderProperty.setDecimal(0);
      this.brightnessHeadUnitSliderProperty.setUnit("%");
      this.brightnessHeadUnitSliderProperty.setMinValue(0.0);
      this.brightnessHeadUnitSliderProperty.setMaxValue(100.0);
      this.brightnessHeadUnitSliderProperty.setValue(50.0);
      this.brightnessHeadUnitSliderProperty.setStepSize(1.0);
      this.brightnessHeadUnitSliderProperty.setBackgroundType(BdBackgroundType.SECONDARY);
      this.brightnessControlUnitSliderProperty.setDecimal(0);
      this.brightnessControlUnitSliderProperty.setUnit("%");
      this.brightnessControlUnitSliderProperty.setMinValue(0.0);
      this.brightnessControlUnitSliderProperty.setMaxValue(100.0);
      this.brightnessControlUnitSliderProperty.setValue(50.0);
      this.brightnessControlUnitSliderProperty.setStepSize(1.0);
      this.brightnessControlUnitSliderProperty.setBackgroundType(BdBackgroundType.SECONDARY);
   }

   public ComponentTileViewTexts getTextProperties() {
      return this.textProperties;
   }

   public DoubleProperty brightnessHeadUnitValueProperty() {
      return this.brightnessHeadUnitSliderProperty.valueProperty();
   }

   public DoubleProperty brightnessControlUnitValueProperty() {
      return this.brightnessControlUnitSliderProperty.valueProperty();
   }

   public BdSwitchProperty brightnessHeadUnitSwitchProperty() {
      return this.brightnessHeadUnitSwitchProperty;
   }

   public BdSwitchProperty brightnessControlUnitSwitchProperty() {
      return this.brightnessControlUnitSwitchProperty;
   }

   public BdSliderProperty brightnessHeadUnitSliderProperty() {
      return this.brightnessHeadUnitSliderProperty;
   }

   public BdSliderProperty brightnessControlUnitSliderProperty() {
      return this.brightnessControlUnitSliderProperty;
   }
}
