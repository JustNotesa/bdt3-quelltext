package com.bosch.ebike.diagnostic.bdp.ui.view.containerimport.active;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.browser.ConfigurationBrowserViewTexts;
import com.bosch.ebike.diagnostic.bdp.ui.view.containerimport.ContainerImportManager;
import com.bosch.ebike.diagnostic.bdp.ui.view.containerimport.integration.ContainerImportViewModelFacade;
import com.bosch.ebike.diagnostic.bdp.ui.view.containerimport.model.ImportContainer;
import com.bosch.ebike.diagnostic.common.common.file.ZipFileHelper;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;
import javax.inject.Inject;
import javax.inject.Named;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ContainerImportActiveViewModel implements BdViewModel {
   private static final Logger LOGGER = LoggerFactory.getLogger(ContainerImportActiveViewModel.class);
   private final ContainerImportManager containerImportManager;
   private final BdPropertiesFactory propertiesFactory;
   private final UIExecutor uiExecutor;
   private ContainerImportActiveViewTexts textProperties;
   private ConfigurationBrowserViewTexts configBrowserTextProperties;
   private BooleanProperty operationResultIconVisibility = new SimpleBooleanProperty();
   private BooleanProperty operationResultTextVisibility = new SimpleBooleanProperty();
   private BooleanProperty closeButtonVisibility = new SimpleBooleanProperty();
   private BooleanProperty closeButtonSuccessVisibility = new SimpleBooleanProperty();
   private BooleanProperty abortButtonVisibility = new SimpleBooleanProperty();
   private BooleanProperty downloadingTaskFinished = new SimpleBooleanProperty();
   private StringProperty operationResultIconStyleClass = new SimpleStringProperty();
   private StringProperty operationResultIconColorStyleClass = new SimpleStringProperty();
   private ObjectProperty<StringBinding> operationResultText = new SimpleObjectProperty<>();
   private StringProperty operationResultTextColorStyleClass = new SimpleStringProperty();
   private ObservableList<ImportContainer> containerImportList = FXCollections.observableList(new ArrayList<>());
   private Set<ImportContainer> importStarted = new HashSet<>();
   private ObjectProperty<ContainerImportActiveViewModel.ContainerImportActiveViewStates> uiState = new SimpleObjectProperty<>(
      ContainerImportActiveViewModel.ContainerImportActiveViewStates.NOT_STARTED
   );
   private ContainerImportViewModelFacade containerImportViewModel;

   @Inject
   public ContainerImportActiveViewModel(
      @Named("ContainerImportManager") ContainerImportManager containerImportManager, BdPropertiesFactory propertiesFactory, UIExecutor uiExecutor
   ) {
      this.containerImportManager = containerImportManager;
      this.propertiesFactory = propertiesFactory;
      this.uiExecutor = uiExecutor;
   }

   @Override
   public void init() {
      this.textProperties = this.propertiesFactory.createTextProperties(ContainerImportActiveViewTexts.class);
      this.configBrowserTextProperties = this.propertiesFactory.createTextProperties(ConfigurationBrowserViewTexts.class);
      this.bindVisibilityProperties();
      this.registerUiStateChangeEvents();
      this.registerContainerImportListChangeEvents();
   }

   public ContainerImportActiveViewTexts getTextProperties() {
      return this.textProperties;
   }

   private void bindVisibilityProperties() {
      this.operationResultIconVisibility
         .bind(
            this.uiState
               .isEqualTo(ContainerImportActiveViewModel.ContainerImportActiveViewStates.SUCCESS)
               .or(this.uiState.isEqualTo(ContainerImportActiveViewModel.ContainerImportActiveViewStates.FAILED))
         );
      this.operationResultTextVisibility
         .bind(
            this.uiState
               .isEqualTo(ContainerImportActiveViewModel.ContainerImportActiveViewStates.SUCCESS)
               .or(this.uiState.isEqualTo(ContainerImportActiveViewModel.ContainerImportActiveViewStates.FAILED))
         );
      this.closeButtonVisibility.bind(this.uiState.isEqualTo(ContainerImportActiveViewModel.ContainerImportActiveViewStates.FAILED));
      this.closeButtonSuccessVisibility.bind(this.uiState.isEqualTo(ContainerImportActiveViewModel.ContainerImportActiveViewStates.SUCCESS));
      this.abortButtonVisibility.bind(this.uiState.isEqualTo(ContainerImportActiveViewModel.ContainerImportActiveViewStates.RUNNING));
   }

   private void registerUiStateChangeEvents() {
      this.uiState.addListener((observable, oldValue, newValue) -> {
         LOGGER.debug("UI state switched from '{}' -> '{}'", oldValue, newValue);
         this.operationResultIconStyleClass.set(newValue.iconStyleClass);
         this.operationResultIconColorStyleClass.set(newValue.iconColorStyleClass);
         this.operationResultText.set(this.getText(newValue));
         this.operationResultTextColorStyleClass.set(newValue.textColorStyleClass);
      });
   }

   private StringBinding getText(ContainerImportActiveViewModel.ContainerImportActiveViewStates value) {
      switch (value) {
         case SUCCESS:
            return this.textProperties.operationSuccess();
         case FAILED:
            if (this.containerImportList.stream().anyMatch(container -> ContainerImportManager.bdpVersionToLow == container.getErrorOccurred())) {
               return this.textProperties.incompatibleBdpVersion();
            } else {
               if (this.containerImportList.stream().anyMatch(container -> ZipFileHelper.TooManyZipFileEntries == container.getErrorOccurred())) {
                  return this.configBrowserTextProperties.containerContainsTooManyConfigurationsForImport();
               }

               return this.textProperties.operationFailure();
            }
         default:
            return null;
      }
   }

   private void registerContainerImportListChangeEvents() {
      this.containerImportList.addListener((ListChangeListener<ImportContainer>)change -> {
         while (change.next()) {
            change.getRemoved().forEach(this::onContainerRemoved);
            change.getAddedSubList().forEach(this::onContainerAdded);
         }
      });
   }

   private void onContainerRemoved(ImportContainer container) {
      LOGGER.debug("Removed '{}'", container);
      this.updateUiState();
      this.containerImportManager.cancelContainerDownload(container);
   }

   private void onContainerAdded(ImportContainer container) {
      LOGGER.debug("Added '{}'", container);
      container.downloadFinishedProperty().addListener((observable, oldValue, newValue) -> {
         LOGGER.debug("Download finished property updated for '{}'.", container);
         this.updateUiState();
      });
      container.importFinishedProperty().addListener((observable, oldValue, newValue) -> {
         LOGGER.debug("Import finished property updated for '{}'.", container);
         this.updateUiState();
      });
   }

   public synchronized void updateUiState() {
      if (this.isImportingTaskFinished()) {
         ContainerImportActiveViewModel.ContainerImportActiveViewStates newState;
         if (this.containerImportList.isEmpty()) {
            newState = ContainerImportActiveViewModel.ContainerImportActiveViewStates.ABORT;
            this.containerImportViewModel.switchToSourceChooseMode();
         } else {
            newState = this.didImportFailureOccur()
               ? ContainerImportActiveViewModel.ContainerImportActiveViewStates.FAILED
               : ContainerImportActiveViewModel.ContainerImportActiveViewStates.SUCCESS;
         }

         this.uiExecutor.execute(() -> this.uiState.set(newState));
      } else if (this.isDownloadingTaskFinished()) {
         HashSet<ImportContainer> toImport = this.containerImportList.stream().filter(it -> !it.isCancelled()).collect(Collectors.toCollection(HashSet::new));
         toImport.removeAll(this.importStarted);
         this.importStarted.addAll(toImport);
         this.containerImportManager.importContainers(toImport);
      }
   }

   private boolean isImportingTaskFinished() {
      return this.containerImportList.stream().allMatch(element -> element.importFinishedProperty().get());
   }

   private boolean isDownloadingTaskFinished() {
      boolean taskFinished = this.containerImportList.stream().allMatch(element -> element.downloadFinishedProperty().get());
      this.downloadingTaskFinished.set(taskFinished);
      return taskFinished;
   }

   private boolean didImportFailureOccur() {
      return this.containerImportList.stream().anyMatch(container -> container.getErrorOccurred() != null);
   }

   public BooleanProperty operationResultIconVisibilityProperty() {
      return this.operationResultIconVisibility;
   }

   public BooleanProperty operationResultTextVisibilityProperty() {
      return this.operationResultTextVisibility;
   }

   public BooleanProperty closeButtonVisibilityProperty() {
      return this.closeButtonVisibility;
   }

   public BooleanProperty closeButtonSuccessVisibilityProperty() {
      return this.closeButtonSuccessVisibility;
   }

   public BooleanProperty abortButtonVisibilityProperty() {
      return this.abortButtonVisibility;
   }

   public BooleanProperty downloadingTaskFinishedProperty() {
      return this.downloadingTaskFinished;
   }

   public StringProperty operationResultIconStyleClassProperty() {
      return this.operationResultIconStyleClass;
   }

   public StringProperty operationResultIconColorStyleClassProperty() {
      return this.operationResultIconColorStyleClass;
   }

   public ObjectProperty<StringBinding> operationResultTextProperty() {
      return this.operationResultText;
   }

   public StringProperty operationResultTextColorStyleClassProperty() {
      return this.operationResultTextColorStyleClass;
   }

   public ObservableList<ImportContainer> getContainerImportList() {
      return this.containerImportList;
   }

   public void updateUiStateToRunning() {
      this.uiState.set(ContainerImportActiveViewModel.ContainerImportActiveViewStates.RUNNING);
   }

   public void resetUiState() {
      this.uiState.set(ContainerImportActiveViewModel.ContainerImportActiveViewStates.NOT_STARTED);
   }

   public void onCloseButtonClicked() {
      this.containerImportViewModel.onCloseActionTriggered();
      this.containerImportManager.onCloseActionTriggered();
   }

   public void injectContainerImportViewModel(ContainerImportViewModelFacade containerImportViewModel) {
      this.containerImportViewModel = containerImportViewModel;
   }

   private enum ContainerImportActiveViewStates {
      NOT_STARTED,
      RUNNING,
      SUCCESS(BdIcon.ALERT_SUCCESS_FILLED.getStyleClass(), "bd-fill--ok", "operation-result-text--success"),
      FAILED(BdIcon.ALERT_ERROR_FILLED.getStyleClass(), "bd-fill--error", "operation-result-text--failure"),
      ABORT;

      private String iconStyleClass;
      private String iconColorStyleClass;
      private String textColorStyleClass;

      ContainerImportActiveViewStates() {
      }

      ContainerImportActiveViewStates(String iconStyleClass, String iconColorStyleClass, String textColorStyleClass) {
         this.iconStyleClass = iconStyleClass;
         this.iconColorStyleClass = iconColorStyleClass;
         this.textColorStyleClass = textColorStyleClass;
      }
   }
}
