package com.bosch.ebike.diagnostic.adapter.bes2.bike;

import com.bosch.ebike.diagnostic.adapter.bes2.communication.uds.Bes2UdsAdapter;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.communication.uds.BuiDevice;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.communication.uds.UdsRequest;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.data.EConnectedState;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.common.service.IService;
import com.bosch.ebike.diagnostic.domain.systemstate.SystemStateService;
import com.bosch.ebike.diagnostic.domain.systemstate.context.Context;
import com.bosch.ebike.diagnostic.service.bes2.Bes2BikeAdapter;
import com.bosch.ebike.diagnostic.service.bes2.Bes2BikeConnectionStateService;
import com.bosch.ebike.diagnostic.service.bes2.Bes2ComponentAdapter;
import com.bosch.ebike.diagnostic.service.bes2.Bes2UdsComponent;
import com.google.inject.name.Named;
import java.util.Iterator;
import java.util.Set;
import java.util.function.Supplier;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlinbruecke.KotlinBruecke;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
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
   d1 = "\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 =2\u00020\u00012\u00020\u0002:\u0001=B[\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0001\u0010\u0007\u001a\u00020\b\u0012\b\b\u0001\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u00a2\u0006\u0002\u0010\u0016J\b\u0010)\u001a\u00020*H\u0014J\u0010\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020\u0019H\u0002J\b\u0010-\u001a\u00020*H\u0002J\u0010\u0010.\u001a\u00020*2\u0006\u0010/\u001a\u00020\u001eH\u0002J\b\u00100\u001a\u00020*H\u0002J\b\u00101\u001a\u00020*H\u0002J%\u00102\u001a\u000e\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u00020*032\u0006\u00105\u001a\u000206H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u00107J\u001c\u00108\u001a\u00020**\u0002092\u0006\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020\u001cH\u0002R\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b0\u0018X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0018X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00190 8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b!\u0010\"R \u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b0 8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b$\u0010\"R\u0010\u0010%\u001a\u0004\u0018\u00010&X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020(X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006>",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/Bes2BikeAdapterImpl;",
         "Lcom/bosch/ebike/diagnostic/common/service/AbstractService;",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BikeAdapter;",
         "bui",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/Bes2BuiAdapterImpl;",
         "bbpManager",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/BbpManagerImpl;",
         "bbp1",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/Bes2BbpAdapterImpl;",
         "bbp2",
         "bdu",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/Bes2BduAdapterImpl;",
         "bas",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/Bes2BasAdapterImpl;",
         "uds",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/communication/uds/Bes2UdsAdapter;",
         "bes2BikeConnectionStateService",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BikeConnectionStateService;",
         "systemStateService",
         "Lcom/bosch/ebike/diagnostic/domain/systemstate/SystemStateService;",
         "settings",
         "Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;",
         "(Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/Bes2BuiAdapterImpl;Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/BbpManagerImpl;Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/Bes2BbpAdapterImpl;Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/Bes2BbpAdapterImpl;Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/Bes2BduAdapterImpl;Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/Bes2BasAdapterImpl;Lcom/bosch/ebike/diagnostic/adapter/bes2/communication/uds/Bes2UdsAdapter;Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BikeConnectionStateService;Lcom/bosch/ebike/diagnostic/domain/systemstate/SystemStateService;Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;)V",
         "_connectedBui",
         "Lkotlinx/coroutines/flow/MutableStateFlow;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/uds/BuiDevice;",
         "_connectedCanComponents",
         "",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2UdsComponent;",
         "bes2FeatureEnabled",
         "",
         "connectedBui",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "getConnectedBui",
         "()Lkotlinx/coroutines/flow/StateFlow;",
         "connectedCanComponents",
         "getConnectedCanComponents",
         "functionalTpJob",
         "Lkotlinx/coroutines/Job;",
         "functionalTpRequest",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/uds/UdsRequest;",
         "doInit",
         "",
         "onBikeConnected",
         "device",
         "onBikeDisconnected",
         "onOnboardConditionChanged",
         "buiIsOnBike",
         "startFunctionalTpJob",
         "stopFunctionalTpJob",
         "tryConnect",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "pid",
         "",
         "(SLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "subscribeConnected",
         "Lkotlinx/coroutines/CoroutineScope;",
         "adapter",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2ComponentAdapter;",
         "udsComponent",
         "Companion",
         "eds-adapter-bes2"
   }
)
public final class Bes2BikeAdapterImpl extends AbstractService implements Bes2BikeAdapter {
   @NotNull
   public static final Bes2BikeAdapterImpl.Companion Companion = new Bes2BikeAdapterImpl.Companion(null);
   @NotNull
   private final Bes2BuiAdapterImpl bui;
   @NotNull
   private final BbpManagerImpl bbpManager;
   @NotNull
   private final Bes2BbpAdapterImpl bbp1;
   @NotNull
   private final Bes2BbpAdapterImpl bbp2;
   @NotNull
   private final Bes2BduAdapterImpl bdu;
   @NotNull
   private final Bes2BasAdapterImpl bas;
   @NotNull
   private final Bes2UdsAdapter uds;
   @NotNull
   private final Bes2BikeConnectionStateService bes2BikeConnectionStateService;
   @NotNull
   private final SystemStateService systemStateService;
   @NotNull
   private final Settings settings;
   @Nullable
   private Job functionalTpJob;
   @NotNull
   private final UdsRequest functionalTpRequest;
   @NotNull
   private final MutableStateFlow<BuiDevice> _connectedBui;
   @NotNull
   private final MutableStateFlow<Set<Bes2UdsComponent>> _connectedCanComponents;
   @NotNull
   private final MutableStateFlow<Boolean> bes2FeatureEnabled;
   private static final Logger LOGGER = LoggerFactory.getLogger(Bes2BikeAdapterImpl.class);

