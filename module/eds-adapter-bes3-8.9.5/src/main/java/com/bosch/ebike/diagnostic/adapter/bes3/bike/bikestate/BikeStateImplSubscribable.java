package com.bosch.ebike.diagnostic.adapter.bes3.bike.bikestate;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.MainUseCase;
import com.bosch.ebike.diagnostic.common.common.data.EConnectedState;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.communication.bike3.messagebus.api.MessageBusSchedulerService;
import com.bosch.ebike.messagebus.ReadableSubscribableDataPoint;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000V\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u00032\u00020\u0004B_\b\u0016\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\r\u0012\u0006\u0010\u000e\u001a\u00028\u0001\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u0013\u00a2\u0006\u0002\u0010\u0014Bm\b\u0002\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0016\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\r\u0012\u0006\u0010\u000e\u001a\u00028\u0001\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u0013\u00a2\u0006\u0002\u0010\u0017J\u0011\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0096\u0001R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0016X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001c",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/bikestate/BikeStateImplSubscribable;",
         "K",
         "T",
         "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/bikestate/BikeStateImpl;",
         "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/bikestate/BikeStateSubscriber;",
         "componentConnected",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "Lcom/bosch/ebike/diagnostic/common/common/data/EConnectedState;",
         "singleThreadedScheduler",
         "Lkotlin/coroutines/CoroutineContext;",
         "messageBusScheduler",
         "Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/MessageBusSchedulerService;",
         "dp",
         "Lcom/bosch/ebike/messagebus/ReadableSubscribableDataPoint;",
         "defaultValue",
         "useCases",
         "",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/MainUseCase;",
         "readTransformer",
         "Lkotlin/Function1;",
         "(Lkotlinx/coroutines/flow/StateFlow;Lkotlin/coroutines/CoroutineContext;Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/MessageBusSchedulerService;Lcom/bosch/ebike/messagebus/ReadableSubscribableDataPoint;Ljava/lang/Object;Ljava/util/Set;Lkotlin/jvm/functions/Function1;)V",
         "subscriber",
         "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/bikestate/BikeStateSubscriberImpl;",
         "(Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/bikestate/BikeStateSubscriberImpl;Lkotlinx/coroutines/flow/StateFlow;Lkotlin/coroutines/CoroutineContext;Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/MessageBusSchedulerService;Lcom/bosch/ebike/messagebus/ReadableSubscribableDataPoint;Ljava/lang/Object;Ljava/util/Set;Lkotlin/jvm/functions/Function1;)V",
         "subscribe",
         "",
         "scope",
         "Lkotlinx/coroutines/CoroutineScope;",
         "eds-adapter-bes3"
   }
)
public class BikeStateImplSubscribable<K, T> extends BikeStateImpl<K, T> implements BikeStateSubscriber {
   @NotNull
   private final BikeStateSubscriberImpl<K> subscriber;

   private BikeStateImplSubscribable(
      BikeStateSubscriberImpl<K> subscriber,
      StateFlow<? extends EConnectedState> componentConnected,
      CoroutineContext singleThreadedScheduler,
      MessageBusSchedulerService messageBusScheduler,
      ReadableSubscribableDataPoint<K> dp,
      T defaultValue,
      Set<? extends MainUseCase> useCases,
      Function1<? super K, ? extends T> readTransformer
   ) {
      super(componentConnected, singleThreadedScheduler, messageBusScheduler, dp, (T)defaultValue, useCases, readTransformer);
      this.subscriber = subscriber;
      this.subscriber.setOnNewValue(new BikeStateImplSubscribable.$1<>(this));
   }

   @Override
   public void subscribe(@NotNull CoroutineScope scope) {
      Intrinsics.checkNotNullParameter(scope, "scope");
      this.subscriber.subscribe(scope);
   }

   public BikeStateImplSubscribable(
      @NotNull StateFlow<? extends EConnectedState> componentConnected,
      @NotNull CoroutineContext singleThreadedScheduler,
      @NotNull MessageBusSchedulerService messageBusScheduler,
      @NotNull ReadableSubscribableDataPoint<K> dp,
      T defaultValue,
      @NotNull Set<? extends MainUseCase> useCases,
      @NotNull Function1<? super K, ? extends T> readTransformer
   ) {
      this(
         new BikeStateSubscriberImpl<>(singleThreadedScheduler, dp),
         componentConnected,
         singleThreadedScheduler,
         messageBusScheduler,
         dp,
         (T)defaultValue,
         useCases,
         readTransformer
      );
      Intrinsics.checkNotNullParameter(componentConnected, "componentConnected");
      Intrinsics.checkNotNullParameter(singleThreadedScheduler, "singleThreadedScheduler");
      Intrinsics.checkNotNullParameter(messageBusScheduler, "messageBusScheduler");
      Intrinsics.checkNotNullParameter(dp, "dp");
      Intrinsics.checkNotNullParameter(useCases, "useCases");
      Intrinsics.checkNotNullParameter(readTransformer, "readTransformer");
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\n\u00a2\u0006\u0004\b\u0005\u0010\u0006",
      d2 = {"<anonymous>", "", "K", "T", "it", "invoke", "(Ljava/lang/Object;)V"}
   )
   static final class $1<K, T> extends Lambda implements Function1 {
      final BikeStateImplSubscribable<K, T> this$0;

      $1(BikeStateImplSubscribable $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      // REKONSTRUIERT: typisiertes invoke(K)V und Bridge invoke(Object)Object haben in Java dieselbe Signatur;
      // zusammengelegt (Bytecode: invoke(Object) ruft invoke(K) und liefert Unit.INSTANCE)
      public final Object invoke(Object it) {
         BikeStateImplSubscribable subscribable = this.this$0;
         Either rightValue = Either.right(it);
         Intrinsics.checkNotNullExpressionValue(rightValue, "right<ErrorResult, _>(it)");
         subscribable.updateCacheFromBike(rightValue, "reading (from subscribe)");
         return Unit.INSTANCE;
      }
   }
}
