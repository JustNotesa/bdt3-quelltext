package com.bosch.ebike.diagnostic.bdp.ui.common.control.supportmode;

import javafx.beans.binding.Bindings;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.scene.layout.Pane;
import javafx.scene.transform.Scale;

public class SupportModeChartScalable extends Pane {
   private static final double MAX_INCREASE_PERCENT = 0.0;
   private static final double MAX_DECREASE_PERCENT = 0.2;
   private final SupportModeChart chart;
   private DoubleProperty scaleFactor;

   public SupportModeChartScalable(SupportModeChartProperty property) {
      this.chart = new SupportModeChart(property);
      this.getChildren().add(this.chart);
      this.addScaleFeature();
   }

   private void addScaleFeature() {
      this.createScaleFactorProperty();
      this.addScaleInstanceToChart();
      this.bindPanelHeightToScaleFactor();
      this.bindPanelMinWidth();
   }

   private void createScaleFactorProperty() {
      this.scaleFactor = new SimpleDoubleProperty();
      this.scaleFactor.bind(Bindings.createDoubleBinding(this::computeScaleFactor, this.widthProperty(), this.chart.prefWidthProperty()));
   }

   private void addScaleInstanceToChart() {
      Scale scale = new Scale();
      scale.yProperty().bind(this.scaleFactor);
      scale.xProperty().bind(this.scaleFactor);
      this.chart.getTransforms().add(scale);
   }

   private void bindPanelHeightToScaleFactor() {
      this.minHeightProperty().bind(Bindings.createDoubleBinding(() -> this.scaleFactor.get() * this.chart.minHeightProperty().get(), this.scaleFactor));
      this.prefHeightProperty().bind(Bindings.createDoubleBinding(() -> this.scaleFactor.get() * this.chart.prefHeightProperty().get(), this.scaleFactor));
      this.maxHeightProperty().bind(Bindings.createDoubleBinding(() -> this.scaleFactor.get() * this.chart.maxHeightProperty().get(), this.scaleFactor));
   }

   private void bindPanelMinWidth() {
      this.minWidthProperty().bind(Bindings.createDoubleBinding(() -> 0.8 * this.chart.prefWidthProperty().get(), this.chart.prefWidthProperty()));
   }

   private double computeScaleFactor() {
      double chartPrefWidth = this.chart.prefWidthProperty().get();
      double actualPanelWidth = this.widthProperty().get() != 0.0 ? this.widthProperty().get() : this.chart.prefWidthProperty().get();
      double percent = actualPanelWidth / chartPrefWidth - 1.0;
      if (percent > 0.0) {
         percent = 0.0;
      } else if (percent < -0.2) {
         percent = -0.2;
      }

      return percent + 1.0;
   }

   public void cleanUp() {
      this.chart.cleanUp();
   }
}
