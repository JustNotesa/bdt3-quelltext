package com.bosch.ebike.diagnostic.service.bes2;

import com.bosch.ebike.diagnostic.common.common.data.EConnectedState;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType;
import com.google.inject.assistedinject.Assisted;
import com.vdurmont.semver4j.Semver;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.ResultKt;
import kotlin.UInt;
import kotlin.UShort;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import org.apache.commons.codec.binary.Hex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u0000 =2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002=>B\u0011\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0002\u0010\u0004J)\u00100\u001a\u0004\u0018\u00010\f2\b\u00101\u001a\u0004\u0018\u0001022\b\u00103\u001a\u0004\u0018\u000104H\u0002\u00f8\u0001\u0001\u00f8\u0001\u0000\u00a2\u0006\u0002\b5J\u0012\u00106\u001a\u0002072\b\u00101\u001a\u0004\u0018\u000102H\u0002J\u0014\u00108\u001a\u0004\u0018\u00010\f2\b\u00101\u001a\u0004\u0018\u000102H\u0014J\u0012\u00109\u001a\u0002072\b\u00101\u001a\u0004\u0018\u000102H\u0014J\b\u0010:\u001a\u00020;H\u0014J\b\u0010<\u001a\u00020;H\u0016R\u0016\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0019\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0011\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00068F\u00a2\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u00118F\u00a2\u0006\u0006\u001a\u0004\b\u001a\u0010\u0014R\u0019\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0011\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0019\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0011\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0014R\u0019\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00118F\u00a2\u0006\u0006\u001a\u0004\b \u0010\u0014R\u0019\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00118F\u00a2\u0006\u0006\u001a\u0004\b\"\u0010\u0014R\u0019\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0011\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0014R\u0019\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00118F\u00a2\u0006\u0006\u001a\u0004\b&\u0010\u0014R\u001c\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010(0\u0011\u00f8\u0001\u0000\u00a2\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0014R\u001c\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00068VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b+\u0010\u0017R\u0019\u0010,\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00118F\u00a2\u0006\u0006\u001a\u0004\b-\u0010\u0014R\u0019\u0010.\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u00118F\u00a2\u0006\u0006\u001a\u0004\b/\u0010\u0014\u0082\u0002\u000b\n\u0002\b\u0019\n\u0005\b\u00a1\u001e0\u0001\u00a8\u0006?",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BatteryInformationService;",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2ComponentInformationService;",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BbpAdapter;",
         "bbp",
         "(Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BbpAdapter;)V",
         "_chargeCycleCountTotal",
         "Lkotlinx/coroutines/flow/MutableStateFlow;",
         "",
         "_maxPackTemperatureCelsius",
         "_minPackTemperatureCelsius",
         "_packTemperatureCelsius",
         "_partNumber",
         "",
         "_providedChargeTotal",
         "_stateOfCharge",
         "",
         "batteryCode",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "",
         "getBatteryCode",
         "()Lkotlinx/coroutines/flow/StateFlow;",
         "chargeCycleCountTotal",
         "getChargeCycleCountTotal",
         "()Lkotlinx/coroutines/flow/MutableStateFlow;",
         "deactivated",
         "",
         "getDeactivated",
         "internalBatteryVoltage",
         "getInternalBatteryVoltage",
         "maxChargeCurrentMarketingValue",
         "getMaxChargeCurrentMarketingValue",
         "maxPackTemperatureCelsius",
         "getMaxPackTemperatureCelsius",
         "minPackTemperatureCelsius",
         "getMinPackTemperatureCelsius",
         "minimumCellVoltage",
         "getMinimumCellVoltage",
         "packTemperatureCelsius",
         "getPackTemperatureCelsius",
         "packThermalProtectionDuration",
         "Lkotlin/UInt;",
         "getPackThermalProtectionDuration",
         "partNumber",
         "getPartNumber",
         "providedChargeTotal",
         "getProvidedChargeTotal",
         "stateOfCharge",
         "getStateOfCharge",
         "calculateProductName",
         "typ",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2ComponentType;",
         "energy",
         "Lkotlin/UShort;",
         "calculateProductName-X7ZSXPM",
         "calculateTypeVariant",
         "Lcom/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE_VARIANT;",
         "doCalculateProductName",
         "doCalculateTypeVariant",
         "doInit",
         "",
         "initTypeVariantAndProductNameCalculation",
         "Companion",
         "Provider",
         "eds-domain-bes2"
   }
)
public final class Bes2BatteryInformationService extends Bes2ComponentInformationService<Bes2BbpAdapter> {
   @NotNull
   public static final Bes2BatteryInformationService.Companion Companion = new Bes2BatteryInformationService.Companion(null);
   @NotNull
   private final MutableStateFlow<String> _partNumber;
   @NotNull
   private final MutableStateFlow<Double> _providedChargeTotal;
   @NotNull
   private final MutableStateFlow<Double> _chargeCycleCountTotal;
   @NotNull
   private final MutableStateFlow<Double> _maxPackTemperatureCelsius;
   @NotNull
   private final MutableStateFlow<Double> _minPackTemperatureCelsius;
   @NotNull
   private final StateFlow<UInt> packThermalProtectionDuration;
   @NotNull
   private final StateFlow<byte[]> batteryCode;
   @NotNull
   private final StateFlow<Double> internalBatteryVoltage;
   @NotNull
   private final StateFlow<Double> minimumCellVoltage;
   @NotNull
   private final MutableStateFlow<Double> _packTemperatureCelsius;
   @NotNull
   private final MutableStateFlow<Byte> _stateOfCharge;
   @NotNull
   private final StateFlow<Double> maxChargeCurrentMarketingValue;
   @NotNull
   private static final Semver chargeTotalV2SwVersionThreshold = new Semver("1.7.9.0");
   @NotNull
   private static final Semver stateOfChargeExternalSwVersionThreshold = new Semver("1.8.0.0");
   private static final double CELSIUS_TO_KELVIN_OFFSET = 273.15;

