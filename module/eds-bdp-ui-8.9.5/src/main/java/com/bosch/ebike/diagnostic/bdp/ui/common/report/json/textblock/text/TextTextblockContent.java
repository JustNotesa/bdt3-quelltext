package com.bosch.ebike.diagnostic.bdp.ui.common.report.json.textblock.text;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({"type", "text"})
public class TextTextblockContent {
   @JsonProperty(value = "type", required = true)
   private String type = "text";
   @JsonProperty(value = "text", required = true)
   private String text;

   public TextTextblockContent(@JsonProperty(value = "text", required = true) String text) {
      this.text = text;
   }
}
