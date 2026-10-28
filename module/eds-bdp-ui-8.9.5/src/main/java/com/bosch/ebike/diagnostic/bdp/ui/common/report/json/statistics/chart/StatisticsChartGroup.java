package com.bosch.ebike.diagnostic.bdp.ui.common.report.json.statistics.chart;

import com.fasterxml.jackson.annotation.JsonProperty;

public class StatisticsChartGroup {
   @JsonProperty(value = "legend", required = true)
   private String legend;
   @JsonProperty(value = "value1", required = true)
   private int value1;
   @JsonProperty(value = "unit1", required = true)
   private String unit1;
   @JsonProperty(value = "value1_legend_text", required = true)
   private String value1_legend_text;
   @JsonProperty(value = "value2", required = true)
   private int value2;
   @JsonProperty(value = "unit2", required = true)
   private String unit2;
   @JsonProperty(value = "value2_legend_text", required = true)
   private String value2_legend_text;

   public StatisticsChartGroup(
      @JsonProperty(value = "legend", required = true) String legend,
      @JsonProperty(value = "value1", required = true) int value1,
      @JsonProperty(value = "unit1", required = true) String unit1,
      @JsonProperty(value = "value1_legend_text", required = true) String value1_legend_text,
      @JsonProperty(value = "value2", required = true) int value2,
      @JsonProperty(value = "unit2", required = true) String unit2,
      @JsonProperty(value = "value2_legend_text", required = true) String value2_legend_text
   ) {
      this.legend = legend;
      this.value1 = value1;
      this.value1_legend_text = value1_legend_text;
      this.unit1 = unit1;
      this.value2 = value2;
      this.unit2 = unit2;
      this.value2_legend_text = value2_legend_text;
   }
}