   @Inject
   public Bes2BatteryInformationService(@Assisted @NotNull Bes2BbpAdapter bbp) {
      super(bbp);
      Intrinsics.checkNotNullParameter(bbp, "bbp");
      this._partNumber = AbstractService.Companion.state();
      this._providedChargeTotal = AbstractService.Companion.state();
      this._chargeCycleCountTotal = AbstractService.Companion.state();
      this._maxPackTemperatureCelsius = AbstractService.Companion.state();
      this._minPackTemperatureCelsius = AbstractService.Companion.state();
      this.packThermalProtectionDuration = this.getAdapter().getPackThermalProtectionDuration();
      this.batteryCode = this.getAdapter().getBatteryCode();
      this.internalBatteryVoltage = this.getAdapter().getInternalBatteryVoltage();
      this.minimumCellVoltage = this.getAdapter().getMinCellVoltagePowerCycle();
      this._packTemperatureCelsius = AbstractService.Companion.state();
      this._stateOfCharge = AbstractService.Companion.state();
      this.maxChargeCurrentMarketingValue = this.getAdapter().getMaxChargeCurrentMarketingValue();
   }

   @NotNull
   public MutableStateFlow<String> getPartNumber() {
      return this._partNumber;
   }

   @NotNull
   public final StateFlow<Double> getProvidedChargeTotal() {
      return FlowKt.asStateFlow(this._providedChargeTotal);
   }

   @NotNull
   public final MutableStateFlow<Double> getChargeCycleCountTotal() {
      return this._chargeCycleCountTotal;
   }

   @NotNull
   public final StateFlow<Double> getMaxPackTemperatureCelsius() {
      return FlowKt.asStateFlow(this._maxPackTemperatureCelsius);
   }

   @NotNull
   public final StateFlow<Double> getMinPackTemperatureCelsius() {
      return FlowKt.asStateFlow(this._minPackTemperatureCelsius);
   }

   @NotNull
   public final StateFlow<UInt> getPackThermalProtectionDuration() {
      return this.packThermalProtectionDuration;
   }

   @NotNull
   public final StateFlow<byte[]> getBatteryCode() {
      return this.batteryCode;
   }

   @NotNull
   public final StateFlow<Double> getInternalBatteryVoltage() {
      return this.internalBatteryVoltage;
   }

   @NotNull
   public final StateFlow<Double> getMinimumCellVoltage() {
      return this.minimumCellVoltage;
   }

