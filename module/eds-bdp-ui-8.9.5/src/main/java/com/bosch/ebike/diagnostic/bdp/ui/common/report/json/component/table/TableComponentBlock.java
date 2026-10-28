package com.bosch.ebike.diagnostic.bdp.ui.common.report.json.component.table;

import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.component.ComponentBlock;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import java.util.ArrayList;
import java.util.List;

@JsonPropertyOrder("type, header, rows")
public class TableComponentBlock extends ComponentBlock {
   public static final String ITEM_TYPE = "table";
   @JsonInclude(Include.NON_NULL)
   @JsonProperty("header")
   private List<String> header;
   @JsonProperty(value = "rows", required = true)
   private List<TableComponentBlockRow> rows = new ArrayList<>();

   public TableComponentBlock() {
      super("table");
   }

   public TableComponentBlock addRow(TableComponentBlockRow tableRow) {
      this.rows.add(tableRow);
      return this;
   }

   public TableComponentBlock setHeader(List<String> header) {
      this.header = header;
      return this;
   }
}
