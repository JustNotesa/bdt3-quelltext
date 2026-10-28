package com.bosch.ebike.diagnostic.bdp.ui.common.report.json.component.table;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import java.util.ArrayList;
import java.util.List;

public class TableComponentBlockRow {
   @JsonProperty(value = "columns", required = true)
   private List<TableComponentColumnBase> columns = new ArrayList<>();
   @JsonInclude(Include.NON_NULL)
   @JsonProperty("moreWidth")
   private Boolean moreWidth;

   public TableComponentBlockRow addColumn(TableComponentColumnBase tableColumn) {
      this.columns.add(tableColumn);
      return this;
   }

   public void setMoreWidth(Boolean moreWidth) {
      this.moreWidth = moreWidth;
   }
}
