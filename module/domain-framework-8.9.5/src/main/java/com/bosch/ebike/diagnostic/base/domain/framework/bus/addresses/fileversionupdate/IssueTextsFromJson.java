package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.fileversionupdate;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.ComponentIssueDetails;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.LinkedHashMap;
import java.util.Map;

@JsonIgnoreProperties(ignoreUnknown = true)
public class IssueTextsFromJson {
   private String version;
   private IssueTextsFromJson.IssueJsonFileType type;
   private String locale;
   private Map<String, ComponentIssueDetails> issues = new LinkedHashMap<>();

   public String getVersion() {
      return this.version;
   }

   public void setVersion(String version) {
      this.version = version;
   }

   public IssueTextsFromJson.IssueJsonFileType getType() {
      return this.type;
   }

   public void setType(IssueTextsFromJson.IssueJsonFileType type) {
      this.type = type;
   }

   public Map<String, ComponentIssueDetails> getIssues() {
      return this.issues;
   }

   public void setIssues(Map<String, ComponentIssueDetails> newIssues) {
      this.issues.clear();
      newIssues.keySet().stream().forEach(key -> this.issues.put(key.trim(), newIssues.get(key)));
   }

   public String getLocale() {
      return this.locale;
   }

   public void setLocale(String locale) {
      this.locale = locale;
   }

   public enum IssueJsonFileType {
      IBD,
      OEM,
      SP;
   }
}
