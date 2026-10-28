package com.bosch.ebike.diagnostic.bdp.ui.common.report.json.inspectionresult.checktable;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import java.util.ArrayList;
import java.util.List;

@JsonPropertyOrder({"type", "header", "rows"})
public class InspectionresultTable {
   @JsonProperty(value = "type", required = true)
   private String type = "checktable";
   @JsonProperty(value = "header", required = true)
   private String header;
   @JsonProperty(value = "rows", required = true)
   private List<InspectionresultTableRow> rows;

   public InspectionresultTable(@JsonProperty(value = "header", required = true) String header) {
      this.header = header;
      this.rows = new ArrayList<>();
   }

   public InspectionresultTable addRow(InspectionresultTableRow row) {
      this.rows.add(row);
      return this;
   }
}
