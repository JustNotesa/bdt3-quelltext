package com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.tablebasic;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class ThreeColumnsIconTextCheckboxTableBase<ROW_TYPE extends ThreeColumnsIconTextCheckboxTableRowBase> extends ActuatorBasicTable<ROW_TYPE> {
   private StringProperty thirdColumnTitleText = new SimpleStringProperty();

   public StringProperty thirdColumnTitleTextProperty() {
      return this.thirdColumnTitleText;
   }
}
