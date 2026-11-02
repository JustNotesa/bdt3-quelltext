package com.bosch.ebike.diagnostic.adapter.bes2.bike.base;

import com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.Bes2GatewaySharedView;
import com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds.Bes2ComponentAddresses;
import com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds.Bes2UdsDataPoint;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.common.service.CoroutineUtils;
import com.bosch.ebike.diagnostic.common.service.IService;
import com.bosch.ebike.diagnostic.domain.systemstate.SystemStateService;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinbruecke.KotlinBruecke;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import org.apache.log4j.Level;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u001b\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u00a2\u0006\u0002\u0010\tJ\u0011\u0010\u000e\u001a\u00020\u000fH\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0010J\b\u0010\u0011\u001a\u00020\u000fH\u0016J\b\u0010\u0012\u001a\u00020\u000fH\u0016J\b\u0010\u0013\u001a\u00020\u000fH\u0016J\u0015\u0010\u0014\u001a\u00020\u000f*\u00020\u0015H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0016R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u0017",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/base/AbstractBes2UdsComponentAdapter;",
         "T",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2ComponentAddresses;",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/base/AbstractBes2ComponentAdapter;",
         "systemStateService",
         "Lcom/bosch/ebike/diagnostic/domain/systemstate/SystemStateService;",
         "dependencies",
         "",
         "Lcom/bosch/ebike/diagnostic/common/service/IService;",
         "(Lcom/bosch/ebike/diagnostic/domain/systemstate/SystemStateService;Ljava/util/List;)V",
         "testerPresentComponentDetectionJob",
         "Lkotlinx/coroutines/CompletableJob;",
         "testerPresentComponentDetectionJobMutex",
         "",
         "afterBaseReadout",
         "",
         "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "doShutdown",
         "onBes2BikeConnected",
         "onBes2BikeDisconnected",
         "doOnBes2BikeConnected",
         "Lkotlinx/coroutines/CoroutineScope;",
         "(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "eds-adapter-bes2"
   }
)
public abstract class AbstractBes2UdsComponentAdapter<T extends Bes2ComponentAddresses> extends AbstractBes2ComponentAdapter<T> {
   @NotNull
   private final Object testerPresentComponentDetectionJobMutex;
   @NotNull
   private CompletableJob testerPresentComponentDetectionJob;

   public AbstractBes2UdsComponentAdapter(@NotNull SystemStateService systemStateService, @NotNull List<? extends IService> dependencies) {
      super(systemStateService, dependencies);
      Intrinsics.checkNotNullParameter(systemStateService, "systemStateService");
      Intrinsics.checkNotNullParameter(dependencies, "dependencies");
      this.testerPresentComponentDetectionJobMutex = new Object();
      this.testerPresentComponentDetectionJob = KotlinBruecke.JobKt_Job$default(null, 1, null);
   }

   @Override
   public void doShutdown() {
      super.doShutdown();
      KotlinBruecke.Job_DefaultImpls_cancel$default(this.testerPresentComponentDetectionJob, null, 1, null);
   }

