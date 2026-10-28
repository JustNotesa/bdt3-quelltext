package com.bosch.ebike.diagnostic.bdp.ui.common.report.json.table;

import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.base.ReportContent;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import java.util.ArrayList;
import java.util.List;

@JsonPropertyOrder({"type", "rows"})
public class TableContent extends ReportContent {
   public static final String ITEM_TYPE = "table";
   @JsonProperty(value = "rows", required = true)
   List<TableRow> rows = new ArrayList<>();

   public TableContent() {
      super("table");
   }

   public TableContent addRow(TableRow entry) {
      this.rows.add(entry);
      return this;
   }

   public List<TableRow> getRows() {
      return this.rows;
   }
}
