package com.bosch.ebike.diagnostic.common.bus;

import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import java.net.URI;
import java.util.Set;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001JA\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u0002H\u000e0\f\"\u0004\b\u0000\u0010\u000f\"\u0004\b\u0001\u0010\u000e2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u0002H\u000f\u0012\u0004\u0012\u0002H\u000e0\u00112\u0006\u0010\u0012\u001a\u0002H\u000fH&\u00a2\u0006\u0002\u0010\u0013J\u0014\u0010\u0014\u001a\u00020\u00152\n\u0010\u0016\u001a\u0006\u0012\u0002\b\u00030\bH&J\u0014\u0010\u0017\u001a\u00020\u00152\n\u0010\u0016\u001a\u0006\u0012\u0002\b\u00030\bH&J#\u0010\u0018\u001a\u0004\u0018\u0001H\u0019\"\u0004\b\u0000\u0010\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u0002H\u00190\u001bH&\u00a2\u0006\u0002\u0010\u001cJ+\u0010\u001d\u001a\u00020\u0015\"\u0004\b\u0000\u0010\u001e2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u0002H\u001e0\b2\b\u0010\u0012\u001a\u0004\u0018\u0001H\u001eH&\u00a2\u0006\u0002\u0010\u001fJ+\u0010 \u001a\u00020\u0015\"\u0004\b\u0000\u0010\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u0002H\u00190!2\b\u0010\"\u001a\u0004\u0018\u0001H\u0019H&\u00a2\u0006\u0002\u0010#R\u0012\u0010\u0002\u001a\u00020\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u001c\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u0007X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\t\u0010\n\u00a8\u0006$",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/common/bus/Participant;",
         "",
         "address",
         "Ljava/net/URI;",
         "getAddress",
         "()Ljava/net/URI;",
         "allOpenSubscriptions",
         "",
         "Lcom/bosch/ebike/diagnostic/common/bus/Event;",
         "getAllOpenSubscriptions",
         "()Ljava/util/Set;",
         "call",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "ReturnType",
         "ArgType",
         "m",
         "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
         "arg",
         "(Lcom/bosch/ebike/diagnostic/common/bus/Method;Ljava/lang/Object;)Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "noticeSubscription",
         "",
         "e",
         "noticeUnsubscription",
         "readOwn",
         "T",
         "d",
         "Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
         "(Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;)Ljava/lang/Object;",
         "receiveEvent",
         "PayloadType",
         "(Lcom/bosch/ebike/diagnostic/common/bus/Event;Ljava/lang/Object;)V",
         "writeOwn",
         "Lcom/bosch/ebike/diagnostic/common/bus/WritableDataPoint;",
         "data",
         "(Lcom/bosch/ebike/diagnostic/common/bus/WritableDataPoint;Ljava/lang/Object;)V",
         "eds-common-bus"
   }
)
public interface Participant {
   @NotNull
   URI getAddress();

   @Nullable
   <T> T readOwn(@NotNull DataPoint<T> var1);

   <T> void writeOwn(@NotNull WritableDataPoint<T> var1, @Nullable T var2);

   @NotNull
   <ArgType, ReturnType> Either<ErrorResult, ReturnType> call(@NotNull Method<ArgType, ReturnType> var1, ArgType var2);

   <PayloadType> void receiveEvent(@NotNull Event<PayloadType> var1, @Nullable PayloadType var2);

   void noticeSubscription(@NotNull Event<?> var1);

   void noticeUnsubscription(@NotNull Event<?> var1);

   @NotNull
   Set<Event<?>> getAllOpenSubscriptions();
}
