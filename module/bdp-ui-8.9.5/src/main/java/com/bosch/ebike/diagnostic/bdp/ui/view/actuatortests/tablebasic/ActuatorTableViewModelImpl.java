package com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.tablebasic;

import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;

public class ActuatorTableViewModelImpl<TABLE extends ActuatorBasicTable<ROW>, ROW extends ActuatorBasicTableRow> implements ActuatorTableViewModel {
   private final ObjectProperty<TABLE> table = new SimpleObjectProperty<>();

   @Override
   public ObjectProperty<TABLE> tableProperty() {
      return this.table;
   }
}
