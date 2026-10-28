package com.bosch.ebike.diagnostic.bdp.ui.common.report.json.component;

import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.component.subheadline.SubheadlineComponentBlock;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.component.table.TableComponentBlock;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.component.updateblock.UpdateblockComponentBlock;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.annotation.JsonSubTypes.Type;
import com.fasterxml.jackson.annotation.JsonTypeInfo.As;
import com.fasterxml.jackson.annotation.JsonTypeInfo.Id;

@JsonTypeInfo(use = Id.NAME, include = As.EXISTING_PROPERTY, property = "type")
@JsonSubTypes(
   {
         @Type(value = SubheadlineComponentBlock.class, name = "subheadline"),
         @Type(value = TableComponentBlock.class, name = "table"),
         @Type(value = UpdateblockComponentBlock.class, name = "updateblock")
   }
)
public abstract class ComponentBlock {
   @JsonProperty(value = "type", required = true)
   private String type;

   public ComponentBlock(@JsonProperty(value = "type", required = true) String type) {
      this.type = type;
   }
}
