package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.browser.difference;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.DataComparer;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ListProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleListProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class DifferenceViewModel implements BdViewModel {
   protected final ListProperty<DataComparer.BdDetailChanged<?>> ownChanges = new SimpleListProperty<>(FXCollections.observableArrayList());
   protected final ListProperty<DataComparer.BdDetailChanged<?>> newChanges = new SimpleListProperty<>(FXCollections.observableArrayList());
   protected final BooleanProperty isDeleteDifference = new SimpleBooleanProperty(false);

   public ObservableList<DataComparer.BdDetailChanged<?>> getOwnChanges() {
      return this.ownChanges.get();
   }

   public ListProperty<DataComparer.BdDetailChanged<?>> ownChangesProperty() {
      return this.ownChanges;
   }

   public void setOwnChanges(ObservableList<DataComparer.BdDetailChanged<?>> ownChanges) {
      this.ownChanges.set(ownChanges);
   }

   public ObservableList<DataComparer.BdDetailChanged<?>> getNewChanges() {
      return this.newChanges.get();
   }

   public ListProperty<DataComparer.BdDetailChanged<?>> newChangesProperty() {
      return this.newChanges;
   }

   public void setNewChanges(ObservableList<DataComparer.BdDetailChanged<?>> newChanges) {
      this.newChanges.set(newChanges);
   }

   public boolean isIsDeleteDifference() {
      return this.isDeleteDifference.get();
   }

   public BooleanProperty isDeleteDifferenceProperty() {
      return this.isDeleteDifference;
   }

   public void setIsDeleteDifference(boolean isDeleteDifference) {
      this.isDeleteDifference.set(isDeleteDifference);
   }
}
