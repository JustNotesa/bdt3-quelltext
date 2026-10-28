package com.bosch.ebike.diagnostic.common.bus.legacy;

import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.bus.DataPoint;
import com.bosch.ebike.diagnostic.common.bus.Event;
import com.bosch.ebike.diagnostic.common.bus.ParticipantMixin;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinbruecke.KotlinBruecke;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 2,
   xi = 48,
   d1 = "\u00002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a&\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0005\u001aY\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u00032\u0010\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u00072'\u0010\b\u001a#\b\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0\t\u00a2\u0006\u0002\b\r\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u000e\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u000f",
   d2 = {
         "busFlow",
         "Lkotlinx/coroutines/flow/Flow;",
         "T",
         "Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
         "dp",
         "Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
         "dps",
         "",
         "producer",
         "Lkotlin/Function2;",
         "Lkotlinx/coroutines/CoroutineScope;",
         "Lkotlin/coroutines/Continuation;",
         "",
         "Lkotlin/ExtensionFunctionType;",
         "(Lcom/bosch/ebike/diagnostic/common/bus/Bus;Ljava/util/List;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/flow/Flow;",
         "eds-common-bus"
   }
)
public final class BusFlowKt {
   @NotNull
   public static final <T> Flow<T> busFlow(
      @NotNull Bus $this$busFlow,
      @NotNull List<? extends DataPoint<?>> dps,
      @NotNull Function2<? super CoroutineScope, ? super Continuation<? super T>, ? extends Object> producer
   ) {
      Intrinsics.checkNotNullParameter($this$busFlow, "<this>");
      Intrinsics.checkNotNullParameter(dps, "dps");
      Intrinsics.checkNotNullParameter(producer, "producer");
      return FlowKt.callbackFlow(
         (Function2<? super ProducerScope<? super T>, ? super Continuation<? super Unit>, ? extends Object>)(
            new BusFlowKt.busFlow$1<>($this$busFlow, dps, producer, null)
         )
      );
   }

   @NotNull
   public static final <T> Flow<T> busFlow(@NotNull Bus $this$busFlow, @NotNull DataPoint<T> dp) {
      Intrinsics.checkNotNullParameter($this$busFlow, "<this>");
      Intrinsics.checkNotNullParameter(dp, "dp");
      return FlowKt.callbackFlow(
         (Function2<? super ProducerScope<? super T>, ? super Continuation<? super Unit>, ? extends Object>)(new BusFlowKt.busFlow$2<>($this$busFlow, dp, null))
      );
   }

