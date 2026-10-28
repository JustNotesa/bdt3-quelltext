package com.bosch.ebike.diagnostic.bdp.ui.common.util.translation;

import com.bosch.ebike.diagnostic.common.common.language.BdLanguage;
import com.google.common.base.Strings;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;

public class SystemLanguage {
   public static final SystemLanguage DUTCH = new SystemLanguage(Locale.forLanguageTag("nl"));
   public static final SystemLanguage ENGLISH = new SystemLanguage(Locale.forLanguageTag("en-GB"));
   public static final SystemLanguage FRENCH = new SystemLanguage(Locale.FRENCH);
   public static final SystemLanguage GERMAN = new SystemLanguage(Locale.GERMAN);
   public static final SystemLanguage ITALIAN = new SystemLanguage(Locale.ITALIAN);
   public static final SystemLanguage PORTUGUESE = new SystemLanguage(Locale.forLanguageTag("pt"));
   public static final SystemLanguage SPANISH = new SystemLanguage(Locale.forLanguageTag("es"));
   public static final SystemLanguage JAPANESE = new SystemLanguage(Locale.JAPANESE);
   public static final SystemLanguage KOREAN = new SystemLanguage(Locale.KOREAN);
   public static final SystemLanguage TRADITIONAL_CHINESE = new SystemLanguage(Locale.forLanguageTag("zh-Hant"));
   public static final SystemLanguage SWEDISH = new SystemLanguage(Locale.forLanguageTag("sv"));
   public static final SystemLanguage DANISH = new SystemLanguage(Locale.forLanguageTag("da"));
   public static final SystemLanguage POLISH = new SystemLanguage(Locale.forLanguageTag("pl"));
   public static final SystemLanguage CZECH = new SystemLanguage(Locale.forLanguageTag("cs"));
   public static final SystemLanguage NORWEGIAN = new SystemLanguage(Locale.forLanguageTag("nb"));
   private static final Set<String> ENGLISH_VALUES_LOWERCASE = Set.of("en", "en_gb", "en-gb");
   private static final Locale UNDETERMINED = Locale.forLanguageTag("und");
   private final String languageTag;
   private final boolean isKnownValue;

   public static SystemLanguage[] values() {
      return new SystemLanguage[]{
         DUTCH, ENGLISH, FRENCH, GERMAN, ITALIAN, PORTUGUESE, SPANISH, JAPANESE, KOREAN, TRADITIONAL_CHINESE, SWEDISH, DANISH, POLISH, CZECH, NORWEGIAN
      };
   }

   private SystemLanguage(String languageTag) {
      this.languageTag = languageTag;
      this.isKnownValue = false;
   }

   private SystemLanguage(Locale locale) {
      this.languageTag = locale.toLanguageTag();
      this.isKnownValue = true;
   }

   public String getNameI18n(BdLanguage displayLanguage) {
      Locale locale = Locale.forLanguageTag(this.languageTag.replace("_", "-"));
      return UNDETERMINED.equals(locale) ? this.languageTag : locale.getDisplayLanguage(displayLanguage.getLocale());
   }

   public static SystemLanguage fromLocaleString(String localeStr) {
      if (Strings.isNullOrEmpty(localeStr)) {
         return null;
      }

      if (ENGLISH_VALUES_LOWERCASE.contains(localeStr.toLowerCase())) {
         return ENGLISH;
      }

      localeStr = localeStr.replace("_", "-");

      for (SystemLanguage language : values()) {
         if (language.toLocaleString().equals(localeStr)) {
            return language;
         }
      }

      return new SystemLanguage(localeStr);
   }

   public String toLocaleString() {
      return this.languageTag;
   }

   public boolean isKnownValue() {
      return this.isKnownValue;
   }

   @Override
   public String toString() {
      return "SystemLanguage{languageTag='" + this.languageTag + "', isKnownValue=" + this.isKnownValue + "}";
   }

   @Override
   public boolean equals(Object o) {
      if (this == o) {
         return true;
      } else {
         return !(o instanceof SystemLanguage that) ? false : this.isKnownValue() == that.isKnownValue() && this.languageTag.equals(that.languageTag);
      }
   }

   @Override
   public int hashCode() {
      return Objects.hash(this.languageTag, this.isKnownValue());
   }
}
