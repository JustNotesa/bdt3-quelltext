package com.bosch.ebike.diagnostic.base.domain.bike.service.bike.subcomponents;

import com.bosch.ebike.bes3.messagebus.ApplicationIdentifier;
import com.bosch.ebike.bes3.messagebus.ArrayOf5Uint32;
import com.bosch.ebike.bes3.messagebus.AssistModeInformation;
import com.bosch.ebike.bes3.messagebus.AssistModeInformationNullable;
import com.bosch.ebike.bes3.messagebus.AssistModeLongNames;
import com.bosch.ebike.bes3.messagebus.AssistModeShortNames;
import com.bosch.ebike.bes3.messagebus.AssistModeStatistics;
import com.bosch.ebike.bes3.messagebus.AssistModeStatisticsNullable;
import com.bosch.ebike.bes3.messagebus.BikeCategoryEnumMessage;
import com.bosch.ebike.bes3.messagebus.BikeLightConfigurationEnumMessage;
import com.bosch.ebike.bes3.messagebus.BikeLightConfigurationOem;
import com.bosch.ebike.bes3.messagebus.ConfigId;
import com.bosch.ebike.bes3.messagebus.DriveUnitFeaturePropertiesRelease1;
import com.bosch.ebike.bes3.messagebus.MultiPurposePortConfigurationEnumMessage;
import com.bosch.ebike.bes3.messagebus.SpeedManipulationStatus;
import com.bosch.ebike.bes3.messagebus.SpeedSourceConfigurationEnumMessage;
import com.bosch.ebike.bes3.messagebus.StartAssistModePositionEnumMessage;
import com.bosch.ebike.bes3.messagebus.String200Message;
import com.bosch.ebike.bes3.messagebus.String30Message;
import com.bosch.ebike.bes3.messagebus.String40Message;
import com.bosch.ebike.bes3.messagebus.UdsIdentificationData;
import com.bosch.ebike.bes3.messagebus.Uint16NormFactor10Message;
import com.bosch.ebike.bes3.messagebus.Uint8NormFactor10Message;
import com.bosch.ebike.diagnostic.base.domain.bike.util.mapping.DriveUnitProductCodeTypeVariantMapper;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.BduApplications;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Bike.Errors.ComponentDisconnected;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.BikeDataPoint;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ComponentRuntimeState;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.MainUseCase;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit.DriveUnitDataPoints;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.idconflict.IdConflict.DataPoints.IsIdConflictPresent;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.BduApplication;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.IbdAssistMode;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.MaximumMotorTorque;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.mapper.DomainFrameworkMappersKt;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.messagebus.DriveUnitMessageBusWrapper;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.messagebus.MessageBusConversionsKt;
import com.bosch.ebike.diagnostic.base.domain.framework.util.AsyncUtils;
import com.bosch.ebike.diagnostic.base.domain.framework.util.CollectionUtils;
import com.bosch.ebike.diagnostic.common.bus.Constraint;
import com.bosch.ebike.diagnostic.common.bus.DataPoint;
import com.bosch.ebike.diagnostic.common.bus.Constraint.DependsOn;
import com.bosch.ebike.diagnostic.common.bus.Constraint.Length;
import com.bosch.ebike.diagnostic.common.bus.Constraint.Range;
import com.bosch.ebike.diagnostic.common.common.ConversionsKt;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ExceptionThrown;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.Interrupted;
import com.bosch.ebike.diagnostic.common.common.data.EConnectedState;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.service.bes3.bike.Bes3BduAdapter;
import com.google.common.base.Strings;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import kotlin.Pair;
import kotlin.Unit;
import kotlinx.coroutines.flow.Flow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
public class DriveUnitParticipant extends ComponentParticipant<DriveUnit> {
   private static final Logger LOGGER = LoggerFactory.getLogger(DriveUnitParticipant.class);
   @Inject
   DriveUnitMessageBusWrapper messageBusWrapper;
   @Inject
   Bes3BduAdapter bduAdapter;
   public static final String CONFIG_ID_CARGO_LINE_BDU374X = "P100E374X0";
   public static final String CONFIG_ID_PERFORMANCE_LINE_CX_BDU374X = "P100M374X0";
   public static final String CONFIG_ID_CARGO_LINE_BDU384X = "P100M384XC";
   public static final String CONFIG_ID_PERFORMANCE_LINE_CX_BDU384X = "P100M384X0";
   public static final Map<String, TYPE_VARIANT> BDU374X_CONFIG_ID_TO_TYPE_VARIANT_MAP = Map.of(
      "P100E374X0", TYPE_VARIANT.DRIVE_UNIT_CARGO_LINE_BDU374X, "P100M374X0", TYPE_VARIANT.DRIVE_UNIT_PERFORMANCE_LINE_CX_BDU374X
   );
   public static final Map<String, TYPE_VARIANT> BDU384X_CONFIG_ID_TO_TYPE_VARIANT_MAP = Map.of(
      "P100M384XC", TYPE_VARIANT.DRIVE_UNIT_CARGO_LINE_BDU384X, "P100M384X0", TYPE_VARIANT.DRIVE_UNIT_PERFORMANCE_LINE_CX_BDU384X
   );

