package com.bosch.ebike.diagnostic.bdp.ui.common.util;

import ch.qos.logback.classic.Level;
import ch.qos.logback.classic.LoggerContext;
import com.bosch.ebike.diagnostic.base.ui.listener.BdListenerUtils;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.BdPDDocument;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.DiagnosticReportView;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ErrorMessage;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ExceptionThrown;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.google.common.base.Strings;
import com.google.inject.Inject;
import com.google.inject.Provider;
import com.google.inject.Singleton;
import com.google.inject.name.Named;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.nio.file.FileSystemException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;
import javafx.geometry.Rectangle2D;
import javafx.print.PageLayout;
import javafx.print.PageOrientation;
import javafx.print.Paper;
import javafx.print.PrintResolution;
import javafx.print.Printer;
import javafx.print.PrinterJob;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.image.WritableImage;
import javafx.stage.Window;
import javax.imageio.ImageIO;
import kotlin.Pair;
import kotlin.Unit;
import netscape.javascript.JSException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.rendering.ImageType;
import org.apache.pdfbox.rendering.PDFRenderer;
import org.apache.pdfbox.rendering.RenderDestination;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
public class PdfPrinter {
   private static final Logger LOGGER = LoggerFactory.getLogger(PdfPrinter.class);
   public static final ErrorResult CANCELLED = new ErrorResult() {
      @Override
      public String toString() {
         return "User cancelled printing";
      }
   };
   public static final ErrorResult BUG_JDK_8134271 = new ErrorResult() {
      @Override
      public String toString() {
         return "We hit JDK-8134271... If this is a problem, we will have to show a page setup dialogue, but most of the time, user can reconfigure his printer in windows to make things work";
      }
   };
   public static final ErrorResult FILE_MIGHT_BE_LOCKED = new ErrorResult() {
      @Override
      public String toString() {
         return "File might be locked";
      }
   };
   public static final ErrorResult NO_DEFAULT_PRINTER_FOUND = new ErrorResult() {
      @Override
      public String toString() {
         return "No default printer found";
      }
   };
   @Inject
   private Provider<BdPDDocument> pdDocumentProvider;
   @Inject
   private PdfPrinter.NewInstanceFactory dependenciesFactory;
   @Inject
   private BdSwingFXUtils swingFXUtils;
   @Inject
   @Named("singleThreadedExecutor")
   private Provider<ExecutorService> executorServiceProvider;
   @Inject
   private Provider<DiagnosticReportView> pdfGeneratorProvider;
   @Inject
   private UIExecutor uiExecutor;
   private final Settings settings;
   private final boolean additionalLogging;
   private static final Paper DEFAULT_PAPER = Paper.A4;
   private static final int DEFAULT_MARGIN_LEFT = 58;
   private static final int DEFAULT_MARGIN_RIGHT = 57;
   private static final int DEFAULT_MARGIN_TOP = 43;
   private static final int DEFAULT_MARGIN_BOTTOM = 43;

   @Inject
   public PdfPrinter(Settings settings) {
      this.settings = settings;
      this.additionalLogging = this.settings.get(Setting.PrintPdfEnableDebugLogging);
      this.configureLogger();
   }

   private PageLayout calculateMinimumLayout(Printer printer) {
      try {
         if (printer != null) {
            return printer.createPageLayout(DEFAULT_PAPER, PageOrientation.PORTRAIT, 58.0, 57.0, 43.0, 43.0);
         }
      } catch (Exception e) {
         LOGGER.error("Error calculating minimum layout of printer -- will use default page layout", e);
      }

      return null;
   }

   void configureLogger() {
      if (this.additionalLogging) {
         LoggerContext loggerContext = (LoggerContext)LoggerFactory.getILoggerFactory();
         ch.qos.logback.classic.Logger logger = loggerContext.getLogger(PdfPrinter.class);
         logger.setLevel(Level.DEBUG);
      }
   }

   public CompletableFuture<Either<ErrorResult, Unit>> printPdf(@Nullable Window owner, Path tempFilePath, String jsonToRender) {
      return this.createPrinterJob()
         .andThenAsync(
            defaultJob -> {
               try {
                  if (defaultJob.showPrintDialog(owner)) {
                     PrinterJob newJob = this.dependenciesFactory.createPrinterJob(defaultJob.getPrinter());
                     return this.renderDocumentForPrinting(newJob, tempFilePath, jsonToRender)
                        .whenComplete((result, ex) -> result.handle(EitherUtils.log(LOGGER, "Rendering document for printing failed."), printableImages -> {
                           LOGGER.info("Successfully created images");
                           this.printImages(newJob, printableImages);
                           LOGGER.info("Successfully printed images");
                           newJob.endJob();
                        }));
                  } else {
                     return CompletableFuture.completedFuture(Either.left(CANCELLED));
                  }
               } catch (IllegalArgumentException e) {
                  LOGGER.debug(BUG_JDK_8134271.toString(), e);
                  return CompletableFuture.completedFuture(Either.left(BUG_JDK_8134271));
               }
            }
         )
         .whenComplete((r, e) -> {
            try {
               Files.deleteIfExists(tempFilePath);
            } catch (IOException e1) {
               LOGGER.warn("Error deleting temporary file", e);
            }
         })
         .thenApply(Either::discard);
   }

