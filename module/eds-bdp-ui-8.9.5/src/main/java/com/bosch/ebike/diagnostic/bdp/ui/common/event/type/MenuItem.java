package com.bosch.ebike.diagnostic.bdp.ui.common.event.type;

public enum MenuItem {
   HOME,
   DIAGNOSTIC,
   SERVICE_AND_REPORTS,
   CONFIGURATION,
   DIAGNOSTIC_OVERVIEW,
   DIAGNOSTIC_PROBLEM,
   ASSIST_MODES,
   SERVICE_INSPECTION,
   SERVICE_BOOK,
   REPORT_CUSTOMER,
   REPORT_DEALER,
   REPORT_MANUFACTURER,
   CONFIGURATION_EBIKE,
   CONFIGURATION_ADDITIONAL_COMPONENTS,
   PRODUCTION,
   CLOUD_SERVICES,
   OEM_CONFIGURATION,
   OEM_CONFIGURATION_OVERVIEW,
   HELP,
   SETTINGS,
   PROFILE,
   TOOL_UPDATE,
   TICKETING,
   SP_TICKETING,
   BCT;

   public boolean isHomeMenuButton() {
      return this == HOME;
   }

   public boolean isNavigationMenuButton() {
      return this == DIAGNOSTIC || this == SERVICE_AND_REPORTS || this == PRODUCTION || this == OEM_CONFIGURATION || this == CLOUD_SERVICES;
   }

   public boolean isBctMenuButton() {
      return this == BCT;
   }

   public MenuItem getNavigationMenuItem() {
      if (this.isDiagnosticSubNavigationMenuButton()) {
         return DIAGNOSTIC;
      } else if (this.isServiceAndReportsSubNavigationMenuButton()) {
         return SERVICE_AND_REPORTS;
      } else {
         return this.isConfigurationSubNavigationMenuButton() ? OEM_CONFIGURATION : null;
      }
   }

   public boolean isSubNavigationMenuButton() {
      return this.isDiagnosticSubNavigationMenuButton() || this.isServiceAndReportsSubNavigationMenuButton() || this.isConfigurationSubNavigationMenuButton();
   }

   public boolean isDiagnosticSubNavigationMenuButton() {
      return this == DIAGNOSTIC_OVERVIEW || this == DIAGNOSTIC_PROBLEM || this == CONFIGURATION || this == ASSIST_MODES;
   }

   public boolean isServiceAndReportsSubNavigationMenuButton() {
      return this == SERVICE_BOOK || this == SERVICE_INSPECTION || this == REPORT_CUSTOMER || this == REPORT_DEALER || this == REPORT_MANUFACTURER;
   }

   public boolean isConfigurationSubNavigationMenuButton() {
      return this == CONFIGURATION_EBIKE || this == CONFIGURATION_ADDITIONAL_COMPONENTS;
   }

   public boolean isMetaNavigationMenuButton() {
      return this == TICKETING || this == SP_TICKETING || this == HELP || this == SETTINGS || this == PROFILE || this == TOOL_UPDATE;
   }
}
