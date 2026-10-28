package com.bosch.ebike.diagnostic.bdp.ui.view.containerimport.active;

import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import com.bosch.ebike.diagnostic.base.ui.control.filecell.BdFileCellWithExtraLabel;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIconView;
import com.bosch.ebike.diagnostic.bdp.ui.view.containerimport.model.ImportContainer;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import javafx.application.Platform;
import javafx.beans.binding.StringBinding;
import javafx.collections.ListChangeListener;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.layout.VBox;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ContainerImportActiveView extends BdView<ContainerImportActiveViewModel> {
   private static final Logger LOGGER = LoggerFactory.getLogger(ContainerImportActiveView.class);
   public static final String CONTAINER_IMPORT_ACTIVE_VIEW = "containerImportActiveView";
   public static final String ICO_OPERATION_RESULT = "icoOperationResult";
   public static final String TXT_OPERATION_RESULT = "txtOperationResult";
   public static final String ACTIVE_IMPORT_PANE = "activeImportPane";
   public static final String BTN_CLOSE = "btnClose";
   public static final String BTN_CLOSE_SUCCESS = "btnCloseSuccess";
   public static final String BTN_ABORT = "btnAbort";
   public static final String BUSINESS_OBJECT_UI_NODE_MAP = "businessObjectUiNodeMap";
   @FXML
   private BdIconView icoOperationResult;
   @FXML
   private BdText txtOperationResult;
   @FXML
   private VBox activeImportPane;
   @FXML
   private BdButton btnClose;
   @FXML
   private BdButton btnCloseSuccess;
   @FXML
   private BdButton btnAbort;
   private Map<ImportContainer, BdFileCellWithExtraLabel> businessObjectUiNodeMap = new HashMap<>();

   @Override
   protected void doInitialize() {
      this.bindOperationResultNodes();
      this.bindActiveImportPane();
      this.bindButtons();
   }

   private void bindActiveImportPane() {
      this.synchronizeListContent();
      this.registerForListUpdates();
   }

   private void synchronizeListContent() {
      this.activeImportPane.getChildren().clear();
      this.activeImportPane.setPadding(new Insets(30.0, 20.0, 10.0, 20.0));
      this.businessObjectUiNodeMap.clear();
      this.viewModel.getContainerImportList().forEach(this::addContainer);
   }

   private void addContainer(ImportContainer container) {
      try {
         BdFileCellWithExtraLabel node = this.createAndBindNode(container);
         this.activeImportPane.getChildren().add(node);
         this.businessObjectUiNodeMap.put(container, node);
      } catch (IOException ex) {
         LOGGER.error("Failed to create UI node for '{}'", container, ex);
      }
   }

   private BdFileCellWithExtraLabel createAndBindNode(ImportContainer container) throws IOException {
      BdFileCellWithExtraLabel node = this.createNode(container);
      this.bindNode(node, container);
      return node;
   }

   private BdFileCellWithExtraLabel createNode(final ImportContainer container) throws IOException {
      return new BdFileCellWithExtraLabel(container.getName(), container.getBrandName()) {
         @Override
         public void onDeleteIconClicked() {
            ContainerImportActiveView.this.viewModel.getContainerImportList().remove(container);
         }
      };
   }

   private void bindNode(BdFileCellWithExtraLabel node, ImportContainer container) {
      node.lowerTextVisibilityProperty().bind(container.importFinishedProperty().and(container.errorOccurredProperty().isNull()));
      node.actionableIconVisibility()
         .bind(node.progressProperty().lessThan(1).and(node.errorOccurredProperty().not()).and(container.downloadFinishedProperty().not()));
      node.errorOccurredProperty().bind(container.errorOccurredProperty().isNotNull());
      container.progressProperty()
         .addListener((observable, oldValue, newValue) -> Platform.runLater(() -> node.progressProperty().set(container.progressProperty().get())));
   }

   private void registerForListUpdates() {
      this.viewModel.getContainerImportList().addListener((ListChangeListener<ImportContainer>)change -> {
         while (change.next()) {
            change.getRemoved().forEach(this::removeElement);
            change.getAddedSubList().forEach(this::addContainer);
         }
      });
   }

   private void removeElement(ImportContainer container) {
      BdFileCellWithExtraLabel node = this.businessObjectUiNodeMap.get(container);
      this.activeImportPane.getChildren().remove(node);
      this.businessObjectUiNodeMap.remove(container);
   }

   private void bindOperationResultNodes() {
      this.viewModel
         .operationResultIconStyleClassProperty()
         .addListener((observable, oldValue, newValue) -> this.refreshStyleClass(this.icoOperationResult, oldValue, newValue));
      this.viewModel
         .operationResultIconColorStyleClassProperty()
         .addListener((observable, oldValue, newValue) -> this.refreshStyleClass(this.icoOperationResult, oldValue, newValue));
      this.viewModel.operationResultTextProperty().addListener((observable, oldValue, newValue) -> this.refreshTextBinding(newValue));
      this.viewModel
         .operationResultTextColorStyleClassProperty()
         .addListener((observable, oldValue, newValue) -> this.refreshStyleClass(this.txtOperationResult, oldValue, newValue));
      this.icoOperationResult.visibleProperty().bind(this.viewModel.operationResultIconVisibilityProperty());
      this.txtOperationResult.visibleProperty().bind(this.viewModel.operationResultTextVisibilityProperty());
   }

   private void refreshStyleClass(Node node, String oldValue, String newValue) {
      if (oldValue != null) {
         node.getStyleClass().remove(oldValue);
      }

      if (newValue != null) {
         node.getStyleClass().add(newValue);
      }
   }

   private void refreshTextBinding(StringBinding newValue) {
      if (newValue != null) {
         this.txtOperationResult.textProperty().unbind();
         this.txtOperationResult.textProperty().bind(newValue);
      }
   }

   private void bindButtons() {
      this.bindButtonProperties();
      this.registerButtonActions();
   }

   private void bindButtonProperties() {
      this.btnClose.visibleProperty().bind(this.viewModel.closeButtonVisibilityProperty());
      this.btnCloseSuccess.visibleProperty().bind(this.viewModel.closeButtonSuccessVisibilityProperty());
      this.btnAbort.visibleProperty().bind(this.viewModel.abortButtonVisibilityProperty());
      this.btnClose.managedProperty().bind(this.viewModel.closeButtonVisibilityProperty());
      this.btnCloseSuccess.managedProperty().bind(this.viewModel.closeButtonSuccessVisibilityProperty());
      this.btnAbort.managedProperty().bind(this.viewModel.abortButtonVisibilityProperty());
      this.btnAbort.disableProperty().bind(this.viewModel.downloadingTaskFinishedProperty());
      this.btnClose.labelTextProperty().bind(this.viewModel.getTextProperties().closeButton());
      this.btnCloseSuccess.labelTextProperty().bind(this.viewModel.getTextProperties().closeButtonSuccess());
      this.btnAbort.labelTextProperty().bind(this.viewModel.getTextProperties().abortButton());
   }

   private void registerButtonActions() {
      this.btnClose.setOnAction(e -> {
         LOGGER.info("Click on close button detected.");
         this.viewModel.onCloseButtonClicked();
      });
      this.btnAbort.setOnAction(e -> {
         LOGGER.info("Click on abort button detected.");
         this.viewModel.onCloseButtonClicked();
      });
      this.btnCloseSuccess.setOnAction(e -> {
         LOGGER.info("Click on close button (success case) detected.");
         this.viewModel.onCloseButtonClicked();
      });
   }
}