   @Inject
   public Bes2BikeAdapterImpl(
      @NotNull Bes2BuiAdapterImpl bui,
      @NotNull BbpManagerImpl bbpManager,
      @Named("BBP1") @NotNull Bes2BbpAdapterImpl bbp1,
      @Named("BBP2") @NotNull Bes2BbpAdapterImpl bbp2,
      @NotNull Bes2BduAdapterImpl bdu,
      @NotNull Bes2BasAdapterImpl bas,
      @NotNull Bes2UdsAdapter uds,
      @NotNull Bes2BikeConnectionStateService bes2BikeConnectionStateService,
      @NotNull SystemStateService systemStateService,
      @NotNull Settings settings
   ) {
      super($superArg$0(bui, bbpManager, bbp1, bbp2, bdu, bas, uds, bes2BikeConnectionStateService, systemStateService, settings));
      this.bui = bui;
      this.bbpManager = bbpManager;
      this.bbp1 = bbp1;
      this.bbp2 = bbp2;
      this.bdu = bdu;
      this.bas = bas;
      this.uds = uds;
      this.bes2BikeConnectionStateService = bes2BikeConnectionStateService;
      this.systemStateService = systemStateService;
      this.settings = settings;
      byte[] dataBytes = new byte[]{62, -128};
      this.functionalTpRequest = new UdsRequest((short)93, (short)0, dataBytes);
      this._connectedBui = AbstractService.Companion.state(BuiDevice.NONE);
      this._connectedCanComponents = AbstractService.Companion.state(SetsKt.emptySet());
      this.bes2FeatureEnabled = AbstractService.Companion.state(false);
   }

   @NotNull
   @Override
   public StateFlow<BuiDevice> getConnectedBui() {
      return FlowKt.asStateFlow(this._connectedBui);
   }

   @NotNull
   @Override
   public StateFlow<Set<Bes2UdsComponent>> getConnectedCanComponents() {
      return FlowKt.asStateFlow(this._connectedCanComponents);
   }

   @Override
   protected void doInit() {
      this.settings.readAndSubscribe(Setting.NativeBes2Diagnosis, lp$0 -> Bes2BikeAdapterImpl.doInit$lambda$0(this, (Boolean)lp$0));
      KotlinBruecke.BuildersKt_launch$default(this.getScope(), null, null, new Bes2BikeAdapterImpl.doInit$2(this, null), 3, null);
   }

