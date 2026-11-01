package com.bosch.ebike.messagebus;

import com.bosch.ebike.messagebus.gateway.AppGatewayKt;
import com.bosch.ebike.messagebus.gateway.Result;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u0002H\u00010\u0002J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0016J3\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0096B\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0001\u00a2\u0006\u0004\b\f\u0010\r\u00f8\u0001\u0002\u0082\u0002\u0011\n\u0005\b\u00a1\u001e0\u0001\n\u0002\b\u0019\n\u0004\b!0\u0001\u00a8\u0006\u000e\u00c0\u0006\u0001",
   d2 = {
         "Lcom/bosch/ebike/messagebus/ArgumentLessCallableDataPoint;",
         "T",
         "Lcom/bosch/ebike/messagebus/CallableDataPoint;",
         "",
         "callFuture",
         "Ljava/util/concurrent/CompletableFuture;",
         "invoke",
         "Lcom/bosch/ebike/messagebus/gateway/Result;",
         "timeout",
         "Lkotlin/time/Duration;",
         "maxAttempts",
         "",
         "invoke-KLykuaI",
         "(JILkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "MessageBus"
   }
)
public interface ArgumentLessCallableDataPoint<T> extends CallableDataPoint<Unit, T> {
   @Nullable
   default Object invoke$KLykuaI(long timeout, int maxAttempts, @NotNull Continuation<? super Result<T>> $completion) {
      return invoke$KLykuaI$suspendImpl(this, timeout, maxAttempts, $completion);
   }

   // Statische Methode: eigene Typvariable (Interfaces dürfen die eigene Typvariable nicht
   // in statischen Methoden verwenden); Erasure bleibt (ArgumentLessCallableDataPoint, long, int, Continuation).
   static <T> Object invoke$KLykuaI$suspendImpl(ArgumentLessCallableDataPoint<T> $this, long timeout, int maxAttempts, Continuation<? super Result<T>> $completion) {
      return CallableDataPoint.invoke$WPwdCS8$default($this, Unit.INSTANCE, timeout, maxAttempts, false, $completion, 8, null);
   }

   static Object invoke$KLykuaI$default(ArgumentLessCallableDataPoint $this, long timeout, int maxAttempts, Continuation $completion, int mask, Object marker) {
      if (marker != null) {
         throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: invoke-KLykuaI");
      }

      if ((mask & 1) != 0) {
         timeout = AppGatewayKt.getDEFAULT_TIMEOUT();
      }

      if ((mask & 2) != 0) {
         maxAttempts = 3;
      }

      return $this.invoke$KLykuaI(timeout, maxAttempts, $completion);
   }

   @NotNull
   default CompletableFuture<T> callFuture() throws ExecutionException {
      return this.callFuture(Unit.INSTANCE);
   }
}
