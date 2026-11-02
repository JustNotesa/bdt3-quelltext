package com.bosch.ebike.diagnostic.adapter.bes2.bike;

import com.bosch.ebike.diagnostic.adapter.bes2.bike.base.AbstractBes2ComponentAdapter;
import com.bosch.ebike.diagnostic.adapter.bes2.bike.base.UdsDataPointMapping;
import com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.Bes2GatewaySharedView;
import com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds.Bes2Uds;
import com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds.Bes2UdsDataPoint;
import com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds.UdsSession;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.communication.uds.BuiDevice;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Bes2Device;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.domain.systemstate.SystemStateService;
import com.bosch.ebike.diagnostic.service.bes2.Bes2BikeConnectionStateService;
import com.bosch.ebike.diagnostic.service.bes2.Bes2BuiAdapter;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2BuiDateDisplayMode;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2BuiDateTime;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2BuiDistanceUnit;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2BuiLanguage;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2BuiPurionBatteryChargeState;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2BuiTimeDisplayMode;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2CanBaudRate;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType;
import com.vdurmont.semver4j.Semver;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.UInt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinbruecke.KotlinBruecke;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u00a0\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0007\u0018\u0000 c2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001cB\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0011\u0010N\u001a\u00020OH\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010PJ\u0011\u0010Q\u001a\u00020OH\u0094@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010PJ\u0011\u0010R\u001a\u00020OH\u0094@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010PJ\b\u0010S\u001a\u00020OH\u0014J\u0012\u0010T\u001a\u00020U2\b\u0010V\u001a\u0004\u0018\u00010WH\u0014J\b\u0010X\u001a\u00020OH\u0016J\b\u0010Y\u001a\u00020OH\u0016J\b\u0010Z\u001a\u00020OH\u0016J\u0011\u0010[\u001a\u00020OH\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010PJ\u0011\u0010\\\u001a\u00020OH\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010PJ\b\u0010]\u001a\u00020OH\u0002J\u0011\u0010^\u001a\u00020OH\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010PJ\u0011\u0010_\u001a\u00020OH\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010PJ\b\u0010`\u001a\u00020OH\u0002J\u0012\u0010a\u001a\u00020\u001c2\b\u0010V\u001a\u0004\u0018\u00010WH\u0016J\b\u0010b\u001a\u00020OH\u0002R\u0016\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010 0\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0019\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010#0\nX\u0082\u0004\u00f8\u0001\u0000\u00a2\u0006\u0002\n\u0000R\u0014\u0010$\u001a\u00020\u0002X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010'\u001a\b\u0012\u0004\u0012\u00020)0(X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010*\u001a\b\u0012\u0004\u0012\u00020)0(X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010+\u001a\b\u0012\u0004\u0012\u00020)0(X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001c\u0010,\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0-8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b.\u0010/R\u001c\u00100\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0-8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b1\u0010/R\u001c\u00102\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0-8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b3\u0010/R\u001c\u00104\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0-8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b5\u0010/R\u001c\u00106\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120-8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b7\u0010/R\u001c\u00108\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140-8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b9\u0010/R\u001c\u0010:\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140-8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b;\u0010/R\u001c\u0010<\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120-8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b=\u0010/R\u001c\u0010>\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180-8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b?\u0010/R\u001c\u0010@\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0-8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\bA\u0010/R\u0019\u0010B\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0-8F\u00a2\u0006\u0006\u001a\u0004\bC\u0010/R\u0014\u0010D\u001a\b\u0012\u0004\u0012\u00020\u001c0EX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001c\u0010F\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0-8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\bG\u0010/R\u001c\u0010H\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010 0-8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\bI\u0010/R\u001c\u0010J\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180-8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\bK\u0010/R\u001f\u0010L\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010#0-8VX\u0096\u0004\u00f8\u0001\u0000\u00a2\u0006\u0006\u001a\u0004\bM\u0010/\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006d",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/Bes2BuiAdapterImpl;",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/base/AbstractBes2ComponentAdapter;",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2Uds$BUI;",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BuiAdapter;",
         "systemStateService",
         "Lcom/bosch/ebike/diagnostic/domain/systemstate/SystemStateService;",
         "bes2BikeConnectionStateService",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BikeConnectionStateService;",
         "(Lcom/bosch/ebike/diagnostic/domain/systemstate/SystemStateService;Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BikeConnectionStateService;)V",
         "_dateDisplayMode",
         "Lkotlinx/coroutines/flow/MutableStateFlow;",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BuiDateDisplayMode;",
         "_dateTime",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BuiDateTime;",
         "_distanceUnit2xx",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BuiDistanceUnit;",
         "_distanceUnit3xx",
         "_frontendSoftwareVersion",
         "Lcom/vdurmont/semver4j/Semver;",
         "_language2xx",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BuiLanguage;",
         "_language3xx",
         "_mapSoftwareVersion",
         "_maxSpeed",
         "",
         "_nyonBatteryChargeValue",
         "",
         "_onBoardCondition",
         "",
         "_purionBatteryChargeState",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BuiPurionBatteryChargeState;",
         "_timeDisplayMode",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BuiTimeDisplayMode;",
         "_tripDistance",
         "_tripTime",
         "Lkotlin/UInt;",
         "base",
         "getBase",
         "()Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2Uds$BUI;",
         "bui21xSet",
         "",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2ComponentType;",
         "bui25xSet",
         "bui27xSet",
         "dateDisplayMode",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "getDateDisplayMode",
         "()Lkotlinx/coroutines/flow/StateFlow;",
         "dateTime",
         "getDateTime",
         "distanceUnit2xx",
         "getDistanceUnit2xx",
         "distanceUnit3xx",
         "getDistanceUnit3xx",
         "frontendSoftwareVersion",
         "getFrontendSoftwareVersion",
         "language2xx",
         "getLanguage2xx",
         "language3xx",
         "getLanguage3xx",
         "mapSoftwareVersion",
         "getMapSoftwareVersion",
         "maxSpeed",
         "getMaxSpeed",
         "nyonBatteryChargeValue",
         "getNyonBatteryChargeValue",
         "onBoardCondition",
         "getOnBoardCondition",
         "onBoardConditionMapping",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/base/UdsDataPointMapping;",
         "purionBatteryChargeState",
         "getPurionBatteryChargeState",
         "timeDisplayMode",
         "getTimeDisplayMode",
         "tripDistance",
         "getTripDistance",
         "tripTime",
         "getTripTime",
         "doBaudrateCheck",
         "",
         "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "doFblIdentificationReading",
         "doFblInitialization",
         "doInit",
         "getObcDeviceType",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Bes2Device;",
         "productCode",
         "",
         "logComponentInformation",
         "onBes2BikeConnected",
         "onBes2BikeDisconnected",
         "onBui21xConnectedInBootloader",
         "onBui25xConnectedInBootloader",
         "onBui27xConnectedInBootloader",
         "onBui33xConnectedInBootloader",
         "onBui35xConnectedInBootloader",
         "onConnectedInApplication",
         "skipAuthenticate",
         "startOnboardConditionPolling",
         "Companion",
         "eds-adapter-bes2"
   }
)
public final class Bes2BuiAdapterImpl extends AbstractBes2ComponentAdapter<Bes2Uds.BUI> implements Bes2BuiAdapter {
   @NotNull
   public static final Bes2BuiAdapterImpl.Companion Companion = new Bes2BuiAdapterImpl.Companion(null);
   @NotNull
   private final Bes2BikeConnectionStateService bes2BikeConnectionStateService;
   @NotNull
   private final Set<Bes2ComponentType> bui25xSet;
   @NotNull
   private final Set<Bes2ComponentType> bui21xSet;
   @NotNull
   private final Set<Bes2ComponentType> bui27xSet;
   @NotNull
   private final Bes2Uds.BUI base;
   @NotNull
   private final MutableStateFlow<Boolean> _onBoardCondition;
   @NotNull
   private final UdsDataPointMapping<Boolean> onBoardConditionMapping;
   @NotNull
   private final MutableStateFlow<Bes2BuiDistanceUnit> _distanceUnit2xx;
   @NotNull
   private final MutableStateFlow<Bes2BuiDistanceUnit> _distanceUnit3xx;
   @NotNull
   private final MutableStateFlow<Bes2BuiLanguage> _language2xx;
   @NotNull
   private final MutableStateFlow<Bes2BuiLanguage> _language3xx;
   @NotNull
   private final MutableStateFlow<Bes2BuiDateTime> _dateTime;
   @NotNull
   private final MutableStateFlow<Bes2BuiDateDisplayMode> _dateDisplayMode;
   @NotNull
   private final MutableStateFlow<Bes2BuiTimeDisplayMode> _timeDisplayMode;
   @NotNull
   private final MutableStateFlow<Bes2BuiPurionBatteryChargeState> _purionBatteryChargeState;
   @NotNull
   private final MutableStateFlow<Byte> _nyonBatteryChargeValue;
   @NotNull
   private final MutableStateFlow<Semver> _frontendSoftwareVersion;
   @NotNull
   private final MutableStateFlow<Semver> _mapSoftwareVersion;
   @NotNull
   private final MutableStateFlow<UInt> _tripTime;
   @NotNull
   private final MutableStateFlow<Double> _tripDistance;
   @NotNull
   private final MutableStateFlow<Double> _maxSpeed;
   private static final Logger LOGGER = LoggerFactory.getLogger(Bes2BuiAdapterImpl.class);

   @Inject
   public Bes2BuiAdapterImpl(@NotNull SystemStateService systemStateService, @NotNull Bes2BikeConnectionStateService bes2BikeConnectionStateService) {
      super(systemStateService, CollectionsKt.listOf(bes2BikeConnectionStateService));
      Intrinsics.checkNotNullParameter(systemStateService, "systemStateService");
      Intrinsics.checkNotNullParameter(bes2BikeConnectionStateService, "bes2BikeConnectionStateService");
      this.bes2BikeConnectionStateService = bes2BikeConnectionStateService;
      Bes2ComponentType[] componentTypes = new Bes2ComponentType[]{Bes2ComponentType.COMP_BUI250, Bes2ComponentType.COMP_BUI251, Bes2ComponentType.COMP_BUI255};
      this.bui25xSet = SetsKt.setOf(componentTypes);
      componentTypes = new Bes2ComponentType[]{Bes2ComponentType.COMP_BUI210, Bes2ComponentType.COMP_BUI215};
      this.bui21xSet = SetsKt.setOf(componentTypes);
      componentTypes = new Bes2ComponentType[]{Bes2ComponentType.COMP_BUI270, Bes2ComponentType.COMP_BUI275};
      this.bui27xSet = SetsKt.setOf(componentTypes);
      this.base = Bes2Uds.BUI.INSTANCE;
      this._onBoardCondition = AbstractService.Companion.state();
      this.onBoardConditionMapping = new UdsDataPointMapping<>(this._onBoardCondition, this.getBase().getOnBoardCondition(), null, 4, null);
      this._distanceUnit2xx = AbstractService.Companion.state();
      this._distanceUnit3xx = AbstractService.Companion.state();
      this._language2xx = AbstractService.Companion.state();
      this._language3xx = AbstractService.Companion.state();
      this._dateTime = AbstractService.Companion.state();
      this._dateDisplayMode = AbstractService.Companion.state();
      this._timeDisplayMode = AbstractService.Companion.state();
      this._purionBatteryChargeState = AbstractService.Companion.state();
      this._nyonBatteryChargeValue = AbstractService.Companion.state();
      this._frontendSoftwareVersion = AbstractService.Companion.state();
      this._mapSoftwareVersion = AbstractService.Companion.state();
      this._tripTime = AbstractService.Companion.state();
      this._tripDistance = AbstractService.Companion.state();
      this._maxSpeed = AbstractService.Companion.state();
   }

   @NotNull
   public Bes2Uds.BUI getBase() {
      return this.base;
   }

   @NotNull
   public final StateFlow<Boolean> getOnBoardCondition() {
      return FlowKt.asStateFlow(this._onBoardCondition);
   }

   @NotNull
   @Override
   public StateFlow<Bes2BuiDistanceUnit> getDistanceUnit2xx() {
      return FlowKt.asStateFlow(this._distanceUnit2xx);
   }

   @NotNull
   @Override
   public StateFlow<Bes2BuiDistanceUnit> getDistanceUnit3xx() {
      return FlowKt.asStateFlow(this._distanceUnit3xx);
   }

   @NotNull
   @Override
   public StateFlow<Bes2BuiLanguage> getLanguage2xx() {
      return FlowKt.asStateFlow(this._language2xx);
   }

   @NotNull
   @Override
   public StateFlow<Bes2BuiLanguage> getLanguage3xx() {
      return FlowKt.asStateFlow(this._language3xx);
   }

   @NotNull
   @Override
   public StateFlow<Bes2BuiDateTime> getDateTime() {
      return FlowKt.asStateFlow(this._dateTime);
   }

   @NotNull
   @Override
   public StateFlow<Bes2BuiDateDisplayMode> getDateDisplayMode() {
      return FlowKt.asStateFlow(this._dateDisplayMode);
   }

   @NotNull
   @Override
   public StateFlow<Bes2BuiTimeDisplayMode> getTimeDisplayMode() {
      return FlowKt.asStateFlow(this._timeDisplayMode);
   }

   @NotNull
   @Override
   public StateFlow<Bes2BuiPurionBatteryChargeState> getPurionBatteryChargeState() {
      return FlowKt.asStateFlow(this._purionBatteryChargeState);
   }

   @NotNull
   @Override
   public StateFlow<Byte> getNyonBatteryChargeValue() {
      return FlowKt.asStateFlow(this._nyonBatteryChargeValue);
   }

   @NotNull
   @Override
   public StateFlow<Semver> getFrontendSoftwareVersion() {
      return FlowKt.asStateFlow(this._frontendSoftwareVersion);
   }

   @NotNull
   @Override
   public StateFlow<Semver> getMapSoftwareVersion() {
      return FlowKt.asStateFlow(this._mapSoftwareVersion);
   }

   @NotNull
   @Override
   public StateFlow<UInt> getTripTime() {
      return FlowKt.asStateFlow(this._tripTime);
   }

   @NotNull
   @Override
   public StateFlow<Double> getTripDistance() {
      return FlowKt.asStateFlow(this._tripDistance);
   }

   @NotNull
   @Override
   public StateFlow<Double> getMaxSpeed() {
      return FlowKt.asStateFlow(this._maxSpeed);
   }

   @Override
   protected void doInit() {
      super.doInit();
      this.registerDataPoint(new UdsDataPointMapping<>(this._language2xx, this.getBase().getLanguage2xx(), SetsKt.plus(this.bui25xSet, this.bui21xSet)));
      MutableStateFlow serviceDp = this._language3xx;
      Bes2UdsDataPoint.IReadable udsDefinition = this.getBase().getLanguage3xx();
      Bes2ComponentType[] supportedComponentTypes = new Bes2ComponentType[]{Bes2ComponentType.COMP_BUI330, Bes2ComponentType.COMP_BUI350};
      this.registerDataPoint(new UdsDataPointMapping(serviceDp, udsDefinition, SetsKt.setOf(supportedComponentTypes)));
      this.registerDataPoint(
         new UdsDataPointMapping<>(
            this._distanceUnit2xx,
            this.getBase().getDistanceUnit2xx(),
            SetsKt.plus(SetsKt.plus(SetsKt.plus(this.bui25xSet, this.bui21xSet), Bes2ComponentType.COMP_BUI330), Bes2ComponentType.COMP_BUI350)
         )
      );
      serviceDp = this._distanceUnit3xx;
      udsDefinition = this.getBase().getDistanceUnit3xx();
      supportedComponentTypes = new Bes2ComponentType[]{Bes2ComponentType.COMP_BUI330, Bes2ComponentType.COMP_BUI350};
      this.registerDataPoint(new UdsDataPointMapping(serviceDp, udsDefinition, SetsKt.setOf(supportedComponentTypes)));
      this.registerDataPoint(
         new UdsDataPointMapping<>(
            this._dateTime,
            this.getBase().getDateTime(),
            SetsKt.plus(SetsKt.plus(SetsKt.plus(this.bui25xSet, Bes2ComponentType.COMP_BUI330), this.bui27xSet), Bes2ComponentType.COMP_BUI350)
         )
      );
      this.registerDataPoint(
         new UdsDataPointMapping<>(this._dateDisplayMode, this.getBase().getDateDisplayMode(), SetsKt.plus(this.bui25xSet, Bes2ComponentType.COMP_BUI330))
      );
      this.registerDataPoint(
         new UdsDataPointMapping<>(this._timeDisplayMode, this.getBase().getTimeDisplayMode(), SetsKt.plus(this.bui25xSet, Bes2ComponentType.COMP_BUI330))
      );
      this.registerDataPoint(new UdsDataPointMapping<>(this._purionBatteryChargeState, this.getBase().getPurionBatteryChargeState(), this.bui21xSet));
      this.registerDataPoint(
         new UdsDataPointMapping<>(
            this._nyonBatteryChargeValue, this.getBase().getNyonBatteryChargeValue(), SetsKt.plus(this.bui27xSet, Bes2ComponentType.COMP_BUI350)
         )
      );
      this.registerDataPoint(new UdsDataPointMapping<>(this._frontendSoftwareVersion, this.getBase().getFrontendSoftwareVersion(), this.bui27xSet));
      this.registerDataPoint(
         new UdsDataPointMapping<>(this._mapSoftwareVersion, this.getBase().getMapSoftwareVersion(), SetsKt.plus(this.bui27xSet, Bes2ComponentType.COMP_BUI350))
      );
      this.registerDataPoint(new UdsDataPointMapping<>(this._tripTime, this.getBase().getTripTime(), this.bui25xSet));
      this.registerDataPoint(new UdsDataPointMapping<>(this._tripDistance, this.getBase().getTripDistance(), SetsKt.plus(this.bui21xSet, this.bui25xSet)));
      this.registerDataPoint(
         new UdsDataPointMapping<>(
            this._maxSpeed,
            this.getBase().getMaxSpeed(),
            SetsKt.plus(SetsKt.plus(SetsKt.plus(this.bui25xSet, this.bui27xSet), Bes2ComponentType.COMP_BUI350), Bes2ComponentType.COMP_BUI330)
         )
      );
   }

   @Override
   public void onBes2BikeConnected() {
      Short pid = this.bes2BikeConnectionStateService.getBes2Pid().getValue();
      if (pid != null) {
         BuiDevice device = BuiDevice.fromPid(pid);
         KotlinBruecke.BuildersKt_launch$default(this.getScope(), this.getIo(), null, new Bes2BuiAdapterImpl.onBes2BikeConnected$1(device, this, null), 2, null);
      }
   }

   @Override
   public boolean skipAuthenticate(@Nullable String productCode) {
      return productCode != null ? KotlinBruecke.StringsKt_startsWith$default(productCode, "CUI", false, 2, null) : false;
   }

   @Override
   public void onBes2BikeDisconnected() {
      super.onBes2BikeDisconnected();
      this._onBoardCondition.setValue(false);
   }

   // $VF: Extended synchronized range to monitorexit
   private final void onConnectedInApplication() {
      synchronized (this.getCurrentReadContextMutex()) {
         Job launchJob = KotlinBruecke.BuildersKt_launch$default(
            this.getScope(), this.getCurrentReadContext().plus(this.getIo()), null, new Bes2BuiAdapterImpl.onConnectedInApplication$1$1(this, null), 2, null
         );
      }
   }

   private final Object doBaudrateCheck(Continuation<? super Unit> $completion) {
      Bes2BuiAdapterImpl.doBaudrateCheck$1 $continuation;
      label36: {
         if ($completion instanceof Bes2BuiAdapterImpl.doBaudrateCheck$1) {
            $continuation = (Bes2BuiAdapterImpl.doBaudrateCheck$1)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label36;
            }
         }

         $continuation = new Bes2BuiAdapterImpl.doBaudrateCheck$1(this, $completion);
      }

      Object $result = $continuation.result;
      Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Object baudRateResult;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            Short pid = this.bes2BikeConnectionStateService.getBes2Pid().getValue();
            BuiDevice deviceRaw;
            if (pid != null) {
               short it = pid.shortValue();
               deviceRaw = BuiDevice.fromPid((short)it);
            } else {
               deviceRaw = null;
            }

            BuiDevice device = deviceRaw;
            if (device != BuiDevice.BUI25X_APP && device != BuiDevice.BUI21X_APP && device != BuiDevice.BUI270_APP) {
               return Unit.INSTANCE;
            }

            Bes2GatewaySharedView gateway = this.getGateway();
            Bes2UdsDataPoint.ICallable canInterfaceControl = this.getBase().getCanInterfaceControl();
            Bes2CanBaudRate baudRate = Bes2CanBaudRate.BAUD_500k;
            $continuation.label = 1;
            baudRateResult = gateway.call(canInterfaceControl, baudRate, $continuation);
            if (baudRateResult == coroutineSuspended) {
               return coroutineSuspended;
            }
            break;
         case 1:
            ResultKt.throwOnFailure($result);
            baudRateResult = $result;
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      ((Either)baudRateResult).handle(EitherUtils.log(LOGGER, "Error setting baud rate"), lp$0 -> Bes2BuiAdapterImpl.doBaudrateCheck$lambda$2((com.bosch.ebike.diagnostic.service.bes2.data.Bes2CanBaudRate)lp$0));
      return Unit.INSTANCE;
   }

   @Override
   public void logComponentInformation() {
      LOGGER.info("BUI: {} | {}", this.getSerialNumber().getValue(), this.getProductCode().getValue());
   }

   private final void startOnboardConditionPolling() {
      KotlinBruecke.BuildersKt_launch$default(
         this.getScope(), this.getCurrentReadContext().plus(this.getIo()), null, new Bes2BuiAdapterImpl.startOnboardConditionPolling$1(this, null), 2, null
      );
   }

   @NotNull
   @Override
   protected Bes2Device getObcDeviceType(@Nullable String productCode) {
      return Intrinsics.areEqual(productCode, "BUI350") ? Bes2Device.BUI350 : Bes2Device.BUI330;
   }

   @Nullable
   @Override
   protected Object doFblInitialization(@NotNull Continuation<? super Unit> $completion) {
      return Unit.INSTANCE;
   }

   @Nullable
   @Override
   protected Object doFblIdentificationReading(@NotNull Continuation<? super Unit> $completion) {
      Short pid = this.bes2BikeConnectionStateService.getBes2Pid().getValue();
      if (pid != null) {
         BuiDevice device = BuiDevice.fromPid(pid);
         switch (device == null ? -1 : Bes2BuiAdapterImpl.WhenMappings.$EnumSwitchMapping$0[device.ordinal()]) {
            case 1:
            case 2:
               Object bootloader21xResult = this.onBui21xConnectedInBootloader($completion);
               if (bootloader21xResult == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                  return bootloader21xResult;
               }

               return Unit.INSTANCE;
            case 3:
               Object bootloader25xResult = this.onBui25xConnectedInBootloader($completion);
               if (bootloader25xResult == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                  return bootloader25xResult;
               }

               return Unit.INSTANCE;
            case 4:
            case 5:
            case 6:
            case 7:
               this.onBui27xConnectedInBootloader();
               break;
            case 8:
               Object bootloader33xResult = this.onBui33xConnectedInBootloader($completion);
               if (bootloader33xResult == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                  return bootloader33xResult;
               }

               return Unit.INSTANCE;
            case 9:
               Object bootloader35xResult = this.onBui35xConnectedInBootloader($completion);
               if (bootloader35xResult == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                  return bootloader35xResult;
               }

               return Unit.INSTANCE;
         }
      }

      return Unit.INSTANCE;
   }

   private final Object onBui21xConnectedInBootloader(Continuation<? super Unit> $completion) {
      Bes2BuiAdapterImpl.onBui21xConnectedInBootloader$1 $continuation;
      label64: {
         if ($completion instanceof Bes2BuiAdapterImpl.onBui21xConnectedInBootloader$1) {
            $continuation = (Bes2BuiAdapterImpl.onBui21xConnectedInBootloader$1)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label64;
            }
         }

         $continuation = new Bes2BuiAdapterImpl.onBui21xConnectedInBootloader$1(this, $completion);
      }

      Object coroutineSuspended;
      label75: {
         label53: {
            label52: {
               Object $result = $continuation.result;
               coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch ($continuation.label) {
                  case 0:
                     ResultKt.throwOnFailure($result);
                     MutableStateFlow $this$update$iv = this.get_openRequestCount();

                     Object prevValue$iv;
                     Object nextValue$iv;
                     do {
                        prevValue$iv = $this$update$iv.getValue();
                        int it$iv = ((Number)prevValue$iv).intValue();
                        nextValue$iv = Boxing.boxInt(it$iv + 5);
                     } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));

                     UdsDataPointMapping componentTypeMapping = this.getFblComponentTypeMapping();
                     Bes2ComponentType componentType = Bes2ComponentType.COMP_BUI210;
                     $continuation.L$0 = this;
                     $continuation.label = 1;
                     if (this.readFromEepromWithFallback$k_pLkZQ((short)76, componentTypeMapping, componentType, $continuation) == coroutineSuspended) {
                        return coroutineSuspended;
                     }
                     break;
                  case 1:

                     ResultKt.throwOnFailure($result);
                     break;
                  case 2:

                     ResultKt.throwOnFailure($result);
                     break label52;
                  case 3:

                     ResultKt.throwOnFailure($result);
                     break label53;
                  case 4:

                     ResultKt.throwOnFailure($result);
                     break label75;
                  case 5:
                     ResultKt.throwOnFailure($result);
                     return Unit.INSTANCE;
                  default:
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               UdsDataPointMapping softwareVersionMapping = this.getFblSoftwareVersionMapping();
               $continuation.L$0 = this;
               $continuation.label = 2;
               if (this.readFromEeprom$_TFR7lA((short)75, softwareVersionMapping, $continuation) == coroutineSuspended) {
                  return coroutineSuspended;
               }
            }

            UdsDataPointMapping hardwareVersionMapping = this.getFblHardwareVersionMapping();
            $continuation.L$0 = this;
            $continuation.label = 3;
            if (this.readFromEeprom$_TFR7lA((short)69, hardwareVersionMapping, $continuation) == coroutineSuspended) {
               return coroutineSuspended;
            }
         }

         UdsDataPointMapping serialNumberMapping = this.getFblSerialNumberMapping();
         $continuation.L$0 = this;
         $continuation.label = 4;
         if (this.readFromEeprom$_TFR7lA((short)53, serialNumberMapping, $continuation) == coroutineSuspended) {
            return coroutineSuspended;
         }
      }

      UdsDataPointMapping partNumberMapping = this.getFblPartNumberMapping();
      $continuation.L$0 = null;
      $continuation.label = 5;
      return this.readFromEeprom$_TFR7lA((short)91, partNumberMapping, $continuation) == coroutineSuspended ? coroutineSuspended : Unit.INSTANCE;
   }

   private final Object onBui25xConnectedInBootloader(Continuation<? super Unit> $completion) {
      Bes2BuiAdapterImpl.onBui25xConnectedInBootloader$1 $continuation;
      label60: {
         if ($completion instanceof Bes2BuiAdapterImpl.onBui25xConnectedInBootloader$1) {
            $continuation = (Bes2BuiAdapterImpl.onBui25xConnectedInBootloader$1)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label60;
            }
         }

         $continuation = new Bes2BuiAdapterImpl.onBui25xConnectedInBootloader$1(this, $completion);
      }

      label70: {
         Object coroutineSuspended;
         label51: {
            label50: {
               Object $result = $continuation.result;
               coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch ($continuation.label) {
                  case 0:
                     ResultKt.throwOnFailure($result);
                     MutableStateFlow $this$update$iv = this.get_openRequestCount();

                     Object prevValue$iv;
                     Object nextValue$iv;
                     do {
                        prevValue$iv = $this$update$iv.getValue();
                        int it$iv = ((Number)prevValue$iv).intValue();
                        nextValue$iv = Boxing.boxInt(it$iv + 4);
                     } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));

                     UdsDataPointMapping softwareVersionMapping = this.getFblSoftwareVersionMapping();
                     Semver fallbackSoftwareVersion = new Semver("0.0.0+0");
                     $continuation.L$0 = this;
                     $continuation.label = 1;
                     if (this.readFromEepromWithFallback$k_pLkZQ((short)75, softwareVersionMapping, fallbackSoftwareVersion, $continuation) == coroutineSuspended) {
                        return coroutineSuspended;
                     }
                     break;
                  case 1:

                     ResultKt.throwOnFailure($result);
                     break;
                  case 2:

                     ResultKt.throwOnFailure($result);
                     break label50;
                  case 3:

                     ResultKt.throwOnFailure($result);
                     break label51;
                  case 4:

                     ResultKt.throwOnFailure($result);
                     break label70;
                  default:
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               UdsDataPointMapping hardwareVersionMapping = this.getFblHardwareVersionMapping();
               $continuation.L$0 = this;
               $continuation.label = 2;
               if (this.readFromEeprom$_TFR7lA((short)69, hardwareVersionMapping, $continuation) == coroutineSuspended) {
                  return coroutineSuspended;
               }
            }

            UdsDataPointMapping serialNumberMapping = this.getFblSerialNumberMapping();
            $continuation.L$0 = this;
            $continuation.label = 3;
            if (this.readFromEeprom$_TFR7lA((short)53, serialNumberMapping, $continuation) == coroutineSuspended) {
               return coroutineSuspended;
            }
         }

         UdsDataPointMapping partNumberMapping = this.getFblPartNumberMapping();
         $continuation.L$0 = this;
         $continuation.label = 4;
         if (this.readFromEeprom$_TFR7lA((short)91, partNumberMapping, $continuation) == coroutineSuspended) {
            return coroutineSuspended;
         }
      }

      if (Intrinsics.areEqual(this.getHardwareVersion().getValue(), new Semver("0.0.2+2"))) {
         this.getComponentTypeMapping().getServiceDp().setValue(Bes2ComponentType.COMP_BUI251);
      } else {
         this.getComponentTypeMapping().getServiceDp().setValue(Bes2ComponentType.COMP_BUI250);
      }

      return Unit.INSTANCE;
   }

   private final void onBui27xConnectedInBootloader() {
      this.getComponentTypeMapping().getServiceDp().setValue(Bes2ComponentType.COMP_BUI270);
   }

   private final Object onBui33xConnectedInBootloader(Continuation<? super Unit> $completion) {
      Bes2BuiAdapterImpl.onBui33xConnectedInBootloader$1 $continuation;
      label27: {
         if ($completion instanceof Bes2BuiAdapterImpl.onBui33xConnectedInBootloader$1) {
            $continuation = (Bes2BuiAdapterImpl.onBui33xConnectedInBootloader$1)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label27;
            }
         }

         $continuation = new Bes2BuiAdapterImpl.onBui33xConnectedInBootloader$1(this, $completion);
      }

      Object $result = $continuation.result;
      Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            this.getComponentTypeMapping().getServiceDp().setValue(Bes2ComponentType.COMP_BUI330);
            UdsDataPointMapping softwareVersionMapping = this.getSoftwareVersionMapping();
            $continuation.L$0 = this;
            $continuation.label = 1;
            if (this.readUdsDataPoint(softwareVersionMapping, $continuation) == coroutineSuspended) {
               return coroutineSuspended;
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

      UdsDataPointMapping hardwareVersionMapping = this.getHardwareVersionMapping();
      $continuation.L$0 = null;
      $continuation.label = 2;
      return this.readUdsDataPoint(hardwareVersionMapping, $continuation) == coroutineSuspended ? coroutineSuspended : Unit.INSTANCE;
   }

   private final Object onBui35xConnectedInBootloader(Continuation<? super Unit> $completion) {
      Bes2BuiAdapterImpl.onBui35xConnectedInBootloader$1 $continuation;
      label39: {
         if ($completion instanceof Bes2BuiAdapterImpl.onBui35xConnectedInBootloader$1) {
            $continuation = (Bes2BuiAdapterImpl.onBui35xConnectedInBootloader$1)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label39;
            }
         }

         $continuation = new Bes2BuiAdapterImpl.onBui35xConnectedInBootloader$1(this, $completion);
      }

      Object coroutineSuspended;
      label31: {
         Object $result = $continuation.result;
         coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch ($continuation.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               this.getComponentTypeMapping().getServiceDp().setValue(Bes2ComponentType.COMP_BUI350);
               Bes2GatewaySharedView gateway = this.getGateway();
               Bes2UdsDataPoint.ICallable enterSession = this.getBase().getEnterSession();
               UdsSession session = UdsSession.EXTENDED_SESSION;
               $continuation.L$0 = this;
               $continuation.label = 1;
               if (gateway.call(enterSession, session, $continuation) == coroutineSuspended) {
                  return coroutineSuspended;
               }
               break;
            case 1:

               ResultKt.throwOnFailure($result);
               break;
            case 2:

               ResultKt.throwOnFailure($result);
               break label31;
            case 3:
               ResultKt.throwOnFailure($result);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         UdsDataPointMapping softwareVersionMapping = this.getSoftwareVersionMapping();
         $continuation.L$0 = this;
         $continuation.label = 2;
         if (this.readUdsDataPoint(softwareVersionMapping, $continuation) == coroutineSuspended) {
            return coroutineSuspended;
         }
      }

      UdsDataPointMapping hardwareVersionMapping = this.getHardwareVersionMapping();
      $continuation.L$0 = null;
      $continuation.label = 3;
      return this.readUdsDataPoint(hardwareVersionMapping, $continuation) == coroutineSuspended ? coroutineSuspended : Unit.INSTANCE;
   }

   private static final void doBaudrateCheck$lambda$2(Bes2CanBaudRate it) {
      LOGGER.debug("Setting baud rate result: {}", it);
   }

   public static final Object access$doOnBootloaderConnected(Bes2BuiAdapterImpl $this, Continuation $completion) {
      return $this.doOnBootloaderConnected($completion);
   }

   public static final void access$onConnectedInApplication(Bes2BuiAdapterImpl $this) {
      $this.onConnectedInApplication();
   }

   public static final Object access$doBaudrateCheck(Bes2BuiAdapterImpl $this, Continuation $completion) {
      return $this.doBaudrateCheck($completion);
   }

   public static final Object access$readUdsDataPoint(Bes2BuiAdapterImpl $this, UdsDataPointMapping mapping, Continuation $completion) {
      return $this.readUdsDataPoint(mapping, $completion);
   }

   public static final UdsDataPointMapping access$getOnBoardConditionMapping$p(Bes2BuiAdapterImpl $this) {
      return $this.onBoardConditionMapping;
   }

   public static final Object access$onBui21xConnectedInBootloader(Bes2BuiAdapterImpl $this, Continuation $completion) {
      return $this.onBui21xConnectedInBootloader($completion);
   }

   public static final Object access$onBui25xConnectedInBootloader(Bes2BuiAdapterImpl $this, Continuation $completion) {
      return $this.onBui25xConnectedInBootloader($completion);
   }

   public static final Object access$onBui33xConnectedInBootloader(Bes2BuiAdapterImpl $this, Continuation $completion) {
      return $this.onBui33xConnectedInBootloader($completion);
   }

   public static final Object access$onBui35xConnectedInBootloader(Bes2BuiAdapterImpl $this, Continuation $completion) {
      return $this.onBui35xConnectedInBootloader($completion);
   }

   public static final Object access$doOnApplicationConnected(Bes2BuiAdapterImpl $this, Continuation $completion) {
      return $this.doOnApplicationConnected($completion);
   }

   public static final void access$startOnboardConditionPolling(Bes2BuiAdapterImpl $this) {
      $this.startOnboardConditionPolling();
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/Bes2BuiAdapterImpl$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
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

   @DebugMetadata(
      f = "Bes2BuiAdapterImpl.kt",
      l = 186,
      i = {},
      s = {},
      n = {},
      m = "doBaudrateCheck",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.Bes2BuiAdapterImpl"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class doBaudrateCheck$1 extends ContinuationImpl {
      Object result;
      final Bes2BuiAdapterImpl this$0;
      int label;

      doBaudrateCheck$1(Bes2BuiAdapterImpl this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return Bes2BuiAdapterImpl.access$doBaudrateCheck(this.this$0, this);
      }
   }

   @DebugMetadata(
      f = "Bes2BuiAdapterImpl.kt",
      l = 154,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.Bes2BuiAdapterImpl$onBes2BikeConnected$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class onBes2BikeConnected$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
      int label;
      final BuiDevice $device;
      final Bes2BuiAdapterImpl this$0;

      onBes2BikeConnected$1(BuiDevice $device, Bes2BuiAdapterImpl $receiver, Continuation $completion) {
         super(2, $completion);
         this.$device = $device;
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               if (!this.$device.isBootloaderMode()) {
                  Bes2BuiAdapterImpl.access$onConnectedInApplication(this.this$0);
               } else {
                  Bes2BuiAdapterImpl adapter = this.this$0;
                  Continuation continuation = this;
                  this.label = 1;
                  if (Bes2BuiAdapterImpl.access$doOnBootloaderConnected(adapter, continuation) == coroutineSuspended) {
                     return coroutineSuspended;
                  }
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
         return (Continuation)new Bes2BuiAdapterImpl.onBes2BikeConnected$1(this.$device, this.this$0, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
         return ((Bes2BuiAdapterImpl.onBes2BikeConnected$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "Bes2BuiAdapterImpl.kt",
      l = {233, 234, 235, 236, 237},
      i = {0, 1, 2, 3},
      s = {"L$0", "L$0", "L$0", "L$0"},
      n = {"this", "this", "this", "this"},
      m = "onBui21xConnectedInBootloader",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.Bes2BuiAdapterImpl"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class onBui21xConnectedInBootloader$1 extends ContinuationImpl {
      Object L$0;
      Object result;
      final Bes2BuiAdapterImpl this$0;
      int label;

      onBui21xConnectedInBootloader$1(Bes2BuiAdapterImpl this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return Bes2BuiAdapterImpl.access$onBui21xConnectedInBootloader(this.this$0, this);
      }
   }

   @DebugMetadata(
      f = "Bes2BuiAdapterImpl.kt",
      l = {246, 247, 248, 249},
      i = {0, 1, 2, 3},
      s = {"L$0", "L$0", "L$0", "L$0"},
      n = {"this", "this", "this", "this"},
      m = "onBui25xConnectedInBootloader",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.Bes2BuiAdapterImpl"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class onBui25xConnectedInBootloader$1 extends ContinuationImpl {
      Object L$0;
      Object result;
      final Bes2BuiAdapterImpl this$0;
      int label;

      onBui25xConnectedInBootloader$1(Bes2BuiAdapterImpl this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return Bes2BuiAdapterImpl.access$onBui25xConnectedInBootloader(this.this$0, this);
      }
   }

   @DebugMetadata(
      f = "Bes2BuiAdapterImpl.kt",
      l = {264, 265},
      i = 0,
      s = "L$0",
      n = "this",
      m = "onBui33xConnectedInBootloader",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.Bes2BuiAdapterImpl"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class onBui33xConnectedInBootloader$1 extends ContinuationImpl {
      Object L$0;
      Object result;
      final Bes2BuiAdapterImpl this$0;
      int label;

      onBui33xConnectedInBootloader$1(Bes2BuiAdapterImpl this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return Bes2BuiAdapterImpl.access$onBui33xConnectedInBootloader(this.this$0, this);
      }
   }

   @DebugMetadata(
      f = "Bes2BuiAdapterImpl.kt",
      l = {270, 271, 272},
      i = {0, 1},
      s = {"L$0", "L$0"},
      n = {"this", "this"},
      m = "onBui35xConnectedInBootloader",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.Bes2BuiAdapterImpl"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class onBui35xConnectedInBootloader$1 extends ContinuationImpl {
      Object L$0;
      Object result;
      final Bes2BuiAdapterImpl this$0;
      int label;

      onBui35xConnectedInBootloader$1(Bes2BuiAdapterImpl this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return Bes2BuiAdapterImpl.access$onBui35xConnectedInBootloader(this.this$0, this);
      }
   }

   @DebugMetadata(
      f = "Bes2BuiAdapterImpl.kt",
      l = {175, 176},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.Bes2BuiAdapterImpl$onConnectedInApplication$1$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class onConnectedInApplication$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
      int label;
      final Bes2BuiAdapterImpl this$0;

      onConnectedInApplication$1$1(Bes2BuiAdapterImpl $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         label17: {
            Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  Bes2BuiAdapterImpl applicationAdapter = this.this$0;
                  Continuation continuation = this;
                  this.label = 1;
                  if (Bes2BuiAdapterImpl.access$doOnApplicationConnected(applicationAdapter, continuation) == coroutineSuspended) {
                     return coroutineSuspended;
                  }
                  break;
               case 1:
                  ResultKt.throwOnFailure($result);
                  break;
               case 2:
                  ResultKt.throwOnFailure($result);
                  break label17;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            Bes2BuiAdapterImpl baudRateAdapter = this.this$0;
            Continuation baudRateContinuation = this;
            this.label = 2;
            if (Bes2BuiAdapterImpl.access$doBaudrateCheck(baudRateAdapter, baudRateContinuation) == coroutineSuspended) {
               return coroutineSuspended;
            }
         }

         Bes2BuiAdapterImpl.access$startOnboardConditionPolling(this.this$0);
         return Unit.INSTANCE;
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return (Continuation)new Bes2BuiAdapterImpl.onConnectedInApplication$1$1(this.this$0, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
         return ((Bes2BuiAdapterImpl.onConnectedInApplication$1$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "Bes2BuiAdapterImpl.kt",
      l = {200, 201},
      i = {0, 1},
      s = {"L$0", "L$0"},
      n = {"$this$launch", "$this$launch"},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.Bes2BuiAdapterImpl$startOnboardConditionPolling$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class startOnboardConditionPolling$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
      int label;
      private Object L$0;
      final Bes2BuiAdapterImpl this$0;

      startOnboardConditionPolling$1(Bes2BuiAdapterImpl $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         CoroutineScope $this$launch;
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               $this$launch = (CoroutineScope)this.L$0;
               break;
            case 1:
               $this$launch = (CoroutineScope)this.L$0;
               ResultKt.throwOnFailure($result);
               long initialPollingDelayMs = this.this$0.getSettings().get(Setting.Bes2BuiOnboardConditionPollingMs).longValue();
               Continuation initialDelayContinuation = this;
               this.L$0 = $this$launch;
               this.label = 2;
               if (DelayKt.delay(initialPollingDelayMs, initialDelayContinuation) == coroutineSuspended) {
                  return coroutineSuspended;
               }
               break;
            case 2:
               $this$launch = (CoroutineScope)this.L$0;
               ResultKt.throwOnFailure($result);
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         while (CoroutineScopeKt.isActive($this$launch)) {
            Bes2BuiAdapterImpl adapter = this.this$0;
            UdsDataPointMapping onBoardConditionMapping = Bes2BuiAdapterImpl.access$getOnBoardConditionMapping$p(this.this$0);
            Continuation readContinuation = this;
            this.L$0 = $this$launch;
            this.label = 1;
            if (Bes2BuiAdapterImpl.access$readUdsDataPoint(adapter, onBoardConditionMapping, readContinuation) == coroutineSuspended) {
               return coroutineSuspended;
            }

            long pollingDelayMs = this.this$0.getSettings().get(Setting.Bes2BuiOnboardConditionPollingMs).longValue();
            Continuation delayContinuation = this;
            this.L$0 = $this$launch;
            this.label = 2;
            if (DelayKt.delay(pollingDelayMs, delayContinuation) == coroutineSuspended) {
               return coroutineSuspended;
            }
         }

         return Unit.INSTANCE;
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         Bes2BuiAdapterImpl.startOnboardConditionPolling$1 continuation = new Bes2BuiAdapterImpl.startOnboardConditionPolling$1(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation)continuation;
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
         return ((Bes2BuiAdapterImpl.startOnboardConditionPolling$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   // $FF: synthetic class
   // REKONSTRUIERT aus Bytecode: Kotlin-WhenMappings
   public static final class WhenMappings {
      private WhenMappings() {
      }

      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] mapping = new int[com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.communication.uds.BuiDevice.values().length];
         mapping[com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.communication.uds.BuiDevice.BUI21X_FBL.ordinal()] = 1;
         mapping[com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.communication.uds.BuiDevice.COBI_EAIR_FBL.ordinal()] = 2;
         mapping[com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.communication.uds.BuiDevice.BUI25X_FBL.ordinal()] = 3;
         mapping[com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.communication.uds.BuiDevice.BUI270_FBL.ordinal()] = 4;
         mapping[com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.communication.uds.BuiDevice.BUI270_STO.ordinal()] = 5;
         mapping[com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.communication.uds.BuiDevice.BUI275_FBL.ordinal()] = 6;
         mapping[com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.communication.uds.BuiDevice.BUI275_STO.ordinal()] = 7;
         mapping[com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.communication.uds.BuiDevice.BUI330_FBL.ordinal()] = 8;
         mapping[com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.communication.uds.BuiDevice.BUI350_FBL.ordinal()] = 9;
         $EnumSwitchMapping$0 = mapping;
      }
   }
}
