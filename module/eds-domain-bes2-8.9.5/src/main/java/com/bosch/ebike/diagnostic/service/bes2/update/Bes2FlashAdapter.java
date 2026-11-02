package com.bosch.ebike.diagnostic.service.bes2.update;

import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2FlashData;
import com.vdurmont.semver4j.Semver;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J-\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u00a6@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0012J\u001d\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u000f0\u000bH\u00a6@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0014J\u001d\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00160\u000bH\u00a6@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0014J\b\u0010\u0017\u001a\u00020\rH&J\u001d\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bH\u00a6@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0014J\u001d\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bH\u00a6@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0014J\u001d\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bH\u00a6@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0014R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0018\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\t\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u001b",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes2/update/Bes2FlashAdapter;",
         "",
         "progress",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "",
         "getProgress",
         "()Lkotlinx/coroutines/flow/StateFlow;",
         "state",
         "Lcom/bosch/ebike/diagnostic/service/bes2/update/Bes2ComponentUpdateState;",
         "getState",
         "programComponent",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "",
         "type",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2ComponentType;",
         "data",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2FlashData;",
         "(Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2ComponentType;Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2FlashData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "readComponentType",
         "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "readSoftwareVersion",
         "Lcom/vdurmont/semver4j/Semver;",
         "resetProgress",
         "restartComponent",
         "startExtendedSessionAndActivateComponent",
         "startExtendedSessionAndSilenceComponent",
         "eds-domain-bes2"
   }
)
public interface Bes2FlashAdapter {
   @NotNull
   StateFlow<Integer> getProgress();

   @NotNull
   StateFlow<Bes2ComponentUpdateState> getState();

   void resetProgress();

   @Nullable
   Object programComponent(@NotNull Bes2ComponentType type, @NotNull Bes2FlashData data, @NotNull Continuation<? super Either<ErrorResult, Unit>> $completion);

   @Nullable
   Object startExtendedSessionAndSilenceComponent(@NotNull Continuation<? super Either<ErrorResult, Unit>> $completion);

   @Nullable
   Object startExtendedSessionAndActivateComponent(@NotNull Continuation<? super Either<ErrorResult, Unit>> $completion);

   @Nullable
   Object restartComponent(@NotNull Continuation<? super Either<ErrorResult, Unit>> $completion);

   @Nullable
   Object readComponentType(@NotNull Continuation<? super Either<ErrorResult, Bes2ComponentType>> $completion);

   @Nullable
   Object readSoftwareVersion(@NotNull Continuation<? super Either<ErrorResult, Semver>> $completion);
}
