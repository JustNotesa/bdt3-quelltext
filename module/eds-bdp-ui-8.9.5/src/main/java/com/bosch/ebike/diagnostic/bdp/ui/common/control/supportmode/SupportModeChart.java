package com.bosch.ebike.diagnostic.bdp.ui.common.control.supportmode;

import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.BdTooltip;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.beans.value.ChangeListener;
import javafx.collections.ObservableList;
import javafx.geometry.Bounds;
import javafx.scene.Group;
import javafx.scene.Node;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart.Data;
import javafx.scene.chart.XYChart.Series;
import javafx.scene.layout.StackPane;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.TextAlignment;
import javafx.scene.text.TextFlow;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SupportModeChart extends StackPane {
   public static final String TXT_VALUE = "txtValue";
   public static final String TXT_UNIT = "txtUnit";
   private static final Logger LOGGER = LoggerFactory.getLogger(SupportModeChart.class);
   private static final double HEIGHT = 390.0;
   private static final double WIDTH_CATEGORY = 140.0;
   private static final double GAP_BETWEEN_BARS_SAME_CATEGORY = 14.0;
   private static final double GAP_BETWEEN_CATEGORIES = 40.0;
   private static final double UPPER_BOUND_ADDITIONAL_SPACE_FACTOR = 0.123;
   private static final Font EXTRA_BOLD_FONT = Font.font("Verdana", FontWeight.EXTRA_BOLD, 12.0);
   private static final String ENERGY_BAR_OTHER = "energy-bar-other";
   private static final String ENERGY_BAR_OFF = "energy-bar-off";
   private final ChangeListener<Number> biggestValueChangeListener = (observable, oldValue, newValue) -> this.updateUpperBoundAdditionalSpaceProperty();
   private DecimalFormat zeroDecimalPlaces;
   private DecimalFormat oneDecimalPlace;
   private DecimalFormat twoDecimalPlaces;
   private final BarChart<String, Number> chart;
   private final DoubleProperty upperBoundAdditionalSpaceProperty = new SimpleDoubleProperty(0.0);
   private final SupportModeChartProperty property;

   public SupportModeChart(SupportModeChartProperty property) {
      this.property = property;
      this.initDecimalFormatInstances();
      this.chart = this.createBarChart();
      this.configureChart();
      this.addStyleSheets();
      this.getChildren().add(this.chart);
      this.updateChart();
   }

   private void initDecimalFormatInstances() {
      this.zeroDecimalPlaces = this.createDecimalFormatInstance("####", 0);
      this.oneDecimalPlace = this.createDecimalFormatInstance("#.#", 1);
      this.twoDecimalPlaces = this.createDecimalFormatInstance("#.##", 2);
   }

   private DecimalFormat createDecimalFormatInstance(String pattern, int minFractionDigits) {
      DecimalFormat format = new DecimalFormat(pattern);
      format.setMinimumFractionDigits(minFractionDigits);
      format.setRoundingMode(RoundingMode.FLOOR);
      return format;
   }

   private BarChart<String, Number> createBarChart() {
      CategoryAxis modeAxis = new CategoryAxis();
      modeAxis.tickLabelFontProperty().set(EXTRA_BOLD_FONT);
      modeAxis.setEndMargin(-25.0);
      modeAxis.tickMarkVisibleProperty().set(false);
      modeAxis.tickLabelGapProperty().set(10.0);
      modeAxis.setAnimated(false);
      NumberAxis valueAxis = new NumberAxis();
      valueAxis.autoRangingProperty().set(false);
      valueAxis.upperBoundProperty().bind(this.property.biggestValueProperty().add(this.upperBoundAdditionalSpaceProperty));
      this.property.biggestValueProperty().addListener(this.biggestValueChangeListener);
      this.updateUpperBoundAdditionalSpaceProperty();
      return new BarChart<>(modeAxis, valueAxis);
   }

   private void updateChart() {
      Series<String, Number> energyDataSeries = this.createEnergyDataSeries();
      Series<String, Number> distanceDataSeries = this.createDistanceDataSeries();
      this.chart.getData().setAll(List.of(energyDataSeries, distanceDataSeries));
      this.colorBars();
      this.setTooltips();
      this.updatePanelSize();
   }

   private void setTooltips() {
      LOGGER.debug("Set tooltips");

      for (int i = 0; i < this.property.getItems().size(); i++) {
         String tooltipText = this.property.getItems().get(i).getTooltipName();
         this.setTooltip(tooltipText, i);
      }
   }

   private void setTooltip(String text, int nodeIndex) {
      LOGGER.trace("Set tooltip for '{}'", text);
      Optional.ofNullable(this.chart.lookup(".chart-bar.series0.data" + nodeIndex)).ifPresent(bar -> {
         BdTooltip tooltip = new BdTooltip();
         tooltip.textProperty().set(text);
         tooltip.install(bar);
      });
      Optional.ofNullable(this.chart.lookup(".chart-bar.series1.data" + nodeIndex)).ifPresent(bar -> {
         BdTooltip tooltip = new BdTooltip();
         tooltip.textProperty().set(text);
         tooltip.install(bar);
      });
   }

   private void updateUpperBoundAdditionalSpaceProperty() {
      this.upperBoundAdditionalSpaceProperty.set(this.property.biggestValueProperty().doubleValue() * 0.123);
   }

   private String getUniqueXValue(Series<String, Number> series, String value) {
      List<String> xValues = series.getData().stream().map(Data::getXValue).toList();
      StringBuilder uniqueValue = new StringBuilder(value);

      while (xValues.contains(uniqueValue.toString())) {
         uniqueValue.insert(0, " ");
         uniqueValue.append(" ");
      }

      return uniqueValue.toString();
   }

   private Series<String, Number> createEnergyDataSeries() {
      Series<String, Number> series = new Series<>();
      this.property.getItems().forEach(item -> {
         int value = item.getEnergyValue();
         int standardizeValue = value;
         if (this.shouldEnergyValuesBeStandardize()) {
            standardizeValue = this.standardizeEnergyValue(value);
         }

         String uniqueXValue = this.getUniqueXValue(series, item.getDisplayName());
         Data<String, Number> dataItem = new Data<>(uniqueXValue, standardizeValue, item.getTooltipName());
         this.addLabelOnTop(dataItem, this.property.energyUnitProperty(), value);
         series.getData().add(dataItem);
      });
      return series;
   }

   private Series<String, Number> createDistanceDataSeries() {
      Series<String, Number> series = new Series<>();
      this.property.getItems().forEach(item -> {
         int value = item.getDistanceValue();
         int standardizeValue = value;
         if (this.shouldDistanceValuesBeStandardize()) {
            standardizeValue = this.standardizeDistanceValue(value);
         }

         String uniqueXValue = this.getUniqueXValue(series, item.getDisplayName());
         Data<String, Number> dataItem = new Data<>(uniqueXValue, standardizeValue, item.getTooltipName());
         this.addLabelOnTop(dataItem, this.property.distanceUnitProperty(), value);
         series.getData().add(dataItem);
      });
      return series;
   }

   private boolean shouldEnergyValuesBeStandardize() {
      int maxEnergy = this.property.maxEnergyProperty().get();
      int maxDistance = this.property.maxDistanceProperty().get();
      return maxEnergy < maxDistance && this.areMaxDistanceOrEnergyAboveThreshold();
   }

   private boolean shouldDistanceValuesBeStandardize() {
      int maxEnergy = this.property.maxEnergyProperty().get();
      int maxDistance = this.property.maxDistanceProperty().get();
      return maxEnergy > maxDistance && this.areMaxDistanceOrEnergyAboveThreshold();
   }

   private boolean areMaxDistanceOrEnergyAboveThreshold() {
      int maxEnergy = this.property.maxEnergyProperty().get();
      int maxDistance = this.property.maxDistanceProperty().get();
      return maxDistance > 10000 || maxEnergy > 10000;
   }

   private int standardizeEnergyValue(int value) {
      double maxDistance = this.property.maxDistanceProperty().get();
      double maxEnergy = this.property.maxEnergyProperty().get();
      double factor = maxDistance / Math.max(maxEnergy, 10000.0);
      return (int)(value * factor);
   }

   private int standardizeDistanceValue(int value) {
      double maxEnergy = this.property.maxEnergyProperty().get();
      double maxDistance = this.property.maxDistanceProperty().get();
      double factor = maxEnergy / Math.max(maxDistance, 10000.0);
      return (int)(value * factor);
   }

   private void addLabelOnTop(Data<String, Number> dataItem, StringProperty unitProperty, int value) {
      dataItem.nodeProperty().addListener((ov, oldNode, newNode) -> {
         SimpleStringProperty valueProperty = new SimpleStringProperty();
         String formattedValue = this.convertToKiloAndFormat(value);
         valueProperty.set(formattedValue);
         this.addLabelOnTop(newNode, valueProperty, unitProperty);
      });
   }

   private String convertToKiloAndFormat(Number value) {
      String formattedValue = "0";
      if (value.intValue() >= 1000000) {
         formattedValue = this.zeroDecimalPlaces.format(value.doubleValue() / 1000.0);
      } else if (value.intValue() >= 100000) {
         formattedValue = this.oneDecimalPlace.format(value.doubleValue() / 1000.0);
      } else if (value.intValue() >= 10) {
         formattedValue = this.twoDecimalPlaces.format(value.doubleValue() / 1000.0);
      }

      return formattedValue;
   }

   private void addLabelOnTop(Node node, StringProperty valueProperty, StringProperty unitProperty) {
      BdText valueText = new BdText();
      valueText.setId("txtValue");
      valueText.textProperty().bind(valueProperty);
      valueText.getStyleClass().addAll("bd-font-size--13", "value-text");
      BdText unitText = new BdText();
      unitText.setId("txtUnit");
      unitText.textProperty().bind(unitProperty);
      unitText.getStyleClass().add("bd-font-size--13");
      TextFlow combinedText = new TextFlow(valueText, new BdText(System.lineSeparator()), unitText);
      combinedText.setTextAlignment(TextAlignment.CENTER);
      combinedText.setTranslateX(-5.0);
      node.parentProperty().addListener((ov1, oldParent, parent) -> {
         if (Objects.nonNull(parent) && !((Group)parent).getChildren().contains(combinedText)) {
            ObservableList<String> styleClassProperty = ((Group)parent).getChildren().get(((Group)parent).getChildren().size() - 1).getStyleClass();
            styleClassProperty.set(3, "info");
            combinedText.getStyleClass().addAll(styleClassProperty);
            ((Group)parent).getChildren().add(combinedText);
         }
      });
      node.boundsInParentProperty().addListener((ov1, oldBounds, bounds) -> this.refreshPositionValueLabel(combinedText, bounds));
   }

   private void refreshPositionValueLabel(TextFlow combinedText, Bounds bounds) {
      Node unitText = combinedText.getChildren().get(0);
      Node valueText = combinedText.getChildren().get(2);
      combinedText.setLayoutX(Math.round(bounds.getMinX() + bounds.getWidth() / 2.0 - Math.max(unitText.prefWidth(-1.0), valueText.prefWidth(-1.0)) / 2.0));
      combinedText.setLayoutY(Math.round(bounds.getMinY() - 40.0));
   }

   private void colorBars() {
      this.colorAndNameEnergyBars();
      this.colorAndNameDistanceBars();
   }

   private void setNodeId(int series, int index, String id) {
      Node node = this.chart.lookup(String.format(".chart-bar.series%d.data%d", series, index));
      if (node != null) {
         node.setId(id);
      }
   }

   private void setNodeStyle(int series, int index, String style) {
      Node node = this.chart.lookup(String.format(".chart-bar.series%d.data%d", series, index));
      if (node != null) {
         node.getStyleClass().add(style);
      }
   }

   private void setInfoNodeId(int series, int index, String id) {
      Node node = this.chart.lookup(String.format(".chart-bar.series%d.data%d.info", series, index));
      if (node != null) {
         node.setId(id);
      }
   }

   private void colorAndNameEnergyBars() {
      this.setNodeId(0, 0, "energy-bar-off");
      this.setNodeStyle(0, 0, "energy-bar-off");
      this.setInfoNodeId(0, 0, "energy-bar-off-info");

      for (int n = 1; n < this.property.getItems().size() - 1; n++) {
         this.setNodeId(0, n, String.format("energy-bar-mode%d", n));
         this.setNodeStyle(0, n, String.format("energy-bar-mode%d", n));
         this.setInfoNodeId(0, n, String.format("energy-bar-mode%d-info", n));
      }

      int index = this.property.getItems().size() - 1;
      this.setNodeId(0, index, "energy-bar-other");
      this.setNodeStyle(0, index, "energy-bar-other");
      this.setInfoNodeId(0, index, "energy-bar-other-info");
   }

   private void colorAndNameDistanceBars() {
      this.chart.lookupAll(".chart-bar.series1").forEach(bar -> bar.getStyleClass().add("distance-bar"));
      this.setNodeId(1, 0, "distance-bar-off");
      this.setInfoNodeId(1, 0, "distance-bar-off-info");

      for (int n = 1; n < this.property.getItems().size() - 1; n++) {
         this.setNodeId(1, n, String.format("distance-bar-mode%d", n));
         this.setInfoNodeId(1, n, String.format("distance-bar-mode%d-info", n));
      }

      int index = this.property.getItems().size() - 1;
      this.setNodeId(1, index, "distance-bar-other");
      this.setInfoNodeId(1, index, "distance-bar-other-info");
   }

   private void configureChart() {
      this.setGaps();
      this.hideYAxis();
      this.removeGrid();
      this.chart.setLegendVisible(false);
      this.chart.setAnimated(false);
   }

   private void setGaps() {
      this.chart.lookup(".bar-chart .chart-content .axis").setStyle("-fx-translate-x: -14.0");
      this.chart.setBarGap(14.0);
      this.chart.setCategoryGap(40.0);
   }

   private void hideYAxis() {
      this.chart.getYAxis().setTickLabelsVisible(false);
      this.chart.getYAxis().setOpacity(0.0);
   }

   private void removeGrid() {
      this.chart.lookup(".chart-horizontal-grid-lines").setStyle("-fx-stroke: transparent;");
      this.chart.lookup(".chart-vertical-grid-lines").setStyle("-fx-stroke: transparent;");
   }

   private void updatePanelSize() {
      double width = this.property.getItems().size() * 140.0 + 14.0;
      this.setMinSize(width, 390.0);
      this.setPrefSize(width, 390.0);
      this.setMaxSize(width, 390.0);
   }

   private void addStyleSheets() {
      this.getStylesheets().add(this.getClass().getResource("SupportModeChart.css").toExternalForm());
      this.getStylesheets().add(this.getClass().getResource("/css/main.css").toExternalForm());
   }

   public void cleanUp() {
      this.property.biggestValueProperty().removeListener(this.biggestValueChangeListener);
   }
}
