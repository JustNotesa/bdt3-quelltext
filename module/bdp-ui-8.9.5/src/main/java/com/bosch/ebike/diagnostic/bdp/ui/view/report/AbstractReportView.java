package com.bosch.ebike.diagnostic.bdp.ui.view.report;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Filesystem.Methods.Temp;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import com.bosch.ebike.diagnostic.base.ui.system.CustomFileChooser;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.DiagnosticReportView;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.ReportUserInputFormData;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModuleView;
import com.bosch.ebike.diagnostic.bdp.ui.util.PdfPrinterErrorHandler;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ExceptionThrown;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.google.inject.Inject;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import javafx.beans.binding.BooleanBinding;
import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.beans.value.ChangeListener;
import javafx.fxml.FXML;
import javafx.scene.layout.BorderPane;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public abstract class AbstractReportView<VIEW_MODEL extends AbstractReportViewModel<?>> extends BdModuleView<VIEW_MODEL> {
   private static final String TEMP_REPORT_PDF = "temp-report.pdf";
   public static final String BTN_PRINT_REPORT = "btnPrintReport";
   public static final String BTN_SAVE_REPORT = "btnSaveReport";
   public static final String DIAGNOSTIC_REPORT_VIEW = "diagnosticReportView";
   public static final String REPORTS_PANE = "reportsPane";
   @FXML
   private BorderPane reportsPane;
   @FXML
   private DiagnosticReportView diagnosticReportView;
   private final Logger logger = LoggerFactory.getLogger(this.getClass());
   private final BdButton btnPrintReport = new BdButton();
   private final BdButton btnSaveReport = new BdButton();
   private ChangeListener<String> jsonDataListener;
   @Inject
   private UIExecutor uiExecutor;
   @Inject
   private Bus bus;
   @Inject
   private PdfPrinterErrorHandler pdfPrinterErrorHandler;

   @Override
   protected void doInitialize() {
      this.getViewModel().enableModuleSwitchProperty().set(true);
      this.getViewModel().statusAreaManagedProperty().set(true);
      this.getViewModel().statusAreaVisibleProperty().set(true);
      List<BdButton> buttons = this.initReportButtons();
      this.initActionBar(buttons);
      this.initJsonDataListener();
      this.getViewModel().setPrintAction(this::printReport);
      this.getViewModel().setSaveAction(this::saveReport);
      this.getViewModel().setGetUserInputMethod(this.diagnosticReportView::getReportUserInput);
      this.viewModel.addOnUnloadAction(this.diagnosticReportView.getWebEngine().getLoadWorker()::cancel);
   }

   private void initJsonDataListener() {
      this.jsonDataListener = (obs, oldValue, newValue) -> this.uiExecutor.execute(() -> {
         if (newValue != null) {
            this.logger.info("Render new report");
            this.diagnosticReportView.buildLayoutFromJsonData(newValue);
         } else if (oldValue != null) {
            this.logger.info("Render old report");
            this.diagnosticReportView.buildLayoutFromJsonData(oldValue);
         }
      });
      this.viewModel.addOnLoadAction(() -> {
         this.logger.info("Start listening to report");
         this.jsonDataListener.changed(this.viewModel.jsonReportProperty(), null, this.viewModel.jsonReportProperty().get());
         this.viewModel.jsonReportProperty().addListener(this.jsonDataListener);
      });
      this.viewModel.addOnUnloadAction(() -> this.viewModel.jsonReportProperty().removeListener(this.jsonDataListener));
   }

   List<BdButton> initReportButtons() {
      this.btnSaveReport.setId("btnSaveReport");
      this.viewModel.getSaveButtonProperty().assign(this.btnSaveReport);
      this.btnPrintReport.setId("btnPrintReport");
      this.viewModel.getPrintButtonProperty().assign(this.btnPrintReport);
      BooleanBinding reportIsNotRendered = this.getViewIsLoadedProperty().not();
      this.btnSaveReport.disableProperty().bind(reportIsNotRendered);
      this.btnPrintReport.disableProperty().bind(reportIsNotRendered);
      return List.of(this.btnSaveReport, this.btnPrintReport);
   }

   ReadOnlyBooleanProperty getViewIsLoadedProperty() {
      return this.diagnosticReportView.viewIsLoadedProperty();
   }

   private void saveReport() {
      this.logger.info("Save report called.");

      try {
         CustomFileChooser saveFileChooser = (CustomFileChooser)this.btnSaveReport.getProperties().get("CustomFileChooser");
         if (saveFileChooser == null) {
            saveFileChooser = this.getViewModel().getFileChooser();
         }

         File savedFile = saveFileChooser.showSaveDialog(this.reportsPane.getScene().getWindow());
         ReportUserInputFormData[] userInput = this.diagnosticReportView.getReportUserInput();
         this.pdfPrinterErrorHandler.showSpinnerAndHandleError(this.viewModel.saveReport(savedFile, userInput));
      } catch (IOException e) {
         this.logger.error("Error saving report", e);
         this.pdfPrinterErrorHandler.showSpinnerAndHandleError(CompletableFuture.completedFuture(Either.left(new ExceptionThrown(e))));
      }
   }

   private void printReport() {
      this.pdfPrinterErrorHandler.showSpinnerAndHandleError(this.bus.rpcSync(Temp.INSTANCE).andThenAsync(filePath -> {
         ReportUserInputFormData[] userInput = this.diagnosticReportView.getReportUserInput();
         return this.viewModel.printReport(this.diagnosticReportView.getScene().getWindow(), filePath.resolve("temp-report.pdf"), userInput);
      }));
   }

   private void initActionBar(List<BdButton> buttons) {
      this.getViewModel().getActionBarControl().clearCollapsibleChildren();
      this.getViewModel().getActionBarControl().addAllCollapsibleChildren(buttons);
      this.getViewModel().getActionBarControl().setServiceIntervalManagedAndVisible(true);
   }
}
