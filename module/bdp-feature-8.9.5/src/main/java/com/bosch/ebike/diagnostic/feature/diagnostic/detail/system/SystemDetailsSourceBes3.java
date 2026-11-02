package com.bosch.ebike.diagnostic.feature.diagnostic.detail.system;

import com.bosch.ebike.bes3.messagebus.AssistModeStatistics;
import com.bosch.ebike.bes3.messagebus.AssistModeStatisticsNullable;
import com.bosch.ebike.bes3.messagebus.BikeLightConfigurationOem;
import com.bosch.ebike.bes3.messagebus.ConfigId;
import com.bosch.ebike.bes3.messagebus.DateDDMMYYYY;
import com.bosch.ebike.bes3.messagebus.IdentifierAvailableApplication;
import com.bosch.ebike.bes3.messagebus.OemMultiPurposePortConfiguration;
import com.bosch.ebike.bes3.messagebus.OemPortConfiguration;
import com.bosch.ebike.bes3.messagebus.RideStatistics;
import com.bosch.ebike.bes3.messagebus.SpeedManipulationStatus;
import com.bosch.ebike.bes3.messagebus.StartAssistModeConfigurationOem;
import com.bosch.ebike.bes3.messagebus.TimeZone;
import com.bosch.ebike.bes3.messagebus.Timestamp;
import com.bosch.ebike.bes3.messagebus.TuningDetectionInformation;
import com.bosch.ebike.bes3.messagebus.WalkAssistConfiguration;
import com.bosch.ebike.bes3.messagebus.WalkAssistConfigurationOem;
import com.bosch.ebike.bes3.messagebus.BikeCategoryEnumType.BikeCategoryEnum;
import com.bosch.ebike.bes3.messagebus.BikeLightConfigurationEnumType.BikeLightConfigurationEnum;
import com.bosch.ebike.bes3.messagebus.StartAssistModePositionEnumType.StartAssistModePositionEnum;
import com.bosch.ebike.bes3.messagebus.TimeFormatEnumType.TimeFormatEnum;
import com.bosch.ebike.bes3.messagebus.UnitEnumType.UnitEnum;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.BikeDataPoint;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.AntiLockBrakeSystem;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.AntiLockBrakeSystem.AntiLockBrakeSystemDataPoints;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit.DriveUnitDataPoints;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl.RemoteControlDataPoints;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.CurrentRole;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.IbdAssistMode;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.bus.DataPoint;
import com.bosch.ebike.diagnostic.common.bus.Method;
import com.bosch.ebike.diagnostic.common.bus.legacy.BusFlowKt;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.data.EConnectedState;
import com.bosch.ebike.diagnostic.common.common.data.RoleType;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.data.BikeTimeFormat;
import com.bosch.ebike.diagnostic.data.BikeUnits;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetail;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.AssistModeChartData;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.AssistModeConfiguration;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.Bes3MultiPurposePortConfiguration;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.Bes3OemPortConfiguration;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.GeneralStatisticsData;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.RideStatisticsDataBes3;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.StartAssistModePosition;
import com.bosch.ebike.diagnostic.service.bes3.Bes3BusBikeInformationService;
import com.bosch.ebike.diagnostic.service.bes3.data.Bes3BikeCategory;
import com.bosch.ebike.diagnostic.service.bes3.data.Bes3BikeLightConfiguration;
import com.bosch.ebike.diagnostic.service.bes3.data.Bes3BikeLightConfigurationEnum;
import com.google.inject.Singleton;
import com.vdurmont.semver4j.Semver;
import java.io.Serializable;
import java.time.DateTimeException;
import java.time.Instant;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.future.FutureKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 D2\u00020\u00012\u00020\u0002:\u0001DB\u001f\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u00a2\u0006\u0002\u0010\tJ\b\u0010,\u001a\u00020-H\u0014J9\u0010.\u001a\"\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u000201 2*\u0010\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u000201\u0018\u00010/0/2\u0006\u00103\u001a\u000204H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u00105JG\u00106\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H70\u001e0\f\"\u0004\b\u0000\u001072\b\u00108\u001a\u0004\u0018\u0001092\b\u0010:\u001a\u0004\u0018\u00010;2\u0012\u0010<\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H70\u001e0=H\u0002\u00a2\u0006\u0002\u0010>J8\u0010?\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H70\u001e0\f\"\u0004\b\u0000\u001072\b\u0010@\u001a\u0004\u0018\u00010A2\u0012\u0010<\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H70\u001e0=H\u0002J\u001e\u0010B\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020;0\u001e0\f2\b\u0010@\u001a\u0004\u0018\u00010AH\u0002J\u0014\u0010C\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020;0\u001e0\fH\u0002R\u001d\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000b8F\u00a2\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR \u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\f0\u000b8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0012\u0010\u000fR\u001c\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u000bX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR \u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00170\u000b8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0018\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR$\u0010\u001d\u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001e0\f0\u000b8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u001f\u0010\u000fR\u001c\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010!0\u000b8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\"\u0010\u000fR\u001d\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000b8F\u00a2\u0006\u0006\u001a\u0004\b$\u0010\u000fR\u001c\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010&0\u000bX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b'\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b(\u0010)R$\u0010*\u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001e0\f0\u000b8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b+\u0010\u000f\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006E",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/system/SystemDetailsSourceBes3;",
         "Lcom/bosch/ebike/diagnostic/common/service/AbstractService;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/system/SystemDetailsSource;",
         "bus",
         "Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
         "bikeInformationService",
         "Lcom/bosch/ebike/diagnostic/service/bes3/Bes3BusBikeInformationService;",
         "settings",
         "Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;",
         "(Lcom/bosch/ebike/diagnostic/common/bus/Bus;Lcom/bosch/ebike/diagnostic/service/bes3/Bes3BusBikeInformationService;Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;)V",
         "activeAssistModes",
         "Lkotlinx/coroutines/flow/Flow;",
         "",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/data/IbdAssistMode;",
         "getActiveAssistModes",
         "()Lkotlinx/coroutines/flow/Flow;",
         "assistModeChart",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/AssistModeChartData;",
         "getAssistModeChart",
         "assistModeConfiguration",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/AssistModeConfiguration;",
         "getAssistModeConfiguration",
         "assistModes",
         "",
         "getAssistModes",
         "getBikeInformationService",
         "()Lcom/bosch/ebike/diagnostic/service/bes3/Bes3BusBikeInformationService;",
         "getBus",
         "()Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
         "dependencyList",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetail;",
         "getDependencyList",
         "generalStatistics",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/GeneralStatisticsData;",
         "getGeneralStatistics",
         "inactiveAssistModes",
         "getInactiveAssistModes",
         "rideStatistics",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/RideStatisticsDataBes3;",
         "getRideStatistics",
         "getSettings",
         "()Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;",
         "systemDetailsFlow",
         "getSystemDetailsFlow",
         "doInit",
         "",
         "getAssistModeStatistics",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "Lcom/bosch/ebike/bes3/messagebus/AssistModeStatisticsNullable;",
         "kotlin.jvm.PlatformType",
         "id",
         "",
         "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "onlyAbsConnectedOrAssembled",
         "T",
         "absConnected",
         "Lcom/bosch/ebike/diagnostic/common/common/data/EConnectedState;",
         "frontWheelCircumferenceAssembled",
         "",
         "supplier",
         "Lkotlin/Function0;",
         "(Lcom/bosch/ebike/diagnostic/common/common/data/EConnectedState;Ljava/lang/Boolean;Lkotlin/jvm/functions/Function0;)Ljava/util/List;",
         "onlyOem",
         "currentRole",
         "Lcom/bosch/ebike/diagnostic/common/common/data/RoleType;",
         "optionalConnectModuleReady",
         "rangeExtenderReady",
         "Companion",
         "bdp-feature"
   }
)
public final class SystemDetailsSourceBes3 extends AbstractService implements SystemDetailsSource {
   @NotNull
   public static final SystemDetailsSourceBes3.Companion Companion = new SystemDetailsSourceBes3.Companion(null);
   @NotNull
   private final Bus bus;
   @NotNull
   private final Bes3BusBikeInformationService bikeInformationService;
   @NotNull
   private final Settings settings;
   @NotNull
   private final Flow<RideStatisticsDataBes3> rideStatistics;
   @NotNull
   private final Flow<AssistModeConfiguration> assistModeConfiguration;
   private static final Logger LOGGER = LoggerFactory.getLogger(SystemDetailsSourceBes3.class);
   @NotNull
   private static final Semver AVERAGE_CADENCE_MIN_BDU_SW_VERSION = new Semver("7.5.0");
   private static final DateTimeFormatter dateDdMmYyyyFormatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");

