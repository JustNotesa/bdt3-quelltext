package com.bosch.ebike.diagnostic.bdp.ui.view.cloudservice.tile;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Bike;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.MainUseCase;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModuleViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.ModuleId;
import com.bosch.ebike.diagnostic.bdp.ui.view.cloudservice.tile.changerequest.ChangeRequestTileViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.cloudservice.tile.teamviewer.TeamViewerSupportTileViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.cloudservice.tile.upload.ProductionDataUploadTileViewModel;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.concurrent.TaskFactory;
import com.google.inject.Inject;
import javafx.beans.property.BooleanProperty;

public class CloudServicesViewModel extends BdModuleViewModel {
   private final ChangeRequestTileViewModel changeRequestTileViewModel;
   private final TeamViewerSupportTileViewModel teamViewerSupportTileViewModel;
   private final ProductionDataUploadTileViewModel productionDataUploadTileViewModel;
   private final CloudServicesModel cloudServicesModel;
   private final CloudServicesViewTexts textProperties;
   @Inject
   protected TaskFactory taskFactory;

   @Inject
   public CloudServicesViewModel(
      ChangeRequestTileViewModel changeRequestTileViewModel,
      TeamViewerSupportTileViewModel teamViewerSupportTileViewModel,
      ProductionDataUploadTileViewModel productionDataUploadTileViewModel,
      BdPropertiesFactory propertiesFactory,
      Bus bus,
      UIExecutor uiExecutor,
      CloudServicesModel cloudServicesModel
   ) {
      super(bus, uiExecutor, ModuleId.CLOUD_SERVICES);
      this.changeRequestTileViewModel = changeRequestTileViewModel;
      this.teamViewerSupportTileViewModel = teamViewerSupportTileViewModel;
      this.productionDataUploadTileViewModel = productionDataUploadTileViewModel;
      this.textProperties = propertiesFactory.createTextProperties(CloudServicesViewTexts.class);
      this.cloudServicesModel = cloudServicesModel;
   }

   @Override
   public void load() {
      super.load();
      this.taskFactory.create(() -> this.getBus().write(Bike.INSTANCE.getDataPoints().getMainUseCase(), MainUseCase.LOAD_CONFIGURATION_FROM_BIKE)).execute();
      this.cloudServicesModel.startSubscriptions();
   }

   @Override
   public void unload() {
      super.unload();
      this.cloudServicesModel.stopSubscriptions();
   }

   @Override
   public void init() {
      super.init();
      this.getActionBarControl().setManagedAndVisible(true);
      this.getActionBarControl().setServiceIntervalManagedAndVisible(false);
   }

   public ChangeRequestTileViewModel changeRequestTileViewModel() {
      return this.changeRequestTileViewModel;
   }

   public TeamViewerSupportTileViewModel teamViewerSupportTileViewModel() {
      return this.teamViewerSupportTileViewModel;
   }

   public ProductionDataUploadTileViewModel productionDataUploadTileViewModel() {
      return this.productionDataUploadTileViewModel;
   }

   public CloudServicesViewTexts textProperties() {
      return this.textProperties;
   }

   public BooleanProperty mayReplyToRemoteConfigChangeRequests() {
      return this.cloudServicesModel.getMayReplyToRemoteConfigChangeRequests();
   }
}
