package com.bosch.ebike.diagnostic.bdp.ui.common.report.json.componenttest;

import com.fasterxml.jackson.annotation.JsonProperty;

public class TestDescription {
   @JsonProperty(value = "type", required = true)
   private String type = "testDescription";
   @JsonProperty(value = "content", required = true)
   private String content;

   public String getType() {
      return this.type;
   }

   public void setType(String type) {
      this.type = type;
   }

   public String getContent() {
      return this.content;
   }

   public void setContent(String content) {
      this.content = content;
   }
}
