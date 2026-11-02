package com.bosch.ebike.diagnostic.adapter.bes2.bike;

import com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.Bes2GatewaySharedView;
import com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds.Bes2Uds;
import com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds.Bes2UdsDataPoint;
import com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds.UdsSession;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.common.service.CoroutineUtils;
import com.bosch.ebike.diagnostic.service.bes2.Bes2BbpManager;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentContext;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import com.google.inject.name.Named;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.UShort;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KMutableProperty0;
import kotlinbruecke.KotlinBruecke;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import org.apache.log4j.Level;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 -2\u00020\u00012\u00020\u0002:\u0001-B+\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0001\u0010\u0007\u001a\u00020\b\u0012\b\b\u0001\u0010\t\u001a\u00020\b\u00a2\u0006\u0002\u0010\nJ\b\u0010\u0016\u001a\u00020\u0017H\u0014J\u001e\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0082@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00f8\u0001\u0002\u00a2\u0006\u0004\b\u001a\u0010\u001bJ7\u0010\u001c\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u001e\u0012\u0004\u0012\u00020\r0\u001d2\u0006\u0010\u001f\u001a\u00020\r2\u0006\u0010 \u001a\u00020\b2\u0006\u0010!\u001a\u00020\"H\u0082@\u00f8\u0001\u0002\u00a2\u0006\u0002\u0010#J\u0006\u0010$\u001a\u00020\u0017J\u0006\u0010%\u001a\u00020\u0017J\u001e\u0010&\u001a\u00020\u00172\u0006\u0010'\u001a\u00020\u00152\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00130)H\u0002J\u0015\u0010*\u001a\u00020\u0017*\u00020+H\u0082@\u00f8\u0001\u0002\u00a2\u0006\u0002\u0010,R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u000f8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u000f\n\u0002\b!\n\u0005\b\u00a1\u001e0\u0001\n\u0002\b\u0019\u00a8\u0006.",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/BbpManagerImpl;",
         "Lcom/bosch/ebike/diagnostic/common/service/AbstractService;",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BbpManager;",
         "settings",
         "Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;",
         "gateway",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/Bes2GatewaySharedView;",
         "bbp1",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/Bes2BbpAdapterImpl;",
         "bbp2",
         "(Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/Bes2GatewaySharedView;Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/Bes2BbpAdapterImpl;Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/Bes2BbpAdapterImpl;)V",
         "_batteryInFblDetected",
         "Lkotlinx/coroutines/flow/MutableStateFlow;",
         "",
         "batteryInFblDetected",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "getBatteryInFblDetected",
         "()Lkotlinx/coroutines/flow/StateFlow;",
         "testerPresentComponentDetectionJob",
         "Lkotlinx/coroutines/CompletableJob;",
         "testerPresentComponentDetectionJobMutex",
         "",
         "doInit",
         "",
         "getBatteryFblPingCounter",
         "Lkotlin/UShort;",
         "getBatteryFblPingCounter-162jBTc",
         "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "getContextAndChanged",
         "Lkotlin/Pair;",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2ComponentContext;",
         "bbpConnected",
         "bbp",
         "base",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2Uds$BBP;",
         "(ZLcom/bosch/ebike/diagnostic/adapter/bes2/bike/Bes2BbpAdapterImpl;Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2Uds$BBP;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "onBes2BikeConnected",
         "onBes2BikeDisconnected",
         "reinitializeJob",
         "mutex",
         "job",
         "Lkotlin/reflect/KMutableProperty0;",
         "doOnBes2BikeConnected",
         "Lkotlinx/coroutines/CoroutineScope;",
         "(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "Companion",
         "eds-adapter-bes2"
   }
)
public final class BbpManagerImpl extends AbstractService implements Bes2BbpManager {
   @NotNull
   public static final BbpManagerImpl.Companion Companion = new BbpManagerImpl.Companion(null);
   @NotNull
   private final Settings settings;
   @NotNull
   private final Bes2GatewaySharedView gateway;
   @NotNull
   private final Bes2BbpAdapterImpl bbp1;
   @NotNull
   private final Bes2BbpAdapterImpl bbp2;
   @NotNull
   private final Object testerPresentComponentDetectionJobMutex;
   @NotNull
   private CompletableJob testerPresentComponentDetectionJob;
   @NotNull
   private final MutableStateFlow<Boolean> _batteryInFblDetected;
   private static final Logger LOGGER = LoggerFactory.getLogger(BbpManagerImpl.class);

   @Inject
   public BbpManagerImpl(
      @NotNull Settings settings,
      @NotNull Bes2GatewaySharedView gateway,
      @Named("BBP1") @NotNull Bes2BbpAdapterImpl bbp1,
      @Named("BBP2") @NotNull Bes2BbpAdapterImpl bbp2
   ) {
      super($superArg$0(settings, gateway, bbp1, bbp2));
      this.settings = settings;
      this.gateway = gateway;
      this.bbp1 = bbp1;
      this.bbp2 = bbp2;
      this.testerPresentComponentDetectionJobMutex = new Object();
      this.testerPresentComponentDetectionJob = KotlinBruecke.JobKt_Job$default(null, 1, null);
      this._batteryInFblDetected = AbstractService.Companion.state(false);
   }

   @NotNull
   @Override
   public StateFlow<Boolean> getBatteryInFblDetected() {
      return FlowKt.asStateFlow(this._batteryInFblDetected);
   }

   @Override
   protected void doInit() {
   }