   @NotNull
   public final StateFlow<Double> getPackTemperatureCelsius() {
      return FlowKt.asStateFlow(this._packTemperatureCelsius);
   }

   @NotNull
   public final StateFlow<Byte> getStateOfCharge() {
      return FlowKt.asStateFlow(this._stateOfCharge);
   }

   @NotNull
   public final StateFlow<Boolean> getDeactivated() {
      return this.getAdapter().getBatteryDeactivation();
   }

   @NotNull
   public final StateFlow<Double> getMaxChargeCurrentMarketingValue() {
      return this.maxChargeCurrentMarketingValue;
   }

   @Override
   protected void doInit() {
      super.doInit();
      this.ifConnectedMap(
         this.getAdapter().getPartNumber12Digits(), this.getAdapter().getPartNumber(), this._partNumber, Bes2BatteryInformationService.doInit$1.INSTANCE
      );
      this.ifConnectedMap(
         this.getAdapter().getSerialNumberLabel(),
         this.getAdapter().getSerialNumber(),
         this.get_serialNumber(),
         Bes2BatteryInformationService.doInit$2.INSTANCE
      );
      Flow $this$flatMapLatest$iv = this.getAdapter().getSoftwareVersion();
      FlowKt.launchIn(
         FlowKt.onEach(
            FlowKt.transformLatest($this$flatMapLatest$iv, new Bes2BatteryInformationService$doInit$$inlined$flatMapLatest$1(null, this)),
            new Bes2BatteryInformationService.doInit$4(this, null)
         ),
         this.getScope()
      );
      $this$flatMapLatest$iv = this.getAdapter().getSoftwareVersion();
      FlowKt.launchIn(
         FlowKt.onEach(
            FlowKt.transformLatest($this$flatMapLatest$iv, new Bes2BatteryInformationService$doInit$$inlined$flatMapLatest$2(null, this)),
            new Bes2BatteryInformationService.doInit$6(this, null)
         ),
         this.getScope()
      );
      this.ifConnectedMapNotNull(
         this.getAdapter().getChargeCycleCountOff(),
         this.getAdapter().getChargeCycleCountOn(),
         this._chargeCycleCountTotal,
         Bes2BatteryInformationService.doInit$7.INSTANCE
      );
      this.ifConnectedMapNotNull(this.getAdapter().getPackTemperatureKelvin(), this._packTemperatureCelsius, Bes2BatteryInformationService.doInit$8.INSTANCE);
      this.ifConnectedMapNotNull(
         this.getAdapter().getMinPackTemperatureKelvin(), this._minPackTemperatureCelsius, Bes2BatteryInformationService.doInit$9.INSTANCE
      );
      this.ifConnectedMapNotNull(
         this.getAdapter().getMaxPackTemperatureKelvin(), this._maxPackTemperatureCelsius, Bes2BatteryInformationService.doInit$10.INSTANCE
      );
   }

   @Override
   public void initTypeVariantAndProductNameCalculation() {
      FlowKt.launchIn(
         FlowKt.onEach(
            FlowKt.combine(
               this.getAdapter().getComponentType(),
               this.getConnectedState(),
               this.getAdapter().getNominalMarketingEnergyValue(),
               new Bes2BatteryInformationService.initTypeVariantAndProductNameCalculation$1(this, null)
            ),
            new Bes2BatteryInformationService.initTypeVariantAndProductNameCalculation$2(this, null)
         ),
         this.getScope()
      );
      FlowKt.launchIn(
         FlowKt.onEach(
            FlowKt.flowCombine(
               this.getAdapter().getComponentType(),
               this.getConnectedState(),
               new Bes2BatteryInformationService.initTypeVariantAndProductNameCalculation$3(this, null)
            ),
            new Bes2BatteryInformationService.initTypeVariantAndProductNameCalculation$4(this, null)
         ),
         this.getScope()
      );
   }

   private final String calculateProductName$X7ZSXPM(Bes2ComponentType typ, UShort energy) {
      String energyDisplayValue = energy != null ? " " + energy : "";

      return switch (typ == null ? -1 : Bes2BatteryInformationService.WhenMappings.$EnumSwitchMapping$0[typ.ordinal()]) {
         case 1 -> "PowerPack Frame" + energyDisplayValue;
         case 2 -> "PowerPack Rack" + energyDisplayValue;
         case 3 -> "PowerTube" + energyDisplayValue;
         case 4 -> "PowerTube" + energyDisplayValue;
         case 5 -> "PowerTube" + energyDisplayValue;
         case 6 -> "PowerTube" + energyDisplayValue;
         default -> null;
      };
   }

