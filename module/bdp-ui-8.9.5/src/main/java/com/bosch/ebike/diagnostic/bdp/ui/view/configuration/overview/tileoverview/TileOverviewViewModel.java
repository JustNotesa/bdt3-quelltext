package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.overview.tileoverview;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.timedate.TimeDateAddress.DataPoints.BrcTimeState;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.AssistModeData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ItemNumber;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.ProductionContainerData;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCalloutProperty;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.property.BdSwitchButtonProperty;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ConfigurationDetails;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.callout.PcTimeCalloutBehaviour;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.base.BaseController;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.base.RootController;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.oem.AbsController;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.oem.BleController;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.oem.ConfigurationDetailsController;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.oem.ConfigurationDetailsWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.oem.DriveUnitSpeedSourcesController;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.oem.DriveUnitSupportModesController;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.oem.DriveUnitTransmissionRatioController;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.oem.GeneralOemController;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.oem.OemDriveUnitMultiPurposePortController;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.oem.OemDriveUnitPowerPortsController;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.oem.OemSystemController;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.shared.LightController;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.shared.SystemController;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.overview.LimitedViewInfo;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.abs.AbsTileViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.ble.BleTileView;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.ble.BleTileViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.driveunit.DriveUnitTileViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.ebikesupportmode.DriveUnitSupportModeTileViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.general.oem.GeneralOemTileViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.light.LightTileViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.remotesupportmode.RemoteSupportModeTileViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.system.SystemTileViewModel;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.google.inject.Inject;
import de.saxsys.mvvmfx.ViewTuple;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import javafx.beans.binding.StringBinding;
import javafx.beans.binding.StringExpression;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ListProperty;
import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.beans.property.ReadOnlyStringProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleListProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.FXCollections;
import org.jetbrains.annotations.NotNull;

