package com.bosch.ebike.diagnostic.base.ui.control.badge;

import com.bosch.ebike.diagnostic.base.ui.control.base.ControlProperty;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlInfoProperty;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlLabelProperty;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlNodeImpl;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlNodeProperty;
import com.bosch.ebike.diagnostic.base.ui.property.property.DoublePropertyProperty;
import com.bosch.ebike.diagnostic.base.ui.property.property.IntegerPropertyProperty;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;

public class BdBadgeProperty implements BdBadgeBase, ControlNodeImpl, ControlProperty<BdBadge> {
   private final ControlNodeProperty nodeProperty = new ControlNodeProperty();
   private final ControlInfoProperty infoProperty = new ControlInfoProperty();
   private final ControlLabelProperty labelProperty = new ControlLabelProperty();
   private final IntegerPropertyProperty badgeCounterProperty = new IntegerPropertyProperty();
   private final DoublePropertyProperty lazyIndentXProperty = new DoublePropertyProperty();
   private final DoublePropertyProperty lazyIndentYProperty = new DoublePropertyProperty();
   private final DoublePropertyProperty lazyRadiusPaddingProperty = new DoublePropertyProperty();
   BooleanProperty showingProperty = new SimpleBooleanProperty();

   public ControlNodeProperty getNodeImpl() {
      return this.nodeProperty;
   }

   public ControlInfoProperty getInfoImpl() {
      return this.infoProperty;
   }

   public IntegerProperty badgeCounterProperty() {
      return this.badgeCounterProperty.property();
   }

   public void setBadgeCounter(int counter) {
      this.badgeCounterProperty.set(counter);
   }

   public ControlLabelProperty getLabelImpl() {
      return this.labelProperty;
   }

   @Override
   public DoubleProperty indentXProperty() {
      return this.lazyIndentXProperty.property();
   }

   @Override
   public void setIndentX(double indentX) {
      this.lazyIndentXProperty.set(indentX);
   }

   @Override
   public double getIndentX() {
      return (Double)this.lazyIndentXProperty.get();
   }

   @Override
   public DoubleProperty indentYProperty() {
      return this.lazyIndentYProperty.property();
   }

   @Override
   public void setIndentY(double indentY) {
      this.lazyIndentXProperty.set(indentY);
   }

   @Override
   public double getIndentY() {
      return (Double)this.lazyIndentYProperty.get();
   }

   @Override
   public DoubleProperty radiusPaddingProperty() {
      return this.lazyRadiusPaddingProperty.property();
   }

   @Override
   public void setRadiusPadding(double radiusPadding) {
      this.lazyRadiusPaddingProperty.set(radiusPadding);
   }

   @Override
   public double getRadiusPadding() {
      return (Double)this.lazyRadiusPaddingProperty.get();
   }

   @Override
   public ReadOnlyBooleanProperty showingProperty() {
      return this.showingProperty;
   }

   @Override
   public boolean isShowing() {
      return this.showingProperty().get();
   }

   public void assign(BdBadge control) {
      this.nodeProperty.assign(control);
      this.infoProperty.assign(control);
      this.labelProperty.assign(control);
      this.badgeCounterProperty.assign(control.counterProperty());
      this.lazyIndentXProperty.assign(control.indentXProperty());
      this.lazyIndentYProperty.assign(control.indentYProperty());
      this.lazyRadiusPaddingProperty.assign(control.radiusPaddingProperty());
      this.showingProperty.bind(control.showingProperty());
   }

   public void unassign(BdBadge control) {
      this.nodeProperty.unassign(control);
      this.infoProperty.unassign(control);
      this.labelProperty.unassign(control);
      this.badgeCounterProperty.unassign(control.counterProperty());
      this.lazyIndentXProperty.unassign(control.indentXProperty());
      this.lazyIndentYProperty.unassign(control.indentYProperty());
      this.lazyRadiusPaddingProperty.unassign(control.radiusPaddingProperty());
      this.showingProperty.unbind();
   }
}
