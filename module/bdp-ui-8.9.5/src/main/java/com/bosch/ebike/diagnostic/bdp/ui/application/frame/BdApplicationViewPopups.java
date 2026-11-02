package com.bosch.ebike.diagnostic.bdp.ui.application.frame;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.States;
import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.BdPopupControl;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.BdButtons;
import com.bosch.ebike.diagnostic.bdp.ui.common.event.UserActionEventPublisher;
import com.bosch.ebike.diagnostic.bdp.ui.common.event.type.MenuItem;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdPopupManager;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider;
import com.bosch.ebike.diagnostic.bdp.ui.data.login.LoginRole;
import com.bosch.ebike.diagnostic.bdp.ui.view.settings.basesettings.location.LogLocationValidator;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.data.EConnectedState;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.common.common.util.LazySupplier;
import com.bosch.ebike.diagnostic.domain.bct.api.client.BctAddress.DataPoints.NumberOfBcts;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import com.google.inject.name.Named;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BdApplicationViewPopups {
   private static final Logger LOGGER = LoggerFactory.getLogger(BdApplicationViewPopups.class);
   private final BdApplicationViewModel viewModel;
   private BdPopupControl<Void> multipleDonglesPopup;
   private BdPopupControl<Void> oemDongleRequiredPopup;
   private BdPopupControl<BdButtons> ibdPleaseLoginPopup;
   private BdPopupControl<Void> ibdExpiredLicenseOfflinePopup;
   private BdPopupControl<Void> ibdPleaseProvideDonglePopup;
   private BdPopupControl<Void> ibdPleaseAssignLicensePopup;
   private BdPopupControl<BdButtons> oemPleaseLoginPopup;
   private BdPopupControl<BdButtons> spPleaseLoginPopup;
   private BdPopupControl<Void> oemLoginFailedPopup;
   private BdPopupControl<Void> spLoginFailedPopup;
   private LazySupplier<BdPopupControl<Void>> ibdLoginFailedPopupSupplier;
   private BdPopupControl<Void> deepSleepDetectedPopup;
   @Inject
   private Bus bus;
   @Inject
   private UserActionEventPublisher eventPublisher;
   @Inject
   private LogLocationValidator logLocationValidator;
   @Inject
   private BdPopupProvider popupProvider;
   @Inject
   private BdPopupManager popupManager;
   @Inject
   private UIExecutor uiExecutor;
   @Inject
   @Named("singleThreadedExecutor")
   private ExecutorService singleThreadExecutor;
   @Inject
   private Settings settings;

   @Inject
   public BdApplicationViewPopups(@Assisted BdApplicationViewModel viewModel) {
      this.viewModel = viewModel;
   }

   public void setupPopups() {
      this.uiExecutor.execute(() -> {
         this.setupIBDLoginFailedPopup();
         this.setupIBDPleaseAssignLicensePopup();
         this.setupIBDPleaseLoginPopup();
         this.setupIBDExpiredLicenseOfflinePopup();
         this.setupOEMLoginFailedPopup();
         this.setupOEMPleaseLoginPopup();
         this.setupSPLoginFailedPopup();
         this.setupSPPleaseLoginPopup();
         this.setupMultipleDonglesPopup();
         this.setupDeepSleepDetectedPopup();
         this.viewModel.subscribeToStartupState(this::handleCurrentStateChange);
         this.viewModel.setOnSetForceFlashCallback(this::forceFlashPopupRunnable);
         this.viewModel.setOnSetForceFlashBlCallback(this::forceFlashBlPopupRunnable);
         this.viewModel.subscribeToDeepSleepDetected(this::showDeepSleepDetectedPopup);
      });
   }

   private void showDeepSleepDetectedPopup() {
      this.deepSleepDetectedPopup.show();
   }

   private void handleCurrentStateChange(States state) {
      this.singleThreadExecutor.execute(() -> {
         LOGGER.info("enter handleCurrentStateChange: {}", state);
         this.popupManager.deleteUpToContext(1);
         this.navigateStartScreenAfterLogin(state);
         this.handleLoginFailedStates(state);
         this.handleLicenseStates(state);
         this.handleLoggedOutStates(state);
         this.handleUnknownRoleStates(state);
         this.handleOemModeStates(state);
         LOGGER.info("exit handleCurrentStateChange: {}", state);
      });
   }

   private void handleLicenseStates(States state) {
      if (!States.IBD_NO_VALID_LICENSE.equals(state) && !States.LOGGED_IN_IBD_NO_SYSTEM_ALIAS.equals(state)) {
         this.ibdPleaseAssignLicensePopup.close(null);
      } else {
         this.ibdPleaseAssignLicensePopup.show();
      }
   }

   private void handleUnknownRoleStates(States state) {
      if (States.ROLE_UNKNOWN_MULTIPLE_DONGLES.equals(state)) {
         this.multipleDonglesPopup.show();
      } else {
         this.multipleDonglesPopup.close(null);
      }

      if (States.ROLE_UNKNOWN_OEM_WORKER_NO_DONGLE.equals(state)) {
         this.setupOemDongleRequiredPopup();
         this.oemDongleRequiredPopup.show();
      } else if (Objects.nonNull(this.oemDongleRequiredPopup)) {
         this.oemDongleRequiredPopup.close(null);
      }
   }

   private void handleLoggedOutStates(States state) {
      if (States.LOGGED_OUT_IBD.equals(state)) {
         this.ibdPleaseLoginPopup.show();
      } else {
         this.ibdPleaseLoginPopup.close(null);
      }

      if (States.LOGGED_OUT_IBD_LICENSE_EXPIRED.equals(state)) {
         this.setupIBDExpiredLicenseOfflinePopup();
         this.ibdExpiredLicenseOfflinePopup.show();
      } else {
         this.ibdExpiredLicenseOfflinePopup.close(null);
      }

      if (States.LOGGED_OUT_OEM.equals(state)) {
         this.oemPleaseLoginPopup.show();
      } else {
         this.oemPleaseLoginPopup.close(null);
      }

      if (States.LOGGED_OUT_SP.equals(state)) {
         this.spPleaseLoginPopup.show();
      } else {
         this.spPleaseLoginPopup.close(null);
      }
   }

   private void handleLoginFailedStates(States state) {
      if (States.LOGIN_FAILED_OEM_OR_SP_DONGLE_EXPECTED.equals(state)) {
         this.setupIBDPleaseProvideDonglePopup();
         this.ibdPleaseProvideDonglePopup.show();
      } else if (Objects.nonNull(this.ibdPleaseProvideDonglePopup)) {
         this.ibdPleaseProvideDonglePopup.close(null);
      }

      if (States.LOGIN_FAILED_IBD.equals(state)) {
         this.ibdLoginFailedPopupSupplier.get().show();
      } else if (this.ibdLoginFailedPopupSupplier.isEvaluated()) {
         this.ibdLoginFailedPopupSupplier.get().close(null);
         this.ibdLoginFailedPopupSupplier.invalidate();
      }

      if (States.LOGIN_FAILED_OEM.equals(state)) {
         this.oemLoginFailedPopup.show();
      } else {
         this.oemLoginFailedPopup.close(null);
      }

      if (States.LOGIN_FAILED_SP.equals(state)) {
         this.spLoginFailedPopup.show();
      } else {
         this.spLoginFailedPopup.close(null);
      }
   }

   protected void navigateStartScreenAfterLogin(States state) {
      boolean isOemWorker = States.LOGGED_IN_OEM_WORKER.equals(state) || States.OFFLINE_MODE_WORKER.equals(state);
      EConnectedState bikeConnected = this.bus.read(RemoteControl.INSTANCE.getDataPoints().getConnectedState());
      boolean isBikeConnected = Boolean.TRUE.equals(Objects.requireNonNull(bikeConnected).getConnected());
      Boolean ibdStartupSettingActive = this.settings.get(Setting.StartupToDiagnostic);
      Boolean isBctEnabled = this.settings.get(Setting.enableBct);
      Integer numberOfBcts = this.bus.read(NumberOfBcts.INSTANCE);
      boolean isBctConnected = numberOfBcts != null && numberOfBcts == 1;
      boolean isIbd = States.OFFLINE_MODE_IBD.equals(state) || States.LOGGED_IN_IBD.equals(state);
      if (isOemWorker && !this.settings.get(Setting.DiagnosticTileEnabledForWorker)) {
         this.uiExecutor.execute(() -> this.eventPublisher.publishEvent(MenuItem.PRODUCTION));
      } else if (isIbd && ibdStartupSettingActive && isBikeConnected && !isBctConnected) {
         this.uiExecutor.execute(() -> this.eventPublisher.publishEvent(MenuItem.DIAGNOSTIC));
      } else if (isIbd && ibdStartupSettingActive && isBctConnected && isBctEnabled && !isBikeConnected) {
         this.uiExecutor.execute(() -> this.eventPublisher.publishEvent(MenuItem.BCT));
      } else {
         this.uiExecutor.execute(() -> this.eventPublisher.publishEvent(MenuItem.HOME));
      }
   }

   private void handleOemModeStates(States state) {
      if (States.LOGGED_OUT_OEM.equals(state)
         || States.LOGGED_IN_OEM.equals(state)
         || States.OFFLINE_MODE_OEM.equals(state)
         || States.LOGGED_IN_OEM_WORKER.equals(state)
         || States.OFFLINE_MODE_WORKER.equals(state)) {
         this.logLocationValidator.ensureValidLogPathIsSet();
      }
   }

   private void forceFlashPopupRunnable() {
      this.popupProvider.getForceFlashRunnableSimplePopup().show();
   }

   private void forceFlashBlPopupRunnable() {
      this.popupProvider.getForceFlashBlRunnableSimplePopup().show();
   }

   private void setupIBDPleaseProvideDonglePopup() {
      if (this.ibdPleaseProvideDonglePopup == null) {
         this.ibdPleaseProvideDonglePopup = this.popupProvider.getIbdPleaseProvideDongle();
      }
   }

   private void setupIBDLoginFailedPopup() {
      this.ibdLoginFailedPopupSupplier = new LazySupplier<>(() -> this.popupProvider.getIbdLoginFailed(this.createLogoutAction(), this.viewModel.getUserMail()));
   }

   private void setupOEMLoginFailedPopup() {
      if (this.oemLoginFailedPopup == null) {
         this.oemLoginFailedPopup = this.popupProvider.getOemLoginFailed(this.createLogoutAction());
      }
   }

   private void setupSPLoginFailedPopup() {
      if (this.spLoginFailedPopup == null) {
         this.spLoginFailedPopup = this.popupProvider.getSpLoginFailed(this.createLogoutAction());
      }
   }

   private Runnable createLogoutAction() {
      return this.viewModel::relayClickLogout;
   }

   private void setupIBDPleaseAssignLicensePopup() {
      this.ibdPleaseAssignLicensePopup = this.popupProvider.getIbdPleaseAssignLicense();
   }

   private void showIbdLoginFailedPopup() {
      this.ibdLoginFailedPopupSupplier.get().show();
   }

   private void setupIBDExpiredLicenseOfflinePopup() {
      if (this.ibdExpiredLicenseOfflinePopup == null) {
         this.ibdExpiredLicenseOfflinePopup = this.popupProvider.getExpiredLicenseOffline();
      }
   }

   private void setupIBDPleaseLoginPopup() {
      if (this.ibdPleaseLoginPopup == null) {
         this.ibdPleaseLoginPopup = this.popupProvider
            .getLoginPopup(new PopupButtonClickListener(this.viewModel), LoginRole.IBD, this::showIbdLoginFailedPopup);
      }
   }

   private void setupOEMPleaseLoginPopup() {
      if (this.oemPleaseLoginPopup == null) {
         this.oemPleaseLoginPopup = this.popupProvider.getLoginPopup(new PopupButtonClickListener(this.viewModel), LoginRole.OEM, null);
      }
   }

   private void setupSPPleaseLoginPopup() {
      if (this.spPleaseLoginPopup == null) {
         this.spPleaseLoginPopup = this.popupProvider.getLoginPopup(new PopupButtonClickListener(this.viewModel), LoginRole.SP, null);
      }
   }

   private void setupMultipleDonglesPopup() {
      if (this.multipleDonglesPopup == null) {
         this.multipleDonglesPopup = this.popupProvider.getMultipleDongles();
      }
   }

   private void setupOemDongleRequiredPopup() {
      if (this.oemDongleRequiredPopup == null) {
         this.oemDongleRequiredPopup = this.popupProvider.getOemDongleRequired();
      }
   }

   void setupDeepSleepDetectedPopup() {
      if (this.deepSleepDetectedPopup == null) {
         this.deepSleepDetectedPopup = this.popupProvider.getDeepSleepPopup();
      }
   }

   public interface Provider {
      BdApplicationViewPopups provide(BdApplicationViewModel applicationViewModel);
   }
}
