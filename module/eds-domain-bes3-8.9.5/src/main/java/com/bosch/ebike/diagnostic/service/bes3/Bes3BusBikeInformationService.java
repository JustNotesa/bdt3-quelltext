package com.bosch.ebike.diagnostic.service.bes3;

import com.bosch.ebike.bes3.messagebus.BleConnectionStateEnumType.BleConnectionStateEnum;
import com.bosch.ebike.diagnostic.base.domain.bike.service.bike.BikeInformationService;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Bike;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Diagnosable;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.CanEShift;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Component;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.MainUseCase;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ThirdPartyComponent;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ThirdPartyDeviceInfo;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.AntiLockBrakeSystem;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.ConnectModule;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.HeadUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl.RemoteControlDataPoints;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ble.BleDevice;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.bus.Event;
import com.bosch.ebike.diagnostic.common.bus.ParticipantMixin;
import com.bosch.ebike.diagnostic.common.bus.legacy.BusFlowKt;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.data.EConnectedState;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.communication.bike3.messagebus.api.MessageBusSchedulerService;
import com.bosch.ebike.diagnostic.service.bes3.bike.Bes3BasAdapter;
import com.bosch.ebike.diagnostic.service.bes3.bike.Bes3Bbp1Adapter;
import com.bosch.ebike.diagnostic.service.bes3.bike.Bes3Bbp2Adapter;
import com.bosch.ebike.diagnostic.service.bes3.bike.Bes3Bbp3Adapter;
import com.bosch.ebike.diagnostic.service.bes3.bike.Bes3BcmAdapter;
import com.bosch.ebike.diagnostic.service.bes3.bike.Bes3BduAdapter;
import com.bosch.ebike.diagnostic.service.bes3.bike.Bes3BhuAdapter;
import com.bosch.ebike.diagnostic.service.bes3.bike.Bes3BikeAdapter;
import com.bosch.ebike.diagnostic.service.bes3.bike.Bes3BrcAdapter;
import com.google.inject.Provider;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinbruecke.KotlinBruecke;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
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
   d1 = "\u0000\u00a0\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 B2\u00020\u00012\u00020\u0002:\u0001BBm\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0019\u0012\u0006\u0010\u001a\u001a\u00020\u001b\u00a2\u0006\u0002\u0010\u001cJ\b\u00105\u001a\u000206H\u0014J\u000e\u00107\u001a\b\u0012\u0004\u0012\u00020*0)H\u0002J\u000e\u00108\u001a\b\u0012\u0004\u0012\u00020*0)H\u0002J\f\u00109\u001a\b\u0012\u0004\u0012\u00020*0)J\u0012\u0010:\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030;0)H\u0002J \u0010<\u001a\u000206*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0)0=2\u0006\u0010>\u001a\u00020?H\u0002J\u0018\u0010@\u001a\b\u0012\u0004\u0012\u00020*0)*\b\u0012\u0004\u0012\u00020*0)H\u0002J\u0018\u0010A\u001a\b\u0012\u0004\u0012\u00020*0)*\b\u0012\u0004\u0012\u00020*0)H\u0002R\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001f0#8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b$\u0010%R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b'\u0010!R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010(\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0)0\u001e\u00a2\u0006\b\n\u0000\u001a\u0004\b+\u0010!R\u001d\u0010,\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0)0\u001e\u00a2\u0006\b\n\u0000\u001a\u0004\b-\u0010!R\u001d\u0010.\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0)0\u001e\u00a2\u0006\b\n\u0000\u001a\u0004\b/\u0010!R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u00100\u001a\b\u0012\u0004\u0012\u0002010\u001e8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b2\u0010!R\u001a\u00103\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b4\u0010!\u00a8\u0006C",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes3/Bes3BusBikeInformationService;",
         "Lcom/bosch/ebike/diagnostic/service/bes3/Bes3BaseBikeInformationService;",
         "Lcom/bosch/ebike/diagnostic/base/domain/bike/service/bike/BikeInformationService;",
         "bike",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/Bes3BikeAdapter;",
         "bus",
         "Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
         "mixinProvider",
         "Lcom/google/inject/Provider;",
         "Lcom/bosch/ebike/diagnostic/common/bus/ParticipantMixin;",
         "messageBusSchedulerService",
         "Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/MessageBusSchedulerService;",
         "brc",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/Bes3BrcAdapter;",
         "bdu",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/Bes3BduAdapter;",
         "bbp1",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/Bes3Bbp1Adapter;",
         "bbp2",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/Bes3Bbp2Adapter;",
         "bbp3",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/Bes3Bbp3Adapter;",
         "bas",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/Bes3BasAdapter;",
         "bhu",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/Bes3BhuAdapter;",
         "bcm",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/Bes3BcmAdapter;",
         "(Lcom/bosch/ebike/diagnostic/service/bes3/bike/Bes3BikeAdapter;Lcom/bosch/ebike/diagnostic/common/bus/Bus;Lcom/google/inject/Provider;Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/MessageBusSchedulerService;Lcom/bosch/ebike/diagnostic/service/bes3/bike/Bes3BrcAdapter;Lcom/bosch/ebike/diagnostic/service/bes3/bike/Bes3BduAdapter;Lcom/bosch/ebike/diagnostic/service/bes3/bike/Bes3Bbp1Adapter;Lcom/bosch/ebike/diagnostic/service/bes3/bike/Bes3Bbp2Adapter;Lcom/bosch/ebike/diagnostic/service/bes3/bike/Bes3Bbp3Adapter;Lcom/bosch/ebike/diagnostic/service/bes3/bike/Bes3BasAdapter;Lcom/bosch/ebike/diagnostic/service/bes3/bike/Bes3BhuAdapter;Lcom/bosch/ebike/diagnostic/service/bes3/bike/Bes3BcmAdapter;)V",
         "allIssuesReadOut",
         "Lkotlinx/coroutines/flow/Flow;",
         "",
         "getAllIssuesReadOut",
         "()Lkotlinx/coroutines/flow/Flow;",
         "bikeConnected",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "getBikeConnected",
         "()Lkotlinx/coroutines/flow/StateFlow;",
         "bikeConnectedAndReadOut",
         "getBikeConnectedAndReadOut",
         "configuredComponents",
         "",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/Diagnosable;",
         "getConfiguredComponents",
         "connectedAndReadOutComponents",
         "getConnectedAndReadOutComponents",
         "connectedComponents",
         "getConnectedComponents",
         "openRequestCount",
         "",
         "getOpenRequestCount",
         "readingOutOther",
         "getReadingOutOther",
         "doInit",
         "",
         "getBikeComponents",
         "getBleDevices",
         "getConnectedComponentsNow",
         "getThirdPartyDevices",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ThirdPartyComponent;",
         "emitBikeComponents",
         "Lkotlinx/coroutines/channels/ProducerScope;",
         "context",
         "Lkotlin/coroutines/CoroutineContext;",
         "filterConnected",
         "filterConnectedAndReadOUt",
         "Companion",
         "eds-domain-bes3"
   }
)
public final class Bes3BusBikeInformationService extends Bes3BaseBikeInformationService implements BikeInformationService {
   @NotNull
   public static final Bes3BusBikeInformationService.Companion Companion = new Bes3BusBikeInformationService.Companion(null);
   @NotNull
   private final Bes3BikeAdapter bike;
   @NotNull
   private final Bus bus;
   @NotNull
   private final Provider<ParticipantMixin> mixinProvider;
   @NotNull
   private final MessageBusSchedulerService messageBusSchedulerService;
   @NotNull
   private final Bes3BrcAdapter brc;
   @NotNull
   private final Bes3BduAdapter bdu;
   @NotNull
   private final Bes3Bbp1Adapter bbp1;
   @NotNull
   private final Bes3Bbp2Adapter bbp2;
   @NotNull
   private final Bes3Bbp3Adapter bbp3;
   @NotNull
   private final Bes3BasAdapter bas;
   @NotNull
   private final Bes3BhuAdapter bhu;
   @NotNull
   private final Bes3BcmAdapter bcm;
   @NotNull
   private final Flow<Boolean> bikeConnectedAndReadOut;
   @NotNull
   private final Flow<Boolean> allIssuesReadOut;
   @NotNull
   private final Flow<List<Diagnosable>> configuredComponents;
   @NotNull
   private final Flow<List<Diagnosable>> connectedComponents;
   @NotNull
   private final Flow<List<Diagnosable>> connectedAndReadOutComponents;
   private static final Logger LOGGER = LoggerFactory.getLogger(Bes3BusBikeInformationService.class);
   public static final long KEY_EXCHANGE_DONE_DELAY_MS = 200L;

