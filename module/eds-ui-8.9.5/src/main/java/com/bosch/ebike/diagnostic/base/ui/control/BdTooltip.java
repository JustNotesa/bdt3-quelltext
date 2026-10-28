package com.bosch.ebike.diagnostic.base.ui.control;

import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.StringProperty;
import javafx.geometry.Rectangle2D;
import javafx.scene.Node;
import javafx.scene.control.Tooltip;
import javafx.scene.layout.HBox;
import javafx.stage.Screen;
import javafx.util.Duration;

public class BdTooltip {
   private static final double X_DISTANCE = 8.0;
   private static final double Y_DISTANCE = 10.0;
   private static final double MAX_WIDTH = 352.0;
   private final Tooltip tooltip = new Tooltip();
   private final BooleanProperty installedProperty = new SimpleBooleanProperty(false);
   private final BooleanProperty contentAssignedProperty = new SimpleBooleanProperty(false);
   private final ObjectProperty<Node> graphicProperty = new SimpleObjectProperty<>();
   private BdLabel label = new BdLabel();

   public BdTooltip() {
      this.tooltip.getStyleClass().setAll("bd-tooltip");
      this.tooltip.setOnShowing(event -> {
         Rectangle2D rectangle2D = Screen.getPrimary().getBounds();
         if (rectangle2D.getMaxX() > this.tooltip.getAnchorX() + 8.0) {
            this.tooltip.setAnchorX(this.tooltip.getAnchorX() + 8.0);
         }

         if (rectangle2D.getMaxY() > this.tooltip.getAnchorY() + 10.0) {
            this.tooltip.setAnchorY(this.tooltip.getAnchorY() + 10.0);
         }
      });
      HBox content = new HBox();
      ListenerHandle.<Node>createFor(this.graphicProperty, (prev, curr) -> {
         if (null != prev) {
            content.getChildren().remove(prev);
         }

         if (null != curr) {
            content.getChildren().add(0, curr);
         }
      }).subscribe();
      content.getStyleClass().add("bd-tooltip--content");
      content.setMaxWidth(352.0);
      content.spacingProperty().bind(this.tooltip.graphicTextGapProperty());
      ListenerHandle.<String>createReadableFor(this.label.textProperty(), text -> this.label.setVisible(null != text && !text.isEmpty())).readAndSubscribe();
      this.label.managedProperty().bind(this.label.visibleProperty());
      content.getChildren().add(this.label);
      this.tooltip.setGraphic(content);
      this.tooltip.showDelayProperty().set(new Duration(500.0));
      ListenerHandle.<Boolean>createReadableFor(this.tooltip.showingProperty(), showing -> {
         if (showing) {
            this.tooltip.setPrefHeight(content.prefHeight(content.getWidth()));
            this.tooltip.getScene().getRoot().requestLayout();
         }
      }).readAndSubscribe();
      Runnable evaluateContentAssigned = () -> this.contentAssignedProperty
         .set(content.getChildren().stream().anyMatch(child -> child.isVisible() && child.isManaged()));
      ListenerHandle.<Node>createFor(content.getChildren(), changed -> evaluateContentAssigned.run()).subscribe();
      ListenerHandle.createReadableFor(this.label.visibleProperty(), evaluateContentAssigned).subscribe();
      ListenerHandle.createReadableFor(this.label.managedProperty(), evaluateContentAssigned).subscribe();
      evaluateContentAssigned.run();
   }

   public StringProperty textProperty() {
      return this.label.textProperty();
   }

   public ObjectProperty<Node> graphicProperty() {
      return this.graphicProperty;
   }

   public void install(Node parent) {
      Tooltip.install(parent, this.tooltip);
      this.installedProperty.set(true);
   }

   public void uninstall(Node parent) {
      Tooltip.uninstall(parent, this.tooltip);
      this.installedProperty.set(false);
   }

   public ReadOnlyBooleanProperty installedProperty() {
      return this.installedProperty;
   }

   public ReadOnlyBooleanProperty contentAssignedProperty() {
      return this.contentAssignedProperty;
   }
}