   @Inject
   public DriveUnitParticipant(ComponentAddresses componentAddresses) {
      super(
         DriveUnit.INSTANCE,
         List.of(
            DriveUnit.INSTANCE.getDataPoints().getAvailableAssistModesLower(),
            DriveUnit.INSTANCE.getDataPoints().getAvailableAssistModesUpper(),
            DriveUnit.INSTANCE.getDataPoints().getRequiredAssistModesLower(),
            DriveUnit.INSTANCE.getDataPoints().getRequiredAssistModesUpper(),
            DriveUnit.INSTANCE.getDataPoints().getAvailableAssistModesUpdates(),
            DriveUnit.INSTANCE.getDataPoints().getProductApplicationAvailableUpdate(),
            DriveUnit.INSTANCE.getDataPoints().getGearshiftApplicationAvailableUpdate(),
            DriveUnit.INSTANCE.getDataPoints().getRegioSpeedApplicationAvailableUpdate(),
            DriveUnit.INSTANCE.getDataPoints().getAssistModesInformation()
         ),
         DriveUnitProductCodeTypeVariantMapper.INSTANCE,
         componentAddresses
      );
      this.silentUpdate(DriveUnit.INSTANCE.getDataPoints().getRequiredAssistModesLower(), new HashMap<>());
      this.silentUpdate(DriveUnit.INSTANCE.getDataPoints().getRequiredAssistModesUpper(), new HashMap<>());
      this.silentUpdate(DriveUnit.INSTANCE.getDataPoints().getAvailableAssistModesLower(), new HashMap<>());
      this.silentUpdate(DriveUnit.INSTANCE.getDataPoints().getAvailableAssistModesUpper(), new HashMap<>());
      this.silentUpdate(DriveUnit.INSTANCE.getDataPoints().getAvailableAssistModesUpdates(), new HashMap<>());
      this.silentUpdate(DriveUnit.INSTANCE.getDataPoints().getAssistModesInformation(), new HashSet<>());
   }

   @NotNull
   protected DriveUnitMessageBusWrapper getMessageBusWrapper() {
      return this.messageBusWrapper;
   }

