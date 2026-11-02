package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.shared;

import com.bosch.ebike.bes3.messagebus.BikeLightConfigurationEnumType.BikeLightConfigurationEnum;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.MultiPurposePortStatus;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;

public interface Light {
   default boolean isLightAttached() {
      return this.lightAttachedProperty().get();
   }

   BooleanProperty lightAttachedProperty();

   default void setLightAttached(boolean lightAttached) {
      this.lightAttachedProperty().set(lightAttached);
   }

   default BikeLightConfigurationEnum getLightStatus() {
      return this.lightStatusProperty().get();
   }

   ObjectProperty<BikeLightConfigurationEnum> lightStatusProperty();

   default void setLightStatus(BikeLightConfigurationEnum lightStatus) {
      this.lightStatusProperty().set(lightStatus);
   }

   default double getLightPower() {
      return this.lightPowerProperty().get();
   }

   ObjectProperty<Double> lightPowerProperty();

   default void setLightPower(double lightPower) {
      this.lightPowerProperty().set(lightPower);
   }

   default Boolean getLightConfigurableIbd() {
      return this.lightConfigurableIbdProperty().get();
   }

   ObjectProperty<Boolean> lightConfigurableIbdProperty();

   default void setLightConfigurableIbd(Boolean lightConfigurableIbd) {
      this.lightConfigurableIbdProperty().set(lightConfigurableIbd);
   }

   default MultiPurposePortStatus getMultiPurposePortStatus() {
      return this.multiPurposePortStatusProperty().get();
   }

   ObjectProperty<MultiPurposePortStatus> multiPurposePortStatusProperty();

   default void setMultiPurposePortStatus(MultiPurposePortStatus value) {
      this.multiPurposePortStatusProperty().set(value);
   }

   Boolean isMultiPurposePortConfigurableIbd();

   ObjectProperty<Boolean> multiPurposePortConfigurableIbdProperty();

   void setMultiPurposePortConfigurableIbd(Boolean multiPurposePortConfigurableIbd);
}
