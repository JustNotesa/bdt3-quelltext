package com.bosch.ebike.diagnostic.base.ui.i18n;

import java.util.Locale;
import java.util.Properties;

public enum Postfix {
   NONE,
   SPACE,
   COLON,
   SEMICOLON,
   FULL_STOP,
   EXCLAMATION_MARK,
   QUESTION_MARK;

   private static final String postfixPath = ".";
   private static final String postfixTag = "postfix";
   private BdResourceBundle postfixBundle = new BdResourceBundle(".", null);

   Postfix() {
      this.postfixBundle.logLoadFailsI18n(false);
   }

   public String get(Locale locale) {
      Properties properties = this.postfixBundle.getProperties("postfix", locale);
      String valuePostfix = properties.getProperty(this.name());
      if (valuePostfix == null) {
         properties = this.postfixBundle.getProperties("postfix");
         valuePostfix = properties.getProperty(this.name());
      }

      return valuePostfix;
   }
}
