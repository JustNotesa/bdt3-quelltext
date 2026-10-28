package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc;

import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Map;
import org.apache.commons.lang3.StringUtils;
import org.apache.http.client.utils.URIBuilder;

public class ExternalSystemUrlFromJson {
   private String scheme;
   private String host;
   private String path;
   private Map<String, String> parameters;

   public String getScheme() {
      return this.scheme;
   }

   public void setScheme(String scheme) {
      this.scheme = scheme;
   }

   public String getHost() {
      return this.host;
   }

   public void setHost(String host) {
      this.host = host;
   }

   public String getPath() {
      return this.path;
   }

   public void setPath(String path) {
      this.path = path;
   }

   public Map<String, String> getParameters() {
      return this.parameters;
   }

   public void setParameters(Map<String, String> parameters) {
      this.parameters = parameters;
   }

   public URL toUrl() throws MalformedURLException, URISyntaxException {
      URIBuilder builder = new URIBuilder();
      builder.setScheme(this.getScheme());
      builder.setHost(this.getHost());
      String pathWithoutQuery = StringUtils.substringBefore(this.getPath(), "?");
      String query = StringUtils.substringAfter(this.getPath(), "?");
      builder.setPath(pathWithoutQuery);
      if (query != null && !query.isEmpty()) {
         builder.setCustomQuery(query);
      }

      return builder.build().toURL();
   }
}
