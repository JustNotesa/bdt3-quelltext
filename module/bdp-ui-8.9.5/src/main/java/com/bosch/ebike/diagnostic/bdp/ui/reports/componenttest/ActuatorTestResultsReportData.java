package com.bosch.ebike.diagnostic.bdp.ui.reports.componenttest;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;

public class ActuatorTestResultsReportData {
   private final Map<String, Pair<String, ActuatorTestResultsReportData.TestResultType>> testResults = new LinkedHashMap<>();
   private String enocdedComponentImage;
   private String componentName;
   private String productName;
   private String overallTestName;
   private String noteTitle;
   private String note;
   private String description;
   private String labelFirstColumn;

   public String getEnocdedComponentImage() {
      return this.enocdedComponentImage;
   }

   public void setEnocdedComponentImage(String enocdedComponentImage) {
      this.enocdedComponentImage = enocdedComponentImage;
   }

   public String getComponentName() {
      return this.componentName;
   }

   public void setComponentName(String componentName) {
      this.componentName = componentName;
   }

   public String getProductName() {
      return this.productName;
   }

   public void setProductName(String productName) {
      this.productName = productName;
   }

   public String getDescription() {
      return this.description;
   }

   public void setDescription(String description) {
      this.description = description;
   }

   public String getNoteTitle() {
      return this.noteTitle;
   }

   public void setNoteTitle(String noteTitle) {
      this.noteTitle = noteTitle;
   }

   public String getNote() {
      return this.note;
   }

   public void setNote(String note) {
      this.note = note;
   }

   public String getOverallTestName() {
      return this.overallTestName;
   }

   public void setOverallTestName(String overallTestName) {
      this.overallTestName = overallTestName;
   }

   public void addTestEntry(String testName, String testResultText, ActuatorTestResultsReportData.TestResultType resultType) {
      this.testResults.put(testName, new Pair<>(testResultText, resultType));
   }

   public Map<String, Pair<String, ActuatorTestResultsReportData.TestResultType>> getTestResults() {
      return this.testResults;
   }

   public String getLabelFirstColumn() {
      return this.labelFirstColumn;
   }

   public void setLabelFirstColumn(String labelFirstColumn) {
      this.labelFirstColumn = labelFirstColumn;
   }

   public enum TestResultType {
      FAILURE,
      SUCCESS,
      SKIPPED;
   }
}