   private final TYPE_VARIANT calculateTypeVariant(Bes2ComponentType typ) {
      return switch (typ == null ? -1 : Bes2BatteryInformationService.WhenMappings.$EnumSwitchMapping$0[typ.ordinal()]) {
         case 1 -> TYPE_VARIANT.BES2_BATTERY_FRAME_400_PERFORMANCE_LINE;
         case 2 -> TYPE_VARIANT.BES2_BATTERY_RACK_400_PERFORMANCE_LINE;
         case 3 -> TYPE_VARIANT.BES2_BATTERY_POWER_TUBE_500_HORIZONTAL;
         case 4 -> TYPE_VARIANT.BES2_BATTERY_POWER_TUBE_500_VERTICAL;
         case 5 -> TYPE_VARIANT.BES2_BATTERY_POWER_TUBE_600_HORIZONTAL;
         case 6 -> TYPE_VARIANT.BES2_BATTERY_POWER_TUBE_600_VERTICAL;
         case 7 -> TYPE_VARIANT.BES2_BATTERY_UNKNOWN;
         case 8 -> TYPE_VARIANT.BES2_BATTERY_UNKNOWN;
         default -> TYPE_VARIANT.BES2_BATTERY_UNKNOWN;
      };
   }

   @Nullable
   @Override
   protected String doCalculateProductName(@Nullable Bes2ComponentType typ) {
      throw new NotImplementedError("Method used but not implemented");
   }

   @NotNull
   @Override
   protected TYPE_VARIANT doCalculateTypeVariant(@Nullable Bes2ComponentType typ) {
      throw new NotImplementedError("Method used but not implemented");
   }

   public static final Semver access$getChargeTotalV2SwVersionThreshold$cp() {
      return chargeTotalV2SwVersionThreshold;
   }

   public static final Semver access$getStateOfChargeExternalSwVersionThreshold$cp() {
      return stateOfChargeExternalSwVersionThreshold;
   }

   public static final MutableStateFlow access$get_providedChargeTotal$p(Bes2BatteryInformationService $this) {
      return $this._providedChargeTotal;
   }

   public static final MutableStateFlow access$get_stateOfCharge$p(Bes2BatteryInformationService $this) {
      return $this._stateOfCharge;
   }

   public static final String access$calculateProductName$X7ZSXPM(Bes2BatteryInformationService $this, Bes2ComponentType typ, UShort energy) {
      return $this.calculateProductName$X7ZSXPM(typ, energy);
   }

   public static final TYPE_VARIANT access$calculateTypeVariant(Bes2BatteryInformationService $this, Bes2ComponentType typ) {
      return $this.calculateTypeVariant(typ);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b\u00a8\u0006\u000b",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BatteryInformationService$Companion;",
            "",
            "()V",
            "CELSIUS_TO_KELVIN_OFFSET",
            "",
            "chargeTotalV2SwVersionThreshold",
            "Lcom/vdurmont/semver4j/Semver;",
            "getChargeTotalV2SwVersionThreshold",
            "()Lcom/vdurmont/semver4j/Semver;",
            "stateOfChargeExternalSwVersionThreshold",
            "getStateOfChargeExternalSwVersionThreshold",
            "eds-domain-bes2"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final Semver getChargeTotalV2SwVersionThreshold() {
         return Bes2BatteryInformationService.access$getChargeTotalV2SwVersionThreshold$cp();
      }

      @NotNull
      public final Semver getStateOfChargeExternalSwVersionThreshold() {
         return Bes2BatteryInformationService.access$getStateOfChargeExternalSwVersionThreshold$cp();
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&\u00a8\u0006\u0006",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BatteryInformationService$Provider;",
            "",
            "get",
            "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BatteryInformationService;",
            "bbp",
            "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BbpAdapter;",
            "eds-domain-bes2"
      }
   )
   public interface Provider {
      @NotNull
      Bes2BatteryInformationService get(@NotNull Bes2BbpAdapter bbp);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0000\u001a\u0004\u0018\u00010\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001H\n\u00a2\u0006\u0002\b\u0004",
      d2 = {"<anonymous>", "", "pn1", "pn2", "invoke"}
   )
   static final class doInit$1 extends Lambda<String> implements Function2<String, String, String> {
      public static final Bes2BatteryInformationService.doInit$1 INSTANCE = new Bes2BatteryInformationService.doInit$1();

