package com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata;

public class SupportModeData {
   private String setting;
   private String shortName;
   private String longName;
   private String application;

   public SupportModeData(String setting, String shortName, String longName, String application) {
      this.setting = setting;
      this.shortName = shortName;
      this.longName = longName;
      this.application = application;
   }

   public String getSetting() {
      return this.setting;
   }

   public void setSetting(String setting) {
      this.setting = setting;
   }

   public String getShortName() {
      return this.shortName;
   }

   public void setShortName(String shortName) {
      this.shortName = shortName;
   }

   public String getLongName() {
      return this.longName;
   }

   public void setLongName(String longName) {
      this.longName = longName;
   }

   public String getApplication() {
      return this.application;
   }

   public void setApplication(String application) {
      this.application = application;
   }
}
