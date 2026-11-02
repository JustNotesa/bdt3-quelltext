package com.bosch.ebike.diagnostic.bdp.ui.contract.popup;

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
import com.bosch.ebike.diagnostic.bdp.ui.view.biketransfer.data.BikeTransferDetails;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.browser.ConfigurationBrowserModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.browser.ConfigurationEditResult;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.browser.popup.ConfigurationBrowserPopupConfiguration;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.overview.LimitedViewInfo;
import com.bosch.ebike.diagnostic.bdp.ui.view.multipledevices.MultipleDevicesConnected;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.util.SubscribableProgress;
import com.bosch.ebike.diagnostic.domain.crypto.ValidationResult;
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.api.Bes3BikeUpdate;
import java.util.List;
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

public interface BdPopupProvider {
   BdPopupControl<Void> getMigrationProgressSpinner(ProgressSpinnerTexts texts, SubscribableProgress progressToWaitFor);

   BdPopupControl<Void> getConfigurationProgressSpinner(ProgressSpinnerTexts texts, SubscribableProgress progressToWaitFor);

   BdPopupControl<Void> getUpdateRequestProgressSpinner(ProgressSpinnerTexts texts, SubscribableProgress progressToWaitFor);

   BdPopupControl<Void> getServiceBookRequestProgressSpinner(ProgressSpinnerTexts texts, SubscribableProgress progressToWaitFor);

   BdPopupControl<Void> getLogEntryProgressSpinner(ProgressSpinnerTexts texts, SubscribableProgress progressToWaitFor);

   BdPopupControl<Void> getPdfPrintProgressSpinner(ProgressSpinnerTexts texts, SubscribableProgress progressToWaitFor);

   BdPopupControl<Void> getChangeRequestProgressSpinner(ProgressSpinnerTexts texts, SubscribableProgress progressToWaitFor);

   BdPopupControl<Void> getLoadingSupportModesProgressSpinner(ProgressSpinnerTexts texts, SubscribableProgress progressToWaitFor);

   BdPopupControl<Void> getMultipleDevicesConnected(MultipleDevicesConnected multipleDevicesConnected);

   BdPopupControl<Void> getBoschServerDownPopup();

   BdPopupControl<Void> getExpiredLicenseOffline();

   BdPopupControl<Void> getChargerDetected(String viewId);

   BdPopupControl<Void> getServiceCharge(String viewId);

   BdPopupControl<Void> getIbdPleaseProvideDongle();

   BdPopupControl<Void> getIbdLoginFailed(Runnable logoutAction, String userMail);

   BdPopupControl<Void> getIbdPleaseAssignLicense();

   BdPopupControl<BdButtons> getLoginPopup(Consumer<BdButtons> consumer, LoginRole role, @Nullable Runnable loginFailedCallback);

   BdPopupControl<Void> getOemLoginFailed(Runnable logoutAction);

   BdPopupControl<Void> getSpLoginFailed(Runnable logoutAction);

   BdPopupControl<Void> getMultipleDongles();

   BdPopupControl<Void> getOemDongleRequired();

   BdPopupControl<Void> getDeepSleepPopup();

   BdPopupControl<Boolean> getTimeSynchronization(Consumer<Boolean> consumer, ObjectProperty<TimeSyncPhase> phaseProperty);

   BdPopupControl<Boolean> getComponentUpdate(Consumer<Boolean> consumer);

   BdPopupControl<Void> getProductionData();

   BdPopupControl<Boolean> getProxySettings(Consumer<Boolean> consumer);

   BdPopupControl<Void> getBikeTransfer(Bes3BikeUpdate update);

   BdPopupControl<Void> getHelpView();

   BdPopupControl<Void> getSettingsIntegration();

   BdPopupControl<Void> getProfile();

   BdPopupControl<Void> getTicketing();

   BdPopupControl<Boolean> getConfirmation(BooleanProperty dontAskAgainProperty, Consumer<Boolean> consumer, String localizedType, String localizedName);

   BdPopupControl<ConfigurationEditResult> getConfigurationOverview(
      Consumer<ConfigurationEditResult> consumer,
      ConfigurationDetails configToEdit,
      ProductionContainerData accompaningContainer,
      ConfigurationEditInitialAction initialAction,
      @Nullable LimitedViewInfo limitedViewInfo
   );

   BdPopupControl<Boolean> getAbsConfirmation(Consumer<Boolean> consumer, ConfigurationData data);

   BdPopupControl<BikeProductionData> getProduction(Consumer<BikeProductionData> consumer, ConfigurationBrowserModel model, ConfigurationDetails configurationDetails, boolean editWithoutContainer);

   BdPopupControl<CompletableFuture<CertificateRenewalResult>> getCertificateRenewal(Consumer<CompletableFuture<CertificateRenewalResult>> consumer);

