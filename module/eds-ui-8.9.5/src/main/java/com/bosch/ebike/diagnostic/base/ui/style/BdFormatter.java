package com.bosch.ebike.diagnostic.base.ui.style;

import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZonedDateTime;
import java.time.format.FormatStyle;
import javafx.beans.binding.StringBinding;
import javafx.beans.binding.StringExpression;
import javafx.beans.value.ObservableValue;

public interface BdFormatter {
   String formatNumber(Number number);

   String formatNumber(Number number, String styleStr);

   String formatNumber(Number number, String styleStr, RoundingMode roundingMode);

   String formatDateTime(ZonedDateTime zonedDateTime, FormatStyle formatStyle);

   String formatDate(ZonedDateTime zonedDateTime, FormatStyle formatStyle);

   String formatDate(LocalDateTime localDateTime, FormatStyle formatStyle);

   String formatDate(LocalDate localDate, FormatStyle formatStyle);

   String formatTime(ZonedDateTime zonedDateTime, FormatStyle formatStyle);

   LocalDate parseLocalDate(String date, FormatStyle formatStyle);

   StringBinding localizeNumber(Number number);

   StringBinding localizeNumber(Number number, String styleStr);

   StringBinding localizeNumber(Number number, String styleStr, RoundingMode roundingMode);

   StringBinding localizeDateAndTime(ZonedDateTime zonedDateTime, FormatStyle formatStyle);

   StringBinding localizeDate(ZonedDateTime zonedDateTime, FormatStyle formatStyle);

   StringBinding localizeTime(ZonedDateTime zonedDateTime, FormatStyle formatStyle);

   ZonedDateTime timestampToZonedDateTime(String utcTimestamp);

   String formatPartNumber(String partNumber);

   String macToString(byte[] mac);

   StringExpression messageFormat(ObservableValue<String> formatProperty, Object... args);
}