public class TileOverviewViewModel implements BdViewModel {
   private final StringProperty liveProductCode = new SimpleStringProperty(null);
   private final BooleanProperty limitedViewActive = new SimpleBooleanProperty(false);
   private final RootController<ConfigurationDetails, ConfigurationDetailsWrapper> tileHolderMixin = new RootController<ConfigurationDetails, ConfigurationDetailsWrapper>(
      
   ) {
      @Override
      protected List<BaseController<ConfigurationDetails, ConfigurationDetailsWrapper>> getChildren() {
         return List.of(
            TileOverviewViewModel.this.generalOemController,
            TileOverviewViewModel.this.driveUnitController,
            TileOverviewViewModel.this.lightTileHolder,
            TileOverviewViewModel.this.systemTileHolder,
            TileOverviewViewModel.this.oemSystemController,
            TileOverviewViewModel.this.absController,
            TileOverviewViewModel.this.driveUnitSupportModesController,
            TileOverviewViewModel.this.bleController
         );
      }

      protected ConfigurationDetailsWrapper newWrapper() {
         return new ConfigurationDetailsWrapper();
      }

      protected ConfigurationDetails newModel() {
         return new ConfigurationDetails();
      }

      public ConfigurationDetails extractConfiguration() {
         ConfigurationDetails model = (ConfigurationDetails)super.extractConfiguration();
         ConfigurationDetails originalModel = ((ConfigurationDetailsWrapper)super.getWrapper()).getModelWrapper().get();
         if (originalModel != null) {
            Set<ItemNumber> originalItemNumbers = originalModel.getItemNumbers();
            if (originalItemNumbers != null) {
               model.setItemNumbers(new HashSet<>(originalItemNumbers));
            }
         }

         model.setParentId(((ConfigurationDetailsWrapper)super.getWrapper()).parentIdProperty().getValue());
         model.setAssistModes(TileOverviewViewModel.this.getAssistModes());
         if (model.getItemNumbers() == null) {
            model.setItemNumbers(new HashSet<>());
         }

         TileOverviewViewModel.this.getAddedItemNumbers().forEach(it -> {
            it.setParentId(model.getDbId());
            model.getItemNumbers().add(it);
         });
         TileOverviewViewModel.this.getRemovedItemNumbers().forEach(it -> model.getItemNumbers().removeIf(item -> item.getValue().equals(it.getValue())));
         return model;
      }
   };
   private final ConfigurationDetailsController driveUnitController = new ConfigurationDetailsController() {
      @Override
      protected List<BaseController<ConfigurationDetails, ConfigurationDetailsWrapper>> getChildren() {
         return List.of(
            TileOverviewViewModel.this.duPowerPortsController,
            TileOverviewViewModel.this.duMultiPurposePortsController,
            TileOverviewViewModel.this.duTransmissionRatioController,
            TileOverviewViewModel.this.duSpeedSourcesController
         );
      }
   };
   private final TileOverviewViewTexts properties;
   private Optional<Collection<ItemNumber>> itemNumberCollection = Optional.empty();
   private final List<BdViewModel> subModels = new ArrayList<>();
   @Inject
   private AbsController.Factory absTileHolderFactory;
   @Inject
   private OemDriveUnitPowerPortsController.Factory duPowerPortsControllerFactory;
   @Inject
   private OemDriveUnitMultiPurposePortController.Factory duMultiPurposePortsControllerFactory;
   @Inject
   private DriveUnitTransmissionRatioController.Factory duTransmissionRatioControllerFactory;
   @Inject
   private DriveUnitSpeedSourcesController.Factory duSpeedSourcesControllerFactory;
   @Inject
   private GeneralOemController.Factory generalOemTileHolderFactory;
   @Inject
   private LightController.Factory<ConfigurationDetails, ConfigurationDetailsWrapper> lightTileHolderFactory;
   @Inject
   private SystemController.Factory<ConfigurationDetails, ConfigurationDetailsWrapper> systemTileHolderFactory;
   @Inject
   private OemSystemController.Factory oemSystemControllerFactory;
   @Inject
   private DriveUnitSupportModesController.Factory supportModeTileHolderFactory;
   @Inject
   private BleController.Factory bleTileHolderFactory;
   @Inject
   protected UiParticipantMixin participantMixin;
   @Inject
   protected PcTimeCalloutBehaviour pcTimeCalloutBehaviour;
   @Inject
   protected UIExecutor uiExecutor;
   @Inject
   private Settings settings;
   private GeneralOemController generalOemController;
   private OemDriveUnitPowerPortsController duPowerPortsController;
   private OemDriveUnitMultiPurposePortController duMultiPurposePortsController;
   private DriveUnitTransmissionRatioController duTransmissionRatioController;
   private DriveUnitSpeedSourcesController duSpeedSourcesController;
   private LightController<ConfigurationDetails, ConfigurationDetailsWrapper> lightTileHolder;
   private SystemController<ConfigurationDetails, ConfigurationDetailsWrapper> systemTileHolder;
   private OemSystemController oemSystemController;
   private AbsController absController;
   private DriveUnitSupportModesController driveUnitSupportModesController;
   private BleController bleController;
   private final BooleanProperty newConfiguration = new SimpleBooleanProperty(false);
   private final StringProperty titleText = new SimpleStringProperty();
   private final StringProperty changesDetected = new SimpleStringProperty();
   private final ListProperty<StringExpression> bikeCompatibilityIssues = new SimpleListProperty<>(FXCollections.observableArrayList());
   private final ListProperty<StringExpression> bikeCompatibilityWarnings = new SimpleListProperty<>(FXCollections.observableArrayList());
   private final BdSwitchButtonProperty releasedForProduction = new BdSwitchButtonProperty();

