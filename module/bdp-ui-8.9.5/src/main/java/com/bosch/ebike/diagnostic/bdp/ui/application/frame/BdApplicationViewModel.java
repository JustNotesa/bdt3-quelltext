package com.bosch.ebike.diagnostic.bdp.ui.application.frame;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.DeepSleep.Events.DeepSleepDetected;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.ForceFlashController;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.ForceFlashController.ForceFlashMode;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Authentication.LogoutParameters;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Authentication.Methods.Logout;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IbdLicense.Methods.ClearOfflineLicenseExpiredAndTrigger;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.Events;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.States;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.StateMachineAddress.DataPoints.CurrentState;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.StateMachineAddress.Methods.DispatchEvent;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.StateMachineAddress.Methods.Start;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.CurrentRole;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.WorkerMode;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.Methods.SetWorkerModeForCurrentSessionOnly;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.urls.ExternalSystemUrl;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.AccessToken;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.browser.BrowserStarter;
import com.bosch.ebike.diagnostic.bdp.ui.common.event.type.MenuItem;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.PkiWarningProvider;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModuleViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.service.listener.BatteryChargerConnectedPopupHandler;
import com.bosch.ebike.diagnostic.bdp.ui.service.listener.MultipleDevicesConnectedPopupHandler;
import com.bosch.ebike.diagnostic.bdp.ui.service.listener.ServiceChargePopupHandler;
import com.bosch.ebike.diagnostic.bdp.ui.util.ApplicationUtils;
import com.bosch.ebike.diagnostic.bdp.ui.util.ExternalSystemUrlResolver;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.browser.ConfigurationBrowserViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.DiagnosticOverviewViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.missingsoftware.bes2.MissingBes2ToolPopupHandler;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.ProductionViewModel;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.concurrent.TaskFactory;
import com.bosch.ebike.diagnostic.common.common.data.EConnectedState;
import com.bosch.ebike.diagnostic.common.common.data.RoleType;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.domain.hsm.Dongle;
import com.bosch.ebike.diagnostic.domain.hsm.Hsm.Events.DongleAdded;
import com.google.inject.Inject;
import java.util.function.Consumer;
import javafx.application.Platform;
import javafx.beans.property.BooleanProperty;
import javafx.stage.Stage;
import kotlin.Unit;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BdApplicationViewModel implements BdViewModel {
   private static final Logger LOGGER = LoggerFactory.getLogger(BdApplicationViewModel.class);
   public static final Long HSM_UPDATE_CHECK_INITIAL_DELAY_MS = 5000L;
   public static final Long DEFAULT_MAX_DELAY_NEXT_CHECK_MS = 86400000L;
   @Inject
   private ExternalSystemUrlResolver externalSystemUrlResolver;
   @Inject
   private Bus bus;
   @Inject
   protected UiParticipantMixin mixin;
   @Inject
   protected TaskFactory taskFactory;
   @Inject
   private OemWorkerModeProperty oemWorkerMode;
   @Inject
   private Settings settings;
   @Inject
   private MissingBes2ToolPopupHandler missingBes2ToolPopupHandler;
   @Inject
   private MultipleDevicesConnectedPopupHandler multipleDevicesConnectedPopupHandler;
   @Inject
   private BatteryChargerConnectedPopupHandler batteryChargerConnectedPopupHandler;
   @Inject
   private ServiceChargePopupHandler serviceChargePopupHandler;
   @Inject
   private ApplicationWindowManager applicationWindowManager;
   @Inject
   private HsmUpdatePopupManager hsmUpdatePopupManager;
   @Inject
   protected PkiWarningProvider pkiWarningProvider;
   @Inject
   protected BrowserStarter browserStarter;
   private Runnable onSetForceFlashCallback;
   private Runnable onSetForceFlashBlCallback;
   private Stage primaryStage;
   private States currentState;

   private Consumer<EConnectedState> createApplicationFocusHandler() {
      return connectedState -> {
         if (EConnectedState.isConnected(connectedState) && this.primaryStage != null) {
            Platform.runLater(this.applicationWindowManager::bringToFront);
         }
      };
   }

   @Override
   public void init() {
      this.subscribeToStartupState(this::handleCurrentStateChange);
      this.mixin.subscribeToDataPoint(RemoteControl.INSTANCE.getDataPoints().getConnectedState(), this.createApplicationFocusHandler());
      Either<ErrorResult, Boolean> started = this.bus.rpcSync(Start.INSTANCE);
      if (!Boolean.TRUE.equals(started.orElse(false))) {
         throw new RuntimeException("Something bad happened during startup state machine setup! " + started);
      }

      this.startHsmUpdateDaemon();
   }

   protected void startHsmUpdateDaemon() {
      Long period = this.settings.get(Setting.HsmUpdateCheckFrequencyMs);
      if (period == null || DEFAULT_MAX_DELAY_NEXT_CHECK_MS < period) {
         period = DEFAULT_MAX_DELAY_NEXT_CHECK_MS;
      }

      this.taskFactory
         .create()
         .background(this.hsmUpdatePopupManager::checkIfCertificateIsOutdatedAndShowPopup)
         .executeWithFixRate(HSM_UPDATE_CHECK_INITIAL_DELAY_MS, period);
      this.mixin.subscribe(DongleAdded.INSTANCE, (Consumer<Dongle>) it -> this.hsmUpdatePopupManager.checkIfCertificateIsOutdatedAndShowPopup());
   }

   public void toggleWorkerMode() {
      RoleType currentRole = this.bus.read(CurrentRole.INSTANCE);
      if (currentRole != null && currentRole.isOem()) {
         boolean newWorkerMode = !Boolean.TRUE.equals(this.bus.read(WorkerMode.INSTANCE));
         this.bus.rpcSync(SetWorkerModeForCurrentSessionOnly.INSTANCE, newWorkerMode).handleLeft(EitherUtils.log(LOGGER, "Error setting worker mode"));
      }
   }

   private boolean isProductionOrConfigManagement(BdModuleViewModel viewModel) {
      return viewModel instanceof ProductionViewModel || viewModel instanceof ConfigurationBrowserViewModel;
   }

   private boolean isDiagnosticWithDebugButtons(BdModuleViewModel viewModel) {
      return viewModel instanceof DiagnosticOverviewViewModel && this.settings.get(Setting.ShowDebugButtons);
   }

   public void setForceFlash(BdModuleViewModel viewModel) {
      if (viewModel instanceof ForceFlashController && (this.isProductionOrConfigManagement(viewModel) || this.isDiagnosticWithDebugButtons(viewModel))) {
         ((ForceFlashController)viewModel).setForceFlashMode(ForceFlashMode.APPLICATION);
         if (this.onSetForceFlashCallback != null) {
            this.onSetForceFlashCallback.run();
         }
      }
   }

   public void setForceFlashBl(BdModuleViewModel viewModel) {
      if (viewModel instanceof ForceFlashController && (this.isProductionOrConfigManagement(viewModel) || this.isDiagnosticWithDebugButtons(viewModel))) {
         ((ForceFlashController)viewModel).setForceFlashMode(ForceFlashMode.BOOTLOADER);
         if (this.onSetForceFlashBlCallback != null) {
            this.onSetForceFlashBlCallback.run();
         }
      }
   }

   public void subscribeToStartupState(Consumer<States> callback) {
      this.mixin.subscribeToDataPointAndRead(CurrentState.INSTANCE, callback);
   }

   public void subscribeToDeepSleepDetected(Runnable callback) {
      this.mixin.subscribe(DeepSleepDetected.INSTANCE, (Consumer<Unit>) u -> callback.run());
   }

   public void setOnSetForceFlashCallback(Runnable action) {
      this.onSetForceFlashCallback = action;
   }

   public void setOnSetForceFlashBlCallback(Runnable action) {
      this.onSetForceFlashBlCallback = action;
   }

   public void relayClickLogin() {
      LOGGER.debug("Popup clicked on login");
   }

   public void relayClickOk() {
      LOGGER.debug("Popup clicked on ok");
      this.externalSystemUrlResolver.openUrlInBrowser(ExternalSystemUrl.DEALER_PORTAL_LICENSING);
   }

   public void relayClickLogout() {
      LOGGER.debug("Popup clicked on logout");
      this.bus.rpcSync(ClearOfflineLicenseExpiredAndTrigger.INSTANCE).handleLeft(err -> LOGGER.error("Error clearing license flag for logout: {}", err));
      this.bus.rpcAsync(Logout.INSTANCE, new LogoutParameters(true, this.browserStarter::browseTo), result -> {
         if (result.isLeft()) {
            LOGGER.error("Error requesting logout: {}", result.getLeft());
         }
      });
   }

   public void relayClickCancel() {
      LOGGER.debug("Popup clicked on cancel");
      this.bus.rpcAsync(DispatchEvent.INSTANCE, Events.REQUEST_OFFLINE_MODE, result -> {
         if (result.isLeft()) {
            LOGGER.error("Error request calling DispatchEvent: {}", result.getLeft());
         }
      });
   }

   public void relayClickShutdown() {
      LOGGER.debug("Popup requested app shutdown");
      ApplicationUtils.shutdownApplication(0);
   }

   public BooleanProperty getOemWorkerMode() {
      return this.oemWorkerMode;
   }

   public void injectWindowTitle(Stage primaryStage) {
      this.primaryStage = primaryStage;
      this.missingBes2ToolPopupHandler.init();
      this.multipleDevicesConnectedPopupHandler.init();
      this.batteryChargerConnectedPopupHandler.init();
      this.serviceChargePopupHandler.init();
   }

   public States getCurrentState() {
      return this.currentState;
   }

   private void handleCurrentStateChange(States state) {
      this.currentState = state;
   }

   protected boolean isStatusAreaDeactivated(MenuItem clickedMenuItem) {
      switch (clickedMenuItem) {
         case SERVICE_AND_REPORTS:
         case SERVICE_BOOK:
         case REPORT_CUSTOMER:
         case REPORT_DEALER:
         case REPORT_MANUFACTURER:
         case CONFIGURATION:
         case HOME:
         case PRODUCTION:
         case ASSIST_MODES:
         case CONFIGURATION_EBIKE:
         case SERVICE_INSPECTION:
            return true;
         default:
            return false;
      }
   }

   @Nullable
   protected String getUserMail() {
      AccessToken token = this.bus.read(com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Authentication.DataPoints.AccessToken.INSTANCE);
      return token != null ? token.getUserEmail() : null;
   }
}
