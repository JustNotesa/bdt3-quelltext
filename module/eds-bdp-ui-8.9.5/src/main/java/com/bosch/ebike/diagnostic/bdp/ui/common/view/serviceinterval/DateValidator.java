package com.bosch.ebike.diagnostic.bdp.ui.common.view.serviceinterval;

import com.bosch.ebike.diagnostic.base.ui.style.BdFormatter;
import java.time.LocalDate;
import java.time.format.FormatStyle;
import javax.inject.Inject;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DateValidator {
   private static final Logger LOGGER = LoggerFactory.getLogger(DateValidator.class);
   private final BdFormatter formatter;

   @Inject
   public DateValidator(BdFormatter formatter) {
      this.formatter = formatter;
   }

   public boolean isValid(String date) {
      return StringUtils.isBlank(date) ? true : this.parseDateString(date) != null;
   }

   public String formatLocalDate(LocalDate date) {
      return date != null ? this.formatter.formatDate(date, FormatStyle.SHORT) : null;
   }

   public LocalDate parseDateString(String date) {
      if (!StringUtils.isBlank(date)) {
         try {
            return this.formatter.parseLocalDate(date, FormatStyle.SHORT);
         } catch (Exception e) {
            LOGGER.debug("Error parsing Date String to LocalDate: {}", date, e);
         }
      }

      return null;
   }
}
