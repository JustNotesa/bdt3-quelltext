package com.bosch.ebike.diagnostic.bdp.ui.control.supportmodetable;

import com.bosch.ebike.bes3.messagebus.AssistModeStatisticsNullable;
import com.bosch.ebike.bes3.messagebus.ConfigId;
import com.bosch.ebike.bes3.messagebus.RideStatistics;
import com.bosch.ebike.bes3.messagebus.SpeedManipulationStatus;
import com.bosch.ebike.bes3.messagebus.StartAssistModeConfigurationOem;
import com.bosch.ebike.bes3.messagebus.TuningDetectionInformation;
import com.bosch.ebike.bes3.messagebus.StartAssistModePositionEnumType.StartAssistModePositionEnum;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit.DriveUnitDataPoints;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.IbdAssistMode;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.generalstatistics.GeneralStatisticsProperty;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.generalstatistics.GeneralStatisticsTexts;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.supportmode.SupportModeChartProperty;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.InjectTexts;
import com.bosch.ebike.diagnostic.bdp.ui.control.ridestatistics.RideStatisticsTableProperty;
import com.bosch.ebike.diagnostic.bdp.ui.control.supportmodetable.additionalinfotable.AdditionSupportModeInfoProperty;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.common.common.settings.data.UnitSystem;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.AssistModeChartData;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.AssistModeConfiguration;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.GeneralStatisticsData;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.RideStatisticsDataBes3;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.StartAssistModePosition;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.AssistModeChartData.ActualAssistModeChartData;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.AssistModeChartData.OffAssistModeChartData;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.AssistModeChartData.OtherAssistModeChartData;
import com.google.inject.Inject;
import com.vdurmont.semver4j.Semver;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BdSupportModeWrapper {
   private static final Logger LOGGER = LoggerFactory.getLogger(BdSupportModeWrapper.class);
   private static final Semver AVERAGE_CADENCE_MIN_BDU_SW_VERSION = new Semver("7.5.0");
   @Inject
   private Settings settings;
   @Inject
   private UiParticipantMixin uiParticipantMixin;
   @Inject
   private StatisticsRenderer statisticsRenderer;
   @Inject
   private RideStatisticsTableProperty rideStatisticsTableProperty;
   @InjectTexts
   private SupportModeTableTexts supportModeTableTexts;
   @InjectTexts
   private GeneralStatisticsTexts generalStatisticsTexts;
   private final ObservableList<IbdAssistMode> allAssistModes = FXCollections.observableArrayList();
   private RideStatistics rideStatistics;
   private Short averageRiderCadence;
   private final Consumer<UnitSystem> settingChangeListener = value -> {
      LOGGER.debug("Adapt ride statistic chart after settings changed");
      this.updateRideStatisticsChart();
      this.updateRideStatisticsTable();
   };

   public void load() {
      this.registerUnitSystemChangeListener();
      this.uiParticipantMixin.subscribeToDataPointAndReadFromUi(DriveUnit.INSTANCE.getDataPoints().getRideStatistics(), value -> {
         LOGGER.info("Ride statistics changed to {}", value);
         if (value != null) {
            this.rideStatistics = value;
            this.readAssistModes();
         } else {
            this.rideStatistics = null;
         }

         this.updateRideStatisticsChart();
         this.updateRideStatisticsTable();
      });
      this.uiParticipantMixin.subscribeToDataPointAndReadFromUi(DriveUnit.INSTANCE.getDataPoints().getAverageRiderCadence(), value -> {
         LOGGER.info("Average rider cadence changed to {}", value);
         this.averageRiderCadence = value;
         this.updateRideStatisticsTable();
      });
      this.addDataToGeneralStatistics();
      this.addDataToAdditionalSupportModeInfo();
   }

   public void unload() {
      this.unregisterUnitSystemChangeListener();
      this.uiParticipantMixin.unsubscribeAllFromDataPoint(DriveUnit.INSTANCE.getDataPoints().getRideStatistics());
   }

   private void registerUnitSystemChangeListener() {
      this.settings.subscribe(Setting.UnitSystem, this.settingChangeListener);
   }

   private void unregisterUnitSystemChangeListener() {
      this.settings.unsubscribe(Setting.UnitSystem, this.settingChangeListener);
   }

   public void readAssistModes() {
      Set<IbdAssistMode> assistModes = this.uiParticipantMixin.getBus().read(DriveUnit.INSTANCE.getDataPoints().getAssistModesInformation());
      if (assistModes != null) {
         this.allAssistModes.setAll(assistModes);
      } else {
         this.allAssistModes.clear();
      }
   }

   public void updateRideStatisticsChart() {
      ArrayList<AssistModeChartData> dataList = new ArrayList<>();
      ConfigId configId = ConfigId.newBuilder().setValue("0").build();
      CompletableFuture<Either<ErrorResult, AssistModeStatisticsNullable>> offModeAssistModeFuture = this.uiParticipantMixin
         .getBus()
         .rpcAsyncNative(DriveUnit.INSTANCE.getMethods().getGetAssistModeStatistics().getNativeAsync(), configId)
         .whenComplete((result, throwable) -> result.handle(EitherUtils.log(LOGGER), val -> {
            int distanceOff;
            if (val != null) {
               distanceOff = val.getValue().getDistance();
            } else {
               LOGGER.error("Error getting assist mode statistics for distanceOff");
               distanceOff = 0;
            }

            dataList.add(0, new OffAssistModeChartData(distanceOff));
         }));
      List<IbdAssistMode> activeModes = this.getActiveModes();
      activeModes.forEach(assistMode -> {
         if (!assistMode.getShortName().isEmpty()) {
            dataList.add(this.createAssistModeChartData(assistMode));
         }
      });
      List<IbdAssistMode> inactiveModes = this.getInactiveModes();
      int energyOther = inactiveModes.stream().mapToInt(IbdAssistMode::getEnergyConsumed).sum();
      int distanceOther = inactiveModes.stream().map(IbdAssistMode::getDistanceDriven).mapToInt(Integer::intValue).sum();
      dataList.add(new OtherAssistModeChartData(distanceOther, energyOther));
      offModeAssistModeFuture.whenComplete(
         (r, t) -> this.uiParticipantMixin.getUiExecutor().execute(() -> this.statisticsRenderer.setRideStatisticsChartData(dataList))
      );
   }

   private AssistModeChartData createAssistModeChartData(IbdAssistMode mode) {
      String displayName = mode.getShortName();
      String tooltipName = mode.getLongName();
      int distance = mode.getDistanceDriven();
      int energy = mode.getEnergyConsumed();
      return new ActualAssistModeChartData(distance, energy, displayName, tooltipName);
   }

   public void addDataToAdditionalSupportModeInfo() {
      Bus bus = this.uiParticipantMixin.getBus();
      DriveUnitDataPoints bduDps = DriveUnit.INSTANCE.getDataPoints();
      Boolean assistModesLocked = bus.read(bduDps.getAddingAssistModesLocked());
      StartAssistModePositionEnum startAssistModeConfig = bus.read(bduDps.getStartAssistModeConfiguration());
      StartAssistModeConfigurationOem startAssistModeConfigurationOem = bus.read(bduDps.getStartAssistModeConfigurationOem());
      AssistModeConfiguration data = new AssistModeConfiguration(
         assistModesLocked,
         startAssistModeConfig != null ? StartAssistModePosition.Companion.fromMessageBus(startAssistModeConfig) : null,
         startAssistModeConfigurationOem != null ? startAssistModeConfigurationOem.getStartAssistModePositionConfigurable() : null
      );
      this.statisticsRenderer.setAssistModeConfiguration(data);
   }

   public void addDataToGeneralStatistics() {
      Bus bus = this.uiParticipantMixin.getBus();
      DriveUnitDataPoints bduDps = DriveUnit.INSTANCE.getDataPoints();
      TuningDetectionInformation tuningInfo = bus.read(bduDps.getTuningDetection());
      Integer manipulationDetectionCount = tuningInfo == null ? null : tuningInfo.getTuningDetectionCounter();
      SpeedManipulationStatus speedManipulationStatus = bus.read(bduDps.getSpeedManipulationStatus());
      boolean isManipulated = speedManipulationStatus != null && speedManipulationStatus.getStatus();
      Long totalDistanceDriven = bus.read(bduDps.getOdometer());
      Integer powerOnTime = bus.read(bduDps.getPowerOnTime());
      Integer powerOnTimeWithMotorSupport = bus.read(bduDps.getPowerOnTimeWithMotorSupport());
      this.statisticsRenderer
         .setGeneralStatisticsData(
            new GeneralStatisticsData(manipulationDetectionCount, isManipulated, totalDistanceDriven, powerOnTime, powerOnTimeWithMotorSupport)
         );
   }

   public List<IbdAssistMode> getActiveModes() {
      return this.allAssistModes
         .stream()
         .filter(assistMode -> assistMode.getActive())
         .sorted(IbdAssistMode.getMinToMaxStrengthThenNameComparer())
         .collect(Collectors.toList());
   }

   public List<IbdAssistMode> getInactiveModes() {
      return this.allAssistModes.stream().filter(assistMode -> !assistMode.getActive()).collect(Collectors.toList());
   }

   private void updateRideStatisticsTable() {
      Bus bus = this.uiParticipantMixin.getBus();
      DriveUnitDataPoints bduDps = DriveUnit.INSTANCE.getDataPoints();
      Semver bduSwVersion = bus.read(bduDps.getSoftwareVersion());
      this.rideStatisticsTableProperty
         .update(
            Optional.ofNullable(this.rideStatistics)
               .map(
                  statistics -> new RideStatisticsDataBes3(
                     statistics.getConsumedEnergyMotorSupport(),
                     statistics.getConsumedEnergyOthers(),
                     Instant.ofEpochSecond(statistics.getLastResetTimestamp().getValue()),
                     statistics.getTotalDistance(),
                     statistics.getTotalDistanceInOffMode(),
                     AVERAGE_CADENCE_MIN_BDU_SW_VERSION.isLowerThanOrEqualTo(bduSwVersion) ? this.averageRiderCadence : null
                  )
               )
               .orElse(null)
         );
   }

   public RideStatisticsTableProperty rideStatisticsTableProperty() {
      return this.rideStatisticsTableProperty;
   }

   public GeneralStatisticsProperty generalStatisticsProperty() {
      return this.statisticsRenderer.getGeneralStatistics();
   }

   public SupportModeChartProperty rideStatisticsChartProperty() {
      return this.statisticsRenderer.getRideStatisticsChart();
   }

   ObservableList<IbdAssistMode> allAssistModes() {
      return this.allAssistModes;
   }

   public GeneralStatisticsTexts getGeneralStatisticsTexts() {
      return this.generalStatisticsTexts;
   }

   public SupportModeTableTexts getSupportModeTableTexts() {
      return this.supportModeTableTexts;
   }

   AdditionSupportModeInfoProperty getAdditionSupportModeInfoProperty() {
      return this.statisticsRenderer.getAdditionSupportModeInfo();
   }
}