   // $VF: Extended synchronized range to monitorexit
   public final void onBes2BikeConnected() {
      synchronized (this.testerPresentComponentDetectionJobMutex) {
         Job detectionJob = KotlinBruecke.BuildersKt_launch$default(
            this.getScope(), this.testerPresentComponentDetectionJob.plus(this.getIo()), null, new BbpManagerImpl.onBes2BikeConnected$1$1(this, null), 2, null
         );
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private final Object doOnBes2BikeConnected(CoroutineScope $this$doOnBes2BikeConnected, Continuation<? super Unit> completion) {
      BbpManagerImpl.doOnBes2BikeConnected$1 $continuation;
      label289: {
         if (completion instanceof BbpManagerImpl.doOnBes2BikeConnected$1) {
            $continuation = (BbpManagerImpl.doOnBes2BikeConnected$1)completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label289;
            }
         }

         $continuation = new BbpManagerImpl.doOnBes2BikeConnected$1(this, completion);
      }

      Object $result = $continuation.result;
      Object suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Bes2ComponentContext bbp1Context;
      boolean bbp1Change;
      Object contextAndChangedPair;
      switch ($continuation.label) {
         case 0: {
            ResultKt.throwOnFailure($result);
            if (!CoroutineScopeKt.isActive($this$doOnBes2BikeConnected)) {
               return Unit.INSTANCE;
            }

            Bes2GatewaySharedView gatewayBbp1C0 = this.gateway;
            Bes2UdsDataPoint.ICallable testerPresentDpC0 = Bes2Uds.BBP1.INSTANCE.getTesterPresent();
            Unit unitArgC0 = Unit.INSTANCE;
            $continuation.L$0 = this;
            $continuation.L$1 = $this$doOnBes2BikeConnected;
            $continuation.label = 1;
            Object testerPresentResultC0 = gatewayBbp1C0.call(testerPresentDpC0, unitArgC0, $continuation);
            if (testerPresentResultC0 == suspended) {
               return suspended;
            }

            Boolean bbp1ConnectedRawC0 = (Boolean)((Either)testerPresentResultC0)
               .observeLeft(lp$0 -> BbpManagerImpl.doOnBes2BikeConnected$lambda$1((com.bosch.ebike.diagnostic.common.common.ErrorResult)lp$0))
               .mapRight(lp$0 -> BbpManagerImpl.doOnBes2BikeConnected$lambda$2((kotlin.Unit)lp$0))
               .orElse(Boxing.boxBoolean(false));
            Bes2GatewaySharedView gatewayBbp2C0 = this.gateway;
            testerPresentDpC0 = Bes2Uds.BBP2.INSTANCE.getTesterPresent();
            unitArgC0 = Unit.INSTANCE;
            $continuation.L$0 = this;
            $continuation.L$1 = $this$doOnBes2BikeConnected;
            $continuation.L$2 = bbp1ConnectedRawC0;
            $continuation.label = 2;
            Object resultC0 = gatewayBbp2C0.call(testerPresentDpC0, unitArgC0, $continuation);
            if (resultC0 == suspended) {
               return suspended;
            }

            Boolean bbp2ConnectedRawC0 = (Boolean)((Either)resultC0)
               .observeLeft(lp$0 -> BbpManagerImpl.doOnBes2BikeConnected$lambda$3((com.bosch.ebike.diagnostic.common.common.ErrorResult)lp$0))
               .mapRight(lp$0 -> BbpManagerImpl.doOnBes2BikeConnected$lambda$4((kotlin.Unit)lp$0))
               .orElse(Boxing.boxBoolean(false));
            Intrinsics.checkNotNullExpressionValue(bbp1ConnectedRawC0, "bbp1Connected");
            boolean bbp1ConnectedC0 = bbp1ConnectedRawC0;
            Bes2BbpAdapterImpl bbp1AdapterC0 = this.bbp1;
            Bes2Uds.BBP bbpBaseC0 = Bes2Uds.BBP1.INSTANCE;
            $continuation.L$0 = this;
            $continuation.L$1 = $this$doOnBes2BikeConnected;
            $continuation.L$2 = bbp2ConnectedRawC0;
            $continuation.label = 3;
            resultC0 = this.getContextAndChanged(bbp1ConnectedC0, bbp1AdapterC0, bbpBaseC0, $continuation);
            if (resultC0 == suspended) {
               return suspended;
            }

            Pair contextPairC0 = (Pair)resultC0;
            bbp1Context = (Bes2ComponentContext)contextPairC0.component1();
            bbp1Change = (Boolean)contextPairC0.component2();
            Intrinsics.checkNotNullExpressionValue(bbp2ConnectedRawC0, "bbp2Connected");
            boolean bbp2ConnectedC0 = bbp2ConnectedRawC0;
            Bes2BbpAdapterImpl bbp2AdapterC0 = this.bbp2;
            bbpBaseC0 = Bes2Uds.BBP2.INSTANCE;
            $continuation.L$0 = this;
            $continuation.L$1 = $this$doOnBes2BikeConnected;
            $continuation.L$2 = bbp1Context;
            $continuation.Z$0 = bbp1Change;
            $continuation.label = 4;
            contextAndChangedPair = this.getContextAndChanged(bbp2ConnectedC0, bbp2AdapterC0, bbpBaseC0, $continuation);
            if (contextAndChangedPair == suspended) {
               return suspended;
            }
            break;
         }
         case 1: {
            $this$doOnBes2BikeConnected = (CoroutineScope)$continuation.L$1;

            ResultKt.throwOnFailure($result);
            Boolean bbp1ConnectedRawC1 = (Boolean)((Either)$result)
               .observeLeft(lp$0 -> BbpManagerImpl.doOnBes2BikeConnected$lambda$1((com.bosch.ebike.diagnostic.common.common.ErrorResult)lp$0))
               .mapRight(lp$0 -> BbpManagerImpl.doOnBes2BikeConnected$lambda$2((kotlin.Unit)lp$0))
               .orElse(Boxing.boxBoolean(false));
            Bes2GatewaySharedView gatewayBbp2C1 = this.gateway;
            Bes2UdsDataPoint.ICallable testerPresentDpC1 = Bes2Uds.BBP2.INSTANCE.getTesterPresent();
            Unit unitArgC1 = Unit.INSTANCE;
            $continuation.L$0 = this;
            $continuation.L$1 = $this$doOnBes2BikeConnected;
            $continuation.L$2 = bbp1ConnectedRawC1;
            $continuation.label = 2;
            Object resultC1 = gatewayBbp2C1.call(testerPresentDpC1, unitArgC1, $continuation);
            if (resultC1 == suspended) {
               return suspended;
            }

            Boolean bbp2ConnectedRawC1 = (Boolean)((Either)resultC1)
               .observeLeft(lp$0 -> BbpManagerImpl.doOnBes2BikeConnected$lambda$3((com.bosch.ebike.diagnostic.common.common.ErrorResult)lp$0))
               .mapRight(lp$0 -> BbpManagerImpl.doOnBes2BikeConnected$lambda$4((kotlin.Unit)lp$0))
               .orElse(Boxing.boxBoolean(false));
            Intrinsics.checkNotNullExpressionValue(bbp1ConnectedRawC1, "bbp1Connected");
            boolean bbp1ConnectedC1 = bbp1ConnectedRawC1;
            Bes2BbpAdapterImpl bbp1AdapterC1 = this.bbp1;
            Bes2Uds.BBP bbpBaseC1 = Bes2Uds.BBP1.INSTANCE;
            $continuation.L$0 = this;
            $continuation.L$1 = $this$doOnBes2BikeConnected;
            $continuation.L$2 = bbp2ConnectedRawC1;
            $continuation.label = 3;
            resultC1 = this.getContextAndChanged(bbp1ConnectedC1, bbp1AdapterC1, bbpBaseC1, $continuation);
            if (resultC1 == suspended) {
               return suspended;
            }

            Pair contextPairC1 = (Pair)resultC1;
            bbp1Context = (Bes2ComponentContext)contextPairC1.component1();
            bbp1Change = (Boolean)contextPairC1.component2();
            Intrinsics.checkNotNullExpressionValue(bbp2ConnectedRawC1, "bbp2Connected");
            boolean bbp2ConnectedC1 = bbp2ConnectedRawC1;
            Bes2BbpAdapterImpl bbp2AdapterC1 = this.bbp2;
            bbpBaseC1 = Bes2Uds.BBP2.INSTANCE;
            $continuation.L$0 = this;
            $continuation.L$1 = $this$doOnBes2BikeConnected;
            $continuation.L$2 = bbp1Context;
            $continuation.Z$0 = bbp1Change;
            $continuation.label = 4;
            contextAndChangedPair = this.getContextAndChanged(bbp2ConnectedC1, bbp2AdapterC1, bbpBaseC1, $continuation);
            if (contextAndChangedPair == suspended) {
               return suspended;
            }
            break;
         }
         case 2: {
            Boolean bbp1Connected = (Boolean)$continuation.L$2;
            $this$doOnBes2BikeConnected = (CoroutineScope)$continuation.L$1;

            ResultKt.throwOnFailure($result);
            Boolean bbp2ConnectedRawC2 = (Boolean)((Either)$result)
               .observeLeft(lp$0 -> BbpManagerImpl.doOnBes2BikeConnected$lambda$3((com.bosch.ebike.diagnostic.common.common.ErrorResult)lp$0))
               .mapRight(lp$0 -> BbpManagerImpl.doOnBes2BikeConnected$lambda$4((kotlin.Unit)lp$0))
               .orElse(Boxing.boxBoolean(false));
            Intrinsics.checkNotNullExpressionValue(bbp1Connected, "bbp1Connected");
            boolean connectedC2 = bbp1Connected;
            Bes2BbpAdapterImpl adapterC2 = this.bbp1;
            Bes2Uds.BBP baseC2 = Bes2Uds.BBP1.INSTANCE;
            $continuation.L$0 = this;
            $continuation.L$1 = $this$doOnBes2BikeConnected;
            $continuation.L$2 = bbp2ConnectedRawC2;
            $continuation.label = 3;
            contextAndChangedPair = this.getContextAndChanged(connectedC2, adapterC2, baseC2, $continuation);
            if (contextAndChangedPair == suspended) {
               return suspended;
            }

            Pair contextPairC2 = (Pair)contextAndChangedPair;
            bbp1Context = (Bes2ComponentContext)contextPairC2.component1();
            bbp1Change = (Boolean)contextPairC2.component2();
            Intrinsics.checkNotNullExpressionValue(bbp2ConnectedRawC2, "bbp2Connected");
            connectedC2 = bbp2ConnectedRawC2;
            adapterC2 = this.bbp2;
            baseC2 = Bes2Uds.BBP2.INSTANCE;
            $continuation.L$0 = this;
            $continuation.L$1 = $this$doOnBes2BikeConnected;
            $continuation.L$2 = bbp1Context;
            $continuation.Z$0 = bbp1Change;
            $continuation.label = 4;
            contextAndChangedPair = this.getContextAndChanged(connectedC2, adapterC2, baseC2, $continuation);
            if (contextAndChangedPair == suspended) {
               return suspended;
            }
            break;
         }
         case 3: {
            Boolean bbp2Connected = (Boolean)$continuation.L$2;
            $this$doOnBes2BikeConnected = (CoroutineScope)$continuation.L$1;

            ResultKt.throwOnFailure($result);
            Pair contextPairC3 = (Pair)$result;
            bbp1Context = (Bes2ComponentContext)contextPairC3.component1();
            bbp1Change = (Boolean)contextPairC3.component2();
            Intrinsics.checkNotNullExpressionValue(bbp2Connected, "bbp2Connected");
            boolean bbp2ConnectedC3 = bbp2Connected;
            Bes2BbpAdapterImpl bbp2AdapterC3 = this.bbp2;
            Bes2Uds.BBP bbpBaseC3 = Bes2Uds.BBP2.INSTANCE;
            $continuation.L$0 = this;
            $continuation.L$1 = $this$doOnBes2BikeConnected;
            $continuation.L$2 = bbp1Context;
            $continuation.Z$0 = bbp1Change;
            $continuation.label = 4;
            contextAndChangedPair = this.getContextAndChanged(bbp2ConnectedC3, bbp2AdapterC3, bbpBaseC3, $continuation);
            if (contextAndChangedPair == suspended) {
               return suspended;
            }
            break;
         }
         case 4: {
            bbp1Change = $continuation.Z$0;
            bbp1Context = (Bes2ComponentContext)$continuation.L$2;
            $this$doOnBes2BikeConnected = (CoroutineScope)$continuation.L$1;

            ResultKt.throwOnFailure($result);
            contextAndChangedPair = $result;
            break;
         }
         case 5: {
            boolean bbp2Change = $continuation.Z$1;
            bbp1Change = $continuation.Z$0;
            Bes2ComponentContext bbp2Context = (Bes2ComponentContext)$continuation.L$3;
            bbp1Context = (Bes2ComponentContext)$continuation.L$2;
            $this$doOnBes2BikeConnected = (CoroutineScope)$continuation.L$1;

            ResultKt.throwOnFailure($result);
            UShort fblCounter = (UShort)$result;
            boolean booleanFlagC5;
            if (fblCounter != null) {
               short fblCounterValueC5 = KotlinBruecke.UShort_unbox$impl(fblCounter);
               byte zeroC5 = 0;
               booleanFlagC5 = UnsignedKt.uintCompare(KotlinBruecke.UInt_constructor$impl(fblCounterValueC5 & 65535), zeroC5) > 0;
            } else {
               booleanFlagC5 = false;
            }

            this._batteryInFblDetected.setValue(Boxing.boxBoolean(booleanFlagC5));
            if (bbp1Change) {
               Bes2BbpAdapterImpl bbp1AdapterC5 = this.bbp1;
               $continuation.L$0 = this;
               $continuation.L$1 = $this$doOnBes2BikeConnected;
               $continuation.L$2 = bbp2Context;
               $continuation.L$3 = null;
               $continuation.Z$0 = bbp2Change;
               $continuation.label = 6;
               if (bbp1AdapterC5.changeContext(bbp1Context, $continuation) == suspended) {
                  return suspended;
               }
            }

            if (bbp2Change) {
               Bes2BbpAdapterImpl bbp2AdapterC5 = this.bbp2;
               $continuation.L$0 = this;
               $continuation.L$1 = $this$doOnBes2BikeConnected;
               $continuation.L$2 = null;
               $continuation.L$3 = null;
               $continuation.label = 7;
               if (bbp2AdapterC5.changeContext(bbp2Context, $continuation) == suspended) {
                  return suspended;
               }
            }

            long pollingDelayC5 = this.settings.get(Setting.Bes2UdsComponentTesterPresentPollingMs).longValue();
            $continuation.L$0 = this;
            $continuation.L$1 = $this$doOnBes2BikeConnected;
            $continuation.L$2 = null;
            $continuation.L$3 = null;
            $continuation.label = 8;
            if (DelayKt.delay(pollingDelayC5, $continuation) == suspended) {
               return suspended;
            }

            if (!CoroutineScopeKt.isActive($this$doOnBes2BikeConnected)) {
               return Unit.INSTANCE;
            }

            Bes2GatewaySharedView gatewayBbp1C5 = this.gateway;
            Bes2UdsDataPoint.ICallable testerPresentDpC5 = Bes2Uds.BBP1.INSTANCE.getTesterPresent();
            Unit unitArgC5 = Unit.INSTANCE;
            $continuation.L$0 = this;
            $continuation.L$1 = $this$doOnBes2BikeConnected;
            $continuation.label = 1;
            Object testerPresentResultC5 = gatewayBbp1C5.call(testerPresentDpC5, unitArgC5, $continuation);
            if (testerPresentResultC5 == suspended) {
               return suspended;
            }

            Boolean bbp1Connected = (Boolean)((Either)testerPresentResultC5)
               .observeLeft(lp$0 -> BbpManagerImpl.doOnBes2BikeConnected$lambda$1((com.bosch.ebike.diagnostic.common.common.ErrorResult)lp$0))
               .mapRight(lp$0 -> BbpManagerImpl.doOnBes2BikeConnected$lambda$2((kotlin.Unit)lp$0))
               .orElse(Boxing.boxBoolean(false));
            Bes2GatewaySharedView gatewayBbp2C5 = this.gateway;
            Bes2UdsDataPoint.ICallable testerPresentDp2C5 = Bes2Uds.BBP2.INSTANCE.getTesterPresent();
            unitArgC5 = Unit.INSTANCE;
            $continuation.L$0 = this;
            $continuation.L$1 = $this$doOnBes2BikeConnected;
            $continuation.L$2 = bbp1Connected;
            $continuation.label = 2;
            Object resultC5 = gatewayBbp2C5.call(testerPresentDp2C5, unitArgC5, $continuation);
            if (resultC5 == suspended) {
               return suspended;
            }

            Boolean bbp2Connectedx = (Boolean)((Either)resultC5)
               .observeLeft(lp$0 -> BbpManagerImpl.doOnBes2BikeConnected$lambda$3((com.bosch.ebike.diagnostic.common.common.ErrorResult)lp$0))
               .mapRight(lp$0 -> BbpManagerImpl.doOnBes2BikeConnected$lambda$4((kotlin.Unit)lp$0))
               .orElse(Boxing.boxBoolean(false));
            Intrinsics.checkNotNullExpressionValue(bbp1Connected, "bbp1Connected");
            booleanFlagC5 = bbp1Connected;
            Bes2BbpAdapterImpl bbp1Adapter2C5 = this.bbp1;
            Bes2Uds.BBP bbpBaseC5 = Bes2Uds.BBP1.INSTANCE;
            $continuation.L$0 = this;
            $continuation.L$1 = $this$doOnBes2BikeConnected;
            $continuation.L$2 = bbp2Connectedx;
            $continuation.label = 3;
            resultC5 = this.getContextAndChanged(booleanFlagC5, bbp1Adapter2C5, bbpBaseC5, $continuation);
            if (resultC5 == suspended) {
               return suspended;
            }

            Pair contextPairC5 = (Pair)resultC5;
            bbp1Context = (Bes2ComponentContext)contextPairC5.component1();
            bbp1Change = (Boolean)contextPairC5.component2();
            Intrinsics.checkNotNullExpressionValue(bbp2Connectedx, "bbp2Connected");
            booleanFlagC5 = bbp2Connectedx;
            Bes2BbpAdapterImpl bbp2Adapter2C5 = this.bbp2;
            bbpBaseC5 = Bes2Uds.BBP2.INSTANCE;
            $continuation.L$0 = this;
            $continuation.L$1 = $this$doOnBes2BikeConnected;
            $continuation.L$2 = bbp1Context;
            $continuation.Z$0 = bbp1Change;
            $continuation.label = 4;
            contextAndChangedPair = this.getContextAndChanged(booleanFlagC5, bbp2Adapter2C5, bbpBaseC5, $continuation);
            if (contextAndChangedPair == suspended) {
               return suspended;
            }
            break;
         }
         case 6: {
            boolean bbp2Change = $continuation.Z$0;
            Bes2ComponentContext bbp2Context = (Bes2ComponentContext)$continuation.L$2;
            $this$doOnBes2BikeConnected = (CoroutineScope)$continuation.L$1;

            ResultKt.throwOnFailure($result);
            if (bbp2Change) {
               Bes2BbpAdapterImpl bbp2AdapterC6 = this.bbp2;
               $continuation.L$0 = this;
               $continuation.L$1 = $this$doOnBes2BikeConnected;
               $continuation.L$2 = null;
               $continuation.L$3 = null;
               $continuation.label = 7;
               if (bbp2AdapterC6.changeContext(bbp2Context, $continuation) == suspended) {
                  return suspended;
               }
            }

            long pollingDelayC6 = this.settings.get(Setting.Bes2UdsComponentTesterPresentPollingMs).longValue();
            $continuation.L$0 = this;
            $continuation.L$1 = $this$doOnBes2BikeConnected;
            $continuation.L$2 = null;
            $continuation.L$3 = null;
            $continuation.label = 8;
            if (DelayKt.delay(pollingDelayC6, $continuation) == suspended) {
               return suspended;
            }

            if (!CoroutineScopeKt.isActive($this$doOnBes2BikeConnected)) {
               return Unit.INSTANCE;
            }

            Bes2GatewaySharedView gatewayBbp1C6 = this.gateway;
            Bes2UdsDataPoint.ICallable testerPresentDpC6 = Bes2Uds.BBP1.INSTANCE.getTesterPresent();
            Unit unitArgC6 = Unit.INSTANCE;
            $continuation.L$0 = this;
            $continuation.L$1 = $this$doOnBes2BikeConnected;
            $continuation.label = 1;
            Object testerPresentResultC6 = gatewayBbp1C6.call(testerPresentDpC6, unitArgC6, $continuation);
            if (testerPresentResultC6 == suspended) {
               return suspended;
            }

            Boolean bbp1ConnectedRawC6 = (Boolean)((Either)testerPresentResultC6)
               .observeLeft(lp$0 -> BbpManagerImpl.doOnBes2BikeConnected$lambda$1((com.bosch.ebike.diagnostic.common.common.ErrorResult)lp$0))
               .mapRight(lp$0 -> BbpManagerImpl.doOnBes2BikeConnected$lambda$2((kotlin.Unit)lp$0))
               .orElse(Boxing.boxBoolean(false));
            Bes2GatewaySharedView gatewayBbp2C6 = this.gateway;
            testerPresentDpC6 = Bes2Uds.BBP2.INSTANCE.getTesterPresent();
            unitArgC6 = Unit.INSTANCE;
            $continuation.L$0 = this;
            $continuation.L$1 = $this$doOnBes2BikeConnected;
            $continuation.L$2 = bbp1ConnectedRawC6;
            $continuation.label = 2;
            Object resultC6 = gatewayBbp2C6.call(testerPresentDpC6, unitArgC6, $continuation);
            if (resultC6 == suspended) {
               return suspended;
            }

            Boolean bbp2ConnectedRawC6 = (Boolean)((Either)resultC6)
               .observeLeft(lp$0 -> BbpManagerImpl.doOnBes2BikeConnected$lambda$3((com.bosch.ebike.diagnostic.common.common.ErrorResult)lp$0))
               .mapRight(lp$0 -> BbpManagerImpl.doOnBes2BikeConnected$lambda$4((kotlin.Unit)lp$0))
               .orElse(Boxing.boxBoolean(false));
            Intrinsics.checkNotNullExpressionValue(bbp1ConnectedRawC6, "bbp1Connected");
            boolean bbp1ConnectedC6 = bbp1ConnectedRawC6;
            Bes2BbpAdapterImpl bbp1AdapterC6 = this.bbp1;
            Bes2Uds.BBP bbpBaseC6 = Bes2Uds.BBP1.INSTANCE;
            $continuation.L$0 = this;
            $continuation.L$1 = $this$doOnBes2BikeConnected;
            $continuation.L$2 = bbp2ConnectedRawC6;
            $continuation.label = 3;
            resultC6 = this.getContextAndChanged(bbp1ConnectedC6, bbp1AdapterC6, bbpBaseC6, $continuation);
            if (resultC6 == suspended) {
               return suspended;
            }

            Pair contextPairC6 = (Pair)resultC6;
            bbp1Context = (Bes2ComponentContext)contextPairC6.component1();
            bbp1Change = (Boolean)contextPairC6.component2();
            Intrinsics.checkNotNullExpressionValue(bbp2ConnectedRawC6, "bbp2Connected");
            boolean bbp2ConnectedC6 = bbp2ConnectedRawC6;
            Bes2BbpAdapterImpl bbp2AdapterC6 = this.bbp2;
            bbpBaseC6 = Bes2Uds.BBP2.INSTANCE;
            $continuation.L$0 = this;
            $continuation.L$1 = $this$doOnBes2BikeConnected;
            $continuation.L$2 = bbp1Context;
            $continuation.Z$0 = bbp1Change;
            $continuation.label = 4;
            contextAndChangedPair = this.getContextAndChanged(bbp2ConnectedC6, bbp2AdapterC6, bbpBaseC6, $continuation);
            if (contextAndChangedPair == suspended) {
               return suspended;
            }
            break;
         }
         case 7: {
            $this$doOnBes2BikeConnected = (CoroutineScope)$continuation.L$1;

            ResultKt.throwOnFailure($result);
            long pollingDelayC7 = this.settings.get(Setting.Bes2UdsComponentTesterPresentPollingMs).longValue();
            $continuation.L$0 = this;
            $continuation.L$1 = $this$doOnBes2BikeConnected;
            $continuation.L$2 = null;
            $continuation.L$3 = null;
            $continuation.label = 8;
            if (DelayKt.delay(pollingDelayC7, $continuation) == suspended) {
               return suspended;
            }

            if (!CoroutineScopeKt.isActive($this$doOnBes2BikeConnected)) {
               return Unit.INSTANCE;
            }

            Bes2GatewaySharedView gatewayBbp1C7 = this.gateway;
            Bes2UdsDataPoint.ICallable testerPresentDpC7 = Bes2Uds.BBP1.INSTANCE.getTesterPresent();
            Unit unitArgC7 = Unit.INSTANCE;
            $continuation.L$0 = this;
            $continuation.L$1 = $this$doOnBes2BikeConnected;
            $continuation.label = 1;
            Object testerPresentResultC7 = gatewayBbp1C7.call(testerPresentDpC7, unitArgC7, $continuation);
            if (testerPresentResultC7 == suspended) {
               return suspended;
            }

            Boolean bbp1ConnectedRawC7 = (Boolean)((Either)testerPresentResultC7)
               .observeLeft(lp$0 -> BbpManagerImpl.doOnBes2BikeConnected$lambda$1((com.bosch.ebike.diagnostic.common.common.ErrorResult)lp$0))
               .mapRight(lp$0 -> BbpManagerImpl.doOnBes2BikeConnected$lambda$2((kotlin.Unit)lp$0))
               .orElse(Boxing.boxBoolean(false));
            Bes2GatewaySharedView gatewayBbp2C7 = this.gateway;
            testerPresentDpC7 = Bes2Uds.BBP2.INSTANCE.getTesterPresent();
            unitArgC7 = Unit.INSTANCE;
            $continuation.L$0 = this;
            $continuation.L$1 = $this$doOnBes2BikeConnected;
            $continuation.L$2 = bbp1ConnectedRawC7;
            $continuation.label = 2;
            Object resultC7 = gatewayBbp2C7.call(testerPresentDpC7, unitArgC7, $continuation);
            if (resultC7 == suspended) {
               return suspended;
            }

            Boolean bbp2ConnectedRawC7 = (Boolean)((Either)resultC7)
               .observeLeft(lp$0 -> BbpManagerImpl.doOnBes2BikeConnected$lambda$3((com.bosch.ebike.diagnostic.common.common.ErrorResult)lp$0))
               .mapRight(lp$0 -> BbpManagerImpl.doOnBes2BikeConnected$lambda$4((kotlin.Unit)lp$0))
               .orElse(Boxing.boxBoolean(false));
            Intrinsics.checkNotNullExpressionValue(bbp1ConnectedRawC7, "bbp1Connected");
            boolean bbp1ConnectedC7 = bbp1ConnectedRawC7;
            Bes2BbpAdapterImpl bbp1AdapterC7 = this.bbp1;
            Bes2Uds.BBP bbpBaseC7 = Bes2Uds.BBP1.INSTANCE;
            $continuation.L$0 = this;
            $continuation.L$1 = $this$doOnBes2BikeConnected;
            $continuation.L$2 = bbp2ConnectedRawC7;
            $continuation.label = 3;
            resultC7 = this.getContextAndChanged(bbp1ConnectedC7, bbp1AdapterC7, bbpBaseC7, $continuation);
            if (resultC7 == suspended) {
               return suspended;
            }

            Pair contextPairC7 = (Pair)resultC7;
            bbp1Context = (Bes2ComponentContext)contextPairC7.component1();
            bbp1Change = (Boolean)contextPairC7.component2();
            Intrinsics.checkNotNullExpressionValue(bbp2ConnectedRawC7, "bbp2Connected");
            boolean bbp2ConnectedC7 = bbp2ConnectedRawC7;
            Bes2BbpAdapterImpl bbp2AdapterC7 = this.bbp2;
            bbpBaseC7 = Bes2Uds.BBP2.INSTANCE;
            $continuation.L$0 = this;
            $continuation.L$1 = $this$doOnBes2BikeConnected;
            $continuation.L$2 = bbp1Context;
            $continuation.Z$0 = bbp1Change;
            $continuation.label = 4;
            contextAndChangedPair = this.getContextAndChanged(bbp2ConnectedC7, bbp2AdapterC7, bbpBaseC7, $continuation);
            if (contextAndChangedPair == suspended) {
               return suspended;
            }
            break;
         }
         case 8: {
            $this$doOnBes2BikeConnected = (CoroutineScope)$continuation.L$1;

            ResultKt.throwOnFailure($result);
            if (!CoroutineScopeKt.isActive($this$doOnBes2BikeConnected)) {
               return Unit.INSTANCE;
            }

            Bes2GatewaySharedView gatewayBbp1C8 = this.gateway;
            Bes2UdsDataPoint.ICallable testerPresentDpC8 = Bes2Uds.BBP1.INSTANCE.getTesterPresent();
            Unit unitArgC8 = Unit.INSTANCE;
            $continuation.L$0 = this;
            $continuation.L$1 = $this$doOnBes2BikeConnected;
            $continuation.label = 1;
            Object testerPresentResultC8 = gatewayBbp1C8.call(testerPresentDpC8, unitArgC8, $continuation);
            if (testerPresentResultC8 == suspended) {
               return suspended;
            }

            Boolean bbp1Connected = (Boolean)((Either)testerPresentResultC8)
               .observeLeft(lp$0 -> BbpManagerImpl.doOnBes2BikeConnected$lambda$1((com.bosch.ebike.diagnostic.common.common.ErrorResult)lp$0))
               .mapRight(lp$0 -> BbpManagerImpl.doOnBes2BikeConnected$lambda$2((kotlin.Unit)lp$0))
               .orElse(Boxing.boxBoolean(false));
            Bes2GatewaySharedView gatewayBbp2C8 = this.gateway;
            testerPresentDpC8 = Bes2Uds.BBP2.INSTANCE.getTesterPresent();
            unitArgC8 = Unit.INSTANCE;
            $continuation.L$0 = this;
            $continuation.L$1 = $this$doOnBes2BikeConnected;
            $continuation.L$2 = bbp1Connected;
            $continuation.label = 2;
            Object resultC8 = gatewayBbp2C8.call(testerPresentDpC8, unitArgC8, $continuation);
            if (resultC8 == suspended) {
               return suspended;
            }

            Boolean bbp2Connectedx = (Boolean)((Either)resultC8)
               .observeLeft(lp$0 -> BbpManagerImpl.doOnBes2BikeConnected$lambda$3((com.bosch.ebike.diagnostic.common.common.ErrorResult)lp$0))
               .mapRight(lp$0 -> BbpManagerImpl.doOnBes2BikeConnected$lambda$4((kotlin.Unit)lp$0))
               .orElse(Boxing.boxBoolean(false));
            Intrinsics.checkNotNullExpressionValue(bbp1Connected, "bbp1Connected");
            boolean bbp1ConnectedC8 = bbp1Connected;
            Bes2BbpAdapterImpl bbp1AdapterC8 = this.bbp1;
            Bes2Uds.BBP bbpBaseC8 = Bes2Uds.BBP1.INSTANCE;
            $continuation.L$0 = this;
            $continuation.L$1 = $this$doOnBes2BikeConnected;
            $continuation.L$2 = bbp2Connectedx;
            $continuation.label = 3;
            resultC8 = this.getContextAndChanged(bbp1ConnectedC8, bbp1AdapterC8, bbpBaseC8, $continuation);
            if (resultC8 == suspended) {
               return suspended;
            }

            Pair contextPairC8 = (Pair)resultC8;
            bbp1Context = (Bes2ComponentContext)contextPairC8.component1();
            bbp1Change = (Boolean)contextPairC8.component2();
            Intrinsics.checkNotNullExpressionValue(bbp2Connectedx, "bbp2Connected");
            boolean bbp2ConnectedC8 = bbp2Connectedx;
            Bes2BbpAdapterImpl bbp2AdapterC8 = this.bbp2;
            bbpBaseC8 = Bes2Uds.BBP2.INSTANCE;
            $continuation.L$0 = this;
            $continuation.L$1 = $this$doOnBes2BikeConnected;
            $continuation.L$2 = bbp1Context;
            $continuation.Z$0 = bbp1Change;
            $continuation.label = 4;
            contextAndChangedPair = this.getContextAndChanged(bbp2ConnectedC8, bbp2AdapterC8, bbpBaseC8, $continuation);
            if (contextAndChangedPair == suspended) {
               return suspended;
            }
            break;
         }
         default: {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      do {
         Pair contextPairLoop = (Pair)contextAndChangedPair;
         Bes2ComponentContext bbp2Context = (Bes2ComponentContext)contextPairLoop.component1();
         boolean bbp2Change = (Boolean)contextPairLoop.component2();
         if (bbp1Context != Bes2ComponentContext.BOOTLOADER) {
            if (bbp2Context == Bes2ComponentContext.BOOTLOADER) {
               this._batteryInFblDetected.setValue(Boxing.boxBoolean(true));
            } else if (!bbp1Change) {
               if (bbp2Change) {
                  $continuation.L$0 = this;
                  $continuation.L$1 = $this$doOnBes2BikeConnected;
                  $continuation.L$2 = bbp1Context;
                  $continuation.L$3 = bbp2Context;
                  $continuation.Z$0 = bbp1Change;
                  $continuation.Z$1 = bbp2Change;
                  $continuation.label = 5;
                  contextAndChangedPair = this.getBatteryFblPingCounter$162jBTc($continuation);
                  if (contextAndChangedPair == suspended) {
                     return suspended;
                  }

                  UShort fblCounter = (UShort)contextAndChangedPair;
                  boolean fblDetectedLoop;
                  if (fblCounter != null) {
                     short fblCounterValueLoop = KotlinBruecke.UShort_unbox$impl(fblCounter);
                     byte zeroLoop = 0;
                     fblDetectedLoop = UnsignedKt.uintCompare(KotlinBruecke.UInt_constructor$impl(fblCounterValueLoop & 65535), zeroLoop) > 0;
                  } else {
                     fblDetectedLoop = false;
                  }

                  this._batteryInFblDetected.setValue(Boxing.boxBoolean(fblDetectedLoop));
               }
            } else {
               $continuation.L$0 = this;
               $continuation.L$1 = $this$doOnBes2BikeConnected;
               $continuation.L$2 = bbp1Context;
               $continuation.L$3 = bbp2Context;
               $continuation.Z$0 = bbp1Change;
               $continuation.Z$1 = bbp2Change;
               $continuation.label = 5;
               contextAndChangedPair = this.getBatteryFblPingCounter$162jBTc($continuation);
               if (contextAndChangedPair == suspended) {
                  return suspended;
               }

               UShort fblCounterLoop = (UShort)contextAndChangedPair;
               boolean fblDetectedLoop2;
               if (fblCounterLoop != null) {
                  short fblCounterValueLoop2 = KotlinBruecke.UShort_unbox$impl(fblCounterLoop);
                  byte zeroLoop2 = 0;
                  fblDetectedLoop2 = UnsignedKt.uintCompare(KotlinBruecke.UInt_constructor$impl(fblCounterValueLoop2 & 65535), zeroLoop2) > 0;
               } else {
                  fblDetectedLoop2 = false;
               }

               this._batteryInFblDetected.setValue(Boxing.boxBoolean(fblDetectedLoop2));
            }
         } else {
            this._batteryInFblDetected.setValue(Boxing.boxBoolean(true));
         }

         if (bbp1Change) {
            Bes2BbpAdapterImpl bbp1AdapterLoop = this.bbp1;
            $continuation.L$0 = this;
            $continuation.L$1 = $this$doOnBes2BikeConnected;
            $continuation.L$2 = bbp2Context;
            $continuation.L$3 = null;
            $continuation.Z$0 = bbp2Change;
            $continuation.label = 6;
            if (bbp1AdapterLoop.changeContext(bbp1Context, $continuation) == suspended) {
               return suspended;
            }
         }

         if (bbp2Change) {
            Bes2BbpAdapterImpl bbp2AdapterLoop = this.bbp2;
            $continuation.L$0 = this;
            $continuation.L$1 = $this$doOnBes2BikeConnected;
            $continuation.L$2 = null;
            $continuation.L$3 = null;
            $continuation.label = 7;
            if (bbp2AdapterLoop.changeContext(bbp2Context, $continuation) == suspended) {
               return suspended;
            }
         }

         long pollingDelayLoop = this.settings.get(Setting.Bes2UdsComponentTesterPresentPollingMs).longValue();
         $continuation.L$0 = this;
         $continuation.L$1 = $this$doOnBes2BikeConnected;
         $continuation.L$2 = null;
         $continuation.L$3 = null;
         $continuation.label = 8;
         if (DelayKt.delay(pollingDelayLoop, $continuation) == suspended) {
            return suspended;
         }

         if (!CoroutineScopeKt.isActive($this$doOnBes2BikeConnected)) {
            return Unit.INSTANCE;
         }

         Bes2GatewaySharedView gatewayBbp1Loop = this.gateway;
         Bes2UdsDataPoint.ICallable testerPresentDpLoop = Bes2Uds.BBP1.INSTANCE.getTesterPresent();
         Unit unitArgLoop = Unit.INSTANCE;
         $continuation.L$0 = this;
         $continuation.L$1 = $this$doOnBes2BikeConnected;
         $continuation.label = 1;
         Object testerPresentResultLoop = gatewayBbp1Loop.call(testerPresentDpLoop, unitArgLoop, $continuation);
         if (testerPresentResultLoop == suspended) {
            return suspended;
         }

         Boolean bbp1ConnectedRawLoop = (Boolean)((Either)testerPresentResultLoop)
            .observeLeft(lp$0 -> BbpManagerImpl.doOnBes2BikeConnected$lambda$1((com.bosch.ebike.diagnostic.common.common.ErrorResult)lp$0))
            .mapRight(lp$0 -> BbpManagerImpl.doOnBes2BikeConnected$lambda$2((kotlin.Unit)lp$0))
            .orElse(Boxing.boxBoolean(false));
         Bes2GatewaySharedView gatewayBbp2Loop = this.gateway;
         testerPresentDpLoop = Bes2Uds.BBP2.INSTANCE.getTesterPresent();
         unitArgLoop = Unit.INSTANCE;
         $continuation.L$0 = this;
         $continuation.L$1 = $this$doOnBes2BikeConnected;
         $continuation.L$2 = bbp1ConnectedRawLoop;
         $continuation.label = 2;
         Object resultLoop = gatewayBbp2Loop.call(testerPresentDpLoop, unitArgLoop, $continuation);
         if (resultLoop == suspended) {
            return suspended;
         }

         Boolean bbp2ConnectedRawLoop = (Boolean)((Either)resultLoop)
            .observeLeft(lp$0 -> BbpManagerImpl.doOnBes2BikeConnected$lambda$3((com.bosch.ebike.diagnostic.common.common.ErrorResult)lp$0))
            .mapRight(lp$0 -> BbpManagerImpl.doOnBes2BikeConnected$lambda$4((kotlin.Unit)lp$0))
            .orElse(Boxing.boxBoolean(false));
         Intrinsics.checkNotNullExpressionValue(bbp1ConnectedRawLoop, "bbp1Connected");
         boolean bbp1ConnectedLoop = bbp1ConnectedRawLoop;
         Bes2BbpAdapterImpl bbp1Adapter2Loop = this.bbp1;
         Bes2Uds.BBP bbpBaseLoop = Bes2Uds.BBP1.INSTANCE;
         $continuation.L$0 = this;
         $continuation.L$1 = $this$doOnBes2BikeConnected;
         $continuation.L$2 = bbp2ConnectedRawLoop;
         $continuation.label = 3;
         resultLoop = this.getContextAndChanged(bbp1ConnectedLoop, bbp1Adapter2Loop, bbpBaseLoop, $continuation);
         if (resultLoop == suspended) {
            return suspended;
         }

         Pair contextPair2Loop = (Pair)resultLoop;
         bbp1Context = (Bes2ComponentContext)contextPair2Loop.component1();
         bbp1Change = (Boolean)contextPair2Loop.component2();
         Intrinsics.checkNotNullExpressionValue(bbp2ConnectedRawLoop, "bbp2Connected");
         boolean bbp2ConnectedLoop = bbp2ConnectedRawLoop;
         Bes2BbpAdapterImpl bbp2Adapter2Loop = this.bbp2;
         bbpBaseLoop = Bes2Uds.BBP2.INSTANCE;
         $continuation.L$0 = this;
         $continuation.L$1 = $this$doOnBes2BikeConnected;
         $continuation.L$2 = bbp1Context;
         $continuation.Z$0 = bbp1Change;
         $continuation.label = 4;
         contextAndChangedPair = this.getContextAndChanged(bbp2ConnectedLoop, bbp2Adapter2Loop, bbpBaseLoop, $continuation);
      } while (contextAndChangedPair != suspended);

      return suspended;
   }

   private final Object getContextAndChanged(
      boolean bbpConnected, Bes2BbpAdapterImpl bbp, Bes2Uds.BBP base, Continuation<? super Pair<? extends Bes2ComponentContext, Boolean>> completion
   ) {
      BbpManagerImpl.getContextAndChanged$1 $continuation;
      label40: {
         if (completion instanceof BbpManagerImpl.getContextAndChanged$1) {
            $continuation = (BbpManagerImpl.getContextAndChanged$1)completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label40;
            }
         }

         $continuation = new BbpManagerImpl.getContextAndChanged$1(this, completion);
      }

      Object $result = $continuation.result;
      Object suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Object readResult;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            if (!bbpConnected && bbp.getConnectedState().getValue().getConnected()) {
               return TuplesKt.to(null, Boxing.boxBoolean(true));
            }

            if (bbpConnected && !bbp.getConnectedState().getValue().getConnected()) {
               Bes2GatewaySharedView gatewayView = this.gateway;
               Bes2UdsDataPoint.IReadable contextDp = base.getContext();
               $continuation.label = 1;
               readResult = gatewayView.read(contextDp, $continuation);
               if (readResult == suspended) {
                  return suspended;
               }
               break;
            }

            return TuplesKt.to(null, Boxing.boxBoolean(false));
         case 1:
            ResultKt.throwOnFailure($result);
            readResult = $result;
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      Bes2ComponentContext context = (Bes2ComponentContext)((Either)readResult)
         .observeLeft(EitherUtils.log(LOGGER, "Error reading context, assuming application"))
         .orElse(Bes2ComponentContext.APPLICATION);
      return TuplesKt.to(context, Boxing.boxBoolean(true));
   }

   public final void onBes2BikeDisconnected() {
      this.reinitializeJob(this.testerPresentComponentDetectionJobMutex, new BbpManagerImpl.onBes2BikeDisconnected$1(this));
      if (this.bbp2.getConnectedState().getValue().getConnected()) {
         this.bbp2.onBes2BikeDisconnected();
      }

      if (this.bbp1.getConnectedState().getValue().getConnected()) {
         this.bbp1.onBes2BikeDisconnected();
      }

      this._batteryInFblDetected.setValue(false);
   }

   private final Object getBatteryFblPingCounter$162jBTc(Continuation<? super UShort> completion) {
      BbpManagerImpl.getBatteryFblPingCounter$1 $continuation;
      label57: {
         if (completion instanceof BbpManagerImpl.getBatteryFblPingCounter$1) {
            $continuation = (BbpManagerImpl.getBatteryFblPingCounter$1)completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label57;
            }
         }

         $continuation = new BbpManagerImpl.getBatteryFblPingCounter$1(this, completion);
      }

      Object suspended;
      Object readResult;
      label66: {
         label46: {
            label45: {
               Object $result = $continuation.result;
               suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch ($continuation.label) {
                  case 0:
                     ResultKt.throwOnFailure($result);
                     LOGGER.info("Check battery bootloader ping count");
                     Bes2GatewaySharedView gatewayView = this.gateway;
                     Bes2UdsDataPoint.ICallable enterSessionDp = Bes2Uds.BBP1.INSTANCE.getEnterSession();
                     UdsSession defaultSession = UdsSession.DEFAULT_SESSION;
                     $continuation.L$0 = this;
                     $continuation.label = 1;
                     if (gatewayView.call(enterSessionDp, defaultSession, $continuation) == suspended) {
                        return suspended;
                     }
                     break;
                  case 1:

                     ResultKt.throwOnFailure($result);
                     break;
                  case 2:

                     ResultKt.throwOnFailure($result);
                     break label45;
                  case 3:

                     ResultKt.throwOnFailure($result);
                     break label46;
                  case 4:

                     ResultKt.throwOnFailure($result);
                     readResult = $result;
                     break label66;
                  case 5:
                     Either pingCounterResponse = (Either)$continuation.L$0;
                     ResultKt.throwOnFailure($result);
                     return pingCounterResponse.orElse(null);
                  default:
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               Bes2GatewaySharedView gatewayView2 = this.gateway;
               Bes2UdsDataPoint.IWritable pingCounterWriteDp = Bes2Uds.BUI.INSTANCE.getBatteryFblPingCounter();
               UShort zeroPingCounter = KotlinBruecke.UShort_box$impl((short)0);
               $continuation.L$0 = this;
               $continuation.label = 2;
               if (gatewayView2.write(pingCounterWriteDp, zeroPingCounter, $continuation) == suspended) {
                  return suspended;
               }
            }

            long pingCounterDelay = this.settings.get(Setting.Bes2BuiBatteryFblPingCounterDelay).longValue();
            $continuation.L$0 = this;
            $continuation.label = 3;
            if (DelayKt.delay(pingCounterDelay, $continuation) == suspended) {
               return suspended;
            }
         }

         Bes2GatewaySharedView gatewayView3 = this.gateway;
         Bes2UdsDataPoint.IReadable pingCounterReadDp = Bes2Uds.BUI.INSTANCE.getBatteryFblPingCounter();
         $continuation.L$0 = this;
         $continuation.label = 4;
         readResult = gatewayView3.read(pingCounterReadDp, $continuation);
         if (readResult == suspended) {
            return suspended;
         }
      }

      Either pingCounterResponse = (Either)readResult;
      pingCounterResponse.handle(EitherUtils.log(LOGGER, "Error getting ping count"), lp$0 -> BbpManagerImpl.getBatteryFblPingCounter_162jBTc$lambda$5((kotlin.UShort)lp$0));
      Bes2GatewaySharedView gatewayView4 = this.gateway;
      Bes2UdsDataPoint.ICallable enterSessionDp2 = Bes2Uds.BBP1.INSTANCE.getEnterSession();
      UdsSession extendedSession = UdsSession.EXTENDED_SESSION;
      $continuation.L$0 = pingCounterResponse;
      $continuation.label = 5;
      return gatewayView4.call(enterSessionDp2, extendedSession, $continuation) == suspended ? suspended : pingCounterResponse.orElse(null);
   }

   private final void reinitializeJob(Object mutex, KMutableProperty0<CompletableJob> job) {
      CoroutineUtils.reinitializeJob$default(CoroutineUtils.INSTANCE, mutex, this.settings.get(Setting.Bes2ReadCancelTimeoutMs).longValue(), job, null, 8, null);
   }

   private static final void doOnBes2BikeConnected$lambda$1(ErrorResult e) {
      EitherUtils.log(LOGGER, e, "tester present failed", Level.DEBUG);
   }

   private static final Boolean doOnBes2BikeConnected$lambda$2(Unit it) {
      return true;
   }

   private static final void doOnBes2BikeConnected$lambda$3(ErrorResult e) {
      EitherUtils.log(LOGGER, e, "tester present failed", Level.DEBUG);
   }

   private static final Boolean doOnBes2BikeConnected$lambda$4(Unit it) {
      return true;
   }

   private static final void getBatteryFblPingCounter_162jBTc$lambda$5(UShort it) {
      LOGGER.info("Battery bootloader ping count: {}", it);
   }

   public static final Object access$doOnBes2BikeConnected(BbpManagerImpl $this, CoroutineScope $receiver, Continuation $completion) {
      return $this.doOnBes2BikeConnected($receiver, $completion);
   }

   public static final Object access$getContextAndChanged(
      BbpManagerImpl $this, boolean bbpConnected, Bes2BbpAdapterImpl bbp, Bes2Uds.BBP base, Continuation $completion
   ) {
      return $this.getContextAndChanged(bbpConnected, bbp, base, $completion);
   }

   public static final CompletableJob access$getTesterPresentComponentDetectionJob$p(BbpManagerImpl $this) {
      return $this.testerPresentComponentDetectionJob;
   }

   public static final void access$setTesterPresentComponentDetectionJob$p(BbpManagerImpl $this, CompletableJob $set$$$) {
      $this.testerPresentComponentDetectionJob = $set$$$;
   }

   public static final Object access$getBatteryFblPingCounter$162jBTc(BbpManagerImpl $this, Continuation $completion) {
      return $this.getBatteryFblPingCounter$162jBTc($completion);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/BbpManagerImpl$Companion;",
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
      f = "BbpManagerImpl.kt",
      l = {72, 75, 79, 80, 85, 90, 93, 96},
      i = {0, 0, 1, 1, 1, 2, 2, 2, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 6, 6, 7, 7},
      s = {
            "L$0",
            "L$1",
            "L$0",
            "L$1",
            "L$2",
            "L$0",
            "L$1",
            "L$2",
            "L$0",
            "L$1",
            "L$2",
            "Z$0",
            "L$0",
            "L$1",
            "L$2",
            "L$3",
            "Z$0",
            "Z$1",
            "L$0",
            "L$1",
            "L$2",
            "Z$0",
            "L$0",
            "L$1",
            "L$0",
            "L$1"
      },
      n = {
            "this",
            "$this$doOnBes2BikeConnected",
            "this",
            "$this$doOnBes2BikeConnected",
            "bbp1Connected",
            "this",
            "$this$doOnBes2BikeConnected",
            "bbp2Connected",
            "this",
            "$this$doOnBes2BikeConnected",
            "bbp1Context",
            "bbp1Change",
            "this",
            "$this$doOnBes2BikeConnected",
            "bbp1Context",
            "bbp2Context",
            "bbp1Change",
            "bbp2Change",
            "this",
            "$this$doOnBes2BikeConnected",
            "bbp2Context",
            "bbp2Change",
            "this",
            "$this$doOnBes2BikeConnected",
            "this",
            "$this$doOnBes2BikeConnected"
      },
      m = "doOnBes2BikeConnected",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.BbpManagerImpl"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class doOnBes2BikeConnected$1 extends ContinuationImpl {
      Object L$0;
      Object L$1;
      Object L$2;
      Object L$3;
      boolean Z$0;
      boolean Z$1;
      Object result;
      final BbpManagerImpl this$0;
      int label;

      doOnBes2BikeConnected$1(BbpManagerImpl this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return BbpManagerImpl.access$doOnBes2BikeConnected(this.this$0, null, this);
      }
   }

   @DebugMetadata(
      f = "BbpManagerImpl.kt",
      l = {129, 130, 131, 132, 136},
      i = {0, 1, 2, 3, 4},
      s = {"L$0", "L$0", "L$0", "L$0", "L$0"},
      n = {"this", "this", "this", "this", "pingCounterResponse"},
      m = "getBatteryFblPingCounter-162jBTc",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.BbpManagerImpl"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class getBatteryFblPingCounter$1 extends ContinuationImpl {
      Object L$0;
      Object result;
      final BbpManagerImpl this$0;
      int label;

      getBatteryFblPingCounter$1(BbpManagerImpl this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return BbpManagerImpl.access$getBatteryFblPingCounter$162jBTc(this.this$0, this);
      }
   }

   @DebugMetadata(
      f = "BbpManagerImpl.kt",
      l = 107,
      i = {},
      s = {},
      n = {},
      m = "getContextAndChanged",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.BbpManagerImpl"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class getContextAndChanged$1 extends ContinuationImpl {
      Object result;
      final BbpManagerImpl this$0;
      int label;

      getContextAndChanged$1(BbpManagerImpl this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return BbpManagerImpl.access$getContextAndChanged(this.this$0, false, null, null, this);
      }
   }

   @DebugMetadata(
      f = "BbpManagerImpl.kt",
      l = 65,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.BbpManagerImpl$onBes2BikeConnected$1$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class onBes2BikeConnected$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
      int label;
      private Object L$0;
      final BbpManagerImpl this$0;

      onBes2BikeConnected$1$1(BbpManagerImpl $receiver, Continuation $completion) {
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
               CoroutineScope $this$launch = (CoroutineScope)this.L$0;
               BbpManagerImpl bbpManager = this.this$0;
               Continuation continuation = this;
               this.label = 1;
               if (BbpManagerImpl.access$doOnBes2BikeConnected(bbpManager, $this$launch, continuation) == suspended) {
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
         BbpManagerImpl.onBes2BikeConnected$1$1 continuation = new BbpManagerImpl.onBes2BikeConnected$1$1(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation)continuation;
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
         return ((BbpManagerImpl.onBes2BikeConnected$1$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   // REKONSTRUIERT aus Bytecode: fehlende Kotlin-Property-Referenz BbpManagerImpl::testerPresentComponentDetectionJob (MutablePropertyReference0Impl)
   static final class onBes2BikeDisconnected$1 extends kotlin.jvm.internal.MutablePropertyReference0Impl {
      onBes2BikeDisconnected$1(Object receiver) {
         super(receiver, BbpManagerImpl.class, "testerPresentComponentDetectionJob", "getTesterPresentComponentDetectionJob()Lkotlinx/coroutines/CompletableJob;", 0);
      }

      @org.jetbrains.annotations.Nullable
      @Override
      public Object get() {
         return BbpManagerImpl.access$getTesterPresentComponentDetectionJob$p((BbpManagerImpl)this.receiver);
      }

      @Override
      public void set(@org.jetbrains.annotations.Nullable Object value) {
         BbpManagerImpl.access$setTesterPresentComponentDetectionJob$p((BbpManagerImpl)this.receiver, (kotlinx.coroutines.CompletableJob)value);
      }
   }

   // Kotlin prüft die Parameter vor dem super-Aufruf; in Java über diese Hilfsmethode (gleiche Reihenfolge)
   private static java.util.List $superArg$0(Settings settings, Bes2GatewaySharedView gateway, Bes2BbpAdapterImpl bbp1, Bes2BbpAdapterImpl bbp2) {
      Intrinsics.checkNotNullParameter(settings, "settings");
      Intrinsics.checkNotNullParameter(gateway, "gateway");
      Intrinsics.checkNotNullParameter(bbp1, "bbp1");
      Intrinsics.checkNotNullParameter(bbp2, "bbp2");
      return CollectionsKt.listOf(new Bes2BbpAdapterImpl[]{bbp1, bbp2});
   }
}
