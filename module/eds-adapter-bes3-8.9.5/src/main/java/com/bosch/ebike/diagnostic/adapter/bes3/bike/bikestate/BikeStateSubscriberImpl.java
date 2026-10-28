package com.bosch.ebike.diagnostic.adapter.bes3.bike.bikestate;

import com.bosch.ebike.messagebus.SubscribableDataPoint;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinbruecke.KotlinBruecke;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u0016*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u0016B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u00a2\u0006\u0002\u0010\u0007J\u0010\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\r\u0010\u0014\u001a\u00020\nH\u0000\u00a2\u0006\u0002\b\u0015R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R&\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\n0\tX\u0086.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0017",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/bikestate/BikeStateSubscriberImpl;",
         "K",
         "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/bikestate/BikeStateSubscriber;",
         "singleThreadedScheduler",
         "Lkotlin/coroutines/CoroutineContext;",
         "dp",
         "Lcom/bosch/ebike/messagebus/SubscribableDataPoint;",
         "(Lkotlin/coroutines/CoroutineContext;Lcom/bosch/ebike/messagebus/SubscribableDataPoint;)V",
         "onNewValue",
         "Lkotlin/Function1;",
         "",
         "getOnNewValue",
         "()Lkotlin/jvm/functions/Function1;",
         "setOnNewValue",
         "(Lkotlin/jvm/functions/Function1;)V",
         "subscription",
         "Lkotlinx/coroutines/Job;",
         "subscribe",
         "scope",
         "Lkotlinx/coroutines/CoroutineScope;",
         "unsubscribe",
         "unsubscribe$eds_adapter_bes3",
         "Companion",
         "eds-adapter-bes3"
   }
)
public final class BikeStateSubscriberImpl<K> implements BikeStateSubscriber {
   @NotNull
   public static final BikeStateSubscriberImpl.Companion Companion = new BikeStateSubscriberImpl.Companion(null);
   @NotNull
   private final CoroutineContext singleThreadedScheduler;
   @NotNull
   private final SubscribableDataPoint<K> dp;
   public Function1<? super K, Unit> onNewValue;
   @Nullable
   private volatile Job subscription;
   private static final Logger LOGGER = LoggerFactory.getLogger(BikeStateSubscriberImpl.class);

   public BikeStateSubscriberImpl(@NotNull CoroutineContext singleThreadedScheduler, @NotNull SubscribableDataPoint<K> dp) {
      super();
      Intrinsics.checkNotNullParameter(singleThreadedScheduler, "singleThreadedScheduler");
      Intrinsics.checkNotNullParameter(dp, "dp");
      this.singleThreadedScheduler = singleThreadedScheduler;
      this.dp = dp;
   }

   @NotNull
   public final Function1<K, Unit> getOnNewValue() {
      if (this.onNewValue != null) {
         return (Function1<K, Unit>)this.onNewValue;
      }

      Intrinsics.throwUninitializedPropertyAccessException("onNewValue");
      return null;
   }

   public final void setOnNewValue(@NotNull Function1<? super K, Unit> $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.onNewValue = $set$$$;
   }

   @Override
   public synchronized void subscribe(@NotNull CoroutineScope scope) {
      Intrinsics.checkNotNullParameter(scope, "scope");
      if (this.subscription != null) {
         LOGGER.warn("Duplicate subscription was ignored", new Exception());
      } else {
         this.subscription = FlowKt.launchIn(
            FlowKt.flowOn(
               FlowKt.onEach(
                  this.dp.subscribe(),
                  (Function2<? super K, ? super Continuation<? super Unit>, ? extends Object>)(new BikeStateSubscriberImpl.subscribe$1<>(this, null))
               ),
               this.singleThreadedScheduler
            ),
            scope
         );
      }
   }

   public final synchronized void unsubscribe$eds_adapter_bes3() {
      if (this.subscription != null) {
         KotlinBruecke.Job_DefaultImpls_cancel$default(this.subscription, null, 1, null);
      }

      this.subscription = null;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/bikestate/BikeStateSubscriberImpl$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "eds-adapter-bes3"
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
      f = "BikeStateSubscriberImpl.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.adapter.bes3.bike.bikestate.BikeStateSubscriberImpl$subscribe$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u0002H\u008a@",
      d2 = {"<anonymous>", "", "K", "it"}
   )
   static final class subscribe$1<K> extends SuspendLambda implements Function2<K, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final BikeStateSubscriberImpl<K> this$0;

      subscribe$1(BikeStateSubscriberImpl<K> $receiver, Continuation<? super BikeStateSubscriberImpl.subscribe$1> $completion) {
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
               Object it = this.L$0;
               this.this$0.getOnNewValue().invoke((K)it);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         BikeStateSubscriberImpl.subscribe$1 var3 = new BikeStateSubscriberImpl.subscribe$1<>(this.this$0, $completion);
         var3.L$0 = value;
         return var3;
      }

      @Nullable
      public final Object invoke(K p1, @Nullable Continuation<? super Unit> p2) {
         return ((BikeStateSubscriberImpl.subscribe$1)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }
}
