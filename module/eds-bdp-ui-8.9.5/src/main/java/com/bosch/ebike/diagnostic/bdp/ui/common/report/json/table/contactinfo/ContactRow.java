package com.bosch.ebike.diagnostic.bdp.ui.common.report.json.table.contactinfo;

import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.base.EditableText;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({"type", "value"})
public class ContactRow {
   @JsonProperty(value = "type", required = true)
   private EditableText type;
   @JsonProperty(value = "value", required = true)
   private EditableText value;

   public ContactRow(@JsonProperty(value = "type", required = true) EditableText type, @JsonProperty(value = "value", required = true) EditableText value) {
      this.type = type;
      this.value = value;
   }
}
