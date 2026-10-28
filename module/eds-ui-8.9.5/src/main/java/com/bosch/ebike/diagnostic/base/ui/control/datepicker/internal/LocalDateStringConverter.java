package com.bosch.ebike.diagnostic.base.ui.control.datepicker.internal;

import com.bosch.ebike.diagnostic.base.ui.style.BdFormatter;
import java.time.LocalDate;
import java.time.format.FormatStyle;
import javafx.util.StringConverter;
import javax.inject.Inject;
import org.apache.commons.lang3.StringUtils;

public class LocalDateStringConverter extends StringConverter<LocalDate> {
   private final BdFormatter formatter;

   @Inject
   public LocalDateStringConverter(BdFormatter formatter) {
      this.formatter = formatter;
   }

   public String toString(LocalDate date) {
      return date == null ? null : this.formatter.formatDate(date.atStartOfDay(), FormatStyle.SHORT);
   }

   public LocalDate fromString(String string) {
      return StringUtils.isBlank(string) ? null : this.formatter.parseLocalDate(string, FormatStyle.SHORT);
   }
}
