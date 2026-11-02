package com.bosch.ebike.diagnostic.common.flow;

import java.util.function.Consumer;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinbruecke.KotlinBruecke;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u001b\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007J\u0006\u0010\n\u001a\u00020\u000bJ\"\u0010\f\u001a\u00020\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0007R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0011",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/common/flow/FlowAdapter;",
         "T",
         "",
         "flow",
         "Lkotlinx/coroutines/flow/Flow;",
         "scope",
         "Lkotlinx/coroutines/CoroutineScope;",
         "(Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/CoroutineScope;)V",
         "job",
         "Lkotlinx/coroutines/Job;",
         "close",
         "",
         "onEach",
         "consumer",
         "Ljava/util/function/Consumer;",
         "dispatcher",
         "Lkotlinx/coroutines/CoroutineDispatcher;",
         "eds-common"
   }
)
public final class FlowAdapter<T> {
   @NotNull
   private final Flow<T> flow;
   @NotNull
   private final CoroutineScope scope;
   @Nullable
   private Job job;

   public FlowAdapter(@NotNull Flow<? extends T> flow, @NotNull CoroutineScope scope) {
      super();
      Intrinsics.checkNotNullParameter(flow, "flow");
      Intrinsics.checkNotNullParameter(scope, "scope");
      this.flow = (Flow)(Object)flow;
      this.scope = scope;
   }

   @JvmOverloads
   public final void onEach(@NotNull Consumer<T> consumer, @Nullable CoroutineDispatcher dispatcher) {
      Intrinsics.checkNotNullParameter(consumer, "consumer");
      this.close();
      CoroutineScope newScope = dispatcher != null ? CoroutineScopeKt.plus(this.scope, dispatcher) : this.scope;
      this.job = FlowKt.launchIn(
         FlowKt.onEach(this.flow, (Function2<? super T, ? super Continuation<? super Unit>, ? extends Object>)(new FlowAdapter.onEach$1<>(consumer, null))),
         newScope
      );
   }

   public static void onEach$default(FlowAdapter this$0, Consumer consumer, CoroutineDispatcher dispatcher, int mask, Object marker) {
      if ((mask & 2) != 0) {
         dispatcher = null;
      }

      this$0.onEach(consumer, dispatcher);
   }

   public final void close() {
      if (this.job != null) {
         KotlinBruecke.Job_DefaultImpls_cancel$default(this.job, null, 1, null);
      }
   }

   @JvmOverloads
   public final void onEach(@NotNull Consumer<T> consumer) {
      Intrinsics.checkNotNullParameter(consumer, "consumer");
      onEach$default(this, consumer, null, 2, null);
   }

   @DebugMetadata(f = "FlowAdapter.kt", l = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.bosch.ebike.diagnostic.common.flow.FlowAdapter$onEach$1")
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u0002H\u008a@",
      d2 = {"<anonymous>", "", "T", "it"}
   )
   static final class onEach$1<T> extends SuspendLambda implements Function2<T, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final Consumer<T> $consumer;

      onEach$1(Consumer $consumer, Continuation $completion) {
         super(2, $completion);
         this.$consumer = $consumer;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               Object it = this.L$0;
               this.$consumer.accept((T)it);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         FlowAdapter.onEach$1 continuation = new FlowAdapter.onEach$1(this.$consumer, $completion);
         continuation.L$0 = value;
         return continuation;
      }

      @Nullable
      public final Object invoke(T p1, @Nullable Continuation<? super Unit> p2) {
         return ((FlowAdapter.onEach$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }
}
