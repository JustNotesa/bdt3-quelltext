package com.bosch.ebike.diagnostic.feature.diagnostic.detail.component;

import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetails;
import com.bosch.ebike.diagnostic.feature.diagnostic.overview.Bes2DiagnosticOverviewComponent;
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
   f = "DiagnosticDetailsSourceBes2.kt",
   l = 216,
   i = {},
   s = {},
   n = {},
   m = "invokeSuspend",
   c = "com.bosch.ebike.diagnostic.feature.diagnostic.detail.component.DiagnosticDetailsSourceBes2$getDetailsFlow$$inlined$flatMapLatest$1"
)
@Metadata(
   mv = {1, 7, 1},
   k = 3,
   xi = 48,
   d1 = "\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00030\u00042\u0006\u0010\u0005\u001a\u0002H\u0002H\u008a@\u00a8\u0006\u0006",
   d2 = {"<anonymous>", "", "T", "R", "Lkotlinx/coroutines/flow/FlowCollector;", "it", "kotlinx/coroutines/flow/FlowKt__MergeKt$flatMapLatest$1"}
)
public final class DiagnosticDetailsSourceBes2$getDetailsFlow$$inlined$flatMapLatest$1
   extends SuspendLambda
   implements Function3<FlowCollector<? super DiagnosticDetails>, Object, Continuation<? super Unit>, Object> {
   int label;
   private Object L$0;
   Object L$1;
   final DiagnosticDetailsSourceBes2 this$0;
   final Bes2DiagnosticOverviewComponent $base$inlined;

   public DiagnosticDetailsSourceBes2$getDetailsFlow$$inlined$flatMapLatest$1(
      Continuation $completion, DiagnosticDetailsSourceBes2 source, Bes2DiagnosticOverviewComponent base
   ) {
      super(3, $completion);
      this.this$0 = source;
      this.$base$inlined = base;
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
            ((Boolean)it).booleanValue();
            Flow detailsFlow = FlowKt.flowOf(DiagnosticDetailsSourceBes2.access$getDetails(this.this$0, this.$base$inlined));
            Continuation continuation = this;
            this.label = 1;
            if (FlowKt.emitAll(collector, detailsFlow, continuation) == suspended) {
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
   public final Object invoke(@NotNull FlowCollector<? super DiagnosticDetails> p1, Object p2, @Nullable Continuation<? super Unit> p3) {
      DiagnosticDetailsSourceBes2$getDetailsFlow$$inlined$flatMapLatest$1 continuation = new DiagnosticDetailsSourceBes2$getDetailsFlow$$inlined$flatMapLatest$1(
         p3, this.this$0, this.$base$inlined
      );
      continuation.L$0 = p1;
      continuation.L$1 = p2;
      return continuation.invokeSuspend(Unit.INSTANCE);
   }
}
