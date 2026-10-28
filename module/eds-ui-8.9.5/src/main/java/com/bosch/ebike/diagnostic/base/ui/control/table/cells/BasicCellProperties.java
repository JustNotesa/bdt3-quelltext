package com.bosch.ebike.diagnostic.base.ui.control.table.cells;

import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

abstract class BasicCellProperties {
   private StringProperty tooltipText = new SimpleStringProperty();
   private BooleanProperty tooltipVisible = new SimpleBooleanProperty();

   public StringProperty tooltipText() {
      return this.tooltipText;
   }

   public BooleanProperty tooltipVisible() {
      return this.tooltipVisible;
   }
}
