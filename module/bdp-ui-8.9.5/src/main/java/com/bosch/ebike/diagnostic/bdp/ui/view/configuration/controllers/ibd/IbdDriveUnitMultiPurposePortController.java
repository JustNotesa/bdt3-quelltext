package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.ibd;

import com.bosch.ebike.bes3.messagebus.SpeedSourceConfigurationEnumType.SpeedSourceConfigurationEnum;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.MultiPurposePortStatus;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.BikeConfigurationData;
import com.bosch.ebike.diagnostic.base.ui.control.dropdown.BdDropDownProperty;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.style.LanguageWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.base.BaseController;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.details.BikeConfigurationDataWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.details.BikeConfigurationDetailsI18n;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.driveunit.DriveUnitTileViewModel;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import java.util.HashSet;
import java.util.List;
import javafx.beans.binding.Bindings;
import javafx.collections.FXCollections;

public class IbdDriveUnitMultiPurposePortController extends WorkshopConfigurationController {
   private final DriveUnitTileViewModel model;
   @Inject
   private SharedProperties sharedProperties;
   @Inject
   private LanguageWrapper languageWrapper;
   @Inject
   private BikeConfigurationDetailsI18n translator;

   @Inject
   public IbdDriveUnitMultiPurposePortController(@Assisted DriveUnitTileViewModel model) {
      this.model = model;
   }

   @Override
   protected List<? extends BaseController<BikeConfigurationData, BikeConfigurationDataWrapper>> getChildren() {
      return List.of();
   }

   @Override
   protected void initBindings() {
      super.initBindings();
      this.bindControlVisibility();
      this.bindPowerPort();
      this.bindPowerPortEnabled();
   }

   private void bindControlVisibility() {
      List<BdDropDownProperty<MultiPurposePortStatus>> controls = List.of(this.getModel().multiPurposePortDropDownProperty());
      controls.forEach(it -> it.visibleProperty().bind(this.hasMultiPurposePortProperty()));
      controls.forEach(it -> it.managedProperty().bind(this.hasMultiPurposePortProperty()));
      this.getModel().multiPurposePortIbdEnableSwitchProperty().visibleProperty().set(false);
      this.getModel().multiPurposePortIbdEnableSwitchProperty().managedProperty().set(false);
   }

   private void bindPowerPort() {
      this.getModel().multiPurposePortDropDownProperty().setItemTranslator(this.translator::translate);
      this.getModel().multiPurposePortDropDownProperty().itemsProperty().set(FXCollections.observableArrayList(MultiPurposePortStatus.values()));
      ListenerHandle.createReadableFor(this.getWrapper().speedSourceProperty(), this::setMppItems).subscribe();
      ListenerHandle.createReadableFor(this.getWrapper().secondSpeedSourceProperty(), this::setMppItems).readAndSubscribe();
      this.getModel().multiPurposePortDropDownProperty().valueProperty().bindBidirectional(this.getWrapper().multiPurposePortStatusProperty());
   }

   private void setMppItems() {
      HashSet<SpeedSourceConfigurationEnum> speedSourceSettings = new HashSet<>();
      speedSourceSettings.add(this.getWrapper().getSpeedSource());
      speedSourceSettings.add(this.getWrapper().getSecondSpeedSource());
      List<MultiPurposePortStatus> mppValues;
      if (speedSourceSettings.contains(SpeedSourceConfigurationEnum.REED)) {
         mppValues = List.of(MultiPurposePortStatus.DEACTIVATED, MultiPurposePortStatus.LIGHT);
      } else {
         mppValues = List.of(MultiPurposePortStatus.DEACTIVATED, MultiPurposePortStatus.THIRD_PARTY, MultiPurposePortStatus.LIGHT);
      }

      synchronizeListContent(this.getModel().multiPurposePortDropDownProperty().itemsProperty().get(), mppValues);
   }

   private void bindPowerPortEnabled() {
      this.getModel()
         .multiPurposePortDropDownProperty()
         .getDeactivationImpl()
         .deactivationTextProperty()
         .bind(
            Bindings.createStringBinding(
               () -> Boolean.TRUE.equals(this.getWrapper().isMultiPurposePortConfigurableIbd())
                  ? null
                  : this.sharedProperties.getTextProperty().lockedByManufacturerTooltip().get(),
               this.getWrapper().multiPurposePortConfigurableIbdProperty(),
               this.languageWrapper.selectedLanguageProperty()
            )
         );
   }

   public DriveUnitTileViewModel getModel() {
      return this.model;
   }

   public interface Factory {
      IbdDriveUnitMultiPurposePortController get(DriveUnitTileViewModel model);
   }
}
