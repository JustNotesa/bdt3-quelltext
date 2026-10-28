package com.bosch.ebike.messagebus;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinbruecke.KotlinBruecke;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002J\u000e\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0016J\u0016\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0016\u00f8\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001\u00a8\u0006\t\u00c0\u0006\u0001",
   d2 = {
         "Lcom/bosch/ebike/messagebus/SubscribableDataPoint;",
         "T",
         "Lcom/bosch/ebike/messagebus/DataPoint;",
         "subscribe",
         "Lkotlinx/coroutines/flow/Flow;",
         "subscribeWithCallback",
         "",
         "callback",
         "Lcom/bosch/ebike/messagebus/SubscribeCallback;",
         "MessageBus"
   }
)
public interface SubscribableDataPoint<T> extends DataPoint<T> {
   @NotNull
   default Flow<T> subscribe() {
      return this.getAppGateway().sendSubscribeRequest$MessageBus(this);
   }

   default void subscribeWithCallback(@NotNull SubscribeCallback<T> callback) {
      Intrinsics.checkNotNullParameter(callback, "callback");
      callback.setJob$MessageBus(
         KotlinBruecke.BuildersKt_launch$default(
            this.getAppGateway().getScope$MessageBus(), null, null, new SubscribableDataPoint.subscribeWithCallback$1<>(this, callback, null), 3, null
         )
      );
   }

   @DebugMetadata(
      f = "DataPoint.kt",
      l = 114,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.messagebus.SubscribableDataPoint$subscribeWithCallback$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "T", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   final class subscribeWithCallback$1<T> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
      int label;
      final SubscribableDataPoint<T> this$0;
      final SubscribeCallback<T> $callback;

      subscribeWithCallback$1(
         SubscribableDataPoint<T> $receiver, SubscribeCallback<T> $callback, Continuation<? super SubscribableDataPoint.subscribeWithCallback$1> $completion
      ) {
         super(2, $completion);
         this.this$0 = $receiver;
         this.$callback = $callback;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               Flow var10000 = this.this$0.subscribe();
               FlowCollector var10001 = new SubscribableDataPoint.subscribeWithCallback$1.$1<>(this.$callback);
               Continuation var10002 = this;
               this.label = 1;
               if (var10000.collect(var10001, var10002) == var2) {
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
         return new SubscribableDataPoint.subscribeWithCallback$1<>(this.this$0, this.$callback, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
         return ((SubscribableDataPoint.subscribeWithCallback$1)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u0002H\u008a@\u00a2\u0006\u0004\b\u0004\u0010\u0005",
         d2 = {"<anonymous>", "", "T", "it", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}
      )
      static final class $1<T> implements FlowCollector {
         final SubscribeCallback<T> $callback;

         $1(SubscribeCallback<T> $callback) {
            this.$callback = $callback;
         }

         @Nullable
         @Override
         public final Object emit(T it, @NotNull Continuation<? super Unit> $completion) {
            this.$callback.onValue((T)it);
            return Unit.INSTANCE;
         }
      }
   }
}
