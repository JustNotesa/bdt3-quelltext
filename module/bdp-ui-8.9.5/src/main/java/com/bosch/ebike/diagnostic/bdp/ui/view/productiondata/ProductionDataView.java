package com.bosch.ebike.diagnostic.bdp.ui.view.productiondata;

import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import com.bosch.ebike.diagnostic.base.ui.control.filecell.BdFileCell;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIconView;
import com.bosch.ebike.diagnostic.base.ui.util.FancyTextHelper;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.BdControlPropertyBinder;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.dragdrop.BdDragDrop;
import com.google.inject.Inject;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import javafx.application.HostServices;
import javafx.collections.ListChangeListener;
import javafx.fxml.FXML;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.TextFlow;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ProductionDataView extends BdView<ProductionDataViewModel> {
   private static final Logger LOGGER = LoggerFactory.getLogger(ProductionDataView.class);
   public static final String PRODUCTION_DATA_VIEW = "productionDataView";
   public static final String TOOLBAR_CONTAINER = "toolbarContainer";
   public static final String TXT_TOOLBAR_TITLE = "txtToolbarTitle";
   public static final String ICO_CLOSE = "icoClose";
   public static final String DRD_CONTAINER = "drdContainer";
   public static final String FILES_CONTAINER = "filesContainer";
   public static final String SUCCESS_CONTAINER = "successContainer";
   public static final String TXT_SUCCESS = "txtSuccess";
   public static final String TXF_FINAL_MESSAGE = "txfFinalMessage";
   public static final String FAILED_CONTAINER = "failedContainer";
   public static final String TXT_ERROR = "txtError";
   public static final String BTN_CANCEL = "btnCancel";
   public static final String BTN_ACCEPT = "btnAccept";
   public static final String BTN_ABORT = "btnAbort";
   @FXML
   private HBox successContainer;
   @FXML
   private BdIconView icoClose;
   @FXML
   private HBox failedContainer;
   @FXML
   private BdText txtToolbarTitle;
   @FXML
   private BdDragDrop drdContainer;
   @FXML
   private VBox filesContainer;
   @FXML
   private AnchorPane filesPane;
   @FXML
   private BdButton btnCancel;
   @FXML
   private BdButton btnAccept;
   @FXML
   private BdButton btnOk;
   @FXML
   private BdButton btnAbort;
   @FXML
   private BdText txtError;
   @FXML
   private BdText txtSuccess;
   @FXML
   private TextFlow txfFinalMessage;
   @Inject
   private HostServices hostServices;

   public void setUpHostServices(HostServices hostServices) {
      this.hostServices = hostServices;
   }

   @Override
   protected void doInitialize() {
      this.drdContainer.managedProperty().bind(this.drdContainer.visibleProperty());
      this.filesPane.managedProperty().bind(this.filesPane.visibleProperty());
      this.drdContainer.visibleProperty().bind(this.viewModel.dragDropVisibility());
      this.filesPane.visibleProperty().bind(this.viewModel.filesPaneVisibility());
      this.successContainer.managedProperty().bind(this.successContainer.visibleProperty());
      this.failedContainer.managedProperty().bind(this.failedContainer.visibleProperty());
      this.successContainer.visibleProperty().bind(this.viewModel.successProperty());
      this.failedContainer.visibleProperty().bind(this.viewModel.failedProperty());
      this.txtToolbarTitle.textProperty().bind(this.viewModel.titleText());
      this.txtError.textProperty().bind(this.viewModel.errorText());
      this.txtSuccess.textProperty().bind(this.viewModel.successText());
      this.initButtons();
      this.bindFilesLogic();
      this.initFinalMessage();
   }

   private void bindFilesLogic() {
      this.drdContainer.fileList().addListener((ListChangeListener<File>) c -> {
         c.getList().removeIf(value -> !this.viewModel.isCsvFile(value));
         this.drdContainer.updateDragDropChildren();
         this.viewModel.fileList().setAll(c.getList());
      });
      this.viewModel.finishedUploadProgressBinding().addListener((observable, oldValue, newValue) -> {
         this.filesContainer.getChildren().clear();
         if (Boolean.TRUE.equals(newValue)) {
            final List<File> files = this.viewModel.fileList();
            if (!files.isEmpty()) {
               for (final File file : files) {
                  try {
                     BdFileCell toInsert = new BdFileCell() {
                        @Override
                        public void onDeleteIconClicked() {
                           files.remove(file);
                        }

                        @Override
                        public void onRetryIconClicked() {
                           ProductionDataView.this.viewModel.retryManualUpload(file);
                        }

                        @Override
                        public void onCancelIconClicked() {
                           ProductionDataView.this.viewModel.cancelManualUpload(file);
                        }
                     };
                     BdControlPropertyBinder.bind(toInsert, this.viewModel.fileCellPropertyProperty(file));
                     this.filesContainer.getChildren().add(toInsert);
                  } catch (IOException e) {
                     LOGGER.error("Cannot create BdFileCell for file {}", file);
                  }
               }
            }
         }
      });
   }

   private void initButtons() {
      this.btnAccept.managedProperty().bind(this.btnAccept.visibleProperty());
      this.btnCancel.managedProperty().bind(this.btnCancel.visibleProperty());
      this.btnAbort.managedProperty().bind(this.btnAbort.visibleProperty());
      this.btnOk.managedProperty().bind(this.btnOk.visibleProperty());
      this.btnAccept.labelTextProperty().bind(this.viewModel.acceptButtonText());
      this.btnAccept.visibleProperty().bind(this.viewModel.dragDropVisibility());
      this.btnAccept.disableProperty().bind(this.viewModel.acceptButtonDisabled());
      this.btnAccept.setOnMouseClicked(e -> this.viewModel.onButtonAcceptClicked());
      this.btnCancel.labelTextProperty().bind(this.viewModel.cancelButtonText());
      this.btnCancel.visibleProperty().bind(this.viewModel.dragDropVisibility());
      this.btnCancel.setOnAction(e -> this.viewModel.onCancelClicked());
      this.btnOk.setOnMouseClicked(e -> {
         if (this.viewModel.successProperty().get()) {
            this.viewModel.onCancelClicked();
         } else {
            this.viewModel.onButtonAbortClicked();
         }
      });
      this.icoClose.onMouseClickedProperty().setValue(e -> this.viewModel.onCancelClicked());
      this.btnAbort.labelTextProperty().bind(this.viewModel.abortButtonText());
      this.btnAbort
         .visibleProperty()
         .bind(this.viewModel.filesPaneVisibility().and(this.viewModel.successProperty().or(this.viewModel.failedProperty()).not()));
      this.btnAbort.setOnMouseClicked(e -> this.viewModel.onButtonAbortClicked());
      this.btnAbort.setIcon(BdIcon.CLOSE);
      this.btnOk.labelTextProperty().bind(this.viewModel.okayButtonText());
      this.btnOk.visibleProperty().bind(this.viewModel.successProperty().or(this.viewModel.failedProperty()));
   }

   private void initFinalMessage() {
      List<BdText> finalText = FancyTextHelper.createLinkedBundle(
         Arrays.asList(this.viewModel.finalMessageFirst(), this.viewModel.finalMessageSecond(), this.viewModel.finalMessageThird()),
         Arrays.asList(this.viewModel.finalMessageLogClickable(), this.viewModel.finalMessagePathClickable()),
         Arrays.asList(1, 3),
         Arrays.asList(
            event -> this.hostServices.showDocument(this.viewModel.getLogLocation().getAbsolutePath()),
            event -> this.hostServices.showDocument(this.viewModel.getLogLocation().getParentFile().getAbsolutePath())
         ),
         " "
      );
      this.txfFinalMessage.getChildren().addAll(finalText);
      this.txfFinalMessage.visibleProperty().bind(this.viewModel.finalMessageVisibility());
   }
}
