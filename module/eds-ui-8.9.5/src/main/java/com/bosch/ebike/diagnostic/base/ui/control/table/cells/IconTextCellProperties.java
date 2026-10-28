package com.bosch.ebike.diagnostic.base.ui.control.table.cells;

import javafx.beans.property.BooleanProperty;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class IconTextCellProperties extends BasicCellProperties {
   private StringProperty text = new SimpleStringProperty();
   private StringProperty textStyleClass = new SimpleStringProperty();
   private BooleanProperty textVisible = new SimpleBooleanProperty();
   private StringProperty iconStyleClass = new SimpleStringProperty();
   private BooleanProperty iconVisible = new SimpleBooleanProperty();
   private DoubleProperty spacing = new SimpleDoubleProperty();

   public StringProperty text() {
      return this.text;
   }

   public StringProperty textStyleClasses() {
      return this.textStyleClass;
   }

   public StringProperty iconStyleClasses() {
      return this.iconStyleClass;
   }

   public DoubleProperty spacing() {
      return this.spacing;
   }

   public BooleanProperty textVisible() {
      return this.textVisible;
   }

   public BooleanProperty iconVisible() {
      return this.iconVisible;
   }
}
