package com.bosch.ebike.diagnostic.base.ui.control.base;

import com.bosch.ebike.diagnostic.base.ui.control.base.behavior.ControlLayoutBehavior;
import com.bosch.ebike.diagnostic.base.ui.control.base.impl.ControlLayoutImpl;
import javafx.scene.Node;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;

public class BdStackPane extends StackPane implements ControlLayoutImpl {
   private ControlLayoutBehavior layoutData = new ControlLayoutBehavior(this);

   @Override
   public ControlLayout getLayoutImpl() {
      return this.layoutData;
   }

   public BdStackPane() {
   }

   public BdStackPane(Node... children) {
      super(children);
   }

   @Override
   protected double computeMinWidth(double forHeight) {
      double horInsets = this.snappedLeftInset() + this.snappedRightInset();
      double verInsets = this.snappedTopInset() + this.snappedBottomInset();
      double maxMinChildWidth = super.computeMinWidth(forHeight) - horInsets;
      double forChildHeight = forHeight <= 0.0 ? forHeight : forHeight - verInsets;

      for (Node child : this.getManagedChildren()) {
         if (child instanceof Region) {
            maxMinChildWidth = Math.max(maxMinChildWidth, child.minWidth(forChildHeight));
         }
      }

      return maxMinChildWidth + horInsets;
   }

   @Override
   protected double computeMinHeight(double forWidth) {
      double horInsets = this.snappedLeftInset() + this.snappedRightInset();
      double verInsets = this.snappedTopInset() + this.snappedBottomInset();
      double maxMinChildHeight = super.computeMinHeight(forWidth) - verInsets;
      double forChildWidth = forWidth <= 0.0 ? forWidth : forWidth - horInsets;

      for (Node child : this.getManagedChildren()) {
         if (child instanceof Region) {
            maxMinChildHeight = Math.max(maxMinChildHeight, child.minHeight(forChildWidth));
         }
      }

      return maxMinChildHeight + verInsets;
   }

   @Override
   protected void layoutChildren() {
      super.layoutChildren();
      this.layoutData.performPostLayoutChildren();
   }
}