   @Inject
   public SystemDetailsSourceBes3(@NotNull Bus bus, @NotNull Bes3BusBikeInformationService bikeInformationService, @NotNull Settings settings) {
      super(CollectionsKt.listOf(bikeInformationService));
      Intrinsics.checkNotNullParameter(bus, "bus");
      Intrinsics.checkNotNullParameter(bikeInformationService, "bikeInformationService");
      Intrinsics.checkNotNullParameter(settings, "settings");
      this.bus = bus;
      this.bikeInformationService = bikeInformationService;
      this.settings = settings;
      Bus flowBus = this.bus;
      Object[] dataPoints = new BikeDataPoint[]{
         DriveUnit.INSTANCE.getDataPoints().getRideStatistics(),
         DriveUnit.INSTANCE.getDataPoints().getAverageRiderCadence(),
         DriveUnit.INSTANCE.getDataPoints().getSoftwareVersion()
      };
      this.rideStatistics = BusFlowKt.busFlow(flowBus, (List)CollectionsKt.listOf(dataPoints), new SystemDetailsSourceBes3.rideStatistics$1(this, null));
      flowBus = this.bus;
      dataPoints = new DataPoint[]{
         DriveUnit.INSTANCE.getDataPoints().getConnectedState(),
         DriveUnit.INSTANCE.getDataPoints().getAddingAssistModesLocked(),
         DriveUnit.INSTANCE.getDataPoints().getStartAssistModeConfiguration(),
         DriveUnit.INSTANCE.getDataPoints().getStartAssistModeConfigurationOem()
      };
      this.assistModeConfiguration = BusFlowKt.busFlow(flowBus, (List)CollectionsKt.listOf(dataPoints), new SystemDetailsSourceBes3.assistModeConfiguration$1(this, null));
   }

   @NotNull
   public final Bus getBus() {
      return this.bus;
   }

   @NotNull
   public final Bes3BusBikeInformationService getBikeInformationService() {
      return this.bikeInformationService;
   }

   @NotNull
   public final Settings getSettings() {
      return this.settings;
   }

   @NotNull
   @Override
   public Flow<List<DiagnosticDetail<?>>> getSystemDetailsFlow() {
      RemoteControlDataPoints brcDps = RemoteControl.INSTANCE.getDataPoints();
      DriveUnitDataPoints bduDps = DriveUnit.INSTANCE.getDataPoints();
      AntiLockBrakeSystemDataPoints basDps = AntiLockBrakeSystem.INSTANCE.getDataPoints();
      Flow userRole = BusFlowKt.busFlow(
         this.bus, CollectionsKt.listOf(CurrentRole.INSTANCE), new SystemDetailsSourceBes3.systemDetailsFlow$userRole$1(this, null)
      );
      Bus flowBus = this.bus;
      BikeDataPoint[] otherDependencyDataPoints = new BikeDataPoint[]{
         bduDps.getRearWheelCircumferenceUser(),
         bduDps.getWalkAssistConfiguration(),
         bduDps.getBikeLightAvailable(),
         bduDps.getBikeLightConfiguration(),
         bduDps.getBikeLightPower(),
         brcDps.getLanguage(),
         brcDps.getTime(),
         brcDps.getTimeFormat(),
         brcDps.getTimeZone(),
         brcDps.getUnits()
      };
      Flow otherDependencies = BusFlowKt.busFlow(flowBus, (List)CollectionsKt.listOf(otherDependencyDataPoints), new SystemDetailsSourceBes3.systemDetailsFlow$otherDependencies$1(null));
      return FlowKt.combine(
         this.bikeInformationService.getBikeConnectedAndReadOut(),
         FlowKt.debounce(userRole, 100L),
         otherDependencies,
         new SystemDetailsSourceBes3.systemDetailsFlow$1(this, bduDps, basDps, brcDps, null)
      );
   }

   private final <T> List<DiagnosticDetail<T>> onlyOem(RoleType currentRole, Function0<DiagnosticDetail<T>> supplier) {
      return (currentRole != null ? currentRole.isOem() : false) ? CollectionsKt.listOf((DiagnosticDetail<T>)supplier.invoke()) : CollectionsKt.emptyList();
   }

   private final <T> List<DiagnosticDetail<T>> onlyAbsConnectedOrAssembled(
      EConnectedState absConnected, Boolean frontWheelCircumferenceAssembled, Function0<DiagnosticDetail<T>> supplier
   ) {
      return (absConnected != null ? !EConnectedState.Companion.isConnected(absConnected) : true)
            && !Intrinsics.areEqual(frontWheelCircumferenceAssembled, true)
         ? CollectionsKt.emptyList()
         : CollectionsKt.listOf((DiagnosticDetail<T>)supplier.invoke());
   }

   private final List<DiagnosticDetail<Boolean>> optionalConnectModuleReady(RoleType currentRole) {
      Boolean connectModuleReady = this.bus.read(DriveUnit.INSTANCE.getDataPoints().getConnectModuleReady());
      return (currentRole != null ? !currentRole.isDongle() : true) && !Intrinsics.areEqual(connectModuleReady, true)
         ? CollectionsKt.emptyList()
         : CollectionsKt.listOf(new DiagnosticDetail<>(DiagnosticDetailId.ConnectModuleReady.INSTANCE, connectModuleReady));
   }

   private final List<DiagnosticDetail<Boolean>> rangeExtenderReady() {
      Boolean rangeExtenderReady = this.bus.read(DriveUnit.INSTANCE.getDataPoints().getRangeExtenderReady());
      return CollectionsKt.listOf(new DiagnosticDetail<>(DiagnosticDetailId.RangeExtenderReady.INSTANCE, rangeExtenderReady));
   }

   @NotNull
   @Override
   public Flow<Set<IbdAssistMode>> getAssistModes() {
      return BusFlowKt.busFlow(
         this.bus, CollectionsKt.listOf(DriveUnit.INSTANCE.getDataPoints().getAssistModesInformation()), new SystemDetailsSourceBes3.assistModes$1(this, null)
      );
   }

   @NotNull
   public final Flow<List<IbdAssistMode>> getActiveAssistModes() {
      Flow $this$map$iv = this.getAssistModes();
      Flow $this$unsafeTransform$iv$iv = $this$map$iv;
      return (Flow)new SystemDetailsSourceBes3$special$$inlined$map$1($this$unsafeTransform$iv$iv);
   }

   @NotNull
   public final Flow<List<IbdAssistMode>> getInactiveAssistModes() {
      Flow $this$map$iv = this.getAssistModes();
      Flow $this$unsafeTransform$iv$iv = $this$map$iv;
      return (Flow)new SystemDetailsSourceBes3$special$$inlined$map$2($this$unsafeTransform$iv$iv);
   }

   @NotNull
   @Override
   public Flow<GeneralStatisticsData> getGeneralStatistics() {
      Bus flowBus = this.bus;
      DataPoint[] dataPoints = new DataPoint[]{
         DriveUnit.INSTANCE.getDataPoints().getConnectedState(),
         DriveUnit.INSTANCE.getDataPoints().getTuningDetection(),
         DriveUnit.INSTANCE.getDataPoints().getSpeedManipulationStatus(),
         DriveUnit.INSTANCE.getDataPoints().getOdometer(),
         DriveUnit.INSTANCE.getDataPoints().getPowerOnTime(),
         DriveUnit.INSTANCE.getDataPoints().getPowerOnTimeWithMotorSupport()
      };
      return BusFlowKt.busFlow(flowBus, (List)CollectionsKt.listOf(dataPoints), new SystemDetailsSourceBes3.generalStatistics$1(this, null));
   }

   @NotNull
   @Override
   public Flow getRideStatistics() {
      return this.rideStatistics;
   }

   @NotNull
   @Override
   public Flow<List<AssistModeChartData>> getAssistModeChart() {
      Flow bduInApplication = BusFlowKt.busFlow(
         this.bus,
         CollectionsKt.listOf(DriveUnit.INSTANCE.getDataPoints().getConnectedState()),
         new SystemDetailsSourceBes3.assistModeChart$bduInApplication$1(this, null)
      );
      Flow offAssistMode = FlowKt.transformLatest(
         FlowKt.combine(bduInApplication, this.getAssistModes(), new SystemDetailsSourceBes3.assistModeChart$offAssistMode$1(null)),
         new SystemDetailsSourceBes3.assistModeChart$offAssistMode$2(this, null)
      );
      return FlowKt.onStart(
         FlowKt.combine(offAssistMode, this.getActiveAssistModes(), this.getInactiveAssistModes(), new SystemDetailsSourceBes3.assistModeChart$1(null)),
         new SystemDetailsSourceBes3.assistModeChart$2(null)
      );
   }

