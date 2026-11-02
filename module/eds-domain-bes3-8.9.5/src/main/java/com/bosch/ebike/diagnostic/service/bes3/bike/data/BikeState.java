package com.bosch.ebike.diagnostic.service.bes3.bike.data;

import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002J,\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\b\u00028\u00000\b2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u00a6@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0002\u0010\fR\u001a\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\u0082\u0002\b\n\u0002\b\u0019\n\u0002\b9\u00a8\u0006\r",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/BikeState;",
         "T",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "rawValue",
         "",
         "getRawValue",
         "()Lkotlinx/coroutines/flow/StateFlow;",
         "forceUpdate",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "inForeground",
         "",
         "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "eds-domain-bes3"
   }
)
public interface BikeState<T> extends StateFlow<T> {
   // REKONSTRUIERT: Flow.collect und SharedFlow.collect haben in Java dieselbe Erasure, aber
   // unterschiedliche generische Signaturen (Continuation<? super Unit> vs. Continuation<?>);
   // Kotlin erlaubt das, Java nicht. Eigene rohe Deklaration loest den Namenskonflikt und
   // ueberschreibt beide Methoden (Erasure-Regel JLS 8.4.2) - Verhalten unveraendert.
   Object collect(@NotNull FlowCollector collector, @NotNull Continuation $completion);

   @Nullable
   Object forceUpdate(boolean inForeground, @NotNull Continuation<? super Either<ErrorResult, T>> $completion);

   @NotNull
   StateFlow<Object> getRawValue();

   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   final class DefaultImpls {
      public static Object forceUpdate$default(BikeState this$0, boolean inForeground, Continuation $completion, int mask, Object marker) {
         if (marker != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: forceUpdate");
         }

         if ((mask & 1) != 0) {
            inForeground = true;
         }

         return this$0.forceUpdate(inForeground, $completion);
      }
   }
}
