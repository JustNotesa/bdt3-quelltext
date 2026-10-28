package com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.tablebasic;

import java.util.ArrayList;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public abstract class ActuatorBasicTable<ROW_TYPE extends ActuatorBasicTableRow> {
   private final StringProperty firstColumnTitleText = new SimpleStringProperty("");
   private final StringProperty secondColumnTitleText = new SimpleStringProperty("");
   private final ObservableList<ROW_TYPE> tableRows = FXCollections.observableArrayList(new ArrayList<>());
   private final BooleanProperty testIsRunning = new SimpleBooleanProperty(false);
   public static final StringBinding EMPTY_STRING_BINDING = Bindings.createStringBinding(() -> "");

   public StringProperty firstColumnTitleTextProperty() {
      return this.firstColumnTitleText;
   }

   public StringProperty secondColumnTitleTextProperty() {
      return this.secondColumnTitleText;
   }

   public ObservableList<ROW_TYPE> tableRows() {
      return this.tableRows;
   }

   public BooleanProperty testIsRunningProperty() {
      return this.testIsRunning;
   }
}
