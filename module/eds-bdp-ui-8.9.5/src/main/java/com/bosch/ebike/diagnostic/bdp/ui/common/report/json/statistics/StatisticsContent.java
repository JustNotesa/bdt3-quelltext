package com.bosch.ebike.diagnostic.bdp.ui.common.report.json.statistics;

import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.base.ReportContent;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.statistics.chart.StatisticsChart;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.statistics.subheadline.StatisticsSubheadline;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.statistics.table.StatisticsTable;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.statistics.text.StatisticsText;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

@JsonPropertyOrder({"type", "subheadline", "text", "table", "chart"})
public class StatisticsContent extends ReportContent {
   public static final String ITEM_TYPE = "statistics";
   @JsonProperty(value = "subheadline", required = true)
   private StatisticsSubheadline subheadline;
   @JsonProperty(value = "chart", required = true)
   private StatisticsChart chart;
   @JsonInclude(Include.NON_NULL)
   @JsonProperty("text")
   private StatisticsText text;
   @JsonInclude(Include.NON_NULL)
   @JsonProperty("table")
   private StatisticsTable table;

   public StatisticsContent(
      @JsonProperty(value = "subheadline", required = true) StatisticsSubheadline subheadline,
      @JsonProperty(value = "chart", required = true) StatisticsChart chart
   ) {
      super("statistics");
      this.subheadline = subheadline;
      this.chart = chart;
   }

   public StatisticsContent setText(StatisticsText text) {
      this.text = text;
      return this;
   }

   public StatisticsContent setTable(StatisticsTable table) {
      this.table = table;
      return this;
   }

   public StatisticsChart getChart() {
      return this.chart;
   }
}