   public CompletableFuture<Either<ErrorResult, Path>> renderPdf(@NotNull Path destinationPath, @Nullable String jsonToRender) {
      return this.renderPdf(destinationPath, jsonToRender, null, null);
   }

   public CompletableFuture<Either<ErrorResult, Path>> renderPdf(
      @NotNull Path destinationPath, @Nullable String jsonToRender, @Nullable PageLayout targetLayout, @Nullable PageLayout minimumLayout
   ) {
      LOGGER.info("RenderPdf called to generate a file at {}", destinationPath);
      DiagnosticReportView generator = this.pdfGeneratorProvider.get();
      Paper paper = DEFAULT_PAPER;
      double totalFactor = 1.0;
      String margins = String.format("[%s,%s,%s,%s]", 43, 58, 43, 57);
      if (targetLayout != null) {
         paper = targetLayout.getPaper();
         totalFactor = this.calculateUpscalingFactor(targetLayout, minimumLayout);
         margins = String.format(
            "[%s,%s,%s,%s]", targetLayout.getTopMargin(), targetLayout.getLeftMargin(), targetLayout.getBottomMargin(), targetLayout.getRightMargin()
         );
      }

      String size = String.format("[%s,%s]", paper.getWidth() * totalFactor, paper.getHeight() * totalFactor);
      var future = new CompletableFuture<Either<ErrorResult, Path>>() {
         volatile Object reference = null;
      };
      CompletableFuture<Either<ErrorResult, Path>> internalFuture = this.waitForCompletedRenderingThenPrintToPdf(destinationPath, generator, size, margins);
      if (Strings.isNullOrEmpty(jsonToRender)) {
         generator.getWebEngine().loadContent("<!DOCTYPE HTML><HTML><BODY><p>Preview is empty!</p></BODY></HTML>");
      } else {
         generator.buildLayoutFromJsonData(jsonToRender);
      }

      future.reference = internalFuture;
      internalFuture.orTimeout(this.settings.get(Setting.TimeoutRenderServiceInspectionMs), TimeUnit.MILLISECONDS).whenComplete((r, t) -> {
         synchronized (future) {
            if (!future.isDone()) {
               if (t != null) {
                  this.uiExecutor.execute(generator.getWebEngine().getLoadWorker()::cancel);
                  future.complete(Either.left(new ExceptionThrown(t)));
               } else if (r != null) {
                  future.complete((Either<ErrorResult, Path>)r);
               }

               future.reference = null;
            }
         }
      });
      return future;
   }

   @NotNull
   private CompletableFuture<Either<ErrorResult, Path>> waitForCompletedRenderingThenPrintToPdf(
      @NotNull Path destinationPath, DiagnosticReportView generator, String size, String margins
   ) {
      var internalFuture = new CompletableFuture<Either<ErrorResult, Path>>() {
         volatile Object reference = null;
      };
      BdListenerUtils.onceWhen(generator.viewIsLoadedProperty(), () -> {
         try {
            Pair<Object, CompletableFuture<Void>> refAndFuture = generator.printToPdf(size, margins, destinationPath);
            internalFuture.reference = refAndFuture.getFirst();
            CompletableFuture<Void> future = refAndFuture.getSecond();
            future.whenComplete((unused, ex) -> {
               if (ex != null) {
                  LOGGER.error("Error saving PDF", ex);
                  if (ex instanceof CompletionException && ex.getCause() instanceof FileSystemException) {
                     internalFuture.complete(Either.left(FILE_MIGHT_BE_LOCKED));
                  } else {
                     internalFuture.complete(Either.left(new ExceptionThrown(ex)));
                  }
               } else {
                  internalFuture.complete(Either.right(destinationPath));
               }

               internalFuture.reference = null;
            });
         } catch (JSException e) {
            LOGGER.error("Error saving PDF", e);
            internalFuture.complete(Either.left(new ExceptionThrown(e)));
         }
      });
      BdListenerUtils.listenUntilValueFullfills(generator.getWebEngine().getLoadWorker().stateProperty(), newValue -> {
         LOGGER.info("Rendering PDF: state changed: {}", newValue);
         if (newValue == null) {
            return false;
         }

         switch (newValue) {
            case FAILED:
               internalFuture.complete(Either.left(new ErrorMessage("WebKit failed to render...")));
               break;
            case CANCELLED:
               internalFuture.complete(Either.left(new ErrorMessage("WebKit cancelled to render...")));
               break;
            default:
               return false;
         }

         return true;
      });
      return internalFuture;
   }

