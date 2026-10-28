package com.bosch.ebike.diagnostic.bdp.ui.common.report.json.textblock.subheadline;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

@JsonPropertyOrder({"type", "image_right", "text", "line", "image_left", "special_state"})
public class SubheadlineTextblockContent {
   @JsonProperty(value = "type", required = true)
   private String type = "subheadline";
   @JsonProperty(value = "text", required = true)
   private String text;
   @JsonProperty(value = "line", required = true)
   private String line;
   @JsonInclude(Include.NON_NULL)
   @JsonProperty("image_left")
   private String imageLeft;
   @JsonInclude(Include.NON_NULL)
   @JsonProperty("image_right")
   private String imageRight;
   @JsonInclude(Include.NON_NULL)
   @JsonProperty("special_state")
   private String specialState;

   public SubheadlineTextblockContent(@JsonProperty(value = "text", required = true) String text, @JsonProperty(value = "line", required = true) String line) {
      this.text = text;
      this.line = line;
   }

   public SubheadlineTextblockContent setImageLeft(String imageLeft) {
      this.imageLeft = imageLeft;
      return this;
   }

   public SubheadlineTextblockContent setImageRight(String imageRight) {
      this.imageRight = imageRight;
      return this;
   }

   public SubheadlineTextblockContent setSpecialState(String specialState) {
      this.specialState = specialState;
      return this;
   }
}
