package com.bosch.ebike.diagnostic.base.domain.obc.service.urls;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.ExternalSystemUrlFromJson;
import java.util.Map;

class ExternalSystemUrlsFromJson {
   private String version;
   private String pki;
   private Map<String, ExternalSystemUrlFromJson> urls;

   public String getVersion() {
      return this.version;
   }

   public String getPki() {
      return this.pki;
   }

   public void setVersion(String version) {
      this.version = version;
   }

   public Map<String, ExternalSystemUrlFromJson> getUrls() {
      return this.urls;
   }

   public void setUrls(Map<String, ExternalSystemUrlFromJson> urls) {
      this.urls = urls;
   }
}