   @Override
   protected void doInit() {
      super.doInit();
      DriveUnitDataPoints dps = this.getBaseAddressBook().getDataPoints();
      DriveUnitMessageBusWrapper mb = this.getMessageBusWrapper();
      this.registerBikeDataPoint(dps.getAssistMode(), mb.getAssistMode(), ConversionsKt.ubyteToShort());
      this.registerBikeDataPoint(dps.getProductLine(), mb.getProductLine(), String40Message::getValue);
      Set<MainUseCase> manual = Set.of(MainUseCase.DISABLED);
      Set<MainUseCase> diagnosis = Set.of(MainUseCase.DIAGNOSIS);
      Set<MainUseCase> diagnosisAndConfig = Set.of(MainUseCase.DIAGNOSIS, MainUseCase.LOAD_CONFIGURATION_FROM_BIKE);
      Set<MainUseCase> everywhereButProduction = Set.of(MainUseCase.DIAGNOSIS, MainUseCase.START_CENTER, MainUseCase.LOAD_CONFIGURATION_FROM_BIKE);
      this.registerBikeDataPoint(diagnosisAndConfig, dps.getOemBrandIdentifier(), mb.getOemBrandIdentifier(), String30Message::getValue);
      this.registerBikeDataPoint(diagnosisAndConfig, dps.getOemBrandName(), mb.getOemBrandName(), String30Message::getValue);
      this.registerBikeDataPoint(diagnosisAndConfig, dps.getOemBikeModelId(), mb.getOemBikeModelId(), String200Message::getValue);
      this.registerBikeDataPoint(diagnosisAndConfig, dps.getOemBikeId(), mb.getOemBikeId(), String30Message::getValue);
      this.registerBikeDataPoint(diagnosisAndConfig, dps.getOemManufacturingLocation(), mb.getOemManufacturingLocation(), String30Message::getValue);
      this.registerBikeDataPoint(diagnosisAndConfig, dps.getOemManufacturingLine(), mb.getOemManufacturingLine(), String30Message::getValue);
      this.registerBikeDataPoint(diagnosisAndConfig, dps.getOemManufacturingDate(), mb.getOemManufacturingDate());
      this.registerBikeDataPoint(diagnosisAndConfig, dps.getOemFreeTextField(), mb.getOemFreeTextField(), String30Message::getValue);
      this.registerBikeDataPoint(everywhereButProduction, dps.getBikeId(), mb.getBikeId(), MessageBusConversionsKt::toUuid);
      this.registerBikeDataPoint(
         diagnosisAndConfig,
         dps.getMaximumGearRatio(),
         mb.getMaximumGearRatio(),
         it -> com.bosch.ebike.messagebus.MessageBus.DriveUnit.normalizeMaximumGearRatio(it.getValue())
      );
      this.registerBikeDataPoint(diagnosis, dps.getGearingSystem(), mb.getGearingSystem(), String40Message::getValue);
      this.registerBikeDataPoint(diagnosisAndConfig, dps.getStartAssistModeConfigurationOem(), mb.getStartAssistModeConfigurationOem());
      this.registerBikeDataPoint(
         diagnosis,
         dps.getStartAssistModeConfiguration(),
         mb.getStartAssistModeConfiguration(),
         StartAssistModePositionEnumMessage::getValue,
         e -> StartAssistModePositionEnumMessage.newBuilder().setValue(e).build()
      );
      this.registerBikeDataPoint(diagnosisAndConfig, dps.getRearWheelCircumferenceOem(), mb.getRearWheelCircumferenceOem(), it -> it.getValue() * 0.1);
      this.registerBikeDataPoint(diagnosis, dps.getRearWheelCircumferenceUserLimits(), mb.getRearWheelCircumferenceUserLimits());
      this.registerBikeDataPoint(everywhereButProduction, dps.getBikeLightAvailable(), mb.getBikeLightAvailable());
      this.registerBikeDataPoint(diagnosisAndConfig, dps.getBikeLightConfigurationOem(), mb.getBikeLightConfigurationOem());
      this.registerBikeDataPoint(
         diagnosis,
         dps.getRearWheelCircumferenceUser(),
         mb.getRearWheelCircumferenceUser(),
         it -> com.bosch.ebike.messagebus.MessageBus.DriveUnit.normalizeRearWheelCircumferenceUser(it.getValue()),
         d -> Uint16NormFactor10Message.newBuilder().setValue(com.bosch.ebike.messagebus.MessageBus.DriveUnit.denormalizeRearWheelCircumferenceUser(d)).build()
      );
      this.registerBikeDataPoint(
         diagnosisAndConfig,
         dps.getBikeLightConfiguration(),
         mb.getBikeLightConfiguration(),
         BikeLightConfigurationEnumMessage::getValue,
         e -> BikeLightConfigurationEnumMessage.newBuilder().setValue(e).build()
      );
      this.registerBikeDataPoint(
         diagnosisAndConfig,
         dps.getBikeLightPower(),
         mb.getBikeLightPower(),
         it -> com.bosch.ebike.messagebus.MessageBus.DriveUnit.normalizeBikeLightPower(it.getValue()),
         d -> Uint8NormFactor10Message.newBuilder().setValue(com.bosch.ebike.messagebus.MessageBus.DriveUnit.denormalizeBikeLightPower(d)).build()
      );
      this.registerBikeDataPoint(diagnosis, dps.getBikeLight(), mb.getBikeLight(), identity(), identity());
      this.registerBikeDataPoint(diagnosisAndConfig, dps.getOemPortConfiguration(), mb.getOemPortConfiguration());
      this.registerBikeDataPoint(diagnosisAndConfig, dps.getOemMultiPurposePortConfiguration(), mb.getOemMultiPurposePortConfiguration());
      this.registerBikeDataPoint(diagnosisAndConfig, dps.getLowPowerPortActive(), mb.getLowPowerPortActive(), identity(), identity());
      this.registerBikeDataPoint(dps.getHighPowerPortActive(), mb.getHighPowerPortActive());
      this.registerBikeDataPoint(
         diagnosisAndConfig,
         dps.getMultiPurposePortStatus(),
         mb.getMultiPurposePortStatus(),
         MultiPurposePortConfigurationEnumMessage::getValue,
         it -> MultiPurposePortConfigurationEnumMessage.newBuilder().setValue(it).build()
      );
      this.registerBikeDataPoint(diagnosis, dps.getProductApplicationRequired(), mb.getProductApplicationRequired(), this::applicationAssistModeConverter);
      this.registerBikeDataPoint(diagnosisAndConfig, dps.getProductApplicationAvailable(), mb.getProductApplicationAvailable());
      this.registerBikeDataPoint(diagnosis, dps.getGearshiftApplicationRequired(), mb.getGearshiftApplicationRequired(), this::applicationAssistModeConverter);
      this.registerBikeDataPoint(diagnosisAndConfig, dps.getGearshiftApplicationAvailable(), mb.getGearshiftApplicationAvailable());
      this.registerBikeDataPoint(diagnosis, dps.getRegioSpeedApplicationRequired(), mb.getRegioSpeedApplicationRequired(), this::applicationAssistModeConverter);
      this.registerBikeDataPoint(diagnosisAndConfig, dps.getRegioSpeedApplicationAvailable(), mb.getRegioSpeedApplicationAvailable());
      this.registerBikeDataPoint(
         diagnosisAndConfig,
         dps.getRequiredAssistModesLower(),
         mb.getRequiredAssistModesLower(),
         ids -> ids.getValueList()
            .stream()
            .filter(id -> !Strings.isNullOrEmpty(id.getConfigId().getValue()))
            .collect(Collectors.toMap(id -> id.getConfigId().getValue(), ApplicationIdentifier::getConfigVersion, (c1, c2) -> c2))
      );
      this.registerBikeDataPoint(
         diagnosisAndConfig,
         dps.getRequiredAssistModesUpper(),
         mb.getRequiredAssistModesUpper(),
         ids -> ids.getValueList()
            .stream()
            .filter(id -> !Strings.isNullOrEmpty(id.getConfigId().getValue()))
            .collect(Collectors.toMap(id -> id.getConfigId().getValue(), ApplicationIdentifier::getConfigVersion, (c1, c2) -> c2))
      );
      this.registerBikeDataPoint(
         diagnosisAndConfig,
         dps.getAvailableAssistModesLower(),
         mb.getAvailableAssistModesLower(),
         ids -> ids.getValueList()
            .stream()
            .filter(id -> !Strings.isNullOrEmpty(id.getConfigId().getValue()))
            .collect(Collectors.toMap(id -> id.getConfigId().getValue(), ApplicationIdentifier::getConfigVersion, (c1, c2) -> c2))
      );
      this.registerBikeDataPoint(
         diagnosisAndConfig,
         dps.getAvailableAssistModesUpper(),
         mb.getAvailableAssistModesUpper(),
         ids -> ids.getValueList()
            .stream()
            .filter(id -> !Strings.isNullOrEmpty(id.getConfigId().getValue()))
            .collect(Collectors.toMap(id -> id.getConfigId().getValue(), ApplicationIdentifier::getConfigVersion, (c1, c2) -> c2))
      );
      this.registerBikeDataPoint(
         manual,
         dps.getActiveAssistModes(),
         mb.getActiveAssistModes(),
         ids -> ids.getValueList().stream().map(ConfigId::getValue).filter(id -> !Strings.isNullOrEmpty(id)).collect(Collectors.toSet()),
         ids -> DriveUnit.createPaddedAssistModeIdentifierArray(ids.stream())
      );
      this.registerBikeDataPoint(diagnosisAndConfig, dps.getAddingAssistModesLocked(), mb.getAddingAssistModesLocked());
      this.registerBikeDataPoint(everywhereButProduction, dps.getOemSpeedSourceConfiguration(), mb.getOemSpeedSourceConfiguration());
      this.registerBikeDataPoint(diagnosis, dps.getSpeedSource(), mb.getSpeedSource(), SpeedSourceConfigurationEnumMessage::getValue);
      this.registerBikeDataPoint(diagnosisAndConfig, dps.getBikeCategory(), mb.getBikeCategory(), BikeCategoryEnumMessage::getValue);
      this.registerBikeDataPoint(diagnosisAndConfig, dps.getBikeCategoryConfiguration(), mb.getBikeCategoryConfiguration());
      this.registerBikeDataPoint(diagnosis, dps.getWalkAssistConfigurationOem(), mb.getWalkAssistConfigurationOem());
      this.registerBikeDataPoint(diagnosis, dps.getWalkAssistConfiguration(), mb.getWalkAssistConfiguration(), identity(), identity());
      this.registerBikeDataPoint(
         diagnosisAndConfig,
         dps.getBatteryKeyLockNumber(),
         mb.getBatteryKeyLockNumber(),
         String30Message::getValue,
         s -> String30Message.newBuilder().setValue(s).build()
      );
      this.registerBikeDataPoint(diagnosis, dps.getTuningDetection(), mb.getTuningDetection());
      this.registerBikeDataPoint(diagnosisAndConfig, dps.getConnectModuleReady(), mb.getConnectModuleReady());
      this.registerBikeDataPoint(diagnosisAndConfig, dps.getRangeExtenderReady(), mb.getRangeExtenderReady());
      this.registerBikeDataPoint(everywhereButProduction, dps.getMaximumAvailableMotorTorque(), mb.getMaximumAvailableMotorTorque(), MaximumMotorTorque::new);
      this.registerBikeDataPoint(diagnosisAndConfig, dps.getAssistModeShortNames(), mb.getAssistModeShortNames(), AssistModeShortNames::getValueList);
      this.registerBikeDataPoint(diagnosisAndConfig, dps.getAssistModeLongNames(), mb.getAssistModeLongNames(), AssistModeLongNames::getValueList);
      this.registerBikeDataPoint(diagnosis, dps.getAssistModeColors(), mb.getAssistModeColors(), ArrayOf5Uint32::getValueList);
      this.registerBikeDataPoint(diagnosis, dps.getOdometer(), mb.getOdometer(), ConversionsKt.uintToLong());
      this.registerBikeDataPoint(diagnosis, dps.getPowerOnTime(), mb.getPowerOnTime(), ConversionsKt.ushortToInt());
      this.registerBikeDataPoint(diagnosis, dps.getPowerOnTimeWithMotorSupport(), mb.getPowerOnTimeWithMotorSupport(), ConversionsKt.ushortToInt());
      this.registerBikeDataPoint(diagnosis, true, true, dps.getComponentLocked(), mb.getComponentLocked());
      this.registerBikeDataPoint(diagnosis, dps.getComponentLockConfiguration(), mb.getComponentLockConfiguration());
      this.registerAbsDataPoints(dps, mb, diagnosisAndConfig);
      this.registerBikeDataPoint(diagnosis, dps.getSpeedManipulationStatus(), mb.getSpeedManipulationStatus());
      this.registerBikeDataPoint(
         diagnosis,
         true,
         true,
         dps.getDisplayedBikeSpeed(),
         mb.getDisplayedBikeSpeed(),
         intMessage -> com.bosch.ebike.messagebus.MessageBus.DriveUnit.normalizeDisplayedBikeSpeed(intMessage.getValue())
      );
      this.registerBikeDataPoint(
         diagnosis,
         true,
         true,
         dps.getExtendedBikeSpeed(),
         mb.getExtendedBikeSpeed(),
         value -> new Pair<>(
            com.bosch.ebike.messagebus.MessageBus.DriveUnit.normalizeExtendedBikeSpeedPrimary(value.getPrimary()),
            com.bosch.ebike.messagebus.MessageBus.DriveUnit.normalizeExtendedBikeSpeedSecondary(value.getSecondary())
         )
      );
      this.registerBikeDataPoint(diagnosis, dps.getRideStatistics(), mb.getRideStatistics());
      this.registerBikeDataPoint(diagnosis, true, true, dps.getAverageRiderCadence(), mb.getAverageRiderCadence());
      this.registerBikeDataPoint(diagnosis, dps.getFeaturePropertiesRelease1(), mb.getDriveUnitFeaturePropertiesRelease1());
      this.registerBikeDataPoint(diagnosis, dps.getFeaturePropertiesRelease2(), mb.getDriveUnitFeaturePropertiesRelease2());
      this.registerBikeRpc(this.getBaseAddressBook().getMethods().getSetUdamValuesParameters(), mb.getSetUdamValuesParameters());
      this.registerBikeRpc(this.getBaseAddressBook().getMethods().getResetUdamValues(), mb.getResetUdamValues());
      this.registerBikeRpc(this.getBaseAddressBook().getMethods().getResetRangeCalculation(), mb.getResetRangeCalculation());
      this.registerBikeRpc(this.getBaseAddressBook().getMethods().getResetRideStatistics(), mb.getResetRideStatistics());
      this.registerBikeRpc(this.getBaseAddressBook().getMethods().getGetAssistModeInformation(), mb.getGetAssistModeInformation());
      this.registerBikeRpc(this.getBaseAddressBook().getMethods().getGetAssistModeStatistics(), mb.getGetAssistModeStatistics());
      this.registerBikeRpc(this.getBaseAddressBook().getMethods().getAssistModeStrength(), mb.getAssistModeStrength(), identity(), ConversionsKt.uintToInt());
      this.registerBikeRpc(this.getBaseAddressBook().getMethods().getAssistModeIsOemAdjustable(), mb.getAssistModeIsOemAdjustable());
      this.registerBikeRpc(this.getBaseAddressBook().getMethods().getReadUdamValues(), mb.getReadUdamValues());
      this.registerBikeRpc(this.getBaseAddressBook().getMethods().getReadUdamDefaultValues(), mb.getReadUdamDefaultValues());
      this.registerBikeRpc(this.getBaseAddressBook().getMethods().getReadUdamLimits(), mb.getReadUdamLimits());
      var oemAllowsConfiguration = new Constraint<BikeLightConfigurationOem>() {
         @Nullable
         public String getMessage(BikeLightConfigurationOem bikeLightConfigurationOem) {
            return bikeLightConfigurationOem != null && bikeLightConfigurationOem.getBikeLightConfigurable() ? null : "Can't configure bike light";
         }
      };
      this.registerDataPointConstraint(dps.getBikeLightAvailable(), new DependsOn<>(this.bus, dps.getBikeLightConfigurationOem(), oemAllowsConfiguration));
      this.registerDataPointConstraint(dps.getMaximumGearRatio(), new Range<>(0.25, 6.0));
      this.registerDataPointConstraint(dps.getRearWheelCircumferenceOem(), new Range<>(750.0, 3000.0));
      this.registerDataPointConstraint(dps.getBikeLightPower(), new Range<>(1.0, 18.0));
      this.registerDataPointConstraint(dps.getOemManufacturingLocation(), new Length(0, 30));
      this.registerDataPointConstraint(dps.getOemManufacturingLine(), new Length(0, 30));
      this.registerDataPointConstraint(dps.getBatteryKeyLockNumber(), new Length(0, 30));
      this.registerDataPointConstraint(dps.getOemFreeTextField(), new Length(0, 30));
      this.registerDataPointConstraint(dps.getOemBikeId(), new Length(0, 30));
      this.registerDataPointConstraint(dps.getOemBrandIdentifier(), new Length(0, 30));
      this.registerMethodWrapped(dps.getAssistModesInformation().getForceUpdate().getNativeAsync(), this::updateAssistModeInformationNativeAsync);
      this.registerMethod(dps.getAssistModesInformation().getForceUpdate(), this::updateAssistModeInformation);
      this.registerMethod(DriveUnit.INSTANCE.getMethods().getGetApplications(), this::getApplications);
   }

