package com.bosch.ebike.diagnostic.bdp.ui.view.production.step;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.google.inject.Inject;
import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.beans.property.ReadOnlyObjectProperty;
import javafx.css.PseudoClass;
import javafx.scene.Node;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;

public abstract class ProductionStepView<T extends ProductionStepViewModel> extends BdView<T> {
   @Inject
   protected UIExecutor uiExecutor;

   public abstract void onFocussed();

   protected void bindProductionStepState(Node node, ReadOnlyObjectProperty<ProductionStepProperty.ProductionStepState> stepStateProperty) {
      if (null != stepStateProperty.get()) {
         node.pseudoClassStateChanged(PseudoClass.getPseudoClass(stepStateProperty.get().toString()), true);
      }

      stepStateProperty.addListener((obj, prev, curr) -> {
         if (null != prev) {
            node.pseudoClassStateChanged(PseudoClass.getPseudoClass(prev.toString()), false);
         }

         if (null != curr) {
            node.pseudoClassStateChanged(PseudoClass.getPseudoClass(curr.toString()), true);
         }
      });
      node.visibleProperty().bind(stepStateProperty.isNotEqualTo(ProductionStepProperty.ProductionStepState.INVISIBLE));
      node.managedProperty().bind(stepStateProperty.isNotEqualTo(ProductionStepProperty.ProductionStepState.INVISIBLE));
   }

   protected void initKeyAndFocusHandling(Node node, ProductionStepProperty.ProductionStep productionStep) {
      this.initKeyEventHandling(node, productionStep);
      this.initFocusHandling(node.focusedProperty(), productionStep);
   }

   protected void setMouseFocusCatcher(Node focusCatcher) {
      focusCatcher.addEventFilter(MouseEvent.MOUSE_PRESSED, event -> {
         this.viewModel.getOwner().requestEnterStep(null);
         this.viewModel.getOwner().requestEnterStep(this.viewModel.getStepProperty().getStep());
         event.consume();
      });
   }

   private void initKeyEventHandling(Node node, ProductionStepProperty.ProductionStep productionStep) {
      node.addEventHandler(KeyEvent.KEY_PRESSED, keyEvent -> {
         if (this.viewModel.getOwner().processKeyEvent(keyEvent.getCode(), keyEvent.isShiftDown())) {
            keyEvent.consume();
         }
      });
   }

   private void initFocusHandling(ReadOnlyBooleanProperty focusedProperty, ProductionStepProperty.ProductionStep productionStep) {
      focusedProperty.addListener((obs, prev, curr) -> {
         if (Boolean.TRUE.equals(curr)) {
            this.viewModel.getOwner().requestEnterStep(productionStep);
         }
      });
   }
}
