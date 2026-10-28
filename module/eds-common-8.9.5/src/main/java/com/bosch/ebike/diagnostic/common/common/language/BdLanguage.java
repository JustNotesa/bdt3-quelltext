package com.bosch.ebike.diagnostic.common.common.language;

import java.util.Locale;

public enum BdLanguage {
   ENGLISH(Locale.ENGLISH),
   GERMAN(Locale.GERMAN),
   BULGARIAN(Locale.forLanguageTag("bg")),
   CZECH(Locale.forLanguageTag("cs")),
   DANISH(Locale.forLanguageTag("da")),
   SPANISH(Locale.forLanguageTag("es")),
   FINNISH(Locale.forLanguageTag("fi")),
   FRENCH(Locale.FRENCH),
   ITALIAN(Locale.ITALIAN),
   DUTCH(Locale.forLanguageTag("nl")),
   NORWEGIAN(Locale.forLanguageTag("no")),
   POLISH(Locale.forLanguageTag("pl")),
   PORTUGUESE(Locale.forLanguageTag("pt")),
   SWEDISH(Locale.forLanguageTag("sv")),
   JAPANESE(Locale.forLanguageTag("ja")),
   CHINESE(Locale.forLanguageTag("zh")),
   TAIWANESE(Locale.forLanguageTag("tw")),
   KOREAN(Locale.forLanguageTag("ko"));

   private final Locale locale;

   BdLanguage(Locale locale) {
      this.locale = locale;
   }

   public Locale getLocale() {
      return this.locale;
   }

   public String getNameI18n(BdLanguage language) {
      if (language == TAIWANESE) {
         return "\u7e41\u9ad4\u4e2d\u6587";
      }

      Locale languageLocale = language.getLocale();
      return languageLocale.getDisplayLanguage(languageLocale);
   }

   public static BdLanguage fromName(String name) {
      for (BdLanguage language : values()) {
         if (language.name().equals(name)) {
            return language;
         }
      }

      return null;
   }

   public String getLanguageTag() {
      return switch (this) {
         case ENGLISH -> "en";
         case GERMAN -> "de";
         case BULGARIAN -> "bg";
         case CZECH -> "cs";
         case DANISH -> "da";
         case SPANISH -> "es";
         case FINNISH -> "fi";
         case FRENCH -> "fr";
         case ITALIAN -> "it";
         case DUTCH -> "nl";
         case NORWEGIAN -> "no";
         case POLISH -> "pl";
         case PORTUGUESE -> "pt";
         case SWEDISH -> "sv";
         case CHINESE -> "zh";
         case JAPANESE -> "ja";
         case TAIWANESE -> "tw";
         case KOREAN -> "ko";
      };
   }
}