   private Either<ErrorResult, BduApplications> getApplications(Unit unit) {
      DriveUnitDataPoints duDps = DriveUnit.INSTANCE.getDataPoints();
      BduApplication productId = this.bus.read(duDps.getProductApplicationRequired());
      BduApplication gearId = this.bus.read(duDps.getGearshiftApplicationRequired());
      BduApplication speedId = this.bus.read(duDps.getRegioSpeedApplicationRequired());
      Map<String, Integer> availableAssistModesLower = this.bus.read(duDps.getAvailableAssistModesLower());
      Map<String, Integer> availableAssistModesUpper = this.bus.read(duDps.getAvailableAssistModesUpper());
      Map<String, Integer> availableAssistModes = CollectionUtils.safeUnion(availableAssistModesLower, availableAssistModesUpper);
      Map<String, Integer> requiredAssistModesLower = this.bus.read(duDps.getRequiredAssistModesLower());
      Map<String, Integer> requiredAssistModesUpper = this.bus.read(duDps.getRequiredAssistModesUpper());
      Map<String, Integer> requiredAssistModes = CollectionUtils.safeUnion(requiredAssistModesLower, requiredAssistModesUpper);
      Set<BduApplication> allAssistModes = CollectionUtils.safeUnion(requiredAssistModes, availableAssistModes)
         .entrySet()
         .stream()
         .map(it -> new BduApplication(it.getKey(), it.getValue()))
         .collect(Collectors.toSet());
      if (productId != null && gearId != null && speedId != null) {
         return Either.right(new BduApplications(productId, gearId, speedId, allAssistModes));
      }

      LOGGER.error("One of these is null: {} | {} | {}", productId, gearId, speedId);
      return Either.left(new ComponentDisconnected(DriveUnit.INSTANCE));
   }