   private final void subscribeConnected(CoroutineScope $this$subscribeConnected, Bes2ComponentAdapter adapter, Bes2UdsComponent udsComponent) {
      FlowKt.launchIn(
         FlowKt.onEach(adapter.getConnectedState(), new Bes2BikeAdapterImpl.subscribeConnected$1(this, udsComponent, null)), $this$subscribeConnected
      );
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private final Object tryConnect(short pid, Continuation<? super Either<ErrorResult, Unit>> $completion) {
      Bes2BikeAdapterImpl.tryConnect$1 $continuation;
      label39: {
         if ($completion instanceof Bes2BikeAdapterImpl.tryConnect$1) {
            $continuation = (Bes2BikeAdapterImpl.tryConnect$1)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label39;
            }
         }

         $continuation = new Bes2BikeAdapterImpl.tryConnect$1(this, $completion);
      }

      Object $result = $continuation.result;
      Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Object accumulator$iv;
      Iterator iterator;
      switch ($continuation.label) {
         case 0: {
            ResultKt.throwOnFailure($result);
            Sequence $this$fold$iv = SequencesKt.take(
               SequencesKt.generateSequence(new Bes2BikeAdapterImpl.tryConnect$2(this, (short)pid)),
               this.settings.get(Setting.Bes2ConnectRetryLimit).intValue()
            );
            Object initial$iv = Either.left(new ErrorResult());
            accumulator$iv = initial$iv;
            iterator = $this$fold$iv.iterator();
            break;
         }
         case 1: {
            Either it = (Either)$continuation.L$2;
            iterator = (Iterator)$continuation.L$1;

            ResultKt.throwOnFailure($result);
            accumulator$iv = it;
            break;
         }
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      while (iterator.hasNext()) {
         Object element$iv = iterator.next();
         Supplier connectAction = (Supplier)element$iv;
         Either r1 = (Either)accumulator$iv;
         Either it = r1.orElseTry(connectAction);
         if (it.isLeft()) {
            long retryDelayMs = this.settings.get(Setting.Bes2ConnectRetryDelayMs).longValue();
            $continuation.L$0 = this;
            $continuation.L$1 = iterator;
            $continuation.L$2 = it;
            $continuation.label = 1;
            if (DelayKt.delay(retryDelayMs, $continuation) == coroutineSuspended) {
               return coroutineSuspended;
            }
         }

         accumulator$iv = it;
      }

      Intrinsics.checkNotNullExpressionValue(accumulator$iv, "private suspend fun tryC\u2026     it\n      }\n    }\n  }");
      return accumulator$iv;
   }

   private final void onBikeConnected(BuiDevice device) {
      this._connectedBui.setValue(device);
      if (device.isApplicationMode()) {
         this.startFunctionalTpJob();
      }

      this.bui.onBes2BikeConnected();
   }

   private final void onBikeDisconnected() {
      this.stopFunctionalTpJob();
      this.bui.onBes2BikeDisconnected();
      this._connectedBui.setValue(BuiDevice.NONE);
   }

   private final void startFunctionalTpJob() {
      this.functionalTpJob = KotlinBruecke.BuildersKt_launch$default(
         this.getScope(), null, null, new Bes2BikeAdapterImpl.startFunctionalTpJob$1(this, null), 3, null
      );
   }

   private final void stopFunctionalTpJob() {
      if (this.functionalTpJob != null) {
         KotlinBruecke.Job_DefaultImpls_cancel$default(this.functionalTpJob, null, 1, null);
      }

      this.functionalTpJob = null;
   }

   private final void onOnboardConditionChanged(boolean buiIsOnBike) {
      LOGGER.info("Onboard condition changed to {}", buiIsOnBike);
      if (buiIsOnBike) {
         this.bbpManager.onBes2BikeConnected();
         this.bdu.onBes2BikeConnected();
         this.bas.onBes2BikeConnected();
      } else {
         this.bas.onBes2BikeDisconnected();
         this.bdu.onBes2BikeDisconnected();
         this.bbpManager.onBes2BikeDisconnected();
      }
   }

   private static final void doInit$lambda$0(Bes2BikeAdapterImpl this$0, Boolean it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter(it, "it");
      this$0.bes2FeatureEnabled.setValue(it);
   }

   public static final Bes2BikeConnectionStateService access$getBes2BikeConnectionStateService$p(Bes2BikeAdapterImpl $this) {
      return $this.bes2BikeConnectionStateService;
   }

   public static final MutableStateFlow access$getBes2FeatureEnabled$p(Bes2BikeAdapterImpl $this) {
      return $this.bes2FeatureEnabled;
   }

   public static final SystemStateService access$getSystemStateService$p(Bes2BikeAdapterImpl $this) {
      return $this.systemStateService;
   }

   public static final Settings access$getSettings$p(Bes2BikeAdapterImpl $this) {
      return $this.settings;
   }

   public static final void access$subscribeConnected(
      Bes2BikeAdapterImpl $this, CoroutineScope $receiver, Bes2ComponentAdapter adapter, Bes2UdsComponent udsComponent
   ) {
      $this.subscribeConnected($receiver, adapter, udsComponent);
   }

   public static final Bes2BuiAdapterImpl access$getBui$p(Bes2BikeAdapterImpl $this) {
      return $this.bui;
   }

   public static final Bes2BduAdapterImpl access$getBdu$p(Bes2BikeAdapterImpl $this) {
      return $this.bdu;
   }

   public static final Bes2BbpAdapterImpl access$getBbp1$p(Bes2BikeAdapterImpl $this) {
      return $this.bbp1;
   }

   public static final Bes2BbpAdapterImpl access$getBbp2$p(Bes2BikeAdapterImpl $this) {
      return $this.bbp2;
   }

   public static final Bes2BasAdapterImpl access$getBas$p(Bes2BikeAdapterImpl $this) {
      return $this.bas;
   }

   public static final void access$onOnboardConditionChanged(Bes2BikeAdapterImpl $this, boolean buiIsOnBike) {
      $this.onOnboardConditionChanged(buiIsOnBike);
   }

   public static final Object access$tryConnect(Bes2BikeAdapterImpl $this, short pid, Continuation $completion) {
      return $this.tryConnect(pid, $completion);
   }

   // Kotlin-Accessor access$getLOGGER$cp() entfernt: in Java nicht übersetzbar, weil AbstractService.access$getLOGGER$cp()
   // static final ist (Verbergen verboten). Aufrufer in dieser Klasse greifen direkt auf LOGGER zu (gleiches Objekt).

   public static final void access$onBikeDisconnected(Bes2BikeAdapterImpl $this) {
      $this.onBikeDisconnected();
   }

   public static final void access$onBikeConnected(Bes2BikeAdapterImpl $this, BuiDevice device) {
      $this.onBikeConnected(device);
   }

   public static final MutableStateFlow access$get_connectedCanComponents$p(Bes2BikeAdapterImpl $this) {
      return $this._connectedCanComponents;
   }

   public static final Bes2UdsAdapter access$getUds$p(Bes2BikeAdapterImpl $this) {
      return $this.uds;
   }

   public static final UdsRequest access$getFunctionalTpRequest$p(Bes2BikeAdapterImpl $this) {
      return $this.functionalTpRequest;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/Bes2BikeAdapterImpl$Companion;",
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
      f = "Bes2BikeAdapterImpl.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.Bes2BikeAdapterImpl$doInit$2"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class doInit$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
      int label;
      private Object L$0;
      final Bes2BikeAdapterImpl this$0;

      doInit$2(Bes2BikeAdapterImpl $receiver, Continuation $completion) {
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
               CoroutineScope $this$launch = (CoroutineScope)this.L$0;
               Flow pidFlow = FlowKt.distinctUntilChanged(
                  FlowKt.flowCombineTransform(
                     FlowKt.flowCombine(
                        FlowKt.flowCombine(
                           Bes2BikeAdapterImpl.access$getBes2BikeConnectionStateService$p(this.this$0).getBes2Pid(),
                           Bes2BikeAdapterImpl.access$getBes2FeatureEnabled$p(this.this$0),
                           new Bes2BikeAdapterImpl.doInit$2.pidFlow$1(null)
                        ),
                        Bes2BikeAdapterImpl.access$getSystemStateService$p(this.this$0).isLoggedIn(),
                        new Bes2BikeAdapterImpl.doInit$2.pidFlow$2(null)
                     ),
                     FlowKt.debounce(
                        Bes2BikeAdapterImpl.access$getSystemStateService$p(this.this$0).getCurrentContext(),
                        Bes2BikeAdapterImpl.access$getSettings$p(this.this$0).get(Setting.Bes2UserRoleStatemachineDebounceMs).longValue()
                     ),
                     new Bes2BikeAdapterImpl.doInit$2.pidFlow$3(null)
                  )
               );
               Bes2BikeAdapterImpl.access$subscribeConnected(this.this$0, $this$launch, Bes2BikeAdapterImpl.access$getBui$p(this.this$0), Bes2UdsComponent.BUI);
               Bes2BikeAdapterImpl.access$subscribeConnected(this.this$0, $this$launch, Bes2BikeAdapterImpl.access$getBdu$p(this.this$0), Bes2UdsComponent.BDU);
               Bes2BikeAdapterImpl.access$subscribeConnected(
                  this.this$0, $this$launch, Bes2BikeAdapterImpl.access$getBbp1$p(this.this$0), Bes2UdsComponent.BBP1
               );
               Bes2BikeAdapterImpl.access$subscribeConnected(
                  this.this$0, $this$launch, Bes2BikeAdapterImpl.access$getBbp2$p(this.this$0), Bes2UdsComponent.BBP2
               );
               Bes2BikeAdapterImpl.access$subscribeConnected(this.this$0, $this$launch, Bes2BikeAdapterImpl.access$getBas$p(this.this$0), Bes2UdsComponent.BAS);
               FlowKt.launchIn(
                  FlowKt.onEach(Bes2BikeAdapterImpl.access$getBui$p(this.this$0).getOnBoardCondition(), new Bes2BikeAdapterImpl.doInit$2.$1(this.this$0, null)),
                  $this$launch
               );
               FlowKt.launchIn(FlowKt.onEach(pidFlow, new Bes2BikeAdapterImpl.doInit$2.$2(this.this$0, null)), $this$launch);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         Bes2BikeAdapterImpl.doInit$2 continuation = new Bes2BikeAdapterImpl.doInit$2(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation)continuation;
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
         return ((Bes2BikeAdapterImpl.doInit$2)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "Bes2BikeAdapterImpl.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.Bes2BikeAdapterImpl$doInit$2$1"
      )
      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@",
         d2 = {"<anonymous>", "", "it", ""}
      )
      static final class $1 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
         int label;
         Object L$0;
         final Bes2BikeAdapterImpl this$0;

         $1(Bes2BikeAdapterImpl $receiver, Continuation $completion) {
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
                  Boolean it = (Boolean)this.L$0;
                  Bes2BikeAdapterImpl.access$onOnboardConditionChanged(this.this$0, Intrinsics.areEqual(it, Boxing.boxBoolean(true)));
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            Bes2BikeAdapterImpl.doInit$2.$1 continuation = new Bes2BikeAdapterImpl.doInit$2.$1(this.this$0, $completion);
            continuation.L$0 = value;
            return (Continuation)continuation;
         }

         @Nullable
         public final Object invoke(@Nullable Boolean p1, @Nullable Continuation<? super Unit> p2) {
            return ((Bes2BikeAdapterImpl.doInit$2.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }

      @DebugMetadata(
         f = "Bes2BikeAdapterImpl.kt",
         l = 108,
         i = 0,
         s = "L$0",
         n = "pid",
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.Bes2BikeAdapterImpl$doInit$2$2"
      )
      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\n\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@",
         d2 = {"<anonymous>", "", "pid", ""}
      )
      static final class $2 extends SuspendLambda implements Function2<Short, Continuation<? super Unit>, Object> {
         int label;
         Object L$0;
         final Bes2BikeAdapterImpl this$0;

         $2(Bes2BikeAdapterImpl $receiver, Continuation $completion) {
            super(2, $completion);
            this.this$0 = $receiver;
         }

         @Nullable
         @Override
         public final Object invokeSuspend(@NotNull Object $result) {
            Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            Short pid;
            Object connectResult;
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  pid = (Short)this.L$0;
                  if (pid == null) {
                     Bes2BikeAdapterImpl.access$onBikeDisconnected(this.this$0);
                     return Unit.INSTANCE;
                  }

                  Bes2BikeAdapterImpl adapter = this.this$0;
                  short pidValue = pid;
                  Continuation continuation = this;
                  this.L$0 = pid;
                  this.label = 1;
                  connectResult = Bes2BikeAdapterImpl.access$tryConnect(adapter, pidValue, continuation);
                  if (connectResult == coroutineSuspended) {
                     return coroutineSuspended;
                  }
                  break;
               case 1:
                  pid = (Short)this.L$0;
                  ResultKt.throwOnFailure($result);
                  connectResult = $result;
                  break;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            ((Either)connectResult)
               .handle(EitherUtils.log(Bes2BikeAdapterImpl.LOGGER, "Error connecting"), lp$0 -> Bes2BikeAdapterImpl.doInit$2.$2.invokeSuspend$lambda$0(this.this$0, pid, (kotlin.Unit)lp$0));
            return Unit.INSTANCE;
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            Bes2BikeAdapterImpl.doInit$2.$2 continuation = new Bes2BikeAdapterImpl.doInit$2.$2(this.this$0, $completion);
            continuation.L$0 = value;
            return (Continuation)continuation;
         }

         @Nullable
         public final Object invoke(@Nullable Short p1, @Nullable Continuation<? super Unit> p2) {
            return ((Bes2BikeAdapterImpl.doInit$2.$2)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }

         private static final void invokeSuspend$lambda$0(Bes2BikeAdapterImpl this$0, Short $pid, Unit it) {
            BuiDevice buiDevice = BuiDevice.fromPid($pid);
            Intrinsics.checkNotNullExpressionValue(buiDevice, "fromPid(pid)");
            Bes2BikeAdapterImpl.access$onBikeConnected(this$0, buiDevice);
         }
      }

      @DebugMetadata(
         f = "Bes2BikeAdapterImpl.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.Bes2BikeAdapterImpl$doInit$2$pidFlow$1"
      )
      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\u000e\n\u0000\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\u000b\u0010\u0000\u001a\u0004\u0018\u00010\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@",
         d2 = {"<anonymous>", "", "pid", "enabled", ""}
      )
      static final class pidFlow$1 extends SuspendLambda implements Function3<Short, Boolean, Continuation<? super Short>, Object> {
         int label;
         Object L$0;
         boolean Z$0;

         pidFlow$1(Continuation $completion) {
            super(3, $completion);
         }

         @Nullable
         @Override
         public final Object invokeSuspend(@NotNull Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  Short pid = (Short)this.L$0;
                  boolean enabled = this.Z$0;
                  return enabled ? pid : null;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @Nullable
         public final Object invoke(@Nullable Short p1, boolean p2, @Nullable Continuation<? super Short> p3) {
            Bes2BikeAdapterImpl.doInit$2.pidFlow$1 pidFlow = new Bes2BikeAdapterImpl.doInit$2.pidFlow$1(p3);
            pidFlow.L$0 = p1;
            pidFlow.Z$0 = p2;
            return pidFlow.invokeSuspend(Unit.INSTANCE);
         }

         // Brücke wie im Bytecode (invoke(Object,Object,Object) -> invoke(Short, boolean, Continuation))
         @Override
         public Object invoke(Short p1, Boolean p2, Continuation<? super Short> p3) {
            return this.invoke(p1, p2.booleanValue(), p3);
         }
      }

      @DebugMetadata(
         f = "Bes2BikeAdapterImpl.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.Bes2BikeAdapterImpl$doInit$2$pidFlow$2"
      )
      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\u000e\n\u0000\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\u000b\u0010\u0000\u001a\u0004\u0018\u00010\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@",
         d2 = {"<anonymous>", "", "pid", "loggedIn", ""}
      )
      static final class pidFlow$2 extends SuspendLambda implements Function3<Short, Boolean, Continuation<? super Short>, Object> {
         int label;
         Object L$0;
         boolean Z$0;

         pidFlow$2(Continuation $completion) {
            super(3, $completion);
         }

         @Nullable
         @Override
         public final Object invokeSuspend(@NotNull Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  Short pid = (Short)this.L$0;
                  boolean loggedIn = this.Z$0;
                  return loggedIn ? pid : null;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @Nullable
         public final Object invoke(@Nullable Short p1, boolean p2, @Nullable Continuation<? super Short> p3) {
            Bes2BikeAdapterImpl.doInit$2.pidFlow$2 pidFlow = new Bes2BikeAdapterImpl.doInit$2.pidFlow$2(p3);
            pidFlow.L$0 = p1;
            pidFlow.Z$0 = p2;
            return pidFlow.invokeSuspend(Unit.INSTANCE);
         }

         // Brücke wie im Bytecode (invoke(Object,Object,Object) -> invoke(Short, boolean, Continuation))
         @Override
         public Object invoke(Short p1, Boolean p2, Continuation<? super Short> p3) {
            return this.invoke(p1, p2.booleanValue(), p3);
         }
      }

      @DebugMetadata(
         f = "Bes2BikeAdapterImpl.kt",
         l = {94, 95},
         i = {0, 0},
         s = {"L$0", "L$1"},
         n = {"$this$combineTransform", "pid"},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.Bes2BikeAdapterImpl$doInit$2$pidFlow$3"
      )
      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u008a@",
         d2 = {
               "<anonymous>",
               "",
               "Lkotlinx/coroutines/flow/FlowCollector;",
               "",
               "pid",
               "<anonymous parameter 1>",
               "Lcom/bosch/ebike/diagnostic/domain/systemstate/context/Context;"
         }
      )
      static final class pidFlow$3 extends SuspendLambda implements Function4<FlowCollector<? super Short>, Short, Context, Continuation<? super Unit>, Object> {
         int label;
         private Object L$0;
         Object L$1;

         pidFlow$3(Continuation $completion) {
            super(4, $completion);
         }

         @Nullable
         @Override
         public final Object invokeSuspend(@NotNull Object $result) {
            Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            FlowCollector $this$combineTransform;
            Short pid;
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  $this$combineTransform = (FlowCollector)this.L$0;
                  pid = (Short)this.L$1;
                  Continuation continuation = this;
                  this.L$0 = $this$combineTransform;
                  this.L$1 = pid;
                  this.label = 1;
                  if ($this$combineTransform.emit(null, continuation) == coroutineSuspended) {
                     return coroutineSuspended;
                  }
                  break;
               case 1:
                  pid = (Short)this.L$1;
                  $this$combineTransform = (FlowCollector)this.L$0;
                  ResultKt.throwOnFailure($result);
                  break;
               case 2:
                  ResultKt.throwOnFailure($result);
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            Continuation emitContinuation = this;
            this.L$0 = null;
            this.L$1 = null;
            this.label = 2;
            return $this$combineTransform.emit(pid, emitContinuation) == coroutineSuspended ? coroutineSuspended : Unit.INSTANCE;
         }

         @Nullable
         public final Object invoke(@NotNull FlowCollector<? super Short> p1, @Nullable Short p2, @NotNull Context p3, @Nullable Continuation<? super Unit> p4) {
            Bes2BikeAdapterImpl.doInit$2.pidFlow$3 pidFlow = new Bes2BikeAdapterImpl.doInit$2.pidFlow$3(p4);
            pidFlow.L$0 = p1;
            pidFlow.L$1 = p2;
            return pidFlow.invokeSuspend(Unit.INSTANCE);
         }
      }
   }

   @DebugMetadata(
      f = "Bes2BikeAdapterImpl.kt",
      l = 170,
      i = 0,
      s = "L$0",
      n = "$this$launch",
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.Bes2BikeAdapterImpl$startFunctionalTpJob$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class startFunctionalTpJob$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
      int label;
      private Object L$0;
      final Bes2BikeAdapterImpl this$0;

      startFunctionalTpJob$1(Bes2BikeAdapterImpl $receiver, Continuation $completion) {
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
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         while (CoroutineScopeKt.isActive($this$launch)) {
            Bes2BikeAdapterImpl.access$getUds$p(this.this$0)
               .sendRequestNoResponse(Bes2BikeAdapterImpl.access$getFunctionalTpRequest$p(this.this$0))
               .handleLeft(EitherUtils.log(Bes2BikeAdapterImpl.LOGGER, "Error sending functional tester present"));
            long functionalTpIntervalMs = Bes2BikeAdapterImpl.access$getSettings$p(this.this$0).get(Setting.Bes2FunctionalTesterPresentIntervalMs).longValue();
            Continuation continuation = this;
            this.L$0 = $this$launch;
            this.label = 1;
            if (DelayKt.delay(functionalTpIntervalMs, continuation) == coroutineSuspended) {
               return coroutineSuspended;
            }
         }

         return Unit.INSTANCE;
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         Bes2BikeAdapterImpl.startFunctionalTpJob$1 continuation = new Bes2BikeAdapterImpl.startFunctionalTpJob$1(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation)continuation;
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
         return ((Bes2BikeAdapterImpl.startFunctionalTpJob$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "Bes2BikeAdapterImpl.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.Bes2BikeAdapterImpl$subscribeConnected$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/diagnostic/common/common/data/EConnectedState;"}
   )
   static final class subscribeConnected$1 extends SuspendLambda implements Function2<EConnectedState, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final Bes2BikeAdapterImpl this$0;
      final Bes2UdsComponent $udsComponent;

      subscribeConnected$1(Bes2BikeAdapterImpl $receiver, Bes2UdsComponent $udsComponent, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
         this.$udsComponent = $udsComponent;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               EConnectedState it = (EConnectedState)this.L$0;
               if (it.getConnected()) {
                  MutableStateFlow $this$update$iv = Bes2BikeAdapterImpl.access$get_connectedCanComponents$p(this.this$0);
                  Bes2UdsComponent connectedComponent = this.$udsComponent;

                  Object prevValue$iv;
                  Object nextValue$iv;
                  do {
                     prevValue$iv = $this$update$iv.getValue();
                     nextValue$iv = (Set)prevValue$iv;
                     nextValue$iv = SetsKt.plus((Set<? extends Bes2UdsComponent>)nextValue$iv, connectedComponent);
                  } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
               } else {
                  MutableStateFlow connectedCanComponentsFlow = Bes2BikeAdapterImpl.access$get_connectedCanComponents$p(this.this$0);
                  Bes2UdsComponent disconnectedComponent = this.$udsComponent;

                  Object prevValue$iv;
                  Object nextValue$iv;
                  do {
                     prevValue$iv = connectedCanComponentsFlow.getValue();
                     nextValue$iv = (Set)prevValue$iv;
                     nextValue$iv = SetsKt.minus((Set<? extends Bes2UdsComponent>)nextValue$iv, disconnectedComponent);
                  } while (!connectedCanComponentsFlow.compareAndSet(prevValue$iv, nextValue$iv));
               }

               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         Bes2BikeAdapterImpl.subscribeConnected$1 continuation = new Bes2BikeAdapterImpl.subscribeConnected$1(this.this$0, this.$udsComponent, $completion);
         continuation.L$0 = value;
         return (Continuation)continuation;
      }

      @Nullable
      public final Object invoke(@NotNull EConnectedState p1, @Nullable Continuation<? super Unit> p2) {
         return ((Bes2BikeAdapterImpl.subscribeConnected$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "Bes2BikeAdapterImpl.kt",
      l = 136,
      i = {0, 0},
      s = {"L$0", "L$2"},
      n = {"this", "it"},
      m = "tryConnect",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.Bes2BikeAdapterImpl"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class tryConnect$1 extends ContinuationImpl {
      Object L$0;
      Object L$1;
      Object L$2;
      Object result;
      final Bes2BikeAdapterImpl this$0;
      int label;

      tryConnect$1(Bes2BikeAdapterImpl this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return Bes2BikeAdapterImpl.access$tryConnect(this.this$0, (short)0, this);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001aJ\u0012D\u0012B\u0012\f\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003\u0012\f\u0012\n \u0004*\u0004\u0018\u00010\u00050\u0005 \u0004* \u0012\f\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003\u0012\f\u0012\n \u0004*\u0004\u0018\u00010\u00050\u0005\u0018\u00010\u00020\u0002\u0018\u00010\u0001H\n\u00a2\u0006\u0002\b\u0006",
      d2 = {
            "<anonymous>",
            "Ljava/util/function/Supplier;",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "kotlin.jvm.PlatformType",
            "",
            "invoke"
      }
   )
   static final class tryConnect$2 extends Lambda<Supplier<Either<ErrorResult, Unit>>> implements Function0<Supplier<Either<ErrorResult, Unit>>> {
      final Bes2BikeAdapterImpl this$0;
      final short $pid;

      tryConnect$2(Bes2BikeAdapterImpl $receiver, short $pid) {
         super(0);
         this.this$0 = $receiver;
         this.$pid = $pid;
      }

      @Nullable
      public final Supplier<Either<ErrorResult, Unit>> invoke() {
         return () -> Bes2BikeAdapterImpl.tryConnect$2.invoke$lambda$0(this.this$0, this.$pid);
      }

      private static final Either invoke$lambda$0(Bes2BikeAdapterImpl this$0, short $pid) {
         Intrinsics.checkNotNullParameter(this$0, "this$0");
         return Bes2BikeAdapterImpl.access$getUds$p(this$0).connectDevice($pid).discard();
      }
   }

   // Kotlin prüft die Parameter vor dem super-Aufruf; in Java über diese Hilfsmethode (gleiche Reihenfolge)
   private static java.util.List $superArg$0(Bes2BuiAdapterImpl bui, BbpManagerImpl bbpManager, Bes2BbpAdapterImpl bbp1, Bes2BbpAdapterImpl bbp2, Bes2BduAdapterImpl bdu, Bes2BasAdapterImpl bas, Bes2UdsAdapter uds, Bes2BikeConnectionStateService bes2BikeConnectionStateService, SystemStateService systemStateService, Settings settings) {
      Intrinsics.checkNotNullParameter(bui, "bui");
      Intrinsics.checkNotNullParameter(bbpManager, "bbpManager");
      Intrinsics.checkNotNullParameter(bbp1, "bbp1");
      Intrinsics.checkNotNullParameter(bbp2, "bbp2");
      Intrinsics.checkNotNullParameter(bdu, "bdu");
      Intrinsics.checkNotNullParameter(bas, "bas");
      Intrinsics.checkNotNullParameter(uds, "uds");
      Intrinsics.checkNotNullParameter(bes2BikeConnectionStateService, "bes2BikeConnectionStateService");
      Intrinsics.checkNotNullParameter(systemStateService, "systemStateService");
      Intrinsics.checkNotNullParameter(settings, "settings");
      return CollectionsKt.listOf(new IService[]{bui, bbp1, bbp2, bdu, bbpManager, bes2BikeConnectionStateService, systemStateService});
   }
}
