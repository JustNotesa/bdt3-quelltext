package com.bosch.ebike.diagnostic.bdp.ui.common.util.translation;

import javafx.util.StringConverter;

public class SystemLanguageStringConverter extends StringConverter<SystemLanguage> {
   public String toString(SystemLanguage lang) {
      return lang != null ? lang.toLocaleString() : null;
   }

   public SystemLanguage fromString(String langName) {
      return SystemLanguage.fromLocaleString(langName);
   }

   public boolean isValid(String language) {
      return this.fromString(language) != null;
   }
}
