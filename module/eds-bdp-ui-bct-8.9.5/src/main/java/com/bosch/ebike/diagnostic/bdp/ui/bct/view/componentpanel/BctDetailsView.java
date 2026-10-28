package com.bosch.ebike.diagnostic.bdp.ui.bct.view.componentpanel;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModuleView;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctDomain.BctDomainElement;
import de.saxsys.mvvmfx.ViewTuple;
import javafx.fxml.FXML;
import javafx.scene.layout.StackPane;
import javax.inject.Inject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BctDetailsView extends BdModuleView<BctDetailsViewModel> {
   private static final Logger LOGGER = LoggerFactory.getLogger(BctDetailsView.class);
   @FXML
   private StackPane panDetailsView;
   @Inject
   private BdFluentViewLoader viewLoader;
   @Inject
   private BctComponentPanelViewModel.Provider bctComponentPanelViewModelFactory;

   @Override
   protected void doInitialize() {
      this.viewModel
         .selectedComponent()
         .addListener(
            (observable, oldValue, bctDomainElement) -> {
               LOGGER.info("selected bct element has changed to: {} ", bctDomainElement);
               this.panDetailsView.getChildren().clear();
               this.viewModel.getShownViewModel().set(null);
               if (bctDomainElement != null && bctDomainElement != BctDomainElement.UNKNOWN) {
                  ViewTuple<BctComponentPanelView, BctComponentPanelViewModel> tuple = this.viewLoader
                     .load(BctComponentPanelView.class, this.bctComponentPanelViewModelFactory.get(this.viewModel.selectedComponent().get()));
                  this.panDetailsView.getChildren().add(tuple.getView());
                  this.viewModel.getShownViewModel().set(tuple.getViewModel());
               }
            }
         );
   }
}