   @DebugMetadata(
      f = "BusFlow.kt",
      l = {30, 30, 32},
      i = {0, 0, 0, 1, 1, 1},
      s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2"},
      n = {"$this$callbackFlow", "mixin", "context", "$this$callbackFlow", "mixin", "context"},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.common.bus.legacy.BusFlowKt$busFlow$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "T", "Lkotlinx/coroutines/channels/ProducerScope;"}
   )
   static final class busFlow$1<T> extends SuspendLambda implements Function2<ProducerScope<? super T>, Continuation<? super Unit>, Object> {
      Object L$1;
      Object L$2;
      Object L$3;
      int label;
      private Object L$0;
      final Bus $this_busFlow;
      final List<DataPoint<?>> $dps;
      final Function2<CoroutineScope, Continuation<? super T>, Object> $producer;

      busFlow$1(
         Bus $receiver,
         List<? extends DataPoint<?>> $dps,
         Function2<? super CoroutineScope, ? super Continuation<? super T>, ? extends Object> $producer,
         Continuation<? super BusFlowKt.busFlow$1> $completion
      ) {
         super(2, $completion);
         this.$this_busFlow = $receiver;
         this.$dps = $dps;
         this.$producer = $producer;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         ProducerScope $this$callbackFlow;
         ParticipantMixin mixin;
         CompletableJob context;
         Object var13;
         label35: {
            var13 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ProducerScope var12;
            Object var10000;
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  $this$callbackFlow = (ProducerScope)this.L$0;
                  mixin = new ParticipantMixin(this.$this_busFlow);
                  context = KotlinBruecke.JobKt_Job$default(null, 1, null);
                  Iterable $this$forEach$iv = this.$dps;
                  Function2 var6 = this.$producer;
                  int $i$f$forEach = 0;

                  for (Object element$iv : $this$forEach$iv) {
                     DataPoint it = (DataPoint)element$iv;
                     int $i$a$$forEach$BusFlowKt$busFlow$1$1 = 0;
                     mixin.subscribeToDataPoint(it, new BusFlowKt.busFlow$1.$1$1($this$callbackFlow, context, var6));
                  }

                  var12 = $this$callbackFlow;
                  var10000 = this.$producer;
                  this.L$0 = $this$callbackFlow;
                  this.L$1 = mixin;
                  this.L$2 = context;
                  this.L$3 = var12;
                  this.label = 1;
                  var10000 = (Function2)var10000.invoke($this$callbackFlow, this);
                  if (var10000 == var13) {
                     return var13;
                  }
                  break;
               case 1:
                  var12 = (ProducerScope)this.L$3;
                  context = (CompletableJob)this.L$2;
                  mixin = (ParticipantMixin)this.L$1;
                  $this$callbackFlow = (ProducerScope)this.L$0;
                  ResultKt.throwOnFailure($result);
                  var10000 = (Function2)$result;
                  break;
               case 2:
                  context = (CompletableJob)this.L$2;
                  mixin = (ParticipantMixin)this.L$1;
                  $this$callbackFlow = (ProducerScope)this.L$0;
                  ResultKt.throwOnFailure($result);
                  break label35;
               case 3:
                  ResultKt.throwOnFailure($result);
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            Continuation var10002 = this;
            this.L$0 = $this$callbackFlow;
            this.L$1 = mixin;
            this.L$2 = context;
            this.L$3 = null;
            this.label = 2;
            if (var12.send(var10000, var10002) == var13) {
               return var13;
            }
         }

         Function0 var10001 = new BusFlowKt.busFlow$1.$2(context, mixin);
         Continuation var15 = this;
         this.L$0 = null;
         this.L$1 = null;
         this.L$2 = null;
         this.label = 3;
         return ProduceKt.awaitClose($this$callbackFlow, var10001, var15) == var13 ? var13 : Unit.INSTANCE;
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         BusFlowKt.busFlow$1 var3 = new BusFlowKt.busFlow$1<>(this.$this_busFlow, this.$dps, this.$producer, $completion);
         var3.L$0 = value;
         return var3;
      }

      @Nullable
      public final Object invoke(@NotNull ProducerScope<? super T> p1, @Nullable Continuation<? super Unit> p2) {
         return ((BusFlowKt.busFlow$1)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0000\u001a\u0004\u0018\u00010\u0001\"\u0004\b\u0000\u0010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001H\n\u00a2\u0006\u0002\b\u0004",
         d2 = {"<anonymous>", "", "T", "it", "invoke"}
      )
      static final class $1$1<T> extends Lambda implements Function1 {
         final ProducerScope<T> $$this$callbackFlow;
         final CompletableJob $context;
         final Function2<CoroutineScope, Continuation<? super T>, Object> $producer;

         $1$1(
            ProducerScope<? super T> $$this$callbackFlow,
            CompletableJob $context,
            Function2<? super CoroutineScope, ? super Continuation<? super T>, ? extends Object> $producer
         ) {
            super(1);
            this.$$this$callbackFlow = $$this$callbackFlow;
            this.$context = $context;
            this.$producer = $producer;
         }

         @Nullable
         @Override
         public final Object invoke(@Nullable Object it) {
            return KotlinBruecke.BuildersKt_launch$default(
               this.$$this$callbackFlow, this.$context, null, new BusFlowKt.busFlow$1.$1$1.$1<>(this.$$this$callbackFlow, this.$producer, null), 2, null
            );
         }

         @DebugMetadata(
            f = "BusFlow.kt",
            l = {28, 28},
            i = {},
            s = {},
            n = {},
            m = "invokeSuspend",
            c = "com.bosch.ebike.diagnostic.common.bus.legacy.BusFlowKt$busFlow$1$1$1$1"
         )
         @Metadata(
            mv = {1, 7, 1},
            k = 3,
            xi = 48,
            d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u0003H\u008a@",
            d2 = {"<anonymous>", "", "T", "Lkotlinx/coroutines/CoroutineScope;"}
         )
         static final class $1<T> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            private Object L$0;
            final ProducerScope<T> $$this$callbackFlow;
            final Function2<CoroutineScope, Continuation<? super T>, Object> $producer;

            $1(
               ProducerScope<? super T> $$this$callbackFlow,
               Function2<? super CoroutineScope, ? super Continuation<? super T>, ? extends Object> $producer,
               Continuation<? super BusFlowKt.busFlow$1.$1$1.$1> $completion
            ) {
               super(2, $completion);
               this.$$this$callbackFlow = $$this$callbackFlow;
               this.$producer = $producer;
            }

            @Nullable
            @Override
            public final Object invokeSuspend(@NotNull Object $result) {
               Object var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               ProducerScope var3;
               Object var10000;
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure($result);
                     CoroutineScope $this$launch = (CoroutineScope)this.L$0;
                     var3 = this.$$this$callbackFlow;
                     var10000 = this.$producer;
                     this.L$0 = var3;
                     this.label = 1;
                     var10000 = (Function2)var10000.invoke($this$launch, this);
                     if (var10000 == var4) {
                        return var4;
                     }
                     break;
                  case 1:
                     var3 = (ProducerScope)this.L$0;
                     ResultKt.throwOnFailure($result);
                     var10000 = (Function2)$result;
                     break;
                  case 2:
                     ResultKt.throwOnFailure($result);
                     return Unit.INSTANCE;
                  default:
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               Continuation var10002 = this;
               this.L$0 = null;
               this.label = 2;
               return var3.send(var10000, var10002) == var4 ? var4 : Unit.INSTANCE;
            }

            @NotNull
            @Override
            public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
               BusFlowKt.busFlow$1.$1$1.$1 var3 = new BusFlowKt.busFlow$1.$1$1.$1<>(this.$$this$callbackFlow, this.$producer, $completion);
               var3.L$0 = value;
               return var3;
            }

            @Nullable
            public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
               return ((BusFlowKt.busFlow$1.$1$1.$1)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\n\u00a2\u0006\u0002\b\u0003",
         d2 = {"<anonymous>", "", "T", "invoke"}
      )
      static final class $2 extends Lambda implements Function0<Unit> {
         final CompletableJob $context;
         final ParticipantMixin $mixin;

         $2(CompletableJob $context, ParticipantMixin $mixin) {
            super(0);
            this.$context = $context;
            this.$mixin = $mixin;
         }

         public final void invoke() {
            KotlinBruecke.Job_DefaultImpls_cancel$default(this.$context, null, 1, null);
            Iterable $this$forEach$iv = this.$mixin.getAllOpenSubscriptions();
            ParticipantMixin var2 = this.$mixin;
            int $i$f$forEach = 0;

            for (Object element$iv : $this$forEach$iv) {
               Event it = (Event)element$iv;
               int $i$a$$forEach$BusFlowKt$busFlow$1$2$1 = 0;
               var2.unsubscribeAll(it);
            }
         }
      }
   }

   @DebugMetadata(
      f = "BusFlow.kt",
      l = 45,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.common.bus.legacy.BusFlowKt$busFlow$2"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\n\u0012\u0006\u0012\u0004\u0018\u0001H\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "T", "Lkotlinx/coroutines/channels/ProducerScope;"}
   )
   static final class busFlow$2<T> extends SuspendLambda implements Function2<ProducerScope<? super T>, Continuation<? super Unit>, Object> {
      int label;
      private Object L$0;
      final Bus $this_busFlow;
      final DataPoint<T> $dp;

      busFlow$2(Bus $receiver, DataPoint<T> $dp, Continuation<? super BusFlowKt.busFlow$2> $completion) {
         super(2, $completion);
         this.$this_busFlow = $receiver;
         this.$dp = $dp;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               ProducerScope $this$callbackFlow = (ProducerScope)this.L$0;
               ParticipantMixin mixin = new ParticipantMixin(this.$this_busFlow);
               CompletableJob context = KotlinBruecke.JobKt_Job$default(null, 1, null);
               mixin.subscribeToDataPointAndRead(this.$dp, (Function1<? super T, Unit>)(new BusFlowKt.busFlow$2.$1<>($this$callbackFlow, context)));
               Function0 var10001 = new BusFlowKt.busFlow$2.$2(context, mixin);
               Continuation var10002 = this;
               this.label = 1;
               if (ProduceKt.awaitClose($this$callbackFlow, var10001, var10002) == var5) {
                  return var5;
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
         BusFlowKt.busFlow$2 var3 = new BusFlowKt.busFlow$2<>(this.$this_busFlow, this.$dp, $completion);
         var3.L$0 = value;
         return var3;
      }

      @Nullable
      public final Object invoke(@NotNull ProducerScope<? super T> p1, @Nullable Continuation<? super Unit> p2) {
         return ((BusFlowKt.busFlow$2)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\b\u0010\u0003\u001a\u0004\u0018\u0001H\u0002H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005",
         d2 = {"<anonymous>", "", "T", "dpVal", "invoke", "(Ljava/lang/Object;)V"}
      )
      static final class $1<T> extends Lambda implements Function1<T, Unit> {
         final ProducerScope<T> $$this$callbackFlow;
         final CompletableJob $context;

         $1(ProducerScope<? super T> $$this$callbackFlow, CompletableJob $context) {
            super(1);
            this.$$this$callbackFlow = $$this$callbackFlow;
            this.$context = $context;
         }

         public final void invoke(@Nullable T dpVal) {
            KotlinBruecke.BuildersKt_launch$default(
               this.$$this$callbackFlow, this.$context, null, new BusFlowKt.busFlow$2.$1.$1<>(this.$$this$callbackFlow, (T)dpVal, null), 2, null
            );
         }

         @DebugMetadata(
            f = "BusFlow.kt",
            l = 43,
            i = {},
            s = {},
            n = {},
            m = "invokeSuspend",
            c = "com.bosch.ebike.diagnostic.common.bus.legacy.BusFlowKt$busFlow$2$1$1"
         )
         @Metadata(
            mv = {1, 7, 1},
            k = 3,
            xi = 48,
            d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u0003H\u008a@",
            d2 = {"<anonymous>", "", "T", "Lkotlinx/coroutines/CoroutineScope;"}
         )
         static final class $1<T> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final ProducerScope<T> $$this$callbackFlow;
            final T $dpVal;

            $1(ProducerScope<? super T> $$this$callbackFlow, T $dpVal, Continuation<? super BusFlowKt.busFlow$2.$1.$1> $completion) {
               super(2, $completion);
               this.$$this$callbackFlow = $$this$callbackFlow;
               this.$dpVal = (T)$dpVal;
            }

            @Nullable
            @Override
            public final Object invokeSuspend(@NotNull Object $result) {
               Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure($result);
                     ProducerScope var10000 = this.$$this$callbackFlow;
                     Object var10001 = this.$dpVal;
                     Continuation var10002 = this;
                     this.label = 1;
                     if (var10000.send(var10001, var10002) == var2) {
                        return var2;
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
               return new BusFlowKt.busFlow$2.$1.$1<>(this.$$this$callbackFlow, this.$dpVal, $completion);
            }

            @Nullable
            public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
               return ((BusFlowKt.busFlow$2.$1.$1)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\n\u00a2\u0006\u0002\b\u0003",
         d2 = {"<anonymous>", "", "T", "invoke"}
      )
      static final class $2 extends Lambda implements Function0<Unit> {
         final CompletableJob $context;
         final ParticipantMixin $mixin;

         $2(CompletableJob $context, ParticipantMixin $mixin) {
            super(0);
            this.$context = $context;
            this.$mixin = $mixin;
         }

         public final void invoke() {
            KotlinBruecke.Job_DefaultImpls_cancel$default(this.$context, null, 1, null);
            Iterable $this$forEach$iv = this.$mixin.getAllOpenSubscriptions();
            ParticipantMixin var2 = this.$mixin;
            int $i$f$forEach = 0;

            for (Object element$iv : $this$forEach$iv) {
               Event it = (Event)element$iv;
               int $i$a$$forEach$BusFlowKt$busFlow$2$2$1 = 0;
               var2.unsubscribeAll(it);
            }
         }
      }
   }
}
