package com.bosch.ebike.diagnostic.adapter.bes2.bike;

import com.bosch.ebike.diagnostic.adapter.bes2.bike.base.AbstractBes2UdsComponentAdapter;
import com.bosch.ebike.diagnostic.adapter.bes2.bike.base.UdsDataPointMapping;
import com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.Bes2GatewaySharedView;
import com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds.Bes2Uds;
import com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds.Bes2UdsDataPoint;
import com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds.StatisticComponentCodeArgs;
import com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds.StatisticComponentCodeResult;
import com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds.UdsSession;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Bes2Device;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.common.common.either.KEitherUtilsKt;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.domain.systemstate.SystemStateService;
import com.bosch.ebike.diagnostic.service.bes2.Bes2BbpAdapter;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentContext;
import com.bosch.ebike.diagnostic.service.bes2.security.api.AccessLevel;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import com.vdurmont.semver4j.Semver;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.UInt;
import kotlin.UShort;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty1;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 b2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0002bcB\u0019\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002\u00a2\u0006\u0002\u0010\u0007J\b\u0010M\u001a\u00020NH\u0014J\u0011\u0010O\u001a\u00020NH\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010PJ\u001b\u0010Q\u001a\u00020N2\b\u0010R\u001a\u0004\u0018\u00010SH\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010TJ\u0011\u0010U\u001a\u00020NH\u0094@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010PJ\u0011\u0010V\u001a\u00020NH\u0094@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010PJ\b\u0010W\u001a\u00020NH\u0014J\u0012\u0010X\u001a\u00020Y2\b\u0010Z\u001a\u0004\u0018\u00010\u001eH\u0014J\b\u0010[\u001a\u00020NH\u0016J\u001b\u0010\\\u001a\u00020N2\b\u0010]\u001a\u0004\u0018\u00010^H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010_J\u0011\u0010`\u001a\u00020NH\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010PJ\u0011\u0010a\u001a\u00020NH\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010PR\u0016\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0019\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\tX\u0082\u0004\u00f8\u0001\u0000\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0019\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\tX\u0082\u0004\u00f8\u0001\u0000\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u0002X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u001c\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0&8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b'\u0010(R\u001c\u0010)\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0&8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b*\u0010(R\u001c\u0010+\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0&8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b,\u0010(R\u001c\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0&8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b.\u0010(R\u001c\u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0&8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b0\u0010(R\u001c\u00101\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120&8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b2\u0010(R\u001c\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0&8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b4\u0010(R\u001c\u00105\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0&8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b6\u0010(R\u001c\u00107\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0&8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b8\u0010(R\u001c\u00109\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0&8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b:\u0010(R\u001c\u0010;\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0&8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b<\u0010(R\u001f\u0010=\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190&8VX\u0096\u0004\u00f8\u0001\u0000\u00a2\u0006\u0006\u001a\u0004\b>\u0010(R\u001c\u0010?\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0&8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b@\u0010(R\u001f\u0010A\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0&8VX\u0096\u0004\u00f8\u0001\u0000\u00a2\u0006\u0006\u001a\u0004\bB\u0010(R\u001c\u0010C\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0&8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\bD\u0010(R\u001c\u0010E\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0&8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\bF\u0010(R\u001c\u0010G\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0&8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\bH\u0010(R\u001c\u0010I\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0&8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\bJ\u0010(R\u001c\u0010K\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120&8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\bL\u0010(\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006d",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/Bes2BbpAdapterImpl;",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/base/AbstractBes2UdsComponentAdapter;",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2Uds$BBP;",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BbpAdapter;",
         "systemStateService",
         "Lcom/bosch/ebike/diagnostic/domain/systemstate/SystemStateService;",
         "base",
         "(Lcom/bosch/ebike/diagnostic/domain/systemstate/SystemStateService;Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2Uds$BBP;)V",
         "_batteryCode",
         "Lkotlinx/coroutines/flow/MutableStateFlow;",
         "",
         "_batteryDeactivation",
         "",
         "_bmsCellDebalanceThresholdVoltage",
         "",
         "_chargeCycleCountOff",
         "_chargeCycleCountOn",
         "_externalStateOfCharge",
         "",
         "_internalBatteryVoltage",
         "_maxChargeCurrentMarketingValue",
         "_maxPackTemperatureKelvin",
         "_minCellVoltagePowerCycle",
         "_minPackTemperatureKelvin",
         "_nominalMarketingEnergyValue",
         "Lkotlin/UShort;",
         "_packTemperatureKelvin",
         "_packThermalProtectionDuration",
         "Lkotlin/UInt;",
         "_partNumber12Digits",
         "",
         "_providedChargeTotal",
         "_providedChargeTotalV2",
         "_serialNumberLabel",
         "_stateOfCharge",
         "getBase",
         "()Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2Uds$BBP;",
         "batteryCode",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "getBatteryCode",
         "()Lkotlinx/coroutines/flow/StateFlow;",
         "batteryDeactivation",
         "getBatteryDeactivation",
         "bmsCellDebalanceThresholdVoltage",
         "getBmsCellDebalanceThresholdVoltage",
         "chargeCycleCountOff",
         "getChargeCycleCountOff",
         "chargeCycleCountOn",
         "getChargeCycleCountOn",
         "externalStateOfCharge",
         "getExternalStateOfCharge",
         "internalBatteryVoltage",
         "getInternalBatteryVoltage",
         "maxChargeCurrentMarketingValue",
         "getMaxChargeCurrentMarketingValue",
         "maxPackTemperatureKelvin",
         "getMaxPackTemperatureKelvin",
         "minCellVoltagePowerCycle",
         "getMinCellVoltagePowerCycle",
         "minPackTemperatureKelvin",
         "getMinPackTemperatureKelvin",
         "nominalMarketingEnergyValue",
         "getNominalMarketingEnergyValue",
         "packTemperatureKelvin",
         "getPackTemperatureKelvin",
         "packThermalProtectionDuration",
         "getPackThermalProtectionDuration",
         "partNumber12Digits",
         "getPartNumber12Digits",
         "providedChargeTotal",
         "getProvidedChargeTotal",
         "providedChargeTotalV2",
         "getProvidedChargeTotalV2",
         "serialNumberLabel",
         "getSerialNumberLabel",
         "stateOfCharge",
         "getStateOfCharge",
         "afterBaseDisconnected",
         "",
         "afterBaseReadout",
         "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "changeContext",
         "context",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2ComponentContext;",
         "(Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2ComponentContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "doFblIdentificationReading",
         "doFblInitialization",
         "doInit",
         "getObcDeviceType",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Bes2Device;",
         "productCode",
         "logComponentInformation",
         "readBatteryCode",
         "swVersion",
         "Lcom/vdurmont/semver4j/Semver;",
         "(Lcom/vdurmont/semver4j/Semver;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "readBatteryCodeLegacy",
         "readBatteryCodeMy18",
         "Companion",
         "Provider",
         "eds-adapter-bes2"
   }
)
public final class Bes2BbpAdapterImpl extends AbstractBes2UdsComponentAdapter<Bes2Uds.BBP> implements Bes2BbpAdapter {
   @NotNull
   public static final Bes2BbpAdapterImpl.Companion Companion = new Bes2BbpAdapterImpl.Companion(null);
   @NotNull
   private final Bes2Uds.BBP base;
   @NotNull
   private final MutableStateFlow<String> _partNumber12Digits;
   @NotNull
   private final MutableStateFlow<String> _serialNumberLabel;
   @NotNull
   private final MutableStateFlow<Double> _chargeCycleCountOff;
   @NotNull
   private final MutableStateFlow<Double> _chargeCycleCountOn;
   @NotNull
   private final MutableStateFlow<Double> _maxPackTemperatureKelvin;
   @NotNull
   private final MutableStateFlow<Double> _minPackTemperatureKelvin;
   @NotNull
   private final MutableStateFlow<UInt> _packThermalProtectionDuration;
   @NotNull
   private final MutableStateFlow<byte[]> _batteryCode;
   @NotNull
   private final MutableStateFlow<Double> _providedChargeTotal;
   @NotNull
   private final MutableStateFlow<Double> _providedChargeTotalV2;
   @NotNull
   private final MutableStateFlow<Double> _internalBatteryVoltage;
   @NotNull
   private final MutableStateFlow<Double> _minCellVoltagePowerCycle;
   @NotNull
   private final MutableStateFlow<Double> _packTemperatureKelvin;
   @NotNull
   private final MutableStateFlow<Byte> _stateOfCharge;
   @NotNull
   private final MutableStateFlow<Byte> _externalStateOfCharge;
   @NotNull
   private final MutableStateFlow<Boolean> _batteryDeactivation;
   @NotNull
   private final MutableStateFlow<Double> _bmsCellDebalanceThresholdVoltage;
   @NotNull
   private final MutableStateFlow<Double> _maxChargeCurrentMarketingValue;
   @NotNull
   private final MutableStateFlow<UShort> _nominalMarketingEnergyValue;
   private static final Logger LOGGER = LoggerFactory.getLogger(Bes2BbpAdapterImpl.class);
   @NotNull
   private static final Semver MY18_VERSION = new Semver("1.7.1.0");

   @Inject
   public Bes2BbpAdapterImpl(@NotNull SystemStateService systemStateService, @Assisted @NotNull Bes2Uds.BBP base) {
      super(systemStateService, CollectionsKt.emptyList());
      Intrinsics.checkNotNullParameter(systemStateService, "systemStateService");
      Intrinsics.checkNotNullParameter(base, "base");
      this.base = base;
      this._partNumber12Digits = AbstractService.Companion.state();
      this._serialNumberLabel = AbstractService.Companion.state();
      this._chargeCycleCountOff = AbstractService.Companion.state();
      this._chargeCycleCountOn = AbstractService.Companion.state();
      this._maxPackTemperatureKelvin = AbstractService.Companion.state();
      this._minPackTemperatureKelvin = AbstractService.Companion.state();
      this._packThermalProtectionDuration = AbstractService.Companion.state();
      this._batteryCode = AbstractService.Companion.state();
      this._providedChargeTotal = AbstractService.Companion.state();
      this._providedChargeTotalV2 = AbstractService.Companion.state();
      this._internalBatteryVoltage = AbstractService.Companion.state();
      this._minCellVoltagePowerCycle = AbstractService.Companion.state();
      this._packTemperatureKelvin = AbstractService.Companion.state();
      this._stateOfCharge = AbstractService.Companion.state();
      this._externalStateOfCharge = AbstractService.Companion.state();
      this._batteryDeactivation = AbstractService.Companion.state();
      this._bmsCellDebalanceThresholdVoltage = AbstractService.Companion.state();
      this._maxChargeCurrentMarketingValue = AbstractService.Companion.state();
      this._nominalMarketingEnergyValue = AbstractService.Companion.state();
   }

   @NotNull
   public Bes2Uds.BBP getBase() {
      return this.base;
   }

   @NotNull
   @Override
   public StateFlow<String> getPartNumber12Digits() {
      return FlowKt.asStateFlow(this._partNumber12Digits);
   }

   @NotNull
   @Override
   public StateFlow<String> getSerialNumberLabel() {
      return FlowKt.asStateFlow(this._serialNumberLabel);
   }

   @NotNull
   @Override
   public StateFlow<Double> getChargeCycleCountOff() {
      return FlowKt.asStateFlow(this._chargeCycleCountOff);
   }

   @NotNull
   @Override
   public StateFlow<Double> getChargeCycleCountOn() {
      return FlowKt.asStateFlow(this._chargeCycleCountOn);
   }

   @NotNull
   @Override
   public StateFlow<Double> getMaxPackTemperatureKelvin() {
      return FlowKt.asStateFlow(this._maxPackTemperatureKelvin);
   }

   @NotNull
   @Override
   public StateFlow<Double> getMinPackTemperatureKelvin() {
      return FlowKt.asStateFlow(this._minPackTemperatureKelvin);
   }

   @NotNull
   @Override
   public StateFlow<UInt> getPackThermalProtectionDuration() {
      return FlowKt.asStateFlow(this._packThermalProtectionDuration);
   }

   @NotNull
   @Override
   public StateFlow<byte[]> getBatteryCode() {
      return FlowKt.asStateFlow(this._batteryCode);
   }

   @NotNull
   @Override
   public StateFlow<Double> getProvidedChargeTotal() {
      return FlowKt.asStateFlow(this._providedChargeTotal);
   }

   @NotNull
   @Override
   public StateFlow<Double> getProvidedChargeTotalV2() {
      return FlowKt.asStateFlow(this._providedChargeTotalV2);
   }

   @NotNull
   @Override
   public StateFlow<Double> getInternalBatteryVoltage() {
      return FlowKt.asStateFlow(this._internalBatteryVoltage);
   }

   @NotNull
   @Override
   public StateFlow<Double> getMinCellVoltagePowerCycle() {
      return FlowKt.asStateFlow(this._minCellVoltagePowerCycle);
   }

   @NotNull
   @Override
   public StateFlow<Double> getPackTemperatureKelvin() {
      return FlowKt.asStateFlow(this._packTemperatureKelvin);
   }

   @NotNull
   @Override
   public StateFlow<Byte> getStateOfCharge() {
      return FlowKt.asStateFlow(this._stateOfCharge);
   }

   @NotNull
   @Override
   public StateFlow<Byte> getExternalStateOfCharge() {
      return FlowKt.asStateFlow(this._externalStateOfCharge);
   }

   @NotNull
   @Override
   public StateFlow<Boolean> getBatteryDeactivation() {
      return FlowKt.asStateFlow(this._batteryDeactivation);
   }

   @NotNull
   @Override
   public StateFlow<Double> getBmsCellDebalanceThresholdVoltage() {
      return FlowKt.asStateFlow(this._bmsCellDebalanceThresholdVoltage);
   }

   @NotNull
   @Override
   public StateFlow<Double> getMaxChargeCurrentMarketingValue() {
      return FlowKt.asStateFlow(this._maxChargeCurrentMarketingValue);
   }

   @NotNull
   @Override
   public StateFlow<UShort> getNominalMarketingEnergyValue() {
      return FlowKt.asStateFlow(this._nominalMarketingEnergyValue);
   }

   @Override
   protected void doInit() {
      super.doInit();
      this.registerDataPoint(this._partNumber12Digits, this.getBase().getPartNumber12Digits());
      this.registerDataPoint(this._serialNumberLabel, this.getBase().getSerialNumberLabel());
      this.registerDataPoint(this._chargeCycleCountOff, this.getBase().getChargeCycleCountOff());
      this.registerDataPoint(this._chargeCycleCountOn, this.getBase().getChargeCycleCountOn());
      this.registerDataPoint(this._maxPackTemperatureKelvin, this.getBase().getMaxPackTemperatureKelvin());
      this.registerDataPoint(this._minPackTemperatureKelvin, this.getBase().getMinPackTemperatureKelvin());
      this.registerDataPoint(this._packThermalProtectionDuration, this.getBase().getPackThermalProtectionDuration());
      this.registerDataPoint(this._providedChargeTotal, this.getBase().getProvidedChargeTotal());
      this.registerDataPoint(this._providedChargeTotalV2, this.getBase().getProvidedChargeTotalV2());
      this.registerDataPoint(this._internalBatteryVoltage, this.getBase().getInternalBatteryVoltage());
      this.registerDataPoint(this._minCellVoltagePowerCycle, this.getBase().getMinCellVoltagePowerCycle());
      this.registerDataPoint(this._packTemperatureKelvin, this.getBase().getPackTemperatureKelvin());
      this.registerDataPoint(this._stateOfCharge, this.getBase().getStateOfCharge());
      this.registerDataPoint(this._externalStateOfCharge, this.getBase().getExternalStateOfCharge());
      this.registerDataPoint(this._batteryDeactivation, this.getBase().getBatteryDeactivation());
      this.registerDataPoint(this._bmsCellDebalanceThresholdVoltage, this.getBase().getBmsCellDebalanceThresholdVoltage());
      this.registerDataPoint(this._maxChargeCurrentMarketingValue, this.getBase().getMaxChargeCurrentMarketingValue());
      this.registerDataPoint(this._nominalMarketingEnergyValue, this.getBase().getNominalMarketingEnergyValue());
   }

   @Nullable
   public final Object changeContext(@Nullable Bes2ComponentContext context, @NotNull Continuation<? super Unit> var2) {
      Bes2BbpAdapterImpl.changeContext$1 $continuation;
      label37: {
         if (var2 instanceof Bes2BbpAdapterImpl.changeContext$1) {
            $continuation = (Bes2BbpAdapterImpl.changeContext$1)var2;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label37;
            }
         }

         $continuation = new Bes2BbpAdapterImpl.changeContext$1(this, var2);
      }

      label30: {
         Object $result = $continuation.result;
         Object var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch ($continuation.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               if (context == null) {
                  this.onComponentDisconnected();
                  return Unit.INSTANCE;
               }

               $continuation.L$0 = this;
               $continuation.label = 1;
               if (this.onConnectedInContext(context, $continuation) == var5) {
                  return var5;
               }
               break;
            case 1:

               ResultKt.throwOnFailure($result);
               break;
            case 2:

               ResultKt.throwOnFailure($result);
               break label30;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         $continuation.L$0 = this;
         $continuation.label = 2;
         if (this.afterBaseReadout($continuation) == var5) {
            return var5;
         }
      }

      this.get_componentConnectedAndReadOut().setValue(Boxing.boxBoolean(true));
      return Unit.INSTANCE;
   }

   @Override
   public void logComponentInformation() {
      LOGGER.info("BBP: {} | {}", this.getSerialNumber().getValue(), this.getProductCode().getValue());
   }

   @NotNull
   @Override
   protected Bes2Device getObcDeviceType(@Nullable String productCode) {
      return Bes2Device.BBP;
   }

   @Nullable
   @Override
   public Object afterBaseReadout(@NotNull Continuation<? super Unit> var1) {
      Bes2BbpAdapterImpl.afterBaseReadout$1 $continuation;
      label27: {
         if (var1 instanceof Bes2BbpAdapterImpl.afterBaseReadout$1) {
            $continuation = (Bes2BbpAdapterImpl.afterBaseReadout$1)var1;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label27;
            }
         }

         $continuation = new Bes2BbpAdapterImpl.afterBaseReadout$1(this, var1);
      }

      Object $result = $continuation.result;
      Object var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            $continuation.L$0 = this;
            $continuation.label = 1;
            if (super.afterBaseReadout($continuation) == var4) {
               return var4;
            }
            break;
         case 1:

            ResultKt.throwOnFailure($result);
            break;
         case 2:
            ResultKt.throwOnFailure($result);
            return Unit.INSTANCE;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      Semver var10001 = this.getSoftwareVersion().getValue();
      $continuation.L$0 = null;
      $continuation.label = 2;
      return this.readBatteryCode(var10001, $continuation) == var4 ? var4 : Unit.INSTANCE;
   }

   @Override
   protected void afterBaseDisconnected() {
      this._batteryCode.setValue(null);
   }

   private final Object readBatteryCode(Semver swVersion, Continuation<? super Unit> var2) {
      Bes2BbpAdapterImpl.readBatteryCode$1 $continuation;
      label39: {
         if (var2 instanceof Bes2BbpAdapterImpl.readBatteryCode$1) {
            $continuation = (Bes2BbpAdapterImpl.readBatteryCode$1)var2;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label39;
            }
         }

         $continuation = new Bes2BbpAdapterImpl.readBatteryCode$1(this, var2);
      }

      Object $result = $continuation.result;
      Object var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            if (swVersion != null && swVersion.compareTo(MY18_VERSION) >= 0) {
               $continuation.L$0 = this;
               $continuation.label = 1;
               if (this.readBatteryCodeMy18($continuation) == var5) {
                  return var5;
               }
            } else {
               $continuation.L$0 = this;
               $continuation.label = 2;
               if (this.readBatteryCodeLegacy($continuation) == var5) {
                  return var5;
               }
            }
            break;
         case 1:

            ResultKt.throwOnFailure($result);
            break;
         case 2:

            ResultKt.throwOnFailure($result);
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      LOGGER.trace("Battery code: {}", this.getBatteryCode().getValue());
      return Unit.INSTANCE;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private final Object readBatteryCodeMy18(Continuation<? super Unit> var1) {
      Bes2BbpAdapterImpl.readBatteryCodeMy18$1 $continuation;
      label73: {
         if (var1 instanceof Bes2BbpAdapterImpl.readBatteryCodeMy18$1) {
            $continuation = (Bes2BbpAdapterImpl.readBatteryCodeMy18$1)var1;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label73;
            }
         }

         $continuation = new Bes2BbpAdapterImpl.readBatteryCodeMy18$1(this, var1);
      }

      byte[] var10000;
      label81: {
         Collection destination$iv$iv;
         Iterator p0;
         Object var19;
         label76: {
            Object $result = $continuation.result;
            var19 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            Object var34;
            switch ($continuation.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  Bes2GatewaySharedView var35 = this.getGateway();
                  Bes2UdsDataPoint.IReadable var10001 = this.getBase().getStatisticComponentCodeBlockCount();
                  $continuation.L$0 = this;
                  $continuation.label = 1;
                  var34 = var35.read(var10001, $continuation);
                  if (var34 == var19) {
                     return var19;
                  }
                  break;
               case 1:

                  ResultKt.throwOnFailure($result);
                  var34 = $result;
                  break;
               case 2:
                  int $i$a$$let$Bes2BbpAdapterImpl$readBatteryCodeMy18$batteryCode$1 = 0;
                  int $i$f$map = 0;
                  int $i$f$mapTo = 0;
                  int $i$a$$map$Bes2BbpAdapterImpl$readBatteryCodeMy18$batteryCode$1$1 = 0;
                  int it = $continuation.I$0;
                  Collection var14 = (Collection)$continuation.L$3;
                  p0 = (Iterator)$continuation.L$2;
                  destination$iv$iv = (Collection)$continuation.L$1;

                  ResultKt.throwOnFailure($result);
                  byte[] var16 = (byte[])((Either)$result)
                     .observeLeft(EitherUtils.log(LOGGER, "error getting battery code part " + it))
                     .mapRight(lp$0 -> Bes2BbpAdapterImpl.readBatteryCodeMy18$lambda$2$lambda$1$lambda$0((kotlin.reflect.KProperty1)Bes2BbpAdapterImpl.readBatteryCodeMy18$batteryCode$1$1$1.INSTANCE, (com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds.StatisticComponentCodeResult)lp$0))
                     .orElse(null);
                  if (var16 == null) {
                     var10000 = null;
                     break label81;
                  }

                  var14.add(var16);
                  break label76;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            Byte blockCountResponse = (Byte)((Either)var34).observeLeft(EitherUtils.log(LOGGER, "error getting block count")).orElse(null);
            if (blockCountResponse == null) {
               var10000 = null;
               break label81;
            }

            byte blockCount = blockCountResponse.byteValue();
            int $i$a$$let$Bes2BbpAdapterImpl$readBatteryCodeMy18$batteryCode$1 = 0;
            Iterable $this$map$iv = RangesKt.until((int)0, (byte)blockCount);
            int $i$f$map = 0;
            Iterable iterator$iv = $this$map$iv;
            destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            int $i$f$mapTo = 0;
            p0 = iterator$iv.iterator();
         }

         while (p0.hasNext()) {
            Object item$iv$iv = ((IntIterator)p0).nextInt();
            Object var30 = item$iv$iv;
            Collection var31 = destination$iv$iv;
            int $i$a$$map$Bes2BbpAdapterImpl$readBatteryCodeMy18$batteryCode$1$1 = 0;
            Bes2GatewaySharedView var36 = this.getGateway();
            Bes2UdsDataPoint.ICallable var38 = this.getBase().getStatisticComponentCode();
            StatisticComponentCodeArgs var10002 = new StatisticComponentCodeArgs((byte)var30, true);
            $continuation.L$0 = this;
            $continuation.L$1 = destination$iv$iv;
            $continuation.L$2 = p0;
            $continuation.L$3 = var31;
            $continuation.I$0 = (int)var30;
            $continuation.label = 2;
            Object var37 = var36.call(var38, var10002, $continuation);
            if (var37 == var19) {
               return var19;
            }

            byte[] var33 = (byte[])((Either)var37)
               .observeLeft(EitherUtils.log(LOGGER, "error getting battery code part " + var30))
               .mapRight(lp$0 -> Bes2BbpAdapterImpl.readBatteryCodeMy18$lambda$2$lambda$1$lambda$0((kotlin.reflect.KProperty1)Bes2BbpAdapterImpl.readBatteryCodeMy18$batteryCode$1$1$1.INSTANCE, (com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds.StatisticComponentCodeResult)lp$0))
               .orElse(null);
            if (var33 == null) {
               var10000 = null;
               break label81;
            }

            var31.add(var33);
         }

         var $this$reduce$iv = (Iterable & List)destination$iv$iv;
         int $i$f$reduce = 0;
         Iterator iterator$iv = $this$reduce$iv.iterator();
         if (!iterator$iv.hasNext()) {
            throw new UnsupportedOperationException("Empty collection can't be reduced.");
         }

         Object accumulator$iv = iterator$iv.next();

         while (iterator$iv.hasNext()) {
            byte[] var27 = (byte[])iterator$iv.next();
            byte[] p0x = (byte[])accumulator$iv;
            int $i$a$$reduce$Bes2BbpAdapterImpl$readBatteryCodeMy18$batteryCode$1$2 = 0;
            accumulator$iv = ArraysKt.plus(p0x, var27);
         }

         var10000 = (byte[])accumulator$iv;
      }

      byte[] batteryCode = var10000;
      this._batteryCode.setValue(batteryCode);
      return Unit.INSTANCE;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private final Object readBatteryCodeLegacy(Continuation<? super Unit> var1) {
      Bes2BbpAdapterImpl.readBatteryCodeLegacy$1 $continuation;
      label33: {
         if (var1 instanceof Bes2BbpAdapterImpl.readBatteryCodeLegacy$1) {
            $continuation = (Bes2BbpAdapterImpl.readBatteryCodeLegacy$1)var1;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label33;
            }
         }

         $continuation = new Bes2BbpAdapterImpl.readBatteryCodeLegacy$1(this, var1);
      }

      Object $result = $continuation.result;
      Object var13 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Collection destination$iv$iv;
      Iterator var7;
      switch ($continuation.label) {
         case 0: {
            ResultKt.throwOnFailure($result);
            Iterable $this$map$iv = new IntRange(1, 3);
            int $i$f$map = 0;
            Iterable $this$mapTo$iv$iv = $this$map$iv;
            destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            int $i$f$mapTo = 0;
            var7 = $this$mapTo$iv$iv.iterator();
            break;
         }
         case 1: {
            int $i$f$map = 0;
            int $i$f$mapTo = 0;
            int $i$a$$map$Bes2BbpAdapterImpl$readBatteryCodeLegacy$2 = 0;
            Collection var10 = (Collection)$continuation.L$3;
            var7 = (Iterator)$continuation.L$2;
            destination$iv$iv = (Collection)$continuation.L$1;

            ResultKt.throwOnFailure($result);
            var10.add((Either)$result);
            break;
         }
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      while (var7.hasNext()) {
         Object item$iv$iv = ((IntIterator)var7).nextInt();
         Collection var17 = destination$iv$iv;
         int $i$a$$map$Bes2BbpAdapterImpl$readBatteryCodeLegacy$2 = 0;
         Bes2GatewaySharedView var10000 = this.getGateway();
         Bes2UdsDataPoint.IReadable var10001 = this.getBase().getBatteryCode();
         $continuation.L$0 = this;
         $continuation.L$1 = destination$iv$iv;
         $continuation.L$2 = var7;
         $continuation.L$3 = var17;
         $continuation.label = 1;
         Object var18 = var10000.read(var10001, $continuation);
         if (var18 == var13) {
            return var13;
         }

         var17.add((Either)var18);
      }

      KEitherUtilsKt.flattenAsList((Iterable & List)destination$iv$iv)
         .handle(lp$0 -> Bes2BbpAdapterImpl.readBatteryCodeLegacy$lambda$4(this, (com.bosch.ebike.diagnostic.common.common.ErrorResult)lp$0), lp$0 -> Bes2BbpAdapterImpl.readBatteryCodeLegacy$lambda$6(this, (java.util.List)lp$0));
      return Unit.INSTANCE;
   }

   @Nullable
   @Override
   protected Object doFblInitialization(@NotNull Continuation<? super Unit> var1) {
      Bes2BbpAdapterImpl.doFblInitialization$1 $continuation;
      label64: {
         if (var1 instanceof Bes2BbpAdapterImpl.doFblInitialization$1) {
            $continuation = (Bes2BbpAdapterImpl.doFblInitialization$1)var1;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label64;
            }
         }

         $continuation = new Bes2BbpAdapterImpl.doFblInitialization$1(this, var1);
      }

      Object var5;
      label75: {
         label52: {
            label51: {
               Object $result = $continuation.result;
               var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch ($continuation.label) {
                  case 0:
                     ResultKt.throwOnFailure($result);
                     UdsSession var10001 = UdsSession.EXTENDED_SESSION;
                     $continuation.L$0 = this;
                     $continuation.label = 1;
                     if (this.startSession(var10001, $continuation) == var5) {
                        return var5;
                     }
                     break;
                  case 1:

                     ResultKt.throwOnFailure($result);
                     break;
                  case 2:

                     ResultKt.throwOnFailure($result);
                     break label51;
                  case 3:

                     ResultKt.throwOnFailure($result);
                     break label52;
                  case 4:

                     ResultKt.throwOnFailure($result);
                     break label75;
                  case 5:
                     int $i$a$$let$Bes2BbpAdapterImpl$doFblInitialization$2 = 0;
                     ResultKt.throwOnFailure($result);
                     return Unit.INSTANCE;
                  default:
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               Bes2GatewaySharedView var10000 = this.getGateway();
               Bes2UdsDataPoint.ICallable var8 = this.getBase().getDtcSettingOff();
               Unit var10002 = Unit.INSTANCE;
               $continuation.L$0 = this;
               $continuation.label = 2;
               if (var10000.call(var8, var10002, $continuation) == var5) {
                  return var5;
               }
            }

            Bes2GatewaySharedView var7 = this.getGateway();
            Bes2UdsDataPoint.ICallable var9 = this.getBase().getCheckProgrammingPreconditions();
            Unit var12 = Unit.INSTANCE;
            $continuation.L$0 = this;
            $continuation.label = 3;
            if (var7.call(var9, var12, $continuation) == var5) {
               return var5;
            }
         }

         UdsSession var10 = UdsSession.PROGRAMMING_SESSION;
         $continuation.L$0 = this;
         $continuation.label = 4;
         if (this.startSession(var10, $continuation) == var5) {
            return var5;
         }
      }

      if (this.getAccessLevelForUserState() != null) {
         int $i$a$$let$Bes2BbpAdapterImpl$doFblInitialization$2 = 0;
         AccessLevel var11 = AccessLevel.LEVEL0;
         Bes2Device var13 = this.getObcDeviceType(null);
         $continuation.L$0 = null;
         $continuation.label = 5;
         if (this.authenticate(var11, var13, $continuation) == var5) {
            return var5;
         }
      }

      return Unit.INSTANCE;
   }

   @Nullable
   @Override
   protected Object doFblIdentificationReading(@NotNull Continuation<? super Unit> var1) {
      Bes2BbpAdapterImpl.doFblIdentificationReading$1 $continuation;
      label46: {
         if (var1 instanceof Bes2BbpAdapterImpl.doFblIdentificationReading$1) {
            $continuation = (Bes2BbpAdapterImpl.doFblIdentificationReading$1)var1;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label46;
            }
         }

         $continuation = new Bes2BbpAdapterImpl.doFblIdentificationReading$1(this, var1);
      }

      Object var9;
      label38: {
         Object $result = $continuation.result;
         var9 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch ($continuation.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               MutableStateFlow $this$update$iv = this.get_openRequestCount();
               int $i$f$update = 0;

               Object prevValue$iv;
               Object nextValue$iv;
               do {
                  prevValue$iv = $this$update$iv.getValue();
                  int it$iv = ((Number)prevValue$iv).intValue();
                  int $i$a$$update$Bes2BbpAdapterImpl$doFblIdentificationReading$2 = 0;
                  nextValue$iv = Boxing.boxInt(it$iv + 3);
               } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));

               UdsDataPointMapping var10002 = this.getFblComponentTypeMapping();
               $continuation.L$0 = this;
               $continuation.label = 1;
               if (this.readFromEeprom$_TFR7lA((short)79, var10002, $continuation) == var9) {
                  return var9;
               }
               break;
            case 1:

               ResultKt.throwOnFailure($result);
               break;
            case 2:

               ResultKt.throwOnFailure($result);
               break label38;
            case 3:
               ResultKt.throwOnFailure($result);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         UdsDataPointMapping var11 = this.getFblSoftwareVersionMapping();
         $continuation.L$0 = this;
         $continuation.label = 2;
         if (this.readFromEeprom$_TFR7lA((short)71, var11, $continuation) == var9) {
            return var9;
         }
      }

      UdsDataPointMapping var12 = this.getFblHardwareVersionMapping();
      $continuation.L$0 = null;
      $continuation.label = 3;
      return this.readFromEeprom$_TFR7lA((short)70, var12, $continuation) == var9 ? var9 : Unit.INSTANCE;
   }

   private static final byte[] readBatteryCodeMy18$lambda$2$lambda$1$lambda$0(KProperty1 $tmp0, StatisticComponentCodeResult p0) {
      Intrinsics.checkNotNullParameter($tmp0, "$tmp0");
      return (byte[])$tmp0.invoke(p0);
   }

   private static final void readBatteryCodeLegacy$lambda$4(Bes2BbpAdapterImpl this$0, ErrorResult it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      EitherUtils.log(LOGGER, "Error reading battery code");
      this$0._batteryCode.setValue(null);
   }

   private static final void readBatteryCodeLegacy$lambda$6(Bes2BbpAdapterImpl this$0, List it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      MutableStateFlow var10000 = this$0._batteryCode;
      Intrinsics.checkNotNullExpressionValue(it, "it");
      Iterable $this$reduce$iv = it;
      MutableStateFlow var9 = var10000;
      int $i$f$reduce = 0;
      Iterator iterator$iv = $this$reduce$iv.iterator();
      if (!iterator$iv.hasNext()) {
         throw new UnsupportedOperationException("Empty collection can't be reduced.");
      }

      Object accumulator$iv = iterator$iv.next();

      while (iterator$iv.hasNext()) {
         byte[] p1 = (byte[])iterator$iv.next();
         byte[] p0 = (byte[])accumulator$iv;
         int $i$a$$reduce$Bes2BbpAdapterImpl$readBatteryCodeLegacy$4$1 = 0;
         accumulator$iv = ArraysKt.plus(p0, p1);
      }

      var9.setValue(accumulator$iv);
   }

   public static final Object access$readBatteryCode(Bes2BbpAdapterImpl $this, Semver swVersion, Continuation $completion) {
      return $this.readBatteryCode(swVersion, $completion);
   }

   public static final Object access$readBatteryCodeMy18(Bes2BbpAdapterImpl $this, Continuation $completion) {
      return $this.readBatteryCodeMy18($completion);
   }

   public static final Object access$readBatteryCodeLegacy(Bes2BbpAdapterImpl $this, Continuation $completion) {
      return $this.readBatteryCodeLegacy($completion);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\b",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/Bes2BbpAdapterImpl$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "MY18_VERSION",
            "Lcom/vdurmont/semver4j/Semver;",
            "eds-adapter-bes2"
      }
   )
   public static final class Companion {
      private Companion() {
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
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/Bes2BbpAdapterImpl$Provider;",
            "",
            "get",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/Bes2BbpAdapterImpl;",
            "base",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2Uds$BBP;",
            "eds-adapter-bes2"
      }
   )
   public interface Provider {
      @NotNull
      Bes2BbpAdapterImpl get(@NotNull Bes2Uds.BBP var1);
   }

   @DebugMetadata(
      f = "Bes2BbpAdapterImpl.kt",
      l = {148, 150},
      i = 0,
      s = "L$0",
      n = "this",
      m = "afterBaseReadout",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.Bes2BbpAdapterImpl"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class afterBaseReadout$1 extends ContinuationImpl {
      Object L$0;
      Object result;
      final Bes2BbpAdapterImpl this$0;
      int label;

      afterBaseReadout$1(Bes2BbpAdapterImpl this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return this.this$0.afterBaseReadout(this);
      }
   }

   @DebugMetadata(
      f = "Bes2BbpAdapterImpl.kt",
      l = {133, 134},
      i = {0, 1},
      s = {"L$0", "L$0"},
      n = {"this", "this"},
      m = "changeContext",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.Bes2BbpAdapterImpl"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class changeContext$1 extends ContinuationImpl {
      Object L$0;
      Object result;
      final Bes2BbpAdapterImpl this$0;
      int label;

      changeContext$1(Bes2BbpAdapterImpl this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return this.this$0.changeContext(null, this);
      }
   }

   @DebugMetadata(
      f = "Bes2BbpAdapterImpl.kt",
      l = {207, 208, 209},
      i = {0, 1},
      s = {"L$0", "L$0"},
      n = {"this", "this"},
      m = "doFblIdentificationReading",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.Bes2BbpAdapterImpl"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class doFblIdentificationReading$1 extends ContinuationImpl {
      Object L$0;
      Object result;
      final Bes2BbpAdapterImpl this$0;
      int label;

      doFblIdentificationReading$1(Bes2BbpAdapterImpl this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return this.this$0.doFblIdentificationReading(this);
      }
   }

   @DebugMetadata(
      f = "Bes2BbpAdapterImpl.kt",
      l = {197, 198, 199, 200, 201},
      i = {0, 1, 2, 3},
      s = {"L$0", "L$0", "L$0", "L$0"},
      n = {"this", "this", "this", "this"},
      m = "doFblInitialization",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.Bes2BbpAdapterImpl"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class doFblInitialization$1 extends ContinuationImpl {
      Object L$0;
      Object result;
      final Bes2BbpAdapterImpl this$0;
      int label;

      doFblInitialization$1(Bes2BbpAdapterImpl this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return this.this$0.doFblInitialization(this);
      }
   }

   @DebugMetadata(
      f = "Bes2BbpAdapterImpl.kt",
      l = {159, 161},
      i = {0, 1},
      s = {"L$0", "L$0"},
      n = {"this", "this"},
      m = "readBatteryCode",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.Bes2BbpAdapterImpl"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class readBatteryCode$1 extends ContinuationImpl {
      Object L$0;
      Object result;
      final Bes2BbpAdapterImpl this$0;
      int label;

      readBatteryCode$1(Bes2BbpAdapterImpl this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return Bes2BbpAdapterImpl.access$readBatteryCode(this.this$0, null, this);
      }
   }

   @DebugMetadata(
      f = "Bes2BbpAdapterImpl.kt",
      l = 186,
      i = {0, 0},
      s = {"L$0", "L$1"},
      n = {"this", "destination$iv$iv"},
      m = "readBatteryCodeLegacy",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.Bes2BbpAdapterImpl"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class readBatteryCodeLegacy$1 extends ContinuationImpl {
      Object L$0;
      Object L$1;
      Object L$2;
      Object L$3;
      Object result;
      final Bes2BbpAdapterImpl this$0;
      int label;

      readBatteryCodeLegacy$1(Bes2BbpAdapterImpl this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return Bes2BbpAdapterImpl.access$readBatteryCodeLegacy(this.this$0, this);
      }
   }

   @DebugMetadata(
      f = "Bes2BbpAdapterImpl.kt",
      l = {168, 174},
      i = {0, 1, 1, 1},
      s = {"L$0", "L$0", "L$1", "I$0"},
      n = {"this", "this", "destination$iv$iv", "it"},
      m = "readBatteryCodeMy18",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.Bes2BbpAdapterImpl"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class readBatteryCodeMy18$1 extends ContinuationImpl {
      Object L$0;
      Object L$1;
      Object L$2;
      Object L$3;
      int I$0;
      Object result;
      final Bes2BbpAdapterImpl this$0;
      int label;

      readBatteryCodeMy18$1(Bes2BbpAdapterImpl this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return Bes2BbpAdapterImpl.access$readBatteryCodeMy18(this.this$0, this);
      }
   }

   // REKONSTRUIERT aus Bytecode: fehlende Kotlin-Property-Referenz StatisticComponentCodeResult::code (PropertyReference1Impl)
   static final class readBatteryCodeMy18$batteryCode$1$1$1 extends kotlin.jvm.internal.PropertyReference1Impl {
      public static final Bes2BbpAdapterImpl.readBatteryCodeMy18$batteryCode$1$1$1 INSTANCE = new Bes2BbpAdapterImpl.readBatteryCodeMy18$batteryCode$1$1$1();

      readBatteryCodeMy18$batteryCode$1$1$1() {
         super(com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds.StatisticComponentCodeResult.class, "code", "getCode()[B", 0);
      }

      @org.jetbrains.annotations.Nullable
      @Override
      public Object get(@org.jetbrains.annotations.Nullable Object receiver) {
         return ((com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds.StatisticComponentCodeResult)receiver).getCode();
      }
   }
}