   @Override
   protected void determineTypeVariant() {
      super.determineTypeVariant();
      BikeDataPoint<TYPE_VARIANT> dataPointCurrentTypeVariant = this.getBaseAddressBook().getDataPoints().getTypeVariant();
      this.subscribeToDataPointAndRead(
         this.getBaseAddressBook().getDataPoints().getProductApplicationRequired(),
         appAssMode -> {
            TYPE_VARIANT currentTypeVariant = this.readOwn(dataPointCurrentTypeVariant);
            if (TYPE_VARIANT.DRIVE_UNIT_BDU374X_UNKNOWN_PRODUCT_ID == currentTypeVariant) {
               Optional.ofNullable(DomainFrameworkMappersKt.appAssistModeToConfigId(appAssMode))
                  .map(BDU374X_CONFIG_ID_TO_TYPE_VARIANT_MAP::get)
                  .ifPresent(typeVariant -> this.update(dataPointCurrentTypeVariant, typeVariant));
            } else if (TYPE_VARIANT.DRIVE_UNIT_BDU384X_UNKNOWN_PRODUCT_ID == currentTypeVariant) {
               Optional.ofNullable(DomainFrameworkMappersKt.appAssistModeToConfigId(appAssMode))
                  .map(BDU384X_CONFIG_ID_TO_TYPE_VARIANT_MAP::get)
                  .ifPresent(typeVariant -> this.update(dataPointCurrentTypeVariant, typeVariant));
            }
         }
      );
   }

