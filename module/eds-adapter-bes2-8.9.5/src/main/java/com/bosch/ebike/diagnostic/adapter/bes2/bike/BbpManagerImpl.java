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
         int $i$a$$synchronized$BbpManagerImpl$onBes2BikeConnected$1 = 0;
         Job var4 = KotlinBruecke.BuildersKt_launch$default(
            this.getScope(), this.testerPresentComponentDetectionJob.plus(this.getIo()), null, new BbpManagerImpl.onBes2BikeConnected$1$1(this, null), 2, null
         );
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private final Object doOnBes2BikeConnected(CoroutineScope $this$doOnBes2BikeConnected, Continuation<? super Unit> var2) {
      BbpManagerImpl.doOnBes2BikeConnected$1 $continuation;
      label289: {
         if (var2 instanceof BbpManagerImpl.doOnBes2BikeConnected$1) {
            $continuation = (BbpManagerImpl.doOnBes2BikeConnected$1)var2;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label289;
            }
         }

         $continuation = new BbpManagerImpl.doOnBes2BikeConnected$1(this, var2);
      }

      Object $result = $continuation.result;
      Object var16 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Bes2ComponentContext bbp1Context;
      boolean bbp1Change;
      Object var56;
      switch ($continuation.label) {
         case 0: {
            ResultKt.throwOnFailure($result);
            if (!CoroutineScopeKt.isActive($this$doOnBes2BikeConnected)) {
               return Unit.INSTANCE;
            }

            Bes2GatewaySharedView var82 = this.gateway;
            Bes2UdsDataPoint.ICallable var119 = Bes2Uds.BBP1.INSTANCE.getTesterPresent();
            Unit var150 = Unit.INSTANCE;
            $continuation.L$0 = this;
            $continuation.L$1 = $this$doOnBes2BikeConnected;
            $continuation.label = 1;
            Object var83 = var82.call(var119, var150, $continuation);
            if (var83 == var16) {
               return var16;
            }

            Boolean var22 = (Boolean)((Either)var83)
               .observeLeft(lp$0 -> BbpManagerImpl.doOnBes2BikeConnected$lambda$1((com.bosch.ebike.diagnostic.common.common.ErrorResult)lp$0))
               .mapRight(lp$0 -> BbpManagerImpl.doOnBes2BikeConnected$lambda$2((kotlin.Unit)lp$0))
               .orElse(Boxing.boxBoolean(false));
            Bes2GatewaySharedView var84 = this.gateway;
            var119 = Bes2Uds.BBP2.INSTANCE.getTesterPresent();
            var150 = Unit.INSTANCE;
            $continuation.L$0 = this;
            $continuation.L$1 = $this$doOnBes2BikeConnected;
            $continuation.L$2 = var22;
            $continuation.label = 2;
            Object var85 = var84.call(var119, var150, $continuation);
            if (var85 == var16) {
               return var16;
            }

            Boolean var30 = (Boolean)((Either)var85)
               .observeLeft(lp$0 -> BbpManagerImpl.doOnBes2BikeConnected$lambda$3((com.bosch.ebike.diagnostic.common.common.ErrorResult)lp$0))
               .mapRight(lp$0 -> BbpManagerImpl.doOnBes2BikeConnected$lambda$4((kotlin.Unit)lp$0))
               .orElse(Boxing.boxBoolean(false));
            Intrinsics.checkNotNullExpressionValue(var22, "bbp1Connected");
            boolean var121 = var22;
            Bes2BbpAdapterImpl var152 = this.bbp1;
            Bes2Uds.BBP var170 = Bes2Uds.BBP1.INSTANCE;
            $continuation.L$0 = this;
            $continuation.L$1 = $this$doOnBes2BikeConnected;
            $continuation.L$2 = var30;
            $continuation.label = 3;
            var85 = this.getContextAndChanged(var121, var152, var170, $continuation);
            if (var85 == var16) {
               return var16;
            }

            Pair var38 = (Pair)var85;
            bbp1Context = (Bes2ComponentContext)var38.component1();
            bbp1Change = (Boolean)var38.component2();
            Intrinsics.checkNotNullExpressionValue(var30, "bbp2Connected");
            boolean var122 = var30;
            Bes2BbpAdapterImpl var153 = this.bbp2;
            var170 = Bes2Uds.BBP2.INSTANCE;
            $continuation.L$0 = this;
            $continuation.L$1 = $this$doOnBes2BikeConnected;
            $continuation.L$2 = bbp1Context;
            $continuation.Z$0 = bbp1Change;
            $continuation.label = 4;
            var56 = this.getContextAndChanged(var122, var153, var170, $continuation);
            if (var56 == var16) {
               return var16;
            }
            break;
         }
         case 1: {
            $this$doOnBes2BikeConnected = (CoroutineScope)$continuation.L$1;

            ResultKt.throwOnFailure($result);
            Boolean var21 = (Boolean)((Either)$result)
               .observeLeft(lp$0 -> BbpManagerImpl.doOnBes2BikeConnected$lambda$1((com.bosch.ebike.diagnostic.common.common.ErrorResult)lp$0))
               .mapRight(lp$0 -> BbpManagerImpl.doOnBes2BikeConnected$lambda$2((kotlin.Unit)lp$0))
               .orElse(Boxing.boxBoolean(false));
            Bes2GatewaySharedView var79 = this.gateway;
            Bes2UdsDataPoint.ICallable var116 = Bes2Uds.BBP2.INSTANCE.getTesterPresent();
            Unit var147 = Unit.INSTANCE;
            $continuation.L$0 = this;
            $continuation.L$1 = $this$doOnBes2BikeConnected;
            $continuation.L$2 = var21;
            $continuation.label = 2;
            Object var80 = var79.call(var116, var147, $continuation);
            if (var80 == var16) {
               return var16;
            }

            Boolean var29 = (Boolean)((Either)var80)
               .observeLeft(lp$0 -> BbpManagerImpl.doOnBes2BikeConnected$lambda$3((com.bosch.ebike.diagnostic.common.common.ErrorResult)lp$0))
               .mapRight(lp$0 -> BbpManagerImpl.doOnBes2BikeConnected$lambda$4((kotlin.Unit)lp$0))
               .orElse(Boxing.boxBoolean(false));
            Intrinsics.checkNotNullExpressionValue(var21, "bbp1Connected");
            boolean var117 = var21;
            Bes2BbpAdapterImpl var148 = this.bbp1;
            Bes2Uds.BBP var168 = Bes2Uds.BBP1.INSTANCE;
            $continuation.L$0 = this;
            $continuation.L$1 = $this$doOnBes2BikeConnected;
            $continuation.L$2 = var29;
            $continuation.label = 3;
            var80 = this.getContextAndChanged(var117, var148, var168, $continuation);
            if (var80 == var16) {
               return var16;
            }

            Pair var37 = (Pair)var80;
            bbp1Context = (Bes2ComponentContext)var37.component1();
            bbp1Change = (Boolean)var37.component2();
            Intrinsics.checkNotNullExpressionValue(var29, "bbp2Connected");
            boolean var118 = var29;
            Bes2BbpAdapterImpl var149 = this.bbp2;
            var168 = Bes2Uds.BBP2.INSTANCE;
            $continuation.L$0 = this;
            $continuation.L$1 = $this$doOnBes2BikeConnected;
            $continuation.L$2 = bbp1Context;
            $continuation.Z$0 = bbp1Change;
            $continuation.label = 4;
            var56 = this.getContextAndChanged(var118, var149, var168, $continuation);
            if (var56 == var16) {
               return var16;
            }
            break;
         }
         case 2: {
            Boolean bbp1Connected = (Boolean)$continuation.L$2;
            $this$doOnBes2BikeConnected = (CoroutineScope)$continuation.L$1;

            ResultKt.throwOnFailure($result);
            Boolean var28 = (Boolean)((Either)$result)
               .observeLeft(lp$0 -> BbpManagerImpl.doOnBes2BikeConnected$lambda$3((com.bosch.ebike.diagnostic.common.common.ErrorResult)lp$0))
               .mapRight(lp$0 -> BbpManagerImpl.doOnBes2BikeConnected$lambda$4((kotlin.Unit)lp$0))
               .orElse(Boxing.boxBoolean(false));
            Intrinsics.checkNotNullExpressionValue(bbp1Connected, "bbp1Connected");
            boolean var114 = bbp1Connected;
            Bes2BbpAdapterImpl var145 = this.bbp1;
            Bes2Uds.BBP var166 = Bes2Uds.BBP1.INSTANCE;
            $continuation.L$0 = this;
            $continuation.L$1 = $this$doOnBes2BikeConnected;
            $continuation.L$2 = var28;
            $continuation.label = 3;
            var56 = this.getContextAndChanged(var114, var145, var166, $continuation);
            if (var56 == var16) {
               return var16;
            }

            Pair var36 = (Pair)var56;
            bbp1Context = (Bes2ComponentContext)var36.component1();
            bbp1Change = (Boolean)var36.component2();
            Intrinsics.checkNotNullExpressionValue(var28, "bbp2Connected");
            var114 = var28;
            var145 = this.bbp2;
            var166 = Bes2Uds.BBP2.INSTANCE;
            $continuation.L$0 = this;
            $continuation.L$1 = $this$doOnBes2BikeConnected;
            $continuation.L$2 = bbp1Context;
            $continuation.Z$0 = bbp1Change;
            $continuation.label = 4;
            var56 = this.getContextAndChanged(var114, var145, var166, $continuation);
            if (var56 == var16) {
               return var16;
            }
            break;
         }
         case 3: {
            Boolean bbp2Connected = (Boolean)$continuation.L$2;
            $this$doOnBes2BikeConnected = (CoroutineScope)$continuation.L$1;

            ResultKt.throwOnFailure($result);
            Pair var35 = (Pair)$result;
            bbp1Context = (Bes2ComponentContext)var35.component1();
            bbp1Change = (Boolean)var35.component2();
            Intrinsics.checkNotNullExpressionValue(bbp2Connected, "bbp2Connected");
            boolean var113 = bbp2Connected;
            Bes2BbpAdapterImpl var144 = this.bbp2;
            Bes2Uds.BBP var165 = Bes2Uds.BBP2.INSTANCE;
            $continuation.L$0 = this;
            $continuation.L$1 = $this$doOnBes2BikeConnected;
            $continuation.L$2 = bbp1Context;
            $continuation.Z$0 = bbp1Change;
            $continuation.label = 4;
            var56 = this.getContextAndChanged(var113, var144, var165, $continuation);
            if (var56 == var16) {
               return var16;
            }
            break;
         }
         case 4: {
            bbp1Change = $continuation.Z$0;
            bbp1Context = (Bes2ComponentContext)$continuation.L$2;
            $this$doOnBes2BikeConnected = (CoroutineScope)$continuation.L$1;

            ResultKt.throwOnFailure($result);
            var56 = $result;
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
            boolean var108;
            if (fblCounter != null) {
               short var12 = KotlinBruecke.UShort_unbox$impl(fblCounter);
               byte var13 = 0;
               var108 = UnsignedKt.uintCompare(KotlinBruecke.UInt_constructor$impl(var12 & 65535), var13) > 0;
            } else {
               var108 = false;
            }

            this._batteryInFblDetected.setValue(Boxing.boxBoolean(var108));
            if (bbp1Change) {
               Bes2BbpAdapterImpl var70 = this.bbp1;
               $continuation.L$0 = this;
               $continuation.L$1 = $this$doOnBes2BikeConnected;
               $continuation.L$2 = bbp2Context;
               $continuation.L$3 = null;
               $continuation.Z$0 = bbp2Change;
               $continuation.label = 6;
               if (var70.changeContext(bbp1Context, $continuation) == var16) {
                  return var16;
               }
            }

            if (bbp2Change) {
               Bes2BbpAdapterImpl var71 = this.bbp2;
               $continuation.L$0 = this;
               $continuation.L$1 = $this$doOnBes2BikeConnected;
               $continuation.L$2 = null;
               $continuation.L$3 = null;
               $continuation.label = 7;
               if (var71.changeContext(bbp2Context, $continuation) == var16) {
                  return var16;
               }
            }

            long var72 = this.settings.get(Setting.Bes2UdsComponentTesterPresentPollingMs).longValue();
            $continuation.L$0 = this;
            $continuation.L$1 = $this$doOnBes2BikeConnected;
            $continuation.L$2 = null;
            $continuation.L$3 = null;
            $continuation.label = 8;
            if (DelayKt.delay(var72, $continuation) == var16) {
               return var16;
            }

            if (!CoroutineScopeKt.isActive($this$doOnBes2BikeConnected)) {
               return Unit.INSTANCE;
            }

            Bes2GatewaySharedView var73 = this.gateway;
            Bes2UdsDataPoint.ICallable var109 = Bes2Uds.BBP1.INSTANCE.getTesterPresent();
            Unit var140 = Unit.INSTANCE;
            $continuation.L$0 = this;
            $continuation.L$1 = $this$doOnBes2BikeConnected;
            $continuation.label = 1;
            Object var74 = var73.call(var109, var140, $continuation);
            if (var74 == var16) {
               return var16;
            }

            Boolean bbp1Connected = (Boolean)((Either)var74)
               .observeLeft(lp$0 -> BbpManagerImpl.doOnBes2BikeConnected$lambda$1((com.bosch.ebike.diagnostic.common.common.ErrorResult)lp$0))
               .mapRight(lp$0 -> BbpManagerImpl.doOnBes2BikeConnected$lambda$2((kotlin.Unit)lp$0))
               .orElse(Boxing.boxBoolean(false));
            Bes2GatewaySharedView var75 = this.gateway;
            Bes2UdsDataPoint.ICallable var110 = Bes2Uds.BBP2.INSTANCE.getTesterPresent();
            var140 = Unit.INSTANCE;
            $continuation.L$0 = this;
            $continuation.L$1 = $this$doOnBes2BikeConnected;
            $continuation.L$2 = bbp1Connected;
            $continuation.label = 2;
            Object var76 = var75.call(var110, var140, $continuation);
            if (var76 == var16) {
               return var16;
            }

            Boolean bbp2Connectedx = (Boolean)((Either)var76)
               .observeLeft(lp$0 -> BbpManagerImpl.doOnBes2BikeConnected$lambda$3((com.bosch.ebike.diagnostic.common.common.ErrorResult)lp$0))
               .mapRight(lp$0 -> BbpManagerImpl.doOnBes2BikeConnected$lambda$4((kotlin.Unit)lp$0))
               .orElse(Boxing.boxBoolean(false));
            Intrinsics.checkNotNullExpressionValue(bbp1Connected, "bbp1Connected");
            var108 = bbp1Connected;
            Bes2BbpAdapterImpl var142 = this.bbp1;
            Bes2Uds.BBP var163 = Bes2Uds.BBP1.INSTANCE;
            $continuation.L$0 = this;
            $continuation.L$1 = $this$doOnBes2BikeConnected;
            $continuation.L$2 = bbp2Connectedx;
            $continuation.label = 3;
            var76 = this.getContextAndChanged(var108, var142, var163, $continuation);
            if (var76 == var16) {
               return var16;
            }

            Pair var34 = (Pair)var76;
            bbp1Context = (Bes2ComponentContext)var34.component1();
            bbp1Change = (Boolean)var34.component2();
            Intrinsics.checkNotNullExpressionValue(bbp2Connectedx, "bbp2Connected");
            var108 = bbp2Connectedx;
            Bes2BbpAdapterImpl var143 = this.bbp2;
            var163 = Bes2Uds.BBP2.INSTANCE;
            $continuation.L$0 = this;
            $continuation.L$1 = $this$doOnBes2BikeConnected;
            $continuation.L$2 = bbp1Context;
            $continuation.Z$0 = bbp1Change;
            $continuation.label = 4;
            var56 = this.getContextAndChanged(var108, var143, var163, $continuation);
            if (var56 == var16) {
               return var16;
            }
            break;
         }
         case 6: {
            boolean bbp2Change = $continuation.Z$0;
            Bes2ComponentContext bbp2Context = (Bes2ComponentContext)$continuation.L$2;
            $this$doOnBes2BikeConnected = (CoroutineScope)$continuation.L$1;

            ResultKt.throwOnFailure($result);
            if (bbp2Change) {
               Bes2BbpAdapterImpl var63 = this.bbp2;
               $continuation.L$0 = this;
               $continuation.L$1 = $this$doOnBes2BikeConnected;
               $continuation.L$2 = null;
               $continuation.L$3 = null;
               $continuation.label = 7;
               if (var63.changeContext(bbp2Context, $continuation) == var16) {
                  return var16;
               }
            }

            long var64 = this.settings.get(Setting.Bes2UdsComponentTesterPresentPollingMs).longValue();
            $continuation.L$0 = this;
            $continuation.L$1 = $this$doOnBes2BikeConnected;
            $continuation.L$2 = null;
            $continuation.L$3 = null;
            $continuation.label = 8;
            if (DelayKt.delay(var64, $continuation) == var16) {
               return var16;
            }

            if (!CoroutineScopeKt.isActive($this$doOnBes2BikeConnected)) {
               return Unit.INSTANCE;
            }

            Bes2GatewaySharedView var65 = this.gateway;
            Bes2UdsDataPoint.ICallable var104 = Bes2Uds.BBP1.INSTANCE.getTesterPresent();
            Unit var136 = Unit.INSTANCE;
            $continuation.L$0 = this;
            $continuation.L$1 = $this$doOnBes2BikeConnected;
            $continuation.label = 1;
            Object var66 = var65.call(var104, var136, $continuation);
            if (var66 == var16) {
               return var16;
            }

            Boolean var18 = (Boolean)((Either)var66)
               .observeLeft(lp$0 -> BbpManagerImpl.doOnBes2BikeConnected$lambda$1((com.bosch.ebike.diagnostic.common.common.ErrorResult)lp$0))
               .mapRight(lp$0 -> BbpManagerImpl.doOnBes2BikeConnected$lambda$2((kotlin.Unit)lp$0))
               .orElse(Boxing.boxBoolean(false));
            Bes2GatewaySharedView var67 = this.gateway;
            var104 = Bes2Uds.BBP2.INSTANCE.getTesterPresent();
            var136 = Unit.INSTANCE;
            $continuation.L$0 = this;
            $continuation.L$1 = $this$doOnBes2BikeConnected;
            $continuation.L$2 = var18;
            $continuation.label = 2;
            Object var68 = var67.call(var104, var136, $continuation);
            if (var68 == var16) {
               return var16;
            }

            Boolean var25 = (Boolean)((Either)var68)
               .observeLeft(lp$0 -> BbpManagerImpl.doOnBes2BikeConnected$lambda$3((com.bosch.ebike.diagnostic.common.common.ErrorResult)lp$0))
               .mapRight(lp$0 -> BbpManagerImpl.doOnBes2BikeConnected$lambda$4((kotlin.Unit)lp$0))
               .orElse(Boxing.boxBoolean(false));
            Intrinsics.checkNotNullExpressionValue(var18, "bbp1Connected");
            boolean var106 = var18;
            Bes2BbpAdapterImpl var138 = this.bbp1;
            Bes2Uds.BBP var161 = Bes2Uds.BBP1.INSTANCE;
            $continuation.L$0 = this;
            $continuation.L$1 = $this$doOnBes2BikeConnected;
            $continuation.L$2 = var25;
            $continuation.label = 3;
            var68 = this.getContextAndChanged(var106, var138, var161, $continuation);
            if (var68 == var16) {
               return var16;
            }

            Pair var33 = (Pair)var68;
            bbp1Context = (Bes2ComponentContext)var33.component1();
            bbp1Change = (Boolean)var33.component2();
            Intrinsics.checkNotNullExpressionValue(var25, "bbp2Connected");
            boolean var107 = var25;
            Bes2BbpAdapterImpl var139 = this.bbp2;
            var161 = Bes2Uds.BBP2.INSTANCE;
            $continuation.L$0 = this;
            $continuation.L$1 = $this$doOnBes2BikeConnected;
            $continuation.L$2 = bbp1Context;
            $continuation.Z$0 = bbp1Change;
            $continuation.label = 4;
            var56 = this.getContextAndChanged(var107, var139, var161, $continuation);
            if (var56 == var16) {
               return var16;
            }
            break;
         }
         case 7: {
            $this$doOnBes2BikeConnected = (CoroutineScope)$continuation.L$1;

            ResultKt.throwOnFailure($result);
            long var57 = this.settings.get(Setting.Bes2UdsComponentTesterPresentPollingMs).longValue();
            $continuation.L$0 = this;
            $continuation.L$1 = $this$doOnBes2BikeConnected;
            $continuation.L$2 = null;
            $continuation.L$3 = null;
            $continuation.label = 8;
            if (DelayKt.delay(var57, $continuation) == var16) {
               return var16;
            }

            if (!CoroutineScopeKt.isActive($this$doOnBes2BikeConnected)) {
               return Unit.INSTANCE;
            }

            Bes2GatewaySharedView var58 = this.gateway;
            Bes2UdsDataPoint.ICallable var100 = Bes2Uds.BBP1.INSTANCE.getTesterPresent();
            Unit var132 = Unit.INSTANCE;
            $continuation.L$0 = this;
            $continuation.L$1 = $this$doOnBes2BikeConnected;
            $continuation.label = 1;
            Object var59 = var58.call(var100, var132, $continuation);
            if (var59 == var16) {
               return var16;
            }

            Boolean var17 = (Boolean)((Either)var59)
               .observeLeft(lp$0 -> BbpManagerImpl.doOnBes2BikeConnected$lambda$1((com.bosch.ebike.diagnostic.common.common.ErrorResult)lp$0))
               .mapRight(lp$0 -> BbpManagerImpl.doOnBes2BikeConnected$lambda$2((kotlin.Unit)lp$0))
               .orElse(Boxing.boxBoolean(false));
            Bes2GatewaySharedView var60 = this.gateway;
            var100 = Bes2Uds.BBP2.INSTANCE.getTesterPresent();
            var132 = Unit.INSTANCE;
            $continuation.L$0 = this;
            $continuation.L$1 = $this$doOnBes2BikeConnected;
            $continuation.L$2 = var17;
            $continuation.label = 2;
            Object var61 = var60.call(var100, var132, $continuation);
            if (var61 == var16) {
               return var16;
            }

            Boolean var24 = (Boolean)((Either)var61)
               .observeLeft(lp$0 -> BbpManagerImpl.doOnBes2BikeConnected$lambda$3((com.bosch.ebike.diagnostic.common.common.ErrorResult)lp$0))
               .mapRight(lp$0 -> BbpManagerImpl.doOnBes2BikeConnected$lambda$4((kotlin.Unit)lp$0))
               .orElse(Boxing.boxBoolean(false));
            Intrinsics.checkNotNullExpressionValue(var17, "bbp1Connected");
            boolean var102 = var17;
            Bes2BbpAdapterImpl var134 = this.bbp1;
            Bes2Uds.BBP var159 = Bes2Uds.BBP1.INSTANCE;
            $continuation.L$0 = this;
            $continuation.L$1 = $this$doOnBes2BikeConnected;
            $continuation.L$2 = var24;
            $continuation.label = 3;
            var61 = this.getContextAndChanged(var102, var134, var159, $continuation);
            if (var61 == var16) {
               return var16;
            }

            Pair var32 = (Pair)var61;
            bbp1Context = (Bes2ComponentContext)var32.component1();
            bbp1Change = (Boolean)var32.component2();
            Intrinsics.checkNotNullExpressionValue(var24, "bbp2Connected");
            boolean var103 = var24;
            Bes2BbpAdapterImpl var135 = this.bbp2;
            var159 = Bes2Uds.BBP2.INSTANCE;
            $continuation.L$0 = this;
            $continuation.L$1 = $this$doOnBes2BikeConnected;
            $continuation.L$2 = bbp1Context;
            $continuation.Z$0 = bbp1Change;
            $continuation.label = 4;
            var56 = this.getContextAndChanged(var103, var135, var159, $continuation);
            if (var56 == var16) {
               return var16;
            }
            break;
         }
         case 8: {
            $this$doOnBes2BikeConnected = (CoroutineScope)$continuation.L$1;

            ResultKt.throwOnFailure($result);
            if (!CoroutineScopeKt.isActive($this$doOnBes2BikeConnected)) {
               return Unit.INSTANCE;
            }

            Bes2GatewaySharedView var10000 = this.gateway;
            Bes2UdsDataPoint.ICallable var10001 = Bes2Uds.BBP1.INSTANCE.getTesterPresent();
            Unit var10002 = Unit.INSTANCE;
            $continuation.L$0 = this;
            $continuation.L$1 = $this$doOnBes2BikeConnected;
            $continuation.label = 1;
            Object var52 = var10000.call(var10001, var10002, $continuation);
            if (var52 == var16) {
               return var16;
            }

            Boolean bbp1Connected = (Boolean)((Either)var52)
               .observeLeft(lp$0 -> BbpManagerImpl.doOnBes2BikeConnected$lambda$1((com.bosch.ebike.diagnostic.common.common.ErrorResult)lp$0))
               .mapRight(lp$0 -> BbpManagerImpl.doOnBes2BikeConnected$lambda$2((kotlin.Unit)lp$0))
               .orElse(Boxing.boxBoolean(false));
            Bes2GatewaySharedView var53 = this.gateway;
            var10001 = Bes2Uds.BBP2.INSTANCE.getTesterPresent();
            var10002 = Unit.INSTANCE;
            $continuation.L$0 = this;
            $continuation.L$1 = $this$doOnBes2BikeConnected;
            $continuation.L$2 = bbp1Connected;
            $continuation.label = 2;
            Object var54 = var53.call(var10001, var10002, $continuation);
            if (var54 == var16) {
               return var16;
            }

            Boolean bbp2Connectedx = (Boolean)((Either)var54)
               .observeLeft(lp$0 -> BbpManagerImpl.doOnBes2BikeConnected$lambda$3((com.bosch.ebike.diagnostic.common.common.ErrorResult)lp$0))
               .mapRight(lp$0 -> BbpManagerImpl.doOnBes2BikeConnected$lambda$4((kotlin.Unit)lp$0))
               .orElse(Boxing.boxBoolean(false));
            Intrinsics.checkNotNullExpressionValue(bbp1Connected, "bbp1Connected");
            boolean var98 = bbp1Connected;
            Bes2BbpAdapterImpl var130 = this.bbp1;
            Bes2Uds.BBP var10003 = Bes2Uds.BBP1.INSTANCE;
            $continuation.L$0 = this;
            $continuation.L$1 = $this$doOnBes2BikeConnected;
            $continuation.L$2 = bbp2Connectedx;
            $continuation.label = 3;
            var54 = this.getContextAndChanged(var98, var130, var10003, $continuation);
            if (var54 == var16) {
               return var16;
            }

            Pair var5 = (Pair)var54;
            bbp1Context = (Bes2ComponentContext)var5.component1();
            bbp1Change = (Boolean)var5.component2();
            Intrinsics.checkNotNullExpressionValue(bbp2Connectedx, "bbp2Connected");
            boolean var99 = bbp2Connectedx;
            Bes2BbpAdapterImpl var131 = this.bbp2;
            var10003 = Bes2Uds.BBP2.INSTANCE;
            $continuation.L$0 = this;
            $continuation.L$1 = $this$doOnBes2BikeConnected;
            $continuation.L$2 = bbp1Context;
            $continuation.Z$0 = bbp1Change;
            $continuation.label = 4;
            var56 = this.getContextAndChanged(var99, var131, var10003, $continuation);
            if (var56 == var16) {
               return var16;
            }
            break;
         }
         default: {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      do {
         Pair var8 = (Pair)var56;
         Bes2ComponentContext bbp2Context = (Bes2ComponentContext)var8.component1();
         boolean bbp2Change = (Boolean)var8.component2();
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
                  var56 = this.getBatteryFblPingCounter$162jBTc($continuation);
                  if (var56 == var16) {
                     return var16;
                  }

                  UShort fblCounter = (UShort)var56;
                  boolean var123;
                  if (fblCounter != null) {
                     short var48 = KotlinBruecke.UShort_unbox$impl(fblCounter);
                     byte var50 = 0;
                     var123 = UnsignedKt.uintCompare(KotlinBruecke.UInt_constructor$impl(var48 & 65535), var50) > 0;
                  } else {
                     var123 = false;
                  }

                  this._batteryInFblDetected.setValue(Boxing.boxBoolean(var123));
               }
            } else {
               $continuation.L$0 = this;
               $continuation.L$1 = $this$doOnBes2BikeConnected;
               $continuation.L$2 = bbp1Context;
               $continuation.L$3 = bbp2Context;
               $continuation.Z$0 = bbp1Change;
               $continuation.Z$1 = bbp2Change;
               $continuation.label = 5;
               var56 = this.getBatteryFblPingCounter$162jBTc($continuation);
               if (var56 == var16) {
                  return var16;
               }

               UShort var47 = (UShort)var56;
               boolean var124;
               if (var47 != null) {
                  short var49 = KotlinBruecke.UShort_unbox$impl(var47);
                  byte var51 = 0;
                  var124 = UnsignedKt.uintCompare(KotlinBruecke.UInt_constructor$impl(var49 & 65535), var51) > 0;
               } else {
                  var124 = false;
               }

               this._batteryInFblDetected.setValue(Boxing.boxBoolean(var124));
            }
         } else {
            this._batteryInFblDetected.setValue(Boxing.boxBoolean(true));
         }

         if (bbp1Change) {
            Bes2BbpAdapterImpl var89 = this.bbp1;
            $continuation.L$0 = this;
            $continuation.L$1 = $this$doOnBes2BikeConnected;
            $continuation.L$2 = bbp2Context;
            $continuation.L$3 = null;
            $continuation.Z$0 = bbp2Change;
            $continuation.label = 6;
            if (var89.changeContext(bbp1Context, $continuation) == var16) {
               return var16;
            }
         }

         if (bbp2Change) {
            Bes2BbpAdapterImpl var90 = this.bbp2;
            $continuation.L$0 = this;
            $continuation.L$1 = $this$doOnBes2BikeConnected;
            $continuation.L$2 = null;
            $continuation.L$3 = null;
            $continuation.label = 7;
            if (var90.changeContext(bbp2Context, $continuation) == var16) {
               return var16;
            }
         }

         long var91 = this.settings.get(Setting.Bes2UdsComponentTesterPresentPollingMs).longValue();
         $continuation.L$0 = this;
         $continuation.L$1 = $this$doOnBes2BikeConnected;
         $continuation.L$2 = null;
         $continuation.L$3 = null;
         $continuation.label = 8;
         if (DelayKt.delay(var91, $continuation) == var16) {
            return var16;
         }

         if (!CoroutineScopeKt.isActive($this$doOnBes2BikeConnected)) {
            return Unit.INSTANCE;
         }

         Bes2GatewaySharedView var92 = this.gateway;
         Bes2UdsDataPoint.ICallable var125 = Bes2Uds.BBP1.INSTANCE.getTesterPresent();
         Unit var154 = Unit.INSTANCE;
         $continuation.L$0 = this;
         $continuation.L$1 = $this$doOnBes2BikeConnected;
         $continuation.label = 1;
         Object var93 = var92.call(var125, var154, $continuation);
         if (var93 == var16) {
            return var16;
         }

         Boolean var23 = (Boolean)((Either)var93)
            .observeLeft(lp$0 -> BbpManagerImpl.doOnBes2BikeConnected$lambda$1((com.bosch.ebike.diagnostic.common.common.ErrorResult)lp$0))
            .mapRight(lp$0 -> BbpManagerImpl.doOnBes2BikeConnected$lambda$2((kotlin.Unit)lp$0))
            .orElse(Boxing.boxBoolean(false));
         Bes2GatewaySharedView var94 = this.gateway;
         var125 = Bes2Uds.BBP2.INSTANCE.getTesterPresent();
         var154 = Unit.INSTANCE;
         $continuation.L$0 = this;
         $continuation.L$1 = $this$doOnBes2BikeConnected;
         $continuation.L$2 = var23;
         $continuation.label = 2;
         Object var95 = var94.call(var125, var154, $continuation);
         if (var95 == var16) {
            return var16;
         }

         Boolean var31 = (Boolean)((Either)var95)
            .observeLeft(lp$0 -> BbpManagerImpl.doOnBes2BikeConnected$lambda$3((com.bosch.ebike.diagnostic.common.common.ErrorResult)lp$0))
            .mapRight(lp$0 -> BbpManagerImpl.doOnBes2BikeConnected$lambda$4((kotlin.Unit)lp$0))
            .orElse(Boxing.boxBoolean(false));
         Intrinsics.checkNotNullExpressionValue(var23, "bbp1Connected");
         boolean var127 = var23;
         Bes2BbpAdapterImpl var156 = this.bbp1;
         Bes2Uds.BBP var172 = Bes2Uds.BBP1.INSTANCE;
         $continuation.L$0 = this;
         $continuation.L$1 = $this$doOnBes2BikeConnected;
         $continuation.L$2 = var31;
         $continuation.label = 3;
         var95 = this.getContextAndChanged(var127, var156, var172, $continuation);
         if (var95 == var16) {
            return var16;
         }

         Pair var39 = (Pair)var95;
         bbp1Context = (Bes2ComponentContext)var39.component1();
         bbp1Change = (Boolean)var39.component2();
         Intrinsics.checkNotNullExpressionValue(var31, "bbp2Connected");
         boolean var128 = var31;
         Bes2BbpAdapterImpl var157 = this.bbp2;
         var172 = Bes2Uds.BBP2.INSTANCE;
         $continuation.L$0 = this;
         $continuation.L$1 = $this$doOnBes2BikeConnected;
         $continuation.L$2 = bbp1Context;
         $continuation.Z$0 = bbp1Change;
         $continuation.label = 4;
         var56 = this.getContextAndChanged(var128, var157, var172, $continuation);
      } while (var56 != var16);

      return var16;
   }

   private final Object getContextAndChanged(
      boolean bbpConnected, Bes2BbpAdapterImpl bbp, Bes2Uds.BBP base, Continuation<? super Pair<? extends Bes2ComponentContext, Boolean>> var4
   ) {
      BbpManagerImpl.getContextAndChanged$1 $continuation;
      label40: {
         if (var4 instanceof BbpManagerImpl.getContextAndChanged$1) {
            $continuation = (BbpManagerImpl.getContextAndChanged$1)var4;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label40;
            }
         }

         $continuation = new BbpManagerImpl.getContextAndChanged$1(this, var4);
      }

      Object $result = $continuation.result;
      Object var8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Object var10000;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            if (!bbpConnected && bbp.getConnectedState().getValue().getConnected()) {
               return TuplesKt.to(null, Boxing.boxBoolean(true));
            }

            if (bbpConnected && !bbp.getConnectedState().getValue().getConnected()) {
               Bes2GatewaySharedView var10 = this.gateway;
               Bes2UdsDataPoint.IReadable var10001 = base.getContext();
               $continuation.label = 1;
               var10000 = var10.read(var10001, $continuation);
               if (var10000 == var8) {
                  return var8;
               }
               break;
            }

            return TuplesKt.to(null, Boxing.boxBoolean(false));
         case 1:
            ResultKt.throwOnFailure($result);
            var10000 = $result;
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      Bes2ComponentContext context = (Bes2ComponentContext)((Either)var10000)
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

   private final Object getBatteryFblPingCounter$162jBTc(Continuation<? super UShort> var1) {
      BbpManagerImpl.getBatteryFblPingCounter$1 $continuation;
      label57: {
         if (var1 instanceof BbpManagerImpl.getBatteryFblPingCounter$1) {
            $continuation = (BbpManagerImpl.getBatteryFblPingCounter$1)var1;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label57;
            }
         }

         $continuation = new BbpManagerImpl.getBatteryFblPingCounter$1(this, var1);
      }

      Object var5;
      Object var10000;
      label66: {
         label46: {
            label45: {
               Object $result = $continuation.result;
               var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch ($continuation.label) {
                  case 0:
                     ResultKt.throwOnFailure($result);
                     LOGGER.info("Check battery bootloader ping count");
                     Bes2GatewaySharedView var6 = this.gateway;
                     Bes2UdsDataPoint.ICallable var10001 = Bes2Uds.BBP1.INSTANCE.getEnterSession();
                     UdsSession var10002 = UdsSession.DEFAULT_SESSION;
                     $continuation.L$0 = this;
                     $continuation.label = 1;
                     if (var6.call(var10001, var10002, $continuation) == var5) {
                        return var5;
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
                     var10000 = $result;
                     break label66;
                  case 5:
                     Either pingCounterResponse = (Either)$continuation.L$0;
                     ResultKt.throwOnFailure($result);
                     return pingCounterResponse.orElse(null);
                  default:
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               Bes2GatewaySharedView var7 = this.gateway;
               Bes2UdsDataPoint.IWritable var11 = Bes2Uds.BUI.INSTANCE.getBatteryFblPingCounter();
               UShort var14 = KotlinBruecke.UShort_box$impl((short)0);
               $continuation.L$0 = this;
               $continuation.label = 2;
               if (var7.write(var11, var14, $continuation) == var5) {
                  return var5;
               }
            }

            long var8 = this.settings.get(Setting.Bes2BuiBatteryFblPingCounterDelay).longValue();
            $continuation.L$0 = this;
            $continuation.label = 3;
            if (DelayKt.delay(var8, $continuation) == var5) {
               return var5;
            }
         }

         Bes2GatewaySharedView var9 = this.gateway;
         Bes2UdsDataPoint.IReadable var12 = Bes2Uds.BUI.INSTANCE.getBatteryFblPingCounter();
         $continuation.L$0 = this;
         $continuation.label = 4;
         var10000 = var9.read(var12, $continuation);
         if (var10000 == var5) {
            return var5;
         }
      }

      Either pingCounterResponse = (Either)var10000;
      pingCounterResponse.handle(EitherUtils.log(LOGGER, "Error getting ping count"), lp$0 -> BbpManagerImpl.getBatteryFblPingCounter_162jBTc$lambda$5((kotlin.UShort)lp$0));
      Bes2GatewaySharedView var10 = this.gateway;
      Bes2UdsDataPoint.ICallable var13 = Bes2Uds.BBP1.INSTANCE.getEnterSession();
      UdsSession var15 = UdsSession.EXTENDED_SESSION;
      $continuation.L$0 = pingCounterResponse;
      $continuation.label = 5;
      return var10.call(var13, var15, $continuation) == var5 ? var5 : pingCounterResponse.orElse(null);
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
         Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               CoroutineScope $this$launch = (CoroutineScope)this.L$0;
               BbpManagerImpl var10000 = this.this$0;
               Continuation var10002 = this;
               this.label = 1;
               if (BbpManagerImpl.access$doOnBes2BikeConnected(var10000, $this$launch, var10002) == var3) {
                  return var3;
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
         BbpManagerImpl.onBes2BikeConnected$1$1 var3 = new BbpManagerImpl.onBes2BikeConnected$1$1(this.this$0, $completion);
         var3.L$0 = value;
         return (Continuation)var3;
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
