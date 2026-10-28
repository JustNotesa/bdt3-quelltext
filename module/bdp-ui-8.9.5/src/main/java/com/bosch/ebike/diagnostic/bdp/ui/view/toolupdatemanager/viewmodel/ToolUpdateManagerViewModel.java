package com.bosch.ebike.diagnostic.bdp.ui.view.toolupdatemanager.viewmodel;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.BdpUpdateState;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.RunningDownloadInfo;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.BdpVersion.LatestBdpVersionInfo;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.BdpVersion.Methods.GetCurrentBdpVersion;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ToolUpdate.DataPoints.RunningOrCompletedDownload;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ToolUpdate.DataPoints.UpdateManagerState;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ToolUpdate.Errors.DownloadAlreadyRunning;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ToolUpdate.Errors.DownloadCancelled;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ToolUpdate.Methods.CancelBdpDownload;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ToolUpdate.Methods.ClearDownloadIfErrorneous;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ToolUpdate.Methods.ClearDownloadedInstaller;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ToolUpdate.Methods.StartBdpDownload;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ToolUpdate.Methods.StartInstallation;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ToolUpdate.Methods.TriggerUpdateCheck;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Authentication.DataPoints.AccessToken;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.urls.ExternalSystemUrl;
import com.bosch.ebike.diagnostic.base.domain.obc.service.http.HttpHelper;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonProperty;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonBase.ButtonType;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIconViewProperty;
import com.bosch.ebike.diagnostic.base.ui.control.progresscircle.BdProgressCircle.State;
import com.bosch.ebike.diagnostic.base.ui.property.BdLabelProperty;
import com.bosch.ebike.diagnostic.base.ui.property.BdProgressCircleProperty;
import com.bosch.ebike.diagnostic.base.ui.style.BdColor;
import com.bosch.ebike.diagnostic.base.ui.style.BdFormatter;
import com.bosch.ebike.diagnostic.base.ui.style.LanguageWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiThreadDispatcher;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.InjectTexts;
import com.bosch.ebike.diagnostic.bdp.ui.util.ExternalSystemUrlResolver;
import com.bosch.ebike.diagnostic.bdp.ui.view.firmwareupdate.componentupdatedetails.ReleaseNoteViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.toolupdatemanager.properties.ToolUpdateTextLeft;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.bus.ParticipantMixin;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.common.common.language.BdLanguage;
import com.bosch.ebike.diagnostic.common.common.util.SubscribableProgress;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.common.collect.Streams;
import com.google.inject.Injector;
import com.google.inject.Provider;
import com.vdurmont.semver4j.Semver;
import java.io.IOException;
import java.net.URI;
import java.util.stream.Collectors;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.When;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.ReadOnlyObjectProperty;
import javafx.beans.property.ReadOnlyStringProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.event.ActionEvent;
import javax.inject.Inject;
import kotlin.Unit;
import okhttp3.Response;
import org.apache.commons.lang3.StringUtils;
import org.apache.log4j.Level;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ToolUpdateManagerViewModel implements BdViewModel {
   private static final Logger LOGGER = LoggerFactory.getLogger(ToolUpdateManagerViewModel.class);
   private static final String FALLBACK_LOCALE = BdLanguage.ENGLISH.getLocale().toString();
   @Inject
   protected ParticipantMixin participantMixin;
   @Inject
   protected Bus bus;
   @Inject
   private UIExecutor uiExecutor;
   @Inject
   private LanguageWrapper language;
   @Inject
   private BdFormatter formatter;
   @Inject
   private ExternalSystemUrlResolver externalSystemUrlResolver;
   private Runnable closeAction;
   private final ObjectProperty<BdpUpdateState> updateState = new SimpleObjectProperty<>();
   private final StringProperty installedVersion = new SimpleStringProperty();
   private final StringProperty updateVersion = new SimpleStringProperty();
   private final ObjectProperty<ReleaseNoteViewModel> updateContent = new SimpleObjectProperty<>();
   private final ObjectProperty<LatestBdpVersionInfo> latestBdpVersionInfo = new SimpleObjectProperty<>();
   @Inject
   protected Provider<UiThreadDispatcher<Integer>> downloadProgressSetterProvider;
   @InjectTexts
   protected ToolUpdateTextLeft textsLeft;
   @Inject
   private Injector injector;
   @Inject
   private HttpHelper httpHelper;
   private final BdLabelProperty descriptionHeader = new BdLabelProperty();
   private final BdIconViewProperty descriptionIcon = new BdIconViewProperty();
   private final BdLabelProperty descriptionText = new BdLabelProperty();
   private final BdProgressCircleProperty progress = new BdProgressCircleProperty();
   private final BdIconViewProperty subDescriptionMainCalloutIcon = new BdIconViewProperty();
   private final BdLabelProperty subDescriptionMainCalloutText = new BdLabelProperty();
   private final BdIconViewProperty subDescriptionSubCalloutIcon = new BdIconViewProperty();
   private final BdLabelProperty subDescriptionSubCalloutText = new BdLabelProperty();
   private final BdButtonProperty btnUpdate = new BdButtonProperty();
   private final BdButtonProperty btnHide = new BdButtonProperty();
   private final ObjectProperty<ToolUpdateManagerViewModel.UiState> stateProperty = new SimpleObjectProperty<>();

   @Override
   public void init() {
      LOGGER.debug("initialize the view state binding");
      Semver currentVersion = this.bus.rpcSync(GetCurrentBdpVersion.INSTANCE).orElse(new Semver("0.0.0"));
      this.installedVersion.set(currentVersion.toString());
      this.updateContent.bind(Bindings.createObjectBinding(this::getUpdateContentValue, this.latestBdpVersionInfo, this.language.selectedLanguageProperty()));
      this.initLeftSide();
   }

   @Override
   public void load() {
      BdViewModel.super.load();
      this.participantMixin.subscribeToDataPointAndRead(UpdateManagerState.INSTANCE, this.updateState::set);
      RunningDownloadInfo runningDownload = this.bus.read(RunningOrCompletedDownload.INSTANCE);
      if (runningDownload != null) {
         this.subscribeToProgress(runningDownload.getSubscribableProgress());
         this.onBdpUpdateInfoChange(false, runningDownload.getInfo());
      } else {
         this.setUiState(ToolUpdateManagerViewModel.UiState.CHECKING_FOR_UPDATES);
         this.bus.rpcAsyncNative(TriggerUpdateCheck.INSTANCE, Unit.INSTANCE).whenComplete((result, unused) -> result.handle(e -> {
            EitherUtils.log(LOGGER, e, "Error checking for updates");
            this.setUiState(ToolUpdateManagerViewModel.UiState.IDLE_UPDATE_CHECK_FAILED);
         }, versionInfo -> this.onBdpUpdateInfoChange(true, versionInfo)));
      }
   }

   protected void initLeftSide() {
      this.descriptionHeader.visibleProperty().bind(this.descriptionHeader.textProperty().isNotEmpty());
      this.descriptionHeader.managedProperty().bind(this.descriptionHeader.visibleProperty());
      this.descriptionIcon.visibleProperty().bind(this.descriptionIcon.iconProperty().isNotNull());
      this.descriptionIcon.managedProperty().bind(this.descriptionIcon.visibleProperty());
      this.descriptionText.visibleProperty().bind(this.descriptionText.textProperty().isNotEmpty());
      this.descriptionText.managedProperty().bind(this.descriptionText.visibleProperty());
      this.progress.managedProperty().bind(this.progress.visibleProperty());
      this.subDescriptionMainCalloutIcon.visibleProperty().bind(this.subDescriptionMainCalloutIcon.iconProperty().isNotNull());
      this.subDescriptionMainCalloutIcon.managedProperty().bind(this.subDescriptionMainCalloutIcon.visibleProperty());
      this.subDescriptionMainCalloutText.visibleProperty().bind(this.subDescriptionMainCalloutText.textProperty().isNotEmpty());
      this.subDescriptionMainCalloutText.managedProperty().bind(this.subDescriptionMainCalloutText.visibleProperty());
      this.subDescriptionSubCalloutIcon.visibleProperty().bind(this.subDescriptionSubCalloutIcon.iconProperty().isNotNull());
      this.subDescriptionSubCalloutIcon.managedProperty().bind(this.subDescriptionSubCalloutIcon.visibleProperty());
      this.subDescriptionSubCalloutText.visibleProperty().bind(this.subDescriptionSubCalloutText.textProperty().isNotEmpty());
      this.subDescriptionSubCalloutText.managedProperty().bind(this.subDescriptionSubCalloutText.visibleProperty());
      this.btnUpdate.setVisible(true);
      this.btnUpdate.managedProperty().bind(this.btnUpdate.visibleProperty());
      this.btnUpdate.disableProperty().bind(this.btnUpdate.onActionProperty().isNull());
      this.btnUpdate.typeProperty().bind(new When(this.btnHide.visibleProperty()).then(ButtonType.SECONDARY).otherwise(ButtonType.PRIMARY));
      this.btnHide.setVisible(true);
      this.btnHide.managedProperty().bind(this.btnHide.visibleProperty());
      this.btnHide.labelTextProperty().bind(this.textsLeft.hidePopup());
      this.btnHide.setType(ButtonType.PRIMARY);
      this.btnHide.setOnAction(e -> this.closePopup());
   }

   public void setUiState(ToolUpdateManagerViewModel.UiState state) {
      this.uiExecutor.execute(() -> {
         this.stateProperty.set(state);
         this.resetUi();
         switch (state) {
            case CHECKING_FOR_UPDATES:
               this.setUiStateCheckingForUpdates();
               break;
            case IDLE_UP_TO_DATE:
               this.setUiStateIdleUpToDate();
               break;
            case IDLE_UPDATE_AVAILABLE:
               this.setUiStateIdleUpdateAvailable();
               break;
            case IDLE_UPDATE_CHECK_FAILED:
               this.setUiStateIdleUpdateCheckFailed();
               break;
            case DOWNLOAD_RUNNING:
               this.setUiStateDownloading();
               break;
            case DOWNLOAD_CANCELLED:
               this.setUiStateDownloadCancelled();
               break;
            case DOWNLOAD_ERROR:
               this.setUiStateDownloadError();
               break;
            case DOWNLOAD_SUCCESS:
               this.setUiStateDownloadSuccess();
               break;
            case INSTALLATION_PREPARED:
               this.setUiStateInstallationPrepared();
               break;
            case INSTALLATION_FAILED:
               this.setUiStateInstallationFailed();
         }
      });
   }

   private void resetUi() {
      this.descriptionHeader.textProperty().unbind();
      this.descriptionHeader.setText(null);
      this.descriptionIcon.setIcon(null);
      this.descriptionIcon.setFill(BdColor.BLACK.get());
      this.descriptionText.textProperty().unbind();
      this.descriptionText.setText(null);
      this.progress.visibleProperty().set(false);
      this.subDescriptionMainCalloutIcon.setIcon(null);
      this.subDescriptionMainCalloutText.textProperty().unbind();
      this.subDescriptionMainCalloutText.setText(null);
      this.subDescriptionSubCalloutIcon.setIcon(null);
      this.subDescriptionSubCalloutText.textProperty().unbind();
      this.subDescriptionSubCalloutText.setText(null);
      this.btnUpdate.setIcon(null);
      this.btnUpdate.labelTextProperty().unbind();
      this.btnUpdate.setLabelText(null);
      this.btnUpdate.setOnAction(null);
      this.btnHide.setVisible(false);
   }

   private void setUiStateCheckingForUpdates() {
      this.descriptionHeader.textProperty().bind(this.textsLeft.checkingForSoftwareUpdatesHeader());
      this.descriptionIcon.setIcon(BdIcon.REFRESH);
      this.descriptionIcon.setFill(BdColor.WARNING.get());
      this.descriptionText.textProperty().bind(this.textsLeft.checkingForSoftwareUpdatesDescription());
      this.btnUpdate.setLabelText(this.textsLeft.startDownload().get());
   }

   private void setUiStateIdleUpToDate() {
      this.descriptionHeader.textProperty().bind(this.textsLeft.softwareUpdateUpToDateHeader());
      this.descriptionIcon.setIcon(BdIcon.ALERT_SUCCESS_FILLED);
      this.descriptionIcon.setFill(BdColor.OK.get());
      this.descriptionText.textProperty().bind(this.textsLeft.softwareUpdateUpToDateDescription());
      this.btnUpdate.labelTextProperty().bind(this.textsLeft.startDownload());
   }

   private void setUiStateIdleUpdateAvailable() {
      this.descriptionHeader.textProperty().bind(this.textsLeft.softwareUpdateAvailableHeader());
      this.descriptionText.textProperty().bind(this.textsLeft.softwareUpdateAvailableDescription());
      this.btnUpdate.labelTextProperty().bind(this.textsLeft.startDownload());
      this.btnUpdate.setOnAction(this::startDownload);
   }

   private void setUiStateIdleUpdateCheckFailed() {
      this.descriptionHeader.textProperty().bind(this.textsLeft.softwareUpdateErrorSearchingForUpdatesHeader());
      this.descriptionIcon.setIcon(BdIcon.ALERT_ERROR_FILLED);
      this.descriptionIcon.setFill(BdColor.ERROR.get());
      this.descriptionText.textProperty().bind(this.textsLeft.softwareUpdateErrorSearchingForUpdatesDescription());
      this.btnUpdate.labelTextProperty().bind(this.textsLeft.startDownload());
   }

   private void setUiStateDownloading() {
      this.progress.visibleProperty().set(true);
      this.subDescriptionMainCalloutText.textProperty().bind(this.textsLeft.downloadingUpdate());
      this.btnUpdate.setIcon(BdIcon.CLOSE);
      this.btnUpdate.labelTextProperty().bind(this.textsLeft.cancelDownload());
      this.btnUpdate.setOnAction(this::cancelDownload);
      this.btnHide.setVisible(true);
   }

   private void setUiStateDownloadCancelled() {
      this.progress.visibleProperty().set(true);
      this.subDescriptionMainCalloutIcon.setIcon(BdIcon.ALERT_ERROR_FILLED);
      this.subDescriptionMainCalloutIcon.setFill(BdColor.ERROR.get());
      this.subDescriptionMainCalloutText.textProperty().bind(this.textsLeft.downloadCancelled());
      this.subDescriptionSubCalloutIcon.setIcon(BdIcon.ALERT_WARNING_FILLED);
      this.subDescriptionSubCalloutText.textProperty().bind(this.textsLeft.softwareUpdateRecommended());
      this.btnUpdate.labelTextProperty().bind(this.textsLeft.retryDownload());
      this.btnUpdate.setOnAction(this::retryDownload);
   }

   private void setUiStateDownloadError() {
      this.progress.visibleProperty().set(true);
      this.subDescriptionMainCalloutIcon.setIcon(BdIcon.ALERT_ERROR_FILLED);
      this.subDescriptionMainCalloutIcon.setFill(BdColor.ERROR.get());
      this.subDescriptionMainCalloutText.textProperty().bind(this.textsLeft.downloadFailed());
      this.subDescriptionSubCalloutIcon.setIcon(BdIcon.ALERT_WARNING_FILLED);
      this.subDescriptionSubCalloutText.textProperty().bind(this.textsLeft.softwareUpdateRecommended());
      this.btnUpdate.labelTextProperty().bind(this.textsLeft.retryDownload());
      this.btnUpdate.setOnAction(this::retryDownload);
   }

   private void setUiStateDownloadSuccess() {
      this.progress.visibleProperty().set(true);
      this.subDescriptionMainCalloutIcon.setIcon(BdIcon.ALERT_SUCCESS_FILLED);
      this.subDescriptionMainCalloutIcon.setFill(BdColor.OK.get());
      this.subDescriptionMainCalloutText.textProperty().bind(this.textsLeft.downloadComplete());
      this.btnUpdate.labelTextProperty().bind(this.textsLeft.continueAfterDownload());
      this.btnUpdate.setOnAction(this::continueAfterDownload);
   }

   private void setUiStateInstallationPrepared() {
      this.descriptionHeader.textProperty().bind(this.textsLeft.softwareUpdateReadyHeader());
      this.descriptionText.textProperty().bind(this.textsLeft.softwareUpdateReadyDescription());
      this.btnUpdate.labelTextProperty().bind(this.textsLeft.startInstallation());
      this.btnUpdate.setOnAction(this::startInstallation);
   }

   private void setUiStateInstallationFailed() {
      this.descriptionHeader.textProperty().bind(this.textsLeft.softwareUpdateInstallationFailedHeader());
      this.descriptionIcon.setIcon(BdIcon.ALERT_ERROR_FILLED);
      this.descriptionIcon.setFill(BdColor.ERROR.get());
      this.descriptionText.textProperty().bind(this.textsLeft.softwareUpdateInstallationFailedDescription());
      this.btnUpdate.labelTextProperty().bind(this.textsLeft.retryDownload());
      this.btnUpdate.setOnAction(this::clearAndRetryDownload);
   }

   protected void startDownload(ActionEvent e) {
      this.bus.rpcSync(StartBdpDownload.INSTANCE).handle(error -> {
         if (error == DownloadAlreadyRunning.INSTANCE) {
            LOGGER.error("Error starting download, there's already a download running, but we should have caught this in load...");
         } else {
            EitherUtils.log(LOGGER, error, "Error starting download");
         }

         this.setUiState(ToolUpdateManagerViewModel.UiState.DOWNLOAD_ERROR);
      }, this::subscribeToProgress);
   }

   protected void cancelDownload(ActionEvent e) {
      this.bus.rpcSync(CancelBdpDownload.INSTANCE).handleLeft(EitherUtils.log(LOGGER, "Error cancelling download"));
   }

   protected void retryDownload(ActionEvent e) {
      this.startDownload(e);
   }

   protected void continueAfterDownload(ActionEvent e) {
      this.setUiState(ToolUpdateManagerViewModel.UiState.INSTALLATION_PREPARED);
   }

   protected void startInstallation(ActionEvent e) {
      this.btnUpdate.setOnAction(null);
      this.bus.rpcAsync(StartInstallation.INSTANCE).whenComplete((result, nul) -> result.handleLeft(error -> {
         EitherUtils.log(LOGGER, error, "Error starting installation");
         this.setUiState(ToolUpdateManagerViewModel.UiState.INSTALLATION_FAILED);
      }));
   }

   protected void clearAndRetryDownload(ActionEvent e) {
      this.btnUpdate.setOnAction(null);
      this.bus.rpcAsync(ClearDownloadedInstaller.INSTANCE, Unit.INSTANCE, result -> {
         result.handleLeft(EitherUtils.log(LOGGER, "Error clearing downloaded file", Level.WARN));
         this.retryDownload(e);
      });
   }

   public BdLabelProperty getDescriptionHeader() {
      return this.descriptionHeader;
   }

   public BdIconViewProperty getDescriptionIcon() {
      return this.descriptionIcon;
   }

   public BdLabelProperty getDescriptionText() {
      return this.descriptionText;
   }

   public BdProgressCircleProperty getProgress() {
      return this.progress;
   }

   public BdIconViewProperty getSubDescriptionMainCalloutIcon() {
      return this.subDescriptionMainCalloutIcon;
   }

   public BdLabelProperty getSubDescriptionMainCalloutText() {
      return this.subDescriptionMainCalloutText;
   }

   public BdIconViewProperty getSubDescriptionSubCalloutIcon() {
      return this.subDescriptionSubCalloutIcon;
   }

   public BdLabelProperty getSubDescriptionSubCalloutText() {
      return this.subDescriptionSubCalloutText;
   }

   public BdButtonProperty getBtnUpdate() {
      return this.btnUpdate;
   }

   public BdButtonProperty getBtnHide() {
      return this.btnHide;
   }

   public ReadOnlyObjectProperty<ToolUpdateManagerViewModel.UiState> stateProperty() {
      return this.stateProperty;
   }

   private void onBdpUpdateInfoChange(boolean updateUiState, LatestBdpVersionInfo bdpUpdateInfo) {
      this.uiExecutor.execute(() -> {
         if (bdpUpdateInfo != null && bdpUpdateInfo.getUpdateAvailable()) {
            this.updateVersion.set(bdpUpdateInfo.getLatestVersion().toString());
            this.latestBdpVersionInfo.set(bdpUpdateInfo);
            if (updateUiState) {
               this.setUiState(ToolUpdateManagerViewModel.UiState.IDLE_UPDATE_AVAILABLE);
            }
         } else {
            this.updateVersion.set(null);
            this.latestBdpVersionInfo.set(null);
            if (updateUiState) {
               this.setUiState(ToolUpdateManagerViewModel.UiState.IDLE_UP_TO_DATE);
            }
         }
      });
   }

   public void setCloseAction(Runnable closeAction) {
      this.closeAction = closeAction;
   }

   public ReadOnlyStringProperty installedVersionProperty() {
      return this.installedVersion;
   }

   public ReadOnlyStringProperty updateVersionProperty() {
      return this.updateVersion;
   }

   public ReadOnlyObjectProperty<ReleaseNoteViewModel> updateContentProperty() {
      return this.updateContent;
   }

   public void openReleaseNotesInDealerPortal() {
      this.externalSystemUrlResolver.openUrlInBrowser(ExternalSystemUrl.DEALER_PORTAL_RELEASE_NOTES_IBD);
   }

   private void subscribeToProgress(SubscribableProgress p) {
      SimpleObjectProperty<State> intermediateState = new SimpleObjectProperty<>(State.ACTIVE);
      SimpleIntegerProperty intermediateProgress = new SimpleIntegerProperty(0);
      UiThreadDispatcher<Integer> downloadProgressSetter = this.downloadProgressSetterProvider.get();
      downloadProgressSetter.setCallback(intermediateProgress::set);
      this.progress.stateProperty().bind(intermediateState);
      this.progress.progressProperty().bind(intermediateProgress);
      this.setUiState(ToolUpdateManagerViewModel.UiState.DOWNLOAD_RUNNING);
      p.subscribeAndReadProgress(it -> downloadProgressSetter.callOnThread((int)(100.0 * it)));
      p.subscribeAndReadCompleted(it -> {
         if (Boolean.TRUE.equals(it)) {
            intermediateState.set(State.COMPLETE);
            this.setUiState(ToolUpdateManagerViewModel.UiState.DOWNLOAD_SUCCESS);
         }
      });
      p.subscribeAndReadAborted(e -> {
         if (e == DownloadCancelled.INSTANCE) {
            intermediateState.set(State.ERRONEOUS);
            this.setUiState(ToolUpdateManagerViewModel.UiState.DOWNLOAD_CANCELLED);
         } else if (e != null) {
            intermediateState.set(State.ERRONEOUS);
            this.setUiState(ToolUpdateManagerViewModel.UiState.DOWNLOAD_ERROR);
         }
      });
   }

   public void closePopup() {
      this.bus.rpcSync(ClearDownloadIfErrorneous.INSTANCE).handleLeft(EitherUtils.log(LOGGER, "Error clearing progress"));
      this.closeAction.run();
   }

   private ReleaseNoteViewModel getUpdateContentValue() throws IOException {
      if (this.latestBdpVersionInfo.get() != null) {
         URI releaseNotesUrl = this.latestBdpVersionInfo.get().getReleaseNotesUrl();
         String responseBody = this.performGetReleaseNotesRequest(releaseNotesUrl);
         String releaseNote = this.parseResponseBody(responseBody);
         if (StringUtils.isNotEmpty(this.latestBdpVersionInfo.get().getLatestVersion().toString())) {
            ReleaseNoteViewModel releaseNoteViewModel = this.injector.getInstance(ReleaseNoteViewModel.class);
            releaseNoteViewModel.init();
            releaseNoteViewModel.setToolVersionInfo(this.latestBdpVersionInfo.get().getLatestVersion().toString(), releaseNote);
            return releaseNoteViewModel;
         }
      }

      return null;
   }

   @NotNull
   protected String parseResponseBody(String responseBody) throws IOException {
      String releaseNote = "";
      if (responseBody != null) {
         ObjectMapper deserializer = new ObjectMapper();
         JsonNode tree = deserializer.readTree(responseBody);
         String localeKey = this.language.selectedLanguageProperty().getValue().getLocale().getLanguage();
         releaseNote = Streams.stream(tree.fields())
            .filter(versionhEntry -> new Semver(versionhEntry.getKey()).isGreaterThan(this.latestBdpVersionInfo.get().getInstalledVersion()))
            .map(versionEntry -> {
               JsonNode value = versionEntry.getValue();
               return value.get(localeKey) != null ? value.get(localeKey).textValue() : value.get(FALLBACK_LOCALE).textValue();
            })
            .collect(Collectors.joining());
      }

      return releaseNote;
   }

   protected String performGetReleaseNotesRequest(URI uri) throws IOException {
      Response response = this.httpHelper.performRequest(uri, "GET", this.bus.read(AccessToken.INSTANCE), null);
      if (response.code() >= 200 && response.code() <= 299) {
         return response.body().string();
      }

      LOGGER.error("Invalid response code {} received when trying to get release notes", response.code());
      return null;
   }

   public enum UiState {
      CHECKING_FOR_UPDATES,
      IDLE_UP_TO_DATE,
      IDLE_UPDATE_AVAILABLE,
      IDLE_UPDATE_CHECK_FAILED,
      DOWNLOAD_RUNNING,
      DOWNLOAD_CANCELLED,
      DOWNLOAD_ERROR,
      DOWNLOAD_SUCCESS,
      INSTALLATION_PREPARED,
      INSTALLATION_FAILED;
   }
}
