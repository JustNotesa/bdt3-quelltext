package com.bosch.ebike.diagnostic.bdp.ui.common.report.json.component.updateblock;

import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.component.ComponentBlock;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.component.updateblock.subheadline.UpdateblockSubheadline;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.component.updateblock.updateblocktable.UpdateblockTable;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({"type", "subheadline", "table"})
public class UpdateblockComponentBlock extends ComponentBlock {
   public static final String ITEM_TYPE = "updateblock";
   @JsonProperty(value = "subheadline", required = true)
   private UpdateblockSubheadline subheadline;
   @JsonProperty(value = "table", required = true)
   private UpdateblockTable table;

   public UpdateblockComponentBlock(
      @JsonProperty(value = "subheadline", required = true) UpdateblockSubheadline subheadline,
      @JsonProperty(value = "table", required = true) UpdateblockTable table
   ) {
      super("updateblock");
      this.subheadline = subheadline;
      this.table = table;
   }
}
