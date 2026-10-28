package com.bosch.ebike.diagnostic.bdp.ui.view.report.json.componenttest;

import com.bosch.ebike.diagnostic.bdp.ui.reports.componenttest.ActuatorTestResultsReportData;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

public class TestRow {
   @JsonProperty(value = "label", required = false)
   private String label;
   @JsonProperty(value = "key", required = true)
   private String key;
   @JsonProperty(value = "value", required = true)
   private String value;
   @JsonInclude(Include.NON_NULL)
   @JsonProperty("result")
   private ActuatorTestResultsReportData.TestResultType result;

   public String getLabel() {
      return this.label;
   }

   public void setLabel(String label) {
      this.label = label;
   }

   public String getKey() {
      return this.key;
   }

   public void setKey(String key) {
      this.key = key;
   }

   public String getValue() {
      return this.value;
   }

   public void setValue(String value) {
      this.value = value;
   }

   public ActuatorTestResultsReportData.TestResultType getResult() {
      return this.result;
   }

   public void setResult(ActuatorTestResultsReportData.TestResultType result) {
      this.result = result;
   }
}
