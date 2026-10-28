package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.oemimport;

import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonBase.ButtonType;
import com.bosch.ebike.diagnostic.base.ui.control.checkbox.BdCheckbox;
import com.bosch.ebike.diagnostic.base.ui.control.container.BdScrollPane;
import com.bosch.ebike.diagnostic.base.ui.control.filecell.BdFileCell;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIconView;
import com.bosch.ebike.diagnostic.base.ui.property.BdFileCellProperty;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.dragdrop.BdDragDrop;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.dragdrop.BdDragDrop.BdDragDropMode;
import java.io.File;
import javafx.collections.FXCollections;
import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Tooltip;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.TextFlow;

public class ConfigurationImportView extends BdView<ConfigurationImportViewModel> {
   public static final String CONFIGURATION_IMPORT_VIEW = "configurationImportView";
   public static final String ICO_CLOSE = "icoClose";
   public static final String TXT_CONFIGURATION_IMPORT = "txtConfigurationImport";
   public static final String DRD_CONFIGURATION = "drdConfiguration";
   public static final String BTN_CANCEL = "btnCancel";
   public static final String BTN_ACCEPT = "btnAccept";
   public static final String ICO_WARNING = "icoWarning";
   public static final String TXT_QUESTION = "txtQuestion";
   public static final String CHB_QUESTION = "chbQuestion";
   public static final String START_BUTTON_WRAPPER = "startButtonWrapper";
   public static final String FAILED_FILES_CONTAINER = "failedFilesContainer";
   public static final String TXT_FAILED_FILES = "txtFailedFiles";
   public static final String BTN_START = "btnStart";
   public static final String BTN_ABORT = "btnAbort";
   public static final String BTN_COMPLETE = "btnComplete";
   public static final String POPUP_CONTAINER = "popupContainer";
   public static final String DRAG_DROP_CONTENT = "dragDropContent";
   public static final String FILES_CONTAINER = "filesContainer";
   Tooltip startButtonDisabledTooltip = new Tooltip();
   @FXML
   private AnchorPane configurationImportView;
   @FXML
   private BdIconView icoClose;
   @FXML
   private BdText txtConfigurationImport;
   @FXML
   private BdDragDrop drdConfiguration;
   @FXML
   private BdButton btnCancel;
   @FXML
   private HBox startButtonWrapper;
   @FXML
   private HBox failedFilesContainer;
   @FXML
   private BdText txtFailedFiles;
   @FXML
   private BdButton btnStart;
   @FXML
   private BdButton btnAbort;
   @FXML
   private BdButton btnComplete;
   @FXML
   private VBox dragDropContent;
   @FXML
   private BdScrollPane filesContainer;
   private ObservableList<BdFileCell> droppedFileCells = FXCollections.observableArrayList();

   @Override
   protected void doInitialize() {
      this.drdConfiguration.dragDropModeProperty().setValue(BdDragDropMode.IMPORT);
      this.drdConfiguration.fileList().addListener((ListChangeListener<File>)c -> this.viewModel.getContainerFiles().setAll(c.getList()));
      this.filesContainer.managedProperty().bind(this.filesContainer.visibleProperty());
      this.drdConfiguration.managedProperty().bind(this.drdConfiguration.visibleProperty());
      this.filesContainer.visibleProperty().setValue(false);
      this.dragDropContent.prefWidthProperty().bind(this.filesContainer.widthProperty().add(-122));
      this.viewModel.containerFilesProperty().addListener((ListChangeListener<BdFileCellProperty>)cellProperties -> {
         this.droppedFileCells.clear();
         this.droppedFileCells.addAll(cellProperties.getList().stream().map(this.viewModel.getCellFactory()::call).toList());
         this.dragDropContent.getChildren().clear();
         this.dragDropContent.getChildren().setAll(this.droppedFileCells);
      });
      this.createQuestionPopupView();
      this.initLayout();
      this.initActions();
      this.initText();
   }

