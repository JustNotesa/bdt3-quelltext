package com.bosch.ebike.diagnostic.service.bes3.bike.data;

import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002J/\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\u0007\u001a\u00028\u00002\b\b\u0002\u0010\b\u001a\u00020\tH\u00a6@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\n\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u000b",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/BikeStateWritable;",
         "T",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/BikeState;",
         "write",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "",
         "newValue",
         "inForeground",
         "",
         "(Ljava/lang/Object;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "eds-domain-bes3"
   }
)
public interface BikeStateWritable<T> extends BikeState<T> {
   @Nullable
   Object write(T newValue, boolean inForeground, @NotNull Continuation<? super Either<ErrorResult, Unit>> $completion);

   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   final class DefaultImpls {
      public static Object write$default(BikeStateWritable this$0, Object newValue, boolean inForeground, Continuation $completion, int mask, Object marker) {
         if (marker != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: write");
         }

         if ((mask & 2) != 0) {
            inForeground = true;
         }

         return this$0.write(newValue, inForeground, $completion);
      }
   }
}
