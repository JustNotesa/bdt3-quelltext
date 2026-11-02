package com.bosch.ebike.diagnostic.bdp.ui.view.report;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.UserProfileData;
import com.bosch.ebike.diagnostic.base.domain.framework.util.FileTools;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonProperty;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonBase.ButtonType;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.style.BdBackgroundType;
import com.bosch.ebike.diagnostic.base.ui.system.CustomFileChooser;
import com.bosch.ebike.diagnostic.base.ui.system.FileChooserFactory;
import com.bosch.ebike.diagnostic.bdp.ui.common.event.UserActionEventPublisher;
import com.bosch.ebike.diagnostic.bdp.ui.common.event.type.MenuItem;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.PostalInformationReportData;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.ReportUserInputFormData;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.BikeIdValidator;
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
import com.google.inject.Inject;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;
import javafx.beans.InvalidationListener;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.ReadOnlyStringProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.beans.value.ChangeListener;
import javafx.stage.Window;
import javafx.stage.FileChooser.ExtensionFilter;
import kotlin.Unit;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public abstract class AbstractReportViewModel<MODEL extends AbstractReportModel<?>> extends BdModuleViewModel {
   public static final String DATE_FORMAT = "yyyyMMdd";
   @Inject
   MODEL reportsModel;
   @Inject
   private UserActionEventPublisher eventPublisher;
   @Inject
   private PdfPrinter pdfPrinter;
   @Inject
   private Settings settings;
   @InjectTexts
   private ReportActionBarViewTexts reportActionBarViewTexts;
   private Runnable printAction;
   private Runnable saveAction;
   private Supplier<ReportUserInputFormData[]> getUserInputMethod;
   private final ChangeListener<UserProfileData> profileListener = (o, oldValue, newValue) -> this.recreateReportJson(new ReportUserInputFormData[0]);
   private final InvalidationListener reportDataListener = observable -> this.recreateReportJson(this.getUserInput());
   private final ChangeListener<Boolean> permissionListener = (o, ov, newValue) -> {
      if (Boolean.FALSE == newValue) {
         this.navigateToHomeScreen();
      }
   };
   private final Logger logger;
   private final UIExecutor uiExecutor;
   private final BdButtonProperty printButtonProperty = new BdButtonProperty();
   private final BdButtonProperty saveButtonProperty = new BdButtonProperty();
   private final List<Runnable> onLoadActions = new ArrayList<>();
   private final List<Runnable> onUnloadActions = new ArrayList<>();
   private final ObjectProperty<FileChooserFactory> fileChooserFactoryObjectProperty = new SimpleObjectProperty<>();
   private final StringProperty jsonReport = new SimpleStringProperty();

   public AbstractReportViewModel(Bus bus, UIExecutor uiExecutor) {
      super(bus, uiExecutor, ModuleId.REPORTS);
      this.logger = LoggerFactory.getLogger(this.getClass());
      this.uiExecutor = uiExecutor;
   }

   @Override
   public void init() {
      super.init();
      FileChooserFactory fileChooserFactory = FileChooserFactory.createFactory(false);
      fileChooserFactory.setExtensionFilters(List.of(new ExtensionFilter("PDF files (*.pdf)", "*.pdf")));
      this.fileChooserFactoryObjectProperty.setValue(fileChooserFactory);
      this.initActionBarButtons();
      this.getActionBarControl().setManagedAndVisible(true);
      this.getActionBarControl().setServiceIntervalManagedAndVisible(false);
   }

   @Override
   public void load() {
      super.load();
      this.onLoadActions.forEach(Runnable::run);
      this.reportsModel.startSubscriptions();
      this.reportsModel.getProfileProperty().addListener(this.profileListener);
      this.reportsModel.getReportData().addListener(this.reportDataListener);
      this.reportsModel.getHasReportPermission().addListener(this.permissionListener);
      this.recreateReportJson(this.getUserInput());
   }

   @Override
   public void unload() {
      super.unload();
      this.onUnloadActions.forEach(Runnable::run);
      this.deleteReportJson();
      this.reportsModel.getProfileProperty().removeListener(this.profileListener);
      this.reportsModel.getReportData().removeListener(this.reportDataListener);
      this.reportsModel.getHasReportPermission().removeListener(this.permissionListener);
      this.reportsModel.stopSubscriptions();
   }

   public void addOnLoadAction(Runnable action) {
      this.onLoadActions.add(action);
   }

   public void addOnUnloadAction(Runnable action) {
      this.onUnloadActions.add(action);
   }

   private void deleteReportJson() {
      this.jsonReport.set(null);
   }

   public CompletableFuture<Either<ErrorResult, Unit>> printReport(Window diagnosticReportWindow, Path filePath, ReportUserInputFormData[] userInput) {
      this.recreateReportJson(userInput);
      return this.pdfPrinter.printPdf(diagnosticReportWindow, filePath, this.jsonReport.get());
   }

   public CompletableFuture<Either<ErrorResult, Unit>> saveReport(File fileToSave, ReportUserInputFormData[] userInput) throws IOException {
      if (fileToSave != null) {
         this.settings.put(Setting.LastPathReportDocument, fileToSave.getParentFile().getAbsolutePath());
         this.recreateReportJson(userInput);
         Path filePath = fileToSave.toPath();
         String json = this.jsonReport.get();
         return this.pdfPrinter.renderPdf(filePath, json).thenApply(Either::discard);
      } else {
         return CompletableFuture.completedFuture(Either.right(Unit.INSTANCE));
      }
   }

   private void recreateReportJson(ReportUserInputFormData[] userInput) {
      String reportJson = this.createReportJson(userInput);
      if (reportJson != null) {
         this.storeReportJsonIfDebugEnabled(reportJson);
      }

      this.jsonReport.set(reportJson);
   }

   abstract String createReportJson(ReportUserInputFormData[] userInput);

   private void storeReportJsonIfDebugEnabled(String report) {
      if (report != null && this.settings.get(Setting.DebugSaveJsonToDisk)) {
         try {
            Path file = Files.createTempFile("report", ".json");
            Files.write(file, report.getBytes());
            this.logger.info("Wrote report json file: {}", file);
         } catch (Exception e) {
            this.logger.warn("Error saving report json file", e);
         }
      }
   }

   public CustomFileChooser getFileChooser() {
      CustomFileChooser saveFileChooser = this.fileChooserFactoryProperty().get().getFileChooserInstance();
      File initialDir = this.getFileDirectory();
      if (initialDir != null) {
         saveFileChooser.setInitialDirectory(initialDir);
      }

      saveFileChooser.setInitialFileName(this.getDefaultFileName());
      return saveFileChooser;
   }

   public File getFileDirectory() {
      return FileTools.getLastPathOrElseDocuments(this.getBus(), this.settings.get(Setting.LastPathReportDocument));
   }

   abstract String getDefaultFileName();

   void updatePostalInformationWithUserInput(PostalInformationReportData postalData, ReportUserInputFormData userInput) {
      postalData.setName(userInput.getName());
      postalData.setStreet(userInput.getStreet());
      postalData.setPostalcodeCity(userInput.getCity());
      postalData.setPhoneNumber(userInput.getTelephone());
      postalData.setEmail(userInput.getEmail());
      postalData.setWebsite(userInput.getWebsite());
      postalData.setCustomerNumber(userInput.getCustomerNumber());
   }

   String readAndCheckOemBikeId() {
      String oemBikeIdFromDp = this.reportsModel.readOemBikeId();
      return BikeIdValidator.validateBikeId(oemBikeIdFromDp) ? "_" + oemBikeIdFromDp : "";
   }

   void navigateToHomeScreen() {
      this.uiExecutor.execute(() -> this.eventPublisher.publishEvent(MenuItem.HOME));
   }

   void initActionBarButtons() {
      this.printButtonProperty.setType(ButtonType.TERTIARY);
      this.printButtonProperty.setBackgroundType(BdBackgroundType.SECONDARY);
      this.printButtonProperty.setIcon(BdIcon.PRINT);
      this.printButtonProperty.setOnAction(event -> {
         if (Objects.nonNull(this.printAction)) {
            this.printAction.run();
         }
      });
      this.printButtonProperty.labelTextProperty().bind(this.reportActionBarViewTexts.printReport());
      this.saveButtonProperty.setType(ButtonType.TERTIARY);
      this.saveButtonProperty.setBackgroundType(BdBackgroundType.SECONDARY);
      this.saveButtonProperty.setIcon(BdIcon.SAVE);
      this.saveButtonProperty.setOnAction(event -> {
         if (Objects.nonNull(this.saveAction)) {
            this.saveAction.run();
         }
      });
      this.saveButtonProperty.labelTextProperty().bind(this.reportActionBarViewTexts.saveReport());
   }

   public void setPrintAction(Runnable action) {
      this.printAction = action;
   }

   public Runnable getPrintAction() {
      return this.printAction;
   }

   public void setSaveAction(Runnable action) {
      this.saveAction = action;
   }

   public Runnable getSaveAction() {
      return this.saveAction;
   }

   public BdButtonProperty getPrintButtonProperty() {
      return this.printButtonProperty;
   }

   public BdButtonProperty getSaveButtonProperty() {
      return this.saveButtonProperty;
   }

   public ReadOnlyStringProperty jsonReportProperty() {
      return this.jsonReport;
   }

   void setGetUserInputMethod(Supplier<ReportUserInputFormData[]> action) {
      this.getUserInputMethod = action;
   }

   ReportUserInputFormData[] getUserInput() {
      return this.getUserInputMethod != null && this.getUserInputMethod.get() != null ? this.getUserInputMethod.get() : new ReportUserInputFormData[0];
   }

   ReportActionBarViewTexts getReportActionBarViewTexts() {
      return this.reportActionBarViewTexts;
   }

   ObjectProperty<FileChooserFactory> fileChooserFactoryProperty() {
      return this.fileChooserFactoryObjectProperty;
   }
}
