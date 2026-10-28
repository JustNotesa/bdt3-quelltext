package com.bosch.ebike.diagnostic.bdp.ui.bct.view.report.base;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Filesystem.Methods.Temp;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import com.bosch.ebike.diagnostic.base.ui.system.CustomFileChooser;
import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.BdPopupControl;
import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.PopupProvider;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.pdf.PdfPrinterErrorHandlerCommon;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.DiagnosticReportView;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModuleView;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ExceptionThrown;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.google.inject.Inject;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.Function;
import java.util.function.Supplier;
import javafx.beans.binding.BooleanBinding;
import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.beans.value.ChangeListener;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.scene.input.ScrollEvent;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import kotlin.Unit;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public abstract class AbstractCapacityReportView<T extends AbstractCapacityReportViewModel<?>> extends BdModuleView<T> {
   private static final Logger LOGGER = LoggerFactory.getLogger(AbstractCapacityReportView.class);
   private static final String TEMP_REPORT_PDF = "temp-report.pdf";
   public static final String BTN_PRINT_REPORT_BCT = "btnPrintReportBct";
   public static final String BTN_SAVE_REPORT_BCT = "btnSaveReportBct";
   public static final String DIAGNOSTIC_REPORT_VIEW = "diagnosticReportView";
   private ChangeListener<String> jsonDataListener;
   @Inject
   private PdfPrinterErrorHandlerCommon pdfPrinterErrorHandlerCommon;
   @Inject
   private UIExecutor uiExecutor;
   @Inject
   private Bus bus;
   @Inject
   PopupProvider popupProvider;
   @FXML
   private BorderPane reportsPane;
   @FXML
   private VBox panActionButtons;
   @FXML
   private DiagnosticReportView diagnosticReportView;
   private final BdButton btnPrintReport = new BdButton();
   private final BdButton btnSaveReport = new BdButton();

   @Override
   protected void doInitialize() {
      List<BdButton> buttons = this.initBaseReportButtons();
      this.initActionBar(buttons);
      this.initJsonDataListener();
      this.diagnosticReportView.visibleProperty().bind(this.viewModel.isCapacityReportDataPresent());
      this.diagnosticReportView.managedProperty().bind(this.diagnosticReportView.visibleProperty());
      this.getViewModel().setGetUserInputMethod(this.diagnosticReportView::getReportUserInput);
      this.getViewModel().addOnUnloadAction(this.diagnosticReportView.getWebEngine().getLoadWorker()::cancel);
      this.diagnosticReportView
         .addEventFilter(
            ScrollEvent.ANY,
            event -> {
               ScrollEvent parentEvent = new ScrollEvent(
                  this.reportsPane,
                  this.reportsPane,
                  event.getEventType(),
                  event.getX(),
                  event.getY(),
                  event.getScreenX(),
                  event.getScreenY(),
                  event.isShiftDown(),
                  event.isControlDown(),
                  event.isAltDown(),
                  event.isMetaDown(),
                  event.isDirect(),
                  event.isInertia(),
                  event.getDeltaX(),
                  event.getDeltaY(),
                  event.getTotalDeltaX(),
                  event.getTotalDeltaY(),
                  event.getTextDeltaXUnits(),
                  event.getTextDeltaX(),
                  event.getTextDeltaYUnits(),
                  event.getTextDeltaY(),
                  event.getTouchCount(),
                  event.getPickResult()
               );
               Event.fireEvent(this.reportsPane, parentEvent);
               event.consume();
            }
         );
   }

   private List<BdButton> initBaseReportButtons() {
      this.btnPrintReport.setId("btnPrintReportBct");
      this.btnSaveReport.setId("btnSaveReportBct");
      this.viewModel.getPrintButtonProperty().assign(this.btnPrintReport);
      this.viewModel.getSaveButtonProperty().assign(this.btnSaveReport);
      BooleanBinding reportIsNotRendered = this.getViewIsLoadedProperty().not();
      this.btnSaveReport.disableProperty().bind(reportIsNotRendered.or(this.viewModel.isCapacityReportDataPresent().not()));
      this.btnPrintReport.disableProperty().bind(this.btnSaveReport.disableProperty());
      return List.of(this.btnSaveReport, this.btnPrintReport);
   }

   private void initActionBar(List<BdButton> buttons) {
      this.getViewModel().getActionBarControl().setManagedAndVisible(false);
      this.getViewModel().getActionBarControl().setServiceIntervalManagedAndVisible(false);
      this.getViewModel().setPrintAction(this::printReport);
      this.getViewModel().setSaveAction(this::saveReport);
      this.panActionButtons.getChildren().addAll(buttons);
   }

   private void printReport() {
      this.showSpinnerAndHandleError(
         this.bus
            .rpcSync(Temp.INSTANCE)
            .andThenAsync(filePath -> this.viewModel.printReport(this.diagnosticReportView.getScene().getWindow(), filePath.resolve("temp-report.pdf")))
      );
   }

   private void saveReport() {
      LOGGER.info("Save report called.");

      try {
         CustomFileChooser saveFileChooser = (CustomFileChooser)this.btnSaveReport.getProperties().get("CustomFileChooser");
         if (saveFileChooser == null) {
            saveFileChooser = this.getViewModel().getFileChooser();
         }

         File savedFile = saveFileChooser.showSaveDialog(this.reportsPane.getScene().getWindow());
         this.showSpinnerAndHandleError(this.viewModel.saveReport(savedFile));
      } catch (IOException e) {
         LOGGER.error("Error saving report", e);
         this.showSpinnerAndHandleError(CompletableFuture.completedFuture(Either.left(new ExceptionThrown(e))));
      }
   }

   ReadOnlyBooleanProperty getViewIsLoadedProperty() {
      return this.diagnosticReportView.viewIsLoadedProperty();
   }

   private void initJsonDataListener() {
      this.jsonDataListener = (obs, oldValue, newValue) -> this.uiExecutor.execute(() -> {
         if (newValue != null) {
            LOGGER.info("Render new capacity report");
            this.diagnosticReportView.buildLayoutFromJsonData(newValue);
         } else if (oldValue != null) {
            LOGGER.info("Render old capacity report");
            this.diagnosticReportView.buildLayoutFromJsonData(oldValue);
         }
      });
      this.viewModel.addOnLoadAction(() -> {
         LOGGER.info("Start listening to report");
         this.jsonDataListener.changed(this.viewModel.jsonReportProperty(), null, this.viewModel.jsonReportProperty().get());
         this.viewModel.jsonReportProperty().addListener(this.jsonDataListener);
      });
      this.viewModel.addOnUnloadAction(() -> this.viewModel.jsonReportProperty().removeListener(this.jsonDataListener));
   }

   public void showSpinnerAndHandleError(CompletableFuture<Either<ErrorResult, Unit>> future) {
      BdPopupControl<Void> popup = this.popupProvider.getCommunication(null, this.viewModel.getGenerateReportProgressHeader());
      Supplier<BdPopupControl<Void>> progressPopupSupplier = () -> popup;
      Function<ErrorResult, BdPopupControl<Void>> errorToPopUpMapper = e -> this.popupProvider.getPdfPrinterError(e);
      this.pdfPrinterErrorHandlerCommon.showProgressPopupAndHandleError(future, progressPopupSupplier, errorToPopUpMapper);
   }
}
