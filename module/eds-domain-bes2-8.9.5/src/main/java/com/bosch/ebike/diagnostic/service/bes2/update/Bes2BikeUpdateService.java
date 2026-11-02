package com.bosch.ebike.diagnostic.service.bes2.update;

import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.service.IService;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2Component;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2UpdatePackage;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2UpdateState;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2UpdateStep;
import java.util.List;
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
   d1 = "\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001JA\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00180\u00162\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001a2\u0006\u0010\u001e\u001a\u00020\u001fH\u00a6@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010 R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0018\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\t\u0010\u0006R\u0018\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\f\u0010\u0006R\u0018\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u000e\u0010\u0006R\u0018\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0011\u0010\u0006R\u0018\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0014\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006!",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes2/update/Bes2BikeUpdateService;",
         "Lcom/bosch/ebike/diagnostic/common/service/IService;",
         "componentUpdating",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2ComponentType;",
         "getComponentUpdating",
         "()Lkotlinx/coroutines/flow/StateFlow;",
         "overallProgress",
         "",
         "getOverallProgress",
         "overallState",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2UpdateState;",
         "getOverallState",
         "stepProgress",
         "getStepProgress",
         "stepState",
         "Lcom/bosch/ebike/diagnostic/service/bes2/update/Bes2ComponentUpdateState;",
         "getStepState",
         "stepUpdating",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2UpdateStep;",
         "getStepUpdating",
         "startUpdate",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "",
         "updatePackages",
         "",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2UpdatePackage;",
         "connectedComponents",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2Component;",
         "allowApplicationChange",
         "",
         "(Ljava/util/List;Ljava/util/List;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "eds-domain-bes2"
   }
)
public interface Bes2BikeUpdateService extends IService {
   @NotNull
   StateFlow<Integer> getOverallProgress();

   @NotNull
   StateFlow<Bes2UpdateState> getOverallState();

   @NotNull
   StateFlow<Bes2ComponentType> getComponentUpdating();

   @NotNull
   StateFlow<Bes2UpdateStep> getStepUpdating();

   @NotNull
   StateFlow<Integer> getStepProgress();

   @NotNull
   StateFlow<Bes2ComponentUpdateState> getStepState();

   @Nullable
   Object startUpdate(
      @NotNull List<Bes2UpdatePackage> updatePackages,
      @NotNull List<? extends Bes2Component> connectedComponents,
      boolean allowApplicationChange,
      @NotNull Continuation<? super Either<ErrorResult, Unit>> $completion
   );
}
