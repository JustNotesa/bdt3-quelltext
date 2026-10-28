package com.bosch.ebike.diagnostic.bdp.ui.common.report.json.table.contactinfo;

import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.table.Column;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.ArrayList;
import java.util.List;

public class TableColumnContactinfo extends Column {
   public static final String ITEM_TYPE = "contactinfo";
   @JsonProperty(value = "rows", required = true)
   private List<ContactRow> rows = new ArrayList<>();

   public TableColumnContactinfo() {
      super("contactinfo");
   }

   public TableColumnContactinfo addRow(ContactRow contactRow) {
      this.rows.add(contactRow);
      return this;
   }
}
