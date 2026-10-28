package com.bosch.ebike.diagnostic.bdp.ui.common.report.json.base;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({"flowAppIcon", "flowAppQrCode", "headline", "text"})
public class Footer extends ReportContent {
   public static final String ITEM_TYPE = "flowApp";
   @JsonProperty(value = "headline", required = true)
   private String headline;
   @JsonProperty(value = "text", required = true)
   private String text;

   public Footer(@JsonProperty(value = "headline", required = true) String headline, @JsonProperty(value = "text", required = true) String text) {
      super("flowApp");
      this.headline = headline;
      this.text = text;
   }

   public String getHeadline() {
      return this.headline;
   }

   public String getText() {
      return this.text;
   }
}