   private final Object getAssistModeStatistics(int id, Continuation<? super Either<ErrorResult, AssistModeStatisticsNullable>> $completion) {
      Bus busRef = this.bus;
      Method method = DriveUnit.INSTANCE.getMethods().getGetAssistModeStatistics().getNativeAsync();
      ConfigId configId = ConfigId.newBuilder().setValue(String.valueOf(id)).build();
      Intrinsics.checkNotNullExpressionValue(configId, "newBuilder().setValue(id.toString()).build()");
      return FutureKt.await(busRef.rpcAsyncNative(method, configId), $completion);
   }

   @NotNull
   @Override
   public Flow<AssistModeConfiguration> getAssistModeConfiguration() {
      return this.assistModeConfiguration;
   }

   @NotNull
   @Override
   public Flow<List<DiagnosticDetail<?>>> getDependencyList() {
      Bus flowBus = this.bus;
      BikeDataPoint[] dataPoints = new BikeDataPoint[]{
         DriveUnit.INSTANCE.getDataPoints().getFeaturePropertiesRelease1(),
         RemoteControl.INSTANCE.getDataPoints().getFeaturePropertiesRelease2(),
         DriveUnit.INSTANCE.getDataPoints().getSpeedManipulationStatus()
      };
      return BusFlowKt.busFlow(flowBus, (List)CollectionsKt.listOf(dataPoints), new SystemDetailsSourceBes3.dependencyList$1(this, null));
   }

   @Override
   protected void doInit() {
   }

   public static final DateTimeFormatter access$getDateDdMmYyyyFormatter$cp() {
      return dateDdMmYyyyFormatter;
   }

   // Original: public static final access$getLOGGER$cp() – in Java nicht möglich (verdeckt static final aus AbstractService)
   private static Logger access$getLOGGER$cp$SystemDetailsSourceBes3() {
      return LOGGER;
   }

   public static final List access$onlyOem(SystemDetailsSourceBes3 $this, RoleType currentRole, Function0 supplier) {
      return $this.onlyOem(currentRole, supplier);
   }

   public static final List access$onlyAbsConnectedOrAssembled(
      SystemDetailsSourceBes3 $this, EConnectedState absConnected, Boolean frontWheelCircumferenceAssembled, Function0 supplier
   ) {
      return $this.onlyAbsConnectedOrAssembled(absConnected, frontWheelCircumferenceAssembled, supplier);
   }

   public static final List access$optionalConnectModuleReady(SystemDetailsSourceBes3 $this, RoleType currentRole) {
      return $this.optionalConnectModuleReady(currentRole);
   }

   public static final List access$rangeExtenderReady(SystemDetailsSourceBes3 $this) {
      return $this.rangeExtenderReady();
   }

   public static final Object access$getAssistModeStatistics(SystemDetailsSourceBes3 $this, int id, Continuation $completion) {
      return $this.getAssistModeStatistics(id, $completion);
   }

