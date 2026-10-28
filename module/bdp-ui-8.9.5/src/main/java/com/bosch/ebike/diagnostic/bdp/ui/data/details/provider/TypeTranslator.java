package com.bosch.ebike.diagnostic.bdp.ui.data.details.provider;

import com.bosch.ebike.bes3.messagebus.ComponentLockConfiguration;
import com.bosch.ebike.bes3.messagebus.DateDDMMYYYY;
import com.bosch.ebike.bes3.messagebus.Timestamp;
import com.bosch.ebike.diagnostic.base.ui.style.BdFormatter;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties;
import java.math.BigInteger;
import java.time.DateTimeException;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.Comparator;
import javax.inject.Inject;
import kotlin.jvm.functions.Function1;

public class TypeTranslator {
   @Inject
   private SharedProperties sharedProperties;
   @Inject
   private BdFormatter formatter;

   public Function1<Timestamp, String> getTimestampTranslatorOld() {
      return value -> {
         Instant instant = Instant.ofEpochSecond(value.getValue(), 0L);
         ZonedDateTime dateTime = ZonedDateTime.ofInstant(instant, ZoneId.systemDefault());
         return this.formatter.formatDateTime(dateTime, FormatStyle.SHORT);
      };
   }

   public Function1<Instant, String> getTimestampTranslator() {
      return instant -> {
         ZonedDateTime dateTime = ZonedDateTime.ofInstant(instant, ZoneId.systemDefault());
         return this.formatter.formatDateTime(dateTime, FormatStyle.SHORT);
      };
   }

   public Function1<DateDDMMYYYY, String> getBikeDateTranslatorDateDDMMYYYY() {
      return value -> {
         try {
            DateTimeFormatter formatterOfPattern = DateTimeFormatter.ofPattern("dd.MM.yyyy");
            String val = value.getValue();
            ZonedDateTime dateTime = LocalDate.from(formatterOfPattern.parse(val)).atStartOfDay(ZoneId.systemDefault());
            return this.formatter.formatDate(dateTime, FormatStyle.SHORT);
         } catch (DateTimeException e) {
            return value.getValue();
         }
      };
   }

   public Function1<LocalDate, String> getBikeDateTranslatorDate() {
      return value -> {
         ZonedDateTime dateTime = value.atStartOfDay(ZoneId.systemDefault());
         return this.formatter.formatDate(dateTime, FormatStyle.SHORT);
      };
   }

   public Function1<ZonedDateTime, String> getZonedDateTranslator() {
      return dateTime -> this.formatter.formatDate(dateTime, FormatStyle.SHORT);
   }

   public Function1<ComponentLockConfiguration, String> getComponentLockConfigurationTranslator() {
      return config -> {
         if (config.hasNonce()) {
            BigInteger nonceValue = BigInteger.valueOf(config.getNonce().getValue());
            if (nonceValue.compareTo(BigInteger.ZERO) < 0) {
               nonceValue = nonceValue.add(BigInteger.ONE.shiftLeft(64));
            }

            return nonceValue.toString();
         } else {
            return this.sharedProperties.getTextProperty().notAvailable().get();
         }
      };
   }

   public Function1<Long, String> getLatestGnssTimestampTranslator() {
      return value -> {
         Instant instant = Instant.ofEpochSecond(value, 0L);
         ZonedDateTime dateTime = ZonedDateTime.ofInstant(instant, ZoneId.systemDefault());
         return this.formatter.formatDateTime(dateTime, FormatStyle.SHORT);
      };
   }

   public <C extends Comparable<C>> Function1<C, Object> getUpperBoundTranslator(C max) {
      // Typargument explizit: ohne inferredType verletzt der Aufruf die Schranke von Comparator.naturalOrder()
      return value -> Comparator.<C>naturalOrder().compare(value, max) > 0 ? this.sharedProperties.getTextProperty().max().get() : value;
   }
}
