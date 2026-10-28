package com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.lpp;

import com.bosch.ebike.bes3.messagebus.BikeLightConfigurationOem;
import com.bosch.ebike.bes3.messagebus.BikeLightConfigurationEnumType.BikeLightConfigurationEnum;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.SettableBikeDataPoint;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.BikeDataPoint;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.property.BdSwitchProperty;
import com.bosch.ebike.diagnostic.base.ui.style.LanguageWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin;
import com.google.inject.Inject;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ActuatorTestLppSensorAdditionalContentViewModel implements BdViewModel {
   private static final Logger LOGGER = LoggerFactory.getLogger(ActuatorTestLppSensorAdditionalContentViewModel.class);
   private static final SettableBikeDataPoint<Boolean> DP_BIKE_LIGHT = DriveUnit.INSTANCE.getDataPoints().getBikeLight();
   private static final SettableBikeDataPoint<BikeLightConfigurationEnum> DP_BIKE_LIGHT_CONFIGURATION_IBD = DriveUnit.INSTANCE
      .getDataPoints()
      .getBikeLightConfiguration();
   private static final SettableBikeDataPoint<Boolean> DP_BIKE_LIGHT_AVAILABLE_IBD = DriveUnit.INSTANCE.getDataPoints().getBikeLightAvailable();
   private static final BikeDataPoint<BikeLightConfigurationOem> DP_BIKE_LIGHT_CONFIGURATION_OEM = DriveUnit.INSTANCE
      .getDataPoints()
      .getBikeLightConfigurationOem();
   private final ActuatorTestLppSensorTexts texts;
   private final BdSwitchProperty activatedSwitchProperty;
   private final StringBinding activatedSwitchText;
   private final BooleanProperty testActiveProperty;
   private final AtomicBoolean wasLightOnBeforeStart = new AtomicBoolean();
   @Inject
   private UiParticipantMixin uiParticipantMixin;

   @Inject
   public ActuatorTestLppSensorAdditionalContentViewModel(BdPropertiesFactory bdPropertiesFactory, LanguageWrapper language) {
      this.testActiveProperty = new SimpleBooleanProperty(false);
      this.activatedSwitchProperty = new BdSwitchProperty();
      this.texts = bdPropertiesFactory.createTextProperties(ActuatorTestLppSensorTexts.class);
      this.activatedSwitchText = Bindings.createStringBinding(
         this::getActivatedSwitchText, language.selectedLanguageProperty(), this.activatedSwitchProperty.selectedProperty()
      );
      this.initLppSwitchActivatedProperty();
      this.initIsTestActivatedProperty();
   }

   public BdSwitchProperty switchActivatedProperty() {
      return this.activatedSwitchProperty;
   }

   public StringBinding switchActivatedText() {
      return this.activatedSwitchText;
   }

   public BooleanProperty isTestActiveProperty() {
      return this.testActiveProperty;
   }

   private void initLppSwitchActivatedProperty() {
      ChangeListener<Boolean> activatedSwitchSelectedChangeListener = this::activatedSwitchSelectedChange;
      this.activatedSwitchProperty.selectedProperty().addListener(activatedSwitchSelectedChangeListener);
   }

   private void initIsTestActivatedProperty() {
      ChangeListener<Boolean> changeListener = this::testActiveStateChanged;
      this.testActiveProperty.addListener(changeListener);
      changeListener.changed(null, null, this.testActiveProperty.get());
   }

   private boolean readBikeLightFromBike() {
      return Objects.nonNull(this.uiParticipantMixin) ? Boolean.TRUE.equals(this.uiParticipantMixin.getBus().read(DP_BIKE_LIGHT)) : false;
   }

   private void updateLightSwitchDeactivationState() {
      this.activatedSwitchProperty.deactivationTextProperty().unbind();
      this.activatedSwitchProperty.deactivationTextProperty().set(null);
      if (Objects.nonNull(this.uiParticipantMixin)) {
         BikeLightConfigurationOem bikeLightConfigurationOem = this.uiParticipantMixin.getBus().read(DP_BIKE_LIGHT_CONFIGURATION_OEM);
         if (Objects.nonNull(bikeLightConfigurationOem)) {
            BikeLightConfigurationEnum bikeLightConfigurationEnum = bikeLightConfigurationOem.getBikeLightConfiguration();
            boolean bikeLightAvailable = Boolean.TRUE.equals(bikeLightConfigurationOem.getBikeLightAvailableOem());
            boolean isConfigurableByIbd = bikeLightConfigurationOem.getBikeLightConfigurable();
            if (isConfigurableByIbd) {
               bikeLightConfigurationEnum = this.uiParticipantMixin.getBus().read(DP_BIKE_LIGHT_CONFIGURATION_IBD);
               bikeLightAvailable = Boolean.TRUE.equals(this.uiParticipantMixin.getBus().read(DP_BIKE_LIGHT_AVAILABLE_IBD));
            }

            this.deactivateSwitchIfNotChangeable(bikeLightConfigurationEnum, bikeLightAvailable, isConfigurableByIbd);
         } else {
            this.activatedSwitchProperty.deactivationTextProperty().bind(this.texts.tooltipSwitchDeactivatedByOem());
         }
      }
   }

   private void deactivateSwitchIfNotChangeable(BikeLightConfigurationEnum bikeLightConfigurationEnum, boolean bikeLightAvailable, boolean isConfigurableByIbd) {
      if (BikeLightConfigurationEnum.LIGHT_ALWAYS_OFF.equals(bikeLightConfigurationEnum)
         || BikeLightConfigurationEnum.LIGHT_ALWAYS_ON.equals(bikeLightConfigurationEnum)
         || !bikeLightAvailable) {
         if (isConfigurableByIbd) {
            this.activatedSwitchProperty.deactivationTextProperty().bind(this.texts.tooltipSwitchDeactivatedByConfiguration());
         } else {
            this.activatedSwitchProperty.deactivationTextProperty().bind(this.texts.tooltipSwitchDeactivatedByOem());
         }
      }
   }

   private String getActivatedSwitchText() {
      return this.activatedSwitchProperty.selectedProperty().get() ? this.texts.switchActivated().get() : this.texts.switchDeactivated().get();
   }

   private boolean getBikeLight() {
      if (Objects.nonNull(this.uiParticipantMixin)) {
         BikeLightConfigurationOem configOem = this.uiParticipantMixin.getBus().read(DP_BIKE_LIGHT_CONFIGURATION_OEM);
         boolean lightOn = this.readBikeLightFromBike();
         if (Objects.isNull(configOem)) {
            return false;
         }

         BikeLightConfigurationEnum lightConfig;
         boolean lightAvailable;
         if (!configOem.getBikeLightConfigurable()) {
            lightConfig = configOem.getBikeLightConfiguration();
            lightAvailable = configOem.getBikeLightAvailableOem();
         } else {
            lightConfig = this.uiParticipantMixin.getBus().read(DP_BIKE_LIGHT_CONFIGURATION_IBD);
            lightAvailable = Boolean.TRUE.equals(this.uiParticipantMixin.getBus().read(DP_BIKE_LIGHT_AVAILABLE_IBD));
         }

         if (Objects.isNull(lightConfig) || BikeLightConfigurationEnum.LIGHT_ALWAYS_OFF.equals(lightConfig) || !lightAvailable) {
            return false;
         } else {
            return BikeLightConfigurationEnum.LIGHT_ALWAYS_ON.equals(lightConfig) ? true : lightOn;
         }
      } else {
         return false;
      }
   }

   private void testActiveStateChanged(ObservableValue<? extends Boolean> observable, Boolean oldValue, Boolean newValue) {
      if (Boolean.TRUE.equals(newValue)) {
         Boolean bikeLight = this.readBikeLightFromBike();
         this.wasLightOnBeforeStart.set(bikeLight);
         this.activatedSwitchProperty.selectedProperty().set(this.getBikeLight());
         if (Objects.nonNull(this.uiParticipantMixin)) {
            this.uiParticipantMixin.subscribeToDataPointFromUi(DP_BIKE_LIGHT_CONFIGURATION_IBD, () -> {
               this.updateLightSwitchDeactivationState();
               this.activatedSwitchProperty.selectedProperty().set(this.getBikeLight());
            });
            this.uiParticipantMixin.subscribeToDataPointFromUi(DP_BIKE_LIGHT_AVAILABLE_IBD, () -> {
               this.updateLightSwitchDeactivationState();
               this.activatedSwitchProperty.selectedProperty().set(this.getBikeLight());
            });
         }

         this.updateLightSwitchDeactivationState();
         this.activatedSwitchProperty.disableProperty().set(false);
         if (!this.activatedSwitchProperty.isDeactivated() && !this.activatedSwitchProperty.selectedProperty().get()) {
            this.activatedSwitchProperty.selectedProperty().set(true);
         }
      } else {
         if (Objects.nonNull(this.uiParticipantMixin)) {
            this.uiParticipantMixin.unsubscribeAllFromDataPoint(DP_BIKE_LIGHT_CONFIGURATION_IBD);
            this.uiParticipantMixin.unsubscribeAllFromDataPoint(DP_BIKE_LIGHT_AVAILABLE_IBD);
         }

         this.activatedSwitchProperty.selectedProperty().set(false);
         this.resetLightStateToStateBeforeTestStarted();
         this.activatedSwitchProperty.disableProperty().set(true);
      }
   }

   private void activatedSwitchSelectedChange(ObservableValue<? extends Boolean> observable, Boolean oldValue, Boolean newValue) {
      if (Objects.nonNull(this.uiParticipantMixin)
         && !this.activatedSwitchProperty.isDisabled()
         && !this.activatedSwitchProperty.isDeactivated()
         && !newValue.equals(this.readBikeLightFromBike())) {
         this.uiParticipantMixin.getBus().rpcSync(DP_BIKE_LIGHT.getSetInBackground(), newValue).handleLeft(errorResult -> {
            LOGGER.error("Following error after put bikeLight: {}", errorResult.toString());
            this.activatedSwitchProperty.selectedProperty().set(oldValue);
         });
      }
   }

   private void resetLightStateToStateBeforeTestStarted() {
      if (!Objects.isNull(this.uiParticipantMixin)) {
         if (this.readBikeLightFromBike() != this.wasLightOnBeforeStart.get()) {
            this.uiParticipantMixin
               .getBus()
               .rpcSync(DP_BIKE_LIGHT.getSetInBackground(), this.wasLightOnBeforeStart.get())
               .handleLeft(errorResult -> LOGGER.error("Unable to reset the bikeLight state back to state before the test started. {}", errorResult.toString()));
         }
      }
   }
}
