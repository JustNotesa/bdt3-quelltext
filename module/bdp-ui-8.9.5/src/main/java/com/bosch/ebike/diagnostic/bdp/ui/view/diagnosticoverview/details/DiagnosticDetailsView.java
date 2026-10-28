package com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.details;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModuleView;
import com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.componentpanel.ComponentPanelView;
import com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.componentpanel.ComponentPanelViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.systemdetail.BdSystemView;
import com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.systemdetail.BdSystemViewModel;
import com.bosch.ebike.diagnostic.feature.diagnostic.overview.DiagnosticOverviewComponent;
import de.saxsys.mvvmfx.ViewTuple;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import javafx.fxml.FXML;
import javafx.scene.layout.StackPane;
import javax.inject.Inject;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DiagnosticDetailsView extends BdModuleView<DiagnosticDetailsViewModel> {
   private static final Logger LOGGER = LoggerFactory.getLogger(DiagnosticDetailsView.class);
   public static final String CONFIGURATION_VIEW = "configurationView";
   @Inject
   private ComponentPanelViewModel.Provider componentPanelViewModelFactory;
   @Inject
   private BdFluentViewLoader viewLoader;
   @FXML
   private StackPane configurationView;
   final List<BdViewModel> loadedModels = new ArrayList<>();
   private ViewTuple<BdSystemView, BdSystemViewModel> bdSystemViewTuple = null;

   @Override
   protected void doInitialize() {
      this.bdSystemViewTuple = this.viewLoader.load(BdSystemView.class);
      this.configurationView.getChildren().add(this.bdSystemViewTuple.getView());
      this.viewModel.shownViewModel().set(this.bdSystemViewTuple.getViewModel());
      this.viewModel
         .selectedComponentTile()
         .addListener(
            (observable, oldValue, selectedComponentOrNullForSystemTile) -> {
               LOGGER.info("selected component has changed to: {} ", selectedComponentOrNullForSystemTile);
               this.unloadAll();
               this.configurationView.getChildren().clear();
               ViewTuple<? extends BdView<? extends BdViewModel>, ? extends BdViewModel> tuple = this.displayDetailsForSelectedComponent(
                  selectedComponentOrNullForSystemTile
               );
               this.configurationView.getChildren().add(tuple.getView());
               if (tuple.getViewModel() instanceof ComponentPanelViewModel) {
                  this.configureSelectedComponent((ComponentPanelViewModel)tuple.getViewModel());
               }

               this.viewModel.shownViewModel().set(tuple.getViewModel());
            }
         );
   }

   private void configureSelectedComponent(ComponentPanelViewModel viewModel) {
      viewModel.getComponentTileViewModel().statusIconsNodeVisibleProperty().set(false);
   }

   void unloadAll() {
      if (Objects.nonNull(this.bdSystemViewTuple)) {
         this.bdSystemViewTuple.getViewModel().unload();
      }

      this.loadedModels.forEach(BdViewModel::unload);
      this.loadedModels.clear();
   }

   ViewTuple<? extends BdView<? extends BdViewModel>, ? extends BdViewModel> displayDetailsForSelectedComponent(@Nullable DiagnosticOverviewComponent base) {
      if (base == null) {
         return this.bdSystemViewTuple;
      }

      ViewTuple<ComponentPanelView, ComponentPanelViewModel> tuple = this.viewLoader
         .load(ComponentPanelView.class, this.componentPanelViewModelFactory.get(base));
      this.loadedModels.add(tuple.getViewModel());
      return tuple;
   }
}
