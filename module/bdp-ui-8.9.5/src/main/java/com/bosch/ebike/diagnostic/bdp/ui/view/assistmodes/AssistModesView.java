package com.bosch.ebike.diagnostic.bdp.ui.view.assistmodes;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModuleView;
import com.bosch.ebike.diagnostic.bdp.ui.view.assistmodes.bes2.Bes2ApplicationsView;
import com.bosch.ebike.diagnostic.bdp.ui.view.assistmodes.bes2.Bes2ApplicationsViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.assistmodes.bes3.Bes3AssistModeDetailsView;
import com.bosch.ebike.diagnostic.bdp.ui.view.assistmodes.bes3.Bes3AssistModeDetailsViewModel;
import com.bosch.ebike.diagnostic.common.common.data.BikeGeneration;
import com.google.inject.Inject;
import de.saxsys.mvvmfx.ViewTuple;
import javafx.fxml.FXML;
import javafx.scene.layout.VBox;

public class AssistModesView extends BdModuleView<AssistModesViewModel> {
   public static final String BIKE_ASSIST_MODE_VIEW = "bikeAssistModeView";
   public static final String BIKE_ASSIST_MODE_SECTIONS = "bikeAssistModeSections";
   @FXML
   private VBox bikeAssistModeSections;
   @Inject
   private BdFluentViewLoader viewLoader;

   @Override
   protected void doInitialize() {
      this.viewModel.bikeGenerationProperty().addListener((observable, oldValue, newValue) -> {
         this.bikeAssistModeSections.getChildren().clear();
         if (newValue == BikeGeneration.BES2) {
            this.loadBes2AssistModeView();
         } else {
            this.loadBes3AssistModeView();
         }
      });
   }

   private void loadBes3AssistModeView() {
      ViewTuple<Bes3AssistModeDetailsView, Bes3AssistModeDetailsViewModel> assistModeDetails = this.viewLoader.load(Bes3AssistModeDetailsView.class);
      this.bikeAssistModeSections.getChildren().add(assistModeDetails.getView());
      this.viewModel.setAssistModeDetailsViewModel(assistModeDetails.getViewModel());
   }

   private void loadBes2AssistModeView() {
      ViewTuple<Bes2ApplicationsView, Bes2ApplicationsViewModel> tuple = this.viewLoader.load(Bes2ApplicationsView.class);
      this.bikeAssistModeSections.getChildren().add(tuple.getView());
      this.viewModel.setAssistModeDetailsViewModel(tuple.getViewModel());
   }
}
