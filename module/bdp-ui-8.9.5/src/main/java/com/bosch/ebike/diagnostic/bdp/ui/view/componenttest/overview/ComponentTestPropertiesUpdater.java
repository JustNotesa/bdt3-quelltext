package com.bosch.ebike.diagnostic.bdp.ui.view.componenttest.overview;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ComponentStateWrapper;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ComponentTestState;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.DeviceIdentifier;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.ComponentIssueDetails.Severity;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.componenttile.ComponentTileIconsVisibility;
import com.bosch.ebike.diagnostic.bdp.ui.control.componenttile.ComponentTileViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.control.templatetiles.TestTileProperty;
import com.bosch.ebike.diagnostic.bdp.ui.view.componenttest.model.ActuatorTestModel;
import com.bosch.ebike.diagnostic.common.common.data.EConnectedState;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import java.util.HashMap;
import java.util.Map;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import org.jetbrains.annotations.Nullable;

public class ComponentTestPropertiesUpdater {
   private final BooleanProperty atLeastOneTestFinished = new SimpleBooleanProperty(false);
   private final BooleanProperty atLeastOneTestRunning = new SimpleBooleanProperty(false);
   private final BooleanProperty atLeastOneOwnerComponentDisconnected = new SimpleBooleanProperty(false);
   private Boolean atLeastOneTestFinishedBatteryKeys = false;
   private Boolean atLeastOneTestFinishedBatteryLED = false;
   private Boolean atLeastOneTestFinishedBrcKeys = false;
   private final Map<DeviceIdentifier, Boolean> miniRemoteKeysToAtLeastOneTestFinished = new HashMap<>();
   private final Map<DeviceIdentifier, Boolean> miniRemoteKeysToAtLeastOneTestRunning = new HashMap<>();
   private final Map<DeviceIdentifier, Boolean> miniRemoteKeysToatLeastOneOwnerComponentDisconnected = new HashMap<>();
   private Boolean atLeastOneTestFinishedBrcLED = false;
   private Boolean atLeastOneTestFinishedBrcLCD = false;
   private Boolean atLeastOneTestFinishedAmbientLightSensor = false;
   private Boolean atLeastOneTestFinishedRimSensor = false;
   private Boolean atLeastOneTestFinishedReedSensor = false;
   private Boolean atLeastOneTestFinishedAbsRearSensor = false;
   private Boolean atLeastOneTestFinishedAbsWssSensor = false;
   private Boolean atLeastOneTestFinishedLightPowerPort = false;
   private Boolean atLeastOneTestRunningBatteryKeys = false;
   private Boolean atLeastOneTestRunningBatteryLED = false;
   private Boolean atLeastOneTestRunningBrcKeys = false;
   private Boolean atLeastOneTestRunningBrcLED = false;
   private Boolean atLeastOneTestRunningBrcLCD = false;
   private Boolean atLeastOneTestRunningAmbientLightSensor = false;
   private Boolean atLeastOneTestRunningRimSensor = false;
   private Boolean atLeastOneTestRunningReedSensor = false;
   private Boolean atLeastOneTestRunningAbsRearSensor = false;
   private Boolean atLeastOneTestRunningAbsWssSensor = false;
   private Boolean atLeastOneTestRunningLightPowerPort = false;
   private Boolean atLeastOneOwnerComponentDisconnectedBatteryKeys = false;
   private Boolean atLeastOneOwnerComponentDisconnectedBatteryLED = false;
   private Boolean atLeastOneOwnerComponentDisconnectedBrcKeys = false;
   private Boolean atLeastOneOwnerComponentDisconnectedBrcLED = false;
   private Boolean atLeastOneOwnerComponentDisconnectedBrcLCD = false;
   private Boolean atLeastOneOwnerComponentDisconnectedAmbientLightSensor = false;
   private Boolean atLeastOneOwnerComponentDisconnectedRimSensor = false;
   private Boolean atLeastOneOwnerComponentDisconnectedReedSensor = false;
   private Boolean atLeastOneOwnerComponentDisconnectedAbsRearSensor = false;
   private Boolean atLeastOneOwnerComponentDisconnectedAbsWssSensor = false;
   private Boolean atLeastOneOwnerComponentDisconnectedLightPowerPort = false;

