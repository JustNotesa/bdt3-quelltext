package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.oem;

import com.bosch.ebike.bes3.messagebus.SpeedSourceConfigurationEnumType.SpeedSourceConfigurationEnum;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.Configuration.PowerPortStatus;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.property.BdSwitchProperty;
import com.bosch.ebike.diagnostic.base.ui.style.LanguageWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ConfigurationDetails;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.base.BaseController;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.driveunit.DriveUnitTileViewModel;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import java.util.List;
import java.util.regex.Pattern;
import javafx.beans.binding.BooleanBinding;

public class OemDriveUnitPowerPortsController extends ConfigurationDetailsController {
   @Inject
   protected BdPropertiesFactory propertiesFactory;
   @Inject
   private LanguageWrapper language;
   protected final DriveUnitTileViewModel model;
   protected static final Pattern sPedelecPattern = Pattern.compile("BDU3.8.");

   @Inject
   protected OemDriveUnitPowerPortsController(@Assisted DriveUnitTileViewModel model) {
      this.model = model;
   }

   @Override
   public void initBindings() {
      super.initBindings();
      this.bindControlVisibility();
      this.bindLowPowerPort();
      this.bindLowPowerPortEnabled();
      this.bindHighPowerPort();
      this.bindLowPowerPortEditableByIbd();
      this.bindHighPowerPortEditableByIbd();
      this.bindHighPowerPortEnabled();
   }

   @Override
   protected List<BaseController<ConfigurationDetails, ConfigurationDetailsWrapper>> getChildren() {
      return List.of();
   }

   public DriveUnitTileViewModel getModel() {
      return this.model;
   }

   private void bindControlVisibility() {
      List<BdSwitchProperty> controls = List.of(
         this.model.lowPowerPortActiveSwitchProperty(),
         this.model.lowPowerPortIbdEnableSwitchProperty(),
         this.model.highPowerPortActiveSwitchProperty(),
         this.model.highPowerPortIbdEnableSwitchProperty()
      );
      BooleanBinding hasNoMpp = this.hasMultiPurposePortProperty().not();
      controls.forEach(it -> it.visibleProperty().bind(hasNoMpp));
      controls.forEach(it -> it.managedProperty().bind(hasNoMpp));
   }

   private void bindLowPowerPort() {
      this.createBooleanToObjectBinding(
         this.model.lowPowerPortActiveSwitchProperty(), this.getWrapper().lowPowerPortStatusProperty(), PowerPortStatus.ACTIVE, PowerPortStatus.DEACTIVATED
      );
   }

   private void bindLowPowerPortEditableByIbd() {
      this.model.lowPowerPortIbdEnableSwitchProperty().selectedProperty().bindBidirectional(this.getWrapper().lowPowerPortConfigurableIbdProperty());
   }

   private void bindLowPowerPortEnabled() {
      this.getModel().lowPowerPortActiveSwitchProperty().disableProperty().addListener((o, ov, isDisabled) -> {
         if (ov != null && isDisabled != null && !ov.equals(isDisabled)) {
            this.getModel().lowPowerPortActiveSwitchProperty().selectedProperty().set(isDisabled);
         }
      });
      this.getModel().lowPowerPortIbdEnableSwitchProperty().disableProperty().addListener((o, ov, isDisabled) -> {
         if (ov != null && isDisabled != null && !ov.equals(isDisabled)) {
            this.getModel().lowPowerPortIbdEnableSwitchProperty().selectedProperty().set(!isDisabled);
         }
      });
      this.getWrapper().speedSourceProperty().addListener((observable, oldValue, newValue) -> this.evaluateLowPowerPortEnabled());
      this.getWrapper().secondSpeedSourceProperty().addListener((observable, oldValue, newValue) -> this.evaluateLowPowerPortEnabled());
      this.evaluateLowPowerPortEnabled();
   }

   private void evaluateLowPowerPortEnabled() {
      SpeedSourceConfigurationEnum ss1 = this.getWrapper().speedSourceProperty().get();
      SpeedSourceConfigurationEnum ss2 = this.getWrapper().secondSpeedSourceProperty().get();
      if (ss1 != SpeedSourceConfigurationEnum.REED && ss2 != SpeedSourceConfigurationEnum.REED) {
         this.getModel().lowPowerPortActiveSwitchProperty().disableProperty().setValue(false);
         this.getModel().lowPowerPortIbdEnableSwitchProperty().disableProperty().setValue(false);
      } else {
         this.getModel().lowPowerPortActiveSwitchProperty().disableProperty().setValue(true);
         this.getModel().lowPowerPortIbdEnableSwitchProperty().disableProperty().setValue(true);
      }
   }

   private void bindHighPowerPort() {
      this.createBooleanToObjectBinding(
         this.model.highPowerPortActiveSwitchProperty(), this.getWrapper().highPowerPortStatusProperty(), PowerPortStatus.ACTIVE, PowerPortStatus.DEACTIVATED
      );
   }

   private void bindHighPowerPortEditableByIbd() {
      this.model.highPowerPortIbdEnableSwitchProperty().selectedProperty().bindBidirectional(this.getWrapper().highPowerPortConfigurableIbdProperty());
   }

   private void bindHighPowerPortEnabled() {
      this.getModel().highPowerPortActiveSwitchProperty().disableProperty().addListener((o, ov, isDisabled) -> {
         if (ov != null && isDisabled != null && !ov.equals(isDisabled)) {
            this.getModel().highPowerPortActiveSwitchProperty().selectedProperty().set(isDisabled);
         }
      });
      this.getModel().highPowerPortIbdEnableSwitchProperty().disableProperty().addListener((o, ov, isDisabled) -> {
         if (ov != null && isDisabled != null && !ov.equals(isDisabled)) {
            this.getModel().highPowerPortIbdEnableSwitchProperty().selectedProperty().set(!isDisabled);
         }
      });
      this.getWrapper().absBuiltInProperty().addListener((observable, oldValue, newValue) -> this.evaluateHighPowerPortEnabled());
      this.evaluateHighPowerPortEnabled();
   }

   private void evaluateHighPowerPortEnabled() {
      Boolean absBuiltIn = this.getWrapper().absBuiltInProperty().getValue();
      if (Boolean.TRUE.equals(absBuiltIn)) {
         this.getModel().highPowerPortActiveSwitchProperty().disableProperty().setValue(true);
         this.getModel().highPowerPortIbdEnableSwitchProperty().disableProperty().setValue(true);
      } else {
         this.getModel().highPowerPortActiveSwitchProperty().disableProperty().setValue(false);
         this.getModel().highPowerPortIbdEnableSwitchProperty().disableProperty().setValue(false);
      }
   }

   public interface Factory {
      OemDriveUnitPowerPortsController get(DriveUnitTileViewModel model);
   }
}
