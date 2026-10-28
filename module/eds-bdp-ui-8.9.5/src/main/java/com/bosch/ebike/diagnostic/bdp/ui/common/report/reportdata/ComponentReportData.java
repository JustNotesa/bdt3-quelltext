package com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata;

import java.util.LinkedHashMap;
import java.util.Map;
import org.apache.commons.lang3.StringUtils;

public class ComponentReportData {
   private Map<String, String> componentDataMap = new LinkedHashMap<>();
   String enocdedComponentImage;
   String componentName;
   String updateAvailable;
   String specialState;
   ErrorCodeReportData errorCodeReportData;

   public ComponentReportData(String componentName) {
      this.componentName = componentName;
   }

   public String getEncodedComponentImage() {
      return this.enocdedComponentImage;
   }

   public void setEncodedComponentImage(String enocdedComponentImage) {
      this.enocdedComponentImage = enocdedComponentImage;
   }

   public String getComponentName() {
      return this.componentName;
   }

   public void setComponentName(String componentName) {
      this.componentName = componentName;
   }

   public String getSpecialState() {
      return this.specialState;
   }

   public void setSpecialState(String specialState) {
      this.specialState = specialState;
   }

   public ErrorCodeReportData getErrorCodeReportData() {
      return this.errorCodeReportData;
   }

   public void setErrorCodeReportData(ErrorCodeReportData errorCodeReportData) {
      this.errorCodeReportData = errorCodeReportData;
   }

   public String getUpdateAvailable() {
      return this.updateAvailable;
   }

   public void setUpdateAvailable(String updateAvailable) {
      this.updateAvailable = updateAvailable;
   }

   public Map<String, String> getComponentDataMap() {
      return this.componentDataMap;
   }

   public void setComponentDataMap(Map<String, String> componentData) {
      this.componentDataMap = componentData;
   }

   public String getComponentNameAndUpdateText() {
      StringBuilder sb = new StringBuilder();
      sb.append(this.componentName);
      sb.append(" ");
      if (StringUtils.isNotEmpty(this.updateAvailable)) {
         sb.append("(");
         sb.append(this.updateAvailable);
         sb.append(")");
      }

      return sb.toString();
   }
}
