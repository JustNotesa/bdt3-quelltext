package com.bosch.ebike.diagnostic.bdp.ui.common.report.json.component.updateblock.updateblocktable;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import java.util.ArrayList;
import java.util.List;

public class UpdateblockTable {
   private static final String ITEM_TYPE = "table";
   @JsonProperty(value = "type", required = true)
   private String type = "table";
   @JsonInclude(Include.NON_NULL)
   @JsonProperty("header")
   private List<String> header;
   @JsonProperty(value = "rows", required = true)
   private List<UpdateblockTableRow> rows = new ArrayList<>();

   public UpdateblockTable setHeader(List<String> header) {
      this.header = header;
      return this;
   }

   public UpdateblockTable addRow(UpdateblockTableRow tableRow) {
      this.rows.add(tableRow);
      return this;
   }
}
