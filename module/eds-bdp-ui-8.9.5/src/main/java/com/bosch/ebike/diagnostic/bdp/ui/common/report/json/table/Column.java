package com.bosch.ebike.diagnostic.bdp.ui.common.report.json.table;

import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.table.address.TableColumnAddress;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.table.contactinfo.TableColumnContactinfo;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.table.subheadline.TableColumnSubheadline;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.annotation.JsonSubTypes.Type;
import com.fasterxml.jackson.annotation.JsonTypeInfo.As;
import com.fasterxml.jackson.annotation.JsonTypeInfo.Id;

@JsonTypeInfo(use = Id.NAME, include = As.EXISTING_PROPERTY, property = "type")
@JsonSubTypes(
   {
         @Type(value = TableColumnSubheadline.class, name = "subheadline"),
         @Type(value = TableColumnAddress.class, name = "address"),
         @Type(value = TableColumnContactinfo.class, name = "contactinfo")
   }
)
public abstract class Column {
   @JsonProperty(value = "type", required = true)
   private String type;

   protected Column(@JsonProperty(value = "type", required = true) String type) {
      this.type = type;
   }
}