   private void registerAbsDataPoints(DriveUnitDataPoints dps, DriveUnitMessageBusWrapper mb, Set<MainUseCase> diagnosisAndConfig) {
      this.registerBikeDataPoint(diagnosisAndConfig, dps.getFrontAntiLockBrakeSystemAssembled(), mb.getFrontAntiLockBrakeSystemAssembled());
   }

   @NotNull
   @Override
   protected Flow<EConnectedState> getDelegateConnectedDataPoint() {
      return this.bduAdapter.getConnectedState();
   }

   @Override
   protected BikeDataPoint<UdsIdentificationData> getBootloaderStateDataPoint() {
      return RemoteControl.INSTANCE.getDataPoints().getDriveUnitUdsIdentificationData();
   }

   @NotNull
   @Override
   protected List<DataPoint<?>> getDataPointsForClearOnConnectionLoss() {
      List<DataPoint<?>> superList = super.getDataPointsForClearOnConnectionLoss();
      superList.add(this.getBaseAddressBook().getDataPoints().getAssistModesInformation());
      superList.add(this.getBaseAddressBook().getDataPoints().getAvailableAssistModesUpdates());
      superList.add(this.getBaseAddressBook().getDataPoints().getGearshiftApplicationAvailableUpdate());
      superList.add(this.getBaseAddressBook().getDataPoints().getProductApplicationAvailableUpdate());
      superList.add(this.getBaseAddressBook().getDataPoints().getRegioSpeedApplicationAvailableUpdate());
      return superList;
   }

