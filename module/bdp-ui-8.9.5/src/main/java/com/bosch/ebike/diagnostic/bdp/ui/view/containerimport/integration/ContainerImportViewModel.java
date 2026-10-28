package com.bosch.ebike.diagnostic.bdp.ui.view.containerimport.integration;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.bdp.ui.view.containerimport.active.ContainerImportActiveViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.containerimport.choose.ContainerSourceChooseViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.containerimport.model.ImportContainer;
import de.saxsys.mvvmfx.utils.commands.Action;
import de.saxsys.mvvmfx.utils.commands.Command;
import de.saxsys.mvvmfx.utils.commands.DelegateCommand;
import java.util.List;
import java.util.Optional;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import javax.inject.Inject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ContainerImportViewModel implements BdViewModel, ContainerImportViewModelFacade {
   private static final Logger LOGGER = LoggerFactory.getLogger(ContainerImportViewModel.class);
   public static final String CONTAINER_IMPORT_VIEW = "containerImportView";
   public static final String TXT_TITLE = "txtTitle";
   public static final String BTN_CLOSE = "btnClose";
   private ContainerImportActiveViewModel importActiveViewModel;
   private ContainerSourceChooseViewModel sourceChooseViewModel;
   private final BdPropertiesFactory propertiesFactory;
   private Optional<Command> closeCommand = Optional.empty();
   private ContainerImportViewTexts textProperties;
   private BooleanProperty sourceChooseViewVisibility = new SimpleBooleanProperty(true);
   private BooleanProperty activeViewVisibility = new SimpleBooleanProperty(false);
   private ObjectProperty<ContainerImportViewModel.UiState> uiState = new SimpleObjectProperty<>(ContainerImportViewModel.UiState.SOURCE_CHOOSE_VIEW_VISIBLE);

   @Inject
   public ContainerImportViewModel(BdPropertiesFactory propertiesFactory) {
      this.propertiesFactory = propertiesFactory;
   }

   public void setOnCloseAction(Action closeAction) {
      this.closeCommand = Optional.of(new DelegateCommand(() -> closeAction));
   }

   @Override
   public void init() {
      this.textProperties = this.propertiesFactory.createTextProperties(ContainerImportViewTexts.class);
      this.uiState.addListener((observable, oldValue, newValue) -> {
         if (newValue == ContainerImportViewModel.UiState.IMPORT_ACTIVE_VIEW_VISIBLE) {
            this.sourceChooseViewVisibility.set(false);
            this.activeViewVisibility.set(true);
         } else if (newValue == ContainerImportViewModel.UiState.SOURCE_CHOOSE_VIEW_VISIBLE) {
            this.sourceChooseViewVisibility.set(true);
            this.activeViewVisibility.set(false);
         }
      });
   }

   @Override
   public void load() {
      BdViewModel.super.load();
      this.importActiveViewModel.load();
      this.sourceChooseViewModel.load();
   }

   @Override
   public void unload() {
      this.sourceChooseViewModel.unload();
      this.importActiveViewModel.unload();
      BdViewModel.super.unload();
   }

   public ContainerImportViewTexts getTextProperties() {
      return this.textProperties;
   }

   public BooleanProperty sourceChooseViewVisibilityProperty() {
      return this.sourceChooseViewVisibility;
   }

   public BooleanProperty activeViewVisibilityProperty() {
      return this.activeViewVisibility;
   }

   @Override
   public void switchToImportActiveMode(List<ImportContainer> containers) {
      LOGGER.debug("Called: switchToImportActiveMode('{}')", containers);
      this.importActiveViewModel.getContainerImportList().setAll(containers);
      this.uiState.setValue(ContainerImportViewModel.UiState.IMPORT_ACTIVE_VIEW_VISIBLE);
      this.importActiveViewModel.updateUiStateToRunning();
      this.importActiveViewModel.updateUiState();
   }

   @Override
   public void switchToSourceChooseMode() {
      LOGGER.debug("Called: switchToSourceChooseMode()");
      this.importActiveViewModel.resetUiState();
      this.uiState.setValue(ContainerImportViewModel.UiState.SOURCE_CHOOSE_VIEW_VISIBLE);
      this.sourceChooseViewModel.dragDropClearProperty().set(true);
   }

   @Override
   public void onCloseActionTriggered() {
      this.importActiveViewModel.resetUiState();
      this.uiState.setValue(ContainerImportViewModel.UiState.SOURCE_CHOOSE_VIEW_VISIBLE);
      this.executeCloseAction();
   }

   public void executeCloseAction() {
      this.closeCommand.ifPresent(Command::execute);
   }

   public void setImportActiveViewModel(ContainerImportActiveViewModel importActiveViewModel) {
      this.importActiveViewModel = importActiveViewModel;
   }

   public void setSourceChooseViewModel(ContainerSourceChooseViewModel sourceChooseViewModel) {
      this.sourceChooseViewModel = sourceChooseViewModel;
   }

   private enum UiState {
      SOURCE_CHOOSE_VIEW_VISIBLE,
      IMPORT_ACTIVE_VIEW_VISIBLE;
   }
}