   BdPopupControl<Boolean> getCertificateRenewalProgress(ObjectProperty<LicenseRenewState> licenseRenewState, Runnable retryAction, Consumer<Boolean> consumer);

   BdPopupControl<Void> getConfigurationImport();

   BdPopupControl<Void> getModuleError(String id, StringBinding errorText);

   BdPopupControl<Boolean> getBulkOperationRetry(Consumer<Boolean> consumer, Boolean isError, StringExpression description);

   BdPopupControl<Boolean> getBpcImportFailed(Consumer<Boolean> consumer, String heading, String description);

   BdPopupControl<Boolean> getLimitedConfigurationConfirm(Consumer<Boolean> consumer);

   BdPopupControl<Boolean> getConfigurationExportError(Consumer<Boolean> consumer, StringBinding heading, StringExpression description);

   BdPopupControl<Boolean> getResetRideStatistics(Consumer<Boolean> consumer);

   BdPopupControl<Void> getLoginErrorOccurred();

   BdPopupControl<Boolean> getDiscardConfiguration(Consumer<Boolean> consumer);

   BdPopupControl<Void> getDuplicateConfiguration(String name, Runnable action);

   BdPopupControl<Void> getBikeConfigurationDiscardPopup(Runnable discardAction);

   BdPopupControl<Void> getRenewDonglePopup();

   BdPopupControl<Void> getHsmValidationErrorPopup(ValidationResult error, Boolean isLoggedIn, StringBinding dongleValidationMessage, Runnable logout);

   BdPopupControl<Void> getActuatorTestExecutionError();

   BdPopupControl<Void> getActuatorTestErrorHint(StringProperty errorHintText);

   BdPopupControl<Void> getConfigurationNameAlreadyExists();

   BdPopupControl<Void> getConfigurationWasDeletedBySomeoneElse(Runnable onOk);

   BdPopupControl<Void> getMissingBes2Tool();

   BdPopupControl<Boolean> getCloseToolConfirmation(Consumer<Boolean> consumer);

   BdPopupControl<Void> getConfigurationChange();

   BdPopupControl<Void> getContainerImport();

   BdPopupControl<ProductionConfiguration> getConfigurationBrowser(Consumer<ProductionConfiguration> consumer, ConfigurationBrowserPopupConfiguration configuration);

   BdPopupControl<Void> getForceFlashRunnableSimplePopup();

   BdPopupControl<Void> getForceFlashBlRunnableSimplePopup();

   BdPopupControl<Void> getServiceInitializationGeneralError(String className, ErrorResult error);

   BdPopupControl<Void> getServiceInitializationDbError(String dbPath, ErrorResult error);

   BdPopupControl<Void> getMigrationComplete();

   BdPopupControl<Void> getMigrationFailed(ErrorResult error);

   BdPopupControl<Void> getMigrationNeeded(Runnable migrateAction, String dbPath);

   BdPopupControl<Void> getBdpUpgradeNeeded(ErrorResult error);

   BdPopupControl<Boolean> getSubmittingAttachment(String zipFileName, Consumer<Boolean> consumer);

   BdPopupControl<Void> getSubmitAttachmentSuccessful(String fileName, ObjectProperty<Runnable> linkActionProperty, Consumer<Void> consumer);

   BdPopupControl<Boolean> getSubmitAttachmentFailed(String fileName, Consumer<Boolean> consumer);

   BdPopupControl<Void> getErrorDialog(ErrorDialogType type);

   BdPopupControl<Void> getLogEntryUploadErrorPopup(int unexportedCloudEntries, Runnable proceedAction);

   BdPopupControl<Void> getUpdateRequest();

   BdPopupControl<Pair<Boolean, String>> getServiceCaseCreate(String fileName, UseCase useCase, Consumer<Pair<Boolean, String>> consumer);

   BdPopupControl<DifferenceDecision> getConfigurationChanged(
      List<DataComparer.BdDetailChanged<?>> ownDiff, List<DataComparer.BdDetailChanged<?>> newDiff, Consumer<DifferenceDecision> consumer
   );

   BdPopupControl<Boolean> getTicketDetailsIntegration(String caseId, OemDownloadConfigurationResult dataFromCloud);

   BdPopupControl<Boolean> getBikeConfigurationTransfer(Consumer<Boolean> consumer, BikeConfigurationData bikeConfigurationData, List<DataComparer.BdDetailChanged<?>> configurationChanges);

   BdPopupControl<Void> getBcmRestartResetInformationPopup();

   BdPopupControl<Void> getMissingTeamViewer();

   BdPopupControl<Void> getPdfPrinterError(ErrorResult errorResult);

   BdPopupControl<Void> getLogLocationPopup(Runnable onSaveCallback, boolean isToolShutdown);

