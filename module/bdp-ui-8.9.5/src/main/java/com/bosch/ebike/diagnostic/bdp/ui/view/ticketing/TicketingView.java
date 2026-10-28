package com.bosch.ebike.diagnostic.bdp.ui.view.ticketing;

import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import com.bosch.ebike.diagnostic.base.ui.control.link.BdLink;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.BdControlPropertyBinder;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.control.Separator;
import javafx.scene.layout.HBox;

public class TicketingView extends BdView<TicketingViewModel> {
   public static final String TICKETING_VIEW = "ticketingView";
   public static final String TXT_HEADING = "txtHeading";
   public static final String LNK_SERVICE_CASE_STATE = "lnkServiceCaseState";
   public static final String LNK_CREATE_NEW_SERVICE_CASE = "lnkCreateNewServiceCase";
   public static final String LNK_EDIT_SERVICE_CASE = "lnkEditServiceCase";
   public static final String LNK_START_TEAM_VIEWER = "lnkStartTeamViewer";
   public static final String BTN_CREATE_SERVICE_CASE = "btnCreateServiceCase";
   public static final String BTN_EDIT_SERVICE_CASE = "btnEditServiceCase";
   public static final String BTN_CLOSE = "btnClose";
   @FXML
   private BdLabel txtHeading;
   @FXML
   private BdLink lnkServiceCaseState;
   @FXML
   private BdButton btnCreateServiceCase;
   @FXML
   private BdButton btnEditServiceCase;
   @FXML
   private BdLink lnkStartTeamViewer;
   @FXML
   private BdButton btnClose;
   @FXML
   private Separator separator;
   @FXML
   private HBox panTeamViewer;

   @Override
   protected void doInitialize() {
      this.bindControls();
      this.setupLayout();
      this.bindActions();
      this.bindVisibility();
   }

   private void bindControls() {
      this.txtHeading.textProperty().bind(this.viewModel.headingText());
      BdControlPropertyBinder.bind(this.lnkServiceCaseState, this.viewModel.serviceCaseStateLinkProperty());
      this.viewModel.createServiceCaseButtonProperty().assign(this.btnCreateServiceCase);
      this.viewModel.editServiceCaseButtonProperty().assign(this.btnEditServiceCase);
      BdControlPropertyBinder.bind(this.lnkStartTeamViewer, this.viewModel.startTeamViewerLinkProperty());
      this.viewModel.closeButtonProperty().assign(this.btnClose);
   }

   void setupLayout() {
      ListenerHandle.<Insets>createReadableFor(
            this.btnCreateServiceCase.paddingProperty(),
            padding -> this.btnCreateServiceCase.setPadding(new Insets(padding.getTop(), 0.0, padding.getBottom(), 0.0))
         )
         .readAndSubscribe();
      ListenerHandle.<Insets>createReadableFor(
            this.btnEditServiceCase.paddingProperty(),
            padding -> this.btnEditServiceCase.setPadding(new Insets(padding.getTop(), 0.0, padding.getBottom(), 0.0))
         )
         .readAndSubscribe();
      this.lnkServiceCaseState.minHeightProperty().bind(this.btnCreateServiceCase.heightProperty());
      this.lnkStartTeamViewer.minHeightProperty().bind(this.btnEditServiceCase.heightProperty());
   }

   private void bindActions() {
      this.lnkServiceCaseState.setOnAction(event -> this.viewModel.serviceCaseStateAction().run());
      this.lnkStartTeamViewer.setOnAction(event -> this.viewModel.startTeamViewerAction().run());
   }

   private void bindVisibility() {
      this.separator.visibleProperty().bind(this.lnkStartTeamViewer.visibleProperty());
      this.separator.managedProperty().bind(this.separator.visibleProperty());
      this.panTeamViewer.visibleProperty().bind(this.lnkStartTeamViewer.visibleProperty());
      this.panTeamViewer.managedProperty().bind(this.panTeamViewer.visibleProperty());
   }
}
