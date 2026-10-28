package com.bosch.ebike.diagnostic.bdp.ui.view.productiondata;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.ManufacturingLog.Errors.LogfileParseError;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.ManufacturingLog.Errors.LogfileUploadError;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.ManufacturingLog.Methods.UploadLogEntriesWithProgressConsumer;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.control.filecell.BdFileCell.BdFileCellStatus;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.property.BdFileCellProperty;
import com.bosch.ebike.diagnostic.bdp.ui.view.productiondata.resources.ProductionDataText;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import de.saxsys.mvvmfx.utils.commands.Action;
import de.saxsys.mvvmfx.utils.commands.Command;
import de.saxsys.mvvmfx.utils.commands.DelegateCommand;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ListChangeListener;
import javafx.collections.MapChangeListener;
import javafx.collections.ObservableList;
import javafx.collections.ObservableMap;
import javax.inject.Inject;
import kotlin.Pair;
import kotlin.Unit;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ProductionDataViewModel implements BdViewModel {
   private static final String UNKNOWN_ERROR_OCCURRED = "Unknown error occurred";
   private static final String CONTENT_TYPE_TEXT_CSV = "text/csv";
   private static final String CONTENT_TYPE_APPLICATION_VND_MS_EXCEL = "application/vnd.ms-excel";
   private final BdPropertiesFactory propertiesFactory;
   private static final Logger LOGGER = LoggerFactory.getLogger(ProductionDataViewModel.class);
   private StringProperty acceptButtonText = new SimpleStringProperty();
   private StringProperty cancelButtonText = new SimpleStringProperty();
   private StringProperty abortButtonText = new SimpleStringProperty();
   private StringProperty okayButtonText = new SimpleStringProperty();
   private StringProperty titleText = new SimpleStringProperty();
   private StringProperty errorText = new SimpleStringProperty();
   private StringProperty successText = new SimpleStringProperty();
   private ObservableList<File> fileList = FXCollections.observableArrayList();
   private ObservableMap<String, DoubleProperty> fileUploadProgress = FXCollections.observableHashMap();
   private ObservableMap<String, BdFileCellProperty> fileCellProperties = FXCollections.observableHashMap();
   protected ObservableMap<String, CompletableFuture<Unit>> activeUploadingFilesMap = FXCollections.observableHashMap();
   private BooleanProperty finishedUploadProgressBinding = new SimpleBooleanProperty(false);
   private BooleanProperty dragDropVisibility = new SimpleBooleanProperty();
   private BooleanProperty filesPaneVisibility = new SimpleBooleanProperty();
   private BooleanProperty acceptButtonDisabled = new SimpleBooleanProperty();
   private BooleanProperty failedProperty = new SimpleBooleanProperty();
   private BooleanProperty successProperty = new SimpleBooleanProperty();
   private StringProperty finalMessageFirst = new SimpleStringProperty();
   private StringProperty finalMessageLogClickable = new SimpleStringProperty();
   private StringProperty finalMessageSecond = new SimpleStringProperty();
   private StringProperty finalMessagePathClickable = new SimpleStringProperty();
   private StringProperty finalMessageThird = new SimpleStringProperty();
   private BooleanProperty finalMessageVisibility = new SimpleBooleanProperty(false);
   private ProductionDataText textProperties;
   private Optional<Command> exitPopupAction = Optional.empty();
   private File logLocation;
   private Bus bus;
   private boolean hasFailureOccurredDuringThisUploadRun = false;

   @Inject
   public ProductionDataViewModel(Bus bus, BdPropertiesFactory propertiesFactory) {
      this.bus = bus;
      this.propertiesFactory = propertiesFactory;
   }

   @Override
   public void init() {
      this.dragDropVisibility.setValue(true);
      this.successProperty.setValue(false);
      this.failedProperty.setValue(false);
      this.acceptButtonDisabled.setValue(true);
      this.activeUploadingFilesMap.addListener((MapChangeListener<String, CompletableFuture<Unit>>) change -> {
         if (this.activeUploadingFilesMap.isEmpty()) {
            LOGGER.info("Uploading is done with success state: '{}'", !this.hasFailureOccurredDuringThisUploadRun);
            this.successProperty.set(!this.hasFailureOccurredDuringThisUploadRun);
            this.failedProperty.set(this.hasFailureOccurredDuringThisUploadRun);
         }
      });
      this.fileList.addListener((ListChangeListener<File>) change -> {
         this.finishedUploadProgressBinding.setValue(false);
         this.acceptButtonDisabled.setValue(true);
         if (!change.getList().isEmpty()) {
            for (File file : change.getList()) {
               BdFileCellProperty fileCellProperty = new BdFileCellProperty();
               fileCellProperty.actionableIconVisibility().bind(fileCellProperty.fileCellStateProperty().isNotEqualTo(BdFileCellStatus.COMPLETE));
               fileCellProperty.fileNameProperty().set(file.getName());
               this.fileCellProperties.put(file.getName(), fileCellProperty);
               this.fileUploadProgress.put(file.getName(), new SimpleDoubleProperty());
               fileCellProperty.progressProperty().bind(this.fileUploadProgress.get(file.getName()));
               fileCellProperty.fileCellStateProperty().set(BdFileCellStatus.ONGOING);
            }

            this.finishedUploadProgressBinding.setValue(true);
            this.acceptButtonDisabled.setValue(false);
         }
      });
      this.bindTextToProperties();
   }

   public BooleanProperty acceptButtonDisabled() {
      return this.acceptButtonDisabled;
   }

   public BooleanProperty finishedUploadProgressBinding() {
      return this.finishedUploadProgressBinding;
   }

   public BdFileCellProperty fileCellPropertyProperty(File file) {
      return this.fileCellProperties.get(file.getName());
   }

   public DoubleProperty fileProgressProperty(File file) {
      return this.fileUploadProgress.get(file.getName());
   }

   public StringProperty acceptButtonText() {
      return this.acceptButtonText;
   }

   public StringProperty cancelButtonText() {
      return this.cancelButtonText;
   }

   public StringProperty titleText() {
      return this.titleText;
   }

   public StringProperty errorText() {
      return this.errorText;
   }

   public StringProperty successText() {
      return this.successText;
   }

   public StringProperty abortButtonText() {
      return this.abortButtonText;
   }

   public StringProperty okayButtonText() {
      return this.okayButtonText;
   }

   public ObservableList<File> fileList() {
      return this.fileList;
   }

   public BooleanProperty dragDropVisibility() {
      return this.dragDropVisibility;
   }

   public BooleanProperty filesPaneVisibility() {
      return this.filesPaneVisibility;
   }

   public BooleanProperty successProperty() {
      return this.successProperty;
   }

   public BooleanProperty failedProperty() {
      return this.failedProperty;
   }

   public void onButtonAcceptClicked() {
      this.dragDropVisibility.setValue(false);
      this.filesPaneVisibility.setValue(true);
      this.fileList.stream().forEach(this::startUpload);
   }

   private synchronized void startUpload(File logFile) {
      if (this.activeUploadingFilesMap.get(logFile.getName()) == null) {
         this.fileCellProperties.get(logFile.getName()).fileCellStateProperty().set(BdFileCellStatus.ONGOING);
         Consumer<Double> progressConsumer = progress -> this.fileUploadProgress.get(logFile.getName()).setValue(progress);
         Pair<File, Consumer<Double>> pair = new Pair<>(logFile, progressConsumer);
         CompletableFuture<Unit> job = this.startFileUploadAsync(pair);
         LOGGER.debug("Add '{}' to list of files for current running upload session.", pair.getFirst().getName());
         this.activeUploadingFilesMap.put(logFile.getName(), job);
      } else {
         LOGGER.warn("File '{}' already queued in upload list.", logFile);
      }
   }

   private CompletableFuture<Unit> startFileUploadAsync(Pair<File, Consumer<Double>> pair) {
      return this.bus.rpcAsync(UploadLogEntriesWithProgressConsumer.INSTANCE, pair, result -> {
         this.handleResult(pair.getFirst(), result);
         LOGGER.debug("Remove '{}' from list of files of current running upload session.", pair.getFirst().getName());
         this.activeUploadingFilesMap.remove(pair.getFirst().getName());
      });
   }

   public void cancelManualUpload(File file) {
      CompletableFuture<Unit> job = this.activeUploadingFilesMap.remove(file.getName());
      if (null != job) {
         job.cancel(true);
         this.fileCellProperties.get(file.getName()).fileCellStateProperty().set(BdFileCellStatus.READY);
      }
   }

   public void retryManualUpload(File file) {
      this.startUpload(file);
   }

   private synchronized void handleResult(File logFile, Either<ErrorResult, Unit> result) {
      result.handle(
         error -> this.handleManualUploadErrorResult(logFile, error),
         it -> this.fileCellProperties.get(logFile.getName()).fileCellStateProperty().set(BdFileCellStatus.COMPLETE)
      );
   }

   private void handleManualUploadErrorResult(File logFile, ErrorResult error) {
      BdFileCellProperty cellProperty = this.fileCellProperties.get(logFile.getName());
      if (error.equals(LogfileUploadError.INSTANCE)) {
         cellProperty.stateTextProperty().setValue(this.textProperties.logfileUploadError().getValue());
      } else if (error.equals(LogfileParseError.INSTANCE)) {
         cellProperty.stateTextProperty().setValue(this.textProperties.logfileParseError().getValue());
      } else {
         String logMessage = "Unknown error occurred: " + logFile.getAbsolutePath();
         LOGGER.warn(logMessage);
         cellProperty.stateTextProperty().setValue("Unknown error occurred");
      }

      cellProperty.fileCellStateProperty().set(BdFileCellStatus.ERRONEOUS);
      this.hasFailureOccurredDuringThisUploadRun = true;
   }

   public void onCancelClicked() {
      this.exitPopupAction.ifPresent(Command::execute);
   }

   private void cancelAllUploads() {
      this.activeUploadingFilesMap.values().stream().forEach(job -> job.cancel(true));
      this.activeUploadingFilesMap.clear();
   }

   public void onButtonAbortClicked() {
      this.cancelAllUploads();
      this.resetProgress();
      this.resetUploadResultText();
      this.successProperty.set(false);
      this.failedProperty.set(false);
      this.hasFailureOccurredDuringThisUploadRun = false;
      this.dragDropVisibility.setValue(true);
      this.filesPaneVisibility.setValue(false);
   }

   private void resetUploadResultText() {
      this.fileList.stream().forEach(file -> {
         this.fileUploadProgress.get(file.getName()).setValue(0.0);
         this.fileCellProperties.get(file.getName()).stateTextProperty().setValue((String)null);
      });
   }

   private void resetProgress() {
      this.fileList.stream().forEach(file -> this.fileUploadProgress.get(file.getName()).setValue(0.0));
   }

   public void setExitAction(Action ac) {
      this.exitPopupAction = Optional.of(new DelegateCommand(() -> ac));
   }

   public StringProperty finalMessageFirst() {
      return this.finalMessageFirst;
   }

   public StringProperty finalMessageLogClickable() {
      return this.finalMessageLogClickable;
   }

   public StringProperty finalMessageSecond() {
      return this.finalMessageSecond;
   }

   public StringProperty finalMessagePathClickable() {
      return this.finalMessagePathClickable;
   }

   public StringProperty finalMessageThird() {
      return this.finalMessageThird;
   }

   public BooleanProperty finalMessageVisibility() {
      return this.finalMessageVisibility;
   }

   public File getLogLocation() {
      return this.logLocation;
   }

   public void setLogLocation(File logLocation) {
      this.logLocation = logLocation;
   }

   private void bindTextToProperties() {
      this.textProperties = this.propertiesFactory.createTextProperties(ProductionDataText.class);
      this.acceptButtonText.bind(this.textProperties.buttonAccept());
      this.cancelButtonText.bind(this.textProperties.buttonCancel());
      this.abortButtonText.bind(this.textProperties.buttonAbort());
      this.okayButtonText.bind(this.textProperties.buttonOkay());
      this.titleText.bind(this.textProperties.titleText());
      this.errorText.bind(this.textProperties.errorText());
      this.successText.bind(this.textProperties.successText());
      this.finalMessageFirst.bind(this.textProperties.finalMessageFirst());
      this.finalMessageSecond.bind(this.textProperties.finalMessageSecond());
      this.finalMessageThird.bind(this.textProperties.finalMessageThird());
   }

   protected boolean isCsvFile(File file) {
      boolean isCsvFile = false;

      try {
         String contentType = Files.probeContentType(file.toPath());
         isCsvFile = "text/csv".equals(contentType) || "application/vnd.ms-excel".equals(contentType);
      } catch (IOException e) {
         LOGGER.error("Failed to get content type of file {}: {}", file.getName(), e.getMessage());
      }

      return isCsvFile;
   }
}
