package com.bosch.ebike.diagnostic.bdp.ui.view.startcenter;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.idconflict.IdConflict.DataPoints.IsIdConflictPresent;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.Events;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.StateMachineAddress.Methods.DispatchEvent;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.CurrentRole;
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCalloutProperty;
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCalloutBase.CalloutType;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.control.starttile.StartTileProperty;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.bdp.ui.common.event.UserActionEventPublisher;
import com.bosch.ebike.diagnostic.bdp.ui.common.event.type.MenuItem;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.InjectTexts;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModuleViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.ModuleId;
import com.bosch.ebike.diagnostic.bdp.ui.view.startcenter.starttile.BctTileStateManager;
import com.bosch.ebike.diagnostic.bdp.ui.view.startcenter.starttile.CloudServicesTileStateManager;
import com.bosch.ebike.diagnostic.bdp.ui.view.startcenter.starttile.ConfigurationManagementTileStateManager;
import com.bosch.ebike.diagnostic.bdp.ui.view.startcenter.starttile.DiagnosticTileStateManager;
import com.bosch.ebike.diagnostic.bdp.ui.view.startcenter.starttile.ProductionTileStateManager;
import com.bosch.ebike.diagnostic.bdp.ui.view.startcenter.starttile.ServiceReportsTileStateManager;
import com.bosch.ebike.diagnostic.bdp.ui.view.toolupdatemanager.callout.UpdateAvailableCalloutTexts;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.concurrent.TaskFactory;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.domain.bct.api.client.BctAddress.DataPoints.NumberOfBcts;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
public class StartCenterViewModel extends BdModuleViewModel {
   private static final Logger LOGGER = LoggerFactory.getLogger(StartCenterViewModel.class);
   private static final int CLOUD_LOG_ENTRY_BOUNDARY = 9;
   private final UserActionEventPublisher eventPublisher;
   private final ProductionTileStateManager productionTileStateManager;
   private final ConfigurationManagementTileStateManager configurationManagementTileStateManager;
   private final DiagnosticTileStateManager diagnosticTileStateManager;
   private final ServiceReportsTileStateManager serviceReportsTileStateManager;
   private final CloudServicesTileStateManager cloudServicesTileStateManager;
   private final BctTileStateManager bctTileStateManager;
   private final BdCalloutProperty logEntryCalloutProperty = new BdCalloutProperty(CalloutType.ERROR);
   private final BdCalloutProperty bikeIdConflictCallout = new BdCalloutProperty();
   private final BdCalloutProperty bdpUpdateCallout = new BdCalloutProperty();
   private final List<Consumer<String>> startTileClickListeners = new ArrayList<>();
   private StartCenterTexts textProperties;
   @Inject
   protected TaskFactory taskFactory;
   @Inject
   private Settings settings;
   @Inject
   private BdPropertiesFactory propertiesFactory;
   @Inject
   private StartCenterModel startCenterModel;
   @InjectTexts
   private UpdateAvailableCalloutTexts updateAvailableCalloutTexts;

   @Inject
   public StartCenterViewModel(
      ProductionTileStateManager productionTileStateManager,
      ConfigurationManagementTileStateManager configurationManagementTileStateManager,
      DiagnosticTileStateManager diagnosticTileStateManager,
      ServiceReportsTileStateManager serviceReportsTileStateManager,
      CloudServicesTileStateManager cloudServicesTileStateManager,
      BctTileStateManager bctTileStateManager,
      UserActionEventPublisher eventPublisher,
      Bus bus,
      UIExecutor uiExecutor
   ) {
      super(bus, uiExecutor, ModuleId.START_CENTER);
      this.productionTileStateManager = productionTileStateManager;
      this.configurationManagementTileStateManager = configurationManagementTileStateManager;
      this.diagnosticTileStateManager = diagnosticTileStateManager;
      this.serviceReportsTileStateManager = serviceReportsTileStateManager;
      this.cloudServicesTileStateManager = cloudServicesTileStateManager;
      this.bctTileStateManager = bctTileStateManager;
      this.enableModuleSwitchProperty().set(true);
      this.eventPublisher = eventPublisher;
   }

   @Override
   public void init() {
      super.init();
      this.textProperties = this.propertiesFactory.createTextProperties(StartCenterTexts.class);
      this.initCalloutBikeIdConflict();
      this.initLogEntryCalloutProperty();
      this.initBdpUpdateCallout();
      this.getActionBarControl().setManagedAndVisible(false);
      this.getActionBarControl().setServiceIntervalManagedAndVisible(false);
   }

