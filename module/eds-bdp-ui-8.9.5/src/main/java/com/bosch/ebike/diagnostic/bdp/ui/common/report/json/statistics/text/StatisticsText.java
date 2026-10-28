package com.bosch.ebike.diagnostic.bdp.ui.common.report.json.statistics.text;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({"type", "text"})
public class StatisticsText {
   @JsonProperty(value = "type", required = true)
   private String type = "text";
   @JsonProperty(value = "text", required = true)
   private String text;

   public StatisticsText(@JsonProperty(value = "text", required = true) String text) {
      this.text = text;
   }
}