   double calculateUpscalingFactor(@NotNull PageLayout targetLayout, @Nullable PageLayout minimumLayout) {
      double pWidth = targetLayout.getPrintableWidth();
      double pHeight = targetLayout.getPrintableHeight();
      double totalFactor = 1.0;
      if (minimumLayout != null) {
         if (pWidth < minimumLayout.getPrintableWidth()) {
            double factor = minimumLayout.getPrintableWidth() / pWidth;
            pHeight *= factor;
            totalFactor *= factor;
         }

         if (pHeight < minimumLayout.getPrintableHeight()) {
            double factor = minimumLayout.getPrintableHeight() / pHeight;
            totalFactor *= factor;
         }
      } else {
         LOGGER.warn("No default printer found, will use default layout.");
      }

      return totalFactor;
   }

   private CompletableFuture<Either<ErrorResult, List<WritableImage>>> renderDocumentForPrinting(PrinterJob job, Path tempFilePath, String json) {
      PrintResolution resolution = job.getJobSettings().getPrintResolution();
      Long maxDpi = this.settings.get(Setting.PrintPdfMaxImageDpi);
      long dpi = Math.min(maxDpi, Math.min(resolution.getFeedResolution(), resolution.getCrossFeedResolution()));
      PageLayout targetLayout = job.getJobSettings().getPageLayout();
      PageLayout minLayout = this.calculateMinimumLayout(job.getPrinter());
      return this.renderPdf(tempFilePath, json, targetLayout, minLayout).thenApply(it -> it.andThen(path -> this.renderPdfToImagesForPrinting(dpi, path)));
   }

   @NotNull
   private Either<ErrorResult, List<WritableImage>> renderPdfToImagesForPrinting(long dpi, Path path) {
      LOGGER.info("Create images from document '{}' with {} dpi", path, dpi);

      PDDocument doc;
      try {
         doc = this.pdDocumentProvider.get().load(path.toFile());
      } catch (IOException e) {
         return Either.left(new ExceptionThrown(e));
      }

      ExecutorService executor = this.executorServiceProvider.get();
      Future<ArrayList<WritableImage>> future = executor.submit(() -> this.doRenderPdfToImages(dpi, path, doc));

      try {
         Long timeout = this.settings.get(Setting.PrintPdfTimeoutImageCreation);
         return Either.right(future.get(timeout, TimeUnit.MILLISECONDS));
      } catch (TimeoutException e) {
         LOGGER.error("TimeoutException while creating images", e);
         future.cancel(true);
         return Either.left(new ErrorMessage("Timeout creating images"));
      } catch (ExecutionException e) {
         LOGGER.error("ExecutionException while creating images", e);
         return Either.left(new ErrorMessage("Error creating images"));
      } catch (InterruptedException e) {
         LOGGER.error("InterruptedException while creating images", e);
         Thread.currentThread().interrupt();
         return Either.left(new ErrorMessage("Interrupted creating images"));
      } finally {
         executor.shutdownNow();

         try {
            doc.close();
         } catch (IOException e) {
            LOGGER.warn("Error closing doc", e);
         }
      }
   }

   @Nullable
   private ArrayList<WritableImage> doRenderPdfToImages(long dpi, Path path, PDDocument doc) {
      PDFRenderer renderer = this.dependenciesFactory.createPdfRenderer(doc);

      try {
         ArrayList<WritableImage> printableImages = new ArrayList<>();

         for (int i = 0; i < doc.getNumberOfPages() && !Thread.currentThread().isInterrupted(); i++) {
            BufferedImage currentPage = renderer.renderImage(i, (float)dpi / 72.0F, ImageType.RGB, RenderDestination.PRINT);
            if (this.additionalLogging) {
               this.writeCurrentPageImage(currentPage, i + 1, path);
            }

            WritableImage image = this.swingFXUtils.toFXImage(currentPage, null);
            printableImages.add(image);
            LOGGER.info("Created image from page {} of {}", i + 1, doc.getNumberOfPages());
         }

         return printableImages;
      } catch (Exception e) {
         LOGGER.error("Error creating images", e);
         return null;
      }
   }

