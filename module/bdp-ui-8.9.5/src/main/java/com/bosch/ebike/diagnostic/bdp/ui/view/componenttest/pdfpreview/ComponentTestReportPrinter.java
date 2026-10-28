package com.bosch.ebike.diagnostic.bdp.ui.view.componenttest.pdfpreview;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Filesystem.Methods.Temp;
import com.bosch.ebike.diagnostic.base.domain.framework.util.FileTools;
import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.BdPopupControl;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.PdfPrinter;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.InjectTexts;
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider;
import com.bosch.ebike.diagnostic.bdp.ui.reports.BikeDataCollector;
import com.bosch.ebike.diagnostic.bdp.ui.util.PdfPrinterErrorHandler;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.ComponentTestReportTexts;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.google.inject.Inject;
import java.io.File;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;
import javafx.stage.Window;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ComponentTestReportPrinter {
   public static final String BTN_OK = "btnOK";
   private Runnable onReportSaveCallback = () -> {};
   private static final Logger LOGGER = LoggerFactory.getLogger(ComponentTestReportPrinter.class);
   private static final String DATE_TIME_FORMAT = "yyyyMMdd";
   private static final String UNDERSCORE = "_";
   private static final String PDF_EXTENSION = ".pdf";
   private static final String TEMP_REPORT_PDF = "temp_ComponentTestReport.pdf";
   public static final String FALLBACK_FILE_TITLE = "ComponentTestReport";
   public static final String FALLBACK_BIKE_ID = "n-a";
   @Inject
   private BdPopupProvider popupProvider;
   @Inject
   private Bus bus;
   @Inject
   private Settings settings;
   @Inject
   private UIExecutor uiExecutor;
   @Inject
   private BikeDataCollector bikeDataCollector;
   @Inject
   private PdfPrinter pdfPrinter;
   @Inject
   private PdfPrinterErrorHandler pdfPrinterErrorHandler;
   @InjectTexts
   private ComponentTestReportTexts componentTestReportTexts;
   private Supplier<File> saveFileSupplier;

   public void showPreview(String json) {
      LOGGER.info("Show preview called.");
      BdPopupControl<Void> popup = this.getPreviewPopup(json);
      popup.show();
   }

   public CompletableFuture<Either<ErrorResult, Unit>> saveToPdf(String json) {
      if (this.saveFileSupplier == null) {
         throw new IllegalStateException("A save file supplier must be set prior to calling saveToPdf");
      }

      CompletableFuture<File> fileFuture = new CompletableFuture<>();
      fileFuture.completeAsync(this.saveFileSupplier, this.uiExecutor::execute);
      CompletableFuture<Either<ErrorResult, Unit>> resultFuture = fileFuture.thenCompose(
         file -> file == null ? CompletableFuture.completedFuture(Either.right(Unit.INSTANCE)) : this.saveToPdf(json, file.toPath()).thenApply(Either::discard)
      );
      this.runOnReportSaveCallback(resultFuture);
      this.pdfPrinterErrorHandler.showSpinnerAndHandleError(resultFuture);
      return resultFuture;
   }

   private void runOnReportSaveCallback(CompletableFuture<Either<ErrorResult, Unit>> resultFuture) {
      resultFuture.whenComplete((result, ex) -> {
         if (result != null && result.isRight()) {
            LOGGER.info("Executing onReportSaveCallback");
            this.onReportSaveCallback.run();
         }
      });
   }

   public void onTestSaved(Runnable runnable) {
      this.onReportSaveCallback = runnable;
   }

   public CompletableFuture<Either<ErrorResult, Path>> saveToPdf(String json, Path reportFile) {
      if (reportFile != null) {
         this.savePathToSettings(reportFile);
         return this.doSaveToPdf(json, reportFile);
      } else {
         return CompletableFuture.completedFuture(Either.right(reportFile));
      }
   }

   private CompletableFuture<Either<ErrorResult, Path>> doSaveToPdf(String json, Path reportFile) {
      LOGGER.info("Writing component test report to file: {}", reportFile);
      return this.pdfPrinter.renderPdf(reportFile, json);
   }

   private void savePathToSettings(@NotNull Path savePath) {
      Path directory = savePath.getParent();
      if (directory != null) {
         this.settings.put(Setting.LastPathReportDocument, directory.toString());
      }
   }

   public CompletableFuture<Either<ErrorResult, Unit>> printReport(Window owner, String json) {
      CompletableFuture<Either<ErrorResult, Unit>> future = this.getTempFile().andThenAsync(tempFile -> this.doPrint(owner, tempFile, json));
      this.pdfPrinterErrorHandler.showSpinnerAndHandleError(future);
      return future;
   }

   private CompletableFuture<Either<ErrorResult, Unit>> doPrint(Window owner, Path tempFilePath, String json) {
      return this.pdfPrinter.printPdf(owner, tempFilePath, json);
   }

   private Either<ErrorResult, Path> getTempFile() {
      Either<ErrorResult, Path> either = this.bus.rpcSync(Temp.INSTANCE);
      return either.mapRight(path -> path.resolve("temp_ComponentTestReport.pdf"));
   }

   @NotNull
   private BdPopupControl<Void> getPreviewPopup(String json) {
      return this.popupProvider.getComponentTestReportPreviewPopup(json);
   }

   public File getReportDirectory() {
      String lastPath = this.settings.get(Setting.LastPathReportDocument);
      return FileTools.getLastPathOrElseDocuments(this.bus, lastPath);
   }

   public String getDefaultReportName() {
      DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyyMMdd");
      LocalDateTime localDate = LocalDateTime.now();
      String datePrefix = dateFormatter.format(localDate);
      String title = Objects.requireNonNullElse(this.componentTestReportTexts.componentTestFileNameTitle().get(), "ComponentTestReport");
      String bikeId = Objects.requireNonNullElse(this.bikeDataCollector.getLastOemBikeId(), "n-a");
      return datePrefix + "_" + title + "_" + bikeId + ".pdf";
   }

   public void setSaveFileSupplier(Supplier<File> supplier) {
      this.saveFileSupplier = supplier;
   }
}
