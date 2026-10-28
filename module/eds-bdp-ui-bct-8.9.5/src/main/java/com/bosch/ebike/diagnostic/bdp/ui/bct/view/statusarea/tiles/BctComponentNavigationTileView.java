package com.bosch.ebike.diagnostic.bdp.ui.bct.view.statusarea.tiles;

import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIconView;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.statusarea.componenttile.NavigationTileBase;
import javafx.beans.binding.Bindings;
import javafx.css.PseudoClass;
import javafx.fxml.FXML;
import javafx.scene.layout.HBox;

public class BctComponentNavigationTileView extends BdView<BctComponentNavigationTileViewModel> implements NavigationTileBase {
   private static final PseudoClass SELECTED_PSEUDOCLASS = PseudoClass.getPseudoClass("selected");
   @FXML
   private BdIconView icoState;
   @FXML
   private BdLabel title;
   @FXML
   private BdLabel subTitle;
   @FXML
   private HBox panNavigationTileView;

   @Override
   protected void doInitialize() {
      Bindings.bindContent(this.icoState.getStyleClass(), this.viewModel.getStateIconStyleClasses());
      this.initMouseClickedAction();
      this.initBdIcon();
      this.initTexts();
      this.initLogic();
   }

   private void initMouseClickedAction() {
      this.panNavigationTileView.setOnMouseClicked(event -> this.viewModel.getTileClickedCommand().run());
   }

   private void initLogic() {
      this.viewModel.selectedProperty().addListener((observable, oldValue, newValue) -> this.setSelected(newValue));
      this.setConnected(true, this.panNavigationTileView);
      ListenerHandle.<Boolean>createReadableFor(
            this.viewModel.getDeactivatedProperty(), () -> this.setDeactivated(this.viewModel.getDeactivatedProperty().get(), this.panNavigationTileView)
         )
         .readAndSubscribe();
      ListenerHandle.<Boolean>createReadableFor(
            this.viewModel.getPreferredLayoutHeightMode(),
            () -> this.setPreferedLayoutHeightMode(this.viewModel.getPreferredLayoutHeightMode().get(), this.subTitle, this.panNavigationTileView)
         )
         .readAndSubscribe();
      ListenerHandle.<Boolean>createReadableFor(
            this.viewModel.getPreferredIconHeightMode(),
            () -> this.setPreferredIconHeightMode(this.viewModel.getPreferredIconHeightMode().get(), this.icoState)
         )
         .readAndSubscribe();
   }

   private void setSelected(Boolean newValue) {
      if (newValue != null) {
         this.panNavigationTileView.pseudoClassStateChanged(SELECTED_PSEUDOCLASS, newValue);
      }
   }

   private void initTexts() {
      this.title.textProperty().bind(this.viewModel.titleProperty());
      this.subTitle.textProperty().bind(this.viewModel.subtitleProperty());
      this.subTitle.setPreferNoEllipsis(false);
      this.subTitle.setMaxLines(1);
   }

   private void initBdIcon() {
      this.viewModel.iconProperty().addListener((observable, oldValue, newValue) -> this.changeIconStyleClass(oldValue, newValue, this.icoState));
      this.viewModel.iconColorProperty().addListener((observable, oldValue, newValue) -> this.changeIconStyleClass(oldValue, newValue, this.icoState));
   }

   public HBox getRoot() {
      return this.panNavigationTileView;
   }
}
