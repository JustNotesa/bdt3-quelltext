package com.bosch.ebike.diagnostic.feature.diagnostic.detail.system;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.IbdAssistMode;
import com.bosch.ebike.diagnostic.common.common.data.EConnectedState;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetail;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.AssistModeChartData;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.AssistModeConfiguration;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.GeneralStatisticsData;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.RideStatisticsDataBes2;
import com.bosch.ebike.diagnostic.service.bes2.Bes2BatteryInformationService;
import com.bosch.ebike.diagnostic.service.bes2.Bes2ComponentInformationService;
import com.bosch.ebike.diagnostic.service.bes2.Bes2DisplayInformationService;
import com.bosch.ebike.diagnostic.service.bes2.Bes2MotorInformationService;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2BikeCategory;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType;
import com.google.inject.Singleton;
import com.google.inject.name.Named;
import java.util.List;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.UInt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlinbruecke.KotlinBruecke;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u00a0\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 M2\u00020\u00012\u00020\u0002:\u0001MB+\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0001\u0010\u0007\u001a\u00020\b\u0012\b\b\u0001\u0010\t\u001a\u00020\b\u00a2\u0006\u0002\u0010\nJ1\u0010;\u001a\u00020\u00152\b\u0010<\u001a\u0004\u0018\u00010=2\b\u0010>\u001a\u0004\u0018\u00010?2\u0006\u0010@\u001a\u00020(H\u0002\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\bA\u0010BJ\b\u0010C\u001a\u00020DH\u0014J\u001a\u0010E\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030!0\r2\u0006\u0010\u0003\u001a\u00020\u0004H\u0002J\u0012\u0010F\u001a\u0002092\b\u0010G\u001a\u0004\u0018\u00010HH\u0002J\u0012\u0010I\u001a\u0002092\b\u0010G\u001a\u0004\u0018\u00010HH\u0002J\u001c\u0010J\u001a\u0002092\b\u0010G\u001a\u0004\u0018\u00010H2\b\u0010K\u001a\u0004\u0018\u00010LH\u0002R \u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\fX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00150\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R \u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001a0\f8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u001c\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\t\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR$\u0010 \u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030!0\r0\f8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\"\u0010\u0010R\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0014\u0010%\u001a\b\u0012\u0004\u0012\u00020&0\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010'\u001a\b\u0012\u0004\u0012\u00020(0\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001c\u0010)\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010*0\f8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b+\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u001c\u0010.\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010/0\f8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b0\u0010\u0010R$\u00101\u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030!0\r0\f8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b2\u0010\u0010R\u0014\u00103\u001a\b\u0012\u0004\u0012\u00020\u00150\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u00104\u001a\b\u0012\u0004\u0012\u00020\u00150\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u00105\u001a\b\u0012\u0004\u0012\u00020\u00150\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u00106\u001a\b\u0012\u0004\u0012\u00020\u00150\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u00107\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\r0\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u00108\u001a\b\u0012\u0004\u0012\u0002090\f8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b:\u0010\u0010\u0082\u0002\u000b\n\u0005\b\u00a1\u001e0\u0001\n\u0002\b\u0019\u00a8\u0006N",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/system/SystemDetailsSourceBes2;",
         "Lcom/bosch/ebike/diagnostic/common/service/AbstractService;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/system/SystemDetailsSource;",
         "display",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2DisplayInformationService;",
         "motor",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2MotorInformationService;",
         "battery1",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BatteryInformationService;",
         "battery2",
         "(Lcom/bosch/ebike/diagnostic/service/bes2/Bes2DisplayInformationService;Lcom/bosch/ebike/diagnostic/service/bes2/Bes2MotorInformationService;Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BatteryInformationService;Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BatteryInformationService;)V",
         "assistModeChart",
         "Lkotlinx/coroutines/flow/Flow;",
         "",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/AssistModeChartData;",
         "getAssistModeChart",
         "()Lkotlinx/coroutines/flow/Flow;",
         "assistModeConfiguration",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/AssistModeConfiguration;",
         "getAssistModeConfiguration",
         "assistModeEcoFlow",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/AssistModeChartData$ActualAssistModeChartData;",
         "assistModeSportOrEMtbFlow",
         "assistModeTourFlow",
         "assistModeTurboFlow",
         "assistModes",
         "",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/data/IbdAssistMode;",
         "getAssistModes",
         "getBattery1",
         "()Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BatteryInformationService;",
         "getBattery2",
         "dependencyList",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetail;",
         "getDependencyList",
         "getDisplay",
         "()Lcom/bosch/ebike/diagnostic/service/bes2/Bes2DisplayInformationService;",
         "distanceWithoutAssistance",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/AssistModeChartData$OffAssistModeChartData;",
         "eMtbModeEnabled",
         "",
         "generalStatistics",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/GeneralStatisticsData;",
         "getGeneralStatistics",
         "getMotor",
         "()Lcom/bosch/ebike/diagnostic/service/bes2/Bes2MotorInformationService;",
         "rideStatistics",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/RideStatisticsDataBes2;",
         "getRideStatistics",
         "systemDetailsFlow",
         "getSystemDetailsFlow",
         "udam1",
         "udam2",
         "udam3",
         "udam4",
         "udams",
         "udamsSupported",
         "",
         "getUdamsSupported",
         "createAssistMode",
         "dist",
         "Lkotlin/UInt;",
         "en",
         "",
         "text",
         "createAssistMode-K5VMiEY",
         "(Lkotlin/UInt;Ljava/lang/Double;Ljava/lang/String;)Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/AssistModeChartData$ActualAssistModeChartData;",
         "doInit",
         "",
         "getDisplayEntries",
         "isGen2",
         "motorType",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2ComponentType;",
         "isGen3",
         "showDriveOff",
         "bikeType",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BikeCategory;",
         "Companion",
         "bdp-feature"
   }
)
public final class SystemDetailsSourceBes2 extends AbstractService implements SystemDetailsSource {
   // REKONSTRUIERT aus Bytecode (Kotlin-WhenMappings, von Vineflower ausgelassen)
   public static final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] var0 = new int[com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType.values().length];
         var0[com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType.COMP_BUI210.ordinal()] = 1;
         var0[com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType.COMP_BUI215.ordinal()] = 2;
         var0[com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType.COMP_BUI330.ordinal()] = 3;
         var0[com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType.COMP_BUI270.ordinal()] = 4;
         var0[com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType.COMP_BUI275.ordinal()] = 5;
         var0[com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType.COMP_BUI350.ordinal()] = 6;
         var0[com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType.COMP_CUI050.ordinal()] = 7;
         var0[com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType.COMP_CUI100.ordinal()] = 8;
         var0[com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType.COMP_CUI150.ordinal()] = 9;
         $EnumSwitchMapping$0 = var0;
      }
   }

   @NotNull
   public static final SystemDetailsSourceBes2.Companion Companion = new SystemDetailsSourceBes2.Companion(null);
   @NotNull
   private final Bes2DisplayInformationService display;
   @NotNull
   private final Bes2MotorInformationService motor;
   @NotNull
   private final Bes2BatteryInformationService battery1;
   @NotNull
   private final Bes2BatteryInformationService battery2;
   @NotNull
   private final Flow<String> eMtbModeEnabled;
   @NotNull
   private final Flow<AssistModeChartData.ActualAssistModeChartData> assistModeEcoFlow;
   @NotNull
   private final Flow<AssistModeChartData.ActualAssistModeChartData> assistModeTourFlow;
   @NotNull
   private final Flow<AssistModeChartData.ActualAssistModeChartData> assistModeSportOrEMtbFlow;
   @NotNull
   private final Flow<AssistModeChartData.ActualAssistModeChartData> assistModeTurboFlow;
   @NotNull
   private final Flow<AssistModeChartData.ActualAssistModeChartData> udam1;
   @NotNull
   private final Flow<AssistModeChartData.ActualAssistModeChartData> udam2;
   @NotNull
   private final Flow<AssistModeChartData.ActualAssistModeChartData> udam3;
   @NotNull
   private final Flow<AssistModeChartData.ActualAssistModeChartData> udam4;
   @NotNull
   private final Flow<List<AssistModeChartData.ActualAssistModeChartData>> udams;
   @NotNull
   private final Flow<AssistModeChartData.OffAssistModeChartData> distanceWithoutAssistance;
   @NotNull
   private final Flow<AssistModeConfiguration> assistModeConfiguration;
   @NotNull
   public static final String ASSIST_MODE_TURBO = "TURBO";
   @NotNull
   public static final String ASSIST_MODE_SPORT = "SPORT";
   @NotNull
   public static final String ASSIST_MODE_EMTB = "eMTB";
   @NotNull
   public static final String ASSIST_MODE_TOUR = "TOUR";
   @NotNull
   public static final String ASSIST_MODE_ECO = "ECO";
   @NotNull
   public static final String UDAM1 = "UDAM 1";
   @NotNull
   public static final String UDAM2 = "UDAM 2";
   @NotNull
   public static final String UDAM3 = "UDAM 3";
   @NotNull
   public static final String UDAM4 = "UDAM 4";

   @Inject
   public SystemDetailsSourceBes2(
      @NotNull Bes2DisplayInformationService display,
      @NotNull Bes2MotorInformationService motor,
      @Named("BBP1") @NotNull Bes2BatteryInformationService battery1,
      @Named("BBP2") @NotNull Bes2BatteryInformationService battery2
   ) {
      super(CollectionsKt.listOf(new Bes2ComponentInformationService[]{display, motor, battery1, battery2}));
      Intrinsics.checkNotNullParameter(display, "display");
      Intrinsics.checkNotNullParameter(motor, "motor");
      Intrinsics.checkNotNullParameter(battery1, "battery1");
      Intrinsics.checkNotNullParameter(battery2, "battery2");
      this.display = display;
      this.motor = motor;
      this.battery1 = battery1;
      this.battery2 = battery2;
      Flow $this$map$ivx = this.motor.getEMtbModeEnabled();
      int $i$f$map = 0;
      Flow $this$unsafeTransform$iv$iv = $this$map$ivx;
      int $i$f$unsafeTransform = 0;
      int $i$f$unsafeFlow = 0;
      this.eMtbModeEnabled = new SystemDetailsSourceBes2$special$$inlined$map$1($this$unsafeTransform$iv$iv);
      this.assistModeEcoFlow = FlowKt.combine(
         this.motor.getDistanceInEcoMode(), this.motor.getEnergyInEcoMode(), FlowKt.flowOf("ECO"), new SystemDetailsSourceBes2.assistModeEcoFlow$1(this)
      );
      this.assistModeTourFlow = FlowKt.combine(
         this.motor.getDistanceInTourMode(), this.motor.getEnergyInTourMode(), FlowKt.flowOf("TOUR"), new SystemDetailsSourceBes2.assistModeTourFlow$1(this)
      );
      this.assistModeSportOrEMtbFlow = FlowKt.combine(
         this.motor.getDistanceInSportOrEMtbMode(),
         this.motor.getEnergyInSportOrEMtbMode(),
         this.eMtbModeEnabled,
         new SystemDetailsSourceBes2.assistModeSportOrEMtbFlow$1(this)
      );
      this.assistModeTurboFlow = FlowKt.combine(
         this.motor.getDistanceInTurboMode(),
         this.motor.getEnergyInTurboMode(),
         FlowKt.flowOf("TURBO"),
         new SystemDetailsSourceBes2.assistModeTurboFlow$1(this)
      );
      this.udam1 = FlowKt.combine(
         this.motor.getDistanceInUdam1(), this.motor.getEnergyInUdam1(), FlowKt.flowOf("UDAM 1"), new SystemDetailsSourceBes2.udam1$1(this)
      );
      this.udam2 = FlowKt.combine(
         this.motor.getDistanceInUdam2(), this.motor.getEnergyInUdam2(), FlowKt.flowOf("UDAM 2"), new SystemDetailsSourceBes2.udam2$1(this)
      );
      this.udam3 = FlowKt.combine(
         this.motor.getDistanceInUdam3(), this.motor.getEnergyInUdam3(), FlowKt.flowOf("UDAM 3"), new SystemDetailsSourceBes2.udam3$1(this)
      );
      this.udam4 = FlowKt.combine(
         this.motor.getDistanceInUdam4(), this.motor.getEnergyInUdam4(), FlowKt.flowOf("UDAM 4"), new SystemDetailsSourceBes2.udam4$1(this)
      );
      Flow $this$flatMapLatest$iv = this.getUdamsSupported();
      $i$f$map = 0;
      this.udams = FlowKt.transformLatest($this$flatMapLatest$iv, new SystemDetailsSourceBes2$special$$inlined$flatMapLatest$1(null, this));
      Flow $this$map$ivxx = this.motor.getDistanceWithoutAssistance();
      $i$f$map = 0;
      $this$unsafeTransform$iv$iv = $this$map$ivxx;
      $i$f$unsafeTransform = 0;
      $i$f$unsafeFlow = 0;
      this.distanceWithoutAssistance = new SystemDetailsSourceBes2$special$$inlined$map$2($this$unsafeTransform$iv$iv);
      this.assistModeConfiguration = FlowKt.flowOf((AssistModeConfiguration)null);
   }

   @NotNull
   public final Bes2DisplayInformationService getDisplay() {
      return this.display;
   }

   @NotNull
   public final Bes2MotorInformationService getMotor() {
      return this.motor;
   }

   @NotNull
   public final Bes2BatteryInformationService getBattery1() {
      return this.battery1;
   }

   @NotNull
   public final Bes2BatteryInformationService getBattery2() {
      return this.battery2;
   }

   @NotNull
   @Override
   public Flow<List<DiagnosticDetail<?>>> getSystemDetailsFlow() {
      StateFlow[] $this$flatMapLatest$iv = new StateFlow[]{
         this.motor.getApplicationId(),
         this.motor.getOemManufactureDate(),
         this.motor.getOemManufactureLocation(),
         this.motor.getOemBikeId(),
         this.motor.getBatteryLockNumber(),
         this.motor.getMaxGearRatio(),
         this.motor.getMinGearRatio(),
         this.motor.getRearWheelCircumference(),
         this.motor.getRearWheelCircumferenceChecksum(),
         this.motor.getRearWheelCircumferenceCorrection(),
         this.motor.getLightSupported(),
         this.motor.getLightConfiguration(),
         this.motor.getLightOutput(),
         this.motor.getLightConfigurable(),
         this.motor.getAbsVariantId(),
         this.motor.getAbsVariantChecksum(),
         this.motor.getBikeType(),
         this.motor.getMaxSpeedForAssistance(),
         this.motor.getModelYear()
      };
      StateFlow[] dependencies = $this$flatMapLatest$iv;
      Flow var4 = FlowKt.flowCombine(
         this.motor.getConnectedState(), this.motor.getComponentConnectedAndReadOut(), new SystemDetailsSourceBes2.systemDetailsFlow$1(null)
      );
      int $i$f$flatMapLatest = 0;
      return FlowKt.transformLatest(var4, new SystemDetailsSourceBes2$special$$inlined$flatMapLatest$2(null, dependencies, this));
   }

   // $VF: Could not properly define all variable types!
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private final List<DiagnosticDetail<?>> getDisplayEntries(Bes2DisplayInformationService display) {
      Bes2ComponentType var10000 = (Bes2ComponentType)display.getComponentType().getValue();
      return switch (var10000 == null ? -1 : SystemDetailsSourceBes2.WhenMappings.$EnumSwitchMapping$0[var10000.ordinal()]) {
         case 1, 2 -> {
            DiagnosticDetail[] var6 = new DiagnosticDetail[]{
               new DiagnosticDetail<>(DiagnosticDetailId.Units.INSTANCE, display.getDistanceUnit().getValue()),
               new DiagnosticDetail<>(DiagnosticDetailId.TripDistance.INSTANCE, display.getTripDistance().getValue())
            };
            yield CollectionsKt.listOf(var6);
         }
         case 3 -> {
            DiagnosticDetail[] var5 = new DiagnosticDetail[]{
               new DiagnosticDetail<>(DiagnosticDetailId.Units.INSTANCE, display.getDistanceUnit().getValue()),
               new DiagnosticDetail<>(DiagnosticDetailId.Bes2Language.INSTANCE, display.getLanguage().getValue()),
               new DiagnosticDetail<>(DiagnosticDetailId.Time.INSTANCE, display.getDateTime().getValue()),
               new DiagnosticDetail<>(DiagnosticDetailId.TimeFormat.INSTANCE, display.getTimeDisplayMode().getValue()),
               new DiagnosticDetail<>(DiagnosticDetailId.MaxSpeed.INSTANCE, display.getMaxSpeed().getValue())
            };
            yield CollectionsKt.listOf(var5);
         }
         case 4, 5 -> {
            DiagnosticDetail[] var4 = new DiagnosticDetail[]{
               new DiagnosticDetail<>(DiagnosticDetailId.Time.INSTANCE, display.getDateTime().getValue()),
               new DiagnosticDetail<>(DiagnosticDetailId.MaxSpeed.INSTANCE, display.getMaxSpeed().getValue())
            };
            yield CollectionsKt.listOf(var4);
         }
         case 6 -> {
            DiagnosticDetail[] var3 = new DiagnosticDetail[]{
               new DiagnosticDetail<>(DiagnosticDetailId.Units.INSTANCE, display.getDistanceUnit().getValue()),
               new DiagnosticDetail<>(DiagnosticDetailId.Bes2Language.INSTANCE, display.getLanguage().getValue()),
               new DiagnosticDetail<>(DiagnosticDetailId.Time.INSTANCE, display.getDateTime().getValue()),
               new DiagnosticDetail<>(DiagnosticDetailId.MaxSpeed.INSTANCE, display.getMaxSpeed().getValue())
            };
            yield CollectionsKt.listOf(var3);
         }
         case 7, 8, 9 -> CollectionsKt.emptyList();
         default -> {
            DiagnosticDetail[] var2 = new DiagnosticDetail[]{
               new DiagnosticDetail<>(DiagnosticDetailId.Units.INSTANCE, display.getDistanceUnit().getValue()),
               new DiagnosticDetail<>(DiagnosticDetailId.Bes2Language.INSTANCE, display.getLanguage().getValue()),
               new DiagnosticDetail<>(DiagnosticDetailId.Time.INSTANCE, display.getDateTime().getValue()),
               new DiagnosticDetail<>(DiagnosticDetailId.TimeFormat.INSTANCE, display.getTimeDisplayMode().getValue()),
               new DiagnosticDetail<>(DiagnosticDetailId.TripTime.INSTANCE, display.getTripTime().getValue()),
               new DiagnosticDetail<>(DiagnosticDetailId.TripDistance.INSTANCE, display.getTripDistance().getValue()),
               new DiagnosticDetail<>(DiagnosticDetailId.MaxSpeed.INSTANCE, display.getMaxSpeed().getValue())
            };
            yield CollectionsKt.listOf(var2);
         }
      };
   }

   @NotNull
   @Override
   public Flow<Set<IbdAssistMode>> getAssistModes() {
      return FlowKt.flowOf(SetsKt.emptySet());
   }

   @NotNull
   @Override
   public Flow<GeneralStatisticsData> getGeneralStatistics() {
      return FlowKt.combine(
         this.motor.getDetectedManipulationsCounter(),
         this.motor.getManipulationDetected(),
         this.motor.getOdometer(),
         this.motor.getTotalPowerOnTime(),
         this.motor.getTotalMotorOnTime(),
         new SystemDetailsSourceBes2.generalStatistics$1(null)
      );
   }

   @NotNull
   @Override
   public Flow getRideStatistics() {
      Flow $this$map$iv = this.motor.getEnergyConsumption();
      int $i$f$map = 0;
      Flow $this$unsafeTransform$iv$iv = $this$map$iv;
      int $i$f$unsafeTransform = 0;
      int $i$f$unsafeFlow = 0;
      return new SystemDetailsSourceBes2$special$$inlined$map$3($this$unsafeTransform$iv$iv);
   }

   private final Flow<Boolean> getUdamsSupported() {
      return FlowKt.combine(
         this.display.getComponentType(),
         this.motor.getDistanceInUdam1(),
         this.motor.getDistanceInUdam2(),
         this.motor.getDistanceInUdam3(),
         this.motor.getDistanceInUdam4(),
         new SystemDetailsSourceBes2.udamsSupported$1(null)
      );
   }

   @NotNull
   @Override
   public Flow<List<AssistModeChartData>> getAssistModeChart() {
      Flow[] flows$iv = new Flow[]{
         this.distanceWithoutAssistance, this.assistModeEcoFlow, this.assistModeTourFlow, this.assistModeSportOrEMtbFlow, this.assistModeTurboFlow
      };
      flows$iv = flows$iv;
      int $i$f$combine = 0;
      int $i$f$unsafeFlow = 0;
      // Kotlin-Varianz laesst sich in Java nicht ableiten (R waere List<? extends AssistModeChartData>);
      // Cast ueber Object ist verhaltensneutral (Erasure von Flow bleibt Flow).
      Flow<List<? extends AssistModeChartData>> var10000 = FlowKt.flowCombine(
         new SystemDetailsSourceBes2$special$$inlined$combine$1(flows$iv), this.udams, new SystemDetailsSourceBes2.assistModeChart$2(null)
      );
      return (Flow<List<AssistModeChartData>>)(Object)var10000;
   }

   private final AssistModeChartData.ActualAssistModeChartData createAssistMode$K5VMiEY(UInt dist, Double en, String text) {
      return new AssistModeChartData.ActualAssistModeChartData(
         dist != null ? KotlinBruecke.UInt_unbox$impl(dist) : 0, en != null ? (int)en.doubleValue() : 0, text, text
      );
   }

   private final boolean showDriveOff(Bes2ComponentType motorType, Bes2BikeCategory bikeType) {
      boolean var10000;
      if (bikeType != null) {
         Bes2BikeCategory it = bikeType;
         int $i$a$$let$SystemDetailsSourceBes2$showDriveOff$isSpeed$1 = 0;
         var10000 = it == Bes2BikeCategory.SPEED_BIKE;
      } else {
         var10000 = false;
      }

      boolean isSpeed = var10000;
      return this.isGen2(motorType) && isSpeed;
   }

   private final boolean isGen2(Bes2ComponentType motorType) {
      if (motorType != null) {
         String var10000 = motorType.name();
         if (var10000 != null) {
            return KotlinBruecke.StringsKt_startsWith$default(var10000, "COMP_BDU2", false, 2, null);
         }
      }

      return false;
   }

   private final boolean isGen3(Bes2ComponentType motorType) {
      if (motorType != null) {
         String var10000 = motorType.name();
         if (var10000 != null) {
            return KotlinBruecke.StringsKt_startsWith$default(var10000, "COMP_BDU3", false, 2, null);
         }
      }

      return false;
   }

   @NotNull
   @Override
   public Flow<AssistModeConfiguration> getAssistModeConfiguration() {
      return this.assistModeConfiguration;
   }

   @NotNull
   @Override
   public Flow<List<DiagnosticDetail<?>>> getDependencyList() {
      return FlowKt.flowOf(CollectionsKt.emptyList());
   }

   @Override
   protected void doInit() {
   }

   private static final Object assistModeEcoFlow$createAssistMode(
      SystemDetailsSourceBes2 $this$assistModeEcoFlow_u24createAssistMode, UInt p0, Double p1, String p2, Continuation $completion
   ) {
      return $this$assistModeEcoFlow_u24createAssistMode.createAssistMode$K5VMiEY(p0, p1, p2);
   }

   private static final Object assistModeTourFlow$createAssistMode$5(
      SystemDetailsSourceBes2 $this$assistModeTourFlow_u24createAssistMode_u2d5, UInt p0, Double p1, String p2, Continuation $completion
   ) {
      return $this$assistModeTourFlow_u24createAssistMode_u2d5.createAssistMode$K5VMiEY(p0, p1, p2);
   }

   private static final Object assistModeSportOrEMtbFlow$createAssistMode$6(
      SystemDetailsSourceBes2 $this$assistModeSportOrEMtbFlow_u24createAssistMode_u2d6, UInt p0, Double p1, String p2, Continuation $completion
   ) {
      return $this$assistModeSportOrEMtbFlow_u24createAssistMode_u2d6.createAssistMode$K5VMiEY(p0, p1, p2);
   }

   private static final Object assistModeTurboFlow$createAssistMode$7(
      SystemDetailsSourceBes2 $this$assistModeTurboFlow_u24createAssistMode_u2d7, UInt p0, Double p1, String p2, Continuation $completion
   ) {
      return $this$assistModeTurboFlow_u24createAssistMode_u2d7.createAssistMode$K5VMiEY(p0, p1, p2);
   }

   private static final Object udam1$createAssistMode$8(
      SystemDetailsSourceBes2 $this$udam1_u24createAssistMode_u2d8, UInt p0, Double p1, String p2, Continuation $completion
   ) {
      return $this$udam1_u24createAssistMode_u2d8.createAssistMode$K5VMiEY(p0, p1, p2);
   }

   private static final Object udam2$createAssistMode$9(
      SystemDetailsSourceBes2 $this$udam2_u24createAssistMode_u2d9, UInt p0, Double p1, String p2, Continuation $completion
   ) {
      return $this$udam2_u24createAssistMode_u2d9.createAssistMode$K5VMiEY(p0, p1, p2);
   }

   private static final Object udam3$createAssistMode$10(
      SystemDetailsSourceBes2 $this$udam3_u24createAssistMode_u2d10, UInt p0, Double p1, String p2, Continuation $completion
   ) {
      return $this$udam3_u24createAssistMode_u2d10.createAssistMode$K5VMiEY(p0, p1, p2);
   }

   private static final Object udam4$createAssistMode$11(
      SystemDetailsSourceBes2 $this$udam4_u24createAssistMode_u2d11, UInt p0, Double p1, String p2, Continuation $completion
   ) {
      return $this$udam4_u24createAssistMode_u2d11.createAssistMode$K5VMiEY(p0, p1, p2);
   }

   public static final boolean access$isGen2(SystemDetailsSourceBes2 $this, Bes2ComponentType motorType) {
      return $this.isGen2(motorType);
   }

   public static final boolean access$isGen3(SystemDetailsSourceBes2 $this, Bes2ComponentType motorType) {
      return $this.isGen3(motorType);
   }

   public static final boolean access$showDriveOff(SystemDetailsSourceBes2 $this, Bes2ComponentType motorType, Bes2BikeCategory bikeType) {
      return $this.showDriveOff(motorType, bikeType);
   }

   public static final List access$getDisplayEntries(SystemDetailsSourceBes2 $this, Bes2DisplayInformationService display) {
      return $this.getDisplayEntries(display);
   }

   public static final Object access$assistModeEcoFlow$createAssistMode(
      SystemDetailsSourceBes2 $receiver, UInt p0, Double p1, String p2, Continuation $completion
   ) {
      return assistModeEcoFlow$createAssistMode($receiver, p0, p1, p2, $completion);
   }

   public static final Object access$assistModeTourFlow$createAssistMode$5(
      SystemDetailsSourceBes2 $receiver, UInt p0, Double p1, String p2, Continuation $completion
   ) {
      return assistModeTourFlow$createAssistMode$5($receiver, p0, p1, p2, $completion);
   }

   public static final Object access$assistModeSportOrEMtbFlow$createAssistMode$6(
      SystemDetailsSourceBes2 $receiver, UInt p0, Double p1, String p2, Continuation $completion
   ) {
      return assistModeSportOrEMtbFlow$createAssistMode$6($receiver, p0, p1, p2, $completion);
   }

   public static final Object access$assistModeTurboFlow$createAssistMode$7(
      SystemDetailsSourceBes2 $receiver, UInt p0, Double p1, String p2, Continuation $completion
   ) {
      return assistModeTurboFlow$createAssistMode$7($receiver, p0, p1, p2, $completion);
   }

   public static final Object access$udam1$createAssistMode$8(SystemDetailsSourceBes2 $receiver, UInt p0, Double p1, String p2, Continuation $completion) {
      return udam1$createAssistMode$8($receiver, p0, p1, p2, $completion);
   }

   public static final Object access$udam2$createAssistMode$9(SystemDetailsSourceBes2 $receiver, UInt p0, Double p1, String p2, Continuation $completion) {
      return udam2$createAssistMode$9($receiver, p0, p1, p2, $completion);
   }

   public static final Object access$udam3$createAssistMode$10(SystemDetailsSourceBes2 $receiver, UInt p0, Double p1, String p2, Continuation $completion) {
      return udam3$createAssistMode$10($receiver, p0, p1, p2, $completion);
   }

   public static final Object access$udam4$createAssistMode$11(SystemDetailsSourceBes2 $receiver, UInt p0, Double p1, String p2, Continuation $completion) {
      return udam4$createAssistMode$11($receiver, p0, p1, p2, $completion);
   }

   public static final Flow access$getUdam1$p(SystemDetailsSourceBes2 $this) {
      return $this.udam1;
   }

   public static final Flow access$getUdam2$p(SystemDetailsSourceBes2 $this) {
      return $this.udam2;
   }

   public static final Flow access$getUdam3$p(SystemDetailsSourceBes2 $this) {
      return $this.udam3;
   }

   public static final Flow access$getUdam4$p(SystemDetailsSourceBes2 $this) {
      return $this.udam4;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/system/SystemDetailsSourceBes2$Companion;",
            "",
            "()V",
            "ASSIST_MODE_ECO",
            "",
            "ASSIST_MODE_EMTB",
            "ASSIST_MODE_SPORT",
            "ASSIST_MODE_TOUR",
            "ASSIST_MODE_TURBO",
            "UDAM1",
            "UDAM2",
            "UDAM3",
            "UDAM4",
            "bdp-feature"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }

   @DebugMetadata(
      f = "SystemDetailsSourceBes2.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.feature.diagnostic.detail.system.SystemDetailsSourceBes2$assistModeChart$2"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0012\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00050\u0001H\u008a@",
      d2 = {
            "<anonymous>",
            "",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/AssistModeChartData;",
            "a1",
            "a2",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/AssistModeChartData$ActualAssistModeChartData;"
      }
   )
   static final class assistModeChart$2
      extends SuspendLambda
      implements Function3<List<? extends AssistModeChartData>, List<AssistModeChartData.ActualAssistModeChartData>, Continuation<? super List<? extends AssistModeChartData>>, Object> {
      int label;
      Object L$0;
      Object L$1;

      assistModeChart$2(Continuation $completion) {
         super(3, $completion);
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               List a1 = (List)this.L$0;
               List a2 = (List)this.L$1;
               return CollectionsKt.plus(a1, a2);
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @Nullable
      public final Object invoke(
         @NotNull List<? extends AssistModeChartData> p1,
         @NotNull List<AssistModeChartData.ActualAssistModeChartData> p2,
         @Nullable Continuation<? super List<? extends AssistModeChartData>> p3
      ) {
         SystemDetailsSourceBes2.assistModeChart$2 var4 = new SystemDetailsSourceBes2.assistModeChart$2(p3);
         var4.L$0 = p1;
         var4.L$1 = p2;
         return var4.invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "SystemDetailsSourceBes2.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.feature.diagnostic.detail.system.SystemDetailsSourceBes2$generalStatistics$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u008a@",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/GeneralStatisticsData;",
            "manipulationCounterValue",
            "",
            "isManipulatedValue",
            "",
            "odometerValue",
            "Lkotlin/UInt;",
            "totalPowerOnTimeValue",
            "Lkotlin/time/Duration;",
            "totalMotorOnTimeValue"
      }
   )
   static final class generalStatistics$1
      extends SuspendLambda
      implements Function6<Byte, Boolean, UInt, Duration, Duration, Continuation<? super GeneralStatisticsData>, Object> {
      int label;
      Object L$0;
      Object L$1;
      Object L$2;
      Object L$3;
      Object L$4;

      generalStatistics$1(Continuation $completion) {
         super(6, $completion);
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               Byte manipulationCounterValue = (Byte)this.L$0;
               Boolean isManipulatedValue = (Boolean)this.L$1;
               UInt odometerValue = (UInt)this.L$2;
               Duration totalPowerOnTimeValue = (Duration)this.L$3;
               Duration totalMotorOnTimeValue = (Duration)this.L$4;
               return new GeneralStatisticsData(
                  manipulationCounterValue != null ? Boxing.boxInt(manipulationCounterValue) : null,
                  isManipulatedValue != null ? isManipulatedValue : false,
                  odometerValue != null ? Boxing.boxLong(KotlinBruecke.UInt_unbox$impl(odometerValue) & 4294967295L) : null,
                  totalPowerOnTimeValue != null
                     ? Boxing.boxInt((int)KotlinBruecke.Duration_getInWholeHours$impl(KotlinBruecke.Duration_unbox$impl(totalPowerOnTimeValue)))
                     : null,
                  totalMotorOnTimeValue != null
                     ? Boxing.boxInt((int)KotlinBruecke.Duration_getInWholeHours$impl(KotlinBruecke.Duration_unbox$impl(totalMotorOnTimeValue)))
                     : null
               );
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @Nullable
      public final Object invoke$7BNlggI(
         @Nullable Byte p1,
         @Nullable Boolean p2,
         @Nullable UInt p3,
         @Nullable Duration p4,
         @Nullable Duration p5,
         @Nullable Continuation<? super GeneralStatisticsData> p6
      ) {
         SystemDetailsSourceBes2.generalStatistics$1 var7 = new SystemDetailsSourceBes2.generalStatistics$1(p6);
         var7.L$0 = p1;
         var7.L$1 = p2;
         var7.L$2 = p3;
         var7.L$3 = p4;
         var7.L$4 = p5;
         return var7.invokeSuspend(Unit.INSTANCE);
      }

      // Bruecke wie im Bytecode: javac erzeugt die Object-Bruecke (invoke(Object x6)) selbst
      @Override
      public Object invoke(Byte p0, Boolean p1, UInt p2, Duration p3, Duration p4, Continuation<? super GeneralStatisticsData> p5) {
         return this.invoke$7BNlggI(p0, p1, p2, p3, p4, p5);
      }
   }

   @DebugMetadata(
      f = "SystemDetailsSourceBes2.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.feature.diagnostic.detail.system.SystemDetailsSourceBes2$systemDetailsFlow$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0001H\u008a@",
      d2 = {"<anonymous>", "", "connectedState", "Lcom/bosch/ebike/diagnostic/common/common/data/EConnectedState;", "readOut"}
   )
   static final class systemDetailsFlow$1 extends SuspendLambda implements Function3<EConnectedState, Boolean, Continuation<? super Boolean>, Object> {
      int label;
      Object L$0;
      boolean Z$0;

      systemDetailsFlow$1(Continuation $completion) {
         super(3, $completion);
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               EConnectedState connectedState = (EConnectedState)this.L$0;
               boolean readOut = this.Z$0;
               return Boxing.boxBoolean(connectedState == EConnectedState.DISCONNECTED || readOut);
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @Nullable
      public final Object invoke(@NotNull EConnectedState p1, boolean p2, @Nullable Continuation<? super Boolean> p3) {
         SystemDetailsSourceBes2.systemDetailsFlow$1 var4 = new SystemDetailsSourceBes2.systemDetailsFlow$1(p3);
         var4.L$0 = p1;
         var4.Z$0 = p2;
         return var4.invokeSuspend(Unit.INSTANCE);
      }

      @Override
      public final Object invoke(EConnectedState p1, Boolean p2, Continuation<? super Boolean> p3) {
         return this.invoke(p1, p2.booleanValue(), p3);
      }
   }

   @DebugMetadata(
      f = "SystemDetailsSourceBes2.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.feature.diagnostic.detail.system.SystemDetailsSourceBes2$udamsSupported$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0016\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0005H\u008a@",
      d2 = {"<anonymous>", "", "typ", "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2ComponentType;", "d1", "Lkotlin/UInt;", "d2", "d3", "d4"}
   )
   static final class udamsSupported$1
      extends SuspendLambda
      implements Function6<Bes2ComponentType, UInt, UInt, UInt, UInt, Continuation<? super Boolean>, Object> {
      int label;
      Object L$0;
      Object L$1;
      Object L$2;
      Object L$3;
      Object L$4;

      udamsSupported$1(Continuation $completion) {
         super(6, $completion);
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               Bes2ComponentType typ = (Bes2ComponentType)this.L$0;
               UInt d1 = (UInt)this.L$1;
               UInt d2 = (UInt)this.L$2;
               UInt d3 = (UInt)this.L$3;
               UInt d4 = (UInt)this.L$4;
               boolean supportedByNyon = typ == Bes2ComponentType.COMP_BUI270 || typ == Bes2ComponentType.COMP_BUI275 || typ == Bes2ComponentType.COMP_BUI350;
               boolean supportedByValue = Integer.compareUnsigned(d1 != null ? KotlinBruecke.UInt_unbox$impl(d1) : 0, 0) > 0
                  || Integer.compareUnsigned(d2 != null ? KotlinBruecke.UInt_unbox$impl(d2) : 0, 0) > 0
                  || Integer.compareUnsigned(d3 != null ? KotlinBruecke.UInt_unbox$impl(d3) : 0, 0) > 0
                  || Integer.compareUnsigned(d4 != null ? KotlinBruecke.UInt_unbox$impl(d4) : 0, 0) > 0;
               return Boxing.boxBoolean(supportedByNyon || supportedByValue);
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @Nullable
      public final Object invoke$Axtf0Vo(
         @Nullable Bes2ComponentType p1, @Nullable UInt p2, @Nullable UInt p3, @Nullable UInt p4, @Nullable UInt p5, @Nullable Continuation<? super Boolean> p6
      ) {
         SystemDetailsSourceBes2.udamsSupported$1 var7 = new SystemDetailsSourceBes2.udamsSupported$1(p6);
         var7.L$0 = p1;
         var7.L$1 = p2;
         var7.L$2 = p3;
         var7.L$3 = p4;
         var7.L$4 = p5;
         return var7.invokeSuspend(Unit.INSTANCE);
      }

      // Bruecke wie im Bytecode: javac erzeugt die Object-Bruecke (invoke(Object x6)) selbst
      @Override
      public Object invoke(Bes2ComponentType p0, UInt p1, UInt p2, UInt p3, UInt p4, Continuation<? super Boolean> p5) {
         return this.invoke$Axtf0Vo(p0, p1, p2, p3, p4, p5);
      }
   }

   // REKONSTRUIERT aus Bytecode: von Vineflower ausgelassene Kotlin-Funktionsreferenz this::createAssistMode (suspend, adaptiert)
   static final class assistModeEcoFlow$1 extends kotlin.jvm.internal.AdaptedFunctionReference
      // Function4 roh: AdaptedFunctionReference erbt kotlin.Function bereits roh - mit parameterisiertem
      // Function4 waere kotlin.Function< Object> und kotlin.Function<> gleichzeitig geerbt (JLS 8.1.5).
      implements kotlin.jvm.functions.Function4,
      kotlin.coroutines.jvm.internal.SuspendFunction {
      assistModeEcoFlow$1(Object receiver) {
         super(
            4,
            receiver,
            SystemDetailsSourceBes2.class,
            "createAssistMode",
            "createAssistMode-K5VMiEY(Lkotlin/UInt;Ljava/lang/Double;Ljava/lang/String;)Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/AssistModeChartData$ActualAssistModeChartData;",
            4
         );
      }

      public final Object invoke$li$XMhY(kotlin.UInt p0, Double p1, String p2, kotlin.coroutines.Continuation<? super com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.AssistModeChartData.ActualAssistModeChartData> $completion) {
         return SystemDetailsSourceBes2.access$assistModeEcoFlow$createAssistMode((SystemDetailsSourceBes2)assistModeEcoFlow$1.access$getReceiver$p(this), p0, p1, p2, $completion);
      }

      // Bruecke wie im Bytecode
      @Override
      public Object invoke(Object p0, Object p1, Object p2, Object p3) {
         return this.invoke$li$XMhY((kotlin.UInt)p0, (Double)p1, (String)p2, (kotlin.coroutines.Continuation)p3);
      }

      public static final Object access$getReceiver$p(assistModeEcoFlow$1 $this) {
         return $this.receiver;
      }
   }

   // REKONSTRUIERT aus Bytecode: von Vineflower ausgelassene Kotlin-Funktionsreferenz this::createAssistMode (suspend, adaptiert)
   static final class assistModeTourFlow$1 extends kotlin.jvm.internal.AdaptedFunctionReference
      // Function4 roh: AdaptedFunctionReference erbt kotlin.Function bereits roh - mit parameterisiertem
      // Function4 waere kotlin.Function< Object> und kotlin.Function<> gleichzeitig geerbt (JLS 8.1.5).
      implements kotlin.jvm.functions.Function4,
      kotlin.coroutines.jvm.internal.SuspendFunction {
      assistModeTourFlow$1(Object receiver) {
         super(
            4,
            receiver,
            SystemDetailsSourceBes2.class,
            "createAssistMode",
            "createAssistMode-K5VMiEY(Lkotlin/UInt;Ljava/lang/Double;Ljava/lang/String;)Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/AssistModeChartData$ActualAssistModeChartData;",
            4
         );
      }

      public final Object invoke$li$XMhY(kotlin.UInt p0, Double p1, String p2, kotlin.coroutines.Continuation<? super com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.AssistModeChartData.ActualAssistModeChartData> $completion) {
         return SystemDetailsSourceBes2.access$assistModeTourFlow$createAssistMode$5((SystemDetailsSourceBes2)assistModeTourFlow$1.access$getReceiver$p(this), p0, p1, p2, $completion);
      }

      // Bruecke wie im Bytecode
      @Override
      public Object invoke(Object p0, Object p1, Object p2, Object p3) {
         return this.invoke$li$XMhY((kotlin.UInt)p0, (Double)p1, (String)p2, (kotlin.coroutines.Continuation)p3);
      }

      public static final Object access$getReceiver$p(assistModeTourFlow$1 $this) {
         return $this.receiver;
      }
   }

   // REKONSTRUIERT aus Bytecode: von Vineflower ausgelassene Kotlin-Funktionsreferenz this::createAssistMode (suspend, adaptiert)
   static final class assistModeSportOrEMtbFlow$1 extends kotlin.jvm.internal.AdaptedFunctionReference
      // Function4 roh: AdaptedFunctionReference erbt kotlin.Function bereits roh - mit parameterisiertem
      // Function4 waere kotlin.Function< Object> und kotlin.Function<> gleichzeitig geerbt (JLS 8.1.5).
      implements kotlin.jvm.functions.Function4,
      kotlin.coroutines.jvm.internal.SuspendFunction {
      assistModeSportOrEMtbFlow$1(Object receiver) {
         super(
            4,
            receiver,
            SystemDetailsSourceBes2.class,
            "createAssistMode",
            "createAssistMode-K5VMiEY(Lkotlin/UInt;Ljava/lang/Double;Ljava/lang/String;)Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/AssistModeChartData$ActualAssistModeChartData;",
            4
         );
      }

      public final Object invoke$li$XMhY(kotlin.UInt p0, Double p1, String p2, kotlin.coroutines.Continuation<? super com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.AssistModeChartData.ActualAssistModeChartData> $completion) {
         return SystemDetailsSourceBes2.access$assistModeSportOrEMtbFlow$createAssistMode$6((SystemDetailsSourceBes2)assistModeSportOrEMtbFlow$1.access$getReceiver$p(this), p0, p1, p2, $completion);
      }

      // Bruecke wie im Bytecode
      @Override
      public Object invoke(Object p0, Object p1, Object p2, Object p3) {
         return this.invoke$li$XMhY((kotlin.UInt)p0, (Double)p1, (String)p2, (kotlin.coroutines.Continuation)p3);
      }

      public static final Object access$getReceiver$p(assistModeSportOrEMtbFlow$1 $this) {
         return $this.receiver;
      }
   }

   // REKONSTRUIERT aus Bytecode: von Vineflower ausgelassene Kotlin-Funktionsreferenz this::createAssistMode (suspend, adaptiert)
   static final class assistModeTurboFlow$1 extends kotlin.jvm.internal.AdaptedFunctionReference
      // Function4 roh: AdaptedFunctionReference erbt kotlin.Function bereits roh - mit parameterisiertem
      // Function4 waere kotlin.Function< Object> und kotlin.Function<> gleichzeitig geerbt (JLS 8.1.5).
      implements kotlin.jvm.functions.Function4,
      kotlin.coroutines.jvm.internal.SuspendFunction {
      assistModeTurboFlow$1(Object receiver) {
         super(
            4,
            receiver,
            SystemDetailsSourceBes2.class,
            "createAssistMode",
            "createAssistMode-K5VMiEY(Lkotlin/UInt;Ljava/lang/Double;Ljava/lang/String;)Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/AssistModeChartData$ActualAssistModeChartData;",
            4
         );
      }

      public final Object invoke$li$XMhY(kotlin.UInt p0, Double p1, String p2, kotlin.coroutines.Continuation<? super com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.AssistModeChartData.ActualAssistModeChartData> $completion) {
         return SystemDetailsSourceBes2.access$assistModeTurboFlow$createAssistMode$7((SystemDetailsSourceBes2)assistModeTurboFlow$1.access$getReceiver$p(this), p0, p1, p2, $completion);
      }

      // Bruecke wie im Bytecode
      @Override
      public Object invoke(Object p0, Object p1, Object p2, Object p3) {
         return this.invoke$li$XMhY((kotlin.UInt)p0, (Double)p1, (String)p2, (kotlin.coroutines.Continuation)p3);
      }

      public static final Object access$getReceiver$p(assistModeTurboFlow$1 $this) {
         return $this.receiver;
      }
   }

   // REKONSTRUIERT aus Bytecode: von Vineflower ausgelassene Kotlin-Funktionsreferenz this::createAssistMode (suspend, adaptiert)
   static final class udam1$1 extends kotlin.jvm.internal.AdaptedFunctionReference
      // Function4 roh: AdaptedFunctionReference erbt kotlin.Function bereits roh - mit parameterisiertem
      // Function4 waere kotlin.Function< Object> und kotlin.Function<> gleichzeitig geerbt (JLS 8.1.5).
      implements kotlin.jvm.functions.Function4,
      kotlin.coroutines.jvm.internal.SuspendFunction {
      udam1$1(Object receiver) {
         super(
            4,
            receiver,
            SystemDetailsSourceBes2.class,
            "createAssistMode",
            "createAssistMode-K5VMiEY(Lkotlin/UInt;Ljava/lang/Double;Ljava/lang/String;)Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/AssistModeChartData$ActualAssistModeChartData;",
            4
         );
      }

      public final Object invoke$li$XMhY(kotlin.UInt p0, Double p1, String p2, kotlin.coroutines.Continuation<? super com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.AssistModeChartData.ActualAssistModeChartData> $completion) {
         return SystemDetailsSourceBes2.access$udam1$createAssistMode$8((SystemDetailsSourceBes2)udam1$1.access$getReceiver$p(this), p0, p1, p2, $completion);
      }

      // Bruecke wie im Bytecode
      @Override
      public Object invoke(Object p0, Object p1, Object p2, Object p3) {
         return this.invoke$li$XMhY((kotlin.UInt)p0, (Double)p1, (String)p2, (kotlin.coroutines.Continuation)p3);
      }

      public static final Object access$getReceiver$p(udam1$1 $this) {
         return $this.receiver;
      }
   }

   // REKONSTRUIERT aus Bytecode: von Vineflower ausgelassene Kotlin-Funktionsreferenz this::createAssistMode (suspend, adaptiert)
   static final class udam2$1 extends kotlin.jvm.internal.AdaptedFunctionReference
      // Function4 roh: AdaptedFunctionReference erbt kotlin.Function bereits roh - mit parameterisiertem
      // Function4 waere kotlin.Function< Object> und kotlin.Function<> gleichzeitig geerbt (JLS 8.1.5).
      implements kotlin.jvm.functions.Function4,
      kotlin.coroutines.jvm.internal.SuspendFunction {
      udam2$1(Object receiver) {
         super(
            4,
            receiver,
            SystemDetailsSourceBes2.class,
            "createAssistMode",
            "createAssistMode-K5VMiEY(Lkotlin/UInt;Ljava/lang/Double;Ljava/lang/String;)Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/AssistModeChartData$ActualAssistModeChartData;",
            4
         );
      }

      public final Object invoke$li$XMhY(kotlin.UInt p0, Double p1, String p2, kotlin.coroutines.Continuation<? super com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.AssistModeChartData.ActualAssistModeChartData> $completion) {
         return SystemDetailsSourceBes2.access$udam2$createAssistMode$9((SystemDetailsSourceBes2)udam2$1.access$getReceiver$p(this), p0, p1, p2, $completion);
      }

      // Bruecke wie im Bytecode
      @Override
      public Object invoke(Object p0, Object p1, Object p2, Object p3) {
         return this.invoke$li$XMhY((kotlin.UInt)p0, (Double)p1, (String)p2, (kotlin.coroutines.Continuation)p3);
      }

      public static final Object access$getReceiver$p(udam2$1 $this) {
         return $this.receiver;
      }
   }

   // REKONSTRUIERT aus Bytecode: von Vineflower ausgelassene Kotlin-Funktionsreferenz this::createAssistMode (suspend, adaptiert)
   static final class udam3$1 extends kotlin.jvm.internal.AdaptedFunctionReference
      // Function4 roh: AdaptedFunctionReference erbt kotlin.Function bereits roh - mit parameterisiertem
      // Function4 waere kotlin.Function< Object> und kotlin.Function<> gleichzeitig geerbt (JLS 8.1.5).
      implements kotlin.jvm.functions.Function4,
      kotlin.coroutines.jvm.internal.SuspendFunction {
      udam3$1(Object receiver) {
         super(
            4,
            receiver,
            SystemDetailsSourceBes2.class,
            "createAssistMode",
            "createAssistMode-K5VMiEY(Lkotlin/UInt;Ljava/lang/Double;Ljava/lang/String;)Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/AssistModeChartData$ActualAssistModeChartData;",
            4
         );
      }

      public final Object invoke$li$XMhY(kotlin.UInt p0, Double p1, String p2, kotlin.coroutines.Continuation<? super com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.AssistModeChartData.ActualAssistModeChartData> $completion) {
         return SystemDetailsSourceBes2.access$udam3$createAssistMode$10((SystemDetailsSourceBes2)udam3$1.access$getReceiver$p(this), p0, p1, p2, $completion);
      }

      // Bruecke wie im Bytecode
      @Override
      public Object invoke(Object p0, Object p1, Object p2, Object p3) {
         return this.invoke$li$XMhY((kotlin.UInt)p0, (Double)p1, (String)p2, (kotlin.coroutines.Continuation)p3);
      }

      public static final Object access$getReceiver$p(udam3$1 $this) {
         return $this.receiver;
      }
   }

   // REKONSTRUIERT aus Bytecode: von Vineflower ausgelassene Kotlin-Funktionsreferenz this::createAssistMode (suspend, adaptiert)
   static final class udam4$1 extends kotlin.jvm.internal.AdaptedFunctionReference
      // Function4 roh: AdaptedFunctionReference erbt kotlin.Function bereits roh - mit parameterisiertem
      // Function4 waere kotlin.Function< Object> und kotlin.Function<> gleichzeitig geerbt (JLS 8.1.5).
      implements kotlin.jvm.functions.Function4,
      kotlin.coroutines.jvm.internal.SuspendFunction {
      udam4$1(Object receiver) {
         super(
            4,
            receiver,
            SystemDetailsSourceBes2.class,
            "createAssistMode",
            "createAssistMode-K5VMiEY(Lkotlin/UInt;Ljava/lang/Double;Ljava/lang/String;)Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/AssistModeChartData$ActualAssistModeChartData;",
            4
         );
      }

      public final Object invoke$li$XMhY(kotlin.UInt p0, Double p1, String p2, kotlin.coroutines.Continuation<? super com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.AssistModeChartData.ActualAssistModeChartData> $completion) {
         return SystemDetailsSourceBes2.access$udam4$createAssistMode$11((SystemDetailsSourceBes2)udam4$1.access$getReceiver$p(this), p0, p1, p2, $completion);
      }

      // Bruecke wie im Bytecode
      @Override
      public Object invoke(Object p0, Object p1, Object p2, Object p3) {
         return this.invoke$li$XMhY((kotlin.UInt)p0, (Double)p1, (String)p2, (kotlin.coroutines.Continuation)p3);
      }

      public static final Object access$getReceiver$p(udam4$1 $this) {
         return $this.receiver;
      }
   }
}
