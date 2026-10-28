package com.bosch.ebike.diagnostic.feature.diagnostic.detail.system;

import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetail;
import java.util.Arrays;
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
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@DebugMetadata(
   f = "SystemDetailsSourceBes2.kt",
   l = 216,
   i = {},
   s = {},
   n = {},
   m = "invokeSuspend",
   c = "com.bosch.ebike.diagnostic.feature.diagnostic.detail.system.SystemDetailsSourceBes2$special$$inlined$flatMapLatest$2"
)
@Metadata(
   mv = {1, 7, 1},
   k = 3,
   xi = 48,
   d1 = "\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00030\u00042\u0006\u0010\u0005\u001a\u0002H\u0002H\u008a@\u00a8\u0006\u0006",
   d2 = {"<anonymous>", "", "T", "R", "Lkotlinx/coroutines/flow/FlowCollector;", "it", "kotlinx/coroutines/flow/FlowKt__MergeKt$flatMapLatest$1"}
)
public final class SystemDetailsSourceBes2$special$$inlined$flatMapLatest$2
   extends SuspendLambda
   implements Function3<FlowCollector<? super List<? extends DiagnosticDetail<?>>>, Boolean, Continuation<? super Unit>, Object> {
   int label;
   private Object L$0;
   Object L$1;
   final StateFlow[] $dependencies$inlined;
   final SystemDetailsSourceBes2 this$0;

   public SystemDetailsSourceBes2$special$$inlined$flatMapLatest$2(Continuation $completion, StateFlow[] var2, SystemDetailsSourceBes2 var3) {
      super(3, $completion);
      this.$dependencies$inlined = var2;
      this.this$0 = var3;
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
            boolean itx = (Boolean)it;
            int $i$a$$flatMapLatest$SystemDetailsSourceBes2$systemDetailsFlow$2 = 0;
            Flow var10000;
            if (!itx) {
               var10000 = FlowKt.flowOf(CollectionsKt.emptyList());
            } else {
               Flow[] flows$iv = Arrays.copyOf(this.$dependencies$inlined, this.$dependencies$inlined.length);
               int $i$f$combine = 0;
               int $i$f$unsafeFlow = 0;
               var10000 = new SystemDetailsSourceBes2$_get_systemDetailsFlow_$lambda$1$$inlined$combine$1(flows$iv, this.this$0);
            }

            Continuation var10002 = this;
            this.label = 1;
            if (FlowKt.emitAll(var5, var10000, var10002) == var2) {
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
   public final Object invoke(@NotNull FlowCollector<? super List<? extends DiagnosticDetail<?>>> p1, Object p2, @Nullable Continuation<? super Unit> p3) {
      SystemDetailsSourceBes2$special$$inlined$flatMapLatest$2 var4 = new SystemDetailsSourceBes2$special$$inlined$flatMapLatest$2(
         p3, this.$dependencies$inlined, this.this$0
      );
      var4.L$0 = p1;
      var4.L$1 = p2;
      return var4.invokeSuspend(Unit.INSTANCE);
   }
}
