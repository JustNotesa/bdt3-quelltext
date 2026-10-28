package com.bosch.ebike.diagnostic.bdp.ui.common.report.json.callout;

import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.base.EditableText;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.base.ReportContent;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({"type", "level", "text"})
public class CalloutContent extends ReportContent {
   public static final String ITEM_TYPE = "callout";
   @JsonProperty(value = "level", required = true)
   private CalloutLevel level;
   @JsonProperty(value = "text", required = true)
   private EditableText text;

   public CalloutContent(@JsonProperty(value = "level", required = true) CalloutLevel level, @JsonProperty(value = "text", required = true) EditableText text) {
      super("callout");
      this.level = level;
      this.text = text;
   }

   public CalloutContent(CalloutLevel level, String textString) {
      this(level, new EditableText(textString, false));
   }
}
