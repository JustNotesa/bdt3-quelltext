package com.bosch.ebike.diagnostic.bdp.ui.common.report.json.componenttest;

import com.fasterxml.jackson.annotation.JsonProperty;

public class TestNote {
   @JsonProperty(value = "type", required = true)
   private String type;
   @JsonProperty(value = "key", required = true)
   private String key;
   @JsonProperty(value = "content", required = true)
   private String content;

   public String getType() {
      return this.type;
   }

   public void setType(String type) {
      this.type = type;
   }

   public String getKey() {
      return this.key;
   }

   public void setKey(String key) {
      this.key = key;
   }

   public String getContent() {
      return this.content;
   }

   public void setContent(String content) {
      this.content = content;
   }
}
