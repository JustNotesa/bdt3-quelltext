package com.bosch.ebike.diagnostic.bdp.ui.common.report.json.title;

import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.base.ReportContent;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

@JsonPropertyOrder({"type", "title", "subtitle1", "subtitle2"})
public class TitleContent extends ReportContent {
   public static final String ITEM_TYPE = "title";
   @JsonProperty(value = "title", required = true)
   private String title;
   @JsonInclude(Include.NON_NULL)
   @JsonProperty("subtitle1")
   private String subtitle1;
   @JsonInclude(Include.NON_NULL)
   @JsonProperty("subtitle2")
   private String subtitle2;

   public TitleContent(@JsonProperty(value = "title", required = true) String title) {
      super("title");
      this.title = title;
   }

   public TitleContent setSubtitle1(String subtitle1) {
      this.subtitle1 = subtitle1;
      return this;
   }

   public TitleContent setSubtitle2(String subtitle2) {
      this.subtitle2 = subtitle2;
      return this;
   }
}