   @Inject
   public Bes3BusBikeInformationService(
      @NotNull Bes3BikeAdapter bike,
      @NotNull Bus bus,
      @NotNull Provider<ParticipantMixin> mixinProvider,
      @NotNull MessageBusSchedulerService messageBusSchedulerService,
      @NotNull Bes3BrcAdapter brc,
      @NotNull Bes3BduAdapter bdu,
      @NotNull Bes3Bbp1Adapter bbp1,
      @NotNull Bes3Bbp2Adapter bbp2,
      @NotNull Bes3Bbp3Adapter bbp3,
      @NotNull Bes3BasAdapter bas,
      @NotNull Bes3BhuAdapter bhu,
      @NotNull Bes3BcmAdapter bcm
   ) {
      super(CollectionsKt.listOf(messageBusSchedulerService), bike, brc, bdu, bbp1, bbp2, bbp3, bas, bhu, bcm);
      Intrinsics.checkNotNullParameter(bike, "bike");
      Intrinsics.checkNotNullParameter(bus, "bus");
      Intrinsics.checkNotNullParameter(mixinProvider, "mixinProvider");
      Intrinsics.checkNotNullParameter(messageBusSchedulerService, "messageBusSchedulerService");
      Intrinsics.checkNotNullParameter(brc, "brc");
      Intrinsics.checkNotNullParameter(bdu, "bdu");
      Intrinsics.checkNotNullParameter(bbp1, "bbp1");
      Intrinsics.checkNotNullParameter(bbp2, "bbp2");
      Intrinsics.checkNotNullParameter(bbp3, "bbp3");
      Intrinsics.checkNotNullParameter(bas, "bas");
      Intrinsics.checkNotNullParameter(bhu, "bhu");
      Intrinsics.checkNotNullParameter(bcm, "bcm");
      this.bike = bike;
      this.bus = bus;
      this.mixinProvider = mixinProvider;
      this.messageBusSchedulerService = messageBusSchedulerService;
      this.brc = brc;
      this.bdu = bdu;
      this.bbp1 = bbp1;
      this.bbp2 = bbp2;
      this.bbp3 = bbp3;
      this.bas = bas;
      this.bhu = bhu;
      this.bcm = bcm;
      Flow $this$map$iv = BusFlowKt.busFlow(this.bus, Bike.INSTANCE.getDataPoints().getBikeConnectedAndReadOut());
      Flow $this$unsafeTransform$iv$iv = $this$map$iv;
      this.bikeConnectedAndReadOut = new Bes3BusBikeInformationService$special$$inlined$map$1($this$unsafeTransform$iv$iv);
      $this$map$iv = BusFlowKt.busFlow(this.bus, Bike.INSTANCE.getDataPoints().getAllIssuesReadOut());
      $this$unsafeTransform$iv$iv = $this$map$iv;
      this.allIssuesReadOut = new Bes3BusBikeInformationService$special$$inlined$map$2($this$unsafeTransform$iv$iv);
      this.configuredComponents = (Flow)FlowKt.channelFlow(new Bes3BusBikeInformationService.configuredComponents$1(this, null));
      $this$map$iv = this.configuredComponents;
      $this$unsafeTransform$iv$iv = $this$map$iv;
      this.connectedComponents = (Flow)new Bes3BusBikeInformationService$special$$inlined$map$3($this$unsafeTransform$iv$iv, this);
      $this$map$iv = this.connectedComponents;
      $this$unsafeTransform$iv$iv = $this$map$iv;
      this.connectedAndReadOutComponents = (Flow)new Bes3BusBikeInformationService$special$$inlined$map$4($this$unsafeTransform$iv$iv, this);
   }