   @Inject
   public TileOverviewViewModel(BdPropertiesFactory factory) {
      this.properties = factory.createTextProperties(TileOverviewViewTexts.class);
      this.changesDetected.bind(this.properties.changesDetected());
      this.titleText.bind(this.properties.headerConfigurationEdit());
      this.newConfiguration.addListener((observable, oldValue, newValue) -> {
         this.titleText.unbind();
         if (newValue) {
            this.titleText.bind(this.properties.headerConfigurationNew());
         } else {
            this.titleText.bind(this.properties.headerConfigurationEdit());
         }
      });
      ListenerHandle.<Boolean>createReadableFor(
            this.tileHolderMixin.getWrapper().excludedFromProductionProperty(),
            nv -> this.releasedForProduction.selectedProperty().set(!Boolean.TRUE.equals(nv))
         )
         .readAndSubscribe();
      ListenerHandle.<Boolean>createReadableFor(
            this.releasedForProduction.selectedProperty(),
            nv -> this.tileHolderMixin.getWrapper().excludedFromProductionProperty().set(!Boolean.TRUE.equals(nv))
         )
         .subscribe();
      this.releasedForProduction.offTooltipProperty().bind(this.properties.retractFromProduction());
      this.releasedForProduction.onTooltipProperty().bind(this.properties.releaseForProduction());
   }

   @Override
   public void load() {
      BdViewModel.super.load();
      this.subModels.forEach(BdViewModel::load);
      this.participantMixin.subscribeToDataPointAndReadFromUi(BrcTimeState.INSTANCE, state -> this.pcTimeCalloutBehaviour.checkForTimeMismatch(state));
   }

   @Override
   public void unload() {
      this.participantMixin.getAllOpenSubscriptions().forEach(this.participantMixin::unsubscribeAll);
      this.subModels.forEach(BdViewModel::unload);
      BdViewModel.super.unload();
   }

   public List<BdViewModel> getSubModels() {
      return this.subModels;
   }

   public void initTileHolder() {
      this.tileHolderMixin.initBindings();
      this.tileHolderMixin.spRoleProperty().bind(this.generalOemTileViewModel().isServicePartnerModeProperty());
      this.tileHolderMixin.limitedViewActiveProperty().bind(this.limitedViewActive);
      this.tileHolderMixin.liveProductCodeProperty().bind(this.liveProductCode);
   }

   public void setItemNumbers(Collection<ItemNumber> it) {
      if (this.generalOemController != null) {
         this.generalOemController.getItemNumbers().setAll(it);
      } else {
         this.itemNumberCollection = Optional.of(it);
      }
   }

   public void setConfigurationDetails(ConfigurationDetails details) {
      this.tileHolderMixin.getWrapper().getModelWrapper().set(new ConfigurationDetails());
      this.tileHolderMixin.getWrapper().getModelWrapper().set(details);
   }

   public void setLimitedViewActive(@NotNull LimitedViewInfo limitedViewInfo) {
      this.limitedViewActive.set(true);
      this.liveProductCode.set(limitedViewInfo.productCode());
   }

   public ConfigurationDetails getConfigurationDetails() {
      return this.tileHolderMixin.getWrapper().getModelWrapper().get();
   }

   public ConfigurationDetailsWrapper getWrapper() {
      return this.tileHolderMixin.getWrapper();
   }

   public void setProductionContainer(ProductionContainerData container) {
      this.uiExecutor.execute(() -> this.tileHolderMixin.setProductionContainer(container));
   }

   public void onSave() {
      this.tileHolderMixin.save();
   }

   public void setGeneralOemTileHolder(GeneralOemTileViewModel viewModel) {
      this.generalOemController = this.generalOemTileHolderFactory.get(viewModel);
      this.itemNumberCollection.ifPresent(itemNumbers -> this.generalOemController.getItemNumbers().setAll((Collection<? extends ItemNumber>)itemNumbers));
      this.subModels.add(viewModel);
   }

   public void setDriveUnitTileHolder(DriveUnitTileViewModel viewModel) {
      this.duPowerPortsController = this.duPowerPortsControllerFactory.get(viewModel);
      this.duMultiPurposePortsController = this.duMultiPurposePortsControllerFactory.get(viewModel);
      this.duTransmissionRatioController = this.duTransmissionRatioControllerFactory.get(viewModel);
      this.duSpeedSourcesController = this.duSpeedSourcesControllerFactory.get(viewModel);
      this.subModels.add(viewModel);
   }