   Rectangle2D calculateViewPortForCropping(PageLayout targetLayout, WritableImage image, PageLayout minimumLayout) {
      Paper paper = targetLayout.getPaper();
      double pWidth = targetLayout.getPrintableWidth();
      double pHeight = targetLayout.getPrintableHeight();
      double inverseTotalFactor = 1.0;
      if (minimumLayout != null) {
         if (pWidth < minimumLayout.getPrintableWidth()) {
            double factor = minimumLayout.getPrintableWidth() / pWidth;
            pHeight *= factor;
            inverseTotalFactor /= factor;
         }

         if (pHeight < minimumLayout.getPrintableHeight()) {
            double factor = minimumLayout.getPrintableHeight() / pHeight;
            inverseTotalFactor /= factor;
         }
      } else {
         LOGGER.warn("No default printer found, will use default layout.");
      }

      double paperToImageX = image.getWidth() / paper.getWidth();
      double paperToImageY = image.getHeight() / paper.getHeight();
      double imageMarginLeft = targetLayout.getLeftMargin() * inverseTotalFactor * paperToImageX;
      double imageMarginTop = targetLayout.getTopMargin() * inverseTotalFactor * paperToImageY;
      double imageMarginRight = targetLayout.getRightMargin() * inverseTotalFactor * paperToImageX;
      double imageMarginBottom = targetLayout.getBottomMargin() * inverseTotalFactor * paperToImageY;
      double imageContentWidth = image.getWidth() - imageMarginLeft - imageMarginRight;
      double imageContentHeight = image.getHeight() - imageMarginTop - imageMarginBottom;
      return new Rectangle2D(imageMarginLeft, imageMarginTop, imageContentWidth, imageContentHeight);
   }

   private void printImages(@NotNull PrinterJob job, @NotNull List<WritableImage> images) {
      PageLayout pageLayout = job.getJobSettings().getPageLayout();
      Paper paper = pageLayout.getPaper();
      double width = paper.getWidth();
      double height = paper.getHeight();
      double pWidth = pageLayout.getPrintableWidth();
      double pHeight = pageLayout.getPrintableHeight();
      LOGGER.info("Print images with height = {}, width = {}", height, width);
      AtomicInteger ctr = new AtomicInteger();
      PageLayout minimumLayout = this.calculateMinimumLayout(job.getPrinter());
      images.forEach(page -> {
         ImageView imageView = this.dependenciesFactory.createImageView(page);
         Rectangle2D viewport = this.calculateViewPortForCropping(pageLayout, page, minimumLayout);
         LOGGER.debug("Scaling {} with {}", ctr.getAndIncrement(), viewport);
         imageView.setViewport(viewport);
         imageView.setPreserveRatio(true);
         imageView.setFitWidth(pWidth);
         imageView.setFitHeight(pHeight);
         TextureCacheSnapshot textureCacheSnapshot = null;

         try {
            textureCacheSnapshot = TextureCacheSnapshot.create();
         } catch (Exception e) {
            LOGGER.error("Could not create snapshot of texture cache, ending up in memory leakage...");
         }

         job.printPage(imageView);
         if (textureCacheSnapshot != null) {
            textureCacheSnapshot.restore();
         }
      });
   }

   void writeCurrentPageImage(BufferedImage currentPage, int pageNumber, Path sourceFile) {
      String imageExtension = "png";
      Path sourceDir = sourceFile.getParent();
      String sourceFilename = sourceFile.toFile().getName();
      int idxExtension = sourceFilename.lastIndexOf(".");
      String sourceFileBaseName = sourceFilename.substring(0, idxExtension);
      String imageFileName = String.format("%s_page_%d_image.%s", sourceFileBaseName, pageNumber, imageExtension);
      File imageFile = sourceDir.resolve(imageFileName).toFile();

      try {
         LOGGER.debug("Writing page {} image to file {}", pageNumber, imageFileName);
         ImageIO.write(currentPage, imageExtension, imageFile);
      } catch (IOException e) {
         LOGGER.error("Error writing temporary image file {}", imageFileName, e);
      }
   }

   private Either<ErrorResult, PrinterJob> createPrinterJob() {
      PrinterJob job = this.dependenciesFactory.createPrinterJob();
      if (job == null) {
         return Either.left(NO_DEFAULT_PRINTER_FOUND);
      }

      job.setPrinter(Printer.getDefaultPrinter());
      return Either.right(job);
   }

   static class NewInstanceFactory {
      PrinterJob createPrinterJob() {
         return PrinterJob.createPrinterJob();
      }

      PrinterJob createPrinterJob(Printer printer) {
         return PrinterJob.createPrinterJob(printer);
      }

      ImageView createImageView(Image image) {
         return new ImageView(image);
      }

      PDFRenderer createPdfRenderer(PDDocument document) {
         return new PDFRenderer(document);
      }
   }
}