   @NotNull
   public StateFlow<Boolean> getBikeConnected() {
      return this.bike.getBikeConnected();
   }

   @NotNull
   @Override
   public Flow<Boolean> getBikeConnectedAndReadOut() {
      return this.bikeConnectedAndReadOut;
   }

   @NotNull
   public final Flow<Boolean> getAllIssuesReadOut() {
      return this.allIssuesReadOut;
   }

   @NotNull
   @Override
   public Flow<Integer> getOpenRequestCount() {
      return this.messageBusSchedulerService.getOpenRequests();
   }

   @NotNull
   @Override
   public Flow<Boolean> getReadingOutOther() {
      return FlowKt.distinctUntilChanged(FlowKt.transformLatest(this.brc.getKeyExchangePending(), new Bes3BusBikeInformationService.readingOutOther$1(null)));
   }

   @NotNull
   public final Flow<List<Diagnosable>> getConfiguredComponents() {
      return this.configuredComponents;
   }

   @NotNull
   public final Flow<List<Diagnosable>> getConnectedComponents() {
      return this.connectedComponents;
   }

   @NotNull
   public final Flow<List<Diagnosable>> getConnectedAndReadOutComponents() {
      return this.connectedAndReadOutComponents;
   }

   private final List<Diagnosable> filterConnectedAndReadOUt(List<? extends Diagnosable> $this$filterConnectedAndReadOUt) {
      Iterable $this$filter$iv = $this$filterConnectedAndReadOUt;
      Iterable $this$filterTo$iv$iv = $this$filter$iv;
      var destination$iv$iv = new ArrayList();

      for (Object element$iv$iv : $this$filterTo$iv$iv) {
         Diagnosable it = (Diagnosable)element$iv$iv;
         Diagnosable diagnosable = it;
         boolean connectedAndFullyReadOut;
         if (diagnosable instanceof Component) {
            Boolean connectedAndReadOut = this.bus.read(((Component)it).getDataPoints().getComponentConnectedAndFullyReadOut());
            connectedAndFullyReadOut = connectedAndReadOut != null ? connectedAndReadOut : false;
         } else {
            connectedAndFullyReadOut = diagnosable instanceof BleDevice
               ? Intrinsics.areEqual(this.bus.read(((BleDevice)it).getDataPoints().getReadingDataFromDevice()), false)
               : (
                  diagnosable instanceof ThirdPartyComponent
                     ? Intrinsics.areEqual(this.bus.read(((ThirdPartyComponent)it).getDataPoints().getIsConnected()), true)
                     : false
               );
         }

         if (connectedAndFullyReadOut) {
            destination$iv$iv.add(element$iv$iv);
         }
      }

      return (List<Diagnosable>)destination$iv$iv;
   }

   @NotNull
   public final List<Diagnosable> getConnectedComponentsNow() {
      return this.filterConnected(this.getBikeComponents());
   }

   private final List<Diagnosable> filterConnected(List<? extends Diagnosable> $this$filterConnected) {
      Iterable $this$filter$iv = $this$filterConnected;
      Iterable $this$filterTo$iv$iv = $this$filter$iv;
      var destination$iv$iv = new ArrayList();

      for (Object element$iv$iv : $this$filterTo$iv$iv) {
         Diagnosable it = (Diagnosable)element$iv$iv;
         Diagnosable diagnosable = it;
         if (diagnosable instanceof Component
            ? EConnectedState.Companion.isConnected(this.bus.read(((Component)it).getDataPoints().getConnectedState()))
            : (
               diagnosable instanceof BleDevice
                  ? this.bus.read(((BleDevice)it).getDataPoints().getConnectionState()) == BleConnectionStateEnum.BLE_CONNECTED
                  : (
                     diagnosable instanceof ThirdPartyComponent
                        ? Intrinsics.areEqual(this.bus.read(((ThirdPartyComponent)it).getDataPoints().getIsConnected()), true)
                        : false
                  )
            )) {
            destination$iv$iv.add(element$iv$iv);
         }
      }

      return (List<Diagnosable>)destination$iv$iv;
   }