   private BduApplication applicationAssistModeConverter(ApplicationIdentifier msg) {
      return new BduApplication(msg.getConfigId().getValue(), msg.getConfigVersion());
   }

   @Override
   protected boolean componentIsLocked() {
      DriveUnitFeaturePropertiesRelease1 duFeatureProperties = this.readOwn(DriveUnit.INSTANCE.getDataPoints().getFeaturePropertiesRelease1());
      boolean duSupportsLockFeature = duFeatureProperties != null && duFeatureProperties.getComponentLockingSupport();
      Boolean isLocked = this.readOwn(this.getBaseAddressBook().getDataPoints().getComponentLocked());
      return duSupportsLockFeature && Boolean.TRUE.equals(isLocked);
   }

   @Override
   public boolean componentIsMissing() {
      EConnectedState connectedState = this.readOwn(this.getBaseAddressBook().getDataPoints().getConnectedState());
      return !EConnectedState.isConnected(connectedState);
   }

   @Override
   protected boolean componentIsManipulated() {
      SpeedManipulationStatus value = this.readOwn(this.getBaseAddressBook().getDataPoints().getSpeedManipulationStatus());
      return value != null ? Boolean.TRUE.equals(value.getStatus()) : false;
   }

   @Override
   public boolean componentIsNotConfigured() {
      BduApplication productApplicationRequired = this.readOwn(this.getBaseAddressBook().getDataPoints().getProductApplicationRequired());
      UUID id = this.readOwn(this.getBaseAddressBook().getDataPoints().getBikeId());
      return productApplicationRequired == null || id == null || id.getLeastSignificantBits() == 0L && id.getMostSignificantBits() == 0L;
   }

   @Override
   protected void subscribeComponentRuntimeState() {
      super.subscribeComponentRuntimeState();
      this.subscribeToDataPoint(IsIdConflictPresent.INSTANCE, (java.util.function.Consumer) discard -> this.updateComponentRuntimeState());
      this.subscribeToDataPoint(this.getBaseAddressBook().getDataPoints().getComponentLocked(), (java.util.function.Consumer) discard -> this.updateComponentRuntimeState());
   }

   @NotNull
   @Override
   public Set<ComponentRuntimeState> recomputeComponentSpecialStates() {
      Set<ComponentRuntimeState> result = super.recomputeComponentSpecialStates();
      if (Boolean.TRUE.equals(this.bus.read(IsIdConflictPresent.INSTANCE))) {
         result.add(ComponentRuntimeState.ID_CONFLICT);
      }

      return result;
   }

   @Override
   protected void onProductConnection(@NotNull Set<? extends MainUseCase> useCases) {
      this.initiallyReadAssistModesInformation(useCases);
      super.onProductConnection(useCases);
   }

   private void initiallyReadAssistModesInformation(Set<? extends MainUseCase> useCases) {
      if (useCases.contains(MainUseCase.DIAGNOSIS) || useCases.contains(MainUseCase.LOAD_CONFIGURATION_FROM_BIKE)) {
         BikeDataPoint<Set<IbdAssistMode>> assistModesDp = DriveUnit.INSTANCE.getDataPoints().getAssistModesInformation();
         if (!this.bulkReadQueueContains(assistModesDp) && this.<Set<IbdAssistMode>>readOwn(assistModesDp) == null) {
            this.updateAssistModeInformationNativeAsync(false);
         }
      }
   }

   private CompletableFuture<Either<ErrorResult, IbdAssistMode>> getIbdAssistMode(String assistModeId) {
      ConfigId configId = ConfigId.newBuilder().setValue(assistModeId).build();
      Set<String> brcAssistModes = this.readOwn(DriveUnit.INSTANCE.getDataPoints().getActiveAssistModes());
      CompletableFuture<AssistModeStatistics> statsFuture = this.getAssistModeStatistics(configId);
      return statsFuture.thenCompose(
         stats -> this.bus
            .rpcAsyncNative(DriveUnit.INSTANCE.getMethods().getGetAssistModeInformation().getNativeAsync(), configId)
            .thenCompose(
               it -> compose(
                  it.observeLeft(error -> LOGGER.error("Error reading assist mode information for id '{}': {}", configId.getValue(), error)),
                  () -> this.bus.rpcAsyncNative(DriveUnit.INSTANCE.getMethods().getAssistModeStrength().getNativeAsync(), configId),
                  Pair::new
               )
            )
            .thenApply(
               it -> it.observeLeft(error -> LOGGER.error("Error reading assist mode strength for id '{}': {}", configId.getValue(), error))
                  .mapRight(infoAndStrength -> this.createIbdAssistMode(infoAndStrength, brcAssistModes, stats))
            )
      );
   }

