package com.bosch.ebike.diagnostic.bdp.ui.view.bikeconfiguration.workshopconfiguration;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.BikeConfigurationData;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.bdp.ui.common.event.UserActionEventPublisher;
import com.bosch.ebike.diagnostic.bdp.ui.common.event.type.MenuItem;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModuleViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.ModuleId;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.base.BaseController;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.base.RootController;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.ibd.GeneralIbdController;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.ibd.IbdAssistModeController;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.ibd.IbdDriveUnitMultiPurposePortController;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.ibd.IbdDriveUnitPowerPortsController;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.shared.LightController;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.shared.SystemController;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.details.BikeConfigurationDataWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.MultiUserGroupConfigurationTileViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.driveunit.DriveUnitTileViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.ibd.common.CommonTileViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.light.LightTileViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.remotesupportmode.RemoteSupportModeTileViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.system.SystemTileViewModel;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.data.EConnectedState;
import com.google.inject.Inject;
import java.util.List;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;

public class WorkshopConfigurationViewModel extends BdModuleViewModel {
   @Inject
   private GeneralIbdController.Factory commonTileHolderFactory;
   @Inject
   private IbdDriveUnitPowerPortsController.Factory duPowerPortControllerFactory;
   @Inject
   private IbdDriveUnitMultiPurposePortController.Factory duMultiPurposePortControllerFactory;
   @Inject
   private LightController.Factory<BikeConfigurationData, BikeConfigurationDataWrapper> lightTileHolderFactory;
   @Inject
   private SystemController.Factory<BikeConfigurationData, BikeConfigurationDataWrapper> systemTileHolderFactory;
   @Inject
   private IbdAssistModeController.Factory ibdAssistModeControllerFactory;
   private final BooleanProperty configIsValid = new SimpleBooleanProperty();
   private final BooleanProperty modelIsDirty = new SimpleBooleanProperty();
   private final WorkshopConfigurationTexts texts;
   private final UserActionEventPublisher eventPublisher;
   private final RootController<BikeConfigurationData, BikeConfigurationDataWrapper> tileHolderMixin = new RootController<BikeConfigurationData, BikeConfigurationDataWrapper>(
      
   ) {
      protected BikeConfigurationDataWrapper newWrapper() {
         return new BikeConfigurationDataWrapper();
      }

      protected BikeConfigurationData newModel() {
         return new BikeConfigurationData();
      }

      @Override
      protected List<BaseController<BikeConfigurationData, BikeConfigurationDataWrapper>> getChildren() {
         return List.of(
            WorkshopConfigurationViewModel.this.commonController,
            WorkshopConfigurationViewModel.this.driveUnitPowerPortsController,
            WorkshopConfigurationViewModel.this.driveUnitMultiPurposePortController,
            WorkshopConfigurationViewModel.this.lightTileHolder,
            WorkshopConfigurationViewModel.this.systemTileHolder,
            WorkshopConfigurationViewModel.this.ibdAssistModeController
         );
      }
   };
   private GeneralIbdController commonController;
   private IbdDriveUnitPowerPortsController driveUnitPowerPortsController;
   private IbdDriveUnitMultiPurposePortController driveUnitMultiPurposePortController;
   private LightController<BikeConfigurationData, BikeConfigurationDataWrapper> lightTileHolder;
   private SystemController<BikeConfigurationData, BikeConfigurationDataWrapper> systemTileHolder;
   private IbdAssistModeController ibdAssistModeController;

   public void bindTilesToProperties() {
      this.tileHolderMixin.initBindings();
      this.modelIsDirty.bind(this.tileHolderMixin.getWrapper().getModelWrapper().differentProperty());
      this.configIsValid.bind(this.tileHolderMixin.isValidBinding());
      this.tileHolderMixin.spRoleProperty().set(false);
   }

   public void setModel(BikeConfigurationData model) {
      this.resetUiToDefault();
      this.getWrapper().getModelWrapper().set(model);
      this.tileHolderMixin.setContainerProductCode(model.getBduProductCode());
      this.reloadModel();
      this.saveModel();
   }

   public void saveModel() {
      this.getWrapper().getModelWrapper().commit();
   }

   public void reloadModel() {
      this.getWrapper().getModelWrapper().reload();
   }

   public void resetUiToDefault() {
      this.getWrapper().getModelWrapper().reset();
   }

