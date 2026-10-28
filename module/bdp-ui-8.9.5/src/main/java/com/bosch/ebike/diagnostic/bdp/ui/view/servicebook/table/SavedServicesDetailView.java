package com.bosch.ebike.diagnostic.bdp.ui.view.servicebook.table;

import com.bosch.ebike.diagnostic.base.domain.framework.util.FileTools;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCallout;
import com.bosch.ebike.diagnostic.base.ui.system.CustomFileChooser;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.DiagnosticReportView;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.PdfPrinter;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.bdp.ui.util.PdfPrinterErrorHandler;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ErrorMessage;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.google.inject.Inject;
import java.io.File;
import java.nio.file.Path;
import javafx.beans.property.StringProperty;
import javafx.fxml.FXML;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SavedServicesDetailView extends BdView<SavedServicesDetailViewModel> {
   private static final Logger LOGGER = LoggerFactory.getLogger(SavedServicesDetailView.class);
   @FXML
   private BdButton btnDeleteDetail;
   @FXML
   private BdButton btnSaveDetail;
   @FXML
   private BdButton btnPrintDetail;
   @FXML
   private VBox centerContentBox;
   @FXML
   private BdCallout coErroneousDetails;
   @Inject
   private DiagnosticReportView reportView;
   @Inject
   private UIExecutor uiExecutor;
   @Inject
   private PdfPrinterErrorHandler pdfPrinterErrorHandler;
   @Inject
   private PdfPrinter pdfPrinter;
   @Inject
   private Settings settings;
   @Inject
   private Bus bus;

   @Override
   protected void doInitialize() {
      this.viewModel.deleteButtonProperty().assign(this.btnDeleteDetail);
      this.viewModel.saveButtonProperty().assign(this.btnSaveDetail);
      this.viewModel.printButtonProperty().assign(this.btnPrintDetail);
      this.viewModel.erroneousDetailsCalloutProperty().assign(this.coErroneousDetails);
      this.viewModel.setPrintAction(this::printReport);
      this.viewModel.setSaveAction(this::saveReport);
      this.configureCenter();
      this.configureJsonListener();
   }

   private void configureCenter() {
      this.reportView.setMinHeight(Double.NEGATIVE_INFINITY);
      this.reportView.setMouseTransparent(true);
      VBox.setVgrow(this.reportView, Priority.ALWAYS);
      this.centerContentBox.getChildren().setAll(this.coErroneousDetails, this.reportView);
   }

   private void configureJsonListener() {
      StringProperty jsonProperty = this.getViewModel().jsonReportProperty();
      jsonProperty.addListener((observable, oldValue, newValue) -> this.uiExecutor.execute(() -> {
         if (newValue != null) {
            this.reportView.buildLayoutFromJsonData(newValue);
         } else if (oldValue != null) {
            this.reportView.buildLayoutFromJsonData(oldValue);
         }
      }));
   }

   void printReport() {
      this.pdfPrinterErrorHandler
         .showSpinnerAndHandleError(
            this.viewModel
               .getTempFile()
               .andThenAsync(tmpFile -> this.pdfPrinter.printPdf(this.reportView.getScene().getWindow(), tmpFile, this.viewModel.jsonReportProperty().get()))
         );
   }

   void saveReport() {
      Either<ErrorResult, Path> pathResult = this.getDestinationPath();
      if (pathResult.isLeft()) {
         LOGGER.info("User canceled save dialogue");
      } else {
         this.pdfPrinterErrorHandler
            .showSpinnerAndHandleError(
               pathResult.<Path>andThenAsync(path -> this.pdfPrinter.renderPdf(path, this.viewModel.jsonReportProperty().get())).thenApply(Either::discard)
            );
      }
   }

   private Either<ErrorResult, Path> getDestinationPath() {
      CustomFileChooser saveFileChooser = this.viewModel.getFileChooser();
      String lastPath = this.settings.get(Setting.LastPathReportDocument);
      File initialDirectory = FileTools.getLastPathOrElseDocuments(this.bus, lastPath);
      if (initialDirectory != null) {
         LOGGER.debug("Setting initial directory: {}", initialDirectory);
         saveFileChooser.setInitialDirectory(initialDirectory);
      }

      saveFileChooser.setInitialFileName(this.viewModel.getDefaultFileName());
      File savedFile = saveFileChooser.showSaveDialog(this.reportView.getScene().getWindow());
      if (savedFile == null) {
         return Either.left(new ErrorMessage("File from file chooser was null"));
      }

      Path directory = savedFile.toPath().getParent();
      this.settings.put(Setting.LastPathReportDocument, directory.toString());
      return Either.right(savedFile.toPath());
   }
}
