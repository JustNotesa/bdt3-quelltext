package com.bosch.ebike.diagnostic.bdp.ui.common.control.problem.common;

import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.webview.BdWebView;
import javafx.fxml.FXML;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class ProblemDiagnosticDetailView extends BdView<ProblemDiagnosticDetailViewModel> {
   @FXML
   VBox panMain;
   @FXML
   HBox panWide;
   @FXML
   VBox panLeft;
   @FXML
   VBox panRight;
   @FXML
   VBox panDescription;
   @FXML
   BdText txtLabelDescription;
   @FXML
   BdWebView descriptionWebView;
   @FXML
   VBox panDetails;
   @FXML
   BdLabel txtLabelOccurenceCount;
   @FXML
   BdText txtOccurenceCount;
   @FXML
   BdLabel txtLabelLastOccurence;
   @FXML
   BdText txtLastOccurence;
   @FXML
   BdText txtLabelMeasures;
   @FXML
   BdWebView measuresWebView;
   @FXML
   VBox panCannotDelete;
   @FXML
   BdText txtCannotDeleteIssue;

   @Override
   protected void doInitialize() {
      this.txtLabelDescription.textProperty().bind(this.viewModel.descriptionLabelProperty());
      this.descriptionWebView.styleSheetProperty().set(this.getClass().getResource("ProblemDiagnosticMeasures.css").toString());
      ListenerHandle.createReadableFor(this.viewModel.descriptionProperty(), this.descriptionWebView::loadContent).readAndSubscribe();
      this.descriptionWebView.setMouseTransparent(true);
      this.panDetails.visibleProperty().bind(this.viewModel.detailsVisibleProperty());
      this.panDetails.managedProperty().bind(this.panDetails.visibleProperty());
      this.txtLabelOccurenceCount.textProperty().bind(this.viewModel.occurenceCountLabelProperty());
      this.txtOccurenceCount.textProperty().bind(this.viewModel.occurenceCountProperty());
      this.txtLabelLastOccurence.textProperty().bind(this.viewModel.lastOccurrenceLabelProperty());
      this.txtLastOccurence.textProperty().bind(this.viewModel.lastOccurenceProperty());
      this.txtLastOccurence.visibleProperty().bind(this.viewModel.lastOccurrenceVisibleProperty());
      this.txtLastOccurence.managedProperty().bind(this.viewModel.lastOccurrenceVisibleProperty());
      this.txtLabelLastOccurence.visibleProperty().bind(this.viewModel.lastOccurrenceVisibleProperty());
      this.txtLabelLastOccurence.managedProperty().bind(this.viewModel.lastOccurrenceVisibleProperty());
      this.txtLabelMeasures.textProperty().bind(this.viewModel.measuresLabelProperty());
      this.measuresWebView.styleSheetProperty().set(this.getClass().getResource("ProblemDiagnosticMeasures.css").toString());
      ListenerHandle.createReadableFor(this.viewModel.measuresProperty(), this.measuresWebView::loadContent).readAndSubscribe();
      this.measuresWebView.setMouseTransparent(true);
      this.txtCannotDeleteIssue.textProperty().bind(this.viewModel.cannotDeleteHintLabelProperty());
      this.panCannotDelete.visibleProperty().bind(this.viewModel.isAllowedToDeleteProperty().not());
      this.panCannotDelete.managedProperty().bind(this.panCannotDelete.visibleProperty());
      ListenerHandle.<Number>createReadableFor(this.panMain.widthProperty(), width -> {
         if (910.0 < width.doubleValue()) {
            if (!this.panWide.getChildren().contains(this.panRight)) {
               this.panWide.getChildren().add(this.panRight);
            }
         } else if (!this.panLeft.getChildren().contains(this.panRight)) {
            this.panLeft.getChildren().add(this.panRight);
         }
      }).readAndSubscribe();
   }
}
