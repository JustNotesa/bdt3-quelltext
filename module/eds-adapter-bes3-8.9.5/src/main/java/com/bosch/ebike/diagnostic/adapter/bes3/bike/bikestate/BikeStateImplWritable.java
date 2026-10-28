package com.bosch.ebike.diagnostic.adapter.bes3.bike.bikestate;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.MainUseCase;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.data.EConnectedState;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.communication.bike3.messagebus.api.MessageBusSchedulerService;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.BikeStateWritable;
import com.bosch.ebike.messagebus.ReadableWritableDataPoint;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u00032\b\u0012\u0004\u0012\u0002H\u00020\u00042\b\u0012\u0004\u0012\u0002H\u00020\u0005Bs\b\u0016\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e\u0012\u0006\u0010\u000f\u001a\u00028\u0001\u0012\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00000\u0011\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u0011\u00a2\u0006\u0002\u0010\u0016Bs\b\u0002\u0012\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0018\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e\u0012\u0006\u0010\u000f\u001a\u00028\u0001\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u0011\u00a2\u0006\u0002\u0010\u0019J-\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u001b2\u0006\u0010\u001e\u001a\u00028\u00012\u0006\u0010\u001f\u001a\u00020 H\u0096A\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010!R\u001a\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0018X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\"",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/bikestate/BikeStateImplWritable;",
         "K",
         "T",
         "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/bikestate/BikeStateImpl;",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/BikeStateWritable;",
         "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/bikestate/BikeStateWriter;",
         "componentConnected",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "Lcom/bosch/ebike/diagnostic/common/common/data/EConnectedState;",
         "singleThreadedScheduler",
         "Lkotlin/coroutines/CoroutineContext;",
         "messageBusScheduler",
         "Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/MessageBusSchedulerService;",
         "dp",
         "Lcom/bosch/ebike/messagebus/ReadableWritableDataPoint;",
         "defaultValue",
         "writeTransformer",
         "Lkotlin/Function1;",
         "useCases",
         "",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/MainUseCase;",
         "readTransformer",
         "(Lkotlinx/coroutines/flow/StateFlow;Lkotlin/coroutines/CoroutineContext;Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/MessageBusSchedulerService;Lcom/bosch/ebike/messagebus/ReadableWritableDataPoint;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Ljava/util/Set;Lkotlin/jvm/functions/Function1;)V",
         "writer",
         "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/bikestate/BikeStateWriterImpl;",
         "(Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/bikestate/BikeStateWriterImpl;Lkotlinx/coroutines/flow/StateFlow;Lkotlin/coroutines/CoroutineContext;Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/MessageBusSchedulerService;Lcom/bosch/ebike/messagebus/ReadableWritableDataPoint;Ljava/lang/Object;Ljava/util/Set;Lkotlin/jvm/functions/Function1;)V",
         "write",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "",
         "newValue",
         "inForeground",
         "",
         "(Ljava/lang/Object;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "eds-adapter-bes3"
   }
)
public final class BikeStateImplWritable<K, T> extends BikeStateImpl<K, T> implements BikeStateWritable<T>, BikeStateWriter<T> {
   @NotNull
   private final BikeStateWriterImpl<K, T> writer;

   private BikeStateImplWritable(
      BikeStateWriterImpl<K, T> writer,
      StateFlow<? extends EConnectedState> componentConnected,
      CoroutineContext singleThreadedScheduler,
      MessageBusSchedulerService messageBusScheduler,
      ReadableWritableDataPoint<K> dp,
      T defaultValue,
      Set<? extends MainUseCase> useCases,
      Function1<? super K, ? extends T> readTransformer
   ) {
      super(componentConnected, singleThreadedScheduler, messageBusScheduler, dp, (T)defaultValue, useCases, readTransformer);
      this.writer = writer;
      this.writer.setOnNewValue(new BikeStateImplWritable.$1<>(this));
   }

   @Nullable
   @Override
   public Object write(T newValue, boolean inForeground, @NotNull Continuation<? super Either<ErrorResult, Unit>> $completion) {
      return this.writer.write((T)newValue, inForeground, $completion);
   }

   public BikeStateImplWritable(
      @NotNull StateFlow<? extends EConnectedState> componentConnected,
      @NotNull CoroutineContext singleThreadedScheduler,
      @NotNull MessageBusSchedulerService messageBusScheduler,
      @NotNull ReadableWritableDataPoint<K> dp,
      T defaultValue,
      @NotNull Function1<? super T, ? extends K> writeTransformer,
      @NotNull Set<? extends MainUseCase> useCases,
      @NotNull Function1<? super K, ? extends T> readTransformer
   ) {
      this(
         new BikeStateWriterImpl<>(singleThreadedScheduler, messageBusScheduler, dp, writeTransformer),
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
      Intrinsics.checkNotNullParameter(writeTransformer, "writeTransformer");
      Intrinsics.checkNotNullParameter(useCases, "useCases");
      Intrinsics.checkNotNullParameter(readTransformer, "readTransformer");
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\b\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u00032\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u0002H\u00040\u0001H\n\u00a2\u0006\u0002\b\u0006",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "T",
            "K",
            "it",
            "invoke"
      }
   )
   static final class $1<K, T> extends Lambda<Either<ErrorResult, T>> implements Function1<Either<ErrorResult, K>, Either<ErrorResult, T>> {
      final BikeStateImplWritable<K, T> this$0;

      $1(BikeStateImplWritable $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final Either<ErrorResult, T> invoke(@NotNull Either<ErrorResult, K> it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return this.this$0.updateCacheFromBike(it, "writing");
      }
   }
}