   private final List<Diagnosable> getBikeComponents() {
      Object bikeComponents = this.bus
         .rpcSync(Bike.INSTANCE.getMethods().getGetBikeComponents())
         .orElseGet(Bes3BusBikeInformationService::getBikeComponents$lambda$6);
      Intrinsics.checkNotNullExpressionValue(bikeComponents, "bus.rpcSync(Bike.Methods\u2026)\n    mutableListOf()\n  }");
      return CollectionsKt.plus(CollectionsKt.plus((Collection<? extends Diagnosable>)bikeComponents, this.getBleDevices()), this.getThirdPartyDevices());
   }

   private final void emitBikeComponents(ProducerScope<? super List<? extends Diagnosable>> $this$emitBikeComponents, CoroutineContext context) {
      KotlinBruecke.BuildersKt_launch$default(
         this.getScope(), context, null, new Bes3BusBikeInformationService.emitBikeComponents$1($this$emitBikeComponents, this, null), 2, null
      );
   }

   private final List<Diagnosable> getBleDevices() {
      List bleDevices = this.bus.read(RemoteControl.INSTANCE.getDataPoints().getBleDevices());
      if (bleDevices == null) {
         bleDevices = CollectionsKt.emptyList();
      }

      return bleDevices;
   }

   private final List<ThirdPartyComponent<?>> getThirdPartyDevices() {
      return !Intrinsics.areEqual(this.bus.read(CanEShift.INSTANCE.getDataPoints().getIsConnected()), true)
            && !Intrinsics.areEqual(this.bus.read(CanEShift.INSTANCE.getDataPoints().getAvailableAtSomePoint()), true)
         ? CollectionsKt.emptyList()
         : CollectionsKt.listOf(CanEShift.INSTANCE);
   }

   @Override
   protected void doInit() {
      FlowKt.launchIn(
         FlowKt.onEach(BusFlowKt.busFlow(this.bus, Bike.INSTANCE.getDataPoints().getMainUseCase()), new Bes3BusBikeInformationService.doInit$1(this, null)),
         this.getScope()
      );
   }

   private static final List getBikeComponents$lambda$6(ErrorResult e) {
      EitherUtils.log(LOGGER, e, "Error getting bike components");
      return new ArrayList<>();
   }

   public static final List access$getBikeComponents(Bes3BusBikeInformationService $this) {
      return $this.getBikeComponents();
   }

   public static final Bes3BikeAdapter access$getBike$p(Bes3BusBikeInformationService $this) {
      return $this.bike;
   }

   public static final List access$filterConnected(Bes3BusBikeInformationService $this, List $receiver) {
      return $this.filterConnected($receiver);
   }

   public static final List access$filterConnectedAndReadOUt(Bes3BusBikeInformationService $this, List $receiver) {
      return $this.filterConnectedAndReadOUt($receiver);
   }

   public static final Provider access$getMixinProvider$p(Bes3BusBikeInformationService $this) {
      return $this.mixinProvider;
   }