   // $VF: Extended synchronized range to monitorexit
   @Override
   public void onBes2BikeConnected() {
      synchronized (this.testerPresentComponentDetectionJobMutex) {
         Job job = KotlinBruecke.BuildersKt_launch$default(
            this.getScope(),
            this.testerPresentComponentDetectionJob.plus(this.getIo()),
            null,
            new AbstractBes2UdsComponentAdapter.onBes2BikeConnected$1$1(this, null),
            2,
            null
         );
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private final Object doOnBes2BikeConnected(CoroutineScope $this$doOnBes2BikeConnected, Continuation<? super Unit> $completion) {
      AbstractBes2UdsComponentAdapter.doOnBes2BikeConnected$1 $continuation;
      label44: {
         if ($completion instanceof AbstractBes2UdsComponentAdapter.doOnBes2BikeConnected$1) {
            $continuation = (AbstractBes2UdsComponentAdapter.doOnBes2BikeConnected$1)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label44;
            }
         }

         $continuation = new AbstractBes2UdsComponentAdapter.doOnBes2BikeConnected$1(this, $completion);
      }

      Object $result = $continuation.result;
      Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            break;
         case 1:
            $this$doOnBes2BikeConnected = (CoroutineScope)$continuation.L$1;

            ResultKt.throwOnFailure($result);
            ((Either)$result)
               .handle(lp$0 -> AbstractBes2UdsComponentAdapter.doOnBes2BikeConnected$lambda$1(this, (com.bosch.ebike.diagnostic.common.common.ErrorResult)lp$0), lp$0 -> AbstractBes2UdsComponentAdapter.doOnBes2BikeConnected$lambda$2(this, (kotlin.Unit)lp$0));
            long pollingDelayMs = this.getSettings().get(Setting.Bes2UdsComponentTesterPresentPollingMs).longValue();
            $continuation.L$0 = this;
            $continuation.L$1 = $this$doOnBes2BikeConnected;
            $continuation.label = 2;
            if (DelayKt.delay(pollingDelayMs, $continuation) == coroutineSuspended) {
               return coroutineSuspended;
            }
            break;
         case 2:
            $this$doOnBes2BikeConnected = (CoroutineScope)$continuation.L$1;

            ResultKt.throwOnFailure($result);
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      while (CoroutineScopeKt.isActive($this$doOnBes2BikeConnected)) {
         Bes2GatewaySharedView gateway = this.getGateway();
         Bes2UdsDataPoint.ICallable testerPresentDp = this.getBase().getTesterPresent();
         Unit unit = Unit.INSTANCE;
         $continuation.L$0 = this;
         $continuation.L$1 = $this$doOnBes2BikeConnected;
         $continuation.label = 1;
         Object callResult = gateway.call(testerPresentDp, unit, $continuation);
         if (callResult == coroutineSuspended) {
            return coroutineSuspended;
         }

         ((Either)callResult)
            .handle(lp$0 -> AbstractBes2UdsComponentAdapter.doOnBes2BikeConnected$lambda$1(this, (com.bosch.ebike.diagnostic.common.common.ErrorResult)lp$0), lp$0 -> AbstractBes2UdsComponentAdapter.doOnBes2BikeConnected$lambda$2(this, (kotlin.Unit)lp$0));
         long pollingIntervalMs = this.getSettings().get(Setting.Bes2UdsComponentTesterPresentPollingMs).longValue();
         $continuation.L$0 = this;
         $continuation.L$1 = $this$doOnBes2BikeConnected;
         $continuation.label = 2;
         if (DelayKt.delay(pollingIntervalMs, $continuation) == coroutineSuspended) {
            return coroutineSuspended;
         }
      }

      return Unit.INSTANCE;
   }

   @Nullable
   public Object afterBaseReadout(@NotNull Continuation<? super Unit> $completion) {
      return afterBaseReadout$suspendImpl(this, $completion);
   }

   static Object afterBaseReadout$suspendImpl(AbstractBes2UdsComponentAdapter $this, Continuation $completion) {
      return Unit.INSTANCE;
   }

   @Override
   public void onBes2BikeDisconnected() {
      CoroutineUtils.reinitializeJob$default(
         CoroutineUtils.INSTANCE,
         this.testerPresentComponentDetectionJobMutex,
         this.getSettings().get(Setting.Bes2ReadCancelTimeoutMs).longValue(),
         new AbstractBes2UdsComponentAdapter.onBes2BikeDisconnected$1(this),
         null,
         8,
         null
      );
      super.onBes2BikeDisconnected();
   }

   private static final void doOnBes2BikeConnected$lambda$1(AbstractBes2UdsComponentAdapter this$0, ErrorResult e) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      EitherUtils.log(AbstractService.Companion.getLOGGER(), e, "tester present failed", Level.DEBUG);
      if (((com.bosch.ebike.diagnostic.common.common.data.EConnectedState)this$0.getConnectedState().getValue()).getConnected()) {
         this$0.onComponentDisconnected();
      }
   }

   private static final void doOnBes2BikeConnected$lambda$2(AbstractBes2UdsComponentAdapter this$0, Unit it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      if (!((com.bosch.ebike.diagnostic.common.common.data.EConnectedState)this$0.getConnectedState().getValue()).getConnected()) {
         this$0.onComponentConnected(new AbstractBes2UdsComponentAdapter.doOnBes2BikeConnected$3$1(this$0, null));
      }
   }

   public static final Object access$doOnBes2BikeConnected(AbstractBes2UdsComponentAdapter $this, CoroutineScope $receiver, Continuation $completion) {
      return $this.doOnBes2BikeConnected($receiver, $completion);
   }

   public static final CompletableJob access$getTesterPresentComponentDetectionJob$p(AbstractBes2UdsComponentAdapter $this) {
      return $this.testerPresentComponentDetectionJob;
   }

   public static final void access$setTesterPresentComponentDetectionJob$p(AbstractBes2UdsComponentAdapter $this, CompletableJob $set$$$) {
      $this.testerPresentComponentDetectionJob = $set$$$;
   }

