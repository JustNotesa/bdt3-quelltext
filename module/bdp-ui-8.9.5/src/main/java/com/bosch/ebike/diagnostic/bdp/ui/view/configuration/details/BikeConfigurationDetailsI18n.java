package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.details;

import com.bosch.ebike.bes3.messagebus.IdentifierAvailableApplication;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.style.BdFormatter;
import com.bosch.ebike.diagnostic.base.ui.style.LanguageWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SystemLanguageStringConverter;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.unitconversions.KmhMphUnitSystemWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.data.BikeDataI18n;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.BatteryKeyLockNumber;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.BikeCategory;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.BikeId;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.DisplayLanguage;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.GearshiftType;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.HighPowerPortConfigurableIbd;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.HighPowerPortStatus;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.LengthUnit;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.LightAttached;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.LightConfigurableIbd;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.LightPower;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.LightStatus;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.LowPowerPortConfigurableIbd;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.LowPowerPortStatus;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.MaxGearRatio;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.MaxSpeed;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.MultiPurposePortConfigurableIbd;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.MultiPurposePortStatus;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.OemBikeId;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.ProductLine;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.RearWheelCircumferenceCorrected;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.RearWheelCircumferenceOem;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.SecondSpeedSource;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.SpeedSource;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.StartupAssistMode;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.StartupAssistModeConfigurableIbd;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.TimeFormat;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.WalkAssistanceConfigurableIbd;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.WalkAssistanceEnabled;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail.WalkAssistanceSpeed;
import com.bosch.ebike.diagnostic.bdp.ui.data.details.provider.BooleanTranslator;
import com.google.inject.Inject;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.SimpleObjectProperty;

public class BikeConfigurationDetailsI18n extends BikeDataI18n<BikeConfigurationDetails> {
   protected final KmhMphUnitSystemWrapper kmUnitSystem;

   @Inject
   public BikeConfigurationDetailsI18n(
      LanguageWrapper language, BdPropertiesFactory propertiesFactory, KmhMphUnitSystemWrapper kmUnitSystem, BdFormatter formatter
   ) {
      super(language, propertiesFactory, formatter);
      this.kmUnitSystem = kmUnitSystem;
      this.bindExtractorsToDetails();
      ListenerHandle.createFor(this.data(), BikeConfigurationDetails::bduProductCodeProperty, () -> this.updateBindingsFromState());
   }

   @Override
   protected boolean hasMultiPurposePort() {
      BikeConfigurationDetails data = this.getData();
      if (data == null) {
         return false;
      }

      String bduProductCode = data.getBduProductCode();
      return bduProductCode == null ? false : mppDriveUnitApplicationRegex.matcher(bduProductCode).matches();
   }

   private void bindExtractorsToDetails() {
      SystemLanguageStringConverter converter = new SystemLanguageStringConverter();
      this.bind(BatteryKeyLockNumber.INSTANCE, BikeConfigurationDetails::batteryKeyLockNumberProperty);
      this.bind(BikeCategory.INSTANCE, BikeConfigurationDetails::bikeCategoryProperty);
      this.bind(BikeId.INSTANCE, BikeConfigurationDetails::bikeIdProperty);
      this.bind(OemBikeId.INSTANCE, BikeConfigurationDetails::oemBikeIdProperty);
      this.bind(
         DisplayLanguage.INSTANCE,
         bikeConfigurationDetails -> Bindings.createStringBinding(
            () -> this.translate(converter.fromString(bikeConfigurationDetails.displayLanguageProperty().get())).get(),
            bikeConfigurationDetails.displayLanguageProperty(),
            this.language.selectedLanguageProperty()
         )
      );
      this.bind(GearshiftType.INSTANCE, it -> Bindings.createStringBinding(() -> {
         IdentifierAvailableApplication gearshiftApplication = it.gearshiftTypeProperty().get();
         return gearshiftApplication == null ? this.getTranslation().defaultValue().get() : gearshiftApplication.getName();
      }, it.gearshiftTypeProperty()));
      this.bind(HighPowerPortConfigurableIbd.INSTANCE, BikeConfigurationDetails::highPowerPortConfigurableIbdProperty);
      this.bind(HighPowerPortStatus.INSTANCE, BikeConfigurationDetails::highPowerPortStatusProperty);
      this.bind(LengthUnit.INSTANCE, BikeConfigurationDetails::lengthUnitProperty);
      this.bindBoolean(LightAttached.INSTANCE, BikeConfigurationDetails::lightAttachedProperty, BooleanTranslator.booleanToYesNo());
      this.bind(LightConfigurableIbd.INSTANCE, BikeConfigurationDetails::lightConfigurableIbdProperty);
      this.bind(LightPower.INSTANCE, BikeConfigurationDetails::lightPowerProperty);
      this.bind(LightStatus.INSTANCE, BikeConfigurationDetails::lightStatusProperty);
      this.bind(LowPowerPortConfigurableIbd.INSTANCE, BikeConfigurationDetails::lowPowerPortConfigurableIbdProperty);
      this.bind(LowPowerPortStatus.INSTANCE, BikeConfigurationDetails::lowPowerPortStatusProperty);
      this.bind(MaxGearRatio.INSTANCE, BikeConfigurationDetails::maxGearRatioProperty, null, "#.##");
      this.bind(MaxSpeed.INSTANCE, it -> Bindings.createStringBinding(() -> {
         IdentifierAvailableApplication maxSpeedApplication = it.maxSpeedProperty().get();
         return maxSpeedApplication == null ? this.getTranslation().defaultValue().get() : maxSpeedApplication.getName();
      }, it.maxSpeedProperty()));
      this.bind(MultiPurposePortConfigurableIbd.INSTANCE, BikeConfigurationDetails::multiPurposePortConfigurableIbdProperty);
      this.bind(MultiPurposePortStatus.INSTANCE, BikeConfigurationDetails::multiPurposePortStatusProperty);
      this.bind(ProductLine.INSTANCE, BikeConfigurationDetails::productLineProperty);
      this.bind(RearWheelCircumferenceCorrected.INSTANCE, BikeConfigurationDetails::curAdjustedWheelCircumferenceProperty, this::createMillimeterBinding);
      this.bind(RearWheelCircumferenceOem.INSTANCE, BikeConfigurationDetails::rearWheelCircumferenceOemProperty, this::createMillimeterBinding);
      this.bind(SpeedSource.INSTANCE, BikeConfigurationDetails::speedSourceProperty);
      this.bind(SecondSpeedSource.INSTANCE, BikeConfigurationDetails::secondSpeedSourceProperty);
      this.bind(StartupAssistMode.INSTANCE, BikeConfigurationDetails::startupAssistModeProperty);
      this.bind(StartupAssistModeConfigurableIbd.INSTANCE, BikeConfigurationDetails::startupAssistModeConfigurableProperty);
      this.bind(TimeFormat.INSTANCE, BikeConfigurationDetails::timeFormatProperty);
      this.bind(WalkAssistanceConfigurableIbd.INSTANCE, BikeConfigurationDetails::walkAssistanceAllowedProperty);
      this.bind(WalkAssistanceEnabled.INSTANCE, BikeConfigurationDetails::walkAssistanceEnabledProperty);
      this.bind(WalkAssistanceSpeed.INSTANCE, BikeConfigurationDetails::walkAssistanceSpeedProperty, this.kmUnitSystem, null);
   }

   private StringBinding createMillimeterBinding(Double value) {
      return Bindings.createStringBinding(() -> this.kmUnitSystem.getMillimeterDoubleBinding(new SimpleObjectProperty<>(value)).get());
   }
}
