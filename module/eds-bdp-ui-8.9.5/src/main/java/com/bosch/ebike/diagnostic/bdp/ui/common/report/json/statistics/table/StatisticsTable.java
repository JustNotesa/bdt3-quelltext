package com.bosch.ebike.diagnostic.bdp.ui.common.report.json.statistics.table;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.ArrayList;
import java.util.List;

public class StatisticsTable {
   @JsonProperty(value = "type", required = true)
   private String type = "table";
   @JsonProperty(value = "rows", required = true)
   private List<StatisticsTableRow> rows = new ArrayList<>();

   public StatisticsTable addRow(StatisticsTableRow row) {
      this.rows.add(row);
      return this;
   }
}
