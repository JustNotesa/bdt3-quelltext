package com.bosch.ebike.diagnostic.bdp.ui.common.report.json.statistics.table;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.ArrayList;
import java.util.List;

public class StatisticsTableRow {
   @JsonProperty(value = "columns", required = true)
   private List<String> columns = new ArrayList<>();

   public StatisticsTableRow addColumn(String column) {
      this.columns.add(column);
      return this;
   }
}
