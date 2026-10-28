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
   BdPopupControl<Void> getMigrationProgressSpinner(ProgressSpinnerTexts var1, SubscribableProgress var2);

   BdPopupControl<Void> getConfigurationProgressSpinner(ProgressSpinnerTexts var1, SubscribableProgress var2);

   BdPopupControl<Void> getUpdateRequestProgressSpinner(ProgressSpinnerTexts var1, SubscribableProgress var2);

   BdPopupControl<Void> getServiceBookRequestProgressSpinner(ProgressSpinnerTexts var1, SubscribableProgress var2);

   BdPopupControl<Void> getLogEntryProgressSpinner(ProgressSpinnerTexts var1, SubscribableProgress var2);

   BdPopupControl<Void> getPdfPrintProgressSpinner(ProgressSpinnerTexts var1, SubscribableProgress var2);

   BdPopupControl<Void> getChangeRequestProgressSpinner(ProgressSpinnerTexts var1, SubscribableProgress var2);

   BdPopupControl<Void> getLoadingSupportModesProgressSpinner(ProgressSpinnerTexts var1, SubscribableProgress var2);

   BdPopupControl<Void> getMultipleDevicesConnected(MultipleDevicesConnected var1);

   BdPopupControl<Void> getBoschServerDownPopup();

   BdPopupControl<Void> getExpiredLicenseOffline();

   BdPopupControl<Void> getChargerDetected(String var1);

   BdPopupControl<Void> getServiceCharge(String var1);

   BdPopupControl<Void> getIbdPleaseProvideDongle();

   BdPopupControl<Void> getIbdLoginFailed(Runnable var1, String var2);

   BdPopupControl<Void> getIbdPleaseAssignLicense();

   BdPopupControl<BdButtons> getLoginPopup(Consumer<BdButtons> var1, LoginRole var2, @Nullable Runnable var3);

   BdPopupControl<Void> getOemLoginFailed(Runnable var1);

   BdPopupControl<Void> getSpLoginFailed(Runnable var1);

   BdPopupControl<Void> getMultipleDongles();

   BdPopupControl<Void> getOemDongleRequired();

   BdPopupControl<Void> getDeepSleepPopup();

   BdPopupControl<Boolean> getTimeSynchronization(Consumer<Boolean> var1, ObjectProperty<TimeSyncPhase> var2);

   BdPopupControl<Boolean> getComponentUpdate(Consumer<Boolean> var1);

   BdPopupControl<Void> getProductionData();

   BdPopupControl<Boolean> getProxySettings(Consumer<Boolean> var1);

   BdPopupControl<Void> getBikeTransfer(Bes3BikeUpdate var1);

   BdPopupControl<Void> getHelpView();

   BdPopupControl<Void> getSettingsIntegration();

   BdPopupControl<Void> getProfile();

   BdPopupControl<Void> getTicketing();

   BdPopupControl<Boolean> getConfirmation(BooleanProperty var1, Consumer<Boolean> var2, String var3, String var4);

   BdPopupControl<ConfigurationEditResult> getConfigurationOverview(
      Consumer<ConfigurationEditResult> var1,
      ConfigurationDetails var2,
      ProductionContainerData var3,
      ConfigurationEditInitialAction var4,
      @Nullable LimitedViewInfo var5
   );

   BdPopupControl<Boolean> getAbsConfirmation(Consumer<Boolean> var1, ConfigurationData var2);

   BdPopupControl<BikeProductionData> getProduction(Consumer<BikeProductionData> var1, ConfigurationBrowserModel var2, ConfigurationDetails var3, boolean var4);

   BdPopupControl<CompletableFuture<CertificateRenewalResult>> getCertificateRenewal(Consumer<CompletableFuture<CertificateRenewalResult>> var1);

   BdPopupControl<Boolean> getCertificateRenewalProgress(ObjectProperty<LicenseRenewState> var1, Runnable var2, Consumer<Boolean> var3);

   BdPopupControl<Void> getConfigurationImport();

   BdPopupControl<Void> getModuleError(String var1, StringBinding var2);

   BdPopupControl<Boolean> getBulkOperationRetry(Consumer<Boolean> var1, Boolean var2, StringExpression var3);

   BdPopupControl<Boolean> getBpcImportFailed(Consumer<Boolean> var1, String var2, String var3);

   BdPopupControl<Boolean> getLimitedConfigurationConfirm(Consumer<Boolean> var1);

   BdPopupControl<Boolean> getConfigurationExportError(Consumer<Boolean> var1, StringBinding var2, StringExpression var3);

   BdPopupControl<Boolean> getResetRideStatistics(Consumer<Boolean> var1);

   BdPopupControl<Void> getLoginErrorOccurred();

   BdPopupControl<Boolean> getDiscardConfiguration(Consumer<Boolean> var1);

   BdPopupControl<Void> getDuplicateConfiguration(String var1, Runnable var2);

   BdPopupControl<Void> getBikeConfigurationDiscardPopup(Runnable var1);

   BdPopupControl<Void> getRenewDonglePopup();

   BdPopupControl<Void> getHsmValidationErrorPopup(ValidationResult var1, Boolean var2, StringBinding var3, Runnable var4);

   BdPopupControl<Void> getActuatorTestExecutionError();

   BdPopupControl<Void> getActuatorTestErrorHint(StringProperty var1);

   BdPopupControl<Void> getConfigurationNameAlreadyExists();

   BdPopupControl<Void> getConfigurationWasDeletedBySomeoneElse(Runnable var1);

   BdPopupControl<Void> getMissingBes2Tool();

   BdPopupControl<Boolean> getCloseToolConfirmation(Consumer<Boolean> var1);

   BdPopupControl<Void> getConfigurationChange();

   BdPopupControl<Void> getContainerImport();

   BdPopupControl<ProductionConfiguration> getConfigurationBrowser(Consumer<ProductionConfiguration> var1, ConfigurationBrowserPopupConfiguration var2);

   BdPopupControl<Void> getForceFlashRunnableSimplePopup();

   BdPopupControl<Void> getForceFlashBlRunnableSimplePopup();

   BdPopupControl<Void> getServiceInitializationGeneralError(String var1, ErrorResult var2);

   BdPopupControl<Void> getServiceInitializationDbError(String var1, ErrorResult var2);

   BdPopupControl<Void> getMigrationComplete();

   BdPopupControl<Void> getMigrationFailed(ErrorResult var1);

   BdPopupControl<Void> getMigrationNeeded(Runnable var1, String var2);

   BdPopupControl<Void> getBdpUpgradeNeeded(ErrorResult var1);

   BdPopupControl<Boolean> getSubmittingAttachment(String var1, Consumer<Boolean> var2);

   BdPopupControl<Void> getSubmitAttachmentSuccessful(String var1, ObjectProperty<Runnable> var2, Consumer<Void> var3);

   BdPopupControl<Boolean> getSubmitAttachmentFailed(String var1, Consumer<Boolean> var2);

   BdPopupControl<Void> getErrorDialog(ErrorDialogType var1);

   BdPopupControl<Void> getLogEntryUploadErrorPopup(int var1, Runnable var2);

   BdPopupControl<Void> getUpdateRequest();

   BdPopupControl<Pair<Boolean, String>> getServiceCaseCreate(String var1, UseCase var2, Consumer<Pair<Boolean, String>> var3);

   BdPopupControl<DifferenceDecision> getConfigurationChanged(
      List<DataComparer.BdDetailChanged<?>> var1, List<DataComparer.BdDetailChanged<?>> var2, Consumer<DifferenceDecision> var3
   );

   BdPopupControl<Boolean> getTicketDetailsIntegration(String var1, OemDownloadConfigurationResult var2);

   BdPopupControl<Boolean> getBikeConfigurationTransfer(Consumer<Boolean> var1, BikeConfigurationData var2, List<DataComparer.BdDetailChanged<?>> var3);

   BdPopupControl<Void> getBcmRestartResetInformationPopup();

   BdPopupControl<Void> getMissingTeamViewer();

   BdPopupControl<Void> getPdfPrinterError(ErrorResult var1);

   BdPopupControl<Void> getLogLocationPopup(Runnable var1, boolean var2);

   BdPopupControl<List<ProductionConfiguration>> getConfigurationDeletePopup(List<ProductionConfiguration> var1, Consumer<List<ProductionConfiguration>> var2);

   BdPopupControl<Void> getComponentTestReportPreviewPopup(String var1);

   BdPopupControl<Boolean> getProductionWssTestPopup(Consumer<Boolean> var1);

   BdPopupControl<List<String>> getBluetoothAddressPopup(List<String> var1, Consumer<List<String>> var2);

   BdPopupControl<Boolean> getEnterServicesPopup(Consumer<Boolean> var1);

   BdPopupControl<Boolean> getDiscardServicesPopup(Consumer<Boolean> var1);

   BdPopupControl<Boolean> getDeleteServicePopup(Consumer<Boolean> var1);

   BdPopupControl<Boolean> getDeleteAllServicesPopup(Consumer<Boolean> var1);

   BdPopupControl<Void> getResolveIssuePopup();

   BdPopupControl<Void> getServiceBookErrorPopup();

   BdPopupControl<Void> getUnsavedServicesPopup(
      Consumer<Void> var1,
      @NotNull ObservableList<ServiceBookEntry> var2,
      boolean var3,
      boolean var4,
      @NotNull Function<ServiceBookEntry, Runnable> var5,
      @NotNull Consumer<List<ServiceBookEntry>> var6,
      @NotNull Consumer<List<ServiceBookEntry>> var7,
      Runnable var8,
      Runnable var9
   );

   BdPopupControl<ConfigurationMovingUserChoice> getConfigurationConfirmPopup(
      Consumer<ConfigurationMovingUserChoice> var1, CompletableFuture<ConfigurationMovingUserChoice> var2, ConfigurationData var3
   );

   BdPopupControl<Void> getBikeLockResetPopup();

   BdPopupControl<Void> getManipulationResetPopup();

   BdPopupControl<Boolean> getUploadChangeViewPopup(
      Consumer<Boolean> var1, String var2, List<DataComparer.BdDetailChanged<?>> var3, Supplier<SubscribableProgress> var4
   );

   BdPopupControl<Set<AssistMode>> getAssistModeTransferSummaryPopup(List<AssistMode> var1, List<AssistMode> var2, Consumer<Set<AssistMode>> var3);

   BdPopupControl<Void> getSimpleIconDialogPopup(BdIcon var1);

   BdPopupControl<Void> getToolUpdateManagerPopup(Consumer<Void> var1);

   BdPopupControl<Boolean> getContainerDeleteViewPopup(ConfigurationTreeItem var1, Consumer<Boolean> var2, Consumer<Window> var3);

   BdPopupControl<Void> getProductionContainerDetailsViewPopup(ProductionContainerData var1, @Nullable AbsConfigData var2);

   BdPopupControl<Void> getSpeedIndicatorPopup(EventHandler<ActionEvent> var1, StringProperty var2, BooleanProperty var3);

   BdPopupControl<Void> getUsbMissmatchPopup();

   BdPopupControl<Boolean> getDeleteBleDeviceConfirmation(Consumer<Boolean> var1);

   BdPopupControl<Boolean> getResetTestResultsPopup(Consumer<Boolean> var1);

   BdPopupControl<Void> getResetTestResultsSuccessPopup();

   BdPopupControl<Boolean> getResetServiceInspectionResultsPopup(Consumer<Boolean> var1);

   BdPopupControl<Void> getResetServiceInspectionResultsSuccessPopup();

   BdPopupControl<Boolean> getBluetoothPairingPopup(Consumer<Boolean> var1);

   BdPopupControl<String> getRejectChangePopup(Consumer<String> var1);

   BdPopupControl<Void> getBluetoothGuidePopup();

   BdPopupControl<Void> getBoschDevNodeCleanServiceMissingPopup();

   BdPopupControl<Void> getBoschDevNodeCleanServiceStartingPopup();

   BdPopupControl<Void> getBoschDevNodeCleanServiceStartFailedPopup();

   BdPopupControl<Boolean> getBes2ApplicationTransferPopup(Consumer<Boolean> var1, Bes2DuApplication var2, Bes2DuApplication var3);

   BdPopupControl<Void> getBui330ReconnectPopup();

   BdPopupControl<Unit> getFileDownloadPopup(SubscribableProgress var1);

   BdPopupControl<Void> getBes2BikeTransferPopup(SubscribableProgress var1, BikeTransferDetails var2);
}
