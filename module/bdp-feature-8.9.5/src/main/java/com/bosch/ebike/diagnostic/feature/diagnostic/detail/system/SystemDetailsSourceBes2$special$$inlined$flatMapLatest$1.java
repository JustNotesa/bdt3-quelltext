package com.bosch.ebike.diagnostic.feature.diagnostic.detail.system;

import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.AssistModeChartData;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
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
   f = "SystemDetailsSourceBes2.kt",
   l = 216,
   i = {},
   s = {},
   n = {},
   m = "invokeSuspend",
   c = "com.bosch.ebike.diagnostic.feature.diagnostic.detail.system.SystemDetailsSourceBes2$special$$inlined$flatMapLatest$1"
)
@Metadata(
   mv = {1, 7, 1},
   k = 3,
   xi = 48,
   d1 = "\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00030\u00042\u0006\u0010\u0005\u001a\u0002H\u0002H\u008a@\u00a8\u0006\u0006",
   d2 = {"<anonymous>", "", "T", "R", "Lkotlinx/coroutines/flow/FlowCollector;", "it", "kotlinx/coroutines/flow/FlowKt__MergeKt$flatMapLatest$1"}
)
public final class SystemDetailsSourceBes2$special$$inlined$flatMapLatest$1
   extends SuspendLambda
   implements Function3<FlowCollector<? super List<? extends AssistModeChartData.ActualAssistModeChartData>>, Object, Continuation<? super Unit>, Object> {
   int label;
   private Object L$0;
   Object L$1;
   final SystemDetailsSourceBes2 this$0;

   public SystemDetailsSourceBes2$special$$inlined$flatMapLatest$1(Continuation $completion, SystemDetailsSourceBes2 service) {
      super(3, $completion);
      this.this$0 = service;
   }

   @Nullable
   @Override
   public final Object invokeSuspend(@NotNull Object $result) {
      Object suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch (this.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            FlowCollector $this$transformLatest = (FlowCollector)this.L$0;
            Object it = this.L$1;
            FlowCollector collector = $this$transformLatest;
            boolean enabled = (Boolean)it;
            Flow flow;
            if (enabled) {
               Flow[] flows$iv = new Flow[]{
                  SystemDetailsSourceBes2.access$getUdam1$p(this.this$0),
                  SystemDetailsSourceBes2.access$getUdam2$p(this.this$0),
                  SystemDetailsSourceBes2.access$getUdam3$p(this.this$0),
                  SystemDetailsSourceBes2.access$getUdam4$p(this.this$0)
               };
               flows$iv = flows$iv;
               flow = new SystemDetailsSourceBes2$udams$lambda$13$$inlined$combine$1(flows$iv);
            } else {
               flow = FlowKt.flowOf(CollectionsKt.emptyList());
            }

            Continuation continuation = this;
            this.label = 1;
            if (FlowKt.emitAll(collector, flow, continuation) == suspended) {
               return suspended;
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
      @NotNull FlowCollector<? super List<? extends AssistModeChartData.ActualAssistModeChartData>> p1, Object p2, @Nullable Continuation<? super Unit> p3
   ) {
      SystemDetailsSourceBes2$special$$inlined$flatMapLatest$1 lambda = new SystemDetailsSourceBes2$special$$inlined$flatMapLatest$1(p3, this.this$0);
      lambda.L$0 = p1;
      lambda.L$1 = p2;
      return lambda.invokeSuspend(Unit.INSTANCE);
   }
}
