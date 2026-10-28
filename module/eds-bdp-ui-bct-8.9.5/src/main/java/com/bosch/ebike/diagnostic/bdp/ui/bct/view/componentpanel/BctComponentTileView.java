package com.bosch.ebike.diagnostic.bdp.ui.bct.view.componentpanel;

import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import com.bosch.ebike.diagnostic.base.ui.util.BindingUtils;
import com.bosch.ebike.diagnostic.bdp.ui.bct.control.bct.AbstractBctTileView;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.polygon.BdTilePolygonBase.SizeType;
import javafx.fxml.FXML;

public class BctComponentTileView extends AbstractBctTileView<BctComponentTileViewModel> {
   @FXML
   private BdLabel txtDescription;
   @FXML
   private BdButton startBctAction;
   public static final String BCT_START_ACTION_BTN = "bctStartActionBtn";

   @Override
   protected SizeType getPolygonSize() {
      return SizeType.SMALL;
   }

   @Override
   protected void doInitialize() {
      super.doInitialize();
      this.image.imageProperty().bind(this.viewModel.getImageBinding());
      if (this.viewModel.isBctAction()) {
         this.initBctAction();
      }
   }

   @Override
   protected void visibilityBindings() {
      super.visibilityBindings();
      BindingUtils.managedPropertyToVisibilityBinding(this.txtDescription);
      BindingUtils.managedPropertyToVisibilityBinding(this.startBctAction);
      this.txtDescription.visibleProperty().bind(this.viewModel.getDescriptionVisibility());
      this.startBctAction.visibleProperty().bind(this.viewModel.getBctActionBoxVisibility());
   }

   private void initBctAction() {
      this.startBctAction.labelTextProperty().bind(this.viewModel.getBctActionButtonText());
      this.startBctAction.idProperty().set("bctStartActionBtn");
      this.startBctAction.setOnMouseClicked(event -> {
         this.viewModel.startBctAction();
         event.consume();
      });
      this.txtDescription.textProperty().bind(this.viewModel.getBctActionDescription());
   }
}