   private IbdAssistMode createIbdAssistMode(
      Pair<? extends AssistModeInformationNullable, ? extends Integer> infoAndStrength, Set<String> brcAssistModes, AssistModeStatistics stats
   ) {
      AssistModeInformation info = infoAndStrength.getFirst().getValue();
      Integer strength = infoAndStrength.getSecond();
      String assistModeId = info.getIdentifier().getConfigId().getValue();
      int version = info.getIdentifier().getConfigVersion();
      return new IbdAssistMode(
         assistModeId,
         version,
         info.getNameLong(),
         info.getNameShort(),
         strength,
         brcAssistModes != null && brcAssistModes.contains(assistModeId),
         info.getUserAdjusted(),
         stats.getDistance(),
         stats.getConsumedEnergy()
      );
   }

   private CompletableFuture<AssistModeStatistics> getAssistModeStatistics(ConfigId configId) {
      CompletableFuture<Either<ErrorResult, AssistModeStatisticsNullable>> asyncResult = this.bus
         .rpcAsyncNative(DriveUnit.INSTANCE.getMethods().getGetAssistModeStatistics().getNativeAsync(), configId);
      return asyncResult.thenApply(
         it -> it.observeLeft(errorResult -> LOGGER.error("Error reading assist mode statistics for id '{}': {}", configId.getValue(), errorResult))
            .orElse(AssistModeStatisticsNullable.newBuilder().setValue(AssistModeStatistics.newBuilder().setConsumedEnergy(0).setDistance(0).build()).build())
            .getValue()
      );
   }

   private Either<ErrorResult, Set<IbdAssistMode>> updateAssistModeInformation(Boolean updateInBackground) {
      DriveUnitDataPoints dps = this.getBaseAddressBook().getDataPoints();

      try {
         return this.updateAssistModeInformationNativeAsync(updateInBackground).get();
      } catch (InterruptedException e) {
         Thread.currentThread().interrupt();
         LOGGER.error("Interrupted getting assist mode information", e);
         this.publishSilencedUpdate(this.resetDataPoint(dps.getAssistModesInformation()));
         return Either.left(new Interrupted(null));
      } catch (ExecutionException e) {
         LOGGER.error("Error getting assist mode information", e);
         this.publishSilencedUpdate(this.resetDataPoint(dps.getAssistModesInformation()));
         return Either.left(new ExceptionThrown(e));
      }
   }

   protected CompletableFuture<Either<ErrorResult, Set<IbdAssistMode>>> updateAssistModeInformationNativeAsync(Boolean updateInBackground) {
      DriveUnitDataPoints dps = this.getBaseAddressBook().getDataPoints();
      if (!Boolean.TRUE.equals(updateInBackground)) {
         this.addDataPointToBulkReadQueue(dps.getAssistModesInformation());
      }

      return this.forceReadAssistModesInformation(updateInBackground).whenComplete((result, t) -> {
         if (!Boolean.TRUE.equals(updateInBackground)) {
            this.removeDataPointFromBulkReadQueue(dps.getAssistModesInformation());
         }

         result.handle(e -> {
            EitherUtils.log(LOGGER, e);
            this.publishSilencedUpdate(this.resetDataPoint(dps.getAssistModesInformation()));
         }, ami -> this.update(dps.getAssistModesInformation(), ami));
      });
   }

   private CompletableFuture<Either<ErrorResult, Set<IbdAssistMode>>> forceReadAssistModesInformation(boolean updateInBackground) {
      DriveUnitDataPoints duDps = DriveUnit.INSTANCE.getDataPoints();
      return this.readOwnBikeDataPoint(updateInBackground, duDps.getActiveAssistModes())
         .thenCompose(
            unused -> compose((Either<ErrorResult, ?>)unused, () -> this.readOwnBikeDataPoint(updateInBackground, duDps.getAvailableAssistModesLower()))
         )
         .thenCompose(
            allAssistModesLower -> compose(
               (Either<ErrorResult, Map<String, Integer>>)allAssistModesLower,
               () -> this.readOwnBikeDataPoint(updateInBackground, duDps.getAvailableAssistModesUpper()),
               Pair::new
            )
         )
         .thenCompose(
            result -> result.andThenAsync(
               assistModePair -> {
                  Map<String, Integer> allAssistModesLower = (Map<String, Integer>)assistModePair.getFirst();
                  Map<String, Integer> allAssistModesUpper = (Map<String, Integer>)assistModePair.getSecond();
                  Map<String, Integer> allAssistModes = CollectionUtils.safeUnion(allAssistModesLower, allAssistModesUpper);
                  List<CompletableFuture<Either<ErrorResult, IbdAssistMode>>> assistModeFutures = allAssistModes.keySet()
                     .stream()
                     .map(this::getIbdAssistMode)
                     .collect(Collectors.toList());
                  CompletableFuture<Stream<Either<ErrorResult, IbdAssistMode>>> futureOfListOfEitherOfAssistMode = AsyncUtils.collectStream(assistModeFutures);
                  return futureOfListOfEitherOfAssistMode.thenApply(
                     it -> it.collect(EitherUtils.streamCollectDirect()).mapRight(assistModes -> assistModes.collect(Collectors.toSet()))
                  );
               }
            )
         );
   }
}
