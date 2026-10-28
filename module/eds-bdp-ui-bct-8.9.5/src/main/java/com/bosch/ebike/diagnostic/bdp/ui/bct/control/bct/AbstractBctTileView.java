package com.bosch.ebike.diagnostic.bdp.ui.bct.control.bct;

import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIconView;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.util.BindingUtils;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.polygon.BdTilePolygon;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.polygon.BdTilePolygonBase.SizeType;
import javafx.css.PseudoClass;
import javafx.fxml.FXML;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;

public abstract class AbstractBctTileView<T extends AbstractBctTileViewModel> extends BdView<T> {
   public static final PseudoClass PSEUDO_CLASS_INACTIVE = PseudoClass.getPseudoClass("inactive");
   @FXML
   protected Pane mainPane;
   @FXML
   protected VBox vBoxTitleSubtitle;
   @FXML
   protected BdLabel txtTitle;
   @FXML
   protected BdLabel txtSubtitle;
   @FXML
   protected ImageView image;
   @FXML
   protected BdTilePolygon statePolygon;
   @FXML
   protected HBox statePane;
   @FXML
   protected BdIconView icoState;
   @FXML
   protected BdText txtState;

   protected abstract SizeType getPolygonSize();

   @Override
   protected void doInitialize() {
      this.initBindings();
      this.initPseudoClassListener();
      this.initPolygon();
      this.visibilityBindings();
   }

   private void initBindings() {
      this.txtTitle.textProperty().bind(this.viewModel.getTitleProperty().textProperty());
      this.txtSubtitle.textProperty().bind(this.viewModel.getSubtitleProperty());
      this.image.imageProperty().bind(this.viewModel.getImageBinding());
      this.viewModel.getIcoStateProperty().assign(this.icoState);
      this.txtState.textProperty().bind(this.viewModel.getTxtStateProperty());
      this.statePane.visibleProperty().bind(this.viewModel.getComponentStateVisibilityProperty());
   }

   private void initPseudoClassListener() {
      ListenerHandle.<Boolean>createReadableFor(
            this.viewModel.getIsInactiveProperty(), value -> this.mainPane.pseudoClassStateChanged(PSEUDO_CLASS_INACTIVE, Boolean.TRUE == value)
         )
         .readAndSubscribe();
   }

   protected void visibilityBindings() {
      BindingUtils.managedPropertyToVisibilityBinding(this.txtTitle);
      BindingUtils.managedPropertyToVisibilityBinding(this.txtSubtitle);
      BindingUtils.managedPropertyToVisibilityBinding(this.image);
      this.image.visibleProperty().bind(this.viewModel.imageVisibility());
   }

   private void initPolygon() {
      this.statePolygon.setSizeType(this.getPolygonSize());
      this.statePolygon.preventIntersectionByManageMaxWidthOf(this.txtTitle);
      this.statePolygon.preventIntersectionByManageMaxWidthOf(this.txtSubtitle);
      this.statePolygon.visibleProperty().bind(this.viewModel.getComponentStateVisibilityProperty());
      this.viewModel.getStatePolygonProperty().assign(this.statePolygon);
   }

   public Pane getMainPane() {
      return this.mainPane;
   }

   public BdLabel getTxtTitle() {
      return this.txtTitle;
   }
}