      doInit$1() {
         super(2);
      }

      @Nullable
      public final String invoke(@Nullable String pn1, @Nullable String pn2) {
         String partNumber = pn1;
         if (pn1 == null) {
            partNumber = pn2;
         }

         return partNumber;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004",
      d2 = {"<anonymous>", "", "it", "invoke", "(D)Ljava/lang/Double;"}
   )
   static final class doInit$10 extends Lambda<Double> implements Function1<Double, Double> {
      // REKONSTRUIERT aus Bytecode: synthetische Brücke invoke(Object…) -> invoke
      @Override
      public Double invoke(Double p1) {
         return this.invoke(p1.doubleValue());
      }

      public static final Bes2BatteryInformationService.doInit$10 INSTANCE = new Bes2BatteryInformationService.doInit$10();

      doInit$10() {
         super(1);
      }

      @NotNull
      public final Double invoke(double it) {
         return it - 273.15;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\n\u00a2\u0006\u0002\b\u0005",
      d2 = {"<anonymous>", "", "sn1", "sn2", "", "invoke"}
   )
   static final class doInit$2 extends Lambda<String> implements Function2<String, byte[], String> {
      public static final Bes2BatteryInformationService.doInit$2 INSTANCE = new Bes2BatteryInformationService.doInit$2();

      doInit$2() {
         super(2);
      }

      @Nullable
      public final String invoke(@Nullable String sn1, @Nullable byte[] sn2) {
         if (sn1 != null) {
            String trimmedSerialNumber = StringsKt.trim(sn1).toString();
            if (trimmedSerialNumber != null) {
               return trimmedSerialNumber;
            }
         }

         String serialNumber;
         if (sn2 != null) {
            byte[] it = sn2;
            Bes2SerialNumberParser serialNumberParser = Bes2SerialNumberParser.INSTANCE;
            String hexString = Hex.encodeHexString(it);
            Intrinsics.checkNotNullExpressionValue(hexString, "encodeHexString(it)");
            serialNumber = serialNumberParser.getSerialnumberBmsVictor(hexString);
         } else {
            serialNumber = null;
         }

         return serialNumber;
      }
   }

   @DebugMetadata(
      f = "Bes2BatteryInformationService.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.bes2.Bes2BatteryInformationService$doInit$4"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0006\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", ""}
   )
   static final class doInit$4 extends SuspendLambda implements Function2<Double, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final Bes2BatteryInformationService this$0;

