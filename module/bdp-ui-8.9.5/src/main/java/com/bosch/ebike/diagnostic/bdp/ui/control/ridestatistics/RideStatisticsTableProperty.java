package com.bosch.ebike.diagnostic.bdp.ui.control.ridestatistics;

import com.bosch.ebike.diagnostic.base.ui.i18n.UnitTranslations;
import com.bosch.ebike.diagnostic.base.ui.style.BdFormatter;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.InjectTexts;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties.TxtProperties;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.unitconversions.KilometerMilesUnitSystemWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.unitconversions.KmhMphUnitSystemWrapper;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.RideStatisticsData;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.RideStatisticsDataBes2;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.RideStatisticsDataBes3;
import com.google.inject.Inject;
import java.math.RoundingMode;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.FormatStyle;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import org.jetbrains.annotations.Nullable;

public class RideStatisticsTableProperty {
   @InjectTexts
   private UnitTranslations unitTranslations;
   private final TxtProperties sharedTexts;
   private final BdFormatter formatter;
   private final KmhMphUnitSystemWrapper unitSystemWrapper;
   private final KilometerMilesUnitSystemWrapper kmMiUnitSystemWrapper;
   private final StringProperty distanceTotal = new SimpleStringProperty();
   private final StringProperty energyTotal = new SimpleStringProperty();
   private final StringProperty energyWithMotor = new SimpleStringProperty();
   private final StringProperty energyWithoutMotor = new SimpleStringProperty();
   private final StringProperty startDate = new SimpleStringProperty();
   private final StringProperty averageRiderCadence = new SimpleStringProperty();
   private final StringBinding notAvailableStartDate = Bindings.createStringBinding(() -> "--");

   @Inject
   public RideStatisticsTableProperty(
      SharedProperties sharedProperties,
      BdFormatter formatter,
      KmhMphUnitSystemWrapper unitSystemWrapper,
      KilometerMilesUnitSystemWrapper kmMiUnitSystemWrapper
   ) {
      this.sharedTexts = sharedProperties.getTextProperty();
      this.formatter = formatter;
      this.unitSystemWrapper = unitSystemWrapper;
      this.kmMiUnitSystemWrapper = kmMiUnitSystemWrapper;
      this.startDate.bind(this.notAvailableStartDate);
   }

   public void update(@Nullable RideStatisticsData rideStatistics) {
      this.unbindAllProperties();
      switch (rideStatistics) {
         case null:
            this.distanceTotal.bind(this.sharedTexts.notAvailable());
            this.energyTotal.bind(this.sharedTexts.notAvailable());
            this.energyWithMotor.bind(this.sharedTexts.notAvailable());
            this.energyWithoutMotor.bind(this.sharedTexts.notAvailable());
            this.startDate.bind(this.notAvailableStartDate);
            break;
         case RideStatisticsDataBes2 bes2Statistics:
            this.doUpdateBes2RideStatistics(bes2Statistics);
            break;
         case RideStatisticsDataBes3 bes3Statistics:
            this.doUpdateBes3RideStatistics(bes3Statistics);
            break;
         default:
            throw new IllegalArgumentException("Unexpected value: " + rideStatistics);
      }
   }

   private void unbindAllProperties() {
      this.distanceTotal.unbind();
      this.energyTotal.unbind();
      this.energyWithMotor.unbind();
      this.energyWithoutMotor.unbind();
      this.startDate.unbind();
      this.averageRiderCadence.unbind();
   }

   private void doUpdateBes2RideStatistics(RideStatisticsDataBes2 bes2Statistics) {
      this.distanceTotal.set(null);
      this.energyWithMotor.set(null);
      this.energyWithoutMotor.set(null);
      this.startDate.set(null);
      this.energyTotal.set(this.convertToKiloAndFormat(bes2Statistics.getConsumedEnergyTotal()) + " " + this.sharedTexts.kwh().get());
   }

   private void doUpdateBes3RideStatistics(RideStatisticsDataBes3 bes3Statistics) {
      this.distanceTotal.set(this.getDistanceText(bes3Statistics.getTotalDistanceMeter()));
      int energyMotor = bes3Statistics.getConsumedEnergyMotorSupportWh();
      int energyOther = bes3Statistics.getConsumedEnergyOthersWh();
      this.energyTotal.set(this.convertToKiloAndFormat(energyMotor + energyOther) + " " + this.sharedTexts.kwh().get());
      this.energyWithMotor.set(this.convertToKiloAndFormat(energyMotor) + " " + this.sharedTexts.kwh().get());
      this.energyWithoutMotor.set(this.convertToKiloAndFormat(energyOther) + " " + this.sharedTexts.kwh().get());
      Instant resetTime = bes3Statistics.getLastReset();
      StringBinding startDateBinding = null;
      ZonedDateTime dateTime = ZonedDateTime.ofInstant(resetTime, ZoneId.systemDefault());
      ZonedDateTime minDateTime = ZonedDateTime.of(2015, 1, 1, 0, 0, 0, 0, ZoneId.systemDefault());
      ZonedDateTime maxDateTime = ZonedDateTime.now();
      if (dateTime.isAfter(minDateTime) && dateTime.isBefore(maxDateTime)) {
         startDateBinding = this.formatter.localizeDateAndTime(dateTime, FormatStyle.SHORT);
      }

      this.startDate.bind(startDateBinding != null ? startDateBinding : this.notAvailableStartDate);
      this.averageRiderCadence
         .set(bes3Statistics.getAverageRiderCadence() != null ? bes3Statistics.getAverageRiderCadence() + " " + this.unitTranslations.rpm().get() : null);
   }

   public StringProperty distanceTotalProperty() {
      return this.distanceTotal;
   }

   public StringProperty energyTotalProperty() {
      return this.energyTotal;
   }

   public StringProperty energyWithoutMotorProperty() {
      return this.energyWithoutMotor;
   }

   public StringProperty energyWithMotorProperty() {
      return this.energyWithMotor;
   }

   public StringProperty startDateProperty() {
      return this.startDate;
   }

   public StringProperty averageRiderCadenceProperty() {
      return this.averageRiderCadence;
   }

   private String convertToKiloAndFormat(int value) {
      String formattedValue = "0";
      if (value >= 1000000) {
         formattedValue = this.formatter.localizeNumber(value / 1000.0, "#0", RoundingMode.FLOOR).getValue();
      } else if (value >= 100000) {
         formattedValue = this.formatter.localizeNumber(value / 1000.0, "#0.0", RoundingMode.FLOOR).getValue();
      } else if (value >= 10) {
         formattedValue = this.formatter.localizeNumber(value / 1000.0, "#0.00", RoundingMode.FLOOR).getValue();
      }

      return formattedValue;
   }

   private String getDistanceText(Integer totalDistanceMeter) {
      int adaptedDistance = this.unitSystemWrapper.convertToUser(totalDistanceMeter);
      String formattedDistance = this.convertToKiloAndFormat(adaptedDistance);
      String unitString = this.kmMiUnitSystemWrapper.getUnitString();
      return formattedDistance + " " + unitString;
   }
}
