package com.bosch.ebike.diagnostic.bdp.ui.common.report.json.table.subheadline;

import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.table.Column;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

@JsonPropertyOrder({"type", "image_right", "text", "line", "image_left", "special_state"})
public class TableColumnSubheadline extends Column {
   public static final String ITEM_TYPE = "subheadline";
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

   public TableColumnSubheadline(@JsonProperty(value = "text", required = true) String text, @JsonProperty(value = "line", required = true) String line) {
      super("subheadline");
      this.text = text;
      this.line = line;
   }

   public TableColumnSubheadline setImageLeft(String imageLeft) {
      this.imageLeft = imageLeft;
      return this;
   }

   public TableColumnSubheadline setImageRight(String imageRight) {
      this.imageRight = imageRight;
      return this;
   }

   public TableColumnSubheadline setSpecialState(String specialState) {
      this.specialState = specialState;
      return this;
   }

   public String getText() {
      return this.text;
   }

   public String getLine() {
      return this.line;
   }

   public String getImageLeft() {
      return this.imageLeft;
   }

   public String getImageRight() {
      return this.imageRight;
   }

   public String getSpecialState() {
      return this.specialState;
   }
}