   public static final void access$emitBikeComponents(Bes3BusBikeInformationService $this, ProducerScope $receiver, CoroutineContext context) {
      $this.emitBikeComponents($receiver, context);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\b",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/service/bes3/Bes3BusBikeInformationService$Companion;",
            "",
            "()V",
            "KEY_EXCHANGE_DONE_DELAY_MS",
            "",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "eds-domain-bes3"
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
      f = "Bes3BusBikeInformationService.kt",
      l = 175,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.bes3.Bes3BusBikeInformationService$configuredComponents$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\u008a@",
      d2 = {
            "<anonymous>",
            "",
            "Lkotlinx/coroutines/channels/ProducerScope;",
            "",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/Diagnosable;"
      }
   )
   static final class configuredComponents$1
      extends SuspendLambda
      implements Function2<ProducerScope<? super List<? extends Diagnosable>>, Continuation<? super Unit>, Object> {
      int label;
      private Object L$0;
      final Bes3BusBikeInformationService this$0;

      configuredComponents$1(Bes3BusBikeInformationService $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               ProducerScope $this$channelFlow = (ProducerScope)this.L$0;
               ParticipantMixin mixin = (ParticipantMixin)Bes3BusBikeInformationService.access$getMixinProvider$p(this.this$0).get();
               ParticipantMixin bleMixin = (ParticipantMixin)Bes3BusBikeInformationService.access$getMixinProvider$p(this.this$0).get();
               CompletableJob context = KotlinBruecke.JobKt_Job$default(null, 1, null);
               mixin.subscribeToDataPoint(
                  Bike.INSTANCE.getDataPoints().getBikeConnectedAndReadOut(),
                  new Bes3BusBikeInformationService.configuredComponents$1.$1(this.this$0, $this$channelFlow, context)
               );
               RemoteControlDataPoints brcDps = RemoteControl.INSTANCE.getDataPoints();
               invokeSuspend$subscribeDisconnectedEvents(mixin, this.this$0, $this$channelFlow, context, RemoteControl.INSTANCE);
               invokeSuspend$subscribeDisconnectedEvents(mixin, this.this$0, $this$channelFlow, context, HeadUnit.INSTANCE);
               invokeSuspend$subscribeDisconnectedEvents(mixin, this.this$0, $this$channelFlow, context, ConnectModule.INSTANCE);
               invokeSuspend$subscribeDisconnectedEvents(mixin, this.this$0, $this$channelFlow, context, DriveUnit.INSTANCE);
               invokeSuspend$subscribeDisconnectedEvents(mixin, this.this$0, $this$channelFlow, context, AntiLockBrakeSystem.INSTANCE);
               invokeSuspend$subscribeDisconnectedEvents(mixin, this.this$0, $this$channelFlow, context, Components.INSTANCE.Battery(0));
               invokeSuspend$subscribeDisconnectedEvents(mixin, this.this$0, $this$channelFlow, context, Components.INSTANCE.Battery(1));
               mixin.subscribeToDataPoint(
                  brcDps.getHeadUnitAvailableAtSomePoint(),
                  new Bes3BusBikeInformationService.configuredComponents$1.$2(this.this$0, $this$channelFlow, context)
               );
               mixin.subscribeToDataPoint(
                  brcDps.getConnectModuleAvailableAtSomePoint(),
                  new Bes3BusBikeInformationService.configuredComponents$1.$3(this.this$0, $this$channelFlow, context)
               );
               mixin.subscribeToDataPoint(
                  DriveUnit.INSTANCE.getDataPoints().getFrontAntiLockBrakeSystemAssembled(),
                  new Bes3BusBikeInformationService.configuredComponents$1.$4(this.this$0, $this$channelFlow, context)
               );
               mixin.subscribeToDataPointAndRead(
                  brcDps.getBleDevices(), new Bes3BusBikeInformationService.configuredComponents$1.$5(bleMixin, this.this$0, $this$channelFlow, context)
               );
               mixin.subscribeToDataPointAndRead(
                  CanEShift.INSTANCE.getDataPoints().getFullInfo(),
                  new Bes3BusBikeInformationService.configuredComponents$1.$6(this.this$0, $this$channelFlow, context)
               );
               Function0 awaitCloseBlock = new Bes3BusBikeInformationService.configuredComponents$1.$7(mixin, bleMixin, context);
               Continuation continuation = this;
               this.label = 1;
               if (ProduceKt.awaitClose($this$channelFlow, awaitCloseBlock, continuation) == suspended) {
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
      public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         Bes3BusBikeInformationService.configuredComponents$1 continuation = new Bes3BusBikeInformationService.configuredComponents$1(this.this$0, $completion);
         continuation.L$0 = value;
         return continuation;
      }

      @Nullable
      public final Object invoke(@NotNull ProducerScope<? super List<? extends Diagnosable>> p1, @Nullable Continuation<? super Unit> p2) {
         return ((Bes3BusBikeInformationService.configuredComponents$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      private static final void invokeSuspend$subscribeDisconnectedEvents(
         ParticipantMixin mixin,
         Bes3BusBikeInformationService this$0,
         ProducerScope<? super List<? extends Diagnosable>> $this$channelFlow,
         CompletableJob context,
         Component c
      ) {
         mixin.subscribeToDataPoint(
            c.getDataPoints().getConnectedState(),
            new Bes3BusBikeInformationService.configuredComponents$1.subscribeDisconnectedEvents$1(this$0, $this$channelFlow, context)
         );
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005",
         d2 = {"<anonymous>", "", "it", "", "invoke", "(Ljava/lang/Boolean;)V"}
      )
      static final class $1 extends Lambda implements Function1 {
         final Bes3BusBikeInformationService this$0;
         final ProducerScope<List<? extends Diagnosable>> $$this$channelFlow;
         final CompletableJob $context;

         $1(Bes3BusBikeInformationService $receiver, ProducerScope $$this$channelFlow, CompletableJob $context) {
            super(1);
            this.this$0 = $receiver;
            this.$$this$channelFlow = $$this$channelFlow;
            this.$context = $context;
         }

         public final void invoke(@Nullable Boolean it) {
            if (Intrinsics.areEqual(it, true)) {
               Bes3BusBikeInformationService.access$emitBikeComponents(this.this$0, this.$$this$channelFlow, this.$context);
            }
         }

         // REKONSTRUIERT aus Bytecode: synthetische Bridge-Methode
         public java.lang.Object invoke(java.lang.Object p1) {
            this.invoke(((java.lang.Boolean)p1));
            return kotlin.Unit.INSTANCE;
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005",
         d2 = {"<anonymous>", "", "it", "", "invoke", "(Ljava/lang/Boolean;)V"}
      )
      static final class $2 extends Lambda implements Function1 {
         final Bes3BusBikeInformationService this$0;
         final ProducerScope<List<? extends Diagnosable>> $$this$channelFlow;
         final CompletableJob $context;

         $2(Bes3BusBikeInformationService $receiver, ProducerScope $$this$channelFlow, CompletableJob $context) {
            super(1);
            this.this$0 = $receiver;
            this.$$this$channelFlow = $$this$channelFlow;
            this.$context = $context;
         }

         public final void invoke(@Nullable Boolean it) {
            Bes3BusBikeInformationService.access$emitBikeComponents(this.this$0, this.$$this$channelFlow, this.$context);
         }

         // REKONSTRUIERT aus Bytecode: synthetische Bridge-Methode
         public java.lang.Object invoke(java.lang.Object p1) {
            this.invoke(((java.lang.Boolean)p1));
            return kotlin.Unit.INSTANCE;
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005",
         d2 = {"<anonymous>", "", "it", "", "invoke", "(Ljava/lang/Boolean;)V"}
      )
      static final class $3 extends Lambda implements Function1 {
         final Bes3BusBikeInformationService this$0;
         final ProducerScope<List<? extends Diagnosable>> $$this$channelFlow;
         final CompletableJob $context;

         $3(Bes3BusBikeInformationService $receiver, ProducerScope $$this$channelFlow, CompletableJob $context) {
            super(1);
            this.this$0 = $receiver;
            this.$$this$channelFlow = $$this$channelFlow;
            this.$context = $context;
         }

         public final void invoke(@Nullable Boolean it) {
            Bes3BusBikeInformationService.access$emitBikeComponents(this.this$0, this.$$this$channelFlow, this.$context);
         }

      // REKONSTRUIERT aus Bytecode: synthetische Bridge-Methode
      public java.lang.Object invoke(java.lang.Object p1) {
         this.invoke(((java.lang.Boolean)p1));
         return kotlin.Unit.INSTANCE;
      }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005",
         d2 = {"<anonymous>", "", "it", "", "invoke", "(Ljava/lang/Boolean;)V"}
      )
      static final class $4 extends Lambda implements Function1 {
         final Bes3BusBikeInformationService this$0;
         final ProducerScope<List<? extends Diagnosable>> $$this$channelFlow;
         final CompletableJob $context;

         $4(Bes3BusBikeInformationService $receiver, ProducerScope $$this$channelFlow, CompletableJob $context) {
            super(1);
            this.this$0 = $receiver;
            this.$$this$channelFlow = $$this$channelFlow;
            this.$context = $context;
         }

         public final void invoke(@Nullable Boolean it) {
            Bes3BusBikeInformationService.access$emitBikeComponents(this.this$0, this.$$this$channelFlow, this.$context);
         }

      // REKONSTRUIERT aus Bytecode: synthetische Bridge-Methode
      public java.lang.Object invoke(java.lang.Object p1) {
         this.invoke(((java.lang.Boolean)p1));
         return kotlin.Unit.INSTANCE;
      }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\n\u00a2\u0006\u0002\b\u0005",
         d2 = {"<anonymous>", "", "bleDevices", "", "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ble/BleDevice;", "invoke"}
      )
      static final class $5 extends Lambda implements Function1 {
         final ParticipantMixin $bleMixin;
         final Bes3BusBikeInformationService this$0;
         final ProducerScope<List<? extends Diagnosable>> $$this$channelFlow;
         final CompletableJob $context;

         $5(ParticipantMixin $bleMixin, Bes3BusBikeInformationService $receiver, ProducerScope $$this$channelFlow, CompletableJob $context) {
            super(1);
            this.$bleMixin = $bleMixin;
            this.this$0 = $receiver;
            this.$$this$channelFlow = $$this$channelFlow;
            this.$context = $context;
         }

         public final void invoke(@Nullable List<? extends BleDevice> bleDevices) {
            Iterable $this$forEach$iv = this.$bleMixin.getAllOpenSubscriptions();
            ParticipantMixin bleMixin = this.$bleMixin;

            for (Object element$iv : $this$forEach$iv) {
               Event dp = (Event)element$iv;
               bleMixin.unsubscribeAll(dp);
            }

            List bleDevicesValue = bleDevices;
            if (bleDevices == null) {
               bleDevicesValue = CollectionsKt.emptyList();
            }

            $this$forEach$iv = bleDevicesValue;
            bleMixin = this.$bleMixin;
            Bes3BusBikeInformationService service = this.this$0;
            ProducerScope producerScope = this.$$this$channelFlow;
            CompletableJob context = this.$context;

            for (Object element$iv : $this$forEach$iv) {
               BleDevice bleDevice = (BleDevice)element$iv;
               bleMixin.subscribeToDataPoint(
                  bleDevice.getDataPoints().getReadingDataFromDevice(), new Bes3BusBikeInformationService.configuredComponents$1.$5.$2$1(service, producerScope, context)
               );
               bleMixin.subscribeToDataPoint(
                  bleDevice.getDataPoints().getConnectionState(), new Bes3BusBikeInformationService.configuredComponents$1.$5.$2$2(service, producerScope, context)
               );
            }

            Bes3BusBikeInformationService.access$emitBikeComponents(this.this$0, this.$$this$channelFlow, this.$context);
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 3,
            xi = 48,
            d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005",
            d2 = {"<anonymous>", "", "readingData", "", "invoke", "(Ljava/lang/Boolean;)V"}
         )
         static final class $2$1 extends Lambda implements Function1 {
            final Bes3BusBikeInformationService this$0;
            final ProducerScope<List<? extends Diagnosable>> $$this$channelFlow;
            final CompletableJob $context;

            $2$1(Bes3BusBikeInformationService $receiver, ProducerScope $$this$channelFlow, CompletableJob $context) {
               super(1);
               this.this$0 = $receiver;
               this.$$this$channelFlow = $$this$channelFlow;
               this.$context = $context;
            }

            public final void invoke(@Nullable Boolean readingData) {
               if (Intrinsics.areEqual(readingData, false)) {
                  Bes3BusBikeInformationService.access$emitBikeComponents(this.this$0, this.$$this$channelFlow, this.$context);
               }
            }

      // REKONSTRUIERT aus Bytecode: synthetische Bridge-Methode
      public java.lang.Object invoke(java.lang.Object p1) {
         this.invoke(((java.lang.Boolean)p1));
         return kotlin.Unit.INSTANCE;
      }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 3,
            xi = 48,
            d1 = "\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n\u00a2\u0006\u0002\b\u0004",
            d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/bes3/messagebus/BleConnectionStateEnumType$BleConnectionStateEnum;", "invoke"}
         )
         static final class $2$2 extends Lambda implements Function1 {
            final Bes3BusBikeInformationService this$0;
            final ProducerScope<List<? extends Diagnosable>> $$this$channelFlow;
            final CompletableJob $context;

            $2$2(Bes3BusBikeInformationService $receiver, ProducerScope $$this$channelFlow, CompletableJob $context) {
               super(1);
               this.this$0 = $receiver;
               this.$$this$channelFlow = $$this$channelFlow;
               this.$context = $context;
            }

            public final void invoke(@Nullable BleConnectionStateEnum it) {
               Bes3BusBikeInformationService.access$emitBikeComponents(this.this$0, this.$$this$channelFlow, this.$context);
            }

      // REKONSTRUIERT aus Bytecode: synthetische Bridge-Methode
      public java.lang.Object invoke(java.lang.Object p1) {
         this.invoke(((com.bosch.ebike.bes3.messagebus.BleConnectionStateEnumType.BleConnectionStateEnum)p1));
         return kotlin.Unit.INSTANCE;
      }
         }

      // REKONSTRUIERT aus Bytecode: synthetische Bridge-Methode
      public java.lang.Object invoke(java.lang.Object p1) {
         this.invoke(((java.util.List)p1));
         return kotlin.Unit.INSTANCE;
      }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n\u00a2\u0006\u0002\b\u0004",
         d2 = {
               "<anonymous>",
               "",
               "<anonymous parameter 0>",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ThirdPartyDeviceInfo;",
               "invoke"
         }
      )
      static final class $6 extends Lambda implements Function1 {
         final Bes3BusBikeInformationService this$0;
         final ProducerScope<List<? extends Diagnosable>> $$this$channelFlow;
         final CompletableJob $context;

         $6(Bes3BusBikeInformationService $receiver, ProducerScope $$this$channelFlow, CompletableJob $context) {
            super(1);
            this.this$0 = $receiver;
            this.$$this$channelFlow = $$this$channelFlow;
            this.$context = $context;
         }

         public final void invoke(@Nullable ThirdPartyDeviceInfo thirdPartyDeviceInfo) {
            Bes3BusBikeInformationService.access$emitBikeComponents(this.this$0, this.$$this$channelFlow, this.$context);
         }

      // REKONSTRUIERT aus Bytecode: synthetische Bridge-Methode
      public java.lang.Object invoke(java.lang.Object p1) {
         this.invoke(((com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ThirdPartyDeviceInfo)p1));
         return kotlin.Unit.INSTANCE;
      }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n\u00a2\u0006\u0002\b\u0002",
         d2 = {"<anonymous>", "", "invoke"}
      )
      static final class $7 extends Lambda implements Function0 {
         final ParticipantMixin $mixin;
         final ParticipantMixin $bleMixin;
         final CompletableJob $context;

         $7(ParticipantMixin $mixin, ParticipantMixin $bleMixin, CompletableJob $context) {
            super(0);
            this.$mixin = $mixin;
            this.$bleMixin = $bleMixin;
            this.$context = $context;
         }

         // Kotlin: void invoke() + Bridge Object invoke() – in Java nicht beides möglich, daher zusammengelegt
         public final Object invoke() {
            Iterable $this$forEach$iv = this.$mixin.getAllOpenSubscriptions();
            ParticipantMixin mixin = this.$mixin;

            for (Object element$iv : $this$forEach$iv) {
               Event it = (Event)element$iv;
               mixin.unsubscribeAll(it);
            }

            $this$forEach$iv = this.$bleMixin.getAllOpenSubscriptions();
            mixin = this.$bleMixin;

            for (Object element$iv : $this$forEach$iv) {
               Event it = (Event)element$iv;
               mixin.unsubscribeAll(it);
            }

            KotlinBruecke.Job_DefaultImpls_cancel$default(this.$context, null, 1, null);
            return Unit.INSTANCE;
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n\u00a2\u0006\u0002\b\u0004",
         d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/diagnostic/common/common/data/EConnectedState;", "invoke"}
      )
      static final class subscribeDisconnectedEvents$1 extends Lambda implements Function1 {
         final Bes3BusBikeInformationService this$0;
         final ProducerScope<List<? extends Diagnosable>> $$this$channelFlow;
         final CompletableJob $context;

         subscribeDisconnectedEvents$1(Bes3BusBikeInformationService $receiver, ProducerScope $$this$channelFlow, CompletableJob $context) {
            super(1);
            this.this$0 = $receiver;
            this.$$this$channelFlow = $$this$channelFlow;
            this.$context = $context;
         }

         public final void invoke(@Nullable EConnectedState it) {
            if (it == EConnectedState.DISCONNECTED) {
               Bes3BusBikeInformationService.access$emitBikeComponents(this.this$0, this.$$this$channelFlow, this.$context);
            }
         }

      // REKONSTRUIERT aus Bytecode: synthetische Bridge-Methode
      public java.lang.Object invoke(java.lang.Object p1) {
         this.invoke(((com.bosch.ebike.diagnostic.common.common.data.EConnectedState)p1));
         return kotlin.Unit.INSTANCE;
      }
      }
   }

   @DebugMetadata(
      f = "Bes3BusBikeInformationService.kt",
      l = 237,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.bes3.Bes3BusBikeInformationService$doInit$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/MainUseCase;"}
   )
   static final class doInit$1 extends SuspendLambda implements Function2<MainUseCase, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final Bes3BusBikeInformationService this$0;

      doInit$1(Bes3BusBikeInformationService $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               MainUseCase it = (MainUseCase)this.L$0;
               Bes3BikeAdapter bike = Bes3BusBikeInformationService.access$getBike$p(this.this$0);
               MainUseCase mainUseCase = it;
               if (it == null) {
                  mainUseCase = MainUseCase.START_CENTER;
               }

               Continuation continuation = this;
               this.label = 1;
               if (bike.setMainUseCase(mainUseCase, continuation) == suspended) {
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
      public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         Bes3BusBikeInformationService.doInit$1 continuation = new Bes3BusBikeInformationService.doInit$1(this.this$0, $completion);
         continuation.L$0 = value;
         return continuation;
      }

      @Nullable
      public final Object invoke(@Nullable MainUseCase p1, @Nullable Continuation<? super Unit> p2) {
         return ((Bes3BusBikeInformationService.doInit$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "Bes3BusBikeInformationService.kt",
      l = 217,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.bes3.Bes3BusBikeInformationService$emitBikeComponents$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class emitBikeComponents$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
      int label;
      final ProducerScope<List<? extends Diagnosable>> $this_emitBikeComponents;
      final Bes3BusBikeInformationService this$0;

      emitBikeComponents$1(ProducerScope $receiver, Bes3BusBikeInformationService $receiver2, Continuation $completion) {
         super(2, $completion);
         this.$this_emitBikeComponents = $receiver;
         this.this$0 = $receiver2;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               ProducerScope producerScope = this.$this_emitBikeComponents;
               List bikeComponents = Bes3BusBikeInformationService.access$getBikeComponents(this.this$0);
               Continuation continuation = this;
               this.label = 1;
               if (producerScope.send(bikeComponents, continuation) == suspended) {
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
      public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return new Bes3BusBikeInformationService.emitBikeComponents$1(this.$this_emitBikeComponents, this.this$0, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
         return ((Bes3BusBikeInformationService.emitBikeComponents$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "Bes3BusBikeInformationService.kt",
      l = {113, 115},
      i = {0, 0},
      s = {"L$0", "Z$0"},
      n = {"$this$transformLatest", "keyExchangePending"},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.bes3.Bes3BusBikeInformationService$readingOutOther$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "keyExchangePending"}
   )
   static final class readingOutOther$1 extends SuspendLambda implements Function3<Object, Object, Object, Object> {
      int label;
      private Object L$0;
      boolean Z$0;

      readingOutOther$1(Continuation $completion) {
         super(3, $completion);
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         FlowCollector $this$transformLatest;
         boolean keyExchangePending;
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               $this$transformLatest = (FlowCollector)this.L$0;
               keyExchangePending = this.Z$0;
               if (!keyExchangePending) {
                  Continuation continuation = this;
                  this.L$0 = $this$transformLatest;
                  this.Z$0 = keyExchangePending;
                  this.label = 1;
                  if (DelayKt.delay(200L, continuation) == suspended) {
                     return suspended;
                  }
               }
               break;
            case 1:
               keyExchangePending = this.Z$0;
               $this$transformLatest = (FlowCollector)this.L$0;
               ResultKt.throwOnFailure($result);
               break;
            case 2:
               ResultKt.throwOnFailure($result);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         Boolean keyExchangePendingValue = Boxing.boxBoolean(keyExchangePending);
         Continuation continuation = this;
         this.L$0 = null;
         this.label = 2;
         return $this$transformLatest.emit(keyExchangePendingValue, continuation) == suspended ? suspended : Unit.INSTANCE;
      }

      @Nullable
      public final Object invoke(@NotNull FlowCollector<? super Boolean> p1, boolean p2, @Nullable Continuation<? super Unit> p3) {
         Bes3BusBikeInformationService.readingOutOther$1 continuation = new Bes3BusBikeInformationService.readingOutOther$1(p3);
         continuation.L$0 = p1;
         continuation.Z$0 = p2;
         return continuation.invokeSuspend(Unit.INSTANCE);
      }

      // REKONSTRUIERT aus Bytecode: synthetische Bridge-Methode
      public java.lang.Object invoke(java.lang.Object p1, java.lang.Object p2, java.lang.Object p3) {
         return this.invoke(((kotlinx.coroutines.flow.FlowCollector)p1), ((java.lang.Boolean)p2).booleanValue(), ((kotlin.coroutines.Continuation)p3));
      }
   }
}
