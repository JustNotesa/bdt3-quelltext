package com.bosch.ebike.diagnostic.service.bes2;

import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.data.BikeTimeFormat;
import com.bosch.ebike.diagnostic.data.BikeUnits;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2BuiDateTime;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2BuiDistanceUnit;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2BuiLanguage;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2BuiPurionBatteryChargeState;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2BuiTimeDisplayMode;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType;
import com.google.inject.Singleton;
import com.vdurmont.semver4j.Semver;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.HexFormat;
import java.util.Locale;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u0000 @2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001@B\u000f\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0002\u0010\u0004J\u0012\u00100\u001a\u0004\u0018\u00010\r2\u0006\u00101\u001a\u000202H\u0002J\u0014\u00103\u001a\u0004\u0018\u0001022\b\u00104\u001a\u0004\u0018\u000105H\u0014J\u0012\u00106\u001a\u0002072\b\u00104\u001a\u0004\u0018\u000105H\u0014J\b\u00108\u001a\u000209H\u0014J\b\u0010:\u001a\u000209H\u0002J\u0010\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u000205H\u0002J\u0012\u0010>\u001a\u00020<2\b\u0010=\u001a\u0004\u0018\u000105H\u0002J\u0006\u0010?\u001a\u00020<R\u0016\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0019\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0006X\u0082\u0004\u00f8\u0001\u0000\u00a2\u0006\u0002\n\u0000R\u0019\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00138F\u00a2\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00138F\u00a2\u0006\u0006\u001a\u0004\b\u0017\u0010\u0015R\u0019\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0019\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00138F\u00a2\u0006\u0006\u001a\u0004\b\u001c\u0010\u0015R\u001c\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00138VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u001e\u0010\u0015R\u0019\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u0015R\u0019\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\"0\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0015R\u0019\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010%0\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0015R\u0019\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010(0\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0015R\u0019\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u00138F\u00a2\u0006\u0006\u001a\u0004\b+\u0010\u0015R\u0019\u0010,\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\"0\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b-\u0010\u0015R\u001c\u0010.\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00138F\u00f8\u0001\u0000\u00a2\u0006\u0006\u001a\u0004\b/\u0010\u0015\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006A",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2DisplayInformationService;",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2ComponentInformationService;",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BuiAdapter;",
         "bui",
         "(Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BuiAdapter;)V",
         "_dateTime",
         "Lkotlinx/coroutines/flow/MutableStateFlow;",
         "Ljava/time/Instant;",
         "_distanceUnit",
         "Lcom/bosch/ebike/diagnostic/data/BikeUnits;",
         "_language",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BuiLanguage;",
         "_manufacturingDate",
         "Ljava/time/LocalDate;",
         "_timeDisplayMode",
         "Lcom/bosch/ebike/diagnostic/data/BikeTimeFormat;",
         "_tripTime",
         "Lkotlin/time/Duration;",
         "dateTime",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "getDateTime",
         "()Lkotlinx/coroutines/flow/StateFlow;",
         "distanceUnit",
         "getDistanceUnit",
         "frontendSoftwareVersion",
         "Lcom/vdurmont/semver4j/Semver;",
         "getFrontendSoftwareVersion",
         "language",
         "getLanguage",
         "manufacturingDate",
         "getManufacturingDate",
         "mapSoftwareVersion",
         "getMapSoftwareVersion",
         "maxSpeed",
         "",
         "getMaxSpeed",
         "nyonBatteryChargeValue",
         "",
         "getNyonBatteryChargeValue",
         "purionBatteryChargeState",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BuiPurionBatteryChargeState;",
         "getPurionBatteryChargeState",
         "timeDisplayMode",
         "getTimeDisplayMode",
         "tripDistance",
         "getTripDistance",
         "tripTime",
         "getTripTime",
         "calculateNyonManufacturingDateFromSerialNumber",
         "serial",
         "",
         "doCalculateProductName",
         "typ",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2ComponentType;",
         "doCalculateTypeVariant",
         "Lcom/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE_VARIANT;",
         "doInit",
         "",
         "initManufactureDateCalculation",
         "isIntuvia",
         "",
         "type",
         "isNyon",
         "isUpdatable",
         "Companion",
         "eds-domain-bes2"
   }
)
public final class Bes2DisplayInformationService extends Bes2ComponentInformationService<Bes2BuiAdapter> {
   @NotNull
   public static final Bes2DisplayInformationService.Companion Companion = new Bes2DisplayInformationService.Companion(null);
   @NotNull
   private final StateFlow<Bes2BuiPurionBatteryChargeState> purionBatteryChargeState;
   @NotNull
   private final StateFlow<Byte> nyonBatteryChargeValue;
   @NotNull
   private final MutableStateFlow<BikeUnits> _distanceUnit;
   @NotNull
   private final MutableStateFlow<Bes2BuiLanguage> _language;
   @NotNull
   private final MutableStateFlow<Instant> _dateTime;
   @NotNull
   private final MutableStateFlow<BikeTimeFormat> _timeDisplayMode;
   @NotNull
   private final StateFlow<Semver> frontendSoftwareVersion;
   @NotNull
   private final StateFlow<Semver> mapSoftwareVersion;
   @NotNull
   private final MutableStateFlow<Duration> _tripTime;
   @NotNull
   private final StateFlow<Double> tripDistance;
   @NotNull
   private final StateFlow<Double> maxSpeed;
   @NotNull
   private final MutableStateFlow<LocalDate> _manufacturingDate;
   @NotNull
   private static final Set<Bes2ComponentType> updatableComponentTypes;

