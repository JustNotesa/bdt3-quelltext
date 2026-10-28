package com.bosch.ebike.diagnostic.base.domain.obc.service.obc.version;

import com.bosch.ebike.diagnostic.common.common.language.BdLanguage;
import java.util.Locale;

public enum DtcOverviewFileLanguage {
   ENGLISH(Locale.ENGLISH),
   GERMAN(Locale.GERMAN),
   BULGARIAN(Locale.forLanguageTag("bg")),
   CZECH(Locale.forLanguageTag("cs")),
   DANISH(Locale.forLanguageTag("da")),
   SPANISH(Locale.forLanguageTag("es")),
   FINNISH(Locale.forLanguageTag("fi")),
   FRENCH(Locale.forLanguageTag("fr")),
   ITALIAN(Locale.forLanguageTag("it")),
   DUTCH(Locale.forLanguageTag("nl")),
   NORWEGIAN(Locale.forLanguageTag("no")),
   POLISH(Locale.forLanguageTag("pl")),
   PORTUGUESE(Locale.forLanguageTag("pt")),
   SWEDISH(Locale.forLanguageTag("sv")),
   JAPANESE(Locale.forLanguageTag("ja")),
   CHINESE(Locale.forLanguageTag("zh")),
   TAIWANESE(Locale.forLanguageTag("tw")),
   KOREAN(Locale.forLanguageTag("ko")),
   GREEK(Locale.forLanguageTag("el")),
   ESTONIAN(Locale.forLanguageTag("et")),
   SLOVAK(Locale.forLanguageTag("sk")),
   ROMANIAN(Locale.forLanguageTag("ro")),
   LATVIAN(Locale.forLanguageTag("lv")),
   LITHUANIAN(Locale.forLanguageTag("lt")),
   CROATIAN(Locale.forLanguageTag("hr")),
   HUNGARIAN(Locale.forLanguageTag("hu")),
   SLOVENIAN(Locale.forLanguageTag("sl")),
   ICELANDIC(Locale.forLanguageTag("is"));

   private final Locale locale;

   DtcOverviewFileLanguage(Locale locale) {
      this.locale = locale;
   }

   public Locale getLocale() {
      return this.locale;
   }

   public String getLocaleNative() {
      return this.locale.getLanguage().equals("tw") ? "\u7e41\u9ad4\u4e2d\u6587" : this.locale.getDisplayLanguage(this.locale);
   }

   public static DtcOverviewFileLanguage fromBdLanguage(BdLanguage lang) {
      return switch (lang) {
         case ENGLISH -> ENGLISH;
         case GERMAN -> GERMAN;
         case BULGARIAN -> BULGARIAN;
         case CZECH -> CZECH;
         case DANISH -> DANISH;
         case SPANISH -> SPANISH;
         case FINNISH -> FINNISH;
         case FRENCH -> FRENCH;
         case ITALIAN -> ITALIAN;
         case DUTCH -> DUTCH;
         case NORWEGIAN -> NORWEGIAN;
         case POLISH -> POLISH;
         case PORTUGUESE -> PORTUGUESE;
         case SWEDISH -> SWEDISH;
         case JAPANESE -> JAPANESE;
         case CHINESE -> CHINESE;
         case TAIWANESE -> TAIWANESE;
         case KOREAN -> KOREAN;
      };
   }
}
