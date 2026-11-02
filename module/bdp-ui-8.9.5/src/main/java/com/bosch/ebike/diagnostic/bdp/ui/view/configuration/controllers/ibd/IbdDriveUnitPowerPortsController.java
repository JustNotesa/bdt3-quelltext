package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.ibd;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.Configuration.PowerPortStatus;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.BikeConfigurationData;
import com.bosch.ebike.diagnostic.base.ui.property.BdSwitchProperty;
import com.bosch.ebike.diagnostic.base.ui.style.LanguageWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.base.BaseController;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.details.BikeConfigurationDataWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.driveunit.DriveUnitTileViewModel;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import java.util.List;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.BooleanBinding;

public class IbdDriveUnitPowerPortsController extends WorkshopConfigurationController {
   private final DriveUnitTileViewModel model;
   @Inject
   private SharedProperties sharedProperties;
   @Inject
   private LanguageWrapper languageWrapper;

   @Inject
   public IbdDriveUnitPowerPortsController(@Assisted DriveUnitTileViewModel model) {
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
      this.bindPowerPorts();
      this.bindPowerPortsEnabled();
   }

   private void bindControlVisibility() {
      List<BdSwitchProperty> controls = List.of(this.model.lowPowerPortActiveSwitchProperty(), this.model.highPowerPortActiveSwitchProperty());
      BooleanBinding hasNoMpp = this.hasMultiPurposePortProperty().not();
      controls.forEach(it -> it.visibleProperty().bind(hasNoMpp));
      controls.forEach(it -> it.managedProperty().bind(hasNoMpp));
      this.model.highPowerPortIbdEnableSwitchProperty().visibleProperty().set(false);
      this.model.highPowerPortIbdEnableSwitchProperty().managedProperty().set(false);
      this.model.lowPowerPortIbdEnableSwitchProperty().visibleProperty().set(false);
      this.model.lowPowerPortIbdEnableSwitchProperty().managedProperty().set(false);
   }

   private void bindPowerPorts() {
      this.createBooleanToObjectBinding(
         this.model.lowPowerPortActiveSwitchProperty(), this.getWrapper().lowPowerPortStatusProperty(), PowerPortStatus.ACTIVE, PowerPortStatus.DEACTIVATED
      );
      this.createBooleanToObjectBinding(
         this.model.highPowerPortActiveSwitchProperty(), this.getWrapper().highPowerPortStatusProperty(), PowerPortStatus.ACTIVE, PowerPortStatus.DEACTIVATED
      );
   }

   private void bindPowerPortsEnabled() {
      this.model
         .lowPowerPortActiveSwitchProperty()
         .getDeactivationImpl()
         .deactivationTextProperty()
         .bind(
            Bindings.createStringBinding(
               () -> Boolean.TRUE.equals(this.getWrapper().getLowPowerPortConfigurableIbd())
                  ? null
                  : this.sharedProperties.getTextProperty().lockedByManufacturerTooltip().get(),
               this.getWrapper().lowPowerPortConfigurableIbdProperty(),
               this.languageWrapper.selectedLanguageProperty()
            )
         );
      this.model
         .highPowerPortActiveSwitchProperty()
         .getDeactivationImpl()
         .deactivationTextProperty()
         .bind(
            Bindings.createStringBinding(
               () -> Boolean.TRUE.equals(this.getWrapper().getHighPowerPortConfigurableIbd())
                  ? null
                  : this.sharedProperties.getTextProperty().lockedByManufacturerTooltip().get(),
               this.getWrapper().highPowerPortConfigurableIbdProperty(),
               this.languageWrapper.selectedLanguageProperty()
            )
         );
   }

   public DriveUnitTileViewModel getModel() {
      return this.model;
   }

   public interface Factory {
      IbdDriveUnitPowerPortsController get(DriveUnitTileViewModel model);
   }
}