   public static final Semver access$getAVERAGE_CADENCE_MIN_BDU_SW_VERSION$cp() {
      return AVERAGE_CADENCE_MIN_BDU_SW_VERSION;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\n\u001a\u0004\u0018\u00010\u000b*\u0004\u0018\u00010\fH\u0002J\u000e\u0010\r\u001a\u0004\u0018\u00010\u000e*\u00020\u000fH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n \u0007*\u0004\u0018\u00010\t0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0010",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/system/SystemDetailsSourceBes3$Companion;",
            "",
            "()V",
            "AVERAGE_CADENCE_MIN_BDU_SW_VERSION",
            "Lcom/vdurmont/semver4j/Semver;",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "dateDdMmYyyyFormatter",
            "Ljava/time/format/DateTimeFormatter;",
            "parseBrcTime",
            "Ljava/time/Instant;",
            "Lcom/bosch/ebike/bes3/messagebus/Timestamp;",
            "toLocalDate",
            "Ljava/time/LocalDate;",
            "Lcom/bosch/ebike/bes3/messagebus/DateDDMMYYYY;",
            "bdp-feature"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      private final LocalDate toLocalDate(DateDDMMYYYY $this$toLocalDate) {
         LocalDate localDate;
         try {
            localDate = LocalDate.parse($this$toLocalDate.getValue(), SystemDetailsSourceBes3.access$getDateDdMmYyyyFormatter$cp());
         } catch (DateTimeParseException e) {
            SystemDetailsSourceBes3.access$getLOGGER$cp$SystemDetailsSourceBes3().warn("Error parsing date {}", $this$toLocalDate.getValue(), e);
            localDate = (LocalDate)null;
         }

         return localDate;
      }

      private final Instant parseBrcTime(Timestamp $this$parseBrcTime) {
         Instant brcTime;
         if ($this$parseBrcTime != null) {

            Instant brcTimeRaw;
            try {
               brcTimeRaw = Instant.ofEpochSecond($this$parseBrcTime.getValue(), 0L);
            } catch (DateTimeException e) {
               SystemDetailsSourceBes3.access$getLOGGER$cp$SystemDetailsSourceBes3().error("Error parsing BRC time {}", $this$parseBrcTime, e);
               brcTimeRaw = (Instant)null;
            }

            brcTime = brcTimeRaw;
         } else {
            brcTime = null;
         }

         return brcTime;
      }

      public static final LocalDate access$toLocalDate(SystemDetailsSourceBes3.Companion $this, DateDDMMYYYY $receiver) {
         return $this.toLocalDate($receiver);
      }

      public static final Instant access$parseBrcTime(SystemDetailsSourceBes3.Companion $this, Timestamp $receiver) {
         return $this.parseBrcTime($receiver);
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }

   @DebugMetadata(
      f = "SystemDetailsSourceBes3.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.feature.diagnostic.detail.system.SystemDetailsSourceBes3$assistModeChart$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u001a\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u000e\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u00012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0001H\u008a@",
      d2 = {
            "<anonymous>",
            "",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/AssistModeChartData;",
            "off",
            "Lcom/bosch/ebike/bes3/messagebus/AssistModeStatisticsNullable;",
            "kotlin.jvm.PlatformType",
            "active",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/data/IbdAssistMode;",
            "inactive"
      }
   )
   static final class assistModeChart$1
      extends SuspendLambda
      implements Function4<AssistModeStatisticsNullable, List<IbdAssistMode>, List<IbdAssistMode>, Continuation<? super List<? extends AssistModeChartData>>, Object> {
      int label;
      Object L$0;
      Object L$1;
      Object L$2;

      assistModeChart$1(Continuation $completion) {
         super(4, $completion);
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               AssistModeStatisticsNullable off = (AssistModeStatisticsNullable)this.L$0;
               List active = (List)this.L$1;
               List inactive = (List)this.L$2;
               AssistModeChartData.OffAssistModeChartData offMode = new AssistModeChartData.OffAssistModeChartData(off.getValue().getDistance());
               Iterable $this$map$iv = active;
               Iterable $i$f$mapx = $this$map$iv;
               var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));

               for (Object item$iv$iv : $i$f$mapx) {
                  IbdAssistMode item$iv$ivx = (IbdAssistMode)item$iv$iv;
                  Collection activeModeDestination = destination$iv$iv;
                  activeModeDestination.add(
                     new AssistModeChartData.ActualAssistModeChartData(
                        item$iv$ivx.getDistanceDriven(), item$iv$ivx.getEnergyConsumed(), item$iv$ivx.getShortName(), item$iv$ivx.getLongName()
                     )
                  );
               }

               List activeModes = (List)destination$iv$iv;
               Iterable $this$map$ivx = inactive;
               Iterable inactiveModesIterable = $this$map$ivx;
               var destination$iv$ivx = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$ivx, 10));

               for (Object item$iv$iv : inactiveModesIterable) {
                  IbdAssistMode inactiveDistanceMode = (IbdAssistMode)item$iv$iv;
                  Collection inactiveDistanceDestination = destination$iv$ivx;
                  inactiveDistanceDestination.add(Boxing.boxInt(inactiveDistanceMode.getDistanceDriven()));
               }

               int distanceSumRaw = CollectionsKt.sumOfInt(destination$iv$ivx);
               Iterable inactiveModesSource = inactive;
               int distanceSum = distanceSumRaw;
               inactiveModesIterable = inactiveModesSource;
               var destination$iv$ivxx = new ArrayList(CollectionsKt.collectionSizeOrDefault(inactiveModesSource, 10));

               for (Object item$iv$iv : inactiveModesIterable) {
                  IbdAssistMode inactiveEnergyMode = (IbdAssistMode)item$iv$iv;
                  Collection inactiveEnergyDestination = destination$iv$ivxx;
                  inactiveEnergyDestination.add(Boxing.boxInt(inactiveEnergyMode.getEnergyConsumed()));
               }

               List energyList = (List)destination$iv$ivxx;
               int totalEnergy = CollectionsKt.sumOfInt(energyList);
               int totalDistance = distanceSum;
               AssistModeChartData.OtherAssistModeChartData inactiveMode = new AssistModeChartData.OtherAssistModeChartData(totalDistance, totalEnergy);
               return CollectionsKt.plus(CollectionsKt.plus(CollectionsKt.listOf(offMode), activeModes), inactiveMode);
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @Nullable
      public final Object invoke(
         AssistModeStatisticsNullable p1,
         @NotNull List<IbdAssistMode> p2,
         @NotNull List<IbdAssistMode> p3,
         @Nullable Continuation<? super List<? extends AssistModeChartData>> p4
      ) {
         SystemDetailsSourceBes3.assistModeChart$1 lambda = new SystemDetailsSourceBes3.assistModeChart$1(p4);
         lambda.L$0 = p1;
         lambda.L$1 = p2;
         lambda.L$2 = p3;
         return lambda.invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "SystemDetailsSourceBes3.kt",
      l = 320,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.feature.diagnostic.detail.system.SystemDetailsSourceBes3$assistModeChart$2"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/AssistModeChartData;"}
   )
   static final class assistModeChart$2
      extends SuspendLambda
      implements Function2<FlowCollector<? super List<? extends AssistModeChartData>>, Continuation<? super Unit>, Object> {
      int label;
      private Object L$0;

      assistModeChart$2(Continuation $completion) {
         super(2, $completion);
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               FlowCollector $this$onStart = (FlowCollector)this.L$0;
               List initialEmptyList = CollectionsKt.emptyList();
               Continuation continuation = this;
               this.label = 1;
               if ($this$onStart.emit(initialEmptyList, continuation) == suspended) {
                  return suspended;
               }
               break;
            case 1:
               ResultKt.throwOnFailure($result);
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         return Unit.INSTANCE;
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         SystemDetailsSourceBes3.assistModeChart$2 lambda = new SystemDetailsSourceBes3.assistModeChart$2($completion);
         lambda.L$0 = value;
         return (Continuation<Unit>)(Object)lambda;
      }

      @Nullable
      public final Object invoke(@NotNull FlowCollector<? super List<? extends AssistModeChartData>> p1, @Nullable Continuation<? super Unit> p2) {
         return ((SystemDetailsSourceBes3.assistModeChart$2)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "SystemDetailsSourceBes3.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.feature.diagnostic.detail.system.SystemDetailsSourceBes3$assistModeChart$bduInApplication$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class assistModeChart$bduInApplication$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
      int label;
      final SystemDetailsSourceBes3 this$0;

      assistModeChart$bduInApplication$1(SystemDetailsSourceBes3 $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               return Boxing.boxBoolean(this.this$0.getBus().read(DriveUnit.INSTANCE.getDataPoints().getConnectedState()) == EConnectedState.APPLICATION);
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return (Continuation<Unit>)(Object)new SystemDetailsSourceBes3.assistModeChart$bduInApplication$1(this.this$0, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Boolean> p2) {
         return ((SystemDetailsSourceBes3.assistModeChart$bduInApplication$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "SystemDetailsSourceBes3.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.feature.diagnostic.detail.system.SystemDetailsSourceBes3$assistModeChart$offAssistMode$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00012\u0006\u0010\u0005\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u008a@",
      d2 = {"<anonymous>", "Lkotlin/Pair;", "", "", "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/data/IbdAssistMode;", "a", "b"}
   )
   static final class assistModeChart$offAssistMode$1
      extends SuspendLambda
      implements Function3<Boolean, Set<IbdAssistMode>, Continuation<? super Pair<Boolean, ? extends Set<IbdAssistMode>>>, Object> {
      int label;
      boolean Z$0;
      Object L$0;

      assistModeChart$offAssistMode$1(Continuation $completion) {
         super(3, $completion);
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               boolean a = this.Z$0;
               Set b = (Set)this.L$0;
               return new Pair<>(Boxing.boxBoolean(a), b);
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @Nullable
      public final Object invoke(boolean p1, @NotNull Set<IbdAssistMode> p2, @Nullable Continuation<? super Pair<Boolean, ? extends Set<IbdAssistMode>>> p3) {
         SystemDetailsSourceBes3.assistModeChart$offAssistMode$1 lambda = new SystemDetailsSourceBes3.assistModeChart$offAssistMode$1(p3);
         lambda.Z$0 = p1;
         lambda.L$0 = p2;
         return lambda.invokeSuspend(Unit.INSTANCE);
      }

      @Override
      public final Object invoke(Boolean p1, Set<IbdAssistMode> p2, Continuation<? super Pair<Boolean, ? extends Set<IbdAssistMode>>> p3) {
         return this.invoke(p1.booleanValue(), p2, p3);
      }
   }

   @DebugMetadata(
      f = "SystemDetailsSourceBes3.kt",
      l = {303, 306, 308},
      i = 0,
      s = "L$0",
      n = "$this$transformLatest",
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.feature.diagnostic.detail.system.SystemDetailsSourceBes3$assistModeChart$offAssistMode$2"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\"\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\"\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u0010\u0012\f\u0012\n \u0004*\u0004\u0018\u00010\u00030\u00030\u00022\u0018\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0006H\u008a@",
      d2 = {
            "<anonymous>",
            "",
            "Lkotlinx/coroutines/flow/FlowCollector;",
            "Lcom/bosch/ebike/bes3/messagebus/AssistModeStatisticsNullable;",
            "kotlin.jvm.PlatformType",
            "<name for destructuring parameter 0>",
            "Lkotlin/Pair;",
            "",
            "",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/data/IbdAssistMode;"
      }
   )
   static final class assistModeChart$offAssistMode$2
      extends SuspendLambda
      implements Function3<FlowCollector<? super AssistModeStatisticsNullable>, Pair<Boolean, ? extends Set<IbdAssistMode>>, Continuation<? super Unit>, Object> {
      int label;
      private Object L$0;
      Object L$1;
      final SystemDetailsSourceBes3 this$0;

      assistModeChart$offAssistMode$2(SystemDetailsSourceBes3 $receiver, Continuation $completion) {
         super(3, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         FlowCollector $this$transformLatest;
         Object statsResult;
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               $this$transformLatest = (FlowCollector)this.L$0;
               boolean connected = (Boolean)((Pair)this.L$1).component1();
               if (!connected) {
                  return Unit.INSTANCE;
               }

               SystemDetailsSourceBes3 source = this.this$0;
               Continuation continuation = this;
               this.L$0 = $this$transformLatest;
               this.label = 1;
               statsResult = SystemDetailsSourceBes3.access$getAssistModeStatistics(source, 0, continuation);
               if (statsResult == suspended) {
                  return suspended;
               }
               break;
            case 1:
               $this$transformLatest = (FlowCollector)this.L$0;
               ResultKt.throwOnFailure($result);
               statsResult = $result;
               break;
            case 2: {
               ResultKt.throwOnFailure($result);
               return Unit.INSTANCE;
            }
            case 3: {
               ResultKt.throwOnFailure($result);
               return Unit.INSTANCE;
            }
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         Intrinsics.checkNotNullExpressionValue(statsResult, "getAssistModeStatistics(0)");
         Either $this$handleKt$iv = (Either)statsResult;
         if ($this$handleKt$iv.isLeft()) {
            ErrorResult e = (ErrorResult)$this$handleKt$iv.getLeft();
            EitherUtils.log(SystemDetailsSourceBes3.access$getLOGGER$cp$SystemDetailsSourceBes3(), e, "Error getting stats for off assist mode");
            AssistModeStatisticsNullable emptyStats = AssistModeStatisticsNullable.newBuilder().setValue(AssistModeStatistics.newBuilder()).build();
            this.L$0 = null;
            this.label = 2;
            if ($this$transformLatest.emit(emptyStats, this) == suspended) {
               return suspended;
            }
         } else {
            AssistModeStatisticsNullable assistModeStats = (AssistModeStatisticsNullable)$this$handleKt$iv.getRight();
            this.L$0 = null;
            this.label = 3;
            if ($this$transformLatest.emit(assistModeStats, this) == suspended) {
               return suspended;
            }
         }

         return Unit.INSTANCE;
      }

      @Nullable
      public final Object invoke(
         @NotNull FlowCollector<? super AssistModeStatisticsNullable> p1,
         @NotNull Pair<Boolean, ? extends Set<IbdAssistMode>> p2,
         @Nullable Continuation<? super Unit> p3
      ) {
         SystemDetailsSourceBes3.assistModeChart$offAssistMode$2 lambda = new SystemDetailsSourceBes3.assistModeChart$offAssistMode$2(this.this$0, p3);
         lambda.L$0 = p1;
         lambda.L$1 = p2;
         return lambda.invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "SystemDetailsSourceBes3.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.feature.diagnostic.detail.system.SystemDetailsSourceBes3$assistModeConfiguration$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/AssistModeConfiguration;", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class assistModeConfiguration$1
      extends SuspendLambda
      implements Function2<CoroutineScope, Continuation<? super AssistModeConfiguration>, Object> {
      int label;
      final SystemDetailsSourceBes3 this$0;

      assistModeConfiguration$1(SystemDetailsSourceBes3 $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               AssistModeConfiguration configuration;
               if (this.this$0.getBus().read(DriveUnit.INSTANCE.getDataPoints().getConnectedState()) == EConnectedState.APPLICATION) {
                  Boolean addingAssistModesLocked = this.this$0.getBus().read(DriveUnit.INSTANCE.getDataPoints().getAddingAssistModesLocked());
                  StartAssistModePositionEnum startAssistModeConfiguration = this.this$0.getBus().read(DriveUnit.INSTANCE.getDataPoints().getStartAssistModeConfiguration());
                  StartAssistModePosition startAssistModePosition;
                  if (startAssistModeConfiguration != null) {
                     StartAssistModePositionEnum it = startAssistModeConfiguration;
                     Boolean addingAssistModesLockedRaw = addingAssistModesLocked;
                     startAssistModePosition = StartAssistModePosition.Companion.fromMessageBus(it);
                     addingAssistModesLocked = addingAssistModesLockedRaw;
                  } else {
                     startAssistModePosition = null;
                  }

                  StartAssistModeConfigurationOem startAssistModeConfigurationOem = this.this$0.getBus().read(DriveUnit.INSTANCE.getDataPoints().getStartAssistModeConfigurationOem());
                  Boolean startAssistModePositionConfigurable = startAssistModeConfigurationOem != null ? Boxing.boxBoolean(startAssistModeConfigurationOem.getStartAssistModePositionConfigurable()) : null;
                  StartAssistModePosition startAssistModePositionValue = startAssistModePosition;
                  Boolean addingAssistModesLockedValue = addingAssistModesLocked;
                  configuration = new AssistModeConfiguration(addingAssistModesLockedValue, startAssistModePositionValue, startAssistModePositionConfigurable);
               } else {
                  configuration = (AssistModeConfiguration)null;
               }

               return configuration;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return (Continuation<Unit>)(Object)new SystemDetailsSourceBes3.assistModeConfiguration$1(this.this$0, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super AssistModeConfiguration> p2) {
         return ((SystemDetailsSourceBes3.assistModeConfiguration$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "SystemDetailsSourceBes3.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.feature.diagnostic.detail.system.SystemDetailsSourceBes3$assistModes$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u000e\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/data/IbdAssistMode;", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class assistModes$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Set<IbdAssistMode>>, Object> {
      int label;
      final SystemDetailsSourceBes3 this$0;

      assistModes$1(SystemDetailsSourceBes3 $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               Set assistModes = this.this$0.getBus().read(DriveUnit.INSTANCE.getDataPoints().getAssistModesInformation());
               if (assistModes == null) {
                  assistModes = SetsKt.emptySet();
               }

               return assistModes;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return (Continuation<Unit>)(Object)new SystemDetailsSourceBes3.assistModes$1(this.this$0, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Set<IbdAssistMode>> p2) {
         return ((SystemDetailsSourceBes3.assistModes$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "SystemDetailsSourceBes3.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.feature.diagnostic.detail.system.SystemDetailsSourceBes3$dependencyList$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0012\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u00020\u0001*\u00020\u0004H\u008a@",
      d2 = {
            "<anonymous>",
            "",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetail;",
            "Ljava/io/Serializable;",
            "Lkotlinx/coroutines/CoroutineScope;"
      }
   )
   static final class dependencyList$1
      extends SuspendLambda
      implements Function2<CoroutineScope, Continuation<? super List<? extends DiagnosticDetail<? extends Serializable>>>, Object> {
      int label;
      final SystemDetailsSourceBes3 this$0;

      dependencyList$1(SystemDetailsSourceBes3 $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               DiagnosticDetail[] details = new DiagnosticDetail[]{
                  new DiagnosticDetail<>(
                     DiagnosticDetailId.BduFeaturePropertiesRelease1.INSTANCE,
                     this.this$0.getBus().read(DriveUnit.INSTANCE.getDataPoints().getFeaturePropertiesRelease1())
                  ),
                  null,
                  null
               };
               DiagnosticDetailId tuningFlagId = DiagnosticDetailId.TuningFlag.INSTANCE;
               SpeedManipulationStatus speedManipulationStatus = this.this$0.getBus().read(DriveUnit.INSTANCE.getDataPoints().getSpeedManipulationStatus());
               details[1] = new DiagnosticDetail<>(tuningFlagId, speedManipulationStatus != null ? Boxing.boxBoolean(speedManipulationStatus.getStatus()) : null);
               details[2] = new DiagnosticDetail<>(
                  DiagnosticDetailId.BrcFeaturePropertiesRelease2.INSTANCE,
                  this.this$0.getBus().read(RemoteControl.INSTANCE.getDataPoints().getFeaturePropertiesRelease2())
               );
               return CollectionsKt.listOf(details);
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return (Continuation<Unit>)(Object)new SystemDetailsSourceBes3.dependencyList$1(this.this$0, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super List<? extends DiagnosticDetail<? extends Serializable>>> p2) {
         return ((SystemDetailsSourceBes3.dependencyList$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "SystemDetailsSourceBes3.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.feature.diagnostic.detail.system.SystemDetailsSourceBes3$generalStatistics$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/GeneralStatisticsData;", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class generalStatistics$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super GeneralStatisticsData>, Object> {
      int label;
      final SystemDetailsSourceBes3 this$0;

      generalStatistics$1(SystemDetailsSourceBes3 $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               GeneralStatisticsData statisticsData;
               if (EConnectedState.Companion.isConnected(this.this$0.getBus().read(DriveUnit.INSTANCE.getDataPoints().getConnectedState()))) {
                  TuningDetectionInformation tuningDetection = this.this$0.getBus().read(DriveUnit.INSTANCE.getDataPoints().getTuningDetection());
                  Integer tuningDetectionCounter = tuningDetection != null ? Boxing.boxInt(tuningDetection.getTuningDetectionCounter()) : null;
                  SpeedManipulationStatus speedManipulationStatus = this.this$0.getBus().read(DriveUnit.INSTANCE.getDataPoints().getSpeedManipulationStatus());
                  statisticsData = new GeneralStatisticsData(
                     tuningDetectionCounter,
                     speedManipulationStatus != null ? speedManipulationStatus.getStatus() : false,
                     this.this$0.getBus().read(DriveUnit.INSTANCE.getDataPoints().getOdometer()),
                     this.this$0.getBus().read(DriveUnit.INSTANCE.getDataPoints().getPowerOnTime()),
                     this.this$0.getBus().read(DriveUnit.INSTANCE.getDataPoints().getPowerOnTimeWithMotorSupport())
                  );
               } else {
                  statisticsData = (GeneralStatisticsData)null;
               }

               return statisticsData;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return (Continuation<Unit>)(Object)new SystemDetailsSourceBes3.generalStatistics$1(this.this$0, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super GeneralStatisticsData> p2) {
         return ((SystemDetailsSourceBes3.generalStatistics$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "SystemDetailsSourceBes3.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.feature.diagnostic.detail.system.SystemDetailsSourceBes3$rideStatistics$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/RideStatisticsDataBes3;", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class rideStatistics$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super RideStatisticsDataBes3>, Object> {
      int label;
      final SystemDetailsSourceBes3 this$0;

      rideStatistics$1(SystemDetailsSourceBes3 $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               Semver softwareVersion = this.this$0.getBus().read(DriveUnit.INSTANCE.getDataPoints().getSoftwareVersion());
               Object averageRiderCadence = null;
               if (softwareVersion != null) {
                  averageRiderCadence = SystemDetailsSourceBes3.access$getAVERAGE_CADENCE_MIN_BDU_SW_VERSION$cp().isLowerThanOrEqualTo(softwareVersion)
                     ? this.this$0.getBus().read(DriveUnit.INSTANCE.getDataPoints().getAverageRiderCadence())
                     : null;
               }

               RideStatistics rideStatistics = this.this$0.getBus().read(DriveUnit.INSTANCE.getDataPoints().getRideStatistics());
               RideStatisticsDataBes3 data;
               if (rideStatistics != null) {
                  RideStatistics it = rideStatistics;

                  RideStatisticsDataBes3 parsedData;
                  try {
                     int consumedEnergyMotorSupport = it.getConsumedEnergyMotorSupport();
                     int consumedEnergyOthers = it.getConsumedEnergyOthers();
                     Instant lastResetTimestamp = Instant.ofEpochSecond(it.getLastResetTimestamp().getValue());
                     Intrinsics.checkNotNullExpressionValue(lastResetTimestamp, "ofEpochSecond(it.lastResetTimestamp.value)");
                     parsedData = new RideStatisticsDataBes3(
                        consumedEnergyMotorSupport, consumedEnergyOthers, lastResetTimestamp, it.getTotalDistance(), it.getTotalDistanceInOffMode(), (Short)averageRiderCadence
                     );
                  } catch (DateTimeException e) {
                     SystemDetailsSourceBes3.access$getLOGGER$cp$SystemDetailsSourceBes3().warn("Error parsing date", e);
                     parsedData = (RideStatisticsDataBes3)null;
                  }

                  data = parsedData;
               } else {
                  data = null;
               }

               return data;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return (Continuation<Unit>)(Object)new SystemDetailsSourceBes3.rideStatistics$1(this.this$0, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super RideStatisticsDataBes3> p2) {
         return ((SystemDetailsSourceBes3.rideStatistics$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "SystemDetailsSourceBes3.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.feature.diagnostic.detail.system.SystemDetailsSourceBes3$systemDetailsFlow$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u001c\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bH\u008a@",
      d2 = {
            "<anonymous>",
            "",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetail;",
            "bikeConnectedAndReadOut",
            "",
            "currentRole",
            "Lcom/bosch/ebike/diagnostic/common/common/data/RoleType;",
            "<anonymous parameter 2>",
            ""
      }
   )
   static final class systemDetailsFlow$1
      extends SuspendLambda
      implements Function4<Boolean, RoleType, Unit, Continuation<? super List<? extends DiagnosticDetail<?>>>, Object> {
      int label;
      boolean Z$0;
      Object L$0;
      final SystemDetailsSourceBes3 this$0;
      final DriveUnitDataPoints $bduDps;
      final AntiLockBrakeSystemDataPoints $basDps;
      final RemoteControlDataPoints $brcDps;

      systemDetailsFlow$1(
         SystemDetailsSourceBes3 $receiver,
         DriveUnitDataPoints $bduDps,
         AntiLockBrakeSystemDataPoints $basDps,
         RemoteControlDataPoints $brcDps,
         Continuation $completion
      ) {
         super(4, $completion);
         this.this$0 = $receiver;
         this.$bduDps = $bduDps;
         this.$basDps = $basDps;
         this.$brcDps = $brcDps;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               boolean bikeConnectedAndReadOut = this.Z$0;
               RoleType currentRole = (RoleType)this.L$0;
               List details;
               if (bikeConnectedAndReadOut) {
                  WalkAssistConfiguration walkAssistConfiguration = this.this$0.getBus().read(this.$bduDps.getWalkAssistConfiguration());
                  String bduProductCode = this.this$0.getBus().read(this.$bduDps.getProductCode());
                  OemPortConfiguration multiPurposePortConfiguration = this.this$0.getBus().read(this.$bduDps.getOemPortConfiguration());
                  Bes3OemPortConfiguration oemPortConfigurationValue;
                  if (multiPurposePortConfiguration != null) {
                     OemPortConfiguration it = multiPurposePortConfiguration;
                     oemPortConfigurationValue = Bes3OemPortConfiguration.Companion.ofMessageBus(bduProductCode, it);
                  } else {
                     oemPortConfigurationValue = null;
                  }

                  Bes3OemPortConfiguration oemPortConfiguration = oemPortConfigurationValue;
                  OemMultiPurposePortConfiguration oemMultiPurposePortConfiguration = this.this$0.getBus().read(this.$bduDps.getOemMultiPurposePortConfiguration());
                  Bes3MultiPurposePortConfiguration multiPurposePortConfigurationValue;
                  if (oemMultiPurposePortConfiguration != null) {
                     OemMultiPurposePortConfiguration it = oemMultiPurposePortConfiguration;
                     multiPurposePortConfigurationValue = Bes3MultiPurposePortConfiguration.Companion.ofMessageBus(bduProductCode, it);
                  } else {
                     multiPurposePortConfigurationValue = null;
                  }

                  Bes3MultiPurposePortConfiguration multiPurposePortConfigurationx = multiPurposePortConfigurationValue;
                  Boolean lightAvailable = this.this$0.getBus().read(this.$bduDps.getBikeLightAvailable());
                  BikeLightConfigurationEnum bikeLightConfigurationEnum = this.this$0.getBus().read(this.$bduDps.getBikeLightConfiguration());
                  Bes3BikeLightConfiguration bikeLightConfigurationValue;
                  if (bikeLightConfigurationEnum != null) {
                     BikeLightConfigurationEnum it = bikeLightConfigurationEnum;
                     bikeLightConfigurationValue = new Bes3BikeLightConfiguration(lightAvailable, Bes3BikeLightConfigurationEnum.Companion.ofMessageBus(it));
                  } else {
                     bikeLightConfigurationValue = null;
                  }

                  Bes3BikeLightConfiguration bikeLightConfiguration;
                  DiagnosticDetail[] detailArray;
                  DiagnosticDetailId detailId;
                  String detailValue;
                  DiagnosticDetail detail;
                  label116: {
                     bikeLightConfiguration = bikeLightConfigurationValue;
                     Boolean frontAntiLockBrakeSystemAssembled = this.this$0.getBus().read(this.$bduDps.getFrontAntiLockBrakeSystemAssembled());
                     EConnectedState basConnectedState = this.this$0.getBus().read(this.$basDps.getConnectedState());
                     DiagnosticDetail[] oemDetails = new DiagnosticDetail[]{
                        new DiagnosticDetail<>(DiagnosticDetailId.OemBikeId.INSTANCE, this.this$0.getBus().read(this.$bduDps.getOemBikeId())),
                        new DiagnosticDetail<>(DiagnosticDetailId.OemBrandName.INSTANCE, this.this$0.getBus().read(this.$bduDps.getOemBrandName())),
                        null,
                        null
                     };
                     DiagnosticDetailId manufacturingDateId = DiagnosticDetailId.OemManufacturingDate.INSTANCE;
                     DateDDMMYYYY manufacturingDate = this.this$0.getBus().read(this.$bduDps.getOemManufacturingDate());
                     oemDetails[2] = new DiagnosticDetail<>(
                        manufacturingDateId, manufacturingDate != null ? SystemDetailsSourceBes3.Companion.access$toLocalDate(SystemDetailsSourceBes3.Companion, manufacturingDate) : null
                     );
                     oemDetails[3] = new DiagnosticDetail<>(
                        DiagnosticDetailId.OemManufacturingLocation.INSTANCE, this.this$0.getBus().read(this.$bduDps.getOemManufacturingLocation())
                     );
                     details = CollectionsKt.plus(
                        CollectionsKt.listOf(oemDetails),
                        SystemDetailsSourceBes3.access$onlyOem(
                           this.this$0, currentRole, new SystemDetailsSourceBes3.systemDetailsFlow$1.$1(this.this$0, this.$bduDps)
                        )
                     );
                     DiagnosticDetail[] systemDetails = new DiagnosticDetail[]{
                        new DiagnosticDetail<>(DiagnosticDetailId.SystemId.INSTANCE, this.this$0.getBus().read(this.$bduDps.getBikeId())),
                        new DiagnosticDetail<>(DiagnosticDetailId.OemBikeModelId.INSTANCE, this.this$0.getBus().read(this.$bduDps.getOemBikeModelId())),
                        new DiagnosticDetail<>(
                           DiagnosticDetailId.BatteryKeyLockNumber.INSTANCE, this.this$0.getBus().read(this.$bduDps.getBatteryKeyLockNumber())
                        ),
                        null
                     };
                     detailId = DiagnosticDetailId.TuningFlag.INSTANCE;
                     SpeedManipulationStatus speedManipulationStatus = this.this$0.getBus().read(this.$bduDps.getSpeedManipulationStatus());
                     systemDetails[3] = new DiagnosticDetail<>(detailId, speedManipulationStatus != null ? Boxing.boxBoolean(speedManipulationStatus.getStatus()) : null);
                     details = CollectionsKt.plus(
                        CollectionsKt.plus(details, CollectionsKt.listOf(systemDetails)),
                        SystemDetailsSourceBes3.access$onlyAbsConnectedOrAssembled(
                           this.this$0,
                           basConnectedState,
                           frontAntiLockBrakeSystemAssembled,
                           new SystemDetailsSourceBes3.systemDetailsFlow$1.$2(this.this$0, this.$basDps)
                        )
                     );
                     detailArray = new DiagnosticDetail[8];
                     detailArray[0] = new DiagnosticDetail<>(
                        DiagnosticDetailId.RearWheelCircumferenceOem.INSTANCE, this.this$0.getBus().read(this.$bduDps.getRearWheelCircumferenceOem())
                     );
                     detailArray[1] = new DiagnosticDetail<>(
                        DiagnosticDetailId.RearWheelCircumferenceUser.INSTANCE, this.this$0.getBus().read(this.$bduDps.getRearWheelCircumferenceUser())
                     );
                     detailArray[2] = new DiagnosticDetail<>(
                        DiagnosticDetailId.MaximumGearRatio.INSTANCE, this.this$0.getBus().read(this.$bduDps.getMaximumGearRatio())
                     );
                     detailId = DiagnosticDetailId.ApplicationGearshiftName.INSTANCE;
                     IdentifierAvailableApplication gearshiftApplication = this.this$0.getBus().read(this.$bduDps.getGearshiftApplicationAvailable());
                     detailArray[3] = new DiagnosticDetail<>(detailId, gearshiftApplication != null ? gearshiftApplication.getName() : null);

                     detailId = DiagnosticDetailId.ApplicationGearshiftId.INSTANCE;
                     IdentifierAvailableApplication gearshiftApplicationConfig = this.this$0.getBus().read(this.$bduDps.getGearshiftApplicationAvailable());
                     if (gearshiftApplicationConfig != null) {
                        ConfigId gearshiftConfigId = gearshiftApplicationConfig.getConfigId();
                        if (gearshiftConfigId != null) {
                           detailValue = gearshiftConfigId.getValue();
                           break label116;
                        }
                     }

                     detailValue = null;
                  }

                  detail = new DiagnosticDetail(detailId, detailValue);
                  detailArray[4] = detail;
                  detailId = DiagnosticDetailId.WalkAssistConfigurableIbd.INSTANCE;
                  WalkAssistConfigurationOem walkAssistConfigurationOem = this.this$0.getBus().read(this.$bduDps.getWalkAssistConfigurationOem());
                  detailArray[5] = new DiagnosticDetail<>(detailId, walkAssistConfigurationOem != null ? Boxing.boxBoolean(walkAssistConfigurationOem.getWalkAssistConfigurable()) : null);
                  DiagnosticDetail[] targetDetails = detailArray;
                  byte targetIndex = 6;
                  DiagnosticDetailId maxSpeedId = DiagnosticDetailId.WalkAssistanceMaxSpeed.INSTANCE;
                  Double maxSpeed;
                  if (walkAssistConfiguration != null) {
                     WalkAssistConfiguration it = walkAssistConfiguration;
                     DiagnosticDetailId maxSpeedIdCopy = maxSpeedId;
                     byte maxSpeedIndexCopy = 6;
                     DiagnosticDetail[] maxSpeedDetailsCopy = detailArray;
                     List maxSpeedDetailsListCopy = details;
                     Double maxSpeedValue = Boxing.boxDouble(it.getMaximumSpeed() / 100.0);
                     details = maxSpeedDetailsListCopy;
                     targetDetails = maxSpeedDetailsCopy;
                     targetIndex = maxSpeedIndexCopy;
                     maxSpeedId = maxSpeedIdCopy;
                     maxSpeed = maxSpeedValue;
                  } else {
                     maxSpeed = null;
                  }

                  label110: {
                     Double maxSpeedDetailValue = maxSpeed;
                     DiagnosticDetailId maxSpeedDetailId = maxSpeedId;
                     targetDetails[targetIndex] = new DiagnosticDetail<>(maxSpeedDetailId, maxSpeedDetailValue);
                     detailArray[7] = new DiagnosticDetail<>(
                        DiagnosticDetailId.WalkAssistEnabledIbd.INSTANCE,
                        walkAssistConfiguration != null ? Boxing.boxBoolean(walkAssistConfiguration.getEnabled()) : null
                     );
                     details = CollectionsKt.plus(
                        CollectionsKt.plus(details, CollectionsKt.listOf(detailArray)),
                        SystemDetailsSourceBes3.access$onlyOem(this.this$0, currentRole, new SystemDetailsSourceBes3.systemDetailsFlow$1.$4(this.this$0))
                     );
                     detailArray = new DiagnosticDetail[17];
                     detailId = DiagnosticDetailId.ApplicationProductName.INSTANCE;
                     IdentifierAvailableApplication productApplication = this.this$0.getBus().read(this.$bduDps.getProductApplicationAvailable());
                     detailArray[0] = new DiagnosticDetail<>(detailId, productApplication != null ? productApplication.getName() : null);

                     detailId = DiagnosticDetailId.ApplicationProductId.INSTANCE;
                     IdentifierAvailableApplication productApplicationConfig = this.this$0.getBus().read(this.$bduDps.getProductApplicationAvailable());
                     if (productApplicationConfig != null) {
                        ConfigId productConfigId = productApplicationConfig.getConfigId();
                        if (productConfigId != null) {
                           detailValue = productConfigId.getValue();
                           break label110;
                        }
                     }

                     detailValue = null;
                  }

                  detail = new DiagnosticDetail(detailId, detailValue);
                  detailArray[1] = detail;
                  targetDetails = detailArray;
                  targetIndex = 2;
                  DiagnosticDetailId bikeCategoryId = DiagnosticDetailId.Bes3BikeCategory.INSTANCE;
                  BikeCategoryEnum bikeCategoryEnum = this.this$0.getBus().read(this.$bduDps.getBikeCategory());
                  Bes3BikeCategory bikeCategoryValue;
                  if (bikeCategoryEnum != null) {
                     BikeCategoryEnum it = bikeCategoryEnum;
                     DiagnosticDetailId bikeCategoryIdCopy = bikeCategoryId;
                     byte bikeCategoryIndexCopy = 2;
                     DiagnosticDetail[] bikeCategoryDetailsCopy = detailArray;
                     List bikeCategoryDetailsListCopy = details;
                     Bes3BikeCategory bikeCategoryCopy = Bes3BikeCategory.Companion.ofMessageBus(it);
                     details = bikeCategoryDetailsListCopy;
                     targetDetails = bikeCategoryDetailsCopy;
                     targetIndex = bikeCategoryIndexCopy;
                     bikeCategoryId = bikeCategoryIdCopy;
                     bikeCategoryValue = bikeCategoryCopy;
                  } else {
                     bikeCategoryValue = null;
                  }

                  label104: {
                     Bes3BikeCategory bikeCategoryDetailValue = bikeCategoryValue;
                     DiagnosticDetailId bikeCategoryDetailId = bikeCategoryId;
                     targetDetails[targetIndex] = new DiagnosticDetail<>(bikeCategoryDetailId, bikeCategoryDetailValue);
                     detailId = DiagnosticDetailId.ApplicationRegioSpeedName.INSTANCE;
                     IdentifierAvailableApplication regioSpeedApplication = this.this$0.getBus().read(this.$bduDps.getRegioSpeedApplicationAvailable());
                     detailArray[3] = new DiagnosticDetail<>(detailId, regioSpeedApplication != null ? regioSpeedApplication.getName() : null);

                     detailId = DiagnosticDetailId.ApplicationRegioSpeedId.INSTANCE;
                     IdentifierAvailableApplication regioSpeedApplicationConfig = this.this$0.getBus().read(this.$bduDps.getRegioSpeedApplicationAvailable());
                     if (regioSpeedApplicationConfig != null) {
                        ConfigId regioSpeedConfigId = regioSpeedApplicationConfig.getConfigId();
                        if (regioSpeedConfigId != null) {
                           detailValue = regioSpeedConfigId.getValue();
                           break label104;
                        }
                     }

                     detailValue = null;
                  }

                  detail = new DiagnosticDetail(detailId, detailValue);
                  detailArray[4] = detail;
                  detailArray[5] = new DiagnosticDetail<>(DiagnosticDetailId.Language.INSTANCE, this.this$0.getBus().read(this.$brcDps.getLanguage()));
                  detailArray[6] = new DiagnosticDetail<>(
                     DiagnosticDetailId.Time.INSTANCE,
                     SystemDetailsSourceBes3.Companion.access$parseBrcTime(SystemDetailsSourceBes3.Companion, this.this$0.getBus().read(this.$brcDps.getTime()))
                  );
                  targetDetails = detailArray;
                  targetIndex = 7;
                  DiagnosticDetailId timeFormatId = DiagnosticDetailId.TimeFormat.INSTANCE;
                  TimeFormatEnum timeFormatEnum = this.this$0.getBus().read(this.$brcDps.getTimeFormat());
                  BikeTimeFormat timeFormatValue;
                  if (timeFormatEnum != null) {
                     TimeFormatEnum it = timeFormatEnum;
                     DiagnosticDetailId timeFormatIdCopy = timeFormatId;
                     byte timeFormatIndexCopy = 7;
                     DiagnosticDetail[] timeFormatDetailsCopy = detailArray;
                     List timeFormatDetailsListCopy = details;
                     BikeTimeFormat timeFormatCopy = BikeTimeFormat.Companion.ofMessageBus(it);
                     details = timeFormatDetailsListCopy;
                     targetDetails = timeFormatDetailsCopy;
                     targetIndex = timeFormatIndexCopy;
                     timeFormatId = timeFormatIdCopy;
                     timeFormatValue = timeFormatCopy;
                  } else {
                     timeFormatValue = null;
                  }

                  BikeTimeFormat timeFormatDetailValue = timeFormatValue;
                  DiagnosticDetailId timeFormatDetailId = timeFormatId;
                  targetDetails[targetIndex] = new DiagnosticDetail<>(timeFormatDetailId, timeFormatDetailValue);
                  detailId = DiagnosticDetailId.TimeZone.INSTANCE;
                  TimeZone timeZone = this.this$0.getBus().read(this.$brcDps.getTimeZone());
                  detailArray[8] = new DiagnosticDetail<>(detailId, timeZone != null ? timeZone.getValue() : null);
                  targetDetails = detailArray;
                  targetIndex = 9;
                  DiagnosticDetailId unitsId = DiagnosticDetailId.Units.INSTANCE;
                  UnitEnum unitsEnum = this.this$0.getBus().read(this.$brcDps.getUnits());
                  BikeUnits unitsValue;
                  if (unitsEnum != null) {
                     UnitEnum it = unitsEnum;
                     DiagnosticDetailId unitsIdCopy = unitsId;
                     byte unitsIndexCopy = 9;
                     DiagnosticDetail[] unitsDetailsCopy = detailArray;
                     List unitsDetailsListCopy = details;
                     BikeUnits unitsCopy = BikeUnits.Companion.ofMessageBus(it);
                     details = unitsDetailsListCopy;
                     targetDetails = unitsDetailsCopy;
                     targetIndex = unitsIndexCopy;
                     unitsId = unitsIdCopy;
                     unitsValue = unitsCopy;
                  } else {
                     unitsValue = null;
                  }

                  BikeUnits unitsDetailValue = unitsValue;
                  DiagnosticDetailId unitsDetailId = unitsId;
                  targetDetails[targetIndex] = new DiagnosticDetail<>(unitsDetailId, unitsDetailValue);
                  detailArray[10] = new DiagnosticDetail<>(DiagnosticDetailId.HighPowerPortConfigurableByIbd.INSTANCE, oemPortConfiguration);
                  detailArray[11] = new DiagnosticDetail<>(DiagnosticDetailId.LowPowerPortConfigurableByIbd.INSTANCE, oemPortConfiguration);
                  detailArray[12] = new DiagnosticDetail<>(DiagnosticDetailId.MultiPurposePortConfigurableByIbd.INSTANCE, multiPurposePortConfigurationx);
                  detailArray[13] = new DiagnosticDetail<>(DiagnosticDetailId.BikeLightAvailable.INSTANCE, lightAvailable);
                  detailArray[14] = new DiagnosticDetail<>(DiagnosticDetailId.Bes3BikeLightConfiguration.INSTANCE, bikeLightConfiguration);
                  detailArray[15] = new DiagnosticDetail<>(DiagnosticDetailId.BikeLightPower.INSTANCE, this.this$0.getBus().read(this.$bduDps.getBikeLightPower()));
                  detailId = DiagnosticDetailId.BikeLightConfigurableIbd.INSTANCE;
                  BikeLightConfigurationOem bikeLightConfigurationOem = this.this$0.getBus().read(this.$bduDps.getBikeLightConfigurationOem());
                  detailArray[16] = new DiagnosticDetail<>(detailId, bikeLightConfigurationOem != null ? Boxing.boxBoolean(bikeLightConfigurationOem.getBikeLightConfigurable()) : null);
                  details = CollectionsKt.plus(
                     CollectionsKt.plus(details, CollectionsKt.listOf(detailArray)),
                     SystemDetailsSourceBes3.access$optionalConnectModuleReady(this.this$0, currentRole)
                  );
                  detailArray = new DiagnosticDetail[]{
                     new DiagnosticDetail<>(
                        DiagnosticDetailId.SystemLockFeatureEnabled.INSTANCE, this.this$0.getBus().read(this.$brcDps.getSystemLockFeatureEnabled())
                     ),
                     new DiagnosticDetail<>(DiagnosticDetailId.SystemLocked.INSTANCE, this.this$0.getBus().read(this.$brcDps.getSystemLocked()))
                  };
                  details = CollectionsKt.plus(
                     CollectionsKt.plus(details, CollectionsKt.listOf(detailArray)), SystemDetailsSourceBes3.access$rangeExtenderReady(this.this$0)
                  );
               } else {
                  details = CollectionsKt.emptyList();
               }

               return details;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @Nullable
      public final Object invoke(boolean p1, @Nullable RoleType p2, @NotNull Unit p3, @Nullable Continuation<? super List<? extends DiagnosticDetail<?>>> p4) {
         SystemDetailsSourceBes3.systemDetailsFlow$1 lambda = new SystemDetailsSourceBes3.systemDetailsFlow$1(
            this.this$0, this.$bduDps, this.$basDps, this.$brcDps, p4
         );
         lambda.Z$0 = p1;
         lambda.L$0 = p2;
         return lambda.invokeSuspend(Unit.INSTANCE);
      }

      @Override
      public final Object invoke(Boolean p1, RoleType p2, Unit p3, Continuation<? super List<? extends DiagnosticDetail<?>>> p4) {
         return this.invoke(p1.booleanValue(), p2, p3, p4);
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n\u00a2\u0006\u0002\b\u0003",
         d2 = {"<anonymous>", "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetail;", "", "invoke"}
      )
      static final class $1 extends Lambda<DiagnosticDetail<String>> implements Function0<DiagnosticDetail<String>> {
         final SystemDetailsSourceBes3 this$0;
         final DriveUnitDataPoints $bduDps;

         $1(SystemDetailsSourceBes3 $receiver, DriveUnitDataPoints $bduDps) {
            super(0);
            this.this$0 = $receiver;
            this.$bduDps = $bduDps;
         }

         @NotNull
         public final DiagnosticDetail<String> invoke() {
            return new DiagnosticDetail<>(DiagnosticDetailId.OemManufacturingLine.INSTANCE, this.this$0.getBus().read(this.$bduDps.getOemManufacturingLine()));
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n\u00a2\u0006\u0002\b\u0003",
         d2 = {"<anonymous>", "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetail;", "", "invoke"}
      )
      static final class $2 extends Lambda<DiagnosticDetail<Double>> implements Function0<DiagnosticDetail<Double>> {
         final SystemDetailsSourceBes3 this$0;
         final AntiLockBrakeSystemDataPoints $basDps;

         $2(SystemDetailsSourceBes3 $receiver, AntiLockBrakeSystemDataPoints $basDps) {
            super(0);
            this.this$0 = $receiver;
            this.$basDps = $basDps;
         }

         @NotNull
         public final DiagnosticDetail<Double> invoke() {
            return new DiagnosticDetail<>(
               DiagnosticDetailId.FrontWheelCircumference.INSTANCE, this.this$0.getBus().read(this.$basDps.getFrontWheelCircumference())
            );
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n\u00a2\u0006\u0002\b\u0003",
         d2 = {"<anonymous>", "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetail;", "", "invoke"}
      )
      static final class $4 extends Lambda<DiagnosticDetail<String>> implements Function0<DiagnosticDetail<String>> {
         final SystemDetailsSourceBes3 this$0;

         $4(SystemDetailsSourceBes3 $receiver) {
            super(0);
            this.this$0 = $receiver;
         }

         @NotNull
         public final DiagnosticDetail<String> invoke() {
            return new DiagnosticDetail<>(
               DiagnosticDetailId.OemFreeTextField.INSTANCE, this.this$0.getBus().read(DriveUnit.INSTANCE.getDataPoints().getOemFreeTextField())
            );
         }
      }
   }

   @DebugMetadata(
      f = "SystemDetailsSourceBes3.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.feature.diagnostic.detail.system.SystemDetailsSourceBes3$systemDetailsFlow$otherDependencies$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class systemDetailsFlow$otherDependencies$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
      int label;

      systemDetailsFlow$otherDependencies$1(Continuation $completion) {
         super(2, $completion);
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return (Continuation<Unit>)(Object)new SystemDetailsSourceBes3.systemDetailsFlow$otherDependencies$1($completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
         return ((SystemDetailsSourceBes3.systemDetailsFlow$otherDependencies$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "SystemDetailsSourceBes3.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.feature.diagnostic.detail.system.SystemDetailsSourceBes3$systemDetailsFlow$userRole$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "Lcom/bosch/ebike/diagnostic/common/common/data/RoleType;", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class systemDetailsFlow$userRole$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super RoleType>, Object> {
      int label;
      final SystemDetailsSourceBes3 this$0;

      systemDetailsFlow$userRole$1(SystemDetailsSourceBes3 $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               return this.this$0.getBus().read(CurrentRole.INSTANCE);
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return (Continuation<Unit>)(Object)new SystemDetailsSourceBes3.systemDetailsFlow$userRole$1(this.this$0, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super RoleType> p2) {
         return ((SystemDetailsSourceBes3.systemDetailsFlow$userRole$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }
}