   @DebugMetadata(
      f = "AbstractBes2UdsComponentAdapter.kt",
      l = {50, 62},
      i = {0, 0, 1, 1},
      s = {"L$0", "L$1", "L$0", "L$1"},
      n = {"this", "$this$doOnBes2BikeConnected", "this", "$this$doOnBes2BikeConnected"},
      m = "doOnBes2BikeConnected",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.base.AbstractBes2UdsComponentAdapter"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class doOnBes2BikeConnected$1<T extends Bes2ComponentAddresses> extends ContinuationImpl {
      Object L$0;
      Object L$1;
      Object result;
      final AbstractBes2UdsComponentAdapter<T> this$0;
      int label;

      doOnBes2BikeConnected$1(AbstractBes2UdsComponentAdapter this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return AbstractBes2UdsComponentAdapter.access$doOnBes2BikeConnected(this.this$0, null, this);
      }
   }

   @DebugMetadata(
      f = "AbstractBes2UdsComponentAdapter.kt",
      l = 58,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.base.AbstractBes2UdsComponentAdapter$doOnBes2BikeConnected$3$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "T", "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2ComponentAddresses;"}
   )
   static final class doOnBes2BikeConnected$3$1<T extends Bes2ComponentAddresses>
      extends SuspendLambda
      implements Function1<Continuation<? super Unit>, Object> {
      int label;
      final AbstractBes2UdsComponentAdapter<T> this$0;

      doOnBes2BikeConnected$3$1(AbstractBes2UdsComponentAdapter $receiver, Continuation $completion) {
         super(1, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               AbstractBes2UdsComponentAdapter adapter = this.this$0;
               Continuation continuation = this;
               this.label = 1;
               if (adapter.afterBaseReadout(continuation) == coroutineSuspended) {
                  return coroutineSuspended;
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
      public final Continuation<Unit> create(@NotNull Continuation<?> $completion) {
         return new AbstractBes2UdsComponentAdapter.doOnBes2BikeConnected$3$1(this.this$0, $completion);
      }

      @Nullable
      public final Object invoke(@Nullable Continuation<? super Unit> p1) {
         return ((AbstractBes2UdsComponentAdapter.doOnBes2BikeConnected$3$1)(Object)this.create(p1)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "AbstractBes2UdsComponentAdapter.kt",
      l = 43,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.base.AbstractBes2UdsComponentAdapter$onBes2BikeConnected$1$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\u00020\u0004H\u008a@",
      d2 = {"<anonymous>", "", "T", "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2ComponentAddresses;", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class onBes2BikeConnected$1$1<T extends Bes2ComponentAddresses>
      extends SuspendLambda
      implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
      int label;
      private Object L$0;
      final AbstractBes2UdsComponentAdapter<T> this$0;

      onBes2BikeConnected$1$1(AbstractBes2UdsComponentAdapter $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               CoroutineScope $this$launch = (CoroutineScope)this.L$0;
               AbstractBes2UdsComponentAdapter adapter = this.this$0;
               Continuation continuation = this;
               this.label = 1;
               if (AbstractBes2UdsComponentAdapter.access$doOnBes2BikeConnected(adapter, $this$launch, continuation) == coroutineSuspended) {
                  return coroutineSuspended;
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
         AbstractBes2UdsComponentAdapter.onBes2BikeConnected$1$1 instance = new AbstractBes2UdsComponentAdapter.onBes2BikeConnected$1$1(this.this$0, $completion);
         instance.L$0 = value;
         return instance;
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
         return ((AbstractBes2UdsComponentAdapter.onBes2BikeConnected$1$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   // REKONSTRUIERT aus Bytecode: fehlende Kotlin-Property-Referenz AbstractBes2UdsComponentAdapter::testerPresentComponentDetectionJob (MutablePropertyReference0Impl)
   static final class onBes2BikeDisconnected$1 extends kotlin.jvm.internal.MutablePropertyReference0Impl {
      onBes2BikeDisconnected$1(Object receiver) {
         super(receiver, AbstractBes2UdsComponentAdapter.class, "testerPresentComponentDetectionJob", "getTesterPresentComponentDetectionJob()Lkotlinx/coroutines/CompletableJob;", 0);
      }

      @org.jetbrains.annotations.Nullable
      @Override
      public Object get() {
         return AbstractBes2UdsComponentAdapter.access$getTesterPresentComponentDetectionJob$p((AbstractBes2UdsComponentAdapter)this.receiver);
      }

      @Override
      public void set(@org.jetbrains.annotations.Nullable Object value) {
         AbstractBes2UdsComponentAdapter.access$setTesterPresentComponentDetectionJob$p((AbstractBes2UdsComponentAdapter)this.receiver, (kotlinx.coroutines.CompletableJob)value);
      }
   }
}
