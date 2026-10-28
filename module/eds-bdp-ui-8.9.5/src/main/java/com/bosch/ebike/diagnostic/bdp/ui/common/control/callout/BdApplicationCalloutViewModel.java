package com.bosch.ebike.diagnostic.bdp.ui.common.control.callout;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCalloutBase.CalloutType;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.ModuleId;
import com.google.inject.Inject;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;

public class BdApplicationCalloutViewModel implements BdViewModel {
   @Inject
   private BdApplicationCalloutModel model;
   @Inject
   private BdPropertiesFactory propertiesFactory;
   private BdApplicationCalloutTexts textProperties;
   private ObjectProperty<ModuleId> activeModule = new SimpleObjectProperty<>();
   private BdApplicationCalloutProperty pkiWarningCalloutProperty = new BdApplicationCalloutProperty(
      ModuleId.START_CENTER,
      ModuleId.ASSIST_MODES,
      ModuleId.DIAGNOSTIC_OVERVIEW,
      ModuleId.REPORTS,
      ModuleId.BIKE_CONFIGURATION,
      ModuleId.SERVICE_BOOK,
      ModuleId.COMPONENT_TEST,
      ModuleId.SERVICE_INSPECTION,
      ModuleId.DIAGNOSTIC_OVERVIEW
   );
   private BdApplicationCalloutProperty batteryBootloaderCalloutProperty = new BdApplicationCalloutProperty(ModuleId.START_CENTER, ModuleId.DIAGNOSTIC_OVERVIEW);

   public BdApplicationCalloutProperty pkiWarningCalloutProperty() {
      return this.pkiWarningCalloutProperty;
   }

   public BdApplicationCalloutProperty batteryBootloaderCalloutProperty() {
      return this.batteryBootloaderCalloutProperty;
   }

   @Override
   public void init() {
      this.textProperties = this.propertiesFactory.createTextProperties(BdApplicationCalloutTexts.class);
      this.initPkiWarningCallout();
      this.initBatteryBootloaderCallout();
      this.initModuleIdListener();
      this.model.startSubscriptions();
   }

   private void initModuleIdListener() {
      this.activeModule.addListener((observable, oldValue, newValue) -> {
         this.model.stopSubscriptions();
         this.updatePkiWarningSubscription(newValue);
         this.updateBatteryBootloaderSubscription(newValue);
      });
   }

   private void initPkiWarningCallout() {
      this.pkiWarningCalloutProperty.typeProperty().set(CalloutType.WARNING);
   }

   private void updatePkiWarningSubscription(ModuleId module) {
      this.pkiWarningCalloutProperty.visibleProperty().set(false);
      if (module != null && this.pkiWarningCalloutProperty.isModuleSupported(module)) {
         this.model.startPkiWarningSubscription(this.pkiWarningCalloutProperty);
      }
   }

   private void initBatteryBootloaderCallout() {
      this.batteryBootloaderCalloutProperty.typeProperty().set(CalloutType.WARNING);
      this.batteryBootloaderCalloutProperty.labelTextProperty().bind(this.textProperties.batteryInBootloaderDetected());
      this.batteryBootloaderCalloutProperty.managedProperty().bind(this.model.getBatteryInBootloaderProperty());
      this.batteryBootloaderCalloutProperty.visibleProperty().bind(this.model.getBatteryInBootloaderProperty());
   }

   private void updateBatteryBootloaderSubscription(ModuleId module) {
      if (module != null && this.batteryBootloaderCalloutProperty.isModuleSupported(module)) {
         this.model.startBatteryBootloaderSubscription();
      }
   }

   public void setModuleId(ModuleId module) {
      this.activeModule.set(module);
   }
}
