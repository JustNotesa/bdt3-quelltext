package com.bosch.ebike.diagnostic.bdp.ui.common.report.json.base;

import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.batterycharge.BatteryCharge;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.batterycharge.BatteryChargeTable;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.callout.CalloutContent;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.coloredtexticon.ColoredTextIcon;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.component.ComponentContent;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.inspectionresult.InspectionresultContent;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.note.TextNoteContent;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.statistics.StatisticsContent;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.supportmode.SupportModeContent;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.table.TableContent;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.textblock.TextblockContent;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.title.TitleContent;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.annotation.JsonSubTypes.Type;
import com.fasterxml.jackson.annotation.JsonTypeInfo.As;
import com.fasterxml.jackson.annotation.JsonTypeInfo.Id;

@JsonTypeInfo(use = Id.NAME, include = As.EXISTING_PROPERTY, property = "type")
@JsonSubTypes(
   {
         @Type(value = TitleContent.class, name = "title"),
         @Type(value = SupportModeContent.class, name = "supportmodes"),
         @Type(value = TableContent.class, name = "table"),
         @Type(value = ComponentContent.class, name = "component"),
         @Type(value = StatisticsContent.class, name = "statistics"),
         @Type(value = InspectionresultContent.class, name = "inspectionresult"),
         @Type(value = TextNoteContent.class, name = "textnote"),
         @Type(value = TextblockContent.class, name = "textblock"),
         @Type(value = CalloutContent.class, name = "callout"),
         @Type(value = BatteryChargeTable.class, name = "battery-charge-table"),
         @Type(value = BatteryCharge.class, name = "battery-charge"),
         @Type(value = ColoredTextIcon.class, name = "colored-text-icon"),
         @Type(value = Footer.class, name = "flowApp")
   }
)
public abstract class ReportContent {
   @JsonProperty(value = "type", required = true)
   private String type;

   public ReportContent(@JsonProperty(value = "type", required = true) String type) {
      this.type = type;
   }
}
