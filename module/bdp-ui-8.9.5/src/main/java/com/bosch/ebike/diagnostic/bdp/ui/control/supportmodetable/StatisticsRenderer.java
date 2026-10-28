package com.bosch.ebike.diagnostic.bdp.ui.control.supportmodetable;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.CurrentRole;
import com.bosch.ebike.diagnostic.base.ui.i18n.UnitTranslations;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.generalstatistics.GeneralStatisticsProperty;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.supportmode.RideStatisticsChartItem;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.supportmode.SupportModeChartProperty;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.supportmode.SupportModeChartTexts;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.InjectTexts;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties.TxtProperties;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.unitconversions.KilometerMilesUnitSystemWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.unitconversions.KmhMphUnitSystemWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.control.ridestatistics.RideStatisticsTableProperty;
import com.bosch.ebike.diagnostic.bdp.ui.control.supportmodetable.additionalinfotable.AdditionSupportModeInfoProperty;
import com.bosch.ebike.diagnostic.bdp.ui.data.BikeDataI18n;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.data.RoleType;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.AssistModeChartData;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.AssistModeConfiguration;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.GeneralStatisticsData;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.RideStatisticsData;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.StartAssistModePosition;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.AssistModeChartData.ActualAssistModeChartData;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.AssistModeChartData.OffAssistModeChartData;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.AssistModeChartData.OtherAssistModeChartData;
import com.google.inject.Inject;
import java.util.List;
import java.util.Objects;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringBinding;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class StatisticsRenderer {
   private static final Logger LOGGER = LoggerFactory.getLogger(StatisticsRenderer.class);
   @Inject
   private Bus bus;
   @Inject
   private KmhMphUnitSystemWrapper kmhMphUnitSystemWrapper;
   @Inject
   private KilometerMilesUnitSystemWrapper kmMilesUnitSystemWrapper;
   @InjectTexts
   private TxtProperties sharedTexts;
   @InjectTexts
   private UnitTranslations unitTranslations;
   @InjectTexts
   private SupportModeChartTexts supportModeChartTexts;
   @InjectTexts
   private BikeDataI18n.TranslationStartAssistModePositionEnum translationStartAssistModePositionEnum;
   private final GeneralStatisticsProperty generalStatistics = new GeneralStatisticsProperty();
   @Inject
   private RideStatisticsTableProperty rideStatisticsTable;
   private final SupportModeChartProperty rideStatisticsChart = new SupportModeChartProperty();
   private final AdditionSupportModeInfoProperty additionSupportModeInfo = new AdditionSupportModeInfoProperty();

   public void setGeneralStatisticsData(@Nullable GeneralStatisticsData data) {
      if (data == null) {
         this.clearGeneralStatistics();
      } else {
         RoleType role = this.bus.read(CurrentRole.INSTANCE);
         boolean isRoleNullOrIbd = role == null || role.isIbd();
         if (data.getManipulationDetectionCount() == null) {
            this.generalStatistics.manipulationDetectionCounterProperty().bind(this.sharedTexts.notAvailable());
            this.generalStatistics.manipulationDetectionCounterVisibleProperty().set(!isRoleNullOrIbd);
         } else {
            this.generalStatistics.manipulationDetectionCounterProperty().unbind();
            this.generalStatistics.manipulationDetectionCounterProperty().set(String.valueOf(data.getManipulationDetectionCount()));
            this.generalStatistics.manipulationDetectionCounterVisibleProperty().set(!isRoleNullOrIbd || data.isManipulated());
         }

         this.generalStatistics.totalDistanceProperty().set(data.getTotalDistanceDriven());
         if (data.getPowerOnTimeWithMotorSupport() == null) {
            this.generalStatistics.powerOnTimeWithDriveUnitProperty().bind(this.sharedTexts.notAvailable());
         } else {
            this.generalStatistics.powerOnTimeWithDriveUnitProperty().unbind();
            this.generalStatistics
               .powerOnTimeWithDriveUnitProperty()
               .bind(Bindings.concat(data.getPowerOnTimeWithMotorSupport(), " ", this.unitTranslations.hours()));
         }

         if (data.getPowerOnTime() == null) {
            this.generalStatistics.powerOnTimeProperty().bind(this.sharedTexts.notAvailable());
         } else {
            this.generalStatistics.powerOnTimeProperty().unbind();
            this.generalStatistics.powerOnTimeProperty().bind(Bindings.concat(data.getPowerOnTime(), " ", this.unitTranslations.hours()));
         }
      }
   }

   private void clearGeneralStatistics() {
      this.generalStatistics.manipulationDetectionCounterProperty().bind(this.sharedTexts.notAvailable());
      this.generalStatistics.manipulationDetectionCounterVisibleProperty().set(true);
      this.generalStatistics.totalDistanceProperty().set(null);
      this.generalStatistics.powerOnTimeWithDriveUnitProperty().bind(this.sharedTexts.notAvailable());
      this.generalStatistics.powerOnTimeProperty().bind(this.sharedTexts.notAvailable());
   }

   public GeneralStatisticsProperty getGeneralStatistics() {
      return this.generalStatistics;
   }

   public void setRideStatisticsChartData(List<AssistModeChartData> data) {
      StringBinding distanceUnitText = this.kmMilesUnitSystemWrapper.getUnitBinding();
      this.rideStatisticsChart.distanceUnitProperty().bind(distanceUnitText);
      this.rideStatisticsChart.energyUnitProperty().bind(this.sharedTexts.kwh());
      this.rideStatisticsChart.getItems().setAll(data.stream().map(this::toRideStatisticsChartItem).filter(Objects::nonNull).toList());
   }

   private RideStatisticsChartItem toRideStatisticsChartItem(AssistModeChartData assistModeChartData) {
      int distance = this.kmhMphUnitSystemWrapper.convertToUser(assistModeChartData.getDistanceValue());
      if (assistModeChartData instanceof ActualAssistModeChartData it) {
         return new RideStatisticsChartItem(it.getDisplayName(), it.getTooltipName(), distance, it.getEnergyValue());
      } else if (assistModeChartData instanceof OffAssistModeChartData it) {
         String offText = this.supportModeChartTexts.off().get();
         return new RideStatisticsChartItem(offText, offText, distance, it.getEnergyValue());
      } else if (assistModeChartData instanceof OtherAssistModeChartData it) {
         String otherDisplayText = this.supportModeChartTexts.other().get();
         String otherTooltipText = this.supportModeChartTexts.otherTooltip().get();
         return new RideStatisticsChartItem(otherDisplayText, otherTooltipText, distance, it.getEnergyValue());
      } else {
         LOGGER.error("Unexpected class {}", assistModeChartData.getClass().getSimpleName(), new Exception());
         return null;
      }
   }

   public SupportModeChartProperty getRideStatisticsChart() {
      return this.rideStatisticsChart;
   }

   public void setRideStatistics(@Nullable RideStatisticsData data) {
      this.rideStatisticsTable.update(data);
   }

   public RideStatisticsTableProperty getRideStatisticsTable() {
      return this.rideStatisticsTable;
   }

   public void setAssistModeConfiguration(@Nullable AssistModeConfiguration data) {
      if (data == null) {
         this.clearAssistModeConfiguration();
      } else {
         Boolean assistModesLocked = data.getAddingAssistModesLocked();
         if (assistModesLocked == null) {
            this.additionSupportModeInfo.assistanceModeConfigurationProperty().bind(this.sharedTexts.notAvailable());
         } else {
            StringBinding canBeChanged = assistModesLocked ? this.sharedTexts.disabled() : this.sharedTexts.enabled();
            this.additionSupportModeInfo.assistanceModeConfigurationProperty().bind(canBeChanged);
         }

         StartAssistModePosition startAssistModeConfig = data.getStartupAssistModeConfiguration();
         if (startAssistModeConfig == null) {
            this.additionSupportModeInfo.startSupportModeProperty().bind(this.sharedTexts.notAvailable());
         } else {
            this.additionSupportModeInfo.startSupportModeProperty().unbind();
            this.additionSupportModeInfo
               .startSupportModeProperty()
               .set(this.translationStartAssistModePositionEnum.translate(startAssistModeConfig.toMessageBus()).get());
         }

         Boolean startAssistModeConfigurationOem = data.getStartupAssistModeConfigurable();
         if (startAssistModeConfigurationOem == null) {
            this.additionSupportModeInfo.approvalOfSettingsProperty().bind(this.sharedTexts.notAvailable());
         } else {
            StringBinding isConfigurable = startAssistModeConfigurationOem ? this.sharedTexts.enabled() : this.sharedTexts.disabled();
            this.additionSupportModeInfo.approvalOfSettingsProperty().bind(isConfigurable);
         }
      }
   }

   private void clearAssistModeConfiguration() {
      this.additionSupportModeInfo.assistanceModeConfigurationProperty().bind(this.sharedTexts.notAvailable());
      this.additionSupportModeInfo.startSupportModeProperty().bind(this.sharedTexts.notAvailable());
      this.additionSupportModeInfo.approvalOfSettingsProperty().bind(this.sharedTexts.notAvailable());
   }

   public AdditionSupportModeInfoProperty getAdditionSupportModeInfo() {
      return this.additionSupportModeInfo;
   }
}