   private void createQuestionPopupView() {
      BdIconView warningIcon = new BdIconView(BdIcon.ALERT_WARNING_FILLED);
      warningIcon.getStyleClass().setAll("bd-font-size--70");
      warningIcon.setId("icoWarning");
      VBox warningIconContainer = new VBox(warningIcon);
      warningIconContainer.setAlignment(Pos.CENTER);
      VBox.setMargin(warningIcon, new Insets(10.0));
      BdText questionText = new BdText();
      questionText.getStyleClass().add("bd-font-size--16");
      questionText.setId("txtQuestion");
      questionText.textProperty().bind(this.viewModel.questionTextProperty());
      TextFlow questionTextContainer = new TextFlow(questionText);
      VBox.setMargin(questionTextContainer, new Insets(0.0, 0.0, 20.0, 0.0));
      BdCheckbox checkBox = new BdCheckbox();
      checkBox.setId("chbQuestion");
      checkBox.labelTextProperty().bind(this.viewModel.questionCheckboxTextProperty());
      this.viewModel.keepAnswerPopupProperty().bind(checkBox.selectedProperty());
      VBox.setMargin(checkBox, new Insets(0.0, 0.0, 20.0, 0.0));
      BdButton popupCancelButton = new BdButton();
      popupCancelButton.setId("btnCancel");
      popupCancelButton.typeProperty().setValue(ButtonType.SECONDARY);
      popupCancelButton.setMinWidth(200.0);
      popupCancelButton.labelTextProperty().bind(this.viewModel.cancelButtonProperty());
      AnchorPane.setLeftAnchor(popupCancelButton, 0.0);
      popupCancelButton.setOnMouseClicked(e -> this.viewModel.onCancelPopupClicked());
      BdButton popupAcceptButton = new BdButton();
      popupAcceptButton.setId("btnAccept");
      popupAcceptButton.typeProperty().setValue(ButtonType.PRIMARY);
      popupAcceptButton.setMinWidth(200.0);
      popupAcceptButton.labelTextProperty().bind(this.viewModel.acceptButtonProperty());
      AnchorPane.setRightAnchor(popupAcceptButton, 0.0);
      popupAcceptButton.setOnMouseClicked(e -> this.viewModel.onAcceptPopupClicked());
      AnchorPane buttonContainer = new AnchorPane(popupCancelButton, popupAcceptButton);
      buttonContainer.prefWidthProperty().bind(questionTextContainer.widthProperty());
      VBox questionContainer = new VBox(warningIconContainer, questionTextContainer, checkBox, buttonContainer);
      questionContainer.maxHeightProperty().bind(this.configurationImportView.heightProperty().divide(2));
      questionContainer.maxWidthProperty().bind(this.configurationImportView.widthProperty().divide(1.5));
      questionContainer.setAlignment(Pos.CENTER_LEFT);
      questionContainer.getStyleClass().add("bd-bg--white");
      questionContainer.setPadding(new Insets(15.0, 10.0, 15.0, 10.0));
      DropShadow questionContainerShadow = new DropShadow();
      questionContainerShadow.setOffsetX(3.0);
      questionContainerShadow.setOffsetY(3.0);
      questionContainerShadow.setColor(Color.GRAY);
      questionContainer.setEffect(questionContainerShadow);
      StackPane popupContainer = new StackPane(questionContainer);
      popupContainer.setId("popupContainer");
      AnchorPane.setTopAnchor(popupContainer, 0.0);
      AnchorPane.setLeftAnchor(popupContainer, 0.0);
      AnchorPane.setRightAnchor(popupContainer, 0.0);
      AnchorPane.setBottomAnchor(popupContainer, 0.0);
      popupContainer.setStyle("-fx-background-color: rgba(0, 0, 0, .1)");
      popupContainer.alignmentProperty().setValue(Pos.CENTER);
      popupContainer.managedProperty().bind(popupContainer.visibleProperty());
      popupContainer.visibleProperty().bind(this.viewModel.popupVisibilityProperty());
      this.configurationImportView.getChildren().add(popupContainer);
   }

   private void initLayout() {
      this.filesContainer.managedProperty().bind(this.filesContainer.visibleProperty());
      this.drdConfiguration.managedProperty().bind(this.drdConfiguration.visibleProperty());
      this.filesContainer.visibleProperty().bind(this.viewModel.filesContainerVisibility());
      this.drdConfiguration.visibleProperty().bind(this.viewModel.dragDropVisibility());
      this.btnComplete.managedProperty().bind(this.btnComplete.visibleProperty());
      this.btnCancel.managedProperty().bind(this.btnCancel.visibleProperty());
      this.btnAbort.managedProperty().bind(this.btnAbort.visibleProperty());
      this.startButtonWrapper.managedProperty().bind(this.startButtonWrapper.visibleProperty());
      this.btnComplete.visibleProperty().bind(this.viewModel.completeButtonVisibility());
      this.btnCancel.visibleProperty().bind(this.viewModel.cancelButtonVisibility());
      this.btnAbort.visibleProperty().bind(this.viewModel.abortButtonVisibility());
      this.startButtonWrapper.visibleProperty().bind(this.viewModel.startButtonVisibility());
      this.failedFilesContainer.visibleProperty().bind(this.viewModel.failedFilesLabelVisibility());
      this.btnStart.disableProperty().bind(this.viewModel.startButtonEnabledProperty().not());
      this.initStartButtonTooltip(this.btnStart.disabledProperty().getValue());
      this.btnStart.disabledProperty().addListener((observable, oldValue, newValue) -> this.initStartButtonTooltip(newValue));
   }

   private void initStartButtonTooltip(Boolean newValue) {
      if (Boolean.TRUE.equals(newValue)) {
         Tooltip.install(this.startButtonWrapper, this.startButtonDisabledTooltip);
      } else {
         Tooltip.uninstall(this.startButtonWrapper, this.startButtonDisabledTooltip);
      }
   }

   private void initActions() {
      this.btnStart.setOnMouseClicked(e -> {
         if (this.viewModel.startButtonAction().get() != null) {
            this.viewModel.startButtonAction().get().execute();
         }
      });
      this.btnCancel.setOnMouseClicked(e -> this.performCancelOperation());
      this.btnAbort.setOnMouseClicked(e -> this.performCancelOperation());
      this.icoClose.setOnMouseClicked(e -> this.performCancelOperation());
      this.btnComplete.setOnMouseClicked(e -> {
         if (this.viewModel.completeButtonAction().get() != null) {
            this.viewModel.completeButtonAction().get().execute();
         }
      });
   }

   private void performCancelOperation() {
      if (this.viewModel.cancelButtonAction().get() != null) {
         this.viewModel.cancelButtonAction().get().execute();
      }
   }

   private void initText() {
      this.txtConfigurationImport.textProperty().bind(this.viewModel.titleTextProperty());
      this.btnCancel.labelTextProperty().bind(this.viewModel.cancelButtonProperty());
      this.btnStart.labelTextProperty().bind(this.viewModel.startButtonProperty());
      this.btnAbort.labelTextProperty().bind(this.viewModel.cancelButtonProperty());
      this.btnComplete.labelTextProperty().bind(this.viewModel.finishButtonProperty());
      this.startButtonDisabledTooltip.textProperty().bind(this.viewModel.startButtonDisabledHintProperty());
      this.txtFailedFiles.textProperty().bind(this.viewModel.failedFilesLabelTextProperty());
   }
}
