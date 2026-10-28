package com.bosch.ebike.diagnostic.bdp.ui.common.report.json.statistics.subheadline;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

@JsonPropertyOrder({"type", "image_left", "image_right", "text", "line", "special_state"})
public class StatisticsSubheadline {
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

   public StatisticsSubheadline(@JsonProperty(value = "text", required = true) String text, @JsonProperty(value = "line", required = true) String line) {
      this.text = text;
      this.line = line;
   }

   public StatisticsSubheadline setImageLeft(String imageLeft) {
      this.imageLeft = imageLeft;
      return this;
   }

   public StatisticsSubheadline setImageRight(String imageRight) {
      this.imageRight = imageRight;
      return this;
   }

   public StatisticsSubheadline setSpecialState(String specialState) {
      this.specialState = specialState;
      return this;
   }
}