      doInit$4(Bes2BatteryInformationService $receiver, Continuation $completion) {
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
               Double it = (Double)this.L$0;
               Bes2BatteryInformationService.access$get_providedChargeTotal$p(this.this$0).setValue(it);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         Bes2BatteryInformationService.doInit$4 continuation = new Bes2BatteryInformationService.doInit$4(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable Double p1, @Nullable Continuation<? super Unit> p2) {
         return ((Bes2BatteryInformationService.doInit$4)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "Bes2BatteryInformationService.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.bes2.Bes2BatteryInformationService$doInit$6"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0005\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", ""}
   )
   static final class doInit$6 extends SuspendLambda implements Function2<Byte, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final Bes2BatteryInformationService this$0;

      doInit$6(Bes2BatteryInformationService $receiver, Continuation $completion) {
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
               Byte it = (Byte)this.L$0;
               Bes2BatteryInformationService.access$get_stateOfCharge$p(this.this$0).setValue(it);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         Bes2BatteryInformationService.doInit$6 continuation = new Bes2BatteryInformationService.doInit$6(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable Byte p1, @Nullable Continuation<? super Unit> p2) {
         return ((Bes2BatteryInformationService.doInit$6)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005",
      d2 = {"<anonymous>", "", "c1", "c2", "invoke", "(DD)Ljava/lang/Double;"}
   )
   static final class doInit$7 extends Lambda<Double> implements Function2<Double, Double, Double> {
      // REKONSTRUIERT aus Bytecode: synthetische Brücke invoke(Object…) -> invoke
      @Override
      public Double invoke(Double p1, Double p2) {
         return this.invoke(p1.doubleValue(), p2.doubleValue());
      }

      public static final Bes2BatteryInformationService.doInit$7 INSTANCE = new Bes2BatteryInformationService.doInit$7();

      doInit$7() {
         super(2);
      }

      @NotNull
      public final Double invoke(double c1, double c2) {
         return c1 + c2;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004",
      d2 = {"<anonymous>", "", "it", "invoke", "(D)Ljava/lang/Double;"}
   )
   static final class doInit$8 extends Lambda<Double> implements Function1<Double, Double> {
      // REKONSTRUIERT aus Bytecode: synthetische Brücke invoke(Object…) -> invoke
      @Override
      public Double invoke(Double p1) {
         return this.invoke(p1.doubleValue());
      }

      public static final Bes2BatteryInformationService.doInit$8 INSTANCE = new Bes2BatteryInformationService.doInit$8();

      doInit$8() {
         super(1);
      }

      @NotNull
      public final Double invoke(double it) {
         return it - 273.15;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004",
      d2 = {"<anonymous>", "", "it", "invoke", "(D)Ljava/lang/Double;"}
   )
   static final class doInit$9 extends Lambda<Double> implements Function1<Double, Double> {
      // REKONSTRUIERT aus Bytecode: synthetische Brücke invoke(Object…) -> invoke
      @Override
      public Double invoke(Double p1) {
         return this.invoke(p1.doubleValue());
      }

      public static final Bes2BatteryInformationService.doInit$9 INSTANCE = new Bes2BatteryInformationService.doInit$9();

      doInit$9() {
         super(1);
      }

      @NotNull
      public final Double invoke(double it) {
         return it - 273.15;
      }
   }

   @DebugMetadata(
      f = "Bes2BatteryInformationService.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.bes2.Bes2BatteryInformationService$initTypeVariantAndProductNameCalculation$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0018\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u008a@",
      d2 = {
            "<anonymous>",
            "",
            "componentType",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2ComponentType;",
            "con",
            "Lcom/bosch/ebike/diagnostic/common/common/data/EConnectedState;",
            "energy",
            "Lkotlin/UShort;"
      }
   )
   static final class initTypeVariantAndProductNameCalculation$1
      extends SuspendLambda
      implements Function4<Bes2ComponentType, EConnectedState, UShort, Continuation<? super String>, Object> {
      // REKONSTRUIERT aus Bytecode: synthetische Brücke invoke(Object…) -> invoke$4XFHN7s
      @Override
      public Object invoke(Bes2ComponentType p1, EConnectedState p2, UShort p3, Continuation<? super String> p4) {
         return this.invoke$4XFHN7s(p1, p2, p3, p4);
      }

      int label;
      Object L$0;
      Object L$1;
      Object L$2;
      final Bes2BatteryInformationService this$0;

      initTypeVariantAndProductNameCalculation$1(Bes2BatteryInformationService $receiver, Continuation $completion) {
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
               Bes2ComponentType componentType = (Bes2ComponentType)this.L$0;
               EConnectedState con = (EConnectedState)this.L$1;
               UShort energy = (UShort)this.L$2;
               return !EConnectedState.Companion.isConnected(con)
                  ? (String)null
                  : Bes2BatteryInformationService.access$calculateProductName$X7ZSXPM(this.this$0, componentType, energy);
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @Nullable
      public final Object invoke$4XFHN7s(
         @Nullable Bes2ComponentType p1, @NotNull EConnectedState p2, @Nullable UShort p3, @Nullable Continuation<? super String> p4
      ) {
         Bes2BatteryInformationService.initTypeVariantAndProductNameCalculation$1 continuation = new Bes2BatteryInformationService.initTypeVariantAndProductNameCalculation$1(
            this.this$0, p4
         );
         continuation.L$0 = p1;
         continuation.L$1 = p2;
         continuation.L$2 = p3;
         return continuation.invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "Bes2BatteryInformationService.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.bes2.Bes2BatteryInformationService$initTypeVariantAndProductNameCalculation$2"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", ""}
   )
   static final class initTypeVariantAndProductNameCalculation$2 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final Bes2BatteryInformationService this$0;

      initTypeVariantAndProductNameCalculation$2(Bes2BatteryInformationService $receiver, Continuation $completion) {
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
               this.this$0.get_productName().setValue(it);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         Bes2BatteryInformationService.initTypeVariantAndProductNameCalculation$2 continuation = new Bes2BatteryInformationService.initTypeVariantAndProductNameCalculation$2(
            this.this$0, $completion
         );
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable String p1, @Nullable Continuation<? super Unit> p2) {
         return ((Bes2BatteryInformationService.initTypeVariantAndProductNameCalculation$2)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "Bes2BatteryInformationService.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.bes2.Bes2BatteryInformationService$initTypeVariantAndProductNameCalculation$3"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u008a@",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE_VARIANT;",
            "pc",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2ComponentType;",
            "con",
            "Lcom/bosch/ebike/diagnostic/common/common/data/EConnectedState;"
      }
   )
   static final class initTypeVariantAndProductNameCalculation$3
      extends SuspendLambda
      implements Function3<Bes2ComponentType, EConnectedState, Continuation<? super TYPE_VARIANT>, Object> {
      int label;
      Object L$0;
      Object L$1;
      final Bes2BatteryInformationService this$0;

      initTypeVariantAndProductNameCalculation$3(Bes2BatteryInformationService $receiver, Continuation $completion) {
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
               Bes2ComponentType pc = (Bes2ComponentType)this.L$0;
               EConnectedState con = (EConnectedState)this.L$1;
               return !EConnectedState.Companion.isConnected(con)
                  ? (TYPE_VARIANT)null
                  : Bes2BatteryInformationService.access$calculateTypeVariant(this.this$0, pc);
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @Nullable
      public final Object invoke(@Nullable Bes2ComponentType p1, @NotNull EConnectedState p2, @Nullable Continuation<? super TYPE_VARIANT> p3) {
         Bes2BatteryInformationService.initTypeVariantAndProductNameCalculation$3 continuation = new Bes2BatteryInformationService.initTypeVariantAndProductNameCalculation$3(
            this.this$0, p3
         );
         continuation.L$0 = p1;
         continuation.L$1 = p2;
         return continuation.invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "Bes2BatteryInformationService.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.bes2.Bes2BatteryInformationService$initTypeVariantAndProductNameCalculation$4"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE_VARIANT;"}
   )
   static final class initTypeVariantAndProductNameCalculation$4 extends SuspendLambda implements Function2<TYPE_VARIANT, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final Bes2BatteryInformationService this$0;

      initTypeVariantAndProductNameCalculation$4(Bes2BatteryInformationService $receiver, Continuation $completion) {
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
               TYPE_VARIANT it = (TYPE_VARIANT)this.L$0;
               this.this$0.get_typeVariant().setValue(it);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         Bes2BatteryInformationService.initTypeVariantAndProductNameCalculation$4 continuation = new Bes2BatteryInformationService.initTypeVariantAndProductNameCalculation$4(
            this.this$0, $completion
         );
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable TYPE_VARIANT p1, @Nullable Continuation<? super Unit> p2) {
         return ((Bes2BatteryInformationService.initTypeVariantAndProductNameCalculation$4)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   // $FF: synthetic class
   // REKONSTRUIERT aus Bytecode: Kotlin-WhenMappings
   public static final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] mapping = new int[com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType.values().length];
         mapping[com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType.COMP_BBP200.ordinal()] = 1;
         mapping[com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType.COMP_BBP210.ordinal()] = 2;
         mapping[com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType.COMP_BBP280.ordinal()] = 3;
         mapping[com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType.COMP_BBP281.ordinal()] = 4;
         mapping[com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType.COMP_BBP290.ordinal()] = 5;
         mapping[com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType.COMP_BBP291.ordinal()] = 6;
         mapping[com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType.COMP_BBP100.ordinal()] = 7;
         mapping[com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType.COMP_BBP250.ordinal()] = 8;
         $EnumSwitchMapping$0 = mapping;
      }
   }
}
