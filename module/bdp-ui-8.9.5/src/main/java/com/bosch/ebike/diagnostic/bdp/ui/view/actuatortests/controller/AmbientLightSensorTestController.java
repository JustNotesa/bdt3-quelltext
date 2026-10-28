package com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.controller;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.google.inject.Inject;
import java.util.Objects;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.beans.property.ReadOnlyStringProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class AmbientLightSensorTestController {
   @Inject
   private UiParticipantMixin uiParticipantMixin;
   @Inject
   private Settings settings;
   private final BooleanProperty darkenRecognizedProperty = new SimpleBooleanProperty(false);
   private final BooleanProperty illuminateRecognizedProperty = new SimpleBooleanProperty(false);
   private final StringProperty brightnesProperty = new SimpleStringProperty("-");

   public void startTest() {
      this.brightnesProperty.setValue("-");
      this.darkenRecognizedProperty.setValue(false);
      this.illuminateRecognizedProperty.setValue(false);
      this.uiParticipantMixin
         .subscribeToDataPointAndReadFromUi(RemoteControl.INSTANCE.getDataPoints().getAmbientBrightness(), this::ambientLightBrightnesChange);
   }

   public void stopTest() {
      this.uiParticipantMixin.unsubscribeAllFromDataPoint(RemoteControl.INSTANCE.getDataPoints().getAmbientBrightness());
      this.brightnesProperty.setValue("-");
   }

   public ReadOnlyBooleanProperty darkenRecognizedProperty() {
      return this.darkenRecognizedProperty;
   }

   public ReadOnlyBooleanProperty illuminateRecognizedProperty() {
      return this.illuminateRecognizedProperty;
   }

   public ReadOnlyStringProperty brightnesProperty() {
      return this.brightnesProperty;
   }

   private void ambientLightBrightnesChange(Integer brightness) {
      if (Objects.isNull(brightness)) {
         this.brightnesProperty.setValue("null");
      } else {
         this.brightnesProperty.setValue(brightness.toString());
         Integer illuminateThreshold = this.settings.get(Setting.ActuatortestAlsIlluminateThreshold);
         Integer darkenThreshold = this.settings.get(Setting.ActuatortestAlsDarkenThreshold);
         if (brightness > illuminateThreshold) {
            this.illuminateRecognizedProperty.setValue(Boolean.TRUE);
            this.darkenRecognizedProperty.setValue(Boolean.FALSE);
         } else if (brightness < darkenThreshold) {
            this.illuminateRecognizedProperty.setValue(Boolean.FALSE);
            this.darkenRecognizedProperty.setValue(Boolean.TRUE);
         } else {
            this.illuminateRecognizedProperty.setValue(Boolean.FALSE);
            this.darkenRecognizedProperty.setValue(Boolean.FALSE);
         }
      }
   }
}
