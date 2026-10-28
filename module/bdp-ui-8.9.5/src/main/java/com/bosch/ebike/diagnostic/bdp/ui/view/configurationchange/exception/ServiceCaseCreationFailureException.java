package com.bosch.ebike.diagnostic.bdp.ui.view.configurationchange.exception;

public class ServiceCaseCreationFailureException extends Exception {
   private final String uiText;

   public ServiceCaseCreationFailureException(String uiText, String loggingText) {
      super(loggingText);
      this.uiText = uiText;
   }

   public String getUiText() {
      return this.uiText;
   }
}
