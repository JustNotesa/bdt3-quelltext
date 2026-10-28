package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.callout;

import com.bosch.ebike.bes3.messagebus.TimeZone;
import com.bosch.ebike.bes3.messagebus.Timestamp;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCalloutProperty;
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCalloutBase.CalloutType;
import com.bosch.ebike.diagnostic.base.ui.style.BdFormatter;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.InjectTexts;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.ProductionViewTexts;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.concurrent.TaskFactory;
import com.bosch.ebike.diagnostic.domain.securitymodule.api.SecurityModule.DataPoints.ExpirationDate;
import com.google.inject.Inject;
import java.text.MessageFormat;
import java.time.DateTimeException;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.FormatStyle;
import java.time.temporal.ChronoUnit;
import java.util.Collections;
import java.util.List;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CertificateCalloutBehaviour {
   private static final Logger LOGGER = LoggerFactory.getLogger(CertificateCalloutBehaviour.class);
   private final BdCalloutProperty calloutProperty = new BdCalloutProperty(CalloutType.ERROR);
   private final BooleanProperty dongleCompletelyExpired = new SimpleBooleanProperty(false);
   @Inject
   protected BdFormatter formatter;
   @InjectTexts
   protected ProductionViewTexts translation;
   @Inject
   protected TaskFactory taskFactory;
   @Inject
   protected Bus bus;

   protected CertificateCalloutBehaviour() {
      this.calloutProperty.managedProperty().bind(this.calloutProperty.visibleProperty());
      this.calloutProperty.visibleProperty().set(false);
   }

   public void checkDongleExpirationDate() {
      this.taskFactory.<CertificateCalloutBehaviour.Info>createFromSupplier(() -> {
         ZonedDateTime expirationDate = this.bus.read(ExpirationDate.INSTANCE);
         if (expirationDate == null) {
            LOGGER.error("Error getting dongle expiration date");
            return null;
         } else {
            return this.calculateDongleExpired(expirationDate);
         }
      }).onDoneUI((info, t) -> {
         if (t != null) {
            LOGGER.error("Exception thrown during time calculations", t);
         } else if (info != null) {
            if (info.expiresSoon) {
               StringBinding expiresAt = this.formatter.localizeDate(info.expirationDate, FormatStyle.SHORT);
               this.calloutProperty.labelTextProperty().set(MessageFormat.format(this.translation.licenseExpirationHint().get(), expiresAt.get()));
               this.calloutProperty.visibleProperty().set(true);
            } else {
               this.calloutProperty.visibleProperty().set(false);
            }
         }
      }).execute();
   }

   protected CertificateCalloutBehaviour.Info calculateDongleExpired(ZonedDateTime expirationDate) {
      Timestamp bikeTimestamp = this.bus.read(RemoteControl.INSTANCE.getDataPoints().getTime());
      TimeZone bikeTimeZone = this.bus.read(RemoteControl.INSTANCE.getDataPoints().getTimeZone());
      ZonedDateTime bikeTime = null;
      if (bikeTimestamp != null && bikeTimeZone != null) {
         try {
            bikeTime = ZonedDateTime.ofInstant(Instant.ofEpochMilli(bikeTimestamp.getValue() * 1000L), ZoneId.of(bikeTimeZone.getValue()));
         } catch (DateTimeException e) {
            LOGGER.warn("failed parsing date time", e);
         }
      }

      ZonedDateTime pcTime = ZonedDateTime.now();
      ZonedDateTime checkTime = bikeTime != null ? Collections.max(List.of(pcTime, bikeTime)) : pcTime;
      this.dongleCompletelyExpired.set(checkTime.isAfter(expirationDate));
      long remainingDays = checkTime.until(expirationDate, ChronoUnit.DAYS);
      return new CertificateCalloutBehaviour.Info(remainingDays <= 14L, expirationDate);
   }

   public boolean getDongleCompletelyExpired() {
      return this.dongleCompletelyExpired.get();
   }

   public BooleanProperty dongleCompletelyExpiredProperty() {
      return this.dongleCompletelyExpired;
   }

   public BdCalloutProperty getCalloutProperty() {
      return this.calloutProperty;
   }

   private static class Info {
      final boolean expiresSoon;
      final ZonedDateTime expirationDate;

      private Info(boolean expiresSoon, ZonedDateTime expirationDate) {
         this.expiresSoon = expiresSoon;
         this.expirationDate = expirationDate;
      }
   }
}
