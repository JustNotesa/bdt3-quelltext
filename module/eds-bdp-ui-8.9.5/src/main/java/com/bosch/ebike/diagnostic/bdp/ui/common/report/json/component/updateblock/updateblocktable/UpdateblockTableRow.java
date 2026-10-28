package com.bosch.ebike.diagnostic.bdp.ui.common.report.json.component.updateblock.updateblocktable;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.ArrayList;
import java.util.List;

public class UpdateblockTableRow {
   @JsonProperty(value = "columns", required = true)
   private List<String> columns = new ArrayList<>();

   public UpdateblockTableRow addColumn(String column) {
      this.columns.add(column);
      return this;
   }
}
