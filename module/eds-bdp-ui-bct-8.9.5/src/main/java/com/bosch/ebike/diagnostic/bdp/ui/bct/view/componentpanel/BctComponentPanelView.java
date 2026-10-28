package com.bosch.ebike.diagnostic.bdp.ui.bct.view.componentpanel;

import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.base.BdStackPane;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.util.BindingUtils;
import com.bosch.ebike.diagnostic.bdp.ui.bct.view.bbpguarantee.BbpGuaranteeView;
import com.bosch.ebike.diagnostic.bdp.ui.bct.view.bbpguarantee.BbpGuaranteeViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.bct.view.details.BctComponentDetailsView;
import com.bosch.ebike.diagnostic.bdp.ui.bct.view.details.BctComponentDetailsViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.problem.common.AbstractProblemViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.problem.common.ProblemView;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctDomain.BctDomainElement;
import de.saxsys.mvvmfx.ViewTuple;
import javafx.css.PseudoClass;
import javafx.fxml.FXML;
import javafx.scene.Parent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javax.inject.Inject;

public class BctComponentPanelView extends BdView<BctComponentPanelViewModel> {
   @FXML
   private VBox panTileView;
   @FXML
   private VBox bctActionOutcome;
   @FXML
   private BdText bctActionOutcomeHeading;
   @FXML
   private VBox panBctProblemView;
   @FXML
   private VBox bctPanDetailsView;
   @FXML
   private BdText txtBctDetails;
   @FXML
   private BdStackPane bctComponentDetailsViewPane;
   @FXML
   VBox lastBctActionOutcome;
   @FXML
   private BdText lastBctActionOutcomeHeading;
   @FXML
   private VBox bbpGuarantee;
   @FXML
   VBox panBctReports;
   @FXML
   HBox panReportButtons;
   @FXML
   BdButton btnCustomerReport;
   @FXML
   BdButton btnExtendedReport;
   @FXML
   BdStackPane panReportPreview;
   @Inject
   private BdFluentViewLoader viewLoader;
   @Inject
   private SharedProperties sharedProperties;

   @Override
   protected void doInitialize() {
      this.initHeaderArea();
      this.initBctActionOutcomeArea();
      this.initBctProblemViewArea();
      this.initDetailsViewArea();
      this.initLastBctActionOutcomeArea();
      this.initBbpGuaranteeArea();
      this.initReportArea();
   }

   private void initHeaderArea() {
      ViewTuple<BctComponentTileView, BctComponentTileViewModel> componentTileViewTuple = this.viewLoader
         .load(BctComponentTileView.class, this.viewModel.loadBctComponentTileViewModel());
      this.viewModel.addSubModel(componentTileViewTuple.getViewModel());
      Parent compTileView = componentTileViewTuple.getView();
      compTileView.pseudoClassStateChanged(PseudoClass.getPseudoClass("detailview"), true);
      this.panTileView.getChildren().add(compTileView);
      BindingUtils.managedPropertyToVisibilityBinding(this.panTileView);
   }

   private void initBctActionOutcomeArea() {
      this.bctActionOutcomeHeading.textProperty().bind(this.sharedProperties.getTextProperty().batteryInfo());
      this.bctActionOutcome.visibleProperty().set(this.viewModel.isCapacityTest() || this.viewModel.isWinterStorage());
      BindingUtils.managedPropertyToVisibilityBinding(this.bctActionOutcome);
      if (this.viewModel.isCapacityTest()) {
         ViewTuple<BctCapacityTestOutcomeView, BctCapacityTestOutcomeViewModel> bctActionOutcomeViewTuple = this.viewLoader
            .load(BctCapacityTestOutcomeView.class, this.viewModel.createBctCapacityTestOutcomeViewModel(BctDomainElement.CAPACITY_TEST));
         this.bctActionOutcome.getChildren().add(bctActionOutcomeViewTuple.getView());
         this.viewModel.addSubModel(bctActionOutcomeViewTuple.getViewModel());
      }

      if (this.viewModel.isWinterStorage()) {
         ViewTuple<BctWinterStorageOutcomeView, BctWinterStorageOutcomeViewModel> bctActionOutcomeViewTuple = this.viewLoader
            .load(BctWinterStorageOutcomeView.class);
         this.bctActionOutcome.getChildren().add(bctActionOutcomeViewTuple.getView());
         this.viewModel.addSubModel(bctActionOutcomeViewTuple.getViewModel());
      }
   }

