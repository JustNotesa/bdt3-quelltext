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
   String formatNumber(Number var1);

   String formatNumber(Number var1, String var2);

   String formatNumber(Number var1, String var2, RoundingMode var3);

   String formatDateTime(ZonedDateTime var1, FormatStyle var2);

   String formatDate(ZonedDateTime var1, FormatStyle var2);

   String formatDate(LocalDateTime var1, FormatStyle var2);

   String formatDate(LocalDate var1, FormatStyle var2);

   String formatTime(ZonedDateTime var1, FormatStyle var2);

   LocalDate parseLocalDate(String var1, FormatStyle var2);

   StringBinding localizeNumber(Number var1);

   StringBinding localizeNumber(Number var1, String var2);

   StringBinding localizeNumber(Number var1, String var2, RoundingMode var3);

   StringBinding localizeDateAndTime(ZonedDateTime var1, FormatStyle var2);

   StringBinding localizeDate(ZonedDateTime var1, FormatStyle var2);

   StringBinding localizeTime(ZonedDateTime var1, FormatStyle var2);

   ZonedDateTime timestampToZonedDateTime(String var1);

   String formatPartNumber(String var1);

   String macToString(byte[] var1);

   StringExpression messageFormat(ObservableValue<String> var1, Object... var2);
}
