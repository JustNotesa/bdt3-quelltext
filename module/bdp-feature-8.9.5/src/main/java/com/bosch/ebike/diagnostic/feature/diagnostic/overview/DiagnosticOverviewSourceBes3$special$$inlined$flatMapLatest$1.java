package com.bosch.ebike.diagnostic.feature.diagnostic.overview;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Diagnosable;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Component;
import com.bosch.ebike.diagnostic.common.bus.legacy.BusFlowKt;
import java.util.ArrayList;
import java.util.Collection;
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
   f = "DiagnosticOverviewSourceBes3.kt",
   l = 229,
   i = {},
   s = {},
   n = {},
   m = "invokeSuspend",
   c = "com.bosch.ebike.diagnostic.feature.diagnostic.overview.DiagnosticOverviewSourceBes3$special$$inlined$flatMapLatest$1"
)
@Metadata(
   mv = {1, 7, 1},
   k = 3,
   xi = 48,
   d1 = "\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00030\u00042\u0006\u0010\u0005\u001a\u0002H\u0002H\u008a@\u00a8\u0006\u0006",
   d2 = {"<anonymous>", "", "T", "R", "Lkotlinx/coroutines/flow/FlowCollector;", "it", "kotlinx/coroutines/flow/FlowKt__MergeKt$flatMapLatest$1"}
)
public final class DiagnosticOverviewSourceBes3$special$$inlined$flatMapLatest$1
   extends SuspendLambda
   implements Function3<FlowCollector<? super List<? extends DiagnosticOverviewComponent>>, Object, Continuation<? super Unit>, Object> {
   int label;
   private Object L$0;
   Object L$1;
   final DiagnosticOverviewSourceBes3 this$0;

   public DiagnosticOverviewSourceBes3$special$$inlined$flatMapLatest$1(Continuation $completion, DiagnosticOverviewSourceBes3 outer) {
      super(3, $completion);
      this.this$0 = outer;
   }

   @Nullable
   @Override
   public final Object invokeSuspend(@NotNull Object $result) {
      Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch (this.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            FlowCollector $this$transformLatest = (FlowCollector)this.L$0;
            Object it = this.L$1;
            FlowCollector collector = $this$transformLatest;
            List diagnosables = (List)it;
            Iterable $this$flatMap$iv = diagnosables;
            Iterable $this$flatMapTo$iv$iv = $this$flatMap$iv;
            var destination$iv$iv = new ArrayList();

            for (Object element$iv$iv : $this$flatMapTo$iv$iv) {
               Diagnosable c = (Diagnosable)element$iv$iv;
               Iterable list$iv$iv = c instanceof Component
                  ? CollectionsKt.listOf(((Component)c).getDataPoints().getIssuesReadOut())
                  : CollectionsKt.emptyList();
               CollectionsKt.addAll(destination$iv$iv, list$iv$iv);
            }

            List dpsToSubscribeTo = (List)destination$iv$iv;
            Flow combinedFlow = FlowKt.flowCombine(
               DiagnosticOverviewSourceBes3.access$getReleaseSetService$p(this.this$0).getAvailableReleaseSets(),
               BusFlowKt.busFlow(this.this$0.getBus(), dpsToSubscribeTo, new DiagnosticOverviewSourceBes3.configuredComponents$1$1(null)),
               new DiagnosticOverviewSourceBes3.configuredComponents$1$2(diagnosables, this.this$0, null)
            );
            Continuation continuation = this;
            this.label = 1;
            if (FlowKt.emitAll(collector, combinedFlow, continuation) == coroutineSuspended) {
               return coroutineSuspended;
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
      @NotNull FlowCollector<? super List<? extends DiagnosticOverviewComponent>> p1, Object p2, @Nullable Continuation<? super Unit> p3
   ) {
      DiagnosticOverviewSourceBes3$special$$inlined$flatMapLatest$1 lambda = new DiagnosticOverviewSourceBes3$special$$inlined$flatMapLatest$1(p3, this.this$0);
      lambda.L$0 = p1;
      lambda.L$1 = p2;
      return lambda.invokeSuspend(Unit.INSTANCE);
   }
}
