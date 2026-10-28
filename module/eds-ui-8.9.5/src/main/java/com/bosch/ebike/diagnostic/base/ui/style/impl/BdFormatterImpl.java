package com.bosch.ebike.diagnostic.base.ui.style.impl;

import com.bosch.ebike.diagnostic.base.ui.style.BdFormatter;
import com.bosch.ebike.diagnostic.base.ui.style.LanguageWrapper;
import com.bosch.ebike.diagnostic.base.ui.util.BindingUtils;
import com.bosch.ebike.diagnostic.common.common.util.ByteUtils;
import com.google.inject.Inject;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZonedDateTime;
import java.time.chrono.IsoChronology;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.time.format.DecimalStyle;
import java.time.format.FormatStyle;
import java.time.temporal.Temporal;
import java.util.Locale;
import java.util.function.BiFunction;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringBinding;
import javafx.beans.binding.StringExpression;
import javafx.beans.value.ObservableValue;
import org.jetbrains.annotations.NotNull;

public class BdFormatterImpl implements BdFormatter {
   protected final LanguageWrapper language;

   @Inject
   public BdFormatterImpl(LanguageWrapper language) {
      this.language = language;
   }

   @Override
   public String formatNumber(Number number) {
      return NumberFormat.getInstance(this.language.selectedLanguageProperty().get().getLocale()).format(number);
   }

   @Override
   public String formatNumber(Number number, String styleStr) {
      return this.formatNumber(number, styleStr, RoundingMode.HALF_EVEN);
   }

   @Override
   public String formatNumber(Number number, String styleStr, RoundingMode roundingMode) {
      Locale locale = this.language.selectedLanguageProperty().get().getLocale();
      DecimalFormat numberFormat = (DecimalFormat)NumberFormat.getInstance(locale);
      if (null != styleStr) {
         numberFormat.applyPattern(styleStr);
      }

      numberFormat.setRoundingMode(roundingMode);
      return numberFormat.format(number);
   }

   @Override
   public String formatDateTime(ZonedDateTime zonedDateTime, FormatStyle formatStyle) {
      DateTimeFormatter dtf = this.getDateTimeFormatterWithFourDigitYear(formatStyle);
      return zonedDateTime.format(dtf);
   }

   private <T extends Temporal> String formatWithFourDigitYear(T temporal, FormatStyle formatStyle, BiFunction<T, DateTimeFormatter, String> formatFn) {
      DateTimeFormatter dtf = this.getDateFormatterWithFourDigitYear(formatStyle);
      return formatFn.apply(temporal, dtf);
   }

   @Override
   public String formatDate(ZonedDateTime zonedDateTime, FormatStyle formatStyle) {
      return this.formatWithFourDigitYear(zonedDateTime, formatStyle, ZonedDateTime::format);
   }

   @Override
   public String formatDate(LocalDateTime localDateTime, FormatStyle formatStyle) {
      return this.formatWithFourDigitYear(localDateTime, formatStyle, LocalDateTime::format);
   }

   @Override
   public String formatDate(LocalDate localDate, FormatStyle formatStyle) {
      return this.formatWithFourDigitYear(localDate, formatStyle, LocalDate::format);
   }

   @Override
   public String formatTime(ZonedDateTime zonedDateTime, FormatStyle formatStyle) {
      DateTimeFormatter dtf = this.getTimeFormatterWithFourDigitYear(formatStyle);
      return zonedDateTime.format(dtf);
   }

   @Override
   public LocalDate parseLocalDate(String date, FormatStyle formatStyle) {
      DateTimeFormatter dtf = this.getDateFormatterWithFourDigitYear(formatStyle);
      return LocalDate.from(dtf.parse(date));
   }

   @NotNull
   private DateTimeFormatter getFormatterWithFourDigitYear(FormatStyle dateStyle, FormatStyle timeStyle) {
      Locale locale = this.language.selectedLanguageProperty().get().getLocale();
      if (dateStyle != FormatStyle.SHORT && timeStyle != FormatStyle.SHORT) {
         return new DateTimeFormatterBuilder().appendLocalized(dateStyle, timeStyle).toFormatter().withLocale(locale);
      }

      String pattern = DateTimeFormatterBuilder.getLocalizedDateTimePattern(dateStyle, timeStyle, IsoChronology.INSTANCE, locale);
      return new DateTimeFormatterBuilder().appendPattern(pattern.replace("yy", "yyyy")).toFormatter().withDecimalStyle(DecimalStyle.of(locale));
   }

   @NotNull
   private DateTimeFormatter getDateFormatterWithFourDigitYear(FormatStyle formatStyle) {
      return this.getFormatterWithFourDigitYear(formatStyle, null);
   }

   @NotNull
   private DateTimeFormatter getTimeFormatterWithFourDigitYear(FormatStyle formatStyle) {
      return this.getFormatterWithFourDigitYear(null, formatStyle);
   }

   @NotNull
   private DateTimeFormatter getDateTimeFormatterWithFourDigitYear(FormatStyle formatStyle) {
      return this.getFormatterWithFourDigitYear(formatStyle, formatStyle);
   }

   @Override
   public StringBinding localizeNumber(Number number) {
      return Bindings.createStringBinding(() -> this.formatNumber(number), this.language.selectedLanguageProperty());
   }

   @Override
   public StringBinding localizeNumber(Number number, String styleStr) {
      return Bindings.createStringBinding(() -> this.formatNumber(number, styleStr), this.language.selectedLanguageProperty());
   }

   @Override
   public StringBinding localizeNumber(Number number, String styleStr, RoundingMode roundingMode) {
      return Bindings.createStringBinding(() -> this.formatNumber(number, styleStr, roundingMode), this.language.selectedLanguageProperty());
   }

   @Override
   public StringBinding localizeDateAndTime(ZonedDateTime zonedDateTime, FormatStyle formatStyle) {
      return Bindings.createStringBinding(() -> this.formatDateTime(zonedDateTime, formatStyle), this.language.selectedLanguageProperty());
   }

   @Override
   public StringBinding localizeDate(ZonedDateTime zonedDateTime, FormatStyle formatStyle) {
      return Bindings.createStringBinding(() -> this.formatDate(zonedDateTime, formatStyle), this.language.selectedLanguageProperty());
   }

   @Override
   public StringBinding localizeTime(ZonedDateTime zonedDateTime, FormatStyle formatStyle) {
      return Bindings.createStringBinding(() -> this.formatTime(zonedDateTime, formatStyle), this.language.selectedLanguageProperty());
   }

   @Override
   public ZonedDateTime timestampToZonedDateTime(String utcTimestamp) {
      return ZonedDateTime.parse(utcTimestamp);
   }

   @Override
   public String formatPartNumber(String partNumber) {
      if (partNumber == null) {
         return null;
      }

      StringBuilder builder = new StringBuilder(partNumber);
      int firstBlockSize = 4;
      int secondBlockSize = 3;
      if (partNumber.length() > firstBlockSize) {
         builder.insert(firstBlockSize, " ");
      }

      if (partNumber.length() > firstBlockSize + secondBlockSize) {
         builder.insert(firstBlockSize + secondBlockSize + 1, " ");
      }

      return builder.toString();
   }

   @Override
   public String macToString(byte[] mac) {
      return ByteUtils.formatMacAddress(mac);
   }

   @Override
   public StringExpression messageFormat(ObservableValue<String> formatProperty, Object... args) {
      return BindingUtils.messageFormat(formatProperty, this.language.selectedLanguageProperty(), args);
   }
}
