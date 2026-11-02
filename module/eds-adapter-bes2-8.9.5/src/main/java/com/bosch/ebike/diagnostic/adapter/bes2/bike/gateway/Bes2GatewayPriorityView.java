package com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway;

import com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds.Bes2UdsDataPoint;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.google.inject.ImplementedBy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ImplementedBy(Bes2Gateway.class)
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001JM\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u0002H\u00050\u0003\"\b\b\u0000\u0010\u0006*\u00020\u0001\"\b\b\u0001\u0010\u0005*\u00020\u00012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u0002H\u0006\u0012\u0004\u0012\u0002H\u00050\b2\u0006\u0010\t\u001a\u0002H\u0006H\u00a6@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\nJ5\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u0002H\f0\u0003\"\b\b\u0000\u0010\f*\u00020\u00012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\f0\rH\u00a6@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u000eJ=\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00100\u0003\"\b\b\u0000\u0010\f*\u00020\u00012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\f0\u00112\u0006\u0010\u0012\u001a\u0002H\fH\u00a6@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0013\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u0014",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/Bes2GatewayPriorityView;",
         "",
         "callPriority",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "R",
         "A",
         "dp",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataPoint$ICallable;",
         "arg",
         "(Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataPoint$ICallable;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "readPriority",
         "T",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataPoint$IReadable;",
         "(Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataPoint$IReadable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "writePriority",
         "",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataPoint$IWritable;",
         "value",
         "(Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataPoint$IWritable;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "eds-adapter-bes2"
   }
)
public interface Bes2GatewayPriorityView {
   @Nullable
   <T> Object readPriority(@NotNull Bes2UdsDataPoint.IReadable<T> dp, @NotNull Continuation<? super Either<ErrorResult, T>> $completion);

   @Nullable
   <T> Object writePriority(@NotNull Bes2UdsDataPoint.IWritable<T> dp, @NotNull T value, @NotNull Continuation<? super Either<ErrorResult, Unit>> $completion);

   @Nullable
   <A, R> Object callPriority(@NotNull Bes2UdsDataPoint.ICallable<A, R> dp, @NotNull A arg, @NotNull Continuation<? super Either<ErrorResult, R>> $completion);
}
