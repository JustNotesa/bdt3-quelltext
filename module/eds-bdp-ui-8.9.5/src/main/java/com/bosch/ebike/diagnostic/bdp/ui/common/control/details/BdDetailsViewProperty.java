package com.bosch.ebike.diagnostic.bdp.ui.common.control.details;

import java.util.List;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class BdDetailsViewProperty {
   private final ObjectProperty<ObservableList<BdDetailsView.DetailBundle>> detailBundlesProperty = new SimpleObjectProperty<>();

   public BdDetailsViewProperty() {
      this.detailBundlesProperty.set(FXCollections.observableArrayList());
   }

   public BdDetailsViewProperty(List<BdDetailsView.DetailBundle> detailBundles) {
      this.detailBundlesProperty.set(FXCollections.observableArrayList(detailBundles));
   }

   public BdDetailsViewProperty(ObservableList<BdDetailsView.DetailBundle> detailBundles) {
      this.detailBundlesProperty.set(detailBundles);
   }

   public ObjectProperty<ObservableList<BdDetailsView.DetailBundle>> detailBundlesProperty() {
      return this.detailBundlesProperty;
   }

   public ObservableList<BdDetailsView.DetailBundle> detailBundles() {
      return this.detailBundlesProperty.get();
   }
}
