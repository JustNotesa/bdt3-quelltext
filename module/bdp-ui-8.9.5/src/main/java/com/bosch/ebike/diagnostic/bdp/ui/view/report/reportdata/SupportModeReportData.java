package com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata;

import java.util.List;

public class SupportModeReportData {
   private String header;
   private String supportModesSettingHeader;
   private String supportModesShortNameHeader;
   private String supportModesLongNameHeader;
   private String supportModesApplicationHeader;
   private List<SupportModeData> supportModesDataList;
   private String supportModeModifiedText;
   private String startAssistanceModeLabel;
   private String startAssistanceMode;
   private String assistanceModeConfigLockedLabel;
   private String assistanceModeConfigLocked;
   private String addingAssistModesLockedLabel;
   private String addingAssistModesLocked;

   public String getHeader() {
      return this.header;
   }

   public void setHeader(String header) {
      this.header = header;
   }

   public String getSupportModesSettingHeader() {
      return this.supportModesSettingHeader;
   }

   public void setSupportModesSettingHeader(String supportModesSettingHeader) {
      this.supportModesSettingHeader = supportModesSettingHeader;
   }

   public String getSupportModesShortNameHeader() {
      return this.supportModesShortNameHeader;
   }

   public void setSupportModesShortNameHeader(String supportModesShortNameHeader) {
      this.supportModesShortNameHeader = supportModesShortNameHeader;
   }

   public String getSupportModesLongNameHeader() {
      return this.supportModesLongNameHeader;
   }

   public void setSupportModesLongNameHeader(String supportModesLongNameHeader) {
      this.supportModesLongNameHeader = supportModesLongNameHeader;
   }

   public String getSupportModesApplicationHeader() {
      return this.supportModesApplicationHeader;
   }

   public void setSupportModesApplicationHeader(String supportModesApplicationHeader) {
      this.supportModesApplicationHeader = supportModesApplicationHeader;
   }

   public List<SupportModeData> getSupportModesDataList() {
      return this.supportModesDataList;
   }

   public void setSupportModesDataList(List<SupportModeData> supportModesDataList) {
      this.supportModesDataList = supportModesDataList;
   }

   public String getStartAssistanceModeLabel() {
      return this.startAssistanceModeLabel;
   }

   public void setStartAssistanceModeLabel(String startAssistanceModeLabel) {
      this.startAssistanceModeLabel = startAssistanceModeLabel;
   }

   public String getStartAssistanceMode() {
      return this.startAssistanceMode;
   }

   public void setStartAssistanceMode(String startAssistanceMode) {
      this.startAssistanceMode = startAssistanceMode;
   }

   public String getAssistanceModeConfigLockedLabel() {
      return this.assistanceModeConfigLockedLabel;
   }

   public void setAssistanceModeConfigLockedLabel(String assistanceModeConfigLockedLabel) {
      this.assistanceModeConfigLockedLabel = assistanceModeConfigLockedLabel;
   }

   public String getAssistanceModeConfigLocked() {
      return this.assistanceModeConfigLocked;
   }

   public void setAssistanceModeConfigLocked(String assistanceModeConfigLocked) {
      this.assistanceModeConfigLocked = assistanceModeConfigLocked;
   }

   public String getAddingAssistModesLockedLabel() {
      return this.addingAssistModesLockedLabel;
   }

   public void setAddingAssistModesLockedLabel(String addingAssistModesLockedLabel) {
      this.addingAssistModesLockedLabel = addingAssistModesLockedLabel;
   }

   public String getAddingAssistModesLocked() {
      return this.addingAssistModesLocked;
   }

   public void setAddingAssistModesLocked(String addingAssistModesLocked) {
      this.addingAssistModesLocked = addingAssistModesLocked;
   }

   public String getSupportModeModifiedText() {
      return this.supportModeModifiedText;
   }

   public void setSupportModeModifiedText(String supportModeModifiedText) {
      this.supportModeModifiedText = supportModeModifiedText;
   }
}