   @Inject
   public Bes2DisplayInformationService(@NotNull Bes2BuiAdapter bui) {
      super(bui);
      Intrinsics.checkNotNullParameter(bui, "bui");
      this.purionBatteryChargeState = this.getAdapter().getPurionBatteryChargeState();
      this.nyonBatteryChargeValue = this.getAdapter().getNyonBatteryChargeValue();
      this._distanceUnit = AbstractService.Companion.state();
      this._language = AbstractService.Companion.state();
      this._dateTime = AbstractService.Companion.state();
      this._timeDisplayMode = AbstractService.Companion.state();
      this.frontendSoftwareVersion = this.getAdapter().getFrontendSoftwareVersion();
      this.mapSoftwareVersion = this.getAdapter().getMapSoftwareVersion();
      this._tripTime = AbstractService.Companion.state();
      this.tripDistance = this.getAdapter().getTripDistance();
      this.maxSpeed = this.getAdapter().getMaxSpeed();
      this._manufacturingDate = AbstractService.Companion.state(null);
   }

   @NotNull
   public final StateFlow<Bes2BuiPurionBatteryChargeState> getPurionBatteryChargeState() {
      return this.purionBatteryChargeState;
   }

   @NotNull
   public final StateFlow<Byte> getNyonBatteryChargeValue() {
      return this.nyonBatteryChargeValue;
   }

   @NotNull
   public final StateFlow<BikeUnits> getDistanceUnit() {
      return FlowKt.asStateFlow(this._distanceUnit);
   }

   @NotNull
   public final StateFlow<Bes2BuiLanguage> getLanguage() {
      return FlowKt.asStateFlow(this._language);
   }

   @NotNull
   public final StateFlow<Instant> getDateTime() {
      return FlowKt.asStateFlow(this._dateTime);
   }

   @NotNull
   public final StateFlow<BikeTimeFormat> getTimeDisplayMode() {
      return FlowKt.asStateFlow(this._timeDisplayMode);
   }

   @NotNull
   public final StateFlow<Semver> getFrontendSoftwareVersion() {
      return this.frontendSoftwareVersion;
   }

   @NotNull
   public final StateFlow<Semver> getMapSoftwareVersion() {
      return this.mapSoftwareVersion;
   }

   @NotNull
   public final StateFlow<Duration> getTripTime() {
      return FlowKt.asStateFlow(this._tripTime);
   }

   @NotNull
   public final StateFlow<Double> getTripDistance() {
      return this.tripDistance;
   }

   @NotNull
   public final StateFlow<Double> getMaxSpeed() {
      return this.maxSpeed;
   }

   @NotNull
   @Override
   public StateFlow<LocalDate> getManufacturingDate() {
      return FlowKt.asStateFlow(this._manufacturingDate);
   }

