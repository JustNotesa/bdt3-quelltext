package com.bosch.ebike.diagnostic.base.ui.style;

public enum BdBackgroundType {
   PRIMARY("bd-bg--primary"),
   SECONDARY("bd-bg--secondary");

   private final String styleClass;

   BdBackgroundType(String styleClass) {
      this.styleClass = styleClass;
   }

   public String getStyleClass() {
      return this.styleClass;
   }
}
