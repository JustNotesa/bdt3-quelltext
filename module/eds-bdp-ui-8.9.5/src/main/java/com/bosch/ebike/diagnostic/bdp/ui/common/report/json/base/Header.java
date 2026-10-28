package com.bosch.ebike.diagnostic.bdp.ui.common.report.json.base;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({"headline", "logo"})
public class Header {
   @JsonProperty(value = "logo", required = true)
   private String logo;
   @JsonProperty(value = "headline", required = true)
   private String headline;

   public Header(@JsonProperty(value = "logo", required = true) String logo, @JsonProperty(value = "headline", required = true) String headline) {
      this.logo = logo;
      this.headline = headline;
   }

   public String getLogo() {
      return this.logo;
   }

   public String getHeadline() {
      return this.headline;
   }
}
