package com.bosch.ebike.diagnostic.bdp.ui.common.report.json.inspectionresult;

import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.base.ReportContent;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.inspectionresult.checktable.InspectionresultTable;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.inspectionresult.subheadline.InspectionresultSubheadline;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({"type", "subheadline", "checktable"})
public class InspectionresultContent extends ReportContent {
   public static final String ITEM_TYPE = "inspectionresult";
   @JsonProperty(value = "subheadline", required = true)
   private InspectionresultSubheadline subheadline;
   @JsonProperty(value = "checktable", required = true)
   private InspectionresultTable checktable;

   public InspectionresultContent(
      @JsonProperty(value = "subheadline", required = true) InspectionresultSubheadline subheadline,
      @JsonProperty(value = "checktable", required = true) InspectionresultTable checktable
   ) {
      super("inspectionresult");
      this.subheadline = subheadline;
      this.checktable = checktable;
   }
}
