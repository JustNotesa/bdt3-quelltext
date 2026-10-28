package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.Objects;

@JsonIgnoreProperties(ignoreUnknown = true)
public class ComponentIssueDetails {
   private ComponentIssueDetails.Severity severity;
   private String name;
   private String description;
   private String measures;
   private boolean isAllowedToDelete;

   public String getMeasures() {
      return this.measures;
   }

   public void setMeasures(String measures) {
      this.measures = measures;
   }

   @Override
   public boolean equals(Object o) {
      if (this == o) {
         return true;
      } else if (o != null && this.getClass() == o.getClass()) {
         ComponentIssueDetails that = (ComponentIssueDetails)o;
         return this.isAllowedToDelete == that.isAllowedToDelete
            && this.severity == that.severity
            && Objects.equals(this.name, that.name)
            && Objects.equals(this.description, that.description)
            && Objects.equals(this.measures, that.measures);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return Objects.hash(this.severity, this.name, this.description, this.measures, this.isAllowedToDelete);
   }

   public String getName() {
      return this.name;
   }

   public void setName(String name) {
      this.name = name;
   }

   public String getDescription() {
      return this.description;
   }

   public void setDescription(String description) {
      this.description = description;
   }

   public ComponentIssueDetails.Severity getSeverity() {
      return this.severity;
   }

   public void setSeverity(ComponentIssueDetails.Severity severity) {
      this.severity = severity;
   }

   public boolean getIsAllowedToDelete() {
      return this.isAllowedToDelete;
   }

   public void setIsAllowedToDelete(boolean isAllowedToDelete) {
      this.isAllowedToDelete = isAllowedToDelete;
   }

   public enum Severity {
      CRITICAL_ERROR,
      ERROR,
      WARNING,
      INFO;
   }
}
