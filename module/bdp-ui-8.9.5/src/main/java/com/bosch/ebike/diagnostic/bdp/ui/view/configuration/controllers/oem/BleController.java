package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.oem;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.Firmware;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.ProductionContainerData;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ConfigurationDetails;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.base.BaseController;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.ble.BleTileViewModel;
import com.bosch.ebike.diagnostic.common.common.util.SemverUtils;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import com.vdurmont.semver4j.Semver;
import java.util.List;
import java.util.Optional;
import javafx.beans.binding.BooleanExpression;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;

public class BleController extends ConfigurationDetailsController {
   private final BleTileViewModel model;
   private short previousNumberOfBleDevices = 1;
   private BooleanProperty isReleaseSetBleCompatibleProperty = new SimpleBooleanProperty();

   @Inject
   public BleController(@Assisted BleTileViewModel model) {
      this.model = model;
   }

   @Override
   protected List<? extends BaseController<ConfigurationDetails, ConfigurationDetailsWrapper>> getChildren() {
      return List.of();
   }

   @Override
   public void initBindings() {
      super.initBindings();
      this.bindConnectBleDevices();
      this.bindNumberOfBleDevices();
      this.createListener();
      this.selfIsValid.bind(this.bindValidation());
   }

   public BooleanExpression bindValidation() {
      BooleanExpression bleDevicesNotSupported = this.addInvalidInputListener(
         this.getModel().getNumberOfBleDevicesProperty(),
         this.isReleaseSetBleCompatibleProperty.or(this.getModel().getConnectBleDevicesSwitchProperty().selectedProperty().not()),
         this.getModel().getTextProperties().brcSoftwareCompatibilityError()
      );
      return !bleDevicesNotSupported.get()
         ? bleDevicesNotSupported
         : this.addInvalidInputListener(
            this.getModel().getNumberOfBleDevicesProperty(),
            this.getModel().getNumberOfBleDevicesProperty().validValueProperty().or(this.getModel().getNumberOfBleDevicesProperty().disabledProperty()),
            this.getModel().getSharedTexts().invalidInput()
         );
   }

   public boolean isReleaseSetBleCompatible() {
      ProductionContainerData productionContainer = this.getProductionContainer();
      return null == productionContainer
         ? false
         : productionContainer.getSoftware()
            .getFirmware()
            .stream()
            .anyMatch(
               firmware -> firmware.getProductCode().startsWith("BRC")
                  && SemverUtils.tryParseVersionSafe(firmware.getSoftwareVersion(), new Semver("1.0.0"))
                     .isGreaterThanOrEqualTo(Firmware.BRC_FIRST_MY23_VERSION_WITH_BLE_COMPATIBILITY)
            );
   }

   private void bindConnectBleDevices() {
      this.getModel().getConnectBleDevicesSwitchProperty().selectedProperty().bindBidirectional(this.getWrapper().connectBleDevicesProperty());
      this.getModel()
         .getConnectBleDevicesSwitchProperty()
         .disableProperty()
         .bind(this.isReleaseSetBleCompatibleProperty.not().and(this.getModel().getConnectBleDevicesSwitchProperty().selectedProperty().not()));
   }

   private void bindNumberOfBleDevices() {
      this.getModel()
         .getNumberOfBleDevicesProperty()
         .disableProperty()
         .bind(
            this.getModel()
               .getConnectBleDevicesSwitchProperty()
               .disabledProperty()
               .or(this.getModel().getConnectBleDevicesSwitchProperty().selectedProperty().not())
         );
      this.getModel().getNumberOfBleDevicesProperty().valueProperty().bindBidirectional(this.getWrapper().numberOfBleDevicesProperty());
   }

   private void createListener() {
      ListenerHandle.<ProductionContainerData>createReadableFor(
            this.productionContainerProperty(), container -> this.isReleaseSetBleCompatibleProperty.set(this.isReleaseSetBleCompatible())
         )
         .readAndSubscribe();
      ListenerHandle.<Boolean>createReadableFor(this.getModel().getConnectBleDevicesSwitchProperty().selectedProperty(), selected -> {
         if (Boolean.TRUE.equals(selected)) {
            this.getModel().getNumberOfBleDevicesProperty().setValue(Optional.ofNullable(this.previousNumberOfBleDevices).orElse((short)1));
         } else {
            this.previousNumberOfBleDevices = this.getModel().getNumberOfBleDevicesProperty().getValue();
            this.getModel().getNumberOfBleDevicesProperty().setValue(null);
         }
      }).subscribe();
   }

   public BleTileViewModel getModel() {
      return this.model;
   }

   public BooleanProperty isReleaseSetBleCompatiblePropertyProperty() {
      return this.isReleaseSetBleCompatibleProperty;
   }

   public interface Factory {
      BleController get(BleTileViewModel model);
   }
}
