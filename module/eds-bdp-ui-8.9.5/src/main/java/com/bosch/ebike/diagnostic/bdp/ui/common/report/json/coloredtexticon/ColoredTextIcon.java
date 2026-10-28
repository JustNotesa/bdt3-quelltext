package com.bosch.ebike.diagnostic.bdp.ui.common.report.json.coloredtexticon;

import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.base.ReportContent;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.component.table.TableComponentColumnBase;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({"type", "level", "text"})
public class ColoredTextIcon extends ReportContent implements TableComponentColumnBase {
   public static final String ITEM_TYPE = "colored-text-icon";
   @JsonProperty(value = "level", required = true)
   private TextIconLevel level;
   @JsonProperty(value = "text", required = true)
   private String text;

   public ColoredTextIcon(@JsonProperty(value = "text", required = true) String text, @JsonProperty(value = "level", required = true) TextIconLevel level) {
      super("colored-text-icon");
      this.text = text;
      this.level = level;
   }
}
