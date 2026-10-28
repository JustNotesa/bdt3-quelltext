package com.bosch.ebike.diagnostic.bdp.ui.common.report.json.supportmode;

import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.base.EditableText;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.base.ReportContent;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.component.ComponentBlock;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.note.TextNoteContent;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.ArrayList;
import java.util.List;

public class SupportModeContent extends ReportContent {
   public static final String ITEM_TYPE = "supportmodes";
   @JsonProperty(value = "supportModeTable", required = true)
   private List<ComponentBlock> supportModeTable = new ArrayList<>();
   @JsonProperty(value = "miscellaneous", required = true)
   private List<ComponentBlock> miscellaneous = new ArrayList<>();
   @JsonProperty(value = "supportModeTextNote", required = true)
   private TextNoteContent supportModeTextNote = new TextNoteContent(new EditableText("", false));

   public SupportModeContent() {
      super("supportmodes");
   }

   public SupportModeContent addSupportModeTable(ComponentBlock componentBlock) {
      this.supportModeTable.add(componentBlock);
      return this;
   }

   public SupportModeContent addMiscellaneous(ComponentBlock componentBlock) {
      this.miscellaneous.add(componentBlock);
      return this;
   }

   public void setSupportModeTextNote(TextNoteContent supportModeTextNote) {
      this.supportModeTextNote = supportModeTextNote;
   }
}