   BdPopupControl<List<ProductionConfiguration>> getConfigurationDeletePopup(List<ProductionConfiguration> configs, Consumer<List<ProductionConfiguration>> consumer);

   BdPopupControl<Void> getComponentTestReportPreviewPopup(String json);

   BdPopupControl<Boolean> getProductionWssTestPopup(Consumer<Boolean> isTestSuccess);

   BdPopupControl<List<String>> getBluetoothAddressPopup(List<String> macAddresses, Consumer<List<String>> consumer);

   BdPopupControl<Boolean> getEnterServicesPopup(Consumer<Boolean> consumer);

   BdPopupControl<Boolean> getDiscardServicesPopup(Consumer<Boolean> consumer);

   BdPopupControl<Boolean> getDeleteServicePopup(Consumer<Boolean> consumer);

   BdPopupControl<Boolean> getDeleteAllServicesPopup(Consumer<Boolean> consumer);

   BdPopupControl<Void> getResolveIssuePopup();

   BdPopupControl<Void> getServiceBookErrorPopup();

   BdPopupControl<Void> getUnsavedServicesPopup(
      Consumer<Void> consumer,
      @NotNull ObservableList<ServiceBookEntry> unsavedServices,
      boolean consentWasConfirmed,
      boolean hasIdConflict,
      @NotNull Function<ServiceBookEntry, Runnable> showPdfActionSupplier,
      @NotNull Consumer<List<ServiceBookEntry>> onDiscardAll,
      @NotNull Consumer<List<ServiceBookEntry>> onEnterConfirmed,
      Runnable onPopupCancelled,
      Runnable onPopupClosed
   );

   BdPopupControl<ConfigurationMovingUserChoice> getConfigurationConfirmPopup(
      Consumer<ConfigurationMovingUserChoice> consumer, CompletableFuture<ConfigurationMovingUserChoice> future, ConfigurationData data
   );

   BdPopupControl<Void> getBikeLockResetPopup();

   BdPopupControl<Void> getManipulationResetPopup();

   BdPopupControl<Boolean> getUploadChangeViewPopup(
      Consumer<Boolean> consumer, String serviceCaseId, List<DataComparer.BdDetailChanged<?>> configurationChangeList, Supplier<SubscribableProgress> uploadAction
   );

   BdPopupControl<Set<AssistMode>> getAssistModeTransferSummaryPopup(List<AssistMode> installableAssistModesFromOBC, List<AssistMode> removableAssistModesOnBike, Consumer<Set<AssistMode>> modisToTransfer);

   BdPopupControl<Void> getSimpleIconDialogPopup(BdIcon icon);

   BdPopupControl<Void> getToolUpdateManagerPopup(Consumer<Void> consumer);

   BdPopupControl<Boolean> getContainerDeleteViewPopup(ConfigurationTreeItem item, Consumer<Boolean> listener, Consumer<Window> exportAction);

   BdPopupControl<Void> getProductionContainerDetailsViewPopup(ProductionContainerData productionContainer, @Nullable AbsConfigData absConfig);

   BdPopupControl<Void> getSpeedIndicatorPopup(EventHandler<ActionEvent> onClose, StringProperty speedText, BooleanProperty testSuccessful);

   BdPopupControl<Void> getUsbMissmatchPopup();

   BdPopupControl<Boolean> getDeleteBleDeviceConfirmation(Consumer<Boolean> isConfirmed);

   BdPopupControl<Boolean> getResetTestResultsPopup(Consumer<Boolean> isConfirmed);

   BdPopupControl<Void> getResetTestResultsSuccessPopup();

   BdPopupControl<Boolean> getResetServiceInspectionResultsPopup(Consumer<Boolean> isConfirmed);

   BdPopupControl<Void> getResetServiceInspectionResultsSuccessPopup();

   BdPopupControl<Boolean> getBluetoothPairingPopup(Consumer<Boolean> consumer);

   BdPopupControl<String> getRejectChangePopup(Consumer<String> onDone);

   BdPopupControl<Void> getBluetoothGuidePopup();

   BdPopupControl<Void> getBoschDevNodeCleanServiceMissingPopup();

   BdPopupControl<Void> getBoschDevNodeCleanServiceStartingPopup();

   BdPopupControl<Void> getBoschDevNodeCleanServiceStartFailedPopup();

   BdPopupControl<Boolean> getBes2ApplicationTransferPopup(Consumer<Boolean> isConfirmed, Bes2DuApplication installable, Bes2DuApplication removable);

   BdPopupControl<Void> getBui330ReconnectPopup();

   BdPopupControl<Unit> getFileDownloadPopup(SubscribableProgress progress);

   BdPopupControl<Void> getBes2BikeTransferPopup(SubscribableProgress progress, BikeTransferDetails bikeTransferDetails);
}
