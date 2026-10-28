package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.ibd.common;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.control.labeltext.BdLabelTextProperty;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.property.BdSwitchProperty;
import com.bosch.ebike.diagnostic.base.ui.style.LanguageWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.spinner.BdSpinnerProperty;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.spinner.BdSpinnerValueFactory.DoubleSpinnerWithUnitValueFactory;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.spinner.BdSpinnerValueFactory.UnitConvertedDoubleSpinnerValueFactory;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.unitconversions.KmhMphUnitSystemWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.unitconversions.MilliMeterInchUnitSystemWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.MultiUserGroupConfigurationTileViewModel;
import com.google.inject.Inject;
import java.text.MessageFormat;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;

public class CommonTileViewModel extends MultiUserGroupConfigurationTileViewModel implements BdViewModel {
   private final CommonTileViewTexts textProperties;
   private final LanguageWrapper language;
   private final BdLabelTextProperty batteryLockKeyNumber = new BdLabelTextProperty();
   private final BdSwitchProperty walkAssistSwitchProperty = new BdSwitchProperty(true);
   private final BdSpinnerProperty<Double> walkAssistSpeedProperty = new BdSpinnerProperty<>();
   private final IntegerProperty walkAssistSpeedStep = new SimpleIntegerProperty(1);
   private final BdSpinnerProperty<Double> correctedWheelSizeValueModificatorProperty = new BdSpinnerProperty<>();
   private final IntegerProperty correctedWheelsizeStep = new SimpleIntegerProperty(5);
   @Inject
   private SharedProperties sharedProperties;

   @Inject
   public CommonTileViewModel(
      BdPropertiesFactory propertiesFactory, LanguageWrapper language, KmhMphUnitSystemWrapper speedUnitSystem, MilliMeterInchUnitSystemWrapper inchUnitSystem
   ) {
      this.language = language;
      this.textProperties = propertiesFactory.createTextProperties(CommonTileViewTexts.class);
      this.walkAssistSpeedProperty.setSpinnerValueFactory(new UnitConvertedDoubleSpinnerValueFactory(2.0, 6.0, 2.0, 0.1, speedUnitSystem, language));
      this.correctedWheelSizeValueModificatorProperty
         .setSpinnerValueFactory(new DoubleSpinnerWithUnitValueFactory(0.0, 500000.0, 0.0, 1.0, language, inchUnitSystem.getUnitTranslations().millimeter()));
      this.doBind();
      this.doLogic();
   }

   public CommonTileViewTexts getTextProperties() {
      return this.textProperties;
   }

   private void doBind() {
      this.batteryLockKeyNumber.labelTextProperty().bind(this.textProperties.batteryKeyNumber());
      this.createWheelSizeStringBinding(this.textProperties);
      this.walkAssistStringBinding(this.textProperties);
   }

   private void createWheelSizeStringBinding(CommonTileViewTexts texts) {
      StringBinding correctedWheelSizeStringBinding = Bindings.createStringBinding(
         () -> MessageFormat.format(texts.correctedWheelsize().get(), this.correctedWheelsizeStep.getValue()),
         this.language.selectedLanguageProperty(),
         this.correctedWheelsizeStep
      );
      this.correctedWheelSizeValueModificatorProperty.labelTextProperty().bind(correctedWheelSizeStringBinding);
   }

   private void walkAssistStringBinding(CommonTileViewTexts texts) {
      StringBinding walkAssistStringBinding = Bindings.createStringBinding(
         () -> MessageFormat.format(texts.walkAssistSpeed().get(), this.walkAssistSpeedStep.getValue()),
         this.language.selectedLanguageProperty(),
         this.walkAssistSpeedStep
      );
      this.walkAssistSpeedProperty.labelTextProperty().bind(walkAssistStringBinding);
   }

   private void doLogic() {
      this.walkAssistSpeedProperty.getDeactivationImpl().deactivationTextProperty().bind(Bindings.createStringBinding(() -> {
         if (this.walkAssistSwitchProperty.isDeactivated()) {
            return this.sharedProperties.getTextProperty().lockedByManufacturerTooltip().get();
         } else {
            return !this.walkAssistSwitchProperty.selectedProperty().get() ? "" : null;
         }
      }, this.walkAssistSwitchProperty.selectedProperty(), this.walkAssistSwitchProperty.deactivatedProperty(), this.language.selectedLanguageProperty()));
   }

   public BdLabelTextProperty getBatteryLockKeyNumber() {
      return this.batteryLockKeyNumber;
   }

   public BdSwitchProperty walkAssistSwitchProperty() {
      return this.walkAssistSwitchProperty;
   }

   public BdSpinnerProperty<Double> walkAssistSpeedProperty() {
      return this.walkAssistSpeedProperty;
   }

   public IntegerProperty walkAssistSpeedStepProperty() {
      return this.walkAssistSpeedStep;
   }

   public BdSpinnerProperty<Double> correctedWheelSizeValueModificatorProperty() {
      return this.correctedWheelSizeValueModificatorProperty;
   }

   public IntegerProperty correctedWheelsizeStep() {
      return this.correctedWheelsizeStep;
   }
}
