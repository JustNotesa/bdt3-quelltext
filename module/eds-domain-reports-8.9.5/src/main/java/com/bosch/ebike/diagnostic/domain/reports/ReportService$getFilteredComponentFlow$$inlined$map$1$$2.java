package com.bosch.ebike.diagnostic.domain.reports;

import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetails;
import com.bosch.ebike.diagnostic.feature.diagnostic.overview.DiagnosticOverviewComponent;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.flow.FlowCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 3,
   xi = 48,
   d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@\u00a2\u0006\u0004\b\u0005\u0010\u0006\u00a8\u0006\b",
   d2 = {
         "<anonymous>",
         "",
         "T",
         "R",
         "value",
         "emit",
         "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1",
         "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"
   }
)
public final class ReportService$getFilteredComponentFlow$$inlined$map$1$$2<T> implements FlowCollector {
   final FlowCollector $this_unsafeFlow;
   final DiagnosticOverviewComponent $component$inlined;
   final ReportService this$0;
   final Set $idFilterSet$inlined;

   public ReportService$getFilteredComponentFlow$$inlined$map$1$$2(
      FlowCollector $receiver, DiagnosticOverviewComponent component, ReportService reportService, Set idFilterSet
   ) {
      this.$this_unsafeFlow = $receiver;
      this.$component$inlined = component;
      this.this$0 = reportService;
      this.$idFilterSet$inlined = idFilterSet;
   }

   @Nullable
   @Override
   public final Object emit(Object value, @NotNull Continuation completion) {
      ReportService$getFilteredComponentFlow$$inlined$map$1$$2$$1 $continuation;
      label20: {
         if (completion instanceof ReportService$getFilteredComponentFlow$$inlined$map$1$$2$$1) {
            $continuation = (ReportService$getFilteredComponentFlow$$inlined$map$1$$2$$1)completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label20;
            }
         }

         $continuation = new ReportService$getFilteredComponentFlow$$inlined$map$1$$2$$1(this, completion);
      }

      Object $result = $continuation.result;
      Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch ($continuation.label) {
         case 0: {
            ResultKt.throwOnFailure($result);
            Object valuex = value;
            FlowCollector $this$map_u24lambda_u2d4 = this.$this_unsafeFlow;
            FlowCollector collector = $this$map_u24lambda_u2d4;
            DiagnosticDetails diagDetails = (DiagnosticDetails)valuex;
            ReportComponentData reportComponentData = new ReportComponentData(
               this.$component$inlined.getType(),
               ReportService.access$getFilteredDetailsGroups(this.this$0, diagDetails.getGroups(), this.$idFilterSet$inlined),
               this.$component$inlined.getProductName(),
               this.$component$inlined.getRuntimeStates(),
               this.$component$inlined.getIssues(),
               this.$component$inlined.getUpdateAvailable(),
               this.$component$inlined.getConnected()
            );
            $continuation.label = 1;
            if (collector.emit(reportComponentData, $continuation) == coroutineSuspended) {
               return coroutineSuspended;
            }
            break;
         }
         case 1: {
            ResultKt.throwOnFailure($result);
            break;
         }
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      return Unit.INSTANCE;
   }
}