   @Inject
   public WorkshopConfigurationViewModel(Bus bus, BdPropertiesFactory propertiesFactory, UIExecutor uiExecutor, UserActionEventPublisher eventPublisher) {
      super(bus, uiExecutor, ModuleId.WORKSHOP_CONFIGURATION);
      this.texts = propertiesFactory.createTextProperties(WorkshopConfigurationTexts.class);
      this.eventPublisher = eventPublisher;
   }

   @Override
   public void load() {
      super.load();
      this.getParticipant().subscribeToDataPointAndReadFromUi(RemoteControl.INSTANCE.getDataPoints().getConnectedState(), connected -> {
         if (!EConnectedState.isConnected(connected)) {
            this.eventPublisher.publishEvent(MenuItem.HOME);
            this.systemTileHolder.resetLanguageListAndDeselectUnknownLanguage();
         }
      });
   }

   @Override
   public void unload() {
      super.unload();
      this.getParticipant().unsubscribeAllFromDataPoint(RemoteControl.INSTANCE.getDataPoints().getConnectedState());
   }

   public boolean isDifferent() {
      return this.getWrapper().getModelWrapper().isDifferent();
   }

   public BikeConfigurationData extractModel() {
      return this.tileHolderMixin.extractConfiguration();
   }

   public void setTilesToIbd() {
      this.setTileToIBD(this.getCommonTileViewModel());
      this.setTileToIBD(this.getDriveUnitTileViewModel());
      this.setTileToIBD(this.getSystemTileViewModel());
      this.setTileToIBD(this.getLightTileViewModel());
      this.setTileToIBD(this.getRemoteSupportModeTileViewModel());
   }

   private void setTileToIBD(MultiUserGroupConfigurationTileViewModel viewModel) {
      viewModel.isOemModeProperty().set(false);
      viewModel.isIbdModeProperty().set(true);
   }

   public DriveUnitTileViewModel getDriveUnitTileViewModel() {
      return this.driveUnitPowerPortsController == null ? null : this.driveUnitPowerPortsController.getModel();
   }

   public SystemTileViewModel getSystemTileViewModel() {
      return this.systemTileHolder == null ? null : this.systemTileHolder.getModel();
   }

   public WorkshopConfigurationTexts getProps() {
      return this.texts;
   }

   public void setDriveUnitTileViewModel(DriveUnitTileViewModel driveUnitTileViewModel) {
      this.driveUnitPowerPortsController = this.duPowerPortControllerFactory.get(driveUnitTileViewModel);
      this.driveUnitMultiPurposePortController = this.duMultiPurposePortControllerFactory.get(driveUnitTileViewModel);
   }

   public void setSystemTileViewModel(SystemTileViewModel viewModel) {
      this.systemTileHolder = this.systemTileHolderFactory.get(viewModel);
   }

   public CommonTileViewModel getCommonTileViewModel() {
      return this.commonController == null ? null : this.commonController.getModel();
   }

   public void setCommonTileViewModel(CommonTileViewModel commonTileViewModel) {
      this.commonController = this.commonTileHolderFactory.get(commonTileViewModel);
   }

   public LightTileViewModel getLightTileViewModel() {
      return this.lightTileHolder == null ? null : this.lightTileHolder.getModel();
   }

   public RemoteSupportModeTileViewModel getRemoteSupportModeTileViewModel() {
      return this.ibdAssistModeController == null ? null : this.ibdAssistModeController.getModel();
   }

   public void setLightTileViewModel(LightTileViewModel lightTileViewModel) {
      this.lightTileHolder = this.lightTileHolderFactory.get(lightTileViewModel);
   }

   public void setSupportModeTileViewModels(RemoteSupportModeTileViewModel remoteModel) {
      this.ibdAssistModeController = this.ibdAssistModeControllerFactory.get(remoteModel);
   }

   public BikeConfigurationDataWrapper getWrapper() {
      return this.tileHolderMixin.getWrapper();
   }

   public boolean isConfigIsValid() {
      return this.configIsValid.get();
   }

   public BooleanProperty configIsValidProperty() {
      return this.configIsValid;
   }

   public void setConfigIsValid(boolean configIsValid) {
      this.configIsValid.set(configIsValid);
   }

   public boolean isModelIsDirty() {
      return this.modelIsDirty.get();
   }

   public BooleanProperty modelIsDirtyProperty() {
      return this.modelIsDirty;
   }

   public void setModelIsDirty(boolean modelIsDirty) {
      this.modelIsDirty.set(modelIsDirty);
   }
}
