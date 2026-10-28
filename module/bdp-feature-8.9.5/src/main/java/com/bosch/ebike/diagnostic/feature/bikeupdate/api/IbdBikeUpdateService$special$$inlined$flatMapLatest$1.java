package com.bosch.ebike.diagnostic.feature.bikeupdate.api;

import com.bosch.ebike.diagnostic.bdp.domain.service.releaseset.ComponentUpdateCheckStatus;
import com.bosch.ebike.diagnostic.common.common.data.BikeGeneration;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.feature.releaseset.IbdUpdateReleaseSetInfo;
import com.bosch.ebike.diagnostic.feature.releaseset.api.ReleaseSetService;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@DebugMetadata(
   f = "IbdBikeUpdateService.kt",
   l = 216,
   i = {},
   s = {},
   n = {},
   m = "invokeSuspend",
   c = "com.bosch.ebike.diagnostic.feature.bikeupdate.api.IbdBikeUpdateService$special$$inlined$flatMapLatest$1"
)
@Metadata(
   mv = {1, 7, 1},
   k = 3,
   xi = 48,
   d1 = "\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00030\u00042\u0006\u0010\u0005\u001a\u0002H\u0002H\u008a@\u00a8\u0006\u0006",
   d2 = {"<anonymous>", "", "T", "R", "Lkotlinx/coroutines/flow/FlowCollector;", "it", "kotlinx/coroutines/flow/FlowKt__MergeKt$flatMapLatest$1"}
)
public final class IbdBikeUpdateService$special$$inlined$flatMapLatest$1
   extends SuspendLambda
   implements Function3<FlowCollector<? super Either<ComponentUpdateCheckStatus, ? extends List<? extends IbdUpdateReleaseSetInfo>>>, BikeGeneration, Continuation<? super Unit>, Object> {
   int label;
   private Object L$0;
   Object L$1;
   final IbdBikeUpdateService this$0;

   public IbdBikeUpdateService$special$$inlined$flatMapLatest$1(Continuation $completion, IbdBikeUpdateService var2) {
      super(3, $completion);
      this.this$0 = var2;
   }

   @Nullable
   @Override
   public final Object invokeSuspend(@NotNull Object $result) {
      Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch (this.label) {
         case 0:
            FlowCollector var5;
            Flow var9;
            label18: {
               ResultKt.throwOnFailure($result);
               FlowCollector $this$transformLatest = (FlowCollector)this.L$0;
               Object it = this.L$1;
               var5 = $this$transformLatest;
               BikeGeneration itx = (BikeGeneration)it;
               int $i$a$$flatMapLatest$IbdBikeUpdateService$availableReleaseSets$1 = 0;
               ReleaseSetService var10000 = IbdBikeUpdateService.access$getReleaseSetService(this.this$0, itx);
               if (var10000 != null) {
                  var9 = var10000.getAvailableReleaseSets();
                  if (var9 != null) {
                     var9 = var9;
                     break label18;
                  }
               }

               var9 = FlowKt.flowOf(Either.left(ComponentUpdateCheckStatus.NO_BIKE_CONNECTED));
            }

            Continuation var10002 = this;
            this.label = 1;
            if (FlowKt.emitAll(var5, var9, var10002) == var2) {
               return var2;
            }
            break;
         case 1:
            ResultKt.throwOnFailure($result);
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      return Unit.INSTANCE;
   }

   @Nullable
   public final Object invoke(
      @NotNull FlowCollector<? super Either<ComponentUpdateCheckStatus, ? extends List<? extends IbdUpdateReleaseSetInfo>>> p1,
      Object p2,
      @Nullable Continuation<? super Unit> p3
   ) {
      IbdBikeUpdateService$special$$inlined$flatMapLatest$1 var4 = new IbdBikeUpdateService$special$$inlined$flatMapLatest$1(p3, this.this$0);
      var4.L$0 = p1;
      var4.L$1 = p2;
      return var4.invokeSuspend(Unit.INSTANCE);
   }
}