   @Override
   protected void doInit() {
      super.doInit();
      FlowKt.launchIn(
         FlowKt.onEach(
            FlowKt.flowCombine(
               this.getAdapter().getSerialNumber(), this.getAdapter().getComponentType(), new Bes2DisplayInformationService.doInit$1(this, null)
            ),
            new Bes2DisplayInformationService.doInit$2(this, null)
         ),
         this.getScope()
      );
      FlowKt.launchIn(
         FlowKt.onEach(
            FlowKt.combine(this.getAdapter().getDistanceUnit2xx(), this.getAdapter().getDistanceUnit3xx(), new Bes2DisplayInformationService.doInit$3(null)),
            new Bes2DisplayInformationService.doInit$4(this, null)
         ),
         this.getScope()
      );
      FlowKt.launchIn(
         FlowKt.onEach(
            FlowKt.combine(this.getAdapter().getLanguage2xx(), this.getAdapter().getLanguage3xx(), new Bes2DisplayInformationService.doInit$5(null)),
            new Bes2DisplayInformationService.doInit$6(this, null)
         ),
         this.getScope()
      );
      FlowKt.launchIn(FlowKt.onEach(this.getAdapter().getDateTime(), new Bes2DisplayInformationService.doInit$7(this, null)), this.getScope());
      FlowKt.launchIn(FlowKt.onEach(this.getAdapter().getTimeDisplayMode(), new Bes2DisplayInformationService.doInit$8(this, null)), this.getScope());
      Flow $this$map$iv = this.getAdapter().getTripTime();
      Flow $this$unsafeTransform$iv$iv = $this$map$iv;
      FlowKt.launchIn(
         FlowKt.onEach(
            new Bes2DisplayInformationService$doInit$$inlined$map$1($this$unsafeTransform$iv$iv, this), new Bes2DisplayInformationService.doInit$10(this, null)
         ),
         this.getScope()
      );
      this.initManufactureDateCalculation();
   }

   private final void initManufactureDateCalculation() {
      FlowKt.launchIn(
         FlowKt.onEach(
            FlowKt.combine(
               this.getAdapter().getComponentType(),
               this.get_serialNumber(),
               this.getAdapter().getManufacturingDate(),
               new Bes2DisplayInformationService.initManufactureDateCalculation$1(this, null)
            ),
            new Bes2DisplayInformationService.initManufactureDateCalculation$2(this, null)
         ),
         this.getScope()
      );
   }

   @NotNull
   @Override
   protected TYPE_VARIANT doCalculateTypeVariant(@Nullable Bes2ComponentType typ) {
      return switch (typ == null ? -1 : Bes2DisplayInformationService.WhenMappings.$EnumSwitchMapping$0[typ.ordinal()]) {
         case 1 -> TYPE_VARIANT.BES2_DISPLAY_BUI210_PURION;
         case 2 -> TYPE_VARIANT.BES2_DISPLAY_BUI215_PURION;
         case 3 -> TYPE_VARIANT.BES2_DISPLAY_BUI250_INTUVIA;
         case 4 -> TYPE_VARIANT.BES2_DISPLAY_BUI251_INTUVIA;
         case 5 -> TYPE_VARIANT.BES2_DISPLAY_BUI255_INTUVIA;
         case 6 -> TYPE_VARIANT.BES2_DISPLAY_BUI270_NYON;
         case 7 -> TYPE_VARIANT.BES2_DISPLAY_BUI275_NYON;
         case 8 -> TYPE_VARIANT.BES2_DISPLAY_BUI350_NYON;
         case 9 -> TYPE_VARIANT.BES2_DISPLAY_BUI330_KIOX;
         case 10 -> TYPE_VARIANT.BES2_DISPLAY_UNKNOWN;
         case 11 -> TYPE_VARIANT.BES2_DISPLAY_CUI100_COBI;
         case 12 -> TYPE_VARIANT.BES2_DISPLAY_UNKNOWN;
         default -> TYPE_VARIANT.BES2_DISPLAY_UNKNOWN;
      };
   }

   @Nullable
   @Override
   protected String doCalculateProductName(@Nullable Bes2ComponentType typ) {
      return switch (typ == null ? -1 : Bes2DisplayInformationService.WhenMappings.$EnumSwitchMapping$0[typ.ordinal()]) {
         case 1, 2 -> "Purion";
         case 3, 4, 5 -> "Intuvia";
         case 6, 7, 8 -> "Nyon";
         case 9 -> "Kiox";
         case 10 -> null;
         case 11 -> "SmartphoneHub";
         case 12 -> null;
         default -> null;
      };
   }

