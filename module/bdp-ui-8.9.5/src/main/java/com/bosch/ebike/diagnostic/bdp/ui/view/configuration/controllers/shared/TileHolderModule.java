package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.shared;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.BikeConfigurationData;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ConfigurationDetails;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.ibd.GeneralIbdController;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.ibd.IbdAssistModeController;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.ibd.IbdDriveUnitMultiPurposePortController;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.ibd.IbdDriveUnitPowerPortsController;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.oem.AbsController;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.oem.BleController;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.oem.ConfigurationDetailsWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.oem.DriveUnitSpeedSourcesController;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.oem.DriveUnitSupportModesController;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.oem.DriveUnitTransmissionRatioController;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.oem.GeneralOemController;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.oem.OemDriveUnitMultiPurposePortController;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.oem.OemDriveUnitPowerPortsController;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.oem.OemSystemController;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.oem.ProductionDataController;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.details.BikeConfigurationDataWrapper;
import com.bosch.ebike.diagnostic.common.common.inject.FactoryModule;
import com.google.inject.TypeLiteral;

public class TileHolderModule extends FactoryModule {
   @Override
   protected void configure() {
      super.configure();
      this.installFactory(AbsController.class, AbsController.Factory.class);
      this.installFactory(DriveUnitSpeedSourcesController.class, DriveUnitSpeedSourcesController.Factory.class);
      this.installFactory(DriveUnitTransmissionRatioController.class, DriveUnitTransmissionRatioController.Factory.class);
      this.installFactory(GeneralOemController.class, GeneralOemController.Factory.class);
      this.installFactory(DriveUnitSupportModesController.class, DriveUnitSupportModesController.Factory.class);
      this.installFactory(OemDriveUnitPowerPortsController.class, OemDriveUnitPowerPortsController.Factory.class);
      this.installFactory(OemDriveUnitMultiPurposePortController.class, OemDriveUnitMultiPurposePortController.Factory.class);
      this.installFactory(ProductionDataController.class, ProductionDataController.Factory.class);
      this.installFactory(OemSystemController.class, OemSystemController.Factory.class);
      this.installFactory(BleController.class, BleController.Factory.class);
      this.installFactory(IbdAssistModeController.class, IbdAssistModeController.Factory.class);
      this.installFactory(GeneralIbdController.class, GeneralIbdController.Factory.class);
      this.installFactory(IbdDriveUnitPowerPortsController.class, IbdDriveUnitPowerPortsController.Factory.class);
      this.installFactory(IbdDriveUnitMultiPurposePortController.class, IbdDriveUnitMultiPurposePortController.Factory.class);
      this.installFactory(
         new TypeLiteral<BrcSupportModeController<ConfigurationDetails, ConfigurationDetailsWrapper>>() {},
         new TypeLiteral<BrcSupportModeController.Factory<ConfigurationDetails, ConfigurationDetailsWrapper>>() {}
      );
      this.installFactory(
         new TypeLiteral<LightController<ConfigurationDetails, ConfigurationDetailsWrapper>>() {},
         new TypeLiteral<LightController.Factory<ConfigurationDetails, ConfigurationDetailsWrapper>>() {}
      );
      this.installFactory(
         new TypeLiteral<SystemController<ConfigurationDetails, ConfigurationDetailsWrapper>>() {},
         new TypeLiteral<SystemController.Factory<ConfigurationDetails, ConfigurationDetailsWrapper>>() {}
      );
      this.installFactory(
         new TypeLiteral<BrcSupportModeController<BikeConfigurationData, BikeConfigurationDataWrapper>>() {},
         new TypeLiteral<BrcSupportModeController.Factory<BikeConfigurationData, BikeConfigurationDataWrapper>>() {}
      );
      this.installFactory(
         new TypeLiteral<LightController<BikeConfigurationData, BikeConfigurationDataWrapper>>() {},
         new TypeLiteral<LightController.Factory<BikeConfigurationData, BikeConfigurationDataWrapper>>() {}
      );
      this.installFactory(
         new TypeLiteral<SystemController<BikeConfigurationData, BikeConfigurationDataWrapper>>() {},
         new TypeLiteral<SystemController.Factory<BikeConfigurationData, BikeConfigurationDataWrapper>>() {}
      );
   }
}
