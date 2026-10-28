package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.abs;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.control.dropdown.BdDropDownProperty;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.property.BdSwitchProperty;
import com.bosch.ebike.diagnostic.base.ui.style.BdBackgroundType;
import com.bosch.ebike.diagnostic.base.ui.style.LanguageWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.spinner.BdSpinnerProperty;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.spinner.BdSpinnerValueFactory.DoubleSpinnerWithUnitValueFactory;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.spinner.BdSpinnerValueFactory.IntegerSpinnerValueFactory;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.spinner.BdSpinnerValueFactory.IntegerSpinnerWithUnitValueFactory;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.unitconversions.MilliMeterInchUnitSystemWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.MultiUserGroupConfigurationTileViewModel;
import com.google.inject.Inject;

public class AbsTileViewModel extends MultiUserGroupConfigurationTileViewModel implements BdViewModel {
   public static final int BRAKE_HOSE_LENGTH_FROM_CALIPER_DEFAULT_MIN = 100;
   public static final int BRAKE_HOSE_LENGTH_FROM_CALIPER_DEFAULT_MAX = 700;
   public static final int BRAKE_HOSE_LENGTH_FROM_MASTER_CYLINDER_DEFAULT_MIN = 1500;
   public static final int BRAKE_HOSE_LENGTH_FROM_MASTER_CYLINDER_DEFAULT_MAX = 3000;
   private final AbsTileViewTexts textProperties;
   private final BdSwitchProperty absBuiltInSwitchProperty = new BdSwitchProperty(true);
   private final BdDropDownProperty<String> absCalibrationDropDownProperty = new BdDropDownProperty<>();
   private final BdDropDownProperty<Integer> absBreakDiscSizeFrontDropDownProperty = new BdDropDownProperty<>();
   private final BdDropDownProperty<String> absBreakBaseFrontDropDownProperty = new BdDropDownProperty<>();
   private final BdSpinnerProperty<Double> wheelSizeFrontProperty = new BdSpinnerProperty<>();
   private final BdSpinnerProperty<Integer> brakeHoseLengthFromCaliperProperty = new BdSpinnerProperty<>();
   private final BdSpinnerProperty<Integer> brakeHoseLengthFromMasterCylinderProperty = new BdSpinnerProperty<>();
   private final IntegerSpinnerValueFactory brakeHoseLengthFromCaliperValueFactory;
   private final IntegerSpinnerValueFactory brakeHoseLengthFromMasterCylinderValueFactory;
   private AbsTileViewImages absTileViewImages;

   @Inject
   public AbsTileViewModel(BdPropertiesFactory propertiesFactory, MilliMeterInchUnitSystemWrapper unitSystem, LanguageWrapper language) {
      this.textProperties = propertiesFactory.createTextProperties(AbsTileViewTexts.class);
      this.absTileViewImages = propertiesFactory.createImageProperties(AbsTileViewImages.class);
      this.wheelSizeFrontProperty
         .setSpinnerValueFactory(new DoubleSpinnerWithUnitValueFactory(0.0, 500000.0, null, 1.0, language, unitSystem.getUnitTranslations().millimeter()));
      this.brakeHoseLengthFromCaliperValueFactory = new IntegerSpinnerWithUnitValueFactory(100, 700, 1, language, unitSystem.getUnitTranslations().millimeter());
      this.brakeHoseLengthFromCaliperProperty.setSpinnerValueFactory(this.brakeHoseLengthFromCaliperValueFactory);
      this.brakeHoseLengthFromMasterCylinderValueFactory = new IntegerSpinnerWithUnitValueFactory(
         1500, 3000, 1, language, unitSystem.getUnitTranslations().millimeter()
      );
      this.brakeHoseLengthFromMasterCylinderProperty.setSpinnerValueFactory(this.brakeHoseLengthFromMasterCylinderValueFactory);
   }

   @Override
   public void init() {
      this.absCalibrationDropDownProperty.backgroundTypeProperty().set(BdBackgroundType.SECONDARY);
      this.absBreakDiscSizeFrontDropDownProperty.backgroundTypeProperty().set(BdBackgroundType.SECONDARY);
      this.absBreakBaseFrontDropDownProperty.backgroundTypeProperty().set(BdBackgroundType.SECONDARY);
      this.bindTexts();
   }

   public AbsTileViewTexts getTextProperties() {
      return this.textProperties;
   }

   public AbsTileViewImages getAbsTileViewImages() {
      return this.absTileViewImages;
   }

   public BdSwitchProperty absBuiltInSwitchProperty() {
      return this.absBuiltInSwitchProperty;
   }

   public BdDropDownProperty<String> absCalibrationDropDownProperty() {
      return this.absCalibrationDropDownProperty;
   }

   public BdDropDownProperty<Integer> absBreakDiscSizeFrontDropDownProperty() {
      return this.absBreakDiscSizeFrontDropDownProperty;
   }

   public BdDropDownProperty<String> absBreakBaseFrontDropDownProperty() {
      return this.absBreakBaseFrontDropDownProperty;
   }

   public BdSpinnerProperty<Double> wheelSizeFrontProperty() {
      return this.wheelSizeFrontProperty;
   }

   private void bindTexts() {
      this.absCalibrationDropDownProperty.labelTextProperty().bind(this.textProperties.absCalibrationSelectionHeading());
      this.absBreakDiscSizeFrontDropDownProperty.labelTextProperty().bind(this.textProperties.absBreakDiscSizeFrontSelectionHeading());
      this.absBreakBaseFrontDropDownProperty.labelTextProperty().bind(this.textProperties.absBreakBaseFrontSelectionHeading());
      this.wheelSizeFrontProperty.labelTextProperty().bind(this.textProperties.wheelSIzeFrontSelectionHeading());
      this.brakeHoseLengthFromCaliperProperty.labelTextProperty().bind(this.textProperties.brakeHoseLengthFromCaliperHeading());
      this.brakeHoseLengthFromCaliperProperty.infoTextProperty().bind(this.textProperties.brakeHoseLengthFromCaliperTooltip());
      this.brakeHoseLengthFromMasterCylinderProperty.labelTextProperty().bind(this.textProperties.brakeHoseLengthFromMasterCylinderHeading());
      this.brakeHoseLengthFromMasterCylinderProperty.infoTextProperty().bind(this.textProperties.brakeHoseLengthFromMasterCylinderTooltip());
   }

   public BdSpinnerProperty<Integer> getBrakeHoseLengthFromCaliperProperty() {
      return this.brakeHoseLengthFromCaliperProperty;
   }

   public BdSpinnerProperty<Integer> getBrakeHoseLengthFromMasterCylinderProperty() {
      return this.brakeHoseLengthFromMasterCylinderProperty;
   }

   public IntegerSpinnerValueFactory getBrakeHoseLengthFromCaliperValueFactory() {
      return this.brakeHoseLengthFromCaliperValueFactory;
   }

   public IntegerSpinnerValueFactory getBrakeHoseLengthFromMasterCylinderValueFactory() {
      return this.brakeHoseLengthFromMasterCylinderValueFactory;
   }
}
