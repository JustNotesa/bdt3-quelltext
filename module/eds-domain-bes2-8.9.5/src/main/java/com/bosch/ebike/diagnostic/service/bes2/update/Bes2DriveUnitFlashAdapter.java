package com.bosch.ebike.diagnostic.service.bes2.update;

import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2DuProductLine;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u00a6@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0006J\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b0\u0003H\u00a6@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0006J%\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\u00032\u0006\u0010\u000b\u001a\u00020\u0005H\u00a6@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\f\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\r",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes2/update/Bes2DriveUnitFlashAdapter;",
         "Lcom/bosch/ebike/diagnostic/service/bes2/update/Bes2FlashAdapter;",
         "readApplicationId",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "",
         "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "readProductLine",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2DuProductLine;",
         "writeApplicationId",
         "",
         "id",
         "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "eds-domain-bes2"
   }
)
public interface Bes2DriveUnitFlashAdapter extends Bes2FlashAdapter {
   @Nullable
   Object readProductLine(@NotNull Continuation<? super Either<ErrorResult, Bes2DuProductLine>> $completion);

   @Nullable
   Object readApplicationId(@NotNull Continuation<? super Either<ErrorResult, String>> $completion);

   @Nullable
   Object writeApplicationId(@NotNull String id, @NotNull Continuation<? super Either<ErrorResult, Unit>> $completion);
}
