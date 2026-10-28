package com.bosch.ebike.diagnostic.bdp.ui.application;

public class ApplicationSettings {
   private static String httpPluginSettings;

   private ApplicationSettings() {
   }

   public static String getHttpPluginSettings() {
      return httpPluginSettings;
   }

   public static void setHttpPluginSettings(String httpPluginSettings) {
      ApplicationSettings.httpPluginSettings = httpPluginSettings;
   }
}
