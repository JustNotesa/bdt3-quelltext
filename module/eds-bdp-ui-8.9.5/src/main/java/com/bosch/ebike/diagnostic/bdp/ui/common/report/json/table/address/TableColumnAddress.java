package com.bosch.ebike.diagnostic.bdp.ui.common.report.json.table.address;

import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.base.EditableText;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.table.Column;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({"type", "name", "street", "city"})
public class TableColumnAddress extends Column {
   public static final String ITEM_TYPE = "address";
   @JsonProperty(value = "name", required = true)
   private EditableText name;
   @JsonProperty(value = "street", required = true)
   private EditableText street;
   @JsonProperty(value = "city", required = true)
   private EditableText city;

   public TableColumnAddress(
      @JsonProperty(value = "name", required = true) EditableText name,
      @JsonProperty(value = "street", required = true) EditableText street,
      @JsonProperty(value = "city", required = true) EditableText city
   ) {
      super("address");
      this.name = name;
      this.street = street;
      this.city = city;
   }
}
