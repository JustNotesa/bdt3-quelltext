package com.bosch.ebike.diagnostic.bdp.ui.common.report.json.inspectionresult.checktable;

import com.fasterxml.jackson.annotation.JsonProperty;

public class InspectionresultTableRow {
   @JsonProperty(value = "description", required = true)
   private String description;
   @JsonProperty(value = "OK", required = true)
   private boolean ok;
   @JsonProperty(value = "NOK", required = true)
   private boolean nok;
   @JsonProperty(value = "repaired", required = true)
   private boolean repaired;

   public InspectionresultTableRow(
      @JsonProperty(value = "description", required = true) String description,
      @JsonProperty(value = "OK", required = true) boolean ok,
      @JsonProperty(value = "NOK", required = true) boolean nok,
      @JsonProperty(value = "repaired", required = true) boolean repaired
   ) {
      this.description = description;
      this.ok = ok;
      this.nok = nok;
      this.repaired = repaired;
   }
}