   protected void updateAtLeastOneTestFinishedAndRunningProperties(
      ComponentTileViewModel componentTileViewModel, TestTileProperty.TestTypeVariant testTypeVariant, DeviceIdentifier deviceId
   ) {
      Runnable updateTileStateAndConnectionChanges = () -> this.handleTileStateChange(
         componentTileViewModel.tileProperty().tileState().get(),
         componentTileViewModel.tileProperty().componentConnectedProperty().get(),
         componentTileViewModel,
         testTypeVariant,
         deviceId
      );
      ListenerHandle.createReadableFor(componentTileViewModel.tileProperty().tileState(), updateTileStateAndConnectionChanges).readAndSubscribe();
      ListenerHandle.createReadableFor(componentTileViewModel.tileProperty().componentConnectedProperty(), updateTileStateAndConnectionChanges)
         .readAndSubscribe();
   }

   private void handleTileStateChange(
      ComponentStateWrapper tileState,
      EConnectedState ownerComponentConnectedState,
      ComponentTileViewModel componentTileViewModel,
      TestTileProperty.TestTypeVariant testTypeVariant,
      @Nullable DeviceIdentifier deviceId
   ) {
      boolean isOwnerComponentDisconnected = !EConnectedState.APPLICATION.equals(ownerComponentConnectedState);
      if (testTypeVariant != null) {
         switch (testTypeVariant) {
            case KEYS:
               if (this.isForMiniRemote(componentTileViewModel) && deviceId != null) {
                  boolean hasFinished = tileState.hasState(ComponentTestState.TESTS_COMPLETE);
                  boolean isRunning = tileState.hasState(ComponentTestState.TEST_RUNNING);
                  this.miniRemoteKeysToAtLeastOneTestFinished.put(deviceId, hasFinished);
                  this.miniRemoteKeysToAtLeastOneTestRunning.put(deviceId, isRunning);
                  this.miniRemoteKeysToatLeastOneOwnerComponentDisconnected.put(deviceId, isOwnerComponentDisconnected);
               } else if (this.isForBrc(componentTileViewModel)) {
                  this.atLeastOneTestFinishedBrcKeys = tileState.hasState(ComponentTestState.TESTS_COMPLETE);
                  this.atLeastOneTestRunningBrcKeys = tileState.hasState(ComponentTestState.TEST_RUNNING);
                  this.atLeastOneOwnerComponentDisconnectedBrcKeys = isOwnerComponentDisconnected;
               } else {
                  this.atLeastOneTestFinishedBatteryKeys = tileState.hasState(ComponentTestState.TESTS_COMPLETE);
                  this.atLeastOneTestRunningBatteryKeys = tileState.hasState(ComponentTestState.TEST_RUNNING);
                  this.atLeastOneOwnerComponentDisconnectedBatteryKeys = isOwnerComponentDisconnected;
               }
               break;
            case LED:
               if (this.isForBrc(componentTileViewModel)) {
                  this.atLeastOneTestFinishedBrcLED = tileState.hasState(ComponentTestState.TESTS_COMPLETE);
                  this.atLeastOneTestRunningBrcLED = tileState.hasState(ComponentTestState.TEST_RUNNING);
                  this.atLeastOneOwnerComponentDisconnectedBrcLED = isOwnerComponentDisconnected;
               } else {
                  this.atLeastOneTestFinishedBatteryLED = tileState.hasState(ComponentTestState.TESTS_COMPLETE);
                  this.atLeastOneTestRunningBatteryLED = tileState.hasState(ComponentTestState.TEST_RUNNING);
                  this.atLeastOneOwnerComponentDisconnectedBatteryLED = isOwnerComponentDisconnected;
               }
               break;
            case LCD:
               this.atLeastOneTestFinishedBrcLCD = tileState.hasState(ComponentTestState.TESTS_COMPLETE);
               this.atLeastOneTestRunningBrcLCD = tileState.hasState(ComponentTestState.TEST_RUNNING);
               this.atLeastOneOwnerComponentDisconnectedBrcLCD = isOwnerComponentDisconnected;
               break;
            case AMBIENT_LIGHT_SENSOR:
               this.atLeastOneTestFinishedAmbientLightSensor = tileState.hasState(ComponentTestState.TESTS_COMPLETE);
               this.atLeastOneTestRunningAmbientLightSensor = tileState.hasState(ComponentTestState.TEST_RUNNING);
               this.atLeastOneOwnerComponentDisconnectedAmbientLightSensor = isOwnerComponentDisconnected;
               break;
            case RIM_SENSOR:
               this.atLeastOneTestFinishedRimSensor = tileState.hasState(ComponentTestState.TESTS_COMPLETE);
               this.atLeastOneTestRunningRimSensor = tileState.hasState(ComponentTestState.TEST_RUNNING);
               this.atLeastOneOwnerComponentDisconnectedRimSensor = isOwnerComponentDisconnected;
               break;
            case REED_SENSOR:
               this.atLeastOneTestFinishedReedSensor = tileState.hasState(ComponentTestState.TESTS_COMPLETE);
               this.atLeastOneTestRunningReedSensor = tileState.hasState(ComponentTestState.TEST_RUNNING);
               this.atLeastOneOwnerComponentDisconnectedReedSensor = isOwnerComponentDisconnected;
               break;
            case LIGHT_POWER_PORT:
               this.atLeastOneTestFinishedLightPowerPort = tileState.hasState(ComponentTestState.TESTS_COMPLETE);
               this.atLeastOneTestRunningLightPowerPort = tileState.hasState(ComponentTestState.TEST_RUNNING);
               this.atLeastOneOwnerComponentDisconnectedLightPowerPort = isOwnerComponentDisconnected;
               break;
            case ABS_REAR_SENSOR:
               this.atLeastOneTestFinishedAbsRearSensor = tileState.hasState(ComponentTestState.TESTS_COMPLETE);
               this.atLeastOneTestRunningAbsRearSensor = tileState.hasState(ComponentTestState.TEST_RUNNING);
               this.atLeastOneOwnerComponentDisconnectedAbsRearSensor = isOwnerComponentDisconnected;
               break;
            case ABS_WSS:
               this.atLeastOneTestFinishedAbsWssSensor = tileState.hasState(ComponentTestState.TESTS_COMPLETE);
               this.atLeastOneTestRunningAbsWssSensor = tileState.hasState(ComponentTestState.TEST_RUNNING);
               this.atLeastOneOwnerComponentDisconnectedAbsWssSensor = isOwnerComponentDisconnected;
         }
      }

      boolean atLeastOneTestFinishedMiniRemoteKeys = this.miniRemoteKeysToAtLeastOneTestFinished.values().stream().anyMatch(Boolean::booleanValue);
      boolean atLeastOneTestRunningMiniRemoteKeys = this.miniRemoteKeysToAtLeastOneTestRunning.values().stream().anyMatch(Boolean::booleanValue);
      boolean atLeastOneOwnerComponentDisconnectedMiniRemoteKeys = this.miniRemoteKeysToatLeastOneOwnerComponentDisconnected
         .values()
         .stream()
         .anyMatch(Boolean::booleanValue);
      this.atLeastOneTestFinished
         .set(
            this.atLeastOneTestFinishedBatteryKeys
               || this.atLeastOneTestFinishedBrcKeys
               || atLeastOneTestFinishedMiniRemoteKeys
               || this.atLeastOneTestFinishedBrcLED
               || this.atLeastOneTestFinishedBrcLCD
               || this.atLeastOneTestFinishedBatteryLED
               || this.atLeastOneTestFinishedAmbientLightSensor
               || this.atLeastOneTestFinishedRimSensor
               || this.atLeastOneTestFinishedReedSensor
               || this.atLeastOneTestFinishedLightPowerPort
               || this.atLeastOneTestFinishedAbsRearSensor
               || this.atLeastOneTestFinishedAbsWssSensor
         );
      this.atLeastOneTestRunning
         .set(
            this.atLeastOneTestRunningBrcKeys
               || atLeastOneTestRunningMiniRemoteKeys
               || this.atLeastOneTestRunningBrcLED
               || this.atLeastOneTestRunningBrcLCD
               || this.atLeastOneTestRunningBatteryLED
               || this.atLeastOneTestRunningBatteryKeys
               || this.atLeastOneTestRunningAmbientLightSensor
               || this.atLeastOneTestRunningRimSensor
               || this.atLeastOneTestRunningReedSensor
               || this.atLeastOneTestRunningLightPowerPort
               || this.atLeastOneTestRunningAbsRearSensor
               || this.atLeastOneTestRunningAbsWssSensor
         );
      this.atLeastOneOwnerComponentDisconnected
         .set(
            this.atLeastOneOwnerComponentDisconnectedBrcKeys
               || atLeastOneOwnerComponentDisconnectedMiniRemoteKeys
               || this.atLeastOneOwnerComponentDisconnectedBrcLED
               || this.atLeastOneOwnerComponentDisconnectedBrcLCD
               || this.atLeastOneOwnerComponentDisconnectedBatteryLED
               || this.atLeastOneOwnerComponentDisconnectedBatteryKeys
               || this.atLeastOneOwnerComponentDisconnectedAmbientLightSensor
               || this.atLeastOneOwnerComponentDisconnectedRimSensor
               || this.atLeastOneOwnerComponentDisconnectedReedSensor
               || this.atLeastOneOwnerComponentDisconnectedLightPowerPort
               || this.atLeastOneOwnerComponentDisconnectedAbsRearSensor
               || this.atLeastOneOwnerComponentDisconnectedAbsWssSensor
         );
   }

