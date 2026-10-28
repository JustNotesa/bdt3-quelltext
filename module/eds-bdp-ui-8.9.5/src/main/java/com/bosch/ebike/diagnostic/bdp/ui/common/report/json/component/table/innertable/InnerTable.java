package com.bosch.ebike.diagnostic.bdp.ui.common.report.json.component.table.innertable;

import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.component.table.TableComponentColumnBase;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.ArrayList;
import java.util.List;

public class InnerTable implements TableComponentColumnBase {
   public static final String ITEM_TYPE = "table";
   @JsonProperty(value = "type", required = true)
   private String type = "table";
   @JsonProperty(value = "rows", required = true)
   private List<InnerTableRow> rows = new ArrayList<>();

   public InnerTable addRow(InnerTableRow tableRow) {
      this.rows.add(tableRow);
      return this;
   }

   public List<InnerTableRow> getRows() {
      return this.rows;
   }
}
