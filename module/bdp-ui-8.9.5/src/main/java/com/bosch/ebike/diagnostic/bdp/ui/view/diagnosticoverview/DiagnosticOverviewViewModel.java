package com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.ForceFlashController;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.ForceFlashController.ForceFlashMode;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonProperty;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonBase.ButtonType;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.listener.ReadableChangeListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.listener.ReadableListChangeListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.style.BdBackgroundType;
import com.bosch.ebike.diagnostic.base.ui.style.LanguageWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.polygon.BdTilePolygonBase.SizeType;
import com.bosch.ebike.diagnostic.bdp.ui.common.event.UserActionEvent;
import com.bosch.ebike.diagnostic.bdp.ui.common.event.UserActionEventPublisher;
import com.bosch.ebike.diagnostic.bdp.ui.common.event.UserActionListener;
import com.bosch.ebike.diagnostic.bdp.ui.common.event.type.MenuItem;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.InjectTexts;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.unitconversions.KilometerMilesUnitSystemWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModuleViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.ModuleId;
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider;
import com.bosch.ebike.diagnostic.bdp.ui.control.componenttile2.ComponentTile2View;
import com.bosch.ebike.diagnostic.bdp.ui.control.componenttile2.ComponentTile2ViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.control.templatetiles.ComponentTileProperty;
import com.bosch.ebike.diagnostic.bdp.ui.factory.TicketingFactory;
import com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.details.DiagnosticDetailsViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.functionreset.base.FunctionResetTexts;
import com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.functionreset.ridestatisticsreset.RideStatisticsService;
import com.bosch.ebike.diagnostic.bdp.ui.view.statusarea.StatusAreaAccess;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.feature.diagnostic.overview.DiagnosticOverviewComponent;
import com.google.inject.Inject;
import com.google.inject.Provider;
import java.util.List;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.BooleanBinding;
import javafx.beans.binding.StringBinding;
import javafx.beans.binding.StringExpression;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ReadOnlyStringProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Pos;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DiagnosticOverviewViewModel extends BdModuleViewModel implements ForceFlashController, UserActionListener {
   public static final String BTN_YES = "btnYes";
   public static final String BTN_CANCEL = "btnCancel";
   private static final Logger LOGGER = LoggerFactory.getLogger(DiagnosticOverviewViewModel.class);
   private final BooleanProperty overviewVisible = new SimpleBooleanProperty(true);
   private final BdButtonProperty btnFirmwareUpdateProperty = new BdButtonProperty();
   private final BdButtonProperty btnResetStatisticProperty = new BdButtonProperty();
   private final BdButtonProperty btnResetBikeLockProperty = new BdButtonProperty();
   private final BdButtonProperty btnResetManipulationProperty = new BdButtonProperty();
   private final BdButtonProperty btnCreateServiceCaseProperty = new BdButtonProperty();
   private final BdButtonProperty btnManageBluetoothComponentsProperty = new BdButtonProperty();
   private final BdButtonProperty btnEditServiceCaseProperty = new BdButtonProperty();
   @Inject
   private DiagnosticOverviewModel model;
   @Inject
   private Settings settings;
   @Inject
   private UserActionEventPublisher eventPublisher;
   @InjectTexts
   private DiagnosticOverviewTexts diagtextProperties;
   @InjectTexts
   private FunctionResetTexts functionResetProperties;
   @Inject
   private LanguageWrapper languageWrapper;
   @Inject
   private KilometerMilesUnitSystemWrapper unitSystem;
   @Inject
   private TicketingFactory ticketingFactory;
   @Inject
   private BdPopupProvider popupProvider;
   @Inject
   protected Provider<DebugButtons> debugButtonsProvider;
   @Inject
   private DiagnosticDetailsViewModel.Provider diagnosticDetailRootViewModelProvider;
   @Inject
   private RideStatisticsService rideStatisticsService;
   @Inject
   private SystemGenerationBrandingService systemGenerationBrandingService;
   @Inject
   private ComponentTileProperty.Provider componentTilePropertyProvider;
   @Inject
   private ComponentTile2ViewModel.Provider componentTileViewModelProvider;
   @Nullable
   protected DebugButtons debugButtons = null;
   private DiagnosticDetailsViewModel diagnosticDetailRootViewModel;
   private ReadableChangeListenerHandle<Boolean> bikeConnectedStateListener;
   private ReadableChangeListenerHandle<Boolean> logInStateListener;
   private ReadableChangeListenerHandle<Boolean> releaseSetServiceInitialized;
   private Runnable onCloseCallback;
   private ReadableListChangeListenerHandle<DiagnosticOverviewComponent> configuredComponentsListener;
   private final ObservableList<ComponentTile2ViewModel> compTileViewModels = FXCollections.observableArrayList();
   private final BooleanProperty isAnyComponentUpdateAvailable = new SimpleBooleanProperty();

   @Inject
   public DiagnosticOverviewViewModel(Bus bus, UIExecutor uiExecutor) {
      super(bus, uiExecutor, ModuleId.DIAGNOSTIC_OVERVIEW);
   }

   @Override
   public void init() {
      super.init();
      this.ticketingFactory.init();
      if (this.getBdModuleStatusArea() instanceof StatusAreaAccess statusAreaAccess) {
         this.diagnosticDetailRootViewModel = this.diagnosticDetailRootViewModelProvider.get(statusAreaAccess);
         this.model.setForceFlashController(this);
         this.initComponentListener();
         this.initFirmwareUpdateButton();
         this.initResetStatisticButton();
         this.initResetBikeLockButton();
         this.initResetManipulationButton();
         this.initCreateServiceCaseButton();
         this.initEditServiceCaseButton();
         this.initManageBluetoothComponentsButton();
         this.initDebugButtons();
         this.bikeConnectedStateListener = ListenerHandle.createReadableFor(this.model.getBikeConnected(), connected -> {
            if (Boolean.FALSE.equals(connected)) {
               this.eventPublisher.publishEvent(MenuItem.HOME);
            }
         });
         Runnable updateFirmwareUpdateDeactivationText = () -> {
            this.btnFirmwareUpdateProperty.deactivationTextProperty().unbind();
            if (!this.model.isLoggedInProperty().get()) {
               LOGGER.info("Waiting for online mode to enable btnFirmwareUpdate");
               this.btnFirmwareUpdateProperty.deactivationTextProperty().bind(this.diagtextProperties.txtNotLoggedIn());
            } else if (!this.model.getReleaseSetServiceInitialize().get()) {
               LOGGER.info("Waiting for service initialization to enable btnFirmwareUpdate");
               this.btnFirmwareUpdateProperty.deactivationTextProperty().set("");
            } else {
               LOGGER.info("btnFirmwareUpdate enabled");
               this.btnFirmwareUpdateProperty.deactivationTextProperty().set(null);
            }
         };
         this.logInStateListener = ListenerHandle.createReadableFor(this.model.isLoggedInProperty(), updateFirmwareUpdateDeactivationText::run);
         this.releaseSetServiceInitialized = ListenerHandle.createReadableFor(this.model.getReleaseSetServiceInitialize(), updateFirmwareUpdateDeactivationText::run);
         this.eventPublisher.registerForUserActionEvents(this);
      } else {
         throw new IllegalStateException("BdModuleStatusArea does not implement StatusAreaAccess!");
      }
   }

   private void initComponentListener() {
      this.configuredComponentsListener = ListenerHandle.createReadableFor(
         this.model.getConfiguredComponents(),
         () -> {
            List<ComponentTile2ViewModel> componentTileViewModels = this.model
               .getConfiguredComponents()
               .stream()
               .map(this::getComponentTile2ViewModel)
               .toList();
            this.isAnyComponentUpdateAvailable.unbind();
            BooleanBinding isAnyComponentUpdateAvailableBinding = Bindings.createBooleanBinding(
               () -> componentTileViewModels.stream().anyMatch(viewModel -> Boolean.TRUE == viewModel.componentUpdateAvailableStatusIconVisibility().get()),
               componentTileViewModels.stream().map(ComponentTile2ViewModel::componentUpdateAvailableStatusIconVisibility).toArray(BooleanProperty[]::new)
            );
            this.isAnyComponentUpdateAvailable.bind(isAnyComponentUpdateAvailableBinding);
            this.compTileViewModels.setAll(componentTileViewModels);
         }
      );
   }

   private ComponentTile2ViewModel getComponentTile2ViewModel(DiagnosticOverviewComponent comp) {
      ComponentTile2ViewModel componentTileViewModel = this.componentTileViewModelProvider
         .get(this.componentTilePropertyProvider.get(comp, this.model.getOverviewFlow(comp.getIdObj())));
      componentTileViewModel.componentSubtitleVisibility().setValue(true);
      componentTileViewModel.statusIconAlignmentProperty().setValue(Pos.CENTER_LEFT);
      componentTileViewModel.polygonProperty().setSizeType(SizeType.BIG);
      return componentTileViewModel;
   }

   protected void initDebugButtons() {
      if (this.settings.get(Setting.ShowDebugButtons)) {
         this.debugButtons = this.debugButtonsProvider.get();
         this.getActionBarControl().addAllCollapsibleChildren(this.debugButtons.initDebugButtons());
      }
   }

   @Override
   public void load() {
      super.load();
      LOGGER.debug("Showing Diagnostic Overview");
      this.model.startSubscriptions();
      this.getActionBarControl().setManagedAndVisible(true);
      this.bikeConnectedStateListener.readAndSubscribe();
      this.configuredComponentsListener.readAndSubscribe();
      this.logInStateListener.readAndSubscribe();
      this.releaseSetServiceInitialized.readAndSubscribe();
      this.overviewVisible.set(true);
      this.setForceFlashMode(ForceFlashMode.NONE);
      this.diagnosticDetailRootViewModel.load();
   }

   @Override
   public void unload() {
      super.unload();
      this.bikeConnectedStateListener.unsubscribe();
      this.logInStateListener.unsubscribe();
      this.releaseSetServiceInitialized.unsubscribe();
      this.configuredComponentsListener.unsubscribe();
      this.model.stopSubscriptions();
      if (this.onCloseCallback != null) {
         this.onCloseCallback.run();
      }

      LOGGER.debug("Hiding Diagnostic Overview");
      this.overviewVisible.set(false);
      this.diagnosticDetailRootViewModel.unload();
   }

   private void initFirmwareUpdateButton() {
      this.btnFirmwareUpdateProperty.iconProperty().set(BdIcon.CLOUD_DOWNLOAD);
      this.btnFirmwareUpdateProperty.labelTextProperty().bind(this.diagtextProperties.update());
      this.btnFirmwareUpdateProperty.backgroundTypeProperty().set(BdBackgroundType.SECONDARY);
      this.btnFirmwareUpdateProperty.typeProperty().set(ButtonType.TERTIARY);
      this.btnFirmwareUpdateProperty.setOnAction(event -> this.onFirmwareUpdateButtonClicked());
      this.btnFirmwareUpdateProperty.idProperty().set("btnFirmwareUpdate");
      this.btnFirmwareUpdateProperty.visibleProperty().bind(this.model.getMayUpdateBikeSoftwareProperty());
      this.btnFirmwareUpdateProperty.managedProperty().bind(this.btnFirmwareUpdateProperty.visibleProperty());
   }

   private void initResetStatisticButton() {
      this.btnResetStatisticProperty.iconProperty().set(BdIcon.RESET);
      this.btnResetStatisticProperty.labelTextProperty().bind(this.diagtextProperties.resetStatistics());
      this.btnResetStatisticProperty.backgroundTypeProperty().set(BdBackgroundType.SECONDARY);
      this.btnResetStatisticProperty.typeProperty().set(ButtonType.TERTIARY);
      this.btnResetStatisticProperty.setOnAction(event -> this.onResetStatisticsClicked());
      this.btnResetStatisticProperty.idProperty().set("btnResetStatistics");
      this.btnResetStatisticProperty.visibleProperty().bind(this.model.getMayResetStatisticsProperty());
      this.btnResetStatisticProperty.managedProperty().bind(this.btnResetStatisticProperty.visibleProperty());
   }

   private void initManageBluetoothComponentsButton() {
      this.btnManageBluetoothComponentsProperty.iconProperty().set(BdIcon.BLUETOOTH);
      this.btnManageBluetoothComponentsProperty.labelTextProperty().bind(this.diagtextProperties.btnManageBluetoothComponents());
      this.btnManageBluetoothComponentsProperty.backgroundTypeProperty().set(BdBackgroundType.SECONDARY);
      this.btnManageBluetoothComponentsProperty.typeProperty().set(ButtonType.TERTIARY);
      this.btnManageBluetoothComponentsProperty.setOnAction(event -> this.popupProvider.getBluetoothPairingPopup(discard -> {}).show());
      this.btnManageBluetoothComponentsProperty.idProperty().set("btnManageBluetoothComponents");
      this.btnManageBluetoothComponentsProperty.visibleProperty().bind(this.model.getMayUseBleConnectionManagementProperty());
      this.btnManageBluetoothComponentsProperty.managedProperty().bind(this.btnManageBluetoothComponentsProperty.visibleProperty());
      ListenerHandle.createReadableFor(this.model.getBlePairingFeatureEnabled(), this::displayTooltipIfBlePairingFeatureDisabled).readAndSubscribe();
   }

   private void displayTooltipIfBlePairingFeatureDisabled(Boolean blePairingFeatureEnabled) {
      if (blePairingFeatureEnabled) {
         this.btnManageBluetoothComponentsProperty.deactivationTextProperty().unbind();
         this.btnManageBluetoothComponentsProperty.deactivationTextProperty().set(null);
      } else {
         this.btnManageBluetoothComponentsProperty.deactivationTextProperty().bind(this.diagtextProperties.blePairingFeatureNotSupported());
      }
   }

   private void initResetBikeLockButton() {
      this.btnResetBikeLockProperty.iconProperty().set(BdIcon.LOCK_OPEN);
      this.btnResetBikeLockProperty.labelTextProperty().bind(this.functionResetProperties.txtResetLockService());
      this.btnResetBikeLockProperty.backgroundTypeProperty().set(BdBackgroundType.SECONDARY);
      this.btnResetBikeLockProperty.typeProperty().set(ButtonType.TERTIARY);
      this.btnResetBikeLockProperty
         .deactivationTextProperty()
         .bind(
            Bindings.createStringBinding(
               () -> !Boolean.TRUE.equals(this.model.getBikeLocked().get()) ? this.functionResetProperties.txtBikeNotLocked().get() : null,
               this.model.getBikeLocked(),
               this.languageWrapper.selectedLanguageProperty()
            )
         );
      this.btnResetBikeLockProperty.setOnAction(event -> this.popupProvider.getBikeLockResetPopup().show());
      this.btnResetBikeLockProperty.idProperty().set("btnResetBikeLock");
      this.btnResetBikeLockProperty.visibleProperty().bind(this.model.getMayResetOwnerShipProperty());
      this.btnResetBikeLockProperty.managedProperty().bind(this.btnResetBikeLockProperty.visibleProperty());
   }

   private void initResetManipulationButton() {
      this.btnResetManipulationProperty.iconProperty().set(BdIcon.SPEEDOMETER_HIGH);
      this.btnResetManipulationProperty.labelTextProperty().bind(this.diagtextProperties.btnResetManipulation());
      this.btnResetManipulationProperty.backgroundTypeProperty().set(BdBackgroundType.SECONDARY);
      this.btnResetManipulationProperty.typeProperty().set(ButtonType.TERTIARY);
      StringBinding deactivationTextProperty = Bindings.createStringBinding(
         this::getResetManipulationButtonText,
         this.model.isLoggedInProperty(),
         this.languageWrapper.selectedLanguageProperty(),
         this.model.getDriveUnitManipulated()
      );
      this.btnResetManipulationProperty.deactivationTextProperty().bind(deactivationTextProperty);
      this.btnResetManipulationProperty.setOnAction(event -> this.popupProvider.getManipulationResetPopup().show());
      this.btnResetManipulationProperty.idProperty().set("btnResetManipulation");
      this.btnResetManipulationProperty.visibleProperty().bind(this.model.getMayResetManipulationProperty());
      this.btnResetManipulationProperty.managedProperty().bind(this.btnResetManipulationProperty.visibleProperty());
   }

   private void initCreateServiceCaseButton() {
      this.ticketingFactory.initNewServiceCaseButtonPropertyForActionBar(this.btnCreateServiceCaseProperty);
   }

   private void initEditServiceCaseButton() {
      this.ticketingFactory.initEditServiceCaseButtonPropertyForActionBar(this.btnEditServiceCaseProperty);
   }

   void onFirmwareUpdateButtonClicked() {
      this.popupProvider.getComponentUpdate(accepted -> LOGGER.info("Component update state {}", accepted)).show();
   }

   private String getResetManipulationButtonText() {
      if (!this.model.getDriveUnitManipulated().get()) {
         return this.diagtextProperties.txtNoManipulationDetected().get();
      } else {
         return !Boolean.TRUE.equals(this.model.isLoggedInProperty().get()) ? this.diagtextProperties.txtNotLoggedIn().get() : null;
      }
   }

   public DiagnosticOverviewTexts getTextProperties() {
      return this.diagtextProperties;
   }

   public ReadOnlyStringProperty getSystemHeadingProperty() {
      return this.systemGenerationBrandingService.getSystemHeadingProperty();
   }

   private void onResetStatisticsClicked() {
      LOGGER.info("Reset Statistics button clicked!");
      this.popupProvider.getResetRideStatistics(primaryButtonClicked -> {
         if (Boolean.FALSE.equals(primaryButtonClicked)) {
            this.rideStatisticsService.resetStatistics();
         }
      }).show();
   }

   public ObservableList<ComponentTile2ViewModel> getComponentTileViewModelList() {
      return this.compTileViewModels;
   }

   void removeComponent(ComponentTile2ViewModel viewModel, BooleanProperty tileVisible, BooleanProperty tileManaged) {
      viewModel.removeComponent(tileVisible, tileManaged);
   }

   public StringExpression getOdometerBinding() {
      return this.diagtextProperties
         .odometer()
         .concat(Bindings.createStringBinding(() -> " ").concat(this.unitSystem.getFormattedLongBinding(this.model.getOdometer(), 1000.0, "-")));
   }

   public void onAssistanceBtnClicked(TYPE type) {
      if (type != null) {
         switch (type) {
            case CONNECT_MODULE:
               this.popupProvider.getBcmRestartResetInformationPopup().show();
               break;
            case BOSCH_BLE_DEVICE:
               this.popupProvider.getBluetoothGuidePopup().show();
         }
      }
   }

   public void onSystemTileClicked() {
      LOGGER.info("Triggered system overview tile.");
      this.onTileClicked(null);
   }

   void onComponentTileClicked(ComponentTile2View componentTileView) {
      LOGGER.info("Triggered '{}' tile (ID '{}')", componentTileView.getComponentTitle().getText(), componentTileView.getId());
      DiagnosticOverviewComponent diagnosable = componentTileView.getViewModel().getDiagnosable();
      if (!this.isComponentConnected(diagnosable)) {
         LOGGER.info("Component {} is not connected, will not open details.", diagnosable);
      } else {
         this.onTileClicked(diagnosable);
      }
   }

   private void onTileClicked(@Nullable DiagnosticOverviewComponent diagnosable) {
      this.overviewVisibleProperty().set(false);
      this.statusAreaVisibleProperty().set(true);
      this.onComponentSelect(diagnosable);
   }

   @Override
   public void onUserAction(UserActionEvent event) {
      LOGGER.trace("Received '{}'", event);
      MenuItem item = event.getClickedMenuButton();
      if (item == MenuItem.DIAGNOSTIC_OVERVIEW) {
         this.onButtonClose();
      }
   }

   void onButtonClose() {
      LOGGER.debug("Closing details view");
      this.switchToMainView();
   }

   public BdButtonProperty btnFirmwareUpdateProperty() {
      return this.btnFirmwareUpdateProperty;
   }

   public BdButtonProperty btnResetStatisticProperty() {
      return this.btnResetStatisticProperty;
   }

   public BdButtonProperty getBtnResetBikeLockProperty() {
      return this.btnResetBikeLockProperty;
   }

   public BdButtonProperty btnResetManipulationProperty() {
      return this.btnResetManipulationProperty;
   }

   public BdButtonProperty btnCreateServiceCaseProperty() {
      return this.btnCreateServiceCaseProperty;
   }

   public BdButtonProperty btnManageBluetoothComponentsProperty() {
      return this.btnManageBluetoothComponentsProperty;
   }

   public BdButtonProperty btnEditServiceCaseProperty() {
      return this.btnEditServiceCaseProperty;
   }

   public void switchToMainView() {
      this.diagnosticDetailRootViewModel.unload();
      this.overviewVisibleProperty().set(true);
      this.statusAreaVisibleProperty().set(false);
   }

   boolean isComponentConnected(DiagnosticOverviewComponent comp) {
      return comp.getConnected();
   }

   public void onComponentSelect(DiagnosticOverviewComponent diagnosable) {
      this.diagnosticDetailRootViewModel.selectedComponentTile().set(diagnosable);
   }

   public BooleanProperty overviewVisibleProperty() {
      return this.overviewVisible;
   }

   public void setOnCloseCallback(Runnable onCloseCallback) {
      this.onCloseCallback = onCloseCallback;
   }

   @Override
   public void setForceFlashMode(@NotNull ForceFlashMode newValue) {
      if (this.debugButtons != null) {
         this.debugButtons.setForceFlashMode(newValue);
      }
   }

   public DiagnosticDetailsViewModel getDiagnosticDetailRootViewModel() {
      return this.diagnosticDetailRootViewModel;
   }

   public BooleanBinding isUpdateAvailableForSystem() {
      return this.isAnyComponentUpdateAvailable.and(this.model.isIbdAndLoggedIn());
   }
}
