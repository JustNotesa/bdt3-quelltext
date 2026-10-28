package com.bosch.ebike.diagnostic.bdp.ui.common.report.json.textblock;

import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.base.ReportContent;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.textblock.subheadline.SubheadlineTextblockContent;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.textblock.text.TextTextblockContent;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({"type", "subheadline", "text"})
public class TextblockContent extends ReportContent {
   public static final String ITEM_TYPE = "textblock";
   @JsonProperty(value = "subheadline", required = true)
   private SubheadlineTextblockContent subheadline;
   @JsonProperty(value = "text", required = true)
   private TextTextblockContent text;

   public TextblockContent(
      @JsonProperty(value = "subheadline", required = true) SubheadlineTextblockContent subheadline,
      @JsonProperty(value = "text", required = true) TextTextblockContent text
   ) {
      super("textblock");
      this.subheadline = subheadline;
      this.text = text;
   }
}
