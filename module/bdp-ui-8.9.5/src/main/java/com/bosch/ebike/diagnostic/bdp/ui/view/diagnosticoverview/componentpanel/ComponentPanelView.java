package com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.componentpanel;

import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.base.BdStackPane;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIconView;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.problem.common.AbstractProblemViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.problem.common.ProblemView;
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider;
import com.bosch.ebike.diagnostic.bdp.ui.control.componenttile.ComponentTileViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.control.componenttile2.ComponentTile2View;
import com.bosch.ebike.diagnostic.bdp.ui.control.componenttile2.ComponentTile2ViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.details.ComponentDetailsView;
import com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.details.ComponentDetailsViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.details.conflict.ConflictView;
import com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.details.conflict.ConflictViewModel;
import de.saxsys.mvvmfx.FluentViewLoader;
import de.saxsys.mvvmfx.ViewTuple;
import javafx.beans.binding.StringBinding;
import javafx.css.PseudoClass;
import javafx.fxml.FXML;
import javafx.scene.Parent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javax.inject.Inject;

public class ComponentPanelView extends BdView<ComponentPanelViewModel> {
   public static final String COMPONENT_PANEL_VIEW = "componentPanelView";
   public static final String PAN_TILE_VIEW = "panTileView";
   public static final String TXT_DETAILS = "txtDetails";
   public static final String PAN_ID_CONFLICT = "panIdConflict";
   public static final String PAN_PROBLEM_VIEW = "panProblemView";
   public static final String PAN_DETAILS_VIEW = "panDetailsView";
   public static final String COMPONENT_DETAILS_VIEW_PANE = "componentDetailsViewPane";
   @FXML
   private VBox panComponentPanel;
   @FXML
   private VBox panTileView;
   @FXML
   private VBox panStateInfos;
   @FXML
   private BdText txtDetails;
   @FXML
   private VBox panIdConflict;
   @FXML
   private VBox panProblemView;
   @FXML
   private VBox panDetailsView;
   @FXML
   private VBox panProblemBleView;
   @FXML
   private BdStackPane componentDetailsViewPane;
   @FXML
   private BdLabel txtProblemBleText;
   @Inject
   private BdFluentViewLoader viewLoader;
   @Inject
   private BdPopupProvider popupProvider;
   @Inject
   private ComponentTileViewModel.Provider componentTileViewModelProvider;

   @Override
   protected void doInitialize() {
      this.txtDetails.textProperty().bind(this.viewModel.detailsTextProperty());
      this.txtProblemBleText.textProperty().bind(this.viewModel.bleDetailsTextProperty());
      ViewTuple<ComponentDetailsView, ComponentDetailsViewModel> componentDetailsViewTuple = this.viewLoader
         .load(ComponentDetailsView.class, this.viewModel.createComponentDetailsViewModel());
      this.componentDetailsViewPane.getChildren().add(componentDetailsViewTuple.getView());
      ViewTuple<ComponentTile2View, ComponentTile2ViewModel> componentTileViewTuple = this.viewLoader
         .load(ComponentTile2View.class, this.viewModel.getComponentTileViewModel());
      this.viewModel
         .getComponentTileViewModel()
         .getStatusUpdateButtonProperty()
         .setOnAction(event -> this.popupProvider.getComponentUpdate(accepted -> {}).show());
      Parent compTileView = componentTileViewTuple.getView();
      componentTileViewTuple.getCodeBehind().setMinWidth(200.0);
      componentTileViewTuple.getCodeBehind().setMaxWidth(Double.MAX_VALUE);
      compTileView.pseudoClassStateChanged(PseudoClass.getPseudoClass("detailview"), true);
      this.panTileView.getChildren().add(compTileView);
      ListenerHandle.<StringBinding>createReadableFor(this.viewModel.stateInfos(), () -> {
         this.panStateInfos.getChildren().clear();
         this.viewModel.stateInfos().forEach(info -> {
            HBox infoBox = new HBox(new BdIconView(), new BdLabel(info));
            infoBox.getStyleClass().add("stateInfo");
            this.panStateInfos.getChildren().add(infoBox);
         });
         boolean anyInfos = !this.panStateInfos.getChildrenUnmodifiable().isEmpty();
         this.panStateInfos.setVisible(anyInfos);
         this.panStateInfos.setManaged(anyInfos);
      }).readAndSubscribe();
      ViewTuple<ProblemView, AbstractProblemViewModel> problemTuple = FluentViewLoader.<ProblemView, AbstractProblemViewModel>fxmlView(ProblemView.class)
         .viewModel(this.viewModel.getProblemDiagnosticViewModel())
         .load();
      this.panProblemView.getChildren().add(problemTuple.getView());
      this.panProblemView.visibleProperty().bind(this.viewModel.problemDiagnosticViewVisibilityProperty().and(this.viewModel.getMayViewIssuesProperty()));
      this.panProblemView.managedProperty().bind(this.panProblemView.visibleProperty());
      this.panProblemBleView
         .visibleProperty()
         .bind(this.viewModel.problemDiagnosticViewVisibilityProperty().not().and(this.viewModel.getMayViewIssuesProperty()));
      this.panProblemBleView.managedProperty().bind(this.panProblemBleView.visibleProperty());
      ViewTuple<ConflictView, ConflictViewModel> idConflictViewTuple = this.viewLoader.load(ConflictView.class, this.viewModel.conflictViewModel());
      this.panIdConflict.getChildren().add(idConflictViewTuple.getView());
      this.panIdConflict.managedProperty().bind(this.panIdConflict.visibleProperty());
      this.panIdConflict.visibleProperty().bind(this.viewModel.panIdConflictVisibilityProperty());
   }

   public VBox getPanComponentView() {
      return this.panComponentPanel;
   }

   public VBox getPanTileView() {
      return this.panTileView;
   }

   public VBox getPanDetailsView() {
      return this.panDetailsView;
   }
}
