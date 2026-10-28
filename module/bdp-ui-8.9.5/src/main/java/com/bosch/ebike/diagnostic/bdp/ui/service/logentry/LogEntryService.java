package com.bosch.ebike.diagnostic.bdp.ui.service.logentry;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.ManufacturingLog.DataPoints.UnexportedCloudEntries;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.ManufacturingLog.DataPoints.UnexportedLocalEntries;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.ManufacturingLog.Errors.CloudExportFailed;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.ManufacturingLog.Errors.LocalExportFailed;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.ManufacturingLog.Methods.ProcessPendingExports;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.BdPopupControl;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider;
import com.bosch.ebike.diagnostic.bdp.ui.contract.progress.ProgressSpinnerTexts;
import com.bosch.ebike.diagnostic.bdp.ui.view.startcenter.StartCenterViewModel;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.bus.ParticipantMixin;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.common.common.util.SubscribableProgress;
import com.google.inject.Singleton;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import javafx.beans.binding.StringBinding;
import javafx.stage.Stage;
import javafx.stage.WindowEvent;
import javax.inject.Inject;
import kotlin.Unit;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
public class LogEntryService {
   private static final Logger LOGGER = LoggerFactory.getLogger(LogEntryService.class);
   private BdPopupControl<Void> logEntryUploadErrorPopup;
   private BdPopupControl<Void> logLocationPopup;
   private final StartCenterViewModel startCenterViewModel;
   private Stage stage;
   @Inject
   private UIExecutor uiExecutor;
   @Inject
   private ParticipantMixin participantMixin;
   @Inject
   private BdPropertiesFactory propertiesFactory;
   @Inject
   private BdPopupProvider popupProvider;
   private LogEntryService.LogExportTexts logExportTexts;
   private static final int MAX_PROMPTS = 3;
   private int promptCounter = 0;

   @Inject
   public LogEntryService(StartCenterViewModel startCenterViewModel) {
      this.startCenterViewModel = startCenterViewModel;
   }

   public void init(Stage primaryStage) {
      this.participantMixin.subscribeToDataPointAndRead(UnexportedCloudEntries.INSTANCE, this::onCloudLogEntriesChanged);
      this.stage = primaryStage;
   }

   private LogEntryService.LogExportTexts getLogExportTexts() {
      if (this.logExportTexts == null) {
         this.logExportTexts = this.propertiesFactory.createTextProperties(LogEntryService.LogExportTexts.class);
      }

      return this.logExportTexts;
   }

   public CompletableFuture<Either<ErrorResult, Unit>> onCloseWindowEvent(WindowEvent event) {
      Integer toExportLocally = this.getBus().read(UnexportedLocalEntries.INSTANCE);
      Integer toExportCloudly = this.getBus().read(UnexportedCloudEntries.INSTANCE);
      if (this.promptCounter >= 3 || (toExportLocally == null || toExportLocally <= 0) && (toExportCloudly == null || toExportCloudly <= 0)) {
         return CompletableFuture.completedFuture(Either.right(Unit.INSTANCE));
      }

      this.promptCounter++;
      event.consume();
      CompletableFuture<Either<ErrorResult, Unit>> exportFuture = this.getBus().rpcAsync(ProcessPendingExports.INSTANCE);
      SubscribableProgress exportProgress = SubscribableProgress.fromEitherFuture(exportFuture);
      BdPopupControl<Void> exportPopup = this.popupProvider.getLogEntryProgressSpinner(this.getLogExportTexts(), exportProgress);
      exportPopup.show();
      return exportFuture.whenComplete((result, unused) -> result.handleLeft(this::showProcessPendingExportsErrorPopup));
   }

   private void showProcessPendingExportsErrorPopup(ErrorResult e) {
      if (e instanceof LocalExportFailed) {
         this.showLogEntryLocalErrorPopup();
      } else if (e instanceof CloudExportFailed) {
         this.showLogEntryUploadErrorPopup();
      } else {
         EitherUtils.log(LOGGER, e, "Unexpected error");
      }
   }

   private void closeDiagnosticApp() {
      this.uiExecutor.execute(() -> this.stage.fireEvent(new WindowEvent(this.stage, WindowEvent.WINDOW_CLOSE_REQUEST)));
   }

   private void onCloudLogEntriesChanged(Integer cloudLogEntryNumber) {
      this.startCenterViewModel.onCloudLogEntryNumberChanged(cloudLogEntryNumber);
   }

   public void showLogEntryLocalErrorPopup() {
      if (this.logLocationPopup == null) {
         this.logLocationPopup = this.popupProvider.getLogLocationPopup(() -> {
            this.logLocationPopup.close(null);
            this.logLocationPopup = null;
            this.closeDiagnosticApp();
         }, true);
      }

      this.logLocationPopup.show();
   }

   void showLogEntryUploadErrorPopup() {
      if (this.logEntryUploadErrorPopup == null) {
         Runnable proceedAction = () -> {
            this.logEntryUploadErrorPopup.close(null);
            this.logEntryUploadErrorPopup = null;
            this.promptCounter = 3;
            this.closeDiagnosticApp();
         };
         Integer unexportedEntries = this.getBus().read(UnexportedCloudEntries.INSTANCE);
         this.logEntryUploadErrorPopup = this.popupProvider.getLogEntryUploadErrorPopup(Objects.requireNonNullElse(unexportedEntries, 0), proceedAction);
      }

      this.logEntryUploadErrorPopup.show();
   }

   private Bus getBus() {
      return this.participantMixin.getBus();
   }

   @Bundle(tag = "diagnostic", prefix = "LogExportTexts")
   protected interface LogExportTexts extends TextProperties, ProgressSpinnerTexts {
      @Override
      StringBinding header();

      @Override
      StringBinding progress();
   }
}
