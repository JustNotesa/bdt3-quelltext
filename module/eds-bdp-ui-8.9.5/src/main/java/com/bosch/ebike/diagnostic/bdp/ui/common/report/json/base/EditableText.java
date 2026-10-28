package com.bosch.ebike.diagnostic.bdp.ui.common.report.json.base;

import com.fasterxml.jackson.annotation.JsonProperty;

public class EditableText {
   @JsonProperty(value = "text", required = true)
   private String text;
   @JsonProperty(value = "editable", required = true)
   private Boolean editable;

   public EditableText(@JsonProperty(value = "text", required = true) String text, @JsonProperty(value = "editable", required = true) Boolean editable) {
      this.text = text;
      this.editable = editable;
   }
}
