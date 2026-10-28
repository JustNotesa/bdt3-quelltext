package com.bosch.ebike.diagnostic.bdp.ui.common.report.json.table;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.ArrayList;
import java.util.List;

public class TableRow {
   @JsonProperty(value = "columns", required = true)
   List<Column> columns = new ArrayList<>();

   public TableRow addColumn(Column entry) {
      this.columns.add(entry);
      return this;
   }

   public List<Column> getColumns() {
      return this.columns;
   }
}