   private final boolean isIntuvia(Bes2ComponentType type) {
      return switch (Bes2DisplayInformationService.WhenMappings.$EnumSwitchMapping$0[type.ordinal()]) {
         case 3, 4, 5 -> true;
         default -> false;
      };
   }

   private final boolean isNyon(Bes2ComponentType type) {
      return switch (type == null ? -1 : Bes2DisplayInformationService.WhenMappings.$EnumSwitchMapping$0[type.ordinal()]) {
         case 6, 7 -> true;
         default -> false;
      };
   }

   private final LocalDate calculateNyonManufacturingDateFromSerialNumber(String serial) {
      try {
         String datePart = serial.substring(0, 1);
         Intrinsics.checkNotNullExpressionValue(datePart, "this as java.lang.String\u2026ing(startIndex, endIndex)");
         int year = Integer.parseInt(datePart);
         datePart = serial.substring(1, 3);
         Intrinsics.checkNotNullExpressionValue(datePart, "this as java.lang.String\u2026ing(startIndex, endIndex)");
         int month = Integer.parseInt(datePart);
         datePart = serial.substring(3, 5);
         Intrinsics.checkNotNullExpressionValue(datePart, "this as java.lang.String\u2026ing(startIndex, endIndex)");
         int day = Integer.parseInt(datePart);
         year += 2010;
         if (month > 32) {
            month -= 32;
         }

         if (month > 16) {
            month -= 16;
         }

         if (month > 30) {
            month -= 30;
            year += 10;
         }

         return LocalDate.of(year, month, day);
      } catch (NumberFormatException e) {
         AbstractService.Companion.getLOGGER().error("Error customizing BUI27x manufacturing date", e);
         return null;
      } catch (StringIndexOutOfBoundsException e) {
         AbstractService.Companion.getLOGGER().error("Error customizing BUI27x manufacturing date", e);
         return null;
      }
   }

   public final boolean isUpdatable() {
      return CollectionsKt.contains(updatableComponentTypes, this.getComponentType().getValue());
   }

   public static final Set access$getUpdatableComponentTypes$cp() {
      return updatableComponentTypes;
   }

   public static final boolean access$isIntuvia(Bes2DisplayInformationService $this, Bes2ComponentType type) {
      return $this.isIntuvia(type);
   }

   public static final boolean access$isNyon(Bes2DisplayInformationService $this, Bes2ComponentType type) {
      return $this.isNyon(type);
   }

   public static final MutableStateFlow access$get_distanceUnit$p(Bes2DisplayInformationService $this) {
      return $this._distanceUnit;
   }

   public static final MutableStateFlow access$get_language$p(Bes2DisplayInformationService $this) {
      return $this._language;
   }

   public static final MutableStateFlow access$get_dateTime$p(Bes2DisplayInformationService $this) {
      return $this._dateTime;
   }

   public static final MutableStateFlow access$get_timeDisplayMode$p(Bes2DisplayInformationService $this) {
      return $this._timeDisplayMode;
   }

   public static final MutableStateFlow access$get_tripTime$p(Bes2DisplayInformationService $this) {
      return $this._tripTime;
   }

   public static final LocalDate access$calculateNyonManufacturingDateFromSerialNumber(Bes2DisplayInformationService $this, String serial) {
      return $this.calculateNyonManufacturingDateFromSerialNumber(serial);
   }

   public static final MutableStateFlow access$get_manufacturingDate$p(Bes2DisplayInformationService $this) {
      return $this._manufacturingDate;
   }

