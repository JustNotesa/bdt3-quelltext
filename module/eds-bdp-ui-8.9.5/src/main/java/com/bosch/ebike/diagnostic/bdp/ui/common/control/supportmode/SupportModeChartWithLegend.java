package com.bosch.ebike.diagnostic.bdp.ui.common.control.supportmode;

import javafx.collections.ListChangeListener;
import javafx.collections.ListChangeListener.Change;
import javafx.geometry.Insets;
import javafx.scene.layout.VBox;

public class SupportModeChartWithLegend extends VBox {
   private SupportModeChartProperty property;
   private ListChangeListener<RideStatisticsChartItem> listener;
   private SupportModeChartScalable chart;

   public SupportModeChartWithLegend(SupportModeChartProperty property, SupportModeChartLegendTexts supportModeChartLegendTexts) {
      this.property = property;
      this.listener = this::onDataChange;
      property.getItems().addListener(this.listener);
      this.chart = new SupportModeChartScalable(property);
      SupportModeChartLegend legend = new SupportModeChartLegend(supportModeChartLegendTexts);
      legend.setPadding(new Insets(5.0, 0.0, 30.0, 50.0));
      this.getChildren().addAll(this.chart, legend);
   }

   public SupportModeChartProperty getChartProperty() {
      return this.property;
   }

   private void onDataChange(Change<? extends RideStatisticsChartItem> change) {
      while (change.next()) {
         if (change.wasAdded()) {
            if (this.chart != null) {
               this.chart.cleanUp();
            }

            this.chart = new SupportModeChartScalable(this.property);
            if (!this.getChildren().isEmpty()) {
               this.getChildren().remove(0);
            }

            this.getChildren().add(0, this.chart);
            break;
         }
      }
   }

   public void cleanUp() {
      this.property.getItems().removeListener(this.listener);
      this.chart.cleanUp();
      if (!this.getChildren().isEmpty()) {
         this.getChildren().remove(0);
      }
   }
}
