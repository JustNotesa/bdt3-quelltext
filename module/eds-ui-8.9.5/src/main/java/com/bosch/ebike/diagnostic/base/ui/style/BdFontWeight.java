package com.bosch.ebike.diagnostic.base.ui.style;

public enum BdFontWeight {
   NORMAL("bd-font-weight--normal"),
   BLACK("bd-font-weight--black"),
   BOLD("bd-font-weight--bold"),
   LIGHT("bd-font-weight--light"),
   MEDIUM("bd-font-weight--medium");

   private final String styleClass;

   public String getStyleClass() {
      return this.styleClass;
   }

   BdFontWeight(String styleClass) {
      this.styleClass = styleClass;
   }
}
