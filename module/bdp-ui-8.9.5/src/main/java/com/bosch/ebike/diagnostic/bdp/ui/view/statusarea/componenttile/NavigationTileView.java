package com.bosch.ebike.diagnostic.bdp.ui.view.statusarea.componenttile;

import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIconView;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.statusarea.componenttile.NavigationTileBase;
import javafx.css.PseudoClass;
import javafx.fxml.FXML;
import javafx.scene.layout.HBox;

public class NavigationTileView extends BdView<NavigationTileViewModel> implements NavigationTileBase {
   public static final String TILE_ID_PREFIX = "componentTile-";
   private static final String STYLECLASS_NAVIGATIONTILE_BIKENOTCONNECTED = "bike-not-connected";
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
      this.panNavigationTileView.visibleProperty().bind(this.viewModel.isInitializedProperty());
      this.panNavigationTileView.idProperty().bind(this.viewModel.getIdProperty());
      this.viewModel.getIcoStateProperty().assign(this.icoState);
      this.initMouseClickedAction();
      this.initTexts();
      this.initLogic();
   }

   private void initMouseClickedAction() {
      this.panNavigationTileView.setOnMouseClicked(event -> this.viewModel.getTileClickedCommand().run());
   }

   private void initLogic() {
      this.viewModel
         .getSelectedProperty()
         .addListener(
            (observable, oldValue, newValue) -> this.panNavigationTileView.pseudoClassStateChanged(SELECTED_PSEUDOCLASS, Boolean.TRUE.equals(newValue))
         );
      ListenerHandle.<Boolean>createReadableFor(
            this.viewModel.getConnectedProperty(), () -> this.setConnected(this.viewModel.getConnectedProperty().get(), this.panNavigationTileView)
         )
         .readAndSubscribe();
      ListenerHandle.<Boolean>createReadableFor(
            this.viewModel.getDeactivatedProperty(), () -> this.setDeactivated(this.viewModel.getDeactivatedProperty().get(), this.panNavigationTileView)
         )
         .readAndSubscribe();
      ListenerHandle.<Boolean>createReadableFor(
            this.viewModel.getBikeNotConnectedProperty(), () -> this.setBikeNotConnectedStyle(this.viewModel.getBikeNotConnectedProperty().get())
         )
         .readAndSubscribe();
      ListenerHandle.<Boolean>createReadableFor(
            this.viewModel.preferredLayoutHeightMode(),
            () -> this.setPreferedLayoutHeightMode(this.viewModel.preferredLayoutHeightMode().get(), this.subTitle, this.panNavigationTileView)
         )
         .readAndSubscribe();
      ListenerHandle.<Boolean>createReadableFor(
            this.viewModel.preferredIconHeightMode(), () -> this.setPreferredIconHeightMode(this.viewModel.preferredIconHeightMode().get(), this.icoState)
         )
         .readAndSubscribe();
   }

   private void setBikeNotConnectedStyle(boolean bikeNotConnected) {
      if (bikeNotConnected) {
         this.panNavigationTileView.getStyleClass().add("bike-not-connected");
      } else {
         this.panNavigationTileView.getStyleClass().remove("bike-not-connected");
      }
   }

   private void initTexts() {
      this.title.textProperty().bind(this.viewModel.getTitleProperty());
      this.title.setPreferNoEllipsis(false);
      this.title.setMaxLines(1);
      this.subTitle.textProperty().bind(this.viewModel.getSubTitleProperty());
      this.subTitle.setPreferNoEllipsis(false);
      this.subTitle.setMaxLines(1);
   }

   public HBox getRoot() {
      return this.panNavigationTileView;
   }
}
