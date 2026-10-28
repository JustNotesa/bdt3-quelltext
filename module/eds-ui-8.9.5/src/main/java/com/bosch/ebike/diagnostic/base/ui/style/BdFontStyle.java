package com.bosch.ebike.diagnostic.base.ui.style;

public enum BdFontStyle {
   NORMAL("bd-font-style--normal"),
   ITALIC("bd-font-style--italic");

   private final String styleClass;

   public String getStyleClass() {
      return this.styleClass;
   }

   BdFontStyle(String styleClass) {
      this.styleClass = styleClass;
   }
}
