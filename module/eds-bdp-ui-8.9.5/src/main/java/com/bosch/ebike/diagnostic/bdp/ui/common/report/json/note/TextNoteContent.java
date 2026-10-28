package com.bosch.ebike.diagnostic.bdp.ui.common.report.json.note;

import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.base.EditableText;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.base.ReportContent;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({"type", "textnote"})
public class TextNoteContent extends ReportContent {
   public static final String ITEM_TYPE = "textnote";
   @JsonProperty(value = "text", required = true)
   private EditableText text;

   public TextNoteContent(@JsonProperty(value = "text", required = true) EditableText text) {
      super("textnote");
      this.text = text;
   }
}
