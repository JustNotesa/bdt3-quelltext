package com.bosch.ebike.diagnostic.bdp.ui.common.control.actionbar;

import com.bosch.ebike.diagnostic.base.ui.control.base.ControlBase;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlCollapse;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.style.BdBackgroundType;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.serviceinterval.viewelement.ServiceintervalViewElementView;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.serviceinterval.viewelement.ServiceintervalViewElementViewModel;
import com.google.inject.Inject;
import de.saxsys.mvvmfx.ViewTuple;
import javafx.beans.binding.Bindings;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.WeakChangeListener;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class ActionBarView extends BdView<ActionBarViewModel> {
   private static final int WIDTH_EXPANDED = 260;
   private static final String STYLE_CLASS_COLLAPSIBLE_ITEM = "collapsible-item";
   @FXML
   private VBox lstContent;
   @FXML
   private StackPane panServiceInterval;
   @FXML
   private VBox lstDynamicContent;
   @FXML
   private BdButton btnCollapse;
   @Inject
   private BdFluentViewLoader viewLoader;
   @Inject
   private ServiceintervalViewElementViewModel serviceintervalViewElementViewModel;
   private final ChangeListener<BdIcon> collapseButtonIconListener = (o, ov, nv) -> this.btnCollapse.setIcon(nv);
   private final Runnable createActionBar = this::createActionBar;
   private Runnable collapseAction = () -> {};

   @Override
   protected void doInitialize() {
      this.initCollapseButton();
      this.initServiceInterval();
      this.initCollapsibleChildren();
      this.lstContent.prefWidthProperty().bind(Bindings.when(this.viewModel.collapsedProperty()).then(-1.0).otherwise(260));
   }

   private void initCollapsibleChildren() {
      ListenerHandle.createWeakReadableFor(this.viewModel.getCollapsibleChildren(), this.createActionBar).readAndSubscribe();
   }

   private void initServiceInterval() {
      ViewTuple<ServiceintervalViewElementView, ServiceintervalViewElementViewModel> viewTuple = this.viewLoader
         .load(ServiceintervalViewElementView.class, this.serviceintervalViewElementViewModel);
      Parent serviceInterval = viewTuple.getView();
      viewTuple.getView().visibleProperty().bind(this.panServiceInterval.visibleProperty());
      this.panServiceInterval.getChildren().add(serviceInterval);
      this.panServiceInterval
         .visibleProperty()
         .bind(this.viewModel.serviceIntervalVisibleAndManagedProperty().and(this.viewModel.hasPermissionToSeeServiceInterval()));
      this.panServiceInterval.managedProperty().bind(this.panServiceInterval.visibleProperty());
      this.collapseAction = () -> viewTuple.getViewModel().collapseProperty().set(this.viewModel.collapsedProperty().get());
      ListenerHandle.createWeakReadableFor(this.viewModel.collapsedProperty(), this.collapseAction).readAndSubscribe();
   }

   private void initCollapseButton() {
      this.btnCollapse.labelTextProperty().bind(this.viewModel.collapseButtonText());
      this.btnCollapse.collapseProperty().bind(this.viewModel.collapsedProperty());
      this.viewModel.collapseButtonIcon().addListener(new WeakChangeListener<>(this.collapseButtonIconListener));
      this.btnCollapse.setIcon(this.viewModel.collapseButtonIcon().get());
      this.btnCollapse.setOnAction(event -> this.viewModel.onCollapseAction());
      this.btnCollapse.setMaxWidth(Double.MAX_VALUE);
   }

   private void createActionBar() {
      this.clearActionBar();
      this.viewModel.getCollapsibleChildren().forEach(collapsible -> {
         if (collapsible instanceof ControlBase controlBase) {
            controlBase.setBackgroundType(BdBackgroundType.SECONDARY);
         }

         if (collapsible instanceof Node node) {
            collapsible.collapseProperty().bind(this.viewModel.collapsedProperty());
            node.getStyleClass().add("collapsible-item");
            if (node instanceof Region region) {
               region.setMaxWidth(-1.0);
            }

            this.lstDynamicContent.getChildren().add(node);
         }
      });
   }

   private void clearActionBar() {
      this.lstDynamicContent.getChildren().removeIf(node -> {
         if (node instanceof ControlCollapse collapsible) {
            node.getStyleClass().remove("collapsible-item");
            collapsible.collapseProperty().unbind();
            collapsible.collapseProperty().set(false);
         }

         return true;
      });
   }
}
