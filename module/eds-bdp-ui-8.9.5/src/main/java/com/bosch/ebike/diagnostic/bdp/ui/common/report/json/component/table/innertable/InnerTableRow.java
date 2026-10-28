package com.bosch.ebike.diagnostic.bdp.ui.common.report.json.component.table.innertable;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import java.util.ArrayList;
import java.util.List;

public class InnerTableRow {
   @JsonProperty(value = "columns", required = true)
   private List<String> columns = new ArrayList<>();
   @JsonInclude(Include.NON_NULL)
   @JsonProperty("moreWidth")
   private Boolean moreWidth;

   public InnerTableRow addColumn(String column) {
      this.columns.add(column);
      return this;
   }

   public List<String> getColumns() {
      return this.columns;
   }

   public void setMoreWidth(Boolean moreWidth) {
      this.moreWidth = moreWidth;
   }
}
