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
   implements Function3<FlowCollector<? super List<? extends DiagnosticOverviewComponent>>, List<? extends Diagnosable>, Continuation<? super Unit>, Object> {
   int label;
   private Object L$0;
   Object L$1;
   final DiagnosticOverviewSourceBes3 this$0;

   public DiagnosticOverviewSourceBes3$special$$inlined$flatMapLatest$1(Continuation $completion, DiagnosticOverviewSourceBes3 var2) {
      super(3, $completion);
      this.this$0 = var2;
   }

   @Nullable
   @Override
   public final Object invokeSuspend(@NotNull Object $result) {
      Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch (this.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            FlowCollector $this$transformLatest = (FlowCollector)this.L$0;
            Object it = this.L$1;
            FlowCollector var5 = $this$transformLatest;
            List diagnosables = (List)it;
            int $i$a$$flatMapLatest$DiagnosticOverviewSourceBes3$configuredComponents$1 = 0;
            Iterable $this$flatMap$iv = diagnosables;
            int $i$f$flatMap = 0;
            Iterable $this$flatMapTo$iv$iv = $this$flatMap$iv;
            var destination$iv$iv = new ArrayList();
            int $i$f$flatMapTo = 0;

            for (Object element$iv$iv : $this$flatMapTo$iv$iv) {
               Diagnosable c = (Diagnosable)element$iv$iv;
               int $i$a$$flatMap$DiagnosticOverviewSourceBes3$configuredComponents$1$dpsToSubscribeTo$1 = 0;
               Iterable list$iv$iv = c instanceof Component
                  ? CollectionsKt.listOf(((Component)c).getDataPoints().getIssuesReadOut())
                  : CollectionsKt.emptyList();
               CollectionsKt.addAll(destination$iv$iv, list$iv$iv);
            }

            List dpsToSubscribeTo = (List)destination$iv$iv;
            Flow var10001 = FlowKt.flowCombine(
               DiagnosticOverviewSourceBes3.access$getReleaseSetService$p(this.this$0).getAvailableReleaseSets(),
               BusFlowKt.busFlow(this.this$0.getBus(), dpsToSubscribeTo, new DiagnosticOverviewSourceBes3.configuredComponents$1$1(null)),
               new DiagnosticOverviewSourceBes3.configuredComponents$1$2(diagnosables, this.this$0, null)
            );
            Continuation var10002 = this;
            this.label = 1;
            if (FlowKt.emitAll(var5, var10001, var10002) == var2) {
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
      @NotNull FlowCollector<? super List<? extends DiagnosticOverviewComponent>> p1, Object p2, @Nullable Continuation<? super Unit> p3
   ) {
      DiagnosticOverviewSourceBes3$special$$inlined$flatMapLatest$1 var4 = new DiagnosticOverviewSourceBes3$special$$inlined$flatMapLatest$1(p3, this.this$0);
      var4.L$0 = p1;
      var4.L$1 = p2;
      return var4.invokeSuspend(Unit.INSTANCE);
   }
}
