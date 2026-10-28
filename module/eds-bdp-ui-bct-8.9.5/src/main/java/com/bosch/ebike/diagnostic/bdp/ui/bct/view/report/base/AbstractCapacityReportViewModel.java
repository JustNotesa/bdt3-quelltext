package com.bosch.ebike.diagnostic.bdp.ui.bct.view.report.base;

import com.bosch.ebike.diagnostic.base.domain.framework.util.FileTools;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonProperty;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonBase.ButtonType;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.style.BdBackgroundType;
import com.bosch.ebike.diagnostic.base.ui.system.CustomFileChooser;
import com.bosch.ebike.diagnostic.base.ui.system.FileChooserFactory;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.PostalInformationReportData;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.ReportUserInputFormData;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.PdfPrinter;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.InjectTexts;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModuleViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.ModuleId;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.domain.bct.api.status.BctOperationStatus;
import com.google.inject.Inject;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;
import javafx.beans.binding.BooleanBinding;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.ReadOnlyObjectProperty;
import javafx.beans.property.ReadOnlyStringProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.stage.Window;
import javafx.stage.FileChooser.ExtensionFilter;
import kotlin.Unit;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public abstract class AbstractCapacityReportViewModel<M extends AbstractCapacityReportModel<?>> extends BdModuleViewModel {
   protected final M model;
   private static final Logger LOGGER = LoggerFactory.getLogger(AbstractCapacityReportViewModel.class);
   public static final String DATE_FORMAT = "yyyyMMdd";
   @InjectTexts
   protected CapacityReportTexts capacityReportTexts;
   private Runnable printAction = () -> {};
   private Runnable saveAction = () -> {};
   private Supplier<ReportUserInputFormData[]> getUserInputMethod;
   private final List<Runnable> onLoadActions = new ArrayList<>();
   private final List<Runnable> onUnloadActions = new ArrayList<>();
   private final BdButtonProperty printButtonProperty = new BdButtonProperty();
   private final BdButtonProperty saveButtonProperty = new BdButtonProperty();
   private final StringProperty jsonReport = new SimpleStringProperty();
   private final ObjectProperty<FileChooserFactory> fileChooserFactoryObjectProperty = new SimpleObjectProperty<>();
   @Inject
   private PdfPrinter pdfPrinter;
   @Inject
   private Settings settings;

   @Inject
   protected AbstractCapacityReportViewModel(Bus bus, UIExecutor uiExecutor, M model) {
      super(bus, uiExecutor, ModuleId.REPORTS_BCT);
      this.model = model;
   }

   @Override
   public void init() {
      super.init();
      this.initFileChooserProperty();
      this.initActionBarButtons();
   }

   @Override
   public void load() {
      super.load();
      this.onLoadActions.forEach(Runnable::run);
      this.model.startSubscriptions();
      this.getRecreateReportChangeProperty().addListener((obs, oldVal, newVal) -> this.recreateReportJson());
      this.recreateReportJson();
   }

   @Override
   public void unload() {
      super.unload();
      this.onUnloadActions.forEach(Runnable::run);
      this.model.stopSubscriptions();
   }

   public void addOnLoadAction(Runnable action) {
      this.onLoadActions.add(action);
   }

   public void addOnUnloadAction(Runnable action) {
      this.onUnloadActions.add(action);
   }

   void initActionBarButtons() {
      this.configurePrintButton();
      this.configureSaveButton();
   }

   private void initFileChooserProperty() {
      FileChooserFactory fileChooserFactory = FileChooserFactory.createFactory(false);
      fileChooserFactory.setExtensionFilters(List.of(new ExtensionFilter("PDF files (*.pdf)", "*.pdf")));
      this.fileChooserFactoryObjectProperty.setValue(fileChooserFactory);
   }

   private void configureSaveButton() {
      this.configureButton(this.saveButtonProperty, BdIcon.SAVE, () -> this.saveAction, this.capacityReportTexts.saveReport());
   }

   private void configurePrintButton() {
      this.configureButton(this.printButtonProperty, BdIcon.PRINT, () -> this.printAction, this.capacityReportTexts.printReport());
   }

   private void configureButton(BdButtonProperty buttonProperty, BdIcon icon, Supplier<Runnable> actionSupplier, StringBinding label) {
      buttonProperty.setType(ButtonType.TERTIARY);
      buttonProperty.setBackgroundType(BdBackgroundType.SECONDARY);
      buttonProperty.setIcon(icon);
      buttonProperty.setOnAction(event -> {
         if (actionSupplier.get() != null) {
            actionSupplier.get().run();
         }
      });
      buttonProperty.labelTextProperty().bind(label);
   }

   protected abstract String createReportJson();

   private void recreateReportJson() {
      BctOperationStatus bctStatus = this.getBctOperationStatusProperty().get();
      List<BctOperationStatus> statusForReportDisplay = List.of(
         BctOperationStatus.MEASUREMENT_INTERRUPTED, BctOperationStatus.MEASUREMENT_FINISHED, BctOperationStatus.MEASUREMENT_ERROR
      );
      if (bctStatus != null && statusForReportDisplay.contains(bctStatus)) {
         String reportJson = this.createReportJson();
         if (reportJson != null) {
            this.storeReportJsonIfDebugEnabled(reportJson);
         }

         this.jsonReport.set(reportJson);
      } else {
         this.jsonReport.set(null);
      }
   }

   public CompletableFuture<Either<ErrorResult, Unit>> printReport(Window diagnosticReportWindow, Path filePath) {
      this.recreateReportJson();
      return this.pdfPrinter.printPdf(diagnosticReportWindow, filePath, this.jsonReport.get());
   }

   public CompletableFuture<Either<ErrorResult, Unit>> saveReport(File fileToSave) throws IOException {
      if (fileToSave != null) {
         this.settings.put(Setting.LastPathReportDocument, fileToSave.getParentFile().getAbsolutePath());
         this.recreateReportJson();
         Path filePath = fileToSave.toPath();
         String json = this.jsonReport.get();
         return this.pdfPrinter.renderPdf(filePath, json).thenApply(Either::discard);
      } else {
         return CompletableFuture.completedFuture(Either.right(Unit.INSTANCE));
      }
   }

   private void storeReportJsonIfDebugEnabled(String report) {
      if (report != null && this.settings.get(Setting.DebugSaveJsonToDisk)) {
         try {
            Path file = Files.createTempFile("bct-report", ".json");
            Files.write(file, report.getBytes());
            LOGGER.info("Wrote bct report json file: {}", file);
         } catch (Exception e) {
            LOGGER.warn("Error saving bct report json file", e);
         }
      }
   }

   public CustomFileChooser getFileChooser() {
      CustomFileChooser saveFileChooser = this.fileChooserFactoryProperty().get().getFileChooserInstance();
      File initialDir = this.getFileDirectory();
      if (initialDir != null) {
         saveFileChooser.setInitialDirectory(initialDir);
      }

      saveFileChooser.setInitialFileName(this.createFileName());
      return saveFileChooser;
   }

   private String createFileName() {
      DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyyMMdd");
      String date = LocalDateTime.now().format(dateFormatter);
      String batterySerialNumber = this.model.getBatterySerialNumber();
      String batterySerialNumberString = batterySerialNumber != null ? "_" + batterySerialNumber : "";
      return date + "_" + this.getDefaultFileName() + batterySerialNumberString;
   }

   protected File getFileDirectory() {
      return FileTools.getLastPathOrElseDocuments(this.model.getBus(), this.settings.get(Setting.LastPathReportDocument));
   }

   protected abstract String getDefaultFileName();

   protected void updatePostalInformationWithUserInput(PostalInformationReportData postalData, ReportUserInputFormData userInput) {
      postalData.setName(userInput.getName());
      postalData.setStreet(userInput.getStreet());
      postalData.setPostalcodeCity(userInput.getCity());
      postalData.setPhoneNumber(userInput.getTelephone());
      postalData.setEmail(userInput.getEmail());
      postalData.setWebsite(userInput.getWebsite());
      postalData.setCustomerNumber(userInput.getCustomerNumber());
   }

   public BdButtonProperty getPrintButtonProperty() {
      return this.printButtonProperty;
   }

   public BdButtonProperty getSaveButtonProperty() {
      return this.saveButtonProperty;
   }

   public void setPrintAction(Runnable action) {
      this.printAction = action;
   }

   public void setSaveAction(Runnable action) {
      this.saveAction = action;
   }

   public ReadOnlyObjectProperty<BctOperationStatus> getBctOperationStatusProperty() {
      return this.model.getBctOperationStatusProperty();
   }

   public BooleanProperty getRecreateReportChangeProperty() {
      return this.model.getRecreateReportChangeProperty();
   }

   public ReadOnlyStringProperty jsonReportProperty() {
      return this.jsonReport;
   }

   void setGetUserInputMethod(Supplier<ReportUserInputFormData[]> action) {
      this.getUserInputMethod = action;
   }

   protected ReportUserInputFormData[] getUserInput() {
      return this.getUserInputMethod != null && this.getUserInputMethod.get() != null ? this.getUserInputMethod.get() : new ReportUserInputFormData[0];
   }

   ObjectProperty<FileChooserFactory> fileChooserFactoryProperty() {
      return this.fileChooserFactoryObjectProperty;
   }

   public StringBinding getReportGenerationProgressHeader() {
      return this.capacityReportTexts.reportGenerationProgressHeader();
   }

   public StringBinding getGenerateReportProgressHeader() {
      return this.capacityReportTexts.reportGenerationProgressHeader();
   }

   public BooleanBinding isCapacityReportDataPresent() {
      return this.jsonReportProperty().isNotNull();
   }
}
