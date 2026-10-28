package com.bosch.ebike.diagnostic.bdp.ui.bct.view.componentpanel;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCallout;
import com.bosch.ebike.diagnostic.base.ui.util.BindingUtils;
import de.saxsys.mvvmfx.ViewTuple;
import javafx.fxml.FXML;
import javafx.scene.layout.StackPane;
import javax.inject.Inject;

public class BctCapacityTestOutcomeView extends BdView<BctCapacityTestOutcomeViewModel> {
   @FXML
   private BdCallout capacityTestOutcomeWidgetCallout;
   @FXML
   private StackPane capacityTestOutcomeSuccess;
   @Inject
   private BdFluentViewLoader viewLoader;

   @Override
   protected void doInitialize() {
      this.viewModel.getCallout().assign(this.capacityTestOutcomeWidgetCallout);
      this.capacityTestOutcomeWidgetCallout.visibleProperty().bind(this.viewModel.getCalloutVisibility());
      BindingUtils.managedPropertyToVisibilityBinding(this.capacityTestOutcomeWidgetCallout);
      ViewTuple<BctCapacityTestOutcomeSuccessfulView, BctCapacityTestOutcomeSuccessfulViewModel> bctCapacityTestOutcomeSuccessView = this.viewLoader
         .load(BctCapacityTestOutcomeSuccessfulView.class);
      this.capacityTestOutcomeSuccess.getChildren().add(bctCapacityTestOutcomeSuccessView.getView());
      this.capacityTestOutcomeSuccess.visibleProperty().bind(this.viewModel.getCalloutVisibility().not());
      bctCapacityTestOutcomeSuccessView.getViewModel().load();
      BindingUtils.managedPropertyToVisibilityBinding(this.capacityTestOutcomeSuccess);
   }
}
