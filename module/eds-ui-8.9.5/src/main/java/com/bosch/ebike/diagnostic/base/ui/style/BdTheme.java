package com.bosch.ebike.diagnostic.base.ui.style;

public enum BdTheme {
   LIGHT("bd-theme--light"),
   DARK("bd-theme--dark");

   private final String styleClass;

   BdTheme(String styleClass) {
      this.styleClass = styleClass;
   }

   public String getStyleClass() {
      return this.styleClass;
   }
}
