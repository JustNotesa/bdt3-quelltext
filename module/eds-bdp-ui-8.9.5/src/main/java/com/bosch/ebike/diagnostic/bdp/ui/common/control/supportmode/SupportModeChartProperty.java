package com.bosch.ebike.diagnostic.bdp.ui.common.control.supportmode;

import java.util.ArrayList;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.ReadOnlyIntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class SupportModeChartProperty {
   static final int MIN_BIGGEST_VALUE = 10000;
   private final ObservableList<RideStatisticsChartItem> items = FXCollections.observableArrayList(new ArrayList<>());
   private final StringProperty energyUnit = new SimpleStringProperty();
   private final StringProperty distanceUnit = new SimpleStringProperty();
   private final IntegerProperty maxDistance = new SimpleIntegerProperty(0);
   private final IntegerProperty maxEnergy = new SimpleIntegerProperty(0);
   private final IntegerProperty biggestValue = new SimpleIntegerProperty(0);

   public SupportModeChartProperty() {
      this.items.addListener((javafx.collections.ListChangeListener<Object>) c -> this.updateBiggestValueProperty());
   }

   private void updateBiggestValueProperty() {
      int maxValue = this.items.stream().mapToInt(RideStatisticsChartItem::getDistanceValue).max().orElse(0);
      this.maxDistance.set(maxValue);
      maxValue = this.items.stream().mapToInt(RideStatisticsChartItem::getEnergyValue).max().orElse(0);
      this.maxEnergy.set(maxValue);
      maxValue = this.max(this.maxDistance.get(), this.maxEnergy.get(), 10000);
      this.biggestValue.set(maxValue);
   }

   private int max(int value1, int value2, int value3) {
      return Math.max(Math.max(value1, value2), value3);
   }

   public ObservableList<RideStatisticsChartItem> getItems() {
      return this.items;
   }

   public ReadOnlyIntegerProperty biggestValueProperty() {
      return this.biggestValue;
   }

   public IntegerProperty maxDistanceProperty() {
      return this.maxDistance;
   }

   public IntegerProperty maxEnergyProperty() {
      return this.maxEnergy;
   }

   public StringProperty energyUnitProperty() {
      return this.energyUnit;
   }

   public StringProperty distanceUnitProperty() {
      return this.distanceUnit;
   }

   public String getEnergyUnit() {
      return this.energyUnit.get();
   }

   public String getDistanceUnit() {
      return this.distanceUnit.get();
   }
}
