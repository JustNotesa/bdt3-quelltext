package com.bosch.ebike.diagnostic.base.ui.control.labeltext;

import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;

public class BdLabelTextButtonProperty {
   private BooleanProperty showProperty = new SimpleBooleanProperty(true);
   private ObjectProperty<BdIcon> iconProperty = new SimpleObjectProperty<>();
   private ObjectProperty<Runnable> actionProperty = new SimpleObjectProperty<>();
   private BooleanProperty noTraversableFocus = new SimpleBooleanProperty(false);

   public BdLabelTextButtonProperty() {
   }

   public BdLabelTextButtonProperty(BdIcon icon, Runnable action) {
      this.iconProperty.set(icon);
      this.actionProperty.set(action);
   }

   public BooleanProperty showProperty() {
      return this.showProperty;
   }

   public ObjectProperty<BdIcon> iconProperty() {
      return this.iconProperty;
   }

   public ObjectProperty<Runnable> actionProperty() {
      return this.actionProperty;
   }

   public BooleanProperty noTraversableFocus() {
      return this.noTraversableFocus;
   }
}