   @Override
   public void load() {
      super.load();
      this.startCenterModel.setMainUseCaseToStartCenter();
      this.getParticipant().subscribeToDataPointAndReadFromUi(IsIdConflictPresent.INSTANCE, this::updateIdConflictCalloutVisibility);
      this.getParticipant().subscribeToDataPointFromUi(RemoteControl.INSTANCE.getDataPoints().getConnectedState(), bikeConnected -> {
         boolean isIBD = this.getBus().read(CurrentRole.INSTANCE).isIbd();
         boolean isBikeConnected = Boolean.TRUE.equals(bikeConnected.getConnected());
         if (isBikeConnected && isIBD && this.isStartupToDiagnosticEnabled()) {
            this.eventPublisher.publishEvent(MenuItem.DIAGNOSTIC);
         }
      });
      this.getParticipant().subscribeToDataPointFromUi(NumberOfBcts.INSTANCE, numberOfBcts -> {
         boolean isIBD = this.getBus().read(CurrentRole.INSTANCE).isIbd();
         boolean startupToBctActive = this.isStartupToDiagnosticEnabled() && this.isBctEnabled();
         boolean isBctConnected = numberOfBcts == 1;
         if (isBctConnected && isIBD && startupToBctActive) {
            this.eventPublisher.publishEvent(MenuItem.BCT);
         }
      });
      this.startCenterModel.startSubscriptions();
   }

   @Override
   public void unload() {
      super.unload();
      this.startCenterModel.stopSubscriptions();
   }

   private void initCalloutBikeIdConflict() {
      this.bikeIdConflictCallout.typeProperty().set(CalloutType.ERROR);
      this.bikeIdConflictCallout.labelTextProperty().bind(this.textProperties.idConflictDetected());
      this.bikeIdConflictCallout.managedProperty().bind(this.bikeIdConflictCallout.visibleProperty());
   }

   private void initLogEntryCalloutProperty() {
      this.logEntryCalloutProperty.managedProperty().bind(this.logEntryCalloutProperty.visibleProperty());
      this.logEntryCalloutProperty.visibleProperty().set(false);
   }

   private void initBdpUpdateCallout() {
      this.bdpUpdateCallout
         .visibleProperty()
         .bind(this.startCenterModel.getMayUpdateBdp().and(this.startCenterModel.isLoggedIn()).and(this.startCenterModel.getUpdateInfo().isNotNull()));
      this.bdpUpdateCallout.labelTextProperty().bind(this.updateAvailableCalloutTexts.startCenterText());
      this.bdpUpdateCallout.customIconProperty().set(BdIcon.UPDATE);
   }

   private void updateIdConflictCalloutVisibility(Boolean newState) {
      this.bikeIdConflictCallout.visibleProperty().set(Boolean.TRUE.equals(newState));
   }

   public void addStartTileClickedListener(Consumer<String> listener) {
      this.startTileClickListeners.add(listener);
   }

   protected void fireStartTileSelectedEvent(String startTileId) {
      LOGGER.debug("Tile clicked: {}", startTileId);

      for (Consumer<String> listener : this.startTileClickListeners) {
         listener.accept(startTileId);
      }
   }

   public void handleLogin() {
      LOGGER.info("Login clicked on start center tile");
      this.getBus().rpcSync(DispatchEvent.INSTANCE, Events.TRIGGER);
   }

   public StartTileProperty getProductionTileStateManager() {
      return this.productionTileStateManager.getStartTileProperty();
   }

   public StartTileProperty getConfigMgmtTileStateManager() {
      return this.configurationManagementTileStateManager.getStartTileProperty();
   }

   public StartTileProperty getDiagnosticTileStateManager() {
      return this.diagnosticTileStateManager.getStartTileProperty();
   }

   public StartTileProperty getServiceReportsTileStateManager() {
      return this.serviceReportsTileStateManager.getStartTileProperty();
   }

   public StartTileProperty getCloudServicesTileStateManager() {
      return this.cloudServicesTileStateManager.getStartTileProperty();
   }

   public StartTileProperty getBctTileStateManager() {
      return this.bctTileStateManager.getStartTileProperty();
   }

   public void onCloudLogEntryNumberChanged(Integer cloudLogEntryNumber) {
      if (null != cloudLogEntryNumber && cloudLogEntryNumber > 9) {
         this.getUIExecutor()
            .execute(
               () -> this.logEntryCalloutProperty.labelTextProperty().set(MessageFormat.format(this.textProperties.errorLogEntry().get(), cloudLogEntryNumber))
            );
         this.logEntryCalloutProperty.visibleProperty().set(true);
      } else {
         this.logEntryCalloutProperty.visibleProperty().set(false);
      }
   }

   public BdCalloutProperty bdCalloutPropertyBikeIdConflict() {
      return this.bikeIdConflictCallout;
   }

   public BdCalloutProperty logEntryCalloutProperty() {
      return this.logEntryCalloutProperty;
   }

   public BdCalloutProperty updateAvailableCalloutProperty() {
      return this.bdpUpdateCallout;
   }

   public boolean isBctEnabled() {
      return Boolean.TRUE.equals(this.settings.get(Setting.enableBct));
   }

   private boolean isStartupToDiagnosticEnabled() {
      return Boolean.TRUE.equals(this.settings.get(Setting.StartupToDiagnostic));
   }
}
