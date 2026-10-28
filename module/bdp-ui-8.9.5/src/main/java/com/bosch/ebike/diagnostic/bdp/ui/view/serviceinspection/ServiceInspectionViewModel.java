package com.bosch.ebike.diagnostic.bdp.ui.view.serviceinspection;

import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonProperty;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.listener.ReadableChangeListenerHandle;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.PdfPrinter;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModuleViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.ModuleId;
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.generator.ServiceInspectionReportGenerator;
import com.bosch.ebike.diagnostic.bdp.ui.view.servicechecklist.InspectionAction;
import com.bosch.ebike.diagnostic.bdp.ui.view.servicechecklist.InspectionCategoryModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.servicechecklist.InspectionListModelHelper;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ExceptionThrown;
import com.bosch.ebike.diagnostic.common.common.concurrent.Task;
import com.bosch.ebike.diagnostic.common.common.concurrent.TaskFactory;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.data.serviceinspection.InspectionCategory;
import com.bosch.ebike.diagnostic.data.serviceinspection.ServiceAction;
import com.bosch.ebike.diagnostic.data.serviceinspection.ServiceActionResult;
import com.bosch.ebike.diagnostic.data.serviceinspection.ServiceInspectionResult;
import com.bosch.ebike.diagnostic.feature.serviceinspection.data.BikeIdentifier;
import com.google.inject.Inject;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.text.MessageFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;
import javafx.beans.InvalidationListener;
import javafx.beans.binding.BooleanExpression;
import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.beans.property.ReadOnlyObjectProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.beans.value.ChangeListener;
import javafx.stage.Window;
import kotlin.Pair;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ServiceInspectionViewModel extends BdModuleViewModel {
   private static final Logger LOGGER = LoggerFactory.getLogger(ServiceInspectionViewModel.class);
   private static final String DATE_FORMAT = "yyyyMMdd";
   private final ServiceInspectionViewTexts textProperties;
   private final BdButtonProperty printButtonProperty = new BdButtonProperty();
   private final BdButtonProperty saveButtonProperty = new BdButtonProperty();
   private final BdButtonProperty resetButtonProperty = new BdButtonProperty();
   protected final SimpleObjectProperty<Map<InspectionCategoryModel, Map<ServiceAction, InspectionAction>>> categoryActionsList = new SimpleObjectProperty<>();
   private final StringProperty noteProperty = new SimpleStringProperty();
   private final InvalidationListener resultChangeListener;
   private final SimpleBooleanProperty readOnlyMode = new SimpleBooleanProperty(false);
   private Task<Void> updateTask = null;
   final ChangeListener<String> noteChangeListener = (obs, oldValue, newValue) -> this.onNotePropertyChanged();
   private BikeIdentifier currentBikeId;
   private boolean isLoaded = false;
   private ReadableChangeListenerHandle<ServiceInspectionResult> serviceInspectionResultChangeListenerHandle;
   private ReadableChangeListenerHandle<BikeInspectionCategories> bikeInspectionCategoriesListenerHandle;
   @Inject
   private InspectionListModelHelper inspectionListModelHelper;
   @Inject
   private ServiceInspectionReportGenerator inspectionReportGenerator;
   @Inject
   private TaskFactory taskFactory;
   @Inject
   private PdfPrinter pdfPrinter;
   @Inject
   private ServiceInspectionModel model;
   @Inject
   private BdPopupProvider bdPopupProvider;

   @Inject
   public ServiceInspectionViewModel(Bus bus, UIExecutor uiExecutor, BdPropertiesFactory propertiesFactory) {
      super(bus, uiExecutor, ModuleId.SERVICE_INSPECTION);
      this.textProperties = propertiesFactory.createTextProperties(ServiceInspectionViewTexts.class);
      this.resultChangeListener = obs -> this.updateInspectionResult(this.getInspectionResult());
      ChangeListener<Map<InspectionCategoryModel, Map<ServiceAction, InspectionAction>>> categoryActionsChangeListener = this.onCategoryActionsChanged();
      this.categoryActionsList.addListener(categoryActionsChangeListener);
   }

   @Override
   public void init() {
      super.init();
      this.initTextBindings();
      this.model.init();
      this.serviceInspectionResultChangeListenerHandle = ListenerHandle.createReadableFor(
         this.model.getServiceInspectionResult(), this::onInspectionResultChange
      );
      this.bikeInspectionCategoriesListenerHandle = ListenerHandle.createReadableFor(
         this.model.getBikeInspectionCategories(), this::onBikeInspectionCategoriesChange
      );
      this.resetButtonProperty.setOnAction(event -> this.showResetInspectionPopup());
      this.configureButtonEnablement();
   }

   private void configureButtonEnablement() {
      this.resetButtonProperty.disableProperty().bind(this.getHasCompletedResultsProperty().not());
      this.saveButtonProperty.disableProperty().bind(this.getHasCompletedResultsProperty().not());
      this.printButtonProperty.disableProperty().bind(this.getHasCompletedResultsProperty().not());
   }

   private void initTextBindings() {
      this.printButtonProperty.labelTextProperty().bind(this.textProperties.btnPrintServiceInspection());
      this.saveButtonProperty.labelTextProperty().bind(this.textProperties.btnSaveServiceInspection());
      this.resetButtonProperty.labelTextProperty().bind(this.textProperties.btnResetServiceInspection());
   }

   @Override
   public void load() {
      super.load();
      this.model.startSubscriptions();
      this.model.setMainUseCase();
      this.serviceInspectionResultChangeListenerHandle.readAndSubscribe();
      this.bikeInspectionCategoriesListenerHandle.readAndSubscribe();
      this.isLoaded = true;
   }

   @Override
   public void unload() {
      super.unload();
      this.serviceInspectionResultChangeListenerHandle.unsubscribe();
      this.bikeInspectionCategoriesListenerHandle.unsubscribe();
      this.model.stopSubscriptions();
      this.isLoaded = false;
   }

   public ReadOnlyObjectProperty<Map<InspectionCategoryModel, Map<ServiceAction, InspectionAction>>> categoryActionsListProperty() {
      return this.categoryActionsList;
   }

   public ReadOnlyBooleanProperty readOnlyModeProperty() {
      return this.readOnlyMode;
   }

   public BdButtonProperty getPrintButtonProperty() {
      return this.printButtonProperty;
   }

   public BdButtonProperty getSaveButtonProperty() {
      return this.saveButtonProperty;
   }

   public BdButtonProperty getResetButtonProperty() {
      return this.resetButtonProperty;
   }

   public StringProperty noteProperty() {
      return this.noteProperty;
   }

   public CompletableFuture<Either<ErrorResult, Unit>> printInspection(Window owner, String note) {
      String json = this.inspectionReportGenerator.createPdfReport(note, this.categoryActionsList.get());
      LOGGER.info("Print inspection called.");

      Path tmpFile;
      try {
         tmpFile = Files.createTempFile("eBike Inspection_print_", ".pdf");
      } catch (IOException e) {
         LOGGER.error("Error creating temp file", e);
         return CompletableFuture.completedFuture(Either.left(new ExceptionThrown(e)));
      }

      return this.pdfPrinter.printPdf(owner, tmpFile, json);
   }

   public CompletableFuture<Either<ErrorResult, Unit>> saveInspection(Path savePath, String note) {
      String json = this.inspectionReportGenerator.createPdfReport(note, this.categoryActionsList.get());
      return this.pdfPrinter.renderPdf(savePath, json).thenApply(Either::discard);
   }

   void onInspectionResultChange(ServiceInspectionResult serviceInspectionResult) {
      if (serviceInspectionResult == null) {
         if (!Objects.isNull(this.categoryActionsList.get())) {
            this.categoryActionsList.get().clear();
            this.noteProperty.set("");
         }

         this.updateInspectionList(this.model.getConnectedComponents().get());
      }
   }

   private void onNotePropertyChanged() {
      if (this.updateTask != null && !this.updateTask.isDone()) {
         this.updateTask.cancel();
      }

      if (this.isLoaded) {
         this.updateTask = this.taskFactory
            .create("delayedUpdate")
            .background(() -> this.updateInspectionResult(this.getInspectionResult()))
            .onCancel(() -> LOGGER.debug("DelayedUpdate_Cancelled"))
            .executeWithDelay(1000L);
      }
   }

   private void onBikeInspectionCategoriesChange(BikeInspectionCategories bikeInspectionCategories) {
      if (bikeInspectionCategories != null) {
         if (this.currentBikeId != bikeInspectionCategories.getBikeIdentifier() && this.categoryActionsList.get() != null) {
            this.categoryActionsList.get().clear();
         }

         this.currentBikeId = bikeInspectionCategories.getBikeIdentifier();
         List<InspectionCategory> categories = bikeInspectionCategories.getInspectionCategories();
         this.updateInspectionList(categories);
      }
   }

   private synchronized void updateInspectionList(List<InspectionCategory> categories) {
      if (!Objects.isNull(this.categoryActionsList.get()) && !this.categoryActionsList.get().isEmpty()) {
         this.categoryActionsList.set(this.inspectionListModelHelper.updateInspectionList(categories, this.categoryActionsList.get()));
      } else {
         this.noteProperty.removeListener(this.noteChangeListener);
         ServiceInspectionResult serviceInspectionResult = this.model.getServiceInspectionResult().get();
         if (serviceInspectionResult != null) {
            this.categoryActionsList.set(this.inspectionListModelHelper.createListFromResult(serviceInspectionResult));
            this.noteProperty.set(serviceInspectionResult.getNote());
         } else {
            this.categoryActionsList.set(this.inspectionListModelHelper.createEmptyList(categories));
         }

         this.noteProperty.addListener(this.noteChangeListener);
      }
   }

   protected String getDefaultFileName() {
      DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyyMMdd");
      String dateString = LocalDateTime.now().format(dateFormatter);
      String bikeID = this.model.getOemBikeId();
      String reportName = this.textProperties.txtServiceTypeAnnualInspection().get();
      return MessageFormat.format("{0}_{1}_{2}", dateString, reportName, bikeID);
   }

   void updateInspectionResult(@NotNull ServiceInspectionResult inspectionResult) {
      LOGGER.debug("Updating Service Inspection Result");
      this.model.setInspectionResult(inspectionResult);
   }

   void showResetInspectionPopup() {
      this.bdPopupProvider.getResetServiceInspectionResultsPopup(isConfirmed -> {
         if (Boolean.TRUE.equals(isConfirmed)) {
            LOGGER.debug("Resetting the service inspection result");
            this.model.clearInspectionResult();
            this.bdPopupProvider.getResetServiceInspectionResultsSuccessPopup().show();
         }
      }).show();
   }

   @NotNull
   ServiceInspectionResult getInspectionResult() {
      ServiceInspectionResult result = new ServiceInspectionResult();
      LinkedHashMap<InspectionCategory, Map<ServiceAction, ServiceActionResult>> newMap = this.categoryActionsList
         .get()
         .entrySet()
         .stream()
         .map(entry -> new Pair<>(entry.getKey().getCategory(), this.mapCategoryActions(entry.getValue())))
         .collect(Collectors.toMap(Pair::getFirst, Pair::getSecond, (a1, a2) -> {
            a1.putAll(a2);
            return a1;
         }, LinkedHashMap::new));
      result.getInspections().putAll(newMap);
      result.setNote(this.noteProperty.getValueSafe());
      return result;
   }

   @NotNull
   private Map<ServiceAction, ServiceActionResult> mapCategoryActions(Map<ServiceAction, InspectionAction> categoryActions) {
      return categoryActions.entrySet()
         .stream()
         .map(actionEntry -> new Pair<>(actionEntry.getKey(), actionEntry.getValue().getResult()))
         .collect(Collectors.toMap(Pair::getFirst, Pair::getSecond, (a1, a2) -> a2, LinkedHashMap::new));
   }

   private ChangeListener<Map<InspectionCategoryModel, Map<ServiceAction, InspectionAction>>> onCategoryActionsChanged() {
      return (obs, oldValue, newValue) -> {
         this.removeResultsListeners(oldValue);
         this.addResultsListeners(newValue);
      };
   }

   private void addResultsListeners(Map<InspectionCategoryModel, Map<ServiceAction, InspectionAction>> categoryActions) {
      if (categoryActions != null) {
         categoryActions.values()
            .stream()
            .flatMap(it -> it.values().stream())
            .forEach(action -> action.resultProperty().addListener(this.resultChangeListener));
      }
   }

   private void removeResultsListeners(Map<InspectionCategoryModel, Map<ServiceAction, InspectionAction>> categoryActions) {
      if (categoryActions != null) {
         categoryActions.values()
            .stream()
            .flatMap(it -> it.values().stream())
            .forEach(action -> action.resultProperty().removeListener(this.resultChangeListener));
      }
   }

   public BooleanExpression getHasCompletedResultsProperty() {
      return this.model.getHasCompletedResults();
   }
}
