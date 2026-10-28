package com.bosch.ebike.diagnostic.bdp.ui.popup.provider;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.remotebike.RemoteBikeConfiguration.OemDownloadConfigurationResult;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.BikeConfigurationData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.BikeProductionData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ConfigurationData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.ProductionContainerData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.abs.AbsConfigData;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.Bes2DuApplication;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.bdp.domain.service.assistmode.AssistMode;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.ServiceBookEntry;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicecase.ServiceCaseService.UseCase;
import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.BdPopupControl;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.BdButtons;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopup;
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider;
import com.bosch.ebike.diagnostic.bdp.ui.contract.progress.ProgressSpinnerTexts;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.CertificateRenewalResult;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ConfigurationDetails;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ConfigurationEditInitialAction;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ConfigurationMovingUserChoice;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ConfigurationTreeItem;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.DataComparer;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ProductionConfiguration;
import com.bosch.ebike.diagnostic.bdp.ui.data.difference.DifferenceDecision;
import com.bosch.ebike.diagnostic.bdp.ui.data.errordialog.ErrorDialogType;
import com.bosch.ebike.diagnostic.bdp.ui.data.licensing.LicenseRenewState;
import com.bosch.ebike.diagnostic.bdp.ui.data.login.LoginRole;
import com.bosch.ebike.diagnostic.bdp.ui.data.timesync.TimeSyncPhase;
import com.bosch.ebike.diagnostic.bdp.ui.popup.assistmode.bes2.Bes2AssistModeTransferSummaryPopup;
import com.bosch.ebike.diagnostic.bdp.ui.popup.assistmode.bes3.Bes3AssistModeTransferSummaryPopup;
import com.bosch.ebike.diagnostic.bdp.ui.popup.ble.guide.BluetoothGuidePopup;
import com.bosch.ebike.diagnostic.bdp.ui.popup.ble.pairing.BluetoothPairingPopup;
import com.bosch.ebike.diagnostic.bdp.ui.popup.ble.production.BluetoothAddressInputPopup;
import com.bosch.ebike.diagnostic.bdp.ui.popup.configuration.ConfigurationConfirmPopup;
import com.bosch.ebike.diagnostic.bdp.ui.popup.productionwsstestpopup.ProductionWssTestPopup;
import com.bosch.ebike.diagnostic.bdp.ui.service.logentry.LogEntryUploadErrorPopup;
import com.bosch.ebike.diagnostic.bdp.ui.view.bikeconfiguration.popups.biketransfer.BikeConfigurationTransferPopup;
import com.bosch.ebike.diagnostic.bdp.ui.view.biketransfer.bes2.Bes2BikeTransferPopup;
import com.bosch.ebike.diagnostic.bdp.ui.view.biketransfer.bes3.Bes3BikeTransferPopup;
import com.bosch.ebike.diagnostic.bdp.ui.view.biketransfer.data.BikeTransferDetails;
import com.bosch.ebike.diagnostic.bdp.ui.view.checkupdate.popup.UpdateRequestPopup;
import com.bosch.ebike.diagnostic.bdp.ui.view.componenttest.pdfpreview.ComponentTestReportPreviewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.view.componenttester.simpleicondialog.SimpleIconDialogPopup;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.browser.ConfigurationBrowserModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.browser.ConfigurationEditResult;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.browser.ProductionPopup;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.browser.difference.DifferencePopup;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.browser.popup.ConfigurationBrowserPopup;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.browser.popup.ConfigurationBrowserPopupConfiguration;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.certificates.CertificateRenewalPopup;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.delete.ConfigurationDeletePopup;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.delete.ContainerDeleteViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.oemimport.ConfigurationImportViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.overview.ConfigurationOverviewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.overview.LimitedViewInfo;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.overview.confirmation.AbsConfirmationPopup;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.progressspinner.ProgressSpinnerPopup;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.properties.ProductionContainerDetailsViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.view.configurationchange.popup.ConfigurationChangePopup;
import com.bosch.ebike.diagnostic.bdp.ui.view.confirmation.ConfirmationPopup;
import com.bosch.ebike.diagnostic.bdp.ui.view.containerimport.popup.ContainerImportPopup;
import com.bosch.ebike.diagnostic.bdp.ui.view.deepsleep.DeepSleepDetectedPopup;
import com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.functionreset.bikelockreset.BikeLockResetPopup;
import com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.functionreset.manipulationreset.ManipulationResetPopup;
import com.bosch.ebike.diagnostic.bdp.ui.view.download.FileDownloadPopup;
import com.bosch.ebike.diagnostic.bdp.ui.view.firmwareupdate.popup.Bui330ReconnectPopup;
import com.bosch.ebike.diagnostic.bdp.ui.view.firmwareupdate.popup.ComponentUpdateViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.view.help.HelpViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.view.idconflict.ResolveIdConflictPopup;
import com.bosch.ebike.diagnostic.bdp.ui.view.license.LicensePopup;
import com.bosch.ebike.diagnostic.bdp.ui.view.licenserenew.LicenseRenewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.view.login.LoginErrorOccurredPopup;
import com.bosch.ebike.diagnostic.bdp.ui.view.login.boschserverdown.BoschServerDownPopup;
import com.bosch.ebike.diagnostic.bdp.ui.view.missingsoftware.bes2.MissingBes2ToolPopup;
import com.bosch.ebike.diagnostic.bdp.ui.view.multipledevices.MultipleDevicesConnected;
import com.bosch.ebike.diagnostic.bdp.ui.view.multipledevices.MultipleDevicesConnectedPopup;
import com.bosch.ebike.diagnostic.bdp.ui.view.productiondata.ProductionDataViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.view.profile.ProfileViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.view.proxysettings.ProxySettingsPopup;
import com.bosch.ebike.diagnostic.bdp.ui.view.remoteconfigurationchange.ticketdetailsintegrationpopup.TicketDetailsIntegrationPopup;
import com.bosch.ebike.diagnostic.bdp.ui.view.remoteconfigurationchange.uploadchange.UploadChangeViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.view.settings.basesettings.location.LogLocationPopup;
import com.bosch.ebike.diagnostic.bdp.ui.view.settings.settingsintegration.SettingsIntegrationPopup;
import com.bosch.ebike.diagnostic.bdp.ui.view.ticketing.TicketingViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.view.ticketing.servicecasedialog.ServiceCaseDialogPopup;
import com.bosch.ebike.diagnostic.bdp.ui.view.timesync.TimeSynchronizationPopup;
import com.bosch.ebike.diagnostic.bdp.ui.view.toolupdatemanager.view.ToolUpdateManagerPopup;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.util.SubscribableProgress;
import com.bosch.ebike.diagnostic.domain.crypto.ValidationResult;
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.api.Bes3BikeUpdate;
import com.google.inject.Inject;
import com.google.inject.Provider;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import javafx.beans.binding.StringBinding;
import javafx.beans.binding.StringExpression;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.stage.Window;
import kotlin.Pair;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class BdPopupProviderImpl implements BdPopupProvider {
   @Inject
   private ProgressSpinnerPopup.Provider progressSpinnerProvider;
   @Inject
   private MultipleDevicesConnectedPopup multipleDevicesConnectedPopup;
   @Inject
   private ProxySettingsPopup.Provider proxySettingsProvider;
   @Inject
   private LoginPopup.Provider loginProvider;
   @Inject
   private LicensePopup.Provider licenseManagementProvider;
   @Inject
   private TimeSynchronizationPopup.Provider timeSynchronizationProvider;
   @Inject
   private ComponentUpdateViewPopup.Provider componentUpdateProvider;
   @Inject
   private ProductionDataViewPopup.Provider productionDataProvider;
   @Inject
   private Bes3BikeTransferPopup.Provider bikeTransferProvider;
   @Inject
   private HelpViewPopup.Provider helpViewProvider;
   @Inject
   private SettingsIntegrationPopup.Provider settingsIntegrationProvider;
   @Inject
   private ProfileViewPopup.Provider profileViewProvider;
   @Inject
   private TicketingViewPopup.Provider ticketingViewProvider;
   @Inject
   private ConfirmationPopup.Provider confirmationProvider;
   @Inject
   private ConfigurationOverviewPopup.Provider configurationOverViewProvider;
   @Inject
   private AbsConfirmationPopup.Provider absConfirmationProvider;
   @Inject
   private ProductionPopup.Provider productionProvider;
   @Inject
   private CertificateRenewalPopup.Provider certificateRenewalProvider;
   @Inject
   private LicenseRenewPopup.Provider licenseRenewProvider;
   @Inject
   private ConfigurationImportViewPopup.Provider configurationImportProvider;
   @Inject
   private UpdateRequestPopup.Provider updateRequestProvider;
   @Inject
   private DifferencePopup.Provider differenceProvider;
   @Inject
   private ServiceCaseDialogPopup.Provider serviceCaseProvider;
   @Inject
   private TicketDetailsIntegrationPopup.Provider ticketDetailsIntegrationProvider;
   @Inject
   private BikeConfigurationTransferPopup.Provider bikeConfigurationTransferProvider;
   @Inject
   private Provider<ConfigurationChangePopup> configurationChangeProvider;
   @Inject
   private ConfigurationBrowserPopup.Provider configurationBrowserProvider;
   @Inject
   private ContainerImportPopup.Provider containerImportProvider;
   @Inject
   private ConfigurationDeletePopup.Provider configurationDeletePopupProvider;
   @Inject
   private com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopup.Provider simplePopupProvider;
   @Inject
   private LoginFailedPopup loginFailedPopup;
   @Inject
   private ForceFlashPopup.Provider forceFlashRunnablePopupProvider;
   @Inject
   private ComponentTestReportPreviewPopup.Provider componentTestReportPreviewProvider;
   @Inject
   private MultipleDonglesPopup multipleDonglesPopup;
   @Inject
   private LoginErrorOccurredPopup loginErrorOccurredPopup;
   @Inject
   private OemDongleRequiredPopup oemDongleRequiredPopup;
   @Inject
   private IBDExpiredLicenseOfflinePopup ibdExpiredLicenseOfflinePopup;
   @Inject
   private BoschServerDownPopup boschServerDownPopup;
   @Inject
   private IBDPleaseProvideDonglePopup ibdPleaseProvideDonglePopup;
   @Inject
   private DeepSleepDetectedPopup.Provider deepSleepPopupProvider;
   @Inject
   private ProductionWssTestPopup.Provider productionWssTestPopupProvider;
   @Inject
   private BluetoothAddressInputPopup.Provider bluetoothAddressInputPopupProvider;
   @Inject
   private ResolveIdConflictPopup.Provider resolveIdConflictPopUpProvider;
   @Inject
   private ConfigurationConfirmPopup.Provider configurationConfirmPopupProvider;
   @Inject
   private Bes3AssistModeTransferSummaryPopup.Provider assistModeTransferSummaryPopupProvider;
   @Inject
   private DuplicateConfigurationPopup.Provider duplicateConfigurationPopupProvider;
   @Inject
   private DiscardConfigurationPopup.Provider discardConfigurationPopupProvider;
   @Inject
   private CloseToolConfirmationPopup.Provider closeToolConfirmationPopupProvider;
   @Inject
   private ErrorDialogPopup.Provider errorDialogPopupProvider;
   @Inject
   private ActuatorTestExecutionError.Provider actuatorTestExecutionErrorProvider;
   @Inject
   private ActuatorTestErrorHint.Provider actuatorTestErrorHintProvider;
   @Inject
   private RenewDonglePopup.Provider renewDonglePopupProvider;
   @Inject
   private HsmValidationErrorPopup.Provider hsmValidationErrorPopupProvider;
   @Inject
   private LogEntryUploadErrorPopup.Provider logEntryUploadErrorPopupProvider;
   @Inject
   private TeamViewerMissingPopup.Provider teamViewerMissingPopupProvider;
   @Inject
   private BcmRestartResetInformationPopup.Provider bcmRestartResetInformationPopupProvider;
   @Inject
   private BikeLockResetPopup.Provider bikeLockResetPopupProvider;
   @Inject
   private ManipulationResetPopup.Provider manipulationResetPopupProvider;
   @Inject
   private ConfigurationNameAlreadyExistsPopup.Provider configurationNameAlreadyExistsPopupProvider;
   @Inject
   private ConfigurationWasDeletedBySomeoneElsePopup.Provider configurationWasDeletedBySomeoneElsePopupProvider;
   @Inject
   private com.bosch.ebike.diagnostic.bdp.ui.common.popup.pdf.PdfPrinterErrorPopup.Provider pdfPrintErrorPopupProvider;
   @Inject
   private UploadChangeViewPopup.Provider uploadChangeViewPopupProvider;
   @Inject
   private SimpleIconDialogPopup.Provider simpleIconDialogPopupProvider;
   @Inject
   private SpeedIndicatorPopup.Provider speedIndicatorPopupProvider;
   @Inject
   private LogLocationPopup.Provider logLocationPopupProvider;
   @Inject
   private ToolUpdateManagerPopup.Provider toolUpdateManagerPopupProvider;
   @Inject
   private ServiceCaseSubmittingPopup.Provider submittingAttachmentPopupProvider;
   @Inject
   private ServiceCaseSubmittedSuccessPopup.Provider serviceCaseSubmittedSuccessPopupProvider;
   @Inject
   private ServiceCaseSubmittedFailurePopup.Provider serviceCaseSubmittedFailurePopupProvider;
   @Inject
   private MissingBes2ToolPopup.Provider missingBes2ToolPopupProvider;
   @Inject
   private ChargerDetectedPopup.Provider chargerDetectedPopupProvider;
   @Inject
   private ServiceChargePopup.Provider serviceChargePopupProvider;
   @Inject
   private ContainerDeleteViewPopup.Provider containerDeleteViewPopupProvider;
   @Inject
   private ProductionContainerDetailsViewPopup.Provider productionContainerDetailsViewPopupProvider;
   @Inject
   private DbMigrationCompletePopup.Provider dbMigrationCompletePopupProvider;
   @Inject
   private DbMigrationFailedPopup.Provider dbMigrationFailedPopupProvider;
   @Inject
   private DbMigrationNeededPopup.Provider dbMigrationNeededPopupProvider;
   @Inject
   private BdpUpgradeNeededPopup.Provider bdpUpgradeNeededPopupProvider;
   @Inject
   private ServiceInitializationDbErrorPopup.Provider serviceInitializationDbErrorPopupProvider;
   @Inject
   private ServiceInitializationGeneralErrorPopup.Provider serviceInitializationGeneralErrorPopupProvider;
   @Inject
   private ModuleErrorPopup.Provider moduleErrorPopupProvider;
   @Inject
   private EnterServicesPopup.Provider enterServicePopupProvider;
   @Inject
   private DiscardServicesPopup.Provider discardServicePopupProvider;
   @Inject
   private BikeConfigurationDiscardPopup.Provider bikeConfigurationDiscardPopupProvider;
   @Inject
   private UnsavedServicesPopup.Provider unsavedServicePopupProvider;
   @Inject
   private ServiceBookErrorPopup.Provider serviceBookErrorPopupProvider;
   @Inject
   private UsbVersionMissmatchPopup.Provider usbVersionMissmatchPopupProvider;
   @Inject
   private DeleteServicePopup.Provider deleteServicePopupProvider;
   @Inject
   private DeleteAllServicesPopup.Provider deleteAllServicesPopupProvider;
   @Inject
   private BulkOperationRetryPopup.Provider bulkOperationRetryPopupProvider;
   @Inject
   private BpcImportFailedPopup.Provider bpcImportFailedPopupProvider;
   @Inject
   private LimitedConfigurationConfirmPopup.Provider limitedConfigurationConfirmedProvider;
   @Inject
   private ConfigurationExportErrorPopup.Provider configurationExportErrorPopupProvider;
   @Inject
   private ResetRideStatisticsPopup.Provider resetRideStatisticsPopupProvider;
   @Inject
   private DeleteBleDevice.Provider deleteBleDevice;
   @Inject
   private ResetTestResultsPopup.Provider resetTestResultsPopupProvider;
   @Inject
   private ResetTestResultsSuccessPopup.Provider resetTestResultsSuccessPopupProvider;
   @Inject
   private ResetServiceInspectionResultsPopup.Provider resetServiceInspectionResultsPopupProvider;
   @Inject
   private ResetServiceInspectionResultsSuccessPopup.Provider resetServiceInspectionResultsSuccessPopupProvider;
   @Inject
   private BluetoothPairingPopup.Provider bluetoothPairingPopupProvider;
   @Inject
   private ChangeRequestRejectionPopup.Provider changeRequestRejectionPopupProvider;
   @Inject
   private BluetoothGuidePopup.Provider bluetoothGuidePopupProvider;
   @Inject
   private Provider<BoschDevNodeCleanServiceMissingPopup> boschDevNodeCleanServiceMissingPopupProvider;
   @Inject
   private Provider<BoschDevNodeCleanServiceStartingPopup> boschDevNodeCleanServiceStartingPopupProvider;
   @Inject
   private Provider<BoschDevNodeCleanServiceStartFailedPopup> boschDevNodeCleanServiceStartFailedPopupProvider;
   @Inject
   private Bes2AssistModeTransferSummaryPopup.Provider bes2AssistModeTransferPopupProvider;
   @Inject
   private Bui330ReconnectPopup bui330ReconnectPopup;
   @Inject
   private Bes2BikeTransferPopup.Provider bes2BikeTransferPopupProvider;
   @Inject
   private FileDownloadPopup.Provider fileDownloadPopupProvider;

   @Override
   public BdPopupControl<Void> getMigrationProgressSpinner(ProgressSpinnerTexts texts, SubscribableProgress progressToWaitFor) {
      return this.progressSpinnerProvider.get(texts, progressToWaitFor, PopupPriority.MIGRATION_PROGRESS_SPINNER);
   }

   @Override
   public BdPopupControl<Void> getConfigurationProgressSpinner(ProgressSpinnerTexts texts, SubscribableProgress progressToWaitFor) {
      return this.progressSpinnerProvider.get(texts, progressToWaitFor, PopupPriority.CONFIGURATION_PROGRESS_SPINNER);
   }

   @Override
   public BdPopupControl<Void> getUpdateRequestProgressSpinner(ProgressSpinnerTexts texts, SubscribableProgress progressToWaitFor) {
      return this.progressSpinnerProvider.get(texts, progressToWaitFor, PopupPriority.UPDATE_REQUEST_PROGRESS_SPINNER);
   }

   @Override
   public BdPopupControl<Void> getServiceBookRequestProgressSpinner(ProgressSpinnerTexts texts, SubscribableProgress progressToWaitFor) {
      return this.progressSpinnerProvider.get(texts, progressToWaitFor, PopupPriority.SERVICEBOOK_REQUEST_PROGRESS_SPINNER);
   }

   @Override
   public BdPopupControl<Void> getLogEntryProgressSpinner(ProgressSpinnerTexts texts, SubscribableProgress progressToWaitFor) {
      return this.progressSpinnerProvider.get(texts, progressToWaitFor, PopupPriority.LOG_ENTRY_PROGRESS_SPINNER);
   }

   @Override
   public BdPopupControl<Void> getPdfPrintProgressSpinner(ProgressSpinnerTexts texts, SubscribableProgress progressToWaitFor) {
      return this.progressSpinnerProvider.get(texts, progressToWaitFor, PopupPriority.PDF_PRINT_PROGRESS_SPINNER);
   }

   @Override
   public BdPopupControl<Void> getChangeRequestProgressSpinner(ProgressSpinnerTexts texts, SubscribableProgress progressToWaitFor) {
      return this.progressSpinnerProvider.get(texts, progressToWaitFor, PopupPriority.CHANGE_REQUEST_PROGRESS_SPINNER);
   }

   @Override
   public BdPopupControl<Void> getLoadingSupportModesProgressSpinner(ProgressSpinnerTexts texts, SubscribableProgress progressToWaitFor) {
      return this.progressSpinnerProvider.get(texts, progressToWaitFor, PopupPriority.LOADING_SUPPORT_MODE_PROGRESS_SPINNER);
   }

   @Override
   public BdPopupControl<Void> getMultipleDevicesConnected(MultipleDevicesConnected multipleDevicesConnected) {
      BdSimplePopup popup = this.simplePopupProvider.get(PopupPriority.MULTIPLE_DEVICES_CONNECTED);
      this.multipleDevicesConnectedPopup.setupSimplePopupForMultipleDevices(popup, multipleDevicesConnected);
      return popup;
   }

   @Override
   public BdPopupControl<Void> getBoschServerDownPopup() {
      BdSimplePopup popup = this.simplePopupProvider.get(PopupPriority.BOSCH_SERVER_DOWN);
      this.boschServerDownPopup.configurePopup(popup);
      return popup;
   }

   @Override
   public BdPopupControl<Void> getExpiredLicenseOffline() {
      BdSimplePopup popup = this.simplePopupProvider.get(PopupPriority.LICENCE_EXPIRED_OFFLINE);
      this.ibdExpiredLicenseOfflinePopup.setUpSimplePopupForIBDExpiredLicenseOffline(popup);
      return popup;
   }

   @Override
   public BdPopupControl<Void> getChargerDetected(String viewId) {
      return this.chargerDetectedPopupProvider.get(viewId);
   }

   @Override
   public BdPopupControl<Void> getServiceCharge(String viewId) {
      return this.serviceChargePopupProvider.get(viewId);
   }

   @Override
   public BdPopupControl<Void> getIbdPleaseProvideDongle() {
      BdSimplePopup popup = this.simplePopupProvider.get(PopupPriority.IBD_DONGLE_REQUIRED);
      this.ibdPleaseProvideDonglePopup.setupPopupForIBDPleaseProvideDongle(popup);
      return popup;
   }

   @Override
   public BdPopupControl<Void> getIbdLoginFailed(Runnable logoutAction, String userMail) {
      BdSimplePopup popup = this.simplePopupProvider.get(PopupPriority.IBD_LOGIN_FAILED);
      this.loginFailedPopup.setupSimplePopupForIbd(popup, logoutAction, userMail);
      return popup;
   }

   @Override
   public BdPopupControl<Void> getIbdPleaseAssignLicense() {
      return this.licenseManagementProvider.get();
   }

   @Override
   public BdPopupControl<BdButtons> getLoginPopup(Consumer<BdButtons> consumer, LoginRole role, @Nullable Runnable loginFailedCallback) {
      return this.loginProvider.get(consumer, role, loginFailedCallback);
   }

   @Override
   public BdPopupControl<Void> getOemLoginFailed(Runnable logoutAction) {
      BdSimplePopup popup = this.simplePopupProvider.get(PopupPriority.OEM_LOGIN_FAILED);
      this.loginFailedPopup.setupSimplePopupForOem(popup, logoutAction);
      return popup;
   }

   @Override
   public BdPopupControl<Void> getSpLoginFailed(Runnable logoutAction) {
      BdSimplePopup popup = this.simplePopupProvider.get(PopupPriority.SP_LOGIN_FAILED);
      this.loginFailedPopup.setupSimplePopupForSp(popup, logoutAction);
      return popup;
   }

   @Override
   public BdPopupControl<Void> getMultipleDongles() {
      BdSimplePopup popup = this.simplePopupProvider.get(PopupPriority.MULTIPLE_DONGLES_DETECTED);
      this.multipleDonglesPopup.setupSimplePopupForMultipleDongles(popup);
      return popup;
   }

   @Override
   public BdPopupControl<Void> getOemDongleRequired() {
      BdSimplePopup popup = this.simplePopupProvider.get(PopupPriority.OEM_DONGLE_REQUIRED);
      this.oemDongleRequiredPopup.setupPopupForOemDongleRequired(popup);
      return popup;
   }

   @Override
   public BdPopupControl<Void> getDeepSleepPopup() {
      return this.deepSleepPopupProvider.get();
   }

   @Override
   public BdPopupControl<Boolean> getTimeSynchronization(Consumer<Boolean> consumer, ObjectProperty<TimeSyncPhase> phaseProperty) {
      return this.timeSynchronizationProvider.get(consumer, phaseProperty);
   }

   @Override
   public BdPopupControl<Boolean> getComponentUpdate(Consumer<Boolean> consumer) {
      return this.componentUpdateProvider.get(consumer);
   }

   @Override
   public BdPopupControl<Void> getProductionData() {
      return this.productionDataProvider.get();
   }

   @Override
   public BdPopupControl<Boolean> getProxySettings(Consumer<Boolean> consumer) {
      return this.proxySettingsProvider.get(consumer);
   }

   @Override
   public BdPopupControl<Void> getBikeTransfer(Bes3BikeUpdate update) {
      return this.bikeTransferProvider.get(update);
   }

   @Override
   public BdPopupControl<Void> getHelpView() {
      return this.helpViewProvider.get();
   }

   @Override
   public BdPopupControl<Void> getSettingsIntegration() {
      return this.settingsIntegrationProvider.get();
   }

   @Override
   public BdPopupControl<Void> getProfile() {
      return this.profileViewProvider.get();
   }

   @Override
   public BdPopupControl<Void> getTicketing() {
      return this.ticketingViewProvider.get();
   }

   @Override
   public BdPopupControl<Boolean> getConfirmation(BooleanProperty dontAskAgainProperty, Consumer<Boolean> consumer, String localizedType, String localizedName) {
      return this.confirmationProvider.get(consumer, dontAskAgainProperty, localizedType, localizedName);
   }

   @Override
   public BdPopupControl<ConfigurationEditResult> getConfigurationOverview(
      Consumer<ConfigurationEditResult> consumer,
      ConfigurationDetails configToEdit,
      ProductionContainerData accompaningContainer,
      ConfigurationEditInitialAction initialAction,
      @Nullable LimitedViewInfo limitedViewInfo
   ) {
      return this.configurationOverViewProvider.get(consumer, configToEdit, Optional.ofNullable(accompaningContainer), initialAction, limitedViewInfo);
   }

   @Override
   public BdPopupControl<Boolean> getAbsConfirmation(Consumer<Boolean> consumer, ConfigurationData data) {
      return this.absConfirmationProvider.get(consumer, data);
   }

   @Override
   public BdPopupControl<BikeProductionData> getProduction(
      Consumer<BikeProductionData> consumer, ConfigurationBrowserModel model, ConfigurationDetails configurationDetails, boolean editWithoutContainer
   ) {
      return this.productionProvider.get(consumer, model, configurationDetails, editWithoutContainer);
   }

   @Override
   public BdPopupControl<CompletableFuture<CertificateRenewalResult>> getCertificateRenewal(Consumer<CompletableFuture<CertificateRenewalResult>> consumer) {
      return this.certificateRenewalProvider.get(consumer);
   }

   @Override
   public BdPopupControl<Boolean> getCertificateRenewalProgress(
      ObjectProperty<LicenseRenewState> licenseRenewState, Runnable retryAction, Consumer<Boolean> consumer
   ) {
      return this.licenseRenewProvider.get(consumer, licenseRenewState, retryAction);
   }

   @Override
   public BdPopupControl<Void> getConfigurationImport() {
      return this.configurationImportProvider.get(discard -> {});
   }

   @Override
   public BdPopupControl<Void> getModuleError(String id, StringBinding errorText) {
      return this.moduleErrorPopupProvider.get(id, errorText);
   }

   @Override
   public BdPopupControl<Boolean> getBulkOperationRetry(Consumer<Boolean> consumer, Boolean isError, StringExpression description) {
      return this.bulkOperationRetryPopupProvider.get(consumer, isError, description);
   }

   @Override
   public BdPopupControl<Boolean> getBpcImportFailed(Consumer<Boolean> consumer, String heading, String description) {
      return this.bpcImportFailedPopupProvider.get(consumer, heading, description);
   }

   @Override
   public BdPopupControl<Boolean> getLimitedConfigurationConfirm(Consumer<Boolean> consumer) {
      return this.limitedConfigurationConfirmedProvider.get(consumer);
   }

   @Override
   public BdPopupControl<Boolean> getConfigurationExportError(Consumer<Boolean> consumer, StringBinding heading, StringExpression description) {
      return this.configurationExportErrorPopupProvider.get(consumer, heading, description);
   }

   @Override
   public BdPopupControl<Boolean> getResetRideStatistics(Consumer<Boolean> consumer) {
      return this.resetRideStatisticsPopupProvider.get(consumer);
   }

   @Override
   public BdPopupControl<Void> getLoginErrorOccurred() {
      BdSimplePopup popup = this.simplePopupProvider.get(PopupPriority.LOGIN_ERROR_OCCURED);
      this.loginErrorOccurredPopup.configurePopup(popup);
      return popup;
   }

   @Override
   public BdPopupControl<Boolean> getDiscardConfiguration(Consumer<Boolean> consumer) {
      return this.discardConfigurationPopupProvider.get(consumer);
   }

   @Override
   public BdPopupControl<Void> getDuplicateConfiguration(String name, Runnable action) {
      return this.duplicateConfigurationPopupProvider.get(name, action);
   }

   @Override
   public BdPopupControl<Void> getBikeConfigurationDiscardPopup(Runnable discardAction) {
      return this.bikeConfigurationDiscardPopupProvider.get(discardAction);
   }

   @Override
   public BdPopupControl<Void> getRenewDonglePopup() {
      return this.renewDonglePopupProvider.get();
   }

   @Override
   public BdPopupControl<Void> getHsmValidationErrorPopup(ValidationResult error, Boolean isLoggedIn, StringBinding dongleValidationMessage, Runnable logout) {
      return this.hsmValidationErrorPopupProvider.get(error, isLoggedIn, dongleValidationMessage, logout);
   }

   @Override
   public BdPopupControl<Void> getActuatorTestExecutionError() {
      return this.actuatorTestExecutionErrorProvider.get();
   }

   @Override
   public BdPopupControl<Void> getActuatorTestErrorHint(StringProperty errorHintText) {
      return this.actuatorTestErrorHintProvider.get(errorHintText);
   }

   @Override
   public BdPopupControl<Void> getConfigurationNameAlreadyExists() {
      return this.configurationNameAlreadyExistsPopupProvider.get();
   }

   @Override
   public BdPopupControl<Void> getConfigurationWasDeletedBySomeoneElse(Runnable onOk) {
      return this.configurationWasDeletedBySomeoneElsePopupProvider.get(onOk);
   }

   @Override
   public BdPopupControl<Void> getMissingBes2Tool() {
      return this.missingBes2ToolPopupProvider.get();
   }

   @Override
   public BdPopupControl<Boolean> getCloseToolConfirmation(Consumer<Boolean> consumer) {
      return this.closeToolConfirmationPopupProvider.get(consumer);
   }

   @Override
   public BdPopupControl<Void> getConfigurationChange() {
      return this.configurationChangeProvider.get();
   }

   @Override
   public BdPopupControl<Void> getContainerImport() {
      return this.containerImportProvider.get();
   }

   @Override
   public BdPopupControl<ProductionConfiguration> getConfigurationBrowser(
      Consumer<ProductionConfiguration> consumer, ConfigurationBrowserPopupConfiguration configuration
   ) {
      return this.configurationBrowserProvider.get(consumer, configuration);
   }

   @Override
   public BdPopupControl<Void> getForceFlashRunnableSimplePopup() {
      return this.forceFlashRunnablePopupProvider.get(false);
   }

   @Override
   public BdPopupControl<Void> getForceFlashBlRunnableSimplePopup() {
      return this.forceFlashRunnablePopupProvider.get(true);
   }

   @Override
   public BdPopupControl<Void> getServiceInitializationGeneralError(String className, ErrorResult error) {
      return this.serviceInitializationGeneralErrorPopupProvider.get(className, error);
   }

   @Override
   public BdPopupControl<Void> getServiceInitializationDbError(String dbPath, ErrorResult error) {
      return this.serviceInitializationDbErrorPopupProvider.get(dbPath, error);
   }

   @Override
   public BdPopupControl<Void> getMigrationComplete() {
      return this.dbMigrationCompletePopupProvider.get();
   }

   @Override
   public BdPopupControl<Void> getMigrationFailed(ErrorResult error) {
      return this.dbMigrationFailedPopupProvider.get(error);
   }

   @Override
   public BdPopupControl<Void> getMigrationNeeded(Runnable migrateAction, String dbPath) {
      return this.dbMigrationNeededPopupProvider.get(migrateAction, dbPath);
   }

   @Override
   public BdPopupControl<Void> getBdpUpgradeNeeded(ErrorResult error) {
      return this.bdpUpgradeNeededPopupProvider.get(error);
   }

   @Override
   public BdPopupControl<Boolean> getSubmittingAttachment(String zipFileName, Consumer<Boolean> consumer) {
      return this.submittingAttachmentPopupProvider.get(zipFileName, consumer);
   }

   @Override
   public BdPopupControl<Void> getSubmitAttachmentSuccessful(String fileName, ObjectProperty<Runnable> linkActionProperty, Consumer<Void> consumer) {
      return this.serviceCaseSubmittedSuccessPopupProvider.get(fileName, linkActionProperty, consumer);
   }

   @Override
   public BdPopupControl<Boolean> getSubmitAttachmentFailed(String fileName, Consumer<Boolean> consumer) {
      return this.serviceCaseSubmittedFailurePopupProvider.get(fileName, consumer);
   }

   @Override
   public BdPopupControl<Void> getErrorDialog(ErrorDialogType type) {
      return this.errorDialogPopupProvider.get(type);
   }

   @Override
   public BdPopupControl<Void> getLogEntryUploadErrorPopup(int unexportedCloudEntries, Runnable proceedAction) {
      return this.logEntryUploadErrorPopupProvider.get(unexportedCloudEntries, proceedAction);
   }

   @Override
   public BdPopupControl<Void> getUpdateRequest() {
      return this.updateRequestProvider.get();
   }

   @Override
   public BdPopupControl<Pair<Boolean, String>> getServiceCaseCreate(String fileName, UseCase useCase, Consumer<Pair<Boolean, String>> consumer) {
      return this.serviceCaseProvider.get(fileName, useCase, consumer);
   }

   @Override
   public BdPopupControl<DifferenceDecision> getConfigurationChanged(
      List<DataComparer.BdDetailChanged<?>> ownDiff, List<DataComparer.BdDetailChanged<?>> newDiff, Consumer<DifferenceDecision> consumer
   ) {
      return this.differenceProvider.get(ownDiff, newDiff, consumer);
   }

   @Override
   public BdPopupControl<Boolean> getTicketDetailsIntegration(String caseId, OemDownloadConfigurationResult dataFromCloud) {
      return this.ticketDetailsIntegrationProvider.get(caseId, dataFromCloud);
   }

   @Override
   public BdPopupControl<Boolean> getBikeConfigurationTransfer(
      Consumer<Boolean> consumer, BikeConfigurationData bikeConfigurationData, List<DataComparer.BdDetailChanged<?>> configurationChanges
   ) {
      return this.bikeConfigurationTransferProvider.get(consumer, bikeConfigurationData, configurationChanges);
   }

   @Override
   public BdPopupControl<Void> getBcmRestartResetInformationPopup() {
      return this.bcmRestartResetInformationPopupProvider.get();
   }

   @Override
   public BdPopupControl<Void> getMissingTeamViewer() {
      return this.teamViewerMissingPopupProvider.get();
   }

   @Override
   public BdPopupControl<Void> getPdfPrinterError(ErrorResult errorResult) {
      return this.pdfPrintErrorPopupProvider.get(errorResult);
   }

   @Override
   public BdPopupControl<Void> getLogLocationPopup(Runnable onSaveCallback, boolean isToolShutdown) {
      return this.logLocationPopupProvider.get(onSaveCallback, isToolShutdown);
   }

   @Override
   public BdPopupControl<List<ProductionConfiguration>> getConfigurationDeletePopup(
      List<ProductionConfiguration> configs, Consumer<List<ProductionConfiguration>> consumer
   ) {
      return this.configurationDeletePopupProvider.get(configs, consumer);
   }

   @Override
   public BdPopupControl<Void> getComponentTestReportPreviewPopup(String json) {
      return this.componentTestReportPreviewProvider.get(json);
   }

   @Override
   public BdPopupControl<Boolean> getProductionWssTestPopup(Consumer<Boolean> isTestSuccess) {
      return this.productionWssTestPopupProvider.get(isTestSuccess);
   }

   @Override
   public BdPopupControl<List<String>> getBluetoothAddressPopup(List<String> macAddresses, Consumer<List<String>> consumer) {
      return this.bluetoothAddressInputPopupProvider.get(macAddresses, consumer);
   }

   @Override
   public BdPopupControl<Boolean> getEnterServicesPopup(Consumer<Boolean> consumer) {
      return this.enterServicePopupProvider.get(consumer);
   }

   @Override
   public BdPopupControl<Boolean> getDiscardServicesPopup(Consumer<Boolean> consumer) {
      return this.discardServicePopupProvider.get(consumer);
   }

   @Override
   public BdPopupControl<Boolean> getDeleteServicePopup(Consumer<Boolean> consumer) {
      return this.deleteServicePopupProvider.get(consumer);
   }

   @Override
   public BdPopupControl<Boolean> getDeleteAllServicesPopup(Consumer<Boolean> consumer) {
      return this.deleteAllServicesPopupProvider.get(consumer);
   }

   @Override
   public BdPopupControl<Void> getResolveIssuePopup() {
      return this.resolveIdConflictPopUpProvider.get();
   }

   @Override
   public BdPopupControl<Void> getServiceBookErrorPopup() {
      return this.serviceBookErrorPopupProvider.get(discard -> {});
   }

   @Override
   public BdPopupControl<Void> getUnsavedServicesPopup(
      Consumer<Void> consumer,
      @NotNull ObservableList<ServiceBookEntry> unsavedServices,
      boolean consentWasConfirmed,
      boolean hasIdConflict,
      @NotNull Function<ServiceBookEntry, Runnable> showPdfActionSupplier,
      @NotNull Consumer<List<ServiceBookEntry>> onDiscardAll,
      @NotNull Consumer<List<ServiceBookEntry>> onEnterConfirmed,
      Runnable onPopupCancelled,
      Runnable onPopupClosed
   ) {
      return this.unsavedServicePopupProvider
         .get(
            consumer,
            unsavedServices,
            consentWasConfirmed,
            hasIdConflict,
            showPdfActionSupplier,
            onDiscardAll,
            onEnterConfirmed,
            onPopupCancelled,
            onPopupClosed
         );
   }

   @Override
   public BdPopupControl<ConfigurationMovingUserChoice> getConfigurationConfirmPopup(
      Consumer<ConfigurationMovingUserChoice> consumer, CompletableFuture<ConfigurationMovingUserChoice> future, ConfigurationData data
   ) {
      return this.configurationConfirmPopupProvider.get(consumer, future, data);
   }

   @Override
   public BdPopupControl<Void> getBikeLockResetPopup() {
      return this.bikeLockResetPopupProvider.get();
   }

   @Override
   public BdPopupControl<Void> getManipulationResetPopup() {
      return this.manipulationResetPopupProvider.get();
   }

   @Override
   public BdPopupControl<Boolean> getUploadChangeViewPopup(
      Consumer<Boolean> consumer,
      String serviceCaseId,
      List<DataComparer.BdDetailChanged<?>> configurationChangeList,
      Supplier<SubscribableProgress> uploadAction
   ) {
      return this.uploadChangeViewPopupProvider.get(consumer, serviceCaseId, configurationChangeList, uploadAction);
   }

   @Override
   public BdPopupControl<Set<AssistMode>> getAssistModeTransferSummaryPopup(
      List<AssistMode> installableAssistModesFromOBC, List<AssistMode> removableAssistModesOnBike, Consumer<Set<AssistMode>> modisToTransfer
   ) {
      return this.assistModeTransferSummaryPopupProvider.get(installableAssistModesFromOBC, removableAssistModesOnBike, modisToTransfer);
   }

   @Override
   public BdPopupControl<Void> getSimpleIconDialogPopup(BdIcon icon) {
      return this.simpleIconDialogPopupProvider.get(icon);
   }

   @Override
   public BdPopupControl<Void> getToolUpdateManagerPopup(Consumer<Void> consumer) {
      return this.toolUpdateManagerPopupProvider.get(consumer);
   }

   @Override
   public BdPopupControl<Boolean> getContainerDeleteViewPopup(ConfigurationTreeItem item, Consumer<Boolean> listener, Consumer<Window> exportAction) {
      return this.containerDeleteViewPopupProvider.get(item, listener, exportAction);
   }

   @Override
   public BdPopupControl<Void> getProductionContainerDetailsViewPopup(ProductionContainerData productionContainer, @Nullable AbsConfigData absConfig) {
      return this.productionContainerDetailsViewPopupProvider.get(productionContainer, absConfig);
   }

   @Override
   public BdPopupControl<Void> getSpeedIndicatorPopup(EventHandler<ActionEvent> onClose, StringProperty speedText, BooleanProperty testSuccessful) {
      return this.speedIndicatorPopupProvider.get(onClose, speedText, testSuccessful);
   }

   @Override
   public BdPopupControl<Void> getUsbMissmatchPopup() {
      return this.usbVersionMissmatchPopupProvider.get();
   }

   @Override
   public BdPopupControl<Boolean> getDeleteBleDeviceConfirmation(Consumer<Boolean> isConfirmed) {
      return this.deleteBleDevice.get(isConfirmed);
   }

   @Override
   public BdPopupControl<Boolean> getResetTestResultsPopup(Consumer<Boolean> isConfirmed) {
      return this.resetTestResultsPopupProvider.get(isConfirmed);
   }

   @Override
   public BdPopupControl<Void> getResetTestResultsSuccessPopup() {
      return this.resetTestResultsSuccessPopupProvider.get();
   }

   @Override
   public BdPopupControl<Boolean> getResetServiceInspectionResultsPopup(Consumer<Boolean> isConfirmed) {
      return this.resetServiceInspectionResultsPopupProvider.get(isConfirmed);
   }

   @Override
   public BdPopupControl<Void> getResetServiceInspectionResultsSuccessPopup() {
      return this.resetServiceInspectionResultsSuccessPopupProvider.get();
   }

   @Override
   public BdPopupControl<Boolean> getBluetoothPairingPopup(Consumer<Boolean> consumer) {
      return this.bluetoothPairingPopupProvider.get(consumer);
   }

   @Override
   public BdPopupControl<String> getRejectChangePopup(Consumer<String> onDone) {
      return this.changeRequestRejectionPopupProvider.get(onDone);
   }

   @Override
   public BdPopupControl<Void> getBluetoothGuidePopup() {
      return this.bluetoothGuidePopupProvider.get();
   }

   @Override
   public BdPopupControl<Void> getBoschDevNodeCleanServiceMissingPopup() {
      return this.boschDevNodeCleanServiceMissingPopupProvider.get();
   }

   @Override
   public BdPopupControl<Void> getBoschDevNodeCleanServiceStartingPopup() {
      return this.boschDevNodeCleanServiceStartingPopupProvider.get();
   }

   @Override
   public BdPopupControl<Void> getBoschDevNodeCleanServiceStartFailedPopup() {
      return this.boschDevNodeCleanServiceStartFailedPopupProvider.get();
   }

   @Override
   public BdPopupControl<Boolean> getBes2ApplicationTransferPopup(Consumer<Boolean> isConfirmed, Bes2DuApplication installable, Bes2DuApplication removable) {
      return this.bes2AssistModeTransferPopupProvider.get(isConfirmed, installable, removable);
   }

   @Override
   public BdPopupControl<Void> getBui330ReconnectPopup() {
      BdSimplePopup popup = this.simplePopupProvider.get(PopupPriority.BUI330_RECONNECT);
      this.bui330ReconnectPopup.configurePopup(popup);
      return popup;
   }

   @Override
   public BdPopupControl<Unit> getFileDownloadPopup(SubscribableProgress progress) {
      return this.fileDownloadPopupProvider.get(progress);
   }

   @Override
   public BdPopupControl<Void> getBes2BikeTransferPopup(SubscribableProgress progress, BikeTransferDetails bikeTransferDetails) {
      return this.bes2BikeTransferPopupProvider.get(progress, bikeTransferDetails);
   }
}