   private void initBctProblemViewArea() {
      boolean problemsVisible = this.viewModel.isProblemViewVisible();
      this.panBctProblemView.setVisible(problemsVisible);
      BindingUtils.managedPropertyToVisibilityBinding(this.panBctProblemView);
      if (problemsVisible) {
         AbstractProblemViewModel problemViewModel = this.viewModel.getProblemViewModel();
         problemViewModel.lastOccurrenceVisibleProperty().set(false);
         ViewTuple<ProblemView, AbstractProblemViewModel> problemTuple = this.viewLoader.load(ProblemView.class, problemViewModel);
         this.panBctProblemView.getChildren().add(problemTuple.getView());
         this.viewModel.addSubModel(problemTuple.getViewModel());
      }
   }

   private void initDetailsViewArea() {
      this.bctPanDetailsView.visibleProperty().set(this.viewModel.isDetailsViewVisible());
      BindingUtils.managedPropertyToVisibilityBinding(this.bctPanDetailsView);
      this.txtBctDetails.textProperty().bind(this.viewModel.detailsTextProperty());
      ViewTuple<BctComponentDetailsView, BctComponentDetailsViewModel> bctComponentDetailsViewTuple = this.viewLoader
         .load(BctComponentDetailsView.class, this.viewModel.createBctComponentDetailsViewModel());
      this.bctComponentDetailsViewPane.getChildren().add(bctComponentDetailsViewTuple.getView());
      this.viewModel.addSubModel(bctComponentDetailsViewTuple.getViewModel());
   }

   private void initLastBctActionOutcomeArea() {
      this.lastBctActionOutcome.visibleProperty().set(this.viewModel.isBattery());
      if (this.viewModel.isBattery()) {
         this.lastBctActionOutcomeHeading.textProperty().bind(this.viewModel.lastMeasurementProperty());
         ViewTuple<BctCapacityTestOutcomeView, BctCapacityTestOutcomeViewModel> bctActionOutcomeView = this.viewLoader
            .load(BctCapacityTestOutcomeView.class, this.viewModel.createBctCapacityTestOutcomeViewModel(BctDomainElement.BATTERY));
         this.lastBctActionOutcome.getChildren().add(bctActionOutcomeView.getView());
         this.viewModel.addSubModel(bctActionOutcomeView.getViewModel());
      }
   }

   private void initBbpGuaranteeArea() {
      this.bbpGuarantee.visibleProperty().set(this.viewModel.isCapacityTest());
      BindingUtils.managedPropertyToVisibilityBinding(this.bbpGuarantee);
      if (this.viewModel.isCapacityTest()) {
         ViewTuple<BbpGuaranteeView, BbpGuaranteeViewModel> bbpGuaranteeViewTuple = this.viewLoader.load(BbpGuaranteeView.class);
         this.bbpGuarantee.getChildren().add(bbpGuaranteeViewTuple.getView());
         this.viewModel.addSubModel(bbpGuaranteeViewTuple.getViewModel());
      }
   }

   private void initReportArea() {
      this.panBctReports.visibleProperty().bind(this.viewModel.reportTypeProperty().isNotNull());
      this.panBctReports.managedProperty().bind(this.panBctReports.visibleProperty());
      this.btnCustomerReport.getStyleClass().setAll("bd-menu-button", "main-navigation");
      this.btnExtendedReport.getStyleClass().setAll("bd-menu-button", "main-navigation");
      this.viewModel.getBtnCustomerReportProperty().assign(this.btnCustomerReport);
      this.viewModel.getBtnExtendedReportProperty().assign(this.btnExtendedReport);
      this.panReportPreview.getStyleClass().setAll("bd-bg--secondary-background");
      ListenerHandle.<Parent>createReadableFor(this.viewModel.reportViewProperty(), reportContent -> {
         if (reportContent != null) {
            this.panReportPreview.getChildren().setAll(reportContent);
         } else {
            this.panReportPreview.getChildren().clear();
         }
      }).readAndSubscribe();
      PseudoClass selectedPseudoClass = PseudoClass.getPseudoClass("selected");
      ListenerHandle.<BctComponentPanelViewModel.ReportType>createReadableFor(this.viewModel.reportTypeProperty(), reportType -> {
         this.btnCustomerReport.pseudoClassStateChanged(selectedPseudoClass, reportType == BctComponentPanelViewModel.ReportType.CUSTOMER);
         this.btnExtendedReport.pseudoClassStateChanged(selectedPseudoClass, reportType == BctComponentPanelViewModel.ReportType.EXTENDED);
      }).readAndSubscribe();
   }
}
