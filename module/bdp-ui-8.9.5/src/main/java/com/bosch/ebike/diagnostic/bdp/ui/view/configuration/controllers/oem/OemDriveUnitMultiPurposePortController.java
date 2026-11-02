package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.oem;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.MultiPurposePortStatus;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlNodeImpl;
import com.bosch.ebike.diagnostic.base.ui.style.LanguageWrapper;
import com.bosch.ebike.diagnostic.base.ui.util.BindingUtils;
import com.bosch.ebike.diagnostic.bdp.ui.data.ConfigurationDetailsI18n;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ConfigurationDetails;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.base.BaseController;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.driveunit.DriveUnitTileViewModel;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import java.util.List;
import javafx.beans.binding.BooleanExpression;
import javafx.collections.FXCollections;

public class OemDriveUnitMultiPurposePortController extends ConfigurationDetailsController {
   private final DriveUnitTileViewModel model;
   @Inject
   private ConfigurationDetailsI18n configurationDetailsI18n;
   @Inject
   private LanguageWrapper language;

   @Inject
   private OemDriveUnitMultiPurposePortController(@Assisted DriveUnitTileViewModel model) {
      this.model = model;
   }

   @Override
   protected List<? extends BaseController<ConfigurationDetails, ConfigurationDetailsWrapper>> getChildren() {
      return List.of();
   }

   @Override
   protected void initBindings() {
      super.initBindings();
      this.bindValidity();
      this.bindControlVisibility();
      this.bindStatus();
      this.bindEnableIbd();
   }

   private void bindValidity() {
      BooleanExpression mppDropDownValid = this.addInvalidInputListener(
         this.getModel().multiPurposePortDropDownProperty(),
         BindingUtils.createWhenThenBinding(this.hasMultiPurposePortProperty(), this.getWrapper().multiPurposePortStatusProperty().isNotNull()),
         this.getModel().getTextProperties().mustNotBeEmpty()
      );
      this.selfIsValid.bind(mppDropDownValid);
   }

   private void bindControlVisibility() {
      List controls = List.of(this.getModel().multiPurposePortDropDownProperty(), this.getModel().multiPurposePortIbdEnableSwitchProperty());
      controls.forEach(it -> ((ControlNodeImpl)it).visibleProperty().bind(this.hasMultiPurposePortProperty()));
      controls.forEach(it -> ((ControlNodeImpl)it).managedProperty().bind(this.hasMultiPurposePortProperty()));
   }

   private void bindStatus() {
      this.getModel().multiPurposePortDropDownProperty().setItemTranslator(this.configurationDetailsI18n::translate);
      this.getModel().multiPurposePortDropDownProperty().itemsProperty().set(FXCollections.observableArrayList(MultiPurposePortStatus.values()));
      this.getModel().multiPurposePortDropDownProperty().valueProperty().bindBidirectional(this.getWrapper().multiPurposePortStatusProperty());
   }

   private void bindEnableIbd() {
      this.getModel()
         .multiPurposePortIbdEnableSwitchProperty()
         .selectedProperty()
         .bindBidirectional(this.getWrapper().multiPurposePortConfigurableIbdProperty());
   }

   public DriveUnitTileViewModel getModel() {
      return this.model;
   }

   public interface Factory {
      OemDriveUnitMultiPurposePortController get(DriveUnitTileViewModel model);
   }
}
