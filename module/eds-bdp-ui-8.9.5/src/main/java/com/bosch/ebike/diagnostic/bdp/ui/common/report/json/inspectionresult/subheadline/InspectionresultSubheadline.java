package com.bosch.ebike.diagnostic.bdp.ui.common.report.json.inspectionresult.subheadline;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

@JsonPropertyOrder({"type", "text", "line", "image_left", "image_right", "special_state"})
public class InspectionresultSubheadline {
   private final String ITEM_TYPE = "subheadline";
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

   public InspectionresultSubheadline(@JsonProperty(value = "text", required = true) String text, @JsonProperty(value = "line", required = true) String line) {
      this.text = text;
      this.line = line;
   }

   public InspectionresultSubheadline setImageLeft(String imageLeft) {
      this.imageLeft = imageLeft;
      return this;
   }

   public InspectionresultSubheadline setImageRight(String imageRight) {
      this.imageRight = imageRight;
      return this;
   }

   public InspectionresultSubheadline setSpecialState(String specialState) {
      this.specialState = specialState;
      return this;
   }
}
