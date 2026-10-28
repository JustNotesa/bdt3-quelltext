package com.bosch.ebike.diagnostic.base.ui.control.table.cells;

import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class IconCellProperties extends BasicCellProperties {
   private StringProperty iconStyleClass = new SimpleStringProperty();
   private BooleanProperty iconVisible = new SimpleBooleanProperty();

   public StringProperty iconStyleClasses() {
      return this.iconStyleClass;
   }

   public BooleanProperty iconVisible() {
      return this.iconVisible;
   }
}
