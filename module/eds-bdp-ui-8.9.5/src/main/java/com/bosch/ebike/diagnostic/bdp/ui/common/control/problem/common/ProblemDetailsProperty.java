package com.bosch.ebike.diagnostic.bdp.ui.common.control.problem.common;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.Issue;
import com.bosch.ebike.diagnostic.base.ui.property.BdPropertyBase;
import java.util.function.Predicate;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class ProblemDetailsProperty extends BdPropertyBase {
   private final ObservableList<Issue<?>> errorList = FXCollections.observableArrayList();
   private final StringProperty unitNameProperty = new SimpleStringProperty();
   private final StringProperty tableIdProperty = new SimpleStringProperty();
   private final ObjectProperty<Predicate<Issue<?>>> isAllowedToDeleteIssueProperty = new SimpleObjectProperty<>(c -> false);

   public ObservableList<Issue<?>> errorList() {
      return this.errorList;
   }

   public StringProperty unitNameProperty() {
      return this.unitNameProperty;
   }

   public StringProperty tableIdProperty() {
      return this.tableIdProperty;
   }

   public ObjectProperty<Predicate<Issue<?>>> isAllowedToDeleteIssueProperty() {
      return this.isAllowedToDeleteIssueProperty;
   }
}