   private boolean isForMiniRemote(ComponentTileViewModel componentTileViewModel) {
      return componentTileViewModel.tileProperty().componentTypeVariantProperty().get() == TYPE_VARIANT.BOSCH_BLE_DEVICE_BRC3300
         || componentTileViewModel.tileProperty().componentTypeVariantProperty().get() == TYPE_VARIANT.BOSCH_BLE_DEVICE_BRC3310;
   }

   private boolean isForBrc(ComponentTileViewModel componentTileViewModel) {
      return RemoteControl.INSTANCE.equals(componentTileViewModel.getDiagnosable());
   }

   protected void updateTileStateAndIconVisibilityProperties(ComponentTileViewModel componentTileViewModel, ActuatorTestModel actuatorTestModel) {
      ListenerHandle.<ActuatorTestModel.ComponentTestState>createReadableFor(actuatorTestModel.getTestStatusProperty(), newValue -> {
         boolean componentHasErrorIconVisibility = false;
         boolean componentValidStatusIconVisibility = false;
         ComponentTestState tileState;
         switch (newValue) {
            case NOT_YET_TESTED:
               tileState = ComponentTestState.NOT_TESTED;
               break;
            case TEST_SUCCESSFUL:
               tileState = ComponentTestState.TESTS_COMPLETE;
               componentValidStatusIconVisibility = true;
               break;
            case TEST_FAILED:
               tileState = ComponentTestState.TESTS_COMPLETE;
               componentHasErrorIconVisibility = true;
               break;
            case TEST_RUNNING:
               tileState = ComponentTestState.TEST_RUNNING;
               break;
            default:
               return;
         }

         componentTileViewModel.tileProperty().tileState().setValue(new ComponentStateWrapper(tileState));
         ComponentTileIconsVisibility componentTileIconsVisibility = componentTileViewModel.getComponentTileIconsVisibility();
         componentTileIconsVisibility.getSeverityIconVisibility().getIconVisibility(Severity.ERROR).set(componentHasErrorIconVisibility);
         componentTileIconsVisibility.getOkIconVisible().set(componentValidStatusIconVisibility);
      }).readAndSubscribe();
   }

   public boolean isAtLeastOneTestFinished() {
      return this.atLeastOneTestFinished.get();
   }

   public BooleanProperty atLeastOneTestFinishedProperty() {
      return this.atLeastOneTestFinished;
   }

   public boolean isAtLeastOneTestRunning() {
      return this.atLeastOneTestRunning.get();
   }

   public BooleanProperty atLeastOneTestRunningProperty() {
      return this.atLeastOneTestRunning;
   }

   public ReadOnlyBooleanProperty atLeastOneOwnerComponentDisconnectedProperty() {
      return this.atLeastOneOwnerComponentDisconnected;
   }
}