   public void setLightTileHolder(LightTileViewModel viewModel) {
      this.lightTileHolder = this.lightTileHolderFactory.get(viewModel);
      this.subModels.add(viewModel);
   }

   public void setAbsTileHolder(AbsTileViewModel viewModel) {
      this.absController = this.absTileHolderFactory.get(viewModel);
      this.subModels.add(viewModel);
   }

   public void setSystemTileHolder(SystemTileViewModel viewModel) {
      this.systemTileHolder = this.systemTileHolderFactory.get(viewModel);
      this.oemSystemController = this.oemSystemControllerFactory.get(viewModel);
      this.subModels.add(viewModel);
   }

   public void setSupportModeTileHolder(DriveUnitSupportModeTileViewModel eBikeModel, RemoteSupportModeTileViewModel remoteModel) {
      this.driveUnitSupportModesController = this.supportModeTileHolderFactory.get(eBikeModel, remoteModel);
      this.subModels.add(eBikeModel);
      this.subModels.add(remoteModel);
   }

   public void setBleTileHolderAndVisibility(ViewTuple<BleTileView, BleTileViewModel> viewTuple) {
      viewTuple.getView().visibleProperty().set(true);
      this.bleController = this.bleTileHolderFactory.get(viewTuple.getViewModel());
      this.subModels.add(viewTuple.getViewModel());
   }

   public GeneralOemTileViewModel generalOemTileViewModel() {
      return this.generalOemController.getModel();
   }

   public Set<ItemNumber> getAddedItemNumbers() {
      return this.generalOemController.getAddedItemNumbers();
   }

   public Set<ItemNumber> getRemovedItemNumbers() {
      return this.generalOemController.getRemovedItemNumbers();
   }

   public DriveUnitTileViewModel driveUnitTileViewModel() {
      return this.duPowerPortsController.getModel();
   }

   public LightTileViewModel lightTileViewModel() {
      return this.lightTileHolder.getModel();
   }

   public SystemTileViewModel systemTileViewModel() {
      return this.systemTileHolder.getModel();
   }

   public AbsTileViewModel absTileViewModel() {
      return this.absController.getModel();
   }

   public BleTileViewModel bleTileViewModel() {
      return this.bleController.getModel();
   }

   public DriveUnitSupportModesController supportModeTileHolder() {
      return this.driveUnitSupportModesController;
   }

   public StringBinding commentTextProperty() {
      return this.properties.mandatoryFieldsMessage();
   }

   public ReadOnlyStringProperty titleTextProperty() {
      return this.titleText;
   }

   public ReadOnlyStringProperty changesDetectedTextProperty() {
      return this.changesDetected;
   }

   public BooleanProperty newConfigurationProperty() {
      return this.newConfiguration;
   }

   public RootController<ConfigurationDetails, ConfigurationDetailsWrapper> getTileHolder() {
      return this.tileHolderMixin;
   }

   public Set<AssistModeData> getAssistModes() {
      return this.driveUnitSupportModesController.getCompatibleAssistModes().map(AssistModeData::new).collect(Collectors.toSet());
   }

   public DriveUnitSupportModesController getSupportModeTileHolder() {
      return this.driveUnitSupportModesController;
   }

   public ListProperty<StringExpression> getBikeCompatibilityIssues() {
      return this.bikeCompatibilityIssues;
   }

   public ListProperty<StringExpression> getBikeCompatibilityWarnings() {
      return this.bikeCompatibilityWarnings;
   }

   public boolean isLimitedViewActive() {
      return this.limitedViewActive.get();
   }

   public ReadOnlyBooleanProperty limitedViewActiveProperty() {
      return this.limitedViewActive;
   }

   public BdCalloutProperty pcTimeCalloutProperty() {
      return this.pcTimeCalloutBehaviour.getCalloutProperty();
   }

   public GeneralOemController getGeneralOemController() {
      return this.generalOemController;
   }

   public BdSwitchButtonProperty getReleasedForProduction() {
      return this.releasedForProduction;
   }
}