   static {
      Bes2ComponentType[] componentTypes = new Bes2ComponentType[]{
         Bes2ComponentType.COMP_BUI210,
         Bes2ComponentType.COMP_BUI215,
         Bes2ComponentType.COMP_BUI250,
         Bes2ComponentType.COMP_BUI251,
         Bes2ComponentType.COMP_BUI255,
         Bes2ComponentType.COMP_BUI330
      };
      updatableComponentTypes = SetsKt.setOf(componentTypes);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2DisplayInformationService$Companion;",
            "",
            "()V",
            "updatableComponentTypes",
            "",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2ComponentType;",
            "getUpdatableComponentTypes",
            "()Ljava/util/Set;",
            "eds-domain-bes2"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final Set<Bes2ComponentType> getUpdatableComponentTypes() {
         return Bes2DisplayInformationService.access$getUpdatableComponentTypes$cp();
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }

   @DebugMetadata(
      f = "Bes2DisplayInformationService.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.bes2.Bes2DisplayInformationService$doInit$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0012\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u008a@",
      d2 = {"<anonymous>", "", "serialNumber", "", "componentType", "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2ComponentType;"}
   )
   static final class doInit$1 extends SuspendLambda implements Function3<byte[], Bes2ComponentType, Continuation<? super String>, Object> {
      int label;
      Object L$0;
      Object L$1;
      final Bes2DisplayInformationService this$0;

      doInit$1(Bes2DisplayInformationService $receiver, Continuation $completion) {
         super(3, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               byte[] serialNumber = (byte[])this.L$0;
               Bes2ComponentType componentType = (Bes2ComponentType)this.L$1;
               String serialNumberText;
               if (serialNumber == null) {
                  serialNumberText = (String)null;
               } else if (componentType == null || Bes2DisplayInformationService.access$isIntuvia(this.this$0, componentType)) {
                  String hexString = HexFormat.of().formatHex(serialNumber);
                  Intrinsics.checkNotNullExpressionValue(hexString, "of().formatHex(serialNumber)");
                  serialNumberText = hexString.toUpperCase(Locale.ROOT);
                  Intrinsics.checkNotNullExpressionValue(serialNumberText, "this as java.lang.String).toUpperCase(Locale.ROOT)");
                  serialNumberText = "0x" + StringsKt.dropLast(serialNumberText, 2);
               } else if (Bes2DisplayInformationService.access$isNyon(this.this$0, componentType)) {
                  serialNumberText = new String(serialNumber, Charsets.ISO_8859_1).substring(1);
                  Intrinsics.checkNotNullExpressionValue(serialNumberText, "this as java.lang.String).substring(startIndex)");
               } else {
                  serialNumberText = new String(serialNumber, Charsets.ISO_8859_1);
               }

               return serialNumberText;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @Nullable
      public final Object invoke(@Nullable byte[] p1, @Nullable Bes2ComponentType p2, @Nullable Continuation<? super String> p3) {
         Bes2DisplayInformationService.doInit$1 continuation = new Bes2DisplayInformationService.doInit$1(this.this$0, p3);
         continuation.L$0 = p1;
         continuation.L$1 = p2;
         return continuation.invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "Bes2DisplayInformationService.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.bes2.Bes2DisplayInformationService$doInit$10"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Lkotlin/time/Duration;"}
   )
   static final class doInit$10 extends SuspendLambda implements Function2<Duration, Continuation<? super Unit>, Object> {
      // REKONSTRUIERT aus Bytecode: synthetische Brücke invoke(Object…) -> invoke$dnQKTGw
      @Override
      public Object invoke(Duration p1, Continuation<? super Unit> p2) {
         return this.invoke$dnQKTGw(p1, p2);
      }

      int label;
      Object L$0;
      final Bes2DisplayInformationService this$0;

      doInit$10(Bes2DisplayInformationService $receiver, Continuation $completion) {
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
               Duration it = (Duration)this.L$0;
               Bes2DisplayInformationService.access$get_tripTime$p(this.this$0).setValue(it);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         Bes2DisplayInformationService.doInit$10 continuation = new Bes2DisplayInformationService.doInit$10(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke$dnQKTGw(@Nullable Duration p1, @Nullable Continuation<? super Unit> p2) {
         return ((Bes2DisplayInformationService.doInit$10)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "Bes2DisplayInformationService.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.bes2.Bes2DisplayInformationService$doInit$2"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", ""}
   )
   static final class doInit$2 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final Bes2DisplayInformationService this$0;

      doInit$2(Bes2DisplayInformationService $receiver, Continuation $completion) {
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
               String it = (String)this.L$0;
               this.this$0.get_serialNumber().setValue(it != null ? StringsKt.trim(it).toString() : null);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         Bes2DisplayInformationService.doInit$2 continuation = new Bes2DisplayInformationService.doInit$2(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable String p1, @Nullable Continuation<? super Unit> p2) {
         return ((Bes2DisplayInformationService.doInit$2)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "Bes2DisplayInformationService.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.bes2.Bes2DisplayInformationService$doInit$3"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001H\u008a@",
      d2 = {"<anonymous>", "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BuiDistanceUnit;", "u1", "u2"}
   )
   static final class doInit$3
      extends SuspendLambda
      implements Function3<Bes2BuiDistanceUnit, Bes2BuiDistanceUnit, Continuation<? super Bes2BuiDistanceUnit>, Object> {
      int label;
      Object L$0;
      Object L$1;

      doInit$3(Continuation $completion) {
         super(3, $completion);
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               Bes2BuiDistanceUnit u1 = (Bes2BuiDistanceUnit)this.L$0;
               Bes2BuiDistanceUnit u2 = (Bes2BuiDistanceUnit)this.L$1;
               Bes2BuiDistanceUnit distanceUnit = u1;
               if (u1 == null) {
                  distanceUnit = u2;
               }

               return distanceUnit;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @Nullable
      public final Object invoke(@Nullable Bes2BuiDistanceUnit p1, @Nullable Bes2BuiDistanceUnit p2, @Nullable Continuation<? super Bes2BuiDistanceUnit> p3) {
         Bes2DisplayInformationService.doInit$3 continuation = new Bes2DisplayInformationService.doInit$3(p3);
         continuation.L$0 = p1;
         continuation.L$1 = p2;
         return continuation.invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "Bes2DisplayInformationService.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.bes2.Bes2DisplayInformationService$doInit$4"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BuiDistanceUnit;"}
   )
   static final class doInit$4 extends SuspendLambda implements Function2<Bes2BuiDistanceUnit, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final Bes2DisplayInformationService this$0;

      doInit$4(Bes2DisplayInformationService $receiver, Continuation $completion) {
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
               Bes2BuiDistanceUnit it = (Bes2BuiDistanceUnit)this.L$0;

               Bes2DisplayInformationService.access$get_distanceUnit$p(this.this$0)
                  .setValue(switch (it == null ? -1 : Bes2DisplayInformationService.doInit$4.WhenMappings.$EnumSwitchMapping$0[it.ordinal()]) {
                     case -1 -> null;
                     default -> throw new NoWhenBranchMatchedException();
                     case 1 -> BikeUnits.METRIC;
                     case 2 -> BikeUnits.IMPERIAL;
                     case 3 -> BikeUnits.UNRECOGNIZED;
                  });
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         Bes2DisplayInformationService.doInit$4 continuation = new Bes2DisplayInformationService.doInit$4(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable Bes2BuiDistanceUnit p1, @Nullable Continuation<? super Unit> p2) {
         return ((Bes2DisplayInformationService.doInit$4)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      // $FF: synthetic class
      // REKONSTRUIERT aus Bytecode: Kotlin-WhenMappings
      public static final class WhenMappings {
         public static final int[] $EnumSwitchMapping$0;

         static {
            int[] mapping = new int[com.bosch.ebike.diagnostic.service.bes2.data.Bes2BuiDistanceUnit.values().length];
            mapping[com.bosch.ebike.diagnostic.service.bes2.data.Bes2BuiDistanceUnit.KILOMETRE.ordinal()] = 1;
            mapping[com.bosch.ebike.diagnostic.service.bes2.data.Bes2BuiDistanceUnit.MILES.ordinal()] = 2;
            mapping[com.bosch.ebike.diagnostic.service.bes2.data.Bes2BuiDistanceUnit.UNSPECIFIED.ordinal()] = 3;
            $EnumSwitchMapping$0 = mapping;
         }
      }
   }

   @DebugMetadata(
      f = "Bes2DisplayInformationService.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.bes2.Bes2DisplayInformationService$doInit$5"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001H\u008a@",
      d2 = {"<anonymous>", "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BuiLanguage;", "l1", "l2"}
   )
   static final class doInit$5 extends SuspendLambda implements Function3<Bes2BuiLanguage, Bes2BuiLanguage, Continuation<? super Bes2BuiLanguage>, Object> {
      int label;
      Object L$0;
      Object L$1;

      doInit$5(Continuation $completion) {
         super(3, $completion);
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               Bes2BuiLanguage l1 = (Bes2BuiLanguage)this.L$0;
               Bes2BuiLanguage l2 = (Bes2BuiLanguage)this.L$1;
               Bes2BuiLanguage language = l1;
               if (l1 == null) {
                  language = l2;
               }

               return language;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @Nullable
      public final Object invoke(@Nullable Bes2BuiLanguage p1, @Nullable Bes2BuiLanguage p2, @Nullable Continuation<? super Bes2BuiLanguage> p3) {
         Bes2DisplayInformationService.doInit$5 continuation = new Bes2DisplayInformationService.doInit$5(p3);
         continuation.L$0 = p1;
         continuation.L$1 = p2;
         return continuation.invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "Bes2DisplayInformationService.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.bes2.Bes2DisplayInformationService$doInit$6"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BuiLanguage;"}
   )
   static final class doInit$6 extends SuspendLambda implements Function2<Bes2BuiLanguage, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final Bes2DisplayInformationService this$0;

      doInit$6(Bes2DisplayInformationService $receiver, Continuation $completion) {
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
               Bes2BuiLanguage it = (Bes2BuiLanguage)this.L$0;
               Bes2DisplayInformationService.access$get_language$p(this.this$0).setValue(it);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         Bes2DisplayInformationService.doInit$6 continuation = new Bes2DisplayInformationService.doInit$6(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable Bes2BuiLanguage p1, @Nullable Continuation<? super Unit> p2) {
         return ((Bes2DisplayInformationService.doInit$6)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "Bes2DisplayInformationService.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.bes2.Bes2DisplayInformationService$doInit$7"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BuiDateTime;"}
   )
   static final class doInit$7 extends SuspendLambda implements Function2<Bes2BuiDateTime, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final Bes2DisplayInformationService this$0;

      doInit$7(Bes2DisplayInformationService $receiver, Continuation $completion) {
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
               Bes2BuiDateTime it = (Bes2BuiDateTime)this.L$0;
               MutableStateFlow dateTimeFlow = Bes2DisplayInformationService.access$get_dateTime$p(this.this$0);
               Instant dateTime;
               if (it != null) {
                  Bes2BuiDateTime itx = it;
                  MutableStateFlow dateTimeFlowCopy = dateTimeFlow;
                  dateTime = LocalDateTime.of(itx.getDate(), itx.getTime()).atZone(ZoneId.systemDefault()).toInstant();
                  dateTimeFlow = dateTimeFlowCopy;
               } else {
                  dateTime = null;
               }

               dateTimeFlow.setValue(dateTime);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         Bes2DisplayInformationService.doInit$7 continuation = new Bes2DisplayInformationService.doInit$7(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable Bes2BuiDateTime p1, @Nullable Continuation<? super Unit> p2) {
         return ((Bes2DisplayInformationService.doInit$7)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "Bes2DisplayInformationService.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.bes2.Bes2DisplayInformationService$doInit$8"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BuiTimeDisplayMode;"}
   )
   static final class doInit$8 extends SuspendLambda implements Function2<Bes2BuiTimeDisplayMode, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final Bes2DisplayInformationService this$0;

      doInit$8(Bes2DisplayInformationService $receiver, Continuation $completion) {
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
               Bes2BuiTimeDisplayMode it = (Bes2BuiTimeDisplayMode)this.L$0;

               Bes2DisplayInformationService.access$get_timeDisplayMode$p(this.this$0)
                  .setValue(switch (it == null ? -1 : Bes2DisplayInformationService.doInit$8.WhenMappings.$EnumSwitchMapping$0[it.ordinal()]) {
                     case -1 -> null;
                     default -> throw new NoWhenBranchMatchedException();
                     case 1 -> BikeTimeFormat.UNRECOGNIZED;
                     case 2 -> BikeTimeFormat.HOUR12;
                     case 3 -> BikeTimeFormat.HOUR24;
                  });
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         Bes2DisplayInformationService.doInit$8 continuation = new Bes2DisplayInformationService.doInit$8(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable Bes2BuiTimeDisplayMode p1, @Nullable Continuation<? super Unit> p2) {
         return ((Bes2DisplayInformationService.doInit$8)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      // $FF: synthetic class
      // REKONSTRUIERT aus Bytecode: Kotlin-WhenMappings
      public static final class WhenMappings {
         public static final int[] $EnumSwitchMapping$0;

         static {
            int[] mapping = new int[com.bosch.ebike.diagnostic.service.bes2.data.Bes2BuiTimeDisplayMode.values().length];
            mapping[com.bosch.ebike.diagnostic.service.bes2.data.Bes2BuiTimeDisplayMode.UNSPECIFIED.ordinal()] = 1;
            mapping[com.bosch.ebike.diagnostic.service.bes2.data.Bes2BuiTimeDisplayMode.H12.ordinal()] = 2;
            mapping[com.bosch.ebike.diagnostic.service.bes2.data.Bes2BuiTimeDisplayMode.H24.ordinal()] = 3;
            $EnumSwitchMapping$0 = mapping;
         }
      }
   }

   @DebugMetadata(
      f = "Bes2DisplayInformationService.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.bes2.Bes2DisplayInformationService$initManufactureDateCalculation$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001H\u008a@",
      d2 = {"<anonymous>", "Ljava/time/LocalDate;", "type", "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2ComponentType;", "serial", "", "date"}
   )
   static final class initManufactureDateCalculation$1
      extends SuspendLambda
      implements Function4<Bes2ComponentType, String, LocalDate, Continuation<? super LocalDate>, Object> {
      int label;
      Object L$0;
      Object L$1;
      Object L$2;
      final Bes2DisplayInformationService this$0;

      initManufactureDateCalculation$1(Bes2DisplayInformationService $receiver, Continuation $completion) {
         super(4, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               Bes2ComponentType type = (Bes2ComponentType)this.L$0;
               String serial = (String)this.L$1;
               LocalDate date = (LocalDate)this.L$2;
               return Bes2DisplayInformationService.access$isNyon(this.this$0, type)
                  ? (
                     serial != null
                        ? Bes2DisplayInformationService.access$calculateNyonManufacturingDateFromSerialNumber(this.this$0, serial)
                        : (LocalDate)null
                  )
                  : date;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @Nullable
      public final Object invoke(@Nullable Bes2ComponentType p1, @Nullable String p2, @Nullable LocalDate p3, @Nullable Continuation<? super LocalDate> p4) {
         Bes2DisplayInformationService.initManufactureDateCalculation$1 continuation = new Bes2DisplayInformationService.initManufactureDateCalculation$1(
            this.this$0, p4
         );
         continuation.L$0 = p1;
         continuation.L$1 = p2;
         continuation.L$2 = p3;
         return continuation.invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "Bes2DisplayInformationService.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.bes2.Bes2DisplayInformationService$initManufactureDateCalculation$2"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Ljava/time/LocalDate;"}
   )
   static final class initManufactureDateCalculation$2 extends SuspendLambda implements Function2<LocalDate, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final Bes2DisplayInformationService this$0;

      initManufactureDateCalculation$2(Bes2DisplayInformationService $receiver, Continuation $completion) {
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
               LocalDate it = (LocalDate)this.L$0;
               Bes2DisplayInformationService.access$get_manufacturingDate$p(this.this$0).setValue(it);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         Bes2DisplayInformationService.initManufactureDateCalculation$2 continuation = new Bes2DisplayInformationService.initManufactureDateCalculation$2(
            this.this$0, $completion
         );
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable LocalDate p1, @Nullable Continuation<? super Unit> p2) {
         return ((Bes2DisplayInformationService.initManufactureDateCalculation$2)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   // $FF: synthetic class
   // REKONSTRUIERT aus Bytecode: Kotlin-WhenMappings
   public static final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] mapping = new int[com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType.values().length];
         mapping[com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType.COMP_BUI210.ordinal()] = 1;
         mapping[com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType.COMP_BUI215.ordinal()] = 2;
         mapping[com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType.COMP_BUI250.ordinal()] = 3;
         mapping[com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType.COMP_BUI251.ordinal()] = 4;
         mapping[com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType.COMP_BUI255.ordinal()] = 5;
         mapping[com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType.COMP_BUI270.ordinal()] = 6;
         mapping[com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType.COMP_BUI275.ordinal()] = 7;
         mapping[com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType.COMP_BUI350.ordinal()] = 8;
         mapping[com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType.COMP_BUI330.ordinal()] = 9;
         mapping[com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType.COMP_CUI050.ordinal()] = 10;
         mapping[com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType.COMP_CUI100.ordinal()] = 11;
         mapping[com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType.COMP_CUI150.ordinal()] = 12;
         $EnumSwitchMapping$0 = mapping;
      }
   }
}
